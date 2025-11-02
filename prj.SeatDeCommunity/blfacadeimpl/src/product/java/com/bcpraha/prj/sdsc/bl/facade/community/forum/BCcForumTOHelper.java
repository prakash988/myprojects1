package com.bcpraha.prj.sdsc.bl.facade.community.forum;

import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.mail.BCiEmailConfigurationOTO;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdsc.bl.common.community.BCnArticleContext;
import com.bcpraha.prj.sdsc.bl.common.to.common.BCiRecordPositionInResultSetOTO;
import com.bcpraha.prj.sdsc.bl.common.to.community.forum.BCigdForumArticleComplaintMailDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.common.BCcCommonTOHelper;
import com.bcpraha.prj.sdsc.bl.facade.community.article.BCcArticleTOHelper;
import com.bcpraha.prj.sdsc.bl.facade.to.community.common.BCiVisibilityOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.common.BCigdVisibilityOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCcgdForumCategoryInfoOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCcgdForumInfoOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCiForumArticleBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCiForumArticleComplaintEmailOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCiForumArticleInfoOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCiForumArticleItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCiForumArticleSearchResultItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCiForumBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCiForumCategoryBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCiForumCategoryContextDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCiForumCategoryDetailOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCiForumCategoryInfoOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCiForumCategoryItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCiForumCategoryViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCiForumContextDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCiForumInfoOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCiForumItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCiForumTopicBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCiForumTopicContextDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCiForumTopicDetailOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCiForumTopicInfoOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCiForumTopicItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCiForumTopicViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCiForumViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCigdFavouriteForumTopicBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCigdForumArticleBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCigdForumArticleComplaintEmailOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCigdForumArticleInfoOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCigdForumArticleItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCigdForumArticleSearchResultBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCigdForumArticleSearchResultItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCigdForumBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCigdForumCategoryBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCigdForumCategoryContextDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCigdForumCategoryDetailOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCigdForumCategoryInfoOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCigdForumCategoryItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCigdForumCategoryViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCigdForumContextDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCigdForumDetailOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCigdForumInfoOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCigdForumItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCigdForumTopicBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCigdForumTopicContextDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCigdForumTopicDetailOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCigdForumTopicInfoOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCigdForumTopicItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCigdForumTopicViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCigdForumViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.member.BCiMemberExtendedInfoOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.member.BCiMemberInfoOTO;
import com.bcpraha.prj.sdsc.dal.eo.community.article.BCcArticleEO;
import com.bcpraha.prj.sdsc.dal.eo.community.forum.BCcForumCategoryEO;
import com.bcpraha.prj.sdsc.dal.eo.community.forum.BCcForumEO;
import com.bcpraha.prj.sdsc.dal.eo.community.forum.BCcForumTopicArticleEO;
import com.bcpraha.prj.sdsc.dal.eo.community.forum.BCcForumTopicEO;
import com.bcpraha.prj.sdsc.dal.eo.community.forum.BCcForumTopicSettingEO;
import com.bcpraha.prj.sdsc.dal.eo.community.member.BCcMemberEO;

/**
 * <p>
 * Title: {@link BCcForumTOHelper}
 * </p>
 * <p>
 * Description: Forum TO helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 1502 $
 * @date 17.10.2016 21:46:50
 */
@Service
public class BCcForumTOHelper extends BCcCommonTOHelper {

	@Autowired
	private BCcArticleTOHelper articleTOHelper;

	/**
	 * Fills {@link BCiForumArticleInfoOTO}
	 *
	 * @param aForumArticleInfoTO OTO to fill
	 * @param aForumTopicArticleEO the forum topic article EO
	 * @param aAuthorOTO the author
	 * @return Filled OTO
	 */
	public BCigdForumArticleInfoOTO fillForumArticleInfoOTO(
			BCigdForumArticleInfoOTO aForumArticleInfoTO,
			BCcForumTopicArticleEO aForumTopicArticleEO,
			BCiMemberInfoOTO aAuthorOTO) {

		BCcArticleEO articleEO = aForumTopicArticleEO.getArticle();
		BCcForumTopicEO forumTopicEO = aForumTopicArticleEO.getForumTopic();

		articleTOHelper.fillArticleInfoOTO(aForumArticleInfoTO, articleEO, BCnArticleContext.FORUM, aAuthorOTO);

		aForumArticleInfoTO.setForumTopicId(forumTopicEO.getForumTopicId());

		return aForumArticleInfoTO;
	}

	/**
	 * Fills {@link BCiForumTopicInfoOTO}
	 *
	 * @param aForumTopicInfoOTO OTO to fill
	 * @param aForumTopicEO the forum topic EO
	 * @return Filled OTO
	 */
	public BCigdForumTopicInfoOTO fillForumTopicInfoOTO(
			BCigdForumTopicInfoOTO aForumTopicInfoOTO,
			BCcForumTopicEO aForumTopicEO) {

		boolean visible = aForumTopicEO.isVisible();
		if (visible) {
			Date visibleSince = aForumTopicEO.getVisibleSince();
			if (visibleSince != null) {
				visible = visibleSince.after(BCsDateTimeUtils.createCurrentDate());
			}
		}

		aForumTopicInfoOTO.setForumTopicId(aForumTopicEO.getForumTopicId());
		aForumTopicInfoOTO.setForumTopicName(aForumTopicEO.getForumTopicName());
		aForumTopicInfoOTO.setActive(aForumTopicEO.isActive());
		aForumTopicInfoOTO.setVisible(visible);
		aForumTopicInfoOTO.setPinned(aForumTopicEO.isPinned());

		return aForumTopicInfoOTO;
	}

	/**
	 * Fills {@link BCiVisibilityOTO}
	 *
	 * @param aVisibilityOTO OTO to fill
	 * @param aForumTopicEO the forum topic EO
	 * @return Filled OTO
	 */
	public BCigdVisibilityOTO fillForumTopicVisibilityOTO(
			BCigdVisibilityOTO aVisibilityOTO,
			BCcForumTopicEO aForumTopicEO) {

		aVisibilityOTO.setDataId(aForumTopicEO.getForumTopicId());
		aVisibilityOTO.setVisible(aForumTopicEO.isVisible());
		aVisibilityOTO.setVisibleSince(aForumTopicEO.getVisibleSince());
		aVisibilityOTO.setChangeTimestamp(aForumTopicEO.getChangeTimestamp());

		return aVisibilityOTO;
	}

	/**
	 * Fills {@link BCiForumCategoryInfoOTO}
	 *
	 * @param aForumCategoryInfoOTO OTO to fill
	 * @param aForumCategoryEO the forum category EO
	 * @return Filled OTO
	 */
	public BCigdForumCategoryInfoOTO fillForumCategoryInfoOTO(
			BCigdForumCategoryInfoOTO aForumCategoryInfoOTO,
			BCcForumCategoryEO aForumCategoryEO) {

		aForumCategoryInfoOTO.setForumCategoryId(aForumCategoryEO.getForumCategoryId());
		aForumCategoryInfoOTO.setForumCategoryName(aForumCategoryEO.getForumCategoryName());
		aForumCategoryInfoOTO.setActive(aForumCategoryEO.isActive());
		aForumCategoryInfoOTO.setVisible(aForumCategoryEO.isVisible());
		aForumCategoryInfoOTO.setPinned(aForumCategoryEO.isPinned());

		return aForumCategoryInfoOTO;
	}

	/**
	 * Fills {@link BCiForumInfoOTO}
	 *
	 * @param aForumInfoOTO OTO to fill
	 * @param aForumEO the forum EO
	 * @return Filled OTO
	 */
	public BCigdForumInfoOTO fillForumInfoOTO(
			BCigdForumInfoOTO aForumInfoOTO,
			BCcForumEO aForumEO) {

		aForumInfoOTO.setForumId(aForumEO.getForumId());
		aForumInfoOTO.setForumName(aForumEO.getForumName());
		aForumInfoOTO.setActive(aForumEO.isActive());
		aForumInfoOTO.setVisible(aForumEO.isVisible());

		return aForumInfoOTO;
	}

	/**
	 * Fills {@link BCiForumArticleItemOTO}
	 *
	 * @param aForumArticleItemOTO OTO to fill
	 * @param aForumTopicArticleEO the forum topic article EO
	 * @param aAuthorOTO the author
	 * @param aForumArticleCreationPermissionLevel the permission level
	 * @param aForumArticleModificationPermissionLevel the permission level
	 * @param aForumArticleDeletionPermissionLevel the permission level
	 * @param aForumArticleLikingPermissionLevel the permission level
	 * @return Filled OTO
	 */
	public BCigdForumArticleItemOTO fillForumArticleItemOTO(
			BCigdForumArticleItemOTO aForumArticleItemOTO,
			BCcForumTopicArticleEO aForumTopicArticleEO,
			BCiMemberExtendedInfoOTO aAuthorOTO,
			BCnPermissionLevel aForumArticleCreationPermissionLevel,
			BCnPermissionLevel aForumArticleModificationPermissionLevel,
			BCnPermissionLevel aForumArticleDeletionPermissionLevel,
			BCnPermissionLevel aForumArticleLikingPermissionLevel) {

		BCcArticleEO articleEO = aForumTopicArticleEO.getArticle();
		BCcForumTopicEO forumTopicEO = aForumTopicArticleEO.getForumTopic();

		articleTOHelper.fillArticleItemOTO(
				aForumArticleItemOTO,
				articleEO,
				BCnArticleContext.FORUM,
				aAuthorOTO,
				aForumArticleModificationPermissionLevel,
				aForumArticleDeletionPermissionLevel,
				aForumArticleLikingPermissionLevel);

		aForumArticleItemOTO.setForumTopicId(forumTopicEO.getForumTopicId());

		aForumArticleItemOTO.setArticleCreationPermissionLevel(aForumArticleCreationPermissionLevel);

		return aForumArticleItemOTO;
	}

	/**
	 * Fills {@link BCiForumTopicItemOTO}
	 *
	 * @param aForumTopicItemOTO OTO to fill
	 * @param aForumTopicEO the forum topic EO
	 * @param aForumTopicSettingEO the forum topic setting EO
	 * @param aArticleCount the number of articles
	 * @param aVisitCount the number of visits
	 * @param aAuthorOTO the author of the topic
	 * @param aLastForumArticleInfoOTO the last forum article info
	 * @param aForumTopicFavouriteFlagTogglingPermissionLevel the permission level
	 * @param aForumTopicNotificationTogglingPermissionLevel the permission level
	 * @return Filled OTO
	 */
	public BCigdForumTopicItemOTO fillForumTopicItemOTO(
			BCigdForumTopicItemOTO aForumTopicItemOTO,
			BCcForumTopicEO aForumTopicEO,
			BCcForumTopicSettingEO aForumTopicSettingEO,
			Integer aArticleCount,
			Integer aVisitCount,
			BCiMemberInfoOTO aAuthorOTO,
			BCiForumArticleInfoOTO aLastForumArticleInfoOTO,
			BCnPermissionLevel aForumTopicFavouriteFlagTogglingPermissionLevel,
			BCnPermissionLevel aForumTopicNotificationTogglingPermissionLevel) {

		fillForumTopicInfoOTO(aForumTopicItemOTO, aForumTopicEO);

		BCcForumCategoryEO forumCategoryEO = aForumTopicEO.getForumCategory();
		BCcForumEO forumEO = forumCategoryEO.getForum();

		BCiForumInfoOTO forumInfoOTO = fillForumInfoOTO(new BCcgdForumInfoOTO(), forumEO);
		BCiForumCategoryInfoOTO forumCategoryInfoOTO = fillForumCategoryInfoOTO(new BCcgdForumCategoryInfoOTO(), forumCategoryEO);

		aForumTopicItemOTO.setForum(forumInfoOTO);
		aForumTopicItemOTO.setForumCategory(forumCategoryInfoOTO);
		aForumTopicItemOTO.setArticleCount(aArticleCount);
		aForumTopicItemOTO.setVisitCount(aVisitCount);
		aForumTopicItemOTO.setAuthor(aAuthorOTO);
		aForumTopicItemOTO.setLastArticle(aLastForumArticleInfoOTO);
		aForumTopicItemOTO.setFavourite(aForumTopicSettingEO != null && aForumTopicSettingEO.isFavourite());
		aForumTopicItemOTO.setNotified(aForumTopicSettingEO != null && aForumTopicSettingEO.isNotified());

		aForumTopicItemOTO.setForumTopicFavouriteFlagTogglingPermissionLevel(aForumTopicFavouriteFlagTogglingPermissionLevel);
		aForumTopicItemOTO.setForumTopicNotificationTogglingPermissionLevel(aForumTopicNotificationTogglingPermissionLevel);

		return aForumTopicItemOTO;
	}

	/**
	 * Fills {@link BCiForumCategoryItemOTO}
	 *
	 * @param aForumCategoryItemOTO OTO to fill
	 * @param aForumCategoryEO the forum category EO
	 * @param aTopicCount the number of topics
	 * @param aArticleCount the number of articles
	 * @param aLastForumArticleInfoOTO the last article
	 * @return Filled OTO
	 */
	public BCigdForumCategoryItemOTO fillForumCategoryItemOTO(
			BCigdForumCategoryItemOTO aForumCategoryItemOTO,
			BCcForumCategoryEO aForumCategoryEO,
			Integer aTopicCount,
			Integer aArticleCount,
			BCiForumArticleInfoOTO aLastForumArticleInfoOTO) {

		fillForumCategoryInfoOTO(aForumCategoryItemOTO, aForumCategoryEO);

		aForumCategoryItemOTO.setTopicCount(aTopicCount);
		aForumCategoryItemOTO.setArticleCount(aArticleCount);
		aForumCategoryItemOTO.setLastArticle(aLastForumArticleInfoOTO);

		return aForumCategoryItemOTO;
	}

	/**
	 * Fills {@link BCiForumItemOTO}
	 *
	 * @param aForumItemOTO OTO to fill
	 * @param aForumEO the forum EO
	 * @param aForumCategoryList the list of forum categories
	 * @param aForumCategoryCreationPermissionLevel the permission level
	 * @param aForumDeletionPermissionLevel the permission level
	 * @param aForumActivityTogglingPermissionLevel the permission level
	 * @param aForumVisibilityTogglingPermissionLevel the permission level
	 * @return Filled OTO
	 */
	public BCigdForumItemOTO fillForumItemOTO(
			BCigdForumItemOTO aForumItemOTO,
			BCcForumEO aForumEO,
			List<BCiForumCategoryItemOTO> aForumCategoryList,
			BCnPermissionLevel aForumCategoryCreationPermissionLevel,
			BCnPermissionLevel aForumDeletionPermissionLevel,
			BCnPermissionLevel aForumActivityTogglingPermissionLevel,
			BCnPermissionLevel aForumVisibilityTogglingPermissionLevel) {

		fillForumInfoOTO(aForumItemOTO, aForumEO);
		aForumItemOTO.setChangeTimestamp(aForumEO.getChangeTimestamp());

		aForumItemOTO.setForumCategoryList(aForumCategoryList);

		aForumItemOTO.setForumCategoryCreationPermissionLevel(aForumCategoryCreationPermissionLevel);
		aForumItemOTO.setForumDeletionPermissionLevel(aForumDeletionPermissionLevel);
		aForumItemOTO.setForumActivityTogglingPermissionLevel(aForumActivityTogglingPermissionLevel);
		aForumItemOTO.setForumVisibilityTogglingPermissionLevel(aForumVisibilityTogglingPermissionLevel);

		return aForumItemOTO;
	}

	/**
	 * Fills {@link BCiForumArticleBrowseViewOTO}
	 *
	 * @param aForumArticleBrowseViewOTO OTO to fill
	 * @param aForumArticleList the list of forum article items
	 * @param aArticleCount the number of forum articles
	 * @return Filled OTO
	 */
	public BCigdForumArticleBrowseViewOTO fillForumArticleBrowseViewOTO(
			BCigdForumArticleBrowseViewOTO aForumArticleBrowseViewOTO,
			List<BCiForumArticleItemOTO> aForumArticleList,
			Long aArticleCount) {

		aForumArticleBrowseViewOTO.setData(aForumArticleList);
		aForumArticleBrowseViewOTO.setTotalCount(aArticleCount);

		return aForumArticleBrowseViewOTO;
	}

	/**
	 * Fills {@link BCiForumTopicBrowseViewOTO}
	 *
	 * @param aForumTopicBrowseViewOTO TO to fill
	 * @param aDataList data list
	 * @param aTotalCount total count
	 * @return Filled TO
	 */
	public BCigdForumTopicBrowseViewOTO fillForumTopicBrowseViewOTO(
			BCigdForumTopicBrowseViewOTO aForumTopicBrowseViewOTO,
			List<BCiForumTopicItemOTO> aDataList,
			Long aTotalCount) {

		fillBaseDataList(aForumTopicBrowseViewOTO, aDataList, aTotalCount);

		return aForumTopicBrowseViewOTO;
	}

	/**
	 * Fills {@link BCiForumTopicContextDataOTO}
	 *
	 * @param aForumTopicContextDataOTO TO to fill
	 * @param aForumTopicEO forum topic EO
	 * @param aForumTopicArticleEO forum topic article EO
	 * @return filled TO
	 */
	public BCigdForumTopicContextDataOTO fillForumTopicContextDataOTO(
			BCigdForumTopicContextDataOTO aForumTopicContextDataOTO,
			BCcForumTopicEO aForumTopicEO,
			BCcForumTopicArticleEO aForumTopicArticleEO) {

		aForumTopicContextDataOTO.setForumTopicId(aForumTopicEO.getForumTopicId());
		aForumTopicContextDataOTO.setArticleId(aForumTopicArticleEO != null ? aForumTopicArticleEO.getArticle().getArticleId() : null);

		return aForumTopicContextDataOTO;
	}

	/**
	 * Fills {@link BCiForumTopicDetailOTO}
	 *
	 * @param aForumTopicDetailOTO OTO to fill
	 * @param aForumTopicEO the forum topic EO
	 * @param aForumTopicSettingEO the forum topic setting EO
	 * @param aArticleRecordPositionOTO the article record position
	 * @param aForumArticleCreationPermissionLevel the permission level
	 * @param aForumTopicDeletionPermissionLevel the permission level
	 * @param aForumTopicActivityTogglingPermissionLevel the permission level
	 * @param aForumTopicVisibilityTogglingPermissionLevel the permission level
	 * @param aForumTopicPinTogglingPermissionLevel the permission level
	 * @param aForumTopicFavouriteFlagTogglingPermissionLevel the permission level
	 * @param aForumTopicNotificationTogglingPermissionLevel the permission level
	 * @return Filled OTO
	 */
	public BCigdForumTopicDetailOTO fillForumTopicDetailOTO(
			BCigdForumTopicDetailOTO aForumTopicDetailOTO,
			BCcForumTopicEO aForumTopicEO,
			BCcForumTopicSettingEO aForumTopicSettingEO,
			BCiRecordPositionInResultSetOTO aArticleRecordPositionOTO,
			BCnPermissionLevel aForumArticleCreationPermissionLevel,
			BCnPermissionLevel aForumTopicDeletionPermissionLevel,
			BCnPermissionLevel aForumTopicActivityTogglingPermissionLevel,
			BCnPermissionLevel aForumTopicVisibilityTogglingPermissionLevel,
			BCnPermissionLevel aForumTopicPinTogglingPermissionLevel,
			BCnPermissionLevel aForumTopicFavouriteFlagTogglingPermissionLevel,
			BCnPermissionLevel aForumTopicNotificationTogglingPermissionLevel) {

		fillForumTopicInfoOTO(aForumTopicDetailOTO, aForumTopicEO);

		BCcForumCategoryEO forumCategoryEO = aForumTopicEO.getForumCategory();
		BCcForumEO forumEO = forumCategoryEO.getForum();

		BCiForumInfoOTO forumInfoOTO = fillForumInfoOTO(new BCcgdForumInfoOTO(), forumEO);
		BCiForumCategoryInfoOTO forumCategoryInfoOTO = fillForumCategoryInfoOTO(new BCcgdForumCategoryInfoOTO(), forumCategoryEO);

		aForumTopicDetailOTO.setForum(forumInfoOTO);
		aForumTopicDetailOTO.setForumCategory(forumCategoryInfoOTO);
		aForumTopicDetailOTO.setFavourite(aForumTopicSettingEO != null && aForumTopicSettingEO.isFavourite());
		aForumTopicDetailOTO.setNotified(aForumTopicSettingEO != null && aForumTopicSettingEO.isNotified());

		aForumTopicDetailOTO.setChangeTimestamp(aForumTopicEO.getChangeTimestamp());

		aForumTopicDetailOTO.setArticleRecordPosition(aArticleRecordPositionOTO);

		aForumTopicDetailOTO.setForumArticleCreationPermissionLevel(aForumArticleCreationPermissionLevel);
		aForumTopicDetailOTO.setForumTopicDeletionPermissionLevel(aForumTopicDeletionPermissionLevel);
		aForumTopicDetailOTO.setForumTopicActivityTogglingPermissionLevel(aForumTopicActivityTogglingPermissionLevel);
		aForumTopicDetailOTO.setForumTopicVisibilityTogglingPermissionLevel(aForumTopicVisibilityTogglingPermissionLevel);
		aForumTopicDetailOTO.setForumTopicPinTogglingPermissionLevel(aForumTopicPinTogglingPermissionLevel);
		aForumTopicDetailOTO.setForumTopicFavouriteFlagTogglingPermissionLevel(aForumTopicFavouriteFlagTogglingPermissionLevel);
		aForumTopicDetailOTO.setForumTopicNotificationTogglingPermissionLevel(aForumTopicNotificationTogglingPermissionLevel);

		return aForumTopicDetailOTO;
	}

	/**
	 * Fills {@link BCiForumTopicViewOTO}
	 *
	 * @param aForumTopicViewOTO OTO to fill
	 * @param aForumTopicEO the forum topic EO
	 * @param aForumTopicSettingEO the forum topic setting EO
	 * @param aArticleRecordPositionOTO the article record position
	 * @param aForumArticleCreationPermissionLevel the permission level
	 * @param aForumTopicDeletionPermissionLevel the permission level
	 * @param aForumTopicActivityTogglingPermissionLevel the permission level
	 * @param aForumTopicVisibilityTogglingPermissionLevel the permission level
	 * @param aForumTopicPinTogglingPermissionLevel the permission level
	 * @param aForumTopicFavouriteFlagTogglingPermissionLevel the permission level
	 * @param aForumTopicNotificationTogglingPermissionLevel the permission level
	 * @return Filled OTO
	 */
	public BCigdForumTopicViewOTO fillForumTopicViewOTO(
			BCigdForumTopicViewOTO aForumTopicViewOTO,
			BCcForumTopicEO aForumTopicEO,
			BCcForumTopicSettingEO aForumTopicSettingEO,
			BCiRecordPositionInResultSetOTO aArticleRecordPositionOTO,
			BCnPermissionLevel aForumArticleCreationPermissionLevel,
			BCnPermissionLevel aForumTopicDeletionPermissionLevel,
			BCnPermissionLevel aForumTopicActivityTogglingPermissionLevel,
			BCnPermissionLevel aForumTopicVisibilityTogglingPermissionLevel,
			BCnPermissionLevel aForumTopicPinTogglingPermissionLevel,
			BCnPermissionLevel aForumTopicFavouriteFlagTogglingPermissionLevel,
			BCnPermissionLevel aForumTopicNotificationTogglingPermissionLevel) {

		fillForumTopicInfoOTO(aForumTopicViewOTO, aForumTopicEO);

		BCcForumCategoryEO forumCategoryEO = aForumTopicEO.getForumCategory();
		BCcForumEO forumEO = forumCategoryEO.getForum();

		BCiForumInfoOTO forumInfoOTO = fillForumInfoOTO(new BCcgdForumInfoOTO(), forumEO);
		BCiForumCategoryInfoOTO forumCategoryInfoOTO = fillForumCategoryInfoOTO(new BCcgdForumCategoryInfoOTO(), forumCategoryEO);

		aForumTopicViewOTO.setForum(forumInfoOTO);
		aForumTopicViewOTO.setForumCategory(forumCategoryInfoOTO);
		aForumTopicViewOTO.setFavourite(aForumTopicSettingEO != null && aForumTopicSettingEO.isFavourite());
		aForumTopicViewOTO.setNotified(aForumTopicSettingEO != null && aForumTopicSettingEO.isNotified());

		aForumTopicViewOTO.setChangeTimestamp(aForumTopicEO.getChangeTimestamp());

		aForumTopicViewOTO.setArticleRecordPosition(aArticleRecordPositionOTO);

		aForumTopicViewOTO.setForumArticleCreationPermissionLevel(aForumArticleCreationPermissionLevel);
		aForumTopicViewOTO.setForumTopicDeletionPermissionLevel(aForumTopicDeletionPermissionLevel);
		aForumTopicViewOTO.setForumTopicActivityTogglingPermissionLevel(aForumTopicActivityTogglingPermissionLevel);
		aForumTopicViewOTO.setForumTopicVisibilityTogglingPermissionLevel(aForumTopicVisibilityTogglingPermissionLevel);
		aForumTopicViewOTO.setForumTopicPinTogglingPermissionLevel(aForumTopicPinTogglingPermissionLevel);
		aForumTopicViewOTO.setForumTopicFavouriteFlagTogglingPermissionLevel(aForumTopicFavouriteFlagTogglingPermissionLevel);
		aForumTopicViewOTO.setForumTopicNotificationTogglingPermissionLevel(aForumTopicNotificationTogglingPermissionLevel);

		return aForumTopicViewOTO;
	}

	/**
	 * Fills {@link BCiForumCategoryViewOTO}
	 *
	 * @param aForumCategoryViewOTO OTO to fill
	 * @param aForumCategoryEO the forum category EO
	 * @param aForumTopicList the list of forum topics
	 * @param aForumTopicCreationPermissionLevel the permission level
	 * @param aForumCategoryDeletionPermissionLevel the permission level
	 * @param aForumCategoryActivityTogglingPermissionLevel the permission level
	 * @param aForumCategoryVisibilityTogglingPermissionLevel the permission level
	 * @param aForumCategoryPinTogglingPermissionLevel the permission level
	 * @return Filled OTO
	 */
	public BCigdForumCategoryViewOTO fillForumCategoryViewOTO(
			BCigdForumCategoryViewOTO aForumCategoryViewOTO,
			BCcForumCategoryEO aForumCategoryEO,
			List<BCiForumTopicItemOTO> aForumTopicList,
			BCnPermissionLevel aForumTopicCreationPermissionLevel,
			BCnPermissionLevel aForumCategoryDeletionPermissionLevel,
			BCnPermissionLevel aForumCategoryActivityTogglingPermissionLevel,
			BCnPermissionLevel aForumCategoryVisibilityTogglingPermissionLevel,
			BCnPermissionLevel aForumCategoryPinTogglingPermissionLevel) {

		fillForumCategoryInfoOTO(aForumCategoryViewOTO, aForumCategoryEO);

		BCcForumEO forumEO = aForumCategoryEO.getForum();

		BCiForumInfoOTO forumInfoOTO = fillForumInfoOTO(new BCcgdForumInfoOTO(), forumEO);

		aForumCategoryViewOTO.setForum(forumInfoOTO);
		aForumCategoryViewOTO.setForumTopicList(aForumTopicList);

		aForumCategoryViewOTO.setChangeTimestamp(aForumCategoryEO.getChangeTimestamp());

		aForumCategoryViewOTO.setForumTopicCreationPermissionLevel(aForumTopicCreationPermissionLevel);
		aForumCategoryViewOTO.setForumCategoryDeletionPermissionLevel(aForumCategoryDeletionPermissionLevel);
		aForumCategoryViewOTO.setForumCategoryActivityTogglingPermissionLevel(aForumCategoryActivityTogglingPermissionLevel);
		aForumCategoryViewOTO.setForumCategoryVisibilityTogglingPermissionLevel(aForumCategoryVisibilityTogglingPermissionLevel);
		aForumCategoryViewOTO.setForumCategoryPinTogglingPermissionLevel(aForumCategoryPinTogglingPermissionLevel);

		return aForumCategoryViewOTO;
	}

	/**
	 * Fills {@link BCiForumCategoryBrowseViewOTO}
	 *
	 * @param aForumCategoryBrowseViewOTO TO to fill
	 * @param aDataList data list
	 * @param aTotalCount count
	 * @return Filled TO
	 */
	public BCigdForumCategoryBrowseViewOTO fillForumCategoryBrowseViewOTO(
			BCigdForumCategoryBrowseViewOTO aForumCategoryBrowseViewOTO,
			List<BCiForumCategoryItemOTO> aDataList,
			Long aTotalCount) {
		fillBaseDataList(aForumCategoryBrowseViewOTO, aDataList, aTotalCount);
		return aForumCategoryBrowseViewOTO;
	}

	/**
	 * Fills {@link BCiForumCategoryContextDataOTO}
	 *
	 * @param aForumCategoryContextDataOTO TO to fill
	 * @param aForumCategoryEO forum category EO
	 * @return filled TO
	 */
	public BCigdForumCategoryContextDataOTO fillForumCategoryContextDataOTO(
			BCigdForumCategoryContextDataOTO aForumCategoryContextDataOTO,
			BCcForumCategoryEO aForumCategoryEO) {

		aForumCategoryContextDataOTO.setForumCategoryId(aForumCategoryEO.getForumCategoryId());

		return aForumCategoryContextDataOTO;
	}

	/**
	 * Fills {@link BCiForumCategoryDetailOTO}
	 *
	 * @param aForumCategoryDetailOTO OTO to fill
	 * @param aForumCategoryEO the forum category EO
	 * @param aForumTopicCreationPermissionLevel the permission level
	 * @param aForumCategoryDeletionPermissionLevel the permission level
	 * @param aForumCategoryActivityTogglingPermissionLevel the permission level
	 * @param aForumCategoryVisibilityTogglingPermissionLevel the permission level
	 * @param aForumCategoryPinTogglingPermissionLevel the permission level
	 * @return Filled OTO
	 */
	public BCigdForumCategoryDetailOTO fillForumCategoryDetailOTO(
			BCigdForumCategoryDetailOTO aForumCategoryDetailOTO,
			BCcForumCategoryEO aForumCategoryEO,
			BCnPermissionLevel aForumTopicCreationPermissionLevel,
			BCnPermissionLevel aForumCategoryDeletionPermissionLevel,
			BCnPermissionLevel aForumCategoryActivityTogglingPermissionLevel,
			BCnPermissionLevel aForumCategoryVisibilityTogglingPermissionLevel,
			BCnPermissionLevel aForumCategoryPinTogglingPermissionLevel) {

		fillForumCategoryInfoOTO(aForumCategoryDetailOTO, aForumCategoryEO);

		BCcForumEO forumEO = aForumCategoryEO.getForum();

		BCiForumInfoOTO forumInfoOTO = fillForumInfoOTO(new BCcgdForumInfoOTO(), forumEO);
		aForumCategoryDetailOTO.setForum(forumInfoOTO);

		aForumCategoryDetailOTO.setChangeTimestamp(aForumCategoryEO.getChangeTimestamp());

		aForumCategoryDetailOTO.setForumTopicCreationPermissionLevel(aForumTopicCreationPermissionLevel);
		aForumCategoryDetailOTO.setForumCategoryDeletionPermissionLevel(aForumCategoryDeletionPermissionLevel);
		aForumCategoryDetailOTO.setForumCategoryActivityTogglingPermissionLevel(aForumCategoryActivityTogglingPermissionLevel);
		aForumCategoryDetailOTO.setForumCategoryVisibilityTogglingPermissionLevel(aForumCategoryVisibilityTogglingPermissionLevel);
		aForumCategoryDetailOTO.setForumCategoryPinTogglingPermissionLevel(aForumCategoryPinTogglingPermissionLevel);

		return aForumCategoryDetailOTO;
	}

	/**
	 * Fills Favourite forum topic browse view OTO
	 *
	 * @param aFavouriteForumTopicBrowseViewOTO TO to fill
	 * @param aDataList data list
	 * @param aTotalCount total count
	 * @return Filled TO
	 */
	public BCigdFavouriteForumTopicBrowseViewOTO fillFavouriteForumTopicBrowseViewOTO(
			BCigdFavouriteForumTopicBrowseViewOTO aFavouriteForumTopicBrowseViewOTO,
			List<BCiForumTopicItemOTO> aDataList,
			Long aTotalCount) {

		fillBaseDataList(aFavouriteForumTopicBrowseViewOTO, aDataList, aTotalCount);

		return aFavouriteForumTopicBrowseViewOTO;
	}

	/**
	 * Fills {@link BCiForumViewOTO}
	 *
	 * @param aForumViewOTO OTO to fill
	 * @param aFavouriteForumTopicList the list of favourite topic items
	 * @param aForumList the list of forum items
	 * @param aForumCreationPermissionLevel the permission level
	 * @param aForumListOrderingPermissionLevel the permission level
	 * @return Filled OTO
	 */
	public BCigdForumViewOTO fillForumViewOTO(
			BCigdForumViewOTO aForumViewOTO,
			List<BCiForumTopicItemOTO> aFavouriteForumTopicList,
			List<BCiForumItemOTO> aForumList,
			BCnPermissionLevel aForumCreationPermissionLevel,
			BCnPermissionLevel aForumListOrderingPermissionLevel) {

		aForumViewOTO.setFavouriteForumTopicList(aFavouriteForumTopicList);
		aForumViewOTO.setForumList(aForumList);

		aForumViewOTO.setForumCreationPermissionLevel(aForumCreationPermissionLevel);
		aForumViewOTO.setForumListOrderingPermisssionLevel(aForumListOrderingPermissionLevel);

		return aForumViewOTO;
	}

	/**
	 * Fills {@link BCiForumBrowseViewOTO}
	 *
	 * @param aForumBrowseViewOTO forum browse view OTO
	 * @param aDataList data list
	 * @param aTotalCount total count
	 * @param aForumCreationPermissionLevel permission level
	 * @param aForumTopicCreationLevel permission level
	 * @param aForumListOrderingPermissionLevel permission level
	 * @return Filled TO
	 */
	public BCigdForumBrowseViewOTO fillForumBrowseViewOTO(
			BCigdForumBrowseViewOTO aForumBrowseViewOTO,
			List<BCiForumItemOTO> aDataList,
			Long aTotalCount,
			BCnPermissionLevel aForumCreationPermissionLevel,
			BCnPermissionLevel aForumTopicCreationLevel,
			BCnPermissionLevel aForumListOrderingPermissionLevel) {

		fillBaseDataList(aForumBrowseViewOTO, aDataList, aTotalCount);

		aForumBrowseViewOTO.setForumCreationPermissionLevel(aForumCreationPermissionLevel);
		aForumBrowseViewOTO.setForumTopicCreationPermissionLevel(aForumTopicCreationLevel);
		aForumBrowseViewOTO.setForumListOrderingPermissionLevel(aForumListOrderingPermissionLevel);

		return aForumBrowseViewOTO;
	}

	/**
	 * Fills {@link BCiForumContextDataOTO}
	 *
	 * @param aForumContextDataOTO TO to fill
	 * @param aForumEO forum EO
	 * @return filled TO
	 */
	public BCigdForumContextDataOTO fillForumContextDataOTO(BCigdForumContextDataOTO aForumContextDataOTO, BCcForumEO aForumEO) {
		aForumContextDataOTO.setForumId(aForumEO.getForumId());
		return aForumContextDataOTO;
	}

	/**
	 * Fills {@link BCiForumItemOTO}
	 *
	 * @param aForumDetailOTO OTO to fill
	 * @param aForumEO the forum EO
	 * @param aForumCategoryCreationPermissionLevel the permission level
	 * @param aForumTopicCreationPermissionLevel the permission level
	 * @param aForumDeletionPermissionLevel the permission level
	 * @param aForumActivityTogglingPermissionLevel the permission level
	 * @param aForumVisibilityTogglingPermissionLevel the permission level
	 * @return Filled OTO
	 */
	public BCigdForumDetailOTO fillForumDetailOTO(
			BCigdForumDetailOTO aForumDetailOTO,
			BCcForumEO aForumEO,
			BCnPermissionLevel aForumCategoryCreationPermissionLevel,
			BCnPermissionLevel aForumTopicCreationPermissionLevel,
			BCnPermissionLevel aForumDeletionPermissionLevel,
			BCnPermissionLevel aForumActivityTogglingPermissionLevel,
			BCnPermissionLevel aForumVisibilityTogglingPermissionLevel) {

		fillForumInfoOTO(aForumDetailOTO, aForumEO);
		aForumDetailOTO.setChangeTimestamp(aForumEO.getChangeTimestamp());

		aForumDetailOTO.setForumCategoryCreationPermissionLevel(aForumCategoryCreationPermissionLevel);
		aForumDetailOTO.setForumTopicCreationPermissionLevel(aForumTopicCreationPermissionLevel);
		aForumDetailOTO.setForumDeletionPermissionLevel(aForumDeletionPermissionLevel);
		aForumDetailOTO.setForumActivityTogglingPermissionLevel(aForumActivityTogglingPermissionLevel);
		aForumDetailOTO.setForumVisibilityTogglingPermissionLevel(aForumVisibilityTogglingPermissionLevel);

		return aForumDetailOTO;
	}

	/**
	 * Fills {@link BCigdForumArticleComplaintMailDataOTO}
	 *
	 * @param aForumArticleComplaintMailDataOTO TO to fill
	 * @param aForumTopicArticleEO forum article EO
	 * @return Filled TO
	 */
	public BCigdForumArticleComplaintMailDataOTO fillForumArticleComplaintMailDataOTO(
			BCigdForumArticleComplaintMailDataOTO aForumArticleComplaintMailDataOTO,
			BCcForumTopicArticleEO aForumTopicArticleEO) {

		BCcArticleEO articleEO = aForumTopicArticleEO.getArticle();
		BCcMemberEO memberEO = articleEO.getMember();
		BCcForumTopicEO forumTopicEO = aForumTopicArticleEO.getForumTopic();
		BCcForumEO forumEO = forumTopicEO.getForumCategory().getForum();

		aForumArticleComplaintMailDataOTO.setDepartment(forumEO.getDepartment().getDepartment());
		aForumArticleComplaintMailDataOTO.setArticleId(articleEO.getArticleId());
		aForumArticleComplaintMailDataOTO.setForumTopicId(forumTopicEO.getForumTopicId());
		aForumArticleComplaintMailDataOTO.setForumName(forumEO.getForumName());
		aForumArticleComplaintMailDataOTO.setForumTopicName(forumTopicEO.getForumTopicName());
		aForumArticleComplaintMailDataOTO.setAuthorName(resolveDisplayName(memberEO.getUser(), false));
		aForumArticleComplaintMailDataOTO.setArticleCreatedAt(articleEO.getCreatedAt());
		aForumArticleComplaintMailDataOTO.setArticleText(articleEO.getArticleText());

		return aForumArticleComplaintMailDataOTO;

	}

	/**
	 * Fills {@link BCiForumArticleComplaintEmailOTO}
	 *
	 * @param aForumArticleComplainEmailOTO TO to fill
	 * @param aEmailConfigurationOTO email configuration OTO
	 * @return Filled OTO
	 */
	public BCigdForumArticleComplaintEmailOTO fillForumArticleComplainEmailOTO(
			BCigdForumArticleComplaintEmailOTO aForumArticleComplainEmailOTO,
			BCiEmailConfigurationOTO aEmailConfigurationOTO) {

		aForumArticleComplainEmailOTO.setTo(aEmailConfigurationOTO.getToField());
		aForumArticleComplainEmailOTO.setSubject(aEmailConfigurationOTO.getSubject());
		aForumArticleComplainEmailOTO.setBody(aEmailConfigurationOTO.getBody());

		return aForumArticleComplainEmailOTO;
	}

	/**
	 * Fills {@link BCiForumArticleSearchResultItemOTO}
	 *
	 * @param aForumArticleSearchResultItemOTO TO to fill
	 * @param aForumTopicInfoOTO forum topic
	 * @param aForumCategoryInfoOTO forum category
	 * @param aForumInfoOTO forum
	 * @param aMemberInfoOTO author
	 * @param aArticleEO article
	 * @param aText text
	 * @return Filled TO
	 */
	public BCigdForumArticleSearchResultItemOTO fillForumArticleSearchResultItemOTO(
			BCigdForumArticleSearchResultItemOTO aForumArticleSearchResultItemOTO,
			BCiForumTopicInfoOTO aForumTopicInfoOTO,
			BCiForumCategoryInfoOTO aForumCategoryInfoOTO,
			BCiForumInfoOTO aForumInfoOTO,
			BCiMemberInfoOTO aMemberInfoOTO,
			BCcArticleEO aArticleEO,
			String aText) {

		aForumArticleSearchResultItemOTO.setForum(aForumInfoOTO);
		aForumArticleSearchResultItemOTO.setForumCategory(aForumCategoryInfoOTO);
		aForumArticleSearchResultItemOTO.setForumTopic(aForumTopicInfoOTO);
		aForumArticleSearchResultItemOTO.setText(aText);

		articleTOHelper.fillArticleInfoOTO(aForumArticleSearchResultItemOTO, aArticleEO, BCnArticleContext.FORUM, aMemberInfoOTO);

		return aForumArticleSearchResultItemOTO;
	}

	/**
	 * Fills
	 * {@link com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCiForumArticleSearchResultBrowseViewOTO}
	 *
	 * @param aForumArticleSearchResultBrowseViewOTO TO to fill
	 * @param aDataList data list
	 * @param aTotalCount total count
	 * @return Filled TO
	 */
	public BCigdForumArticleSearchResultBrowseViewOTO fillForumArticleSearchResultBrowseViewOTO(
			BCigdForumArticleSearchResultBrowseViewOTO aForumArticleSearchResultBrowseViewOTO,
			List<BCiForumArticleSearchResultItemOTO> aDataList,
			Long aTotalCount) {

		aForumArticleSearchResultBrowseViewOTO.setData(aDataList);
		aForumArticleSearchResultBrowseViewOTO.setTotalCount(aTotalCount);

		return aForumArticleSearchResultBrowseViewOTO;
	}

}
