package com.bcpraha.prj.psafs.dal.eo.contact;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.psafs.bl.common.contact.BCnContactState;
import com.bcpraha.prj.psafs.bl.common.contact.BCnContactTargetType;
import com.bcpraha.prj.psafs.bl.common.contact.BCnContactTrafficLight;
import com.bcpraha.prj.psafs.bl.common.contact.BCnContactType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerBuyPhaseState;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.contact.BCcContactStateEnumUserType;
import com.bcpraha.prj.psafs.dal.common.contact.BCcContactTargetTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.common.contact.BCcContactTrafficLightEnumUserType;
import com.bcpraha.prj.psafs.dal.common.contact.BCcContactTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.common.customer.BCcCustomerBuyPhaseStateEnumUserType;
import com.bcpraha.prj.psafs.dal.common.system.BCcMandantEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>Title: {@link BCcContactForGridEO}</p>
 * <p>Description: Contact for grid EO</p>
 * <p>Copyright: Copyright (c) 2013 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @version $Rev$
 * @date 3.2.2013 20:08:58
 */

@Entity
@Table(name = BCcgMetadata.V_CONTACT_FOR_GRID_ENTITY.ENTITY_NAME)
public class BCcContactForGridEO extends BCcCommonEO {

	@Id
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DCO_CONTACT_ENTITY.CONTACT_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_CONTACT_FOR_GRID_ENTITY.CONTACT_ID_FIELD_NAME, unique = true)
	private BCcDataId contactId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LSY_MARKET_ENTITY.MARKET_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_CONTACT_FOR_GRID_ENTITY.MARKET_ID_FIELD_NAME, nullable = false, insertable = false, updatable = false)
	private BCcDataId marketId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LSY_MANDANT_ENTITY.MANDANT_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_CONTACT_FOR_GRID_ENTITY.MANDANT_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId mandantId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LSY_MARKET_MANDANT_ENTITY.MARKET_MANDANT_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_CONTACT_FOR_GRID_ENTITY.MARKET_MANDANT_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId marketMandantId;

	@Column(name = BCcgMetadata.V_CONTACT_FOR_GRID_ENTITY.MARKET_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String marketName;

	@Type(type = BCcMandantEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_CONTACT_FOR_GRID_ENTITY.MANDANT_CODE_FIELD_NAME, nullable = false, insertable = false, updatable = false)
	private BCnMandant mandant;

	@ManyToOne(fetch = FetchType.LAZY, optional = true)
	@JoinColumn(name = BCcgMetadata.V_CONTACT_FOR_GRID_ENTITY.DEALER_ID_FIELD_NAME, nullable = false, insertable = false, updatable = false)
	private BCcDealerEO dealer;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSY_DEALER_ENTITY.DEALER_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_CONTACT_FOR_GRID_ENTITY.DEALER_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId dealerId;

	@ManyToOne(fetch = FetchType.LAZY, optional = true)
	@JoinColumn(name = BCcgMetadata.V_CONTACT_FOR_GRID_ENTITY.CUSTOMER_ID_FIELD_NAME, nullable = false, insertable = false, updatable = false)
	private BCcCustomerEO customer;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_CONTACT_FOR_GRID_ENTITY.CUSTOMER_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId customerId;

	@Type(type = BCcContactTargetTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_CONTACT_FOR_GRID_ENTITY.CONTACT_TARGET_TYPE_FIELD_NAME, insertable = false, updatable = false)
	private BCnContactTargetType contactTargetType;

	@Column(name = BCcgMetadata.V_CONTACT_FOR_GRID_ENTITY.CONTACT_TARGET_NUMBER_FIELD_NAME, insertable = false, updatable = false)
	private String contactTargetNumber;

	@Column(name = BCcgMetadata.V_CONTACT_FOR_GRID_ENTITY.CONTACT_TARGET_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String contactTargetName;

	@Column(name = BCcgMetadata.V_CONTACT_FOR_GRID_ENTITY.CONTACT_TARGET_TITLE_FIELD_NAME, insertable = false, updatable = false)
	private String contactTargetTitle;

	@Column(name = BCcgMetadata.V_CONTACT_FOR_GRID_ENTITY.CONTACT_TARGET_ZIP_FIELD_NAME, insertable = false, updatable = false)
	private String contactTargetZip;

	@Column(name = BCcgMetadata.V_CONTACT_FOR_GRID_ENTITY.CONTACT_TARGET_CITY_FIELD_NAME, insertable = false, updatable = false)
	private String contactTargetCity;

	@Column(name = BCcgMetadata.V_CONTACT_FOR_GRID_ENTITY.CUSTOMER_CLASSIFICATION_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String customerClassificationName;

	@Type(type = BCcContactTrafficLightEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_CONTACT_FOR_GRID_ENTITY.TRAFFIC_LIGHT_FIELD_NAME, insertable = false, updatable = false)
	private BCnContactTrafficLight trafficLight;

	@Type(type = BCcContactTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_CONTACT_FOR_GRID_ENTITY.CONTACT_TYPE_FIELD_NAME, insertable = false, updatable = false)
	private BCnContactType contactType;

	@Type(type = BCcContactStateEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_CONTACT_FOR_GRID_ENTITY.CONTACT_STATE_FIELD_NAME, insertable = false, updatable = false)
	private BCnContactState contactState;

	@Column(name = BCcgMetadata.V_CONTACT_FOR_GRID_ENTITY.CONTACT_CATEGORY_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String contactCategoryName;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_CONTACT_FOR_GRID_ENTITY.CONTACT_START_DATE_FIELD_NAME, insertable = false, updatable = false)
	private Date contactStartDate;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_CONTACT_FOR_GRID_ENTITY.CONTACT_END_DATE_FIELD_NAME, insertable = false, updatable = false)
	private Date contactEndDate;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DCO_CONTACT_ENTITY.RESPONSIBLE_USER_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_CONTACT_FOR_GRID_ENTITY.RESPONSIBLE_USER_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId responsibleUserId;

	@Column(name = BCcgMetadata.V_CONTACT_FOR_GRID_ENTITY.RESPONSIBLE_USER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String responsibleUserName;

	@Column(name = BCcgMetadata.V_CONTACT_FOR_GRID_ENTITY.CONTACT_CREATED_BY_USER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String contactCreatedByUserName;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_CONTACT_FOR_GRID_ENTITY.CONTACT_CREATED_AT_FIELD_NAME, insertable = false, updatable = false)
	private Date contactCreatedAt;

	@Column(name = BCcgMetadata.V_CONTACT_FOR_GRID_ENTITY.CONTACT_PARTICIPANTS_FIELD_NAME, insertable = false, updatable = false)
	private String contactParticipants;

	@Type(type = BCcCustomerBuyPhaseStateEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_CONTACT_FOR_GRID_ENTITY.CUSTOMER_BUY_PHASE_STATE_FIELD_NAME, insertable = false, updatable = false)
	private BCnCustomerBuyPhaseState customerBuyPhaseState;

	@Column(name = BCcgMetadata.V_CONTACT_FOR_GRID_ENTITY.IS_CONFIDENTIAL_FIELD_NAME, insertable = false, updatable = false)
	private boolean isConfidential;

	/**
	 * Constructs {@link BCcContactForGridEO}
	 */
	public BCcContactForGridEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getContactId();
	}

	/**
	 * @return the contactId
	 */
	public BCcDataId getContactId() {
		return contactId;
	}

	/**
	 * @return the marketId
	 */
	public BCcDataId getMarketId() {
		return marketId;
	}

	/**
	 * @return the mandantId
	 */
	public BCcDataId getMandantId() {
		return mandantId;
	}

	/**
	 * @return the marketMandantId
	 */
	public BCcDataId getMarketMandantId() {
		return marketMandantId;
	}

	/**
	 * @return the market name
	 */
	public String getMarketName() {
		return marketName;
	}

	/**
	 * @return the mandant
	 */
	public BCnMandant getMandant() {
		return mandant;
	}

	/**
	 * @return the dealer
	 */
	public BCcDealerEO getDealer() {
		return dealer;
	}

	/**
	 * @return the dealerId
	 */
	public BCcDataId getDealerId() {
		return dealerId;
	}

	/**
	 * @return the customer
	 */
	public BCcCustomerEO getCustomer() {
		return customer;
	}

	/**
	 * @return the customerId
	 */
	public BCcDataId getCustomerId() {
		return customerId;
	}

	/**
	 * @return the contactTargetType
	 */
	public BCnContactTargetType getContactTargetType() {
		return contactTargetType;
	}

	/**
	 * @return the contactTargetNumber
	 */
	public String getContactTargetNumber() {
		return contactTargetNumber;
	}

	/**
	 * @return the contactTargetName
	 */
	public String getContactTargetName() {
		return contactTargetName;
	}

	/**
	 * @return the contactTargetTitle
	 */
	public String getContactTargetTitle() {
		return contactTargetTitle;
	}

	/**
	 * @return the contactTargetZip
	 */
	public String getContactTargetZip() {
		return contactTargetZip;
	}

	/**
	 * @return the contactTargetCity
	 */
	public String getContactTargetCity() {
		return contactTargetCity;
	}

	/**
	 * @return the customerClassificationName
	 */
	public String getCustomerClassificationName() {
		return customerClassificationName;
	}

	/**
	 * @return the trafficLight
	 */
	public BCnContactTrafficLight getTrafficLight() {
		return trafficLight;
	}

	/**
	 * @return the contactType
	 */
	public BCnContactType getContactType() {
		return contactType;
	}

	/**
	 * @return the contactState
	 */
	public BCnContactState getContactState() {
		return contactState;
	}

	/**
	 * @return the contactCategoryName
	 */
	public String getContactCategoryName() {
		return contactCategoryName;
	}

	/**
	 * @return the contactStartDate
	 */
	public Date getContactStartDate() {
		return contactStartDate;
	}

	/**
	 * @return the contactEndDate
	 */
	public Date getContactEndDate() {
		return contactEndDate;
	}

	/**
	 * @return the responsibleUserId
	 */
	public BCcDataId getResponsibleUserId() {
		return responsibleUserId;
	}

	/**
	 * @return the responsibleUserName
	 */
	public String getResponsibleUserName() {
		return responsibleUserName;
	}

	/**
	 * @return the contactCreatedByUserName
	 */
	public String getContactCreatedByUserName() {
		return contactCreatedByUserName;
	}

	/**
	 * @return the contactCreatedAt
	 */
	public Date getContactCreatedAt() {
		return contactCreatedAt;
	}

	/**
	 * @return the contactParticipants
	 */
	public String getContactParticipants() {
		return contactParticipants;
	}

	/**
	 * @return the customerBuyPhaseState
	 */
	public BCnCustomerBuyPhaseState getCustomerBuyPhaseState() {
		return customerBuyPhaseState;
	}

	/**
	 * @return the isConfidential
	 */
	public boolean isConfidential() {
		return isConfidential;
	}

}
