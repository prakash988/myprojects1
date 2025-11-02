package com.bcpraha.prj.hdsm.dal.eo.anfrage;

import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.hdsm.bl.common.anfrage.BCnAnfrageAnlassLoesungTyp;
import com.bcpraha.prj.hdsm.dal.common.anfrage.BCcAnfrageAnlassLoesungTypEnumUserType;
import com.bcpraha.prj.hdsm.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgDbMetadata;
import org.hibernate.annotations.Type;

import javax.persistence.*;
import javax.validation.constraints.Size;
import java.io.Serializable;

/**
 * <p>
 * Title: {@link BCcKulanzAnlassLoesungEO}
 * </p>
 * <p>
 * Description: Kulanz Anlass Loesung
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author nishanth.valappil
 * @date 26.04.2023 11:36
 */
@javax.persistence.Entity
@Table(name = BCcgDbMetadata.KULANZ_ANLASS_LOESUNG_ENTITY.ENTITY_NAME)
public class BCcKulanzAnlassLoesungEO extends BCcCommonPersistentEO implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = BCcgDbMetadata.KULANZ_ANLASS_LOESUNG_ENTITY.ID_KULANZ_ANLASS_LOESUNG__NAME,unique = true)
    private Long idKulanzAnlassLoesung;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = BCcgDbMetadata.KULANZ_ANLASS_LOESUNG_ENTITY.ID_KULANZ_ANLASS__NAME)
    @Nullable(value = BCcgDbMetadata.KULANZ_ANLASS_LOESUNG_ENTITY.ID_KULANZ_ANLASS__NULLABLE)
    private BCcKulanzAnlassEO kulanzAnlass;

    @Column(name = BCcgDbMetadata.KULANZ_ANLASS_LOESUNG_ENTITY.BEZEICHNUNG__NAME)
    @Nullable(value = BCcgDbMetadata.KULANZ_ANLASS_LOESUNG_ENTITY.BEZEICHNUNG__NULLABLE)
    @Size(max = BCcgDbMetadata.KULANZ_ANLASS_LOESUNG_ENTITY.BEZEICHNUNG__LENGTH)
    private String bezeichnung;

    @Column(name = BCcgDbMetadata.KULANZ_ANLASS_LOESUNG_ENTITY.BESCHREIBUNG__NAME)
    @Nullable(value = BCcgDbMetadata.KULANZ_ANLASS_LOESUNG_ENTITY.BESCHREIBUNG__NULLABLE)
    @Size(max = BCcgDbMetadata.KULANZ_ANLASS_LOESUNG_ENTITY.BESCHREIBUNG__LENGTH)
    private String beschreibung;

    @Column(name = BCcgDbMetadata.KULANZ_ANLASS_LOESUNG_ENTITY.IST_DEFAULT__NAME)
    @Nullable(value = BCcgDbMetadata.KULANZ_ANLASS_LOESUNG_ENTITY.IST_DEFAULT__NULLABLE)
    private Boolean istDefault;

    @Column(name = BCcgDbMetadata.KULANZ_ANLASS_LOESUNG_ENTITY.IST_SONSTIGE_LOESUNG__NAME)
    @Nullable(value = BCcgDbMetadata.KULANZ_ANLASS_LOESUNG_ENTITY.IST_SONSTIGE_LOESUNG__NULLABLE)
    private Boolean istSonstigeLoesung;

    @Column(name = BCcgDbMetadata.KULANZ_ANLASS_LOESUNG_ENTITY.AKTIV__NAME)
    @Nullable(value = BCcgDbMetadata.KULANZ_ANLASS_LOESUNG_ENTITY.AKTIV__NULLABLE)
    private Boolean aktiv;

    @Column(name = BCcgDbMetadata.KULANZ_ANLASS_LOESUNG_ENTITY.TYP__NAME)
    @Nullable(value = BCcgDbMetadata.KULANZ_ANLASS_LOESUNG_ENTITY.TYP__NULLABLE)
    @Type(type = BCcAnfrageAnlassLoesungTypEnumUserType.PATH)
    private BCnAnfrageAnlassLoesungTyp typ;

    public BCcKulanzAnlassLoesungEO() {
    }

    @Override
    protected Object getBusinessKey() {
        return this.getIdKulanzAnlassLoesung();
    }

    /**
     * @return the idKulanzAnlassLoesung
     */
    public Long getIdKulanzAnlassLoesung() {
        return idKulanzAnlassLoesung;
    }

    /**
     * @return the kulanzAnlass
     */
    public BCcKulanzAnlassEO getKulanzAnlass() {
        return kulanzAnlass;
    }

    /**
     * @param kulanzAnlass the kulanzAnlass
     */
    public void setKulanzAnlass(BCcKulanzAnlassEO kulanzAnlass) {
        this.kulanzAnlass = kulanzAnlass;
    }

    /**
     * @return the bezeichnung
     */
    public String getBezeichnung() {
        return bezeichnung;
    }

    /**
     * @param bezeichnung the bezeichnung
     */
    public void setBezeichnung(String bezeichnung) {
        this.bezeichnung = bezeichnung;
    }

    /**
     * @return the beschreibung
     */
    public String getBeschreibung() {
        return beschreibung;
    }

    /**
     * @param beschreibung the beschreibung
     */
    public void setBeschreibung(String beschreibung) {
        this.beschreibung = beschreibung;
    }

    /**
     * @return the istDefault
     */
    public Boolean getIstDefault() {
        return istDefault;
    }

    /**
     * @param istDefault the istDefault
     */
    public void setIstDefault(Boolean istDefault) {
        this.istDefault = istDefault;
    }

    /**
     * @return the istSonstigeLoesung
     */
    public Boolean getIstSonstigeLoesung() {
        return istSonstigeLoesung;
    }

    /**
     * @param istSonstigeLoesung the istSonstigeLoesung
     */
    public void setIstSonstigeLoesung(Boolean istSonstigeLoesung) {
        this.istSonstigeLoesung = istSonstigeLoesung;
    }

    /**
     * @return the aktiv
     */
    public Boolean getAktiv() {
        return aktiv;
    }

    /**
     * @param aktiv the aktiv
     */
    public void setAktiv(Boolean aktiv) {
        this.aktiv = aktiv;
    }

    /**
     * @return the typ
     */
    public BCnAnfrageAnlassLoesungTyp getTyp() {
        return typ;
    }

    /**
     * @param typ the typ
     */
    public void setTyp(BCnAnfrageAnlassLoesungTyp typ) {
        this.typ = typ;
    }
}
