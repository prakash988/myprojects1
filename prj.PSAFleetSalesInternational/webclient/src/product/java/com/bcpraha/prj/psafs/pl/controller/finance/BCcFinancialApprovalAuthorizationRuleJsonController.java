package com.bcpraha.prj.psafs.pl.controller.finance;

import java.util.List;

import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.ValidTO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.common.spring.web.controller.BCcAbstractJsonController;
import com.bcpraha.common.util.grid.config.BCiGridConfigurationManager;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalAuthorizationRuleType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnFinancialApprovalAuthorizationRuleGridViewType;
import com.bcpraha.prj.psafs.bl.common.util.BCsGridUtils;
import com.bcpraha.prj.psafs.bl.facade.finance.BCiFinancialApprovalAuthorizationRuleFacade;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule.BCcgdChangedFinancialApprovalAuthorizationRuleITO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule.BCcgdNewFinancialApprovalAuthorizationRuleITO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule.BCiFinancialApprovalAuthorizationRuleBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule.BCiFinancialApprovalAuthorizationRuleBuybackRestrictionsITO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule.BCiFinancialApprovalAuthorizationRuleDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule.BCiFinancialApprovalAuthorizationRuleGcrvRestrictionsITO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule.BCiFinancialApprovalAuthorizationRuleGridConfigurationOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule.BCiFinancialApprovalAuthorizationRuleModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule.BCiFinancialApprovalAuthorizationRuleValidationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule.BCiFinancialApprovalAuthorizationRuleVolumeRestrictionsITO;
import com.bcpraha.prj.psafs.pl.to.grid.BCcgdPsafsDataFilterITO;
import com.bcpraha.prj.psafs.pl.to.grid.BCcgdPsafsExportDataFilterITO;

/**
 * <p>
 * Title: {@link BCcFinancialApprovalAuthorizationRuleJsonController}
 * </p>
 * <p>
 * Description: TODO: Add description
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author petr.darbujan
 * @date 07.07.2022 11:14
 */
@Controller
@RequestMapping(value = "/financialApproval")
public class BCcFinancialApprovalAuthorizationRuleJsonController extends BCcAbstractJsonController {

	@Autowired
	private BCiFinancialApprovalAuthorizationRuleFacade authorizationRuleFacade;

	@Autowired
	private BCiGridConfigurationManager configurationManager;


	/* BROWSE ==================================================================================*/

	/**
	 * Get list of currently filtered financial approval types and total count of available financial approval authorization rules.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/authorizationRuleBrowseView" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAuthorizationRuleBrowseView(
			ModelMap aModelMap,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCiFinancialApprovalAuthorizationRuleBrowseViewOTO browseView = authorizationRuleFacade.getFinancialApprovalAuthorizationRuleBrowseView(
				aDataFilter);

		getJsonSerializer().fillConvertedBasicData(aModelMap, browseView);
	}

	/**
	 * Information for setting browse grid.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/authorizationRuleBrowseViewDefaultGridConfiguration" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readAuthorizationRuleBrowseViewDefaultGridConfiguration(
			ModelMap aModelMap,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCnFinancialApprovalAuthorizationRuleGridViewType viewType = BCnFinancialApprovalAuthorizationRuleGridViewType.valueOf(aDataFilter.getGridConfigCode());
		BCiGridConfigurationOTO configuration = this.configurationManager.loadSimpleConfiguration(viewType);

		// the order is important: first call "merge" then "modify" otherwise the "merge" filters out properties added by the "modify" method
		BCiGridConfigurationOTO mergedConfiguration = BCsGridUtils.mergeAndConvert2ConfigurationOTO(aDataFilter, configuration);
		BCiFinancialApprovalAuthorizationRuleGridConfigurationOTO modifiedConfiguration = authorizationRuleFacade.modifyFinancialApprovalAuthorizationRuleGridConfiguration(
				viewType,
				mergedConfiguration);
		getJsonSerializer().fillConvertedBasicData(aModelMap, modifiedConfiguration);
	}

	/**
	 * Read data export.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/authorizationRuleBrowseViewExport" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAthorizationRuleBrowseViewExport(
			ModelMap aModelMap,
			@Valid BCcgdPsafsExportDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		String processId = authorizationRuleFacade.getFinancialApprovalAuthorizationRuleBrowseExportAsyncProcess(aDataFilter);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Gets available filter list
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readAvailableFilterFinancialApprovalCustomerCategoryNameList" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readAvailableFilterFinancialApprovalCustomerCategoryNameList(
			ModelMap aModelMap) {

		List<BCiKeyValueOTO<String, String>> list = authorizationRuleFacade.getAvailableFilterFinancialApprovalCustomerCategoryNameList();
		getJsonSerializer().fillConvertedList(aModelMap, list);
	}

	/* DETAIL ==================================================================================*/

	/**
	 * Gets financial approval authorization rule detail
	 *
	 * @param aModelMap map with output data
	 * @param aFinancialApprovalAuthorizationRuleId the identifier of the financial approval type
	 */
	@RequestMapping(value = "/readAuthorizationRuleDetail" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readCustomerForNewBonus(
			ModelMap aModelMap,
			@RequestParam(value = "authorizationRuleId", required = true) BCcDataId aFinancialApprovalAuthorizationRuleId) {

		BCiFinancialApprovalAuthorizationRuleDetailOTO detail = authorizationRuleFacade.getFinancialApprovalAuthorizationRuleDetail(
				aFinancialApprovalAuthorizationRuleId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, detail);
	}

	/**
	 * Gets financial approval authorization rule detail
	 *
	 * @param aModelMap map with output data
	 * @param aAuthorizationRuleType the authorization rule type
	 */
	@RequestMapping(value = "/readAuthorizationRuleDetailForNew" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readCustomerForNewBonus(
			ModelMap aModelMap,
			@RequestParam(value = "authorizationRuleType", required = true) BCnFinancialApprovalAuthorizationRuleType aAuthorizationRuleType) {

		BCiFinancialApprovalAuthorizationRuleDetailOTO detail = authorizationRuleFacade.getFinancialApprovalAuthorizationRuleDetailForNew(
				aAuthorizationRuleType);
		getJsonSerializer().fillConvertedBasicData(aModelMap, detail);
	}

	/**
	 * Creates financial approval authorization rule
	 *
	 * @param aModelMap map with output data
	 * @param aForceUpdate force update
	 * @param aNewFinancialApprovalTypeAuthorizationITO data
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/createAuthorizationRule" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void createAuthorizationRule(
			ModelMap aModelMap,
			@RequestParam(value = "forceUpdate", required = false) boolean aForceUpdate,
			@Valid @ValidTO BCcgdNewFinancialApprovalAuthorizationRuleITO aNewFinancialApprovalTypeAuthorizationITO,
			BindingResult aBindingResult) {

		BCiFinancialApprovalAuthorizationRuleModificationResultOTO result = authorizationRuleFacade.createFinancialApprovalAuthorizationRule(
				aNewFinancialApprovalTypeAuthorizationITO,
				aForceUpdate);
		getJsonSerializer().fillConvertedBasicData(aModelMap, result);
	}

	/**
	 * Modifies financial approval authorization rule
	 *
	 * @param aModelMap map with output data
	 * @param aForceUpdate force update
	 * @param aChangedFinancialApprovalAuthorizationRuleITO data
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/modifyAuthorizationRule" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void modifyAuthorizationRule(
			ModelMap aModelMap,
			@RequestParam(value = "forceUpdate", required = false) boolean aForceUpdate,
			@Valid @ValidTO BCcgdChangedFinancialApprovalAuthorizationRuleITO aChangedFinancialApprovalAuthorizationRuleITO,
			BindingResult aBindingResult) {

		BCiFinancialApprovalAuthorizationRuleModificationResultOTO result = authorizationRuleFacade.modifyFinancialApprovalAuthorizationRule(
				aChangedFinancialApprovalAuthorizationRuleITO,
				aForceUpdate);
		getJsonSerializer().fillConvertedBasicData(aModelMap, result);
	}

	/**
	 * Modifies financial approval authorization ruleValidates attributes
	 *
	 * @param aModelMap map with output data
	 * @param aFinancialApprovalAuthorizationRuleId the identifier of the financial approval authorization rule
	 * @param aAuthorizationRuleType rule type
	 * @param aMarketIdList market id list
	 * @param aBuybackRestrictionsITO buyback restrictions
	 * @param aGcrvRestrictionsITO gcrv restrictions
	 * @param aVolumeRestrictionsITO volume restrictions
	 */
	@RequestMapping(value = "/validateAuthorizationRuleAttributes" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void validateAuthorizationRuleAttributes(
			ModelMap aModelMap,
			@RequestParam(value = "authorizationRuleId", required = false) BCcDataId aFinancialApprovalAuthorizationRuleId,
			@RequestParam(value = "authorizationRuleType", required = true) BCnFinancialApprovalAuthorizationRuleType aAuthorizationRuleType,
			@RequestParam(value = "marketIds", required = true) List<BCcDataId> aMarketIdList,
			@RequestParam(value = "buybackRestrictions", required = false) BCiFinancialApprovalAuthorizationRuleBuybackRestrictionsITO aBuybackRestrictionsITO,
			@RequestParam(value = "gcrvRestrictions", required = false) BCiFinancialApprovalAuthorizationRuleGcrvRestrictionsITO aGcrvRestrictionsITO,
			@RequestParam(value = "volumeRestrictions", required = false) BCiFinancialApprovalAuthorizationRuleVolumeRestrictionsITO aVolumeRestrictionsITO) {

		BCiFinancialApprovalAuthorizationRuleValidationResultOTO result = authorizationRuleFacade.validateFinancialApprovalAuthorizationRuleAttributes(
				aFinancialApprovalAuthorizationRuleId,
				aAuthorizationRuleType,
				aMarketIdList,
				aVolumeRestrictionsITO,
				aGcrvRestrictionsITO,
				aBuybackRestrictionsITO);
		getJsonSerializer().fillConvertedBasicData(aModelMap, result);
	}

	/**
	 * Deletes financial approval authorization rule
	 *
	 * @param aModelMap map with output data
	 * @param aFinancialApprovalAuthorizationRuleId the identifier of the financial approval authorization rule
	 * @param aChangeTimestamp change time stamp
	 */
	@RequestMapping(value = "/deleteAuthorizationRule" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void deleteAuthorizationRule(
			ModelMap aModelMap,
			@RequestParam(value = "authorizationRuleId", required = true) BCcDataId aFinancialApprovalAuthorizationRuleId,
			@RequestParam(value = "changeTimestamp", required = true) Long aChangeTimestamp) {
		{

			authorizationRuleFacade.deleteFinancialApprovalAuthorizationRule(
					aFinancialApprovalAuthorizationRuleId, aChangeTimestamp);
		}
	}

	/**
	 * Returns available deal type list.
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readAvailableFinancialApprovalCustomerCategoryList" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readAvailableFinancialApprovalCustomerCategoryList(ModelMap aModelMap) {

		List<BCiKeyValueOTO<BCcDataId, String>> list = authorizationRuleFacade.getAvailableFinancialApprovalCustomerCategoryList();
		getJsonSerializer().fillConvertedList(aModelMap, list);
	}

	/**
	 * Returns available market list.
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readAvailableMarketList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableMarketList(ModelMap aModelMap) {

		List<BCiKeyValueOTO<BCcDataId, String>> list = authorizationRuleFacade.getAvailableMarketList();
		getJsonSerializer().fillConvertedList(aModelMap, list);
	}
}
