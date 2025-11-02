package com.bcpraha.prj.psafs.bl.facade.to.customer.performance;

import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiCustomerSalesTargetDetailOTO}
 * </p>
 * <p>
 * Description: Customer performance detail OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 21. 11. 2016 10:56:51
 * @version $Rev$
 */
@PlTO
public interface BCiCustomerSalesTargetDetailOTO extends BCiOutputDataObject {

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
	 * @return the name of customer
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_NAME_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_NAME_LENGTH)
	String getCustomerName();

	/**
	 * @return the street and number
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.STREET_NULLABLE
			|| BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.STREET_NUMBER_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.STREET_LENGTH
			+ BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.STREET_NUMBER_LENGTH + 1)
	String getStreetAndNumber();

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
	 * @return previous year
	 */
	@Nullable(value = false)
	Integer getPreviousYear();

	/**
	 * @return selected year
	 */
	@Nullable(value = false)
	Integer getSelectedYear();

	/**
	 * @return customer performance list
	 */
	@Valid
	List<BCiCustomerSalesTargetItemOTO> getSalesTargetList();

	/* Action securities */

	/**
	 * Indicates whether "customer" can be deleted or not
	 * 
	 * @return permission level for the "customer" deletion
	 */
	BCnPermissionLevel getCustomerSalesTargetModificationPermissionLevel();

}
