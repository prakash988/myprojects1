package com.bcpraha.prj.sdsc.pl.controller.community;

import java.io.IOException;
import java.util.Date;

import javax.validation.Valid;

import org.apache.commons.io.FilenameUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import com.bcpraha.common.common.BCcgdDocumentITO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.common.spring.web.controller.BCcAbstractJsonController;
import com.bcpraha.common.util.grid.config.BCiGridConfigurationManager;
import com.bcpraha.prj.sdsc.bl.common.grid.BCnHighlightGridViewType;
import com.bcpraha.prj.sdsc.bl.common.util.BCsGridUtils;
import com.bcpraha.prj.sdsc.bl.common.view.BCnViewType;
import com.bcpraha.prj.sdsc.bl.facade.community.BCiHighlightFacade;
import com.bcpraha.prj.sdsc.bl.facade.to.common.view.BCiViewConfigurationOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.highlight.BCcgdChangedHighlightITO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.highlight.BCiChangedHighlightITO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.highlight.BCiHighlightBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.highlight.BCiHighlightConfigurationOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.highlight.BCiHighlightITO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.highlight.BCiHighlightOTO;
import com.bcpraha.prj.sdsc.pl.to.grid.BCcgdSeatdescDataFilterITO;
import com.bcpraha.prj.sdsc.pl.view.BCiViewConfigurationManager;

/**
 * <p>
 * Title: {@link BCcHighlightJsonController}
 * </p>
 * <p>
 * Description: Highlight Json Controller
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author petr.darbujan
 * @date 05.03.2019 9:38
 */
@Controller
@RequestMapping(value = "/highlight")
public class BCcHighlightJsonController extends BCcAbstractJsonController {

	@Autowired
	private BCiHighlightFacade highlightFacade;

	@Autowired
	private BCiGridConfigurationManager configurationManager;

	@Autowired
	private BCiViewConfigurationManager viewConfigurationManager;

	/**
	 * Reads the Highlight list - view configuration
	 *
	 * @param aModelMap model map
	 */
	@RequestMapping(value = "/readHighlightViewConfiguration" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readUserListViewConfiguration(ModelMap aModelMap) {

		BCiViewConfigurationOTO viewConfiguration = viewConfigurationManager.loadViewConfiguration(BCnViewType.HIGHLIGHT_LIST);

		highlightFacade.modifyHighlightListViewConfiguration(viewConfiguration);

		getJsonSerializer().fillConvertedBasicData(aModelMap, viewConfiguration);
	}

	/**
	 * Reads the highlight browse view
	 *
	 * @param aModelMap model map
	 * @param aDataFilter data filter
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readHighlightBrowseView" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readHighlightBrowseView(
			ModelMap aModelMap,
			@Valid BCcgdSeatdescDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCiHighlightBrowseViewOTO activityBrowseView = highlightFacade.getHighlightBrowseView(aDataFilter);

		getJsonSerializer().fillConvertedBasicData(aModelMap, activityBrowseView);
	}

	/**
	 * Information for setting highlight browse grid.
	 *
	 * @param aModelMap model map
	 * @param aDataFilter data filter
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readHighlightBrowseViewDefaultGridConfiguration" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readHighlightBrowseViewDefaultGridConfiguration(
			ModelMap aModelMap,
			@Valid BCcgdSeatdescDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCnHighlightGridViewType viewType = BCnHighlightGridViewType.valueOf(aDataFilter.getGridConfigCode());
		BCiGridConfigurationOTO configuration = this.configurationManager.loadSimpleConfiguration(viewType);
		highlightFacade.modifyHighlightGridConfiguration(viewType, configuration);

		BCiGridConfigurationOTO mergedConfiguration = BCsGridUtils.mergeAndConvert2ConfigurationOTO(aDataFilter, configuration);
		getJsonSerializer().fillConvertedBasicData(aModelMap, mergedConfiguration);
	}

	/**
	 * Deletes a forum
	 *
	 * @param aModelMap model map
	 */
	@RequestMapping(value = "/readHighlightConfigurationDataForNewHighlight" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void getHighlightConfigurationDataForNewHighlight(
			ModelMap aModelMap
	) {

		BCiHighlightConfigurationOTO highlightConfigurationOTO = highlightFacade.getHighlightConfigurationDataForNewHighlight();

		getJsonSerializer().fillConvertedBasicData(aModelMap, highlightConfigurationOTO);
	}

	/**
	 * creates a highlight
	 *
	 * @param aModelMap model map
	 * @param aHighlightITO highlight ITO
	 * @param aImageITO image ITO
	 * @throws IOException exception
	 */
	@RequestMapping(value = "/createNewHighlight" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void createNewHighlight(
			ModelMap aModelMap,
			@RequestParam(value = "highlightITO") BCiHighlightITO aHighlightITO,
			@RequestParam(value = "image") MultipartFile aImageITO)
			throws IOException {

		BCcgdDocumentITO aImage = new BCcgdDocumentITO();
		aImage.setDocumentName(aImageITO.getOriginalFilename());
		aImage.setDocumentData(aImageITO.getBytes());
		aImage.setTemporary(true);
		aImage.setCreateDate(new Date());
		aImage.setDocumentExtension(FilenameUtils.getExtension(aImageITO.getOriginalFilename()));

		highlightFacade.createNewHighlight(aHighlightITO, aImage);
	}

	/**
	 * modifies a highlight
	 *
	 * @param aModelMap model map
	 * @param aChangedHighlightITO changed highlight ITO
	 * @param aImageITO image ITO
	 * @throws IOException exception
	 */
	@RequestMapping(value = "/modifyHighlight" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void modifyHighlight(
			ModelMap aModelMap,
			@RequestParam(value = "changedHighlightITO") BCiChangedHighlightITO aChangedHighlightITO,
			@RequestParam(value = "image") MultipartFile aImageITO) throws IOException {

		BCcgdDocumentITO aImage = new BCcgdDocumentITO();
		aImage.setDocumentName(aImageITO.getOriginalFilename());
		aImage.setDocumentData(aImageITO.getBytes());
		aImage.setTemporary(true);
		aImage.setCreateDate(new Date());
		aImage.setDocumentExtension(FilenameUtils.getExtension(aImageITO.getOriginalFilename()));

		highlightFacade.modifyHighlight(aChangedHighlightITO, aImage);
	}

	/**
	 * modifies a highlight
	 *
	 * @param aModelMap model map
	 * @param aChangedHighlightITO changed highlight ITO
	 * @param aBindingResult binding result
	 */
	@RequestMapping(value = "/modifyHighlightWithoutImage" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void modifyHighlightWithoutImage(
			ModelMap aModelMap,
			@Valid BCcgdChangedHighlightITO aChangedHighlightITO,
			BindingResult aBindingResult
	) {

		highlightFacade.modifyHighlight(aChangedHighlightITO, null);
	}

	/**
	 * Deletes a forum
	 *
	 * @param aModelMap model map
	 * @param aHighlightId highlight id
	 * @param aChangeTimestamp change timestamp
	 */
	@RequestMapping(value = "/deleteHighlight" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void deleteHighlight(
			ModelMap aModelMap,
			@RequestParam(value = "highlightId") BCcDataId aHighlightId,
			@RequestParam(value = "changeTimestamp") Long aChangeTimestamp) {

		highlightFacade.deleteHighlight(aHighlightId, aChangeTimestamp);
	}

	/**
	 * Deletes a forum
	 *
	 * @param aModelMap model map
	 * @param aHighlightId aHighlightId
	 */
	@RequestMapping(value = "/getHighlight" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void getHighlight(
			ModelMap aModelMap,
			@RequestParam(value = "highlightId") BCcDataId aHighlightId) {

		BCiHighlightOTO highlightOTO = highlightFacade.getHighlight(aHighlightId);

		getJsonSerializer().fillConvertedBasicData(aModelMap, highlightOTO);
	}

	/**
	 * Deletes a forum
	 *
	 * @param aModelMap model map
	 * @param aHighlightId aHighlightId
	 */
	@RequestMapping(value = "/getHighlightConfiguration" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void getHighlightConfiguration(
			ModelMap aModelMap,
			@RequestParam(value = "highlightId") BCcDataId aHighlightId) {

		BCiHighlightConfigurationOTO highlightConfigurationOTO = highlightFacade.getHighlightConfiguration(aHighlightId);

		getJsonSerializer().fillConvertedBasicData(aModelMap, highlightConfigurationOTO);
	}
}
