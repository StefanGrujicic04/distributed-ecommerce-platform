/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entiteti;

import java.io.Serializable;
import java.util.Date;
import java.util.List;
import javax.persistence.Basic;
import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.validation.constraints.NotNull;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

/**
 *
 * @author gs230030
 */
@Entity
@Table(name = "lista_zelja")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "ListaZelja.findAll", query = "SELECT l FROM ListaZelja l"),
    @NamedQuery(name = "ListaZelja.findById", query = "SELECT l FROM ListaZelja l WHERE l.id = :id"),
    @NamedQuery(name = "ListaZelja.findByDatumKreiranja", query = "SELECT l FROM ListaZelja l WHERE l.datumKreiranja = :datumKreiranja")})
public class ListaZelja implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Integer id;
    @Basic(optional = false)
    @NotNull
    @Column(name = "datum_kreiranja")
    @Temporal(TemporalType.DATE)
    private Date datumKreiranja;
    @JoinColumn(name = "korisnik_id", referencedColumnName = "id")
    @OneToOne(optional = false)
    private Korisnik korisnikId;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "listaZelja")
    private List<ListaZeljaArtikal> listaZeljaArtikalList;

    public ListaZelja() {
    }

    public ListaZelja(Integer id) {
        this.id = id;
    }

    public ListaZelja(Integer id, Date datumKreiranja) {
        this.id = id;
        this.datumKreiranja = datumKreiranja;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Date getDatumKreiranja() {
        return datumKreiranja;
    }

    public void setDatumKreiranja(Date datumKreiranja) {
        this.datumKreiranja = datumKreiranja;
    }

    public Korisnik getKorisnikId() {
        return korisnikId;
    }

    public void setKorisnikId(Korisnik korisnikId) {
        this.korisnikId = korisnikId;
    }

    @XmlTransient
    public List<ListaZeljaArtikal> getListaZeljaArtikalList() {
        return listaZeljaArtikalList;
    }

    public void setListaZeljaArtikalList(List<ListaZeljaArtikal> listaZeljaArtikalList) {
        this.listaZeljaArtikalList = listaZeljaArtikalList;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (id != null ? id.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof ListaZelja)) {
            return false;
        }
        ListaZelja other = (ListaZelja) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entiteti.ListaZelja[ id=" + id + " ]";
    }
    
}
