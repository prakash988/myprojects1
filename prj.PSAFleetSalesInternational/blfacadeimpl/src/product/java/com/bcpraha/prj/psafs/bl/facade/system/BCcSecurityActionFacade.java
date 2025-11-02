package com.bcpraha.prj.psafs.bl.facade.system;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bcpraha.common.common.BCcgdKeyValueOTO;
import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.common.grid.BCcgdGridConfigFieldOTO;
import com.bcpraha.common.common.grid.BCcgdGridFieldDefinitionOTO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.common.common.grid.BCiGridFieldDefinitionOTO;
import com.bcpraha.common.common.grid.BCigdGridConfigFieldOTO;
import com.bcpraha.common.spring.common.async.BCiCommonAsyncProcessTaskExecutor;
import com.bcpraha.common.spring.security.access.Authorize;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.grid.BCnSecurityActionGridViewType;
import com.bcpraha.prj.psafs.bl.common.system.BCiSecurityActionFieldDefinition;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;
import com.bcpraha.prj.psafs.bl.common.to.system.BCiSecurityActionItemOTO;
import com.bcpraha.prj.psafs.bl.common.util.BCiSimpleExportDataCommand;
import com.bcpraha.prj.psafs.bl.core.metadata.BCcgdActionSecurityMetadata;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.core.system.BCiApplicationSystemInfoProvider;
import com.bcpraha.prj.psafs.bl.core.system.BCiSystemSecurityResolver;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonFacade;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCcgdSecurityActionBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCcgdSecurityActionGridConfigurationOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiSecurityActionBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiSecurityActionGridConfigurationOTO;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcApplicationVersionEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserRoleDefinitionEO;

/**
 * <p>
 * Title: {@link BCcSecurityActionFacade}
 * </p>
 * <p>
 * Description: Security Action Facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Prakash Gangappa
 * @date 19-04-2023 10:00
 */
@Service
public class BCcSecurityActionFacade extends BCcCommonFacade implements BCiSecurityActionFacade {

	@Autowired
	private BCcSecurityActionTOHelper securityActionTOHelper;

	@Autowired
	private BCiSystemSecurityResolver systemSecurityResolver;

	@Autowired
	private BCiApplicationSystemInfoProvider applicationSystemInfoProvider;

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SYSTEM_SECURITY_ACTION.VIEW_SECURITY_ACTION_LIST)
	public BCiSecurityActionBrowseViewOTO getSecurityActionBrowseView(BCcDataId aApplicationVersionId, BCiDataFilterITO<?> aDataFilter) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		List<BCiSecurityActionFieldDefinition> fieldDefinitionList = resolveSecurityActionFieldDefinitionList();

		BCcApplicationVersionEO applicationVersionEO;
		if (aApplicationVersionId == null) {
			applicationVersionEO = resolveDefaultApplicationVersion();
		}
		else {
			applicationVersionEO = systemDAO.getApplicationVersion(aApplicationVersionId, LockMode.NONE);
		}

		List<BCiSecurityActionItemOTO> securityActionItemList = systemDAO.getSecurityActionItemList(
				applicationVersionEO.getApplicationVersionId(),
				fieldDefinitionList,
				aDataFilter);

		Long securityActionItemCount = systemDAO.getSecurityActionItemCount(
				applicationVersionEO.getApplicationVersionId(),
				fieldDefinitionList,
				aDataFilter);

		BCnPermissionLevel securityActionListExportPermissionLevel = systemSecurityResolver.resolveSecurityActionListExportPermissionLevel(
				sessionUser);

		return securityActionTOHelper.fillSecurityActionBrowseViewOTO(
				new BCcgdSecurityActionBrowseViewOTO(),
				applicationVersionEO,
				securityActionItemList,
				securityActionItemCount,
				securityActionListExportPermissionLevel);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SYSTEM_SECURITY_ACTION.VIEW_SECURITY_ACTION_LIST)
	public BCiSecurityActionGridConfigurationOTO modifySecurityActionGridConfiguration(
			BCnSecurityActionGridViewType aViewType,
			BCiGridConfigurationOTO aGridConfigurationOTO) {

		List<BCiSecurityActionFieldDefinition> fieldDefinitionList = resolveSecurityActionFieldDefinitionList();
		List<BCiGridFieldDefinitionOTO> gridFieldDefinitionList = new ArrayList<>();
		for (BCiSecurityActionFieldDefinition fieldDefinition : fieldDefinitionList) {

			BCiGridFieldDefinitionOTO gridFieldDefinitionOTO = securityActionTOHelper.fillSecurityActionGridFieldDefinitionOTO(
					new BCcgdGridFieldDefinitionOTO(),
					fieldDefinition);
			gridFieldDefinitionList.add(gridFieldDefinitionOTO);

			BCigdGridConfigFieldOTO gridConfigFieldOTO = securityActionTOHelper.fillGridConfigFieldOTO(
					new BCcgdGridConfigFieldOTO(),
					gridFieldDefinitionOTO);
			aGridConfigurationOTO.getFields().add(gridConfigFieldOTO);
		}

		return securityActionTOHelper.fillSecurityActionGridConfigurationOTO(
				new BCcgdSecurityActionGridConfigurationOTO(),
				aGridConfigurationOTO,
				gridFieldDefinitionList);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<BCcDataId, String>> getAvailableApplicationVersionList() {

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
		List<BCcApplicationVersionEO> applicationVersionList = systemDAO.getApplicationVersionList();
		List<BCiKeyValueOTO<BCcDataId, String>> keyValueList = applicationVersionList.stream()
				.sorted(Comparator.reverseOrder())
				.map(applicationVersionEO -> securityActionTOHelper.fillKeyValueOTO(
						new BCcgdKeyValueOTO<>(),
						applicationVersionEO.getApplicationVersionId(),
						applicationVersionEO.getVersionNumber()))
				.collect(Collectors.toList());

		return keyValueList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SYSTEM_SECURITY_ACTION.EXPORT_SECURITY_ACTION_LIST)
	public String getSecurityActionBrowseExportAsyncProcess(BCcDataId aApplicationVersionId, BCiExportDataFilterITO<?> aFilter) {
		return getTransactionalAsyncProcessExecutor().createAsyncProcessTask((BCiCommonAsyncProcessTaskExecutor.BCiAsyncProcessTaskExecutorCommand<BCcDataId>) aProcessTask -> createSecurityActionBrowseExport(
				aApplicationVersionId,
				aFilter,
				aProcessTask));
	}

	/**
	 * @return the default application version
	 */
	private BCcApplicationVersionEO resolveDefaultApplicationVersion() {
		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		String applicationVersion = applicationSystemInfoProvider.getApplicationVersion();
		BCcApplicationVersionEO applicationVersionEO = systemDAO.findApplicationVersion(applicationVersion, LockMode.NONE);
		if (applicationVersionEO == null) {
			applicationVersionEO = systemDAO.findLastApplicationVersion();
		}
		if (applicationVersionEO == null) {
			throw new IllegalStateException("No application version exists!");
		}

		return applicationVersionEO;
	}

	private BCcDataId createSecurityActionBrowseExport(
			BCcDataId aApplicationVersionId,
			BCiExportDataFilterITO<?> aFilter,
			BCcProcessTask<BCcDataId> aProcessTask) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		List<BCiSecurityActionFieldDefinition> fieldDefinitionList = resolveSecurityActionFieldDefinitionList();

		return getDataExportExecutor().exportData(
				aFilter,
				aProcessTask,
				(BCiSimpleExportDataCommand) (filter -> systemDAO.getSecurityActionItemList(aApplicationVersionId, fieldDefinitionList, filter)));
	}

	private List<BCiSecurityActionFieldDefinition> resolveSecurityActionFieldDefinitionList() {

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		List<BCcUserRoleDefinitionEO> userRoleDefinitionList = systemDAO.getUserRoleDefinitionList(null);

		return userRoleDefinitionList.stream()
				.map(userRoleDefinitionEO -> new BCcSecurityActionFieldDefinition(
						userRoleDefinitionEO.getUserRoleCode(),
						userRoleDefinitionEO.getUserRoleDefinitionId(), userRoleDefinitionEO.getUserRole()))
				.collect(Collectors.toList());
	}

	private static final class BCcSecurityActionFieldDefinition implements BCiSecurityActionFieldDefinition {

		private final String fieldIndent;
		private final BCcDataId userRoleDefinitionId;
		private final BCnUserRole userRole;

		private BCcSecurityActionFieldDefinition(String aFieldIndent, BCcDataId aUserRoleDefinitionId, BCnUserRole aUserRole) {
			fieldIndent = aFieldIndent;
			userRoleDefinitionId = aUserRoleDefinitionId;
			userRole = aUserRole;
		}

		@Override
		public String getFieldIndent() {
			return fieldIndent;
		}

		@Override
		public BCcDataId getUserRoleDefinitionId() {
			return userRoleDefinitionId;
		}

		@Override
		public BCnUserRole getUserRole() {
			return userRole;
		}
	}

}
