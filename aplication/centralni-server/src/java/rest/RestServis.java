package rest;

import javax.ws.rs.*;
import javax.ws.rs.core.*;

@Path("/")
public class RestServis {

    // ================================
    // PODSISTEM 1
    // ================================

    @POST
    @Path("/korisnici/prijava")
    @Produces(MediaType.TEXT_PLAIN)
    public Response prijava(
            @FormParam("korisnickoIme") String ki,
            @FormParam("sifra") String sifra) {
        String rez = JmsHelper.posaljiNa1(
            "PROVERA_KORISNIKA|" + ki + "|" + sifra);
        return Response.ok(rez).build();
    }

    @POST
    @Path("/gradovi")
    @Produces(MediaType.TEXT_PLAIN)
    public Response kreirajGrad(
            @FormParam("naziv") String naziv) {
        String rez = JmsHelper.posaljiNa1(
            "KREIRAJ_GRAD|" + naziv);
        return Response.ok(rez).build();
    }

    @GET
    @Path("/gradovi")
    @Produces(MediaType.TEXT_PLAIN)
    public Response sviGradovi() {
        String rez = JmsHelper.posaljiNa1("SVI_GRADOVI");
        return Response.ok(rez).build();
    }

    @POST
    @Path("/korisnici")
    @Produces(MediaType.TEXT_PLAIN)
    public Response kreirajKorisnika(
            @FormParam("korisnickoIme") String ki,
            @FormParam("sifra") String s,
            @FormParam("ime") String ime,
            @FormParam("prezime") String prezime,
            @FormParam("adresa") String adresa,
            @FormParam("gradId") String gradId) {
        String rez = JmsHelper.posaljiNa1(
            "KREIRAJ_KORISNIKA|" + ki + "|" + s + "|" +
            ime + "|" + prezime + "|" + adresa + 
            "|" + gradId);
        return Response.ok(rez).build();
    }

    @GET
    @Path("/korisnici")
    @Produces(MediaType.TEXT_PLAIN)
    public Response sviKorisnici() {
        String rez = JmsHelper.posaljiNa1("SVI_KORISNICI");
        return Response.ok(rez).build();
    }

    @POST
    @Path("/korisnici/novac")
    @Produces(MediaType.TEXT_PLAIN)
    public Response dodajNovac(
            @FormParam("korisnikId") String id,
            @FormParam("iznos") String iznos) {
        String rez = JmsHelper.posaljiNa1(
            "DODAJ_NOVAC|" + id + "|" + iznos);
        return Response.ok(rez).build();
    }

    @PUT
    @Path("/korisnici/adresa")
    @Produces(MediaType.TEXT_PLAIN)
    public Response promeniAdresu(
            @FormParam("korisnikId") String id,
            @FormParam("adresa") String adresa,
            @FormParam("gradId") String gradId) {
        String rez = JmsHelper.posaljiNa1(
            "PROMENI_ADRESU|" + id + "|" + 
            adresa + "|" + gradId);
        return Response.ok(rez).build();
    }

    // ================================
    // PODSISTEM 2
    // ================================

    @GET
    @Path("/kategorije")
    @Produces(MediaType.TEXT_PLAIN)
    public Response sveKategorije() {
        String rez = JmsHelper.posaljiNa2("SVE_KATEGORIJE");
        return Response.ok(rez).build();
    }

    @POST
    @Path("/kategorije")
    @Produces(MediaType.TEXT_PLAIN)
    public Response kreirajKategoriju(
            @FormParam("naziv") String naziv,
            @FormParam("roditeljId") String rodId) {
        String rez = JmsHelper.posaljiNa2(
            "KREIRAJ_KATEGORIJU|" + naziv + "|" + rodId);
        return Response.ok(rez).build();
    }

    @POST
    @Path("/artikli")
    @Produces(MediaType.TEXT_PLAIN)
    public Response kreirajArtikal(
            @FormParam("naziv") String naziv,
            @FormParam("opis") String opis,
            @FormParam("cena") String cena,
            @FormParam("kategorijaId") String katId,
            @FormParam("prodavacId") String prodId) {
        String rez = JmsHelper.posaljiNa2(
            "KREIRAJ_ARTIKAL|" + naziv + "|" + opis + 
            "|" + cena + "|" + katId + "|" + prodId);
        return Response.ok(rez).build();
    }

    @GET
    @Path("/artikli/moji")
    @Produces(MediaType.TEXT_PLAIN)
    public Response artikliKorisnika(
            @QueryParam("korisnikId") String id) {
        String rez = JmsHelper.posaljiNa2(
            "ARTIKLI_KORISNIKA|" + id);
        return Response.ok(rez).build();
    }

    @PUT
    @Path("/artikli/cena")
    @Produces(MediaType.TEXT_PLAIN)
    public Response promeniCenu(
            @FormParam("artikalId") String artId,
            @FormParam("cena") String cena,
            @FormParam("korisnikId") String kid) {
        String rez = JmsHelper.posaljiNa2(
            "PROMENI_CENU|" + artId + "|" + 
            cena + "|" + kid);
        return Response.ok(rez).build();
    }

    @PUT
    @Path("/artikli/popust")
    @Produces(MediaType.TEXT_PLAIN)
    public Response postaviPopust(
            @FormParam("artikalId") String artId,
            @FormParam("popust") String popust,
            @FormParam("korisnikId") String kid) {
        String rez = JmsHelper.posaljiNa2(
            "POSTAVI_POPUST|" + artId + "|" + 
            popust + "|" + kid);
        return Response.ok(rez).build();
    }

    @POST
    @Path("/korpa")
    @Produces(MediaType.TEXT_PLAIN)
    public Response dodajUKorpu(
            @FormParam("korisnikId") String kid,
            @FormParam("artikalId") String artId,
            @FormParam("kolicina") String kol) {
        String rez = JmsHelper.posaljiNa2(
            "DODAJ_U_KORPU|" + kid + "|" + 
            artId + "|" + kol);
        return Response.ok(rez).build();
    }

    @DELETE
    @Path("/korpa")
    @Produces(MediaType.TEXT_PLAIN)
    public Response obrisiIzKorpe(
            @QueryParam("korisnikId") String kid,
            @QueryParam("artikalId") String artId,
            @QueryParam("kolicina") String kol) {
        String rez = JmsHelper.posaljiNa2(
            "OBRISI_IZ_KORPE|" + kid + "|" + 
            artId + "|" + kol);
        return Response.ok(rez).build();
    }

    @GET
    @Path("/korpa")
    @Produces(MediaType.TEXT_PLAIN)
    public Response sadrzajKorpe(
            @QueryParam("korisnikId") String kid) {
        String rez = JmsHelper.posaljiNa2(
            "SADRZAJ_KORPE|" + kid);
        return Response.ok(rez).build();
    }

    @POST
    @Path("/listazelja")
    @Produces(MediaType.TEXT_PLAIN)
    public Response dodajUListuZelja(
            @FormParam("korisnikId") String kid,
            @FormParam("artikalId") String artId) {
        String rez = JmsHelper.posaljiNa2(
            "DODAJ_U_LISTU_ZELJA|" + kid + "|" + artId);
        return Response.ok(rez).build();
    }

    @DELETE
    @Path("/listazelja")
    @Produces(MediaType.TEXT_PLAIN)
    public Response obrisiIzListeZelja(
            @QueryParam("korisnikId") String kid,
            @QueryParam("artikalId") String artId) {
        String rez = JmsHelper.posaljiNa2(
            "OBRISI_IZ_LISTE_ZELJA|" + kid + "|" + artId);
        return Response.ok(rez).build();
    }

    @GET
    @Path("/listazelja")
    @Produces(MediaType.TEXT_PLAIN)
    public Response listaZelja(
            @QueryParam("korisnikId") String kid) {
        String rez = JmsHelper.posaljiNa2(
            "SADRZAJ_LISTE_ZELJA|" + kid);
        return Response.ok(rez).build();
    }

    // ================================
    // PODSISTEM 3
    // ================================

    @POST
    @Path("/placanje")
    @Produces(MediaType.TEXT_PLAIN)
    public Response placanje(
            @FormParam("korisnikId") String kid,
            @FormParam("adresa") String adresa,
            @FormParam("gradId") String gradId,
            @FormParam("stavke") String stavke) {
        String rez = JmsHelper.posaljiNa3(
            "PLACANJE|" + kid + "|" + adresa + 
            "|" + gradId + "|" + stavke);
        return Response.ok(rez).build();
    }

    @GET
    @Path("/narudzbine/moje")
    @Produces(MediaType.TEXT_PLAIN)
    public Response mojeNarudzbine(
            @QueryParam("korisnikId") String kid) {
        String rez = JmsHelper.posaljiNa3(
            "NARUDZBINE_KORISNIKA|" + kid);
        return Response.ok(rez).build();
    }

    @GET
    @Path("/narudzbine")
    @Produces(MediaType.TEXT_PLAIN)
    public Response sveNarudzbine() {
        String rez = JmsHelper.posaljiNa3("SVE_NARUDZBINE");
        return Response.ok(rez).build();
    }

    @GET
    @Path("/transakcije")
    @Produces(MediaType.TEXT_PLAIN)
    public Response sveTransakcije() {
        String rez = JmsHelper.posaljiNa3("SVE_TRANSAKCIJE");
        return Response.ok(rez).build();
    }
}