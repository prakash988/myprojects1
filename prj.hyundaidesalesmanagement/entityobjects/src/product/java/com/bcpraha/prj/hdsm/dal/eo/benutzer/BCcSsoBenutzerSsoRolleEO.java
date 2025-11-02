package com.bcpraha.prj.hdsm.dal.eo.benutzer;

import javax.persistence.EmbeddedId;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.hdsm.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.hdsm.dal.eo.keys.BCcSsoBenutzerRolleId;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgDbMetadata;

/**
 * <p>
 * Title: {@link BCcSsoBenutzerSsoRolleEO}
 * </p>
 * <p>
 * Description: External user role EO
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 1/18/2019 2:48 PM
 */
@Entity
@Table(name = BCcgDbMetadata.SSO_BENUTZER_SSO_ROLLE_ENTITY.ENTITY_NAME)
public class BCcSsoBenutzerSsoRolleEO extends BCcCommonPersistentEO {

	@EmbeddedId
	private BCcSsoBenutzerRolleId idSsoBenutzerRolle;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgDbMetadata.SSO_BENUTZER_SSO_ROLLE_ENTITY.ID_SSO_BENUTZER__NULLABLE)
	@JoinColumn(name = BCcgDbMetadata.SSO_BENUTZER_SSO_ROLLE_ENTITY.ID_SSO_BENUTZER__NAME, insertable = false, updatable = false)
	@Nullable(value = BCcgDbMetadata.SSO_BENUTZER_SSO_ROLLE_ENTITY.ID_SSO_BENUTZER__NULLABLE)
	private BCcSsoBenutzerEO ssoBenutzer;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgDbMetadata.SSO_BENUTZER_SSO_ROLLE_ENTITY.ID_SSO_ROLLE__NULLABLE)
	@JoinColumn(name = BCcgDbMetadata.SSO_BENUTZER_SSO_ROLLE_ENTITY.ID_SSO_ROLLE__NAME, insertable = false, updatable = false)
	@Nullable(value = BCcgDbMetadata.SSO_BENUTZER_SSO_ROLLE_ENTITY.ID_SSO_ROLLE__NULLABLE)
	private BCcSsoRolleEO ssoBenutzerRolle;

	/**
	 * Default constructor
	 */
	public BCcSsoBenutzerSsoRolleEO() {
		super();
	}

	/**
	 * @return the idSsoBenutzerRolle
	 */
	public BCcSsoBenutzerRolleId getIdSsoBenutzerRolle() {
		return idSsoBenutzerRolle;
	}

	@Override
	protected Object getBusinessKey() {
		return getIdSsoBenutzerRolle();
	}

	/**
	 * @return the externalUserRoleId
	 */
	public Long getExternalUserRoleId() {
		return ssoBenutzerRolle.getItemId();
	}

	/**
	 * @param aId	SSO Benutzer Rolle ID - Rolle defined by external SSO service provider
	 */
	public void setIdSsoBenutzerRolle(BCcSsoBenutzerRolleId aId) {
		idSsoBenutzerRolle = aId;
	}

	/**
	 * @return the ssoBenutzer
	 */
	public BCcSsoBenutzerEO getSsoBenutzer() {
		return ssoBenutzer;
	}

	/**
	 * @param aSsoBenutzer	reference to object of SSO Benutzer
	 */
	public void setSsoBenutzer(BCcSsoBenutzerEO aSsoBenutzer) {
		ssoBenutzer = aSsoBenutzer;
	}

	/**
	 * @return the ssoBenutzerRolle
	 */
	public BCcSsoRolleEO getSsoBenutzerRolle() {
		return ssoBenutzerRolle;
	}

	/**
	 * @param aSsoBenutzerRolle SSO Benutzer Rolle object - Rolle defined by external SSO service provider
	 */
	public void setSsoBenutzerRolle(BCcSsoRolleEO aSsoBenutzerRolle) {
		ssoBenutzerRolle = aSsoBenutzerRolle;
	}
}
