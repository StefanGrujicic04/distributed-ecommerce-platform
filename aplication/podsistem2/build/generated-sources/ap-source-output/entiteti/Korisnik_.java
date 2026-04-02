package entiteti;

import entiteti.Artikal;
import entiteti.Korpa;
import entiteti.ListaZelja;
import javax.annotation.Generated;
import javax.persistence.metamodel.ListAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value="EclipseLink-2.7.0.v20170811-rNA", date="2026-03-11T16:36:20")
@StaticMetamodel(Korisnik.class)
public class Korisnik_ { 

    public static volatile SingularAttribute<Korisnik, ListaZelja> listaZelja;
    public static volatile SingularAttribute<Korisnik, Korpa> korpa;
    public static volatile SingularAttribute<Korisnik, Integer> id;
    public static volatile SingularAttribute<Korisnik, String> korisnickoIme;
    public static volatile ListAttribute<Korisnik, Artikal> artikalList;

}