package com.bcpraha.prj.psafs.bl.facade.to.customer;

import java.util.Date;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiCustomerCareTypeModificationDataITO}
 * </p>
 * <p>
 * Description: Customer care type modification data ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 24.05.2021 13:18
 */
@PlTO
@BlTO
public interface BCiCustomerCareTypeModificationDataITO extends BCiInputDataObject, BCiVersionable {

	/**
	 * @return the customer id
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_ID_NULLABLE)
	BCcDataId getCustomerId();

	/**
	 * @return customer care
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_CARE_TYPE_NULLABLE)
	BCnCustomerMarketDependentCareType getCustomerCareType();

	/**
	 * @return protocol valid until
	 */
	@NotNull
	Date getProtocolValidUntil();

	/**
	 * @return customer business type id
	 */
	@Nullable(value = false)
	BCcDataId getCustomerBusinessTypeId();

	/**
	 * @return the customerOriginId
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_ORIGIN_ID_NULLABLE)
	BCcDataId getCustomerOriginId();

	/**
	 * @return customer sales area list
	 */
	@Valid
	@NotNull
	BCiCustomerAreaAssigmentITO getCustomerAreaAssigment();

}
