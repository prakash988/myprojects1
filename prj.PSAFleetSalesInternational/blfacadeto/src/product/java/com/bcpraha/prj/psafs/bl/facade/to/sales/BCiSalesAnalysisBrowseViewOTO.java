package com.bcpraha.prj.psafs.bl.facade.to.sales;

import com.bcpraha.common.common.datalist.BCiBaseDataListOTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.to.sales.BCiSalesAnalysisItemOTO;

/**
 * <p>
 * Title: {@link BCiSalesAnalysisBrowseViewOTO}
 * </p>
 * <p>
 * Description: sales analysis browse view OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 2/23/2021 10:53 AM
 */
@PlTO
public interface BCiSalesAnalysisBrowseViewOTO extends BCiBaseDataListOTO<BCiSalesAnalysisItemOTO> {

	/* Action securities */

	/**
	 * @return the permission level for the sales analysis list exporting
	 */
	BCnPermissionLevel getSalesAnalysisListExportPermissionLevel();

	/**
	 * @return the permission level for the selected sales data updating
	 */
	BCnPermissionLevel getSelectedSalesDataUpdatePermissionLevel();

}
