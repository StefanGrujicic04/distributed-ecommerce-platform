/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entiteti;

import java.io.Serializable;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Embeddable;
import javax.validation.constraints.NotNull;

/**
 *
 * @author gs230030
 */
@Embeddable
public class ListaZeljaArtikalPK implements Serializable {

    @Basic(optional = false)
    @NotNull
    @Column(name = "lista_zelja_id")
    private int listaZeljaId;
    @Basic(optional = false)
    @NotNull
    @Column(name = "artikal_id")
    private int artikalId;

    public ListaZeljaArtikalPK() {
    }

    public ListaZeljaArtikalPK(int listaZeljaId, int artikalId) {
        this.listaZeljaId = listaZeljaId;
        this.artikalId = artikalId;
    }

    public int getListaZeljaId() {
        return listaZeljaId;
    }

    public void setListaZeljaId(int listaZeljaId) {
        this.listaZeljaId = listaZeljaId;
    }

    public int getArtikalId() {
        return artikalId;
    }

    public void setArtikalId(int artikalId) {
        this.artikalId = artikalId;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (int) listaZeljaId;
        hash += (int) artikalId;
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof ListaZeljaArtikalPK)) {
            return false;
        }
        ListaZeljaArtikalPK other = (ListaZeljaArtikalPK) object;
        if (this.listaZeljaId != other.listaZeljaId) {
            return false;
        }
        if (this.artikalId != other.artikalId) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entiteti.ListaZeljaArtikalPK[ listaZeljaId=" + listaZeljaId + ", artikalId=" + artikalId + " ]";
    }
    
}
