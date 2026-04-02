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
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author gs230030
 */
@Entity
@Table(name = "stavka_korpe")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "StavkaKorpe.findAll", query = "SELECT s FROM StavkaKorpe s"),
    @NamedQuery(name = "StavkaKorpe.findById", query = "SELECT s FROM StavkaKorpe s WHERE s.id = :id"),
    @NamedQuery(name = "StavkaKorpe.findByKolicina", query = "SELECT s FROM StavkaKorpe s WHERE s.kolicina = :kolicina")})
public class StavkaKorpe implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Integer id;
    @Basic(optional = false)
    @NotNull
    @Column(name = "kolicina")
    private int kolicina;
    @JoinColumn(name = "artikal_id", referencedColumnName = "id")
    @ManyToOne(optional = false)
    private Artikal artikalId;
    @JoinColumn(name = "korpa_id", referencedColumnName = "id")
    @ManyToOne(optional = false)
    private Korpa korpaId;

    public StavkaKorpe() {
    }

    public StavkaKorpe(Integer id) {
        this.id = id;
    }

    public StavkaKorpe(Integer id, int kolicina) {
        this.id = id;
        this.kolicina = kolicina;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public int getKolicina() {
        return kolicina;
    }

    public void setKolicina(int kolicina) {
        this.kolicina = kolicina;
    }

    public Artikal getArtikalId() {
        return artikalId;
    }

    public void setArtikalId(Artikal artikalId) {
        this.artikalId = artikalId;
    }

    public Korpa getKorpaId() {
        return korpaId;
    }

    public void setKorpaId(Korpa korpaId) {
        this.korpaId = korpaId;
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
        if (!(object instanceof StavkaKorpe)) {
            return false;
        }
        StavkaKorpe other = (StavkaKorpe) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entiteti.StavkaKorpe[ id=" + id + " ]";
    }
    
}
