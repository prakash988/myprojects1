package com.bcpraha.prj.psafs.bl.facade.to.admin.centralaccount;

import com.bcpraha.common.common.datalist.BCiBaseDataListOTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.to.admin.centralaccount.BCiCentralAccountItemOTO;

/**
 * <p>
 * Title: {@link BCiCentralAccountBrowseViewOTO}
 * </p>
 * <p>
 * Description: Central account browse view OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.jurcik
 * @date 09.07.2024 10:39
 */
@PlTO
public interface BCiCentralAccountBrowseViewOTO extends BCiBaseDataListOTO<BCiCentralAccountItemOTO> {

	/**
	 * Indicates whether a new "central account" can be created or not
	 *
	 * @return permission level for the "central account" creation
	 */
	BCnPermissionLevel getCentralAccountCreationPermissionLevel();

	/**
	 * Indicates whether "central account list" can be exported or not
	 *
	 * @return permission level for the "central account list" exported
	 */
	BCnPermissionLevel getCentralAccountExportListPermissionLevel();

}
