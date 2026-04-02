/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entiteti;

import java.io.Serializable;
import java.util.List;
import javax.persistence.Basic;
import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.Lob;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

/**
 *
 * @author gs230030
 */
@Entity
@Table(name = "artikal")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "Artikal.findAll", query = "SELECT a FROM Artikal a"),
    @NamedQuery(name = "Artikal.findById", query = "SELECT a FROM Artikal a WHERE a.id = :id"),
    @NamedQuery(name = "Artikal.findByNaziv", query = "SELECT a FROM Artikal a WHERE a.naziv = :naziv"),
    @NamedQuery(name = "Artikal.findByCena", query = "SELECT a FROM Artikal a WHERE a.cena = :cena"),
    @NamedQuery(name = "Artikal.findByPopust", query = "SELECT a FROM Artikal a WHERE a.popust = :popust")})
public class Artikal implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Integer id;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 200)
    @Column(name = "naziv")
    private String naziv;
    @Lob
    @Size(max = 65535)
    @Column(name = "opis")
    private String opis;
    @Basic(optional = false)
    @NotNull
    @Column(name = "cena")
    private double cena;
    @Basic(optional = false)
    @NotNull
    @Column(name = "popust")
    private double popust;
    @JoinColumn(name = "kategorija_id", referencedColumnName = "id")
    @ManyToOne
    private Kategorija kategorijaId;
    @JoinColumn(name = "prodavac_id", referencedColumnName = "id")
    @ManyToOne(optional = false)
    private Korisnik prodavacId;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "artikalId")
    private List<StavkaKorpe> stavkaKorpeList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "artikal")
    private List<ListaZeljaArtikal> listaZeljaArtikalList;

    public Artikal() {
    }

    public Artikal(Integer id) {
        this.id = id;
    }

    public Artikal(Integer id, String naziv, double cena, double popust) {
        this.id = id;
        this.naziv = naziv;
        this.cena = cena;
        this.popust = popust;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNaziv() {
        return naziv;
    }

    public void setNaziv(String naziv) {
        this.naziv = naziv;
    }

    public String getOpis() {
        return opis;
    }

    public void setOpis(String opis) {
        this.opis = opis;
    }

    public double getCena() {
        return cena;
    }

    public void setCena(double cena) {
        this.cena = cena;
    }

    public double getPopust() {
        return popust;
    }

    public void setPopust(double popust) {
        this.popust = popust;
    }

    public Kategorija getKategorijaId() {
        return kategorijaId;
    }

    public void setKategorijaId(Kategorija kategorijaId) {
        this.kategorijaId = kategorijaId;
    }

    public Korisnik getProdavacId() {
        return prodavacId;
    }

    public void setProdavacId(Korisnik prodavacId) {
        this.prodavacId = prodavacId;
    }

    @XmlTransient
    public List<StavkaKorpe> getStavkaKorpeList() {
        return stavkaKorpeList;
    }

    public void setStavkaKorpeList(List<StavkaKorpe> stavkaKorpeList) {
        this.stavkaKorpeList = stavkaKorpeList;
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
        if (!(object instanceof Artikal)) {
            return false;
        }
        Artikal other = (Artikal) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entiteti.Artikal[ id=" + id + " ]";
    }
    
}
