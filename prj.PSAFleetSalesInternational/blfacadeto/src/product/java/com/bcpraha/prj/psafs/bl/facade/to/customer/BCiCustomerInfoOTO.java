package com.bcpraha.prj.psafs.bl.facade.to.customer;

import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerType;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiMarketContextAwareOTO;

/**
 * <p>
 * Title: {@link BCiCustomerInfoOTO}
 * </p>
 * <p>
 * Description: Customer info OTO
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
 * @date 16.9.2013 14:38:37
 */
@PlTO
public interface BCiCustomerInfoOTO extends BCiMarketContextAwareOTO, BCiOutputDataObject {

	/**
	 * @return the identifier of the customer
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_ID_NULLABLE)
	BCcDataId getCustomerId();

	/**
	 * @return the identifier of the market id
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.MARKET_ID_NULLABLE)
	BCcDataId getMarketId();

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
	 * @return the street and number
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
	 * @return the customerType
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_TYPE_NULLABLE)
	BCnCustomerType getCustomerType();

	/**
	 * @return the customer business type name
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_BUSINESS_TYPE_ID_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.LCU_CUSTOMER_BUSINESS_TYPE_ENTITY.CUSTOMER_BUSINESS_TYPE_NAME_LENGTH)
	String getCustomerBusinessTypeName();

	/**
	 * @return the customerCareType
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_CARE_TYPE_NULLABLE)
	BCnCustomerMarketDependentCareType getCustomerCareType();

}
