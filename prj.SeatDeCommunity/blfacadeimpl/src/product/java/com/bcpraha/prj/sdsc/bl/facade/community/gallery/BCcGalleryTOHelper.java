package com.bcpraha.prj.sdsc.bl.facade.community.gallery;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.mail.BCiEmailConfigurationOTO;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdsc.bl.common.community.BCnArticleContext;
import com.bcpraha.prj.sdsc.bl.common.to.common.BCiRecordPositionInResultSetOTO;
import com.bcpraha.prj.sdsc.bl.common.to.community.gallery.BCiGalleryComplaintMailDataOTO;
import com.bcpraha.prj.sdsc.bl.common.to.community.gallery.BCigdGalleryComplaintMailDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.common.BCcCommonTOHelper;
import com.bcpraha.prj.sdsc.bl.facade.community.article.BCcArticleTOHelper;
import com.bcpraha.prj.sdsc.bl.facade.to.community.common.BCiContentComplaintEmailOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.common.BCigdContentComplaintEmailOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.gallery.BCiFavouriteGalleryBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.gallery.BCiFavouriteGalleryItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.gallery.BCiGalleryBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.gallery.BCiGalleryContextDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.gallery.BCiGalleryDetailOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.gallery.BCiGalleryInfoOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.gallery.BCiGalleryItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.gallery.BCiGalleryMediaArticleBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.gallery.BCiGalleryMediaArticleInfoOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.gallery.BCiGalleryMediaArticleItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.gallery.BCiGalleryMediaBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.gallery.BCiGalleryMediaInfoOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.gallery.BCiGalleryMediaItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.gallery.BCiGalleryMediaModificationDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.gallery.BCiGalleryModificationDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.gallery.BCigdFavouriteGalleryBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.gallery.BCigdFavouriteGalleryItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.gallery.BCigdGalleryBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.gallery.BCigdGalleryContextDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.gallery.BCigdGalleryDetailOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.gallery.BCigdGalleryInfoOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.gallery.BCigdGalleryItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.gallery.BCigdGalleryMediaArticleBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.gallery.BCigdGalleryMediaArticleInfoOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.gallery.BCigdGalleryMediaArticleItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.gallery.BCigdGalleryMediaBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.gallery.BCigdGalleryMediaInfoOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.gallery.BCigdGalleryMediaItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.gallery.BCigdGalleryMediaModificationDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.gallery.BCigdGalleryModificationDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.member.BCiMemberExtendedInfoOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.member.BCiMemberInfoOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.resource.BCcgdImageInfoOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.resource.BCiImageInfoOTO;
import com.bcpraha.prj.sdsc.dal.eo.community.article.BCcArticleEO;
import com.bcpraha.prj.sdsc.dal.eo.community.gallery.BCcGalleryEO;
import com.bcpraha.prj.sdsc.dal.eo.community.gallery.BCcGalleryMediaArticleEO;
import com.bcpraha.prj.sdsc.dal.eo.community.gallery.BCcGalleryMediaEO;
import com.bcpraha.prj.sdsc.dal.eo.community.gallery.BCcGallerySettingEO;
import com.bcpraha.prj.sdsc.dal.eo.community.member.BCcMemberEO;
import com.bcpraha.prj.sdsc.dal.eo.resource.BCcImageEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcDepartmentEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcUserEO;

/**
 * <p>
 * Title: {@link BCcGalleryTOHelper}
 * </p>
 * <p>
 * Description: Gallery TO helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author sergio.kriz
 * @date 3/15/2019 11:11 AM
 */
@Service
public class BCcGalleryTOHelper extends BCcCommonTOHelper {

	@Autowired
	private BCcArticleTOHelper articleTOHelper;

	/**
	 * Fills {@link BCiGalleryItemOTO}
	 *
	 * @param aGalleryItemOTO OTO to fill
	 * @param aGalleryEO gallery EO
	 * @param aGallerySettingEO gallery setting EO
	 * @param aGalleryDescription gallery description
	 * @param aGalleryArticleCountMap gallery article count map
	 * @param aGalleryMediaCountMap gallery media count map
	 * @param aGalleryModificationPermissionLevel gallery modification permission level
	 * @param aGalleryDeletionPermissionLevel gallery deletion permission level
	 * @param aGalleryActivityTogglingPermissionLevel gallery activity toggling permission level
	 * @param aGalleryVisibilityTogglingPermissionLevel gallery visibility toggling permission level
	 * @param aGalleryFavouriteFlagTogglingPermissionLevel permission level
	 * @return Filled OTO
	 */
	public BCiGalleryItemOTO fillGalleryItemOTO(
			BCigdGalleryItemOTO aGalleryItemOTO,
			BCcGalleryEO aGalleryEO,
			BCcGallerySettingEO aGallerySettingEO,
			String aGalleryDescription, Map<BCcDataId, Long> aGalleryArticleCountMap,
			Map<BCcDataId, Long> aGalleryMediaCountMap,
			BCnPermissionLevel aGalleryModificationPermissionLevel,
			BCnPermissionLevel aGalleryDeletionPermissionLevel,
			BCnPermissionLevel aGalleryActivityTogglingPermissionLevel,
			BCnPermissionLevel aGalleryVisibilityTogglingPermissionLevel,
			BCnPermissionLevel aGalleryFavouriteFlagTogglingPermissionLevel) {

		Long galleryArticleCount = aGalleryArticleCountMap.getOrDefault(aGalleryEO.getGalleryId(), 0L);
		Long galleryMediaCount = aGalleryMediaCountMap.getOrDefault(aGalleryEO.getGalleryId(), 0L);

		fillGalleryInfoOTO(aGalleryItemOTO, aGalleryEO);

		aGalleryItemOTO.setGalleryDescription(aGalleryDescription);
		aGalleryItemOTO.setChangeTimestamp(aGalleryEO.getChangeTimestamp());
		aGalleryItemOTO.setFavourite(aGallerySettingEO != null && aGallerySettingEO.isFavourite());
		aGalleryItemOTO.setArticleCount(galleryArticleCount.intValue());
		aGalleryItemOTO.setMediaCount(galleryMediaCount.intValue());
		aGalleryItemOTO.setGalleryModificationPermissionLevel(aGalleryModificationPermissionLevel);
		aGalleryItemOTO.setGalleryDeletionPermissionLevel(aGalleryDeletionPermissionLevel);
		aGalleryItemOTO.setGalleryActivityTogglingPermissionLevel(aGalleryActivityTogglingPermissionLevel);
		aGalleryItemOTO.setGalleryVisibilityTogglingPermissionLevel(aGalleryVisibilityTogglingPermissionLevel);
		aGalleryItemOTO.setGalleryFavouriteFlagTogglingPermissionLevel(aGalleryFavouriteFlagTogglingPermissionLevel);

		return aGalleryItemOTO;
	}

	/**
	 * Fills {@link BCiGalleryInfoOTO}
	 *
	 * @param aGalleryInfoOTO OTO to be filled
	 * @param aGalleryEO gallery EO
	 * @return Filled OTO
	 */
	public BCiGalleryInfoOTO fillGalleryInfoOTO(BCigdGalleryInfoOTO aGalleryInfoOTO, BCcGalleryEO aGalleryEO) {

		BCcImageEO imageEO = aGalleryEO.getThumbnailImage();

		BCiImageInfoOTO imageInfoOTO = null;
		if (imageEO != null) {
			imageInfoOTO = fillImageInfoOTO(new BCcgdImageInfoOTO(), imageEO);
		}

		aGalleryInfoOTO.setGalleryId(aGalleryEO.getGalleryId());
		aGalleryInfoOTO.setThumbnailImageId(imageEO != null ? imageEO.getImageId() : null);
		aGalleryInfoOTO.setThumbnailImage(imageInfoOTO);
		aGalleryInfoOTO.setGalleryName(aGalleryEO.getGalleryName());
		aGalleryInfoOTO.setGalleryDescription(aGalleryEO.getGalleryDescription());
		aGalleryInfoOTO.setActive(aGalleryEO.isActive());
		aGalleryInfoOTO.setVisible(aGalleryEO.isVisible());

		return aGalleryInfoOTO;
	}

	/**
	 * Fills {@link BCiGalleryBrowseViewOTO}
	 *
	 * @param aGalleryBrowseViewOTO empty gallery browse view OTO
	 * @param aGalleryItemList gallery item list
	 * @param aCount item count
	 * @param aGalleryCreationPermissionLevel permission level
	 * @return filled TO
	 */
	public BCiGalleryBrowseViewOTO fillGalleryBrowseViewOTO(
			BCigdGalleryBrowseViewOTO aGalleryBrowseViewOTO,
			List<BCiGalleryItemOTO> aGalleryItemList,
			Long aCount,
			BCnPermissionLevel aGalleryCreationPermissionLevel) {

		fillBaseDataList(aGalleryBrowseViewOTO, aGalleryItemList, aCount);

		aGalleryBrowseViewOTO.setGalleryCreationPermissionLevel(aGalleryCreationPermissionLevel);

		return aGalleryBrowseViewOTO;
	}

	/**
	 * Fills {@link BCiGalleryModificationDataOTO for the new Gallery}
	 *
	 * @param aGalleryModificationForNewGallery new gallery configuration
	 * @param aUserEO UserEO
	 * @param aGalleryDeletionPermissionLevel permission level
	 * @return filled TO
	 */
	public BCiGalleryModificationDataOTO fillGalleryModificationForNewGallery(
			BCigdGalleryModificationDataOTO aGalleryModificationForNewGallery,
			BCcUserEO aUserEO,
			BCnPermissionLevel aGalleryDeletionPermissionLevel) {

		aGalleryModificationForNewGallery.setGalleryId(null);
		aGalleryModificationForNewGallery.setGalleryName(null);
		aGalleryModificationForNewGallery.setGalleryDescription(null);
		aGalleryModificationForNewGallery.setKeywords(null);
		aGalleryModificationForNewGallery.setActive(false);
		aGalleryModificationForNewGallery.setVisible(false);
		aGalleryModificationForNewGallery.setMemberUserName(resolveDisplayName(aUserEO, true));
		aGalleryModificationForNewGallery.setCreatedAt(BCsDateTimeUtils.createCurrentDate());
		aGalleryModificationForNewGallery.setChangeTimestamp(null);

		aGalleryModificationForNewGallery.setGalleryDeletionPermissionLevel(aGalleryDeletionPermissionLevel);

		return aGalleryModificationForNewGallery;
	}

	/**
	 * Fills {@link BCiGalleryModificationDataOTO for modification gallery data}
	 *
	 * @param aGalleryModificationDataOTO Gallery modification OTO to be filled
	 * @param aGalleryEO Gallery Id
	 * @param aGalleryDeletionPermissionLevel permission level
	 * @return filled TO
	 */
	public BCigdGalleryModificationDataOTO fillGalleryModificationData(
			BCigdGalleryModificationDataOTO aGalleryModificationDataOTO,
			BCcGalleryEO aGalleryEO,
			BCnPermissionLevel aGalleryDeletionPermissionLevel) {

		BCcMemberEO memberEO = aGalleryEO.getMember();

		aGalleryModificationDataOTO.setGalleryId(aGalleryEO.getGalleryId());
		aGalleryModificationDataOTO.setGalleryName(aGalleryEO.getGalleryName());
		aGalleryModificationDataOTO.setGalleryDescription(aGalleryEO.getGalleryDescription());
		aGalleryModificationDataOTO.setActive(aGalleryEO.isActive());
		aGalleryModificationDataOTO.setVisible(aGalleryEO.isVisible());
		aGalleryModificationDataOTO.setMemberUserName(resolveDisplayName(memberEO.getUser(), true));
		aGalleryModificationDataOTO.setCreatedAt(aGalleryEO.getCreatedAt());
		aGalleryModificationDataOTO.setChangeTimestamp(aGalleryEO.getChangeTimestamp());

		String galleryKeywords = aGalleryEO.getGalleryKeywordCollection().stream()
				.map(galleryKeyword -> galleryKeyword.getKeyword().getKeyword())
				.collect(Collectors.joining(","));

		aGalleryModificationDataOTO.setKeywords(galleryKeywords);

		aGalleryModificationDataOTO.setGalleryDeletionPermissionLevel(aGalleryDeletionPermissionLevel);

		return aGalleryModificationDataOTO;
	}

	/**
	 * Fills {@link BCiGalleryContextDataOTO}
	 *
	 * @param aGalleryContextDataOTO gallery context data OTO
	 * @param aGalleryEO gallery EO
	 * @param aGalleryMediaEO gallery media EO
	 * @param aGalleryMediaArticleEO gallery media article EO
	 * @return filled TO
	 */
	public BCigdGalleryContextDataOTO fillGalleryContextDataOTO(
			BCigdGalleryContextDataOTO aGalleryContextDataOTO,
			BCcGalleryEO aGalleryEO,
			BCcGalleryMediaEO aGalleryMediaEO,
			BCcGalleryMediaArticleEO aGalleryMediaArticleEO) {

		aGalleryContextDataOTO.setGalleryId(aGalleryEO.getGalleryId());
		aGalleryContextDataOTO.setGalleryMediaId(aGalleryMediaEO != null ? aGalleryMediaEO.getGalleryMediaId() : null);
		aGalleryContextDataOTO.setArticleId(aGalleryMediaArticleEO != null ? aGalleryMediaArticleEO.getArticleId() : null);

		return aGalleryContextDataOTO;
	}

	/**
	 * Fills {@link BCiGalleryDetailOTO}
	 *
	 * @param aGalleryDetailOTO TO to fill
	 * @param aGalleryEO gallery EO
	 * @param aGallerySettingEO gallery settings
	 * @param aGalleryMediaRecordPositionOTO record position
	 * @param aGalleryMediaArticleRecordPositionOTO record position
	 * @param aGalleryMediaCreationPermissionLevel permission level
	 * @param aGalleryModificationPermissionLevel permission level
	 * @param aGalleryDeletionPermissionLevel permission level
	 * @param aGalleryActivityTogglingPermissionLevel permission level
	 * @param aGalleryVisibilityTogglingPermissionLevel permission level
	 * @param aGalleryFavouriteFlagTogglingPermissionLevel permission level
	 * @return filled TO
	 */
	public BCigdGalleryDetailOTO fillGalleryDetailOTO(
			BCigdGalleryDetailOTO aGalleryDetailOTO,
			BCcGalleryEO aGalleryEO,
			BCcGallerySettingEO aGallerySettingEO,
			BCiRecordPositionInResultSetOTO aGalleryMediaRecordPositionOTO,
			BCiRecordPositionInResultSetOTO aGalleryMediaArticleRecordPositionOTO,
			BCnPermissionLevel aGalleryMediaCreationPermissionLevel,
			BCnPermissionLevel aGalleryModificationPermissionLevel,
			BCnPermissionLevel aGalleryDeletionPermissionLevel,
			BCnPermissionLevel aGalleryActivityTogglingPermissionLevel,
			BCnPermissionLevel aGalleryVisibilityTogglingPermissionLevel,
			BCnPermissionLevel aGalleryFavouriteFlagTogglingPermissionLevel) {

		fillGalleryInfoOTO(aGalleryDetailOTO, aGalleryEO);

		aGalleryDetailOTO.setChangeTimestamp(aGalleryEO.getChangeTimestamp());
		aGalleryDetailOTO.setFavourite(aGallerySettingEO != null && aGallerySettingEO.isFavourite());
		aGalleryDetailOTO.setGalleryMediaRecordPosition(aGalleryMediaRecordPositionOTO);
		aGalleryDetailOTO.setGalleryMediaArticleRecordPosition(aGalleryMediaArticleRecordPositionOTO);

		aGalleryDetailOTO.setGalleryMediaCreationPermissionLevel(aGalleryMediaCreationPermissionLevel);
		aGalleryDetailOTO.setGalleryModificationPermissionLevel(aGalleryModificationPermissionLevel);
		aGalleryDetailOTO.setGalleryDeletionPermissionLevel(aGalleryDeletionPermissionLevel);
		aGalleryDetailOTO.setGalleryActivityTogglingPermissionLevel(aGalleryActivityTogglingPermissionLevel);
		aGalleryDetailOTO.setGalleryVisibilityTogglingPermissionLevel(aGalleryVisibilityTogglingPermissionLevel);
		aGalleryDetailOTO.setGalleryFavouriteFlagTogglingPermissionLevel(aGalleryFavouriteFlagTogglingPermissionLevel);

		return aGalleryDetailOTO;
	}

	/**
	 * Fills {@link BCiGalleryMediaItemOTO}
	 *
	 * @param aGalleryMediaItemOTO TO to fill
	 * @param aGalleryMediaEO gallery media EO
	 * @param aMemberInfoOTO member info OTO
	 * @param aGalleryMediaModificationPermissionLevel gallery media modification permission level
	 * @param aGalleryMediaDeletionPermissionLevel gallery media modification permission level
	 * @param aGalleryMediaVisibilityTogglingPermissionLevel gallery media visibility toggling permission level
	 * @param aGalleryMediaLikingPermissionLevel gallery media liking permission level
	 * @param aGalleryMediaArticleListViewingPermissionLevel gallery media article list viewing permission level
	 * @param aGalleryMediaArticleCreationPermissionLevel permission level
	 * @return Filled TO
	 */
	public BCigdGalleryMediaItemOTO fillGalleryMediaItemOTO(
			BCigdGalleryMediaItemOTO aGalleryMediaItemOTO,
			BCcGalleryMediaEO aGalleryMediaEO,
			BCiMemberInfoOTO aMemberInfoOTO,
			BCnPermissionLevel aGalleryMediaModificationPermissionLevel,
			BCnPermissionLevel aGalleryMediaDeletionPermissionLevel,
			BCnPermissionLevel aGalleryMediaVisibilityTogglingPermissionLevel,
			BCnPermissionLevel aGalleryMediaLikingPermissionLevel,
			BCnPermissionLevel aGalleryMediaArticleListViewingPermissionLevel,
			BCnPermissionLevel aGalleryMediaArticleCreationPermissionLevel) {

		fillGalleryMediaInfoOTO(aGalleryMediaItemOTO, aGalleryMediaEO, aMemberInfoOTO);

		BCcImageEO imageEO = aGalleryMediaEO.getImage();

		BCiImageInfoOTO imageInfoOTO = null;
		if (imageEO != null) {
			imageInfoOTO = fillImageInfoOTO(new BCcgdImageInfoOTO(), imageEO);
		}

		aGalleryMediaItemOTO.setImageId(imageEO != null ? imageEO.getImageId() : null);
		aGalleryMediaItemOTO.setImage(imageInfoOTO);
		aGalleryMediaItemOTO.setChangeTimestamp(aGalleryMediaEO.getChangeTimestamp());
		aGalleryMediaItemOTO.setLikeCount(aGalleryMediaEO.getGalleryMediaLikeCollection().size());
		aGalleryMediaItemOTO.setArticleCount(aGalleryMediaEO.getGalleryMediaArticleCollection().size());

		aGalleryMediaItemOTO.setGalleryMediaModificationPermissionLevel(aGalleryMediaModificationPermissionLevel);
		aGalleryMediaItemOTO.setGalleryMediaDeletionPermissionLevel(aGalleryMediaDeletionPermissionLevel);
		aGalleryMediaItemOTO.setGalleryMediaVisibilityTogglingPermissionLevel(aGalleryMediaVisibilityTogglingPermissionLevel);
		aGalleryMediaItemOTO.setGalleryMediaLikingPermissionLevel(aGalleryMediaLikingPermissionLevel);
		aGalleryMediaItemOTO.setGalleryMediaArticleListViewingPermissionLevel(aGalleryMediaArticleListViewingPermissionLevel);
		aGalleryMediaItemOTO.setGalleryMediaArticleCreationPermissionLevel(aGalleryMediaArticleCreationPermissionLevel);

		return aGalleryMediaItemOTO;
	}

	/**
	 * Fills {@link BCiGalleryMediaInfoOTO}
	 *
	 * @param aGalleryMediaInfoOTO TO to fill
	 * @param aGalleryMediaEO gallery media EO
	 * @param aMemberInfoOTO member info OTO
	 * @return filled TO
	 */
	public BCigdGalleryMediaInfoOTO fillGalleryMediaInfoOTO(
			BCigdGalleryMediaInfoOTO aGalleryMediaInfoOTO,
			BCcGalleryMediaEO aGalleryMediaEO,
			BCiMemberInfoOTO aMemberInfoOTO) {

		BCcImageEO imageEO = aGalleryMediaEO.getThumbnailImage();

		BCiImageInfoOTO imageInfoOTO = null;
		if (imageEO != null) {
			imageInfoOTO = fillImageInfoOTO(new BCcgdImageInfoOTO(), imageEO);
		}

		aGalleryMediaInfoOTO.setGalleryId(aGalleryMediaEO.getGallery().getGalleryId());
		aGalleryMediaInfoOTO.setGalleryMediaId(aGalleryMediaEO.getGalleryMediaId());
		aGalleryMediaInfoOTO.setMediaName(aGalleryMediaEO.getMediaName());
		aGalleryMediaInfoOTO.setMediaDescription(aGalleryMediaEO.getMediaDescription());
		aGalleryMediaInfoOTO.setThumbnailImageId(imageEO != null ? imageEO.getImageId() : null);
		aGalleryMediaInfoOTO.setThumbnailImage(imageInfoOTO);
		aGalleryMediaInfoOTO.setVisible(aGalleryMediaEO.isVisible());
		aGalleryMediaInfoOTO.setMainMedia(aGalleryMediaEO.isMainMedia());
		aGalleryMediaInfoOTO.setAuthor(aMemberInfoOTO);
		aGalleryMediaInfoOTO.setCreatedAt(aGalleryMediaEO.getCreatedAt());

		return aGalleryMediaInfoOTO;
	}

	/**
	 * Fills {@link BCiGalleryMediaBrowseViewOTO}
	 *
	 * @param aGalleryMediaBrowseViewOTO TO to fill
	 * @param aItemList item list
	 * @param aCount count
	 * @return filled TO
	 */
	public BCigdGalleryMediaBrowseViewOTO fillGalleryMediaBrowseViewOTO(
			BCigdGalleryMediaBrowseViewOTO aGalleryMediaBrowseViewOTO,
			List<BCiGalleryMediaItemOTO> aItemList,
			Long aCount) {

		fillBaseDataList(aGalleryMediaBrowseViewOTO, aItemList, aCount);

		return aGalleryMediaBrowseViewOTO;
	}

	/**
	 * Fills {@link BCiGalleryMediaArticleInfoOTO}
	 *
	 * @param aGalleryMediaArticleInfoOTO TO to fill
	 * @param aGalleryMediaArticleEO gallery media article EO
	 * @param aAuthorOTO author
	 * @return Filled TO
	 */
	public BCigdGalleryMediaArticleInfoOTO fillGalleryMediaArticleInfoOTO(
			BCigdGalleryMediaArticleInfoOTO aGalleryMediaArticleInfoOTO,
			BCcGalleryMediaArticleEO aGalleryMediaArticleEO,
			BCiMemberInfoOTO aAuthorOTO) {

		BCcGalleryMediaEO galleryMediaEO = aGalleryMediaArticleEO.getGalleryMedia();
		BCcGalleryEO galleryEO = galleryMediaEO.getGallery();
		BCcArticleEO articleEO = aGalleryMediaArticleEO.getArticle();

		articleTOHelper.fillArticleInfoOTO(aGalleryMediaArticleInfoOTO, articleEO, BCnArticleContext.GALLERY_MEDIA, aAuthorOTO);

		aGalleryMediaArticleInfoOTO.setGalleryId(galleryEO.getGalleryId());
		aGalleryMediaArticleInfoOTO.setGalleryMediaId(galleryMediaEO.getGalleryMediaId());

		return aGalleryMediaArticleInfoOTO;
	}

	/**
	 * Fills {@link BCiGalleryMediaArticleItemOTO}
	 *
	 * @param aGalleryMediaArticleItemOTO OTO to fill
	 * @param aGalleryMediaArticleEO the forum topic article EO
	 * @param aAuthorOTO the author
	 * @param aGalleryMediaArticleCreationPermissionLevel the permission level
	 * @param aGalleryMediaArticleModificationPermissionLevel the permission level
	 * @param aGalleryMediaArticleDeletionPermissionLevel the permission level
	 * @param aGalleryMediaArticleLikingPermissionLevel the permission level
	 * @return Filled OTO
	 */
	public BCigdGalleryMediaArticleItemOTO fillGalleryMediaArticleItemOTO(
			BCigdGalleryMediaArticleItemOTO aGalleryMediaArticleItemOTO,
			BCcGalleryMediaArticleEO aGalleryMediaArticleEO,
			BCiMemberExtendedInfoOTO aAuthorOTO,
			BCnPermissionLevel aGalleryMediaArticleCreationPermissionLevel,
			BCnPermissionLevel aGalleryMediaArticleModificationPermissionLevel,
			BCnPermissionLevel aGalleryMediaArticleDeletionPermissionLevel,
			BCnPermissionLevel aGalleryMediaArticleLikingPermissionLevel) {

		BCcArticleEO articleEO = aGalleryMediaArticleEO.getArticle();
		BCcGalleryMediaEO galleryMediaEO = aGalleryMediaArticleEO.getGalleryMedia();

		articleTOHelper.fillArticleItemOTO(
				aGalleryMediaArticleItemOTO,
				articleEO,
				BCnArticleContext.GALLERY_MEDIA,
				aAuthorOTO,
				aGalleryMediaArticleModificationPermissionLevel,
				aGalleryMediaArticleDeletionPermissionLevel,
				aGalleryMediaArticleLikingPermissionLevel);

		aGalleryMediaArticleItemOTO.setGalleryMediaId(galleryMediaEO.getGalleryMediaId());
		aGalleryMediaArticleItemOTO.setArticleCreationPermissionLevel(aGalleryMediaArticleCreationPermissionLevel);

		return aGalleryMediaArticleItemOTO;
	}

	/**
	 * Fills {@link BCiGalleryMediaArticleBrowseViewOTO}
	 *
	 * @param aGalleryMediaArticleBrowseViewOTO TO to fill
	 * @param aArticleList gallery item list
	 * @param aArticleCount item count
	 * @return filled TO
	 */
	public BCigdGalleryMediaArticleBrowseViewOTO fillGalleryMediaArticleBrowseViewOTO(
			BCigdGalleryMediaArticleBrowseViewOTO aGalleryMediaArticleBrowseViewOTO,
			List<BCiGalleryMediaArticleItemOTO> aArticleList,
			Long aArticleCount) {

		fillBaseDataList(aGalleryMediaArticleBrowseViewOTO, aArticleList, aArticleCount);

		return aGalleryMediaArticleBrowseViewOTO;
	}

	/**
	 * Fills {@link BCiGalleryMediaModificationDataOTO}
	 *
	 * @param aGalleryMediaModificationDataOTO TO to fill
	 * @param aGalleryMediaEO gallery media EO
	 * @param aUserEO user EO
	 * @param aGalleryMainMediaFieldModificationPermissionLevel gallery main media field modification permission level
	 * @param aGalleryMediaDeletionPermissionLevel gallery media deletion permission level
	 * @return filled TO
	 */
	public BCigdGalleryMediaModificationDataOTO fillGalleryMediaModificationDataOTO(
			BCigdGalleryMediaModificationDataOTO aGalleryMediaModificationDataOTO,
			BCcGalleryMediaEO aGalleryMediaEO,
			BCcUserEO aUserEO,
			BCnPermissionLevel aGalleryMainMediaFieldModificationPermissionLevel,
			BCnPermissionLevel aGalleryMediaDeletionPermissionLevel) {

		BCcDataId galleryMediaThumbnailImageId = aGalleryMediaEO.getThumbnailImage().getImageId();
		String memberUserName = resolveDisplayName(aUserEO, true);

		aGalleryMediaModificationDataOTO.setGalleryMediaId(aGalleryMediaEO.getGalleryMediaId());
		aGalleryMediaModificationDataOTO.setMediaName(aGalleryMediaEO.getMediaName());
		aGalleryMediaModificationDataOTO.setMediaDescription(aGalleryMediaEO.getMediaDescription());
		aGalleryMediaModificationDataOTO.setThumbnailImageId(galleryMediaThumbnailImageId);
		aGalleryMediaModificationDataOTO.setMainMedia(aGalleryMediaEO.isMainMedia());
		aGalleryMediaModificationDataOTO.setMemberUserName(memberUserName);
		aGalleryMediaModificationDataOTO.setCreatedAt(aGalleryMediaEO.getCreatedAt());
		aGalleryMediaModificationDataOTO.setChangeTimestamp(aGalleryMediaEO.getChangeTimestamp());
		aGalleryMediaModificationDataOTO.setIsMainMediaFieldModificationPermissionLevel(aGalleryMainMediaFieldModificationPermissionLevel);
		aGalleryMediaModificationDataOTO.setGalleryMediaDeletionPermissionLevel(aGalleryMediaDeletionPermissionLevel);

		return aGalleryMediaModificationDataOTO;
	}

	/**
	 * Fills {@link BCiFavouriteGalleryBrowseViewOTO}
	 *
	 * @param aFavouriteGalleryBrowseViewOTO TO to fill
	 * @param aFavouriteGalleryItemOTOList list of BCiFavouriteGalleryItemOTO
	 * @param aCount item count
	 * @return filled TO
	 */
	public BCigdFavouriteGalleryBrowseViewOTO fillFavouriteGalleryBrowseViewOTO(
			BCigdFavouriteGalleryBrowseViewOTO aFavouriteGalleryBrowseViewOTO,
			List<BCiFavouriteGalleryItemOTO> aFavouriteGalleryItemOTOList,
			Long aCount) {

		fillBaseDataList(aFavouriteGalleryBrowseViewOTO, aFavouriteGalleryItemOTOList, aCount);

		return aFavouriteGalleryBrowseViewOTO;
	}

	/**
	 * Fills {@link BCiFavouriteGalleryItemOTO}
	 *
	 * @param aFavouriteGalleryItemOTO TO to fill
	 * @param aGallerySettingEO Gallery Setting EO
	 * @param aGalleryMediaItemCount Gallery media item count
	 * @return filled TO
	 */
	public BCigdFavouriteGalleryItemOTO fillFavouriteGalleryItemOTO(
			BCigdFavouriteGalleryItemOTO aFavouriteGalleryItemOTO,
			BCcGallerySettingEO aGallerySettingEO,
			Integer aGalleryMediaItemCount) {

		BCcGalleryEO galleryEO = aGallerySettingEO.getGallery();
		BCcImageEO imageEO = galleryEO.getThumbnailImage();
		BCcDataId galleryThumbnailImageId = imageEO == null ? null : imageEO.getImageId();

		aFavouriteGalleryItemOTO.setGalleryId(galleryEO.getGalleryId());
		aFavouriteGalleryItemOTO.setThumbnailImageId(galleryThumbnailImageId);
		aFavouriteGalleryItemOTO.setGalleryName(galleryEO.getGalleryName());
		aFavouriteGalleryItemOTO.setMediaCount(aGalleryMediaItemCount);

		return aFavouriteGalleryItemOTO;
	}

	/**
	 * Fills {@link BCiGalleryComplaintMailDataOTO}
	 *
	 * @param aGalleryComplaintMailDataOTO TO to fill
	 * @param aDepartmentEO department
	 * @param aUrlLink Url Link to the email body
	 * @return filled TO
	 */
	public BCigdGalleryComplaintMailDataOTO fillGalleryMediaComplaintMailDataOTO(
			BCigdGalleryComplaintMailDataOTO aGalleryComplaintMailDataOTO,
			BCcDepartmentEO aDepartmentEO,
			String aUrlLink) {

		aGalleryComplaintMailDataOTO.setDepartment(aDepartmentEO.getDepartment());
		aGalleryComplaintMailDataOTO.setUrl(aUrlLink);

		return aGalleryComplaintMailDataOTO;
	}

	/**
	 * Fills {@link BCiContentComplaintEmailOTO }
	 *
	 * @param aContentComplaintEmailOTO TO to fill
	 * @param aEmailConfigurationOTO email configuration OTO
	 * @return filled TO
	 */
	public BCigdContentComplaintEmailOTO fillGalleryMediaComplainEmailOTO(
			BCigdContentComplaintEmailOTO aContentComplaintEmailOTO,
			BCiEmailConfigurationOTO aEmailConfigurationOTO) {

		aContentComplaintEmailOTO.setTo(aEmailConfigurationOTO.getToField());
		aContentComplaintEmailOTO.setSubject(aEmailConfigurationOTO.getSubject());
		aContentComplaintEmailOTO.setBody(aEmailConfigurationOTO.getBody());

		return aContentComplaintEmailOTO;
	}
}
