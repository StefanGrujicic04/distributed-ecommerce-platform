package entiteti;

import entiteti.Korisnik;
import entiteti.StavkaKorpe;
import javax.annotation.Generated;
import javax.persistence.metamodel.ListAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value="EclipseLink-2.7.0.v20170811-rNA", date="2026-03-11T16:36:20")
@StaticMetamodel(Korpa.class)
public class Korpa_ { 

    public static volatile SingularAttribute<Korpa, Double> ukupnaCena;
    public static volatile SingularAttribute<Korpa, Integer> id;
    public static volatile SingularAttribute<Korpa, Korisnik> korisnikId;
    public static volatile ListAttribute<Korpa, StavkaKorpe> stavkaKorpeList;

}