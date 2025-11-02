package com.bcpraha.prj.hdsm.dal.eo.retailforecast;

import java.io.Serializable;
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
 * Title: {@link BCcRFStichtagEO}
 * </p>
 * <p>
 * Description: BCcRFStichtag
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author tomas.vinkler
 * @date 06.10.2020 8:03
 */
@Entity
@Table(name = BCcgDbMetadata.RF_STICHTAG_ENTITY.ENTITY_NAME)
public class BCcRFStichtagEO extends BCcCommonPersistentEO implements Serializable {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = BCcgDbMetadata.RF_STICHTAG_ENTITY.ID_RF_STICHTAG__NAME, unique = true)
	private Long idRFStichtag;

	@Nullable(value = BCcgDbMetadata.RF_STICHTAG_ENTITY.JAHR__NULLABLE)
	@Column(name = BCcgDbMetadata.RF_STICHTAG_ENTITY.JAHR__NAME)
	private Integer jahr;

	@Nullable(BCcgDbMetadata.RF_STICHTAG_ENTITY.MONAT__NULLABLE)
	@Column(name = BCcgDbMetadata.RF_STICHTAG_ENTITY.MONAT__NAME)
	private Integer monat;

	@Nullable(BCcgDbMetadata.RF_STICHTAG_ENTITY.MONAT_STICHTAG__NULLABLE)
	@Column(name = BCcgDbMetadata.RF_STICHTAG_ENTITY.MONAT_STICHTAG__NAME, updatable = false, insertable = false)
	String  monatStichtag;

	@Temporal(TemporalType.TIMESTAMP)
	@Nullable(BCcgDbMetadata.RF_STICHTAG_ENTITY.DATUM_GEPLANT__NULLABLE)
	@Column(name = BCcgDbMetadata.RF_STICHTAG_ENTITY.DATUM_GEPLANT__NAME)
	private Date datumGeplant;

	@Temporal(TemporalType.TIMESTAMP)
	@Nullable(BCcgDbMetadata.RF_STICHTAG_ENTITY.DATUM_ABGESCHLOSSEN__NULLABLE)
	@Column(name = BCcgDbMetadata.RF_STICHTAG_ENTITY.DATUM_ABGESCHLOSSEN__NAME)
	private Date datumAbgeschlossen;

	/**
	 * Constructs {@link BCcRFStichtagEO}
	 */
	public BCcRFStichtagEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getIdRFStichtag();
	}

	/**
	 * @return the idRFStichtag
	 */
	public Long getIdRFStichtag() {
		return idRFStichtag;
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
	 * @return the datumGeplant
	 */
	public Date getDatumGeplant() {
		return datumGeplant;
	}

	/**
	 * @param aDatumGeplant the datumGeplant
	 */
	public void setDatumGeplant(Date aDatumGeplant) {
		datumGeplant = aDatumGeplant;
	}

	/**
	 * @return the datumAbgeschlossen
	 */
	public Date getDatumAbgeschlossen() {
		return datumAbgeschlossen;
	}

	/**
	 * @return the monatStichtag
	 */
	public String getMonatStichtag() {
		return monatStichtag;
	}

	/**
	 * @param aDatumAbgeschlossen the datumAbgeschlossen
	 */
	public void setDatumAbgeschlossen(Date aDatumAbgeschlossen) {
		datumAbgeschlossen = aDatumAbgeschlossen;
	}
}
