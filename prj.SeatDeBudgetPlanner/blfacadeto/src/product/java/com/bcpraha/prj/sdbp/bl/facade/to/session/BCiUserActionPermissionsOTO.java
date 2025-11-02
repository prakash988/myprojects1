package com.bcpraha.prj.sdbp.bl.facade.to.session;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;

/**
 * <p>
 * Title: {@link BCiUserActionPermissionsOTO}
 * </p>
 * <p>
 * Description: User action permission OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 1666 $
 * @date 16.2.2016 16:20:32
 */
@PlTO
public interface BCiUserActionPermissionsOTO extends BCiOutputDataObject {

	/**
	 * @return permission level for changing login possibility
	 */
	BCnPermissionLevel getChangeUserLoginPossibilityPermissionLevel();

	/**
	 * @return permission level for switching the themes
	 */
	BCnPermissionLevel getThemeSwitchingPermissionLevel();

	/**
	 * @return permission level for home dashboard
	 */
	BCnPermissionLevel getViewHomeDashboard();

	/**
	 * @return permission level for accessing the promote action list
	 */
	BCnPermissionLevel getViewPromoteActionListPermissionLevel();

	/**
	 * @return permission level for accessing the promote action planning version list
	 */
	BCnPermissionLevel getViewPromoteActionPlanningVersionListPermissionLevel();

	/**
	 * @return permission level for accessing the baseline budget list
	 */
	BCnPermissionLevel getViewBaselineBudgetListPermissionLevel();

	/**
	 * @return permission level for accessing the budget analysis list
	 */
	BCnPermissionLevel getViewBudgetAnalysisListPermissionLevel();

	/**
	 * @return permission level for accessing the promote action analysis data (promote actions overview)
	 */
	BCnPermissionLevel getViewPromoteActionAnalysisAccordingToActionsPermissionLevel();

	/**
	 * @return permission level for accessing the promote action analysis data (car models overview)
	 */
	BCnPermissionLevel getViewPromoteActionAnalysisAccordingToCarModelsPermissionLevel();

	/**
	 * @return permission level for accessing the promote action analysis data (overall overview)
	 */
	BCnPermissionLevel getViewPromoteActionAnalysisOverallOverviewPermissionLevel();

	/**
	 * @return permission level for accessing planning parameter management
	 */
	BCnPermissionLevel getViewVolumePlanningDataPermissionLevel();

	/**
	 * @return view car list permission level
	 */
	BCnPermissionLevel getViewCarListPermissionLevel();

	/**
	 * @return view car model list permission level
	 */
	BCnPermissionLevel getViewCarModelListPermissionLevel();

	/**
	 * @return view car model set list permission level
	 */
	BCnPermissionLevel getViewCarModelSetListPermissionLevel();

	/**
	 * @return view customer category structure list permission level
	 */
	BCnPermissionLevel getViewCustomerCategoryStructureListPermissionLevel();

	/**
	 * @return permission level for accessing planning parameter management
	 */
	BCnPermissionLevel getViewPlanningParameterManagementPermissionLevel();

	/**
	 * @return permission level for accessing toc text block management
	 */
	BCnPermissionLevel getViewTocTextBlockListPermissionLevel();

	/**
	 * @return permission level for accessing the quartz job list
	 */
	BCnPermissionLevel getViewQuartzJobListPermissionLevel();

}
