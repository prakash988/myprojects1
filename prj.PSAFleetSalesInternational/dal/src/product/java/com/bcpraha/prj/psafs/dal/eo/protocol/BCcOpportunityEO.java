package com.bcpraha.prj.psafs.dal.eo.protocol;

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
import javax.validation.constraints.Size;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnOpportunityState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnOpportunityType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.protocol.BCcOpportunityStateEnumUserType;
import com.bcpraha.prj.psafs.dal.common.protocol.BCcOpportunityTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcOpportunityEO}
 * </p>
 * <p>
 * Description: External opportunity EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 05.09.2022 15:14
 */
@Entity
@Table(name = BCcgMetadata.DPR_OPPORTUNITY_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPR_OPPORTUNITY_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPR_OPPORTUNITY_ENTITY.SEQUENCE_NAME)
})
public class BCcOpportunityEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DPR_OPPORTUNITY_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_OPPORTUNITY_ENTITY.OPPORTUNITY_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DPR_OPPORTUNITY_ENTITY.OPPORTUNITY_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_OPPORTUNITY_ENTITY.OPPORTUNITY_ID_NULLABLE, unique = true)
	private BCcDataId opportunityId;

	@Nullable(BCcgMetadata.DPR_OPPORTUNITY_ENTITY.OPPORTUNITY_CODE_NULLABLE)
	@Size(max = BCcgMetadata.DPR_OPPORTUNITY_ENTITY.OPPORTUNITY_CODE_LENGTH)
	@Column(name = BCcgMetadata.DPR_OPPORTUNITY_ENTITY.OPPORTUNITY_CODE_FIELD_NAME, nullable = BCcgMetadata.DPR_OPPORTUNITY_ENTITY.OPPORTUNITY_CODE_NULLABLE, length = BCcgMetadata.DPR_OPPORTUNITY_ENTITY.OPPORTUNITY_CODE_LENGTH)
	private String opportunityCode;

	@Nullable(BCcgMetadata.DPR_OPPORTUNITY_ENTITY.CUSTOMER_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_OPPORTUNITY_ENTITY.CUSTOMER_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_OPPORTUNITY_ENTITY.CUSTOMER_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_OPPORTUNITY_ENTITY.CUSTOMER_ID_NULLABLE)
	private BCcCustomerEO customer;

	@Nullable(BCcgMetadata.DPR_OPPORTUNITY_ENTITY.DEALER_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_OPPORTUNITY_ENTITY.DEALER_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_OPPORTUNITY_ENTITY.DEALER_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_OPPORTUNITY_ENTITY.DEALER_ID_NULLABLE)
	private BCcDealerEO dealer;

	@Nullable(BCcgMetadata.DPR_OPPORTUNITY_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_OPPORTUNITY_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_OPPORTUNITY_ENTITY.MARKET_MANDANT_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_OPPORTUNITY_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	private BCcMarketMandantEO marketMandant;

	@Nullable(BCcgMetadata.DPR_OPPORTUNITY_ENTITY.OPPORTUNITY_NAME_NULLABLE)
	@Size(max = BCcgMetadata.DPR_OPPORTUNITY_ENTITY.OPPORTUNITY_NAME_LENGTH)
	@Column(name = BCcgMetadata.DPR_OPPORTUNITY_ENTITY.OPPORTUNITY_NAME_FIELD_NAME, nullable = BCcgMetadata.DPR_OPPORTUNITY_ENTITY.OPPORTUNITY_NAME_NULLABLE, length = BCcgMetadata.DPR_OPPORTUNITY_ENTITY.OPPORTUNITY_NAME_LENGTH)
	private String opportunityName;

	@Nullable(BCcgMetadata.DPR_OPPORTUNITY_ENTITY.OPPORTUNITY_TYPE_NULLABLE)
	@Type(type = BCcOpportunityTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DPR_OPPORTUNITY_ENTITY.OPPORTUNITY_TYPE_FIELD_NAME, nullable = BCcgMetadata.DPR_OPPORTUNITY_ENTITY.OPPORTUNITY_TYPE_NULLABLE)
	private BCnOpportunityType opportunityType;

	@Nullable(BCcgMetadata.DPR_OPPORTUNITY_ENTITY.OPPORTUNITY_STATE_NULLABLE)
	@Type(type = BCcOpportunityStateEnumUserType.PATH)
	@Column(name = BCcgMetadata.DPR_OPPORTUNITY_ENTITY.OPPORTUNITY_STATE_FIELD_NAME, nullable = BCcgMetadata.DPR_OPPORTUNITY_ENTITY.OPPORTUNITY_STATE_NULLABLE)
	private BCnOpportunityState opportunityState;

	@OneToMany(mappedBy = BCcgEntityMetadata.OPPORTUNITY_PROTOCOL_EO.OPPORTUNITY, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcOpportunityProtocolEO> opportunityProtocolCollection = new ArrayList<>();

	/**
	 * {@link BCcOpportunityEO}
	 */
	public BCcOpportunityEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getOpportunityId();
	}

	/**
	 * Gets external opportunity id.
	 *
	 * @return the external opportunity id
	 */
	public BCcDataId getOpportunityId() {
		return opportunityId;
	}

	/**
	 * Gets opportunity code.
	 *
	 * @return opportunity code
	 */
	public String getOpportunityCode() {
		return opportunityCode;
	}

	/**
	 * Sets opportunity code.
	 *
	 * @param aOpportunityCode opportunity code
	 */
	public void setOpportunityCode(String aOpportunityCode) {
		opportunityCode = aOpportunityCode;
	}

	/**
	 * Gets customer.
	 *
	 * @return the customer
	 */
	public BCcCustomerEO getCustomer() {
		return customer;
	}

	/**
	 * Sets customer.
	 *
	 * @param aCustomer the customer
	 */
	public void setCustomer(BCcCustomerEO aCustomer) {
		customer = aCustomer;
	}

	/**
	 * Gets dealer
	 *
	 * @return dealer
	 */
	public BCcDealerEO getDealer() {
		return dealer;
	}

	/**
	 * Sets dealer
	 *
	 * @param aDealer dealer
	 */
	public void setDealer(BCcDealerEO aDealer) {
		dealer = aDealer;
	}

	/**
	 * Gets market mandant.
	 *
	 * @return the market mandant
	 */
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
	 * @return the opportunityName
	 */
	public String getOpportunityName() {
		return opportunityName;
	}

	/**
	 * @param aOpportunityName the opportunityName
	 */
	public void setOpportunityName(String aOpportunityName) {
		opportunityName = aOpportunityName;
	}

	/**
	 * Gets opportunity type.
	 *
	 * @return the opportunity type
	 */
	public BCnOpportunityType getOpportunityType() {
		return opportunityType;
	}

	/**
	 * Sets opportunity type.
	 *
	 * @param aOpportunityType the opportunity type
	 */
	public void setOpportunityType(BCnOpportunityType aOpportunityType) {
		opportunityType = aOpportunityType;
	}

	/**
	 * Gets opportunity state.
	 *
	 * @return the opportunity state
	 */
	public BCnOpportunityState getOpportunityState() {
		return opportunityState;
	}

	/**
	 * Sets opportunity state.
	 *
	 * @param aOpportunityState the opportunity state
	 */
	public void setOpportunityState(BCnOpportunityState aOpportunityState) {
		opportunityState = aOpportunityState;
	}

	/**
	 * Gets opportunity protocol collection.
	 *
	 * @return opportunity protocol collection
	 */
	public Collection<BCcOpportunityProtocolEO> getOpportunityProtocolCollection() {
		return opportunityProtocolCollection;
	}
}
