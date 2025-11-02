package com.bcpraha.prj.hdsm.dal.eo.benutzer;

import javax.persistence.Column;
import javax.persistence.EmbeddedId;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.hdsm.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.hdsm.dal.eo.keys.BCcBenutzerVFRegionId;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgDbMetadata;

/**
 * <p>
 * Title: {@link BCcBenutzerVerantwortlichFuerRegionEO}
 * </p>
 * <p>
 * Description: Region EO</p>
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 1/16/2019 3:56 PM
 */
@Entity
@Table(name = BCcgDbMetadata.BENUTZER_VERANTWORTLICH_FUER_REGION_ENTITY.ENTITY_NAME)
public class BCcBenutzerVerantwortlichFuerRegionEO extends BCcCommonPersistentEO {

	@EmbeddedId
	private BCcBenutzerVFRegionId idBenutzerVFRegion;

	@Nullable(value = BCcgDbMetadata.BENUTZER_VERANTWORTLICH_FUER_REGION_ENTITY.ID_REGION__NULLABLE)
	@Column(name = BCcgDbMetadata.BENUTZER_VERANTWORTLICH_FUER_REGION_ENTITY.ID_REGION__NAME, unique = true, insertable = false, updatable = false)
	private Long idRegion;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgDbMetadata.BENUTZER_VERANTWORTLICH_FUER_REGION_ENTITY.ID_BENUTZER__NULLABLE)
	@JoinColumn(name = BCcgDbMetadata.BENUTZER_VERANTWORTLICH_FUER_REGION_ENTITY.ID_BENUTZER__NAME, insertable = false, updatable = false)
	@Nullable(value = BCcgDbMetadata.BENUTZER_VERANTWORTLICH_FUER_REGION_ENTITY.ID_BENUTZER__NULLABLE)
	private BCcBenutzerEO benutzer;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgDbMetadata.BENUTZER_VERANTWORTLICH_FUER_REGION_ENTITY.ID_REGION__NULLABLE)
	@JoinColumn(name = BCcgDbMetadata.BENUTZER_VERANTWORTLICH_FUER_REGION_ENTITY.ID_REGION__NAME, insertable = false, updatable = false)
	@Nullable(value = BCcgDbMetadata.BENUTZER_VERANTWORTLICH_FUER_REGION_ENTITY.ID_REGION__NULLABLE)
	private BCcRegionEO region;

	@Override
	protected Object getBusinessKey() {
		return getIdBenutzerVFRegion();
	}

	/**
	 * @return the idBenutzerVFRegion
	 */
	public BCcBenutzerVFRegionId getIdBenutzerVFRegion() {
		return idBenutzerVFRegion;
	}

	/**
	 * @return the idRegion
	 */
	public Long getIdRegion() {
		return idRegion;
	}

	/**
	 * @param aId	Region ID
	 */
	public void setIdRegion(BCcBenutzerVFRegionId aId) {
		idBenutzerVFRegion = aId;
	}

	/**
	 * @return the benutzer
	 */
	public BCcBenutzerEO getBenutzer() {
		return benutzer;
	}

	/**
	 * @param aBenutzer the benutzer
	 */
	public void setBenutzer(BCcBenutzerEO aBenutzer) {
		benutzer = aBenutzer;
	}

	/**
	 * @return the region
	 */
	public BCcRegionEO getRegion() {
		return region;
	}

	/**
	 * @param aRegion the region
	 */
	public void setRegion(BCcRegionEO aRegion) {
		region = aRegion;
		if (aRegion != null)
		{
			this.idRegion = aRegion.getIdRegion();
		}
	}
}
