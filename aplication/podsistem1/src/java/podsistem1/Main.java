package podsistem1;

import entiteti.*;
import java.util.List;
import javax.jms.*;
import javax.naming.InitialContext;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

public class Main {

    static EntityManagerFactory emf =
        Persistence.createEntityManagerFactory("podsistem1PU");

    public static void main(String[] args) throws Exception {
        InitialContext ctx = new InitialContext();
        ConnectionFactory cf = (ConnectionFactory)
            ctx.lookup("MyConnFact");
        Queue queue = (Queue)
            ctx.lookup("PS1Queue");

        Connection conn = cf.createConnection();
        Session session = conn.createSession(
            false, Session.AUTO_ACKNOWLEDGE);
        MessageConsumer consumer =
            session.createConsumer(queue);

        consumer.setMessageListener(message -> {
            try {
                String tekst = ((TextMessage) message).getText();
                String[] d = tekst.split("\\|");
                String rezultat = "";

                switch (d[0]) {
                    case "PROVERA_KORISNIKA":
                        rezultat = proveraKorisnika(d);
                        break;
                    case "KREIRAJ_GRAD":
                        rezultat = kreirajGrad(d);
                        break;
                    case "KREIRAJ_KORISNIKA":
                        rezultat = kreirajKorisnika(d);
                        break;
                    case "DODAJ_NOVAC":
                        rezultat = dodajNovac(d);
                        break;
                    case "PROMENI_ADRESU":
                        rezultat = promeniAdresu(d);
                        break;
                    case "SVI_GRADOVI":
                        rezultat = sviGradovi();
                        break;
                    case "SVI_KORISNICI":
                        rezultat = sviKorisnici();
                        break;
                    default:
                        rezultat = "ERR|Nepoznata akcija";
                }

                sendReply(message, rezultat, cf);

            } catch (Exception e) {
                e.printStackTrace();
            }
        });

        conn.start();
        System.out.println("Podsistem1 ceka poruke...");
        Thread.currentThread().join();
    }

    // PROVERA_KORISNIKA|korisnickoIme|sifra
    static String proveraKorisnika(String[] d) {
        EntityManager em = emf.createEntityManager();
        try {
            Korisnik k = (Korisnik) em.createQuery(
                "SELECT k FROM Korisnik k WHERE " +
                "k.korisnickoIme = :ki AND k.sifra = :s")
                .setParameter("ki", d[1])
                .setParameter("s", d[2])
                .getSingleResult();
            // vracamo id, korisnickoIme, ime, prezime,
            // adresa, stanjeNovca, gradId
            return "OK|" + k.getId()
                + "|" + k.getKorisnickoIme()
                + "|" + k.getIme()
                + "|" + k.getPrezime()
                + "|" + k.getAdresa()
                + "|" + k.getStanjeNovca()
                + "|" + (k.getGradId() != null ? 
                    k.getGradId().getId() : "0");
        } catch (Exception e) {
            return "ERR|Neispravni kredencijali";
        } finally {
            em.close();
        }
    }

    // KREIRAJ_GRAD|naziv
    static String kreirajGrad(String[] d) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            Grad g = new Grad();
            g.setNaziv(d[1]);
            em.persist(g);
            em.getTransaction().commit();
            return "OK|Grad kreiran";
        } catch (Exception e) {
            em.getTransaction().rollback();
            return "ERR|" + e.getMessage();
        } finally {
            em.close();
        }
    }

    // KREIRAJ_KORISNIKA|korisnickoIme|sifra|ime|prezime|adresa|gradId
    static String kreirajKorisnika(String[] d) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            Korisnik k = new Korisnik();
            k.setKorisnickoIme(d[1]);
            k.setSifra(d[2]);
            k.setIme(d[3]);
            k.setPrezime(d[4]);
            k.setAdresa(d[5]);
            k.setStanjeNovca(0.0);
            k.setGradId(em.find(Grad.class,
                Integer.parseInt(d[6])));
            em.persist(k);
            em.getTransaction().commit();
            return "OK|Korisnik kreiran";
        } catch (Exception e) {
            em.getTransaction().rollback();
            return "ERR|" + e.getMessage();
        } finally {
            em.close();
        }
    }

    // DODAJ_NOVAC|korisnikId|iznos
    static String dodajNovac(String[] d) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            Korisnik k = em.find(Korisnik.class,
                Integer.parseInt(d[1]));
            if (k == null) return "ERR|Korisnik ne postoji";
            k.setStanjeNovca(k.getStanjeNovca() +
                Double.parseDouble(d[2]));
            em.merge(k);
            em.getTransaction().commit();
            return "OK|Novac dodat";
        } catch (Exception e) {
            em.getTransaction().rollback();
            return "ERR|" + e.getMessage();
        } finally {
            em.close();
        }
    }

    // PROMENI_ADRESU|korisnikId|adresa|gradId
    static String promeniAdresu(String[] d) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            Korisnik k = em.find(Korisnik.class,
                Integer.parseInt(d[1]));
            if (k == null) return "ERR|Korisnik ne postoji";
            k.setAdresa(d[2]);
            k.setGradId(em.find(Grad.class,
                Integer.parseInt(d[3])));
            em.merge(k);
            em.getTransaction().commit();
            return "OK|Adresa promenjena";
        } catch (Exception e) {
            em.getTransaction().rollback();
            return "ERR|" + e.getMessage();
        } finally {
            em.close();
        }
    }

    // SVI_GRADOVI
    static String sviGradovi() {
        EntityManager em = emf.createEntityManager();
        try {
            List<Grad> lista = em.createQuery(
                "SELECT g FROM Grad g",
                Grad.class).getResultList();
            StringBuilder sb = new StringBuilder("OK");
            for (Grad g : lista) {
                sb.append("|").append(g.getId())
                  .append(";").append(g.getNaziv());
            }
            return sb.toString();
        } catch (Exception e) {
            return "ERR|" + e.getMessage();
        } finally {
            em.close();
        }
    }

    // SVI_KORISNICI
    static String sviKorisnici() {
        EntityManager em = emf.createEntityManager();
        try {
            List<Korisnik> lista = em.createQuery(
                "SELECT k FROM Korisnik k",
                Korisnik.class).getResultList();
            StringBuilder sb = new StringBuilder("OK");
            for (Korisnik k : lista) {
                sb.append("|").append(k.getId())
                  .append(";").append(k.getKorisnickoIme())
                  .append(";").append(k.getIme())
                  .append(";").append(k.getPrezime())
                  .append(";").append(k.getAdresa())
                  .append(";").append(k.getStanjeNovca());
            }
            return sb.toString();
        } catch (Exception e) {
            return "ERR|" + e.getMessage();
        } finally {
            em.close();
        }
    }

    static void sendReply(Message original,
            String rezultat, ConnectionFactory cf)
            throws Exception {
        Connection conn = cf.createConnection();
        Session session = conn.createSession(
            false, Session.AUTO_ACKNOWLEDGE);
        MessageProducer producer = session.createProducer(
            original.getJMSReplyTo());
        TextMessage reply = session.createTextMessage(rezultat);
        reply.setJMSCorrelationID(original.getJMSMessageID());
        conn.start();
        producer.send(reply);
        session.close();
        conn.close();
    }
}