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
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerLeaserType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerType;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiLanguageKeyValueOTO;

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
	 * @return the customer code
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_CODE_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_CODE_LENGTH)
	String getCustomerCode();

	/**
	 * @return the customer national ident
	 */
	@Nullable(BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_NATIONAL_IDENT_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_NATIONAL_IDENT_LENGTH)
	String getCustomerNationalIdent();

	/**
	 * @return the customer national ident
	 */
	@Nullable(BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_VAT_IDENT_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_VAT_IDENT_LENGTH)
	String getCustomerVatIdent();

	/**
	 * @return the legal name of customer
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_LEGAL_NAME_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_LEGAL_NAME_LENGTH)
	String getCustomerLegalName();

	/**
	 * @return the commercial name of customer
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_COMMERCIAL_NAME_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_COMMERCIAL_NAME_LENGTH)
	String getCustomerCommercialName();

	/**
	 * @return the duns number
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.DUNS_NUMBER_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.DUNS_NUMBER_LENGTH)
	String getDunsNumber();

	/**
	 * @return the customerType
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_TYPE_NULLABLE)
	BCnCustomerType getCustomerType();

	/**
	 * @return customer care type
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_CARE_TYPE_NULLABLE)
	BCnCustomerMarketDependentCareType getCustomerCareType();

	/**
	 * @return customer business type
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_BUSINESS_TYPE_ID_NULLABLE)
	BCiCustomerBusinessTypeOTO getCustomerBusinessType();

	/**
	 * @return the leaser
	 */
	boolean isLeaser();

	/**
	 * @return leaser type
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.LEASER_TYPE_NULLABLE)
	BCnCustomerLeaserType getLeaserType();

	/**
	 * @return tco code
	 */
	@Nullable(BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.TCO_CODE_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.TCO_CODE_LENGTH)
	String getTcoCode();

	/**
	 * @return ccb code
	 */
	@Nullable(BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.CCB_CODE_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.CCB_CODE_LENGTH)
	String getCcbCode();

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
	 * @return the province
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.PROVINCE_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.PROVINCE_LENGTH)
	String getProvince();

	/**
	 * @return the country
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.COUNTRY_ID_NULLABLE)
	BCiKeyValueOTO<BCcDataId, String> getCountry();

	/**
	 * @return the customer address 1
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_ADDRESS_1_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_ADDRESS_1_LENGTH)
	String getCustomerAddress1();

	/**
	 * @return the customer address 2
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_ADDRESS_2_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_ADDRESS_2_LENGTH)
	String getCustomerAddress2();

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
	 * @return the web page
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.WWW_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.WWW_LENGTH)
	String getWww();

	/**
	 * @return effective language
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.PREFERRED_LANGUAGE_ID_NULLABLE)
	BCiLanguageKeyValueOTO getLanguage();

	/**
	 * @return list of customer DVLAs
	 */
	@Valid
	List<BCiCustomerDvlaOTO> getCustomerDvlaList();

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
	 * Gets customer national ident field permission level
	 *
	 * @return customer national ident field permission level
	 */
	BCnPermissionLevel getCustomerNationalIdentFieldPermissionLevel();

	/**
	 * Gets customer VAT ident field permission level
	 *
	 * @return customer VAT ident field permission level
	 */
	BCnPermissionLevel getCustomerVatIdentFieldPermissionLevel();

	/**
	 * Gets customer legal name field permission level
	 *
	 * @return customer legal name field permission level
	 */
	BCnPermissionLevel getCustomerLegalNameFieldPermissionLevel();

	/**
	 * Gets customer commercial name field permission level
	 *
	 * @return customer commercial name field permission level
	 */
	BCnPermissionLevel getCustomerCommercialNameFieldPermissionLevel();

	/**
	 * Gets duns number field permission level
	 *
	 * @return duns number field permission level
	 */
	BCnPermissionLevel getDunsNumberFieldPermissionLevel();

	/**
	 * Gets customer type field permission level
	 *
	 * @return customer type field permission level
	 */
	BCnPermissionLevel getCustomerTypeFieldPermissionLevel();

	/**
	 * Indicates whether the customer care type can be modified or not
	 *
	 * @return permission level for the modification of the customer care type field
	 */
	BCnPermissionLevel getCustomerCareTypeModificationPermissionLevel();

	/**
	 * Gets customer business type field permission level
	 *
	 * @return customer business type field permission level
	 */
	BCnPermissionLevel getCustomerBusinessTypeFieldPermissionLevel();

	/**
	 * Gets is leaser field permission level
	 *
	 * @return is leaser field permission level
	 */
	BCnPermissionLevel getIsLeaserFieldPermissionLevel();

	/**
	 * Gets customer leaser field permission level
	 *
	 * @return customer leaser field permission level
	 */
	BCnPermissionLevel getCustomerLeaserFieldPermissionLevel();

	/**
	 * Indicates whether "tco code" can be modified or not
	 *
	 * @return permission level for the "tco code" modification
	 */
	BCnPermissionLevel getTcoCodeFieldPermissionLevel();

	/**
	 * Indicates whether "ccb code" can be modified or not
	 *
	 * @return permission level for the "ccb code" modification
	 */
	BCnPermissionLevel getCcbCodeFieldPermissionLevel();

	/**
	 * Gets customer origin field permission level
	 *
	 * @return customer origin field permission level
	 */
	BCnPermissionLevel getCustomerOriginFieldPermissionLevel();

	/**
	 * Gets street field permission level
	 *
	 * @return street field permission level
	 */
	BCnPermissionLevel getStreetFieldPermissionLevel();

	/**
	 * Gets street number field permission level
	 *
	 * @return street number field permission level
	 */
	BCnPermissionLevel getStreetNumberFieldPermissionLevel();

	/**
	 * Gets city field permission level
	 *
	 * @return city field permission level
	 */
	BCnPermissionLevel getCityFieldPermissionLevel();

	/**
	 * Gets zip field permission level
	 *
	 * @return zip field permission level
	 */
	BCnPermissionLevel getZipFieldPermissionLevel();

	/**
	 * Gets province field permission level
	 *
	 * @return province field permission level
	 */
	BCnPermissionLevel getProvinceFieldPermissionLevel();

	/**
	 * Gets country field permission level
	 *
	 * @return country field permission level
	 */
	BCnPermissionLevel getCountryFieldPermissionLevel();

	/**
	 * Gets customer address 1 field permission level
	 *
	 * @return customer address 1 field permission level
	 */
	BCnPermissionLevel getCustomerAddress1FieldPermissionLevel();

	/**
	 * Gets customer address 2 field permission level
	 *
	 * @return customer address 2 field permission level
	 */
	BCnPermissionLevel getCustomerAddress2FieldPermissionLevel();

	/**
	 * Gets phone field permission level
	 *
	 * @return phone field permission level
	 */
	BCnPermissionLevel getPhoneFieldPermissionLevel();

	/**
	 * Gets fax field permission level
	 *
	 * @return fax field permission level
	 */
	BCnPermissionLevel getFaxFieldPermissionLevel();

	/**
	 * Gets email field permission level
	 *
	 * @return email field permission level
	 */
	BCnPermissionLevel getEmailFieldPermissionLevel();

	/**
	 * Gets www field permission level
	 *
	 * @return www field permission level
	 */
	BCnPermissionLevel getWwwFieldPermissionLevel();

	/**
	 * Gets language field permission level
	 *
	 * @return language field permission level
	 */
	BCnPermissionLevel getLanguageFieldPermissionLevel();

	/**
	 * Indicates whether the "customer DVLA list" field can be modified or not
	 *
	 * @return permission level for the modification of the "customer DVLA list" field
	 */
	BCnPermissionLevel getCustomerDvlaListFieldPermissionLevel();

	/**
	 * @return the array of available customer types
	 */
	BCnCustomerType[] getAvailableCustomerTypes();

	/**
	 * @return the available customer care types
	 */
	List<BCnCustomerMarketDependentCareType> getAvailableCustomerCareTypeList();

	/**
	 * @return the list of available email support types
	 */
	List<BCnEmailSupportType> getAvailableEmailSupportTypeList();

	/**
	 * @return list of field descriptors
	 */
	@Valid
	List<BCiFieldDescriptorOTO> getFieldDescriptorList();

	/**
	 * @return Indicates whether the zip code can contain alphanumeric characters or only numbers
	 */
	boolean isAlphanumericZipCodeSupported();

}
