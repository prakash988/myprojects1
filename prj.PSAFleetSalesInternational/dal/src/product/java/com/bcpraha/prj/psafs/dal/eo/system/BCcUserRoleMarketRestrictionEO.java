package com.bcpraha.prj.psafs.dal.eo.system;

import java.util.ArrayList;
import java.util.Collection;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Table;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcUserRoleMarketRestrictionEO}
 * </p>
 * <p>
 * Description: User role market restriction EO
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
@Table(name = BCcgMetadata.DSY_USER_ROLE_MARKET_RESTRICTION_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DSY_USER_ROLE_MARKET_RESTRICTION_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DSY_USER_ROLE_MARKET_RESTRICTION_ENTITY.SEQUENCE_NAME)
})
public class BCcUserRoleMarketRestrictionEO extends BCcCommonPersistentEO implements BCiMarketDependentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DSY_USER_ROLE_MARKET_RESTRICTION_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSY_USER_ROLE_MARKET_RESTRICTION_ENTITY.USER_ROLE_MARKET_RESTRICTION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DSY_USER_ROLE_MARKET_RESTRICTION_ENTITY.USER_ROLE_MARKET_RESTRICTION_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_USER_ROLE_MARKET_RESTRICTION_ENTITY.USER_ROLE_MARKET_RESTRICTION_ID_NULLABLE, unique = true)
	private BCcDataId userRoleMarketRestrictionId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSY_USER_ROLE_MARKET_RESTRICTION_ENTITY.USER_ROLE_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSY_USER_ROLE_MARKET_RESTRICTION_ENTITY.USER_ROLE_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_USER_ROLE_MARKET_RESTRICTION_ENTITY.USER_ROLE_ID_NULLABLE)
	private BCcUserRoleEO userRole;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSY_USER_ROLE_MARKET_RESTRICTION_ENTITY.MARKET_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSY_USER_ROLE_MARKET_RESTRICTION_ENTITY.MARKET_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_USER_ROLE_MARKET_RESTRICTION_ENTITY.MARKET_ID_NULLABLE)
	private BCcMarketEO market;

	@OneToMany(mappedBy = BCcgEntityMetadata.USER_ROLE_MARKET_MANDANT_RESTRICTION_EO.USER_ROLE_MARKET_RESTRICTION, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcUserRoleMarketMandantRestrictionEO> userRoleMarketMandantRestrictionCollection = new ArrayList<>();

	@Override
	protected Object getBusinessKey() {
		return getUserRoleMarketRestrictionId();
	}

	/**
	 * @return the userRoleMarketRestrictionId
	 */
	public BCcDataId getUserRoleMarketRestrictionId() {
		return userRoleMarketRestrictionId;
	}

	/**
	 * @return the userRoleEO
	 */
	public BCcUserRoleEO getUserRole() {
		return userRole;
	}

	/**
	 * @param aUserRoleEO the userRoleEO
	 */
	public void setUserRole(BCcUserRoleEO aUserRoleEO) {
		userRole = aUserRoleEO;
	}

	/**
	 * @return the market
	 */
	public BCcMarketEO getMarket() {
		return market;
	}

	/**
	 * @param aMarket the market
	 */
	public void setMarket(BCcMarketEO aMarket) {
		market = aMarket;
	}

	/**
	 * @return the userRoleMarketMandantRestrictionCollection
	 */
	public Collection<BCcUserRoleMarketMandantRestrictionEO> getUserRoleMarketMandantRestrictionCollection() {
		return userRoleMarketMandantRestrictionCollection;
	}
}
