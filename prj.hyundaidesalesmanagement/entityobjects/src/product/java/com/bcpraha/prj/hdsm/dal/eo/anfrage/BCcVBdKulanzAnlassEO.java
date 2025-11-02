package com.bcpraha.prj.hdsm.dal.eo.anfrage;

import com.bcpraha.common.hibernate.eo.BCcAbstractCommonEO;
import com.bcpraha.common.util.common.BCsDateUtils;
import com.bcpraha.prj.hdsm.bl.common.anfrage.BCnAnfrageTypProgramCode;
import com.bcpraha.prj.hdsm.dal.common.anfrage.BCcAnfrageTypProgramCodeEnumUserType;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgDbMetadata;
import org.hibernate.annotations.Type;

import javax.persistence.*;
import java.io.Serializable;
import java.util.Date;

/**
 * <p>
 * Title: {@link BCcVBdKulanzAnlassEO}
 * </p>
 * <p>
 * Description: Kulanz Anlass view
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author nishanth.valappil
 * @date 27.04.2023 16:33
 */
@javax.persistence.Entity
@Table(name = BCcgDbMetadata.V_BD_KULANZ_ANLASS_ENTITY.ENTITY_NAME)
public class BCcVBdKulanzAnlassEO extends BCcAbstractCommonEO implements Cloneable, Serializable {

    @Id
    @Column(name = BCcgDbMetadata.V_BD_KULANZ_ANLASS_ENTITY.ID_KULANZ_ANLASS__NAME)
    private Long idKulanzAnlass;

    @Column(name = BCcgDbMetadata.V_BD_KULANZ_ANLASS_ENTITY.TYP_BEZEICHNUNG__NAME)
    private String typBezeichnung;

    @Column(name = BCcgDbMetadata.V_BD_KULANZ_ANLASS_ENTITY.PROGRAM_CODE__NAME)
    @Type(type = BCcAnfrageTypProgramCodeEnumUserType.PATH)
    private BCnAnfrageTypProgramCode programCode;

    @Column(name = BCcgDbMetadata.V_BD_KULANZ_ANLASS_ENTITY.AKTIV__NAME)
    private Boolean aktiv;

    @Column(name = BCcgDbMetadata.V_BD_KULANZ_ANLASS_ENTITY.BEZEICHNUNG__NAME)
    private String bezeichnung;

    @Column(name = BCcgDbMetadata.V_BD_KULANZ_ANLASS_ENTITY.CREATE_DATE__NAME)
    @Temporal(value = TemporalType.DATE)
    private Date createDate;

    @Column(name = BCcgDbMetadata.V_BD_KULANZ_ANLASS_ENTITY.CREATE_USER__NAME)
    private String createUser;

    @Column(name = BCcgDbMetadata.V_BD_KULANZ_ANLASS_ENTITY.DATUM_VORBEREITET__NAME)
    @Temporal(value = TemporalType.DATE)
    private Date datumVorbereitet;

    @Column(name = BCcgDbMetadata.V_BD_KULANZ_ANLASS_ENTITY.ID_BENUTZER_ALS_VORBEREITET__NAME)
    private Long idBenutzerAlsVorbereitet;

    @Column(name = BCcgDbMetadata.V_BD_KULANZ_ANLASS_ENTITY.BENUTZER_ALS_VORBEREITET__NAME)
    private String benutzerAlsVorbereitet;

    @Column(name = BCcgDbMetadata.V_BD_KULANZ_ANLASS_ENTITY.IST_GEPRUEFT__NAME)
    private Boolean istGeprueft;

    @Column(name = BCcgDbMetadata.V_BD_KULANZ_ANLASS_ENTITY.DATUM_GEPRUEFT__NAME)
    @Temporal(value = TemporalType.DATE)
    private Date datumGeprueft;

    @Column(name = BCcgDbMetadata.V_BD_KULANZ_ANLASS_ENTITY.BENUTZER_ALS_GEPRUEFT_DURCH__NAME)
    private String benutzerAlsGeprueftDurch;

    @Column(name = BCcgDbMetadata.V_BD_KULANZ_ANLASS_ENTITY.IS_ANLASS_USED_BY_KULANZ__NAME)
    private Boolean isAnlassUsedByKulanz;

    @Column(name = BCcgDbMetadata.V_BD_KULANZ_ANLASS_ENTITY.CHANGE_DATE__NAME)
    private Date changeDate;

    @Column(name = BCcgDbMetadata.V_BD_KULANZ_ANLASS_ENTITY.ID_KULANZ_TYP__NAME)
    private Long idKulanzTyp;

    /**
     * Default constructor
     */
    public BCcVBdKulanzAnlassEO() {
    }

    /**
     * @return Business key
     */
    @Transient
    protected Object getBusinessKey() {
        return getIdKulanzAnlass();
    }
    /**
     * @return {@link BCcKulanzAnlassEO#getIdKulanzAnlass()}
     */
    public Long getIdKulanzAnlass() {
        return idKulanzAnlass;
    }

    /**
     * @return {@link BCcKulanzTypEO#getProgramCode()}
     */
    public BCnAnfrageTypProgramCode getProgramCode() {
        return programCode;
    }

    /**
     * @return {@link BCcKulanzAnlassEO#getAktiv()}
     */
    public Boolean getAktiv() {
        return aktiv;
    }

    /**
     * @return {@link BCcKulanzAnlassEO#getBezeichnung()}
     */
    public String getBezeichnung() {
        return bezeichnung;
    }

    /**
     * @return {@link BCcKulanzAnlassEO#getCreateDate()}
     */
    public Date getCreateDate() {
        return BCsDateUtils.createCopy(createDate);
    }

    /**
     * @return {@link BCcKulanzAnlassEO#getCreateUser()}
     */
    public String getCreateUser() {
        return createUser;
    }

    /**
     * @return {@link BCcKulanzAnlassEO#getDatumVorbereitet()}}
     */
    public Date getDatumVorbereitet() {
        return BCsDateUtils.createCopy(datumVorbereitet);
    }

    /**
     * @return {@link BCcKulanzAnlassEO#getBenutzerAlsVorbereitet()}
     */
    public Long getIdBenutzerAlsVorbereitet() {
        return idBenutzerAlsVorbereitet;
    }

    /**
     * @return {@link BCcKulanzAnlassEO#getBenutzerAlsVorbereitet()}
     */
    public String getBenutzerAlsVorbereitet() {
        return benutzerAlsVorbereitet;
    }

    /**
     * @return {@link BCcKulanzAnlassEO#getIstGeprueft()}
     */
    public Boolean getIstGeprueft() {
        return istGeprueft;
    }

    /**
     * @return {@link BCcKulanzAnlassEO#getDatumGeprueft()}
     */
    public Date getDatumGeprueft() {
        return BCsDateUtils.createCopy(datumGeprueft);
    }

    /**
     * @return {@link BCcKulanzAnlassEO#getBenutzerAlsGeprueftDurch()}
     */
    public String getBenutzerAlsGeprueftDurch() {
        return benutzerAlsGeprueftDurch;
    }

    /**
     * @return true if the Anlass is used at some Kulanz -> deletion is not allowed
     */
    public Boolean getIsAnlassUsedByKulanz() {
        return isAnlassUsedByKulanz;
    }

    /**
     * @return the changeDate
     */
    public Date getChangeDate() {
        return changeDate;
    }

    /**
     * @return typ bezeichnung
     */
    public String getTypBezeichnung() {
        return typBezeichnung;
    }

    /**
     * @return the idKulanzTyp
     */
    public Long getIdKulanzTyp() {
        return idKulanzTyp;
    }
}

