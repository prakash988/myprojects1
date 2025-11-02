package com.bcpraha.prj.psafs.pl.controller.extsys;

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
import com.bcpraha.common.spring.web.controller.BCcAbstractJsonController;
import com.bcpraha.prj.psafs.bl.facade.extsys.BCiExternalSystemFacade;
import com.bcpraha.prj.psafs.bl.facade.to.extsys.BCcgdExternalSystemExportSchedulerITO;
import com.bcpraha.prj.psafs.bl.facade.to.extsys.BCiExternalSystemExportSchedulerOTO;
import com.bcpraha.prj.psafs.bl.facade.to.extsys.BCnExternalSystemExportType;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiMandantKeyValueOTO;

/**
 * <p>
 * Title: {@link BCcExternalSystemJsonController}
 * </p>
 * <p>
 * Description: TODO: Add description
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author petr.darbujan
 * @date 24.02.2021 0:14
 */
@Controller
@RequestMapping(value = "/extsys")
public class BCcExternalSystemJsonController extends BCcAbstractJsonController {

	@Autowired
	private BCiExternalSystemFacade externalSystemFacade;

	/**
	 * Gets default data for external system export scheduler
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readExternalSystemExportScheduler" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readExternalSystemExportScheduler(ModelMap aModelMap) {

		BCiExternalSystemExportSchedulerOTO data = externalSystemFacade.getExternalSystemExportScheduler();
		getJsonSerializer().fillConvertedBasicData(aModelMap, data);
	}

	/**
	 * Schedules external system export
	 *
	 * @param aModelMap map with output data
	 * @param aExternalSystemExportSchedulerITO data
	 * @param aBindingResult the binding result
	 */
	@RequestMapping(value = "/readScheduleExternalSystemDataExportAsyncProcess" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readScheduleExternalSystemDataExportAsyncProcess(
			ModelMap aModelMap,
			@Valid BCcgdExternalSystemExportSchedulerITO aExternalSystemExportSchedulerITO,
			BindingResult aBindingResult) {

		String processId = externalSystemFacade.getScheduleExternalSystemDataExportAsyncProcess(aExternalSystemExportSchedulerITO);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Schedules external system export
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readScheduleExternalFadDataExportAsyncProcess" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readScheduleExternalFadDataExportAsyncProcess(
			ModelMap aModelMap) {

		String processId = externalSystemFacade.getScheduleExternalFadInitDataExportAsyncProcess();
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Read available market list.
	 *
	 * @param aModelMap map with output data
	 * @param aExportType export type
	 */
	@RequestMapping(value = "/readAvailableMarketListForExport" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableMarketListForExport(
			ModelMap aModelMap,
			@RequestParam(value = "exportType") final BCnExternalSystemExportType aExportType) {
		List<BCiKeyValueOTO<BCcDataId, String>> list = this.externalSystemFacade.getAvailableMarketListForExport(aExportType);
		getJsonSerializer().fillConvertedList(aModelMap, list);
	}

	/**
	 * Read available mandant list.
	 *
	 * @param aModelMap map with output data
	 * @param aMarketId the market id
	 * @param aExportType export type
	 */
	@RequestMapping(value = "/readAvailableMandantListForExport" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableMarketListForExport(
			ModelMap aModelMap,
			@RequestParam(value = "marketId") final BCcDataId aMarketId,
			@RequestParam(value = "exportType") final BCnExternalSystemExportType aExportType) {
		List<BCiMandantKeyValueOTO> list = this.externalSystemFacade.getAvailableMandantListForExport(aMarketId, aExportType);
		getJsonSerializer().fillConvertedList(aModelMap, list);
	}
}
