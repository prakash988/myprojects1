package com.bcpraha.prj.psafs.bl.facade.finance;

import static com.bcpraha.common.util.common.BCsExceptionFactory.localizableException;

import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.apache.commons.lang3.tuple.Pair;
import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bcpraha.common.common.BCcgdKeyValueOTO;
import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.enums.BCnMessageType;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.spring.common.async.BCiCommonAsyncProcessTaskExecutor;
import com.bcpraha.common.spring.security.access.Authorize;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.common.util.filter.BCcFilterBinaryCondition;
import com.bcpraha.common.util.filter.BCcFilterLogicalNode;
import com.bcpraha.common.util.filter.BCnComparisonOperator;
import com.bcpraha.common.util.filter.BCsFilterUtils;
import com.bcpraha.prj.psafs.bl.common.context.BCsLocaleContextHolder;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalAuthorizationGroupType;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalAuthorizationLevel;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalAuthorizationType;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalTypeState;
import com.bcpraha.prj.psafs.bl.common.grid.BCnFinancialApprovalTypeAuthorizationGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnFinancialApprovalTypeAuthorizationUserGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnFinancialApprovalTypeGridViewType;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;
import com.bcpraha.prj.psafs.bl.common.system.BCiMarketMandantCondition;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.common.to.finance.approval.type.BCiFinancialApprovalTypeAuthorizationUserItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.finance.approval.type.BCiFinancialApprovalTypeItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.finance.approval.type.authorization.BCiFinancialApprovalTypeAuthorizationFlatItemOTO;
import com.bcpraha.prj.psafs.bl.common.util.BCiSimpleExportDataCommand;
import com.bcpraha.prj.psafs.bl.core.common.BCiGeneralMarketMandantSecurityCondition;
import com.bcpraha.prj.psafs.bl.core.finance.BCiFinanceSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.finance.BCiFinancialApprovalCoreService;
import com.bcpraha.prj.psafs.bl.core.metadata.BCcgdActionSecurityMetadata;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.core.system.BCnTransactionContext;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonFacade;
import com.bcpraha.prj.psafs.bl.facade.common.BCcDataModificationContext;
import com.bcpraha.prj.psafs.bl.facade.common.BCsFacadeValidationUtils;
import com.bcpraha.prj.psafs.bl.facade.common.EntityLock;
import com.bcpraha.prj.psafs.bl.facade.finance.approval.type.BCcFinancialApprovalTypeTOHelper;
import com.bcpraha.prj.psafs.bl.facade.system.BCiSystemTOResolver;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCcgdStartTransactionResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiStartTransactionResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.common.metadata.BCcgFacadeTOMetadata;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.type.BCcgdFinancialApprovalTypeAuthorizationBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.type.BCcgdFinancialApprovalTypeAuthorizationDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.type.BCcgdFinancialApprovalTypeAuthorizationItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.type.BCcgdFinancialApprovalTypeAuthorizationModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.type.BCcgdFinancialApprovalTypeAuthorizationUserBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.type.BCcgdFinancialApprovalTypeBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.type.BCcgdFinancialApprovalTypeDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.type.BCiChangedFinancialApprovalTypeAuthorizationITO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.type.BCiChangedFinancialApprovalTypeITO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.type.BCiFinancialApprovalTypeAuthorizationBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.type.BCiFinancialApprovalTypeAuthorizationDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.type.BCiFinancialApprovalTypeAuthorizationITO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.type.BCiFinancialApprovalTypeAuthorizationItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.type.BCiFinancialApprovalTypeAuthorizationModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.type.BCiFinancialApprovalTypeAuthorizationRestrictionItemITO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.type.BCiFinancialApprovalTypeAuthorizationUserBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.type.BCiFinancialApprovalTypeBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.type.BCiFinancialApprovalTypeDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.type.BCiFinancialApprovalTypeITO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.type.BCiNewFinancialApprovalTypeAuthorizationITO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.type.BCiNewFinancialApprovalTypeITO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.type.BCigdFinancialApprovalTypeAuthorizationDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.type.BCigdFinancialApprovalTypeAuthorizationModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.type.BCnFinancialApprovalTypeAuthorizationMarketRestrictionType;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiMandantKeyValueOTO;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoUtils;
import com.bcpraha.prj.psafs.dal.dao.finance.BCiFinanceDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalAuthorizationGroupEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalCustomerCategoryEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalTypeAuthorizationEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalTypeAuthorizationMarketRestrictionEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalTypeAuthorizationRestrictionEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalTypeAuthorizationTransactionEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalTypeCustomerCategoryEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalTypeEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalTypeVersionEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcTransactionEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcFinancialApprovalTypeFacade}
 * </p>
 * <p>
 * Description: Financial Approval Type Facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 24.04.2022 10:00
 */
@Service
public class BCcFinancialApprovalTypeFacade extends BCcCommonFacade implements BCiFinancialApprovalTypeFacade {

	private static final String FINANCIAL_APPROVAL_TYPE_ID_PARAM_NAME = "aFinancialApprovalTypeId";
	private static final String FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_ID_PARAM_NAME = "aFinancialApprovalTypeAuthorizationId";

	@Autowired
	private BCcFinancialApprovalTypeTOHelper financialApprovalTypeTOHelper;

	@Autowired
	private BCiFinanceSecurityResolver financeSecurityResolver;

	@Autowired
	private BCiFinancialApprovalCoreService financialApprovalCoreService;

	@Autowired
	private BCiSystemTOResolver systemTOResolver;

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.FINANCE_SECURITY_ACTION.VIEW_FINANCIAL_APPROVAL_TYPE_LIST)
	public BCiFinancialApprovalTypeBrowseViewOTO getFinancialApprovalTypeBrowseView(BCiDataFilterITO<?> aDataFilter) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiFinanceDAO financeDAO = getDaoManager().getFinanceDAO();

		BCiGeneralMarketMandantSecurityCondition financialApprovalTypeSecurityCondition = financeSecurityResolver.resolveFinancialApprovalTypeSecurityCondition(
				sessionUser,
				false);

		List<BCiFinancialApprovalTypeItemOTO> financialApprovalTypeItemList = financeDAO.getFinancialApprovalTypeItemList(
				financialApprovalTypeSecurityCondition.getMarketMandantCondition(),
				aDataFilter);
		Long financialApprovalTypeItemCount = financeDAO.getFinancialApprovalTypeItemCount(
				financialApprovalTypeSecurityCondition.getMarketMandantCondition(),
				aDataFilter);

		BCnPermissionLevel financialApprovalTypeListExportPermissionLevel = financeSecurityResolver.resolveFinancialApprovalTypeListExportPermissionLevel(
				sessionUser);
		BCnPermissionLevel financialApprovalInternationalTypeCreationPermissionLevel = financeSecurityResolver.resolveFinancialApprovalInternationalTypeCreationPermissionLevel(
				sessionUser);

		BCiFinancialApprovalTypeBrowseViewOTO financialApprovalTypeBrowseViewOTO = financialApprovalTypeTOHelper.fillFinancialApprovalTypeBrowseViewOTO(
				new BCcgdFinancialApprovalTypeBrowseViewOTO(),
				financialApprovalTypeItemList,
				financialApprovalTypeItemCount,
				financialApprovalInternationalTypeCreationPermissionLevel,
				financialApprovalTypeListExportPermissionLevel);

		return financialApprovalTypeBrowseViewOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.FINANCE_SECURITY_ACTION.VIEW_FINANCIAL_APPROVAL_TYPE_LIST)
	public BCiGridConfigurationOTO modifyFinancialApprovalTypeGridConfiguration(
			BCnFinancialApprovalTypeGridViewType aViewType,
			BCiGridConfigurationOTO aGridConfiguration) {

		BCcFilterLogicalNode logicalNode = (BCcFilterLogicalNode) aGridConfiguration.getSimpleCriteria();
		BCcFilterBinaryCondition<BCnFinancialApprovalTypeState> activityCondition = BCsFilterUtils.createCondition(
				BCcgTOMetadata.FINANCE_APPROVAL_TYPE_FINANCIAL_APPROVAL_TYPE_ITEM_OTO.FINANCIAL_APPROVAL_TYPE_STATE,
				BCnComparisonOperator.EQUALS,
				BCnFinancialApprovalTypeState.ACTIVE);
		logicalNode.getChildList().add(activityCondition);

		return aGridConfiguration;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.FINANCE_SECURITY_ACTION.EXPORT_FINANCIAL_APPROVAL_TYPE_LIST)
	public String getFinancialApprovalTypeBrowseExportAsyncProcess(BCiExportDataFilterITO<?> aFilter) {
		String pId = getTransactionalAsyncProcessExecutor().<BCcDataId>createAsyncProcessTask(aProcessTask -> createFinanceApprovalTypeBrowseExport(
				aFilter,
				aProcessTask));
		return pId;
	}

	/**
	 * @param aFilter data filter
	 * @param aProcessTask process task writable object of asynchronous process
	 * @return identifier of stored export document
	 */
	private BCcDataId createFinanceApprovalTypeBrowseExport(
			BCiExportDataFilterITO<?> aFilter,
			BCcProcessTask<BCcDataId> aProcessTask) {
		BCiSessionUser sessionUser = getSessionUser();
		BCiFinanceDAO financeDAO = getDaoManager().getFinanceDAO();

		BCiGeneralMarketMandantSecurityCondition financialApprovalTypeSecurityCondition = financeSecurityResolver.resolveFinancialApprovalTypeSecurityCondition(
				sessionUser,
				false);

		BCcDataId exportDocId = getDataExportExecutor().exportData(
				aFilter,
				aProcessTask,
				(BCiSimpleExportDataCommand) (dataFilter -> financeDAO.getFinancialApprovalTypeItemList(
						financialApprovalTypeSecurityCondition.getMarketMandantCondition(),
						dataFilter)));

		return exportDocId;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.FINANCE_SECURITY_ACTION.VIEW_FINANCIAL_APPROVAL_TYPE, paramName = FINANCIAL_APPROVAL_TYPE_ID_PARAM_NAME)
	public BCiFinancialApprovalTypeDetailOTO getFinancialApprovalTypeDetail(BCcDataId aFinancialApprovalTypeId) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiFinanceDAO financeDAO = daoManager.getFinanceDAO();

		BCcFinancialApprovalTypeEO financialApprovalTypeEO = financeDAO.getFinancialApprovalType(aFinancialApprovalTypeId, LockMode.NONE);

		BCnPermissionLevel marketFieldPermissionLevel = financeSecurityResolver.resolveFinancialApprovalTypeMarketFieldPermissionLevel(
				sessionUser,
				aFinancialApprovalTypeId);
		BCnPermissionLevel mandantFieldPermissionLevel = financeSecurityResolver.resolveFinancialApprovalTypeMandantFieldPermissionLevel(
				sessionUser,
				aFinancialApprovalTypeId);
		BCnPermissionLevel financialApprovalTypeNameFieldPermissionLevel = financeSecurityResolver.resolveFinancialApprovalTypeNameFieldPermissionLevel(
				sessionUser,
				aFinancialApprovalTypeId);
		BCnPermissionLevel financialApprovalTypeCarUtilizationFieldPermissionLevel = financeSecurityResolver.resolveFinancialApprovalTypeCarUtilizationFieldPermissionLevel(
				sessionUser,
				aFinancialApprovalTypeId);
		BCnPermissionLevel financialApprovalTypeCustomerCategoryFieldPermissionLevel = financeSecurityResolver.resolveFinancialApprovalTypeCustomerCategoryFieldPermissionLevel(
				sessionUser,
				aFinancialApprovalTypeId);

		BCnPermissionLevel viewFinancialApprovalTypeNationalAuthorizationListPermissionLevel = financeSecurityResolver.resolveFinancialApprovalTypeAuthorizationListViewingPermissionLevel(
				sessionUser,
				aFinancialApprovalTypeId,
				BCnFinancialApprovalAuthorizationLevel.NATIONAL);
		BCnPermissionLevel viewFinancialApprovalTypeInternationalAuthorizationListPermissionLevel = financeSecurityResolver.resolveFinancialApprovalTypeAuthorizationListViewingPermissionLevel(
				sessionUser,
				aFinancialApprovalTypeId,
				BCnFinancialApprovalAuthorizationLevel.INTERNATIONAL);

		BCnPermissionLevel financialApprovalNationalTypeCreationPermissionLevel = financeSecurityResolver.resolveFinancialApprovalNationalTypeCreationPermissionLevel(
				sessionUser,
				aFinancialApprovalTypeId);
		BCnPermissionLevel financialApprovalTypeModificationPermissionLevel = financeSecurityResolver.resolveFinancialApprovalTypeModificationPermissionLevel(
				sessionUser,
				aFinancialApprovalTypeId);
		BCnPermissionLevel financialApprovalTypeDeletionPermissionLevel = financeSecurityResolver.resolveFinancialApprovalTypeDeletionPermissionLevel(
				sessionUser,
				aFinancialApprovalTypeId);

		BCiFinancialApprovalTypeDetailOTO financialApprovalTypeDetailOTO = financialApprovalTypeTOHelper.fillFinancialApprovalTypeDetailOTO(
				new BCcgdFinancialApprovalTypeDetailOTO(),
				financialApprovalTypeEO,
				marketFieldPermissionLevel,
				mandantFieldPermissionLevel,
				financialApprovalTypeNameFieldPermissionLevel,
				financialApprovalTypeCarUtilizationFieldPermissionLevel,
				financialApprovalTypeCustomerCategoryFieldPermissionLevel,
				viewFinancialApprovalTypeNationalAuthorizationListPermissionLevel,
				viewFinancialApprovalTypeInternationalAuthorizationListPermissionLevel,
				financialApprovalNationalTypeCreationPermissionLevel,
				financialApprovalTypeModificationPermissionLevel,
				financialApprovalTypeDeletionPermissionLevel);

		return financialApprovalTypeDetailOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public BCiFinancialApprovalTypeDetailOTO getFinancialApprovalTypeDetailForNew(BCcDataId aSourceFinancialApprovalTypeId) {

		BCiSessionUser sessionUser = getSessionUser();

		validateFinancialApprovalTypeCreationAccess(sessionUser, aSourceFinancialApprovalTypeId);

		BCiDaoManager daoManager = getDaoManager();
		BCiFinanceDAO financeDAO = daoManager.getFinanceDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCnPermissionLevel marketFieldPermissionLevel = financeSecurityResolver.resolveFinancialApprovalTypeMarketFieldPermissionLevel(
				sessionUser,
				null);
		BCnPermissionLevel mandantFieldPermissionLevel = financeSecurityResolver.resolveFinancialApprovalTypeMandantFieldPermissionLevel(
				sessionUser,
				null);
		BCnPermissionLevel financialApprovalTypeNameFieldPermissionLevel = financeSecurityResolver.resolveFinancialApprovalTypeNameFieldPermissionLevel(
				sessionUser,
				null);
		BCnPermissionLevel financialApprovalTypeCarUtilizationFieldPermissionLevel = financeSecurityResolver.resolveFinancialApprovalTypeCarUtilizationFieldPermissionLevel(
				sessionUser,
				null);
		BCnPermissionLevel financialApprovalTypeCustomerCategoryFieldPermissionLevel = financeSecurityResolver.resolveFinancialApprovalTypeCustomerCategoryFieldPermissionLevel(
				sessionUser,
				null);
		BCnPermissionLevel viewFinancialApprovalTypeNationalAuthorizationListPermissionLevel = financeSecurityResolver.resolveFinancialApprovalTypeAuthorizationListViewingPermissionLevel(
				sessionUser,
				null,
				BCnFinancialApprovalAuthorizationLevel.NATIONAL);
		BCnPermissionLevel viewFinancialApprovalTypeInternationalAuthorizationListPermissionLevel = financeSecurityResolver.resolveFinancialApprovalTypeAuthorizationListViewingPermissionLevel(
				sessionUser,
				null,
				BCnFinancialApprovalAuthorizationLevel.INTERNATIONAL);
		BCnPermissionLevel financialApprovalNationalTypeCreationPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel financialApprovalTypeModificationPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel financialApprovalTypeDeletionPermissionLevel = BCnPermissionLevel.HIDDEN;

		BCcMarketEO marketEO = systemDAO.getMarket(sessionUser.getCurrentMarketId());
		BCcTransactionEO transactionEO = createTransaction(sessionUser, null);
		BCcFinancialApprovalTypeEO financialApprovalTypeEO = null;
		if (aSourceFinancialApprovalTypeId != null) {
			financialApprovalTypeEO = financeDAO.getFinancialApprovalType(
					aSourceFinancialApprovalTypeId,
					LockMode.NONE);

			financialApprovalCoreService.initializeFinancialApprovalTypeTransaction(
					sessionUser.getCurrentMarketId(),
					null,
					financialApprovalTypeEO.getFinancialApprovalTypeId(),
					transactionEO.getTransactionId());
		}

		String financialApprovalTypeDefaultName = financialApprovalCoreService.resolveFinancialApprovalTypeDefaultName(
				marketEO.getMarketId(),
				financialApprovalTypeEO != null ? financialApprovalTypeEO.getFinancialApprovalTypeId() : null);

		BCiFinancialApprovalTypeDetailOTO financialApprovalTypeDetailOTO = financialApprovalTypeTOHelper.fillFinancialApprovalTypeDetailOTOForNew(
				new BCcgdFinancialApprovalTypeDetailOTO(),
				financialApprovalTypeEO,
				marketEO,
				transactionEO,
				financialApprovalTypeDefaultName,
				marketFieldPermissionLevel,
				mandantFieldPermissionLevel,
				financialApprovalTypeNameFieldPermissionLevel,
				financialApprovalTypeCarUtilizationFieldPermissionLevel,
				financialApprovalTypeCustomerCategoryFieldPermissionLevel,
				viewFinancialApprovalTypeNationalAuthorizationListPermissionLevel,
				viewFinancialApprovalTypeInternationalAuthorizationListPermissionLevel,
				financialApprovalNationalTypeCreationPermissionLevel,
				financialApprovalTypeModificationPermissionLevel,
				financialApprovalTypeDeletionPermissionLevel);

		return financialApprovalTypeDetailOTO;
	}

	private void validateFinancialApprovalTypeCreationAccess(
			BCiSessionUser aSessionUser,
			BCcDataId aSourceFinancialApprovalTypeId) {

		BCnPermissionLevel financialApprovalCreationPermission;
		if (aSessionUser.isCurrentMarketInternational()) {
			if (aSourceFinancialApprovalTypeId != null) {
				throw new IllegalStateException("Source financial approval id must be null!");
			}
			financialApprovalCreationPermission = financeSecurityResolver.resolveFinancialApprovalInternationalTypeCreationPermissionLevel(
					aSessionUser);
		}
		else {
			if (aSourceFinancialApprovalTypeId == null) {
				throw new IllegalStateException("Source financial approval id can not be null!");
			}

			financialApprovalCreationPermission = financeSecurityResolver.resolveFinancialApprovalNationalTypeCreationPermissionLevel(
					aSessionUser,
					aSourceFinancialApprovalTypeId);
		}

		if (!BCnPermissionLevel.ENABLED.equals(financialApprovalCreationPermission)) {
			throw new AccessDeniedException("User can not create financial approval type!");
		}

	}

	private void fillFinancialApprovalTypeAuthorizationTransaction(
			BCcFinancialApprovalTypeAuthorizationTransactionEO aFinancialApprovalTypeAuthorizationTransactionEO,
			BCcFinancialApprovalAuthorizationGroupEO aFinancialApprovalAuthorizationGroupEO,
			Integer aRanking,
			BCnFinancialApprovalAuthorizationLevel aAuthorizationLevel,
			BCnFinancialApprovalAuthorizationType aAuthorizationType,
			Boolean aIsBuyback,
			Boolean aIsF2m,
			Boolean aIsMandatory,
			Integer aSortOrder,
			boolean aIsDeleted) {

		if (!aIsDeleted) {
			BCcFinancialApprovalTypeAuthorizationEO financialApprovalTypeAuthorizationEO = aFinancialApprovalTypeAuthorizationTransactionEO.getFinancialApprovalTypeAuthorization();
			BCcDataId financialApprovalTypeAuthorizationId;
			boolean isMandatory;
			if (financialApprovalTypeAuthorizationEO != null) {
				financialApprovalTypeAuthorizationId = financialApprovalTypeAuthorizationEO.getFinancialApprovalTypeAuthorizationId();
				isMandatory = financialApprovalTypeAuthorizationEO.isMandatory();
			}
			else {
				financialApprovalTypeAuthorizationId = null;
				isMandatory = false;
			}

			validateValue(
					aIsMandatory,
					isMandatory,
					!BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_ENTITY.IS_MANDATORY_NULLABLE,
					() -> financeSecurityResolver.resolveFinancialApprovalTypeAuthorizationMandatoryFieldPermissionLevel(
							getSessionUser(),
							financialApprovalTypeAuthorizationId),
					BCcgFacadeTOMetadata.FINANCE_APPROVAL_TYPE_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_ITEM_OTO.IS_MANDATORY);
		}

		aFinancialApprovalTypeAuthorizationTransactionEO.setFinancialApprovalAuthorizationGroup(aFinancialApprovalAuthorizationGroupEO);
		aFinancialApprovalTypeAuthorizationTransactionEO.setRanking(aRanking);
		aFinancialApprovalTypeAuthorizationTransactionEO.setAuthorizationLevel(aAuthorizationLevel);
		aFinancialApprovalTypeAuthorizationTransactionEO.setAuthorizationType(aAuthorizationType);
		aFinancialApprovalTypeAuthorizationTransactionEO.setBuyback(aIsBuyback);
		aFinancialApprovalTypeAuthorizationTransactionEO.setF2m(aIsF2m);
		aFinancialApprovalTypeAuthorizationTransactionEO.setMandatory(aIsMandatory);
		aFinancialApprovalTypeAuthorizationTransactionEO.setSortOrder(aSortOrder);
		aFinancialApprovalTypeAuthorizationTransactionEO.setDeleted(aIsDeleted);

	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public BCcDataId createFinancialApprovalType(BCiNewFinancialApprovalTypeITO aNewFinancialApprovalTypeITO) {

		BCiSessionUser sessionUser = getSessionUser();
		validateFinancialApprovalTypeCreationAccess(sessionUser, aNewFinancialApprovalTypeITO.getSourceFinancialApprovalTypeId());

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiFinanceDAO financeDAO = daoManager.getFinanceDAO();

		BCcTransactionEO transactionEO = systemDAO.getTransaction(aNewFinancialApprovalTypeITO.getTransactionId(), LockMode.PESSIMISTIC_WRITE);
		validateTransaction(sessionUser, transactionEO, BCnTransactionContext.FINANCIAL_APPROVAL_TYPE, null, null);

		BCiGeneralMarketMandantSecurityCondition financialApprovalTypeSecurityCondition = financeSecurityResolver.resolveFinancialApprovalTypeSecurityCondition(
				sessionUser,
				true);

		BCcMarketMandantEO marketMandantEO = systemDAO.getMarketMandant(
				sessionUser.getCurrentMarketId(),
				aNewFinancialApprovalTypeITO.getMandantId());
		validateMarketMandant(financialApprovalTypeSecurityCondition.getMarketMandantCondition(), marketMandantEO);

		BCcDataModificationContext modificationContext = createModificationContext(sessionUser);

		BCcFinancialApprovalTypeEO financialApprovalTypeEO;
		if (aNewFinancialApprovalTypeITO.getSourceFinancialApprovalTypeId() != null) {
			BCcFinancialApprovalTypeEO sourceFinancialApprovalTypeEO = financeDAO.getFinancialApprovalType(
					aNewFinancialApprovalTypeITO.getSourceFinancialApprovalTypeId(),
					LockMode.PESSIMISTIC_WRITE);
			if (!BCsObjectUtils.objectsEqual(sourceFinancialApprovalTypeEO.getMandantId(), aNewFinancialApprovalTypeITO.getMandantId())) {
				throw new IllegalArgumentException("Mandant can not be modified!");
			}

			BCcDataId financialApprovalTypeId = financialApprovalCoreService.createNationalFinancialApprovalType(
					modificationContext,
					sessionUser.getCurrentMarketId(),
					aNewFinancialApprovalTypeITO.getSourceFinancialApprovalTypeId());
			financialApprovalTypeEO = financeDAO.getFinancialApprovalType(financialApprovalTypeId, LockMode.NONE);
		}
		else {
			String financialApprovalTypeCode = getBusinessCodeGeneratorProvider().generateFinancialApprovalTypeCode(
					marketMandantEO.getMarketMandantId(),
					BCsDateTimeUtils.createYearOfDate(BCsDateTimeUtils.createCurrentDate(),
							BCsLocaleContextHolder.getTimeZone(), BCsLocaleContextHolder.getLocale()));

			financialApprovalTypeEO = new BCcFinancialApprovalTypeEO();
			financialApprovalTypeEO.setMarketMandant(marketMandantEO);
			financialApprovalTypeEO.setFinancialApprovalTypeCode(financialApprovalTypeCode);
		}

		updateFinancialApprovalTypeData(sessionUser, modificationContext, financialApprovalTypeEO, aNewFinancialApprovalTypeITO);

		BCcFinancialApprovalTypeVersionEO financialApprovalTypeVersionEO;
		if (financialApprovalTypeEO.getCurrentFinancialApprovalTypeVersion() == null) {
			financialApprovalTypeVersionEO = new BCcFinancialApprovalTypeVersionEO();
			financialApprovalTypeVersionEO.setFinancialApprovalType(financialApprovalTypeEO);
			financialApprovalTypeVersionEO.setFinancialApprovalTypeState(BCnFinancialApprovalTypeState.ACTIVE);
			financialApprovalTypeVersionEO.setCreatedBy(modificationContext.getModificationUser());
			financialApprovalTypeVersionEO.setCreatedAt(modificationContext.getModificationDate());
			financialApprovalTypeVersionEO.setChangedBy(modificationContext.getModificationUser());
			financialApprovalTypeVersionEO.setChangedAt(modificationContext.getModificationDate());

			financeDAO.insertFinancialApprovalTypeVersion(financialApprovalTypeVersionEO);
		}
		else {
			financialApprovalTypeVersionEO = financialApprovalTypeEO.getCurrentFinancialApprovalTypeVersion();
		}

		updateFinancialApprovalTypeVersionData(
				sessionUser,
				modificationContext,
				null,
				financialApprovalTypeVersionEO,
				transactionEO,
				aNewFinancialApprovalTypeITO,
				true);
		systemDAO.deleteTransaction(transactionEO);

		validateFinancialApprovalTypeName(financialApprovalTypeEO);
		financialApprovalCoreService.validateFinancialApprovalType(financialApprovalTypeEO.getFinancialApprovalTypeId());

		return financialApprovalTypeEO.getFinancialApprovalTypeId();
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.FINANCE_SECURITY_ACTION.MODIFY_FINANCIAL_APPROVAL_TYPE, paramName = "aChangedFinancialApprovalTypeITO.financialApprovalTypeId")
	@EntityLock(entityClass = BCcFinancialApprovalTypeEO.class, idParamName = "aChangedFinancialApprovalTypeITO.financialApprovalTypeId")
	public void modifyFinancialApprovalType(BCiChangedFinancialApprovalTypeITO aChangedFinancialApprovalTypeITO) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();

		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiFinanceDAO financeDAO = daoManager.getFinanceDAO();

		BCcTransactionEO transactionEO = systemDAO.getTransaction(
				aChangedFinancialApprovalTypeITO.getTransactionId(),
				LockMode.PESSIMISTIC_WRITE);
		validateTransaction(
				sessionUser,
				transactionEO,
				BCnTransactionContext.FINANCIAL_APPROVAL_TYPE,
				null,
				aChangedFinancialApprovalTypeITO.getFinancialApprovalTypeId());

		BCcFinancialApprovalTypeEO financialApprovalTypeEO = financeDAO.getFinancialApprovalType(
				aChangedFinancialApprovalTypeITO.getFinancialApprovalTypeId(),
				LockMode.PESSIMISTIC_WRITE);
		financialApprovalTypeEO.setChangeTimestamp(aChangedFinancialApprovalTypeITO.getChangeTimestamp());

		BCcDataModificationContext modificationContext = createModificationContext(sessionUser);
		boolean baseDataChanged = updateFinancialApprovalTypeData(
				sessionUser,
				modificationContext,
				financialApprovalTypeEO,
				aChangedFinancialApprovalTypeITO);

		BCcFinancialApprovalTypeVersionEO currentFinancialApprovalTypeVersionEO = financialApprovalTypeEO.getCurrentFinancialApprovalTypeVersion();
		BCcDataId financialApprovalTypeVersionId = financialApprovalCoreService.resolveModifiableFinancialApprovalTypeVersion(
				modificationContext,
				financialApprovalTypeEO.getFinancialApprovalTypeId());

		BCcFinancialApprovalTypeVersionEO financialApprovalTypeVersionEO = financeDAO.getFinancialApprovalTypeVersion(
				financialApprovalTypeVersionId,
				LockMode.NONE);

		Pair<Boolean, Boolean> changedData = updateFinancialApprovalTypeVersionData(
				sessionUser,
				modificationContext,
				currentFinancialApprovalTypeVersionEO,
				financialApprovalTypeVersionEO,
				transactionEO,
				aChangedFinancialApprovalTypeITO,
				baseDataChanged);

		if (changedData.getLeft()) {
			financialApprovalTypeEO.setForceDirty(true);
		}
		if (baseDataChanged || changedData.getLeft()) {
			financialApprovalCoreService.markFinancialApprovalTypeAsObsolete(financialApprovalTypeEO.getFinancialApprovalTypeId());
		}

		validateFinancialApprovalTypeName(financialApprovalTypeEO);
		financialApprovalCoreService.validateFinancialApprovalType(financialApprovalTypeEO.getFinancialApprovalTypeId());

		systemDAO.deleteTransaction(transactionEO);
	}

	private boolean updateFinancialApprovalTypeData(
			BCiSessionUser aSessionUser,
			BCcDataModificationContext aModificationContext,
			BCcFinancialApprovalTypeEO aFinancialApprovalTypeEO,
			BCiFinancialApprovalTypeITO aFinancialApprovalTypeITO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiFinanceDAO financeDAO = daoManager.getFinanceDAO();

		boolean changed = validateAndUpdateValue(
				aFinancialApprovalTypeITO.getFinancialApprovalTypeName(),
				aFinancialApprovalTypeEO.getFinancialApprovalTypeName(),
				!BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_ENTITY.FINANCIAL_APPROVAL_TYPE_NAME_NULLABLE,
				() -> financeSecurityResolver.resolveFinancialApprovalTypeNameFieldPermissionLevel(
						aSessionUser,
						aFinancialApprovalTypeEO.getFinancialApprovalTypeId()),
				BCcgFacadeTOMetadata.FINANCE_APPROVAL_TYPE_FINANCIAL_APPROVAL_TYPE_DETAIL_OTO.FINANCIAL_APPROVAL_TYPE_NAME,
				aFinancialApprovalTypeEO::setFinancialApprovalTypeName,
				false);
		changed = validateAndUpdateValue(
				aFinancialApprovalTypeITO.getCarUtilizationType(),
				aFinancialApprovalTypeEO.getCarUtilizationType(),
				!BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_ENTITY.CAR_UTILIZATION_TYPE_NULLABLE,
				() -> financeSecurityResolver.resolveFinancialApprovalTypeCarUtilizationFieldPermissionLevel(
						aSessionUser,
						aFinancialApprovalTypeEO.getFinancialApprovalTypeId()),
				BCcgFacadeTOMetadata.FINANCE_APPROVAL_TYPE_FINANCIAL_APPROVAL_TYPE_DETAIL_OTO.CAR_UTILIZATION_TYPE,
				aFinancialApprovalTypeEO::setCarUtilizationType,
				changed);

		BCnPermissionLevel financialApprovalTypeCustomerCategoryFieldPermissionLevel = financeSecurityResolver.resolveFinancialApprovalTypeCustomerCategoryFieldPermissionLevel(
				aSessionUser,
				aFinancialApprovalTypeEO.getFinancialApprovalTypeId());
		boolean financialApprovalTypeCustomerCategoryModificationEnabled = BCnPermissionLevel.ENABLED.equals(
				financialApprovalTypeCustomerCategoryFieldPermissionLevel);

		if (aFinancialApprovalTypeEO.getFinancialApprovalTypeId() == null) {
			aFinancialApprovalTypeEO.setCreatedBy(aModificationContext.getModificationUser());
			aFinancialApprovalTypeEO.setCreatedAt(aModificationContext.getModificationDate());

			aFinancialApprovalTypeEO.setChangedBy(aModificationContext.getModificationUser());
			aFinancialApprovalTypeEO.setChangedAt(aModificationContext.getModificationDate());

			financeDAO.insertFinancialApprovalType(aFinancialApprovalTypeEO);
		}

		Map<BCcDataId, BCcFinancialApprovalTypeCustomerCategoryEO> financialApprovalTypeCustomerCategoryMap = aFinancialApprovalTypeEO.getFinancialApprovalTypeCustomerCategoryCollection().stream().collect(
				Collectors.toMap(e -> e.getFinancialApprovalCustomerCategory().getFinancialApprovalCustomerCategoryId(), e -> e));
		for (BCcDataId financialApprovalCustomerCategoryId : aFinancialApprovalTypeITO.getFinancialApprovalCustomerCategoryIdList()) {
			BCcFinancialApprovalTypeCustomerCategoryEO financialApprovalTypeCustomerCategoryEO = financialApprovalTypeCustomerCategoryMap.remove(
					financialApprovalCustomerCategoryId);

			if (financialApprovalTypeCustomerCategoryEO == null) {
				if (!financialApprovalTypeCustomerCategoryModificationEnabled) {
					throw new IllegalArgumentException("Customer categories can not be modified!");
				}
				changed = true;

				BCcFinancialApprovalCustomerCategoryEO financialApprovalCustomerCategoryEO = financeDAO.getFinancialApprovalCustomerCategory(
						financialApprovalCustomerCategoryId,
						LockMode.NONE);

				financialApprovalTypeCustomerCategoryEO = new BCcFinancialApprovalTypeCustomerCategoryEO();
				financialApprovalTypeCustomerCategoryEO.setFinancialApprovalType(aFinancialApprovalTypeEO);
				financialApprovalTypeCustomerCategoryEO.setFinancialApprovalCustomerCategory(financialApprovalCustomerCategoryEO);

				financeDAO.insertFinancialApprovalTypeCustomerCategory(financialApprovalTypeCustomerCategoryEO);
			}
		}

		if (!financialApprovalTypeCustomerCategoryMap.isEmpty()) {
			changed = true;
			if (!financialApprovalTypeCustomerCategoryModificationEnabled) {
				throw new IllegalArgumentException("Customer categories can not be modified!");
			}
		}
		financialApprovalTypeCustomerCategoryMap.values().forEach(financeDAO::deleteFinancialApprovalTypeCustomerCategory);

		if (aFinancialApprovalTypeEO.getFinancialApprovalTypeCustomerCategoryCollection().isEmpty()) {
			throw new IllegalArgumentException("At least one customer category must be defined!");
		}

		if (changed) {
			aFinancialApprovalTypeEO.setChangedBy(aModificationContext.getModificationUser());
			aFinancialApprovalTypeEO.setChangedAt(aModificationContext.getModificationDate());
		}

		return changed;
	}

	private void validateFinancialApprovalTypeName(BCcFinancialApprovalTypeEO aFinancialApprovalTypeEO) {
		BCiFinanceDAO financeDAO = getDaoManager().getFinanceDAO();

		if (aFinancialApprovalTypeEO.getMarket().isInternationalMarket()
				&& aFinancialApprovalTypeEO.getCurrentFinancialApprovalTypeVersion() != null
				&& BCnFinancialApprovalTypeState.ACTIVE.equals(aFinancialApprovalTypeEO.getCurrentFinancialApprovalTypeVersion().getFinancialApprovalTypeState())) {

			BCsFacadeValidationUtils.validateDuplicity(
					aFinancialApprovalTypeEO,
					aFinancialApprovalTypeEO.getFinancialApprovalTypeName(),
					(aValue) -> financeDAO.getFinancialApprovalTypeList(
							aFinancialApprovalTypeEO.getMarketId(),
							null,
							null,
							null,
							aValue,
							BCnFinancialApprovalTypeState.ACTIVE),
					BCrgPSAFSBundle.FINANCEAPROVALTYPE_FACADE_DUPLICATEFINANCIALAPPROVALTYPENAME,
					BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_ENTITY.FINANCIAL_APPROVAL_TYPE_NAME_FIELD_NAME);
		}
	}

	private Pair<Boolean, Boolean> updateFinancialApprovalTypeVersionData(
			BCiSessionUser aSessionUser,
			BCcDataModificationContext aModificationContext,
			BCcFinancialApprovalTypeVersionEO aOriginalFinancialApprovalTypeVersionEO,
			BCcFinancialApprovalTypeVersionEO aFinancialApprovalTypeVersionEO,
			BCcTransactionEO aTransactionEO,
			BCiFinancialApprovalTypeITO aFinancialApprovalTypeITO,
			boolean aIsBaseDataChanged) {

		BCiFinanceDAO financeDAO = getDaoManager().getFinanceDAO();

		Map<BCcFinancialApprovalAuthorizationGroupEO, BCcFinancialApprovalTypeAuthorizationEO> authorizationMap = aFinancialApprovalTypeVersionEO.getFinancialApprovalTypeAuthorizationCollection().stream()
				.collect(Collectors.toMap(BCcFinancialApprovalTypeAuthorizationEO::getFinancialApprovalAuthorizationGroup, e -> e));
		int sortOrder = BCsCommonDaoUtils.resolveMaxSortOrder(aFinancialApprovalTypeVersionEO.getFinancialApprovalTypeAuthorizationCollection());

		List<BCcFinancialApprovalTypeAuthorizationTransactionEO> authorizationTransactionList = financeDAO.getFinancialApprovalTypeAuthorizationTransactionList(
				aTransactionEO.getTransactionId());

		boolean authorizationsChanged = false;
		boolean sortingNeeded = false;
		boolean mandatoryAuthorizationChanged = false;

		for (BCcFinancialApprovalTypeAuthorizationTransactionEO authorizationTransactionEO : authorizationTransactionList) {
			if (authorizationTransactionEO.isDeleted()) {
				BCcFinancialApprovalTypeAuthorizationEO financialApprovalTypeAuthorizationEO = authorizationTransactionEO.getFinancialApprovalTypeAuthorization();
				if (financialApprovalTypeAuthorizationEO != null) {
					BCcFinancialApprovalTypeAuthorizationEO authorizationEO = authorizationMap.remove(financialApprovalTypeAuthorizationEO.getFinancialApprovalAuthorizationGroup());
					if (authorizationEO != null) {
						sortingNeeded = true;
						authorizationsChanged = true;
						mandatoryAuthorizationChanged = mandatoryAuthorizationChanged || authorizationEO.isMandatory();

						financeDAO.deleteFinancialApprovalTypeAuthorization(authorizationEO);
					}
				}
			}
		}
		financeDAO.flush();

		for (BCcFinancialApprovalTypeAuthorizationTransactionEO authorizationTransactionEO : authorizationTransactionList) {
			boolean changed = false;
			if (authorizationTransactionEO.isDeleted()) {
				continue;
			}
			BCcFinancialApprovalTypeAuthorizationEO authorizationEO = authorizationMap.remove(authorizationTransactionEO.getFinancialApprovalAuthorizationGroup());
			if (authorizationEO == null) {
				changed = true;
				sortingNeeded = true;

				authorizationEO = new BCcFinancialApprovalTypeAuthorizationEO();
				authorizationEO.setFinancialApprovalTypeVersion(aFinancialApprovalTypeVersionEO);
				authorizationEO.setFinancialApprovalAuthorizationGroup(authorizationTransactionEO.getFinancialApprovalAuthorizationGroup());
				authorizationEO.setSortOrder(++sortOrder);
			}

			boolean isMandatory = authorizationTransactionEO.getMandatory() || authorizationEO.isMandatory();

			changed = updateValue(
					authorizationTransactionEO.getRanking(),
					authorizationEO.getRanking(),
					authorizationEO::setRanking,
					changed);
			changed = updateValue(
					authorizationTransactionEO.getAuthorizationLevel(),
					authorizationEO.getAuthorizationLevel(),
					authorizationEO::setAuthorizationLevel,
					changed);
			changed = updateValue(
					authorizationTransactionEO.getAuthorizationType(),
					authorizationEO.getAuthorizationType(),
					authorizationEO::setAuthorizationType,
					changed);
			changed = updateValue(
					authorizationTransactionEO.getBuyback(),
					authorizationEO.isBuyback(),
					authorizationEO::setBuyback,
					changed);
			changed = updateValue(
					authorizationTransactionEO.getF2m(),
					authorizationEO.isF2m(),
					authorizationEO::setF2m,
					changed);
			changed = updateValue(
					authorizationTransactionEO.getMandatory(),
					authorizationEO.isMandatory(),
					authorizationEO::setMandatory,
					changed);

			if (authorizationEO.getFinancialApprovalTypeAuthorizationId() == null) {
				financeDAO.insertFinancialApprovalTypeAuthorization(authorizationEO);
			}

			/* Restrictions */

			Map<BCcMarketEO, BCcFinancialApprovalTypeAuthorizationRestrictionEO> authorizationRestrictionMap = authorizationEO.getFinancialApprovalTypeAuthorizationRestrictionCollection().stream()
					.collect(Collectors.toMap(BCcFinancialApprovalTypeAuthorizationRestrictionEO::getMarket, e -> e));
			for (BCcFinancialApprovalTypeAuthorizationRestrictionEO transactionalAuthorizationRestrictionEO : authorizationTransactionEO.getFinancialApprovalTypeAuthorizationRestrictionCollection()) {
				BCcFinancialApprovalTypeAuthorizationRestrictionEO authorizationRestrictionEO = authorizationRestrictionMap.remove(
						transactionalAuthorizationRestrictionEO.getMarket());

				if (authorizationRestrictionEO == null) {
					changed = true;

					authorizationRestrictionEO = new BCcFinancialApprovalTypeAuthorizationRestrictionEO();
					authorizationRestrictionEO.setMarket(transactionalAuthorizationRestrictionEO.getMarket());
					authorizationRestrictionEO.setFinancialApprovalTypeAuthorization(authorizationEO);
				}
				changed = updateValue(
						transactionalAuthorizationRestrictionEO.getVolumeThreshold(),
						authorizationRestrictionEO.getVolumeThreshold(),
						authorizationRestrictionEO::setVolumeThreshold,
						changed);
				changed = updateValue(
						transactionalAuthorizationRestrictionEO.getMarginThreshold(),
						authorizationRestrictionEO.getMarginThreshold(),
						authorizationRestrictionEO::setMarginThreshold,
						changed);

				if (authorizationRestrictionEO.getFinancialApprovalTypeAuthorizationRestrictionId() == null) {
					financeDAO.insertFinancialApprovalTypeAuthorizationRestriction(authorizationRestrictionEO);
				}
			}
			if (!authorizationRestrictionMap.isEmpty()) {
				changed = true;
			}
			authorizationRestrictionMap.values().forEach(financeDAO::deleteFinancialApprovalTypeAuthorizationRestriction);

			/* Market restrictions */
			Map<BCcMarketEO, BCcFinancialApprovalTypeAuthorizationMarketRestrictionEO> marketRestrictionMap = authorizationEO.getFinancialApprovalTypeAuthorizationMarketRestrictionCollection().stream()
					.collect(Collectors.toMap(BCcFinancialApprovalTypeAuthorizationMarketRestrictionEO::getMarket, e -> e));
			for (BCcFinancialApprovalTypeAuthorizationMarketRestrictionEO transactionalMarketRestrictionEO : authorizationTransactionEO.getFinancialApprovalTypeAuthorizationMarketRestrictionCollection()) {
				BCcFinancialApprovalTypeAuthorizationMarketRestrictionEO marketRestrictionEO = marketRestrictionMap.remove(
						transactionalMarketRestrictionEO.getMarket());

				if (marketRestrictionEO == null) {
					changed = true;

					marketRestrictionEO = new BCcFinancialApprovalTypeAuthorizationMarketRestrictionEO();
					marketRestrictionEO.setMarket(transactionalMarketRestrictionEO.getMarket());
					marketRestrictionEO.setFinancialApprovalTypeAuthorization(authorizationEO);
				}

				changed = updateValue(
						transactionalMarketRestrictionEO.isIncluded(),
						marketRestrictionEO.isIncluded(),
						marketRestrictionEO::setIncluded,
						changed);

				if (marketRestrictionEO.getFinancialApprovalTypeAuthorizationMarketRestrictionId() == null) {
					financeDAO.insertFinancialApprovalTypeAuthorizationMarketRestriction(marketRestrictionEO);
				}
			}
			if (!marketRestrictionMap.isEmpty()) {
				changed = true;
			}
			marketRestrictionMap.values().forEach(financeDAO::deleteFinancialApprovalTypeAuthorizationMarketRestriction);

			authorizationsChanged = authorizationsChanged || changed;
			if (isMandatory && changed) {
				mandatoryAuthorizationChanged = true;
			}
		}

		if (aFinancialApprovalTypeVersionEO.getFinancialApprovalTypeAuthorizationCollection().isEmpty()) {
			throw new IllegalArgumentException("At least one authorization must be defined!");
		}

		if (sortingNeeded) {
			financeDAO.flush();
			for (BCcFinancialApprovalTypeAuthorizationEO authorizationEO : aFinancialApprovalTypeVersionEO.getFinancialApprovalTypeAuthorizationCollection()) {
				authorizationEO.setSortOrder(++sortOrder);
			}
			financeDAO.flush();

			AtomicInteger counter = new AtomicInteger(0);
			AtomicInteger maxNationalRankingCounter = new AtomicInteger(-1);
			AtomicInteger minInternationalRankingCounter = new AtomicInteger(-1);
			aFinancialApprovalTypeVersionEO.getFinancialApprovalTypeAuthorizationCollection().stream().sorted(Comparator.comparing(
							BCcFinancialApprovalTypeAuthorizationEO::getRanking).thenComparing(e -> e.getFinancialApprovalAuthorizationGroup().getAuthorizationGroupName()))
					.forEach(e -> {
						e.setSortOrder(counter.incrementAndGet());

						if (BCnFinancialApprovalAuthorizationLevel.INTERNATIONAL.equals(e.getAuthorizationLevel())) {
							int minRanking = minInternationalRankingCounter.get();
							if (minRanking < 0 || minRanking > e.getRanking()) {
								minInternationalRankingCounter.set(e.getRanking());
							}
						}
						else {
							int maxRanking = maxNationalRankingCounter.get();
							if (maxRanking < 0 || maxRanking < e.getRanking()) {
								maxNationalRankingCounter.set(e.getRanking());
							}
						}
					});

			int maxNationalRanking = maxNationalRankingCounter.get();
			int minInternationalRanking = minInternationalRankingCounter.get();

			if (minInternationalRanking >= 0 && maxNationalRanking >= minInternationalRanking) {
				/* HPTASK simon.kohout 15.07.2022 15:39 temp message */
				throw localizableException(
						BCsLocalizator.getText(BCrgPSAFSBundle.FACADE_FINANCIALAPROVATYPE_RANKINGCONFLICT),
						null,
						BCnMessageType.WARNING);
			}
		}

		List<BCnFinancialApprovalTypeState> availableFinancialApprovalTypeStateList = resolveAvailableFinancialApprovalTypeStateList(
				aFinancialApprovalTypeVersionEO);
		if (!availableFinancialApprovalTypeStateList.contains(aFinancialApprovalTypeITO.getFinancialApprovalTypeState())) {
			throw new IllegalArgumentException("Invalid financial approval type!");
		}

		boolean stateChanged = updateValue(
				aFinancialApprovalTypeITO.getFinancialApprovalTypeState(),
				aFinancialApprovalTypeVersionEO.getFinancialApprovalTypeState(),
				aFinancialApprovalTypeVersionEO::setFinancialApprovalTypeState,
				false);
		if (stateChanged) {
			authorizationsChanged = true;
			mandatoryAuthorizationChanged = true;
		}

		if (authorizationsChanged) {
			aFinancialApprovalTypeVersionEO.setChangedAt(aModificationContext.getModificationDate());
			aFinancialApprovalTypeVersionEO.setChangedBy(aModificationContext.getModificationUser());
		}
		else {
			if (!aIsBaseDataChanged && aOriginalFinancialApprovalTypeVersionEO != null && !BCsObjectUtils.objectsEqual(
					aFinancialApprovalTypeVersionEO,
					aOriginalFinancialApprovalTypeVersionEO)) {
				financeDAO.deleteFinancialApprovalTypeVersion(aFinancialApprovalTypeVersionEO);
				return Pair.of(false, false);
			}
		}

		aFinancialApprovalTypeVersionEO.getFinancialApprovalType().setCurrentFinancialApprovalTypeVersion(aFinancialApprovalTypeVersionEO);

		return Pair.of(authorizationsChanged, mandatoryAuthorizationChanged);
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.FINANCE_SECURITY_ACTION.DELETE_FINANCIAL_APPROVAL_TYPE, paramName = "aFinancialApprovalTypeId")
	@EntityLock(entityClass = BCcFinancialApprovalTypeEO.class, idParamName = "aFinancialApprovalTypeId")
	public void deleteFinancialApprovalType(BCcDataId aFinancialApprovalTypeId, Long aChangeTimestamp) {

		BCiFinanceDAO financeDAO = getDaoManager().getFinanceDAO();
		BCcFinancialApprovalTypeEO financialApprovalTypeEO = financeDAO.getFinancialApprovalType(
				aFinancialApprovalTypeId,
				LockMode.PESSIMISTIC_WRITE);

		financialApprovalTypeEO.setChangeTimestamp(aChangeTimestamp);

		financeDAO.deleteFinancialApprovalType(financialApprovalTypeEO);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public BCiFinancialApprovalTypeAuthorizationBrowseViewOTO getFinancialApprovalTypeAuthorizationBrowseView(
			BCcDataId aFinancialApprovalTypeId,
			BCnFinancialApprovalAuthorizationLevel aAuthorizationLevel,
			BCcDataId aTransactionId,
			BCiDataFilterITO<?> aDataFilter) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiFinanceDAO financeDAO = getDaoManager().getFinanceDAO();

		checkFinancialApprovalTypeAuthorizationBrowseSecurityAccess(
				sessionUser,
				aFinancialApprovalTypeId,
				aAuthorizationLevel,
				financeSecurityResolver::resolveFinancialApprovalTypeAuthorizationListViewingPermissionLevel);

		List<BCiFinancialApprovalTypeAuthorizationFlatItemOTO> financialApprovalTypeAuthorizationIFlatItemList = financeDAO.getFinancialApprovalTypeAuthorizationItemList(
				aFinancialApprovalTypeId,
				aAuthorizationLevel,
				aTransactionId,
				aDataFilter);
		Long financialApprovalTypeAuthorizationItemCount = financeDAO.getFinancialApprovalTypeAuthorizationItemCount(
				aFinancialApprovalTypeId,
				aAuthorizationLevel,
				aTransactionId,
				aDataFilter);

		List<BCiFinancialApprovalTypeAuthorizationItemOTO> financialApprovalTypeAuthorizationItemList = financialApprovalTypeAuthorizationIFlatItemList.stream()
				.map(e -> convertFinancialApprovalTypeAuthorizationItem(sessionUser, aFinancialApprovalTypeId, e))
				.collect(Collectors.toList());

		BCnPermissionLevel financialApprovalTypeAuthorizationCreationPermissionLevel = financeSecurityResolver.resolveFinancialApprovalTypeAuthorizationCreationPermissionLevel(
				sessionUser,
				aFinancialApprovalTypeId,
				aAuthorizationLevel);
		BCnPermissionLevel financialApprovalTypeAuthorizationListExportPermissionLevel = financeSecurityResolver.resolveFinancialApprovalTypeAuthorizationListExportPermissionLevel(
				sessionUser,
				aFinancialApprovalTypeId,
				aAuthorizationLevel);

		BCiFinancialApprovalTypeAuthorizationBrowseViewOTO financialApprovalTypeAuthorizationBrowseViewOTO = financialApprovalTypeTOHelper.fillFinancialApprovalTypeAuthorizationBrowseViewOTO(
				new BCcgdFinancialApprovalTypeAuthorizationBrowseViewOTO(),
				financialApprovalTypeAuthorizationItemList,
				financialApprovalTypeAuthorizationItemCount,
				financialApprovalTypeAuthorizationCreationPermissionLevel,
				financialApprovalTypeAuthorizationListExportPermissionLevel);

		return financialApprovalTypeAuthorizationBrowseViewOTO;
	}

	private BCiFinancialApprovalTypeAuthorizationItemOTO convertFinancialApprovalTypeAuthorizationItem(
			BCiSessionUser aSessionUser,
			BCcDataId aFinancialApprovalTypeId,
			BCiFinancialApprovalTypeAuthorizationFlatItemOTO aFinancialApprovalTypeAuthorizationFlatItemOTO) {

		BCcDataId financialApprovalTypeAuthorizationId = financialApprovalCoreService.encodeFinancialApprovalTypeAuthorizationDataId(
				aFinancialApprovalTypeId,
				aFinancialApprovalTypeAuthorizationFlatItemOTO.getFinancialApprovalTypeAuthorizationId(),
				aFinancialApprovalTypeAuthorizationFlatItemOTO.getFinancialApprovalTypeAuthorizationTransactionId());

		BCnPermissionLevel financialApprovalTypeAuthorizationModificationPermissionLevel = financeSecurityResolver.resolveFinancialApprovalTypeAuthorizationModificationPermissionLevel(
				aSessionUser,
				financialApprovalTypeAuthorizationId);
		BCnPermissionLevel financialApprovalTypeAuthorizationDeletionPermissionLevel = financeSecurityResolver.resolveFinancialApprovalTypeAuthorizationDeletionPermissionLevel(
				aSessionUser,
				financialApprovalTypeAuthorizationId);
		/* HPTASK simon.kohout 22.12.2023 12:39  */
		BCnPermissionLevel financialApprovalTypeAuthorizationUserListViewingPermissionLevel = BCnPermissionLevel.ENABLED;

		BCiFinancialApprovalTypeAuthorizationItemOTO financialApprovalTypeAuthorizationItemOTO = financialApprovalTypeTOHelper.fillFinancialApprovalTypeAuthorizationItemOTO(
				new BCcgdFinancialApprovalTypeAuthorizationItemOTO(),
				aFinancialApprovalTypeAuthorizationFlatItemOTO,
				financialApprovalTypeAuthorizationId,
				financialApprovalTypeAuthorizationModificationPermissionLevel,
				financialApprovalTypeAuthorizationDeletionPermissionLevel,
				financialApprovalTypeAuthorizationUserListViewingPermissionLevel);

		return financialApprovalTypeAuthorizationItemOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public BCiGridConfigurationOTO modifyFinancialApprovalTypeAuthorizationGridConfiguration(
			BCcDataId aFinancialApprovalTypeId,
			BCnFinancialApprovalAuthorizationLevel aAuthorizationLevel,
			BCnFinancialApprovalTypeAuthorizationGridViewType aViewType,
			BCiGridConfigurationOTO aGridConfiguration) {

		BCiSessionUser sessionUser = getSessionUser();

		checkFinancialApprovalTypeAuthorizationBrowseSecurityAccess(
				sessionUser,
				aFinancialApprovalTypeId,
				aAuthorizationLevel,
				financeSecurityResolver::resolveFinancialApprovalTypeAuthorizationListViewingPermissionLevel);

		Set<String> fieldNameSet = createFinancialApprovalTypeAuthorizationGridFieldNameSet(aAuthorizationLevel);
		modifyGridConfiguration(aGridConfiguration, fieldNameSet, null, null);
		return aGridConfiguration;
	}

	private Set<String> createFinancialApprovalTypeAuthorizationGridFieldNameSet(BCnFinancialApprovalAuthorizationLevel aAuthorizationLevel) {

		Set<String> fields = Stream.of(
						BCcgFacadeTOMetadata.FINANCE_APPROVAL_TYPE_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_ITEM_OTO.RANKING,
						BCcgFacadeTOMetadata.FINANCE_APPROVAL_TYPE_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_ITEM_OTO.AUTHORIZATION_LEVEL,
						BCcgFacadeTOMetadata.FINANCE_APPROVAL_TYPE_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_ITEM_OTO.AUTHORIZATION_TYPE,
						BCcgFacadeTOMetadata.FINANCE_APPROVAL_TYPE_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_ITEM_OTO.IS_BUYBACK,
						BCcgFacadeTOMetadata.FINANCE_APPROVAL_TYPE_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_ITEM_OTO.IS_F2_M,
						BCcgFacadeTOMetadata.FINANCE_APPROVAL_TYPE_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_ITEM_OTO.AUTHORIZATION_GROUP_NAME)
				.collect(Collectors.toSet());

		if (BCnFinancialApprovalAuthorizationLevel.NATIONAL.equals(aAuthorizationLevel)) {
			fields.add(BCcgFacadeTOMetadata.FINANCE_APPROVAL_TYPE_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_ITEM_OTO.IS_MANDATORY);
			fields.add(BCcgFacadeTOMetadata.FINANCE_APPROVAL_TYPE_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_ITEM_OTO.IS_VOLUME_RESTRICTION);
			fields.add(BCcgFacadeTOMetadata.FINANCE_APPROVAL_TYPE_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_ITEM_OTO.IS_MARGIN_RESTRICTION);
		}
		else if (BCnFinancialApprovalAuthorizationLevel.INTERNATIONAL.equals(aAuthorizationLevel)) {
			fields.add(BCcgFacadeTOMetadata.FINANCE_APPROVAL_TYPE_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_ITEM_OTO.INCLUDED_MARKET_CODES);
			fields.add(BCcgFacadeTOMetadata.FINANCE_APPROVAL_TYPE_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_ITEM_OTO.EXCLUDED_MARKET_CODES);
		}

		return fields;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public String getFinancialApprovalTypeAuthorizationBrowseExportAsyncProcess(
			BCcDataId aFinancialApprovalTypeId,
			BCnFinancialApprovalAuthorizationLevel aAuthorizationLevel,
			BCcDataId aTransactionId,
			BCiExportDataFilterITO<?> aFilter) {

		BCiSessionUser sessionUser = getSessionUser();

		checkFinancialApprovalTypeAuthorizationBrowseSecurityAccess(
				sessionUser,
				aFinancialApprovalTypeId,
				aAuthorizationLevel,
				financeSecurityResolver::resolveFinancialApprovalTypeAuthorizationListExportPermissionLevel);

		String pId = getTransactionalAsyncProcessExecutor().<BCcDataId>createAsyncProcessTask(aProcessTask -> createFinancialApprovalTypeAuthorizationBrowseExport(
				aFinancialApprovalTypeId,
				aAuthorizationLevel,
				aTransactionId,
				aFilter,
				aProcessTask));
		return pId;
	}

	/**
	 * @param aFinancialApprovalTypeId Identifier of the financial approval type
	 * @param aAuthorizationLevel financial approval authorization level
	 * @param aTransactionId Identifier of the transaction
	 * @param aFilter data filter
	 * @param aProcessTask process task writable object of asynchronous process
	 * @return identifier of stored export document
	 */
	private BCcDataId createFinancialApprovalTypeAuthorizationBrowseExport(
			BCcDataId aFinancialApprovalTypeId,
			BCnFinancialApprovalAuthorizationLevel aAuthorizationLevel,
			BCcDataId aTransactionId,
			BCiExportDataFilterITO<?> aFilter,
			BCcProcessTask<BCcDataId> aProcessTask) {

		BCiFinanceDAO financeDAO = getDaoManager().getFinanceDAO();

		BCcDataId exportDocId = getDataExportExecutor().exportData(
				aFilter,
				aProcessTask,
				(BCiSimpleExportDataCommand) (dataFilter -> financeDAO.getFinancialApprovalTypeAuthorizationItemList(
						aFinancialApprovalTypeId,
						aAuthorizationLevel,
						aTransactionId,
						dataFilter)));
		return exportDocId;
	}

	private void checkFinancialApprovalTypeAuthorizationBrowseSecurityAccess(
			BCiSessionUser aSessionUser,
			BCcDataId aFinancialApprovalTypeId,
			BCnFinancialApprovalAuthorizationLevel aAuthorizationLevel,
			BCiFinancialApprovalTypeAuthorizationPermissionLevelFunction aPermissionLevelSupplier) {

		BCnPermissionLevel permissionLevel = aPermissionLevelSupplier.apply(aSessionUser, aFinancialApprovalTypeId, aAuthorizationLevel);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			throw new AccessDeniedException("The user does not have access to the financial approval type authorization action!");
		}
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public BCiStartTransactionResultOTO startFinancialApprovalAuthorizationTransaction(BCcDataId aFinancialApprovalTypeId) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiFinanceDAO financeDAO = getDaoManager().getFinanceDAO();

		BCcFinancialApprovalTypeEO financialApprovalTypeEO = financeDAO.getFinancialApprovalType(aFinancialApprovalTypeId, LockMode.NONE);

		BCcTransactionEO transactionEO = createTransaction(
				sessionUser,
				BCnTransactionContext.FINANCIAL_APPROVAL_TYPE,
				null,
				financialApprovalTypeEO.getFinancialApprovalTypeId());
		financialApprovalCoreService.initializeFinancialApprovalTypeTransaction(
				sessionUser.getCurrentMarketId(),
				financialApprovalTypeEO.getFinancialApprovalTypeId(),
				null,
				transactionEO.getTransactionId());

		BCiStartTransactionResultOTO startTransactionResultOTO = financialApprovalTypeTOHelper.fillStartTransactionResultOTO(
				new BCcgdStartTransactionResultOTO(),
				transactionEO,
				false);

		return startTransactionResultOTO;
	}

	private BCcTransactionEO createTransaction(BCiSessionUser aSessionUser, BCcDataId aFinancialApprovalTypeId) {
		BCcTransactionEO transactionEO = createTransaction(
				aSessionUser,
				BCnTransactionContext.FINANCIAL_APPROVAL_TYPE,
				null,
				aFinancialApprovalTypeId);
		return transactionEO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public void rollbackFinancialApprovalAuthorizationTransaction(
			BCcDataId aFinancialApprovalTypeId,
			BCcDataId aTransactionId) {

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
		BCcTransactionEO transactionEO = systemDAO.getTransaction(aTransactionId, LockMode.PESSIMISTIC_WRITE);
		validateTransaction(getSessionUser(), transactionEO, BCnTransactionContext.FINANCIAL_APPROVAL_TYPE, null, aFinancialApprovalTypeId);

		systemDAO.deleteTransaction(transactionEO);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.FINANCE_SECURITY_ACTION.VIEW_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION, paramName = FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_ID_PARAM_NAME)
	public BCiFinancialApprovalTypeAuthorizationDetailOTO getFinancialApprovalTypeAuthorizationDetail(
			BCcDataId aFinancialApprovalTypeId,
			BCcDataId aFinancialApprovalTypeAuthorizationId,
			BCcDataId aTransactionId) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();
		BCiFinanceDAO financeDAO = daoManager.getFinanceDAO();

		BCcFinancialApprovalTypeAuthorizationTransactionEO financialApprovalTypeAuthorizationTransactionEO = null;
		if (aTransactionId != null) {
			validateTransaction(sessionUser, aTransactionId, BCnTransactionContext.FINANCIAL_APPROVAL_TYPE, null, aFinancialApprovalTypeId);

			BCiFinancialApprovalCoreService.BCiFinancialApprovalTypeAuthorizationDataId financialApprovalTypeAuthorizationDataId = financialApprovalCoreService.decodeFinancialApprovalTypeAuthorizationDataId(
					aFinancialApprovalTypeAuthorizationId);

			if (financialApprovalTypeAuthorizationDataId.isCompositeId()) {
				financialApprovalTypeAuthorizationTransactionEO = financeDAO.getFinancialApprovalTypeAuthorizationTransaction(
						financialApprovalTypeAuthorizationDataId.getFinancialApprovalTypeAuthorizationTransactionId(),
						LockMode.NONE);
			}
			else {
				financialApprovalTypeAuthorizationTransactionEO = financeDAO.findFinancialApprovalTypeAuthorizationTransaction(
						financialApprovalTypeAuthorizationDataId.getFinancialApprovalTypeAuthorizationId(),
						aTransactionId);
			}
		}

		BCnPermissionLevel mandatoryFieldPermissionLevel = financeSecurityResolver.resolveFinancialApprovalTypeAuthorizationMandatoryFieldPermissionLevel(
				sessionUser,
				aFinancialApprovalTypeAuthorizationId);
		BCnPermissionLevel financialApprovalTypeAuthorizationModificationPermissionLevel = financeSecurityResolver.resolveFinancialApprovalTypeAuthorizationModificationPermissionLevel(
				sessionUser,
				aFinancialApprovalTypeAuthorizationId);
		BCnPermissionLevel financialApprovalTypeAuthorizationDeletionPermissionLevel = financeSecurityResolver.resolveFinancialApprovalTypeAuthorizationDeletionPermissionLevel(
				sessionUser,
				aFinancialApprovalTypeAuthorizationId);

		BCigdFinancialApprovalTypeAuthorizationDetailOTO financialApprovalTypeAuthorizationDetailOTO;
		if (financialApprovalTypeAuthorizationTransactionEO == null) {
			BCcFinancialApprovalTypeAuthorizationEO financialApprovalTypeAuthorizationEO = financeDAO.getFinancialApprovalTypeAuthorization(
					aFinancialApprovalTypeAuthorizationId,
					LockMode.NONE);

			financialApprovalTypeAuthorizationDetailOTO = financialApprovalTypeTOHelper.fillFinancialApprovalTypeAuthorizationDetailOTO(
					new BCcgdFinancialApprovalTypeAuthorizationDetailOTO(),
					financialApprovalTypeAuthorizationEO,
					resolveIsGlobalRestrictionSupported(sessionUser),
					resolveIsMandatoryFlagSupported(financialApprovalTypeAuthorizationEO.getAuthorizationLevel())
							? mandatoryFieldPermissionLevel
							: BCnPermissionLevel.HIDDEN,
					resolveAuthorizationMarketRestrictionFieldPermissionLevel(
							financialApprovalTypeAuthorizationEO.getAuthorizationLevel(),
							financialApprovalTypeAuthorizationModificationPermissionLevel),
					resolveAuthorizationRestrictionFieldPermissionLevel(
							financialApprovalTypeAuthorizationEO.getAuthorizationLevel(),
							financialApprovalTypeAuthorizationModificationPermissionLevel),
					financialApprovalTypeAuthorizationModificationPermissionLevel,
					financialApprovalTypeAuthorizationDeletionPermissionLevel);
		}
		else {
			financialApprovalTypeAuthorizationDetailOTO = financialApprovalTypeTOHelper.fillFinancialApprovalTypeAuthorizationDetailOTO(
					new BCcgdFinancialApprovalTypeAuthorizationDetailOTO(),
					aFinancialApprovalTypeAuthorizationId,
					financialApprovalTypeAuthorizationTransactionEO,
					resolveIsGlobalRestrictionSupported(sessionUser),
					resolveIsMandatoryFlagSupported(financialApprovalTypeAuthorizationTransactionEO.getAuthorizationLevel())
							? mandatoryFieldPermissionLevel
							: BCnPermissionLevel.HIDDEN,
					resolveAuthorizationMarketRestrictionFieldPermissionLevel(
							financialApprovalTypeAuthorizationTransactionEO.getAuthorizationLevel(),
							financialApprovalTypeAuthorizationModificationPermissionLevel),
					resolveAuthorizationRestrictionFieldPermissionLevel(
							financialApprovalTypeAuthorizationTransactionEO.getAuthorizationLevel(),
							financialApprovalTypeAuthorizationModificationPermissionLevel),
					financialApprovalTypeAuthorizationModificationPermissionLevel,
					financialApprovalTypeAuthorizationDeletionPermissionLevel);
		}

		return financialApprovalTypeAuthorizationDetailOTO;
	}

	private boolean resolveIsMandatoryFlagSupported(BCnFinancialApprovalAuthorizationLevel aAuthorizationLevel) {
		return BCnFinancialApprovalAuthorizationLevel.NATIONAL.equals(aAuthorizationLevel);
	}

	private boolean resolveIsAuthorizationMarketRestrictionSupported(BCnFinancialApprovalAuthorizationLevel aAuthorizationLevel) {
		return BCnFinancialApprovalAuthorizationLevel.INTERNATIONAL.equals(aAuthorizationLevel);
	}

	private BCnPermissionLevel resolveAuthorizationMarketRestrictionFieldPermissionLevel(
			BCnFinancialApprovalAuthorizationLevel aAuthorizationLevel,
			BCnPermissionLevel aModificationPermissionLevel) {
		boolean isFieldSupported = resolveIsAuthorizationMarketRestrictionSupported(aAuthorizationLevel);
		if (!isFieldSupported) {
			return BCnPermissionLevel.HIDDEN;
		}

		if (BCnPermissionLevel.ENABLED.equals(aModificationPermissionLevel)) {
			return aModificationPermissionLevel;
		}
		return BCnPermissionLevel.DISABLED;
	}

	private boolean resolveIsGlobalRestrictionSupported(BCiSessionUser aSessionUser) {
		return aSessionUser.isCurrentMarketInternational();
	}

	private boolean resolveIsAuthorizationRestrictionSupported(BCnFinancialApprovalAuthorizationLevel aAuthorizationLevel) {
		return BCnFinancialApprovalAuthorizationLevel.NATIONAL.equals(aAuthorizationLevel);
	}

	private BCnPermissionLevel resolveAuthorizationRestrictionFieldPermissionLevel(
			BCnFinancialApprovalAuthorizationLevel aAuthorizationLevel,
			BCnPermissionLevel aModificationPermissionLevel) {
		boolean isFieldSupported = resolveIsAuthorizationRestrictionSupported(aAuthorizationLevel);
		if (!isFieldSupported) {
			return BCnPermissionLevel.HIDDEN;
		}

		if (BCnPermissionLevel.ENABLED.equals(aModificationPermissionLevel)) {
			return aModificationPermissionLevel;
		}
		return BCnPermissionLevel.DISABLED;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public BCiFinancialApprovalTypeAuthorizationDetailOTO getFinancialApprovalTypeAuthorizationDetailForNew(
			BCcDataId aFinancialApprovalTypeId,
			BCnFinancialApprovalAuthorizationLevel aAuthorizationLevel,
			BCcDataId aTransactionId) {

		BCiSessionUser sessionUser = getSessionUser();

		validateFinancialApprovalTypeAuthorizationCreationAccess(sessionUser, aFinancialApprovalTypeId, aAuthorizationLevel);

		BCigdFinancialApprovalTypeAuthorizationDetailOTO financialApprovalTypeAuthorizationDetailOTO = financialApprovalTypeTOHelper.fillFinancialApprovalTypeAuthorizationDetailOTOForNew(
				new BCcgdFinancialApprovalTypeAuthorizationDetailOTO(),
				aAuthorizationLevel,
				resolveIsGlobalRestrictionSupported(sessionUser),
				resolveIsMandatoryFlagSupported(aAuthorizationLevel)
						? financeSecurityResolver.resolveFinancialApprovalTypeAuthorizationMandatoryFieldPermissionLevel(
						sessionUser,
						null)
						: BCnPermissionLevel.HIDDEN,
				resolveAuthorizationMarketRestrictionFieldPermissionLevel(aAuthorizationLevel, BCnPermissionLevel.ENABLED),
				resolveAuthorizationRestrictionFieldPermissionLevel(aAuthorizationLevel, BCnPermissionLevel.ENABLED),
				BCnPermissionLevel.ENABLED, BCnPermissionLevel.ENABLED);

		return financialApprovalTypeAuthorizationDetailOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public BCiFinancialApprovalTypeAuthorizationModificationResultOTO createFinancialApprovalTypeAuthorization(
			BCiNewFinancialApprovalTypeAuthorizationITO aNewFinancialApprovalTypeAuthorizationITO) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		validateFinancialApprovalTypeAuthorizationCreationAccess(
				sessionUser,
				aNewFinancialApprovalTypeAuthorizationITO.getFinancialApprovalTypeId(),
				aNewFinancialApprovalTypeAuthorizationITO.getAuthorizationLevel());

		BCcTransactionEO transactionEO = systemDAO.getTransaction(
				aNewFinancialApprovalTypeAuthorizationITO.getTransactionId(),
				LockMode.PESSIMISTIC_WRITE);
		validateTransaction(
				sessionUser,
				transactionEO,
				BCnTransactionContext.FINANCIAL_APPROVAL_TYPE,
				null,
				aNewFinancialApprovalTypeAuthorizationITO.getFinancialApprovalTypeId());

		BCcFinancialApprovalTypeAuthorizationTransactionEO financialApprovalTypeAuthorizationTransactionEO = resolveFinancialApprovalTypeAuthorizationTransaction(
				aNewFinancialApprovalTypeAuthorizationITO.getFinancialApprovalTypeId(),
				null,
				transactionEO);
		BCiFinancialApprovalTypeAuthorizationModificationResultOTO financialApprovalTypeAuthorizationModificationResultOTO = updateFinancialApprovalTypeAuthorizationTransaction(
				sessionUser,
				aNewFinancialApprovalTypeAuthorizationITO,
				financialApprovalTypeAuthorizationTransactionEO);

		return financialApprovalTypeAuthorizationModificationResultOTO;
	}

	private void validateFinancialApprovalTypeAuthorizationCreationAccess(
			BCiSessionUser aSessionUser,
			BCcDataId aFinancialApprovalTypeId,
			BCnFinancialApprovalAuthorizationLevel aAuthorizationLevel) {

		BCnPermissionLevel permissionLevel = financeSecurityResolver.resolveFinancialApprovalTypeAuthorizationCreationPermissionLevel(
				aSessionUser,
				aFinancialApprovalTypeId,
				aAuthorizationLevel);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			throw new AccessDeniedException("User can not create financial approval type authorization!");
		}

	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.FINANCE_SECURITY_ACTION.MODIFY_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION, paramName = "aChangedFinancialApprovalTypeAuthorizationITO.financialApprovalTypeAuthorizationId")
	public BCiFinancialApprovalTypeAuthorizationModificationResultOTO modifyFinancialApprovalTypeAuthorization(
			BCiChangedFinancialApprovalTypeAuthorizationITO aChangedFinancialApprovalTypeAuthorizationITO) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		BCcTransactionEO transactionEO = systemDAO.getTransaction(
				aChangedFinancialApprovalTypeAuthorizationITO.getTransactionId(),
				LockMode.PESSIMISTIC_WRITE);
		validateTransaction(
				sessionUser,
				transactionEO,
				BCnTransactionContext.FINANCIAL_APPROVAL_TYPE,
				null,
				aChangedFinancialApprovalTypeAuthorizationITO.getFinancialApprovalTypeId());

		BCcFinancialApprovalTypeAuthorizationTransactionEO financialApprovalTypeAuthorizationTransactionEO = resolveFinancialApprovalTypeAuthorizationTransaction(
				aChangedFinancialApprovalTypeAuthorizationITO.getFinancialApprovalTypeId(),
				aChangedFinancialApprovalTypeAuthorizationITO.getFinancialApprovalTypeAuthorizationId(),
				transactionEO);
		BCiFinancialApprovalTypeAuthorizationModificationResultOTO financialApprovalTypeAuthorizationModificationResultOTO = updateFinancialApprovalTypeAuthorizationTransaction(
				sessionUser,
				aChangedFinancialApprovalTypeAuthorizationITO,
				financialApprovalTypeAuthorizationTransactionEO);

		return financialApprovalTypeAuthorizationModificationResultOTO;
	}

	private BCiFinancialApprovalTypeAuthorizationModificationResultOTO updateFinancialApprovalTypeAuthorizationTransaction(
			BCiSessionUser aSessionUser,
			BCiFinancialApprovalTypeAuthorizationITO aFinancialApprovalTypeAuthorizationITO,
			BCcFinancialApprovalTypeAuthorizationTransactionEO aFinancialApprovalTypeAuthorizationTransactionEO) {

		BCiFinanceDAO financeDAO = getDaoManager().getFinanceDAO();

		BCcFinancialApprovalAuthorizationGroupEO financialApprovalAuthorizationGroupEO = financeDAO.getFinancialApprovalAuthorizationGroup(
				aFinancialApprovalTypeAuthorizationITO.getAuthorizationGroupId(),
				LockMode.NONE);

		boolean isMandatoryFlagSupported = resolveIsMandatoryFlagSupported(aFinancialApprovalTypeAuthorizationITO.getAuthorizationLevel());
		if (!isMandatoryFlagSupported && aFinancialApprovalTypeAuthorizationITO.isMandatory()) {
			throw new IllegalArgumentException("Authorization can not be mandatory!");
		}

		validateAuthorizationGroup(
				aFinancialApprovalTypeAuthorizationTransactionEO,
				financialApprovalAuthorizationGroupEO,
				aFinancialApprovalTypeAuthorizationITO.getAuthorizationLevel());

		aFinancialApprovalTypeAuthorizationTransactionEO.setOriginalChangeTimestamp(aFinancialApprovalTypeAuthorizationITO.getChangeTimestamp());

		fillFinancialApprovalTypeAuthorizationTransaction(
				aFinancialApprovalTypeAuthorizationTransactionEO,
				financialApprovalAuthorizationGroupEO,
				aFinancialApprovalTypeAuthorizationITO.getRanking(),
				aFinancialApprovalTypeAuthorizationITO.getAuthorizationLevel(),
				aFinancialApprovalTypeAuthorizationITO.getAuthorizationType(),
				aFinancialApprovalTypeAuthorizationITO.isBuyback(),
				aFinancialApprovalTypeAuthorizationITO.isF2m(),
				aFinancialApprovalTypeAuthorizationITO.isMandatory(),
				aFinancialApprovalTypeAuthorizationTransactionEO.getFinancialApprovalTypeAuthorization() != null
						? aFinancialApprovalTypeAuthorizationTransactionEO.getFinancialApprovalTypeAuthorization().getSortOrder()
						: 0,
				false);

		if (aFinancialApprovalTypeAuthorizationTransactionEO.getFinancialApprovalTypeAuthorizationTransactionId() == null) {
			financeDAO.insertFinancialApprovalTypeAuthorizationTransaction(aFinancialApprovalTypeAuthorizationTransactionEO);
		}

		updateMarketRestrictions(
				aSessionUser,
				aFinancialApprovalTypeAuthorizationITO.getMarketRestrictionType(),
				aFinancialApprovalTypeAuthorizationITO.getMarketRestrictionIdList(),
				aFinancialApprovalTypeAuthorizationTransactionEO);
		updateRestrictions(
				aSessionUser,
				aFinancialApprovalTypeAuthorizationITO.getRestrictionList(), aFinancialApprovalTypeAuthorizationTransactionEO);

		financeDAO.flush();

		BCiFinancialApprovalTypeAuthorizationFlatItemOTO financialApprovalTypeAuthorizationFlatItemOTO = financeDAO.getFinancialApprovalTypeAuthorizationItem(
				aFinancialApprovalTypeAuthorizationITO.getFinancialApprovalTypeId(),
				null,
				aFinancialApprovalTypeAuthorizationTransactionEO.getFinancialApprovalTypeAuthorizationTransactionId(),
				aFinancialApprovalTypeAuthorizationTransactionEO.getTransaction().getTransactionId());

		BCiFinancialApprovalTypeAuthorizationItemOTO financialApprovalTypeAuthorizationItemOTO = convertFinancialApprovalTypeAuthorizationItem(
				aSessionUser,
				aFinancialApprovalTypeAuthorizationITO.getFinancialApprovalTypeId(),
				financialApprovalTypeAuthorizationFlatItemOTO);

		BCiFinancialApprovalTypeAuthorizationModificationResultOTO financialApprovalTypeAuthorizationModificationResultOTO = financialApprovalTypeTOHelper.fillFinancialApprovalTypeAuthorizationModificationResultOTO(
				new BCcgdFinancialApprovalTypeAuthorizationModificationResultOTO(),
				financialApprovalTypeAuthorizationItemOTO);

		return financialApprovalTypeAuthorizationModificationResultOTO;
	}

	private void validateAuthorizationGroup(
			BCcFinancialApprovalTypeAuthorizationTransactionEO aFinancialApprovalTypeAuthorizationTransactionEO,
			BCcFinancialApprovalAuthorizationGroupEO aFinancialApprovalAuthorizationGroupEO,
			BCnFinancialApprovalAuthorizationLevel aAuthorizationLevel) {

		if (!BCsObjectUtils.objectsEqual(aFinancialApprovalAuthorizationGroupEO.getAuthorizationLevel(), aAuthorizationLevel)) {
			throw new IllegalArgumentException("Invalid authorization group for [" + aAuthorizationLevel + "]!");
		}
		if (!BCnFinancialApprovalAuthorizationGroupType.USER_ROLE_DEPENDENT_GROUP.equals(aFinancialApprovalAuthorizationGroupEO.getAuthorizationGroupType())) {
			throw new IllegalArgumentException(
					"Invalid authorization group type [" + aFinancialApprovalAuthorizationGroupEO.getAuthorizationGroupType() + "]!");
		}

		BCcDataId financialApprovalTypeId = null;
		BCcDataId financialApprovalTypeAuthorizationId = null;

		BCcFinancialApprovalTypeAuthorizationEO authorizationEO = aFinancialApprovalTypeAuthorizationTransactionEO.getFinancialApprovalTypeAuthorization();
		if (authorizationEO != null) {
			financialApprovalTypeAuthorizationId = authorizationEO.getFinancialApprovalTypeAuthorizationId();
			financialApprovalTypeId = authorizationEO.getFinancialApprovalTypeVersion().getFinancialApprovalType().getFinancialApprovalTypeId();
		}
		else {
			BCcFinancialApprovalTypeVersionEO financialApprovalTypeVersionEO = aFinancialApprovalTypeAuthorizationTransactionEO.getFinancialApprovalTypeVersion();
			if (financialApprovalTypeVersionEO != null) {
				financialApprovalTypeId = financialApprovalTypeVersionEO.getFinancialApprovalType().getFinancialApprovalTypeId();
			}
		}

		Set<BCcDataId> usedFinancialApprovalAuthorizationGroupIdSet = resolveUsedFinancialApprovalAuthorizationGroups(
				financialApprovalTypeId,
				aFinancialApprovalTypeAuthorizationTransactionEO.getTransaction().getTransactionId(),
				financialApprovalTypeAuthorizationId,
				aFinancialApprovalTypeAuthorizationTransactionEO.getFinancialApprovalTypeAuthorizationTransactionId());

		if (usedFinancialApprovalAuthorizationGroupIdSet.contains(aFinancialApprovalAuthorizationGroupEO.getFinancialApprovalAuthorizationGroupId())) {
			throw new IllegalArgumentException(
					"The authorization group is already used [" + aFinancialApprovalAuthorizationGroupEO.getFinancialApprovalAuthorizationGroupId()
							+ "]!");
		}

	}

	private void updateMarketRestrictions(
			BCiSessionUser aSessionUser,
			BCnFinancialApprovalTypeAuthorizationMarketRestrictionType aMarketRestrictionType,
			List<BCcDataId> aMarketRestrictionIdList,
			BCcFinancialApprovalTypeAuthorizationTransactionEO aFinancialApprovalTypeAuthorizationTransactionEO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiFinanceDAO financeDAO = daoManager.getFinanceDAO();

		boolean isAuthorizationMarketRestrictionSupported = resolveIsAuthorizationMarketRestrictionSupported(
				aFinancialApprovalTypeAuthorizationTransactionEO.getAuthorizationLevel());

		BCnFinancialApprovalTypeAuthorizationMarketRestrictionType marketRestrictionType = aMarketRestrictionType;
		List<BCcDataId> marketRestrictionIdList = aMarketRestrictionIdList;
		if (isAuthorizationMarketRestrictionSupported) {
			if (marketRestrictionType == null || marketRestrictionIdList == null) {
				throw new IllegalArgumentException("Market restriction data can not be null!");
			}

			if (BCnFinancialApprovalTypeAuthorizationMarketRestrictionType.IGNORE.equals(marketRestrictionType)) {
				if (!marketRestrictionIdList.isEmpty()) {
					throw new IllegalArgumentException("Market restriction id list must be empty!");
				}
			}
			else if (marketRestrictionIdList.isEmpty()) {
				throw new IllegalArgumentException("Market restriction id list can not be empty!");
			}
		}
		else {
			if (marketRestrictionType != null || (marketRestrictionIdList != null && !marketRestrictionIdList.isEmpty())) {
				throw new IllegalArgumentException("Market restriction data must be null!");
			}

			marketRestrictionType = BCnFinancialApprovalTypeAuthorizationMarketRestrictionType.IGNORE;
			marketRestrictionIdList = Collections.emptyList();
		}

		Map<BCcDataId, BCcFinancialApprovalTypeAuthorizationMarketRestrictionEO> marketRestrictionMap = aFinancialApprovalTypeAuthorizationTransactionEO.getFinancialApprovalTypeAuthorizationMarketRestrictionCollection().stream()
				.collect(Collectors.toMap(e -> e.getMarket().getMarketId(), e -> e));
		boolean included = BCnFinancialApprovalTypeAuthorizationMarketRestrictionType.INCLUDE.equals(marketRestrictionType);
		for (BCcDataId marketId : marketRestrictionIdList) {
			BCcFinancialApprovalTypeAuthorizationMarketRestrictionEO marketRestrictionEO = marketRestrictionMap.remove(marketId);
			BCcMarketEO marketEO = systemDAO.getMarket(marketId);

			validateMarketRestriction(aSessionUser, marketEO);

			if (marketRestrictionEO == null) {
				marketRestrictionEO = new BCcFinancialApprovalTypeAuthorizationMarketRestrictionEO();
				marketRestrictionEO.setMarket(marketEO);
				marketRestrictionEO.setFinancialApprovalTypeAuthorizationTransaction(aFinancialApprovalTypeAuthorizationTransactionEO);
				marketRestrictionEO.setIncluded(included);
				financeDAO.insertFinancialApprovalTypeAuthorizationMarketRestriction(marketRestrictionEO);
			}
			else {
				marketRestrictionEO.setIncluded(included);
			}
		}
		marketRestrictionMap.values().forEach(financeDAO::deleteFinancialApprovalTypeAuthorizationMarketRestriction);

	}

	private void updateRestrictions(
			BCiSessionUser aSessionUser,
			List<BCiFinancialApprovalTypeAuthorizationRestrictionItemITO> aRestrictionList,
			BCcFinancialApprovalTypeAuthorizationTransactionEO aFinancialApprovalTypeAuthorizationTransactionEO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiFinanceDAO financeDAO = daoManager.getFinanceDAO();

		boolean isAuthorizationRestrictionSupported = resolveIsAuthorizationRestrictionSupported(
				aFinancialApprovalTypeAuthorizationTransactionEO.getAuthorizationLevel());

		if (!isAuthorizationRestrictionSupported && aRestrictionList != null && !aRestrictionList.isEmpty()) {
			throw new IllegalArgumentException("Volume restrictions are not supported!");
		}

		Map<BCcMarketEO, BCcFinancialApprovalTypeAuthorizationRestrictionEO> authorizationRestrictionMap = aFinancialApprovalTypeAuthorizationTransactionEO.getFinancialApprovalTypeAuthorizationRestrictionCollection().stream().collect(
				Collectors.toMap(BCcFinancialApprovalTypeAuthorizationRestrictionEO::getMarket, e -> e));
		List<BCiFinancialApprovalTypeAuthorizationRestrictionItemITO> restrictionList =
				aRestrictionList == null ? Collections.emptyList() : aRestrictionList;

		for (BCiFinancialApprovalTypeAuthorizationRestrictionItemITO financialApprovalTypeAuthorizationRestrictionItemITO : restrictionList) {
			BCcDataId marketId = financialApprovalTypeAuthorizationRestrictionItemITO.getMarketId();
			BCcMarketEO marketEO = marketId != null ? systemDAO.getMarket(marketId) : null;
			BCcFinancialApprovalTypeAuthorizationRestrictionEO authorizationRestrictionEO = authorizationRestrictionMap.remove(marketEO);

			if (marketEO != null) {
				validateMarketRestriction(aSessionUser, marketEO);
			}

			if (authorizationRestrictionEO == null) {
				authorizationRestrictionEO = new BCcFinancialApprovalTypeAuthorizationRestrictionEO();
				authorizationRestrictionEO.setFinancialApprovalTypeAuthorizationTransaction(aFinancialApprovalTypeAuthorizationTransactionEO);
				authorizationRestrictionEO.setMarket(marketEO);
				authorizationRestrictionEO.setVolumeThreshold(financialApprovalTypeAuthorizationRestrictionItemITO.getVolumeThreshold());
				authorizationRestrictionEO.setMarginThreshold(financialApprovalTypeAuthorizationRestrictionItemITO.getMarginThreshold());

				financeDAO.insertFinancialApprovalTypeAuthorizationRestriction(authorizationRestrictionEO);
			}
			else {
				authorizationRestrictionEO.setVolumeThreshold(financialApprovalTypeAuthorizationRestrictionItemITO.getVolumeThreshold());
				authorizationRestrictionEO.setMarginThreshold(financialApprovalTypeAuthorizationRestrictionItemITO.getMarginThreshold());
			}
		}

		authorizationRestrictionMap.values().forEach(financeDAO::deleteFinancialApprovalTypeAuthorizationRestriction);

	}

	private void validateMarketRestriction(BCiSessionUser aSessionUser, BCcMarketEO aMarketEO) {
		if (!aMarketEO.isFinancialApprovalSupported()) {
			throw new IllegalArgumentException("Invalid market for financial approval! [" + aMarketEO.getMarketId() + "]!");
		}
		if (aMarketEO.isInternationalMarket()) {
			throw new IllegalArgumentException("International market can not be used for restriction!");
		}
		if (!aSessionUser.isCurrentMarketInternational()
				&& !BCsObjectUtils.objectsEqual(aSessionUser.getCurrentMarketId(), aMarketEO.getMarketId())) {
			throw new IllegalArgumentException("Invalid market for financial approval! [" + aMarketEO.getMarketId() + "]!");
		}
	}

	private BCcFinancialApprovalTypeAuthorizationTransactionEO resolveFinancialApprovalTypeAuthorizationTransaction(
			BCcDataId aFinancialApprovalTypeId,
			BCcDataId aFinancialApprovalTypeAuthorizationId,
			BCcTransactionEO aTransactionEO) {

		BCiFinanceDAO financeDAO = getDaoManager().getFinanceDAO();

		BCcFinancialApprovalTypeAuthorizationTransactionEO financialApprovalTypeAuthorizationTransactionEO;
		BCcFinancialApprovalTypeAuthorizationEO financialApprovalTypeAuthorizationEO = null;
		if (aFinancialApprovalTypeAuthorizationId != null) {
			BCiFinancialApprovalCoreService.BCiFinancialApprovalTypeAuthorizationDataId financialApprovalTypeAuthorizationDataId = financialApprovalCoreService.decodeFinancialApprovalTypeAuthorizationDataId(
					aFinancialApprovalTypeAuthorizationId);

			if (financialApprovalTypeAuthorizationDataId.isCompositeId()) {
				financialApprovalTypeAuthorizationTransactionEO = financeDAO.getFinancialApprovalTypeAuthorizationTransaction(
						financialApprovalTypeAuthorizationDataId.getFinancialApprovalTypeAuthorizationTransactionId(),
						LockMode.NONE);
			}
			else {
				financialApprovalTypeAuthorizationEO = financeDAO.getFinancialApprovalTypeAuthorization(
						financialApprovalTypeAuthorizationDataId.getFinancialApprovalTypeAuthorizationId(),
						LockMode.NONE);
				financialApprovalTypeAuthorizationTransactionEO = financeDAO.findFinancialApprovalTypeAuthorizationTransaction(
						financialApprovalTypeAuthorizationDataId.getFinancialApprovalTypeAuthorizationId(),
						aTransactionEO.getTransactionId());
			}

			if (financialApprovalTypeAuthorizationTransactionEO != null) {
				return financialApprovalTypeAuthorizationTransactionEO;
			}
		}

		financialApprovalTypeAuthorizationTransactionEO = new BCcFinancialApprovalTypeAuthorizationTransactionEO();
		financialApprovalTypeAuthorizationTransactionEO.setTransaction(aTransactionEO);

		if (financialApprovalTypeAuthorizationEO != null) {
			financialApprovalTypeAuthorizationTransactionEO.setFinancialApprovalTypeVersion(null);
			financialApprovalTypeAuthorizationTransactionEO.setFinancialApprovalTypeAuthorization(financialApprovalTypeAuthorizationEO);
		}
		else {
			BCcFinancialApprovalTypeVersionEO financialApprovalTypeVersionEO =
					aFinancialApprovalTypeId != null ? resolveFinancialApprovalTypeVersion(aFinancialApprovalTypeId) : null;

			financialApprovalTypeAuthorizationTransactionEO.setFinancialApprovalTypeVersion(financialApprovalTypeVersionEO);
			financialApprovalTypeAuthorizationTransactionEO.setFinancialApprovalTypeAuthorization(null);
		}

		return financialApprovalTypeAuthorizationTransactionEO;
	}

	private BCcFinancialApprovalTypeVersionEO resolveFinancialApprovalTypeVersion(BCcDataId aFinancialApprovalTypeId) {
		BCiFinanceDAO financeDAO = getDaoManager().getFinanceDAO();
		BCcFinancialApprovalTypeEO financialApprovalTypeEO = financeDAO.getFinancialApprovalType(aFinancialApprovalTypeId, LockMode.NONE);
		return financialApprovalTypeEO.getCurrentFinancialApprovalTypeVersion();
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.FINANCE_SECURITY_ACTION.DELETE_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION, paramName = FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_ID_PARAM_NAME)
	public BCiFinancialApprovalTypeAuthorizationModificationResultOTO deleteFinancialApprovalTypeAuthorization(
			BCcDataId aFinancialApprovalTypeId,
			BCcDataId aFinancialApprovalTypeAuthorizationId,
			BCcDataId aTransactionId) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiFinanceDAO financeDAO = daoManager.getFinanceDAO();

		BCcTransactionEO transactionEO = systemDAO.getTransaction(
				aTransactionId,
				LockMode.PESSIMISTIC_WRITE);
		validateTransaction(
				sessionUser,
				transactionEO,
				BCnTransactionContext.FINANCIAL_APPROVAL_TYPE,
				null,
				aFinancialApprovalTypeId);

		BCcFinancialApprovalTypeAuthorizationTransactionEO financialApprovalTypeAuthorizationTransactionEO = resolveFinancialApprovalTypeAuthorizationTransaction(
				aFinancialApprovalTypeId,
				aFinancialApprovalTypeAuthorizationId,
				transactionEO);

		if (financialApprovalTypeAuthorizationTransactionEO.getFinancialApprovalTypeAuthorization() == null) {
			if (financialApprovalTypeAuthorizationTransactionEO.getFinancialApprovalTypeAuthorizationTransactionId() != null) {
				financeDAO.deleteFinancialApprovalTypeAuthorizationTransaction(financialApprovalTypeAuthorizationTransactionEO);
			}
		}
		else {
			financialApprovalTypeAuthorizationTransactionEO.setDeleted(true);
			fillFinancialApprovalTypeAuthorizationTransaction(
					financialApprovalTypeAuthorizationTransactionEO,
					null,
					null,
					null,
					null,
					null,
					null,
					null,
					null,
					true);

			if (financialApprovalTypeAuthorizationTransactionEO.getFinancialApprovalTypeAuthorizationTransactionId() == null) {
				financeDAO.insertFinancialApprovalTypeAuthorizationTransaction(financialApprovalTypeAuthorizationTransactionEO);
			}
		}

		BCigdFinancialApprovalTypeAuthorizationModificationResultOTO financialApprovalTypeAuthorizationModificationResultOTO = financialApprovalTypeTOHelper.fillFinancialApprovalTypeAuthorizationModificationResultOTO(
				new BCcgdFinancialApprovalTypeAuthorizationModificationResultOTO(),
				null);
		return financialApprovalTypeAuthorizationModificationResultOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.FINANCE_SECURITY_ACTION.VIEW_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_USER_LIST, paramName = FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_ID_PARAM_NAME)
	public BCiFinancialApprovalTypeAuthorizationUserBrowseViewOTO getFinancialApprovalTypeAuthorizationUserBrowseView(
			BCcDataId aFinancialApprovalTypeId,
			BCcDataId aFinancialApprovalTypeAuthorizationId,
			BCcDataId aTransactionId,
			BCiDataFilterITO<?> aDataFilter) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();
		BCiFinanceDAO financeDAO = daoManager.getFinanceDAO();

		BCiGeneralMarketMandantSecurityCondition financialApprovalTypeAuthorizationUserSecurityCondition =
				financeSecurityResolver.resolveFinancialApprovalTypeAuthorizationUserSecurityCondition(sessionUser, false);
		BCiMarketMandantCondition marketMandantCondition = financialApprovalTypeAuthorizationUserSecurityCondition.getMarketMandantCondition();

		Pair<BCcFinancialApprovalAuthorizationGroupEO, Collection<BCcDataId>> financialApprovalTypeAuthorizationUserFilterData = resolveFinancialApprovalTypeAuthorizationUserFilterData(
				sessionUser,
				aFinancialApprovalTypeId,
				aFinancialApprovalTypeAuthorizationId,
				aTransactionId);

		BCcFinancialApprovalAuthorizationGroupEO financialApprovalAuthorizationGroupEO = financialApprovalTypeAuthorizationUserFilterData.getLeft();
		Collection<BCcDataId> marketIdCollection = financialApprovalTypeAuthorizationUserFilterData.getRight();

		List<BCiFinancialApprovalTypeAuthorizationUserItemOTO> itemList = Collections.emptyList();
		Long itemCount = 0L;
		String authorizationGroupName = null;
		if (financialApprovalAuthorizationGroupEO != null) {

			Collection<BCnUserRole> userRoleCollection = List.of(financialApprovalAuthorizationGroupEO.getUserRoleDefinition().getUserRole());

			itemList = financeDAO.getFinancialApprovalTypeAuthorizationUserItemList(
					marketMandantCondition,
					marketIdCollection,
					userRoleCollection,
					aDataFilter);
			itemCount = financeDAO.getFinancialApprovalTypeAuthorizationUserItemCount(
					marketMandantCondition,
					marketIdCollection,
					userRoleCollection,
					aDataFilter);

			authorizationGroupName = financialApprovalAuthorizationGroupEO.getAuthorizationGroupName();
		}

		BCiFinancialApprovalTypeAuthorizationUserBrowseViewOTO financialApprovalTypeAuthorizationUserBrowseViewOTO = financialApprovalTypeTOHelper.fillFinancialApprovalTypeAuthorizationUserBrowseViewOTO(
				new BCcgdFinancialApprovalTypeAuthorizationUserBrowseViewOTO(),
				itemList,
				itemCount,
				authorizationGroupName);

		return financialApprovalTypeAuthorizationUserBrowseViewOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.FINANCE_SECURITY_ACTION.VIEW_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_USER_LIST, paramName = FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_ID_PARAM_NAME)
	public BCiGridConfigurationOTO modifyFinancialApprovalTypeAuthorizationUserGridConfiguration(
			BCcDataId aFinancialApprovalTypeId,
			BCcDataId aFinancialApprovalTypeAuthorizationId,
			BCcDataId aTransactionId,
			BCnFinancialApprovalTypeAuthorizationUserGridViewType aViewType,
			BCiGridConfigurationOTO aGridConfiguration) {

		BCcFilterLogicalNode logicalNode = (BCcFilterLogicalNode) aGridConfiguration.getSimpleCriteria();

		if (BCnFinancialApprovalTypeAuthorizationUserGridViewType.DEFAULT.equals(aViewType)) {
			BCcFilterBinaryCondition<Boolean> activeCondition = BCsFilterUtils.createCondition(
					BCcgTOMetadata.FINANCE_APPROVAL_TYPE_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_USER_ITEM_OTO.CONFIDENTIAL_DATA_ACCESSIBLE,
					BCnComparisonOperator.EQUALS,
					true);
			logicalNode.getChildList().add(activeCondition);
		}

		return aGridConfiguration;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.FINANCE_SECURITY_ACTION.EXPORT_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_USER_LIST, paramName = FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_ID_PARAM_NAME)
	public String getFinancialApprovalTypeAuthorizationUserBrowseExportAsyncProcess(
			BCcDataId aFinancialApprovalTypeId,
			BCcDataId aFinancialApprovalTypeAuthorizationId,
			BCcDataId aTransactionId,
			BCiExportDataFilterITO<?> aFilter) {
		String pId = getTransactionalAsyncProcessExecutor().createAsyncProcessTask(
				(BCiCommonAsyncProcessTaskExecutor.BCiAsyncProcessTaskExecutorCommand<BCcDataId>) aProcessTask -> createFinancialApprovalTypeAuthorizationUserBrowseExport(
						aFinancialApprovalTypeId, aFinancialApprovalTypeAuthorizationId, aTransactionId, aFilter, aProcessTask));
		return pId;
	}

	private BCcDataId createFinancialApprovalTypeAuthorizationUserBrowseExport(
			BCcDataId aFinancialApprovalTypeId,
			BCcDataId aFinancialApprovalTypeAuthorizationId,
			BCcDataId aTransactionId,
			BCiExportDataFilterITO<?> aFilter,
			BCcProcessTask<BCcDataId> aProcessTask) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();
		BCiFinanceDAO financeDAO = daoManager.getFinanceDAO();

		BCiGeneralMarketMandantSecurityCondition financialApprovalTypeAuthorizationUserSecurityCondition =
				financeSecurityResolver.resolveFinancialApprovalTypeAuthorizationUserSecurityCondition(sessionUser, false);
		BCiMarketMandantCondition marketMandantCondition = financialApprovalTypeAuthorizationUserSecurityCondition.getMarketMandantCondition();

		Pair<BCcFinancialApprovalAuthorizationGroupEO, Collection<BCcDataId>> financialApprovalTypeAuthorizationUserFilterData = resolveFinancialApprovalTypeAuthorizationUserFilterData(
				sessionUser,
				aFinancialApprovalTypeId,
				aFinancialApprovalTypeAuthorizationId,
				aTransactionId);

		BCcFinancialApprovalAuthorizationGroupEO financialApprovalAuthorizationGroupEO = financialApprovalTypeAuthorizationUserFilterData.getLeft();
		Collection<BCcDataId> marketIdCollection = financialApprovalTypeAuthorizationUserFilterData.getRight();

		Collection<BCnUserRole> userRoleCollection =
				financialApprovalAuthorizationGroupEO == null ? null :
						List.of(financialApprovalAuthorizationGroupEO.getUserRoleDefinition().getUserRole());

		BCcDataId exportDocId = getDataExportExecutor().exportData(
				aFilter,
				aProcessTask,
				(BCiSimpleExportDataCommand) (dataFilter ->
						userRoleCollection == null ? Collections.emptyList() :
								financeDAO.getFinancialApprovalTypeAuthorizationUserItemList(
										marketMandantCondition, marketIdCollection, userRoleCollection, dataFilter)));

		return exportDocId;
	}

	private Pair<BCcFinancialApprovalAuthorizationGroupEO, Collection<BCcDataId>> resolveFinancialApprovalTypeAuthorizationUserFilterData(
			BCiSessionUser aSessionUser,
			BCcDataId aFinancialApprovalTypeId,
			BCcDataId aFinancialApprovalTypeAuthorizationId,
			BCcDataId aTransactionId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiFinanceDAO financeDAO = daoManager.getFinanceDAO();

		BCcFinancialApprovalTypeEO financialApprovalTypeEO;
		BCcFinancialApprovalAuthorizationGroupEO financialApprovalAuthorizationGroupEO;
		Collection<BCcFinancialApprovalTypeAuthorizationMarketRestrictionEO> marketRestrictionCollection;
		if (aTransactionId != null) {
			validateTransaction(aSessionUser, aTransactionId, BCnTransactionContext.FINANCIAL_APPROVAL_TYPE, null, aFinancialApprovalTypeId);

			BCiFinancialApprovalCoreService.BCiFinancialApprovalTypeAuthorizationDataId financialApprovalTypeAuthorizationDataId =
					financialApprovalCoreService.decodeFinancialApprovalTypeAuthorizationDataId(aFinancialApprovalTypeAuthorizationId);

			BCcFinancialApprovalTypeAuthorizationTransactionEO financialApprovalTypeAuthorizationTransactionEO;
			if (financialApprovalTypeAuthorizationDataId.isCompositeId()) {
				financialApprovalTypeAuthorizationTransactionEO = financeDAO.getFinancialApprovalTypeAuthorizationTransaction(
						financialApprovalTypeAuthorizationDataId.getFinancialApprovalTypeAuthorizationTransactionId(),
						LockMode.NONE);
			}
			else {
				financialApprovalTypeAuthorizationTransactionEO = financeDAO.findFinancialApprovalTypeAuthorizationTransaction(
						financialApprovalTypeAuthorizationDataId.getFinancialApprovalTypeAuthorizationId(),
						aTransactionId);
			}

			financialApprovalTypeEO =
					aFinancialApprovalTypeId != null ? financeDAO.getFinancialApprovalType(aFinancialApprovalTypeId, LockMode.NONE) : null;

			marketRestrictionCollection = financialApprovalTypeAuthorizationTransactionEO.getFinancialApprovalTypeAuthorizationMarketRestrictionCollection();
			financialApprovalAuthorizationGroupEO = financialApprovalTypeAuthorizationTransactionEO.getFinancialApprovalAuthorizationGroup();
		}
		else {
			BCcFinancialApprovalTypeAuthorizationEO financialApprovalTypeAuthorizationEO = financeDAO.getFinancialApprovalTypeAuthorization(
					aFinancialApprovalTypeAuthorizationId, LockMode.NONE);

			financialApprovalTypeEO = financialApprovalTypeAuthorizationEO.getFinancialApprovalTypeVersion().getFinancialApprovalType();
			marketRestrictionCollection = financialApprovalTypeAuthorizationEO.getFinancialApprovalTypeAuthorizationMarketRestrictionCollection();
			financialApprovalAuthorizationGroupEO = financialApprovalTypeAuthorizationEO.getFinancialApprovalAuthorizationGroup();
		}

		Set<BCcDataId> marketIdSet = resolveFinancialApprovalTypeAuthorizationUserMarketIdSet(
				aSessionUser,
				financialApprovalTypeEO,
				marketRestrictionCollection);
		return Pair.of(financialApprovalAuthorizationGroupEO, marketIdSet.isEmpty() ? null : marketIdSet);
	}

	private Set<BCcDataId> resolveFinancialApprovalTypeAuthorizationUserMarketIdSet(
			BCiSessionUser aSessionUser,
			BCcFinancialApprovalTypeEO aFinancialApprovalTypeEO,
			Collection<BCcFinancialApprovalTypeAuthorizationMarketRestrictionEO> aMarketRestrictionCollection) {

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		if (aMarketRestrictionCollection.isEmpty()) {
			BCcMarketEO marketEO;
			if (aFinancialApprovalTypeEO != null) {
				marketEO = aFinancialApprovalTypeEO.getMarket();
			}
			else {
				marketEO = systemDAO.getMarket(aSessionUser.getCurrentMarketId());
			}

			if (marketEO.isInternationalMarket()) {
				List<BCcMarketEO> marketList = systemDAO.getMarketList(null, null, null, true, false);
				Set<BCcDataId> marketIdSet = marketList.stream().map(BCcMarketEO::getMarketId).collect(Collectors.toSet());
				return marketIdSet;
			}
			return Set.of(marketEO.getMarketId());
		}

		boolean isIncluded = false;
		Set<BCcDataId> marketIdSet = new HashSet<>();
		for (BCcFinancialApprovalTypeAuthorizationMarketRestrictionEO financialApprovalTypeAuthorizationMarketRestrictionEO : aMarketRestrictionCollection) {
			isIncluded = financialApprovalTypeAuthorizationMarketRestrictionEO.isIncluded();
			marketIdSet.add(financialApprovalTypeAuthorizationMarketRestrictionEO.getMarket().getMarketId());
		}

		if (isIncluded) {
			return marketIdSet;
		}

		List<BCcMarketEO> marketList = systemDAO.getMarketList(null, null, null, true, false);
		Set<BCcDataId> revertedMarketIdSet = marketList.stream().map(BCcMarketEO::getMarketId)
				.filter(e -> !marketIdSet.contains(e)).collect(Collectors.toSet());
		return revertedMarketIdSet;

	}

	/* Support methods */

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<BCcDataId, String>> getAvailableMarketList(List<BCcDataId> aExcludedMarketIdList) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		List<BCcMarketEO> marketList = systemDAO.getMarketList(null, false, null, true, true);
		List<BCiKeyValueOTO<BCcDataId, String>> keyValueList = marketList.stream()
				.filter(e -> aExcludedMarketIdList == null || !aExcludedMarketIdList.contains(e.getMarketId()))
				.filter(e -> sessionUser.isCurrentMarketInternational() || BCsObjectUtils.objectsEqual(
						e.getMarketId(),
						sessionUser.getCurrentMarketId()))
				.map(e -> financialApprovalTypeTOHelper.fillKeyValueOTO(
						new BCcgdKeyValueOTO<>(),
						e.getMarketId(),
						e.getMarketName())).collect(Collectors.toList());
		return keyValueList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiMandantKeyValueOTO> getAvailableMandantList(BCcDataId aMarketId) {

		BCiGeneralMarketMandantSecurityCondition financialApprovalTypeSecurityCondition = financeSecurityResolver.resolveFinancialApprovalTypeSecurityCondition(
				getSessionUser(),
				true);
		List<BCiMandantKeyValueOTO> mandantList = systemTOResolver.getAvailableMandantKeyValueList(
				financialApprovalTypeSecurityCondition.getMarketMandantCondition(),
				aMarketId);

		return mandantList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCnFinancialApprovalTypeState> getAvailableFinancialApprovalTypeStateList(BCcDataId aFinancialApprovalTypeId) {
		BCcFinancialApprovalTypeVersionEO financialApprovalTypeVersionEO = null;
		if (aFinancialApprovalTypeId != null) {
			BCiFinanceDAO financeDAO = getDaoManager().getFinanceDAO();
			BCcFinancialApprovalTypeEO financialApprovalTypeEO = financeDAO.getFinancialApprovalType(aFinancialApprovalTypeId, LockMode.NONE);
			financialApprovalTypeVersionEO = financialApprovalTypeEO.getCurrentFinancialApprovalTypeVersion();
		}

		List<BCnFinancialApprovalTypeState> financialApprovalTypeStateList = resolveAvailableFinancialApprovalTypeStateList(
				financialApprovalTypeVersionEO);
		return financialApprovalTypeStateList;
	}

	private List<BCnFinancialApprovalTypeState> resolveAvailableFinancialApprovalTypeStateList(BCcFinancialApprovalTypeVersionEO aFinancialApprovalTypeVersionEO) {
		if (aFinancialApprovalTypeVersionEO != null
				&& BCnFinancialApprovalTypeState.OBSOLETE.equals(aFinancialApprovalTypeVersionEO.getFinancialApprovalTypeState())) {
			return List.of(BCnFinancialApprovalTypeState.OBSOLETE);
		}
		return List.of(BCnFinancialApprovalTypeState.ACTIVE, BCnFinancialApprovalTypeState.INACTIVE);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<BCcDataId, String>> getAvailableFinancialApprovalCustomerCategoryList(BCcDataId aMarketId) {
		/* LPTASK Hynek Noll 28.06.2022 10:48 MarketId not needed? */

		BCiFinanceDAO financeDAO = getDaoManager().getFinanceDAO();
		List<BCcFinancialApprovalCustomerCategoryEO> financialApprovalCustomerCategoryList = financeDAO.getFinancialApprovalCustomerCategoryList(
				null,
				null);

		List<BCiKeyValueOTO<BCcDataId, String>> keyValueList = financialApprovalCustomerCategoryList.stream()
				.map(e -> financialApprovalTypeTOHelper.fillFinancialApprovalCustomerCategoryKeyValueOTO(new BCcgdKeyValueOTO<>(), e))
				.collect(Collectors.toList());
		return keyValueList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<String, String>> getAvailableFilterMarketNameList() {

		BCiGeneralMarketMandantSecurityCondition financialApprovalTypeSecurityCondition = financeSecurityResolver.resolveFinancialApprovalTypeSecurityCondition(
				getSessionUser(),
				false);

		List<BCiKeyValueOTO<String, String>> availableMarketNameList = systemTOResolver.getAvailableMarketNameList(
				financialApprovalTypeSecurityCondition.getMarketMandantCondition(),
				false);

		return availableMarketNameList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCnMandant> getAvailableFilterMandantList() {

		BCiGeneralMarketMandantSecurityCondition financialApprovalTypeSecurityCondition = financeSecurityResolver.resolveFinancialApprovalTypeSecurityCondition(
				getSessionUser(),
				false);

		List<BCnMandant> availableMandantList = systemTOResolver.getAvailableMandantList(
				financialApprovalTypeSecurityCondition.getMarketMandantCondition(),
				null);

		return availableMandantList;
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
				.map(e -> financialApprovalTypeTOHelper.fillKeyValueOTO(
						new BCcgdKeyValueOTO<>(),
						e.getCustomerCategoryName(),
						e.getCustomerCategoryName()))
				.collect(Collectors.toList());
		return keyValueList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<BCcDataId, String>> getAvailableFinancialApprovalGroupList(
			BCcDataId aFinancialApprovalTypeId,
			BCcDataId aFinancialApprovalTypeAuthorizationId,
			BCnFinancialApprovalAuthorizationLevel aAuthorizationLevel,
			BCcDataId aTransactionId) {

		BCiFinanceDAO financeDAO = getDaoManager().getFinanceDAO();

		BCcDataId financialApprovalTypeAuthorizationId = null;
		BCcDataId financialApprovalTypeAuthorizationTransactionId = null;
		if (aFinancialApprovalTypeAuthorizationId != null) {
			BCiFinancialApprovalCoreService.BCiFinancialApprovalTypeAuthorizationDataId financialApprovalTypeAuthorizationDataId =
					financialApprovalCoreService.decodeFinancialApprovalTypeAuthorizationDataId(aFinancialApprovalTypeAuthorizationId);

			if (financialApprovalTypeAuthorizationDataId.isCompositeId()) {
				financialApprovalTypeAuthorizationTransactionId = financialApprovalTypeAuthorizationDataId.getFinancialApprovalTypeAuthorizationId();
				financialApprovalTypeAuthorizationId = financialApprovalTypeAuthorizationDataId.getFinancialApprovalTypeAuthorizationId();
			}
			else {
				financialApprovalTypeAuthorizationId = financialApprovalTypeAuthorizationDataId.getFinancialApprovalTypeAuthorizationId();

				BCcFinancialApprovalTypeAuthorizationTransactionEO financialApprovalTypeAuthorizationTransactionEO;
				if (aTransactionId != null) {
					financialApprovalTypeAuthorizationTransactionEO = financeDAO.findFinancialApprovalTypeAuthorizationTransaction(
							financialApprovalTypeAuthorizationDataId.getFinancialApprovalTypeAuthorizationId(),
							aTransactionId);
					if (financialApprovalTypeAuthorizationTransactionEO != null) {
						financialApprovalTypeAuthorizationTransactionId = financialApprovalTypeAuthorizationTransactionEO.getFinancialApprovalTypeAuthorizationTransactionId();
					}
				}
			}
		}

		Set<BCcDataId> excludedFinancialApprovalAuthorizationGroupIdSet = resolveUsedFinancialApprovalAuthorizationGroups(
				aFinancialApprovalTypeId,
				aTransactionId,
				financialApprovalTypeAuthorizationId,
				financialApprovalTypeAuthorizationTransactionId);
		List<BCcFinancialApprovalAuthorizationGroupEO> financialApprovalAuthorizationGroupList =
				financeDAO.getFinancialApprovalAuthorizationGroupList(
						null,
						excludedFinancialApprovalAuthorizationGroupIdSet,
						BCnFinancialApprovalAuthorizationGroupType.USER_ROLE_DEPENDENT_GROUP,
						aAuthorizationLevel,
						null,
						null,
						null);

		List<BCiKeyValueOTO<BCcDataId, String>> keyValueList = financialApprovalAuthorizationGroupList.stream()
				.map(e -> financialApprovalTypeTOHelper.fillKeyValueOTO(
						new BCcgdKeyValueOTO<>(),
						e.getFinancialApprovalAuthorizationGroupId(),
						e.getAuthorizationGroupName()))
				.collect(Collectors.toList());
		return keyValueList;
	}

	private Set<BCcDataId> resolveUsedFinancialApprovalAuthorizationGroups(
			BCcDataId aFinancialApprovalTypeId,
			BCcDataId aTransactionId,
			BCcDataId aExcludedFinancialApprovalAuthorizationId,
			BCcDataId aExcludedFinancialApprovalAuthorizationTransactionId) {
		BCiFinanceDAO financeDAO = getDaoManager().getFinanceDAO();

		Set<BCcDataId> excludedFinancialApprovalAuthorizationGroupIdSet = new HashSet<>();
		if (aFinancialApprovalTypeId != null) {
			BCcFinancialApprovalTypeEO financialApprovalTypeEO = financeDAO.getFinancialApprovalType(aFinancialApprovalTypeId, LockMode.NONE);

			excludedFinancialApprovalAuthorizationGroupIdSet = financialApprovalTypeEO.getCurrentFinancialApprovalTypeVersion()
					.getFinancialApprovalTypeAuthorizationCollection().stream()
					.filter(e -> aExcludedFinancialApprovalAuthorizationId == null
							|| !BCsObjectUtils.objectsEqual(e.getFinancialApprovalTypeAuthorizationId(), aExcludedFinancialApprovalAuthorizationId))
					.map(e -> e.getFinancialApprovalAuthorizationGroup().getFinancialApprovalAuthorizationGroupId())
					.collect(Collectors.toSet());

		}
		if (aTransactionId != null) {
			List<BCcFinancialApprovalTypeAuthorizationTransactionEO> financialApprovalTypeAuthorizationTransactionList =
					financeDAO.getFinancialApprovalTypeAuthorizationTransactionList(aTransactionId);

			for (BCcFinancialApprovalTypeAuthorizationTransactionEO authorizationTransactionEO : financialApprovalTypeAuthorizationTransactionList) {
				if (BCsObjectUtils.objectsEqual(
						authorizationTransactionEO.getFinancialApprovalTypeAuthorizationTransactionId(),
						aExcludedFinancialApprovalAuthorizationTransactionId)) {
					continue;
				}

				if (authorizationTransactionEO.isDeleted()) {
					BCcFinancialApprovalTypeAuthorizationEO authorizationEO = authorizationTransactionEO.getFinancialApprovalTypeAuthorization();
					if (authorizationEO != null) {
						excludedFinancialApprovalAuthorizationGroupIdSet.remove(authorizationEO.getFinancialApprovalAuthorizationGroup().getFinancialApprovalAuthorizationGroupId());
					}
				}
				else {
					excludedFinancialApprovalAuthorizationGroupIdSet.add(authorizationTransactionEO.getFinancialApprovalAuthorizationGroup().getFinancialApprovalAuthorizationGroupId());
				}
			}
		}

		return excludedFinancialApprovalAuthorizationGroupIdSet;
	}

	@FunctionalInterface
	private interface BCiFinancialApprovalTypeAuthorizationPermissionLevelFunction {

		/**
		 * Resolves the "financial approval type authorization" permission level
		 *
		 * @param aSessionUser the session user
		 * @param aFinancialApprovalTypeId the identifier of the financial approval type
		 * @param aAuthorizationLevel the financial approval authorization level
		 * @return the permission level
		 */
		BCnPermissionLevel apply(
				BCiSessionUser aSessionUser,
				BCcDataId aFinancialApprovalTypeId,
				BCnFinancialApprovalAuthorizationLevel aAuthorizationLevel);
	}
}