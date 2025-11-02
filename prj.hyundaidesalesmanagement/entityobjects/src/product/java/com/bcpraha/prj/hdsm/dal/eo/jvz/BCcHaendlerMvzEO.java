package com.bcpraha.prj.hdsm.dal.eo.jvz;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.hdsm.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgDbMetadata;

/**
 * <p>
 * Title: {@link BCcHaendlerMvzEO}
 * </p>
 * <p>
 * Description: Haendler MVZ EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 4/14/2019 8:27 AM
 */
@Entity
@Table(name = BCcgDbMetadata.HAENDLER_MVZ_ENTITY.ENTITY_NAME)
public class BCcHaendlerMvzEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = BCcgDbMetadata.HAENDLER_MVZ_ENTITY.ID_HAENDLER_MVZ__NAME, unique = true)
	private Long idHaendlerMvz;

	@Nullable(BCcgDbMetadata.HAENDLER_MVZ_ENTITY.ID_HAENDLER__NULLABLE)
	@Column(name = BCcgDbMetadata.HAENDLER_MVZ_ENTITY.ID_HAENDLER__NAME)
	private Long idHaendler;

	@Nullable(BCcgDbMetadata.HAENDLER_MVZ_ENTITY.JAHR__NULLABLE)
	@Column(name = BCcgDbMetadata.HAENDLER_MVZ_ENTITY.JAHR__NAME)
	private Integer jahr;

	@Nullable(BCcgDbMetadata.HAENDLER_MVZ_ENTITY.MVZ__NULLABLE)
	@Column(name = BCcgDbMetadata.HAENDLER_MVZ_ENTITY.MVZ__NAME)
	private Integer mvz;

	@Nullable(BCcgDbMetadata.HAENDLER_MVZ_ENTITY.MONAT__NULLABLE)
	@Column(name = BCcgDbMetadata.HAENDLER_MVZ_ENTITY.MONAT__NAME)
	private Integer monat;

	@Temporal(TemporalType.TIMESTAMP)
	@Nullable(BCcgDbMetadata.HAENDLER_MVZ_ENTITY.DWH_DATE_CHG__NULLABLE)
	@Column(name = BCcgDbMetadata.HAENDLER_MVZ_ENTITY.DWH_DATE_CHG__NAME)
	private Date dwhDateChg;

	/**
	 * Constructor
	 */
	public BCcHaendlerMvzEO() {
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

	/**
	 * @return the dwhDateChg
	 */
	public Date getDwhDateChg() {
		return dwhDateChg;
	}

	/**
	 * @param aDwhDateChg the dwhDateChg
	 */
	public void setDwhDateChg(Date aDwhDateChg) {
		dwhDateChg = aDwhDateChg;
	}
}
