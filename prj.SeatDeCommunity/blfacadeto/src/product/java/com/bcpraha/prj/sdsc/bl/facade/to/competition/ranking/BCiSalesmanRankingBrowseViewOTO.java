package com.bcpraha.prj.sdsc.bl.facade.to.competition.ranking;

import javax.validation.Valid;

import com.bcpraha.common.common.datalist.BCiBaseDataListOTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdsc.bl.common.to.common.BCiRecordPositionInResultSetOTO;

/**
 * <p>
 * Title: {@link BCiSalesmanRankingBrowseViewOTO}
 * </p>
 * <p>
 * Description: Salesman ranking browse view OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 13.12.2018 11:34
 */
@PlTO
public interface BCiSalesmanRankingBrowseViewOTO extends BCiBaseDataListOTO<BCiSalesmanRankingItemOTO> {

	/**
	 * @return the selected salesman (optional)
	 */
	@Valid
	BCiRecordPositionInResultSetOTO getSelectedSalesmanRecordPosition();


	/* Action permissions */

	/**
	 * Indicates whether a salesman ranking list can be exported
	 *
	 * @return permission level for the salesman ranking list export
	 */
	BCnPermissionLevel getSalesmanRankingListExportPermissionLevel();

	/**
	 * @return get salesman context selection permission level
	 */
	BCnPermissionLevel getSalesmanContextSelectionPermissionLevel();

}
