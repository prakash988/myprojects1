
package com.bcpraha.prj.psafs.bl.facade.to.customer;

import javax.validation.Valid;
import javax.validation.constraints.Size;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiKamDistrictAssigmentOTO;

/**
 * <p>
 * Title: {@link BCiSimplifiedCustomerCreationDataOTO}
 * </p>
 * <p>
 * Description: New simplified customer ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 11.05.2022 10:27
 */
@PlTO
public interface BCiSimplifiedCustomerCreationDataOTO extends BCiOutputDataObject {

	/**
	 * @return the customer national ident
	 */
	@Nullable(false)
	@Size(max = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_NATIONAL_IDENT_LENGTH)
	String getCustomerNationalIdent();

	/**
	 * @return the legal name of customer
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_LEGAL_NAME_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_LEGAL_NAME_LENGTH)
	String getCustomerLegalName();

	/**
	 * @return the street
	 */
	@Nullable(false)
	@Size(max = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.STREET_LENGTH)
	String getStreet();

	/**
	 * @return the streetNumber
	 */
	@Nullable(value = false)
	@Size(max = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.STREET_NUMBER_LENGTH)
	String getStreetNumber();

	/**
	 * @return the city
	 */
	@Nullable(false)
	@Size(max = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.CITY_LENGTH)
	String getCity();

	/**
	 * @return the zip
	 */
	@Nullable(false)
	@Size(max = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.ZIP_LENGTH)
	String getZip();

	/**
	 * @return the country id
	 */
	@Nullable(false)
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
	@Nullable(false)
	@Size(max = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.PHONE_LENGTH)
	String getPhone();

	/**
	 * @return preferred kam district id
	 */
	@Valid
	BCiKamDistrictAssigmentOTO getPreferredKamDistrict();

}
