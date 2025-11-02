package com.bcpraha.prj.psafs.dal.eo.customer;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.LinkedList;
import java.util.List;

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
import javax.persistence.OrderBy;
import javax.persistence.Table;
import javax.validation.constraints.Size;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.prj.psafs.bl.common.common.BCnEmailSupportType;
import com.bcpraha.prj.psafs.bl.common.common.BCnNoEmailReason;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.common.BCcEmailSupportTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.common.common.BCcNoEmailReasonEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.common.BCiOptInCapableEO;
import com.bcpraha.prj.psafs.dal.eo.common.BCiOptInEmailEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSalutationEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcCustomerPersonEO}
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
 * @version $Rev$
 * @date 1.2.2013 19:29:58
 */

@Entity
@Table(name = BCcgMetadata.DCU_CUSTOMER_PERSON_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DCU_CUSTOMER_PERSON_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DCU_CUSTOMER_PERSON_ENTITY.SEQUENCE_NAME)
})
public class BCcCustomerPersonEO extends BCcCommonPersistentEO implements BCiOptInCapableEO<BCcCustomerPersonEO> {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DCU_CUSTOMER_PERSON_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DCU_CUSTOMER_PERSON_ENTITY.CUSTOMER_PERSON_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DCU_CUSTOMER_PERSON_ENTITY.CUSTOMER_PERSON_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_PERSON_ENTITY.CUSTOMER_PERSON_ID_NULLABLE, unique = true)
	private BCcDataId customerPersonId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCU_CUSTOMER_PERSON_ENTITY.CUSTOMER_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCU_CUSTOMER_PERSON_ENTITY.CUSTOMER_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_PERSON_ENTITY.CUSTOMER_ID_NULLABLE)
	private BCcCustomerEO customer;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCU_CUSTOMER_PERSON_ENTITY.SALUTATION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCU_CUSTOMER_PERSON_ENTITY.SALUTATION_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_PERSON_ENTITY.SALUTATION_ID_NULLABLE)
	private BCcSalutationEO salutation;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_PERSON_ENTITY.JOB_NAME_NULLABLE)
	@Size(max = BCcgMetadata.DCU_CUSTOMER_PERSON_ENTITY.JOB_NAME_LENGTH)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_PERSON_ENTITY.JOB_NAME_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_PERSON_ENTITY.JOB_NAME_NULLABLE, length = BCcgMetadata.DCU_CUSTOMER_PERSON_ENTITY.JOB_NAME_LENGTH)
	private String jobName;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_PERSON_ENTITY.TITLE_NULLABLE)
	@Size(max = BCcgMetadata.DCU_CUSTOMER_PERSON_ENTITY.TITLE_LENGTH)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_PERSON_ENTITY.TITLE_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_PERSON_ENTITY.TITLE_NULLABLE, length = BCcgMetadata.DCU_CUSTOMER_PERSON_ENTITY.TITLE_LENGTH)
	private String title;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_PERSON_ENTITY.FIRST_NAME_NULLABLE)
	@Size(max = BCcgMetadata.DCU_CUSTOMER_PERSON_ENTITY.FIRST_NAME_LENGTH)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_PERSON_ENTITY.FIRST_NAME_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_PERSON_ENTITY.FIRST_NAME_NULLABLE, length = BCcgMetadata.DCU_CUSTOMER_PERSON_ENTITY.FIRST_NAME_LENGTH)
	private String firstName;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_PERSON_ENTITY.LAST_NAME_NULLABLE)
	@Size(max = BCcgMetadata.DCU_CUSTOMER_PERSON_ENTITY.LAST_NAME_LENGTH)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_PERSON_ENTITY.LAST_NAME_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_PERSON_ENTITY.LAST_NAME_NULLABLE, length = BCcgMetadata.DCU_CUSTOMER_PERSON_ENTITY.LAST_NAME_LENGTH)
	private String lastName;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_PERSON_ENTITY.STREET_NULLABLE)
	@Size(max = BCcgMetadata.DCU_CUSTOMER_PERSON_ENTITY.STREET_LENGTH)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_PERSON_ENTITY.STREET_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_PERSON_ENTITY.STREET_NULLABLE, length = BCcgMetadata.DCU_CUSTOMER_PERSON_ENTITY.STREET_LENGTH)
	private String street;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_PERSON_ENTITY.STREET_NUMBER_NULLABLE)
	@Size(max = BCcgMetadata.DCU_CUSTOMER_PERSON_ENTITY.STREET_NUMBER_LENGTH)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_PERSON_ENTITY.STREET_NUMBER_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_PERSON_ENTITY.STREET_NUMBER_NULLABLE, length = BCcgMetadata.DCU_CUSTOMER_PERSON_ENTITY.STREET_NUMBER_LENGTH)
	private String streetNumber;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_PERSON_ENTITY.CITY_NULLABLE)
	@Size(max = BCcgMetadata.DCU_CUSTOMER_PERSON_ENTITY.CITY_LENGTH)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_PERSON_ENTITY.CITY_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_PERSON_ENTITY.CITY_NULLABLE, length = BCcgMetadata.DCU_CUSTOMER_PERSON_ENTITY.CITY_LENGTH)
	private String city;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_PERSON_ENTITY.ZIP_NULLABLE)
	@Size(max = BCcgMetadata.DCU_CUSTOMER_PERSON_ENTITY.ZIP_LENGTH)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_PERSON_ENTITY.ZIP_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_PERSON_ENTITY.ZIP_NULLABLE, length = BCcgMetadata.DCU_CUSTOMER_PERSON_ENTITY.ZIP_LENGTH)
	private String zip;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_PERSON_ENTITY.BIRTHDAY_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_PERSON_ENTITY.BIRTHDAY_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_PERSON_ENTITY.BIRTHDAY_NULLABLE)
	private Date birthday;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_PERSON_ENTITY.BUSINESS_PHONE_NULLABLE)
	@Size(max = BCcgMetadata.DCU_CUSTOMER_PERSON_ENTITY.BUSINESS_PHONE_LENGTH)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_PERSON_ENTITY.BUSINESS_PHONE_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_PERSON_ENTITY.BUSINESS_PHONE_NULLABLE, length = BCcgMetadata.DCU_CUSTOMER_PERSON_ENTITY.BUSINESS_PHONE_LENGTH)
	private String businessPhone;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_PERSON_ENTITY.PRIVATE_PHONE_NULLABLE)
	@Size(max = BCcgMetadata.DCU_CUSTOMER_PERSON_ENTITY.PRIVATE_PHONE_LENGTH)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_PERSON_ENTITY.PRIVATE_PHONE_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_PERSON_ENTITY.PRIVATE_PHONE_NULLABLE, length = BCcgMetadata.DCU_CUSTOMER_PERSON_ENTITY.PRIVATE_PHONE_LENGTH)
	private String privatePhone;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_PERSON_ENTITY.MOBILE_NULLABLE)
	@Size(max = BCcgMetadata.DCU_CUSTOMER_PERSON_ENTITY.MOBILE_LENGTH)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_PERSON_ENTITY.MOBILE_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_PERSON_ENTITY.MOBILE_NULLABLE, length = BCcgMetadata.DCU_CUSTOMER_PERSON_ENTITY.MOBILE_LENGTH)
	private String mobile;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_PERSON_ENTITY.FAX_NULLABLE)
	@Size(max = BCcgMetadata.DCU_CUSTOMER_PERSON_ENTITY.FAX_LENGTH)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_PERSON_ENTITY.FAX_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_PERSON_ENTITY.FAX_NULLABLE, length = BCcgMetadata.DCU_CUSTOMER_PERSON_ENTITY.FAX_LENGTH)
	private String fax;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_PERSON_ENTITY.EMAIL_NULLABLE)
	@Size(max = BCcgMetadata.DCU_CUSTOMER_PERSON_ENTITY.EMAIL_LENGTH)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_PERSON_ENTITY.EMAIL_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_PERSON_ENTITY.EMAIL_NULLABLE, length = BCcgMetadata.DCU_CUSTOMER_PERSON_ENTITY.EMAIL_LENGTH)
	private String email;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_PERSON_ENTITY.NO_EMAIL_REASON_NULLABLE)
	@Type(type = BCcNoEmailReasonEnumUserType.PATH)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_PERSON_ENTITY.NO_EMAIL_REASON_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_PERSON_ENTITY.NO_EMAIL_REASON_NULLABLE, length = BCcgMetadata.DCU_CUSTOMER_PERSON_ENTITY.NO_EMAIL_REASON_LENGTH)
	private BCnNoEmailReason noEmailReason;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_PERSON_ENTITY.EMAIL_SUPPORT_TYPE_NULLABLE)
	@Type(type = BCcEmailSupportTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_PERSON_ENTITY.EMAIL_SUPPORT_TYPE_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_PERSON_ENTITY.EMAIL_SUPPORT_TYPE_NULLABLE, length = BCcgMetadata.DCU_CUSTOMER_PERSON_ENTITY.EMAIL_SUPPORT_TYPE_LENGTH)
	private BCnEmailSupportType emailSupportType;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_PERSON_ENTITY.EMAIL_CHANGED_BY_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCU_CUSTOMER_PERSON_ENTITY.EMAIL_CHANGED_BY_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCU_CUSTOMER_PERSON_ENTITY.EMAIL_CHANGED_BY_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_PERSON_ENTITY.EMAIL_CHANGED_BY_NULLABLE)
	private BCcUserEO emailChangedBy;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_PERSON_ENTITY.EMAIL_CHANGED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_PERSON_ENTITY.EMAIL_CHANGED_AT_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_PERSON_ENTITY.EMAIL_CHANGED_AT_NULLABLE)
	private Date emailChangedAt;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCU_CUSTOMER_PERSON_ENTITY.LAST_CONSENT_TO_PERSONAL_DATA_PROCESSING_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCU_CUSTOMER_PERSON_ENTITY.LAST_CONSENT_TO_PERSONAL_DATA_PROCESSING_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_PERSON_ENTITY.LAST_CONSENT_TO_PERSONAL_DATA_PROCESSING_ID_NULLABLE)
	private BCcConsentToPersonalDataProcessingEO lastConsentToPersonalDataProcessing;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_PERSON_ENTITY.IS_DRIVER_NULLABLE)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_PERSON_ENTITY.IS_DRIVER_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_PERSON_ENTITY.IS_DRIVER_NULLABLE)
	private boolean isDriver;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_PERSON_ENTITY.ACTIVE_NULLABLE)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_PERSON_ENTITY.ACTIVE_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_PERSON_ENTITY.ACTIVE_NULLABLE)
	private boolean active;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_PERSON_ENTITY.COMMENT_NULLABLE)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_PERSON_ENTITY.COMMENT_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_PERSON_ENTITY.COMMENT_NULLABLE)
	private String comment;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_PERSON_ENTITY.SECRETARY_CUSTOMER_PERSON_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCU_CUSTOMER_PERSON_ENTITY.SECRETARY_CUSTOMER_PERSON_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCU_CUSTOMER_PERSON_ENTITY.SECRETARY_CUSTOMER_PERSON_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_PERSON_ENTITY.SECRETARY_CUSTOMER_PERSON_ID_NULLABLE)
	private BCcCustomerPersonEO secretaryCustomerPerson;

	@OneToMany(mappedBy = BCcgEntityMetadata.CUSTOMER_PERSON_OPT_IN_EMAIL_EO.CUSTOMER_PERSON, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	@OrderBy(BCcgEntityMetadata.CUSTOMER_PERSON_OPT_IN_EMAIL_EO.SENT_AT + " DESC")
	private final Collection<BCcCustomerPersonOptInEmailEO> customerPersonOptInEmailCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.CONSENT_TO_PERSONAL_DATA_PROCESSING_EO.CUSTOMER_PERSON, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcConsentToPersonalDataProcessingEO> consentToPersonalDataProcessingCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.CUSTOMER_PERSON_INTEREST_EO.CUSTOMER_PERSON, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcCustomerPersonInterestEO> customerPersonInterestCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.CUSTOMER_PERSON_RESPONSIBLE_PERSON_EO.CUSTOMER_PERSON, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcCustomerPersonResponsiblePersonEO> customerPersonResponsiblePersonCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.EXTERNAL_CUSTOMER_PERSON_EO.CUSTOMER_PERSON, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcExternalCustomerPersonEO> externalCustomerPersonCollection = new ArrayList<>();

	/**
	 * Constructs {@link BCcCustomerPersonEO}
	 */
	public BCcCustomerPersonEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getCustomerPersonId();
	}

	/**
	 * @return the customerPersonId
	 */
	public BCcDataId getCustomerPersonId() {
		return customerPersonId;
	}

	@Override
	public BCcDataId getDataId() {
		return customerPersonId;
	}

	/**
	 * @return the customer
	 */
	public BCcCustomerEO getCustomer() {
		return customer;
	}

	/**
	 * @param aCustomer the customer to set
	 */
	public void setCustomer(BCcCustomerEO aCustomer) {
		customer = aCustomer;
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
	 * @return the title
	 */
	public String getTitle() {
		return title;
	}

	/**
	 * @param aTitle the title to set
	 */
	public void setTitle(String aTitle) {
		title = aTitle;
	}

	/**
	 * @return the firstName
	 */
	public String getFirstName() {
		return firstName;
	}

	/**
	 * @param aFirstName the firstName to set
	 */
	public void setFirstName(String aFirstName) {
		firstName = aFirstName;
	}

	/**
	 * @return the lastName
	 */
	public String getLastName() {
		return lastName;
	}

	/**
	 * @param aLastName the lastName to set
	 */
	public void setLastName(String aLastName) {
		lastName = aLastName;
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
	 * @return the birthday
	 */
	public Date getBirthday() {
		return birthday;
	}

	/**
	 * @param aBirthday the birthday to set
	 */
	public void setBirthday(Date aBirthday) {
		birthday = aBirthday;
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
	 * @return the privatePhone
	 */
	public String getPrivatePhone() {
		return privatePhone;
	}

	/**
	 * @param aPrivatePhone the privatePhone to set
	 */
	public void setPrivatePhone(String aPrivatePhone) {
		privatePhone = aPrivatePhone;
	}

	/**
	 * @return the mobile
	 */
	public String getMobile() {
		return mobile;
	}

	/**
	 * @param aMobile the mobile to set
	 */
	public void setMobile(String aMobile) {
		mobile = aMobile;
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
	 * @return the email
	 */
	public String getEmail() {
		return email;
	}

	/**
	 * @param aEmail the email to set
	 */
	public void setEmail(String aEmail) {
		email = aEmail;
	}

	/**
	 * @return the noEmailReason
	 */
	@Override
	public BCnNoEmailReason getNoEmailReason() {
		return noEmailReason;
	}

	/**
	 * @param aNoEmailReason the noEmailReason to set
	 */
	@Override
	public void setNoEmailReason(BCnNoEmailReason aNoEmailReason) {
		noEmailReason = aNoEmailReason;
	}

	/**
	 * @return the emailSupportType
	 */
	@Override
	public BCnEmailSupportType getEmailSupportType() {
		return emailSupportType;
	}

	/**
	 * @param aEmailSupportType the emailSupportType to set
	 */
	@Override
	public void setEmailSupportType(BCnEmailSupportType aEmailSupportType) {
		emailSupportType = aEmailSupportType;
	}

	/**
	 * @return the emailChangedBy
	 */
	@Override
	public BCcUserEO getEmailChangedBy() {
		return emailChangedBy;
	}

	/**
	 * @param aEmailChangedBy the emailChangedBy to set
	 */
	@Override
	public void setEmailChangedBy(BCcUserEO aEmailChangedBy) {
		emailChangedBy = aEmailChangedBy;
	}

	/**
	 * @return the emailChangedAt
	 */
	@Override
	public Date getEmailChangedAt() {
		return emailChangedAt;
	}

	/**
	 * @param aEmailChangedAt the emailChangedAt to set
	 */
	@Override
	public void setEmailChangedAt(Date aEmailChangedAt) {
		emailChangedAt = aEmailChangedAt;
	}

	/**
	 * @return the lastConsentToPersonalDataProcessing
	 */
	public BCcConsentToPersonalDataProcessingEO getLastConsentToPersonalDataProcessing() {
		return lastConsentToPersonalDataProcessing;
	}

	/**
	 * @param aLastConsentToPersonalDataProcessing the lastConsentToPersonalDataProcessing to set
	 */
	public void setLastConsentToPersonalDataProcessing(BCcConsentToPersonalDataProcessingEO aLastConsentToPersonalDataProcessing) {
		lastConsentToPersonalDataProcessing = aLastConsentToPersonalDataProcessing;
	}

	/**
	 * @return the isMain
	 */
	public boolean isMain() {
		if (customer == null) {
			return false;
		}

		return BCsObjectUtils.objectsEqual(customer.getMainCustomerPerson(), this);
	}


	/**
	 * @return the isDriver
	 */
	public boolean isDriver() {
		return isDriver;
	}

	/**
	 * @param aIsDriver the isDriver to set
	 */
	public void setDriver(boolean aIsDriver) {
		isDriver = aIsDriver;
	}

	/**
	 * @return the active
	 */
	public boolean isActive() {
		return active;
	}

	/**
	 * @param aActive the active to set
	 */
	public void setActive(boolean aActive) {
		active = aActive;
	}

	/**
	 * @return the comment
	 */
	public String getComment() {
		return comment;
	}

	/**
	 * @param aComment the comment to set
	 */
	public void setComment(String aComment) {
		comment = aComment;
	}

	/**
	 * @return the secretaryCustomerPerson
	 */
	public BCcCustomerPersonEO getSecretaryCustomerPerson() {
		return secretaryCustomerPerson;
	}

	/**
	 * @param aSecretaryCustomerPerson the secretaryCustomerPerson
	 */
	public void setSecretaryCustomerPerson(BCcCustomerPersonEO aSecretaryCustomerPerson) {
		secretaryCustomerPerson = aSecretaryCustomerPerson;
	}

	/**
	 * @return the customerPersonOptInEmailCollection
	 */
	public Collection<BCcCustomerPersonOptInEmailEO> getCustomerPersonOptInEmailCollection() {
		return customerPersonOptInEmailCollection;
	}

	@Override
	public Collection<BCiOptInEmailEO<BCcCustomerPersonEO>> getOptInEmailCollection() {
		List<BCiOptInEmailEO<BCcCustomerPersonEO>> result = new LinkedList<>(customerPersonOptInEmailCollection);
		return Collections.unmodifiableCollection(result);
	}

	/**
	 * @return the consentToPersonalDataProcessingCollection
	 */
	public Collection<BCcConsentToPersonalDataProcessingEO> getConsentToPersonalDataProcessingCollection() {
		return consentToPersonalDataProcessingCollection;
	}

	/**
	 * @return the customerPersonInterestCollection
	 */
	public Collection<BCcCustomerPersonInterestEO> getCustomerPersonInterestCollection() {
		return customerPersonInterestCollection;
	}

	/**
	 * @return the customerPersonResponsiblePersonCollection
	 */
	public Collection<BCcCustomerPersonResponsiblePersonEO> getCustomerPersonResponsiblePersonCollection() {
		return customerPersonResponsiblePersonCollection;
	}

	/**
	 * @return the externalCustomerPersonCollection
	 */
	public Collection<BCcExternalCustomerPersonEO> getExternalCustomerPersonCollection() {
		return externalCustomerPersonCollection;
	}

}
