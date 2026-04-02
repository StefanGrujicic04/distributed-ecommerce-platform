package entiteti;

import entiteti.Grad;
import entiteti.Korisnik;
import entiteti.StavkaNarudzbine;
import entiteti.Transakcija;
import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.ListAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value="EclipseLink-2.7.0.v20170811-rNA", date="2026-03-11T16:36:31")
@StaticMetamodel(Narudzbina.class)
public class Narudzbina_ { 

    public static volatile ListAttribute<Narudzbina, StavkaNarudzbine> stavkaNarudzbineList;
    public static volatile SingularAttribute<Narudzbina, Double> ukupnaCena;
    public static volatile SingularAttribute<Narudzbina, Date> vremeKreiranja;
    public static volatile SingularAttribute<Narudzbina, Transakcija> transakcija;
    public static volatile SingularAttribute<Narudzbina, String> adresaDostave;
    public static volatile SingularAttribute<Narudzbina, Korisnik> kupacId;
    public static volatile SingularAttribute<Narudzbina, Integer> id;
    public static volatile SingularAttribute<Narudzbina, Grad> gradId;

}