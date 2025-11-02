package com.bcpraha.prj.sdsc.bl.facade.to.sales;

import com.bcpraha.common.common.datalist.BCiBaseDataListOTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdsc.bl.common.to.common.BCiRecordPositionInResultSetOTO;
import com.bcpraha.prj.sdsc.bl.common.to.sales.BCiSaleRegistrationItemOTO;

/**
 * <p>
 * Title: {@link BCiSaleRegistrationBrowseViewOTO}
 * </p>
 * <p>
 * Description: Salesman sale registration browse view OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 09.01.2019 11:44
 */
@PlTO
public interface BCiSaleRegistrationBrowseViewOTO extends BCiBaseDataListOTO<BCiSaleRegistrationItemOTO> {

	/**
	 * @return record position
	 */
	BCiRecordPositionInResultSetOTO getRecordPosition();

	/* Action permissions */

	/**
	 * Indicates whether a sale registration list can be exported
	 *
	 * @return permission level for the sale registration list export
	 */
	BCnPermissionLevel getSaleRegistrationListExportPermissionLevel();

	/**
	 * @return sale registration creation permission level
	 */
	BCnPermissionLevel getSaleRegistrationCreationPermissionLevel();

	/**
	 * @return sale registration action data viewing permission level
	 */
	BCnPermissionLevel getSaleRegistrationActionDataViewingPermissionLevel();

	/**
	 * @return sale registration searching permission level
	 */
	BCnPermissionLevel getSaleRegistrationSearchingPermissionLevel();

	/**
	 * @return user account group existence notification viewing permission level
	 */
	BCnPermissionLevel getUerAccountGroupExistenceNotificationViewingPermissionLevel();

}
