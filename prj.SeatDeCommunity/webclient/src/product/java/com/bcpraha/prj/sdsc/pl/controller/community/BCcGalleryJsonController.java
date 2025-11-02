package com.bcpraha.prj.sdsc.pl.controller.community;

import java.util.List;

import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.spring.web.controller.BCcAbstractJsonController;
import com.bcpraha.prj.sdsc.bl.common.view.BCnViewType;
import com.bcpraha.prj.sdsc.bl.facade.community.BCiGalleryFacade;
import com.bcpraha.prj.sdsc.bl.facade.to.common.view.BCiViewConfigurationOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.common.BCiContentComplaintEmailOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.gallery.BCcgdChangedGalleryITO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.gallery.BCcgdGalleryMediaITO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.gallery.BCcgdNewGalleryITO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.gallery.BCcgdNewGalleryMediaArticleITO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.gallery.BCiFavouriteGalleryBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.gallery.BCiGalleryBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.gallery.BCiGalleryDetailOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.gallery.BCiGalleryItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.gallery.BCiGalleryMediaArticleBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.gallery.BCiGalleryMediaBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.gallery.BCiGalleryMediaItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.gallery.BCiGalleryMediaModificationDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.gallery.BCiGalleryModificationDataOTO;
import com.bcpraha.prj.sdsc.pl.view.BCiViewConfigurationManager;

/**
 * <p>
 * Title: {@link BCcGalleryJsonController}
 * </p>
 * <p>
 * Description: Gallery JSON controller implementation.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vladislav.kostka
 * @date 9. 4. 2019 17:05
 */

@Controller
@RequestMapping("/gallery")
public class BCcGalleryJsonController extends BCcAbstractJsonController {

	@Autowired
	private BCiGalleryFacade galleryFacade;

	@Autowired
	private BCiViewConfigurationManager viewConfigurationManager;

	/**
	 * Reads the the view configuration for the gallery list
	 *
	 * @param aModelMap model map
	 */
	@RequestMapping(value = "/readGalleryListViewConfiguration" + EXTENSION_TYPE, method = { RequestMethod.POST, RequestMethod.GET })
	public void readGalleryListViewConfiguration(ModelMap aModelMap) {

		BCiViewConfigurationOTO viewConfiguration = viewConfigurationManager.loadViewConfiguration(BCnViewType.GALLERY_LIST);

		galleryFacade.modifyGalleryListViewConfiguration(viewConfiguration);

		getJsonSerializer().fillConvertedBasicData(aModelMap, viewConfiguration);
	}

	/**
	 * Reads the gallery browse view
	 *
	 * @param aModelMap model map
	 * @param aStartIndex start index
	 * @param aRecordCount record count
	 */
	@RequestMapping(value = "/readGalleryBrowseView" + EXTENSION_TYPE, method = { RequestMethod.POST, RequestMethod.GET })
	public void readGalleryBrowseView(
			ModelMap aModelMap,
			@RequestParam(value = "startIndex", required = false) Integer aStartIndex,
			@RequestParam(value = "recordCount", required = false) Integer aRecordCount) {

		BCiGalleryBrowseViewOTO galleryBrowseView = galleryFacade.getGalleryBrowseView(aStartIndex, aRecordCount);
		getJsonSerializer().fillConvertedBasicData(aModelMap, galleryBrowseView);
	}

	/**
	 * Reads the gallery browse view
	 *
	 * @param aModelMap model map
	 * @param aStartIndex start index
	 * @param aRecordCount record count
	 */
	@RequestMapping(value = "/readFavouriteGalleryBrowseView" + EXTENSION_TYPE, method = { RequestMethod.POST, RequestMethod.GET })
	public void readFavouriteGalleryBrowseView(
			ModelMap aModelMap,
			@RequestParam(value = "startIndex", required = false) Integer aStartIndex,
			@RequestParam(value = "recordCount", required = false) Integer aRecordCount) {

		BCiFavouriteGalleryBrowseViewOTO galleryBrowseView = galleryFacade.getFavouriteGalleryBrowseView(aStartIndex, aRecordCount);
		getJsonSerializer().fillConvertedBasicDataList(aModelMap, galleryBrowseView);
	}

	/**
	 * Toggles gallery activity and returns updated gallery item
	 *
	 * @param aModelMap model map
	 * @param aGalleryId gallery ID
	 * @param aChangeTimestamp change timestamp
	 */
	@RequestMapping(value = "/toggleGalleryActivity" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void toggleGalleryActivity(
			ModelMap aModelMap,
			@RequestParam(value = "galleryId") BCcDataId aGalleryId,
			@RequestParam(value = "changeTimestamp") Long aChangeTimestamp) {

		galleryFacade.toggleGalleryActivity(aGalleryId, aChangeTimestamp);
		BCiGalleryItemOTO galleryItem = galleryFacade.getGalleryItem(aGalleryId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, galleryItem);
	}

	/**
	 * Toggles gallery visibility and returns updated gallery item
	 *
	 * @param aModelMap model map
	 * @param aGalleryId gallery ID
	 * @param aChangeTimestamp change timestamp
	 */
	@RequestMapping(value = "/toggleGalleryVisibility" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void toggleGalleryVisibility(
			ModelMap aModelMap,
			@RequestParam(value = "galleryId") BCcDataId aGalleryId,
			@RequestParam(value = "changeTimestamp") Long aChangeTimestamp) {

		galleryFacade.toggleGalleryVisibility(aGalleryId, aChangeTimestamp);
		BCiGalleryItemOTO galleryItem = galleryFacade.getGalleryItem(aGalleryId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, galleryItem);
	}

	/**
	 * Toggles gallery media visibility and returns updated media item
	 *
	 * @param aModelMap model map
	 * @param aGalleryMediaId gallery ID
	 * @param aChangeTimestamp change timestamp
	 */
	@RequestMapping(value = "/toggleGalleryMediaVisibility" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void toggleGalleryMediaVisibility(
			ModelMap aModelMap,
			@RequestParam(value = "galleryMediaId") BCcDataId aGalleryMediaId,
			@RequestParam(value = "changeTimestamp") Long aChangeTimestamp) {

		galleryFacade.toggleGalleryMediaVisibility(aGalleryMediaId, aChangeTimestamp);
		BCiGalleryMediaItemOTO galleryMediaItem = galleryFacade.getGalleryMediaItem(aGalleryMediaId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, galleryMediaItem);
	}

	/**
	 * Toggles gallery favourite flag
	 *
	 * @param aModelMap model map
	 * @param aGalleryId gallery ID
	 */
	@RequestMapping(value = "/toggleGalleryFavouriteFlag" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void toggleGalleryFavouriteFlag(
			ModelMap aModelMap,
			@RequestParam(value = "galleryId") BCcDataId aGalleryId) {

		galleryFacade.toggleGalleryFavouriteFlag(aGalleryId);
	}

	/**
	 * Like for gallery media
	 *
	 * @param aModelMap model map
	 * @param aGalleryMediaId gallery ID
	 */
	@RequestMapping(value = "/toggleLikeGalleryMedia" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void toggleLikeGalleryMedia(
			ModelMap aModelMap,
			@RequestParam(value = "galleryMediaId") BCcDataId aGalleryMediaId) {

		Integer result = galleryFacade.likeGalleryMedia(aGalleryMediaId);
		getJsonSerializer().fillConvertedObject(aModelMap, result);
	}

	/**
	 * Delete gallery
	 *
	 * @param aModelMap model map
	 * @param aGalleryId gallery ID
	 * @param aChangeTimestamp change timestamp
	 */
	@RequestMapping(value = "/deleteGallery" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void deleteGallery(
			ModelMap aModelMap,
			@RequestParam(value = "galleryId") BCcDataId aGalleryId,
			@RequestParam(value = "changeTimestamp") Long aChangeTimestamp) {

		galleryFacade.deleteGallery(aGalleryId, aChangeTimestamp);
	}

	/**
	 * Reads the gallery media modification data
	 *
	 * @param aModelMap model map
	 * @param aGalleryMediaId gallery media ID
	 */
	@RequestMapping(value = "/readGalleryMediaModificationData" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void getGalleryMediaModificationData(
			ModelMap aModelMap,
			@RequestParam(value = "galleryMediaId") BCcDataId aGalleryMediaId
	) {
		BCiGalleryMediaModificationDataOTO galleryMediaModificationDataOTO = galleryFacade.getGalleryMediaModificationData(aGalleryMediaId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, galleryMediaModificationDataOTO);
	}

	/**
	 * Modifies the gallery media
	 *
	 * @param aModelMap model map
	 * @param aGalleryMediaITO changed gallery media
	 */
	@RequestMapping(value = "/modifyGalleryMedia" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void modifyGalleryMedia(
			ModelMap aModelMap,
			@Valid BCcgdGalleryMediaITO aGalleryMediaITO
	) {
		galleryFacade.modifyGalleryMedia(aGalleryMediaITO);
	}

	/**
	 * Delete gallery media
	 *
	 * @param aModelMap model map
	 * @param aGalleryMediaId gallery ID
	 * @param aChangeTimestamp change timestamp
	 */
	@RequestMapping(value = "/deleteGalleryMedia" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void deleteGalleryMedia(
			ModelMap aModelMap,
			@RequestParam(value = "galleryMediaId") BCcDataId aGalleryMediaId,
			@RequestParam(value = "changeTimestamp") Long aChangeTimestamp) {

		galleryFacade.deleteGalleryMedia(aGalleryMediaId, aChangeTimestamp);
	}

	/**
	 * Reads the the view configuration for the gallery detail
	 *
	 * @param aModelMap model map
	 * @param aArticleId article id
	 * @param aGalleryId gallery id
	 * @param aGalleryMediaId gallery media id
	 */
	@RequestMapping(value = "/readGalleryViewConfiguration" + EXTENSION_TYPE, method = { RequestMethod.POST, RequestMethod.GET })
	public void readGalleryViewConfiguration(
			ModelMap aModelMap,
			@RequestParam(value = "galleryId") BCcDataId aGalleryId,
			@RequestParam(value = "galleryMediaId", required = false) BCcDataId aGalleryMediaId,
			@RequestParam(value = "articleId", required = false) BCcDataId aArticleId
	) {

		BCiViewConfigurationOTO viewConfiguration = viewConfigurationManager.loadViewConfiguration(BCnViewType.GALLERY);

		galleryFacade.modifyGalleryViewConfiguration(viewConfiguration, aGalleryId, aGalleryMediaId, aArticleId);

		getJsonSerializer().fillConvertedBasicData(aModelMap, viewConfiguration);
	}

	/**
	 * Reads the gallery detail data
	 *
	 * @param aModelMap model map
	 * @param aGalleryId gallery id
	 * @param aGalleryMediaId gallery media id
	 * @param aArticleId article id
	 * @param aGalleryMediaRecordCount gallery media record count
	 * @param aGalleryMediaArticleRecordCount gallery media article record count
	 */
	@RequestMapping(value = "/readGalleryDetail" + EXTENSION_TYPE, method = { RequestMethod.POST, RequestMethod.GET })
	public void readGalleryDetail(
			ModelMap aModelMap,
			@RequestParam(value = "galleryId") BCcDataId aGalleryId,
			@RequestParam(value = "galleryMediaId", required = false) BCcDataId aGalleryMediaId,
			@RequestParam(value = "articleId", required = false) BCcDataId aArticleId,
			@RequestParam(value = "galleryMediaRecordCount", required = false) Integer aGalleryMediaRecordCount,
			@RequestParam(value = "galleryMediaArticleRecordCount", required = false) Integer aGalleryMediaArticleRecordCount
	) {

		BCiGalleryDetailOTO galleryDetail = galleryFacade.getGalleryDetail(
				aGalleryId,
				aGalleryMediaId,
				aArticleId,
				aGalleryMediaRecordCount,
				aGalleryMediaArticleRecordCount);
		getJsonSerializer().fillConvertedBasicData(aModelMap, galleryDetail);
	}

	/**
	 * Reads the gallery media browse view
	 *
	 * @param aModelMap model map
	 * @param aGalleryId gallery id
	 * @param aStartIndex gallery start index
	 * @param aRecordCount gallery record count
	 */
	@RequestMapping(value = "/readGalleryMediaBrowseView" + EXTENSION_TYPE, method = { RequestMethod.POST, RequestMethod.GET })
	public void readGalleryMediaBrowseView(
			ModelMap aModelMap,
			@RequestParam(value = "galleryId") BCcDataId aGalleryId,
			@RequestParam(value = "startIndex", required = false) Integer aStartIndex,
			@RequestParam(value = "recordCount", required = false) Integer aRecordCount
	) {

		BCiGalleryMediaBrowseViewOTO galleryMediaBrowseView = galleryFacade.getGalleryMediaBrowseView(aGalleryId, aStartIndex, aRecordCount);
		getJsonSerializer().fillConvertedBasicData(aModelMap, galleryMediaBrowseView);
	}

	/**
	 * Reads the gallery search result browse view
	 *
	 * @param aModelMap model map
	 * @param aSearchPattern search pattern
	 * @param aStartIndex start index
	 * @param aRecordCount record count
	 */
	@RequestMapping(value = "/readGallerySearchResultBrowseView" + EXTENSION_TYPE, method = { RequestMethod.POST, RequestMethod.GET })
	public void readGalleryBrowseView(
			ModelMap aModelMap,
			@RequestParam(value = "searchQuery", required = false) String aSearchPattern,
			@RequestParam(value = "startIndex", required = false) Integer aStartIndex,
			@RequestParam(value = "recordCount", required = false) Integer aRecordCount) {

		BCiGalleryBrowseViewOTO galleryBrowseView = galleryFacade.getGallerySearchResultBrowseView(aSearchPattern, aStartIndex, aRecordCount);
		getJsonSerializer().fillConvertedBasicData(aModelMap, galleryBrowseView);
	}

	/**
	 * readGalleryModificationDataForNewGallery
	 *
	 * @param aModelMap model map
	 */
	@RequestMapping(value = "/readGalleryModificationDataForNewGallery" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readGalleryModificationDataForNewGallery(
			ModelMap aModelMap
	) {

		BCiGalleryModificationDataOTO galleryModificationDataOTO = galleryFacade.getGalleryModificationDataForNewGallery();

		getJsonSerializer().fillConvertedBasicData(aModelMap, galleryModificationDataOTO);

	}

	/**
	 * readGalleryModificationDataForNewGallery
	 *
	 * @param aModelMap model map
	 * @param aGalleryId gallery id
	 */
	@RequestMapping(value = "/getGalleryModificationData" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void getGalleryModificationData(
			ModelMap aModelMap,
			@RequestParam(value = "galleryId") BCcDataId aGalleryId
	) {

		BCiGalleryModificationDataOTO galleryModificationDataOTO = galleryFacade.getGalleryModificationData(aGalleryId);

		getJsonSerializer().fillConvertedBasicData(aModelMap, galleryModificationDataOTO);

	}

	/**
	 * createGallery
	 *
	 * @param aModelMap model map
	 * @param aNewGalleryITO new gallery ITO
	 */
	@RequestMapping(value = "/createGallery" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void createGallery(
			ModelMap aModelMap,
			BCcgdNewGalleryITO aNewGalleryITO
	) {
		galleryFacade.createGallery(aNewGalleryITO);
	}

	/**
	 * createGallery
	 *
	 * @param aModelMap model map
	 * @param aChangedGalleryITO gallery ID
	 */
	@RequestMapping(value = "/modifyGallery" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void modifyGallery(
			ModelMap aModelMap,
			@Valid BCcgdChangedGalleryITO aChangedGalleryITO
	) {
		galleryFacade.modifyGallery(aChangedGalleryITO);
	}

	/**
	 * createGallery
	 *
	 * @param aModelMap model map
	 * @param aGalleryId gallery id
	 * @param aImageList image list
	 */
	@RequestMapping(value = "/createGalleryMedia" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void createGalleryMedia(
			ModelMap aModelMap,
			@RequestParam(value = "galleryId") BCcDataId aGalleryId,
			@RequestParam(value = "imageList", required = false) List<BCcDataId> aImageList

	) {
		galleryFacade.createGalleryMedia(aGalleryId, aImageList);
	}

	/**
	 * Reads the article browse view
	 *
	 * @param aModelMap model map
	 * @param aGalleryMediaId gallery media ID
	 * @param aStartIndex start index
	 * @param aRecordCount record count
	 */
	@RequestMapping(value = "/readArticleBrowseView" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readArticleBrowseView(
			ModelMap aModelMap,
			@RequestParam(value = "galleryMediaId", required = false) BCcDataId aGalleryMediaId,
			@RequestParam(value = "startIndex", required = false) Integer aStartIndex,
			@RequestParam(value = "recordCount", required = false) Integer aRecordCount) {

		BCiGalleryMediaArticleBrowseViewOTO galleryMediaArticleBrowseViewOTO = galleryFacade.getGalleryMediaArticleBrowseView(
				aGalleryMediaId,
				aStartIndex,
				aRecordCount);
		getJsonSerializer().fillConvertedBasicDataList(aModelMap, galleryMediaArticleBrowseViewOTO);
	}

	/**
	 * Creates an article
	 *
	 * @param aModelMap model map
	 * @param aNewGalleryMediaArticleITO ITO
	 */
	@RequestMapping(value = "/createArticle" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void createArticle(ModelMap aModelMap, BCcgdNewGalleryMediaArticleITO aNewGalleryMediaArticleITO) {

		BCcDataId galleryMediaArticleId = galleryFacade.createGalleryMediaArticle(aNewGalleryMediaArticleITO);
		getJsonSerializer().fillConvertedIdentifier(aModelMap, galleryMediaArticleId);
	}

	/**
	 * Fetches a complaint email OTO
	 *
	 * @param aModelMap model map
	 * @param aGalleryMediaId gallery media ID
	 */
	@RequestMapping(value = "/readGalleryComplaintEmail" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readGalleryComplaintEmail(
			ModelMap aModelMap,
			@RequestParam(value = "galleryMediaId") BCcDataId aGalleryMediaId) {

		BCiContentComplaintEmailOTO contentComplaintEmailOTO = galleryFacade.getGalleryMediaComplaintEmail(aGalleryMediaId);

		getJsonSerializer().fillConvertedBasicData(aModelMap, contentComplaintEmailOTO);
	}

	/**
	 * "Likes" an article
	 *
	 * @param aModelMap model map
	 * @param aArticleId gallery media article ID
	 */
	@RequestMapping(value = "/likeArticle" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void likeArticle(ModelMap aModelMap, @RequestParam(value = "articleId") BCcDataId aArticleId) {

		Integer likeCount = galleryFacade.likeGalleryMediaArticle(aArticleId);
		getJsonSerializer().fillConvertedPrimitiveObject(aModelMap, "likeCount", likeCount);
	}
}