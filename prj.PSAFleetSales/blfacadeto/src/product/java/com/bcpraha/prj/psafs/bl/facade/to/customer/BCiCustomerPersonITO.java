package com.bcpraha.prj.psafs.bl.facade.to.customer;

import java.util.Date;
import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.common.BCnEmailSupportType;
import com.bcpraha.prj.psafs.bl.common.common.BCnNoEmailReason;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiCustomerPersonITO}
 * </p>
 * <p>
 * Description: Customer person ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @date 6.10.2013 20:54:08
 * @version $Rev: 269 $
 */
@BlTO
@PlTO
public interface BCiCustomerPersonITO extends BCiInputDataObject {

	/**
	 * @return the identifier of the salutation
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_PERSON_ENTITY.SALUTATION_ID_NULLABLE)
	BCcDataId getSalutationId();

	/**
	 * @return the title
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_PERSON_ENTITY.TITLE_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DCU_CUSTOMER_PERSON_ENTITY.TITLE_LENGTH)
	String getTitle();

	/**
	 * @return the firstName
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_PERSON_ENTITY.FIRST_NAME_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DCU_CUSTOMER_PERSON_ENTITY.FIRST_NAME_LENGTH)
	String getFirstName();

	/**
	 * @return the lastName
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_PERSON_ENTITY.LAST_NAME_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DCU_CUSTOMER_PERSON_ENTITY.LAST_NAME_LENGTH)
	String getLastName();

	/**
	 * @return the street
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_PERSON_ENTITY.STREET_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DCU_CUSTOMER_PERSON_ENTITY.STREET_LENGTH)
	String getStreet();

	/**
	 * @return the street number
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_PERSON_ENTITY.STREET_NUMBER_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DCU_CUSTOMER_PERSON_ENTITY.STREET_NUMBER_LENGTH)
	String getStreetNumber();

	/**
	 * @return the city
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_PERSON_ENTITY.CITY_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DCU_CUSTOMER_PERSON_ENTITY.CITY_LENGTH)
	String getCity();

	/**
	 * @return the zip
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_PERSON_ENTITY.ZIP_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DCU_CUSTOMER_PERSON_ENTITY.ZIP_LENGTH)
	String getZip();

	/**
	 * @return the business phone
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_PERSON_ENTITY.BUSINESS_PHONE_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DCU_CUSTOMER_PERSON_ENTITY.BUSINESS_PHONE_LENGTH)
	String getBusinessPhone();

	/**
	 * @return the private phone
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_PERSON_ENTITY.PRIVATE_PHONE_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DCU_CUSTOMER_PERSON_ENTITY.PRIVATE_PHONE_LENGTH)
	String getPrivatePhone();

	/**
	 * @return the mobile
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_PERSON_ENTITY.MOBILE_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DCU_CUSTOMER_PERSON_ENTITY.MOBILE_LENGTH)
	String getMobile();

	/**
	 * @return the fax
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_PERSON_ENTITY.FAX_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DCU_CUSTOMER_PERSON_ENTITY.FAX_LENGTH)
	String getFax();

	/**
	 * @return the email
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_PERSON_ENTITY.EMAIL_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DCU_CUSTOMER_PERSON_ENTITY.EMAIL_LENGTH)
	String getEmail();

	/**
	 * @return the reason why email was not filled
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_PERSON_ENTITY.NO_EMAIL_REASON_NULLABLE)
	BCnNoEmailReason getNoEmailReason();

	/**
	 * @return the email support type
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_PERSON_ENTITY.EMAIL_SUPPORT_TYPE_NULLABLE)
	BCnEmailSupportType getEmailSupportType();

	/**
	 * @return the birthday
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_PERSON_ENTITY.BIRTHDAY_NULLABLE)
	Date getBirthday();

	/**
	 * @return the jobName
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_PERSON_ENTITY.JOB_NAME_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DCU_CUSTOMER_PERSON_ENTITY.JOB_NAME_LENGTH)
	String getJobName();

	/**
	 * @return <code>true</code> if the customer person is the main one; <code>false</code> otherwise
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_PERSON_ENTITY.IS_MAIN_NULLABLE)
	Boolean getIsMain();

	/**
	 * @return <code>true</code> if the customer person is the driver; <code>false</code> otherwise
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_PERSON_ENTITY.IS_DRIVER_NULLABLE)
	Boolean getIsDriver();

	/**
	 * @return <code>true</code> if the customer person is the active; <code>false</code> otherwise
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_PERSON_ENTITY.ACTIVE_NULLABLE)
	Boolean getIsActive();

	/**
	 * @return the comment
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_PERSON_ENTITY.COMMENT_NULLABLE)
	String getComment();

	/* Consent to personal data processing */

	/**
	 * @return the type of the consent to personal data processing
	 */
	@Valid
	@Nullable(value = false)
	BCnConsentToPersonalDataProcessingType getConsentToPersonalDataProcessingType();

	/**
	 * Gets information about the consent to personal data processing
	 * 
	 * @return information about the consent to personal data processing
	 */
	@Valid
	@Nullable(false)
	BCiConsentToPersonalDataProcessingITO getConsentToPersonalDataProcessing();

	/* Customer person interest */

	/**
	 * @return list of customer person interests
	 */
	@Nullable(true)
	List<BCcDataId> getCustomerPersonInterestList();

	/* Customer person responsible persons */

	/**
	 * @return list of responsible persons
	 */
	@Nullable(true)
	List<BCcDataId> getCustomerPersonResponsiblePersonList();

}
