package com.bcpraha.prj.psafs.bl.facade.to.customer;

import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiCustomerUserITO}
 * </p>
 * <p>
 * Description: The customer user ITO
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
public interface BCiCustomerUserITO extends BCiInputDataObject {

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
	 * @return the identifier of the salutation
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_USER_ENTITY.SALUTATION_ID_NULLABLE)
	BCcDataId getSalutationId();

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
	@Nullable(false)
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
	// PSAFS-645
	@Nullable(false)
	@Size(max = BCcgTOConstraintMetadata.DCU_CUSTOMER_USER_ENTITY.FAX_LENGTH)
	String getFax();

	/**
	 * Gets active flag
	 * 
	 * @return isActive
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSY_USER_ENTITY.ACTIVE_NULLABLE)
	Boolean getIsActive();

}
