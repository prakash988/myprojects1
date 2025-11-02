package com.bcpraha.prj.sdbp.bl.facade.session;

import java.util.List;
import java.util.Locale;

import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdbp.bl.common.system.BCnLanguage;
import com.bcpraha.prj.sdbp.bl.common.system.BCnMandant;
import com.bcpraha.prj.sdbp.bl.common.system.BCnUserRole;
import com.bcpraha.prj.sdbp.bl.facade.common.BCcCommonTOHelper;
import com.bcpraha.prj.sdbp.bl.facade.to.session.BCiPortletInfoOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.session.BCiUserActionPermissionsOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.session.BCiUserLoginDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.session.BCiUserLoginPossibilityOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.session.BCiUserSessionInfoOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.session.BCigdPortletInfoOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.session.BCigdUserActionPermissionsOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.session.BCigdUserLoginDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.session.BCigdUserLoginPossibilityOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.session.BCigdUserSessionInfoOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.session.BCnPortletType;
import com.bcpraha.prj.sdbp.bl.facade.to.session.BCnTheme;
import com.bcpraha.prj.sdbp.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.sdbp.dal.eo.system.BCcUserRoleEO;

/**
 * <p>
 * Title: {@link BCcSessionTOHelper}
 * </p>
 * <p>
 * Description: Session TO helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 1666 $
 * @date 4.2.2013 17:44:50
 */
@Service
public class BCcSessionTOHelper extends BCcCommonTOHelper {

	/**
	 * Fills {@link BCiUserLoginPossibilityOTO}
	 *
	 * @param aUserLoginPossibilityOTO TO to fill
	 * @param aUserRoleEO Source data
	 * @return Filled TO
	 */
	public BCigdUserLoginPossibilityOTO fillUserLoginPossibilityOTO(
			BCigdUserLoginPossibilityOTO aUserLoginPossibilityOTO,
			BCcUserRoleEO aUserRoleEO) {

		aUserLoginPossibilityOTO.setUserRole(aUserRoleEO.getUserRoleDefinition().getUserRole());

		return aUserLoginPossibilityOTO;
	}

	/**
	 * Fills {@link BCiUserLoginDataOTO}
	 *
	 * @param aUserLoginDataOTO OTO to fill
	 * @param aUserEO the user EO
	 * @param aDisclaimer the disclaimer text
	 * @param aLanguage language
	 * @param aAvailableLanguageList available language list
	 * @param aUserLoginPossibilityList user login possibility list
	 * @return filled OTO
	 */
	public BCiUserLoginDataOTO fillUserLoginDataOTO(
			BCigdUserLoginDataOTO aUserLoginDataOTO,
			BCcUserEO aUserEO,
			String aDisclaimer,
			BCnLanguage aLanguage,
			List<BCnLanguage> aAvailableLanguageList,
			List<BCiUserLoginPossibilityOTO> aUserLoginPossibilityList) {

		aUserLoginDataOTO.setLanguage(aLanguage);
		aUserLoginDataOTO.setAvailableLanguageList(aAvailableLanguageList);
		aUserLoginDataOTO.setUserLoginPossibilityList(aUserLoginPossibilityList);
		aUserLoginDataOTO.setDisclaimer(aDisclaimer);

		return aUserLoginDataOTO;
	}

	/**
	 * Fills {@link BCiUserSessionInfoOTO}
	 *
	 * @param aUserSessionInfoOTO TO to fill
	 * @param aUserId identifier of the user
	 * @param aDisplayName Current user display name
	 * @param aUserRole Current user role
	 * @param aMandant Current mandant
	 * @param aTheme the current theme
	 * @param aPortletLayout portlet layout
	 * @param aIsLoginPossibilitiesChoiceNeeded is login possibilities choice needed
	 * @param aCurrentLocale user current locale
	 * @param aCurrentFormattingLocale user current formatting locale
	 * @param aUserActionPermissionsOTO User action permissions
	 * @return Filled TO
	 */
	public BCigdUserSessionInfoOTO fillUserSessionInfoOTO(
			BCigdUserSessionInfoOTO aUserSessionInfoOTO,
			BCcDataId aUserId,
			String aDisplayName,
			BCnUserRole aUserRole,
			BCnMandant aMandant,
			BCnTheme aTheme,
			BCiPortletInfoOTO[][] aPortletLayout,
			boolean aIsLoginPossibilitiesChoiceNeeded,
			Locale aCurrentLocale,
			Locale aCurrentFormattingLocale,
			BCiUserActionPermissionsOTO aUserActionPermissionsOTO) {

		aUserSessionInfoOTO.setUserId(aUserId);
		aUserSessionInfoOTO.setDisplayName(aDisplayName);
		aUserSessionInfoOTO.setUserRole(aUserRole);
		aUserSessionInfoOTO.setMandant(aMandant);
		aUserSessionInfoOTO.setTheme(aTheme);
		aUserSessionInfoOTO.setPortletLayout(aPortletLayout);
		aUserSessionInfoOTO.setLoginPossibilitiesChoiceNeeded(aIsLoginPossibilitiesChoiceNeeded);
		aUserSessionInfoOTO.setLocale(aCurrentLocale);
		aUserSessionInfoOTO.setFormattingLocale(aCurrentFormattingLocale);
		aUserSessionInfoOTO.setUserActionPermissions(aUserActionPermissionsOTO);

		return aUserSessionInfoOTO;
	}

	/**
	 * Fills {@link BCiUserActionPermissionsOTO}
	 *
	 * @param aUserActionPermissionsOTO TO to fill
	 * @param aChangeUserLoginPossibilityPermissionLevel the permission level
	 * @param aThemeSwitchingPermissionLevel the permission level
	 * @param aViewDashboardPermissionLevel the permission level
	 * @param aViewPromoteActionListPermissionLevel the permission level
	 * @param aViewPromoteActionPlanningVersionListPermissionLevel the permission level
	 * @param aViewPromoteActionAnalysisPermissionLevel the permission level
	 * @param aViewBaselineBudgetListPermissionLevel the permission level
	 * @param aViewBudgetAnalysisListPermissionLevel the permission level
	 * @param aViewPlanningDataPermissionLevel the permission level
	 * @param aViewCarListPermissionLevel the permission level
	 * @param aViewCarModelListPermissionLevel the permission level
	 * @param aViewCarModelSetListPermissionLevel the permission level
	 * @param aViewCustomerCategoryStructureListPermissionLevel the permission level
	 * @param aViewPlanningParameterManagementPermissionLevel the permission level
	 * @param aViewTocTextBlockListPermissionLevel the permission level
	 * @param aViewQuartzJobListPermissionLevel the permission level
	 * @return Filled TO
	 */
	public BCigdUserActionPermissionsOTO fillUserActionPermissionsOTO(
			BCigdUserActionPermissionsOTO aUserActionPermissionsOTO,
			BCnPermissionLevel aChangeUserLoginPossibilityPermissionLevel,
			BCnPermissionLevel aThemeSwitchingPermissionLevel,
			BCnPermissionLevel aViewDashboardPermissionLevel,
			BCnPermissionLevel aViewPromoteActionListPermissionLevel,
			BCnPermissionLevel aViewPromoteActionPlanningVersionListPermissionLevel,
			BCnPermissionLevel aViewPromoteActionAnalysisPermissionLevel,
			BCnPermissionLevel aViewBaselineBudgetListPermissionLevel,
			BCnPermissionLevel aViewBudgetAnalysisListPermissionLevel,
			BCnPermissionLevel aViewPlanningDataPermissionLevel,
			BCnPermissionLevel aViewCarListPermissionLevel,
			BCnPermissionLevel aViewCarModelListPermissionLevel,
			BCnPermissionLevel aViewCarModelSetListPermissionLevel,
			BCnPermissionLevel aViewCustomerCategoryStructureListPermissionLevel,
			BCnPermissionLevel aViewPlanningParameterManagementPermissionLevel,
			BCnPermissionLevel aViewTocTextBlockListPermissionLevel,
			BCnPermissionLevel aViewQuartzJobListPermissionLevel) {

		aUserActionPermissionsOTO.setChangeUserLoginPossibilityPermissionLevel(aChangeUserLoginPossibilityPermissionLevel);
		aUserActionPermissionsOTO.setThemeSwitchingPermissionLevel(aThemeSwitchingPermissionLevel);
		aUserActionPermissionsOTO.setViewHomeDashboard(aViewDashboardPermissionLevel);
		aUserActionPermissionsOTO.setViewPromoteActionListPermissionLevel(aViewPromoteActionListPermissionLevel);
		aUserActionPermissionsOTO.setViewPromoteActionPlanningVersionListPermissionLevel(aViewPromoteActionPlanningVersionListPermissionLevel);
		aUserActionPermissionsOTO.setViewBaselineBudgetListPermissionLevel(aViewBaselineBudgetListPermissionLevel);
		aUserActionPermissionsOTO.setViewBudgetAnalysisListPermissionLevel(aViewBudgetAnalysisListPermissionLevel);
		aUserActionPermissionsOTO.setViewPromoteActionAnalysisAccordingToActionsPermissionLevel(aViewPromoteActionAnalysisPermissionLevel);
		aUserActionPermissionsOTO.setViewPromoteActionAnalysisAccordingToCarModelsPermissionLevel(aViewPromoteActionAnalysisPermissionLevel);
		aUserActionPermissionsOTO.setViewPromoteActionAnalysisOverallOverviewPermissionLevel(aViewPromoteActionAnalysisPermissionLevel);
		aUserActionPermissionsOTO.setViewVolumePlanningDataPermissionLevel(aViewPlanningDataPermissionLevel);
		aUserActionPermissionsOTO.setViewCarListPermissionLevel(aViewCarListPermissionLevel);
		aUserActionPermissionsOTO.setViewCarModelListPermissionLevel(aViewCarModelListPermissionLevel);
		aUserActionPermissionsOTO.setViewCarModelSetListPermissionLevel(aViewCarModelSetListPermissionLevel);
		aUserActionPermissionsOTO.setViewCustomerCategoryStructureListPermissionLevel(aViewCustomerCategoryStructureListPermissionLevel);
		aUserActionPermissionsOTO.setViewPlanningParameterManagementPermissionLevel(aViewPlanningParameterManagementPermissionLevel);
		aUserActionPermissionsOTO.setViewTocTextBlockListPermissionLevel(aViewTocTextBlockListPermissionLevel);
		aUserActionPermissionsOTO.setViewQuartzJobListPermissionLevel(aViewQuartzJobListPermissionLevel);

		return aUserActionPermissionsOTO;
	}

	/**
	 * Fills {@link BCiPortletInfoOTO}
	 *
	 * @param aPortletInfoOTO TO to fill
	 * @param aPortletType Portlet type
	 * @return Filled TO
	 */
	public BCigdPortletInfoOTO fillPortletInfoOTO(BCigdPortletInfoOTO aPortletInfoOTO, BCnPortletType aPortletType) {

		aPortletInfoOTO.setPortletType(aPortletType);

		return aPortletInfoOTO;
	}
}
