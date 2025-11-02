package com.bcpraha.prj.hdsm.dal.eo.keys;

import java.io.Serializable;
import java.util.Objects;

import javax.persistence.Column;
import javax.persistence.Embeddable;

import com.bcpraha.common.hibernate.eo.BCcAbstractCommonEO;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgDbMetadata;

/**
 * <p>
 * Title: {@link BCcVFDistriktId}
 * </p>
 * <p>
 * Description: User district composite key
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
public class BCcVFDistriktId extends BCcAbstractCommonEO implements Serializable, Cloneable {

	@Column(name = BCcgDbMetadata.BENUTZER_VERANTWORTLICH_FUER_DISTRIKT_ENTITY.ID_BENUTZER__NAME)
	private Long idBenutzer;

	@Column(name = BCcgDbMetadata.BENUTZER_VERANTWORTLICH_FUER_DISTRIKT_ENTITY.ID_DISTRIKT__NAME)
	private Long idDistrikt;

	/**
	 * Default constructor
	 */
	public BCcVFDistriktId() {
		super();
	}

	/**
	 * Constructor - composite key consist ID Benutzer and ID Distrikt
	 *
	 * @param aIdBenutzer	Benutzer ID
	 * @param aIdDistrikt	Distrikt ID
	 */
	public BCcVFDistriktId(Long aIdBenutzer, Long aIdDistrikt) {
		idBenutzer = aIdBenutzer;
		idDistrikt = aIdDistrikt;
	}

	@Override
	protected Object getBusinessKey() {
		return getIdBenutzer() + ";" + getIdDistrikt();
	}

	/**
	 * @return Benutzer ID
	 */
	public Long getIdBenutzer() {
		return idBenutzer;
	}

	/**
	 * @return Distrikt ID
	 */
	public Long getIdDistrikt() {
		return idDistrikt;
	}

	@Override
	public boolean equals(Object aObject) {
		if (this == aObject)
			return true;
		if (!(aObject instanceof BCcVFDistriktId))
			return false;
		BCcVFDistriktId that = (BCcVFDistriktId) aObject;
		return Objects.equals(getIdBenutzer(), that.getIdBenutzer()) &&
				Objects.equals(getIdDistrikt(), that.getIdDistrikt());
	}

	@Override
	public int hashCode() {
		return Objects.hash(getIdBenutzer(), getIdDistrikt());
	}
}
