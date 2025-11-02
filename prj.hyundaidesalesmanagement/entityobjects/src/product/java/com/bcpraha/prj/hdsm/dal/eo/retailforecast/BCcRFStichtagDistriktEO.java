package com.bcpraha.prj.hdsm.dal.eo.retailforecast;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.hdsm.bl.common.retailforecast.BCnRFStichtagDistriktStatus;
import com.bcpraha.prj.hdsm.dal.common.retailforecast.BCcRFStichtagDistriktStatusEnumUserType;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcDistriktEO;
import com.bcpraha.prj.hdsm.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgDbMetadata;

/**
 * <p>
 * Title: {@link BCcRFStichtagDistriktEO}
 * </p>
 * <p>
 * Description: BCcRFStichtagDistriktEO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author tomas.vinkler
 * @date 06.10.2020 8:14
 */
@Entity
@Table(name = BCcgDbMetadata.RF_STICHTAG_DISTRIKT_ENTITY.ENTITY_NAME)
public class BCcRFStichtagDistriktEO extends BCcCommonPersistentEO implements Serializable {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = BCcgDbMetadata.RF_STICHTAG_DISTRIKT_ENTITY.ID_RF_STICHTAG_DISTRIKT__NAME, unique = true)
	private Long idRFStichtagDistrikt;

	@Nullable(BCcgDbMetadata.RF_STICHTAG_DISTRIKT_ENTITY.ID_RF_STICHTAG__NULLABLE)
	@Column(name = BCcgDbMetadata.RF_STICHTAG_DISTRIKT_ENTITY.ID_RF_STICHTAG__NAME)
	private Long idRFStichtag;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgDbMetadata.RF_STICHTAG_DISTRIKT_ENTITY.ID_RF_STICHTAG__NULLABLE)
	@JoinColumn(name = BCcgDbMetadata.RF_STICHTAG_DISTRIKT_ENTITY.ID_RF_STICHTAG__NAME, referencedColumnName = BCcgDbMetadata.RF_STICHTAG_ENTITY.ID_RF_STICHTAG__NAME, insertable = false, updatable = false)
	@Nullable(value = BCcgDbMetadata.RF_STICHTAG_DISTRIKT_ENTITY.ID_RF_STICHTAG__NULLABLE)
	private BCcRFStichtagEO rfStichtag;

	@Nullable(BCcgDbMetadata.RF_STICHTAG_DISTRIKT_ENTITY.ID_DISTRIKT__NULLABLE)
	@Column(name = BCcgDbMetadata.RF_STICHTAG_DISTRIKT_ENTITY.ID_DISTRIKT__NAME)
	private Long idDistrikt;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgDbMetadata.RF_STICHTAG_DISTRIKT_ENTITY.ID_DISTRIKT__NULLABLE)
	@JoinColumn(name = BCcgDbMetadata.RF_STICHTAG_DISTRIKT_ENTITY.ID_DISTRIKT__NAME, referencedColumnName = BCcgDbMetadata.DISTRIKT_ENTITY.ID_DISTRIKT__NAME, insertable = false, updatable = false)
	@Nullable(value = BCcgDbMetadata.RF_STICHTAG_DISTRIKT_ENTITY.ID_DISTRIKT__NULLABLE)
	private BCcDistriktEO distrikt;

	@Type(type = BCcRFStichtagDistriktStatusEnumUserType.PATH)
	@Nullable(BCcgDbMetadata.RF_STICHTAG_DISTRIKT_ENTITY.STATUS__NULLABLE)
	@Column(name = BCcgDbMetadata.RF_STICHTAG_DISTRIKT_ENTITY.STATUS__NAME)
	private BCnRFStichtagDistriktStatus status;

	/**
	 * Constructs {@link BCcRFStichtagDistriktEO}
	 */
	public BCcRFStichtagDistriktEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getIdRFStichtagDistrikt();
	}

	/**
	 * @return the idRFStichtagDistrikt
	 */
	public Long getIdRFStichtagDistrikt() {
		return idRFStichtagDistrikt;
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
	 * @return the status
	 */
	public BCnRFStichtagDistriktStatus getStatus() {
		return status;
	}

	/**
	 * @param aStatus the status
	 */
	public void setStatus(BCnRFStichtagDistriktStatus aStatus) {
		status = aStatus;
	}

	/**
	 * @return the rfStichtag
	 */
	public BCcRFStichtagEO getRfStichtag() {
		return rfStichtag;
	}

	/**
	 * @param aRfStichtag the rfStichtag
	 */
	public void setRfStichtag(BCcRFStichtagEO aRfStichtag) {
		rfStichtag = aRfStichtag;

		if (rfStichtag != null) {
			this.idRFStichtag = aRfStichtag.getIdRFStichtag();
		}
		else {
			this.idRFStichtag = null;
		}
	}

	/**
	 * @return the distrikt
	 */
	public BCcDistriktEO getDistrikt() {
		return distrikt;
	}

	/**
	 * @param aDistrikt the distrikt
	 */
	public void setDistrikt(BCcDistriktEO aDistrikt) {
		distrikt = aDistrikt;
		if (distrikt != null) {
			this.idDistrikt = aDistrikt.getIdDistrikt();
		}
		else {
			this.idDistrikt = null;
		}
	}
}
