package com.bcpraha.prj.psafs.bl.facade.to.customer;

import java.util.List;

import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiSkippableMessageOTO;

/**
 * <p>
 * Title: {@link BCiCustomerAddressModificationResultOTO}
 * </p>
 * <p>
 * Description: Customer address modification result
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 01.02.2024 11:05
 */
@PlTO
public interface BCiCustomerAddressModificationResultOTO extends BCiModificationResultOTO {

	/**
	 * @return async process id
	 */
	String getPostProcessId();

	/**
	 * @return skippable message list
	 */
	List<BCiSkippableMessageOTO> getSkippableMessageList();

}
