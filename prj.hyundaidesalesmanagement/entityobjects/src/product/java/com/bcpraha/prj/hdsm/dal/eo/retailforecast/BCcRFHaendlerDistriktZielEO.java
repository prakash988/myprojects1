package com.bcpraha.prj.hdsm.dal.eo.retailforecast;

import java.io.Serializable;
import java.math.BigDecimal;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.hdsm.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgDbMetadata;

/**
 * <p>
 * Title: {@link BCcRFHaendlerDistriktZielEO}
 * </p>
 * <p>
 * Description: TODO: Add description
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author nishanth.valappil
 * @date 8/17/2021 3:50 PM
 */
@Entity
@Table(name = BCcgDbMetadata.RF_HAENDLER_DISTRIKT_ZIEL_ENTITY.ENTITY_NAME)
public class BCcRFHaendlerDistriktZielEO extends BCcCommonPersistentEO implements Serializable {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = BCcgDbMetadata.RF_HAENDLER_DISTRIKT_ZIEL_ENTITY.ID_RF_HAENDLER_DISTRIKT_ZIEL__NAME, unique = true)
	private Long idRFHaendlerDistrictZiel;

	@Nullable(BCcgDbMetadata.RF_HAENDLER_DISTRIKT_ZIEL_ENTITY.ID_HAENDLER__NULLABLE)
	@Column(name = BCcgDbMetadata.RF_FORECAST_WERT_ENTITY.ID_HAENDLER__NAME)
	private Long idHaendler;

	@Nullable(BCcgDbMetadata.RF_HAENDLER_DISTRIKT_ZIEL_ENTITY.ID_DISTRIKT__NULLABLE)
	@Column(name = BCcgDbMetadata.RF_HAENDLER_DISTRIKT_ZIEL_ENTITY.ID_DISTRIKT__NAME)
	private Long idDistrikt;

	@Nullable(BCcgDbMetadata.RF_HAENDLER_DISTRIKT_ZIEL_ENTITY.JAHR__NULLABLE)
	@Column(name = BCcgDbMetadata.RF_HAENDLER_DISTRIKT_ZIEL_ENTITY.JAHR__NAME)
	private Integer jahr;

	@Nullable(BCcgDbMetadata.RF_HAENDLER_DISTRIKT_ZIEL_ENTITY.ZIEL__NULLABLE)
	@Column(name = BCcgDbMetadata.RF_HAENDLER_DISTRIKT_ZIEL_ENTITY.ZIEL__NAME)
	private BigDecimal ziel;


	@Override
	protected Object getBusinessKey() {
		return idRFHaendlerDistrictZiel;

	}

	public BCcRFHaendlerDistriktZielEO() {
		super();
	}



	/**
	 * @return the idRFHaendlerDistrictZiel
	 */
	public Long getIdRFHaendlerDistrictZiel() {
		return idRFHaendlerDistrictZiel;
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
	 * @return the idHaendler
	 */
	public Long getIdHaendler() {
		return idHaendler;
	}

	/**
	 * @param aIdHaendler the idHaendler
	 */
	public void setIdHaendler(Long aIdHaendler) {
		idHaendler = aIdHaendler;
	}

	/**
	 * @return the ziel
	 */
	public BigDecimal getZiel() {
		return ziel;
	}

	public void setZiel(BigDecimal aZiel)
	{
		ziel= aZiel;
	}

	/**
	 * @return the idHaendler
	 */
	public Long getIdDistrikt() {
		return idDistrikt;
	}

	/**
	 * @param aIdDistrikt the idHaendler
	 */
	public void setIdDistrikt(Long aIdDistrikt) {
		idDistrikt = aIdDistrikt;
	}
}
