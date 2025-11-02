package com.bcpraha.prj.sdsc.bl.facade.to.sales;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;

/**
 * <p>
 * Title: {@link BCiSaleRegistrationActionDataOTO}
 * </p>
 * <p>
 * Description: Sale registration action data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 23.01.2019 9:18
 */
@PlTO
public interface BCiSaleRegistrationActionDataOTO extends BCiOutputDataObject {

	/**
	 * @return sale registration statistics viewing permission level
	 */
	BCnPermissionLevel getSaleRegistrationStatisticsViewingPermissionLevel();

	/**
	 * @return sale registration updating permission level
	 */
	BCnPermissionLevel getSaleRegistrationUpdatingPermissionLevel();

	/**
	 * @return sale registration deletion permission level
	 */
	BCnPermissionLevel getSaleRegistrationDeletionPermissionLevel();

}
