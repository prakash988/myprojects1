package com.bcpraha.prj.hdsm.dal.eo.retailforecast;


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
 * Title: {@link BCcRFHaendlerMvzEO}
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
 * @date 8/17/2021 4:04 PM
 */
@Entity
@Table(name = BCcgDbMetadata.RF_HAENDLER_MVZ_ENTITY.ENTITY_NAME)
public class BCcRFHaendlerMvzEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = BCcgDbMetadata.RF_HAENDLER_MVZ_ENTITY.ID_RF_HAENDLER_MVZ__NAME, unique = true)
	private Long idHaendlerMvz;

	@Nullable(BCcgDbMetadata.RF_HAENDLER_MVZ_ENTITY.ID_HAENDLER__NULLABLE)
	@Column(name = BCcgDbMetadata.RF_HAENDLER_MVZ_ENTITY.ID_HAENDLER__NAME)
	private Long idHaendler;

	@Nullable(BCcgDbMetadata.RF_HAENDLER_MVZ_ENTITY.ID_RF_STICHTAG__NULLABLE)
	@Column(name = BCcgDbMetadata.RF_HAENDLER_MVZ_ENTITY.ID_RF_STICHTAG__NAME)
	private Long idRfStichtag;

	@Nullable(BCcgDbMetadata.RF_HAENDLER_MVZ_ENTITY.JAHR__NULLABLE)
	@Column(name = BCcgDbMetadata.RF_HAENDLER_MVZ_ENTITY.JAHR__NAME)
	private Integer jahr;

	@Nullable(BCcgDbMetadata.RF_HAENDLER_MVZ_ENTITY.MVZ__NULLABLE)
	@Column(name = BCcgDbMetadata.RF_HAENDLER_MVZ_ENTITY.MVZ__NAME)
	private Integer mvz;

	@Nullable(BCcgDbMetadata.RF_HAENDLER_MVZ_ENTITY.MONAT__NULLABLE)
	@Column(name = BCcgDbMetadata.RF_HAENDLER_MVZ_ENTITY.MONAT__NAME)
	private Integer monat;


	/**
	 * Constructor
	 */
	public BCcRFHaendlerMvzEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return idHaendlerMvz;
	}

	/**
	 * @return the idHaendlerMvz
	 */
	public Long getIdHaendlerMvz() {
		return idHaendlerMvz;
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
	 * @return the idHaendler
	 */
	public Long getIdRfStichtag() {
		return idRfStichtag;
	}

	/**
	 * @param aIdRfStichtag
	 */
	public void setIdRfStichtag(Long aIdRfStichtag) {
		idRfStichtag = aIdRfStichtag;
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


}
