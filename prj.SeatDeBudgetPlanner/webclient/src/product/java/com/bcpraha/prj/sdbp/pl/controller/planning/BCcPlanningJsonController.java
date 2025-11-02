package com.bcpraha.prj.sdbp.pl.controller.planning;

import java.util.List;

import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.spring.web.controller.BCcAbstractJsonController;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnDataSourceType;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnPlanningItemType;
import com.bcpraha.prj.sdbp.bl.common.planning.parameter.BCnPlanningParameterDefinitionType;
import com.bcpraha.prj.sdbp.bl.facade.planning.BCiPlanningFacade;
import com.bcpraha.prj.sdbp.bl.facade.planning.volume.BCiPotentialVolumePlanningFacade;
import com.bcpraha.prj.sdbp.bl.facade.planning.volume.BCiVolumeForecastPlanningFacade;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.common.BCcgdChangedForecastPlanningInstrumentInputITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.common.BCcgdChangedMonthlyPlanningInstrumentInputITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.common.BCcgdNewForecastPlanningInstrumentInputITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.common.BCcgdNewMonthlyPlanningInstrumentInputITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.common.BCiChangedForecastPlanningInstrumentInputITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.common.BCiForecastPlanningInstrumentInputItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.common.BCiMonthlyPlanningInstrumentInputItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.common.BCiNewForecastPlanningInstrumentInputITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.common.BCiPlanningDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.common.BCiPlanningSheetVisitHistoryItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.common.BCiPlanningTreeItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.common.BCiPlanningYearItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.common.BCiPublishedPlanningSheetItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.forecast.BCcgdNewVolumeForecastPlanITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.forecast.BCiNewVolumeForecastPlanOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.forecast.BCiVolumeForecastPlanDetailOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.potential.BCcgdNewPotentialVolumePlanITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.potential.BCiNewPotentialVolumePlanOTO;

/**
 * <p>
 * Title: {@link BCcPlanningJsonController}
 * </p>
 * <p>
 * Description: Planning Potenzialbasierte
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marek.svoboda
 * @date 13.09.2021 13:38
 */
@Controller
@RequestMapping("planning")
public class BCcPlanningJsonController extends BCcAbstractJsonController {

	@Autowired
	private BCiPlanningFacade planningFacade;

	@Autowired
	private BCiPotentialVolumePlanningFacade potentialVolumePlanningFacade;

	@Autowired
	private BCiVolumeForecastPlanningFacade volumeForecastPlanningFacade;

	/**
	 * @param aModelMap model map to fill in
	 */
	@RequestMapping(value = "/readPlanningDataOTO" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readPlanningDataOTO(
			ModelMap aModelMap,
			@RequestParam(value = "planningTreeConfigurationId", required = true) final BCcDataId aPlanningTreeConfigurationId) {
		BCiPlanningDataOTO data = planningFacade.getPlanningData(aPlanningTreeConfigurationId);
		getJsonSerializer().fillConvertedObject(aModelMap, data);
	}

	/**
	 * @param aModelMap model map to fill in
	 */
	@RequestMapping(value = "/readPlanningItems" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readPlanningItems(
			ModelMap aModelMap,
			@RequestParam(value = "planningTreeConfigurationId", required = true) final BCcDataId aPlanningTreeConfigurationId,
			@RequestParam(value = "parentItemType", required = true) final BCnPlanningItemType aParentItemType,
			@RequestParam(value = "parentItemId", required = true) final BCcDataId aParentItemId) {
		List<? extends BCiPlanningTreeItemOTO> data = planningFacade.getPlanningItems(
				aPlanningTreeConfigurationId,
				aParentItemType,
				aParentItemId);
		getJsonSerializer().fillConvertedList(aModelMap, data);
	}

	/**
	 * @param aModelMap model map to fill in
	 */
	@RequestMapping(value = "/collapsePlanningItem" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void collapsePlanningItem(
			ModelMap aModelMap,
			@RequestParam(value = "planningTreeConfigurationId", required = true) final BCcDataId aPlanningTreeConfigurationId,
			@RequestParam(value = "parentItemType", required = true) final BCnPlanningItemType aParentItemType,
			@RequestParam(value = "parentItemId", required = true) final BCcDataId aParentItemId) {
		planningFacade.collapsePlanningItem(aPlanningTreeConfigurationId, aParentItemType, aParentItemId);
	}

	/**
	 * @param aModelMap model map to fill in
	 */
	@RequestMapping(value = "/createNextPlanningYear" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void createNextPlanningYear(
			ModelMap aModelMap,
			@RequestParam(value = "planningTreeConfigurationId", required = true) final BCcDataId aPlanningTreeConfigurationId) {
		BCiPlanningYearItemOTO result = planningFacade.createNextPlanningYear(aPlanningTreeConfigurationId);
		getJsonSerializer().fillConvertedObject(aModelMap, result);
	}

	/**
	 * @param aModelMap model map to fill in
	 */
	@RequestMapping(value = "/createMonthlyPlanningInstrumentInput" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void createMonthlyPlanningInstrumentInput(
			ModelMap aModelMap,
			@RequestParam(value = "planningTreeConfigurationId", required = true) final BCcDataId aPlanningTreeConfigurationId,
			@Valid BCcgdNewMonthlyPlanningInstrumentInputITO aNewMonthlyPlanningInstrumentInputITO) {
		BCiMonthlyPlanningInstrumentInputItemOTO result = planningFacade.createMonthlyPlanningInstrumentInput(
				aNewMonthlyPlanningInstrumentInputITO, aPlanningTreeConfigurationId);
		getJsonSerializer().fillConvertedObject(aModelMap, result);
	}

	/**
	 * @param aModelMap model map to fill in
	 */
	@RequestMapping(value = "/createForecastPlanningInstrumentInput" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void createForecastPlanningInstrumentInput(
			ModelMap aModelMap,
			@RequestParam(value = "planningTreeConfigurationId", required = true) final BCcDataId aPlanningTreeConfigurationId,
			@Valid BCcgdNewForecastPlanningInstrumentInputITO aNewForecastPlanningInstrumentInputITO) {
		BCiForecastPlanningInstrumentInputItemOTO result = planningFacade.createForecastPlanningInstrumentInput(
				aNewForecastPlanningInstrumentInputITO, aPlanningTreeConfigurationId);
		getJsonSerializer().fillConvertedObject(aModelMap, result);
	}

	/**
	 * @param aModelMap model map to fill in
	 */
	@RequestMapping(value = "/modifyMonthlyPlanningInstrumentInput" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void modifyMonthlyPlanningInstrumentInput(
			ModelMap aModelMap,
			@RequestParam(value = "planningTreeConfigurationId", required = true) final BCcDataId aPlanningTreeConfigurationId,
			@Valid BCcgdChangedMonthlyPlanningInstrumentInputITO aChangedMonthlyPlanningInstrumentInputITO) {
		BCiMonthlyPlanningInstrumentInputItemOTO result = planningFacade.modifyMonthlyPlanningInstrumentInput(
				aChangedMonthlyPlanningInstrumentInputITO, aPlanningTreeConfigurationId);
		getJsonSerializer().fillConvertedObject(aModelMap, result);
	}

	/**
	 * @param aModelMap model map to fill in
	 */
	@RequestMapping(value = "/modifyForecastPlanningInstrumentInput" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void modifyForecastPlanningInstrumentInput(
			ModelMap aModelMap,
			@RequestParam(value = "planningTreeConfigurationId", required = true) final BCcDataId aPlanningTreeConfigurationId,
			@Valid BCcgdChangedForecastPlanningInstrumentInputITO aChangedForecastPlanningInstrumentInputITO) {
		BCiForecastPlanningInstrumentInputItemOTO result = planningFacade.modifyForecastPlanningInstrumentInput(
				aChangedForecastPlanningInstrumentInputITO, aPlanningTreeConfigurationId);
		getJsonSerializer().fillConvertedObject(aModelMap, result);
	}

	/**
	 * @param aModelMap model map to fill in
	 */
	@RequestMapping(value = "/createPotentialVolumePlan" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void createPotentialVolumePlan(
			ModelMap aModelMap,
			@Valid BCcgdNewPotentialVolumePlanITO aNewPotentialBasedVolumePlanITO) {
		BCcDataId result = potentialVolumePlanningFacade.createPotentialVolumePlan(aNewPotentialBasedVolumePlanITO);
		getJsonSerializer().fillConvertedObject(aModelMap, result);
	}

	/**
	 * @param aModelMap model map to fill in
	 */
	@RequestMapping(value = "/getNewPotentialVolumePlan" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void getNewPotentialVolumePlan(
			ModelMap aModelMap,
			@Valid BCcDataId aPlanningInstrumentInputId) {
		BCiNewPotentialVolumePlanOTO result = potentialVolumePlanningFacade.getNewPotentialVolumePlan(aPlanningInstrumentInputId);
		getJsonSerializer().fillConvertedObject(aModelMap, result);
	}

	/**
	 * @param aModelMap model map to fill in
	 */
	@RequestMapping(value = "/createVolumeForecastPlan" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void createVolumeForecastPlan(
			ModelMap aModelMap,
			@Valid BCcgdNewVolumeForecastPlanITO aNewVolumeForecastPlanITO) {
		BCcDataId result = volumeForecastPlanningFacade.createVolumeForecastPlan(aNewVolumeForecastPlanITO);
		getJsonSerializer().fillConvertedObject(aModelMap, result);
	}

	/**
	 * @param aModelMap model map to fill in
	 */
	@RequestMapping(value = "/getNewVolumeForecastPlan" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void getNewVolumeForecastPlan(
			ModelMap aModelMap,
			@Valid BCcDataId aPlanningInstrumentInputId) {
		BCiNewVolumeForecastPlanOTO result = volumeForecastPlanningFacade.getNewVolumeForecastPlan(aPlanningInstrumentInputId);
		getJsonSerializer().fillConvertedObject(aModelMap, result);
	}

	/**
	 * @param aModelMap model map to fill in
	 */
	@RequestMapping(value = "/getVolumeForecastPlanDetail" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void getVolumeForecastPlanDetail(
			ModelMap aModelMap,
			@Valid BCcDataId aPlanningInstrumentInputId) {
		BCiVolumeForecastPlanDetailOTO result = volumeForecastPlanningFacade.getVolumeForecastPlanDetail(aPlanningInstrumentInputId);
		getJsonSerializer().fillConvertedObject(aModelMap, result);
	}

	/**
	 * @param aModelMap model map to fill in
	 */
	@RequestMapping(value = "/getAvailablePotentialVolumePlanningList" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void getAvailablePotentialVolumePlanningList(
			ModelMap aModelMap,
			@RequestParam(value = "dataSourceType", required = true) final BCnDataSourceType aDataSourceType) {
		List<BCiKeyValueOTO<BCcDataId, String>> result = potentialVolumePlanningFacade.getAvailablePotentialVolumePlanList(aDataSourceType);
		getJsonSerializer().fillConvertedList(aModelMap, result);
	}

	/**
	 * @param aPlanningSheetId planning sheet id
	 * @param aFavourite favourite
	 */
	@RequestMapping(value = "/setPlanningSheetFavouriteFlag" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void setPlanningSheetFavouriteFlag(
			ModelMap aModelMap,
			@RequestParam(value = "planningSheetId", required = true) final BCcDataId aPlanningSheetId,
			@RequestParam(value = "favourite") boolean aFavourite) {
		planningFacade.setPlanningSheetFavouriteFlag(aPlanningSheetId, aFavourite);
	}

	/**
	 * @param aPlanningSheetId planning sheet id
	 * @return planning sheet visit history item list
	 */
	@RequestMapping(value = "/visitPlanningSheet" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void visitPlanningSheet(
			ModelMap aModelMap,
			@RequestParam(value = "planningSheetId", required = true) final BCcDataId aPlanningSheetId) {
		List<BCiPlanningSheetVisitHistoryItemOTO> result =  planningFacade.visitPlanningSheet(aPlanningSheetId);
		getJsonSerializer().fillConvertedList(aModelMap, result);
	}

	/**
	 * @param aModelMap map with output data
	 * @param aPlanningInstrumentInputId parameter id
	 * @param aDataSourceType Data Source Type
	 * @return the asynchronous process ID
	 */
	@RequestMapping(value = "/readVolumeForecastPlanTemplateAsyncProcess" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readVolumeForecastPlanTemplateAsyncProcess(
			ModelMap aModelMap,
			@RequestParam(value = "planningInstrumentInputId") final BCcDataId aPlanningInstrumentInputId,
			@RequestParam(value = "dataSourceType") final BCnDataSourceType aDataSourceType) {

		String processId = volumeForecastPlanningFacade.getVolumeForecastPlanTemplateAsyncProcess(aPlanningInstrumentInputId, aDataSourceType);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * @param aModelMap map with output data
	 * @param aVolumeForecastPlanId parameter id
	 * @return the asynchronous process ID
	 */
	@RequestMapping(value = "/readVolumeForecastPlanDataExportAsyncProcess" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readVolumeForecastPlanDataExportAsyncProcess(
			ModelMap aModelMap,
			@RequestParam(value = "volumeForecastPlanId") final BCcDataId aVolumeForecastPlanId) {

		String processId = volumeForecastPlanningFacade.getVolumeForecastPlanDataExportAsyncProcess(aVolumeForecastPlanId);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * @param aModelMap map with output data
	 * @param aVolumeForecastPlanId parameter id
	 * @param aChangeTimestamp ChangeTimestamp
	 */
	@RequestMapping(value = "/publishVolumeForecastPlan" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void publishVolumeForecastPlan(
			ModelMap aModelMap,
			@RequestParam(value = "volumeForecastPlanId") final BCcDataId aVolumeForecastPlanId,
			@RequestParam(value = "changeTimestamp") final Long aChangeTimestamp) {
		volumeForecastPlanningFacade.publishVolumeForecastPlan(aVolumeForecastPlanId, aChangeTimestamp);
		List<BCiPublishedPlanningSheetItemOTO> list = planningFacade.getPublishedPlanningSheetItemList();
		getJsonSerializer().fillConvertedList(aModelMap, list);
	}
}
