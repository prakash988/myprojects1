package com.bcpraha.prj.sdbp.bl.facade.to.admin.customer;

import com.bcpraha.common.common.datalist.BCiBaseDataListOTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdbp.bl.common.to.admin.customer.BCiCustomerCategoryStructureItemOTO;

/**
 * <p>
 * Title: {@link BCiCustomerCategoryStructureBrowseViewOTO}
 * </p>
 * <p>
 * Description: Customer category structure browse view OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.jurcik
 * @date 7/24/2023 12:47 PM
 */
@PlTO
public interface BCiCustomerCategoryStructureBrowseViewOTO extends BCiBaseDataListOTO<BCiCustomerCategoryStructureItemOTO> {

	/**
	 * Indicates whether customer category structure can be exported
	 *
	 * @return customer category structure export permission level
	 */
	BCnPermissionLevel getCustomerCategoryStructureExportPermissionLevel();

}
