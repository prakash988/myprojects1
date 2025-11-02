package com.bcpraha.prj.psafs.bl.facade.admin;

import java.util.List;
import java.util.stream.Collectors;

import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.bcpraha.common.common.BCcgdKeyValueOTO;
import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.spring.common.async.BCiCommonAsyncProcessTaskExecutor;
import com.bcpraha.common.spring.security.access.Authorize;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.BCxInvalidDataException;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalAuthorizationGroupType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnFinancialApprovalEmailNotificationGridViewType;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.to.admin.finance.notification.BCiFinancialApprovalEmailNotificationItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.admin.finance.notification.BCigdFinancialApprovalEmailNotificationItemOTO;
import com.bcpraha.prj.psafs.bl.common.util.BCiSimpleExportDataCommand;
import com.bcpraha.prj.psafs.bl.core.admin.BCiAdminSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.common.BCiGeneralMarketMandantSecurityCondition;
import com.bcpraha.prj.psafs.bl.core.metadata.BCcgdActionSecurityMetadata;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.facade.admin.finance.BCcFinancialApprovalEmailNotificationTOHelper;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonFacade;
import com.bcpraha.prj.psafs.bl.facade.common.EntityLock;
import com.bcpraha.prj.psafs.bl.facade.system.BCiSystemTOResolver;
import com.bcpraha.prj.psafs.bl.facade.to.admin.finance.notification.BCcgdFinancialApprovalEmailNotificationBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.finance.notification.BCcgdFinancialApprovalEmailNotificationDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.finance.notification.BCiChangedFinancialApprovalEmailNotificationITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.finance.notification.BCiFinancialApprovalEmailNotificationBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.finance.notification.BCiFinancialApprovalEmailNotificationDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.finance.notification.BCiFinancialApprovalEmailNotificationITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.finance.notification.BCiNewFinancialApprovalEmailNotificationITO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCcgdMandantKeyValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiMandantKeyValueOTO;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoConsts;
import com.bcpraha.prj.psafs.dal.dao.finance.BCiFinanceDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalAuthorizationGroupEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalCarSegmentEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalCustomerCategoryEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalEmailNotificationEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;

/**
 * <p>
 * Title: {@link BCcFinancialApprovalEmailNotificationFacade}
 * </p>
 * <p>
 * Description: Financial Approval Email Notification Facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 10.08.2022 14:20
 */
@Service
public class BCcFinancialApprovalEmailNotificationFacade extends BCcCommonFacade implements BCiFinancialApprovalEmailNotificationFacade {

	private static final String FINANCIAL_APPROVAL_EMAIL_NOTIFICATION_ID_PARAM_NAME = "aFinancialApprovalEmailNotificationId";

	@Autowired
	private BCiAdminSecurityResolver adminSecurityResolver;

	@Autowired
	private BCiSystemTOResolver systemTOResolver;

	@Autowired
	private BCcFinancialApprovalEmailNotificationTOHelper financialApprovalEmailNotificationTOHelper;

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.VIEW_FINANCIAL_APPROVAL_EMAIL_NOTIFICATION_LIST)
	public BCiFinancialApprovalEmailNotificationBrowseViewOTO getFinancialApprovalEmailNotificationBrowseView(BCiDataFilterITO<?> aDataFilter) {
		BCiSessionUser sessionUser = getSessionUser();

		BCiFinanceDAO financeDAO = getDaoManager().getFinanceDAO();

		/* HPTASK simon.kohout 12.08.2022 9:54 we will need security conditions for market/mandant */
		BCiGeneralMarketMandantSecurityCondition financialApprovalEmailNotificationSecurityCondition =
				adminSecurityResolver.resolveFinancialApprovalEmailNotificationSecurityCondition(sessionUser, false);

		List<BCiFinancialApprovalEmailNotificationItemOTO> financialApprovalEmailNotificationItemList = financeDAO.getFinancialApprovalEmailNotificationItemList(
				financialApprovalEmailNotificationSecurityCondition.getMarketMandantCondition(), aDataFilter);
		financialApprovalEmailNotificationItemList.forEach(this::convertFinancialApprovalEmailNotificationItem);

		Long financialApprovalEmailNotificationItemCount = financeDAO.getFinancialApprovalEmailNotificationItemCount(
				financialApprovalEmailNotificationSecurityCondition.getMarketMandantCondition(), aDataFilter);

		BCnPermissionLevel financialApprovalEmailNotificationCreationPermissionLevel = adminSecurityResolver.resolveFinancialApprovalEmailNotificationCreationPermissionLevel(
				sessionUser);
		BCnPermissionLevel financialApprovalEmailNotificationListExportPermissionLevel = adminSecurityResolver.resolveFinancialApprovalEmailNotificationListExportPermissionLevel(
				sessionUser);

		BCiFinancialApprovalEmailNotificationBrowseViewOTO financialApprovalEmailNotificationBrowseViewOTO = financialApprovalEmailNotificationTOHelper.fillFinancialApprovalEmailNotificationBrowseViewOTO(
				new BCcgdFinancialApprovalEmailNotificationBrowseViewOTO(),
				financialApprovalEmailNotificationItemList,
				financialApprovalEmailNotificationItemCount,
				financialApprovalEmailNotificationCreationPermissionLevel,
				financialApprovalEmailNotificationListExportPermissionLevel);

		return financialApprovalEmailNotificationBrowseViewOTO;
	}

	private BCiFinancialApprovalEmailNotificationItemOTO convertFinancialApprovalEmailNotificationItem(
			BCiFinancialApprovalEmailNotificationItemOTO aFinancialApprovalEmailNotificationItemOTO) {

		BCigdFinancialApprovalEmailNotificationItemOTO itemOTO = (BCigdFinancialApprovalEmailNotificationItemOTO) aFinancialApprovalEmailNotificationItemOTO;
		itemOTO.setMarketName(convertValue(itemOTO.getMarketName()));
		itemOTO.setMandantName(convertMandantValue(itemOTO.getMandantName()));
		itemOTO.setCustomerCategoryName(convertValue(itemOTO.getCustomerCategoryName()));
		itemOTO.setCarSegmentName(convertValue(itemOTO.getCarSegmentName()));

		return aFinancialApprovalEmailNotificationItemOTO;
	}

	private String convertMandantValue(String aValue) {

		BCnMandant mandant = BCnMandant.findItem(aValue);
		if (mandant != null) {
			return BCsLocalizator.getText(mandant.getLocalizationKey());
		}

		return convertValue(aValue);
	}

	private String convertValue(String aValue) {
		if (BCsCommonDaoConsts.ALL_ITEM_VALUE.equals(aValue)) {
			return BCsLocalizator.getText(BCrgPSAFSBundle.COMMON_ITEM_ALL);
		}

		return aValue;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.VIEW_FINANCIAL_APPROVAL_EMAIL_NOTIFICATION_LIST)
	public BCiGridConfigurationOTO modifyFinancialApprovalEmailNotificationGridConfiguration(
			BCnFinancialApprovalEmailNotificationGridViewType aViewType,
			BCiGridConfigurationOTO aGridConfiguration) {

		return aGridConfiguration;
	}

	@Override
	@Transactional(propagation = Propagation.SUPPORTS)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.EXPORT_FINANCIAL_APPROVAL_EMAIL_NOTIFICATION_LIST)
	public String getFinancialApprovalEmailNotificationBrowseExportAsyncProcess(BCiExportDataFilterITO<?> aFilter) {
		String pId = getTransactionalAsyncProcessExecutor().createAsyncProcessTask(
				(BCiCommonAsyncProcessTaskExecutor.BCiAsyncProcessTaskExecutorCommand<BCcDataId>) aProcessTask -> createFinancialApprovalEmailNotificationBrowseExport(
						aFilter,
						aProcessTask));
		return pId;
	}

	private BCcDataId createFinancialApprovalEmailNotificationBrowseExport(
			BCiExportDataFilterITO<?> aFilter,
			BCcProcessTask<BCcDataId> aProcessTask) {
		BCiSessionUser sessionUser = getSessionUser();
		BCiFinanceDAO financeDAO = getDaoManager().getFinanceDAO();

		BCiGeneralMarketMandantSecurityCondition financialApprovalEmailNotificationSecurityCondition = adminSecurityResolver.resolveFinancialApprovalEmailNotificationSecurityCondition(
				sessionUser,
				false);

		BCcDataId exportDocId = getDataExportExecutor().exportData(
				aFilter,
				aProcessTask,
				(BCiSimpleExportDataCommand) (dataFilter -> {
					List<BCiFinancialApprovalEmailNotificationItemOTO> financialApprovalEmailNotificationItemList = financeDAO.getFinancialApprovalEmailNotificationItemList(
							financialApprovalEmailNotificationSecurityCondition.getMarketMandantCondition(), dataFilter);
					financialApprovalEmailNotificationItemList.forEach(this::convertFinancialApprovalEmailNotificationItem);

					return financialApprovalEmailNotificationItemList;
				}));

		return exportDocId;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.VIEW_FINANCIAL_APPROVAL_EMAIL_NOTIFICATION, paramName = FINANCIAL_APPROVAL_EMAIL_NOTIFICATION_ID_PARAM_NAME)
	public BCiFinancialApprovalEmailNotificationDetailOTO getFinancialApprovalEmailNotificationDetail(BCcDataId aFinancialApprovalEmailNotificationId) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();
		BCiFinanceDAO financeDAO = daoManager.getFinanceDAO();

		BCcFinancialApprovalEmailNotificationEO financialApprovalEmailNotificationEO = financeDAO.getFinancialApprovalEmailNotification(
				aFinancialApprovalEmailNotificationId,
				LockMode.NONE);

		BCnPermissionLevel financialApprovalEmailNotificationModificationPermissionLevel = adminSecurityResolver.resolveFinancialApprovalEmailNotificationModificationPermissionLevel(
				sessionUser,
				aFinancialApprovalEmailNotificationId);
		BCnPermissionLevel financialApprovalEmailNotificationDeletionPermissionLevel = adminSecurityResolver.resolveFinancialApprovalEmailNotificationDeletionPermissionLevel(
				sessionUser,
				aFinancialApprovalEmailNotificationId);

		BCiFinancialApprovalEmailNotificationDetailOTO financialApprovalEmailNotificationDetailOTO = financialApprovalEmailNotificationTOHelper.fillFinancialApprovalEmailNotificationDetailOTO(
				new BCcgdFinancialApprovalEmailNotificationDetailOTO(),
				financialApprovalEmailNotificationEO,
				financialApprovalEmailNotificationModificationPermissionLevel,
				financialApprovalEmailNotificationDeletionPermissionLevel);
		return financialApprovalEmailNotificationDetailOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.CREATE_FINANCIAL_APPROVAL_EMAIL_NOTIFICATION)
	public BCiFinancialApprovalEmailNotificationDetailOTO getFinancialApprovalEmailNotificationDetailForNew() {

		BCnPermissionLevel financialApprovalEmailNotificationModificationPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel financialApprovalEmailNotificationDeletionPermissionLevel = BCnPermissionLevel.HIDDEN;

		BCiFinancialApprovalEmailNotificationDetailOTO financialApprovalEmailNotificationDetailOTO = financialApprovalEmailNotificationTOHelper.fillFinancialApprovalEmailNotificationDetailOTOForNew(
				new BCcgdFinancialApprovalEmailNotificationDetailOTO(),
				financialApprovalEmailNotificationModificationPermissionLevel,
				financialApprovalEmailNotificationDeletionPermissionLevel);
		return financialApprovalEmailNotificationDetailOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.CREATE_FINANCIAL_APPROVAL_EMAIL_NOTIFICATION)
	public BCcDataId createFinancialApprovalEmailNotification(BCiNewFinancialApprovalEmailNotificationITO aNewFinancialApprovalEmailNotificationITO) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiFinanceDAO financeDAO = getDaoManager().getFinanceDAO();

		BCcFinancialApprovalEmailNotificationEO newFinancialApprovalEmailNotificationEO = new BCcFinancialApprovalEmailNotificationEO();
		updateFinancialApprovalEmailNotificationData(
				sessionUser,
				newFinancialApprovalEmailNotificationEO,
				aNewFinancialApprovalEmailNotificationITO);

		newFinancialApprovalEmailNotificationEO = financeDAO.insertFinancialApprovalEmailNotification(newFinancialApprovalEmailNotificationEO);

		return newFinancialApprovalEmailNotificationEO.getFinancialApprovalEmailNotificationId();
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.MODIFY_FINANCIAL_APPROVAL_EMAIL_NOTIFICATION, paramName = "aChangedFinancialApprovalEmailNotificationITO.financialApprovalEmailNotificationId")
	@EntityLock(entityClass = BCcFinancialApprovalEmailNotificationEO.class, idParamName = "aChangedFinancialApprovalEmailNotificationITO.financialApprovalEmailNotificationId")
	public void modifyFinancialApprovalEmailNotification(BCiChangedFinancialApprovalEmailNotificationITO aChangedFinancialApprovalEmailNotificationITO) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiFinanceDAO financeDAO = getDaoManager().getFinanceDAO();

		BCcFinancialApprovalEmailNotificationEO financialApprovalEmailNotificationEO = financeDAO.getFinancialApprovalEmailNotification(
				aChangedFinancialApprovalEmailNotificationITO.getFinancialApprovalEmailNotificationId(),
				LockMode.PESSIMISTIC_WRITE);

		financialApprovalEmailNotificationEO.setChangeTimestamp(aChangedFinancialApprovalEmailNotificationITO.getChangeTimestamp());
		updateFinancialApprovalEmailNotificationData(
				sessionUser,
				financialApprovalEmailNotificationEO,
				aChangedFinancialApprovalEmailNotificationITO);
	}

	private void updateFinancialApprovalEmailNotificationData(
			BCiSessionUser aSessionUser,
			BCcFinancialApprovalEmailNotificationEO aFinancialApprovalEmailNotificationEO,
			BCiFinancialApprovalEmailNotificationITO aFinancialApprovalEmailNotificationITO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiFinanceDAO financeDAO = daoManager.getFinanceDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcFinancialApprovalAuthorizationGroupEO financialApprovalAuthorizationGroupEO = financeDAO.getFinancialApprovalAuthorizationGroup(
				aFinancialApprovalEmailNotificationITO.getFinancialApprovalAuthorizationGroupId(), LockMode.NONE);

		BCcDataId marketId = aFinancialApprovalEmailNotificationITO.getMarketId();
		BCcMarketEO marketEO = marketId != null ? systemDAO.getMarket(marketId) : null;

		BCcDataId mandantId = aFinancialApprovalEmailNotificationITO.getMandantId();
		BCcMandantEO mandantEO = mandantId != null ? systemDAO.getMandant(mandantId) : null;

		/* HPTASK simon.kohout 12.08.2022 9:56 market/mandant validation - at least that the mandant exist in given market */
		/* HPTASK Hynek Noll 12.08.2022 15:09 Correct? */
		if (marketEO != null && mandantEO != null) {
			BCcMarketMandantEO marketMandantEO = systemDAO.findMarketMandant(marketId, mandantEO.getMandant());
			if (marketMandantEO == null) {
				throw new BCxInvalidDataException("The mandant doesn't exist for the given market!");
			}

			BCiGeneralMarketMandantSecurityCondition marketMandantSecurityCondition = adminSecurityResolver.resolveFinancialApprovalEmailNotificationSecurityCondition(
					aSessionUser,
					true);
			validateMarketMandant(marketMandantSecurityCondition.getMarketMandantCondition(), marketMandantEO);
		}
		if (!BCnFinancialApprovalAuthorizationGroupType.USER_ROLE_DEPENDENT_GROUP.equals(financialApprovalAuthorizationGroupEO.getAuthorizationGroupType())) {
			throw new IllegalArgumentException("Invalid authorization group type!");
		}

		BCcDataId financialApprovalCustomerCategoryId = aFinancialApprovalEmailNotificationITO.getFinancialApprovalCustomerCategoryId();
		BCcFinancialApprovalCustomerCategoryEO financialApprovalCustomerCategoryEO = financialApprovalCustomerCategoryId != null
				? financeDAO.getFinancialApprovalCustomerCategory(financialApprovalCustomerCategoryId, LockMode.NONE) : null;

		BCcDataId financialApprovalCarSegmentId = aFinancialApprovalEmailNotificationITO.getFinancialApprovalCarSegmentId();
		BCcFinancialApprovalCarSegmentEO financialApprovalCarSegmentEO = financialApprovalCarSegmentId != null
				? financeDAO.getFinancialApprovalCarSegment(financialApprovalCarSegmentId, LockMode.NONE) : null;

		aFinancialApprovalEmailNotificationEO.setFinancialApprovalAuthorizationGroup(financialApprovalAuthorizationGroupEO);
		aFinancialApprovalEmailNotificationEO.setMarket(marketEO);
		aFinancialApprovalEmailNotificationEO.setMandant(mandantEO);
		aFinancialApprovalEmailNotificationEO.setFinancialApprovalCustomerCategory(financialApprovalCustomerCategoryEO);
		aFinancialApprovalEmailNotificationEO.setFinancialApprovalCarSegment(financialApprovalCarSegmentEO);
		aFinancialApprovalEmailNotificationEO.setBuyback(aFinancialApprovalEmailNotificationITO.getBuyback().getIsBuyback());
		aFinancialApprovalEmailNotificationEO.setF2m(aFinancialApprovalEmailNotificationITO.getF2m().getIsF2m());
		aFinancialApprovalEmailNotificationEO.setConfidential(aFinancialApprovalEmailNotificationITO.getConfidential().getIsConfidential());
		aFinancialApprovalEmailNotificationEO.setEmail(aFinancialApprovalEmailNotificationITO.getEmail());
		aFinancialApprovalEmailNotificationEO.setComment(aFinancialApprovalEmailNotificationITO.getComment());
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.DELETE_FINANCIAL_APPROVAL_EMAIL_NOTIFICATION, paramName = FINANCIAL_APPROVAL_EMAIL_NOTIFICATION_ID_PARAM_NAME)
	@EntityLock(entityClass = BCcFinancialApprovalEmailNotificationEO.class, idParamName = FINANCIAL_APPROVAL_EMAIL_NOTIFICATION_ID_PARAM_NAME)
	public void deleteFinancialApprovalEmailNotification(BCcDataId aFinancialApprovalEmailNotificationId, Long aChangeTimestamp) {
		BCiFinanceDAO financeDAO = getDaoManager().getFinanceDAO();

		BCcFinancialApprovalEmailNotificationEO financialApprovalEmailNotificationEO = financeDAO.getFinancialApprovalEmailNotification(
				aFinancialApprovalEmailNotificationId,
				LockMode.PESSIMISTIC_WRITE);
		financeDAO.deleteFinancialApprovalEmailNotification(financialApprovalEmailNotificationEO);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<BCcDataId, String>> getAvailableMarketList() {

		BCiGeneralMarketMandantSecurityCondition marketMandantSecurityCondition = adminSecurityResolver.resolveFinancialApprovalEmailNotificationSecurityCondition(
				getSessionUser(),
				true);

		List<BCiKeyValueOTO<BCcDataId, String>> marketList = systemTOResolver.getAvailableMarketKeyValueList(
				marketMandantSecurityCondition.getMarketMandantCondition(),
				true);

		marketList.add(0, financialApprovalEmailNotificationTOHelper.createAllItemKeyValueOTO());

		return marketList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiMandantKeyValueOTO> getAvailableMandantList(BCcDataId aMarketId) {

		BCiGeneralMarketMandantSecurityCondition financialApprovalEmailNotificationSecurityCondition = adminSecurityResolver.resolveFinancialApprovalEmailNotificationSecurityCondition(
				getSessionUser(),
				true);

		List<BCiMandantKeyValueOTO> mandantList = systemTOResolver.getAvailableMandantKeyValueList(
				financialApprovalEmailNotificationSecurityCondition.getMarketMandantCondition(),
				aMarketId);

		mandantList.add(0, financialApprovalEmailNotificationTOHelper.fillNullableMandantKeyValueOTO(new BCcgdMandantKeyValueOTO()));

		return mandantList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<BCcDataId, String>> getAvailableFinancialApprovalAuthorizationGroupList() {

		BCiFinanceDAO financeDAO = getDaoManager().getFinanceDAO();

		List<BCcFinancialApprovalAuthorizationGroupEO> financialApprovalAuthorizationGroupList = financeDAO.getFinancialApprovalAuthorizationGroupList(
				null,
				null,
				BCnFinancialApprovalAuthorizationGroupType.USER_ROLE_DEPENDENT_GROUP,
				null,
				null,
				null,
				null);

		List<BCiKeyValueOTO<BCcDataId, String>> keyValueList = financialApprovalAuthorizationGroupList.stream()
				.map(e -> financialApprovalEmailNotificationTOHelper.fillKeyValueOTO(
						new BCcgdKeyValueOTO<>(),
						e.getFinancialApprovalAuthorizationGroupId(),
						e.getAuthorizationGroupName()))
				.collect(Collectors.toList());

		return keyValueList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<BCcDataId, String>> getAvailableFinancialApprovalCustomerCategoryList() {

		BCiFinanceDAO financeDAO = getDaoManager().getFinanceDAO();
		List<BCcFinancialApprovalCustomerCategoryEO> financialApprovalCustomerCategoryList = financeDAO.getFinancialApprovalCustomerCategoryList(
				null,
				null);

		List<BCiKeyValueOTO<BCcDataId, String>> keyValueList = financialApprovalCustomerCategoryList.stream()
				.map(financialApprovalCustomerCategoryEO -> financialApprovalEmailNotificationTOHelper.fillKeyValueOTO(
						new BCcgdKeyValueOTO<>(),
						financialApprovalCustomerCategoryEO.getFinancialApprovalCustomerCategoryId(),
						financialApprovalCustomerCategoryEO.getCustomerCategoryName()))
				.collect(Collectors.toList());

		keyValueList.add(0, financialApprovalEmailNotificationTOHelper.createAllItemKeyValueOTO());

		return keyValueList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<BCcDataId, String>> getAvailableFinancialApprovalCarSegmentList() {

		BCiFinanceDAO financeDAO = getDaoManager().getFinanceDAO();
		List<BCcFinancialApprovalCarSegmentEO> financialApprovalCarSegmentList = financeDAO.getFinancialApprovalCarSegmentList(
				null,
				null);

		List<BCiKeyValueOTO<BCcDataId, String>> keyValueList = financialApprovalCarSegmentList.stream()
				.map(e -> financialApprovalEmailNotificationTOHelper.fillKeyValueOTO(
						new BCcgdKeyValueOTO<>(),
						e.getFinancialApprovalCarSegmentId(),
						e.getCarSegmentName()))
				.collect(Collectors.toList());

		keyValueList.add(0, financialApprovalEmailNotificationTOHelper.createAllItemKeyValueOTO());

		return keyValueList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<String, String>> getAvailableFilterMarketNameList() {

		BCiGeneralMarketMandantSecurityCondition marketMandantSecurityCondition = adminSecurityResolver.resolveFinancialApprovalEmailNotificationSecurityCondition(
				getSessionUser(),
				false);

		List<BCiKeyValueOTO<String, String>> availableMarketNameList = systemTOResolver.getAvailableMarketNameList(
				marketMandantSecurityCondition.getMarketMandantCondition(),
				true);

		availableMarketNameList.add(0, createAllItemKeyValueOTO());

		return availableMarketNameList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<String, String>> getAvailableFilterMandantList() {

		BCiSessionUser sessionUser = getSessionUser();
		BCiGeneralMarketMandantSecurityCondition marketMandantSecurityCondition = adminSecurityResolver.resolveFinancialApprovalEmailNotificationSecurityCondition(
				sessionUser,
				false);
		List<BCnMandant> availableMandantList = systemTOResolver.getAvailableMandantList(
				marketMandantSecurityCondition.getMarketMandantCondition(),
				null);

		List<BCiKeyValueOTO<String, String>> keyValueList = availableMandantList.stream()
				.map(e -> financialApprovalEmailNotificationTOHelper.fillKeyValueOTO(
						new BCcgdKeyValueOTO<>(),
						e.getItemCode(),
						BCsLocalizator.getText(e.getLocalizationKey())))
				.collect(Collectors.toList());

		keyValueList.add(0, createAllItemKeyValueOTO());

		return keyValueList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<String, String>> getAvailableFilterFinancialApprovalAuthorizationGroupList() {

		BCiFinanceDAO financeDAO = getDaoManager().getFinanceDAO();

		List<BCcFinancialApprovalAuthorizationGroupEO> financialApprovalAuthorizationGroupList = financeDAO.getFinancialApprovalAuthorizationGroupList(
				null,
				null,
				BCnFinancialApprovalAuthorizationGroupType.USER_ROLE_DEPENDENT_GROUP,
				null,
				null,
				null,
				null);

		List<BCiKeyValueOTO<String, String>> keyValueList = financialApprovalAuthorizationGroupList.stream()
				.map(e -> financialApprovalEmailNotificationTOHelper.fillKeyValueOTO(
						new BCcgdKeyValueOTO<>(),
						e.getAuthorizationGroupName(),
						e.getAuthorizationGroupName()))
				.collect(Collectors.toList());

		return keyValueList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<String, String>> getAvailableFilterFinancialApprovalCustomerCategoryNameList() {

		BCiFinanceDAO financeDAO = getDaoManager().getFinanceDAO();
		List<BCcFinancialApprovalCustomerCategoryEO> financialApprovalCustomerCategoryList = financeDAO.getFinancialApprovalCustomerCategoryList(
				null,
				null);

		List<BCiKeyValueOTO<String, String>> keyValueList = financialApprovalCustomerCategoryList.stream()
				.map(e -> financialApprovalEmailNotificationTOHelper.fillKeyValueOTO(
						new BCcgdKeyValueOTO<>(),
						e.getCustomerCategoryName(),
						e.getCustomerCategoryName()))
				.collect(Collectors.toList());

		keyValueList.add(0, createAllItemKeyValueOTO());

		return keyValueList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<String, String>> getAvailableFilterFinancialApprovalCarSegmentList() {

		BCiFinanceDAO financeDAO = getDaoManager().getFinanceDAO();
		List<BCcFinancialApprovalCarSegmentEO> financialApprovalCarSegmentList = financeDAO.getFinancialApprovalCarSegmentList(
				null,
				null);

		List<BCiKeyValueOTO<String, String>> keyValueList = financialApprovalCarSegmentList.stream()
				.map(e -> financialApprovalEmailNotificationTOHelper.fillKeyValueOTO(
						new BCcgdKeyValueOTO<>(),
						e.getCarSegmentName(),
						e.getCarSegmentName()))
				.collect(Collectors.toList());

		keyValueList.add(0, createAllItemKeyValueOTO());

		return keyValueList;
	}

	private BCiKeyValueOTO<String, String> createAllItemKeyValueOTO() {
		return financialApprovalEmailNotificationTOHelper.createAllItemKeyValueOTO(BCsCommonDaoConsts.ALL_ITEM_VALUE);
	}

}
