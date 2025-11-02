package com.bcpraha.prj.sdsc.pl.controller.competition;

import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.spring.web.controller.BCcAbstractJsonController;
import com.bcpraha.prj.sdsc.bl.common.view.BCnViewType;
import com.bcpraha.prj.sdsc.bl.facade.competition.BCiTrophyFacade;
import com.bcpraha.prj.sdsc.bl.facade.to.common.view.BCiViewConfigurationOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.competition.trophy.BCiTrophyBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.competition.trophy.BCiTrophyOverviewOTO;
import com.bcpraha.prj.sdsc.pl.to.grid.BCcgdSeatdescDataFilterITO;
import com.bcpraha.prj.sdsc.pl.view.BCiViewConfigurationManager;

/**
 * <p>
 * Title: {@link BCcTrophiesJsonController}
 * </p>
 * <p>
 * Description: Trophies Json Controller
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author adam.dressler
 * @date 13.06.2019 7:42
 */

@Controller
@RequestMapping(value = "/trophies")
public class BCcTrophiesJsonController extends BCcAbstractJsonController {
	@Autowired
	private BCiTrophyFacade trophyFacade;

	@Autowired
	private BCiViewConfigurationManager viewConfigurationManager;

	/**
	 * Reads the the view configuration for the forum list view
	 *
	 * @param aModelMap model map
	 * @param aTrophyStepId aTrophyStepId
	 */
	@RequestMapping(value = "/readTrophiesView" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readCompetitionRankingListView(
			ModelMap aModelMap,
			@RequestParam(value = "trophyStepId", required = false) BCcDataId aTrophyStepId) {

		BCiViewConfigurationOTO viewConfiguration = viewConfigurationManager.loadViewConfiguration(BCnViewType.TROPHIES);

		trophyFacade.modifyTrophiesViewConfiguration(aTrophyStepId, viewConfiguration);

		getJsonSerializer().fillConvertedBasicData(aModelMap, viewConfiguration);
	}

	/**
	 * Reads the trophy browse list view
	 *
	 * @param aModelMap model map
	 * @param aTrophyStepId aTrophyStepId
	 * @param aActive active/inactive
	 * @param aStartIndex start index
	 * @param aRecordCount aRecordCount
	 * @param aDataFilter the data filter
	 * @param aBindingResult the binding result
	 */
	@RequestMapping(value = "/readTrophyBrowseView" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readTrophyBrowseView(
			ModelMap aModelMap,
			@RequestParam(value = "trophyStepId", required = false) BCcDataId aTrophyStepId,
			@RequestParam(value = "active", required = false) boolean aActive,
			@RequestParam(value = "startIndex", required = false) Integer aStartIndex,
			@RequestParam(value = "recordCount", required = false) Integer aRecordCount,
			@Valid BCcgdSeatdescDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCiTrophyBrowseViewOTO trophyBrowseViewOTO = trophyFacade.getTrophyBrowseView(aTrophyStepId, aActive, aStartIndex, aRecordCount);

		getJsonSerializer().fillConvertedObject(aModelMap, trophyBrowseViewOTO);
	}

	/**
	 * Reads the trophy browse list view
	 *
	 * @param aModelMap model map
	 * @param aTrophyShelfSize aTrophyShelfSize
	 */
	@RequestMapping(value = "/readTrophyOverview" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readTrophyOverview(
			ModelMap aModelMap,
			@RequestParam(value = "trophyShelfSize", required = false) Integer aTrophyShelfSize) {

		BCiTrophyOverviewOTO trophyOverviewOTO = trophyFacade.getTrophyOverview(aTrophyShelfSize);

		getJsonSerializer().fillConvertedObject(aModelMap, trophyOverviewOTO);
	}

}
