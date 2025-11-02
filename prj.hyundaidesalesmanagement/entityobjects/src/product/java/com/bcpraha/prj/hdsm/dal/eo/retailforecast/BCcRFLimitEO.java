package com.bcpraha.prj.hdsm.dal.eo.retailforecast;

import java.io.Serializable;

import javax.persistence.*;

import com.bcpraha.prj.hdsm.dal.eo.planer.modellset.BCcModellSetEO;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.hdsm.bl.common.retailforecast.BCnRFLimitZielTyp;
import com.bcpraha.prj.hdsm.dal.common.retailforecast.BCcRFLimitZielTypEnumUserType;
import com.bcpraha.prj.hdsm.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgDbMetadata;

/**
 * <p>
 * Title: {@link BCcRFLimitEO}
 * </p>
 * <p>
 * Description: BCcRFLimitZiel
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author tomas.vinkler
 * @date 15.10.2020 12:55
 */
@Entity
@Table(name = BCcgDbMetadata.RF_LIMIT_ENTITY.ENTITY_NAME)
public class BCcRFLimitEO extends BCcCommonPersistentEO implements Serializable {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = BCcgDbMetadata.RF_LIMIT_ENTITY.ID_RF_LIMIT__NAME, unique = true)
	private Long idRFLimit;

	@Nullable(BCcgDbMetadata.RF_LIMIT_ENTITY.ID_REGION__NULLABLE)
	@Column(name = BCcgDbMetadata.RF_LIMIT_ENTITY.ID_REGION__NAME)
	private Long idRegion;

	@Nullable(BCcgDbMetadata.RF_LIMIT_ENTITY.ID_DISTRIKT__NULLABLE)
	@Column(name = BCcgDbMetadata.RF_LIMIT_ENTITY.ID_DISTRIKT__NAME)
	private Long idDistrikt;

	@Nullable(BCcgDbMetadata.RF_LIMIT_ENTITY.ID_VERTRIEB_KANAL_MODELL_SET__NULLABLE)
	@Column(name = BCcgDbMetadata.RF_LIMIT_ENTITY.ID_VERTRIEB_KANAL_MODELL_SET__NAME)
	private Long idVertriebKanalModelSet;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = BCcgDbMetadata.RF_LIMIT_ENTITY.ID_VERTRIEB_KANAL_MODELL_SET__NAME, insertable = false, updatable = false)
	@Nullable(value = BCcgDbMetadata.RF_LIMIT_ENTITY.ID_VERTRIEB_KANAL_MODELL_SET__NULLABLE)
	private BCcVertriebKanalModellSetEO vertriebKanalModellSet;

//BCnRFLimitZielTyp
	@Nullable(BCcgDbMetadata.RF_LIMIT_ENTITY.WERT__NULLABLE)
	@Column(name = BCcgDbMetadata.RF_LIMIT_ENTITY.WERT__NAME)
	private Integer wert;

	/**
	 * Constructs {@link BCcRFForecastWertEO}
	 */
	public BCcRFLimitEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getIdRFLimit();
	}

	/**
	 * @return the idRFLimitZiel
	 */
	public Long getIdRFLimit() {
		return idRFLimit;
	}

	/**
	 * @param aIdRFLimit the idRFLimitZiel
	 */
	public void setIdRFLimit(Long aIdRFLimit) {
		idRFLimit = aIdRFLimit;
	}
	/**
	 * @return the idRegion
	 */
	public Long getIdRegion() {
		return idRegion;
	}

	/**
	 * @param aIdRegion the idRegion
	 */
	public void setIdRegion(Long aIdRegion) {
		idRegion = aIdRegion;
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
	 * @return the idVertriebKanalModelSet
	 */
	public Long getIdVertriebKanalModelSet() {
		return idVertriebKanalModelSet;
	}

	/**
	 * @param aidVertriebKanalModelSet the idVertriebKanalModelSet
	 */
	public void setIdVertriebKanalModelSet(Long aidVertriebKanalModelSet) {
		idVertriebKanalModelSet = aidVertriebKanalModelSet;
	}

	/**
	 * @return the vertriebKanalModellSet
	 */
	public BCcVertriebKanalModellSetEO getVertriebKanalModellSet(){
		return vertriebKanalModellSet;
	}

	/**
	 * @param aVertriebKanalModellSet the vertriebKanalModellSet
	 */

	public void setVertriebKanalModellSet(BCcVertriebKanalModellSetEO aVertriebKanalModellSet){
		vertriebKanalModellSet = aVertriebKanalModellSet;
	}

	/**
	 * @return the wert
	 */
	public Integer getWert() {
		return wert;
	}

	/**
	 * @param aWert the wert
	 */
	public void setWert(Integer aWert) {
		wert = aWert;
	}
}
