package com.bcpraha.prj.psafs.dal.eo.customer;

import java.util.Date;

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
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcConsentToPersonalDataProcessingEO}
 * </p>
 * <p>
 * Description: Consent to personal data processing EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author Roman Kunovsky
 * @date 1.2.2013 19:29:58
 * @version $Rev$
 */

@Entity
@Table(name = BCcgMetadata.DCU_CONSENT_TO_PERSONAL_DATA_PROCESSING_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DCU_CONSENT_TO_PERSONAL_DATA_PROCESSING_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME_PARAM, value = BCcgMetadata.DCU_CONSENT_TO_PERSONAL_DATA_PROCESSING_ENTITY.SEQUENCE_NAME)
})
public class BCcConsentToPersonalDataProcessingEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.TABLE, generator = BCcgMetadata.DCU_CONSENT_TO_PERSONAL_DATA_PROCESSING_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DCU_CONSENT_TO_PERSONAL_DATA_PROCESSING_ENTITY.CONSENT_TO_PERSONAL_DATA_PROCESSING_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DCU_CONSENT_TO_PERSONAL_DATA_PROCESSING_ENTITY.CONSENT_TO_PERSONAL_DATA_PROCESSING_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CONSENT_TO_PERSONAL_DATA_PROCESSING_ENTITY.CONSENT_TO_PERSONAL_DATA_PROCESSING_ID_NULLABLE, unique = true)
	private BCcDataId consentToPersonalDataProcessingId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCU_CONSENT_TO_PERSONAL_DATA_PROCESSING_ENTITY.CUSTOMER_PERSON_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCU_CONSENT_TO_PERSONAL_DATA_PROCESSING_ENTITY.CUSTOMER_PERSON_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CONSENT_TO_PERSONAL_DATA_PROCESSING_ENTITY.CUSTOMER_PERSON_ID_NULLABLE)
	private BCcCustomerPersonEO customerPerson;

	@Nullable(BCcgMetadata.DCU_CONSENT_TO_PERSONAL_DATA_PROCESSING_ENTITY.CONSENT_GIVEN_NULLABLE)
	@Column(name = BCcgMetadata.DCU_CONSENT_TO_PERSONAL_DATA_PROCESSING_ENTITY.CONSENT_GIVEN_FIELD_NAME, nullable = BCcgMetadata.DCU_CONSENT_TO_PERSONAL_DATA_PROCESSING_ENTITY.CONSENT_GIVEN_NULLABLE)
	private Boolean consentGiven;
	
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCU_CONSENT_TO_PERSONAL_DATA_PROCESSING_ENTITY.CONSENT_CHANGED_BY_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCU_CONSENT_TO_PERSONAL_DATA_PROCESSING_ENTITY.CONSENT_CHANGED_BY_FIELD_NAME, nullable = BCcgMetadata.DCU_CONSENT_TO_PERSONAL_DATA_PROCESSING_ENTITY.CONSENT_CHANGED_BY_NULLABLE)
	private BCcUserEO consentChangedBy;

	@Nullable(BCcgMetadata.DCU_CONSENT_TO_PERSONAL_DATA_PROCESSING_ENTITY.CONSENT_CHANGED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DCU_CONSENT_TO_PERSONAL_DATA_PROCESSING_ENTITY.CONSENT_CHANGED_AT_FIELD_NAME, nullable = BCcgMetadata.DCU_CONSENT_TO_PERSONAL_DATA_PROCESSING_ENTITY.CONSENT_CHANGED_AT_NULLABLE)
	private Date consentChangedAt;

	@Nullable(BCcgMetadata.DCU_CONSENT_TO_PERSONAL_DATA_PROCESSING_ENTITY.PHONE_NOT_ALLOWED_NULLABLE)
	@Column(name = BCcgMetadata.DCU_CONSENT_TO_PERSONAL_DATA_PROCESSING_ENTITY.PHONE_NOT_ALLOWED_FIELD_NAME, nullable = BCcgMetadata.DCU_CONSENT_TO_PERSONAL_DATA_PROCESSING_ENTITY.PHONE_NOT_ALLOWED_NULLABLE)
	private boolean phoneNotAllowed;
	
	@Nullable(BCcgMetadata.DCU_CONSENT_TO_PERSONAL_DATA_PROCESSING_ENTITY.MOBILE_NOT_ALLOWED_NULLABLE)
	@Column(name = BCcgMetadata.DCU_CONSENT_TO_PERSONAL_DATA_PROCESSING_ENTITY.MOBILE_NOT_ALLOWED_FIELD_NAME, nullable = BCcgMetadata.DCU_CONSENT_TO_PERSONAL_DATA_PROCESSING_ENTITY.MOBILE_NOT_ALLOWED_NULLABLE)
	private boolean mobileNotAllowed;
	
	@Nullable(BCcgMetadata.DCU_CONSENT_TO_PERSONAL_DATA_PROCESSING_ENTITY.POST_NOT_ALLOWED_NULLABLE)
	@Column(name = BCcgMetadata.DCU_CONSENT_TO_PERSONAL_DATA_PROCESSING_ENTITY.POST_NOT_ALLOWED_FIELD_NAME, nullable = BCcgMetadata.DCU_CONSENT_TO_PERSONAL_DATA_PROCESSING_ENTITY.POST_NOT_ALLOWED_NULLABLE)
	private boolean postNotAllowed;

	@Nullable(BCcgMetadata.DCU_CONSENT_TO_PERSONAL_DATA_PROCESSING_ENTITY.EMAIL_NOT_ALLOWED_NULLABLE)
	@Column(name = BCcgMetadata.DCU_CONSENT_TO_PERSONAL_DATA_PROCESSING_ENTITY.EMAIL_NOT_ALLOWED_FIELD_NAME, nullable = BCcgMetadata.DCU_CONSENT_TO_PERSONAL_DATA_PROCESSING_ENTITY.EMAIL_NOT_ALLOWED_NULLABLE)
	private boolean emailNotAllowed;

	@Nullable(BCcgMetadata.DCU_CONSENT_TO_PERSONAL_DATA_PROCESSING_ENTITY.UNDELIVERABLE_ADDRESS_NULLABLE)
	@Column(name = BCcgMetadata.DCU_CONSENT_TO_PERSONAL_DATA_PROCESSING_ENTITY.UNDELIVERABLE_ADDRESS_FIELD_NAME, nullable = BCcgMetadata.DCU_CONSENT_TO_PERSONAL_DATA_PROCESSING_ENTITY.UNDELIVERABLE_ADDRESS_NULLABLE)
	private boolean undeliverableAddress;

	@Nullable(BCcgMetadata.DCU_CONSENT_TO_PERSONAL_DATA_PROCESSING_ENTITY.MARKET_RESEARCH_NOT_ALLOWED_NULLABLE)
	@Column(name = BCcgMetadata.DCU_CONSENT_TO_PERSONAL_DATA_PROCESSING_ENTITY.MARKET_RESEARCH_NOT_ALLOWED_FIELD_NAME, nullable = BCcgMetadata.DCU_CONSENT_TO_PERSONAL_DATA_PROCESSING_ENTITY.MARKET_RESEARCH_NOT_ALLOWED_NULLABLE)
	private boolean marketResearchNotAllowed;

	@Nullable(BCcgMetadata.DCU_CONSENT_TO_PERSONAL_DATA_PROCESSING_ENTITY.INCORRECT_ADDRESS_NULLABLE)
	@Column(name = BCcgMetadata.DCU_CONSENT_TO_PERSONAL_DATA_PROCESSING_ENTITY.INCORRECT_ADDRESS_FIELD_NAME, nullable = BCcgMetadata.DCU_CONSENT_TO_PERSONAL_DATA_PROCESSING_ENTITY.INCORRECT_ADDRESS_NULLABLE)
	private boolean incorrectAddress;

	@Nullable(BCcgMetadata.DCU_CONSENT_TO_PERSONAL_DATA_PROCESSING_ENTITY.CUSTOMER_PERSON_DECEASED_NULLABLE)
	@Column(name = BCcgMetadata.DCU_CONSENT_TO_PERSONAL_DATA_PROCESSING_ENTITY.CUSTOMER_PERSON_DECEASED_FIELD_NAME, nullable = BCcgMetadata.DCU_CONSENT_TO_PERSONAL_DATA_PROCESSING_ENTITY.CUSTOMER_PERSON_DECEASED_NULLABLE)
	private boolean customerPersonDeceased;
	
	/**
	 * Constructs {@link BCcConsentToPersonalDataProcessingEO}
	 */
	public BCcConsentToPersonalDataProcessingEO() {
		super();
	}

	/**
	 * {@inheritDoc}
	 * 
	 * @see com.bcpraha.common.hibernate.eo.BCcAbstractCommonEO#getBusinessKey()
	 */
	@Override
	protected Object getBusinessKey() {
		return getConsentToPersonalDataProcessingId();
	}

	/**
	 * @return the consentToPersonalDataProcessingId
	 */
	public BCcDataId getConsentToPersonalDataProcessingId() {
		return consentToPersonalDataProcessingId;
	}

	
	/**
	 * @return the customerPerson
	 */
	public BCcCustomerPersonEO getCustomerPerson() {
		return customerPerson;
	}
	
	/**
	 * @param aCustomerPerson the customerPerson to set
	 */
	public void setCustomerPerson(BCcCustomerPersonEO aCustomerPerson) {
		customerPerson = aCustomerPerson;
	}
	
	/**
	 * @return the consentGiven
	 */
	public Boolean getConsentGiven() {
		return consentGiven;
	}

	/**
	 * @param aConsentGiven the consentGiven to set
	 */
	public void setConsentGiven(Boolean aConsentGiven) {
		consentGiven = aConsentGiven;
	}

	/**
	 * @return the consentChangedBy
	 */
	public BCcUserEO getConsentChangedBy() {
		return consentChangedBy;
	}
	
	/**
	 * @param aConsentChangedBy the consentChangedBy to set
	 */
	public void setConsentChangedBy(BCcUserEO aConsentChangedBy) {
		consentChangedBy = aConsentChangedBy;
	}

	
	/**
	 * @return the consentChangedAt
	 */
	public Date getConsentChangedAt() {
		return consentChangedAt;
	}

	
	/**
	 * @param aConsentChangedAt the consentChangedAt to set
	 */
	public void setConsentChangedAt(Date aConsentChangedAt) {
		consentChangedAt = aConsentChangedAt;
	}

	/**
	 * @return the phoneNotAllowed
	 */
	public boolean isPhoneNotAllowed() {
		return phoneNotAllowed;
	}

	/**
	 * @param aPhoneNotAllowed the phoneNotAllowed to set
	 */
	public void setPhoneNotAllowed(boolean aPhoneNotAllowed) {
		phoneNotAllowed = aPhoneNotAllowed;
	}

	/**
	 * @return the mobileNotAllowed
	 */
	public boolean isMobileNotAllowed() {
		return mobileNotAllowed;
	}

	/**
	 * @param aMobileNotAllowed the mobileNotAllowed to set
	 */
	public void setMobileNotAllowed(boolean aMobileNotAllowed) {
		mobileNotAllowed = aMobileNotAllowed;
	}

	/**
	 * @return the postNotAllowed
	 */
	public boolean isPostNotAllowed() {
		return postNotAllowed;
	}

	/**
	 * @param aPostNotAllowed the postNotAllowed to set
	 */
	public void setPostNotAllowed(boolean aPostNotAllowed) {
		postNotAllowed = aPostNotAllowed;
	}

	/**
	 * @return the emailNotAllowed
	 */
	public boolean isEmailNotAllowed() {
		return emailNotAllowed;
	}

	/**
	 * @param aEmailNotAllowed the emailNotAllowed to set
	 */
	public void setEmailNotAllowed(boolean aEmailNotAllowed) {
		emailNotAllowed = aEmailNotAllowed;
	}

	/**
	 * @return the undeliverableAddress
	 */
	public boolean isUndeliverableAddress() {
		return undeliverableAddress;
	}

	/**
	 * @param aUndeliverableAddress the undeliverableAddress to set
	 */
	public void setUndeliverableAddress(boolean aUndeliverableAddress) {
		undeliverableAddress = aUndeliverableAddress;
	}

	/**
	 * @return the marketResearchNotAllowed
	 */
	public boolean isMarketResearchNotAllowed() {
		return marketResearchNotAllowed;
	}

	/**
	 * @param aMarketResearchNotAllowed the marketResearchNotAllowed to set
	 */
	public void setMarketResearchNotAllowed(boolean aMarketResearchNotAllowed) {
		marketResearchNotAllowed = aMarketResearchNotAllowed;
	}

	/**
	 * @return the incorrectAddress
	 */
	public boolean isIncorrectAddress() {
		return incorrectAddress;
	}

	/**
	 * @param aIncorrectAddress the incorrectAddress to set
	 */
	public void setIncorrectAddress(boolean aIncorrectAddress) {
		incorrectAddress = aIncorrectAddress;
	}

	/**
	 * @return the customerPersonDeceased
	 */
	public boolean isCustomerPersonDeceased() {
		return customerPersonDeceased;
	}

	/**
	 * @param aCustomerPersonDeceased the customerPersonDeceased to set
	 */
	public void setCustomerPersonDeceased(boolean aCustomerPersonDeceased) {
		customerPersonDeceased = aCustomerPersonDeceased;
	}
	
}
