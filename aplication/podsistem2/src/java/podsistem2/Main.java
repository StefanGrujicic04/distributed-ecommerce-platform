package podsistem2;

import entiteti.*;
import java.util.List;
import javax.jms.*;
import javax.naming.InitialContext;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

public class Main {

    static EntityManagerFactory emf = 
        Persistence.createEntityManagerFactory("podsistem2PU");

    public static void main(String[] args) throws Exception {
        InitialContext ctx = new InitialContext();
        ConnectionFactory cf = (ConnectionFactory) 
            ctx.lookup("MyConnFact");
        Queue queue = (Queue) 
            ctx.lookup("PS2Queue");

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
                    case "KREIRAJ_KATEGORIJU":
                        rezultat = kreirajKategoriju(d);
                        break;
                    case "KREIRAJ_ARTIKAL":
                        rezultat = kreirajArtikal(d);
                        break;
                    case "PROMENI_CENU":
                        rezultat = promeniCenu(d);
                        break;
                    case "POSTAVI_POPUST":
                        rezultat = postaviPopust(d);
                        break;
                    case "DODAJ_U_KORPU":
                        rezultat = dodajUKorpu(d);
                        break;
                    case "OBRISI_IZ_KORPE":
                        rezultat = obrisiIzKorpe(d);
                        break;
                    case "DODAJ_U_LISTU_ZELJA":
                        rezultat = dodajUListuZelja(d);
                        break;
                    case "OBRISI_IZ_LISTE_ZELJA":
                        rezultat = obrisiIzListeZelja(d);
                        break;
                    case "SVE_KATEGORIJE":
                        rezultat = sveKategorije();
                        break;
                    case "ARTIKLI_KORISNIKA":
                        rezultat = artikliKorisnika(d);
                        break;
                    case "SADRZAJ_KORPE":
                        rezultat = sadrzajKorpe(d);
                        break;
                    case "SADRZAJ_LISTE_ZELJA":
                        rezultat = sadrzajListeZelja(d);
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
        System.out.println("Podsistem2 ceka poruke...");
        // drzi program zivim
        Thread.currentThread().join();
    }

    // KREIRAJ_KATEGORIJU|naziv|roditeljId(0 ako nema)
    static String kreirajKategoriju(String[] d) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            Kategorija k = new Kategorija();
            k.setNaziv(d[1]);
            if (!d[2].equals("0")) {
                k.setRoditeljId(em.find(Kategorija.class,
                    Integer.parseInt(d[2])));
            }
            em.persist(k);
            em.getTransaction().commit();
            return "OK|Kategorija kreirana";
        } catch (Exception e) {
            em.getTransaction().rollback();
            return "ERR|" + e.getMessage();
        } finally {
            em.close();
        }
    }

    // KREIRAJ_ARTIKAL|naziv|opis|cena|kategorijaId|prodavacId
    static String kreirajArtikal(String[] d) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            Artikal a = new Artikal();
            a.setNaziv(d[1]);
            a.setOpis(d[2]);
            a.setCena(Double.parseDouble(d[3]));
            a.setPopust(0.0);
            a.setKategorijaId(em.find(Kategorija.class,
                Integer.parseInt(d[4])));
            a.setProdavacId(em.find(Korisnik.class,
                Integer.parseInt(d[5])));
            em.persist(a);
            em.getTransaction().commit();
            return "OK|Artikal kreiran";
        } catch (Exception e) {
            em.getTransaction().rollback();
            return "ERR|" + e.getMessage();
        } finally {
            em.close();
        }
    }

    // PROMENI_CENU|artikalId|novaCena|korisnikId
    static String promeniCenu(String[] d) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            Artikal a = em.find(Artikal.class,
                Integer.parseInt(d[1]));
            if (a == null) return "ERR|Artikal ne postoji";
            if (a.getProdavacId().getId() !=
                    Integer.parseInt(d[3]))
                return "ERR|Nije vas artikal";
            a.setCena(Double.parseDouble(d[2]));
            em.merge(a);
            em.getTransaction().commit();
            return "OK|Cena promenjena";
        } catch (Exception e) {
            em.getTransaction().rollback();
            return "ERR|" + e.getMessage();
        } finally {
            em.close();
        }
    }

    // POSTAVI_POPUST|artikalId|popust|korisnikId
    static String postaviPopust(String[] d) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            Artikal a = em.find(Artikal.class,
                Integer.parseInt(d[1]));
            if (a == null) return "ERR|Artikal ne postoji";
            if (a.getProdavacId().getId() !=
                    Integer.parseInt(d[3]))
                return "ERR|Nije vas artikal";
            a.setPopust(Double.parseDouble(d[2]));
            em.merge(a);
            em.getTransaction().commit();
            return "OK|Popust postavljen";
        } catch (Exception e) {
            em.getTransaction().rollback();
            return "ERR|" + e.getMessage();
        } finally {
            em.close();
        }
    }

    // DODAJ_U_KORPU|korisnikId|artikalId|kolicina
    static String dodajUKorpu(String[] d) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            int korisnikId = Integer.parseInt(d[1]);
            int artikalId = Integer.parseInt(d[2]);
            int kolicina = Integer.parseInt(d[3]);

            Korpa korpa = nadjiIliKreirajKorpu(em, korisnikId);
            Artikal a = em.find(Artikal.class, artikalId);

            List<StavkaKorpe> postojece = em.createQuery(
                "SELECT s FROM StavkaKorpe s WHERE " +
                "s.korpaId.id = :kid AND s.artikalId.id = :aid",
                StavkaKorpe.class)
                .setParameter("kid", korpa.getId())
                .setParameter("aid", artikalId)
                .getResultList();

            if (!postojece.isEmpty()) {
                StavkaKorpe s = postojece.get(0);
                s.setKolicina(s.getKolicina() + kolicina);
                em.merge(s);
            } else {
                StavkaKorpe s = new StavkaKorpe();
                s.setKorpaId(korpa);
                s.setArtikalId(a);
                s.setKolicina(kolicina);
                em.persist(s);
            }

            double cena = a.getCena() *
                (1 - a.getPopust() / 100) * kolicina;
            korpa.setUkupnaCena(korpa.getUkupnaCena() + cena);
            em.merge(korpa);
            em.getTransaction().commit();
            return "OK|Artikal dodat u korpu";
        } catch (Exception e) {
            em.getTransaction().rollback();
            return "ERR|" + e.getMessage();
        } finally {
            em.close();
        }
    }

    // OBRISI_IZ_KORPE|korisnikId|artikalId|kolicina
    static String obrisiIzKorpe(String[] d) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            StavkaKorpe stavka = (StavkaKorpe) em.createQuery(
                "SELECT s FROM StavkaKorpe s WHERE " +
                "s.korpaId.korisnikId.id = :kid AND " +
                "s.artikalId.id = :aid")
                .setParameter("kid", Integer.parseInt(d[1]))
                .setParameter("aid", Integer.parseInt(d[2]))
                .getSingleResult();

            int kolicina = Integer.parseInt(d[3]);
            Korpa korpa = stavka.getKorpaId();
            double cena = stavka.getArtikalId().getCena() *
                (1 - stavka.getArtikalId().getPopust() / 100)
                * kolicina;

            if (stavka.getKolicina() <= kolicina) {
                korpa.setUkupnaCena(
                    korpa.getUkupnaCena() - cena);
                em.remove(em.merge(stavka));
            } else {
                stavka.setKolicina(
                    stavka.getKolicina() - kolicina);
                korpa.setUkupnaCena(
                    korpa.getUkupnaCena() - cena);
                em.merge(stavka);
            }
            em.merge(korpa);
            em.getTransaction().commit();
            return "OK|Artikal obrisan iz korpe";
        } catch (Exception e) {
            em.getTransaction().rollback();
            return "ERR|" + e.getMessage();
        } finally {
            em.close();
        }
    }

    // DODAJ_U_LISTU_ZELJA|korisnikId|artikalId
    static String dodajUListuZelja(String[] d) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            int korisnikId = Integer.parseInt(d[1]);
            int artikalId = Integer.parseInt(d[2]);

            ListaZelja lista = 
                nadjiIliKreirajListuZelja(em, korisnikId);
            Artikal a = em.find(Artikal.class, artikalId);

            ListaZeljaArtikal lza = new ListaZeljaArtikal();
            lza.setListaZelja(lista);
            lza.setArtikal(a);
            lza.setVremeDodavanja(new java.util.Date());
            em.persist(lza);
            em.getTransaction().commit();
            return "OK|Artikal dodat u listu zelja";
        } catch (Exception e) {
            em.getTransaction().rollback();
            return "ERR|" + e.getMessage();
        } finally {
            em.close();
        }
    }

    // OBRISI_IZ_LISTE_ZELJA|korisnikId|artikalId
    static String obrisiIzListeZelja(String[] d) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            ListaZeljaArtikal lza = (ListaZeljaArtikal)
                em.createQuery(
                "SELECT l FROM ListaZeljaArtikal l WHERE " +
                "l.listaZeljaId.korisnikId.id = :kid AND " +
                "l.artikalId.id = :aid")
                .setParameter("kid", Integer.parseInt(d[1]))
                .setParameter("aid", Integer.parseInt(d[2]))
                .getSingleResult();
            em.remove(em.merge(lza));
            em.getTransaction().commit();
            return "OK|Artikal obrisan iz liste zelja";
        } catch (Exception e) {
            em.getTransaction().rollback();
            return "ERR|" + e.getMessage();
        } finally {
            em.close();
        }
    }

    // SVE_KATEGORIJE
    static String sveKategorije() {
        EntityManager em = emf.createEntityManager();
        try {
            List<Kategorija> lista = em.createQuery(
                "SELECT k FROM Kategorija k",
                Kategorija.class).getResultList();
            StringBuilder sb = new StringBuilder("OK");
            for (Kategorija k : lista) {
                sb.append("|").append(k.getId())
                  .append(";").append(k.getNaziv());
            }
            return sb.toString();
        } catch (Exception e) {
            return "ERR|" + e.getMessage();
        } finally {
            em.close();
        }
    }

    // ARTIKLI_KORISNIKA|korisnikId
    static String artikliKorisnika(String[] d) {
        EntityManager em = emf.createEntityManager();
        try {
            List<Artikal> lista = em.createQuery(
                "SELECT a FROM Artikal a WHERE " +
                "a.prodavacId.id = :kid", Artikal.class)
                .setParameter("kid", Integer.parseInt(d[1]))
                .getResultList();
            StringBuilder sb = new StringBuilder("OK");
            for (Artikal a : lista) {
                sb.append("|").append(a.getId())
                  .append(";").append(a.getNaziv())
                  .append(";").append(a.getCena())
                  .append(";").append(a.getPopust());
            }
            return sb.toString();
        } catch (Exception e) {
            return "ERR|" + e.getMessage();
        } finally {
            em.close();
        }
    }

    // SADRZAJ_KORPE|korisnikId
    static String sadrzajKorpe(String[] d) {
        EntityManager em = emf.createEntityManager();
        try {
            List<StavkaKorpe> stavke = em.createQuery(
                "SELECT s FROM StavkaKorpe s WHERE " +
                "s.korpaId.korisnikId.id = :kid",
                StavkaKorpe.class)
                .setParameter("kid", Integer.parseInt(d[1]))
                .getResultList();
            StringBuilder sb = new StringBuilder("OK");
            for (StavkaKorpe s : stavke) {
                sb.append("|")
                  .append(s.getArtikalId().getId())
                  .append(";").append(s.getArtikalId().getNaziv())
                  .append(";").append(s.getKolicina())
                  .append(";").append(s.getArtikalId().getCena());
            }
            return sb.toString();
        } catch (Exception e) {
            return "ERR|" + e.getMessage();
        } finally {
            em.close();
        }
    }

    // SADRZAJ_LISTE_ZELJA|korisnikId
    static String sadrzajListeZelja(String[] d) {
        EntityManager em = emf.createEntityManager();
        try {
            List<ListaZeljaArtikal> lista = em.createQuery(
                "SELECT l FROM ListaZeljaArtikal l WHERE " +
                "l.listaZeljaId.korisnikId.id = :kid",
                ListaZeljaArtikal.class)
                .setParameter("kid", Integer.parseInt(d[1]))
                .getResultList();
            StringBuilder sb = new StringBuilder("OK");
            for (ListaZeljaArtikal l : lista) {
                sb.append("|")
                  .append(l.getArtikal().getId())
                  .append(";").append(l.getArtikal().getNaziv())
                  .append(";").append(l.getVremeDodavanja());
            }
            return sb.toString();
        } catch (Exception e) {
            return "ERR|" + e.getMessage();
        } finally {
            em.close();
        }
    }

    // pomocne metode
    static Korpa nadjiIliKreirajKorpu(
            EntityManager em, int korisnikId) {
        try {
            return (Korpa) em.createQuery(
                "SELECT k FROM Korpa k WHERE " +
                "k.korisnikId.id = :kid")
                .setParameter("kid", korisnikId)
                .getSingleResult();
        } catch (Exception e) {
            Korpa k = new Korpa();
            k.setKorisnikId(em.find(Korisnik.class, korisnikId));
            k.setUkupnaCena(0.0);
            em.persist(k);
            return k;
        }
    }

    static ListaZelja nadjiIliKreirajListuZelja(
            EntityManager em, int korisnikId) {
        try {
            return (ListaZelja) em.createQuery(
                "SELECT l FROM ListaZelja l WHERE " +
                "l.korisnikId.id = :kid")
                .setParameter("kid", korisnikId)
                .getSingleResult();
        } catch (Exception e) {
            ListaZelja l = new ListaZelja();
            l.setKorisnikId(em.find(Korisnik.class, korisnikId));
            l.setDatumKreiranja(new java.util.Date());
            em.persist(l);
            return l;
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