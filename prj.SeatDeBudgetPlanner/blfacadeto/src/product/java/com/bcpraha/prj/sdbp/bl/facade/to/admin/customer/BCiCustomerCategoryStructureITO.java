package com.bcpraha.prj.sdbp.bl.facade.to.admin.customer;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdbp.bl.common.customer.BCnCustomerCategoryStructureState;

/**
 * <p>
 * Title: {@link BCiCustomerCategoryStructureITO}
 * </p>
 * <p>
 * Description: Customer category structure ITO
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
public interface BCiCustomerCategoryStructureITO extends BCiInputDataObject {

	/**
	 * @return transaction id
	 */
	@Nullable(false)
	BCcDataId getTransactionId();

	/**
	 * @return customer structure state
	 */
	@Nullable(false)
	BCnCustomerCategoryStructureState getCustomerStructureState();

}
