package com.bcpraha.prj.hdsm.dal.eo.keys;

import java.io.Serializable;
import java.util.Objects;

import javax.persistence.Column;
import javax.persistence.Embeddable;

import com.bcpraha.common.hibernate.eo.BCcAbstractCommonEO;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgDbMetadata;

/**
 * <p>
 * Title: {@link BCcBenutzerVFRegionId}
 * </p>
 * <p>
 * Description: User Region composite key
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 1/25/2019 8:09 AM
 */
@Embeddable
public class BCcBenutzerVFRegionId extends BCcAbstractCommonEO implements Serializable, Cloneable {

	@Column(name = BCcgDbMetadata.BENUTZER_VERANTWORTLICH_FUER_REGION_ENTITY.ID_BENUTZER__NAME)
	private Long idBenutzer;

	@Column(name = BCcgDbMetadata.BENUTZER_VERANTWORTLICH_FUER_REGION_ENTITY.ID_REGION__NAME)
	private Long idRegion;

	/**
	 * Default constructor
	 */
	public BCcBenutzerVFRegionId() {
		super();
	}

	/**
	 * Constructor - composite key consist ID Benutzer and ID Distrikt
	 *
	 * @param aIdBenutzer	Benutzer ID
	 * @param aIdRegion	Region ID
	 */
	public BCcBenutzerVFRegionId(Long aIdBenutzer, Long aIdRegion) {
		idBenutzer = aIdBenutzer;
		idRegion = aIdRegion;
	}

	@Override
	protected Object getBusinessKey() {
		return getIdBenutzer() + ";" + getIdRegion();
	}

	/**
	 * @return Benutzer ID
	 */
	public Long getIdBenutzer() {
		return idBenutzer;
	}

	/**
	 * @return Region ID
	 */
	public Long getIdRegion() {
		return idRegion;
	}

	@Override
	public boolean equals(Object aObject) {
		if (this == aObject)
			return true;
		if (!(aObject instanceof BCcBenutzerVFRegionId))
			return false;
		BCcBenutzerVFRegionId that = (BCcBenutzerVFRegionId) aObject;
		return Objects.equals(getIdBenutzer(), that.getIdBenutzer()) &&
				Objects.equals(getIdRegion(), that.getIdRegion());
	}

	@Override
	public int hashCode() {
		return Objects.hash(getIdBenutzer(), getIdRegion());
	}
}
