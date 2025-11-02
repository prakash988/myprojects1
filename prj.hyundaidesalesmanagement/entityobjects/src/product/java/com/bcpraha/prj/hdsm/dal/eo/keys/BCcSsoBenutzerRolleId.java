package com.bcpraha.prj.hdsm.dal.eo.keys;

import java.io.Serializable;
import java.util.Objects;

import javax.persistence.Column;
import javax.persistence.Embeddable;

import com.bcpraha.common.hibernate.eo.BCcAbstractCommonEO;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgDbMetadata;

/**
 * <p>
 * Title: {@link BCcSsoBenutzerRolleId}
 * </p>
 * <p>
 * Description: SSO User Role composite key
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
public class BCcSsoBenutzerRolleId extends BCcAbstractCommonEO implements Serializable, Cloneable {

	@Column(name = BCcgDbMetadata.SSO_BENUTZER_SSO_ROLLE_ENTITY.ID_SSO_BENUTZER__NAME)
	private Long idBenutzer;

	@Column(name = BCcgDbMetadata.SSO_BENUTZER_SSO_ROLLE_ENTITY.ID_SSO_ROLLE__NAME)
	private Long idRolle;

	/**
	 * Default constructor
	 */
	public BCcSsoBenutzerRolleId() {
		super();
	}

	/**
	 * Constructor - composite key consist ID Benutzer and ID Distrikt
	 *
	 * @param aIdBenutzer	Benutzer ID
	 * @param aIdRolle	Benutzer Rolle ID
	 */
	public BCcSsoBenutzerRolleId(Long aIdBenutzer, Long aIdRolle) {
		idBenutzer = aIdBenutzer;
		idRolle = aIdRolle;
	}

	@Override
	protected Object getBusinessKey() {
		return getIdBenutzer() + ";" + getIdRolle();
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
		if (this == aObject)
			return true;
		if (!(aObject instanceof BCcSsoBenutzerRolleId))
			return false;
		BCcSsoBenutzerRolleId that = (BCcSsoBenutzerRolleId) aObject;
		return Objects.equals(getIdBenutzer(), that.getIdBenutzer()) &&
				Objects.equals(getIdRolle(), that.getIdRolle());
	}

	@Override
	public int hashCode() {
		return Objects.hash(getIdBenutzer(), getIdRolle());
	}
}
