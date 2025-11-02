package com.bcpraha.prj.psafs.bl.facade.to.protocol;

import com.bcpraha.common.common.datalist.BCiBaseDataListOTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.to.protocol.BCiProtocolHistoryItemOTO;

/**
 * <p>
 * Title: {@link BCiProtocolHistoryBrowseViewOTO}
 * </p>
 * <p>
 * Description: protocol history browse view
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 5/18/2021 9:13 AM
 */
@PlTO
public interface BCiProtocolHistoryBrowseViewOTO extends BCiBaseDataListOTO<BCiProtocolHistoryItemOTO> {

	/* Action securities */

	/**
	 * @return the permission level for the protocol history list exporting
	 */
	BCnPermissionLevel getProtocolHistoryListExportPermissionLevel();

	/**
	 * @return the permission level for the protocol request list viewing
	 */
	BCnPermissionLevel getViewProtocolRequestListPermissionLevel();

	/**
	 * @return the permission level for the financial approval list viewing
	 */
	BCnPermissionLevel getViewFinancialApprovalListPermissionLevel();

}
