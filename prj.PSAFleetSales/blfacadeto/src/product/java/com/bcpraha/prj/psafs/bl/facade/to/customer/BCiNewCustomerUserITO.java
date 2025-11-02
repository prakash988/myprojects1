package com.bcpraha.prj.psafs.bl.facade.to.customer;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiNewCustomerUserITO}
 * </p>
 * <p>
 * Description: New customer user ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2015 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @date 6.12.2015 18:54:08
 * @version $Rev: 584 $
 */
@PlTO
public interface BCiNewCustomerUserITO extends BCiCustomerUserITO {

	/**
	 * @return the identifier of the customer
	 */
	@Nullable(value = true)
	BCcDataId getCustomerId();

}
