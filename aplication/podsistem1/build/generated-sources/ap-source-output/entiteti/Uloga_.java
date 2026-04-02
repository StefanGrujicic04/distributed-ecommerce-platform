package entiteti;

import entiteti.Korisnik;
import javax.annotation.Generated;
import javax.persistence.metamodel.ListAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value="EclipseLink-2.7.0.v20170811-rNA", date="2026-03-11T16:36:14")
@StaticMetamodel(Uloga.class)
public class Uloga_ { 

    public static volatile SingularAttribute<Uloga, String> naziv;
    public static volatile SingularAttribute<Uloga, Integer> id;
    public static volatile ListAttribute<Uloga, Korisnik> korisnikList;

}