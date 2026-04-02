package entiteti;

import entiteti.Artikal;
import entiteti.ListaZelja;
import entiteti.ListaZeljaArtikalPK;
import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value="EclipseLink-2.7.0.v20170811-rNA", date="2026-03-11T16:36:20")
@StaticMetamodel(ListaZeljaArtikal.class)
public class ListaZeljaArtikal_ { 

    public static volatile SingularAttribute<ListaZeljaArtikal, Date> vremeDodavanja;
    public static volatile SingularAttribute<ListaZeljaArtikal, ListaZelja> listaZelja;
    public static volatile SingularAttribute<ListaZeljaArtikal, Artikal> artikal;
    public static volatile SingularAttribute<ListaZeljaArtikal, ListaZeljaArtikalPK> listaZeljaArtikalPK;

}