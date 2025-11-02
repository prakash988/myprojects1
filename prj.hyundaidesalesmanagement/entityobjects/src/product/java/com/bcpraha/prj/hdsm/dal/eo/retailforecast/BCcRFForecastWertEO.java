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
 * Title: {@link BCcRFForecastWertEO}
 * </p>
 * <p>
 * Description: BCcRFForecastWert
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author tomas.vinkler
 * @date 06.10.2020 9:16
 */
@Entity
@Table(name = BCcgDbMetadata.RF_FORECAST_WERT_ENTITY.ENTITY_NAME)
public class BCcRFForecastWertEO  extends BCcCommonPersistentEO implements Serializable {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = BCcgDbMetadata.RF_FORECAST_WERT_ENTITY.ID_RF_FORECAST_WERT__NAME, unique = true)
	private Long idRFForecastWert;

	@Nullable(BCcgDbMetadata.RF_FORECAST_WERT_ENTITY.ID_RF_STICHTAG__NULLABLE)
	@Column(name = BCcgDbMetadata.RF_FORECAST_WERT_ENTITY.ID_RF_STICHTAG__NAME)
	private Long idRFStichtag;

	/*
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgDbMetadata.RF_FORECAST_WERT_ENTITY.ID_RF_STICHTAG__NULLABLE)
	@JoinColumn(name = BCcgDbMetadata.RF_FORECAST_WERT_ENTITY.ID_RF_STICHTAG__NAME, referencedColumnName = BCcgDbMetadata.RF_STICHTAG_ENTITY.ID_RF_STICHTAG__NAME, insertable = false, updatable = false)
	@Nullable(value = BCcgDbMetadata.RF_FORECAST_WERT_ENTITY.ID_RF_STICHTAG__NULLABLE)
	private BCcRFStichtagEO rfStichtag;*/

	@Nullable(BCcgDbMetadata.RF_FORECAST_WERT_ENTITY.ID_HAENDLER__NULLABLE)
	@Column(name = BCcgDbMetadata.RF_FORECAST_WERT_ENTITY.ID_HAENDLER__NAME)
	private Long idHaendler;

	/*
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgDbMetadata.RF_FORECAST_WERT_ENTITY.ID_HAENDLER__NULLABLE)
	@JoinColumn(name = BCcgDbMetadata.RF_FORECAST_WERT_ENTITY.ID_HAENDLER__NAME, referencedColumnName = BCcgDbMetadata.HAENDLER_ENTITY.ID_HAENDLER__NAME, insertable = false, updatable = false)
	@Nullable(value = BCcgDbMetadata.RF_FORECAST_WERT_ENTITY.ID_HAENDLER__NULLABLE)
	private BCcHaendlerEO haendler;*/

	@Nullable(BCcgDbMetadata.RF_FORECAST_WERT_ENTITY.ID_VERTRIEB_KANAL__NULLABLE)
	@Column(name = BCcgDbMetadata.RF_FORECAST_WERT_ENTITY.ID_VERTRIEB_KANAL__NAME)
	private Long idVertriebKanal;

	/*
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgDbMetadata.RF_FORECAST_WERT_ENTITY.ID_VERTRIEB_KANAL__NULLABLE)
	@JoinColumn(name = BCcgDbMetadata.RF_FORECAST_WERT_ENTITY.ID_VERTRIEB_KANAL__NAME, referencedColumnName = BCcgDbMetadata.VERTRIEB_KANAL_ENTITY.ID_VERTRIEB_KANAL__NAME, insertable = false, updatable = false)
	@Nullable(value = BCcgDbMetadata.RF_FORECAST_WERT_ENTITY.ID_VERTRIEB_KANAL__NULLABLE)
	private BCcVertriebKanalEO vertriebKanal;*/

	@Nullable(BCcgDbMetadata.RF_FORECAST_WERT_ENTITY.ID_MODELL_SET__NULLABLE)
	@Column(name = BCcgDbMetadata.RF_FORECAST_WERT_ENTITY.ID_MODELL_SET__NAME)
	private Long idModellSet;


	@Nullable(BCcgDbMetadata.RF_FORECAST_WERT_ENTITY.ID_RF_HAENDLER_DISTRIKT_ZIEL__NULLABLE)
	@Column(name = BCcgDbMetadata.RF_FORECAST_WERT_ENTITY.ID_RF_HAENDLER_DISTRIKT_ZIEL__NAME)
	private Long idRFHaendlerDistrictZiel;

	/*
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgDbMetadata.RF_FORECAST_WERT_ENTITY.ID_MODELL_SET__NULLABLE)
	@JoinColumn(name = BCcgDbMetadata.RF_FORECAST_WERT_ENTITY.ID_MODELL_SET__NAME, referencedColumnName = BCcgDbMetadata.MODELL_SET_ENTITY.ID_MODELL_SET__NAME, insertable = false, updatable = false)
	@Nullable(value = BCcgDbMetadata.RF_FORECAST_WERT_ENTITY.ID_MODELL_SET__NULLABLE)
	private BCcModellSetEO modellSet;*/

	@Nullable(BCcgDbMetadata.RF_FORECAST_WERT_ENTITY.WERT__NULLABLE)
	@Column(name = BCcgDbMetadata.RF_FORECAST_WERT_ENTITY.WERT__NAME)
	private Integer wert;

	/**
	 * Constructs {@link BCcRFForecastWertEO}
	 */
	public BCcRFForecastWertEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getIdRFForecastWert();
	}

	/**
	 * @return the idRFForecastWert
	 */
	public Long getIdRFForecastWert() {
		return idRFForecastWert;
	}

	/**
	 * @return the idRFStichtag
	 */
	public Long getIdRFStichtag() {
		return idRFStichtag;
	}

	/**
	 * @param aIdRFStichtag the idRFStichtag
	 */
	public void setIdRFStichtag(Long aIdRFStichtag) {
		idRFStichtag = aIdRFStichtag;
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
	 * @return the idVertriebKanal
	 */
	public Long getIdVertriebKanal() {
		return idVertriebKanal;
	}

	/**
	 * @param aIdVertriebKanal the idVertriebKanal
	 */
	public void setIdVertriebKanal(Long aIdVertriebKanal) {
		idVertriebKanal = aIdVertriebKanal;
	}

	/**
	 * @return the idModellSet
	 */
	public Long getIdModellSet() {
		return idModellSet;
	}

	/**
	 * @param aIdModellSet the idModellSet
	 */
	public void setIdModellSet(Long aIdModellSet) {
		idModellSet = aIdModellSet;
	}

	/**
	 * @return the idRfHaendlerDistrictZiel
	 */
	public Long getIdRFHaendlerDistrictZiel() {
		return idRFHaendlerDistrictZiel;
	}

	/**
	 * @param aIdRfHaendlerDistrictZiel the idRfHaendlerDistrictZiel
	 */
	public void setIdRFHaendlerDistrictZiel(Long aIdRfHaendlerDistrictZiel) {
		idRFHaendlerDistrictZiel = aIdRfHaendlerDistrictZiel;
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
