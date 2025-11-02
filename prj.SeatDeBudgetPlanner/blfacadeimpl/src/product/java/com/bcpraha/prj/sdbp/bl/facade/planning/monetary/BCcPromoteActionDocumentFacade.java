package com.bcpraha.prj.sdbp.bl.facade.planning.monetary;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

import javax.validation.constraints.NotNull;

import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bcpraha.common.common.BCcgdKeyValueOTO;
import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.common.spring.common.async.BCiCommonAsyncProcessTaskExecutor;
import com.bcpraha.common.spring.security.access.Authorize;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdbp.bl.common.grid.BCnPromoteActionDocumentGridViewType;
import com.bcpraha.prj.sdbp.bl.common.to.planning.monetary.action.BCiPromoteActionDocumentItemOTO;
import com.bcpraha.prj.sdbp.bl.common.util.BCiSimpleExportDataCommand;
import com.bcpraha.prj.sdbp.bl.core.metadata.BCcgdActionSecurityMetadata;
import com.bcpraha.prj.sdbp.bl.core.planning.monetary.action.BCiPromoteActionSecurityResolver;
import com.bcpraha.prj.sdbp.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.sdbp.bl.facade.common.BCcCommonFacade;
import com.bcpraha.prj.sdbp.bl.facade.planning.monetary.action.BCcPromoteActionDocumentTOHelper;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.document.BCcgdPromoteActionDocumentBrowseViewOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.document.BCcgdPromoteActionDocumentDetailOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.document.BCiChangedPromoteActionDocumentITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.document.BCiPromoteActionDocumentBrowseViewOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.document.BCiPromoteActionDocumentDetailOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.resource.BCiNewDataDocumentITO;
import com.bcpraha.prj.sdbp.dal.dao.BCiDaoManager;
import com.bcpraha.prj.sdbp.dal.dao.planning.monetary.BCiPromoteActionDAO;
import com.bcpraha.prj.sdbp.dal.dao.resource.BCiResourceDAO;
import com.bcpraha.prj.sdbp.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionDocumentEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionVersionEO;
import com.bcpraha.prj.sdbp.dal.eo.resource.BCcDocumentEO;
import com.bcpraha.prj.sdbp.dal.eo.system.BCcUserEO;

/**
 * <p>
 * Title: {@link BCcPromoteActionDocumentFacade}
 * </p>
 * <p>
 * Description: Promote action document facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author sergio.kriz
 * @date 3/10/2020 1:45 PM
 */
@Service
public class BCcPromoteActionDocumentFacade extends BCcCommonFacade implements BCiPromoteActionDocumentFacade {

	private static final String PROMOTE_ACTION_ID_PARAM_NAME = "aPromoteActionId";
	private static final String PROMOTE_ACTION_DOCUMENT_ID_PARAM_NAME = "aPromoteActionDocumentId";

	@Autowired
	private BCcPromoteActionDocumentTOHelper promoteActionDocumentTOHelper;

	@Autowired
	private BCiPromoteActionSecurityResolver promoteActionSecurityResolver;

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROMOTE_ACTION_SECURITY_ACTION.VIEW_PROMOTE_ACTION_DOCUMENT_LIST, paramName = PROMOTE_ACTION_ID_PARAM_NAME)
	public BCiPromoteActionDocumentBrowseViewOTO getPromoteActionDocumentBrowseView(
			BCcDataId aPromoteActionId,
			BCiDataFilterITO<?> aDataFilter) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiPromoteActionDAO promoteActionDAO = getDaoManager().getPromoteActionDAO();

		List<BCiPromoteActionDocumentItemOTO> promoteActionDocumentItemList = promoteActionDAO.getPromoteActionDocumentItemList(
				aPromoteActionId,
				aDataFilter);
		Long count = promoteActionDAO.getPromoteActionDocumentItemCount(aPromoteActionId, aDataFilter);

		BCnPermissionLevel promoteActionDocumentCreationPermissionLevel = promoteActionSecurityResolver.resolvePromoteActionDocumentCreationPermissionLevel(
				sessionUser,
				aPromoteActionId,
				null);

		BCnPermissionLevel promoteActionDocumentListExportPermissionLevel = promoteActionSecurityResolver.resolvePromoteActionDocumentListExportPermissionLevel(
				sessionUser,
				aPromoteActionId);

		BCiPromoteActionDocumentBrowseViewOTO promoteActionDocumentBrowseViewOTO = promoteActionDocumentTOHelper.fillPromoteActionDocumentBrowseViewOTO(
				new BCcgdPromoteActionDocumentBrowseViewOTO(),
				promoteActionDocumentItemList,
				count,
				promoteActionDocumentCreationPermissionLevel,
				promoteActionDocumentListExportPermissionLevel);

		return promoteActionDocumentBrowseViewOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROMOTE_ACTION_SECURITY_ACTION.VIEW_PROMOTE_ACTION_DOCUMENT_LIST, paramName = PROMOTE_ACTION_ID_PARAM_NAME)
	public BCiGridConfigurationOTO modifyPromoteActionDocumentGridConfiguration(
			BCcDataId aPromoteActionId,
			BCnPromoteActionDocumentGridViewType aViewType,
			BCiGridConfigurationOTO aGridConfiguration) {
		return aGridConfiguration;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROMOTE_ACTION_SECURITY_ACTION.VIEW_PROMOTE_ACTION_DOCUMENT_LIST, paramName = PROMOTE_ACTION_ID_PARAM_NAME)
	public String getPromoteActionDocumentBrowseExportAsyncProcess(BCcDataId aPromoteActionId, BCiExportDataFilterITO<?> aFilter) {

		String pId = this.getTransactionalAsyncProcessExecutor().createAsyncProcessTask((BCiCommonAsyncProcessTaskExecutor.BCiAsyncProcessTaskExecutorCommand<BCcDataId>) aProcessTask ->
				createPromoteActionDocumentBrowseExport(aPromoteActionId, aFilter, aProcessTask));

		return pId;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROMOTE_ACTION_SECURITY_ACTION.VIEW_PROMOTE_ACTION_DOCUMENT_LIST, paramName = PROMOTE_ACTION_ID_PARAM_NAME)
	public BCcDataId getPromoteActionDocumentBrowseExport(BCcDataId aPromoteActionId, BCiExportDataFilterITO<?> aFilter) {

		return createPromoteActionDocumentBrowseExport(aPromoteActionId, aFilter, null);
	}

	private BCcDataId createPromoteActionDocumentBrowseExport(
			final BCcDataId aPromoteActionId,
			BCiExportDataFilterITO<?> aFilter,
			BCcProcessTask<BCcDataId> aProcessTask) {

		BCiPromoteActionDAO promoteActionDAO = getDaoManager().getPromoteActionDAO();

		BCcDataId exportDocId = getDataExportExecutor().exportData(
				aFilter,
				aProcessTask,
				(BCiSimpleExportDataCommand) aExportDataFilterITO -> promoteActionDAO.getPromoteActionDocumentItemList(
						aPromoteActionId,
						aExportDataFilterITO));

		return exportDocId;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROMOTE_ACTION_SECURITY_ACTION.VIEW_PROMOTE_ACTION_DOCUMENT, paramName = PROMOTE_ACTION_DOCUMENT_ID_PARAM_NAME)
	public BCiPromoteActionDocumentDetailOTO getPromoteActionDocumentDetail(BCcDataId aPromoteActionDocumentId) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();
		BCiPromoteActionDAO promoteActionDAO = daoManager.getPromoteActionDAO();

		BCcPromoteActionDocumentEO promoteActionDocumentEO = promoteActionDAO.getPromoteActionDocument(aPromoteActionDocumentId, LockMode.NONE);

		BCnPermissionLevel promoteActionDocumentModificationPermissionLevel = promoteActionSecurityResolver.resolvePromoteActionDocumentModificationPermissionLevel(
				sessionUser,
				aPromoteActionDocumentId);
		BCnPermissionLevel promoteActionDocumentDeletionPermissionLevel = promoteActionSecurityResolver.resolvePromoteActionDocumentDeletionPermissionLevel(
				sessionUser,
				aPromoteActionDocumentId);

		BCiPromoteActionDocumentDetailOTO promoteActionDocumentDetailOTO = promoteActionDocumentTOHelper.fillPromoteActionDocumentDetailOTO(
				new BCcgdPromoteActionDocumentDetailOTO(),
				promoteActionDocumentEO,
				promoteActionDocumentModificationPermissionLevel,
				promoteActionDocumentDeletionPermissionLevel);

		return promoteActionDocumentDetailOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROMOTE_ACTION_SECURITY_ACTION.CREATE_PROMOTE_ACTION_DOCUMENT, paramName = "aPromoteActionVersionId")
	public BCiPromoteActionDocumentDetailOTO getPromoteActionDocumentDetailForNewDocument(BCcDataId aPromoteActionVersionId) {

		BCiPromoteActionDAO promoteActionDAO = getDaoManager().getPromoteActionDAO();
		BCcPromoteActionVersionEO promoteActionVersionEO = promoteActionDAO.getPromoteActionVersion(aPromoteActionVersionId, LockMode.NONE);

		BCnPermissionLevel promoteActionDocumentModificationPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel promoteActionDocumentDeletionPermissionLevel = BCnPermissionLevel.HIDDEN;

		BCiPromoteActionDocumentDetailOTO carDocumentDetailOTO = promoteActionDocumentTOHelper.fillPromoteActionDocumentDetailOTOForNewCarDocument(
				new BCcgdPromoteActionDocumentDetailOTO(),
				getSessionUser(),
				promoteActionVersionEO,
				promoteActionDocumentModificationPermissionLevel,
				promoteActionDocumentDeletionPermissionLevel);

		return carDocumentDetailOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROMOTE_ACTION_SECURITY_ACTION.CREATE_PROMOTE_ACTION_DOCUMENT, paramName = "aNewPromoteActionDocumentITO.dataId")
	public BCcDataId createPromoteActionDocument(BCiNewDataDocumentITO aNewPromoteActionDocumentITO) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiPromoteActionDAO promoteActionDAO = daoManager.getPromoteActionDAO();
		BCiResourceDAO resourceDAO = daoManager.getResourceDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcDataId promoteActionVersionId = aNewPromoteActionDocumentITO.getDataId();

		BCcPromoteActionVersionEO promoteActionVersionEO = promoteActionDAO.getPromoteActionVersion(promoteActionVersionId, LockMode.NONE);

		BCcDocumentEO documentEO;
		if (aNewPromoteActionDocumentITO.getDocumentId() == null) {
			documentEO = null;
		}
		else {
			documentEO = resourceDAO.getDocument(aNewPromoteActionDocumentITO.getDocumentId());
			documentEO.setTemporal(false);
		}

		BCcUserEO userEO = systemDAO.getUser(sessionUser.getUserId(), LockMode.NONE);

		BCcPromoteActionDocumentEO newPromoteActionDocumentEO = new BCcPromoteActionDocumentEO();
		newPromoteActionDocumentEO.setPromoteActionVersion(promoteActionVersionEO);
		newPromoteActionDocumentEO.setDescription(aNewPromoteActionDocumentITO.getDescription());
		newPromoteActionDocumentEO.setDocument(documentEO);
		newPromoteActionDocumentEO.setCreatedBy(userEO);
		newPromoteActionDocumentEO.setCreatedAt(BCsDateTimeUtils.createCurrentDate());

		newPromoteActionDocumentEO = promoteActionDAO.insertPromoteActionDocument(newPromoteActionDocumentEO);
		return newPromoteActionDocumentEO.getPromoteActionDocumentId();
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROMOTE_ACTION_SECURITY_ACTION.MODIFY_PROMOTE_ACTION_DOCUMENT, paramName = "aChangedPromoteActionDocumentITO.dataDocumentId")
	public void modifyPromoteActionDocument(BCiChangedPromoteActionDocumentITO aChangedPromoteActionDocumentITO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiPromoteActionDAO promoteActionDAO = daoManager.getPromoteActionDAO();
		BCiResourceDAO resourceDAO = daoManager.getResourceDAO();

		BCcPromoteActionDocumentEO promoteActionDocumentEO = promoteActionDAO.getPromoteActionDocument(
				aChangedPromoteActionDocumentITO.getDataDocumentId(),
				LockMode.PESSIMISTIC_WRITE);

		BCcPromoteActionVersionEO documentPromoteActionVersionEO = promoteActionDocumentEO.getPromoteActionVersion();
		BCcPromoteActionEO documentPromoteActionEO = documentPromoteActionVersionEO.getPromoteAction();
		BCcDataId promoteActionVersionId = aChangedPromoteActionDocumentITO.getPromoteActionVersionId();
		if (!promoteActionVersionId.equals(documentPromoteActionVersionEO.getPromoteActionVersionId())) {
			BCcPromoteActionVersionEO promoteActionVersionEO = promoteActionDAO.getPromoteActionVersion(
					promoteActionVersionId,
					LockMode.NONE);

			if (!promoteActionVersionEO.getPromoteAction().equals(documentPromoteActionEO)) {
				throw new IllegalArgumentException("Promote action document has different protote action!");
			}

			promoteActionDocumentEO.setPromoteActionVersion(promoteActionVersionEO);
		}

		BCcDocumentEO documentEO;
		if (aChangedPromoteActionDocumentITO.getDocumentId() == null) {
			documentEO = null;
		}
		else {
			documentEO = resourceDAO.getDocument(aChangedPromoteActionDocumentITO.getDocumentId());
			documentEO.setTemporal(false);
		}

		promoteActionDocumentEO.setDescription(aChangedPromoteActionDocumentITO.getDescription());
		promoteActionDocumentEO.setDocument(documentEO);
		promoteActionDocumentEO.setChangeTimestamp(aChangedPromoteActionDocumentITO.getChangeTimestamp());
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROMOTE_ACTION_SECURITY_ACTION.DELETE_PROMOTE_ACTION_DOCUMENT, paramName = PROMOTE_ACTION_DOCUMENT_ID_PARAM_NAME)
	public void deletePromoteActionDocument(BCcDataId aPromoteActionDocumentId, Long aChangeTimestamp) {
		BCiDaoManager daoManager = getDaoManager();
		BCiPromoteActionDAO promoteActionDAO = daoManager.getPromoteActionDAO();

		BCcPromoteActionDocumentEO carDocumentEO = promoteActionDAO.getPromoteActionDocument(
				aPromoteActionDocumentId,
				LockMode.PESSIMISTIC_WRITE);

		carDocumentEO.setChangeTimestamp(aChangeTimestamp);

		promoteActionDAO.deletePromoteActionDocument(carDocumentEO);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<BCcDataId, String>> getAvailablePromoteActionVersionList(
			@NotNull BCcDataId aPromoteActionId) {

		BCiPromoteActionDAO promoteActionDAO = getDaoManager().getPromoteActionDAO();
		BCcPromoteActionEO promoteActionEO = promoteActionDAO.getPromoteAction(aPromoteActionId, LockMode.NONE);

		List<BCiKeyValueOTO<BCcDataId, String>> result = promoteActionEO.getPromoteActionVersionCollection().stream()
				.sorted(Comparator.comparing(BCcPromoteActionVersionEO::getValidUntil).reversed())
				.map(aPromoteActionVersionEO -> promoteActionDocumentTOHelper.fillKeyValueOTO(
						new BCcgdKeyValueOTO<>(),
						aPromoteActionVersionEO.getPromoteActionVersionId(),
						aPromoteActionVersionEO.getVersionNumber().toString()))
				.collect(Collectors.toList());

		return result;
	}

}
