package entiteti;

import entiteti.Korisnik;
import entiteti.Narudzbina;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value="EclipseLink-2.7.0.v20170811-rNA", date="2026-03-11T16:36:31")
@StaticMetamodel(StavkaNarudzbine.class)
public class StavkaNarudzbine_ { 

    public static volatile SingularAttribute<StavkaNarudzbine, Double> jedinicnaCena;
    public static volatile SingularAttribute<StavkaNarudzbine, Korisnik> prodavacId;
    public static volatile SingularAttribute<StavkaNarudzbine, Integer> kolicina;
    public static volatile SingularAttribute<StavkaNarudzbine, Narudzbina> narudzbinaId;
    public static volatile SingularAttribute<StavkaNarudzbine, Integer> id;
    public static volatile SingularAttribute<StavkaNarudzbine, String> nazivArtikla;
    public static volatile SingularAttribute<StavkaNarudzbine, Integer> artikalId;

}