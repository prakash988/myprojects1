package com.bcpraha.prj.hdsm.dal.eo.retailforecast;

import java.io.Serializable;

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
 * Title: {@link BCcRFIstHaendlerGruppeEO}
 * </p>
 * <p>
 * Description: BCcRFIstHaendlerGruppeEO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author tomas.vinkler
 * @date 11/3/2021 11:56 AM
 */
@Entity
@Table(name = BCcgDbMetadata.RF_IST_HAENDLER_GRUPPE_ENTITY.ENTITY_NAME)
public class BCcRFIstHaendlerGruppeEO extends BCcCommonPersistentEO implements Serializable {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = BCcgDbMetadata.RF_IST_HAENDLER_GRUPPE_ENTITY.ID_RF_IST_HAENDLER_GRUPPE__NAME, unique = true)
	private Long idRfIstHaendlerGRuppe;

	@Nullable(BCcgDbMetadata.RF_IST_HAENDLER_GRUPPE_ENTITY.ID_HAENDLER_HAUPT__NULLABLE)
	@Column(name = BCcgDbMetadata.RF_IST_HAENDLER_GRUPPE_ENTITY.ID_HAENDLER_HAUPT__NAME)
	private Long idHaendlerHaupt;

	@Nullable(BCcgDbMetadata.RF_IST_HAENDLER_GRUPPE_ENTITY.ID_HAENDLER_NEBEN__NULLABLE)
	@Column(name = BCcgDbMetadata.RF_IST_HAENDLER_GRUPPE_ENTITY.ID_HAENDLER_NEBEN__NAME)
	private Long idHaendlerNeben;

	@Nullable(BCcgDbMetadata.RF_IST_HAENDLER_GRUPPE_ENTITY.JAHR__NULLABLE)
	@Column(name = BCcgDbMetadata.RF_HAENDLER_MVZ_ENTITY.JAHR__NAME)
	private Integer jahr;

	/**
	 * Constructs {@link BCcRFIstHaendlerGruppeEO}
	 */
	public BCcRFIstHaendlerGruppeEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getIdRfIstHaendlerGRuppe();
	}

	/**
	 * @return the idRfIstHaendlerGRuppe
	 */
	public Long getIdRfIstHaendlerGRuppe() {
		return idRfIstHaendlerGRuppe;
	}

	/**
	 * @return the idHaendlerHaupt
	 */
	public Long getIdHaendlerHaupt() {
		return idHaendlerHaupt;
	}

	/**
	 * @param aIdHaendlerHaupt the idHaendlerHaupt
	 */
	public void setIdHaendlerHaupt(Long aIdHaendlerHaupt) {
		idHaendlerHaupt = aIdHaendlerHaupt;
	}

	/**
	 * @return the idHaendlerNeben
	 */
	public Long getIdHaendlerNeben() {
		return idHaendlerNeben;
	}

	/**
	 * @param aIdHaendlerNeben the idHaendlerNeben
	 */
	public void setIdHaendlerNeben(Long aIdHaendlerNeben) {
		idHaendlerNeben = aIdHaendlerNeben;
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
}
