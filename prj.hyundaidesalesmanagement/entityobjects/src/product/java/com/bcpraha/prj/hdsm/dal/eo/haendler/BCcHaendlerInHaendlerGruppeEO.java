package com.bcpraha.prj.hdsm.dal.eo.haendler;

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

import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.hdsm.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgDbMetadata;

/**
 * <p>
 * Title: {@link BCcHaendlerInHaendlerGruppeEO}
 * </p>
 * <p>
 * Description: Entity object which map HAENDLER_I_HAENDLER_GRUPPE table
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 2/18/2019 7:38 AM
 */
@Entity
@Table(name = BCcgDbMetadata.HAENDLER_IN_HAENDLER_GRUPPE_ENTITY.ENTITY_NAME)
public class BCcHaendlerInHaendlerGruppeEO extends BCcCommonPersistentEO implements Serializable {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = BCcgDbMetadata.HAENDLER_IN_HAENDLER_GRUPPE_ENTITY.ID_HAENDLER_IN_HAENDLER_GRUPPE__NAME, unique = true)
	private Long id;

	@Nullable(value = BCcgDbMetadata.HAENDLER_IN_HAENDLER_GRUPPE_ENTITY.ID_HAENDLER_IN_HAENDLER_GRUPPE__NULLABLE)
	@Column(name = BCcgDbMetadata.HAENDLER_IN_HAENDLER_GRUPPE_ENTITY.ID_HAENDLER__NAME)
	private Long idHaendler;

	@Nullable(value = BCcgDbMetadata.HAENDLER_IN_HAENDLER_GRUPPE_ENTITY.JAHR__NULLABLE)
	@Column(name = BCcgDbMetadata.HAENDLER_IN_HAENDLER_GRUPPE_ENTITY.JAHR__NAME)
	private Integer jahr;

	@Nullable(value = BCcgDbMetadata.HAENDLER_IN_HAENDLER_GRUPPE_ENTITY.ID_HAENDLER_ALS_HAUPT_LEGAL__NULLABLE)
	@Column(name = BCcgDbMetadata.HAENDLER_IN_HAENDLER_GRUPPE_ENTITY.ID_HAENDLER_ALS_HAUPT_LEGAL__NAME)
	private Long idHaendlerAlsHauptLegal;

	@Nullable(value = BCcgDbMetadata.HAENDLER_IN_HAENDLER_GRUPPE_ENTITY.ID_HAENDLER_ALS_HAUPT_STATISTIK__NULLABLE)
	@Column(name = BCcgDbMetadata.HAENDLER_IN_HAENDLER_GRUPPE_ENTITY.ID_HAENDLER_ALS_HAUPT_STATISTIK__NAME)
	private Long idHaendlerAlsHauptStatistik;

	@Nullable(value = BCcgDbMetadata.HAENDLER_IN_HAENDLER_GRUPPE_ENTITY.ID_HAENDLER_ALS_HAUPT_POOLING__NULLABLE)
	@Column(name = BCcgDbMetadata.HAENDLER_IN_HAENDLER_GRUPPE_ENTITY.ID_HAENDLER_ALS_HAUPT_POOLING__NAME)
	private Long idHaendlerAlsHauptPooling;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgDbMetadata.HAENDLER_IN_HAENDLER_GRUPPE_ENTITY.ID_HAENDLER_ALS_HAUPT_LEGAL__NULLABLE)
	@JoinColumn(name = BCcgDbMetadata.HAENDLER_IN_HAENDLER_GRUPPE_ENTITY.ID_HAENDLER_ALS_HAUPT_LEGAL__NAME, referencedColumnName = BCcgDbMetadata.HAENDLER_ENTITY.ID_HAENDLER__NAME, insertable = false, updatable = false)
	@Nullable(value = BCcgDbMetadata.HAENDLER_IN_HAENDLER_GRUPPE_ENTITY.ID_HAENDLER_ALS_HAUPT_LEGAL__NULLABLE)
	private BCcHaendlerEO haendlerHauptLegal;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgDbMetadata.HAENDLER_IN_HAENDLER_GRUPPE_ENTITY.ID_HAENDLER_ALS_HAUPT_STATISTIK__NULLABLE)
	@JoinColumn(name = BCcgDbMetadata.HAENDLER_IN_HAENDLER_GRUPPE_ENTITY.ID_HAENDLER_ALS_HAUPT_STATISTIK__NAME, referencedColumnName = BCcgDbMetadata.HAENDLER_ENTITY.ID_HAENDLER__NAME, insertable = false, updatable = false)
	@Nullable(value = BCcgDbMetadata.HAENDLER_IN_HAENDLER_GRUPPE_ENTITY.ID_HAENDLER_ALS_HAUPT_STATISTIK__NULLABLE)
	private BCcHaendlerEO haendlerHauptStatistik;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgDbMetadata.HAENDLER_IN_HAENDLER_GRUPPE_ENTITY.ID_HAENDLER_ALS_HAUPT_POOLING__NULLABLE)
	@JoinColumn(name = BCcgDbMetadata.HAENDLER_IN_HAENDLER_GRUPPE_ENTITY.ID_HAENDLER_ALS_HAUPT_POOLING__NAME, referencedColumnName = BCcgDbMetadata.HAENDLER_ENTITY.ID_HAENDLER__NAME, insertable = false, updatable = false)
	@Nullable(value = BCcgDbMetadata.HAENDLER_IN_HAENDLER_GRUPPE_ENTITY.ID_HAENDLER_ALS_HAUPT_POOLING__NULLABLE)
	private BCcHaendlerEO haendlerHauptPooling;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgDbMetadata.HAENDLER_IN_HAENDLER_GRUPPE_ENTITY.ID_HAENDLER__NULLABLE)
	@JoinColumn(name = BCcgDbMetadata.HAENDLER_IN_HAENDLER_GRUPPE_ENTITY.ID_HAENDLER__NAME, referencedColumnName = BCcgDbMetadata.HAENDLER_ENTITY.ID_HAENDLER__NAME, insertable = false, updatable = false)
	@Nullable(value = BCcgDbMetadata.HAENDLER_IN_HAENDLER_GRUPPE_ENTITY.ID_HAENDLER__NULLABLE)
	private BCcHaendlerEO haendler;

	/**
	 * Constructs {@link BCcHaendlerInHaendlerGruppeEO}
	 */
	public BCcHaendlerInHaendlerGruppeEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return id;
	}

	/**
	 * @return the id
	 */
	public Long getId() {
		return id;
	}

	/**
	 * @param aId the id
	 */
	public void setId(Long aId) {
		id = aId;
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
	 * @return the idHaendlerAlsHauptLegal
	 */
	public Long getIdHaendlerAlsHauptLegal() {
		return idHaendlerAlsHauptLegal;
	}

	/**
	 * @param aIdHaendlerAlsHauptLegal the idHaendlerAlsHauptLegal
	 */
	public void setIdHaendlerAlsHauptLegal(Long aIdHaendlerAlsHauptLegal) {
		idHaendlerAlsHauptLegal = aIdHaendlerAlsHauptLegal;
	}

	/**
	 * @return the idHaendlerAlsHauptStatistik
	 */
	public Long getIdHaendlerAlsHauptStatistik() {
		return idHaendlerAlsHauptStatistik;
	}

	/**
	 * @param aIdHaendlerAlsHauptStatistik the idHaendlerAlsHauptStatistik
	 */
	public void setIdHaendlerAlsHauptStatistik(Long aIdHaendlerAlsHauptStatistik) {
		idHaendlerAlsHauptStatistik = aIdHaendlerAlsHauptStatistik;
	}

	/**
	 * @return the idHaendlerAlsHauptPooling
	 */
	public Long getIdHaendlerAlsHauptPooling() {
		return idHaendlerAlsHauptPooling;
	}

	/**
	 * @param aIdHaendlerAlsHauptPooling the idHaendlerAlsHauptPooling
	 */
	public void setIdHaendlerAlsHauptPooling(Long aIdHaendlerAlsHauptPooling) {
		idHaendlerAlsHauptPooling = aIdHaendlerAlsHauptPooling;
	}

	/**
	 * @return the haendlerHauptLegal
	 */
	public BCcHaendlerEO getHaendlerHauptLegal() {
		return haendlerHauptLegal;
	}

	/**
	 * @param aHaendlerHauptLegal the haendlerHauptLegal
	 */
	public void setHaendlerHauptLegal(BCcHaendlerEO aHaendlerHauptLegal) {
		haendlerHauptLegal = aHaendlerHauptLegal;
		if (haendlerHauptLegal != null) {
			this.idHaendlerAlsHauptLegal = aHaendlerHauptLegal.getIdHaendler();
		}
		else {
			this.idHaendlerAlsHauptLegal = null;
		}
	}

	/**
	 * @return the haendlerHauptStatistik
	 */
	public BCcHaendlerEO getHaendlerHauptStatistik() {
		return haendlerHauptStatistik;
	}

	/**
	 * @param aHaendlerHauptStatistik the haendlerHauptStatistik
	 */
	public void setHaendlerHauptStatistik(BCcHaendlerEO aHaendlerHauptStatistik) {
		haendlerHauptStatistik = aHaendlerHauptStatistik;
		if (haendlerHauptStatistik != null) {
			this.idHaendlerAlsHauptStatistik = aHaendlerHauptStatistik.getIdHaendler();
		}
		else {
			this.idHaendlerAlsHauptStatistik = null;
		}
	}

	/**
	 * @return the haendlerHauptPooling
	 */
	public BCcHaendlerEO getHaendlerHauptPooling() {
		return haendlerHauptPooling;
	}

	/**
	 * @param aHaendlerHauptPooling the haendlerHauptPooling
	 */
	public void setHaendlerHauptPooling(BCcHaendlerEO aHaendlerHauptPooling) {
		haendlerHauptPooling = aHaendlerHauptPooling;

		/* LPTASK ladislav.nagy 01.12.2020 0:07  Done under a time presure in the same way as above, but make a revision of all these setters. */
		if (haendlerHauptPooling != null) {
			this.idHaendlerAlsHauptPooling = aHaendlerHauptPooling.getIdHaendler();
		}
		else {
			this.idHaendlerAlsHauptPooling = null;
		}	}

	/**
	 * @return the haendler
	 */
	public BCcHaendlerEO getHaendler() {
		return haendler;
	}

	/**
	 * @param aHaendler the haendler
	 */
	public void setHaendler(BCcHaendlerEO aHaendler) {
		haendler = aHaendler;
		if (haendler != null) {
			this.idHaendler = aHaendler.getIdHaendler();
		}
		else {
			this.idHaendler = null;
		}
	}
}
