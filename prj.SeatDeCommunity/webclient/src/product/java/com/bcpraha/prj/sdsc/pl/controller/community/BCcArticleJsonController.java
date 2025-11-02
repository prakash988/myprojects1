package com.bcpraha.prj.sdsc.pl.controller.community;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.spring.web.controller.BCcAbstractJsonController;
import com.bcpraha.prj.sdsc.bl.common.community.BCnArticleContext;
import com.bcpraha.prj.sdsc.bl.facade.community.BCiForumFacade;
import com.bcpraha.prj.sdsc.bl.facade.community.BCiGalleryFacade;
import com.bcpraha.prj.sdsc.bl.facade.to.community.article.BCcgdChangedArticleITO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.article.BCiArticleItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.common.BCiContentComplaintEmailOTO;

/**
 * <p>
 * Title: {@link BCcArticleJsonController}
 * </p>
 * <p>
 * Description: Article JSON controller implementation.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author jan.milota
 * @version $Rev$
 * @date Nov 4, 2016 9:37:16 AM
 */
@Controller
@RequestMapping(value = "/article")
public class BCcArticleJsonController extends BCcAbstractJsonController {

	@Autowired
	private BCiForumFacade forumFacade;

	@Autowired
	private BCiGalleryFacade galleryFacade;

	/**
	 * Reads an article item
	 *
	 * @param aModelMap model map
	 * @param aArticleId article ID
	 * @param aArticleContext article context
	 */
	@RequestMapping(value = "/readArticleItem" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readArticleItem(
			ModelMap aModelMap,
			@RequestParam(value = "articleId") BCcDataId aArticleId,
			@RequestParam(value = "articleContext") BCnArticleContext aArticleContext) {

		BCiArticleItemOTO articleItemOTO;

		switch (aArticleContext) {
		case FORUM:
			articleItemOTO = forumFacade.getForumArticleItem(aArticleId);
			break;
		case GALLERY_MEDIA:
			articleItemOTO = galleryFacade.getGalleryMediaArticleItem(aArticleId);
			break;
		default:
			articleItemOTO = null;
		}

		getJsonSerializer().fillConvertedBasicData(aModelMap, articleItemOTO);
	}

	/**
	 * Deletes an article
	 *
	 * @param aModelMap model map
	 * @param aArticleId article ID
	 * @param aArticleContext article context
	 * @param aChangeTimestamp change timestamp
	 */
	@RequestMapping(value = "/deleteArticle" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void deleteArticle(
			ModelMap aModelMap,
			@RequestParam(value = "articleId") BCcDataId aArticleId,
			@RequestParam(value = "articleContext") BCnArticleContext aArticleContext,
			@RequestParam(value = "changeTimestamp") Long aChangeTimestamp) {

		switch (aArticleContext) {
		case FORUM:
			forumFacade.deleteForumArticle(aArticleId, aChangeTimestamp);
			break;
		case GALLERY_MEDIA:
			galleryFacade.deleteGalleryMediaArticle(aArticleId, aChangeTimestamp);
			break;
		default:
		}
	}

	/**
	 * Updates an article
	 *
	 * @param aModelMap model map
	 * @param aChangedArticleITO changed article ITO
	 * @param aArticleContext article context
	 */
	@RequestMapping(value = "/updateArticle" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void updateArticle(
			ModelMap aModelMap,
			BCcgdChangedArticleITO aChangedArticleITO,
			@RequestParam(value = "articleContext") BCnArticleContext aArticleContext) {

		switch (aArticleContext) {
		case FORUM:
			forumFacade.modifyForumArticle(aChangedArticleITO);
			break;
		case GALLERY_MEDIA:
			galleryFacade.modifyGalleryMediaArticle(aChangedArticleITO);
			break;
		default:
		}
	}

	/**
	 * "Likes" an article
	 *
	 * @param aModelMap model map
	 * @param aArticleId article ID
	 * @param aArticleContext article context
	 */
	@RequestMapping(value = "/likeArticle" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void likeArticle(
			ModelMap aModelMap,
			@RequestParam(value = "articleId") BCcDataId aArticleId,
			@RequestParam(value = "articleContext") BCnArticleContext aArticleContext) {

		Integer likeCount = null;

		switch (aArticleContext) {
		case FORUM:
			likeCount = forumFacade.likeForumArticle(aArticleId);
			break;
		case GALLERY_MEDIA:
			likeCount = galleryFacade.likeGalleryMediaArticle(aArticleId);
			break;
		default:
		}

		getJsonSerializer().fillConvertedPrimitiveObject(aModelMap, "likeCount", likeCount);
	}

	/**
	 * Fetches a complaint email OTO
	 *
	 * @param aModelMap model map
	 * @param aArticleId article ID
	 * @param aArticleContext article context
	 */
	@RequestMapping(value = "/readArticleComplaintEmail" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readForumArticleComplaintEmail(
			ModelMap aModelMap,
			@RequestParam(value = "articleId") BCcDataId aArticleId,
			@RequestParam(value = "articleContext") BCnArticleContext aArticleContext) {

		BCiContentComplaintEmailOTO contentComplaintEmailOTO = null;

		switch (aArticleContext) {
		case FORUM:
			contentComplaintEmailOTO = forumFacade.getForumArticleComplaintEmail(aArticleId);
			break;
		case GALLERY_MEDIA:
			contentComplaintEmailOTO = galleryFacade.getGalleryMediaArticleComplaintEmail(aArticleId);
			break;
		default:
		}

		getJsonSerializer().fillConvertedBasicData(aModelMap, contentComplaintEmailOTO);
	}

}
