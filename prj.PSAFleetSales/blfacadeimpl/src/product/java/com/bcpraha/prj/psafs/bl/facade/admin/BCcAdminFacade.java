package com.bcpraha.prj.psafs.bl.facade.admin;

import java.text.Normalizer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
import java.util.stream.Collectors;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.bcpraha.common.common.BCcgdKeyValueOTO;
import com.bcpraha.common.common.BCiDocumentOTO;
import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.enums.BCnMessageType;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.spring.common.async.BCiCommonAsyncProcessTaskExecutor.BCiAsyncProcessTaskExecutorCommand;
import com.bcpraha.common.spring.orm.concurrency.BCiTransactionalConcurrencyMediator;
import com.bcpraha.common.spring.security.access.Authorize;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.common.util.async.BCcProgressHolder;
import com.bcpraha.common.util.async.BCiProgressHolder;
import com.bcpraha.common.util.common.BCsExceptionFactory;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.common.util.exception.BCxLocalizableException;
import com.bcpraha.common.util.export.BCiExportDataCommand;
import com.bcpraha.common.util.filter.BCcFilterBinaryCondition;
import com.bcpraha.common.util.filter.BCcFilterLogicalNode;
import com.bcpraha.common.util.filter.BCnComparisonOperator;
import com.bcpraha.common.util.filter.BCsFilterUtils;
import com.bcpraha.prj.psafs.bl.common.BCxInvalidDataException;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerContractPeriodSplitStrategyType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerInterestType;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemDataExportType;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemOperationType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnCustomerContractConditionGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnCustomerInterestGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnExternalSystemLogGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnUserGridViewType;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.system.BCnSalesAreaResponsibilityType;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;
import com.bcpraha.prj.psafs.bl.common.to.admin.BCiCustomerContractConditionItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.admin.BCiCustomerInterestItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.admin.BCiUserItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.admin.BCiUserLoginStatisticsItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.common.to.extsys.BCiExternalSystemLogItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;
import com.bcpraha.prj.psafs.bl.common.util.BCiSimpleExportDataCommand;
import com.bcpraha.prj.psafs.bl.core.admin.BCiAdminSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.customer.BCiCustomerContractConditionCoreService;
import com.bcpraha.prj.psafs.bl.core.customer.BCiCustomerContractConditionTemplateReportService;
import com.bcpraha.prj.psafs.bl.core.customer.BCiCustomerSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.extsys.BCiExternalProviderManager;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalCommonProvider;
import com.bcpraha.prj.psafs.bl.core.metadata.BCcgdActionSecurityMetadata;
import com.bcpraha.prj.psafs.bl.core.security.BCiSecurityCoreService;
import com.bcpraha.prj.psafs.bl.core.security.BCiSecurityCoreService.BCiPasswordInfo;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.facade.admin.report.BCiUserLoginStatisticsReportService;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonFacade;
import com.bcpraha.prj.psafs.bl.facade.common.export.BCiDocumentExportService;
import com.bcpraha.prj.psafs.bl.facade.customer.contract.BCiCustomerContractTOResolver;
import com.bcpraha.prj.psafs.bl.facade.system.BCiSystemTOResolver;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCcgdAdminManagementPermissionOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCcgdCustomerContractConditionBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCcgdCustomerInterestBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCcgdCustomerInterestDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCcgdMandantUserInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCcgdUserBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCcgdUserDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCcgdUserLoginStatisticsConfigOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiAdminManagementPermissionOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiChangedCustomerInterestITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiChangedUserITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCustomerContractConditionBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCustomerContractConditionImportDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCustomerInterestBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCustomerInterestDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiMandantUserInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiNewCustomerInterestITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiNewUserITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiUserBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiUserDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiUserLoginStatisticsConfigOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiUserRoleITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiUserSalesAreaITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCigdUserLoginStatisticsConfigOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.report.BCcgdUserLoginStatisticsReportDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.report.BCcgdUserLoginStatisticsReportItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.report.BCiUserLoginStatisticsReportDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.report.BCiUserLoginStatisticsReportFilterITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.report.BCiUserLoginStatisticsReportItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.report.BCigdUserLoginStatisticsReportItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.extsys.BCcgdExternalSystemLogBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.extsys.BCiExternalSystemLogBrowseViewOTO;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.customer.BCiCustomerDAO;
import com.bcpraha.prj.psafs.dal.dao.dealer.BCiDealerDAO;
import com.bcpraha.prj.psafs.dal.dao.extsys.BCiExternalSystemDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerInterestEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerInterestGroupEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerUserEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractPeriodEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractTypeEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerPersonEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcExternalSsoUserEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSalesAreaEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSystemConfigurationEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserRoleDefinitionEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserRoleEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserSalesAreaEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCiMandantDependentEO;

/**
 * <p>
 * Title: {@link BCcAdminFacade}
 * </p>
 * <p>
 * Description: Admin facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author jiri.pergl
 * @version $Rev$
 * @date 22.10.2013 13:15:25
 */
@Service
public class BCcAdminFacade extends BCcCommonFacade implements BCiAdminFacade {

	private static final String USER_ID_PARAM_NAME = "aUserId";
	private static final String CUSTOMER_INTEREST_ID_PARAM_NAME = "aCustomerInterestId";
	private static final String CUSTOMER_CONTRACT_CONDITION_ID_PARAM_NAME = "aCustomerContractConditionId";

	@Autowired
	private BCiAdminSecurityResolver adminSecurityResolver;

	@Autowired
	private BCiCustomerSecurityResolver customerSecurityResolver;

	@Autowired
	private BCcAdminTOHelper adminTOHelper;

	@Autowired
	private BCiSystemTOResolver systemTOResolver;

	@Autowired
	private BCiCustomerContractTOResolver customerContractTOResolver;

	@Autowired
	private BCiSecurityCoreService securityCoreService;

	@Autowired
	private BCiDocumentExportService documentExportService;

	@Autowired
	private BCiUserLoginStatisticsReportService userLoginStatisticsReportService;

	@Autowired
	private BCiCustomerContractConditionCoreService customerContractConditionCoreService;

	@Autowired
	private BCiCustomerContractConditionTemplateReportService customerContractConditionTemplateReportService;

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public BCiAdminManagementPermissionOTO getAdminViewsPermissionLevel() {

		BCiSessionUser sessionUser = getSessionUser();

		BCnPermissionLevel viewUserBrowsePermissionLevel = adminSecurityResolver.resolveUserListViewingPermissionLevel(sessionUser);
		BCnPermissionLevel viewCustomerInterestBrowse = adminSecurityResolver.resolveCustomerInterestListViewingPermissionLevel(sessionUser);

		BCiAdminManagementPermissionOTO adminManagementPermissionOTO = adminTOHelper.fillAdminManagementPermissionOTO(
				new BCcgdAdminManagementPermissionOTO(),
				viewUserBrowsePermissionLevel,
				viewCustomerInterestBrowse);

		return adminManagementPermissionOTO;

	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.VIEW_USER_LIST)
	public BCiUserBrowseViewOTO getUserBrowseView(BCiDataFilterITO<?> aDataFilter) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		BCnPermissionLevel userCreationPermissionLevel = adminSecurityResolver.resolveUserCreationPermissionLevel(sessionUser);
		BCnPermissionLevel userListExportPermissionLevel = adminSecurityResolver.resolveUserListExportPermissionLevel(sessionUser);

		List<BCiUserItemOTO> userItemList = systemDAO.getUserItemList(aDataFilter);
		Long userItemCount = systemDAO.getUserItemCount(aDataFilter);

		BCiUserBrowseViewOTO userBrowseViewOTO = adminTOHelper.fillUserBrowseViewOTO(
				new BCcgdUserBrowseViewOTO(),
				userItemList,
				userItemCount,
				userCreationPermissionLevel,
				userListExportPermissionLevel);

		return userBrowseViewOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.VIEW_USER_LIST)
	public BCiGridConfigurationOTO modifyUserGridConfiguration(BCnUserGridViewType aViewType, BCiGridConfigurationOTO aGridConfiguration) {

		BCcFilterLogicalNode logicalNode = (BCcFilterLogicalNode) aGridConfiguration.getSimpleCriteria();

		if (BCnUserGridViewType.DEFAULT.equals(aViewType)) {
			BCcFilterBinaryCondition<Boolean> activeCondition = BCsFilterUtils.createCondition(
					BCcgTOMetadata.ADMIN_USER_ITEM_OTO.ACTIVE,
					BCnComparisonOperator.EQUALS,
					true);
			logicalNode.getChildList().add(activeCondition);
		}

		return aGridConfiguration;
	}

	@Override
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.EXPORT_USER_LIST)
	public String getUserBrowseExportAsyncProcess(final BCiExportDataFilterITO<?> aFilter) {
		String pId = getTransactionalAsyncProcessExecutor().createAsyncProcessTask((BCiAsyncProcessTaskExecutorCommand<BCcDataId>) aProcessTask -> createUserBrowseExport(
				aFilter,
				aProcessTask));
		return pId;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.EXPORT_USER_LIST)
	public BCcDataId getUserBrowseExport(BCiExportDataFilterITO<?> aFilter) {
		return createUserBrowseExport(aFilter, null);
	}

	/**
	 * @param aFilter data filter
	 * @param aProcessTask process task writable object of asynchronous process
	 * @return identifier of stored export document
	 */
	private BCcDataId createUserBrowseExport(BCiExportDataFilterITO<?> aFilter, BCcProcessTask<BCcDataId> aProcessTask) {
		final BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		BCcDataId exportDocId = getDataExportExecutor().exportData(
				aFilter,
				aProcessTask,
				new BCiExportDataCommand<>() {
					@Override
					public List<? extends BCiOutputDataObject> getData(BCiExportDataFilterITO<?> aExportDataFilterITO) {
						return systemDAO.getUserItemList(aExportDataFilterITO);
					}

					@Override
					public Long getCount(BCiExportDataFilterITO<?> aExportDataFilterITO) {
						return systemDAO.getUserItemCount(aExportDataFilterITO);
					}
				});

		return exportDocId;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.VIEW_USER, paramName = USER_ID_PARAM_NAME)
	public BCiUserDetailOTO getUserDetail(BCcDataId aUserId) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
		BCiDealerDAO dealerDAO = getDaoManager().getDealerDAO();
		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

		// Action permission level
		BCnPermissionLevel userModificationPermissionLevel = adminSecurityResolver.resolveUserModificationPermissionLevel(sessionUser, aUserId);
		BCnPermissionLevel userDeletionPermissionLevel = adminSecurityResolver.resolveUserDeletionPermissionLevel(sessionUser, aUserId);
		BCnPermissionLevel userMergingPermissionLevel = adminSecurityResolver.resolveUserMergingPermissionLevel(sessionUser);

		BCcUserEO userEO = systemDAO.getUser(aUserId, LockMode.NONE);

		// Prepare mandant user list
		List<BCiMandantUserInfoOTO> mandantUserList = new ArrayList<>();

		// External users
		List<BCcExternalSsoUserEO> externalSsoUserList = systemDAO.getExternalSsoUserListForUser(userEO.getUserId());
		if (!externalSsoUserList.isEmpty()) {
			Set<BCcMandantEO> usedMandantSet = new HashSet<>();

			for (BCcExternalSsoUserEO externalUserEO : externalSsoUserList) {

				BCcMandantEO mandantEO = externalUserEO.getMandant();
				BCnMandant mandant = mandantEO.getMandant();
				String rdiNumber = externalUserEO.getRrdiNumber();
				BCcDealerEO dealerEO = dealerDAO.findDealerByRrdiNumber(mandantEO.getMandantId(), rdiNumber);

				if (!usedMandantSet.add(mandantEO)) {
					throw new BCxInvalidDataException("The user [" + aUserId + "] has already assigned the external sso user for the mandant ["
							+ mandant + "] !");
				}

				BCiMandantUserInfoOTO mandantUserInfoOTO = adminTOHelper.fillMandantUserInfoOTO(
						new BCcgdMandantUserInfoOTO(),
						externalUserEO.getUserIdent(),
						mandant,
						null,
						dealerEO);

				mandantUserList.add(mandantUserInfoOTO);
			}
		}

		// Customer users
		List<BCcCustomerUserEO> customerUserList = customerDAO.resolveCustomerUserList(null, userEO.getUserId());
		if (!customerUserList.isEmpty()) {
			if (!mandantUserList.isEmpty()) {
				throw new IllegalStateException("The customer user has connection to the external SSO user!");
			}

			Set<BCcMandantEO> usedMandantSet = new HashSet<>();

			for (BCcCustomerUserEO customerUserEO : customerUserList) {
				BCcCustomerEO customerEO = customerUserEO.getCustomer();

				BCcMandantEO mandantEO = customerEO.getMandant();
				BCnMandant mandant = mandantEO.getMandant();

				if (!usedMandantSet.add(mandantEO)) {
					throw new BCxInvalidDataException("The user [" + aUserId + "] has already assigned the customer user for the mandant [" + mandant
							+ "] !");
				}

				BCiMandantUserInfoOTO mandantUserInfoOTO = adminTOHelper.fillMandantUserInfoOTO(
						new BCcgdMandantUserInfoOTO(),
						null,
						mandant,
						customerEO,
						customerEO.getDealer());

				mandantUserList.add(mandantUserInfoOTO);
			}
		}

		BCiUserDetailOTO userDetailOTO = adminTOHelper.fillUserDetailOTO(
				new BCcgdUserDetailOTO(),
				userEO,
				systemDAO.getCreateEntityUser(userEO),
				systemDAO.getChangeEntityUser(userEO),
				mandantUserList,
				userModificationPermissionLevel,
				userDeletionPermissionLevel,
				userMergingPermissionLevel);

		return userDetailOTO;

	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.CREATE_USER)
	public BCcDataId createUser(BCiNewUserITO aNewUserITO) {
		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		validateLoginName(null, aNewUserITO.getLoginName());

		BCiPasswordInfo passwordInfo = securityCoreService.encryptPassword(aNewUserITO.getPassword());

		BCcUserEO userEO = new BCcUserEO();
		userEO.setLoginName(aNewUserITO.getLoginName());
		userEO.setEmail(aNewUserITO.getEmail());
		userEO.setFirstName(aNewUserITO.getFirstName());
		userEO.setLastName(aNewUserITO.getLastName());
		userEO.setPassword(passwordInfo.getEncryptedPassword());
		userEO.setPasswordEncryptionType(passwordInfo.getEncryptionType());
		userEO.setVisible(true);
		userEO.setActive(true);

		userEO = systemDAO.insertUser(userEO);

		return userEO.getUserId();
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.MODIFY_USER, paramName = "aChangedUserITO.userId")
	public void modifyUser(BCiChangedUserITO aChangedUserITO) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		BCcDataId userId = aChangedUserITO.getUserId();
		BCcUserEO userEO = systemDAO.getUser(userId, LockMode.PESSIMISTIC_WRITE);

		validateLoginName(userEO, aChangedUserITO.getLoginName());

		userEO.setLoginName(aChangedUserITO.getLoginName());
		userEO.setFirstName(aChangedUserITO.getFirstName());
		userEO.setLastName(aChangedUserITO.getLastName());
		userEO.setEmail(aChangedUserITO.getEmail());
		userEO.setPhone(aChangedUserITO.getPhone());
		userEO.setChangeTimestamp(aChangedUserITO.getChangeTimestamp());

		updateUserRoles(userEO, aChangedUserITO.getUserRoleList());
		updateUserSalesAreas(userEO, aChangedUserITO.getUserSalesAreaList());

		validateUserActivity(sessionUser, userEO, aChangedUserITO.isActive());
		userEO.setActive(aChangedUserITO.isActive());
	}

	/**
	 * {@inheritDoc}
	 *
	 * @see com.bcpraha.prj.psafs.bl.facade.admin.BCiAdminFacade#deleteUser(com.bcpraha.common.common.datamng.BCcDataId)
	 */
	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.DELETE_USER, paramName = USER_ID_PARAM_NAME)
	public void deleteUser(BCcDataId aUserId) {

		/* Supportive services */
		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcUserEO userEO = systemDAO.getUser(aUserId, LockMode.PESSIMISTIC_WRITE);

		systemDAO.deleteUser(userEO);
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.MERGE_USERS)
	public void mergeUsers(BCcDataId aSourceUserId, BCcDataId aTargetUserId) {

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		BCcUserEO sourceUserEO = systemDAO.getUser(aSourceUserId, LockMode.PESSIMISTIC_WRITE);
		BCcUserEO targetUserEO = systemDAO.getUser(aTargetUserId, LockMode.PESSIMISTIC_WRITE);

		BCcUserEO sourceChangeUserEO = systemDAO.getChangeEntityUser(sourceUserEO);
		if (BCsObjectUtils.objectsEqual(sourceUserEO, sourceChangeUserEO)) {
			sourceUserEO.setVisible(false);
			systemDAO.flush();
		}

		resolveUserMerge(sourceUserEO, targetUserEO, BCnMandant.PEUGEOT);
		resolveUserMerge(sourceUserEO, targetUserEO, BCnMandant.CITROEN);
		resolveUserMerge(sourceUserEO, targetUserEO, BCnMandant.DS);

		systemDAO.swapUserReferences(aSourceUserId, aTargetUserId);
		systemDAO.deleteUser(sourceUserEO);
	}

	private void resolveUserMerge(BCcUserEO aSourceUser, BCcUserEO aTargetUser, BCnMandant aMandant) {

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		BCcUserRoleEO sourceUserRole = getEntityForMandant(aSourceUser.getUserRoleCollection(), aMandant);
		BCcUserRoleEO targetUserRole = getEntityForMandant(aTargetUser.getUserRoleCollection(), aMandant);

		if (sourceUserRole != null && targetUserRole == null) {

			BCcUserRoleEO userRoleEO = new BCcUserRoleEO();
			userRoleEO.setMandant(sourceUserRole.getMandant());
			userRoleEO.setUser(aTargetUser);
			userRoleEO.setUserRoleDefinition(sourceUserRole.getUserRoleDefinition());

			systemDAO.deleteUserRole(sourceUserRole);
			systemDAO.flush();

			systemDAO.insertUserRole(userRoleEO);
			systemDAO.flush();

			boolean kamResponsibility = BCnUserRole.KEY_ACCOUNT_MANAGER.equals(sourceUserRole.getUserRoleDefinition().getUserRole());
			boolean b2bResponsibility = BCnUserRole.B2B_SMALL_FLEET.equals(sourceUserRole.getUserRoleDefinition().getUserRole());

			Collection<BCcUserSalesAreaEO> targetSalesAreaCollection = aTargetUser.getUserSalesAreaCollection();
			Collection<BCcUserSalesAreaEO> targetMandantSalesAreaCollection = getEntitiesForMandant(targetSalesAreaCollection, aMandant);

			Collection<BCcUserSalesAreaEO> sas = getEntitiesForMandant(aSourceUser.getUserSalesAreaCollection(), aMandant);
			for (BCcUserSalesAreaEO sourceUserSalesAreaEO : sas) {

				if (BCnSalesAreaResponsibilityType.KEY_ACCOUNT_MANAGER.equals(sourceUserSalesAreaEO.getResponsibilityType())
						&& !kamResponsibility) {
					continue;
				}
				if (BCnSalesAreaResponsibilityType.B2B_SMALL_FLEET.equals(sourceUserSalesAreaEO.getResponsibilityType()) && !b2bResponsibility) {
					continue;
				}

				boolean isPresent = false;
				for (BCcUserSalesAreaEO targetUserSalesAreaEO : targetMandantSalesAreaCollection) {
					if (targetUserSalesAreaEO.getSalesArea().getSalesAreaId().equals(sourceUserSalesAreaEO.getSalesArea().getSalesAreaId())
							&& (BCsObjectUtils.objectsEqual(
							sourceUserSalesAreaEO.getResponsibilityType(),
							targetUserSalesAreaEO.getResponsibilityType()))) {
						isPresent = true;
						break;
					}
				}

				if (!isPresent) {
					BCcUserSalesAreaEO newUserSalesAreaEO = new BCcUserSalesAreaEO();
					newUserSalesAreaEO.setMandant(sourceUserSalesAreaEO.getMandant());
					newUserSalesAreaEO.setResponsibilityType(sourceUserSalesAreaEO.getResponsibilityType());
					newUserSalesAreaEO.setSalesArea(sourceUserSalesAreaEO.getSalesArea());
					newUserSalesAreaEO.setUser(aTargetUser);

					systemDAO.deleteUserSalesArea(sourceUserSalesAreaEO);
					systemDAO.flush();

					systemDAO.insertUserSalesArea(newUserSalesAreaEO);
					systemDAO.flush();
				}
			}

		}

		Collection<BCcExternalSsoUserEO> sourceSsoReferentList = getEntitiesForMandant(
				systemDAO.resolveUserSsoUserReferentList(aSourceUser.getUserId()),
				aMandant);

		if (targetUserRole != null && targetUserRole.getUserRoleDefinition().getUserRole().isDealerUserRole()) {

			BCcExternalSsoUserEO targetSsoUserEO = getEntityForMandant(
					systemDAO.resolveUserSsoUserReferentList(aTargetUser.getUserId()),
					aMandant);

			if (targetSsoUserEO == null) {

				BCcExternalSsoUserEO sourceSsoUserEO = getEntityForMandant(sourceSsoReferentList, aMandant);

				if (sourceSsoUserEO != null) {
					sourceSsoReferentList.remove(sourceSsoUserEO);
					sourceSsoUserEO.setUser(aTargetUser);
					systemDAO.flush();
				}
			}

		}

		for (BCcExternalSsoUserEO ssoUserEO : sourceSsoReferentList) {

			BCiDealerDAO dealerDAO = getDaoManager().getDealerDAO();
			List<BCcDealerPersonEO> dealerPersonList = dealerDAO.resolveDealerPersonForExternalSsoUserList(
					systemDAO.getMandant(aMandant).getMandantId(),
					ssoUserEO.getExternalSsoUserId());

			for (BCcDealerPersonEO dealerPersonEO : dealerPersonList) {

				BCcDataId dealerPersonId = dealerPersonEO.getDealerPersonId();
				dealerPersonEO.setExternalSsoUser(null);

				if (dealerDAO.resolveIsDealerPersonReferenced(dealerPersonId)) {
					dealerPersonEO.setActive(false);
				}
				else {
					dealerDAO.deleteDealerPerson(dealerPersonEO);
				}
			}
			systemDAO.deleteExternalSsoUser(ssoUserEO);
			systemDAO.flush();
		}

		// Customer user

		Collection<BCcCustomerUserEO> sourceCustomerReferentList = getEntitiesForMandant(
				systemDAO.resolveCustomerUserReferentList(aSourceUser.getUserId()),
				aMandant);

		if (targetUserRole != null && targetUserRole.getUserRoleDefinition().getUserRole().isCustomerUserRole()) {

			BCcCustomerUserEO targetCustomerUserEO = getEntityForMandant(
					systemDAO.resolveCustomerUserReferentList(aTargetUser.getUserId()),
					aMandant);

			if (targetCustomerUserEO == null) {

				BCcCustomerUserEO sourceCustomerUserEO = getEntityForMandant(sourceCustomerReferentList, aMandant);

				if (sourceCustomerUserEO != null) {
					sourceCustomerReferentList.remove(sourceCustomerUserEO);
					sourceCustomerUserEO.setUser(aTargetUser);
					systemDAO.flush();
				}
			}
		}

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

		for (BCcCustomerUserEO customerUserEO : sourceCustomerReferentList) {
			customerDAO.deleteCustomerUser(customerUserEO);
			customerDAO.flush();
		}
	}

	private <T extends BCiMandantDependentEO> T getEntityForMandant(Collection<T> aCollection, BCnMandant aMandant) {

		T result = null;
		for (T token : aCollection) {
			if (aMandant.equals(token.getMandant().getMandant())) {
				result = token;
				break;
			}
		}
		return result;
	}

	private <T extends BCiMandantDependentEO> Collection<T> getEntitiesForMandant(Collection<T> aCollection, BCnMandant aMandant) {

		List<T> result = new LinkedList<>();
		for (T token : aCollection) {
			if (aMandant.equals(token.getMandant().getMandant())) {
				result.add(token);
			}
		}
		return result;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.MODIFY_USER, paramName = USER_ID_PARAM_NAME)
	public void changeUserPassword(BCcDataId aUserId, String aNewPassword) {
		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcUserEO userEO = systemDAO.getUser(aUserId, LockMode.PESSIMISTIC_WRITE);

		systemTOResolver.changeUserPassword(userEO, aNewPassword);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<BCcDataId, String>> findUsers(String aSearchPattern) {
		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		List<BCcUserEO> recordList = systemDAO.resolveUserList(null, aSearchPattern, true, sessionUser.getUserId());

		List<BCiKeyValueOTO<BCcDataId, String>> userList = new ArrayList<>();
		for (BCcUserEO userEO : recordList) {
			BCiKeyValueOTO<BCcDataId, String> userOTO = adminTOHelper.createUserOTO(userEO, true);
			userList.add(userOTO);
		}

		return userList;
	}

	@Override
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<BCcDataId, String>> getAvailableSalesAreaList(
			BCnMandant aMandant,
			BCnUserRole aUserRole,
			BCcDataId... aExcludedSalesAreaIds) {

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
		BCcMandantEO mandantEO = systemDAO.getMandant(aMandant);

		BCnSalesAreaResponsibilityType salesAreaResponsibilityType = BCnSalesAreaResponsibilityType.forUserRole(aUserRole);
		if (salesAreaResponsibilityType == null) {
			return Collections.emptyList();
		}

		List<BCcSalesAreaEO> salesAreaList = systemDAO.getUnassignedSalesAreaList(
				mandantEO.getMandantId(),
				false,
				BCnSalesAreaResponsibilityType.KEY_ACCOUNT_MANAGER.equals(salesAreaResponsibilityType),
				salesAreaResponsibilityType,
				aExcludedSalesAreaIds);

		List<BCiKeyValueOTO<BCcDataId, String>> keyValueList = new ArrayList<>(salesAreaList.size());
		for (BCcSalesAreaEO salesAreaEO : salesAreaList) {

			if (!StringUtils.isEmpty(salesAreaEO.getSalesAreaName())) {
				BCiKeyValueOTO<BCcDataId, String> keyValueOTO = adminTOHelper.fillKeyValueOTO(
						new BCcgdKeyValueOTO<>(),
						salesAreaEO.getSalesAreaId(),
						salesAreaEO.getSalesAreaName());

				keyValueList.add(keyValueOTO);
			}
		}

		return keyValueList;

	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCnUserRole> getAvailableUserRoleList(BCnMandant aMandant, BCcDataId aUserId) {
		List<BCnUserRole> userRoleList = resolveUserRolesForUser(aMandant, aUserId);

		return userRoleList;

	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCnUserRole> getVisibleUserRoleList() {

		List<BCnUserRole> userRoleList = resolveUserList(aUserRole -> {
			boolean supervisorRoleCondition = !BCnUserRole.SUPERVISOR.equals(aUserRole)
					|| BCnUserRole.SUPERVISOR.equals(getSessionUser().getCurrentUserRole());
			return !aUserRole.equals(BCnUserRole.CUSTOMER) && !aUserRole.equals(BCnUserRole.DEALER) && supervisorRoleCondition;
		});

		return userRoleList;
	}

	private List<BCnUserRole> resolveUserList(BCiAdminUserRoleResolver aUserRoleResolver) {
		List<BCnUserRole> userRoleList = new ArrayList<>();

		for (BCnUserRole userRole : BCnUserRole.values()) {
			if (aUserRoleResolver.resolveUserRole(userRole)) {
				userRoleList.add(userRole);
			}
		}

		return userRoleList;
	}

	private List<BCnUserRole> resolveUserRolesForUser(final BCnMandant aMandant, BCcDataId aUserId) {
		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcMandantEO mandantEO = systemDAO.getMandant(aMandant);

		List<BCcExternalSsoUserEO> externalUserList = systemDAO.getExternalSsoUserListForUser(aUserId);
		boolean isExternalUser = false;

		/* Is the user an external user for the mandant? */
		for (BCcExternalSsoUserEO externalSsoUserEO : externalUserList) {
			BCcMandantEO ssoUserMandantEO = externalSsoUserEO.getMandant();
			if (BCsObjectUtils.objectsEqual(ssoUserMandantEO, mandantEO)) {
				isExternalUser = true;
			}
			else {
				return Collections.emptyList();
			}
		}

		List<BCcCustomerUserEO> customerUserList = customerDAO.resolveCustomerUserList(null, aUserId);

		/* Is the user a customer user for the mandant? */

		boolean isCustomerUser = false;

		for (BCcCustomerUserEO customerUserEO : customerUserList) {
			BCcCustomerEO customerEO = customerUserEO.getCustomer();
			BCcMandantEO customerUserMandantEO = customerEO.getMandant();
			if (BCsObjectUtils.objectsEqual(customerUserMandantEO, mandantEO)) {
				isCustomerUser = true;
			}
			else {
				return Collections.emptyList();
			}

		}

		final boolean externalUser = isExternalUser;
		final boolean customerUser = isCustomerUser;

		List<BCnUserRole> userRoleList = resolveUserList(aUserRole -> {

			boolean dealerRoleCondition =
					((BCnMandant.CITROEN.equals(aMandant) || BCnMandant.DS.equals(aMandant)) ? BCnUserRole.MANAGING_CLERK.equals(aUserRole)
							: !BCnUserRole.DEALER.equals(aUserRole)) && aUserRole.isDealerUserRole() & externalUser & !customerUser;
			boolean customerRoleCondition = !BCnUserRole.CUSTOMER.equals(aUserRole)
					&& aUserRole.isCustomerUserRole() & !externalUser && customerUser;
			boolean internalRoleCondition =
					(!BCnUserRole.SUPERVISOR.equals(aUserRole) || BCnUserRole.SUPERVISOR.equals(getSessionUser().getCurrentUserRole()))
							&& !aUserRole.isDealerUserRole() && !aUserRole.isCustomerUserRole() && !externalUser && !customerUser;

			return dealerRoleCondition || customerRoleCondition || internalRoleCondition;
		});

		return userRoleList;
	}

	/* Customer interest management */

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.VIEW_CUSTOMER_INTEREST_LIST)
	public BCiCustomerInterestBrowseViewOTO getCustomerInterestBrowseView(BCiDataFilterITO<?> aDataFilter) {

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();
		BCiSessionUser sessionUser = getSessionUser();
		BCcDataId currentMandantId = sessionUser.getCurrentMandantId();

		List<BCiCustomerInterestItemOTO> customerInterestItemList = customerDAO.getCustomerInterestItemList(
				currentMandantId,
				aDataFilter);
		Long customerInterestItemCount = customerDAO.getCustomerInterestItemCount(currentMandantId, aDataFilter);

		BCnPermissionLevel customerInterestListExportPermissionLevel = adminSecurityResolver.resolveCustomerInterestListExportPermissionLevel(
				sessionUser);
		BCnPermissionLevel customerInterestCreationPermissionLevel = adminSecurityResolver.resolveCustomerInterestCreationPermissionLevel(
				sessionUser);

		BCiCustomerInterestBrowseViewOTO customerInterestBrowseViewOTO = adminTOHelper.fillCustomerInterestBrowseViewOTO(
				new BCcgdCustomerInterestBrowseViewOTO(),
				customerInterestItemList,
				customerInterestItemCount,
				customerInterestListExportPermissionLevel,
				customerInterestCreationPermissionLevel);

		return customerInterestBrowseViewOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.VIEW_CUSTOMER_INTEREST_LIST)
	public BCiGridConfigurationOTO modifyCustomerInterestConfiguration(
			BCnCustomerInterestGridViewType aViewType,
			BCiGridConfigurationOTO aGridConfigurationOTO) {

		return aGridConfigurationOTO;
	}

	@Override
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.EXPORT_CUSTOMER_INTEREST_LIST)
	public String getCustomerInterestBrowseExportAsyncProcess(final BCiExportDataFilterITO<?> aFilter) {

		String pId = getTransactionalAsyncProcessExecutor().createAsyncProcessTask((BCiAsyncProcessTaskExecutorCommand<BCcDataId>) aProcessTask -> createCustomerInterestBrowseExport(
				aFilter,
				aProcessTask));
		return pId;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.EXPORT_CUSTOMER_INTEREST_LIST)
	public BCcDataId getCustomerInterestBrowseExport(BCiExportDataFilterITO<?> aFilter) {
		return createCustomerInterestBrowseExport(aFilter, null);
	}

	/**
	 * @param aFilter data filter
	 * @param aProcessTask process task writable object of asynchronous process
	 * @return identifier of stored export document
	 */
	private BCcDataId createCustomerInterestBrowseExport(BCiExportDataFilterITO<?> aFilter, BCcProcessTask<BCcDataId> aProcessTask) {

		final BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

		BCcDataId exportDocId = getDataExportExecutor().exportData(
				aFilter,
				aProcessTask,
				(BCiSimpleExportDataCommand) filter -> customerDAO.getCustomerInterestItemList(getSessionUser().getCurrentMandantId(), filter));

		return exportDocId;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.VIEW_CUSTOMER_INTEREST, paramName = CUSTOMER_INTEREST_ID_PARAM_NAME)
	public BCiCustomerInterestDetailOTO getCustomerInterestDetail(BCcDataId aCustomerInterestId) {

		BCiSessionUser sessionUser = getSessionUser();

		BCcCustomerInterestEO customerInterestEO = getDaoManager().getCustomerDAO().getCustomerInterest(aCustomerInterestId, LockMode.NONE);
		BCnPermissionLevel customerInterestModificationPermissionLevel = adminSecurityResolver.resolveCustomerInterestModificationPermissionLevel(
				sessionUser,
				aCustomerInterestId);
		BCnPermissionLevel customerInterestDeletionPermissionLevel = adminSecurityResolver.resolveCustomerInterestDeletionPermissionLevel(
				sessionUser,
				aCustomerInterestId);

		BCnPermissionLevel customerInterestTypeModificationPermissionLevel = adminSecurityResolver.resolveCustomerInterestTypeModificationPermissionLevel(
				sessionUser,
				aCustomerInterestId);

		BCiCustomerInterestDetailOTO customerInterestDetailOTO = adminTOHelper.fillCustomerInterestDetailOTO(
				new BCcgdCustomerInterestDetailOTO(),
				customerInterestEO,
				customerInterestModificationPermissionLevel,
				customerInterestDeletionPermissionLevel,
				customerInterestTypeModificationPermissionLevel);

		return customerInterestDetailOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.CREATE_CUSTOMER_INTEREST)
	public BCcDataId createCustomerInterest(BCiNewCustomerInterestITO aNewCustomerInterestITO) {

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

		List<String> customerInterestNameList = aNewCustomerInterestITO.getCustomerInterestNameList();
		if (customerInterestNameList == null || customerInterestNameList.size() != 1) {
			throw new IllegalArgumentException("Customer interest name list has to contain exactly ONE name!");
		}

		BCcCustomerInterestGroupEO customerInterestGroupEO = customerDAO.getCustomerInterestGroup(
				aNewCustomerInterestITO.getCustomerInterestGroupId(),
				LockMode.NONE);
		String customerInterestName = customerInterestNameList.get(0);

		BCnPermissionLevel customerInterestTypeModificationPermissionLevel = BCnPermissionLevel.ENABLED;

		validateCustomerInterestType(customerInterestGroupEO.getCustomerInterestType(), null, customerInterestTypeModificationPermissionLevel);
		validateCustomerInterestName(customerInterestGroupEO.getCustomerInterestGroupId(), customerInterestName);

		String customerInterestCode = resolveCustomerInterestCode(customerInterestGroupEO.getCustomerInterestGroupId(), customerInterestName);

		BCcCustomerInterestEO customerInterestEO = new BCcCustomerInterestEO();
		customerInterestEO.setActive(aNewCustomerInterestITO.isActive());
		customerInterestEO.setCustomerInterestCode(customerInterestCode);
		customerInterestEO.setCustomerInterestGroup(customerInterestGroupEO);
		customerInterestEO.setCustomerInterestName(customerInterestName);

		customerInterestEO = customerDAO.insertCustomerInterest(customerInterestEO);

		return customerInterestEO.getCustomerInterestId();
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.MODIFY_CUSTOMER_INTEREST, paramName = "aChangedCustomerInterestITO.customerInterestId")
	public void modifyCustomerInterest(BCiChangedCustomerInterestITO aChangedCustomerInterestITO) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

		BCcDataId customerInterestId = aChangedCustomerInterestITO.getCustomerInterestId();

		BCcCustomerInterestEO customerInterestEO = customerDAO.getCustomerInterest(customerInterestId, LockMode.PESSIMISTIC_WRITE);

		String newCustomerInterestName = aChangedCustomerInterestITO.getCustomerInterestName();

		BCcCustomerInterestGroupEO customerInterestGroupEO = customerDAO.getCustomerInterestGroup(
				aChangedCustomerInterestITO.getCustomerInterestGroupId(),
				LockMode.NONE);

		BCnPermissionLevel customerInterestTypeModificationPermissionLevel = adminSecurityResolver.resolveCustomerInterestTypeModificationPermissionLevel(
				sessionUser,
				customerInterestId);

		validateCustomerInterestType(
				customerInterestGroupEO.getCustomerInterestType(),
				customerInterestEO.getCustomerInterestGroup().getCustomerInterestType(),
				customerInterestTypeModificationPermissionLevel);

		String customerInterestCode;
		if (customerInterestEO.getCustomerInterestName().equals(newCustomerInterestName)) {
			customerInterestCode = customerInterestEO.getCustomerInterestCode();
		}
		else {
			validateCustomerInterestName(customerInterestGroupEO.getCustomerInterestGroupId(), newCustomerInterestName);
			customerInterestCode = resolveCustomerInterestCode(
					customerInterestGroupEO.getCustomerInterestGroupId(),
					aChangedCustomerInterestITO.getCustomerInterestName());
		}

		customerInterestEO.setActive(aChangedCustomerInterestITO.isActive());
		customerInterestEO.setChangeTimestamp(aChangedCustomerInterestITO.getChangeTimestamp());
		customerInterestEO.setCustomerInterestCode(customerInterestCode);
		customerInterestEO.setCustomerInterestGroup(customerInterestGroupEO);
		customerInterestEO.setCustomerInterestName(aChangedCustomerInterestITO.getCustomerInterestName());
	}

	private String resolveCustomerInterestCode(BCcDataId aCustomerInterestGroupId, String aCustomerInterestName) {

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

		String customerInterestCode = Normalizer.normalize(aCustomerInterestName.toUpperCase(), Normalizer.Form.NFD).replaceAll("\\W", "_");
		if (customerInterestCode.length() > BCcgTOConstraintMetadata.LCU_CUSTOMER_INTEREST_ENTITY.CUSTOMER_INTEREST_CODE_LENGTH) {
			customerInterestCode = customerInterestCode.substring(
					0,
					BCcgTOConstraintMetadata.LCU_CUSTOMER_INTEREST_ENTITY.CUSTOMER_INTEREST_CODE_LENGTH);
		}

		BCcCustomerInterestEO customerInterestEO = customerDAO.findCustomerInterest(
				aCustomerInterestGroupId,
				customerInterestCode,
				null);

		int i = 0;

		while (customerInterestEO != null) {

			String counter = String.valueOf(++i);
			customerInterestCode = customerInterestCode.substring(0, customerInterestCode.length() - 1 - counter.length()) + "_" + counter;

			customerInterestEO = customerDAO.findCustomerInterest(
					aCustomerInterestGroupId,
					customerInterestCode,
					null);
		}

		return customerInterestCode;
	}

	/**
	 * Validates the customer interest type
	 *
	 * @param aNewCustomerInterestType New customer care type
	 * @param aOldCustomerInterestType Old customer care type
	 * @param aCustomerInterestTypePermissionLevel The permission level for modification of the
	 * 		customer interest type
	 */
	private void validateCustomerInterestType(
			BCnCustomerInterestType aNewCustomerInterestType,
			BCnCustomerInterestType aOldCustomerInterestType,
			BCnPermissionLevel aCustomerInterestTypePermissionLevel) {
		if (!BCnPermissionLevel.ENABLED.equals(aCustomerInterestTypePermissionLevel)) {
			if (!BCsObjectUtils.objectsEqual(aNewCustomerInterestType, aOldCustomerInterestType)) {
				throw new AccessDeniedException("The customer interest type can't be changed!");
			}
		}
	}

	private void validateCustomerInterestName(
			BCcDataId aCustomerInterestGroupId,
			String aCustomerInterestName) {

		BCcCustomerInterestEO customerInterest = getDaoManager().getCustomerDAO().findCustomerInterest(
				aCustomerInterestGroupId,
				null,
				aCustomerInterestName);
		if (customerInterest != null) {
			throw new BCxLocalizableException(BCsLocalizator.getText(BCrgPSAFSBundle.CUSTOMER_INTEREST_NAMEALREADYEXISTS), null);
		}
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.DELETE_CUSTOMER_INTEREST, paramName = CUSTOMER_INTEREST_ID_PARAM_NAME)
	public void deleteCustomerInterest(BCcDataId aCustomerInterestId) {

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

		BCcCustomerInterestEO customerInterest = customerDAO.getCustomerInterest(aCustomerInterestId, LockMode.PESSIMISTIC_WRITE);
		customerDAO.deleteCustomerInterest(customerInterest);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<BCcDataId, String>> getCustomerInterestGroupList(BCnCustomerInterestType aCustomerInterestType) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();
		List<BCcCustomerInterestGroupEO> customerInterestGroupList = customerDAO.getCustomerInterestGroupList(
				sessionUser.getCurrentMandantId(),
				aCustomerInterestType);

		List<BCiKeyValueOTO<BCcDataId, String>> libraryItemList = adminTOHelper.createLibraryItemList(customerInterestGroupList);
		return libraryItemList;
	}

	/* Data import/export */

	@Override
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.IMPORT_ARCAD_DATA)
	public String getImportArcadDataAsyncProcess() {

		String pId = getAsyncProcessExecutor().createAsyncProcessTask((BCiAsyncProcessTaskExecutorCommand<BCcDataId>) aProcessTask -> getExternalProviderManager().getArcadProvider().importExternalData(
				getSessionUser(),
				aProcessTask));
		return pId;
	}

	@Override
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.IMPORT_SSO_DATA)
	public String getImportSsoDataAsyncProcess() {

		String pId = getAsyncProcessExecutor().createAsyncProcessTask((BCiAsyncProcessTaskExecutorCommand<BCcDataId>) aProcessTask -> getExternalProviderManager().getPsaSsoProvider().importExternalData(
				getSessionUser(),
				aProcessTask));
		return pId;
	}

	@Override
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.EXPORT_BKO_DATA)
	public String getExportBkoDataAsyncProcess() {

		String pId = getAsyncProcessExecutor().createAsyncProcessTask((BCiAsyncProcessTaskExecutorCommand<BCcDataId>) aProcessTask -> {

			BCiDocumentOTO internalData = getExternalProviderManager().getBkoProvider().exportInternalData(
					getSessionUser(),
					null,
					aProcessTask);
			final LinkedList<BCiDocumentOTO> result = new LinkedList<>();
			result.add(internalData);

			getDataExportExecutor().exportData(
					documentExportService,
					null,
					aProcessTask,
					new BCiExportDataCommand<>() {

						@Override
						public List<? extends BCiOutputDataObject> getData(BCiExportDataFilterITO<?> aFilter) {
							return result;
						}

						@Override
						public Long getCount(BCiExportDataFilterITO<?> aFilter) {
							return 0L;
						}
					});
		});
		return pId;
	}

	@Override
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.IMPORT_ESSOR_DATA)
	public String getImportEssorDataAsyncProcess() {

		String pId = getAsyncProcessExecutor().createAsyncProcessTask((BCiAsyncProcessTaskExecutorCommand<BCcDataId>) aProcessTask -> getExternalProviderManager().getEssorProvider().importExternalData(
				getSessionUser(),
				aProcessTask));
		return pId;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.VIEW_ESSOR_EXPORT_LOG_LIST)
	public BCiExternalSystemLogBrowseViewOTO getEssorExportLogBrowseView(BCiDataFilterITO<?> aDataFilter) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiExternalSystemDAO externalSystemDAO = getDaoManager().getExternalSystemDAO();

		BCcDataId externalSystemId = getExternalProviderManager().getEssorProvider().getExternalSystemId(sessionUser.getCurrentMandant());
		BCnExternalSystemOperationType exportOperationType = BCnExternalSystemOperationType.DATA_EXPORT;

		List<BCiExternalSystemLogItemOTO> externalSystemLogItemList = externalSystemDAO.getExternalSystemLogItemList(
				externalSystemId,
				exportOperationType,
				aDataFilter);
		Long externalSystemLogItemCount = externalSystemDAO.getExternalSystemLogItemCount(externalSystemId, exportOperationType, aDataFilter);

		BCnPermissionLevel externalSystemLogListExportPermissionLevel = adminSecurityResolver.resolveEssorExportLogListExportPermissionLevel(
				sessionUser);

		BCiExternalSystemLogBrowseViewOTO userBrowseViewOTO = adminTOHelper.fillExternalSystemLogBrowseViewOTO(
				new BCcgdExternalSystemLogBrowseViewOTO(),
				externalSystemLogItemList,
				externalSystemLogItemCount,
				externalSystemId,
				externalSystemLogListExportPermissionLevel);

		return userBrowseViewOTO;

	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.VIEW_ESSOR_EXPORT_LOG_LIST)
	public BCiGridConfigurationOTO modifyEssorExportLogGridConfiguration(
			BCnExternalSystemLogGridViewType aViewType,
			BCiGridConfigurationOTO aGridConfiguration) {

		return aGridConfiguration;
	}

	@Override
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.EXPORT_ESSOR_EXPORT_LOG_LIST)
	public String getEssorExportLogBrowseExportAsyncProcess(final BCiExportDataFilterITO<?> aFilter) {
		String pId = getTransactionalAsyncProcessExecutor().createAsyncProcessTask((BCiAsyncProcessTaskExecutorCommand<BCcDataId>) aProcessTask -> createExportLogBrowseExport(
				aFilter,
				aProcessTask));
		return pId;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.EXPORT_ESSOR_EXPORT_LOG_LIST)
	public BCcDataId getEssorExportLogBrowseExport(BCiExportDataFilterITO<?> aFilter) {

		return createExportLogBrowseExport(aFilter, null);

	}

	/**
	 * @param aFilter data filter
	 * @param aProcessTask process task writable object of asynchronous process
	 * @return identifier of stored export document
	 */
	private BCcDataId createExportLogBrowseExport(BCiExportDataFilterITO<?> aFilter, BCcProcessTask<BCcDataId> aProcessTask) {

		BCiSessionUser sessionUser = getSessionUser();
		final BCiExternalSystemDAO externalSystemDAO = getDaoManager().getExternalSystemDAO();

		final BCcDataId externalSystemId = getExternalProviderManager().getEssorProvider().getExternalSystemId(sessionUser.getCurrentMandant());
		final BCnExternalSystemOperationType exportOperationType = BCnExternalSystemOperationType.DATA_EXPORT;

		BCcDataId exportDocId = getDataExportExecutor().exportData(
				aFilter,
				aProcessTask,
				new BCiExportDataCommand<>() {
					@Override
					public List<? extends BCiOutputDataObject> getData(BCiExportDataFilterITO<?> aExportDataFilterITO) {
						return externalSystemDAO.getExternalSystemLogItemList(externalSystemId, exportOperationType, aExportDataFilterITO);
					}

					@Override
					public Long getCount(BCiExportDataFilterITO<?> aExportDataFilterITO) {
						return externalSystemDAO.getExternalSystemLogItemCount(externalSystemId, exportOperationType, aExportDataFilterITO);
					}
				});

		return exportDocId;
	}

	@Override
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCnExternalSystemDataExportType> getAvailableExternalSystemDataExportTypeList(BCcDataId aExternalSystemId) {

		BCiExternalProviderManager externalProviderManager = getExternalProviderManager();
		BCiExternalCommonProvider provider = externalProviderManager.getProvider(aExternalSystemId);

		return Arrays.asList(provider.getSupportedDataExportTypes());
	}

	@Override
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.EXPORT_ESSOR_DATA)
	public String getExportEssorCarBonusApplicationDataAsyncProcess() {

		String pId = createExportEssorDataAsyncProcess(BCnExternalSystemDataExportType.ESSOR_CAR_BONUS_APPLICATION);
		return pId;
	}

	@Override
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.EXPORT_ESSOR_DATA)
	public String getExportEssorSpecialBonusDataAsyncProcess() {

		String pId = createExportEssorDataAsyncProcess(BCnExternalSystemDataExportType.ESSOR_SPECIAL_BONUS);
		return pId;
	}

	@Override
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.EXPORT_ESSOR_DATA)
	public String getExportEssorAdvertisingSubsidyInitialPaymentDataAsyncProcess() {

		String pId = createExportEssorDataAsyncProcess(BCnExternalSystemDataExportType.ESSOR_ADVERTISING_SUBSIDY_INITIAL_PAYMENT);
		return pId;
	}

	@Override
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.EXPORT_ESSOR_DATA)
	public String getExportEssorAdvertisingSubsidyAdditionalPaymentDataAsyncProcess() {
		String pId = createExportEssorDataAsyncProcess(BCnExternalSystemDataExportType.ESSOR_ADVERTISING_SUBSIDY_ADDITIONAL_PAYMENT);
		return pId;
	}

	/**
	 * Creates asynchronous process for exporting ESSOR data
	 *
	 * @param aExternalSystemDataExportType the type of external system export data
	 * @return the process identifier
	 */
	private String createExportEssorDataAsyncProcess(final BCnExternalSystemDataExportType aExternalSystemDataExportType) {

		String pId = getAsyncProcessExecutor().createAsyncProcessTask((BCiAsyncProcessTaskExecutorCommand<BCcDataId>) aProcessTask -> {

			BCiDocumentOTO internalData = getExternalProviderManager().getEssorProvider().exportInternalData(
					getSessionUser(),
					aExternalSystemDataExportType,
					aProcessTask);
			final LinkedList<BCiDocumentOTO> result = new LinkedList<>();
			result.add(internalData);

			getDataExportExecutor().exportData(
					documentExportService,
					null,
					aProcessTask,
					new BCiExportDataCommand<>() {

						@Override
						public List<? extends BCiOutputDataObject> getData(BCiExportDataFilterITO<?> aFilter) {
							return result;
						}

						@Override
						public Long getCount(BCiExportDataFilterITO<?> aFilter) {
							return 0L;
						}
					});
		});
		return pId;

	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.GENERATE_USER_LOGIN_STATISTICS_REPORT)
	public BCiUserLoginStatisticsConfigOTO getUserLoginStatisticsConfig(final BCnUserRole aUserRole) {

		Date firstLoginDate = getDaoManager().getSystemDAO().findFirstLoginDateForUserRole(getSessionUser().getCurrentMandantId(), aUserRole);

		BCigdUserLoginStatisticsConfigOTO userLoginStatisticsConfigOTO = new BCcgdUserLoginStatisticsConfigOTO();
		userLoginStatisticsConfigOTO.setFirstLoginDate(firstLoginDate);

		return userLoginStatisticsConfigOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.GENERATE_USER_LOGIN_STATISTICS_REPORT)
	public BCcDataId getUserLoginStatisticsReport(final BCiUserLoginStatisticsReportFilterITO aUserLoginStatisticsDataITO) {
		return createUserLoginStatisticsReport(null, aUserLoginStatisticsDataITO);
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.GENERATE_USER_LOGIN_STATISTICS_REPORT)
	public String getUserLoginStatisticsReportAsyncProcess(final BCiUserLoginStatisticsReportFilterITO aUserLoginStatisticsDataITO) {

		String pId = getTransactionalAsyncProcessExecutor().createAsyncProcessTask((BCiAsyncProcessTaskExecutorCommand<BCcDataId>) aProcessTask -> createUserLoginStatisticsReport(
				aProcessTask,
				aUserLoginStatisticsDataITO));
		return pId;
	}

	private BCcDataId createUserLoginStatisticsReport(
			BCcProcessTask<BCcDataId> aProcessTask,
			final BCiUserLoginStatisticsReportFilterITO aUserLoginStatisticsReportFilterITO) {

		BCcDataId docId = getDataReportExecutor().generateReport(
				userLoginStatisticsReportService,
				aProcessTask,
				() -> resolveUserLoginStatisticsReportData(getSessionUser(), aUserLoginStatisticsReportFilterITO));
		return docId;
	}

	private BCiUserLoginStatisticsReportDataOTO resolveUserLoginStatisticsReportData(
			BCiSessionUser aSessionUser,
			BCiUserLoginStatisticsReportFilterITO aUserLoginStatisticsReportFilterITO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiDealerDAO dealerDAO = daoManager.getDealerDAO();

		BCcDataId mandantId = aSessionUser.getCurrentMandantId();

		BCnUserRole userRole = aUserLoginStatisticsReportFilterITO.getUserRole();
		BCnUserRole[] userRoles = userRole == null ? null : new BCnUserRole[] {
				userRole
		};
		// We want to get ALL the data if this flag is set to false
		Boolean onlyActive = Boolean.TRUE.equals(aUserLoginStatisticsReportFilterITO.getOnlyActiveUsers()) ? true : null;
		boolean atLeastOneLogin = Boolean.TRUE.equals(aUserLoginStatisticsReportFilterITO.getAtLeastOneAction());

		Date dateFrom = BCsDateTimeUtils.resolveStartOfDay(
				aUserLoginStatisticsReportFilterITO.getDateFrom(),
				aSessionUser.getCurrentTimeZone(),
				aSessionUser.getCurrentLocale());
		Date dateTo = BCsDateTimeUtils.resolveEndOfDay(
				aUserLoginStatisticsReportFilterITO.getDateTo(),
				aSessionUser.getCurrentTimeZone(),
				aSessionUser.getCurrentLocale());

		List<BCcUserEO> userList = systemDAO.resolveUserList(
				mandantId,
				null,
				userRoles,
				onlyActive,
				null,
				atLeastOneLogin ? dateFrom : null,
				atLeastOneLogin ? dateTo : null,
				null,
				null);

		Map<BCcDataId, Date> latestUserLoginMap = systemDAO.getLatestUserLoginMap(mandantId, null, userRoles, onlyActive, null, null);

		Map<BCcDataId, BCiUserLoginStatisticsItemOTO> userLoginStatisticsMap = systemDAO.getUserLoginStatisticsMap(
				mandantId,
				null,
				userRoles,
				onlyActive,
				null,
				dateFrom,
				dateTo,
				null);

		List<BCiUserLoginStatisticsReportItemOTO> userLoginStatisticsItemList = new ArrayList<>(
				userList.size());

		for (BCcUserEO userEO : userList) {

			BCcDataId userId = userEO.getUserId();
			List<BCcDealerEO> dealerList = dealerDAO.getDealerListForUser(mandantId, userId, null, null);

			Date lastLoginDate = latestUserLoginMap.get(userId);
			Long totalLoginCount = null;
			Long totalLoginMillis = null;

			BCiUserLoginStatisticsItemOTO userStatistics = userLoginStatisticsMap.get(userId);
			if (userStatistics != null) {
				totalLoginCount = userStatistics.getTotalLoginCount();
				totalLoginMillis = userStatistics.getTotalActiveTimeMillis();
			}

			BCigdUserLoginStatisticsReportItemOTO userLoginStatisticsReportItemOTO = adminTOHelper.fillUserLoginStatisticsReportItemOTO(
					new BCcgdUserLoginStatisticsReportItemOTO(),
					userEO,
					dealerList,
					aSessionUser.getCurrentMandant(),
					totalLoginCount,
					totalLoginMillis,
					lastLoginDate);

			userLoginStatisticsItemList.add(userLoginStatisticsReportItemOTO);
		}

		Date currentDate = BCsDateTimeUtils.createCurrentDate();

		BCiUserLoginStatisticsReportDataOTO userLoginStatisticsReportDataOTO = adminTOHelper.fillUserLoginStatisticsReportDataOTO(
				new BCcgdUserLoginStatisticsReportDataOTO(),
				aUserLoginStatisticsReportFilterITO,
				userLoginStatisticsItemList,
				currentDate);
		return userLoginStatisticsReportDataOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.VIEW_CUSTOMER_CONTRACT_CONDITION_LIST)
	public BCiCustomerContractConditionBrowseViewOTO getCustomerContractConditionBrowseView(BCiDataFilterITO<?> aDataFilter) {

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();
		BCiSessionUser sessionUser = getSessionUser();
		BCcDataId currentMandantId = sessionUser.getCurrentMandantId();

		List<BCiCustomerContractConditionItemOTO> customerContractConditionItemList = customerDAO.getCustomerContractConditionItemList(
				currentMandantId,
				aDataFilter);
		Long customerContractConditionItemCount = customerDAO.getCustomerContractConditionItemCount(currentMandantId, aDataFilter);

		BCnPermissionLevel customerContractConditionListExportPermissionLevel = adminSecurityResolver.resolveCustomerContractConditionListExportPermissionLevel(
				sessionUser);

		BCiCustomerContractConditionBrowseViewOTO customerContractConditionBrowseViewOTO = adminTOHelper.fillCustomerContractConditionBrowseViewOTO(
				new BCcgdCustomerContractConditionBrowseViewOTO(),
				customerContractConditionItemList,
				customerContractConditionItemCount,
				customerContractConditionListExportPermissionLevel);

		return customerContractConditionBrowseViewOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.VIEW_CUSTOMER_CONTRACT_CONDITION_LIST)
	public BCiGridConfigurationOTO modifyCustomerContractConditionGridConfiguration(
			BCnCustomerContractConditionGridViewType aViewType,
			BCiGridConfigurationOTO aGridConfigurationOTO) {

		BCcFilterLogicalNode logicalNode = (BCcFilterLogicalNode) aGridConfigurationOTO.getSimpleCriteria();

		BCcFilterBinaryCondition<Boolean> tlCustomers = BCsFilterUtils.createCondition(
				BCcgTOMetadata.ADMIN_CUSTOMER_CONTRACT_CONDITION_ITEM_OTO.ACTIVE,
				BCnComparisonOperator.EQUALS,
				Boolean.TRUE);
		logicalNode.getChildList().add(tlCustomers);

		return aGridConfigurationOTO;
	}

	@Override
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.EXPORT_CUSTOMER_CONTRACT_CONDITION_LIST)
	public String getCustomerContractConditionBrowseExportAsyncProcess(BCiExportDataFilterITO<?> aFilter) {

		String pId = getTransactionalAsyncProcessExecutor().createAsyncProcessTask((BCiAsyncProcessTaskExecutorCommand<BCcDataId>) aProcessTask -> createCustomerContractConditionBrowseExport(
				aFilter,
				aProcessTask));
		return pId;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.EXPORT_CUSTOMER_CONTRACT_CONDITION_LIST)
	public BCcDataId getCustomerContractConditionBrowseExport(BCiExportDataFilterITO<?> aFilter) {

		return createCustomerContractConditionBrowseExport(aFilter, null);
	}

	/**
	 * @param aFilter data filter
	 * @param aProcessTask process task writable object of asynchronous process
	 * @return identifier of stored export document
	 */
	private BCcDataId createCustomerContractConditionBrowseExport(BCiExportDataFilterITO<?> aFilter, BCcProcessTask<BCcDataId> aProcessTask) {

		final BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

		BCcDataId exportDocId = getDataExportExecutor().exportData(
				aFilter,
				aProcessTask,
				(BCiSimpleExportDataCommand) filter -> customerDAO.getCustomerContractConditionItemList(
						getSessionUser().getCurrentMandantId(),
						filter));

		return exportDocId;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.EXPORT_CUSTOMER_CONTRACT_CONDITION_DATA, paramName = CUSTOMER_CONTRACT_CONDITION_ID_PARAM_NAME)
	public BCcDataId getCustomerContractConditionDataExport(BCcDataId aCustomerContractConditionId) {
		return createCustomerContractConditionDataExport(aCustomerContractConditionId, null);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.EXPORT_CUSTOMER_CONTRACT_CONDITION_DATA, paramName = CUSTOMER_CONTRACT_CONDITION_ID_PARAM_NAME)
	public String getCustomerContractConditionDataExportAsyncProcess(BCcDataId aCustomerContractConditionId) {
		String pId = getTransactionalAsyncProcessExecutor().createAsyncProcessTask((BCiAsyncProcessTaskExecutorCommand<BCcDataId>) aProcessTask -> createCustomerContractConditionDataExport(
				aCustomerContractConditionId,
				aProcessTask));
		return pId;
	}

	private BCcDataId createCustomerContractConditionDataExport(
			BCcDataId aCustomerContractConditionId,
			BCcProcessTask<BCcDataId> aProcessTask) {

		BCcDataId docId = getDataReportExecutor().generateReport(
				customerContractConditionTemplateReportService,
				aProcessTask,
				() -> customerContractTOResolver.resolveCustomerContractConditionTemplateReportData(aCustomerContractConditionId));
		return docId;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.VALIDATE_CUSTOMER_CONTRACT_CONDITION_DATA)
	public BCcDataId getCustomerContractConditionImportValidationReport(
			BCiCustomerContractConditionImportDataITO aCustomerContractConditionImportDataITO) {
		return createCustomerContractConditionValidationReport(aCustomerContractConditionImportDataITO, null);
	}

	@Override
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.VALIDATE_CUSTOMER_CONTRACT_CONDITION_DATA)
	public String getCustomerContractConditionImportValidationReportAsyncProcess(
			final BCiCustomerContractConditionImportDataITO aCustomerContractConditionImportDataITO) {

		String pId = getTransactionalAsyncProcessExecutor().createAsyncProcessTask((BCiAsyncProcessTaskExecutorCommand<BCcDataId>) aProcessTask -> createCustomerContractConditionValidationReport(
				aCustomerContractConditionImportDataITO,
				aProcessTask));
		return pId;
	}

	private BCcDataId createCustomerContractConditionValidationReport(
			BCiCustomerContractConditionImportDataITO aCustomerContractConditionImportDataITO,
			BCcProcessTask<BCcDataId> aProcessTask) {

		BCcDataId verificationDocumentId = customerContractConditionCoreService.verifyCustomerContractConditions(
				getSessionUser().getCurrentMandant(),
				aCustomerContractConditionImportDataITO.getConditionStartDate(),
				aCustomerContractConditionImportDataITO.getConditionEndDate(),
				aCustomerContractConditionImportDataITO.getDocumentId());

		if (aProcessTask != null) {
			aProcessTask.setData(verificationDocumentId);
		}

		return verificationDocumentId;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.IMPORT_CUSTOMER_CONTRACT_CONDITION_DATA)
	public void importCustomerContractConditions(final BCiCustomerContractConditionImportDataITO aCustomerContractConditionImportDataITO) {

		customerContractConditionCoreService.importCustomerContractConditions(
				getSessionUser().getCurrentMandant(),
				aCustomerContractConditionImportDataITO.getConditionStartDate(),
				aCustomerContractConditionImportDataITO.getConditionEndDate(),
				aCustomerContractConditionImportDataITO.getDocumentId());
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.SPLIT_CUSTOMER_CONTRACT_PERIODS)
	public int getCustomerContractPeriodsToSplitCount(BCcDataId aCustomerContractTypeId) {

		BCiSessionUser sessionUser = getSessionUser();

		List<BCcDataId> customerContractPeriodListId = resolveCustomerContractPeriodIdList(sessionUser, aCustomerContractTypeId);

		return customerContractPeriodListId.size();
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.SPLIT_CUSTOMER_CONTRACT_PERIODS)
	public void splitCustomerContractPeriods(
			BCcDataId aCustomerContractTypeId,
			BCnCustomerContractPeriodSplitStrategyType aCustomerContractPeriodSplitStrategyType,
			String aCarModelMapping) {

		BCcProcessTask<BCcDataId> processTask = BCcProcessTask.createInstance();
		splitCustomerContractPeriods(aCustomerContractTypeId, aCustomerContractPeriodSplitStrategyType, aCarModelMapping, processTask);
	}

	@Override
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.SPLIT_CUSTOMER_CONTRACT_PERIODS)
	public String getSplitCustomerContractPeriodsAsyncProcess(
			BCcDataId aCustomerContractTypeId,
			BCnCustomerContractPeriodSplitStrategyType aCustomerContractPeriodSplitStrategyType,
			String aCarModelMapping) {

		String pId = getAsyncProcessExecutor().createAsyncProcessTask((BCiAsyncProcessTaskExecutorCommand<BCcDataId>) aProcessTask ->
				splitCustomerContractPeriods(aCustomerContractTypeId, aCustomerContractPeriodSplitStrategyType, aCarModelMapping, aProcessTask));

		return pId;
	}

	private void splitCustomerContractPeriods(
			BCcDataId aCustomerContractTypeId,
			BCnCustomerContractPeriodSplitStrategyType aCustomerContractPeriodSplitStrategyType,
			String aCarModelMapping,
			BCcProcessTask<BCcDataId> aProcessTask) {

		BCiSessionUser sessionUser = getSessionUser();

		List<BCcDataId> customerContractPeriodIdList =
				getTransactionalConcurrencyMediator().execute(
						() -> resolveCustomerContractPeriodIdList(sessionUser, aCustomerContractTypeId),
						BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND,
						"Resolve customer contract period id list.");

		BCiProgressHolder progressHolder = new BCcProgressHolder(aProcessTask, customerContractPeriodIdList.size());

		for (BCcDataId customerContractPeriodId : customerContractPeriodIdList) {
			getTransactionalConcurrencyMediator().execute(
					() -> customerContractConditionCoreService.splitCustomerContractPeriod(
							customerContractPeriodId, aCustomerContractPeriodSplitStrategyType, aCarModelMapping),
					BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND,
					"Customer contract period split, customerContractPeriodId: " + customerContractPeriodId);

			progressHolder.update();
		}
	}

	private List<BCcDataId> resolveCustomerContractPeriodIdList(BCiSessionUser aSessionUser, BCcDataId aCustomerContractTypeId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcSystemConfigurationEO systemConfigurationEO = systemDAO.getSystemConfiguration(aSessionUser.getCurrentMandantId());
		Date startDate = systemConfigurationEO.getCustomerContractPeriodSplitRequiredSince();

		List<BCcCustomerContractPeriodEO> customerContractPeriodList = customerDAO.resolveCustomerContractPeriodList(
				aSessionUser.getCurrentMandantId(),
				aCustomerContractTypeId,
				null,
				null,
				startDate,
				null,
				true);

		return customerContractPeriodList.stream().map(BCcCustomerContractPeriodEO::getCustomerContractPeriodId).collect(Collectors.toList());
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<BCcDataId, String>> getAvailableCustomerContractTypeList() {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		List<BCcCustomerContractTypeEO> customerContractTypeList = customerDAO.getCustomerContractTypeList(
				sessionUser.getCurrentMandantId(),
				null,
				null,
				true,
				null,
				null);

		List<BCiKeyValueOTO<BCcDataId, String>> keyValueList = adminTOHelper.createLibraryItemList(customerContractTypeList);
		return keyValueList;
	}

	/**
	 * Validates user name against existing users
	 *
	 * @param aUserEO task category EO or <code>null</code>
	 * @param aUserName Test user name
	 */
	private void validateLoginName(BCcUserEO aUserEO, String aUserName) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcUserEO foundUserEO = systemDAO.findUser(aUserName, true);

		if (foundUserEO == null) {
			return;
		}

		if (!BCsObjectUtils.objectsEqual(aUserEO, foundUserEO)) {
			String localizedMessage = BCsLocalizator.getText(BCrgPSAFSBundle.ADMIN_FACADE_ADMINLOGINNAMEALREADYEXIST, aUserName);
			throw new BCxLocalizableException(localizedMessage, null);
		}
	}

	/**
	 * Validates the user activity
	 *
	 * @param aSessionUser the session user
	 * @param aUserEO the user
	 * @param aNewIsActive new "activity" flag
	 */
	private void validateUserActivity(BCiSessionUser aSessionUser, BCcUserEO aUserEO, boolean aNewIsActive) {

		if (aUserEO == null) {
			return;
		}

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();
		List<BCcCustomerUserEO> customerUserList = customerDAO.resolveCustomerUserList(null, aUserEO.getUserId());
		for (BCcCustomerUserEO customerUserEO : customerUserList) {

			BCnPermissionLevel permissionLevel = customerSecurityResolver.resolveCustomerUserIsActiveModificationPermissionLevel(
					aSessionUser,
					customerUserEO.getCustomerUserId(),
					true);
			if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
				if (aUserEO.isActive() != aNewIsActive) {
					throw BCsExceptionFactory.localizableException(
							BCsLocalizator.getText(BCrgPSAFSBundle.ADMIN_FACADE_CUSTOMERUSERCANTBEACTIVATED),
							null,
							BCnMessageType.WARNING);
				}
			}
		}
	}

	/**
	 * Updates user role.
	 *
	 * @param aUserEO user EO
	 * @param aUserRoleList list contains a required user roles
	 */
	private void updateUserRoles(BCcUserEO aUserEO, List<BCiUserRoleITO> aUserRoleList) {

		if (aUserRoleList == null) {
			return;
		}

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
		Map<BCnMandant, BCnUserRole> newUserRolesForMandant = new HashMap<>();

		for (BCiUserRoleITO userRoleITO : aUserRoleList) {
			BCnMandant mandant = userRoleITO.getMandant();
			BCnUserRole userRole = userRoleITO.getUserRole();

			if (newUserRolesForMandant.containsKey(mandant)) {
				throw new BCxInvalidDataException("The user has already assigned the role [" + userRoleITO.getUserRole() + "] for the mandant ["
						+ userRoleITO.getMandant() + "] !");
			}
			newUserRolesForMandant.put(mandant, userRole);

		}

		Collection<BCcUserRoleEO> userRoleCollection = aUserEO.getUserRoleCollection();

		if (!userRoleCollection.isEmpty()) {
			List<BCcUserRoleEO> userRoleList = new ArrayList<>(userRoleCollection);

			for (BCcUserRoleEO userRoleEO : userRoleList) {
				BCnMandant mandant = userRoleEO.getMandant().getMandant();
				BCnUserRole userRole = userRoleEO.getUserRoleDefinition().getUserRole();

				BCnUserRole newUserRole = newUserRolesForMandant.get(mandant);
				if (BCsObjectUtils.objectsEqual(newUserRole, userRole)) {
					newUserRolesForMandant.remove(mandant);
				}
				else {
					systemDAO.deleteUserRole(userRoleEO);
				}
			}
		}

		systemDAO.flush();

		for (Entry<BCnMandant, BCnUserRole> entry : newUserRolesForMandant.entrySet()) {
			BCnMandant mandant = entry.getKey();
			BCnUserRole userRole = entry.getValue();

			BCcMandantEO mandantEO = systemDAO.getMandant(mandant);
			BCcUserRoleDefinitionEO userRoleDefinitionEO = systemDAO.getUserRoleDefinition(userRole);

			validateUserRole(aUserEO, mandant, userRole);

			BCcUserRoleEO newUserRoleEO = new BCcUserRoleEO();
			newUserRoleEO.setUser(aUserEO);
			newUserRoleEO.setUserRoleDefinition(userRoleDefinitionEO);
			newUserRoleEO.setMandant(mandantEO);

			systemDAO.insertUserRole(newUserRoleEO);
		}
	}

	/**
	 * Updates user sales area
	 *
	 * @param aUserEO user EO
	 * @param aUserSalesAreaList list contains user sales area
	 */
	private void updateUserSalesAreas(BCcUserEO aUserEO, List<BCiUserSalesAreaITO> aUserSalesAreaList) {

		/* Support service */
		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		/* Creation of the user role map for the validation */
		Map<BCnMandant, BCnUserRole> userRoleMap = resolveUserRoleForMandant(aUserEO);

		Map<BCcMandantEO, Set<BCcSalesAreaEO>> areasForMandants = new HashMap<>();

		if (aUserSalesAreaList != null) {
			/* ... if there are any changes ... */
			for (BCiUserSalesAreaITO userSalesAreaITO : aUserSalesAreaList) {

				BCcMandantEO mandantEO = systemDAO.getMandant(userSalesAreaITO.getMandant());
				BCcSalesAreaEO salesAreaEO = systemDAO.getSalesArea(userSalesAreaITO.getSalesAreaId());

				Set<BCcSalesAreaEO> salesAreasSet = areasForMandants.computeIfAbsent(mandantEO, k -> new HashSet<>());

				if (!salesAreasSet.add(salesAreaEO)) {
					throw new BCxInvalidDataException("The user has already assigned the sales area [" + salesAreaEO.getSalesAreaName()
							+ "] for the mandant [" + mandantEO.getMandant() + "]!");
				}
			}
		}

		/* Checking of existing user sales areas */
		Collection<BCcUserSalesAreaEO> userSalesAreaCollection = aUserEO.getUserSalesAreaCollection();
		if (!userSalesAreaCollection.isEmpty()) {

			/* Remove unused sales areas for the user */
			List<BCcUserSalesAreaEO> userSalesAreaList = new ArrayList<>(userSalesAreaCollection);
			for (BCcUserSalesAreaEO userSalesAreaEO : userSalesAreaList) {

				BCcMandantEO mandantEO = userSalesAreaEO.getMandant();
				BCcSalesAreaEO salesAreaEO = userSalesAreaEO.getSalesArea();
				BCnSalesAreaResponsibilityType salesAreaResponsibilityType = userSalesAreaEO.getResponsibilityType();
				BCnSalesAreaResponsibilityType userResponsibilityType = BCnSalesAreaResponsibilityType.forUserRole(userRoleMap.get(mandantEO.getMandant()));

				Set<BCcSalesAreaEO> salesAreasSet = areasForMandants.get(mandantEO);
				if (!BCsObjectUtils.objectsEqual(userResponsibilityType, salesAreaResponsibilityType)) {
					systemDAO.deleteUserSalesArea(userSalesAreaEO);
				}
				// Remove the entry from the set only if the types are not equal (so the userSalesArea
				// gets inserted later on)
				else if (salesAreasSet == null || !salesAreasSet.remove(salesAreaEO)) {
					systemDAO.deleteUserSalesArea(userSalesAreaEO);
				}
			}
		}

		systemDAO.flush();

		for (Entry<BCcMandantEO, Set<BCcSalesAreaEO>> entry : areasForMandants.entrySet()) {

			BCcMandantEO mandantEO = entry.getKey();
			Set<BCcSalesAreaEO> salesAreasSet = entry.getValue();
			BCnUserRole userRole = userRoleMap.remove(mandantEO.getMandant());

			for (BCcSalesAreaEO salesAreaEO : salesAreasSet) {

				/* Sales area validation */
				validateSaleArea(aUserEO, userRole, salesAreaEO);

				BCcUserSalesAreaEO newSalesAreaEO = new BCcUserSalesAreaEO();
				newSalesAreaEO.setUser(aUserEO);
				newSalesAreaEO.setSalesArea(salesAreaEO);
				newSalesAreaEO.setMandant(mandantEO);
				newSalesAreaEO.setResponsibilityType(BCnSalesAreaResponsibilityType.forUserRole(userRole));

				systemDAO.insertUserSalesArea(newSalesAreaEO);
			}
		}

		boolean isActive = aUserEO.isActive();

		/* Check for KAM user role without sales area */
		for (Entry<BCnMandant, BCnUserRole> entry : userRoleMap.entrySet()) {
			BCnUserRole userRole = entry.getValue();
			if (BCnUserRole.KEY_ACCOUNT_MANAGER.equals(userRole) && isActive) {
				String localizedUserRole = BCsLocalizator.getText(userRole.getLocalizationKey());
				String localizedMessage = BCsLocalizator.getText(BCrgPSAFSBundle.ADMIN_FACADE_ADMINUSERWITHOUTSALESAREA, localizedUserRole);
				throw new BCxLocalizableException(localizedMessage, null);
			}
		}
	}

	/**
	 * Validation user role for user and mandant
	 *
	 * @param aUserEO User
	 * @param aMandant Mandant
	 * @param aUserRole User role
	 */
	private void validateUserRole(BCcUserEO aUserEO, BCnMandant aMandant, BCnUserRole aUserRole) {
		List<BCnUserRole> availableUserRoleList = resolveUserRolesForUser(aMandant, aUserEO.getUserId());
		if (!availableUserRoleList.contains(aUserRole)) {
			throw new BCxInvalidDataException("The user can not have assigned this user role : " + aUserRole + " for this mandant : " + aMandant
					+ " !");
		}
	}

	/**
	 * Validates the sales area
	 *
	 * @param aUserEO the user
	 * @param aUserRole the user role
	 * @param aSalesAreaEO the tested sales area
	 */
	private void validateSaleArea(BCcUserEO aUserEO, BCnUserRole aUserRole, BCcSalesAreaEO aSalesAreaEO) {

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
		BCcMandantEO mandantEO = aSalesAreaEO.getMandant();
		BCnSalesAreaResponsibilityType salesAreaResponsibilityType = BCnSalesAreaResponsibilityType.forUserRole(aUserRole);

		if (salesAreaResponsibilityType == null) {
			throw new BCxInvalidDataException("The user is not allowed to be responsible for any sale area!");
		}

		if (aSalesAreaEO.isKamSalesArea() != BCnSalesAreaResponsibilityType.KEY_ACCOUNT_MANAGER.equals(salesAreaResponsibilityType)) {
			throw new BCxInvalidDataException("The user is not allowed to be responsible for the sales area [" + aSalesAreaEO.getSalesAreaName()
					+ "]!");
		}

		/* Test whether the sales area is still free for assignment */
		BCcUserEO existingUserEO = systemDAO.findResponsibleUserForSalesArea(
				mandantEO.getMandantId(),
				aSalesAreaEO.getSalesAreaId(),
				salesAreaResponsibilityType);

		if (existingUserEO != null) {
			if (BCsObjectUtils.objectsEqual(aUserEO, existingUserEO)) {
				throw new BCxInvalidDataException("The user has already assigned this sales area " + aSalesAreaEO.getSalesAreaName() + "!");
			}
			else {
				throw new BCxInvalidDataException("The sales area " + aSalesAreaEO.getSalesAreaName() + " is already assigned!");
			}
		}
	}

	/**
	 * Create map for user roles for mandant
	 *
	 * @param aUserEO user
	 * @return Map Mandant -> User role
	 */
	private Map<BCnMandant, BCnUserRole> resolveUserRoleForMandant(BCcUserEO aUserEO) {
		/* Creation of the user role map for the validation */
		Collection<BCcUserRoleEO> userRoleCollection = aUserEO.getUserRoleCollection();
		Map<BCnMandant, BCnUserRole> userRoleMap = new HashMap<>(userRoleCollection.size());
		for (BCcUserRoleEO userRoleEO : userRoleCollection) {
			BCnMandant mandant = userRoleEO.getMandant().getMandant();
			BCcUserRoleDefinitionEO userRoleDefinitionEO = userRoleEO.getUserRoleDefinition();
			userRoleMap.put(mandant, userRoleDefinitionEO.getUserRole());
		}

		return userRoleMap;
	}

	private interface BCiAdminUserRoleResolver {
		Boolean resolveUserRole(BCnUserRole aUserRole);
	}

}
