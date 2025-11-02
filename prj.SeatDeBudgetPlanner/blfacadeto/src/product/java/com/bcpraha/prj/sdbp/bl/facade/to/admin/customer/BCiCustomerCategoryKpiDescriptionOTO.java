package com.bcpraha.prj.sdbp.bl.facade.to.admin.customer;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiCustomerCategoryKpiDescriptionOTO}
 * </p>
 * <p>
 * Description: Customer category group description OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 26.07.2023 11:13
 */
@PlTO
public interface BCiCustomerCategoryKpiDescriptionOTO extends BCiOutputDataObject {

	/**
	 * @return customer category group code
	 */
	String getCustomerCategoryKpiCode();

	/**
	 * @return customer category group name
	 */
	String getCustomerCategoryKpiName();

}
