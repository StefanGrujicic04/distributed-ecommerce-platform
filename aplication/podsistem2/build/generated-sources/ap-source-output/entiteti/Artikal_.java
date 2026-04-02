package entiteti;

import entiteti.Kategorija;
import entiteti.Korisnik;
import entiteti.ListaZeljaArtikal;
import entiteti.StavkaKorpe;
import javax.annotation.Generated;
import javax.persistence.metamodel.ListAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value="EclipseLink-2.7.0.v20170811-rNA", date="2026-03-11T16:36:20")
@StaticMetamodel(Artikal.class)
public class Artikal_ { 

    public static volatile SingularAttribute<Artikal, Kategorija> kategorijaId;
    public static volatile SingularAttribute<Artikal, Korisnik> prodavacId;
    public static volatile ListAttribute<Artikal, ListaZeljaArtikal> listaZeljaArtikalList;
    public static volatile SingularAttribute<Artikal, String> naziv;
    public static volatile SingularAttribute<Artikal, Double> popust;
    public static volatile SingularAttribute<Artikal, Integer> id;
    public static volatile SingularAttribute<Artikal, Double> cena;
    public static volatile ListAttribute<Artikal, StavkaKorpe> stavkaKorpeList;
    public static volatile SingularAttribute<Artikal, String> opis;

}