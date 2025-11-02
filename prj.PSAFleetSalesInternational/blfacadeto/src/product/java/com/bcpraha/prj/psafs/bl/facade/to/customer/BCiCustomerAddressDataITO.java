package com.bcpraha.prj.psafs.bl.facade.to.customer;

import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerLeaserType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerType;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>Title: {@link BCiCustomerAddressDataITO}</p>
 * <p>Description: Customer address data ITO</p>
 * <p>Copyright: Copyright (c) 2013 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author roman.kunovsky
 * @version $Rev$
 * @date 27. 11. 2013 8:40:37
 */
@BlTO
public interface BCiCustomerAddressDataITO extends BCiInputDataObject {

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
	 * @return customer business type id
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_BUSINESS_TYPE_ID_NULLABLE)
	BCcDataId getCustomerBusinessTypeId();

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
	 * @return the customerOriginId
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_ORIGIN_ID_NULLABLE)
	BCcDataId getCustomerOriginId();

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
	 * @return the province
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.PROVINCE_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.PROVINCE_LENGTH)
	String getProvince();

	/**
	 * @return the country id
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.COUNTRY_ID_NULLABLE)
	BCcDataId getCountryId();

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
	 * @return the preferred language language
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.PREFERRED_LANGUAGE_ID_NULLABLE)
	BCcDataId getLanguageId();

	/**
	 * @return list of customer DVLAs
	 */
	@Valid
	List<BCiCustomerDvlaITO> getCustomerDvlaList();

}
