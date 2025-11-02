package com.bcpraha.prj.sdsc.bl.facade.community;

import static com.bcpraha.common.util.common.BCsExceptionFactory.localizableException;

import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

import org.apache.commons.io.FilenameUtils;
import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.enums.BCnMessageType;
import com.bcpraha.common.common.mail.BCiEmailConfigurationOTO;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.spring.security.access.Authorize;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.common.util.exception.BCxDataNotFoundException;
import com.bcpraha.prj.sdsc.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdsc.bl.common.community.BCnCommunityActivityType;
import com.bcpraha.prj.sdsc.bl.common.i18n.BCrgSDSCBundle;
import com.bcpraha.prj.sdsc.bl.common.to.common.BCiRecordPositionInResultSetOTO;
import com.bcpraha.prj.sdsc.bl.common.to.community.gallery.BCcgdGalleryComplaintMailDataOTO;
import com.bcpraha.prj.sdsc.bl.common.to.community.gallery.BCiGalleryComplaintMailDataOTO;
import com.bcpraha.prj.sdsc.bl.common.view.BCnViewType;
import com.bcpraha.prj.sdsc.bl.common.view.BCnWidgetType;
import com.bcpraha.prj.sdsc.bl.core.community.activity.BCiActivityCoreService;
import com.bcpraha.prj.sdsc.bl.core.community.gallery.BCiGalleryComplaintMailService;
import com.bcpraha.prj.sdsc.bl.core.community.gallery.BCiGallerySecurityCondition;
import com.bcpraha.prj.sdsc.bl.core.community.gallery.BCiGallerySecurityResolver;
import com.bcpraha.prj.sdsc.bl.core.community.search.BCiSearchSecurityResolver;
import com.bcpraha.prj.sdsc.bl.core.metadata.BCcgdActionSecurityMetadata;
import com.bcpraha.prj.sdsc.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.sdsc.bl.core.system.BCiApplicationLinkProvider;
import com.bcpraha.prj.sdsc.bl.facade.common.BCcCommonFacade;
import com.bcpraha.prj.sdsc.bl.facade.community.article.BCiArticleTOResolver;
import com.bcpraha.prj.sdsc.bl.facade.community.gallery.BCcGalleryTOHelper;
import com.bcpraha.prj.sdsc.bl.facade.community.gallery.BCiGalleryTOResolver;
import com.bcpraha.prj.sdsc.bl.facade.community.member.BCiMemberTOResolver;
import com.bcpraha.prj.sdsc.bl.facade.resource.BCiImageTOResolver;
import com.bcpraha.prj.sdsc.bl.facade.to.common.view.BCiViewConfigurationOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.common.view.BCiWidgetContextDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.article.BCiChangedArticleITO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.common.BCcgdContentComplaintEmailOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.common.BCiContentComplaintEmailOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.gallery.BCcgdFavouriteGalleryBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.gallery.BCcgdFavouriteGalleryItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.gallery.BCcgdGalleryBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.gallery.BCcgdGalleryContextDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.gallery.BCcgdGalleryDetailOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.gallery.BCcgdGalleryItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.gallery.BCcgdGalleryMediaArticleBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.gallery.BCcgdGalleryMediaArticleItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.gallery.BCcgdGalleryMediaBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.gallery.BCcgdGalleryMediaItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.gallery.BCcgdGalleryMediaModificationDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.gallery.BCcgdGalleryModificationDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.gallery.BCiChangedGalleryITO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.gallery.BCiFavouriteGalleryBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.gallery.BCiFavouriteGalleryItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.gallery.BCiGalleryBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.gallery.BCiGalleryContextDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.gallery.BCiGalleryDetailOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.gallery.BCiGalleryItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.gallery.BCiGalleryMediaArticleBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.gallery.BCiGalleryMediaArticleItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.gallery.BCiGalleryMediaBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.gallery.BCiGalleryMediaITO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.gallery.BCiGalleryMediaItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.gallery.BCiGalleryMediaModificationDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.gallery.BCiGalleryModificationDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.gallery.BCiNewGalleryITO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.gallery.BCiNewGalleryMediaArticleITO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.gallery.BCigdFavouriteGalleryItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.member.BCiMemberExtendedInfoOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.member.BCiMemberInfoOTO;
import com.bcpraha.prj.sdsc.dal.dao.BCiDaoManager;
import com.bcpraha.prj.sdsc.dal.dao.community.article.BCiArticleDAO;
import com.bcpraha.prj.sdsc.dal.dao.community.gallery.BCiGalleryDAO;
import com.bcpraha.prj.sdsc.dal.dao.community.member.BCiMemberDAO;
import com.bcpraha.prj.sdsc.dal.dao.resource.BCiResourceDAO;
import com.bcpraha.prj.sdsc.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.sdsc.dal.eo.community.article.BCcArticleEO;
import com.bcpraha.prj.sdsc.dal.eo.community.gallery.BCcGalleryEO;
import com.bcpraha.prj.sdsc.dal.eo.community.gallery.BCcGalleryMediaArticleEO;
import com.bcpraha.prj.sdsc.dal.eo.community.gallery.BCcGalleryMediaEO;
import com.bcpraha.prj.sdsc.dal.eo.community.gallery.BCcGalleryMediaLikeEO;
import com.bcpraha.prj.sdsc.dal.eo.community.gallery.BCcGalleryMediaSearchIndexEO;
import com.bcpraha.prj.sdsc.dal.eo.community.gallery.BCcGallerySettingEO;
import com.bcpraha.prj.sdsc.dal.eo.community.member.BCcMemberEO;
import com.bcpraha.prj.sdsc.dal.eo.resource.BCcImageEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcDepartmentEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcUserEO;

/**
 * <p>
 * Title: {@link BCcGalleryFacade}
 * </p>
 * <p>
 * Description: Gallery facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author sergio.kriz
 * @date 3/15/2019 10:15 AM
 */
@Service
public class BCcGalleryFacade extends BCcCommonFacade implements BCiGalleryFacade {

	private static final String GALLERY_ID_PARAM_NAME = "aGalleryId";
	private static final String GALLERY_MEDIA_ID_PARAM_NAME = "aGalleryMediaId";
	private static final String ARTICLE_ID_PARAM_NAME = "aArticleId";

	@Autowired
	private BCiGallerySecurityResolver gallerySecurityResolver;

	@Autowired
	private BCiSearchSecurityResolver searchSecurityResolver;

	@Autowired
	private BCiActivityCoreService activityCoreService;

	@Autowired
	private BCcGalleryTOHelper galleryTOHelper;

	@Autowired
	private BCiImageTOResolver imageTOResolver;

	@Autowired
	private BCiMemberTOResolver memberTOResolver;

	@Autowired
	private BCiArticleTOResolver articleTOResolver;

	@Autowired
	private BCiGalleryTOResolver galleryTOResolver;

	@Autowired
	private BCiGalleryComplaintMailService galleryComplaintMailService;

	@Autowired
	private BCiApplicationLinkProvider applicationLinkProvider;

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.GALLERY_SECURITY_ACTION.VIEW_GALLERY_LIST)
	public BCiViewConfigurationOTO modifyGalleryListViewConfiguration(BCiViewConfigurationOTO aViewConfigurationOTO) {

		validateViewConfiguration(aViewConfigurationOTO, BCnViewType.GALLERY_LIST);

		BCiSessionUser sessionUser = getSessionUser();

		Map<BCnWidgetType, BCnPermissionLevel> widgetPermissionLevelMap = new HashMap<>();

		BCnPermissionLevel galleryListViewingPermissionLevel = gallerySecurityResolver.resolveGalleryListViewingPermissionLevel(sessionUser);
		widgetPermissionLevelMap.put(BCnWidgetType.GALLERY_LIST, galleryListViewingPermissionLevel);

		BCnPermissionLevel searchResultViewingPermissionLevel = searchSecurityResolver.resolveSearchResultViewingPermissionLevel(sessionUser);
		widgetPermissionLevelMap.put(BCnWidgetType.SEARCH, searchResultViewingPermissionLevel);

		BCnPermissionLevel favouriteGalleryListViewingPermissionLevel = gallerySecurityResolver.resolveGalleryViewingFavouriteGalleryListPermissionLevel(
				sessionUser);
		widgetPermissionLevelMap.put(BCnWidgetType.FAVOURITE_GALLERY_LIST, favouriteGalleryListViewingPermissionLevel);

		modifyViewConfiguration(aViewConfigurationOTO, widgetPermissionLevelMap, null);

		return aViewConfigurationOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.GALLERY_SECURITY_ACTION.VIEW_GALLERY_LIST)
	public BCiGalleryBrowseViewOTO getGalleryBrowseView(Integer aStartIndex, Integer aRecordCount) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiGallerySecurityCondition gallerySecurityCondition = gallerySecurityResolver.resolveGallerySecurityCondition(sessionUser, false);

		BCiDaoManager daoManager = getDaoManager();
		BCiGalleryDAO galleryDAO = daoManager.getGalleryDAO();

		List<BCcGalleryEO> galleryList = galleryDAO.getGalleryList(
				sessionUser.getCurrentDepartmentId(),
				null,
				gallerySecurityCondition.getIsActive(),
				gallerySecurityCondition.getIsVisible(),
				aStartIndex, aRecordCount);
		List<BCiGalleryItemOTO> galleryItemList = resolveGalleryItemList(
				sessionUser,
				gallerySecurityCondition,
				galleryList,
				BCcGalleryEO::getGalleryDescription);

		Long galleryCount = galleryDAO.getGalleryCount(
				sessionUser.getCurrentDepartmentId(),
				null,
				gallerySecurityCondition.getIsActive(),
				gallerySecurityCondition.getIsVisible());
		BCnPermissionLevel galleryCreateGalleryPermissionLevel = gallerySecurityResolver.resolveGalleryCreationPermissionLevel(sessionUser);

		BCiGalleryBrowseViewOTO galleryBrowseViewOTO = galleryTOHelper.fillGalleryBrowseViewOTO(
				new BCcgdGalleryBrowseViewOTO(),
				galleryItemList,
				galleryCount,
				galleryCreateGalleryPermissionLevel);

		return galleryBrowseViewOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.GALLERY_SECURITY_ACTION.VIEW_GALLERY, paramName = GALLERY_ID_PARAM_NAME)
	public BCiGalleryItemOTO getGalleryItem(BCcDataId aGalleryId) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiGallerySecurityCondition gallerySecurityCondition = gallerySecurityResolver.resolveGallerySecurityCondition(sessionUser, false);

		BCiDaoManager daoManager = getDaoManager();
		BCiGalleryDAO galleryDAO = daoManager.getGalleryDAO();
		BCiMemberDAO memberDAO = daoManager.getMemberDAO();

		BCcGalleryEO galleryEO = galleryDAO.getGallery(
				aGalleryId,
				LockMode.NONE);
		BCcMemberEO memberEO = memberDAO.getMemberByUser(sessionUser.getUserId(), sessionUser.getCurrentDepartmentId());

		Map<BCcDataId, Long> galleryArticleCountMap = galleryDAO.getGalleryArticleCountMap(
				new BCcDataId[] { aGalleryId },
				gallerySecurityCondition.getIsActive(),
				gallerySecurityCondition.getIsVisible()
		);
		Map<BCcDataId, Long> galleryMediaCountMap = galleryDAO.getGalleryMediaCountMap(
				new BCcDataId[] { aGalleryId },
				gallerySecurityCondition.getIsActive(),
				gallerySecurityCondition.getIsVisible()
		);
		BCcGallerySettingEO gallerySettingEO = galleryDAO.findGallerySetting(galleryEO.getGalleryId(), memberEO.getMemberId());

		BCiGalleryItemOTO galleryItemOTO = resolveGalleryItem(
				sessionUser,
				galleryEO,
				gallerySettingEO,
				BCcGalleryEO::getGalleryDescription,
				galleryArticleCountMap,
				galleryMediaCountMap
		);

		return galleryItemOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.GALLERY_SECURITY_ACTION.VIEW_GALLERY, paramName = GALLERY_ID_PARAM_NAME)
	public BCiViewConfigurationOTO modifyGalleryViewConfiguration(
			BCiViewConfigurationOTO aViewConfigurationOTO,
			BCcDataId aGalleryId,
			BCcDataId aGalleryMediaId,
			BCcDataId aArticleId) {

		validateViewConfiguration(aViewConfigurationOTO, BCnViewType.GALLERY);

		BCiSessionUser sessionUser = getSessionUser();
		BCiGalleryDAO galleryDAO = getDaoManager().getGalleryDAO();

		BCcGalleryMediaEO galleryMediaEO = null;
		BCcGalleryMediaArticleEO galleryMediaArticleEO = null;

		if (aGalleryMediaId != null) {
			BCnPermissionLevel permissionLevel = gallerySecurityResolver.resolveGalleryMediaViewingPermissionLevel(sessionUser, aGalleryMediaId);

			if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
				throw new AccessDeniedException("User cant see gallery media");
			}

			galleryMediaEO = galleryDAO.getGalleryMedia(aGalleryMediaId, LockMode.NONE);
		}

		if (aArticleId != null) {
			BCnPermissionLevel permissionLevel = gallerySecurityResolver.resolveGalleryMediaArticleViewingPermissionLevel(
					sessionUser,
					aArticleId);

			if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
				throw new AccessDeniedException("User cant see gallery media article");
			}

			galleryMediaArticleEO = resolveGalleryMediaArticle(aArticleId);
		}

		BCcGalleryEO galleryEO = galleryDAO.getGallery(aGalleryId, LockMode.NONE);

		Map<BCnWidgetType, BCnPermissionLevel> widgetPermissionLevelMap = new HashMap<>();
		Map<BCnWidgetType, BCiWidgetContextDataOTO> widgetContextDataMap = new HashMap<>();

		BCnPermissionLevel galleryViewingPermissionLevel = gallerySecurityResolver.resolveGalleryViewingPermissionLevel(
				sessionUser,
				aGalleryId);
		BCiGalleryContextDataOTO galleryContextDataOTO = galleryTOHelper.fillGalleryContextDataOTO(
				new BCcgdGalleryContextDataOTO(),
				galleryEO,
				galleryMediaEO,
				galleryMediaArticleEO);

		widgetPermissionLevelMap.put(BCnWidgetType.GALLERY_DETAIL, galleryViewingPermissionLevel);
		widgetContextDataMap.put(BCnWidgetType.GALLERY_DETAIL, galleryContextDataOTO);

		BCnPermissionLevel favouriteGalleryListViewingPermissionLevel = gallerySecurityResolver.resolveGalleryViewingFavouriteGalleryListPermissionLevel(
				sessionUser);

		widgetPermissionLevelMap.put(BCnWidgetType.FAVOURITE_GALLERY_LIST, favouriteGalleryListViewingPermissionLevel);
		widgetContextDataMap.put(BCnWidgetType.FAVOURITE_GALLERY_LIST, null);

		BCnPermissionLevel searchResultViewingPermissionLevel = searchSecurityResolver.resolveSearchResultViewingPermissionLevel(sessionUser);

		widgetPermissionLevelMap.put(BCnWidgetType.SEARCH, searchResultViewingPermissionLevel);
		widgetContextDataMap.put(BCnWidgetType.SEARCH, null);

		modifyViewConfiguration(aViewConfigurationOTO, widgetPermissionLevelMap, widgetContextDataMap);

		return aViewConfigurationOTO;

	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.GALLERY_SECURITY_ACTION.VIEW_GALLERY, paramName = GALLERY_ID_PARAM_NAME)
	public BCiGalleryDetailOTO getGalleryDetail(
			BCcDataId aGalleryId,
			BCcDataId aGalleryMediaId,
			BCcDataId aArticleId,
			Integer aGalleryMediaRecordCount,
			Integer aGalleryMediaArticleRecordCount) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiGalleryDAO galleryDAO = daoManager.getGalleryDAO();
		BCiMemberDAO memberDAO = daoManager.getMemberDAO();

		BCcGalleryEO galleryEO = galleryDAO.getGallery(aGalleryId, LockMode.NONE);

		BCiRecordPositionInResultSetOTO galleryMediaRecordPositionOTO = null;
		BCiRecordPositionInResultSetOTO galleryMediaArticleRecordPositionOTO = null;
		if (aGalleryMediaId != null && aGalleryMediaRecordCount != null) {
			BCiGallerySecurityCondition gallerySecurityCondition = gallerySecurityResolver.resolveGallerySecurityCondition(sessionUser, false);
			galleryMediaRecordPositionOTO = galleryDAO.findGalleryMediaPositionByFilter(
					aGalleryId,
					aGalleryMediaId,
					gallerySecurityCondition.getIsVisible(),
					aGalleryMediaRecordCount);

			if (aArticleId != null && aGalleryMediaArticleRecordCount != null && galleryMediaRecordPositionOTO.getIsRecordFound()) {
				galleryMediaArticleRecordPositionOTO = galleryDAO.findGalleryMediaArticlePositionByFilter(
						aGalleryMediaId,
						aArticleId,
						aGalleryMediaArticleRecordCount);
			}
		}

		BCcMemberEO memberEO = memberDAO.getMemberByUser(sessionUser.getUserId(), sessionUser.getCurrentDepartmentId());
		BCcGallerySettingEO gallerySettingEO = galleryDAO.findGallerySetting(galleryEO.getGalleryId(), memberEO.getMemberId());

		BCnPermissionLevel galleryMediaCreationPermissionLevel = gallerySecurityResolver.resolveGalleryMediaCreationPermissionLevel(
				sessionUser,
				galleryEO.getGalleryId());
		BCnPermissionLevel galleryModificationPermissionLevel = gallerySecurityResolver.resolveGalleryModificationPermissionLevel(
				sessionUser,
				galleryEO.getGalleryId());
		BCnPermissionLevel galleryDeletionPermissionLevel = gallerySecurityResolver.resolveGalleryDeletionPermissionLevel(
				sessionUser,
				galleryEO.getGalleryId());
		BCnPermissionLevel galleryActivityTogglingPermissionLevel = gallerySecurityResolver.resolveGalleryActivityTogglingPermissionLevel(
				sessionUser,
				galleryEO.getGalleryId());
		BCnPermissionLevel galleryVisibilityTogglingPermissionLevel = gallerySecurityResolver.resolveGalleryVisibilityTogglingPermissionLevel(
				sessionUser,
				galleryEO.getGalleryId());
		BCnPermissionLevel galleryFavouriteFlagTogglingPermissionLevel = gallerySecurityResolver.resolveGalleryFavouriteFlagTogglingPermissionLevel(
				sessionUser,
				galleryEO.getGalleryId());

		BCiGalleryDetailOTO galleryDetailOTO = galleryTOHelper.fillGalleryDetailOTO(
				new BCcgdGalleryDetailOTO(),
				galleryEO,
				gallerySettingEO,
				galleryMediaRecordPositionOTO,
				galleryMediaArticleRecordPositionOTO,
				galleryMediaCreationPermissionLevel,
				galleryModificationPermissionLevel,
				galleryDeletionPermissionLevel,
				galleryActivityTogglingPermissionLevel,
				galleryVisibilityTogglingPermissionLevel,
				galleryFavouriteFlagTogglingPermissionLevel);

		return galleryDetailOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.GALLERY_SECURITY_ACTION.CREATE_GALLERY)
	public BCiGalleryModificationDataOTO getGalleryModificationDataForNewGallery() {

		BCiSessionUser sessionUser = getSessionUser();
		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
		BCcUserEO userEO = systemDAO.getUser(sessionUser.getUserId(), LockMode.NONE);

		BCiGalleryModificationDataOTO galleryModificationDataOTO = galleryTOHelper.fillGalleryModificationForNewGallery(
				new BCcgdGalleryModificationDataOTO(),
				userEO,
				BCnPermissionLevel.HIDDEN
		);

		return galleryModificationDataOTO;
	}

	private void createGalleryMediaFromImageIdList(
			BCiSessionUser aSessionUser,
			BCcGalleryEO aGalleryEO,
			List<BCcDataId> aImageIdList,
			BCnCommunityActivityType aCommunityActivityType) {

		BCiDaoManager daoManager = getDaoManager();

		BCiGalleryDAO galleryDAO = daoManager.getGalleryDAO();
		BCiResourceDAO resourceDAO = daoManager.getResourceDAO();
		BCiMemberDAO memberDAO = daoManager.getMemberDAO();

		BCcMemberEO memberEO = memberDAO.getMemberByUser(aSessionUser.getUserId(), aSessionUser.getCurrentDepartmentId());
		Date currentDate = BCsDateTimeUtils.createCurrentDate();

		boolean mainMedia = aGalleryEO.getGalleryMediaCollection().isEmpty();

		Set<BCcDataId> previousGalleryMediaImageIdSet =
				aGalleryEO.getGalleryMediaCollection().stream()
						.map(galleryMediaItem -> galleryMediaItem.getImage().getImageId())
						.collect(Collectors.toSet());

		boolean doInsertGalleryMediaActivity = false;
		if (aCommunityActivityType != null) {
			doInsertGalleryMediaActivity = true;
		}
		for (BCcDataId imageId : aImageIdList) {

			if (!previousGalleryMediaImageIdSet.add(imageId)) {
				throw new IllegalArgumentException("The gallery already contains image with this id! [" + imageId + "]");
			}

			BCcGalleryMediaEO galleryMediaEO = new BCcGalleryMediaEO();

			BCcImageEO imageEO = resourceDAO.getImage(imageId);
			String fileName = imageEO.getFileName();
			String fileNameWithoutExtension = FilenameUtils.removeExtension(fileName);

			BCcImageEO imageThumbnailEO = imageTOResolver.createThumbnail(aSessionUser, imageEO);

			galleryMediaEO.setMediaName(fileNameWithoutExtension);
			galleryMediaEO.setThumbnailImage(imageThumbnailEO);
			galleryMediaEO.setMediaDescription(null);
			galleryMediaEO.setImage(imageEO);
			galleryMediaEO.setVisible(true);
			galleryMediaEO.setCreatedAt(currentDate);
			galleryMediaEO.setGallery(aGalleryEO);
			galleryMediaEO.setDownloadAllowed(true);
			galleryMediaEO.setMember(memberEO);
			galleryMediaEO.setMainMedia(mainMedia);

			galleryMediaEO = galleryDAO.insertGalleryMedia(galleryMediaEO);

			if (doInsertGalleryMediaActivity) {
				activityCoreService.insertGalleryMediaActivity(aSessionUser, aCommunityActivityType, galleryMediaEO.getGalleryMediaId());
				doInsertGalleryMediaActivity = false;
			}

			if (mainMedia) {
				mainMedia = false;
				aGalleryEO.setThumbnailImage(imageThumbnailEO);
			}

			BCcGalleryMediaSearchIndexEO galleryMediaSearchIndexEO = new BCcGalleryMediaSearchIndexEO();
			galleryMediaSearchIndexEO.setMediaName(fileNameWithoutExtension);
			galleryMediaSearchIndexEO.setMediaDescription(null);
			galleryMediaSearchIndexEO.setGalleryMedia(galleryMediaEO);
			galleryMediaSearchIndexEO = galleryDAO.insertGalleryMediaSearchIndex(galleryMediaSearchIndexEO);

			galleryMediaEO.setGalleryMediaSearchIndex(galleryMediaSearchIndexEO);
		}
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.GALLERY_SECURITY_ACTION.CREATE_GALLERY)
	public BCcDataId createGallery(BCiNewGalleryITO aGalleryITO) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiGalleryDAO galleryDAO = daoManager.getGalleryDAO();
		BCiMemberDAO memberDAO = daoManager.getMemberDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		Date currentDate = BCsDateTimeUtils.createCurrentDate();
		BCcDepartmentEO departmentEO = systemDAO.getDepartment(sessionUser.getCurrentDepartmentId());
		BCcMemberEO memberEO = memberDAO.findMember(sessionUser.getUserId(), departmentEO.getDepartmentId());

		validateGalleryName(null, departmentEO, aGalleryITO.getGalleryName());

		Integer sortOrder = galleryDAO.getMaximalGallerySortOrder();
		sortOrder++;

		BCcGalleryEO galleryEO = new BCcGalleryEO();
		galleryEO.setDepartment(departmentEO);
		galleryEO.setGalleryName(aGalleryITO.getGalleryName());
		galleryEO.setSortOrder(sortOrder);
		galleryEO.setVisible(aGalleryITO.isVisible());
		galleryEO.setActive(aGalleryITO.isActive());
		galleryEO.setCreatedAt(currentDate);
		galleryEO.setGalleryDescription(aGalleryITO.getGalleryDescription());
		galleryEO.setMember(memberEO);
		galleryEO = galleryDAO.insertGallery(galleryEO);

		List<BCcDataId> imageIdList = aGalleryITO.getImageIdList();
		if (imageIdList.isEmpty()) {
			throw localizableException(
					BCsLocalizator.getText(BCrgSDSCBundle.COMMUNITY_GALLERY_FACADE_GALLERYMUSTHAVEIMAGES),
					BCnMessageType.WARNING);
		}

		createGalleryMediaFromImageIdList(sessionUser, galleryEO, imageIdList, null);

		activityCoreService.insertGalleryActivity(
				sessionUser,
				BCnCommunityActivityType.NEW_GALLERY,
				galleryEO.getGalleryId());

		return galleryEO.getGalleryId();
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.GALLERY_SECURITY_ACTION.MODIFY_GALLERY, paramName = GALLERY_ID_PARAM_NAME)
	public BCiGalleryModificationDataOTO getGalleryModificationData(BCcDataId aGalleryId) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiGalleryDAO galleryDAO = getDaoManager().getGalleryDAO();

		BCcGalleryEO galleryEO = galleryDAO.getGallery(aGalleryId, LockMode.NONE);

		BCnPermissionLevel galleryDeletionPermissionLevel = gallerySecurityResolver.resolveGalleryDeletionPermissionLevel(
				sessionUser,
				aGalleryId);

		BCiGalleryModificationDataOTO galleryModificationDataOTO = galleryTOHelper.fillGalleryModificationData(
				new BCcgdGalleryModificationDataOTO(),
				galleryEO,
				galleryDeletionPermissionLevel);

		return galleryModificationDataOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.GALLERY_SECURITY_ACTION.MODIFY_GALLERY, paramName = "aChangedGalleryITO.galleryId")
	public void modifyGallery(BCiChangedGalleryITO aChangedGalleryITO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiGalleryDAO galleryDAO = daoManager.getGalleryDAO();

		BCcGalleryEO galleryEO = galleryDAO.getGallery(aChangedGalleryITO.getGalleryId(), LockMode.PESSIMISTIC_WRITE);

		validateGalleryName(galleryEO, galleryEO.getDepartment(), aChangedGalleryITO.getGalleryName());

		galleryEO.setGalleryName(aChangedGalleryITO.getGalleryName());
		galleryEO.setGalleryDescription(aChangedGalleryITO.getGalleryDescription());
		galleryEO.setActive(aChangedGalleryITO.isActive());
		galleryEO.setVisible(aChangedGalleryITO.isVisible());
	}

	private void validateGalleryName(BCcGalleryEO aGalleryEO, BCcDepartmentEO aDepartmentEO, String aNewGalleryName) {

		BCiGalleryDAO galleryDAO = getDaoManager().getGalleryDAO();

		BCcDepartmentEO departmentEO = aGalleryEO == null ? aDepartmentEO : aGalleryEO.getDepartment();
		BCcGalleryEO foundGalleryEO = galleryDAO.findGalleryByName(departmentEO.getDepartmentId(), aNewGalleryName);

		if (foundGalleryEO == null || BCsObjectUtils.objectsEqual(aGalleryEO, foundGalleryEO)) {
			return;
		}

		throw localizableException(
				BCsLocalizator.getText(BCrgSDSCBundle.COMMUNITY_GALLERY_FACADE_GALLERYNAMEALREADYEXIST, aNewGalleryName),
				BCnMessageType.WARNING);

	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.GALLERY_SECURITY_ACTION.DELETE_GALLERY, paramName = GALLERY_ID_PARAM_NAME)
	public void deleteGallery(BCcDataId aGalleryId, Long aChangeTimestamp) {

		BCiGalleryDAO galleryDAO = getDaoManager().getGalleryDAO();

		BCcGalleryEO galleryEO = galleryDAO.getGallery(aGalleryId, LockMode.PESSIMISTIC_WRITE);
		galleryEO.setChangeTimestamp(aChangeTimestamp);

		galleryDAO.deleteGallery(galleryEO);
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.GALLERY_SECURITY_ACTION.TOGGLE_GALLERY_ACTIVITY, paramName = GALLERY_ID_PARAM_NAME)
	public void toggleGalleryActivity(BCcDataId aGalleryId, Long aChangeTimestamp) {

		BCiDaoManager daoManager = getDaoManager();
		BCiGalleryDAO galleryDAO = daoManager.getGalleryDAO();

		BCcGalleryEO galleryEO = galleryDAO.getGallery(aGalleryId, LockMode.PESSIMISTIC_WRITE);

		galleryEO.setActive(!galleryEO.isActive());
		galleryEO.setChangeTimestamp(aChangeTimestamp);
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.GALLERY_SECURITY_ACTION.TOGGLE_GALLERY_VISIBILITY, paramName = GALLERY_ID_PARAM_NAME)
	public void toggleGalleryVisibility(BCcDataId aGalleryId, Long aChangeTimestamp) {

		BCiDaoManager daoManager = getDaoManager();
		BCiGalleryDAO galleryDAO = daoManager.getGalleryDAO();

		BCcGalleryEO galleryEO = galleryDAO.getGallery(aGalleryId, LockMode.PESSIMISTIC_WRITE);

		galleryEO.setVisible(!galleryEO.isVisible());
		galleryEO.setChangeTimestamp(aChangeTimestamp);

	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.GALLERY_SECURITY_ACTION.TOGGLE_GALLERY_FAVOURITE_FLAG, paramName = GALLERY_ID_PARAM_NAME)
	public void toggleGalleryFavouriteFlag(BCcDataId aGalleryId) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiMemberDAO memberDAO = daoManager.getMemberDAO();
		BCiGalleryDAO galleryDAO = daoManager.getGalleryDAO();

		BCcMemberEO memberEO = memberDAO.getMemberByUser(sessionUser.getUserId(), sessionUser.getCurrentDepartmentId());

		BCcGallerySettingEO gallerySettingEO = galleryDAO.findGallerySetting(aGalleryId, memberEO.getMemberId());

		if (gallerySettingEO != null) {
			gallerySettingEO.setFavourite(!gallerySettingEO.isFavourite());
		}
		else {
			BCcGalleryEO galleryEO = galleryDAO.getGallery(aGalleryId, LockMode.NONE);

			gallerySettingEO = new BCcGallerySettingEO();
			gallerySettingEO.setGallery(galleryEO);
			gallerySettingEO.setMember(memberEO);
			gallerySettingEO.setFavourite(true);

			galleryDAO.insertGallerySetting(gallerySettingEO);
		}

	}

	/* Gallery media article */

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.GALLERY_SECURITY_ACTION.VIEW_GALLERY_MEDIA_LIST, paramName = GALLERY_ID_PARAM_NAME)
	public BCiGalleryMediaBrowseViewOTO getGalleryMediaBrowseView(BCcDataId aGalleryId, Integer aStartIndex, Integer aRecordCount) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();

		BCiGalleryDAO galleryDAO = daoManager.getGalleryDAO();

		BCiGallerySecurityCondition gallerySecurityCondition = gallerySecurityResolver.resolveGallerySecurityCondition(sessionUser, false);

		List<BCcGalleryMediaEO> galleryMediaList = galleryDAO.getGalleryMediaList(
				aGalleryId,
				gallerySecurityCondition.getIsVisible(),
				aStartIndex,
				aRecordCount);
		Long count = galleryDAO.getGalleryMediaCount(aGalleryId, gallerySecurityCondition.getIsVisible());

		Map<BCcDataId, BCiMemberInfoOTO> memberMap = new HashMap<>();
		List<BCiGalleryMediaItemOTO> galleryMediaItemList = galleryMediaList.stream()
				.map(e -> resolveGalleryMediaItem(sessionUser, e, memberMap))
				.collect(Collectors.toList());

		BCiGalleryMediaBrowseViewOTO galleryMediaBrowseViewOTO = galleryTOHelper.fillGalleryMediaBrowseViewOTO(
				new BCcgdGalleryMediaBrowseViewOTO(),
				galleryMediaItemList,
				count);

		return galleryMediaBrowseViewOTO;
	}

	private BCiGalleryMediaItemOTO resolveGalleryMediaItem(
			BCiSessionUser aSessionUser,
			BCcGalleryMediaEO aGalleryMediaEO,
			Map<BCcDataId, BCiMemberInfoOTO> aMemberMap) {

		BCcMemberEO memberEO = aGalleryMediaEO.getMember();

		BCiMemberInfoOTO authorOTO = aMemberMap == null ? null : aMemberMap.get(memberEO.getMemberId());
		if (authorOTO == null) {
			authorOTO = memberTOResolver.getMemberInfo(aSessionUser, memberEO);
			if (aMemberMap != null) {
				aMemberMap.put(memberEO.getMemberId(), authorOTO);
			}
		}

		BCnPermissionLevel galleryMediaModificationPermissionLevel = gallerySecurityResolver.resolveGalleryMediaModificationPermissionLevel(
				aSessionUser,
				aGalleryMediaEO.getGalleryMediaId());
		BCnPermissionLevel galleryMediaDeletionPermissionLevel = gallerySecurityResolver.resolveGalleryMediaDeletionPermissionLevel(
				aSessionUser,
				aGalleryMediaEO.getGalleryMediaId());
		BCnPermissionLevel galleryMediaVisibilityTogglingPermissionLevel = gallerySecurityResolver.resolveGalleryMediaVisibilityTogglingPermissionLevel(
				aSessionUser,
				aGalleryMediaEO.getGalleryMediaId());
		BCnPermissionLevel galleryMediaLikingPermissionLevel = gallerySecurityResolver.resolveGalleryMediaLikingPermissionLevel(
				aSessionUser,
				aGalleryMediaEO.getGalleryMediaId());
		BCnPermissionLevel galleryMediaArticleListViewingPermissionLevel = gallerySecurityResolver.resolveGalleryMediaArticleListViewingPermissionLevel(
				aSessionUser,
				aGalleryMediaEO.getGalleryMediaId());
		BCnPermissionLevel galleryMediaArticleCreationPermissionLevel = gallerySecurityResolver.resolveGalleryMediaArticleCreationPermissionLevel(
				aSessionUser,
				aGalleryMediaEO.getGalleryMediaId());

		BCiGalleryMediaItemOTO galleryMediaItemOTO = galleryTOHelper.fillGalleryMediaItemOTO(
				new BCcgdGalleryMediaItemOTO(),
				aGalleryMediaEO,
				authorOTO,
				galleryMediaModificationPermissionLevel,
				galleryMediaDeletionPermissionLevel,
				galleryMediaVisibilityTogglingPermissionLevel,
				galleryMediaLikingPermissionLevel,
				galleryMediaArticleListViewingPermissionLevel,
				galleryMediaArticleCreationPermissionLevel);

		return galleryMediaItemOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.GALLERY_SECURITY_ACTION.VIEW_GALLERY_MEDIA, paramName = GALLERY_MEDIA_ID_PARAM_NAME)
	public BCiGalleryMediaItemOTO getGalleryMediaItem(BCcDataId aGalleryMediaId) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiGalleryDAO galleryDAO = getDaoManager().getGalleryDAO();
		BCcGalleryMediaEO galleryMediaEO = galleryDAO.getGalleryMedia(aGalleryMediaId, LockMode.NONE);

		BCiGalleryMediaItemOTO galleryMediaItemOTO = resolveGalleryMediaItem(sessionUser, galleryMediaEO, null);
		return galleryMediaItemOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.GALLERY_SECURITY_ACTION.CREATE_GALLERY_MEDIA, paramName = GALLERY_ID_PARAM_NAME)
	public void createGalleryMedia(BCcDataId aGalleryId, List<BCcDataId> aImageIdList) {

		BCiDaoManager daoManager = getDaoManager();
		BCiGalleryDAO galleryDAO = daoManager.getGalleryDAO();
		BCiSessionUser sessionUser = getSessionUser();

		BCcGalleryEO galleryEO = galleryDAO.getGallery(aGalleryId, LockMode.PESSIMISTIC_WRITE);
		createGalleryMediaFromImageIdList(sessionUser, galleryEO, aImageIdList, BCnCommunityActivityType.NEW_GALLERY_MEDIA);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.GALLERY_SECURITY_ACTION.MODIFY_GALLERY_MEDIA, paramName = GALLERY_MEDIA_ID_PARAM_NAME)
	public BCiGalleryMediaModificationDataOTO getGalleryMediaModificationData(BCcDataId aGalleryMediaId) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiGalleryDAO galleryDao = getDaoManager().getGalleryDAO();
		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		BCcGalleryMediaEO galleryMediaEO = galleryDao.getGalleryMedia(aGalleryMediaId, LockMode.NONE);
		BCcUserEO userEO = systemDAO.getUser(sessionUser.getUserId(), LockMode.NONE);

		BCnPermissionLevel galleryMainMediaFieldModificationPermissionLevel = gallerySecurityResolver.resolveIsMainMediaFieldModificationPermissionLevel(
				sessionUser,
				aGalleryMediaId);
		BCnPermissionLevel galleryMediaDeletionPermissionLevel = gallerySecurityResolver.resolveGalleryMediaDeletionPermissionLevel(
				sessionUser,
				aGalleryMediaId);

		BCiGalleryMediaModificationDataOTO galleryMediaModificationDataOTO = galleryTOHelper.fillGalleryMediaModificationDataOTO(
				new BCcgdGalleryMediaModificationDataOTO(),
				galleryMediaEO,
				userEO,
				galleryMainMediaFieldModificationPermissionLevel,
				galleryMediaDeletionPermissionLevel);

		return galleryMediaModificationDataOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.GALLERY_SECURITY_ACTION.MODIFY_GALLERY_MEDIA, paramName = "aGalleryMediaITO.galleryMediaId")
	public void modifyGalleryMedia(BCiGalleryMediaITO aGalleryMediaITO) {
		BCiSessionUser sessionUser = getSessionUser();
		BCiGalleryDAO galleryDAO = getDaoManager().getGalleryDAO();

		BCcGalleryMediaEO galleryMediaEO = galleryDAO.getGalleryMedia(aGalleryMediaITO.getGalleryMediaId(), LockMode.PESSIMISTIC_WRITE);

		BCnPermissionLevel isMainMediaModificationPermissionLevel = gallerySecurityResolver.resolveIsMainMediaFieldModificationPermissionLevel(
				sessionUser,
				galleryMediaEO.getGalleryMediaId());

		BCsCommonUtils.validateValue(
				aGalleryMediaITO.isMainMedia(),
				galleryMediaEO.isMainMedia(),
				true,
				isMainMediaModificationPermissionLevel,
				"isMainMedia");

		galleryMediaEO.setMediaName(aGalleryMediaITO.getMediaName());
		galleryMediaEO.setMediaDescription(aGalleryMediaITO.getMediaDescription());

		if (galleryMediaEO.isMainMedia() != aGalleryMediaITO.isMainMedia()) {
			if (!galleryMediaEO.isMainMedia()) {
				BCcGalleryEO galleryEO = galleryMediaEO.getGallery();

				galleryEO.getGalleryMediaCollection().
						stream().filter(BCcGalleryMediaEO::isMainMedia).findFirst()
						.ifPresent(previousMainMediaGalleryMediaEO -> previousMainMediaGalleryMediaEO.setMainMedia(false));

				galleryEO.setThumbnailImage(galleryMediaEO.getThumbnailImage());
			}
			else {
				throw new IllegalArgumentException(
						"The gallery main media can not be set to false before another one be set as gallery main media! ["
								+ galleryMediaEO.getGalleryMediaId() + "]");
			}

			galleryMediaEO.setMainMedia(aGalleryMediaITO.isMainMedia());
		}

		galleryMediaEO.setChangeTimestamp(aGalleryMediaITO.getChangeTimestamp());
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.GALLERY_SECURITY_ACTION.DELETE_GALLERY_MEDIA, paramName = GALLERY_MEDIA_ID_PARAM_NAME)
	public void deleteGalleryMedia(BCcDataId aGalleryMediaId, Long aChangeTimestamp) {

		BCiGalleryDAO galleryDAO = getDaoManager().getGalleryDAO();

		BCcGalleryMediaEO galleryMediaEO = galleryDAO.getGalleryMedia(aGalleryMediaId, LockMode.PESSIMISTIC_WRITE);
		galleryMediaEO.setChangeTimestamp(aChangeTimestamp);

		galleryDAO.deleteGalleryMedia(galleryMediaEO);
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.GALLERY_SECURITY_ACTION.TOGGLE_GALLERY_MEDIA_VISIBILITY, paramName = GALLERY_MEDIA_ID_PARAM_NAME)
	public void toggleGalleryMediaVisibility(BCcDataId aGalleryMediaId, Long aChangeTimestamp) {

		BCiDaoManager daoManager = getDaoManager();
		BCiGalleryDAO galleryDAO = daoManager.getGalleryDAO();

		BCcGalleryMediaEO galleryMediaEO = galleryDAO.getGalleryMedia(aGalleryMediaId, LockMode.PESSIMISTIC_WRITE);
		galleryMediaEO.setVisible(!galleryMediaEO.isVisible());
		galleryMediaEO.setChangeTimestamp(aChangeTimestamp);
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.GALLERY_SECURITY_ACTION.LIKE_GALLERY_MEDIA, paramName = GALLERY_MEDIA_ID_PARAM_NAME)
	public Integer likeGalleryMedia(BCcDataId aGalleryMediaId) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiGalleryDAO galleryDAO = getDaoManager().getGalleryDAO();

		BCcGalleryMediaEO galleryMediaEO = galleryDAO.getGalleryMedia(aGalleryMediaId, LockMode.PESSIMISTIC_WRITE);
		Integer likeCount = likeGalleryMediaCount(sessionUser, galleryMediaEO);

		return likeCount;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.GALLERY_SECURITY_ACTION.VIEW_GALLERY_MEDIA, paramName = GALLERY_MEDIA_ID_PARAM_NAME)
	public BCiContentComplaintEmailOTO getGalleryMediaComplaintEmail(BCcDataId aGalleryMediaId) {

		BCiGalleryDAO galleryDAO = getDaoManager().getGalleryDAO();
		BCcGalleryMediaEO galleryMediaEO = galleryDAO.getGalleryMedia(aGalleryMediaId, LockMode.NONE);
		BCcGalleryEO galleryEO = galleryMediaEO.getGallery();
		BCcDataId galleryId = galleryEO.getGalleryId();

		String galleryMediaUrl = applicationLinkProvider.createGalleryMediaLink(
				galleryId,
				galleryMediaEO.getGalleryMediaId(),
				galleryEO.getDepartment().getDepartment());

		BCiGalleryComplaintMailDataOTO galleryComplaintMailDataOTO = galleryTOHelper.fillGalleryMediaComplaintMailDataOTO(
				new BCcgdGalleryComplaintMailDataOTO(),
				galleryEO.getDepartment(),
				galleryMediaUrl);

		BCiEmailConfigurationOTO emailConfigurationOTO = galleryComplaintMailService.prepareEmailConfiguration(galleryComplaintMailDataOTO);

		BCiContentComplaintEmailOTO contentComplaintEmailOTO = galleryTOHelper.fillGalleryMediaComplainEmailOTO(
				new BCcgdContentComplaintEmailOTO(),
				emailConfigurationOTO);

		return contentComplaintEmailOTO;
	}

	/* Gallery media article */

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.GALLERY_SECURITY_ACTION.VIEW_GALLERY_MEDIA_ARTICLE_LIST, paramName = GALLERY_MEDIA_ID_PARAM_NAME)
	public BCiGalleryMediaArticleBrowseViewOTO getGalleryMediaArticleBrowseView(
			BCcDataId aGalleryMediaId, Integer aStartIndex, Integer aRecordCount) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiGalleryDAO galleryDAO = daoManager.getGalleryDAO();

		BCnPermissionLevel galleryMediaArticleCreationPermissionLevel = gallerySecurityResolver.resolveGalleryMediaArticleCreationPermissionLevel(
				sessionUser,
				aGalleryMediaId);

		List<BCcGalleryMediaArticleEO> galleryMediaArticleList = galleryDAO.getGalleryMediaArticleList(
				aGalleryMediaId,
				aStartIndex,
				aRecordCount);

		Map<BCcMemberEO, BCiMemberExtendedInfoOTO> memberMap = new HashMap<>();
		List<BCiGalleryMediaArticleItemOTO> galleryMediaArticleItemList = galleryMediaArticleList.stream()
				.map(e -> resolveGalleryMediaArticleItem(
						sessionUser,
						e,
						memberMap,
						galleryMediaArticleCreationPermissionLevel))
				.collect(Collectors.toList());

		Long articleCount = galleryDAO.getGalleryMediaArticleCount(aGalleryMediaId, null, null, null);

		BCiGalleryMediaArticleBrowseViewOTO galleryMediaArticleBrowseViewOTO = galleryTOHelper.fillGalleryMediaArticleBrowseViewOTO(
				new BCcgdGalleryMediaArticleBrowseViewOTO(),
				galleryMediaArticleItemList,
				articleCount);

		return galleryMediaArticleBrowseViewOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.GALLERY_SECURITY_ACTION.VIEW_GALLERY_MEDIA_ARTICLE, paramName = ARTICLE_ID_PARAM_NAME)
	public BCiGalleryMediaArticleItemOTO getGalleryMediaArticleItem(BCcDataId aArticleId) {

		BCiSessionUser sessionUser = getSessionUser();

		BCcGalleryMediaArticleEO galleryMediaArticleEO = resolveGalleryMediaArticle(aArticleId);
		BCcGalleryMediaEO galleryMediaEO = galleryMediaArticleEO.getGalleryMedia();

		BCnPermissionLevel galleryMediaArticleCreationPermissionLevel = gallerySecurityResolver.resolveGalleryMediaArticleCreationPermissionLevel(
				sessionUser,
				galleryMediaEO.getGalleryMediaId());

		BCiGalleryMediaArticleItemOTO galleryMediaArticleItemOTO = resolveGalleryMediaArticleItem(
				sessionUser,
				galleryMediaArticleEO,
				null,
				galleryMediaArticleCreationPermissionLevel);

		return galleryMediaArticleItemOTO;
	}

	/**
	 * Resolves the gallery media article item
	 *
	 * @param aSessionUser the session user
	 * @param aGalleryMediaArticleEO the gallery media article EO
	 * @param aMemberMap the map with the members
	 * @param aGalleryMediaArticleCreationPermissionLevel the permission level
	 * @return the gallery media article item
	 */
	private BCiGalleryMediaArticleItemOTO resolveGalleryMediaArticleItem(
			BCiSessionUser aSessionUser,
			BCcGalleryMediaArticleEO aGalleryMediaArticleEO,
			Map<BCcMemberEO, BCiMemberExtendedInfoOTO> aMemberMap,
			BCnPermissionLevel aGalleryMediaArticleCreationPermissionLevel) {

		BCcArticleEO articleEO = aGalleryMediaArticleEO.getArticle();
		BCcMemberEO memberEO = articleEO.getMember();

		BCiMemberExtendedInfoOTO authorOTO = galleryTOResolver.resolveOTOMap(
				memberEO,
				aMemberMap,
				e -> memberTOResolver.getExtendedMemberInfo(aSessionUser, memberEO));

		BCnPermissionLevel galleryMediaArticleModificationPermissionLevel = gallerySecurityResolver.resolveGalleryMediaArticleModificationPermissionLevel(
				aSessionUser,
				articleEO.getArticleId());
		BCnPermissionLevel galleryMediaArticleArticleDeletionPermissionLevel = gallerySecurityResolver.resolveGalleryMediaArticleArticleDeletionPermissionLevel(
				aSessionUser,
				articleEO.getArticleId());
		BCnPermissionLevel galleryMediaArticleLikingPermissionLevel = gallerySecurityResolver.resolveGalleryMediaArticleLikingPermissionLevel(
				aSessionUser,
				articleEO.getArticleId());

		BCiGalleryMediaArticleItemOTO galleryMediaArticleItemOTO = galleryTOHelper.fillGalleryMediaArticleItemOTO(
				new BCcgdGalleryMediaArticleItemOTO(),
				aGalleryMediaArticleEO,
				authorOTO,
				aGalleryMediaArticleCreationPermissionLevel,
				galleryMediaArticleModificationPermissionLevel,
				galleryMediaArticleArticleDeletionPermissionLevel,
				galleryMediaArticleLikingPermissionLevel);
		return galleryMediaArticleItemOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.GALLERY_SECURITY_ACTION.CREATE_GALLERY_MEDIA_ARTICLE, paramName = "aNewGalleryMediaArticleITO.galleryMediaId")
	public BCcDataId createGalleryMediaArticle(BCiNewGalleryMediaArticleITO aNewGalleryMediaArticleITO) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();

		BCiGalleryDAO galleryDAO = daoManager.getGalleryDAO();
		BCiMemberDAO memberDAO = daoManager.getMemberDAO();

		BCcMemberEO memberEO = memberDAO.getMemberByUser(sessionUser.getUserId(), sessionUser.getCurrentDepartmentId());

		BCcGalleryMediaEO galleryMediaEO = galleryDAO.getGalleryMedia(
				aNewGalleryMediaArticleITO.getGalleryMediaId(),
				LockMode.PESSIMISTIC_WRITE);

		BCcArticleEO articleEO = articleTOResolver.createArticle(memberEO, null, aNewGalleryMediaArticleITO.getArticleText());

		BCcGalleryMediaArticleEO galleryMediaArticleEO = new BCcGalleryMediaArticleEO();
		galleryMediaArticleEO.setGalleryMedia(galleryMediaEO);
		galleryMediaArticleEO.setArticle(articleEO);

		galleryMediaArticleEO = galleryDAO.insertGalleryMediaArticle(galleryMediaArticleEO);

		activityCoreService.insertGalleryMediaArticleActivity(
				sessionUser,
				BCnCommunityActivityType.NEW_GALLERY_MEDIA_ARTICLE,
				galleryMediaArticleEO.getGalleryMediaArticleId());

		return galleryMediaArticleEO.getGalleryMediaArticleId();
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.GALLERY_SECURITY_ACTION.MODIFY_GALLERY_MEDIA_ARTICLE, paramName = "aChangedArticleITO.articleId")
	public void modifyGalleryMediaArticle(BCiChangedArticleITO aChangedArticleITO) {

		BCcGalleryMediaArticleEO galleryMediaArticleEO = resolveGalleryMediaArticle(aChangedArticleITO.getArticleId());
		BCcArticleEO articleEO = galleryMediaArticleEO.getArticle();

		if (!BCsObjectUtils.objectsEqual(aChangedArticleITO.getArticleText(), articleEO.getArticleText())) {
			articleTOResolver.updateArticle(articleEO, aChangedArticleITO);
		}
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.GALLERY_SECURITY_ACTION.DELETE_GALLERY_MEDIA_ARTICLE, paramName = ARTICLE_ID_PARAM_NAME)
	public void deleteGalleryMediaArticle(BCcDataId aArticleId, Long aChangeTimestamp) {

		BCiDaoManager daoManager = getDaoManager();
		BCiArticleDAO articleDAO = daoManager.getArticleDAO();
		BCiGalleryDAO galleryDAO = daoManager.getGalleryDAO();

		BCcGalleryMediaArticleEO galleryMediaArticleEO = resolveGalleryMediaArticle(aArticleId);
		BCcArticleEO articleEO = galleryMediaArticleEO.getArticle();

		articleEO.setChangeTimestamp(aChangeTimestamp);

		galleryDAO.deleteGalleryMediaArticle(galleryMediaArticleEO);
		articleDAO.deleteArticle(articleEO);
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.GALLERY_SECURITY_ACTION.LIKE_GALLERY_MEDIA_ARTICLE, paramName = ARTICLE_ID_PARAM_NAME)
	public Integer likeGalleryMediaArticle(BCcDataId aArticleId) {
		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiArticleDAO articleDAO = daoManager.getArticleDAO();

		BCcArticleEO articleEO = articleDAO.getArticle(aArticleId, LockMode.PESSIMISTIC_WRITE);
		Integer likeCount = articleTOResolver.likeArticle(sessionUser, articleEO);

		return likeCount;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.GALLERY_SECURITY_ACTION.VIEW_GALLERY_MEDIA_ARTICLE, paramName = ARTICLE_ID_PARAM_NAME)
	public BCiContentComplaintEmailOTO getGalleryMediaArticleComplaintEmail(BCcDataId aArticleId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiGalleryDAO galleryDAO = daoManager.getGalleryDAO();

		BCcGalleryMediaArticleEO galleryMediaArticleEO = galleryDAO.findGalleryMediaArticle(aArticleId);
		BCcGalleryMediaEO galleryMediaEO = galleryMediaArticleEO.getGalleryMedia();
		BCcGalleryEO galleryEO = galleryMediaEO.getGallery();

		BCcDataId galleryId = galleryEO.getGalleryId();
		BCcDataId galleryMediaId = galleryMediaEO.getGalleryMediaId();
		BCcDataId articleId = galleryMediaArticleEO.getArticleId();

		String galleryMediaArticleUrl = applicationLinkProvider.createGalleryMediaArticleLink(
				galleryId,
				galleryMediaId,
				articleId,
				galleryEO.getDepartment().getDepartment());

		BCiGalleryComplaintMailDataOTO galleryComplaintMailDataOTO = galleryTOHelper.fillGalleryMediaComplaintMailDataOTO(
				new BCcgdGalleryComplaintMailDataOTO(),
				galleryEO.getDepartment(),
				galleryMediaArticleUrl);

		BCiEmailConfigurationOTO emailConfigurationOTO = galleryComplaintMailService.prepareEmailConfiguration(galleryComplaintMailDataOTO);

		BCiContentComplaintEmailOTO contentComplaintEmailOTO = galleryTOHelper.fillGalleryMediaComplainEmailOTO(
				new BCcgdContentComplaintEmailOTO(),
				emailConfigurationOTO);

		return contentComplaintEmailOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.GALLERY_SECURITY_ACTION.VIEW_FAVOURITE_GALLERY_LIST)
	public BCiFavouriteGalleryBrowseViewOTO getFavouriteGalleryBrowseView(Integer aStartIndex, Integer aRecordCount) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiGallerySecurityCondition gallerySecurityCondition = gallerySecurityResolver.resolveGallerySecurityCondition(sessionUser, false);

		BCiGalleryDAO galleryDAO = getDaoManager().getGalleryDAO();
		BCiMemberDAO memberDAO = getDaoManager().getMemberDAO();
		BCcMemberEO memberEO = memberDAO.getMemberByUser(sessionUser.getUserId(), sessionUser.getCurrentDepartmentId());

		List<BCcGallerySettingEO> favouriteGallerySettingsEO = galleryDAO.getGallerySettingList(
				memberEO.getMemberId(),
				true,
				gallerySecurityCondition.getIsActive(),
				gallerySecurityCondition.getIsVisible(),
				aStartIndex,
				aRecordCount);

		BCcDataId[] gallerySettingFavouriteIdList = favouriteGallerySettingsEO.stream()
				.map(favouriteItem -> favouriteItem.getGallery().getGalleryId())
				.toArray(BCcDataId[]::new);

		Map<BCcDataId, Long> galleryMediaCountMap = galleryDAO.getGalleryMediaCountMap(
				gallerySettingFavouriteIdList,
				gallerySecurityCondition.getIsActive(),
				gallerySecurityCondition.getIsVisible());

		List<BCiFavouriteGalleryItemOTO> favouriteGalleryItemOTOList = favouriteGallerySettingsEO
				.stream()
				.sorted(Comparator.comparing(aItem -> aItem.getGallery().getGalleryName()))
				.map(favouriteSettingsItem -> {

					BCcDataId galleryId = favouriteSettingsItem.getGallery().getGalleryId();
					Integer galleryMediaItemCount = galleryMediaCountMap.getOrDefault(galleryId, 0L).intValue();

					BCigdFavouriteGalleryItemOTO favouriteItem = galleryTOHelper.fillFavouriteGalleryItemOTO(
							new BCcgdFavouriteGalleryItemOTO(),
							favouriteSettingsItem,
							galleryMediaItemCount);

					return favouriteItem;
				}).collect(Collectors.toList());

		Long gallerySettingFavouriteItemCount = galleryDAO.getGallerySettingCount(
				memberEO.getMemberId(),
				true,
				gallerySecurityCondition.getIsActive(),
				gallerySecurityCondition.getIsVisible());

		BCiFavouriteGalleryBrowseViewOTO favouriteGalleryBrowseViewOTO = galleryTOHelper.fillFavouriteGalleryBrowseViewOTO(
				new BCcgdFavouriteGalleryBrowseViewOTO(),
				favouriteGalleryItemOTOList,
				gallerySettingFavouriteItemCount);

		return favouriteGalleryBrowseViewOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.GALLERY_SECURITY_ACTION.VIEW_GALLERY_SEARCH_RESULT)
	public BCiGalleryBrowseViewOTO getGallerySearchResultBrowseView(
			String aSearchPattern, Integer aStartIndex, Integer aRecordCount) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiGalleryDAO galleryDAO = daoManager.getGalleryDAO();

		BCiGallerySecurityCondition gallerySecurityCondition = gallerySecurityResolver.resolveGallerySecurityCondition(sessionUser, false);

		List<BCcGalleryEO> galleryList = galleryDAO.getGalleryList(
				sessionUser.getCurrentDepartmentId(),
				aSearchPattern,
				gallerySecurityCondition.getIsActive(),
				gallerySecurityCondition.getIsVisible(),
				aStartIndex, aRecordCount);
		Long galleryCount = galleryDAO.getGalleryCount(
				sessionUser.getCurrentDepartmentId(),
				aSearchPattern,
				gallerySecurityCondition.getIsActive(), gallerySecurityCondition.getIsVisible());

		Map<BCcDataId, String> galleryDescriptionHighlightedMap = galleryDAO.getGalleryDescriptionHighlightedMap(aSearchPattern, galleryList);

		List<BCiGalleryItemOTO> galleryItemList = resolveGalleryItemList(
				sessionUser,
				gallerySecurityCondition,
				galleryList,
				aGalleryEO -> {
					String galleryDescription = galleryDescriptionHighlightedMap.get(aGalleryEO.getGalleryId());
					return StringUtils.isEmpty(galleryDescription) ? aGalleryEO.getGalleryDescription() : galleryDescription;
				});

		BCiGalleryBrowseViewOTO galleryBrowseViewOTO = galleryTOHelper.fillGalleryBrowseViewOTO(
				new BCcgdGalleryBrowseViewOTO(),
				galleryItemList,
				galleryCount,
				BCnPermissionLevel.HIDDEN);

		return galleryBrowseViewOTO;
	}

	private List<BCiGalleryItemOTO> resolveGalleryItemList(
			BCiSessionUser aSessionUser,
			BCiGallerySecurityCondition aGallerySecurityCondition,
			List<BCcGalleryEO> aGalleryList,
			Function<BCcGalleryEO, String> aGalleryDescriptionResolver) {

		BCiDaoManager daoManager = getDaoManager();
		BCiGalleryDAO galleryDAO = daoManager.getGalleryDAO();
		BCiMemberDAO memberDAO = daoManager.getMemberDAO();

		BCcMemberEO memberEO = memberDAO.getMemberByUser(aSessionUser.getUserId(), aSessionUser.getCurrentDepartmentId());

		BCcDataId[] galleryIds = aGalleryList.stream().map(BCcGalleryEO::getGalleryId).distinct().toArray(BCcDataId[]::new);

		Map<BCcDataId, Long> galleryArticleCountMap = galleryDAO.getGalleryArticleCountMap(
				galleryIds,
				aGallerySecurityCondition.getIsActive(),
				aGallerySecurityCondition.getIsVisible()
		);
		Map<BCcDataId, Long> galleryMediaCountMap = galleryDAO.getGalleryMediaCountMap(
				galleryIds,
				aGallerySecurityCondition.getIsActive(),
				aGallerySecurityCondition.getIsVisible()
		);
		List<BCcGallerySettingEO> gallerySettingList = galleryDAO.getGallerySettingList(
				memberEO.getMemberId(),
				aGallerySecurityCondition.getIsActive(),
				aGallerySecurityCondition.getIsVisible());

		Map<BCcDataId, BCcGallerySettingEO> gallerySettingMap = gallerySettingList.stream()
				.collect(Collectors.toMap(
						e -> e.getGallery().getGalleryId(),
						e -> e));

		List<BCiGalleryItemOTO> galleryItemList = aGalleryList.stream()
				.map(galleryEO -> resolveGalleryItem(
						aSessionUser,
						galleryEO,
						gallerySettingMap.get(galleryEO.getGalleryId()),
						aGalleryDescriptionResolver,
						galleryArticleCountMap,
						galleryMediaCountMap
				))
				.collect(Collectors.toList());

		return galleryItemList;
	}

	private BCiGalleryItemOTO resolveGalleryItem(
			BCiSessionUser aSessionUser,
			BCcGalleryEO aGalleryEO,
			BCcGallerySettingEO aGallerySettingEO,
			Function<BCcGalleryEO, String> aGalleryDescriptionResolver,
			Map<BCcDataId, Long> aGalleryArticleCountMap,
			Map<BCcDataId, Long> aGalleryMediaCountMap) {

		BCnPermissionLevel galleryModificationPermissionLevel = gallerySecurityResolver.resolveGalleryModificationPermissionLevel(
				aSessionUser,
				aGalleryEO.getGalleryId());
		BCnPermissionLevel galleryDeletionPermissionLevel = gallerySecurityResolver.resolveGalleryDeletionPermissionLevel(
				aSessionUser,
				aGalleryEO.getGalleryId());
		BCnPermissionLevel galleryActivityTogglingPermissionLevel = gallerySecurityResolver.resolveGalleryActivityTogglingPermissionLevel(
				aSessionUser,
				aGalleryEO.getGalleryId());
		BCnPermissionLevel galleryVisibilityTogglingPermissionLevel = gallerySecurityResolver.resolveGalleryVisibilityTogglingPermissionLevel(
				aSessionUser,
				aGalleryEO.getGalleryId());
		BCnPermissionLevel galleryFavouriteFlagTogglingPermissionLevel = gallerySecurityResolver.resolveGalleryFavouriteFlagTogglingPermissionLevel(
				aSessionUser,
				aGalleryEO.getGalleryId());

		BCiGalleryItemOTO galleryItemOTO = galleryTOHelper.fillGalleryItemOTO(
				new BCcgdGalleryItemOTO(),
				aGalleryEO,
				aGallerySettingEO,
				aGalleryDescriptionResolver.apply(aGalleryEO),
				aGalleryArticleCountMap,
				aGalleryMediaCountMap,
				galleryModificationPermissionLevel,
				galleryDeletionPermissionLevel,
				galleryActivityTogglingPermissionLevel,
				galleryVisibilityTogglingPermissionLevel,
				galleryFavouriteFlagTogglingPermissionLevel);

		return galleryItemOTO;
	}

	/**
	 * Resolves gallery media article according to the article identifier
	 *
	 * @param aArticleId Article identifier
	 * @return the gallery media article
	 */
	private BCcGalleryMediaArticleEO resolveGalleryMediaArticle(BCcDataId aArticleId) {

		BCiGalleryDAO galleryDAO = getDaoManager().getGalleryDAO();

		BCcGalleryMediaArticleEO galleryMediaArticleEO = galleryDAO.findGalleryMediaArticle(aArticleId);
		if (galleryMediaArticleEO == null) {
			throw new BCxDataNotFoundException("The gallery media article [" + aArticleId + "] wasn't found!");
		}

		return galleryMediaArticleEO;
	}

	private Integer likeGalleryMediaCount(BCiSessionUser aSessionUser, BCcGalleryMediaEO aGalleryMediaEO) {

		BCiMemberDAO memberDAO = getDaoManager().getMemberDAO();
		BCiGalleryDAO galleryDAO = getDaoManager().getGalleryDAO();

		BCcMemberEO memberEO = memberDAO.getMemberByUser(aSessionUser.getUserId(), aSessionUser.getCurrentDepartmentId());
		BCcGalleryMediaLikeEO galleryMediaLikeEO = galleryDAO.findGalleryMediaLike(aGalleryMediaEO.getGalleryMediaId(), memberEO.getMemberId());

		if (galleryMediaLikeEO != null) {
			throw new IllegalStateException(
					"The article [" + aGalleryMediaEO.getGalleryMediaId() + "] was already marked as like by the user [" + aSessionUser.getUserId()
							+ "]!");
		}

		galleryMediaLikeEO = new BCcGalleryMediaLikeEO();
		galleryMediaLikeEO.setGalleryMedia(aGalleryMediaEO);
		galleryMediaLikeEO.setMember(memberEO);

		galleryDAO.insertGalleryMediaLike(galleryMediaLikeEO);

		int likeCount = aGalleryMediaEO.getGalleryMediaLikeCollection().size();

		return likeCount;
	}

}
