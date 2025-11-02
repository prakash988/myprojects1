package com.bcpraha.prj.psafs.bl.facade.to.customer;

import java.util.Date;

import javax.validation.constraints.Size;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiCustomerUserDetailOTO}
 * </p>
 * <p>
 * Description: The customer user detail OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2015 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 6. 12. 2015 17:49:06
 * @version $Rev$
 */
@PlTO
public interface BCiCustomerUserDetailOTO extends BCiOutputDataObject, BCiVersionable {

	/**
	 * @return the identifier of the customer user
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_USER_ENTITY.CUSTOMER_USER_ID_NULLABLE)
	BCcDataId getCustomerUserId();

	/**
	 * @return the identifier of the customer
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_USER_ENTITY.CUSTOMER_ID_NULLABLE)
	BCcDataId getCustomerId();

	/**
	 * @return the first name
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSY_USER_ENTITY.FIRST_NAME_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DSY_USER_ENTITY.FIRST_NAME_LENGTH)
	String getFirstName();

	/**
	 * @return the last name
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSY_USER_ENTITY.LAST_NAME_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DSY_USER_ENTITY.LAST_NAME_LENGTH)
	String getLastName();

	/**
	 * @return the salutation
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_USER_ENTITY.SALUTATION_ID_NULLABLE)
	BCiKeyValueOTO<BCcDataId, String> getSalutation();

	/**
	 * @return the jobName
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_USER_ENTITY.JOB_NAME_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DCU_CUSTOMER_USER_ENTITY.JOB_NAME_LENGTH)
	String getJobName();

	/**
	 * @return the street
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_USER_ENTITY.STREET_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DCU_CUSTOMER_USER_ENTITY.STREET_LENGTH)
	String getStreet();

	/**
	 * @return the streetNumber
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_USER_ENTITY.STREET_NUMBER_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DCU_CUSTOMER_USER_ENTITY.STREET_NUMBER_LENGTH)
	String getStreetNumber();

	/**
	 * @return the city
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_USER_ENTITY.CITY_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DCU_CUSTOMER_USER_ENTITY.CITY_LENGTH)
	String getCity();

	/**
	 * @return the zip
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_USER_ENTITY.ZIP_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DCU_CUSTOMER_USER_ENTITY.ZIP_LENGTH)
	String getZip();

	/**
	 * @return the email
	 */
	@Nullable(value = false)
	@Size(max = BCcgTOConstraintMetadata.DSY_USER_ENTITY.EMAIL_LENGTH)
	String getEmail();

	/**
	 * @return the businessPhone
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_USER_ENTITY.BUSINESS_PHONE_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DCU_CUSTOMER_USER_ENTITY.BUSINESS_PHONE_LENGTH)
	String getBusinessPhone();

	/**
	 * @return the fax
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_USER_ENTITY.FAX_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DCU_CUSTOMER_USER_ENTITY.FAX_LENGTH)
	String getFax();

	/**
	 * Gets the customer user role
	 * 
	 * @return the customer user role
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSY_USER_ROLE_ENTITY.USER_ROLE_ID_NULLABLE)
	BCnUserRole getUserRole();

	/**
	 * Gets active flag
	 * 
	 * @return isActive
	 */
	@Nullable(true)
	/* only for PL */
	Boolean getIsActive();

	/**
	 * @return the passwordSentBy
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_USER_ENTITY.PASSWORD_SENT_BY_NULLABLE)
	String getPasswordSentByUserName();

	/**
	 * @return the passwordSentAt
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_USER_ENTITY.PASSWORD_SENT_AT_NULLABLE)
	Date getPasswordSentAt();

	/**
	 * @return the firstLoginDate
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_USER_ENTITY.FIRST_LOGIN_DATE_NULLABLE)
	Date getFirstLoginDate();

	/**
	 * @return the number of the maximal customer users
	 */
	Integer getMaximalCustomerUserCount();

	/**
	 * @return the number of the current customer users
	 */
	Integer getCurrentCustomerUserCount();

	/* Action securities */

	/**
	 * Indicates whether "customer user" can be modified or not
	 * 
	 * @return permission level for the "customer user" modification
	 */
	BCnPermissionLevel getCustomerUserModificationPermissionLevel();

	/**
	 * Indicates whether "customer user" can be modified or not
	 * 
	 * @return permission level for the "customer user" modification
	 */
	BCnPermissionLevel getCustomerUserDeletionPermissionLevel();

	/**
	 * Indicates whether the password can be sent or not
	 * 
	 * @return permission level for the "customer user" password sending
	 */
	BCnPermissionLevel getCustomerUserPasswordSendingPermissionLevel();

	/* Field securities */

	/**
	 * Indicates whether "is active" flag can be modified or not
	 * 
	 * @return permission level for the "is active" flag modification
	 */
	BCnPermissionLevel getIsActiveModificationPermissionLevel();

}
