package podsistem3;

import entiteti.*;
import java.util.List;
import javax.jms.*;
import javax.naming.InitialContext;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

public class Main {

    static EntityManagerFactory emf =
        Persistence.createEntityManagerFactory("podsistem3PU");

    public static void main(String[] args) throws Exception {
        InitialContext ctx = new InitialContext();
        ConnectionFactory cf = (ConnectionFactory)
            ctx.lookup("MyConnFact");
        Queue queue = (Queue)
            ctx.lookup("PS3Queue");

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
                    case "PLACANJE":
                        rezultat = placanje(d);
                        break;
                    case "NARUDZBINE_KORISNIKA":
                        rezultat = narudzbineKorisnika(d);
                        break;
                    case "SVE_NARUDZBINE":
                        rezultat = sveNarudzbine();
                        break;
                    case "SVE_TRANSAKCIJE":
                        rezultat = sveTransakcije();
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
        System.out.println("Podsistem3 ceka poruke...");
        Thread.currentThread().join();
    }

    // PLACANJE|korisnikId|adresa|gradId|stavka1Id;naziv1;prodavacId1;kolicina1;cena1|stavka2...
    // stavke su odvojene sa ~ a polja stavke sa ;
    static String placanje(String[] d) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();

            int korisnikId = Integer.parseInt(d[1]);
            String adresa = d[2];
            int gradId = Integer.parseInt(d[3]);

            // kreiraj narudzbinu
            Narudzbina n = new Narudzbina();
            n.setKupacId(em.find(Korisnik.class, korisnikId));
            n.setAdresaDostave(adresa);
            n.setGradId(em.find(Grad.class, gradId));
            n.setVremeKreiranja(new java.util.Date());
            n.setUkupnaCena(0.0);
            em.persist(n);

            double ukupno = 0.0;

            // d[4] pa nadalje su stavke
            for (int i = 4; i < d.length; i++) {
                // format: artikalId;naziv;prodavacId;kolicina;cena
                String[] s = d[i].split(";");
                int artikalId  = Integer.parseInt(s[0]);
                String naziv   = s[1];
                int prodavacId = Integer.parseInt(s[2]);
                int kolicina   = Integer.parseInt(s[3]);
                double cena    = Double.parseDouble(s[4]);

                StavkaNarudzbine sn = new StavkaNarudzbine();
                sn.setNarudzbinaId(n);
                sn.setArtikalId(artikalId);
                sn.setNazivArtikla(naziv);
                sn.setProdavacId(
                    em.find(Korisnik.class, prodavacId));
                sn.setKolicina(kolicina);
                sn.setJedinicnaCena(cena);
                em.persist(sn);

                ukupno += cena * kolicina;
            }

            // postavi ukupnu cenu narudzbine
            n.setUkupnaCena(ukupno);
            em.merge(n);

            // kreiraj transakciju
            Transakcija t = new Transakcija();
            t.setNarudzbinaId(n);
            t.setSuma(ukupno);
            t.setVremePlacanja(new java.util.Date());
            em.persist(t);

            em.getTransaction().commit();
            return "OK|Placanje uspesno|" + n.getId();

        } catch (Exception e) {
            em.getTransaction().rollback();
            return "ERR|" + e.getMessage();
        } finally {
            em.close();
        }
    }

    // NARUDZBINE_KORISNIKA|korisnikId
    static String narudzbineKorisnika(String[] d) {
        EntityManager em = emf.createEntityManager();
        try {
            List<Narudzbina> lista = em.createQuery(
                "SELECT n FROM Narudzbina n WHERE " +
                "n.kupacId.id = :kid", Narudzbina.class)
                .setParameter("kid", Integer.parseInt(d[1]))
                .getResultList();

            StringBuilder sb = new StringBuilder("OK");
            for (Narudzbina n : lista) {
                sb.append("|")
                  .append(n.getId())
                  .append(";").append(n.getUkupnaCena())
                  .append(";").append(n.getVremeKreiranja())
                  .append(";").append(n.getAdresaDostave())
                  .append(";").append(n.getGradId().getNaziv());
            }
            return sb.toString();
        } catch (Exception e) {
            return "ERR|" + e.getMessage();
        } finally {
            em.close();
        }
    }

    // SVE_NARUDZBINE
    static String sveNarudzbine() {
        EntityManager em = emf.createEntityManager();
        try {
            List<Narudzbina> lista = em.createQuery(
                "SELECT n FROM Narudzbina n",
                Narudzbina.class).getResultList();

            StringBuilder sb = new StringBuilder("OK");
            for (Narudzbina n : lista) {
                sb.append("|")
                  .append(n.getId())
                  .append(";").append(n.getUkupnaCena())
                  .append(";").append(n.getVremeKreiranja())
                  .append(";").append(n.getAdresaDostave())
                  .append(";").append(n.getGradId().getNaziv())
                  .append(";").append(
                      n.getKupacId().getKorisnickoIme());
            }
            return sb.toString();
        } catch (Exception e) {
            return "ERR|" + e.getMessage();
        } finally {
            em.close();
        }
    }

    // SVE_TRANSAKCIJE
    static String sveTransakcije() {
        EntityManager em = emf.createEntityManager();
        try {
            List<Transakcija> lista = em.createQuery(
                "SELECT t FROM Transakcija t",
                Transakcija.class).getResultList();

            StringBuilder sb = new StringBuilder("OK");
            for (Transakcija t : lista) {
                sb.append("|")
                  .append(t.getId())
                  .append(";").append(t.getSuma())
                  .append(";").append(t.getVremePlacanja())
                  .append(";").append(
                      t.getNarudzbinaId().getId());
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