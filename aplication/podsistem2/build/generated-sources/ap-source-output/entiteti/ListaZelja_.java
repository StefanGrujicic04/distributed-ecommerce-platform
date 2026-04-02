package entiteti;

import entiteti.Korisnik;
import entiteti.ListaZeljaArtikal;
import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.ListAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value="EclipseLink-2.7.0.v20170811-rNA", date="2026-03-11T16:36:20")
@StaticMetamodel(ListaZelja.class)
public class ListaZelja_ { 

    public static volatile SingularAttribute<ListaZelja, Date> datumKreiranja;
    public static volatile ListAttribute<ListaZelja, ListaZeljaArtikal> listaZeljaArtikalList;
    public static volatile SingularAttribute<ListaZelja, Integer> id;
    public static volatile SingularAttribute<ListaZelja, Korisnik> korisnikId;

}