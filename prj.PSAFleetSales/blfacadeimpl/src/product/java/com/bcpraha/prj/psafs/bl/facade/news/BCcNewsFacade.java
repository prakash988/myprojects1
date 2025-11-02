package com.bcpraha.prj.psafs.bl.facade.news;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.common.spring.security.access.Authorize;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.common.util.exception.BCxDataNotFoundException;
import com.bcpraha.common.util.filter.BCcFilterBinaryCondition;
import com.bcpraha.common.util.filter.BCcFilterLogicalNode;
import com.bcpraha.common.util.filter.BCnComparisonOperator;
import com.bcpraha.common.util.filter.BCsFilterUtils;
import com.bcpraha.prj.psafs.bl.common.BCxInvalidDataException;
import com.bcpraha.prj.psafs.bl.common.grid.BCnNewsGridViewType;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.common.to.news.BCiNewsItemOTO;
import com.bcpraha.prj.psafs.bl.common.util.BCiSimpleExportDataCommand;
import com.bcpraha.prj.psafs.bl.core.metadata.BCcgdActionSecurityMetadata;
import com.bcpraha.prj.psafs.bl.core.news.BCiNewsSecurityCondition;
import com.bcpraha.prj.psafs.bl.core.news.BCiNewsSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonFacade;
import com.bcpraha.prj.psafs.bl.facade.to.news.BCcgdNewsBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.news.BCcgdNewsDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.news.BCcgdNewsOverviewItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.news.BCcgdNewsOverviewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.news.BCiChangedNewsITO;
import com.bcpraha.prj.psafs.bl.facade.to.news.BCiNewNewsITO;
import com.bcpraha.prj.psafs.bl.facade.to.news.BCiNewsBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.news.BCiNewsDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.news.BCiNewsOverviewItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.news.BCiNewsOverviewOTO;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.news.BCiNewsDAO;
import com.bcpraha.prj.psafs.dal.dao.resource.BCiResourceDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.news.BCcNewsDocumentEO;
import com.bcpraha.prj.psafs.dal.eo.news.BCcNewsEO;
import com.bcpraha.prj.psafs.dal.eo.news.BCcNewsUserRoleEO;
import com.bcpraha.prj.psafs.dal.eo.resource.BCcDocumentEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserRoleDefinitionEO;

/**
 * <p>
 * Title: {@link BCcNewsFacade}
 * </p>
 * <p>
 * Description: News facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev$
 * @date 13.2.2013 9:23:22
 */
@Service
public class BCcNewsFacade extends BCcCommonFacade implements BCiNewsFacade {

	private static final String NEWS_ID_PARAM_NAME = "aNewsId";

	@Autowired
	private BCcNewsTOHelper newsTOHelper;

	@Autowired
	private BCiNewsSecurityResolver newsSecurityResolver;

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.NEWS_SECURITY_ACTION.VIEW_NEWS_LIST)
	public BCiNewsBrowseViewOTO getNewsBrowseView(BCiDataFilterITO<?> aDataFilter) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();
		BCiNewsDAO newsDAO = daoManager.getNewsDAO();

		BCiNewsSecurityCondition newsSecurityCondition = newsSecurityResolver.resolveNewsSecurityCondition(sessionUser, false);
		if (newsSecurityCondition == null) {
			throw new AccessDeniedException("The user is not allowed to view news!");
		}

		List<BCiNewsItemOTO> newsList = newsDAO.getNewsItemList(
				sessionUser.getCurrentMandantId(),
				sessionUser.getUserId(),
				newsSecurityCondition.getUserRoleFilter(),
				newsSecurityCondition.isShowOnlyActiveNews(),
				newsSecurityCondition.getNewsDisplayDate(),
				aDataFilter);
		Long newsCount = newsDAO.getNewsCount(
				sessionUser.getCurrentMandantId(),
				sessionUser.getUserId(),
				newsSecurityCondition.getUserRoleFilter(),
				newsSecurityCondition.isShowOnlyActiveNews(),
				newsSecurityCondition.getNewsDisplayDate(),
				aDataFilter);

		BCnPermissionLevel newsViewingPermissionLevel = newsSecurityResolver.resolveNewsViewingPermissionLevel(sessionUser, null, null);
		BCnPermissionLevel newsCreationPermissionLevel = newsSecurityResolver.resolveNewsCreationPermissionLevel(sessionUser);
		BCnPermissionLevel newsModificationPermissionLevel = newsSecurityResolver.resolveNewsModificationPermissionLevel(sessionUser, null);
		BCnPermissionLevel newsListExportPermissionLevel = newsSecurityResolver.resolveNewsListExportPermissionLevel(sessionUser);

		BCiNewsBrowseViewOTO newsBrowseViewOTO = newsTOHelper.fillNewsBrowseViewOTO(
				new BCcgdNewsBrowseViewOTO(),
				newsList,
				newsCount,
				newsViewingPermissionLevel,
				newsCreationPermissionLevel,
				newsModificationPermissionLevel,
				newsListExportPermissionLevel);

		return newsBrowseViewOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.NEWS_SECURITY_ACTION.VIEW_NEWS_LIST)
	public BCiGridConfigurationOTO modifyNewsGridConfiguration(BCnNewsGridViewType aViewType, BCiGridConfigurationOTO aGridConfiguration) {

		BCcFilterLogicalNode logicalNode = (BCcFilterLogicalNode) aGridConfiguration.getSimpleCriteria();

		BCcFilterBinaryCondition<Boolean> isActiveCondition = BCsFilterUtils.createCondition(
				BCcgTOMetadata.NEWS_NEWS_ITEM_OTO.IS_ACTIVE,
				BCnComparisonOperator.EQUALS,
				true);
		logicalNode.getChildList().add(isActiveCondition);

		return aGridConfiguration;
	}

	@Override
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	@Authorize(actionName = BCcgdActionSecurityMetadata.NEWS_SECURITY_ACTION.EXPORT_NEWS_LIST)
	public String getNewsBrowseExportAsyncProcess(final BCiExportDataFilterITO<?> aFilter) {
		String pId = getTransactionalAsyncProcessExecutor().<BCcDataId>createAsyncProcessTask(aProcessTask -> createNewsBrowseExport(
				aFilter,
				aProcessTask));
		return pId;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.NEWS_SECURITY_ACTION.EXPORT_NEWS_LIST)
	public BCcDataId getNewsBrowseExport(BCiExportDataFilterITO<?> aFilter) {
		return createNewsBrowseExport(aFilter, null);
	}

	/**
	 * @param aFilter data filter
	 * @param aProcessTask process task writable object of asynchronous process
	 * @return identifier of stored export document
	 */
	private BCcDataId createNewsBrowseExport(BCiExportDataFilterITO<?> aFilter, BCcProcessTask<BCcDataId> aProcessTask) {

		final BCiSessionUser sessionUser = getSessionUser();
		final BCiNewsDAO newsDAO = getDaoManager().getNewsDAO();

		final BCcDataId mandantId = sessionUser.getCurrentMandantId();
		final BCcDataId currentUserId = sessionUser.getUserId();

		final BCiNewsSecurityCondition newsSecurityCondition = newsSecurityResolver.resolveNewsSecurityCondition(sessionUser, false);

		BCcDataId exportDocId = getDataExportExecutor().exportData(
				aFilter,
				aProcessTask,
				(BCiSimpleExportDataCommand) (filter -> newsDAO.getNewsItemList(
						mandantId,
						currentUserId,
						newsSecurityCondition.getUserRoleFilter(),
						newsSecurityCondition.isShowOnlyActiveNews(),
						newsSecurityCondition.getNewsDisplayDate(),
						filter)));

		return exportDocId;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.NEWS_SECURITY_ACTION.VIEW_NEWS_OVERVIEW)
	public BCiNewsOverviewOTO getNewsOverview() {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();
		BCiNewsDAO newsDAO = daoManager.getNewsDAO();

		Date newsDisplayDate = BCsDateTimeUtils.createCurrentDate();
		BCiNewsSecurityCondition newsSecurityCondition = newsSecurityResolver.resolveNewsSecurityCondition(sessionUser, false);

		List<BCcNewsEO> newsList = newsDAO.getNewsList(
				sessionUser.getCurrentMandantId(),
				newsSecurityCondition.getUserRoleFilter(),
				true,
				newsDisplayDate);

		List<BCiNewsOverviewItemOTO> newsItemList = new ArrayList<>(newsList.size());
		for (BCcNewsEO newsEO : newsList) {
			BCiNewsOverviewItemOTO newsOverviewItemOTO = newsTOHelper.fillNewsOverviewItemOTO(new BCcgdNewsOverviewItemOTO(), newsEO);
			newsItemList.add(newsOverviewItemOTO);
		}

		BCiNewsOverviewOTO newsOverviewOTO = newsTOHelper.fillNewsOverviewOTO(new BCcgdNewsOverviewOTO(), newsItemList);
		return newsOverviewOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.NEWS_SECURITY_ACTION.VIEW_NEWS, paramName = NEWS_ID_PARAM_NAME)
	public BCiNewsDetailOTO getNewsDetail(BCcDataId aNewsId) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();
		BCiNewsDAO newsDAO = daoManager.getNewsDAO();

		BCcNewsEO newsEO = newsDAO.getNews(aNewsId, LockMode.NONE);

		BCnPermissionLevel newsModificationPermissionLevel = newsSecurityResolver.resolveNewsModificationPermissionLevel(sessionUser, aNewsId);
		BCnPermissionLevel newsDeletionPermissionLevel = newsSecurityResolver.resolveNewsDeletionPermissionLevel(sessionUser, aNewsId);

		BCiNewsDetailOTO newsDetailOTO = newsTOHelper.fillNewsDetailOTO(
				new BCcgdNewsDetailOTO(),
				newsEO,
				newsModificationPermissionLevel,
				newsDeletionPermissionLevel);

		return newsDetailOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.NEWS_SECURITY_ACTION.VIEW_NEWS_DOCUMENT, paramName = NEWS_ID_PARAM_NAME)
	public BCcDataId getNewsDocumentId(BCcDataId aNewsId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiNewsDAO newsDAO = daoManager.getNewsDAO();

		BCcNewsEO newsEO = newsDAO.getNews(aNewsId, LockMode.NONE);

		BCcDataId documentId = null;
		Collection<BCcNewsDocumentEO> newsDocumentCollection = newsEO.getNewsDocumentCollection();
		for (BCcNewsDocumentEO newsDocumentEO : newsDocumentCollection) {
			if (documentId != null) {
				throw new IllegalStateException("Only one document can be assigned to the \"news\"!");
			}
			documentId = newsDocumentEO.getDocument().getDocumentId();
		}

		if (documentId == null) {
			throw new BCxDataNotFoundException("No document for the news [" + aNewsId + "] has been found!");
		}

		return documentId;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.NEWS_SECURITY_ACTION.CREATE_NEWS)
	public BCiNewsDetailOTO getNewsDetailForNewNews() {

		BCnPermissionLevel newsModificationPermissionLevel = BCnPermissionLevel.ENABLED;
		BCnPermissionLevel newsDeletionPermissionLevel = BCnPermissionLevel.HIDDEN;

		BCiNewsDetailOTO newsDetailOTO = newsTOHelper.fillNewsDetailOTOForNewNews(
				new BCcgdNewsDetailOTO(),
				newsModificationPermissionLevel,
				newsDeletionPermissionLevel);

		return newsDetailOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.NEWS_SECURITY_ACTION.CREATE_NEWS)
	public BCcDataId createNews(BCiNewNewsITO aNewNewsITO) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiNewsDAO newsDAO = daoManager.getNewsDAO();

		/* Data loading */
		BCcMandantEO mandantEO = systemDAO.getMandant(sessionUser.getCurrentMandantId());

		Date validSince = BCsDateTimeUtils.resolveStartOfDay(
				aNewNewsITO.getValidSince(),
				sessionUser.getCurrentTimeZone(),
				sessionUser.getCurrentLocale());

		Date validUntil = BCsDateTimeUtils.resolveEndOfDay(
				aNewNewsITO.getValidUntil(),
				sessionUser.getCurrentTimeZone(),
				sessionUser.getCurrentLocale());

		/* New entities */
		BCcNewsEO newsEO = new BCcNewsEO();
		newsEO.setMandant(mandantEO);
		newsEO.setTitle(aNewNewsITO.getTitle());
		newsEO.setDescription(aNewNewsITO.getDescription());
		newsEO.setActive(aNewNewsITO.getIsActive());
		newsEO.setValidSince(validSince);
		newsEO.setValidUntil(validUntil);

		newsEO = newsDAO.insertNews(newsEO);
		updateNewsDocument(newsEO, aNewNewsITO.getDocumentId());
		updateNewsUserRoles(newsEO, aNewNewsITO.getAllowedUserRoleList());

		return newsEO.getNewsId();
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.NEWS_SECURITY_ACTION.MODIFY_NEWS, paramName = "aChangedNewsITO.getNewsId()")
	public void modifyNews(BCiChangedNewsITO aChangedNewsITO) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiNewsDAO newsDAO = daoManager.getNewsDAO();

		BCcDataId newsId = aChangedNewsITO.getNewsId();

		/* Data loading */
		BCcNewsEO newsEO = newsDAO.getNews(newsId, LockMode.PESSIMISTIC_WRITE);

		Date validSince = BCsDateTimeUtils.resolveStartOfDay(
				aChangedNewsITO.getValidSince(),
				sessionUser.getCurrentTimeZone(),
				sessionUser.getCurrentLocale());
		Date validUntil = BCsDateTimeUtils.resolveEndOfDay(
				aChangedNewsITO.getValidUntil(),
				sessionUser.getCurrentTimeZone(),
				sessionUser.getCurrentLocale());

		/* Update entities */
		newsEO.setTitle(aChangedNewsITO.getTitle());
		newsEO.setDescription(aChangedNewsITO.getDescription());
		newsEO.setActive(aChangedNewsITO.getIsActive());
		newsEO.setValidSince(validSince);
		newsEO.setValidUntil(validUntil);
		newsEO.setChangeTimestamp(aChangedNewsITO.getChangeTimestamp());

		updateNewsDocument(newsEO, aChangedNewsITO.getDocumentId());
		updateNewsUserRoles(newsEO, aChangedNewsITO.getAllowedUserRoleList());
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.NEWS_SECURITY_ACTION.DELETE_NEWS, paramName = NEWS_ID_PARAM_NAME)
	public void deleteNews(BCcDataId aNewsId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiNewsDAO newsDAO = daoManager.getNewsDAO();

		/* Data loading */
		BCcNewsEO newsEO = newsDAO.getNews(aNewsId, LockMode.PESSIMISTIC_WRITE);

		newsDAO.deleteNews(newsEO);
	}

	/**
	 * @return list of available user roles
	 */
	@Override
	@Transactional(propagation = Propagation.NEVER)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCnUserRole> getAvailableUserRoleList() {
		return this.resolveAvailableUserRoleList();
	}

	/**
	 * Resolves list of available user roles
	 *
	 * @return list of available user roles
	 */
	private List<BCnUserRole> resolveAvailableUserRoleList() {
		return Arrays.asList(
				BCnUserRole.SUPERVISOR,
				BCnUserRole.MANAGEMENT,
				BCnUserRole.BACK_OFFICE,
				BCnUserRole.HEAD_OF_KEY_ACCOUNT_MANAGER,
				BCnUserRole.KEY_ACCOUNT_MANAGER,
				BCnUserRole.HEAD_OF_MANDANT_DEALERS,
				BCnUserRole.HEAD_OF_B2B_SMALL_FLEET,
				BCnUserRole.B2B_SMALL_FLEET,
				BCnUserRole.READ_ONLY,
				BCnUserRole.CALL_CENTER,
				BCnUserRole.SALES_MANAGER,
				BCnUserRole.SALESMAN,
				BCnUserRole.MANAGING_CLERK,
				BCnUserRole.MAIN_CUSTOMER_USER,
				BCnUserRole.CUSTOMER_USER);
	}

	/**
	 * Updates "news" document
	 *
	 * @param aNewsEO News EO
	 * @param aDocumentId Identifier of the document
	 */
	private void updateNewsDocument(BCcNewsEO aNewsEO, BCcDataId aDocumentId) {

		BCiNewsDAO newsDAO = getDaoManager().getNewsDAO();

		Collection<BCcNewsDocumentEO> newsDocumentCollection = aNewsEO.getNewsDocumentCollection();

		if (aDocumentId == null) {
			List<BCcNewsDocumentEO> newsDocumentList = new ArrayList<>(newsDocumentCollection);
			for (BCcNewsDocumentEO newsDocumentEO : newsDocumentList) {
				newsDAO.deleteNewsDocument(newsDocumentEO);
			}
		}
		else {
			boolean documentFound = false;
			for (BCcNewsDocumentEO newsDocumentEO : newsDocumentCollection) {
				BCcDocumentEO documentEO = newsDocumentEO.getDocument();
				if (BCsObjectUtils.objectsEqual(aDocumentId, documentEO.getDocumentId())) {
					documentFound = true;
				}
			}

			if (documentFound) {
				return;
			}

			BCiResourceDAO resourceDAO = getDaoManager().getResourceDAO();

			BCcDocumentEO documentEO = resourceDAO.getDocument(aDocumentId);
			documentEO.setTemporal(false);

			List<BCcNewsDocumentEO> newsDocumentList = new ArrayList<>(newsDocumentCollection);
			for (BCcNewsDocumentEO newsDocumentEO : newsDocumentList) {
				newsDAO.deleteNewsDocument(newsDocumentEO);
			}

			BCcNewsDocumentEO newNewsDocumentEO = new BCcNewsDocumentEO();
			newNewsDocumentEO.setNews(aNewsEO);
			newNewsDocumentEO.setDocument(documentEO);

			newsDAO.insertNewsDocument(newNewsDocumentEO);
		}
	}

	/**
	 * Updates "news" user roles
	 *
	 * @param aNewsEO News EO
	 * @param aNewsUserRoleList List of "news" user roles
	 */
	private void updateNewsUserRoles(BCcNewsEO aNewsEO, List<BCnUserRole> aNewsUserRoleList) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiNewsDAO newsDAO = daoManager.getNewsDAO();

		Set<BCnUserRole> userRoleSet;
		if (aNewsUserRoleList == null) {
			userRoleSet = new HashSet<>();
		}
		else {
			userRoleSet = new HashSet<>(aNewsUserRoleList);
		}

		/* Analyse user roles */
		Collection<BCcNewsUserRoleEO> newsUserRoleCollection = aNewsEO.getNewsUserRoleCollection();
		Set<BCcNewsUserRoleEO> newsUserRoleToDeleteSet = new HashSet<>(newsUserRoleCollection.size());

		for (BCcNewsUserRoleEO newsUserRoleEO : newsUserRoleCollection) {
			BCnUserRole userRole = newsUserRoleEO.getUserRoleDefinition().getUserRole();
			if (!userRoleSet.remove(userRole)) {
				newsUserRoleToDeleteSet.add(newsUserRoleEO);
			}
		}

		/* Delete removed user roles */
		for (BCcNewsUserRoleEO newsUserRoleEO : newsUserRoleToDeleteSet) {
			newsUserRoleCollection.remove(newsUserRoleEO);
			newsDAO.deleteNewsUserRole(newsUserRoleEO);
		}

		/* Insert new user roles */
		if (!userRoleSet.isEmpty()) {
			List<BCnUserRole> availableUserRoleList = resolveAvailableUserRoleList();

			for (BCnUserRole userRole : userRoleSet) {

				if (!availableUserRoleList.contains(userRole)) {
					throw new BCxInvalidDataException("Unsupported user role [" + userRole + "]!");
				}

				BCcUserRoleDefinitionEO userRoleDefinitionEO = systemDAO.getUserRoleDefinition(userRole);

				BCcNewsUserRoleEO newUserRoleEO = new BCcNewsUserRoleEO();
				newUserRoleEO.setNews(aNewsEO);
				newUserRoleEO.setUserRoleDefinition(userRoleDefinitionEO);

				newsUserRoleCollection.add(newUserRoleEO);
			}
		}
	}
}
