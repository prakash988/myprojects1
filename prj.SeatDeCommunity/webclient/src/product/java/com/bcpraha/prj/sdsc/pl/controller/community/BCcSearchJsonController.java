package com.bcpraha.prj.sdsc.pl.controller.community;

import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

import com.bcpraha.common.common.filter.BCiAbstractFilterNode;
import com.bcpraha.common.spring.web.controller.BCcAbstractJsonController;
import com.bcpraha.prj.sdsc.bl.common.view.BCnViewType;
import com.bcpraha.prj.sdsc.bl.facade.community.BCiSearchFacade;
import com.bcpraha.prj.sdsc.bl.facade.to.common.view.BCiViewConfigurationOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.search.BCiSearchHistoryBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.search.BCiSearchResultViewOTO;
import com.bcpraha.prj.sdsc.pl.common.BCsControllerHelper;
import com.bcpraha.prj.sdsc.pl.view.BCiViewConfigurationManager;

/**
 * <p>
 * Title: {@link BCcSearchJsonController}
 * </p>
 * <p>
 * Description: Search JSon Controller
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 26.05.2017 14:32
 */
@Controller
@RequestMapping(value = "/search")
public class BCcSearchJsonController extends BCcAbstractJsonController {

	@Autowired
	private BCiSearchFacade searchFacade;

	@Autowired
	private BCiViewConfigurationManager viewConfigurationManager;

	/**
	 * Reads the the view configuration for a requested view type
	 *
	 * @param aModelMap model map
	 * @param aViewType identifier of the view
	 */
	@RequestMapping(value = "/readViewConfiguration" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readViewConfiguration(
			ModelMap aModelMap, @RequestParam(value = "viewType", required = false) BCnViewType aViewType) {

		BCiViewConfigurationOTO viewConfiguration = viewConfigurationManager.loadViewConfiguration(aViewType);

		getJsonSerializer().fillConvertedBasicData(aModelMap, viewConfiguration);
	}

	/**
	 * Reads the search result view
	 *
	 * @param aModelMap model map
	 * @param aSearchForumArticles search forum articles flag
	 * @param aSearchMembers search members flag
	 */
	@RequestMapping(value = "/readSearchResultView" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readSearchResultView(
			ModelMap aModelMap,
			@RequestParam(value = "searchForumArticles", required = false) Boolean aSearchForumArticles,
			@RequestParam(value = "searchMembers", required = false) Boolean aSearchMembers) {

		BCiSearchResultViewOTO searchResultView = searchFacade.getSearchResultView(aSearchForumArticles, aSearchMembers);
		getJsonSerializer().fillConvertedBasicData(aModelMap, searchResultView);
	}

	/**
	 * Finds member search query
	 *
	 * @param aModelMap model map
	 * @param aSearchPattern search pattern
	 */

	@RequestMapping(value = "/findSearchPhrase" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void findMemberSearchQuery(ModelMap aModelMap, @RequestParam(value = "searchPattern", required = false) String aSearchPattern) {

		List<String> phraseList = searchFacade.findMemberSearchQueryList(aSearchPattern);

		getJsonSerializer().fillConvertedList(aModelMap, phraseList);
	}

	/**
	 * Finds member search query
	 *
	 * @param aModelMap model map
	 * @param aSearchPattern search pattern
	 */

	@RequestMapping(value = "/findSearchPhraseModern" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void findMemberSearchQueryModern(
			ModelMap aModelMap,
			@RequestParam(value = "searchPattern", required = false) BCiAbstractFilterNode aSearchPattern) {

		String searchPattern = BCsControllerHelper.decodeSearchPattern(aSearchPattern);

		List<String> phraseList = searchFacade.findMemberSearchQueryList(searchPattern);

		getJsonSerializer().fillConvertedList(aModelMap, phraseList);
	}

	/**
	 * Saves search query
	 *
	 * @param aModelMap model map
	 * @param aSearchQuery search query
	 */

	@RequestMapping(value = "/saveSearchQuery" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void saveQuery(ModelMap aModelMap, @RequestParam(value = "searchQuery") String aSearchQuery) {
		searchFacade.logMemberSearchQuery(aSearchQuery);
	}

	/**
	 * Reads the search history query browse view
	 *
	 * @param aModelMap model map
	 * @param aStartIndex start index
	 * @param aRecordCount record count
	 */
	@RequestMapping(value = "/readSearchHistoryQueryBrowseView" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void getSearchHistoryQueryBrowseView(
			ModelMap aModelMap,
			@RequestParam(value = "startIndex", required = false) Integer aStartIndex,
			@RequestParam(value = "recordCount", required = false) Integer aRecordCount) {

		BCiSearchHistoryBrowseViewOTO searchHistoryQueryBrowseViewOTO = searchFacade.getSearchHistoryBrowseView(
				aStartIndex,
				aRecordCount);

		getJsonSerializer().fillConvertedBasicDataList(aModelMap, searchHistoryQueryBrowseViewOTO);
	}

	/**
	 * Reads the the view configuration for the search view
	 *
	 * @param aModelMap model map
	 * @param aSearchForumArticles seaerch forum articles flag
	 * @param aSearchGalleries search galleries flag
	 * @param aSearchMembers search members flag
	 * @param aSearchQuery search query
	 */
	@RequestMapping(value = "/readSearchViewConfiguration" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readSearchViewConfiguration(
			ModelMap aModelMap,
			@RequestParam(value = "searchForumArticles", required = false) boolean aSearchForumArticles,
			@RequestParam(value = "searchGalleries", required = false) boolean aSearchGalleries,
			@RequestParam(value = "searchMembers", required = false) boolean aSearchMembers,
			@RequestParam(value = "searchQuery", required = false) String aSearchQuery
	) {

		BCiViewConfigurationOTO viewConfiguration = viewConfigurationManager.loadViewConfiguration(BCnViewType.SEARCH_RESULT);

		/* HPTASK simon.kohout 20.12.2018 12:46  */
		searchFacade.modifySearchResultViewConfiguration(
				aSearchForumArticles,
				aSearchGalleries,
				aSearchMembers,
				aSearchQuery == null ? StringUtils.EMPTY : aSearchQuery,
				viewConfiguration);

		getJsonSerializer().fillConvertedBasicData(aModelMap, viewConfiguration);
	}
}
