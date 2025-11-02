package com.bcpraha.prj.psafs.bl.facade.to.customer;

import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;

/**
 * <p>
 * Title: {@link BCiCustomerSubsidiaryGlobalImportDataITO}
 * </p>
 * <p>
 * Description: Customer subsidiary import data
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 02.09.2021 12:31
 */
public interface BCiCustomerSubsidiaryGlobalImportDataITO extends BCiInputDataObject {

	/**
	 * @return the identifier of the customer
	 */
	BCcDataId getMasterCustomerId();

	/**
	 * @return slave customer list
	 */
	List<BCiCustomerSubsidiaryGlobalImportItemITO> getSlaveCustomerList();
}
