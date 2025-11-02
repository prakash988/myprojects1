package com.bcpraha.prj.sdbp.bl.facade.to.admin.customer;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiNewCustomerCategoryStructureITO}
 * </p>
 * <p>
 * Description: New customer category structure ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.jurcik
 * @date 7/24/2023 1:21 PM
 */
@PlTO
public interface BCiNewCustomerCategoryStructureITO extends BCiCustomerCategoryStructureITO {

	/**
	 * Gets customer category structure id.
	 *
	 * @return customer category structure id
	 */
	@Nullable(true)
	BCcDataId getSourceCustomerCategoryStructureId();

}
