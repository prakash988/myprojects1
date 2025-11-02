package com.bcpraha.prj.hdsm.dal.eo.anfrage;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.hdsm.bl.common.common.BCnAdminInternAllClassification;
import com.bcpraha.prj.hdsm.dal.common.common.BCcHyundaiInternAllClassificationEnumUserType;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcBenutzerEO;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcRolleEO;
import com.bcpraha.prj.hdsm.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgDbMetadata;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgEOMetadata;
import org.hibernate.annotations.Cascade;
import org.hibernate.annotations.Type;
import javax.persistence.*;
import javax.validation.constraints.Size;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * <p>
 * Title: {@link BCcKulanzAnlassEO}
 * </p>
 * <p>
 * Description: Anfrage Anlass /Kulanz Anlass entity
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author nishanth.valappil
 * @date 26.04.2023 10:18
 */
@javax.persistence.Entity
@Table(name = BCcgDbMetadata.KULANZ_ANLASS_ENTITY.ENTITY_NAME)
public class BCcKulanzAnlassEO extends BCcCommonPersistentEO implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = BCcgDbMetadata.KULANZ_ANLASS_ENTITY.ID_KULANZ_ANLASS__NAME, unique = true)
    private Long idKulanzAnlass;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = BCcgDbMetadata.KULANZ_ANLASS_ENTITY.ID_KULANZ_TYP__NAME)
    @Nullable(value = BCcgDbMetadata.KULANZ_ANLASS_ENTITY.ID_KULANZ_TYP__NULLABLE)
    private BCcKulanzTypEO kulanzTyp;


    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = BCcgDbMetadata.KULANZ_ANLASS_ENTITY.ID_BENUTZER_GRP_ALS_ZUST_FREIG__NAME)
    @Nullable(value = BCcgDbMetadata.KULANZ_ANLASS_ENTITY.ID_BENUTZER_GRP_ALS_ZUST_FREIG__NULLABLE)
    private BCcRolleEO benutzerGrpAlsZustFreig;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = BCcgDbMetadata.KULANZ_ANLASS_ENTITY.ID_BENUTZER_GRP_ALS_ZUST_DT__NAME)
    @Nullable(value = BCcgDbMetadata.KULANZ_ANLASS_ENTITY.ID_BENUTZER_GRP_ALS_ZUST_DT__NULLABLE)
    private BCcRolleEO benutzerGrpAlsZustDefault;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = BCcgDbMetadata.KULANZ_ANLASS_ENTITY.ID_BENUTZER_ALS_VORBEREITET__NAME)
    @Nullable(value = BCcgDbMetadata.KULANZ_ANLASS_ENTITY.ID_BENUTZER_ALS_VORBEREITET__NULLABLE)
    private BCcBenutzerEO benutzerAlsVorbereitet;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = BCcgDbMetadata.KULANZ_ANLASS_ENTITY.ID_BENUTZER_ALS_GEPRUEFT_DURCH__NAME)
    @Nullable(value = BCcgDbMetadata.KULANZ_ANLASS_ENTITY.ID_BENUTZER_ALS_GEPRUEFT_DURCH__NULLABLE)
    private BCcBenutzerEO benutzerAlsGeprueftDurch;

    @Column(name = BCcgDbMetadata.KULANZ_ANLASS_ENTITY.BEZEICHNUNG__NAME)
    @Nullable(value = BCcgDbMetadata.KULANZ_ANLASS_ENTITY.BEZEICHNUNG__NULLABLE)
    @Size(max = BCcgDbMetadata.KULANZ_ANLASS_ENTITY.BEZEICHNUNG__LENGTH)
    private String bezeichnung;

    @Column(name = BCcgDbMetadata.KULANZ_ANLASS_ENTITY.AKTIV__NAME)
    @Nullable(value = BCcgDbMetadata.KULANZ_ANLASS_ENTITY.AKTIV__NULLABLE)
    private Boolean aktiv;

    @Column(name = BCcgDbMetadata.KULANZ_ANLASS_ENTITY.IST_GEPRUEFT__NAME)
    @Nullable(value = BCcgDbMetadata.KULANZ_ANLASS_ENTITY.IST_GEPRUEFT__NULLABLE)
    private Boolean istGeprueft;

    @Column(name = BCcgDbMetadata.KULANZ_ANLASS_ENTITY.DATUM_VORBEREITET__NAME)
    @Nullable(value = BCcgDbMetadata.KULANZ_ANLASS_ENTITY.DATUM_VORBEREITET__NULLABLE)
    private Date datumVorbereitet;

    @Column(name = BCcgDbMetadata.KULANZ_ANLASS_ENTITY.DATUM_GEPRUEFT__NAME)
    @Nullable(value = BCcgDbMetadata.KULANZ_ANLASS_ENTITY.DATUM_GEPRUEFT__NULLABLE)
    private Date datumGeprueft;

    @Column(name = BCcgDbMetadata.KULANZ_ANLASS_ENTITY.IST_DEFAULT_FUER_HDL__NAME)
    @Nullable(value = BCcgDbMetadata.KULANZ_ANLASS_ENTITY.IST_DEFAULT_FUER_HDL__NULLABLE)
    private Boolean istDefaultFuerHdl;

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(name = BCcgDbMetadata.KULANZ_ANLASS_EINZELFREIG_ENTITY.ENTITY_NAME, joinColumns = @JoinColumn(name = BCcgDbMetadata.KULANZ_ANLASS_EINZELFREIG_ENTITY.ID_KULANZ_ANLASS__NAME), inverseJoinColumns = @JoinColumn(name = BCcgDbMetadata.KULANZ_ANLASS_EINZELFREIG_ENTITY.ID_ROLLE__NAME))
    @Nullable(value = BCcgDbMetadata.KULANZ_ANLASS_EINZELFREIG_ENTITY.ID_KULANZ_ANLASS__NULLABLE)
    private List<BCcRolleEO> kulanzAnlassEinzelfreigabeList = new ArrayList<>();

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(name = BCcgDbMetadata.KULANZ_ANLASS_ERSTELLUNG_ENTITY.ENTITY_NAME, joinColumns = @JoinColumn(name = BCcgDbMetadata.KULANZ_ANLASS_ERSTELLUNG_ENTITY.ID_KULANZ_ANLASS__NAME), inverseJoinColumns = @JoinColumn(name = BCcgDbMetadata.KULANZ_ANLASS_ERSTELLUNG_ENTITY.ID_ROLLE__NAME))
    @Nullable(value = BCcgDbMetadata.KULANZ_ANLASS_ERSTELLUNG_ENTITY.ID_KULANZ_ANLASS__NULLABLE)
    private List<BCcRolleEO> kulanzAnlassErstellungList = new ArrayList<>();

    @Column(name = BCcgDbMetadata.KULANZ_ANLASS_ENTITY.WER_KANN_SEHEN__NAME)
    @Nullable(value = BCcgDbMetadata.KULANZ_ANLASS_ENTITY.WER_KANN_SEHEN__NULLABLE)
    @Type(type = BCcHyundaiInternAllClassificationEnumUserType.PATH)
    private BCnAdminInternAllClassification werKannSehen;

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(name = BCcgDbMetadata.KULANZ_ANLASS_BEARBEITUNG_ENTITY.ENTITY_NAME, joinColumns = @JoinColumn(name = BCcgDbMetadata.KULANZ_ANLASS_BEARBEITUNG_ENTITY.ID_KULANZ_ANLASS__NAME), inverseJoinColumns = @JoinColumn(name = BCcgDbMetadata.KULANZ_ANLASS_BEARBEITUNG_ENTITY.ID_ROLLE__NAME))
    @Nullable(value = BCcgDbMetadata.KULANZ_ANLASS_BEARBEITUNG_ENTITY.ID_KULANZ_ANLASS__NULLABLE)
    private List<BCcRolleEO> kulanzAnlassBearbeitungList = new ArrayList<>();


    @OneToMany(fetch = FetchType.LAZY, orphanRemoval = true, mappedBy = BCcgEOMetadata.KULANZ_ANLASS_LOESUNG_EO.KULANZ_ANLASS)
    @Cascade({
            org.hibernate.annotations.CascadeType.SAVE_UPDATE
    })
    private List<BCcKulanzAnlassLoesungEO> kulanzAnlassLoesungList = new ArrayList<>();


    /**
     * Default constructor
     */
    public BCcKulanzAnlassEO() {
    }

    @Override
    protected Object getBusinessKey() {
        return this.getIdKulanzAnlass();
    }

    /**
     * @return the idKulanzAnlass
     */
    public Long getIdKulanzAnlass() {
        return idKulanzAnlass;
    }

    /**
     * @return the kulanzTyp
     */
    public BCcKulanzTypEO getKulanzTyp() {
        return kulanzTyp;
    }

    /**
     * @param kulanzTyp the kulanzTyp
     */
    public void setKulanzTyp(BCcKulanzTypEO kulanzTyp) {
        this.kulanzTyp = kulanzTyp;
    }

    /**
     * @return the benutzerGrpAlsZustFreig
     */
    public BCcRolleEO getBenutzerGrpAlsZustFreig() {
        return benutzerGrpAlsZustFreig;
    }

    /**
     * @param benutzerGrpAlsZustFreig the benutzerGrpAlsZustFreig
     */
    public void setBenutzerGrpAlsZustFreig(BCcRolleEO benutzerGrpAlsZustFreig) {
        this.benutzerGrpAlsZustFreig = benutzerGrpAlsZustFreig;
    }

    /**
     * @return the benutzerGrpAlsZustDefault
     */
    public BCcRolleEO getBenutzerGrpAlsZustDefault() {
        return benutzerGrpAlsZustDefault;
    }

    /**
     * @param benutzerGrpAlsZustDefault the benutzerGrpAlsZustDefault
     */
    public void setBenutzerGrpAlsZustDefault(BCcRolleEO benutzerGrpAlsZustDefault) {
        this.benutzerGrpAlsZustDefault = benutzerGrpAlsZustDefault;
    }

    /**
     * @return the benutzerAlsVorbereitet
     */
    public BCcBenutzerEO getBenutzerAlsVorbereitet() {
        return benutzerAlsVorbereitet;
    }

    /**
     * @param benutzerAlsVorbereitet the benutzerAlsVorbereitet
     */
    public void setBenutzerAlsVorbereitet(BCcBenutzerEO benutzerAlsVorbereitet) {
        this.benutzerAlsVorbereitet = benutzerAlsVorbereitet;
    }

    /**
     * @return the benutzerAlsGeprueftDurch
     */
    public BCcBenutzerEO getBenutzerAlsGeprueftDurch() {
        return benutzerAlsGeprueftDurch;
    }

    /**
     * @param benutzerAlsGeprueftDurch the benutzerAlsGeprueftDurch
     */
    public void setBenutzerAlsGeprueftDurch(BCcBenutzerEO benutzerAlsGeprueftDurch) {
        this.benutzerAlsGeprueftDurch = benutzerAlsGeprueftDurch;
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
     * @return the istGeprueft
     */
    public Boolean getIstGeprueft() {
        return istGeprueft;
    }

    /**
     * @param istGeprueft the istGeprueft
     */
    public void setIstGeprueft(Boolean istGeprueft) {
        this.istGeprueft = istGeprueft;
    }

    /**
     * @return the datumVorbereitet
     */
    public Date getDatumVorbereitet() {
        return datumVorbereitet;
    }

    /**
     * @param datumVorbereitet the datumVorbereitet
     */
    public void setDatumVorbereitet(Date datumVorbereitet) {
        this.datumVorbereitet = datumVorbereitet;
    }

    /**
     * @return the datumGeprueft
     */
    public Date getDatumGeprueft() {
        return datumGeprueft;
    }

    /**
     * @param datumGeprueft the datumGeprueft
     */
    public void setDatumGeprueft(Date datumGeprueft) {
        this.datumGeprueft = datumGeprueft;
    }

    /**
     * @return the istDefaultFuerHdl
     */
    public Boolean getIstDefaultFuerHdl() {
        return istDefaultFuerHdl;
    }

    /**
     * @param istDefaultFuerHdl the istDefaultFuerHdl
     */
    public void setIstDefaultFuerHdl(Boolean istDefaultFuerHdl) {
        this.istDefaultFuerHdl = istDefaultFuerHdl;
    }

    /**
     * @return the kulanzAnlassEinzelfreigabeList
     */
    public List<BCcRolleEO> getKulanzAnlassEinzelfreigabeList() {
        return kulanzAnlassEinzelfreigabeList;
    }

    /**
     * @param kulanzAnlassEinzelfreigabeList the kulanzAnlassEinzelfreigabeList
     */
    public void setKulanzAnlassEinzelfreigabeList(List<BCcRolleEO> kulanzAnlassEinzelfreigabeList) {
        this.kulanzAnlassEinzelfreigabeList = kulanzAnlassEinzelfreigabeList;
    }

    /**
     * @return the kulanzAnlassErstellungList
     */
    public List<BCcRolleEO> getKulanzAnlassErstellungList() {
        return kulanzAnlassErstellungList;
    }

    /**
     * @param kulanzAnlassErstellungList the kulanzAnlassErstellungList
     */
    public void setKulanzAnlassErstellungList(List<BCcRolleEO> kulanzAnlassErstellungList) {
        this.kulanzAnlassErstellungList = kulanzAnlassErstellungList;
    }

    /**
     * @return the kulanzAnlassBearbeitungList
     */
    public List<BCcRolleEO> getKulanzAnlassBearbeitungList() {
        return kulanzAnlassBearbeitungList;
    }

    /**
     * @param kulanzAnlassBearbeitungList the kulanzAnlassBearbeitungList
     */
    public void setKulanzAnlassBearbeitungList(List<BCcRolleEO> kulanzAnlassBearbeitungList) {
        this.kulanzAnlassBearbeitungList = kulanzAnlassBearbeitungList;
    }

    /**
     * @return the notice is visible for:
     * 		<p>
     * 		'I' - Intern
     * 		</p>
     * 		<p>
     * 		'A' - all users
     * 		</p>
     */
    public BCnAdminInternAllClassification getWerKannSehen() {
        return this.werKannSehen;
    }


    /**
     * @return A date when a user filled the Entscheidung. If a VKF-user defines a new Kulanz, defines
     *         user groups that have to confirm the Kulanz an let the state of their decision
     *         EINZELFREIGABE="U" (undefined) then the field DATUM_ERFASST_AM is empty. But since
     *         somebody changes for the first time the value of the field EINZELFREIGABE the field
     *         DATUM_ERFASST_AM will be filled and will be actualized at each change of the field
     *         EINZELFREIGABE (incl. the case when somebody sets the state back to EINZELFREIGABE="U"
     *         (undefined)).
     */
    public void setWerKannSehen(BCnAdminInternAllClassification werKannSehen) {
        this.werKannSehen = werKannSehen;
    }

    /**
     * @return the kulanzAnlassLoesungList
     */
    public List<BCcKulanzAnlassLoesungEO> getKulanzAnlassLoesungList() {
        return kulanzAnlassLoesungList;
    }
}
