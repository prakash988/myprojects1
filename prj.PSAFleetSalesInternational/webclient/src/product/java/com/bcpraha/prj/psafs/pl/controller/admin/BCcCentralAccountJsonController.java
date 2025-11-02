package com.bcpraha.prj.psafs.pl.controller.admin;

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
import com.bcpraha.prj.psafs.bl.common.grid.BCnCentralAccountGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnCustomerBranchGridViewType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolSalesType;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.util.BCsGridUtils;
import com.bcpraha.prj.psafs.bl.facade.admin.BCiCentralAccountFacade;
import com.bcpraha.prj.psafs.bl.facade.admin.BCiSystemConfigurationFacade;
import com.bcpraha.prj.psafs.bl.facade.to.admin.centralaccount.BCcgdChangedCentralAccountITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.centralaccount.BCcgdNewCentralAccountITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.centralaccount.BCiCentralAccountBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.centralaccount.BCiCentralAccountDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.centralaccount.BCiCentralAccountRrdiNumberKeyValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiMandantKeyValueOTO;
import com.bcpraha.prj.psafs.pl.to.grid.BCcgdPsafsDataFilterITO;
import com.bcpraha.prj.psafs.pl.to.grid.BCcgdPsafsExportDataFilterITO;

/**
 * <p>
 * Title: {@link BCcCentralAccountJsonController}
 * </p>
 * <p>
 * Description: Json controller for Central Account
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author ilja.meleskevic
 * @date 10/07/2024 16:20
 */

@Controller
@RequestMapping(value = "/centralAccount")
public class BCcCentralAccountJsonController extends BCcAbstractJsonController {

	@Autowired
	private BCiCentralAccountFacade centralAccountFacade;

	@Autowired
	private BCiGridConfigurationManager configurationManager;

	//filter methods

	/**
	 * Read available Filter Market Name List.
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readAvailableFilterMarketNameList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableFilterMarketNameList(ModelMap aModelMap) {
		List<BCiKeyValueOTO<String, String>> availableFilterMarketNameList = this.centralAccountFacade.getAvailableFilterMarketNameList();
		getJsonSerializer().fillConvertedList(aModelMap, availableFilterMarketNameList);
	}

	/**
	 * Read Available Filter Mandant List.
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readAvailableFilterMandantList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableFilterMandantList(ModelMap aModelMap) {
		List<BCnMandant> availableFilterMarketNameList = this.centralAccountFacade.getAvailableFilterMandantList();
		getJsonSerializer().fillConvertedList(aModelMap, availableFilterMarketNameList);
	}

	/**
		 * Read Available Filter Protocol Sales Types List
		 *
		 * @param aModelMap map with output data
		 */
		@RequestMapping(value = "/readAvailableFilterProtocolSaleTypeList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
		public void readAvailableFilterProtocolSaleTypeList(ModelMap aModelMap) {
			List<BCnProtocolSalesType> availableFilterProtocolSalesTypeList = this.centralAccountFacade.getAvailableFilterProtocolSaleTypeList();
			getJsonSerializer().fillConvertedList(aModelMap, availableFilterProtocolSalesTypeList);
		}

	//browse grid methods

	/**
	 * Read CentralAccountBrowseView
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter data filter
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readCentralAccountBrowseView" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readCentralAccountBrowseView(
			ModelMap aModelMap,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCiCentralAccountBrowseViewOTO systemConfigurationBrowseViewOTO = this.centralAccountFacade.getCentralAccountBrowseView(
				aDataFilter);
		getJsonSerializer().fillConvertedBasicData(aModelMap, systemConfigurationBrowseViewOTO);
	}

	/**
	 * CentralAccountBrowseView grid config
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter data filter
	 * @param aBindingResult result of the validation process
	 */

	@RequestMapping(value = "/readCentralAccountBrowseViewDefaultGridConfiguration" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readCentralAccountBrowseViewDefaultGridConfiguration(
			ModelMap aModelMap,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCnCentralAccountGridViewType viewType = BCnCentralAccountGridViewType.valueOf(aDataFilter.getGridConfigCode());
		BCiGridConfigurationOTO configuration = this.configurationManager.loadSimpleConfiguration(viewType);
		BCiGridConfigurationOTO mergedConfiguration = BCsGridUtils.mergeAndConvert2ConfigurationOTO(aDataFilter, configuration);
		BCiGridConfigurationOTO modifiedConfiguration = centralAccountFacade.modifyCentralAccountGridConfiguration(
				viewType,
				mergedConfiguration
		);
		getJsonSerializer().fillConvertedBasicData(aModelMap, modifiedConfiguration);
	}

	/**
	 * Read CentralAccountBrowseView data export.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter data filter
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readMCentralAccountBrowseExport" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readMCentralAccountBrowseExport(
			ModelMap aModelMap,
			@Valid BCcgdPsafsExportDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		String processId = centralAccountFacade.getCentralAccountExportAsyncProcess(aDataFilter);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	//-- Detail --//

	/**
	 * @param aModelMap map with output data
	 * @param aCentralAccountId central account detail
	 */
	@RequestMapping(value = "/readCentralAccountDetail" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readCentralAccountDetail(
			ModelMap aModelMap,
			@RequestParam(value = "centralAccountId") BCcDataId aCentralAccountId) {

		BCiCentralAccountDetailOTO detail = centralAccountFacade.getCentralAccountDetail(
				aCentralAccountId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, detail);
	}

	/**
	 * Gets detail for new
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readCentralAccountDetailForNew" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readCentralAccountDetailForNew(ModelMap aModelMap) {

		BCiCentralAccountDetailOTO detail = centralAccountFacade.getCentralAccountDetailForNew();
		getJsonSerializer().fillConvertedBasicData(aModelMap, detail);
	}

	/**
	 * Creates central account
	 *
	 * @param aModelMap map with output data
	 * @param aNewCentralAccountITO new central account ito
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/createCentralAccount" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void createCentralAccount(
			ModelMap aModelMap,
			@Valid @ValidTO BCcgdNewCentralAccountITO aNewCentralAccountITO,
			BindingResult aBindingResult) {

		BCcDataId dataId = centralAccountFacade.createCentralAccount(
				aNewCentralAccountITO);
		getJsonSerializer().fillConvertedIdentifier(aModelMap, dataId);
	}

	/**
	 * Modifies central account
	 *
	 * @param aModelMap map with output data
	 * @param aChangedCentralAccountITO data changed central account ITO
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/modifyCentralAccount" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void modifyCentralAccount(
			ModelMap aModelMap,
			@Valid @ValidTO BCcgdChangedCentralAccountITO aChangedCentralAccountITO,
			BindingResult aBindingResult) {

		centralAccountFacade.modifyCentralAccount(aChangedCentralAccountITO);
	}

	/**
	 * Deletes central account
	 *
	 * @param aModelMap map with output data
	 * @param aCentralAccountId the identifier
	 * @param aChangeTimestamp change time stamp
	 */
	@RequestMapping(value = "/deleteCentralAccount" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void deleteCentralAccount(
			ModelMap aModelMap,
			@RequestParam(value = "centralAccountId") BCcDataId aCentralAccountId,
			@RequestParam(value = "changeTimestamp") Long aChangeTimestamp) {
		{
			centralAccountFacade.deleteCentralAccount(
					aCentralAccountId, aChangeTimestamp);
		}
	}


		/**
		 * Read available Market Name List.
		 *
		 * @param aModelMap map with output data
		 */
		@RequestMapping(value = "/readAvailableMarketList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
		public void readAvailableMarketList(ModelMap aModelMap) {
			List<BCiKeyValueOTO<BCcDataId, String>> list = this.centralAccountFacade.getAvailableMarketList();
			getJsonSerializer().fillConvertedList(aModelMap, list);
		}

	/**
	 * Read available Market Name List.
	 *
	 * @param aModelMap map with output data
	 * @param aMarketId market id
	 */
	@RequestMapping(value = "/readAvailableMandantList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableMandantList(ModelMap aModelMap,
			@RequestParam(value = "marketId") BCcDataId aMarketId) {
		List<BCiMandantKeyValueOTO> list = this.centralAccountFacade.getAvailableMandantList(aMarketId);
		getJsonSerializer().fillConvertedList(aModelMap, list);
	}

	/**
	 *
	 * @param aModelMap map with output data
	 * @param aMarketId market id
	 * @param aMandantId  mandant id
	 * @param aSearchPattern search pattern
	 */
	@RequestMapping(value = "/findRrdiNumbers" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void findRrdiNumbers(ModelMap aModelMap,
			@RequestParam(value = "marketId") BCcDataId aMarketId,
			@RequestParam(value = "mandantId") BCcDataId aMandantId,
			@RequestParam(value = "searchPattern", required = false) String aSearchPattern) {
		List<BCiCentralAccountRrdiNumberKeyValueOTO> list = this.centralAccountFacade.findRrdiNumbers(aMarketId,aMandantId, aSearchPattern );
		getJsonSerializer().fillConvertedList(aModelMap, list);
	}

}
