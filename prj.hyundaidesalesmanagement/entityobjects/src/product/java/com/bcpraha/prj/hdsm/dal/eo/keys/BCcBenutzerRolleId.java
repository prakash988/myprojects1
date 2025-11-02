package com.bcpraha.prj.hdsm.dal.eo.keys;

import java.io.Serializable;
import java.util.Objects;

import javax.persistence.Column;
import javax.persistence.Embeddable;

import com.bcpraha.common.hibernate.eo.BCcAbstractCommonEO;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgDbMetadata;

/**
 * <p>
 * Title: {@link BCcBenutzerRolleId}
 * </p>
 * <p>
 * Description: User role composite key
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
public class BCcBenutzerRolleId extends BCcAbstractCommonEO implements Serializable, Cloneable {

	@Column(name = BCcgDbMetadata.BENUTZER_ROLLE_ENTITY.ID_BENUTZER__NAME)
	private Long idBenutzer;

	@Column(name = BCcgDbMetadata.BENUTZER_ROLLE_ENTITY.ID_ROLLE__NAME)
	private Long idRolle;

	/**
	 * Constructs {@link BCcBenutzerRolleId}
	 */
	public BCcBenutzerRolleId() {
		super();
	}

	/**
	 * Constructs {@link BCcBenutzerRolleId}
	 *
	 * @param aIdBenutzer	Benutzer ID
	 * @param aIdRolle	Benutzer Rolle ID
	 */
	public BCcBenutzerRolleId(Long aIdBenutzer, Long aIdRolle) {
		this.idBenutzer = aIdBenutzer;
		this.idRolle = aIdRolle;
	}

	@Override
	protected Object getBusinessKey() {
		return this.getIdBenutzer() + ";" + getIdRolle();
	}

	/**
	 * @return Benutzer ID
	 */
	public Long getIdBenutzer() {
		return idBenutzer;
	}

	/**
	 * @return Benutzer Rolle ID
	 */
	public Long getIdRolle() {
		return idRolle;
	}

	@Override
	public boolean equals(Object aObject) {
		if (this == aObject) return true;
		if (!(aObject instanceof BCcBenutzerRolleId)) return false;
		BCcBenutzerRolleId that = (BCcBenutzerRolleId) aObject;
		return Objects.equals(getIdBenutzer(), that.getIdBenutzer()) &&
				Objects.equals(getIdRolle(), that.getIdRolle());
	}

	@Override
	public int hashCode() {
		return Objects.hash(getIdBenutzer(), getIdRolle());
	}
}
