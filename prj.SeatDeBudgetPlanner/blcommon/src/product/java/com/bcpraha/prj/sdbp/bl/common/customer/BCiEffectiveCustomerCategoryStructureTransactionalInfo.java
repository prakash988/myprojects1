package com.bcpraha.prj.sdbp.bl.common.customer;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCiEffectiveCustomerCategoryStructureTransactionalInfo}
 * </p>
 * <p>
 * Description: Customer category structure info
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 17.06.2020 11:31
 */
public interface BCiEffectiveCustomerCategoryStructureTransactionalInfo extends BCiEffectiveCustomerCategoryStructureInfo {

	/**
	 * @return customer category item id
	 */
	BCcDataId getCustomerCategoryStructureItemId();

	/**
	 * @return customer category transaction item id
	 */
	BCcDataId getCustomerCategoryStructureItemTransactionId();

}
