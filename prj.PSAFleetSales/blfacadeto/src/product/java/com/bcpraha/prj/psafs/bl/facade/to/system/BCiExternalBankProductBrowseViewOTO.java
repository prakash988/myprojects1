package com.bcpraha.prj.psafs.bl.facade.to.system;

import com.bcpraha.common.common.datalist.BCiBaseDataListOTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.to.system.BCiExternalBankProductItemOTO;

/**
 * <p>
 * Title: {@link BCiExternalBankProductBrowseViewOTO}
 * </p>
 * <p>
 * Description: External bank product browse view OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 6/17/2019 4:45 PM
 */
@PlTO
public interface BCiExternalBankProductBrowseViewOTO extends BCiBaseDataListOTO<BCiExternalBankProductItemOTO> {
	/* Action permissions */

	/**
	 * Indicates whether a external bank product list can be exported
	 *
	 * @return permission level for the external bank product list export
	 */
	BCnPermissionLevel getExternalBankProductListExportPermissionLevel();
}
