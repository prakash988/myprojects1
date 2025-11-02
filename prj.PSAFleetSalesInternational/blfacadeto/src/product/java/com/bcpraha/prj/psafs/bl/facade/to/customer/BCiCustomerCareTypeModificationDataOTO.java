package com.bcpraha.prj.psafs.bl.facade.to.customer;

import java.util.Date;
import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.BCiFieldDescriptorOTO;
import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiCustomerCareTypeModificationDataOTO}
 * </p>
 * <p>
 * Description: Customer care modification data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 24.05.2021 13:17
 */
@PlTO
@BlTO
public interface BCiCustomerCareTypeModificationDataOTO extends BCiOutputDataObject, BCiVersionable {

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
	 * @return protocol valid until
	 */
	Date getMinimalProtocolValidUntil();

	/**
	 * @return is international customer
	 */
	boolean isInternationalCustomer();

	/**
	 * @return customer business type
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_BUSINESS_TYPE_ID_NULLABLE)
	BCiKeyValueOTO<BCcDataId, String> getCustomerBusinessType();

	/**
	 * @return the customer origin
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_ORIGIN_ID_NULLABLE)
	BCiKeyValueOTO<BCcDataId, String> getCustomerOrigin();

	/**
	 * @return customer area assigment
	 */
	@Valid
	@NotNull
	BCiCustomerAreaAssigmentOTO getCustomerAreaAssigment();

	/**
	 * @return message
	 */
	String getMessage();

	/**
	 * @return field descriptor list
	 */
	List<BCiFieldDescriptorOTO> getFieldDescriptorList();

}
