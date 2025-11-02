package com.bcpraha.prj.sdbp.bl.facade.to.admin.customer;

import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiNewCustomerCategoryStructureMemberITO}
 * </p>
 * <p>
 * Description: Customer category structure common member detail OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 27.07.2023 12:48
 */
@PlTO
public interface BCiNewCustomerCategoryStructureMemberITO extends BCiCustomerCategoryStructureMemberITO {

	/**
	 * @return is channel
	 */
	boolean isChannel();

}
