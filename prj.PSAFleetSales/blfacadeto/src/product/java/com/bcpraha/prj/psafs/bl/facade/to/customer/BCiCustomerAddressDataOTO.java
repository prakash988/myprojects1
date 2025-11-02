package com.bcpraha.prj.psafs.bl.facade.to.customer;

import java.util.Date;
import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.Size;

import com.bcpraha.common.common.BCiFieldDescriptorOTO;
import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.common.BCnEmailSupportType;
import com.bcpraha.prj.psafs.bl.common.common.BCnNoEmailReason;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerType;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiCustomerAddressDataOTO}
 * </p>
 * <p>
 * Description: Customer address data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @version $Rev$
 * @date 27. 11. 2013 8:40:37
 */
@PlTO
@BlTO
public interface BCiCustomerAddressDataOTO extends BCiOutputDataObject, BCiVersionable {

	/**
	 * @return the identifier of the customer
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_ID_NULLABLE)
	BCcDataId getCustomerId();

	/**
	 * @return the number of the business customer
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.BUSINESS_CUSTOMER_NUMBER_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.BUSINESS_CUSTOMER_NUMBER_LENGTH)
	String getBusinessCustomerNumber();

	/**
	 * @return the national ident of customer
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_NATIONAL_IDENT_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_NATIONAL_IDENT_LENGTH)
	String getCustomerNationalIdent();

	/**
	 * @return the name of customer
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_NAME_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_NAME_LENGTH)
	String getCustomerName();

	/**
	 * @return the customerType
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_TYPE_NULLABLE)
	BCnCustomerType getCustomerType();

	/**
	 * @return the customer origin group
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_ORIGIN_ID_NULLABLE)
	BCiKeyValueOTO<BCcDataId, String> getCustomerOriginGroup();

	/**
	 * @return the customer origin
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_ORIGIN_ID_NULLABLE)
	BCiKeyValueOTO<BCcDataId, String> getCustomerOrigin();

	/**
	 * @return the street
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.STREET_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.STREET_LENGTH)
	String getStreet();

	/**
	 * @return the streetNumber
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.STREET_NUMBER_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.STREET_NUMBER_LENGTH)
	String getStreetNumber();

	/**
	 * @return the street and its number
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.STREET_NULLABLE
			|| BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.STREET_NUMBER_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.STREET_LENGTH
			+ BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.STREET_NUMBER_LENGTH + 1)
	String getStreetAndNumber();

	/**
	 * @return the city
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.CITY_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.CITY_LENGTH)
	String getCity();

	/**
	 * @return the zip
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.ZIP_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.ZIP_LENGTH)
	String getZip();

	/**
	 * @return the zip and city
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.ZIP_NULLABLE || BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.CITY_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.ZIP_LENGTH + BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.CITY_LENGTH + 1)
	String getZipAndCity();

	/**
	 * @return the phone
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.PHONE_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.PHONE_LENGTH)
	String getPhone();

	/**
	 * @return the fax
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.FAX_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.FAX_LENGTH)
	String getFax();

	/**
	 * @return the mail
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.EMAIL_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.EMAIL_LENGTH)
	String getEmail();

	/**
	 * @return the reason why email was not filled
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.NO_EMAIL_REASON_NULLABLE)
	BCnNoEmailReason getNoEmailReason();

	/**
	 * @return the email support type
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.EMAIL_SUPPORT_TYPE_NULLABLE)
	BCnEmailSupportType getEmailSupportType();

	/**
	 * @return the web page
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.WWW_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.WWW_LENGTH)
	String getWww();

	/**
	 * @return name of the user who created the customer
	 */
	String getCustomerAddressCreatedByUserName();

	/**
	 * @return the date when the customer was created
	 */
	Date getCustomerAddressCreatedAt();

	/**
	 * @return name of the user who changed the customer address data
	 */
	String getCustomerAddressChangedByUserName();

	/**
	 * @return the date when the customer was changed
	 */
	Date getCustomerAddressChangedAt();

	/* Action securities */

	/**
	 * Indicates whether "customer address data" can be modified or not
	 *
	 * @return permission level for the "customer address data" modification
	 */
	BCnPermissionLevel getCustomerAddressDataModificationPermissionLevel();

	/* Field securities */

	/**
	 * @return permission level for viewing customer phone
	 */
	BCnPermissionLevel getViewCustomerPhonePermissionLevel();

	/**
	 * @return permission level for viewing customer fax
	 */
	BCnPermissionLevel getViewCustomerFaxPermissionLevel();

	/**
	 * @return permission level for viewing customer email
	 */
	BCnPermissionLevel getViewCustomerEmailPermissionLevel();

	/**
	 * Indicates whether the customer type can be modified or not
	 *
	 * @return permission level for the modification of the customer type field
	 */
	BCnPermissionLevel getCustomerTypeModificationPermissionLevel();

	/**
	 * Indicates whether the customer origin group can be modified or not
	 *
	 * @return permission level for the modification of the customer origin group field
	 */
	BCnPermissionLevel getCustomerOriginGroupModificationPermissionLevel();

	/**
	 * Indicates whether the customer origin can be modified or not
	 *
	 * @return permission level for the modification of the customer origin field
	 */
	BCnPermissionLevel getCustomerOriginModificationPermissionLevel();

	/**
	 * @return the array of available customer types
	 */
	BCnCustomerType[] getAvailableCustomerTypes();

	/**
	 * @return the list of available email support types
	 */
	List<BCnEmailSupportType> getAvailableEmailSupportTypeList();

	/**
	 * @return list of field descriptors
	 */
	@Valid
	List<BCiFieldDescriptorOTO> getFieldDescriptorList();

}
