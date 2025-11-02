package com.bcpraha.prj.psafs.dal.eo.system;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcUserRolePropertiesEO}
 * </p>
 * <p>
 * Description: User role properties
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 21.02.2022 12:16
 */
@Entity
@Table(name = BCcgMetadata.DSY_USER_ROLE_PROPERTIES_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DSY_USER_ROLE_PROPERTIES_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DSY_USER_ROLE_PROPERTIES_ENTITY.SEQUENCE_NAME)
})
public class BCcUserRolePropertiesEO extends BCcCommonPersistentEO implements BCiMarketMandantDependentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DSY_USER_ROLE_PROPERTIES_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSY_USER_ROLE_PROPERTIES_ENTITY.USER_ROLE_PROPERTIES_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DSY_USER_ROLE_PROPERTIES_ENTITY.USER_ROLE_PROPERTIES_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_USER_ROLE_PROPERTIES_ENTITY.USER_ROLE_PROPERTIES_ID_NULLABLE, unique = true)
	private BCcDataId userRolePropertiesId;

	@Nullable(BCcgMetadata.DSY_USER_ROLE_PROPERTIES_ENTITY.USER_ROLE_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSY_USER_ROLE_PROPERTIES_ENTITY.USER_ROLE_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSY_USER_ROLE_PROPERTIES_ENTITY.USER_ROLE_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_USER_ROLE_PROPERTIES_ENTITY.USER_ROLE_ID_NULLABLE)
	private BCcUserRoleEO userRole;

	@Nullable(BCcgMetadata.DSY_USER_ROLE_PROPERTIES_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSY_USER_ROLE_PROPERTIES_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSY_USER_ROLE_PROPERTIES_ENTITY.MARKET_MANDANT_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_USER_ROLE_PROPERTIES_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	private BCcMarketMandantEO marketMandant;

	@Nullable(BCcgMetadata.DSY_USER_ROLE_PROPERTIES_ENTITY.IS_LKAM_NULLABLE)
	@Column(name = BCcgMetadata.DSY_USER_ROLE_PROPERTIES_ENTITY.IS_LKAM_FIELD_NAME, nullable = BCcgMetadata.DSY_USER_ROLE_PROPERTIES_ENTITY.IS_LKAM_NULLABLE)
	private boolean isLkam;

	@Override
	protected Object getBusinessKey() {
		return getUserRolePropertiesId();
	}

	/**
	 * Gets user role properties id.
	 *
	 * @return the user role properties id
	 */
	public BCcDataId getUserRolePropertiesId() {
		return userRolePropertiesId;
	}

	/**
	 * Gets user role.
	 *
	 * @return the user role
	 */
	public BCcUserRoleEO getUserRole() {
		return userRole;
	}

	/**
	 * Sets user role.
	 *
	 * @param aUserRole the  user role
	 */
	public void setUserRole(BCcUserRoleEO aUserRole) {
		userRole = aUserRole;
	}

	@Override
	public BCcMarketMandantEO getMarketMandant() {
		return marketMandant;
	}

	/**
	 * Sets market mandant.
	 *
	 * @param aMarketMandant the market mandant
	 */
	public void setMarketMandant(BCcMarketMandantEO aMarketMandant) {
		marketMandant = aMarketMandant;
	}

	/**
	 * Is lkam boolean.
	 *
	 * @return the boolean
	 */
	public boolean isLkam() {
		return isLkam;
	}

	/**
	 * Sets lkam.
	 *
	 * @param aLkam the lkam
	 */
	public void setLkam(boolean aLkam) {
		isLkam = aLkam;
	}

}
