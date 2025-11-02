package com.bcpraha.prj.sdbp.bl.facade.to.admin.customer;

import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiCustomerClusterDescriptionOTO}
 * </p>
 * <p>
 * Description: Customer cluster description
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 26.07.2023 10:40
 */
@PlTO
public interface BCiCustomerClusterDescriptionOTO extends BCiOutputDataObject {

	/**
	 * @return customer cluster descriptor
	 */
	@NotNull
	String getCustomerClusterName();

	/**
	 * @return customer cluster code
	 */
	@NotNull
	String getCustomerClusterCode();

}
