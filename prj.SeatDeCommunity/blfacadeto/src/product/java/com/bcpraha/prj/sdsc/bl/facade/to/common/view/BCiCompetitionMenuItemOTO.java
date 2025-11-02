package com.bcpraha.prj.sdsc.bl.facade.to.common.view;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;

/**
 * <p>
 * Title: {@link BCiCompetitionMenuItemOTO}
 * </p>
 * <p>
 * Description: Competition menu item
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 21.11.2018 13:31
 */
@PlTO
public interface BCiCompetitionMenuItemOTO extends BCiMainMenuItemOTO {

	/**
	 * @return the identifier of the competition
	 */
	BCcDataId getCompetitionId();


	/* Permissions */

	/**
	 * @return indicates whether the user can see competition introduction page
	 */
	BCnPermissionLevel getViewIntroductionPermissionLevel();

	/**
	 * @return indicates whether the user can see competition information page
	 */
	BCnPermissionLevel getViewInformationPermissionLevel();

	/**
	 * @return indicates whether the user can see competition rules page
	 */
	BCnPermissionLevel getViewRulesPermissionLevel();

	/**
	 * @return indicates whether the user can see competition ranking page
	 */
	BCnPermissionLevel getViewRankingListPermissionLevel();

	/**
	 * @return indicates whether the user can see sale ranking page
	 */
	BCnPermissionLevel getViewSalesRatingPermissionLevel();

	/**
	 * @return indicates whether the user can see sale registration page
	 */
	BCnPermissionLevel getViewSaleRegistrationListPermissionLevel();

	/**
	 * @return view slot machine permission level
	 */
	BCnPermissionLevel getViewSlotMachinePermissionLevel();

	/**
	 * @return view slot machine configuration permission level
	 */
	BCnPermissionLevel getViewSlotMachineConfigurationPermissionLevel();

	/**
	 * @return view spinning wheel permission level
	 */
	BCnPermissionLevel getViewSpinningWheelPermissionLevel();

	/**
	 * @return view spinning wheel  configuration permission level
	 */
	BCnPermissionLevel getViewSpinningWheelConfigurationPermissionLevel();

	/* Reports */

	/**
	 * @return salesman ranking report generation permission level
	 */
	BCnPermissionLevel getSalesmanRankingReportGenerationPermissionLevel();

	/**
	 * @return invalid sale registration report generation permission level
	 */
	BCnPermissionLevel getInvalidSaleRegistrationReportGenerationPermissionLevel();

}
