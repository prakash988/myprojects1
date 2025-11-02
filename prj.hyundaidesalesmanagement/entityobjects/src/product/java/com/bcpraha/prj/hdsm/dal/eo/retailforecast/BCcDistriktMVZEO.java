package com.bcpraha.prj.hdsm.dal.eo.retailforecast;

import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.hdsm.bl.common.retailforecast.BCnRFLimitZielTyp;
import com.bcpraha.prj.hdsm.dal.common.retailforecast.BCcRFLimitZielTypEnumUserType;
import com.bcpraha.prj.hdsm.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgDbMetadata;
import org.hibernate.annotations.Type;

import javax.persistence.*;
import java.io.Serializable;

@Entity
@Table(name = BCcgDbMetadata.DISTRIKT_MVZ_ENTITY.ENTITY_NAME)
public class BCcDistriktMVZEO extends BCcCommonPersistentEO implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = BCcgDbMetadata.DISTRIKT_MVZ_ENTITY.ID_DISTRIKT_MVZ__NAME, unique = true)
    private Long idDistriktMVZ;

    @Nullable(BCcgDbMetadata.DISTRIKT_MVZ_ENTITY.ID_DISTRIKT__NULLABLE)
    @Column(name = BCcgDbMetadata.DISTRIKT_MVZ_ENTITY.ID_DISTRIKT__NAME)
    private Long idDistrikt;

    @Nullable(value = BCcgDbMetadata.DISTRIKT_MVZ_ENTITY.JAHR__NULLABLE)
    @Column(name = BCcgDbMetadata.DISTRIKT_MVZ_ENTITY.JAHR__NAME)
    private Integer jahr;

    @Nullable(BCcgDbMetadata.DISTRIKT_MVZ_ENTITY.MONAT__NULLABLE)
    @Column(name = BCcgDbMetadata.DISTRIKT_MVZ_ENTITY.MONAT__NAME)
    private Integer monat;


    @Nullable(BCcgDbMetadata.DISTRIKT_MVZ_ENTITY.MVZ__NULLABLE)
    @Column(name = BCcgDbMetadata.DISTRIKT_MVZ_ENTITY.MVZ__NAME)
    private Integer mvz;

    /**
     * Constructs {@link BCcDistriktMVZEO}
     */
    public BCcDistriktMVZEO() {
        super();
    }

    @Override
    protected Object getBusinessKey() {
        return getIdDistriktMVZ();
    }

    /**
     * @return the IdDistriktMVZ
     */
    public Long getIdDistriktMVZ() {
        return idDistriktMVZ;
    }

    /**
     * @param aIdDistriktMVZ the idDistriktMVZ
     */
    public void setIdDistriktMVZ(Long aIdDistriktMVZ) {
        idDistriktMVZ = aIdDistriktMVZ;
    }

    /**
     * @return the idDistrikt
     */
    public Long getIdDistrikt() {
        return idDistrikt;
    }

    /**
     * @param aIdDistrikt the idDistrikt
     */
    public void setIdDistrikt(Long aIdDistrikt) {
        idDistrikt = aIdDistrikt;
    }

    /**
     * @return the jahr
     */
    public Integer getJahr() {
        return jahr;
    }

    /**
     * @param aJahr the jahr
     */
    public void setJahr(Integer aJahr) {
        jahr = aJahr;
    }

    /**
     * @return the monat
     */
    public Integer getMonat() {
        return monat;
    }

    /**
     * @param aMonat the monat
     */
    public void setMonat(Integer aMonat) {
        monat = aMonat;
    }

    /**
     * @return the mvz
     */
    public Integer getMvz() {
        return mvz;
    }

    /**
     * @param aMvz the mvz
     */
    public void setMvz(Integer aMvz) {
        mvz = aMvz;
    }
}
