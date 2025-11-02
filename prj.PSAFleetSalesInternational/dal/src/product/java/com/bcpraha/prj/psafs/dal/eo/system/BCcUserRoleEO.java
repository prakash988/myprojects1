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
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>Title: {@link BCcUserRoleEO}</p>
 * <p>Description: User role EO</p>
 * <p>Copyright: Copyright (c) 2013 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @version $Rev$
 * @date 1.2.2013 19:29:58
 */

@Entity
@Table(name = BCcgMetadata.DSY_USER_ROLE_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DSY_USER_ROLE_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DSY_USER_ROLE_ENTITY.SEQUENCE_NAME)
})
public class BCcUserRoleEO extends BCcCommonPersistentEO implements BCiMandantDependentEO, BCiMarketDependentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DSY_USER_ROLE_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSY_USER_ROLE_ENTITY.USER_ROLE_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DSY_USER_ROLE_ENTITY.USER_ROLE_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_USER_ROLE_ENTITY.USER_ROLE_ID_NULLABLE, unique = true)
	private BCcDataId userRoleId;

	@Nullable(BCcgMetadata.DSY_USER_ROLE_ENTITY.USER_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSY_USER_ROLE_ENTITY.USER_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSY_USER_ROLE_ENTITY.USER_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_USER_ROLE_ENTITY.USER_ID_NULLABLE)
	private BCcUserEO user;

	@Nullable(BCcgMetadata.DSY_USER_ROLE_ENTITY.USER_ROLE_DEF_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSY_USER_ROLE_ENTITY.USER_ROLE_DEF_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSY_USER_ROLE_ENTITY.USER_ROLE_DEF_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_USER_ROLE_ENTITY.USER_ROLE_DEF_ID_NULLABLE)
	private BCcUserRoleDefinitionEO userRoleDefinition;

	@Nullable(BCcgMetadata.DSY_USER_ROLE_ENTITY.MARKET_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSY_USER_ROLE_ENTITY.MARKET_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSY_USER_ROLE_ENTITY.MARKET_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_USER_ROLE_ENTITY.MARKET_ID_NULLABLE)
	private BCcMarketEO market;

	@Nullable(BCcgMetadata.DSY_USER_ROLE_ENTITY.MANDANT_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSY_USER_ROLE_ENTITY.MANDANT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSY_USER_ROLE_ENTITY.MANDANT_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_USER_ROLE_ENTITY.MANDANT_ID_NULLABLE)
	private BCcMandantEO mandant;

	@Nullable(BCcgMetadata.DSY_USER_ROLE_ENTITY.DEALER_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSY_USER_ROLE_ENTITY.DEALER_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSY_USER_ROLE_ENTITY.DEALER_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_USER_ROLE_ENTITY.DEALER_ID_NULLABLE)
	private BCcDealerEO dealer;

	@Nullable(BCcgMetadata.DSY_USER_ROLE_ENTITY.IS_CONFIDENTIAL_DATA_ACCESSIBLE_NULLABLE)
	@Column(name = BCcgMetadata.DSY_USER_ROLE_ENTITY.IS_CONFIDENTIAL_DATA_ACCESSIBLE_FIELD_NAME, nullable = BCcgMetadata.DSY_USER_ROLE_ENTITY.IS_CONFIDENTIAL_DATA_ACCESSIBLE_NULLABLE)
	private boolean isConfidentialDataAccessible;

	@OneToMany(mappedBy = BCcgEntityMetadata.USER_ROLE_PROPERTIES_EO.USER_ROLE, fetch = FetchType.LAZY, cascade = CascadeType.ALL, orphanRemoval = true)
	private final Collection<BCcUserRolePropertiesEO> userRolePropertiesCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.USER_ROLE_MARKET_RESTRICTION_EO.USER_ROLE, fetch = FetchType.LAZY, cascade = CascadeType.ALL, orphanRemoval = true)
	private final Collection<BCcUserRoleMarketRestrictionEO> userRoleMarketRestrictionCollection = new ArrayList<>();

	/**
	 * Constructs {@link BCcUserRoleEO}
	 */
	public BCcUserRoleEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getUserRoleId();
	}

	/**
	 * @return the userRoleId
	 */
	public BCcDataId getUserRoleId() {
		return userRoleId;
	}

	/**
	 * @return the user
	 */
	public BCcUserEO getUser() {
		return user;
	}

	/**
	 * @param aUser the user to set
	 */
	public void setUser(BCcUserEO aUser) {
		user = aUser;
	}

	/**
	 * @return the userRoleDefinition
	 */
	public BCcUserRoleDefinitionEO getUserRoleDefinition() {
		return userRoleDefinition;
	}

	/**
	 * @param aUserRoleDefinition the userRoleDefinition to set
	 */
	public void setUserRoleDefinition(BCcUserRoleDefinitionEO aUserRoleDefinition) {
		userRoleDefinition = aUserRoleDefinition;
	}

	/**
	 * @return the market
	 */
	@Override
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

	/**
	 * @return the dealer
	 */
	public BCcDealerEO getDealer() {
		return dealer;
	}

	/**
	 * @param aDealer the dealer
	 */
	public void setDealer(BCcDealerEO aDealer) {
		dealer = aDealer;
	}

	/**
	 * @return is confidential data access allowed
	 */
	public boolean isConfidentialDataAccessible() {
		return isConfidentialDataAccessible;
	}

	/**
	 * @param aConfidentialDataAccessAllowed is confidential data access allowed
	 */
	public void setConfidentialDataAccessAllowed(boolean aConfidentialDataAccessAllowed) {
		isConfidentialDataAccessible = aConfidentialDataAccessAllowed;
	}

	/**
	 * @return user role properties
	 */
	public Collection<BCcUserRolePropertiesEO> getUserRolePropertiesCollection() {
		return userRolePropertiesCollection;
	}

	/**
	 * @return the userRoleMarketRestrictionCollection
	 */
	public Collection<BCcUserRoleMarketRestrictionEO> getUserRoleMarketRestrictionCollection() {
		return userRoleMarketRestrictionCollection;
	}
}
