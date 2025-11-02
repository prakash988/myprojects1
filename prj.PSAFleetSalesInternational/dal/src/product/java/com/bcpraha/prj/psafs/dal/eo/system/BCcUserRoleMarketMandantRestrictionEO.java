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
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcUserRoleMarketMandantRestrictionEO}
 * </p>
 * <p>
 * Description: User role market mandant restriction EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 18.08.2020 13:56
 */
@Entity
@Table(name = BCcgMetadata.DSY_USER_ROLE_MARKET_MANDANT_RESTRICTION_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DSY_USER_ROLE_MARKET_MANDANT_RESTRICTION_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DSY_USER_ROLE_MARKET_MANDANT_RESTRICTION_ENTITY.SEQUENCE_NAME)
})
public class BCcUserRoleMarketMandantRestrictionEO extends BCcCommonPersistentEO implements BCiMandantDependentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DSY_USER_ROLE_MARKET_MANDANT_RESTRICTION_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSY_USER_ROLE_MARKET_MANDANT_RESTRICTION_ENTITY.USER_ROLE_MARKET_MANDANT_RESTRICTION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DSY_USER_ROLE_MARKET_MANDANT_RESTRICTION_ENTITY.USER_ROLE_MARKET_MANDANT_RESTRICTION_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_USER_ROLE_MARKET_MANDANT_RESTRICTION_ENTITY.USER_ROLE_MARKET_MANDANT_RESTRICTION_ID_NULLABLE, unique = true)
	private BCcDataId userRoleMarketMandantRestrictionId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSY_USER_ROLE_MARKET_MANDANT_RESTRICTION_ENTITY.USER_ROLE_MARKET_RESTRICTION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSY_USER_ROLE_MARKET_MANDANT_RESTRICTION_ENTITY.USER_ROLE_MARKET_RESTRICTION_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_USER_ROLE_MARKET_MANDANT_RESTRICTION_ENTITY.USER_ROLE_MARKET_RESTRICTION_ID_NULLABLE)
	private BCcUserRoleMarketRestrictionEO userRoleMarketRestriction;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSY_USER_ROLE_MARKET_MANDANT_RESTRICTION_ENTITY.MANDANT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSY_USER_ROLE_MARKET_MANDANT_RESTRICTION_ENTITY.MANDANT_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_USER_ROLE_MARKET_MANDANT_RESTRICTION_ENTITY.MANDANT_ID_NULLABLE)
	private BCcMandantEO mandant;

	/**
	 * {@link BCcUserRoleMarketMandantRestrictionEO}
	 */
	public BCcUserRoleMarketMandantRestrictionEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getUserRoleMarketMandantRestrictionId();
	}

	/**
	 * @return the userRoleMarketMandantRestrictionId
	 */
	public BCcDataId getUserRoleMarketMandantRestrictionId() {
		return userRoleMarketMandantRestrictionId;
	}

	/**
	 * @return the userRoleMarketRestriction
	 */
	public BCcUserRoleMarketRestrictionEO getUserRoleMarketRestriction() {
		return userRoleMarketRestriction;
	}

	/**
	 * @param aUserRoleMarketRestriction the userRoleMarketRestriction
	 */
	public void setUserRoleMarketRestriction(BCcUserRoleMarketRestrictionEO aUserRoleMarketRestriction) {
		userRoleMarketRestriction = aUserRoleMarketRestriction;
	}

	/**
	 * @return the mandant
	 */
	@Override
	public BCcMandantEO getMandant() {
		return mandant;
	}

	/**
	 * @param aMandant the mandant
	 */
	public void setMandant(BCcMandantEO aMandant) {
		mandant = aMandant;
	}
}
