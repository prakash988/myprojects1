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
import javax.validation.constraints.Size;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSalutationEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCiMandantDependentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcCustomerUserEO}
 * </p>
 * <p>
 * Description: Customer person EO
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
 * @version $Rev: 1978 $
 */

@Entity
@Table(name = BCcgMetadata.DCU_CUSTOMER_USER_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DCU_CUSTOMER_USER_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME_PARAM, value = BCcgMetadata.DCU_CUSTOMER_USER_ENTITY.SEQUENCE_NAME)
})
public class BCcCustomerUserEO extends BCcCommonPersistentEO implements BCiMandantDependentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.TABLE, generator = BCcgMetadata.DCU_CUSTOMER_USER_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DCU_CUSTOMER_USER_ENTITY.CUSTOMER_USER_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DCU_CUSTOMER_USER_ENTITY.CUSTOMER_USER_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_USER_ENTITY.CUSTOMER_USER_ID_NULLABLE, unique = true)
	private BCcDataId customerUserId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCU_CUSTOMER_USER_ENTITY.CUSTOMER_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCU_CUSTOMER_USER_ENTITY.CUSTOMER_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_USER_ENTITY.CUSTOMER_ID_NULLABLE)
	private BCcCustomerEO customer;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCU_CUSTOMER_USER_ENTITY.USER_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCU_CUSTOMER_USER_ENTITY.USER_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_USER_ENTITY.USER_ID_NULLABLE)
	private BCcUserEO user;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCU_CUSTOMER_USER_ENTITY.SALUTATION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCU_CUSTOMER_USER_ENTITY.SALUTATION_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_USER_ENTITY.SALUTATION_ID_NULLABLE)
	private BCcSalutationEO salutation;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_USER_ENTITY.JOB_NAME_NULLABLE)
	@Size(max = BCcgMetadata.DCU_CUSTOMER_USER_ENTITY.JOB_NAME_LENGTH)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_USER_ENTITY.JOB_NAME_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_USER_ENTITY.JOB_NAME_NULLABLE, length = BCcgMetadata.DCU_CUSTOMER_USER_ENTITY.JOB_NAME_LENGTH)
	private String jobName;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_USER_ENTITY.STREET_NULLABLE)
	@Size(max = BCcgMetadata.DCU_CUSTOMER_USER_ENTITY.STREET_LENGTH)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_USER_ENTITY.STREET_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_USER_ENTITY.STREET_NULLABLE, length = BCcgMetadata.DCU_CUSTOMER_USER_ENTITY.STREET_LENGTH)
	private String street;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_USER_ENTITY.STREET_NUMBER_NULLABLE)
	@Size(max = BCcgMetadata.DCU_CUSTOMER_USER_ENTITY.STREET_NUMBER_LENGTH)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_USER_ENTITY.STREET_NUMBER_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_USER_ENTITY.STREET_NUMBER_NULLABLE, length = BCcgMetadata.DCU_CUSTOMER_USER_ENTITY.STREET_NUMBER_LENGTH)
	private String streetNumber;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_USER_ENTITY.CITY_NULLABLE)
	@Size(max = BCcgMetadata.DCU_CUSTOMER_USER_ENTITY.CITY_LENGTH)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_USER_ENTITY.CITY_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_USER_ENTITY.CITY_NULLABLE, length = BCcgMetadata.DCU_CUSTOMER_USER_ENTITY.CITY_LENGTH)
	private String city;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_USER_ENTITY.ZIP_NULLABLE)
	@Size(max = BCcgMetadata.DCU_CUSTOMER_USER_ENTITY.ZIP_LENGTH)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_USER_ENTITY.ZIP_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_USER_ENTITY.ZIP_NULLABLE, length = BCcgMetadata.DCU_CUSTOMER_USER_ENTITY.ZIP_LENGTH)
	private String zip;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_USER_ENTITY.BUSINESS_PHONE_NULLABLE)
	@Size(max = BCcgMetadata.DCU_CUSTOMER_USER_ENTITY.BUSINESS_PHONE_LENGTH)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_USER_ENTITY.BUSINESS_PHONE_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_USER_ENTITY.BUSINESS_PHONE_NULLABLE, length = BCcgMetadata.DCU_CUSTOMER_USER_ENTITY.BUSINESS_PHONE_LENGTH)
	private String businessPhone;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_USER_ENTITY.FAX_NULLABLE)
	@Size(max = BCcgMetadata.DCU_CUSTOMER_USER_ENTITY.FAX_LENGTH)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_USER_ENTITY.FAX_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_USER_ENTITY.FAX_NULLABLE, length = BCcgMetadata.DCU_CUSTOMER_USER_ENTITY.FAX_LENGTH)
	private String fax;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_USER_ENTITY.PASSWORD_SENT_BY_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCU_CUSTOMER_USER_ENTITY.PASSWORD_SENT_BY_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCU_CUSTOMER_USER_ENTITY.PASSWORD_SENT_BY_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_USER_ENTITY.PASSWORD_SENT_BY_NULLABLE)
	private BCcUserEO passwordSentBy;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_USER_ENTITY.PASSWORD_SENT_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_USER_ENTITY.PASSWORD_SENT_AT_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_USER_ENTITY.PASSWORD_SENT_AT_NULLABLE)
	private Date passwordSentAt;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_USER_ENTITY.FIRST_LOGIN_DATE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_USER_ENTITY.FIRST_LOGIN_DATE_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_USER_ENTITY.FIRST_LOGIN_DATE_NULLABLE)
	private Date firstLoginDate;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_USER_ENTITY.IS_CONSENT_TO_PERSONAL_DATA_PROCESSING_GIVEN_NULLABLE)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_USER_ENTITY.IS_CONSENT_TO_PERSONAL_DATA_PROCESSING_GIVEN_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_USER_ENTITY.IS_CONSENT_TO_PERSONAL_DATA_PROCESSING_GIVEN_NULLABLE)
	private boolean isConsentToPersonDataProcessingGiven;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_USER_ENTITY.CONSENT_TO_PERSONAL_DATA_PROCESSING_GIVEN_BY_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCU_CUSTOMER_USER_ENTITY.CONSENT_TO_PERSONAL_DATA_PROCESSING_GIVEN_BY_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCU_CUSTOMER_USER_ENTITY.CONSENT_TO_PERSONAL_DATA_PROCESSING_GIVEN_BY_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_USER_ENTITY.CONSENT_TO_PERSONAL_DATA_PROCESSING_GIVEN_BY_NULLABLE)
	private BCcUserEO consentToPersonDataProcessingGivenBy;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_USER_ENTITY.CONSENT_TO_PERSONAL_DATA_PROCESSING_GIVEN_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_USER_ENTITY.CONSENT_TO_PERSONAL_DATA_PROCESSING_GIVEN_AT_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_USER_ENTITY.CONSENT_TO_PERSONAL_DATA_PROCESSING_GIVEN_AT_NULLABLE)
	private Date consentToPersonDataProcessingGivenAt;

	/**
	 * Constructs {@link BCcCustomerUserEO}
	 */
	public BCcCustomerUserEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getCustomerUserId();
	}

	/**
	 * @return the customerUserId
	 */
	public BCcDataId getCustomerUserId() {
		return customerUserId;
	}

	/**
	 * @return the customer
	 */
	public BCcCustomerEO getCustomer() {
		return customer;
	}

	/**
	 * @return the identifier of the customer
	 */
	public BCcDataId getCustomerId() {
		if (customer == null) {
			return null;
		}
		else {
			return customer.getCustomerId();
		}
	}

	/**
	 * @param aCustomer the customer to set
	 */
	public void setCustomer(BCcCustomerEO aCustomer) {
		customer = aCustomer;
	}

	/**
	 * @return the user
	 */
	public BCcUserEO getUser() {
		return user;
	}

	/**
	 * @return the identifier of the user
	 */
	public BCcDataId getUserId() {
		if (user == null) {
			return null;
		}
		else {
			return user.getUserId();
		}
	}

	@Override
	public BCcMandantEO getMandant() {
		if (customer == null) {
			return null;
		}
		else {
			return customer.getMandant();
		}
	}

	@Override
	public BCcDataId getMandantId() {
		if (customer == null) {
			return null;
		}
		else {
			return customer.getMandantId();
		}
	}

	/**
	 * @param aUser the user to set
	 */
	public void setUser(BCcUserEO aUser) {
		user = aUser;
	}

	/**
	 * @return the salutation
	 */
	public BCcSalutationEO getSalutation() {
		return salutation;
	}

	/**
	 * @param aSalutation the salutation to set
	 */
	public void setSalutation(BCcSalutationEO aSalutation) {
		salutation = aSalutation;
	}

	/**
	 * @return the jobName
	 */
	public String getJobName() {
		return jobName;
	}

	/**
	 * @param aJobName the jobName to set
	 */
	public void setJobName(String aJobName) {
		jobName = aJobName;
	}

	/**
	 * @return the street
	 */
	public String getStreet() {
		return street;
	}

	/**
	 * @param aStreet the street to set
	 */
	public void setStreet(String aStreet) {
		street = aStreet;
	}

	/**
	 * @return the streetNumber
	 */
	public String getStreetNumber() {
		return streetNumber;
	}

	/**
	 * @param aStreetNumber the streetNumber to set
	 */
	public void setStreetNumber(String aStreetNumber) {
		streetNumber = aStreetNumber;
	}

	/**
	 * @return the city
	 */
	public String getCity() {
		return city;
	}

	/**
	 * @param aCity the city to set
	 */
	public void setCity(String aCity) {
		city = aCity;
	}

	/**
	 * @return the zip
	 */
	public String getZip() {
		return zip;
	}

	/**
	 * @param aZip the zip to set
	 */
	public void setZip(String aZip) {
		zip = aZip;
	}

	/**
	 * @return the businessPhone
	 */
	public String getBusinessPhone() {
		return businessPhone;
	}

	/**
	 * @param aBusinessPhone the businessPhone to set
	 */
	public void setBusinessPhone(String aBusinessPhone) {
		businessPhone = aBusinessPhone;
	}

	/**
	 * @return the fax
	 */
	public String getFax() {
		return fax;
	}

	/**
	 * @param aFax the fax to set
	 */
	public void setFax(String aFax) {
		fax = aFax;
	}

	/**
	 * @return the passwordSentBy
	 */
	public BCcUserEO getPasswordSentBy() {
		return passwordSentBy;
	}

	/**
	 * @param aPasswordSentBy the passwordSentBy to set
	 */
	public void setPasswordSentBy(BCcUserEO aPasswordSentBy) {
		passwordSentBy = aPasswordSentBy;
	}

	/**
	 * @return the passwordSentAt
	 */
	public Date getPasswordSentAt() {
		return passwordSentAt;
	}

	/**
	 * @param aPasswordSentAt the passwordSentAt to set
	 */
	public void setPasswordSentAt(Date aPasswordSentAt) {
		passwordSentAt = aPasswordSentAt;
	}

	/**
	 * @return the firstLoginDate
	 */
	public Date getFirstLoginDate() {
		return firstLoginDate;
	}

	/**
	 * @param aFirstLoginDate the firstLoginDate to set
	 */
	public void setFirstLoginDate(Date aFirstLoginDate) {
		firstLoginDate = aFirstLoginDate;
	}

	/**
	 * @return the isConsentToPersonDataProcessingGiven flag
	 */
	public boolean isConsentToPersonDataProcessingGiven() {
		return isConsentToPersonDataProcessingGiven;
	}

	/**
	 * @param aConsentToPersonDataProcessingGiven the isConsentToPersonDataProcessingGiven flag
	 */
	public void setConsentToPersonDataProcessingGiven(boolean aConsentToPersonDataProcessingGiven) {
		isConsentToPersonDataProcessingGiven = aConsentToPersonDataProcessingGiven;
	}

	/**
	 * @return the consentToPersonDataProcessingGivenBy
	 */
	public BCcUserEO getConsentToPersonDataProcessingGivenBy() {
		return consentToPersonDataProcessingGivenBy;
	}

	/**
	 * @param aConsentToPersonDataProcessingGivenBy the consentToPersonDataProcessingGivenBy
	 */
	public void setConsentToPersonDataProcessingGivenBy(BCcUserEO aConsentToPersonDataProcessingGivenBy) {
		consentToPersonDataProcessingGivenBy = aConsentToPersonDataProcessingGivenBy;
	}

	/**
	 * @return the consentToPersonDataProcessingGivenAt
	 */
	public Date getConsentToPersonDataProcessingGivenAt() {
		return consentToPersonDataProcessingGivenAt;
	}

	/**
	 * @param aConsentToPersonDataProcessingGivenAt the consentToPersonDataProcessingGivenAt
	 */
	public void setConsentToPersonDataProcessingGivenAt(Date aConsentToPersonDataProcessingGivenAt) {
		consentToPersonDataProcessingGivenAt = aConsentToPersonDataProcessingGivenAt;
	}
}
