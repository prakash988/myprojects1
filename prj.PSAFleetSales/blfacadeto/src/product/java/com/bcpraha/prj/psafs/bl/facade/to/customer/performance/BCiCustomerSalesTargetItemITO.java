package com.bcpraha.prj.psafs.bl.facade.to.customer.performance;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiCustomerSalesTargetItemITO}
 * </p>
 * <p>
 * Description: Customer sales target item ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 21. 11. 2016 17:21:16
 * @version $Rev$
 */
@PlTO
public interface BCiCustomerSalesTargetItemITO extends BCiInputDataObject {

	/**
	 * @return customer sales target id
	 */
	@Nullable(value = true)
	BCcDataId getCustomerSalesTargetId();

	/**
	 * @return change timestamp
	 */
	@Nullable(value = true)
	Long getChangeTimestamp();

	/**
	 * @return the month
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_SALES_TARGET_ENTITY.MONTH_NULLABLE)
	Integer getMonth();

	/**
	 * @return current target
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_SALES_TARGET_ENTITY.SALES_TARGET_NULLABLE)
	Integer getSelectedYearTarget();

}
