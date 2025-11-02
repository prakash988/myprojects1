package com.bcpraha.prj.hdsm.dal.eo.anfrage;

import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.hibernate.eo.BCcAbstractCommonEO;
import com.bcpraha.prj.hdsm.bl.common.anfrage.BCnAnfrageTypProgramCode;
import com.bcpraha.prj.hdsm.dal.common.anfrage.BCcAnfrageTypProgramCodeEnumUserType;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgDbMetadata;
import org.hibernate.annotations.Type;

import javax.persistence.*;
import javax.validation.constraints.Size;

/**
 * <p>
 * Title: {@link BCcKulanzTypEO}
 * </p>
 * <p>
 * Description: Kulanz typ entity
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author nishanth.valappil
 * @date 26.04.2023 11:11
 */
@javax.persistence.Entity
@Table(name = BCcgDbMetadata.KULANZ_TYP_ENTITY.ENTITY_NAME)
public class BCcKulanzTypEO extends BCcAbstractCommonEO {

    @Id
    @Column(name = BCcgDbMetadata.KULANZ_TYP_ENTITY.ID_KULANZ_TYP__NAME)
    @Nullable(value = BCcgDbMetadata.KULANZ_TYP_ENTITY.ID_KULANZ_TYP__NULLABLE)
    private Long idKulanzTyp;

    @Column(name = BCcgDbMetadata.KULANZ_TYP_ENTITY.BEZEICHNUNG__NAME)
    @Nullable(value = BCcgDbMetadata.KULANZ_TYP_ENTITY.BEZEICHNUNG__NULLABLE)
    @Size(max = BCcgDbMetadata.KULANZ_TYP_ENTITY.BEZEICHNUNG__LENGTH)
    private String bezeichnung;

    @Column(name = BCcgDbMetadata.KULANZ_TYP_ENTITY.PROGRAM_CODE__NAME)
    @Nullable(value = BCcgDbMetadata.KULANZ_TYP_ENTITY.PROGRAM_CODE__NULLABLE)
    @Type(type = BCcAnfrageTypProgramCodeEnumUserType.PATH)
    private BCnAnfrageTypProgramCode programCode;

//    @OneToMany(mappedBy = BCcgDbMetadata.KULANZ_ANLASS.KULANZ_TYP, orphanRemoval = true, fetch = FetchType.LAZY)
//    @Cascade({
//            org.hibernate.annotations.CascadeType.SAVE_UPDATE
//    })
//    private List<BCcKulanzAnlassEO> kulanzAnlassList = new ArrayList<BCcKulanzAnlassEO>();

    /**
     * The default constructor
     */
    public BCcKulanzTypEO() {}

    @Override
    protected Object getBusinessKey() {
        return getIdKulanzTyp();
    }

    /**
     * @return the idKulanzTyp
     */
    public Long getIdKulanzTyp() {
        return idKulanzTyp;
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
     * @return the programCode
     */
    public BCnAnfrageTypProgramCode getProgramCode() {
        return programCode;
    }

    /**
     * @param programCode the programCode
     */
    public void setProgramCode(BCnAnfrageTypProgramCode programCode) {
        this.programCode = programCode;
    }
}
