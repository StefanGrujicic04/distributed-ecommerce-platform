/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entiteti;

import java.io.Serializable;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author gs230030
 */
@Entity
@Table(name = "stavka_narudzbine")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "StavkaNarudzbine.findAll", query = "SELECT s FROM StavkaNarudzbine s"),
    @NamedQuery(name = "StavkaNarudzbine.findById", query = "SELECT s FROM StavkaNarudzbine s WHERE s.id = :id"),
    @NamedQuery(name = "StavkaNarudzbine.findByArtikalId", query = "SELECT s FROM StavkaNarudzbine s WHERE s.artikalId = :artikalId"),
    @NamedQuery(name = "StavkaNarudzbine.findByNazivArtikla", query = "SELECT s FROM StavkaNarudzbine s WHERE s.nazivArtikla = :nazivArtikla"),
    @NamedQuery(name = "StavkaNarudzbine.findByKolicina", query = "SELECT s FROM StavkaNarudzbine s WHERE s.kolicina = :kolicina"),
    @NamedQuery(name = "StavkaNarudzbine.findByJedinicnaCena", query = "SELECT s FROM StavkaNarudzbine s WHERE s.jedinicnaCena = :jedinicnaCena")})
public class StavkaNarudzbine implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Integer id;
    @Basic(optional = false)
    @NotNull
    @Column(name = "artikal_id")
    private int artikalId;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 200)
    @Column(name = "naziv_artikla")
    private String nazivArtikla;
    @Basic(optional = false)
    @NotNull
    @Column(name = "kolicina")
    private int kolicina;
    @Basic(optional = false)
    @NotNull
    @Column(name = "jedinicna_cena")
    private double jedinicnaCena;
    @JoinColumn(name = "prodavac_id", referencedColumnName = "id")
    @ManyToOne(optional = false)
    private Korisnik prodavacId;
    @JoinColumn(name = "narudzbina_id", referencedColumnName = "id")
    @ManyToOne(optional = false)
    private Narudzbina narudzbinaId;

    public StavkaNarudzbine() {
    }

    public StavkaNarudzbine(Integer id) {
        this.id = id;
    }

    public StavkaNarudzbine(Integer id, int artikalId, String nazivArtikla, int kolicina, double jedinicnaCena) {
        this.id = id;
        this.artikalId = artikalId;
        this.nazivArtikla = nazivArtikla;
        this.kolicina = kolicina;
        this.jedinicnaCena = jedinicnaCena;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public int getArtikalId() {
        return artikalId;
    }

    public void setArtikalId(int artikalId) {
        this.artikalId = artikalId;
    }

    public String getNazivArtikla() {
        return nazivArtikla;
    }

    public void setNazivArtikla(String nazivArtikla) {
        this.nazivArtikla = nazivArtikla;
    }

    public int getKolicina() {
        return kolicina;
    }

    public void setKolicina(int kolicina) {
        this.kolicina = kolicina;
    }

    public double getJedinicnaCena() {
        return jedinicnaCena;
    }

    public void setJedinicnaCena(double jedinicnaCena) {
        this.jedinicnaCena = jedinicnaCena;
    }

    public Korisnik getProdavacId() {
        return prodavacId;
    }

    public void setProdavacId(Korisnik prodavacId) {
        this.prodavacId = prodavacId;
    }

    public Narudzbina getNarudzbinaId() {
        return narudzbinaId;
    }

    public void setNarudzbinaId(Narudzbina narudzbinaId) {
        this.narudzbinaId = narudzbinaId;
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
        if (!(object instanceof StavkaNarudzbine)) {
            return false;
        }
        StavkaNarudzbine other = (StavkaNarudzbine) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entiteti.StavkaNarudzbine[ id=" + id + " ]";
    }
    
}
