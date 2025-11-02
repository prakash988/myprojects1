package com.bcpraha.prj.psafs.bl.facade.to.admin.customerorigin;

import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerCareType;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiCustomerOriginITO}
 * </p>
 * <p>
 * Description: Customer origin ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 31.03.2021 13:19
 */
@PlTO
public interface BCiCustomerOriginITO extends BCiInputDataObject {

	/**
	 * @return the customer origin code
	 */
	@Nullable(value = BCcgTOConstraintMetadata.LCU_CUSTOMER_ORIGIN_ENTITY.CUSTOMER_ORIGIN_CODE_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.LCU_CUSTOMER_ORIGIN_ENTITY.CUSTOMER_ORIGIN_CODE_LENGTH)
	String getCustomerOriginCode();

	/**
	 * @return the customer origin externalCode
	 */
	@Nullable(value = BCcgTOConstraintMetadata.LCU_CUSTOMER_ORIGIN_ENTITY.EXTERNAL_CUSTOMER_ORIGIN_CODE_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.LCU_CUSTOMER_ORIGIN_ENTITY.EXTERNAL_CUSTOMER_ORIGIN_CODE_LENGTH)
	String getExternalCustomerOriginCode();

	/**
	 * @return the customer origin name
	 */
	@Nullable(value = BCcgTOConstraintMetadata.LCU_CUSTOMER_ORIGIN_ENTITY.CUSTOMER_ORIGIN_NAME_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.LCU_CUSTOMER_ORIGIN_ENTITY.CUSTOMER_ORIGIN_NAME_LENGTH)
	String getCustomerOriginName();

	/**
	 * @return the activity flag
	 */
	boolean isActive();

	/**
	 * @return customer care type
	 */
	@Nullable(value = BCcgTOConstraintMetadata.LCU_CUSTOMER_ORIGIN_GROUP_ENTITY.CUSTOMER_CARE_TYPE_NULLABLE)
	BCnCustomerCareType getCustomerCareType();

}
