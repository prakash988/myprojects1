package com.bcpraha.prj.psafs.bl.facade.to.customer.contract;

import com.bcpraha.common.common.datalist.BCiBaseDataListOTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.to.customer.BCiCustomerContractItemOTO;

/**
 * <p>
 * Title: {@link BCiCustomerContractBrowseViewOTO}
 * </p>
 * <p>
 * Description: Customer contract browse view OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 62 $
 * @date 11.2.2013 14:04:34
 */
@PlTO
public interface BCiCustomerContractBrowseViewOTO extends BCiBaseDataListOTO<BCiCustomerContractItemOTO> {

	/* Action securities */

	/**
	 * @return the permission level for the customer contract list exporting
	 */
	BCnPermissionLevel getCustomerContractListExportPermissionLevel();

}
