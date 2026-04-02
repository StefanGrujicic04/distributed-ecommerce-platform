/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entiteti;

import java.io.Serializable;
import java.util.Date;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.EmbeddedId;
import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.validation.constraints.NotNull;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author gs230030
 */
@Entity
@Table(name = "lista_zelja_artikal")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "ListaZeljaArtikal.findAll", query = "SELECT l FROM ListaZeljaArtikal l"),
    @NamedQuery(name = "ListaZeljaArtikal.findByListaZeljaId", query = "SELECT l FROM ListaZeljaArtikal l WHERE l.listaZeljaArtikalPK.listaZeljaId = :listaZeljaId"),
    @NamedQuery(name = "ListaZeljaArtikal.findByArtikalId", query = "SELECT l FROM ListaZeljaArtikal l WHERE l.listaZeljaArtikalPK.artikalId = :artikalId"),
    @NamedQuery(name = "ListaZeljaArtikal.findByVremeDodavanja", query = "SELECT l FROM ListaZeljaArtikal l WHERE l.vremeDodavanja = :vremeDodavanja")})
public class ListaZeljaArtikal implements Serializable {

    private static final long serialVersionUID = 1L;
    @EmbeddedId
    protected ListaZeljaArtikalPK listaZeljaArtikalPK;
    @Basic(optional = false)
    @NotNull
    @Column(name = "vreme_dodavanja")
    @Temporal(TemporalType.TIMESTAMP)
    private Date vremeDodavanja;
    @JoinColumn(name = "artikal_id", referencedColumnName = "id", insertable = false, updatable = false)
    @ManyToOne(optional = false)
    private Artikal artikal;
    @JoinColumn(name = "lista_zelja_id", referencedColumnName = "id", insertable = false, updatable = false)
    @ManyToOne(optional = false)
    private ListaZelja listaZelja;

    public ListaZeljaArtikal() {
    }

    public ListaZeljaArtikal(ListaZeljaArtikalPK listaZeljaArtikalPK) {
        this.listaZeljaArtikalPK = listaZeljaArtikalPK;
    }

    public ListaZeljaArtikal(ListaZeljaArtikalPK listaZeljaArtikalPK, Date vremeDodavanja) {
        this.listaZeljaArtikalPK = listaZeljaArtikalPK;
        this.vremeDodavanja = vremeDodavanja;
    }

    public ListaZeljaArtikal(int listaZeljaId, int artikalId) {
        this.listaZeljaArtikalPK = new ListaZeljaArtikalPK(listaZeljaId, artikalId);
    }

    public ListaZeljaArtikalPK getListaZeljaArtikalPK() {
        return listaZeljaArtikalPK;
    }

    public void setListaZeljaArtikalPK(ListaZeljaArtikalPK listaZeljaArtikalPK) {
        this.listaZeljaArtikalPK = listaZeljaArtikalPK;
    }

    public Date getVremeDodavanja() {
        return vremeDodavanja;
    }

    public void setVremeDodavanja(Date vremeDodavanja) {
        this.vremeDodavanja = vremeDodavanja;
    }

    public Artikal getArtikal() {
        return artikal;
    }

    public void setArtikal(Artikal artikal) {
        this.artikal = artikal;
    }

    public ListaZelja getListaZelja() {
        return listaZelja;
    }

    public void setListaZelja(ListaZelja listaZelja) {
        this.listaZelja = listaZelja;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (listaZeljaArtikalPK != null ? listaZeljaArtikalPK.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof ListaZeljaArtikal)) {
            return false;
        }
        ListaZeljaArtikal other = (ListaZeljaArtikal) object;
        if ((this.listaZeljaArtikalPK == null && other.listaZeljaArtikalPK != null) || (this.listaZeljaArtikalPK != null && !this.listaZeljaArtikalPK.equals(other.listaZeljaArtikalPK))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entiteti.ListaZeljaArtikal[ listaZeljaArtikalPK=" + listaZeljaArtikalPK + " ]";
    }
    
}
