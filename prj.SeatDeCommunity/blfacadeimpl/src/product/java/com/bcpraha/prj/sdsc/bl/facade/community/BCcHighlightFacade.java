package com.bcpraha.prj.sdsc.bl.facade.community;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bcpraha.common.common.BCiDocumentITO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.common.spring.security.access.Authorize;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdsc.bl.common.grid.BCnHighlightGridViewType;
import com.bcpraha.prj.sdsc.bl.common.to.community.highlight.BCiHighlightItemOTO;
import com.bcpraha.prj.sdsc.bl.common.util.BCiSimpleExportDataCommand;
import com.bcpraha.prj.sdsc.bl.common.view.BCnViewType;
import com.bcpraha.prj.sdsc.bl.common.view.BCnWidgetType;
import com.bcpraha.prj.sdsc.bl.core.community.highlight.BCiHighlightSecurityResolver;
import com.bcpraha.prj.sdsc.bl.core.metadata.BCcgdActionSecurityMetadata;
import com.bcpraha.prj.sdsc.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.sdsc.bl.core.system.BCiApplicationLinkProvider;
import com.bcpraha.prj.sdsc.bl.facade.common.BCcCommonFacade;
import com.bcpraha.prj.sdsc.bl.facade.community.article.BCiArticleTOResolver;
import com.bcpraha.prj.sdsc.bl.facade.community.highlight.BCcHighlightTOHelper;
import com.bcpraha.prj.sdsc.bl.facade.resource.BCiImageTOResolver;
import com.bcpraha.prj.sdsc.bl.facade.to.common.view.BCiViewConfigurationOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.highlight.BCcgdHighlightBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.highlight.BCcgdHighlightConfigurationOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.highlight.BCcgdHighlightOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.highlight.BCiChangedHighlightITO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.highlight.BCiHighlightBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.highlight.BCiHighlightConfigurationOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.highlight.BCiHighlightITO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.highlight.BCiHighlightOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.highlight.BCigdHighlightOTO;
import com.bcpraha.prj.sdsc.dal.dao.BCiDaoManager;
import com.bcpraha.prj.sdsc.dal.dao.community.highlight.BCiHighlightDAO;
import com.bcpraha.prj.sdsc.dal.dao.community.member.BCiMemberDAO;
import com.bcpraha.prj.sdsc.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.sdsc.dal.eo.community.article.BCcArticleEO;
import com.bcpraha.prj.sdsc.dal.eo.community.highlight.BCcHighlightEO;
import com.bcpraha.prj.sdsc.dal.eo.community.member.BCcMemberEO;
import com.bcpraha.prj.sdsc.dal.eo.resource.BCcImageEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcDepartmentEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcUserEO;

/**
 * <p>
 * Title: {@link BCcHighlightFacade}
 * </p>
 * <p>
 * Description: Highlight facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 01.03.2019 12:32
 */
@Service
public class BCcHighlightFacade extends BCcCommonFacade implements BCiHighlightFacade {

	private static final String HIGHLIGHT_ID_PARAM_NAME = "aHighlightId";

	@Autowired
	private BCiApplicationLinkProvider applicationLinkProvider;

	@Autowired
	private BCiImageTOResolver imageTOResolver;

	@Autowired
	private BCiArticleTOResolver articleTOResolver;

	@Autowired
	private BCcHighlightTOHelper highlightTOHelper;

	@Autowired
	private BCiHighlightSecurityResolver highlightSecurityResolver;

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.HIGHLIGHT_SECURITY_ACTION.VIEW_HIGHLIGHT, paramName = HIGHLIGHT_ID_PARAM_NAME)
	public BCiHighlightOTO getHighlight(BCcDataId aHighlightId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiHighlightDAO highlightDAO = daoManager.getHighlightDAO();

		BCcHighlightEO highlightEO = highlightDAO.getHighlight(aHighlightId, LockMode.NONE);
		BCigdHighlightOTO highlightOTO = highlightTOHelper.fillHighlightOTO(
				new BCcgdHighlightOTO(),
				applicationLinkProvider.isInternalLink(highlightEO.getLinkUrl()),
				highlightEO);

		return highlightOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.HIGHLIGHT_SECURITY_ACTION.VIEW_HIGHLIGHT_LIST)
	public BCiViewConfigurationOTO modifyHighlightListViewConfiguration(BCiViewConfigurationOTO aViewConfigurationOTO) {

		validateViewConfiguration(aViewConfigurationOTO, BCnViewType.HIGHLIGHT_LIST);

		BCiSessionUser sessionUser = getSessionUser();
		BCnPermissionLevel viewHighlightListPermissionLevel = highlightSecurityResolver.resolveHighlightListViewingPermissionLevel(sessionUser);

		Map<BCnWidgetType, BCnPermissionLevel> widgetPermissionLevelMap = new HashMap<>();
		widgetPermissionLevelMap.put(BCnWidgetType.HIGHLIGHT_LIST, viewHighlightListPermissionLevel);

		modifyViewConfiguration(aViewConfigurationOTO, widgetPermissionLevelMap, null);

		return aViewConfigurationOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.HIGHLIGHT_SECURITY_ACTION.VIEW_HIGHLIGHT_LIST)
	public BCiHighlightBrowseViewOTO getHighlightBrowseView(BCiDataFilterITO<?> aDataFilter) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiHighlightDAO highlightDAO = getDaoManager().getHighlightDAO();

		List<BCiHighlightItemOTO> highlightItemList = highlightDAO.getHighlightItemList(sessionUser.getCurrentDepartmentId(), aDataFilter);
		Long highlightItemCount = highlightDAO.getHighlightCount(sessionUser.getCurrentDepartmentId(), aDataFilter);

		BCnPermissionLevel viewHighlightListPermissionLevel = highlightSecurityResolver.resolveHighlightCreationPermissionLevel(sessionUser);

		BCiHighlightBrowseViewOTO highlightBrowseViewOTO = highlightTOHelper.fillHighlightBrowViewOTO(
				new BCcgdHighlightBrowseViewOTO(),
				highlightItemList,
				highlightItemCount,
				viewHighlightListPermissionLevel);

		return highlightBrowseViewOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.HIGHLIGHT_SECURITY_ACTION.VIEW_HIGHLIGHT_LIST)
	public BCiGridConfigurationOTO modifyHighlightGridConfiguration(
			BCnHighlightGridViewType aViewType, BCiGridConfigurationOTO aGridConfiguration) {
		return aGridConfiguration;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.HIGHLIGHT_SECURITY_ACTION.VIEW_HIGHLIGHT_LIST)
	public String getHighlightBrowseExportAsyncProcess(BCiExportDataFilterITO<?> aFilter) {

		String pId = getTransactionalAsyncProcessExecutor().<BCcDataId>createAsyncProcessTask(
				processTask -> createHighlightBrowseExport(aFilter, processTask));

		return pId;
	}

	private BCcDataId createHighlightBrowseExport(
			BCiExportDataFilterITO<?> aFilter,
			BCcProcessTask<BCcDataId> aProcessTask) {

		BCcDataId departmentId = getSessionUser().getCurrentDepartmentId();

		BCcDataId exportDocId = getDataExportExecutor().exportData(
				aFilter,
				aProcessTask,
				(BCiSimpleExportDataCommand) (filter -> getDaoManager().getHighlightDAO().getHighlightItemList(departmentId, filter)));

		return exportDocId;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.HIGHLIGHT_SECURITY_ACTION.VIEW_HIGHLIGHT_CONFIGURATION, paramName = HIGHLIGHT_ID_PARAM_NAME)
	public BCiHighlightConfigurationOTO getHighlightConfiguration(BCcDataId aHighlightId) {

		BCiSessionUser sessionUser = getSessionUser();
		BCnPermissionLevel highlightModificationPermissionLevel = highlightSecurityResolver.resolveHighlightModificationPermissionLevel(
				sessionUser,
				aHighlightId);
		BCnPermissionLevel highlightDeletionPermissionLevel = highlightSecurityResolver.resolveHighlightDeletionPermissionLevel(
				sessionUser,
				aHighlightId);

		BCiHighlightDAO highlightDAO = getDaoManager().getHighlightDAO();
		BCcHighlightEO highlightEO = highlightDAO.getHighlight(aHighlightId, LockMode.NONE);

		BCiHighlightConfigurationOTO highlightConfigurationOTO = highlightTOHelper.fillHighlightConfiguration(
				new BCcgdHighlightConfigurationOTO(),
				highlightEO,
				highlightModificationPermissionLevel,
				highlightDeletionPermissionLevel);

		return highlightConfigurationOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.HIGHLIGHT_SECURITY_ACTION.CREATE_HIGHLIGHT)
	public BCiHighlightConfigurationOTO getHighlightConfigurationDataForNewHighlight() {

		BCiHighlightConfigurationOTO newHighlightConfigurationOTO = highlightTOHelper.fillHighlightConfigurationForNewHighlight(
				new BCcgdHighlightConfigurationOTO(),
				BCnPermissionLevel.HIDDEN,
				BCnPermissionLevel.HIDDEN);

		return newHighlightConfigurationOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.HIGHLIGHT_SECURITY_ACTION.CREATE_HIGHLIGHT)
	public BCcDataId createNewHighlight(BCiHighlightITO aHighlightITO, BCiDocumentITO aImageITO) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiHighlightDAO highlightDAO = daoManager.getHighlightDAO();
		BCiMemberDAO memberDAO = daoManager.getMemberDAO();

		BCcDepartmentEO departmentEO = systemDAO.getDepartment(sessionUser.getCurrentDepartmentId());
		BCcUserEO userEO = systemDAO.getUser(sessionUser.getUserId(), LockMode.NONE);
		BCcMemberEO memberEO = memberDAO.getMemberByUser(userEO.getUserId(), sessionUser.getCurrentDepartmentId());

		BCcArticleEO articleEO = articleTOResolver.createArticle(memberEO, aHighlightITO.getTitle(), aHighlightITO.getText());

		BCcImageEO imageEO = imageTOResolver.uploadImage(sessionUser, aImageITO, null);

		BCcHighlightEO highlightEO = new BCcHighlightEO();
		highlightEO.setDepartment(departmentEO);
		highlightEO.setArticle(articleEO);
		highlightEO.setLinkUrl(aHighlightITO.getLinkUrl());
		highlightEO.setActive(aHighlightITO.isActive());
		highlightEO.setSortOrder(aHighlightITO.getSortOrder());
		highlightEO.setChangedAt(articleEO.getCreatedAt());
		highlightEO.setChangedBy(userEO);
		highlightEO.setArticle(articleEO);
		highlightEO.setImage(imageEO);

		highlightEO = highlightDAO.insertHighlight(highlightEO);

		return highlightEO.getHighlightId();
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.HIGHLIGHT_SECURITY_ACTION.MODIFY_HIGHLIGHT, paramName = "aChangedHighlightITO.highlightId")
	public void modifyHighlight(
			BCiChangedHighlightITO aChangedHighlightITO, BCiDocumentITO aImageITO) {

		if (aChangedHighlightITO.getImageId() == null && aImageITO == null) {
			throw new IllegalArgumentException("Image Id and ImageITO cannot be set to null at the same time.");
		}
		else if (aChangedHighlightITO.getImageId() != null && aImageITO != null) {
			throw new IllegalArgumentException("Either Image Id or ImageITO should be null, but both have values that are different of null.");
		}

		BCiSessionUser sessionUser = getSessionUser();

		BCiHighlightDAO highlightDAO = getDaoManager().getHighlightDAO();
		BCcHighlightEO highlightEO = highlightDAO.getHighlight(
				aChangedHighlightITO.getHighlightId(),
				LockMode.PESSIMISTIC_WRITE);

		Date currentDate = BCsDateTimeUtils.createCurrentDate();
		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
		BCcUserEO userEO = systemDAO.getUser(sessionUser.getUserId(), LockMode.NONE);

		boolean dataHasChanged = false;

		highlightEO.setChangeTimestamp(aChangedHighlightITO.getChangeTimestamp());

		// Check if the data has been changed.
		if (!BCsObjectUtils.objectsEqual(highlightEO.getLinkUrl(), aChangedHighlightITO.getLinkUrl())
				|| !BCsObjectUtils.objectsEqual(highlightEO.isActive(), aChangedHighlightITO.isActive())
				|| !BCsObjectUtils.objectsEqual(highlightEO.getSortOrder(), aChangedHighlightITO.getSortOrder())) {

			highlightEO.setLinkUrl(aChangedHighlightITO.getLinkUrl());
			highlightEO.setActive(aChangedHighlightITO.isActive());
			highlightEO.setSortOrder(aChangedHighlightITO.getSortOrder());
			dataHasChanged = true;
		}

		// Check if the data has been changed.
		BCcArticleEO articleEO = highlightEO.getArticle();
		if (!BCsObjectUtils.objectsEqual(articleEO.getArticleTitle(), aChangedHighlightITO.getTitle())
				|| !BCsObjectUtils.objectsEqual(articleEO.getArticleText(), aChangedHighlightITO.getText())) {

			articleEO.setArticleTitle(aChangedHighlightITO.getTitle());
			articleEO.setArticleText(aChangedHighlightITO.getText());
			articleEO.setChangedAt(currentDate);
			dataHasChanged = true;
		}

		if (aImageITO != null) {
			BCcImageEO imageEO = imageTOResolver.uploadImage(sessionUser, aImageITO, null);

			highlightEO.setImage(imageEO);
			dataHasChanged = true;
		}
		else {
			BCcImageEO imageEO = highlightEO.getImage();
			if (!BCsObjectUtils.objectsEqual(imageEO.getImageId(), aChangedHighlightITO.getImageId())) {
				throw new IllegalArgumentException("Invalid image id!");
			}
		}

		if (dataHasChanged) {
			highlightEO.setChangedBy(userEO);
			highlightEO.setChangedAt(currentDate);
		}
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.HIGHLIGHT_SECURITY_ACTION.DELETE_HIGHLIGHT, paramName = HIGHLIGHT_ID_PARAM_NAME)
	public void deleteHighlight(BCcDataId aHighlightId, Long aChangeTimestamp) {

		BCiHighlightDAO highlightDAO = getDaoManager().getHighlightDAO();

		BCcHighlightEO highlightEO = highlightDAO.getHighlight(aHighlightId, LockMode.PESSIMISTIC_WRITE);
		highlightEO.setChangeTimestamp(aChangeTimestamp);

		highlightDAO.deleteHighlight(highlightEO);
	}
}
