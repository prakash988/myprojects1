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
 * Title: {@link BCcKulanzBezugLwEO}
 * </p>
 * <p>
 * Description: Kulanz Bezug VW entity
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author User
 * @date 03-10-2023 11:30
 */
@javax.persistence.Entity
@Table(name = BCcgDbMetadata.KULANZ_BEZUG_LW_ENTITY.ENTITY_NAME)
public class BCcKulanzBezugLwEO extends BCcCommonPersistentEO implements Serializable {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = BCcgDbMetadata.KULANZ_BEZUG_LW_ENTITY.ID_KULANZ_BEZUG_LW__NAME, unique = true)
	private Long idKulanzBezugVW;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = BCcgDbMetadata.KULANZ_BEZUG_LW_ENTITY.ID_KULANZ__NAME)
	@Nullable(value = BCcgDbMetadata.KULANZ_BEZUG_LW_ENTITY.ID_KULANZ__NULLABLE)
	private BCcKulanzEO kulanz;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = BCcgDbMetadata.KULANZ_BEZUG_LW_ENTITY.ID_MODELL_SET__NAME)
	@Nullable(value = BCcgDbMetadata.KULANZ_BEZUG_LW_ENTITY.ID_MODELL_SET__NULLABLE)
	private BCcModellSetEO modellSet;

	@Column(name = BCcgDbMetadata.KULANZ_BEZUG_LW_ENTITY.JAHR__NAME)
	@Nullable(value = BCcgDbMetadata.KULANZ_BEZUG_LW_ENTITY.JAHR__NULLABLE)
	private Integer jahr;

	/**
	 * default constructor
	 */
	public BCcKulanzBezugLwEO() {

	}

	/**
	 * @return the idKulanzBezugVW
	 */
	public Long getIdKulanzBezugVW() {
		return idKulanzBezugVW;
	}

	@Override
	protected Object getBusinessKey() {
		return this.getIdKulanzBezugVW();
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
