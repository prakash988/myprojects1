package com.bcpraha.prj.sdbp.pl.controller.planning.volume;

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
import com.bcpraha.prj.sdbp.bl.common.planning.volume.BCnPotentialVolumePlanningSectionType;
import com.bcpraha.prj.sdbp.bl.facade.planning.volume.BCiPotentialVolumePlanningFacade;
import com.bcpraha.prj.sdbp.bl.facade.to.customer.BCiCustomerCategorySelectableTreeItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.potential.BCcgdChangedPotentialVolumePlanningSectionITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.potential.BCcgdNewPotentialVolumePlanningSectionITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.potential.BCiChangedPotentialVolumePlanningSectionDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.potential.BCiPotentialVolumePlanCarModelItemITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.potential.BCiPotentialVolumePlanDetailOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.potential.BCiPotentialVolumePlanOverviewOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.potential.BCiPotentialVolumePlanTotalDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.potential.BCiPotentialVolumePlanValidationResultOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.potential.BCiPotentialVolumePlanningSectionDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.potential.BCiPotentialVolumePlanningSectionViewDescriptorOTO;

/**
 * <p>
 * Title: {@link BCcPotentialVolumePlanningJsonController}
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
 * @author solan
 * @date 12-Oct-21 10:27
 */
@Controller
@RequestMapping("potentialVolume")
public class BCcPotentialVolumePlanningJsonController extends BCcAbstractJsonController {

	@Autowired
	private BCiPotentialVolumePlanningFacade potentialVolumePlanningFacade;

	/**
	 * Read potential volume overview.
	 *
	 * @param aModelMap model map to fill in
	 */
	@RequestMapping(value = "/readPotentialVolumePlanOverview" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readPotentialVolumePlanOverview(ModelMap aModelMap) {
		BCiPotentialVolumePlanOverviewOTO data = potentialVolumePlanningFacade.getPotentialVolumePlanOverview();
		getJsonSerializer().fillConvertedBasicData(aModelMap, data);
	}

	/**
	 * Read potentialVolumePlan detail.
	 *
	 * @param aModelMap model map to fill in
	 * @param aPotentialVolumePlanId plan ID
	 */
	@RequestMapping(value = "/readPlanDetail" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readPlanDetail(
			ModelMap aModelMap,
			@RequestParam("potentialVolumePlanId") final BCcDataId aPotentialVolumePlanId) {
		BCiPotentialVolumePlanDetailOTO potentialVolumePlanDetailOTO = potentialVolumePlanningFacade.getPotentialVolumePlanDetail(
				aPotentialVolumePlanId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, potentialVolumePlanDetailOTO);
	}

	/**
	 * Freeze potentialVolumePlan detail.
	 *
	 * @param aModelMap model map to fill in
	 * @param aPotentialVolumePlanId plan ID
	 * @param aForceUpdate force update
	 */
	@RequestMapping(value = "/freezePotentialVolumePlan" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void freezePotentialVolumePlan(
			ModelMap aModelMap,
			@RequestParam("potentialVolumePlanId") final BCcDataId aPotentialVolumePlanId,
			@RequestParam("forceUpdate") final boolean aForceUpdate) {
		BCiPotentialVolumePlanValidationResultOTO potentialVolumePlanDetailOTO = potentialVolumePlanningFacade.freezePotentialVolumePlan(
				aPotentialVolumePlanId, aForceUpdate);
		getJsonSerializer().fillConvertedBasicData(aModelMap, potentialVolumePlanDetailOTO);
	}

	/**
	 * Publish potentialVolumePlan detail.
	 *
	 * @param aModelMap model map to fill in
	 * @param aPotentialVolumePlanId plan ID
	 * @param aForceUpdate force update
	 */
	@RequestMapping(value = "/publishPotentialVolumePlan" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void publishPotentialVolumePlan(
			ModelMap aModelMap,
			@RequestParam("potentialVolumePlanId") final BCcDataId aPotentialVolumePlanId,
			@RequestParam("forceUpdate") final boolean aForceUpdate) {
		BCiPotentialVolumePlanValidationResultOTO potentialVolumePlanDetailOTO = potentialVolumePlanningFacade.publishPotentialVolumePlan(
				aPotentialVolumePlanId, aForceUpdate);
		getJsonSerializer().fillConvertedBasicData(aModelMap, potentialVolumePlanDetailOTO);
	}

	/**
	 * Validate potentialVolumePlan detail.
	 *
	 * @param aModelMap model map to fill in
	 * @param aPotentialVolumePlanId plan ID
	 */
	@RequestMapping(value = "/validatePotentialVolumePlan" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void validatePotentialVolumePlan(
			ModelMap aModelMap,
			@RequestParam("potentialVolumePlanId") final BCcDataId aPotentialVolumePlanId) {
		BCiPotentialVolumePlanValidationResultOTO potentialVolumePlanDetailOTO = potentialVolumePlanningFacade.validatePotentialVolumePlan(
				aPotentialVolumePlanId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, potentialVolumePlanDetailOTO);
	}

	/**
	 * Export "potentialVolumePlan" report.
	 *
	 * @param aModelMap map with output data
	 * @param aPotentialVolumePlanId identifier of the statisticsData
	 */
	@RequestMapping(value = "/exportPotentialVolumePlan" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void exportPotentialVolumePlan(
			ModelMap aModelMap,
			@RequestParam("potentialVolumePlanId") BCcDataId aPotentialVolumePlanId) {

		String processId = potentialVolumePlanningFacade.getPotentialVolumePlanReportAsyncProcess(
				aPotentialVolumePlanId);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	// Total SubTab

	/**
	 * Get data for Total sub tab
	 *
	 * @param aModelMap model map to fill in
	 * @param aPotentialVolumePlanId the potential volume plan ID
	 * @param aSelectedPotentialVolumePlanningSectionIdList sections that are used for calculation
	 */
	@RequestMapping(value = "/readPlanTotalData" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readPromoteActionPlanData(
			ModelMap aModelMap,
			@RequestParam("potentialVolumePlanId") BCcDataId aPotentialVolumePlanId,
			@RequestParam("potentialVolumePlanningSectionIdList") List<BCcDataId> aSelectedPotentialVolumePlanningSectionIdList
	) {
		BCiPotentialVolumePlanTotalDataOTO data = potentialVolumePlanningFacade.getPotentialVolumePlanTotalData(
				aPotentialVolumePlanId, aSelectedPotentialVolumePlanningSectionIdList);
		getJsonSerializer().fillConvertedObject(aModelMap, data);
	}

	/**
	 * Export "potentialVolumePlan" report.
	 *
	 * @param aModelMap map with output data
	 * @param aPotentialVolumePlanId identifier of the statisticsData
	 */
	@RequestMapping(value = "/calculatePotentialVolumePlanData" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void calculatePlanData(
			ModelMap aModelMap,
			@RequestParam("potentialVolumePlanId") BCcDataId aPotentialVolumePlanId) {

		String processId = potentialVolumePlanningFacade.getCalculatePotentialVolumePlanDataAsyncProcess(aPotentialVolumePlanId);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Export "potentialVolumePlan" report.
	 *
	 * @param aModelMap map with output data
	 * @param aPotentialVolumePlanningSectionId identifier of the section
	 */
	@RequestMapping(value = "/calculatePotentialVolumePlanningSectionData" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void calculatePotentialVolumePlanningSectionData(
			ModelMap aModelMap,
			@RequestParam("potentialVolumePlanningSectionId") BCcDataId aPotentialVolumePlanningSectionId) {

		String processId = potentialVolumePlanningFacade.getCalculatePotentialVolumePlanningSectionDataAsyncProcess(
				aPotentialVolumePlanningSectionId);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	// Section SubTab

	/**
	 * Create the potential volume planning section
	 *
	 * @param aModelMap map with output data
	 * @param aSection the new section
	 */
	@RequestMapping(value = "/createSection" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void createSection(
			ModelMap aModelMap,
			@Valid BCcgdNewPotentialVolumePlanningSectionITO aSection) {

		BCiPotentialVolumePlanningSectionViewDescriptorOTO data = potentialVolumePlanningFacade.createPotentialVolumePlanningSection(aSection);
		getJsonSerializer().fillConvertedBasicData(aModelMap, data);
	}

	/**
	 * Modify the potential volume planning section
	 *
	 * @param aModelMap map with output data
	 * @param aSection the new section
	 */
	@RequestMapping(value = "/modifySection" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void modifySection(
			ModelMap aModelMap,
			@Valid BCcgdChangedPotentialVolumePlanningSectionITO aSection) {

		BCiPotentialVolumePlanningSectionViewDescriptorOTO data = potentialVolumePlanningFacade.modifyPotentialVolumePlanningSection(aSection);
		getJsonSerializer().fillConvertedBasicData(aModelMap, data);
	}

	/**
	 * Delete the potential volume planning section
	 *
	 * @param aModelMap map with output data
	 * @param aSectionId the new section id
	 * @param aChangeTimestamp change timestamp
	 */
	@RequestMapping(value = "/deleteSection" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void deleteSection(
			ModelMap aModelMap,
			@RequestParam(value = "sectionId") final BCcDataId aSectionId,
			@RequestParam(value = "changeTimestamp") final Long aChangeTimestamp) {

		potentialVolumePlanningFacade.deletePotentialVolumePlanningSection(aSectionId, aChangeTimestamp);
	}

	/**
	 * Get data for section sub tab
	 *
	 * @param aModelMap model map to fill in
	 * @param aPotentialVolumePlanningSectionId the potential volume planning section ID
	 */
	@RequestMapping(value = "/readSectionData" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readSectionData(
			ModelMap aModelMap,
			@RequestParam("potentialVolumePlanningSectionId") BCcDataId aPotentialVolumePlanningSectionId
	) {
		BCiPotentialVolumePlanningSectionDataOTO data = potentialVolumePlanningFacade.getPotentialVolumePlanningSectionData(
				aPotentialVolumePlanningSectionId);
		getJsonSerializer().fillConvertedObject(aModelMap, data);
	}

	/**
	 * Get data for new section sub tab
	 *
	 * @param aModelMap model map to fill in
	 * @param aPotentialVolumePlanId the potential volume plan ID
	 */
	@RequestMapping(value = "/readSectionDataForNew" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readSectionDataForNew(
			ModelMap aModelMap,
			@RequestParam("potentialVolumePlanId") BCcDataId aPotentialVolumePlanId
	) {
		BCiPotentialVolumePlanningSectionDataOTO data = potentialVolumePlanningFacade.getPotentialVolumePlanningSectionDataForNew(
				aPotentialVolumePlanId);
		getJsonSerializer().fillConvertedObject(aModelMap, data);
	}

	/**
	 * Get data for Total sub tab
	 *
	 * @param aModelMap model map to fill in
	 * @param aPotentialVolumePlanningSectionId the potential volume planning section id
	 * @param aPotentialVolumePlanId the potential volume plan id
	 * @param aPlanningSectionType section type
	 * @param aCarModelItemList car model list
	 */
	@RequestMapping(value = "/getChangedPotentialVolumePlanningSectionData" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void getChangedPotentialVolumePlanningSectionData(
			ModelMap aModelMap,
			@RequestParam("potentialVolumePlanId") BCcDataId aPotentialVolumePlanId,
			@RequestParam("potentialVolumePlanningSectionId") BCcDataId aPotentialVolumePlanningSectionId,
			@RequestParam("planningSectionType") BCnPotentialVolumePlanningSectionType aPlanningSectionType,
			@RequestParam("carModelItemList") List<BCiPotentialVolumePlanCarModelItemITO> aCarModelItemList
	) {
		BCiChangedPotentialVolumePlanningSectionDataOTO data = potentialVolumePlanningFacade.getChangedPotentialVolumePlanningSectionData(
				aPotentialVolumePlanningSectionId,
				aPotentialVolumePlanId,
				aPlanningSectionType,
				aCarModelItemList
		);
		getJsonSerializer().fillConvertedObject(aModelMap, data);
	}

	/**
	 * Get data for Total sub tab
	 *
	 * @param aModelMap model map to fill in
	 * @param aPotentialVolumePlanId the potential volume plan id
	 */
	@RequestMapping(value = "/getAvailableNadinActionList" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void getAvailableNadinActionList(
			ModelMap aModelMap,
			@RequestParam("potentialVolumePlanId") BCcDataId aPotentialVolumePlanId
	) {
		List<String> data = potentialVolumePlanningFacade.getAvailableNadinActionList(
				aPotentialVolumePlanId
		);
		getJsonSerializer().fillConvertedObject(aModelMap, data);
	}

	/**
	 * Get data for Total sub tab
	 *
	 * @param aModelMap model map to fill in
	 * @param aPotentialVolumePlanId the potential volume plan id
	 */
	@RequestMapping(value = "/getAvailableCustomerCategoryList" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void getAvailableCustomerCategoryList(
			ModelMap aModelMap,
			@RequestParam("potentialVolumePlanId") BCcDataId aPotentialVolumePlanId
	) {
		List<BCiCustomerCategorySelectableTreeItemOTO> data = potentialVolumePlanningFacade.getAvailableCustomerCategoryList(
				aPotentialVolumePlanId
		);
		getJsonSerializer().fillConvertedObject(aModelMap, data);
	}


	/**
	 * Get data for Available Dealer List
	 *
	 * @param aModelMap model map to fill in
	 * @param aPotentialVolumePlanId the potential volume plan id
	 */
	@RequestMapping(value = "/getAvailableDealerList" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void getAvailableDealerList(
			ModelMap aModelMap,
			@RequestParam("potentialVolumePlanId") BCcDataId aPotentialVolumePlanId
	) {
		List<BCiKeyValueOTO<BCcDataId, String>> data = potentialVolumePlanningFacade.getAvailableDealerList(
				aPotentialVolumePlanId
		);
		getJsonSerializer().fillConvertedObject(aModelMap, data);
	}
}
