package com.bcpraha.prj.sdsc.pl.controller.community;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.spring.web.controller.BCcAbstractJsonController;
import com.bcpraha.prj.sdsc.bl.common.view.BCnViewType;
import com.bcpraha.prj.sdsc.bl.facade.community.BCiForumFacade;
import com.bcpraha.prj.sdsc.bl.facade.to.common.view.BCiViewConfigurationOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.common.BCcgdChangedVisibilityITO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCcgdNewForumArticleITO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCcgdNewForumCategoryITO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCcgdNewForumITO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCcgdNewForumTopicITO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCiFavouriteForumTopicBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCiForumArticleBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCiForumArticleComplaintEmailOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCiForumArticleSearchResultBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCiForumBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCiForumCategoryBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCiForumCategoryDetailOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCiForumCategoryViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCiForumDetailOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCiForumItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCiForumTopicBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCiForumTopicDetailOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCiForumTopicViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCiForumViewOTO;
import com.bcpraha.prj.sdsc.pl.view.BCiViewConfigurationManager;

/**
 * <p> Title: {@link BCcForumJsonController} </p> <p> Description: Forum JSON controller implementation. </p> <p> Copyright: Copyright (c)
 * 2016 Baader Computer </p> <p> Company: Baader Computer </p>
 *
 * @author jan.milota
 * @version $Rev$
 * @date Oct 27, 2016 12:49:46 PM
 */
@Controller
@RequestMapping(value = "/forum")
public class BCcForumJsonController extends BCcAbstractJsonController {

	@Autowired
	private BCiForumFacade forumFacade;

	@Autowired
	private BCiViewConfigurationManager viewConfigurationManager;

	/**
	 * Reads the forum view
	 *
	 * @param aModelMap model map
	 */
	@RequestMapping(value = "/readForumView" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readForumView(ModelMap aModelMap) {

		BCiForumViewOTO forumView = forumFacade.getForumView();
		getJsonSerializer().fillConvertedBasicData(aModelMap, forumView);
	}

	/**
	 * Creates a forum
	 *
	 * @param aModelMap model map
	 * @param aNewForumITO new forum ITO
	 */
	@RequestMapping(value = "/createForum" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void createForum(ModelMap aModelMap, BCcgdNewForumITO aNewForumITO) {

		BCcDataId forumId = forumFacade.createForum(aNewForumITO);
		getJsonSerializer().fillConvertedIdentifier(aModelMap, forumId);
	}

	/**
	 * Deletes a forum
	 *
	 * @param aModelMap model map
	 * @param aForumId forum ID
	 * @param aChangeTimestamp change timestamp
	 */
	@RequestMapping(value = "/deleteForum" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void deleteForum(
			ModelMap aModelMap,
			@RequestParam(value = "forumId") BCcDataId aForumId,
			@RequestParam(value = "changeTimestamp") Long aChangeTimestamp) {

		forumFacade.deleteForum(aForumId, aChangeTimestamp);
	}

//	/**
//	 * Toggles forum activity
//	 *
//	 * @param aModelMap model map
//	 * @param aForumId forum ID
//	 */
//	@RequestMapping(value = "/readForumItem" + EXTENSION_TYPE, method = {
//			RequestMethod.POST, RequestMethod.GET
//	})
//	public void readForumItem(
//			ModelMap aModelMap,
//			@RequestParam(value = "forumId") BCcDataId aForumId) {
//
//		BCiForumItemOTO forumItem = forumFacade.getForumItem(aForumId);
//		getJsonSerializer().fillConvertedBasicData(aModelMap, forumItem);
//	}

	/**
	 * Toggles forum activity and returns updated forum item
	 *
	 * @param aModelMap model map
	 * @param aForumId forum ID
	 * @param aChangeTimestamp change timestamp
	 */
	@RequestMapping(value = "/toggleForumActivity" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void toggleForumActivity(
			ModelMap aModelMap,
			@RequestParam(value = "forumId") BCcDataId aForumId,
			@RequestParam(value = "changeTimestamp") Long aChangeTimestamp) {

		forumFacade.toggleForumActivity(aForumId, aChangeTimestamp);
		BCiForumItemOTO forumItem = forumFacade.getForumItem(aForumId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, forumItem);
	}

	/**
	 * Toggles forum visibility
	 *
	 * @param aModelMap model map
	 * @param aForumId forum ID
	 * @param aChangeTimestamp change timestamp
	 */
	@RequestMapping(value = "/toggleForumVisibility" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void toggleForumVisibility(
			ModelMap aModelMap,
			@RequestParam(value = "forumId") BCcDataId aForumId,
			@RequestParam(value = "changeTimestamp") Long aChangeTimestamp) {

		forumFacade.toggleForumVisibility(aForumId, aChangeTimestamp);
		BCiForumItemOTO forumItem = forumFacade.getForumItem(aForumId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, forumItem);
	}

	/**
	 * Orders the forum list
	 *
	 * @param aModelMap model map
	 * @param aForumIdList forum ID list
	 */
	@RequestMapping(value = "/orderForumList" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void orderForumList(ModelMap aModelMap, @RequestParam(value = "forumIds") List<BCcDataId> aForumIdList) {
		forumFacade.orderForumList(aForumIdList);
	}

	/**
	 * Reads the category view
	 *
	 * @param aModelMap model map
	 * @param aForumCategoryId category ID
	 */
	@RequestMapping(value = "/readCategoryView" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readCategoryView(ModelMap aModelMap, @RequestParam(value = "forumCategoryId") BCcDataId aForumCategoryId) {

		BCiForumCategoryViewOTO categoryView = forumFacade.getForumCategoryView(aForumCategoryId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, categoryView);
	}

	/**
	 * Creates a category
	 *
	 * @param aModelMap model map
	 * @param aNewForumCategoryITO new forum ITO
	 */
	@RequestMapping(value = "/createCategory" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void createCategory(ModelMap aModelMap, BCcgdNewForumCategoryITO aNewForumCategoryITO) {

		BCcDataId forumCategoryId = forumFacade.createForumCategory(aNewForumCategoryITO);
		getJsonSerializer().fillConvertedIdentifier(aModelMap, forumCategoryId);
	}

	/**
	 * Deletes a category
	 *
	 * @param aModelMap model map
	 * @param aForumCategoryId forum category ID
	 * @param aChangeTimestamp change timestamp
	 */
	@RequestMapping(value = "/deleteCategory" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void deleteCategory(
			ModelMap aModelMap,
			@RequestParam(value = "forumCategoryId") BCcDataId aForumCategoryId,
			@RequestParam(value = "changeTimestamp") Long aChangeTimestamp) {

		forumFacade.deleteForumCategory(aForumCategoryId, aChangeTimestamp);
	}

	/**
	 * Toggles category activity
	 *
	 * @param aModelMap model map
	 * @param aForumCategoryId forum topic ID
	 * @param aChangeTimestamp change timestamp
	 */
	@RequestMapping(value = "/toggleCategoryActivity" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void toggleCategoryActivity(
			ModelMap aModelMap,
			@RequestParam(value = "forumCategoryId") BCcDataId aForumCategoryId,
			@RequestParam(value = "changeTimestamp") Long aChangeTimestamp) {

		forumFacade.toggleForumCategoryActivity(aForumCategoryId, aChangeTimestamp);
	}

	/**
	 * Toggles category visibility
	 *
	 * @param aModelMap model map
	 * @param aForumCategoryId forum topic ID
	 * @param aChangeTimestamp change timestamp
	 */
	@RequestMapping(value = "/toggleCategoryVisibility" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void toggleCategoryVisibility(
			ModelMap aModelMap,
			@RequestParam(value = "forumCategoryId") BCcDataId aForumCategoryId,
			@RequestParam(value = "changeTimestamp") Long aChangeTimestamp) {

		forumFacade.toggleForumCategoryVisibility(aForumCategoryId, aChangeTimestamp);
	}

	/**
	 * Toggles category pin
	 *
	 * @param aModelMap model map
	 * @param aForumCategoryId forum topic ID
	 * @param aChangeTimestamp change timestamp
	 */
	@RequestMapping(value = "/toggleCategoryPin" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void toggleCategoryPin(
			ModelMap aModelMap,
			@RequestParam(value = "forumCategoryId") BCcDataId aForumCategoryId,
			@RequestParam(value = "changeTimestamp") Long aChangeTimestamp) {

		forumFacade.toggleForumCategoryPin(aForumCategoryId, aChangeTimestamp);
	}

	/**
	 * Reads the topic view
	 *
	 * @param aModelMap model map
	 * @param aForumTopicId topic ID
	 * @param aArticleId article ID
	 * @param aRecordCount record count
	 */
	@RequestMapping(value = "/readTopicView" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readTopicView(
			ModelMap aModelMap,
			@RequestParam(value = "forumTopicId") BCcDataId aForumTopicId,
			@RequestParam(value = "articleId", required = false) BCcDataId aArticleId,
			@RequestParam(value = "recordCount", required = false) Integer aRecordCount) {

		BCiForumTopicViewOTO forumTopicView = forumFacade.getForumTopicView(aForumTopicId, aArticleId, aRecordCount);
		getJsonSerializer().fillConvertedBasicData(aModelMap, forumTopicView);
	}

	/**
	 * Reads the topic deatil
	 *
	 * @param aModelMap model map
	 * @param aForumTopicId topic ID
	 * @param aArticleId article ID
	 * @param aRecordCount record count
	 */
	@RequestMapping(value = "/readForumTopicDetail" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readForumTopicDetail(
			ModelMap aModelMap,
			@RequestParam(value = "forumTopicId") BCcDataId aForumTopicId,
			@RequestParam(value = "articleId", required = false) BCcDataId aArticleId,
			@RequestParam(value = "recordCount", required = false) Integer aRecordCount) {

		BCiForumTopicDetailOTO forumTopicView = forumFacade.getForumTopicDetail(aForumTopicId, aArticleId, aRecordCount);
		getJsonSerializer().fillConvertedBasicData(aModelMap, forumTopicView);
	}

	/**
	 * Get list of available "forums" for a combobox
	 *
	 * @param aModelMap model map to fill in
	 */
	@RequestMapping(value = "/readAvailableForumListForNewTopic" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readAvailableForumListForNewTopic(ModelMap aModelMap) {
		List<BCiKeyValueOTO<BCcDataId, String>> data = forumFacade.getAvailableForumListForNewTopic();
		getJsonSerializer().fillConvertedList(aModelMap, data);
	}

	/**
	 * Get list of available "forumCategories" for a combobox
	 *
	 * @param aModelMap model map to fill in
	 * @param aForumId a forum identifier
	 */
	@RequestMapping(value = "/readAvailableForumCategoryListForNewTopic" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readAvailableForumCategoryListForNewTopic(
			ModelMap aModelMap,
			@RequestParam(value = "forumId", required = false) BCcDataId aForumId) {
		List<BCiKeyValueOTO<BCcDataId, String>> data = forumFacade.getAvailableForumCategoryListForNewTopic(aForumId);
		getJsonSerializer().fillConvertedList(aModelMap, data);
	}

	/**
	 * Creates a topic
	 *
	 * @param aModelMap model map
	 * @param aNewForumTopicITO ITO
	 */
	@RequestMapping(value = "/createTopic" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void createTopic(ModelMap aModelMap, BCcgdNewForumTopicITO aNewForumTopicITO) {

		BCcDataId forumTopicId = forumFacade.createForumTopic(aNewForumTopicITO);
		getJsonSerializer().fillConvertedIdentifier(aModelMap, forumTopicId);
	}

	/**
	 * Deletes a topic
	 *
	 * @param aModelMap model map
	 * @param aForumTopicId forum topic ID
	 * @param aChangeTimestamp change timestamp
	 */
	@RequestMapping(value = "/deleteTopic" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void deleteTopic(
			ModelMap aModelMap,
			@RequestParam(value = "forumTopicId") BCcDataId aForumTopicId,
			@RequestParam(value = "changeTimestamp") Long aChangeTimestamp) {

		forumFacade.deleteForumTopic(aForumTopicId, aChangeTimestamp);
	}

	/**
	 * Visits a topic
	 *
	 * @param aModelMap model map
	 * @param aForumTopicId forum topic ID
	 */
	@RequestMapping(value = "/visitTopic" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void visitTopic(ModelMap aModelMap, @RequestParam(value = "forumTopicId") BCcDataId aForumTopicId) {

		forumFacade.visitForumTopic(aForumTopicId);
	}

	/**
	 * Toggles topic activity
	 *
	 * @param aModelMap model map
	 * @param aForumTopicId forum topic ID
	 * @param aChangeTimestamp change timestamp
	 */
	@RequestMapping(value = "/toggleTopicActivity" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void toggleTopicActivity(
			ModelMap aModelMap,
			@RequestParam(value = "forumTopicId") BCcDataId aForumTopicId,
			@RequestParam(value = "changeTimestamp") Long aChangeTimestamp) {

		forumFacade.toggleForumTopicActivity(aForumTopicId, aChangeTimestamp);
	}

	/**
	 * Toggles topic visibility
	 *
	 * @param aModelMap model map
	 * @param aChangedVisibilityITO changed visibility ITO
	 */
	@RequestMapping(value = "/toggleTopicVisibility" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void toggleTopicVisibility(ModelMap aModelMap, BCcgdChangedVisibilityITO aChangedVisibilityITO) {
		forumFacade.toggleForumTopicVisibility(aChangedVisibilityITO);
	}

	/**
	 * Toggles topic pin
	 *
	 * @param aModelMap model map
	 * @param aForumTopicId forum topic ID
	 * @param aChangeTimestamp change timestamp
	 */
	@RequestMapping(value = "/toggleTopicPin" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void toggleTopicPin(
			ModelMap aModelMap,
			@RequestParam(value = "forumTopicId") BCcDataId aForumTopicId,
			@RequestParam(value = "changeTimestamp") Long aChangeTimestamp) {
		forumFacade.toggleForumTopicPin(aForumTopicId, aChangeTimestamp);
	}

	/**
	 * Toggles the topic favourite flag
	 *
	 * @param aModelMap model map
	 * @param aForumTopicId forum topic ID
	 */
	@RequestMapping(value = "/toggleTopicFavouriteFlag" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void toggleTopicFavouriteFlag(ModelMap aModelMap, @RequestParam(value = "forumTopicId") BCcDataId aForumTopicId) {

		forumFacade.toggleForumTopicFavouriteFlag(aForumTopicId);
	}

	/**
	 * Toggles the topic notification flag
	 *
	 * @param aModelMap model map
	 * @param aForumTopicId forum topic ID
	 */
	@RequestMapping(value = "/toggleTopicNotification" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void toggleTopicNotificationFlag(ModelMap aModelMap, @RequestParam(value = "forumTopicId") BCcDataId aForumTopicId) {

		forumFacade.toggleForumTopicNotification(aForumTopicId);
	}

	/**
	 * Reads the article browse view
	 *
	 * @param aModelMap model map
	 * @param aForumTopicId topic ID
	 * @param aStartIndex start index
	 * @param aRecordCount record count
	 */
	@RequestMapping(value = "/readArticleBrowseView" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readArticleBrowseView(
			ModelMap aModelMap,
			@RequestParam(value = "forumTopicId") BCcDataId aForumTopicId,
			@RequestParam(value = "startIndex", required = false) Integer aStartIndex,
			@RequestParam(value = "recordCount", required = false) Integer aRecordCount) {

		BCiForumArticleBrowseViewOTO forumArticleBrowseView = forumFacade.getForumArticleBrowseView(aForumTopicId, aStartIndex, aRecordCount);
		getJsonSerializer().fillConvertedBasicDataList(aModelMap, forumArticleBrowseView);
	}

	/**
	 * Creates an article
	 *
	 * @param aModelMap model map
	 * @param aNewForumArticleITO ITO
	 */
	@RequestMapping(value = "/createArticle" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void createArticle(ModelMap aModelMap, BCcgdNewForumArticleITO aNewForumArticleITO) {

		BCcDataId forumArticleId = forumFacade.createForumArticle(aNewForumArticleITO);
		getJsonSerializer().fillConvertedIdentifier(aModelMap, forumArticleId);
	}

	/**
	 * "Likes" an article
	 *
	 * @param aModelMap model map
	 * @param aArticleId forum article ID
	 */
	@RequestMapping(value = "/likeArticle" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void likeArticle(ModelMap aModelMap, @RequestParam(value = "articleId") BCcDataId aArticleId) {

		Integer likeCount = forumFacade.likeForumArticle(aArticleId);
		getJsonSerializer().fillConvertedPrimitiveObject(aModelMap, "likeCount", likeCount);
	}

	/**
	 * Fetches a complaint email OTO
	 *
	 * @param aModelMap model map
	 * @param aForumArticleId forum article ID
	 */
	@RequestMapping(value = "/readForumArticleComplaintEmail" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readForumArticleComplaintEmail(ModelMap aModelMap, @RequestParam(value = "forumArticleId") BCcDataId aForumArticleId) {

		BCiForumArticleComplaintEmailOTO forumArticleComplaintEmail = forumFacade.getForumArticleComplaintEmail(aForumArticleId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, forumArticleComplaintEmail);
	}

	/**
	 * Gets the forum article search result
	 *
	 * @param aModelMap model map
	 * @param aSearchPattern search pattern
	 * @param aStartIndex start index
	 * @param aRecordCount record count
	 */
	@RequestMapping(value = "/readForumArticleSearchResult" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readForumArticleSearchResult(
			ModelMap aModelMap,
			@RequestParam(value = "searchPattern", required = false) String aSearchPattern,
			@RequestParam(value = "startIndex", required = false) Integer aStartIndex,
			@RequestParam(value = "recordCount", required = false) Integer aRecordCount) {

		BCiForumArticleSearchResultBrowseViewOTO forumArticleSearchResultBrowseViewOTO = forumFacade.getForumArticleSearchResultBrowseView(
				aSearchPattern,
				aStartIndex,
				aRecordCount);

		getJsonSerializer().fillConvertedBasicDataList(aModelMap, forumArticleSearchResultBrowseViewOTO);

	}

	/**
	 * Get list of available "forums" for a combobox
	 *
	 * @param aModelMap model map to fill in
	 */
	@RequestMapping(value = "/readAvailableForumList" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readAvailableForumList(ModelMap aModelMap) {
		List<BCiKeyValueOTO<BCcDataId, String>> data = forumFacade.getAvailableForumList();
		getJsonSerializer().fillConvertedList(aModelMap, data);
	}

	/**
	 * Get list of available "forumCategories" for a combobox
	 *
	 * @param aModelMap model map to fill in
	 * @param aForumId a forum identifier
	 */
	@RequestMapping(value = "/readAvailableForumCategoryList" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readAvailableForumCategoryList(
			ModelMap aModelMap,
			@RequestParam(value = "forumId") BCcDataId aForumId) {
		List<BCiKeyValueOTO<BCcDataId, String>> data = forumFacade.getAvailableForumCategoryList(aForumId);
		getJsonSerializer().fillConvertedList(aModelMap, data);
	}

	/**
	 * Reads the Favourite ForumTopic BrowseView
	 *
	 * @param aModelMap model map
	 * @param aStartIndex start index
	 * @param aRecordCount record count
	 */
	@RequestMapping(value = "/readFavouriteForumTopicBrowseView" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readFavouriteForumTopicBrowseView(
			ModelMap aModelMap,
			@RequestParam(value = "startIndex", required = false) Integer aStartIndex,
			@RequestParam(value = "recordCount", required = false) Integer aRecordCount) {

		BCiFavouriteForumTopicBrowseViewOTO favouriteForumTopicBrowseView = forumFacade.getFavouriteForumTopicBrowseView(
				aStartIndex,
				aRecordCount);
		getJsonSerializer().fillConvertedBasicDataList(aModelMap, favouriteForumTopicBrowseView);
	}

	/**
	 * Reads the Forum BrowseView
	 *
	 * @param aModelMap model map
	 * @param aStartIndex start index
	 * @param aRecordCount record count
	 * @deprecated it is used in classic toolkit only
	 */
	@RequestMapping(value = "/readForumBrowseView" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readForumBrowseView(
			ModelMap aModelMap,
			@RequestParam(value = "startIndex", required = false) Integer aStartIndex,
			@RequestParam(value = "recordCount", required = false) Integer aRecordCount) {

		BCiForumBrowseViewOTO forumBrowseView = forumFacade.getForumBrowseView(aStartIndex, aRecordCount);
		getJsonSerializer().fillConvertedBasicDataList(aModelMap, forumBrowseView);
	}

	/**
	 * Reads the Forum BrowseView
	 *
	 * @param aModelMap model map
	 * @param aStartIndex start index
	 * @param aRecordCount record count
	 */
	@RequestMapping(value = "/readForumList" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readForumList(
			ModelMap aModelMap,
			@RequestParam(value = "startIndex", required = false) Integer aStartIndex,
			@RequestParam(value = "recordCount", required = false) Integer aRecordCount) {

		BCiForumBrowseViewOTO forumBrowseView = forumFacade.getForumBrowseView(aStartIndex, aRecordCount);
		getJsonSerializer().fillConvertedBasicData(aModelMap, forumBrowseView);
	}

	/**
	 * Reads the the view configuration for the forum list view
	 *
	 * @param aModelMap model map
	 */
	@RequestMapping(value = "/readForumListViewConfiguration" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readForumListViewConfiguration(ModelMap aModelMap) {

		BCiViewConfigurationOTO viewConfiguration = viewConfigurationManager.loadViewConfiguration(BCnViewType.FORUM_LIST);

		forumFacade.modifyForumListViewConfiguration(viewConfiguration);

		getJsonSerializer().fillConvertedBasicData(aModelMap, viewConfiguration);
	}

	/**
	 * Reads the the view configuration for the forum view
	 *
	 * @param aModelMap model map
	 * @param aForumId forum ID
	 */
	@RequestMapping(value = "/readForumViewConfiguration" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readForumViewConfiguration(
			ModelMap aModelMap,
			@RequestParam(value = "forumId") BCcDataId aForumId) {

		BCiViewConfigurationOTO viewConfiguration = viewConfigurationManager.loadViewConfiguration(BCnViewType.FORUM);

		forumFacade.modifyForumViewConfiguration(viewConfiguration, aForumId);

		getJsonSerializer().fillConvertedBasicData(aModelMap, viewConfiguration);
	}

	/**
	 * Reads the the view configuration for the forum topic view
	 *
	 * @param aModelMap model map
	 * @param aForumTopicId forum topic ID
	 * @param aArticleId article ID
	 */
	@RequestMapping(value = "/readForumTopicViewConfiguration" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readForumTopicViewConfiguration(
			ModelMap aModelMap,
			@RequestParam(value = "forumTopicId") BCcDataId aForumTopicId,
			@RequestParam(value = "articleId", required = false) BCcDataId aArticleId) {

		BCiViewConfigurationOTO viewConfiguration = viewConfigurationManager.loadViewConfiguration(BCnViewType.FORUM_TOPIC);

		forumFacade.modifyForumTopicViewConfiguration(viewConfiguration, aForumTopicId, aArticleId);

		getJsonSerializer().fillConvertedBasicData(aModelMap, viewConfiguration);
	}

	/**
	 * Reads the forum detail
	 *
	 * @param aModelMap model map
	 * @param aForumId forum ID
	 */
	@RequestMapping(value = "/readForumDetail" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readForumDetail(ModelMap aModelMap, @RequestParam(value = "forumId") BCcDataId aForumId) {

		BCiForumDetailOTO forumDetail = forumFacade.getForumDetail(aForumId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, forumDetail);
	}

	/**
	 * Reads the forum category browse view
	 *
	 * @param aModelMap model map
	 * @param aForumId forum id
	 * @param aStartIndex start index
	 * @param aRecordCount record count
	 */
	@RequestMapping(value = "/readForumCategoryBrowseView" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readForumCategoryBrowseView(
			ModelMap aModelMap,
			@RequestParam(value = "forumId") BCcDataId aForumId,
			@RequestParam(value = "startIndex", required = false) Integer aStartIndex,
			@RequestParam(value = "recordCount", required = false) Integer aRecordCount) {

		BCiForumCategoryBrowseViewOTO forumCategoryBrowseViewOTO = forumFacade.getForumCategoryBrowseView(
				aForumId,
				aStartIndex,
				aRecordCount);
		getJsonSerializer().fillConvertedBasicDataList(aModelMap, forumCategoryBrowseViewOTO);
	}

	/**
	 * Reads the the view configuration for the forum topic view
	 *
	 * @param aModelMap model map
	 * @param aForumCategoryId forum category ID
	 */
	@RequestMapping(value = "/readForumCategoryViewConfiguration" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readForumCategoryViewConfiguration(
			ModelMap aModelMap,
			@RequestParam(value = "forumCategoryId") BCcDataId aForumCategoryId) {

		BCiViewConfigurationOTO viewConfiguration = viewConfigurationManager.loadViewConfiguration(BCnViewType.FORUM_CATEGORY);

		forumFacade.modifyForumCategoryViewConfiguration(viewConfiguration, aForumCategoryId);

		getJsonSerializer().fillConvertedBasicData(aModelMap, viewConfiguration);
	}

	/**
	 * Reads the forum detail
	 *
	 * @param aModelMap model map
	 * @param aForumCategoryId forum category ID
	 */
	@RequestMapping(value = "/readForumCategoryDetail" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readForumCategoryDetail(ModelMap aModelMap, @RequestParam(value = "forumCategoryId") BCcDataId aForumCategoryId) {

		BCiForumCategoryDetailOTO forumCategoryDetail = forumFacade.getForumCategoryDetail(aForumCategoryId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, forumCategoryDetail);
	}

	/**
	 * Reads the forum topic browse view
	 *
	 * @param aModelMap model map
	 * @param aForumCategoryId forum category id
	 * @param aStartIndex start index
	 * @param aRecordCount record count
	 */
	@RequestMapping(value = "/readForumTopicBrowseView" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readForumTopicBrowseView(
			ModelMap aModelMap,
			@RequestParam(value = "forumCategoryId") BCcDataId aForumCategoryId,
			@RequestParam(value = "startIndex", required = false) Integer aStartIndex,
			@RequestParam(value = "recordCount", required = false) Integer aRecordCount) {

		BCiForumTopicBrowseViewOTO forumTopicBrowseViewOTO = forumFacade.getForumTopicBrowseView(
				aForumCategoryId,
				aStartIndex,
				aRecordCount);
		getJsonSerializer().fillConvertedBasicDataList(aModelMap, forumTopicBrowseViewOTO);
	}
}
