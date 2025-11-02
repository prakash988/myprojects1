package com.bcpraha.prj.sdsc.bl.facade.community.activity;

import java.util.List;

import org.springframework.stereotype.Service;

import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdsc.bl.facade.common.BCcCommonTOHelper;
import com.bcpraha.prj.sdsc.bl.facade.to.community.activity.BCiActivityContextDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.activity.BCiArticleActivityItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.activity.BCiCommunityActivityBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.activity.BCiCommunityActivityItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.activity.BCiForumArticleActivityItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.activity.BCiGalleryActivityItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.activity.BCiGalleryMediaActivityItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.activity.BCiGalleryMediaArticleActivityItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.activity.BCiMemberActivityItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.activity.BCigdActivityContextDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.activity.BCigdArticleActivityItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.activity.BCigdCommunityActivityBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.activity.BCigdCommunityActivityItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.activity.BCigdForumArticleActivityItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.activity.BCigdGalleryActivityItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.activity.BCigdGalleryMediaActivityItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.activity.BCigdGalleryMediaArticleActivityItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.activity.BCigdMemberActivityItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.activity.BCigdMemberImageActivityItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.article.BCiArticleInfoOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCiForumArticleInfoOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.gallery.BCiGalleryInfoOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.gallery.BCiGalleryMediaArticleInfoOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.gallery.BCiGalleryMediaInfoOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.member.BCiMemberInfoOTO;
import com.bcpraha.prj.sdsc.dal.eo.community.activity.BCcActivityEO;
import com.bcpraha.prj.sdsc.dal.eo.community.activity.BCcForumTopicArticleActivityEO;
import com.bcpraha.prj.sdsc.dal.eo.community.activity.BCcGalleryActivityEO;
import com.bcpraha.prj.sdsc.dal.eo.community.activity.BCcGalleryMediaActivityEO;
import com.bcpraha.prj.sdsc.dal.eo.community.activity.BCcGalleryMediaArticleActivityEO;
import com.bcpraha.prj.sdsc.dal.eo.community.activity.BCcMemberActivityEO;
import com.bcpraha.prj.sdsc.dal.eo.community.article.BCcArticleEO;
import com.bcpraha.prj.sdsc.dal.eo.community.member.BCcMemberEO;
import com.bcpraha.prj.sdsc.dal.eo.resource.BCcImageEO;

/**
 * <p>
 * Title: {@link BCcActivityTOHelper}
 * </p>
 * <p>
 * Description: Article TO helper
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
 * @date 6.12.2016 13:28:50
 */
@Service
public class BCcActivityTOHelper extends BCcCommonTOHelper {

	/**
	 * Fills {@link BCiActivityContextDataOTO}
	 *
	 * @param aMemberActivityContextDataOTO TO to fill
	 * @param aMemberEO member EO
	 * @return filled TO
	 */
	public BCigdActivityContextDataOTO fillActivityContextDataOTO(
			BCigdActivityContextDataOTO aMemberActivityContextDataOTO,
			BCcMemberEO aMemberEO) {

		aMemberActivityContextDataOTO.setMemberId(aMemberEO != null ? aMemberEO.getMemberId() : null);

		return aMemberActivityContextDataOTO;
	}

	/**
	 * Fills {@link BCiCommunityActivityBrowseViewOTO}
	 *
	 * @param aActivityBrowseViewOTO OTO to fill
	 * @param aActivityList the list of activity items
	 * @param aActivityCount the number of activities
	 * @param aForumTopicCreationPermissionLevel the permission level
	 * @return Filled OTO
	 */
	public BCigdCommunityActivityBrowseViewOTO fillCommunityActivityBrowseViewOTO(
			BCigdCommunityActivityBrowseViewOTO aActivityBrowseViewOTO,
			List<BCiCommunityActivityItemOTO> aActivityList,
			Long aActivityCount,
			BCnPermissionLevel aForumTopicCreationPermissionLevel) {

		aActivityBrowseViewOTO.setData(aActivityList);
		aActivityBrowseViewOTO.setTotalCount(aActivityCount);

		aActivityBrowseViewOTO.setForumTopicCreationPermissionLevel(aForumTopicCreationPermissionLevel);

		return aActivityBrowseViewOTO;
	}

	/**
	 * Fills {@link BCiCommunityActivityItemOTO}
	 *
	 * @param aCommunityActivityItemOTO OTO to fill
	 * @param aActivityEO Activity EO
	 * @param aMemberInfoOTO the member
	 * @param aText the activity text
	 * @return Filled OTO
	 */
	public BCigdCommunityActivityItemOTO fillCommunityActivityItemOTO(
			BCigdCommunityActivityItemOTO aCommunityActivityItemOTO,
			BCcActivityEO aActivityEO,
			BCiMemberInfoOTO aMemberInfoOTO,
			String aText) {

		aCommunityActivityItemOTO.setActivityType(aActivityEO.getActivityType());
		aCommunityActivityItemOTO.setMember(aMemberInfoOTO);
		aCommunityActivityItemOTO.setText(aText);
		aCommunityActivityItemOTO.setActivityAt(aActivityEO.getActivityAt());

		return aCommunityActivityItemOTO;
	}

	/**
	 * Fills {@link BCiMemberActivityItemOTO}
	 *
	 * @param aMemberActivityItemOTO OTO to fill
	 * @param aMemberActivityEO Member activity EO
	 * @param aMemberInfoOTO the member
	 * @param aText the activity text
	 * @return Filled OTO
	 */
	public BCigdMemberActivityItemOTO fillMemberActivityItemOTO(
			BCigdMemberActivityItemOTO aMemberActivityItemOTO,
			BCcMemberActivityEO aMemberActivityEO,
			BCiMemberInfoOTO aMemberInfoOTO,
			String aText) {

		fillCommunityActivityItemOTO(aMemberActivityItemOTO, aMemberActivityEO, aMemberInfoOTO, aText);

		return aMemberActivityItemOTO;
	}

	/**
	 * Fills {@link BCiMemberActivityItemOTO}
	 *
	 * @param aMemberImageActivityItemOTO OTO to fill
	 * @param aMemberActivityEO Member activity EO
	 * @param aMemberInfoOTO the member
	 * @param aText the activity text
	 * @return Filled OTO
	 */
	public BCigdMemberImageActivityItemOTO fillMemberImageActivityItemOTO(
			BCigdMemberImageActivityItemOTO aMemberImageActivityItemOTO,
			BCcMemberActivityEO aMemberActivityEO,
			BCiMemberInfoOTO aMemberInfoOTO,
			String aText) {

		BCcImageEO imageEO = aMemberActivityEO.getImage();

		fillCommunityActivityItemOTO(aMemberImageActivityItemOTO, aMemberActivityEO, aMemberInfoOTO, aText);

		aMemberImageActivityItemOTO.setMemberImageId(imageEO != null ? imageEO.getImageId() : null);

		return aMemberImageActivityItemOTO;
	}

	/**
	 * Fills {@link BCiGalleryActivityItemOTO}
	 *
	 * @param aGalleryActivityItemOTO TO to fill
	 * @param aGalleryActivityEO gallery activity EO
	 * @param aGalleryInfoOTO gallery info OTO
	 * @param aMemberInfoOTO member info OTO
	 * @param aText text
	 * @return Filled TO
	 */
	public BCigdGalleryActivityItemOTO fillGalleryActivityItemOTO(
			BCigdGalleryActivityItemOTO aGalleryActivityItemOTO,
			BCcGalleryActivityEO aGalleryActivityEO,
			BCiGalleryInfoOTO aGalleryInfoOTO,
			BCiMemberInfoOTO aMemberInfoOTO,
			String aText) {

		fillCommunityActivityItemOTO(aGalleryActivityItemOTO, aGalleryActivityEO, aMemberInfoOTO, aText);
		aGalleryActivityItemOTO.setGalleryInfo(aGalleryInfoOTO);
		aGalleryActivityItemOTO.setAuthor(aMemberInfoOTO);

		return aGalleryActivityItemOTO;
	}

	/**
	 * Fills {@link BCiArticleActivityItemOTO}
	 *
	 * @param <T> article info
	 * @param aArticleActivityItemOTO TO to fill
	 * @param aActivityEO activity EO
	 * @param aArticleEO article EO
	 * @param aArticleInfoOTO article info OTO
	 * @param aText text
	 * @param aArticleLikeCount like count
	 * @param aArticleCreationPermissionLevel permission
	 * @param aArticleLikingPermissionLevel permission
	 * @return filled TO
	 */
	public <T extends BCiArticleInfoOTO> BCigdArticleActivityItemOTO<T> fillArticleActivityItemOTO(
			BCigdArticleActivityItemOTO<T> aArticleActivityItemOTO,
			BCcActivityEO aActivityEO,
			BCcArticleEO aArticleEO,
			T aArticleInfoOTO,
			String aText,
			Integer aArticleLikeCount,
			BCnPermissionLevel aArticleCreationPermissionLevel,
			BCnPermissionLevel aArticleLikingPermissionLevel) {

		fillCommunityActivityItemOTO(aArticleActivityItemOTO, aActivityEO, aArticleInfoOTO.getAuthor(), aText);

		aArticleActivityItemOTO.setArticleAbstract(aArticleEO.getArticleAbstract());
		aArticleActivityItemOTO.setArticleInfo(aArticleInfoOTO);
		aArticleActivityItemOTO.setLikeCount(aArticleLikeCount);

		aArticleActivityItemOTO.setArticleCreationPermissionLevel(aArticleCreationPermissionLevel);
		aArticleActivityItemOTO.setArticleLikingPermissionLevel(aArticleLikingPermissionLevel);

		return aArticleActivityItemOTO;
	}

	/**
	 * Fills {@link BCiForumArticleActivityItemOTO}
	 *
	 * @param aForumArticleActivityItemOTO OTO to fill
	 * @param aForumTopicArticleActivityEO the forum topic article activity EO
	 * @param aArticleInfoOTO the article info
	 * @param aText the activity text
	 * @param aArticleLikeCount like count
	 * @param aArticleCreationPermissionLevel permission
	 * @param aArticleLikingPermissionLevel permission
	 * @return Filled OTO
	 */
	public BCigdForumArticleActivityItemOTO fillForumArticleActivityItemOTO(
			BCigdForumArticleActivityItemOTO aForumArticleActivityItemOTO,
			BCcForumTopicArticleActivityEO aForumTopicArticleActivityEO,
			BCiForumArticleInfoOTO aArticleInfoOTO,
			String aText,
			Integer aArticleLikeCount,
			BCnPermissionLevel aArticleCreationPermissionLevel, BCnPermissionLevel aArticleLikingPermissionLevel) {

		fillArticleActivityItemOTO(
				aForumArticleActivityItemOTO,
				aForumTopicArticleActivityEO,
				aForumTopicArticleActivityEO.getForumTopicArticle().getArticle(),
				aArticleInfoOTO,
				aText,
				aArticleLikeCount,
				aArticleCreationPermissionLevel,
				aArticleLikingPermissionLevel);

		return aForumArticleActivityItemOTO;
	}

	/**
	 * Fills {@link BCiGalleryMediaActivityItemOTO}
	 *
	 * @param aGalleryMediaActivityItemOTO TO to fill
	 * @param aGalleryMediaActivityEO gallery media activity EO
	 * @param aGalleryMediaInfoOTO gallery media activity EO
	 * @param aMemberInfoOTO member info TOO
	 * @param aText text
	 * @return Filled TO
	 */
	public BCigdGalleryMediaActivityItemOTO fillGalleryMediaActivityItemOTO(
			BCigdGalleryMediaActivityItemOTO aGalleryMediaActivityItemOTO,
			BCcGalleryMediaActivityEO aGalleryMediaActivityEO,
			BCiGalleryMediaInfoOTO aGalleryMediaInfoOTO,
			BCiMemberInfoOTO aMemberInfoOTO,
			String aText) {

		fillCommunityActivityItemOTO(aGalleryMediaActivityItemOTO, aGalleryMediaActivityEO, aMemberInfoOTO, aText);
		aGalleryMediaActivityItemOTO.setGalleryMediaInfo(aGalleryMediaInfoOTO);

		return aGalleryMediaActivityItemOTO;
	}

	/**
	 * Fills {@link BCiGalleryMediaArticleActivityItemOTO}
	 *
	 * @param aGalleryMediaArticleActivityItemOTO OTO to fill
	 * @param aGalleryMediaArticleActivityEO the gallery media article activity EO
	 * @param aArticleInfoOTO the article info
	 * @param aText the activity text
	 * @param aArticleLikeCount like count
	 * @param aArticleCreationPermissionLevel permission
	 * @param aArticleLikingPermissionLevel permission
	 * @return Filled OTO
	 */
	public BCigdGalleryMediaArticleActivityItemOTO fillGalleryMediaArticleActivityItemOTO(
			BCigdGalleryMediaArticleActivityItemOTO aGalleryMediaArticleActivityItemOTO,
			BCcGalleryMediaArticleActivityEO aGalleryMediaArticleActivityEO,
			BCiGalleryMediaArticleInfoOTO aArticleInfoOTO,
			String aText,
			Integer aArticleLikeCount,
			BCnPermissionLevel aArticleCreationPermissionLevel,
			BCnPermissionLevel aArticleLikingPermissionLevel) {

		fillArticleActivityItemOTO(
				aGalleryMediaArticleActivityItemOTO,
				aGalleryMediaArticleActivityEO,
				aGalleryMediaArticleActivityEO.getGalleryMediaArticle().getArticle(),
				aArticleInfoOTO,
				aText,
				aArticleLikeCount,
				aArticleCreationPermissionLevel,
				aArticleLikingPermissionLevel);

		return aGalleryMediaArticleActivityItemOTO;
	}

}
