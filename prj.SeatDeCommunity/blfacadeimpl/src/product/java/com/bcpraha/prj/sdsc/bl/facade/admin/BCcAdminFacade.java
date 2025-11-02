package com.bcpraha.prj.sdsc.bl.facade.admin;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.common.resmng.i18n.BCsResourceManagementUtils;
import com.bcpraha.common.spring.orm.concurrency.BCiTransactionalConcurrencyMediator;
import com.bcpraha.common.spring.security.access.Authorize;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.common.util.exception.BCxDataNotFoundException;
import com.bcpraha.lib.quartz.bl.common.metadata.BCcgdQuartzSecurityMetadata;
import com.bcpraha.lib.quartz.bl.facade.job.BCiQuartzTOResolver;
import com.bcpraha.lib.quartz.bl.facade.to.job.BCiQuartzJobBrowseViewOTO;
import com.bcpraha.lib.quartz.bl.facade.to.job.BCiQuartzJobDetailOTO;
import com.bcpraha.lib.quartz.bl.facade.to.job.BCiQuartzJobITO;
import com.bcpraha.prj.sdsc.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdsc.bl.common.admin.BCnAdministrationConsoleAction;
import com.bcpraha.prj.sdsc.bl.common.grid.BCnMailingListGridViewType;
import com.bcpraha.prj.sdsc.bl.common.grid.BCnUserAccountGroupGridViewType;
import com.bcpraha.prj.sdsc.bl.common.system.BCnMailingListType;
import com.bcpraha.prj.sdsc.bl.common.system.BCnUserState;
import com.bcpraha.prj.sdsc.bl.common.to.admin.BCiMailingListFlatItemOTO;
import com.bcpraha.prj.sdsc.bl.common.to.admin.BCiUserAccountGroupFlatItemOTO;
import com.bcpraha.prj.sdsc.bl.common.util.BCiSimpleExportDataCommand;
import com.bcpraha.prj.sdsc.bl.common.view.BCnViewType;
import com.bcpraha.prj.sdsc.bl.common.view.BCnWidgetType;
import com.bcpraha.prj.sdsc.bl.core.common.admin.BCiAdminSecurityResolver;
import com.bcpraha.prj.sdsc.bl.core.common.admin.BCiQuartzJobSecurityResolver;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.BCiCompetitionProviders;
import com.bcpraha.prj.sdsc.bl.core.extsys.dwh.BCiExternalDwhProvider;
import com.bcpraha.prj.sdsc.bl.core.metadata.BCcgdActionSecurityMetadata;
import com.bcpraha.prj.sdsc.bl.core.prize.BCiPrizeCoreService;
import com.bcpraha.prj.sdsc.bl.core.sales.BCiSaleRegistrationCoreService;
import com.bcpraha.prj.sdsc.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.sdsc.bl.core.system.BCiSystemCoreService;
import com.bcpraha.prj.sdsc.bl.facade.common.BCcCommonFacade;
import com.bcpraha.prj.sdsc.bl.facade.common.BCsFacadeValidationUtils;
import com.bcpraha.prj.sdsc.bl.facade.community.report.BCiForumTopicArticleReportService;
import com.bcpraha.prj.sdsc.bl.facade.system.BCcSystemTOResolver;
import com.bcpraha.prj.sdsc.bl.facade.to.admin.BCcgdAdministrationConsoleActionItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.admin.BCcgdAdministrationConsoleOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.admin.BCcgdUserAccountGroupBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.admin.BCcgdUserAccountGroupItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.admin.BCiAdministrationConsoleActionItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.admin.BCiAdministrationConsoleITO;
import com.bcpraha.prj.sdsc.bl.facade.to.admin.BCiAdministrationConsoleOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.admin.BCiUserAccountGroupBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.admin.BCiUserAccountGroupCreationDataITO;
import com.bcpraha.prj.sdsc.bl.facade.to.admin.BCiUserAccountGroupItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.admin.forum.BCcgdForumTopicArticleReportDataTO;
import com.bcpraha.prj.sdsc.bl.facade.to.admin.forum.BCcgdForumTopicArticleReportItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.admin.forum.BCcgdForumTopicReportGroupItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.admin.forum.BCiForumTopicArticleReportDataTO;
import com.bcpraha.prj.sdsc.bl.facade.to.admin.forum.BCiForumTopicArticleReportItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.admin.forum.BCiForumTopicReportGroupItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.admin.mail.BCcgdMailingListBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.admin.mail.BCcgdMailingListContextDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.admin.mail.BCcgdMailingListItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.admin.mail.BCiMailingListBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.admin.mail.BCiMailingListContextDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.admin.mail.BCiMailingListItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.common.metadata.BCcgFacadeTOMetadata;
import com.bcpraha.prj.sdsc.bl.facade.to.common.view.BCiViewConfigurationOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.common.view.BCiWidgetContextDataOTO;
import com.bcpraha.prj.sdsc.dal.dao.BCiDaoManager;
import com.bcpraha.prj.sdsc.dal.dao.community.forum.BCiForumDAO;
import com.bcpraha.prj.sdsc.dal.dao.salesman.BCiSalesmanDAO;
import com.bcpraha.prj.sdsc.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.sdsc.dal.eo.community.forum.BCcForumTopicArticleEO;
import com.bcpraha.prj.sdsc.dal.eo.community.forum.BCcForumTopicEO;
import com.bcpraha.prj.sdsc.dal.eo.salesman.BCcSalesmanEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcDepartmentEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcMailingListEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcMailingListItemEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcUserAccountGroupEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcUserAccountGroupItemEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcUserEO;

/**
 * <p>
 * Title: {@link BCcAdminFacade}
 * </p>
 * <p>
 * Description: Admin facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 22.05.2017 14:33
 */
@Service
public class BCcAdminFacade extends BCcCommonFacade implements BCiAdminFacade {

	private static final String QUARTZ_JOB_ID_PARAM_NAME = "aQuartzJobId";
	private static final String USER_USER_ACCOUNT_GROUP_ID_PARAM_NAME = "aUserAccountGroupId";
	private static final String MAILING_LIST_ID_PARAM_NAME = "aMailingListId";

	private static final String MAILING_LIST_ITEM_ID_PARAM_NAME = "aMailingListItemId";

	@Autowired
	private BCiAdminSecurityResolver adminSecurityResolver;

	@Autowired
	private BCcAdminTOHelper adminTOHelper;

	@Autowired
	private BCiCompetitionProviders competitionProviders;

	@Autowired
	private BCiForumTopicArticleReportService forumTopicArticleReportService;

	@Autowired
	private BCiQuartzTOResolver quartzTOResolver;

	@Autowired
	private BCiQuartzJobSecurityResolver quartzJobSecurityResolver;

	@Autowired
	private BCiExternalDwhProvider externalDwhProvider;

	@Autowired
	private BCiSystemCoreService systemCoreService;

	@Autowired
	private BCiSaleRegistrationCoreService saleRegistrationCoreService;

	@Autowired
	private BCiPrizeCoreService prizeCoreService;

	@Autowired
	private BCcSystemTOResolver systemTOResolver;

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.VIEW_USER_ACCOUNT_GROUP_LIST)
	public BCiViewConfigurationOTO modifyUserAccountGroupListViewConfiguration(BCiViewConfigurationOTO aViewConfigurationOTO) {

		validateViewConfiguration(aViewConfigurationOTO, BCnViewType.USER_ACCOUNT_GROUP_LIST);

		BCiSessionUser sessionUser = getSessionUser();
		BCnPermissionLevel viewUserAccountGroupListPermissionLevel = adminSecurityResolver.resolveUserAccountGroupListViewingPermissionLevel(
				sessionUser);

		Map<BCnWidgetType, BCnPermissionLevel> widgetPermissionLevelMap = new HashMap<>();
		widgetPermissionLevelMap.put(BCnWidgetType.USER_ACCOUNT_GROUP_LIST, viewUserAccountGroupListPermissionLevel);

		modifyViewConfiguration(aViewConfigurationOTO, widgetPermissionLevelMap, null);

		return aViewConfigurationOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.VIEW_USER_ACCOUNT_GROUP_LIST)
	public BCiUserAccountGroupBrowseViewOTO getUserAccountGroupBrowseView(BCiDataFilterITO<?> aDataFilter) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCnPermissionLevel userAccountGroupCreationPermissionLevel = adminSecurityResolver.resolveUserAccountGroupCreationPermissionLevel(
				sessionUser);

		BCnPermissionLevel userAccountGroupListViewingPermissionLevel = adminSecurityResolver.resolveUserAccountGroupListViewingPermissionLevel(
				sessionUser);

		List<BCiUserAccountGroupFlatItemOTO> userAccountGroupList = systemDAO.getUserAccountGroupFlatItemList(aDataFilter);
		Long userAccountGroupItemCount = systemDAO.getUserAccountGroupCount(aDataFilter);

		List<BCiUserAccountGroupItemOTO> userAccountGroupItemList =
				userAccountGroupList.stream()
						.map(e -> adminTOHelper.fillUserAccountGroupItemOTO(
								new BCcgdUserAccountGroupItemOTO(),
								e,
								adminSecurityResolver.resolveUserAccountGroupDeletionPermissionLevel(sessionUser, e.getUserAccountGroupId())))
						.collect(Collectors.toList());

		BCiUserAccountGroupBrowseViewOTO userAccountGroupBrowseViewOTO = adminTOHelper.fillUserAccountGroupBrowseViewOTO(
				new BCcgdUserAccountGroupBrowseViewOTO(),
				userAccountGroupItemList,
				userAccountGroupItemCount,
				userAccountGroupCreationPermissionLevel,
				userAccountGroupListViewingPermissionLevel);

		return userAccountGroupBrowseViewOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.VIEW_USER_ACCOUNT_GROUP_LIST)
	public BCiGridConfigurationOTO modifyUserAccountGroupGridConfiguration(
			BCnUserAccountGroupGridViewType aViewType,
			BCiGridConfigurationOTO aGridConfiguration) {
		return aGridConfiguration;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.VIEW_USER_ACCOUNT_GROUP_LIST)
	public String getUserAccountGroupBrowseExportAsyncProcess(BCiExportDataFilterITO<?> aFilter) {

		String pId = getTransactionalAsyncProcessExecutor().<BCcDataId>createAsyncProcessTask(
				processTask -> createUserAccountGroupBrowseExport(aFilter, processTask));

		return pId;
	}

	private BCcDataId createUserAccountGroupBrowseExport(
			BCiExportDataFilterITO<?> aFilter,
			BCcProcessTask<BCcDataId> aProcessTask) {

		BCcDataId exportDocId = getDataExportExecutor().exportData(
				aFilter,
				aProcessTask,
				(BCiSimpleExportDataCommand) (filter -> getDaoManager().getSystemDAO().getUserAccountGroupFlatItemList(filter)));

		return exportDocId;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.CREATE_USER_ACCOUNT_GROUP)
	public String getUserAccountCreationAsyncProcess(BCiUserAccountGroupCreationDataITO aUserAccountGroupCreationDataITO) {

		BCiSessionUser sessionUser = getSessionUser();

		String pId = getAsyncProcessExecutor().createAsyncProcessTask(aProcessTask -> getTransactionalConcurrencyMediator().execute(
				() -> executeUserAccountGroupCreation(sessionUser, aUserAccountGroupCreationDataITO),
				BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND,
				"User account group creation"));

		return pId;
	}

	private BCcDataId executeUserAccountGroupCreation(
			BCiSessionUser aSessionUser,
			BCiUserAccountGroupCreationDataITO aUserAccountGroupCreationDataITO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSalesmanDAO salesmanDAO = daoManager.getSalesmanDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcDepartmentEO departmentEO = systemDAO.getDepartment(aSessionUser.getCurrentDepartmentId());
		BCcSalesmanEO masterSalesman = salesmanDAO.getSalesman(aUserAccountGroupCreationDataITO.getMasterSalesmanId(), LockMode.NONE);
		BCcSalesmanEO slaveSalesman = salesmanDAO.getSalesman(aUserAccountGroupCreationDataITO.getSlaveSalesmanId(), LockMode.NONE);
		BCcUserEO masterUserEO = masterSalesman.getUser();
		BCcUserEO slaveUserEO = slaveSalesman.getUser();

		validateUserAccountGroupCreationData(departmentEO.getDepartmentId(), masterUserEO, slaveUserEO);

		BCcUserEO sessionUserEO = systemDAO.getUser(aSessionUser.getUserId(), LockMode.NONE);
		Date currentDate = BCsDateTimeUtils.createCurrentDate();
		String userAccountGroupNumber = systemDAO.generateUserAccountGroupNumber();

		BCcUserAccountGroupEO newUserAccountGroupEO = new BCcUserAccountGroupEO();
		newUserAccountGroupEO.setDepartment(departmentEO);
		newUserAccountGroupEO.setUserAccountGroupNumber(userAccountGroupNumber);
		newUserAccountGroupEO.setCreatedBy(sessionUserEO);
		newUserAccountGroupEO.setCreatedAt(currentDate);
		newUserAccountGroupEO = systemDAO.insertUserAccountGroup(newUserAccountGroupEO);

		BCcUserAccountGroupItemEO masterUserAccountGroupItemEO = new BCcUserAccountGroupItemEO();
		masterUserAccountGroupItemEO.setUser(masterUserEO);
		masterUserAccountGroupItemEO.setUserAccountGroup(newUserAccountGroupEO);
		systemDAO.insertUserAccountGroupItem(masterUserAccountGroupItemEO);
		newUserAccountGroupEO.setMasterUserAccountGroupItem(masterUserAccountGroupItemEO);

		BCcUserAccountGroupItemEO slaveUserAccountGroupItemEO = new BCcUserAccountGroupItemEO();
		slaveUserAccountGroupItemEO.setUser(slaveUserEO);
		slaveUserAccountGroupItemEO.setUserAccountGroup(newUserAccountGroupEO);
		systemDAO.insertUserAccountGroupItem(slaveUserAccountGroupItemEO);
		newUserAccountGroupEO.setSlaveUserAccountGroupItem(slaveUserAccountGroupItemEO);

		updateUserAccountGroupDependencyStructure(departmentEO, masterUserEO, newUserAccountGroupEO);
		updateUserAccountGroupDependencyStructure(departmentEO, slaveUserEO, newUserAccountGroupEO);

		if (!BCnUserState.WITHDRAWN.equals(slaveSalesman.getUser().getState())) {
			systemCoreService.modifyUserState(aSessionUser, slaveSalesman.getUser().getUserId(), BCnUserState.WITHDRAWN);
		}

		systemDAO.flush();

		recalculateCompetitionsData(aSessionUser, departmentEO, masterUserEO);

		return newUserAccountGroupEO.getUserAccountGroupId();

	}

	private void validateUserAccountGroupCreationData(
			BCcDataId aDepartmentId,
			BCcUserEO aMasterUserEO,
			BCcUserEO aSlaveUserEO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		if (!BCnUserState.ACTIVE.equals(aMasterUserEO.getState())) {
			throw new IllegalArgumentException("Invalid master salesman state. It should be ACTIVE.");
		}

		if (!BCnUserState.INACTIVE.equals(aSlaveUserEO.getState())
				&& !BCnUserState.WITHDRAWN.equals(aSlaveUserEO.getState())) {
			throw new IllegalArgumentException("Invalid slave salesman state. It should be either INACTIVE or WITHDRAWN.");
		}

		List<BCcUserAccountGroupEO> userAccountGroupSlaveList = systemDAO.getUserAccountGroupList(
				aDepartmentId,
				null,
				null,
				Arrays.asList(aMasterUserEO.getUserId(), aSlaveUserEO.getUserId()),
				null, null);

		if (!userAccountGroupSlaveList.isEmpty()) {
			throw new IllegalArgumentException("None of the salesmans (master and slave) can be par of another account group as slaves.");
		}
	}

	private void updateUserAccountGroupDependencyStructure(
			BCcDepartmentEO aDepartmentEO,
			BCcUserEO aUserEO,
			BCcUserAccountGroupEO aNewUserAccountGroupEO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		List<BCcUserAccountGroupEO> userAccountGroupList = systemDAO.getUserAccountGroupList(
				aDepartmentEO.getDepartmentId(),
				aUserEO.getUserId(),
				null,
				null,
				null, false);

		BCcUserAccountGroupEO oldParentUserAccountGroupEO = userAccountGroupList.stream()
				.filter(e -> !BCsObjectUtils.objectsEqual(e, aNewUserAccountGroupEO))
				.reduce((aElement, aOtherElement) -> {
					throw new IllegalArgumentException(
							"Making the user as master of the new group will create a inconsistence in the database. It won't be mpossible to have a unique root parent for the groups.");
				}).orElse(null);

		if (oldParentUserAccountGroupEO == null) {
			return;
		}

		BCcUserEO masterUserEO = aNewUserAccountGroupEO.getMasterUserAccountGroupItem().getUser();
		BCcUserEO slaveUserEO = aNewUserAccountGroupEO.getSlaveUserAccountGroupItem().getUser();

		oldParentUserAccountGroupEO.getUserAccountGroupItemCollection().stream()
				.filter(e -> !BCsObjectUtils.objectsEqual(e.getUser(), masterUserEO) && !BCsObjectUtils.objectsEqual(e.getUser(), slaveUserEO))
				.forEach(e -> {
					BCcUserAccountGroupItemEO copiedUserAccountGroupItemEO = new BCcUserAccountGroupItemEO();
					copiedUserAccountGroupItemEO.setUser(e.getUser());
					copiedUserAccountGroupItemEO.setUserAccountGroup(aNewUserAccountGroupEO);

					systemDAO.insertUserAccountGroupItem(copiedUserAccountGroupItemEO);
				});

		oldParentUserAccountGroupEO.setParentUserAccountGroup(aNewUserAccountGroupEO);

		List<BCcUserAccountGroupEO> previousSlaveUserAccountGroupList = systemDAO.getUserAccountGroupList(
				aDepartmentEO.getDepartmentId(),
				null,
				null,
				null,
				oldParentUserAccountGroupEO.getUserAccountGroupId(), true);

		previousSlaveUserAccountGroupList.forEach(e -> e.setParentUserAccountGroup(aNewUserAccountGroupEO));
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.DELETE_USER_ACCOUNT_GROUP, paramName = USER_USER_ACCOUNT_GROUP_ID_PARAM_NAME)
	public String getUserAccountDeletionAsyncProcess(BCcDataId aUserAccountGroupId) {
		BCiSessionUser sessionUser = getSessionUser();
		String pId = getAsyncProcessExecutor().createAsyncProcessTask(aProcessTask -> getTransactionalConcurrencyMediator().execute(
				() -> executeUserAccountGroupDeletion(sessionUser, aUserAccountGroupId),
				BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND,
				"User account group deletion [" + aUserAccountGroupId + "]"));

		return pId;
	}

	private void executeUserAccountGroupDeletion(
			BCiSessionUser aSessionUser,
			BCcDataId aUserAccountGroupId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcDepartmentEO departmentEO = systemDAO.getDepartment(aSessionUser.getCurrentDepartmentId());

		BCcUserAccountGroupEO userAccountGroupEO = systemDAO.getUserAccountGroup(aUserAccountGroupId, LockMode.NONE);
		BCcUserEO masterUserEO = userAccountGroupEO.getMasterUserAccountGroupItem().getUser();
		BCcUserEO slaveUserEO = userAccountGroupEO.getSlaveUserAccountGroupItem().getUser();

		restoreOriginalUserAccountGroupDependencyStructure(departmentEO, masterUserEO, userAccountGroupEO);
		restoreOriginalUserAccountGroupDependencyStructure(departmentEO, slaveUserEO, userAccountGroupEO);

		systemDAO.deleteUserAccountGroup(userAccountGroupEO);

		systemDAO.flush();

		recalculateCompetitionsData(aSessionUser, departmentEO, masterUserEO);
		recalculateCompetitionsData(aSessionUser, departmentEO, slaveUserEO);
	}

	private void restoreOriginalUserAccountGroupDependencyStructure(
			BCcDepartmentEO aDepartmentEO,
			BCcUserEO aMasterUserEO,
			BCcUserAccountGroupEO aUserAccountGroupEO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		List<BCcUserAccountGroupEO> masterUserAccountGroupList = systemDAO.getUserAccountGroupList(
				aDepartmentEO.getDepartmentId(),
				aMasterUserEO.getUserId(),
				null,
				null,
				aUserAccountGroupEO.getUserAccountGroupId(), null);

		BCcUserAccountGroupEO parentUserAccountGroupEO = masterUserAccountGroupList.stream()
				.max(Comparator.comparingInt(e -> e.getUserAccountGroupItemCollection().size()))
				.orElse(null);

		if (parentUserAccountGroupEO == null) {
			return;
		}

		parentUserAccountGroupEO.setParentUserAccountGroup(null);
		Collection<BCcUserAccountGroupItemEO> userAccountGroupItemCollection = parentUserAccountGroupEO.getUserAccountGroupItemCollection();

		if (userAccountGroupItemCollection.size() > 2) {
			Set<BCcDataId> userIdSet = userAccountGroupItemCollection.stream()
					.map(e -> e.getUser().getUserId())
					.collect(Collectors.toSet());

			List<BCcUserAccountGroupEO> userAccountGroupParentList = systemDAO.getUserAccountGroupList(
					aDepartmentEO.getDepartmentId(),
					null,
					userIdSet,
					null,
					null, true);

			userAccountGroupParentList.stream().filter(e -> !BCsObjectUtils.objectsEqual(
					e,
					parentUserAccountGroupEO)).forEach(e -> e.setParentUserAccountGroup(parentUserAccountGroupEO));
		}
	}

	private void recalculateCompetitionsData(
			BCiSessionUser aSessionUser,
			BCcDepartmentEO aDepartmentEO,
			BCcUserEO aUserEO) {

		Set<BCcDataId> salesmanIdSet = systemCoreService.resolveGroupedSalesmanIdSet(
				aSessionUser.getCurrentDepartmentId(),
				aUserEO.getUserId());

		salesmanIdSet.forEach(e -> systemCoreService.updateSalesmanData(e));
		saleRegistrationCoreService.updateAllSaleRegistrations(aSessionUser, aDepartmentEO.getDepartment(), false, null, salesmanIdSet);
		salesmanIdSet.forEach(e -> {
			systemCoreService.updateSalesmanData(e);
			competitionProviders.evaluateSalesmanTrophies(e);
			competitionProviders.evaluateSalesmanLotteries(e);
		});

	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.CREATE_USER_ACCOUNT_GROUP)
	public List<BCiKeyValueOTO<BCcDataId, String>> getUserAccountGroupCreationAvailableSalesmanList(String aSearchPattern, Boolean aActive) {

		List<BCiKeyValueOTO<BCcDataId, String>> availableSalesmanList = systemTOResolver.getSalesmanList(aSearchPattern, aActive, false);
		return availableSalesmanList;
	}

	/* Administration console */

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.VIEW_ADMINISTRATION_CONSOLE)
	public BCiAdministrationConsoleOTO getAdministrationConsole() {
		BCiSessionUser sessionUser = getSessionUser();

		List<BCiAdministrationConsoleActionItemOTO> administrationConsoleActionList = Stream.of(BCnAdministrationConsoleAction.values())
				.map(e -> adminTOHelper.fillAdministrationConsoleActionItemOTO(
						new BCcgdAdministrationConsoleActionItemOTO(),
						e,
						false,
						adminSecurityResolver.resolveAdministrationConsoleActionPerformingPermissionLevel(
								sessionUser,
								e)))
				.collect(Collectors.toList());

		String serverInfo = BCsCommonUtils.resolveServerInfo();

		BCiAdministrationConsoleOTO administrationConsoleOTO = adminTOHelper.fillAdministrationConsoleOTO(
				new BCcgdAdministrationConsoleOTO(),
				administrationConsoleActionList,
				serverInfo,
				adminSecurityResolver.resolveAdministrationConsoleActionPerformingPermissionLevel(sessionUser, null));

		return administrationConsoleOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.PERFORM_ADMINISTRATION_CONSOLE_ACTION)
	public String getAdministrationConsoleActionPerformAsyncProcess(BCiAdministrationConsoleITO aAdministrationConsoleITO) {
		BCiSessionUser sessionUser = getSessionUser();

		List<BCnAdministrationConsoleAction> actionList = aAdministrationConsoleITO.getActionList();
		for (BCnAdministrationConsoleAction action : actionList) {
			BCnPermissionLevel administrationConsoleActionPerformingPermissionLevel = adminSecurityResolver.resolveAdministrationConsoleActionPerformingPermissionLevel(
					sessionUser,
					action);

			if (!BCnPermissionLevel.ENABLED.equals(administrationConsoleActionPerformingPermissionLevel)) {
				throw new IllegalArgumentException("User cant execute administration console action [" + action + "]");
			}
		}

		String pId = getAsyncProcessExecutor().createAsyncProcessTask(aProcessTask -> executeAdministrationConsoleActions(
				actionList));

		return pId;
	}

	private void executeAdministrationConsoleActions(List<BCnAdministrationConsoleAction> aActionList) {
		BCiSessionUser sessionUser = getSessionUser();

		for (BCnAdministrationConsoleAction action : aActionList) {
			if (BCnAdministrationConsoleAction.UPDATE_DB_INDEXES.equals(action)) {
				systemCoreService.updateDbIndexes();
			}
			else if (BCnAdministrationConsoleAction.CLEAR_CACHES.equals(action)) {
				competitionProviders.invalidate();
			}
			else if (BCnAdministrationConsoleAction.UPDATE_SALESMAN.equals(action)) {
				systemCoreService.updateSalesmanData();
			}
			else if (BCnAdministrationConsoleAction.UPDATE_SALE_REGISTRATION.equals(action)) {
				saleRegistrationCoreService.updateAllSaleRegistrations(sessionUser, sessionUser.getCurrentDepartment(), false, null, null);
			}
			else if (BCnAdministrationConsoleAction.UPDATE_INCOMPLETE_SALE_REGISTRATION.equals(action)) {
				saleRegistrationCoreService.updateAllSaleRegistrations(sessionUser, sessionUser.getCurrentDepartment(), true, null, null);
			}
			else if (BCnAdministrationConsoleAction.UPDATE_DEALERS.equals(action)) {
				externalDwhProvider.importDealerData();
			}
			else if (BCnAdministrationConsoleAction.UPDATE_PRIZES_TAXATION.equals(action)) {
				prizeCoreService.updatePrizesTaxation(sessionUser);
			}
			else {
				throw new IllegalArgumentException("Unsupported administration console action [" + action + "]");
			}
		}
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.GENERATE_FORUM_TOPIC_ARTICLE_REPORT)
	public BCcDataId getForumTopicArticleReport(BCcDataId aDepartmentId, Date aStartDate, Date aEndDate) {
		return createForumTopicArticleReport(getSessionUser(), aDepartmentId, aStartDate, aEndDate, null);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.GENERATE_FORUM_TOPIC_ARTICLE_REPORT)
	public String getForumTopicArticleReportAsyncProcess(BCcDataId aDepartmentId, Date aStartDate, Date aEndDate) {
		String pId = getTransactionalAsyncProcessExecutor().<BCcDataId>createAsyncProcessTask(
				aProcessTask -> createForumTopicArticleReport(getSessionUser(), aDepartmentId, aStartDate, aEndDate, aProcessTask));

		return pId;
	}

	private BCcDataId createForumTopicArticleReport(
			BCiSessionUser aSessionUser,
			BCcDataId aDepartmentId, Date aStartDate,
			Date aEndDate,
			BCcProcessTask<BCcDataId> aProcessTask) {

		BCcDataId dataId = getDataReportExecutor().generateReport(
				forumTopicArticleReportService,
				aProcessTask,
				() -> resolveForumTopicArticleReportData(
						aSessionUser,
						aDepartmentId == null ? aSessionUser.getCurrentDepartmentId() : aDepartmentId,
						aStartDate,
						aEndDate));
		return dataId;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.GENERATE_FORUM_TOPIC_ARTICLE_REPORT)
	public BCiForumTopicArticleReportDataTO getForumTopicArticleReportData(Date aStartDate, Date aEndDate) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiForumTopicArticleReportDataTO forumTopicArticleReportDataTO = resolveForumTopicArticleReportData(
				sessionUser,
				sessionUser.getCurrentDepartmentId(),
				aStartDate,
				aEndDate);

		return forumTopicArticleReportDataTO;
	}

	private BCiForumTopicArticleReportDataTO resolveForumTopicArticleReportData(
			BCiSessionUser aSessionUser,
			BCcDataId aDepartmentId,
			Date aStartDate,
			Date aEndDate) {
		BCiDaoManager daoManager = getDaoManager();
		BCiForumDAO forumDAO = daoManager.getForumDAO();

		Date filterStateDate = BCsDateTimeUtils.resolveStartOfDay(
				aStartDate,
				aSessionUser.getCurrentTimeZone(),
				aSessionUser.getCurrentLocale());
		Date filterEndDate = BCsDateTimeUtils.resolveEndOfDay(aEndDate, aSessionUser.getCurrentTimeZone(), aSessionUser.getCurrentLocale());

		List<BCcForumTopicArticleEO> forumTopicArticleList = forumDAO.getForumTopicArticleList(
				aDepartmentId,
				null,
				filterStateDate,
				filterEndDate);

		Map<BCcForumTopicEO, List<BCiForumTopicArticleReportItemOTO>> forumTopicArticleMap = forumTopicArticleList.stream()
				.collect(Collectors.groupingBy(
						BCcForumTopicArticleEO::getForumTopic,
						Collectors.mapping(
								e -> {
									BCiForumTopicArticleReportItemOTO forumTopicArticleReportItemOTO = adminTOHelper.fillForumTopicArticleReportItemOTO(
											new BCcgdForumTopicArticleReportItemOTO(),
											e);
									return forumTopicArticleReportItemOTO;
								},
								Collectors.toList())));

		List<BCiForumTopicReportGroupItemOTO> forumTopicReportGroupItemList = new ArrayList<>();
		for (Entry<BCcForumTopicEO, List<BCiForumTopicArticleReportItemOTO>> forumTopicArticleEntry : forumTopicArticleMap.entrySet()) {

			BCcForumTopicEO forumTopicEO = forumTopicArticleEntry.getKey();
			List<BCiForumTopicArticleReportItemOTO> forumTopicArticleReportItemList = forumTopicArticleEntry.getValue().stream()
					.sorted(Comparator.comparing(BCiForumTopicArticleReportItemOTO::getArticleChangedAt)
							.thenComparing(BCiForumTopicArticleReportItemOTO::getArticleId))
					.collect(Collectors.toList());

			BCiForumTopicReportGroupItemOTO forumTopicReportGroupItemOTO = adminTOHelper.fillForumTopicReportGroupItemOTO(
					new BCcgdForumTopicReportGroupItemOTO(),
					forumTopicEO,
					forumTopicArticleReportItemList);
			forumTopicReportGroupItemList.add(forumTopicReportGroupItemOTO);
		}

		forumTopicReportGroupItemList = forumTopicReportGroupItemList.stream()
				.sorted(Comparator.comparing(BCiForumTopicReportGroupItemOTO::getForumName, String.CASE_INSENSITIVE_ORDER)
						.thenComparing(BCiForumTopicReportGroupItemOTO::getForumCategoryName, String.CASE_INSENSITIVE_ORDER)
						.thenComparing(BCiForumTopicReportGroupItemOTO::getForumTopicName, String.CASE_INSENSITIVE_ORDER))
				.collect(Collectors.toList());

		BCiForumTopicArticleReportDataTO forumTopicArticleReportDataTO = adminTOHelper.fillForumTopicArticleReportDataTO(
				new BCcgdForumTopicArticleReportDataTO(),
				aStartDate,
				aEndDate,
				forumTopicReportGroupItemList);

		return forumTopicArticleReportDataTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.VIEW_COMMUNITY_NOTIFICATION_MAILING_LIST)
	public BCiViewConfigurationOTO modifyCommunityNotificationMailingListViewConfiguration(BCiViewConfigurationOTO aViewConfigurationOTO) {

		validateViewConfiguration(aViewConfigurationOTO, BCnViewType.COMMUNITY_NOTIFICATION_MAILING_LIST);

		BCiSessionUser sessionUser = getSessionUser();
		BCcDataId departmentId = sessionUser.getCurrentDepartmentId();

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcMailingListEO mailingListEO = systemDAO.findMailingList(departmentId, BCnMailingListType.COMMUNITY_NOTIFICATION);
		if (mailingListEO == null) {
			throw new BCxDataNotFoundException("Mailing list not found!");
		}

		BCnPermissionLevel viewMailingListPermissionLevel = adminSecurityResolver.resolveMailingListViewingPermissionLevel(
				sessionUser,
				mailingListEO.getMailingListId());

		BCnWidgetType widgetType = BCnWidgetType.MAILING_LIST;

		Map<BCnWidgetType, BCnPermissionLevel> widgetPermissionLevelMap = new HashMap<>();
		Map<BCnWidgetType, BCiWidgetContextDataOTO> widgetContextMap = new HashMap<>();

		BCiMailingListContextDataOTO mailingListContextDataOTO = adminTOHelper.fillMailingListContextDataOTO(
				new BCcgdMailingListContextDataOTO(),
				mailingListEO);

		widgetPermissionLevelMap.put(widgetType, viewMailingListPermissionLevel);
		widgetContextMap.put(widgetType, mailingListContextDataOTO);

		modifyViewConfiguration(aViewConfigurationOTO, widgetPermissionLevelMap, widgetContextMap);

		return aViewConfigurationOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.VIEW_MAILING_LIST, paramName = MAILING_LIST_ID_PARAM_NAME)
	public BCiMailingListBrowseViewOTO getMailingListBrowseView(BCcDataId aMailingListId, BCiDataFilterITO<?> aDataFilter) {
		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		List<BCiMailingListFlatItemOTO> mailingListList = systemDAO.getMailingListFlatItemList(aMailingListId, aDataFilter);
		Long mailingListItemCount = systemDAO.getMailingListCount(aMailingListId, aDataFilter);

		List<BCiMailingListItemOTO> mailingListItemList = mailingListList.stream()
				.map(e -> adminTOHelper.fillMailingListItemOTO(
						new BCcgdMailingListItemOTO(),
						e,
						adminSecurityResolver.resolveMailingListItemModificationPermissionLevel(sessionUser, e.getMailingListItemId()),
						adminSecurityResolver.resolveMailingListItemDeletionPermissionLevel(sessionUser, e.getMailingListItemId())))
				.collect(Collectors.toList());

		BCnPermissionLevel mailingListItemCreationPermissionLevel = adminSecurityResolver.resolveMailingListItemCreationPermissionLevel(
				sessionUser,
				aMailingListId);
		BCnPermissionLevel mailingListExportPermissionLevel = adminSecurityResolver.resolveMailingListExportPermissionLevel(
				sessionUser,
				aMailingListId);

		BCiMailingListBrowseViewOTO mailingListBrowseViewOTO = adminTOHelper.fillMailingListBrowseViewOTO(
				new BCcgdMailingListBrowseViewOTO(),
				aMailingListId,
				mailingListItemList,
				mailingListItemCount,
				mailingListItemCreationPermissionLevel,
				mailingListExportPermissionLevel);

		return mailingListBrowseViewOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.VIEW_MAILING_LIST, paramName = MAILING_LIST_ID_PARAM_NAME)
	public BCiGridConfigurationOTO modifyMailingListGridConfiguration(
			BCcDataId aMailingListId,
			BCnMailingListGridViewType aViewType,
			BCiGridConfigurationOTO aGridConfiguration) {
		return aGridConfiguration;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.EXPORT_MAILING_LIST, paramName = MAILING_LIST_ID_PARAM_NAME)
	public String getMailingListBrowseExportAsyncProcess(BCcDataId aMailingListId, BCiExportDataFilterITO<?> aFilter) {

		String pId = getTransactionalAsyncProcessExecutor().<BCcDataId>createAsyncProcessTask(
				processTask -> createMailingListBrowseExport(aMailingListId, aFilter, processTask));

		return pId;
	}

	private BCcDataId createMailingListBrowseExport(
			BCcDataId aMailingListId,
			BCiExportDataFilterITO<?> aFilter,
			BCcProcessTask<BCcDataId> aProcessTask) {

		BCcDataId exportDocId = getDataExportExecutor().exportData(
				aFilter,
				aProcessTask,
				(BCiSimpleExportDataCommand) (filter -> getDaoManager().getSystemDAO().getMailingListFlatItemList(aMailingListId, filter)));

		return exportDocId;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.CREATE_MAILING_LIST_ITEM, paramName = MAILING_LIST_ID_PARAM_NAME)
	public BCcDataId createMailingListItem(BCcDataId aMailingListId, String aEmail) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcMailingListEO mailingListEO = systemDAO.getMailingList(aMailingListId, LockMode.NONE);

		BCcMailingListItemEO mailingListItemEO = new BCcMailingListItemEO();
		mailingListItemEO.setMailingList(mailingListEO);
		updateMailingListItem(mailingListItemEO, aMailingListId, aEmail);

		BCcDataId mailingListItemId = mailingListItemEO.getMailingListItemId();

		return mailingListItemId;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.MODIFY_MAILING_LIST_ITEM, paramName = MAILING_LIST_ITEM_ID_PARAM_NAME)
	public void modifyMailingListItem(BCcDataId aMailingListItemId, String aEmail, Long aChangeTimestamp) {
		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcMailingListItemEO mailingListItemEO = systemDAO.getMailingListItem(aMailingListItemId, LockMode.PESSIMISTIC_WRITE);
		BCcDataId mailingListId = mailingListItemEO.getMailingList().getMailingListId();

		updateMailingListItem(mailingListItemEO, mailingListId, aEmail);
		mailingListItemEO.setChangeTimestamp(aChangeTimestamp);
	}

	private void updateMailingListItem(BCcMailingListItemEO aMailingListItemEO, BCcDataId aMailingListId, String aEmail) {

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		BCsFacadeValidationUtils.validateDuplicity(
				aMailingListItemEO,
				aEmail,
				email -> systemDAO.getMailingListItemList(aMailingListId, email),
				BCsResourceManagementUtils.createDummyResourceKey("$$admin.facade.mailinglistitemxists|||The email already exists: %s!##"),
				BCcgFacadeTOMetadata.ADMIN_MAIL_MAILING_LIST_ITEM_OTO.EMAIL);

		updateValue(
				aEmail,
				aMailingListItemEO.getEmail(),
				aMailingListItemEO::setEmail,
				false);

		if (aMailingListItemEO.getMailingListItemId() == null) {
			systemDAO.insertMailingListItem(aMailingListItemEO);
		}
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.DELETE_MAILING_LIST_ITEM, paramName = MAILING_LIST_ITEM_ID_PARAM_NAME)
	public void deleteMailingListItem(BCcDataId aMailingListItemId, Long aChangeTimestamp) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcMailingListItemEO mailingListItemEO = systemDAO.getMailingListItem(aMailingListItemId, LockMode.PESSIMISTIC_WRITE);
		mailingListItemEO.setChangeTimestamp(aChangeTimestamp);

		systemDAO.deleteMailingListItem(mailingListItemEO);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdQuartzSecurityMetadata.QUARTZ_SECURITY_ACTION.VIEW_QUARTZ_JOB_LIST)
	public BCiViewConfigurationOTO modifyQuartzJobListViewConfiguration(BCiViewConfigurationOTO aViewConfigurationOTO) {
		validateViewConfiguration(aViewConfigurationOTO, BCnViewType.QUARTZ_JOB_LIST);

		BCiSessionUser sessionUser = getSessionUser();

		BCnPermissionLevel quartzJobListViewingPermissionLevel = quartzJobSecurityResolver.resolveQuartzJobListViewingPermissionLevel(
				sessionUser);

		Map<BCnWidgetType, BCnPermissionLevel> widgetPermissionLevelMap = new HashMap<>();
		widgetPermissionLevelMap.put(BCnWidgetType.QUARTZ_JOB_LIST, quartzJobListViewingPermissionLevel);

		modifyViewConfiguration(aViewConfigurationOTO, widgetPermissionLevelMap, null);

		return aViewConfigurationOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdQuartzSecurityMetadata.QUARTZ_SECURITY_ACTION.VIEW_QUARTZ_JOB_LIST)
	public BCiQuartzJobBrowseViewOTO getQuartzJobBrowseView() {
		BCiQuartzJobBrowseViewOTO quartzJobBrowseView = quartzTOResolver.getQuartzJobBrowseView(
				(aDataId, aSecurityAction) -> quartzJobSecurityResolver.resolvePermissionLevel(getSessionUser(), aDataId, aSecurityAction));
		return quartzJobBrowseView;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdQuartzSecurityMetadata.QUARTZ_SECURITY_ACTION.VIEW_QUARTZ_JOB, paramName = QUARTZ_JOB_ID_PARAM_NAME)
	public BCiQuartzJobDetailOTO getQuartzJobDetail(BCcDataId aQuartzJobId) {
		BCiQuartzJobDetailOTO quartzJobDetailOTO = quartzTOResolver.getQuartzJobDetail(
				aQuartzJobId,
				(aDataId, aSecurityAction) -> quartzJobSecurityResolver.resolvePermissionLevel(getSessionUser(), aDataId, aSecurityAction));

		return quartzJobDetailOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdQuartzSecurityMetadata.QUARTZ_SECURITY_ACTION.MODIFY_QUARTZ_JOB, paramName = "aQuartzJobITO.quartzJobId")
	public void modifyQuartJob(BCiQuartzJobITO aQuartzJobITO) {
		quartzTOResolver.modifyQuartzJob(aQuartzJobITO);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdQuartzSecurityMetadata.QUARTZ_SECURITY_ACTION.EXECUTE_QUARTZ_JOB, paramName = QUARTZ_JOB_ID_PARAM_NAME)
	public void executeQuartJob(BCcDataId aQuartzJobId) {
		quartzTOResolver.executeQuartzJob(aQuartzJobId);
	}
}
