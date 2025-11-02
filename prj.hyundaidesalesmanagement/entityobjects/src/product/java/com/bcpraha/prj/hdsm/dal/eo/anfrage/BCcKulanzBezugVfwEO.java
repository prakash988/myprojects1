package com.bcpraha.prj.hdsm.dal.eo.anfrage;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.hdsm.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.hdsm.dal.eo.planer.modellset.BCcModellSetEO;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgDbMetadata;

/**
 * <p>
 * Title: {@link BCcKulanzBezugVfwEO}
 * </p>
 * <p>
 * Description: Kulanz Bezug VFW entity
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author User
 * @date 28-09-2023 15:11
 */
@javax.persistence.Entity
@Table(name = BCcgDbMetadata.KULANZ_BEZUG_VFW_ENTITY.ENTITY_NAME)
public class BCcKulanzBezugVfwEO extends BCcCommonPersistentEO implements Serializable {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = BCcgDbMetadata.KULANZ_BEZUG_VFW_ENTITY.ID_KULANZ_BEZUG_VFW__NAME, unique = true)
	private Long idKulanzBezugVFW;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = BCcgDbMetadata.KULANZ_BEZUG_VFW_ENTITY.ID_KULANZ__NAME)
	@Nullable(value = BCcgDbMetadata.KULANZ_BEZUG_VFW_ENTITY.ID_KULANZ__NULLABLE)
	private BCcKulanzEO kulanz;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = BCcgDbMetadata.KULANZ_BEZUG_VFW_ENTITY.ID_MODELL_SET__NAME)
	@Nullable(value = BCcgDbMetadata.KULANZ_BEZUG_VFW_ENTITY.ID_MODELL_SET__NULLABLE)
	private BCcModellSetEO modellSet;

	@Column(name = BCcgDbMetadata.KULANZ_BEZUG_VFW_ENTITY.JAHR__NAME)
	@Nullable(value = BCcgDbMetadata.KULANZ_BEZUG_VFW_ENTITY.JAHR__NULLABLE)
	private Integer jahr;

	/**
	 * Default constructor
	 */
	public BCcKulanzBezugVfwEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return this.getIdKulanzBezugVFW();
	}

	/**
	 * @return the idKulanzBezugVFW
	 */
	public Long getIdKulanzBezugVFW() {
		return idKulanzBezugVFW;
	}

	/**
	 * @return the kulanz
	 */
	public BCcKulanzEO getKulanz() {
		return kulanz;
	}

	/**
	 * @param aKulanz the kulanz
	 */
	public void setKulanz(BCcKulanzEO aKulanz) {
		kulanz = aKulanz;
	}

	/**
	 * @return the modellSet
	 */
	public BCcModellSetEO getModellSet() {
		return modellSet;
	}

	/**
	 * @param aModellSet the modellSet
	 */
	public void setModellSet(BCcModellSetEO aModellSet) {
		modellSet = aModellSet;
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
