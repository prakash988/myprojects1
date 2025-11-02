package com.bcpraha.prj.psafs.bl.core.finance;

import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalAuthorizationGroupType;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalAuthorizationLevel;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalAuthorizationState;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalDocumentOriginType;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalFieldType;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalState;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalTypeState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProfitabilityStudyState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestCarModelState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolState;
import com.bcpraha.prj.psafs.bl.common.system.BCiMarketMandantCondition;
import com.bcpraha.prj.psafs.bl.common.system.BCnDataOriginType;
import com.bcpraha.prj.psafs.bl.core.common.BCcCommonSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.common.BCcGeneralMarketMandantSecurityCondition;
import com.bcpraha.prj.psafs.bl.core.common.BCiGeneralMarketMandantSecurityCondition;
import com.bcpraha.prj.psafs.bl.core.common.BCnSecurityAccessType;
import com.bcpraha.prj.psafs.bl.core.common.BCsCommonSecurityUtils;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.core.system.BCcMarketMandantCondition;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.customer.BCiCustomerDAO;
import com.bcpraha.prj.psafs.dal.dao.finance.BCiFinanceDAO;
import com.bcpraha.prj.psafs.dal.dao.protocol.BCiProtocolDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalAuthorizationEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalAuthorizationGroupEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalAuthorizationRankingGroupEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalAuthorizationRuleEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalAuthorizationRuleMarketRestrictionEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalAuthorizationRuleVersionEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalDocumentEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalRequestAuthorizationGroupEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalRequestEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalRequestMessageDocumentEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalTypeAuthorizationEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalTypeAuthorizationTransactionEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalTypeEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalTypeVersionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProfitabilityStudyEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcPaymentTermLeadTimeTypeEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSystemConfigurationEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserRoleDefinitionEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcFinanceSecurityResolver}
 * </p>
 * <p>
 * Description: Finance Security Resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 22.04.2022 15:02
 */
@Service
public class BCcFinanceSecurityResolver extends BCcCommonSecurityResolver<BCnFinanceSecurityAction> implements BCiFinanceSecurityResolver {

	@Autowired
	private BCiFinancialApprovalCoreService financialApprovalCoreService;

	@Override
	public Class<BCnFinanceSecurityAction> getSecurityActionClass() {
		return BCnFinanceSecurityAction.class;
	}

	@Override
	public BCnPermissionLevel resolvePermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aDataId,
			BCnFinanceSecurityAction aSecurityAction) {
		if (BCnFinanceSecurityAction.VIEW_FINANCIAL_APPROVAL.equals(aSecurityAction)) {
			return resolveFinancialApprovalViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnFinanceSecurityAction.DELETE_FINANCIAL_APPROVAL.equals(aSecurityAction)) {
			return resolveFinancialApprovalDeletionPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnFinanceSecurityAction.MODIFY_FINANCIAL_APPROVAL_STATE.equals(aSecurityAction)) {
			return resolveFinancialApprovalStateModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnFinanceSecurityAction.VIEW_FINANCIAL_APPROVAL_BASE_DATA.equals(aSecurityAction)) {
			return resolveFinancialApprovalBaseDataViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnFinanceSecurityAction.MODIFY_FINANCIAL_APPROVAL_BASE_DATA.equals(aSecurityAction)) {
			return resolveFinancialApprovalBaseDataModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnFinanceSecurityAction.VIEW_FINANCIAL_APPROVAL_REQUEST_LIST.equals(aSecurityAction)) {
			return resolveFinancialApprovalRequestListViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnFinanceSecurityAction.EXPORT_FINANCIAL_APPROVAL_REQUEST_LIST.equals(aSecurityAction)) {
			return resolveFinancialApprovalRequestListExportPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnFinanceSecurityAction.VIEW_FINANCIAL_APPROVAL_AUTHORIZATION_LIST.equals(aSecurityAction)) {
			return resolveFinancialApprovalAuthorizationListViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnFinanceSecurityAction.EXPORT_FINANCIAL_APPROVAL_AUTHORIZATION_LIST.equals(aSecurityAction)) {
			return resolveFinancialApprovalAuthorizationListExportPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnFinanceSecurityAction.MODIFY_FINANCIAL_APPROVAL_AUTHORIZATION.equals(aSecurityAction)) {
			return resolveFinancialApprovalAuthorizationModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnFinanceSecurityAction.VIEW_FINANCIAL_APPROVAL_AUTHORIZATION_REQUEST.equals(aSecurityAction)) {
			return resolveFinancialApprovalAuthorizationRequestViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnFinanceSecurityAction.VIEW_FINANCIAL_APPROVAL_REQUEST.equals(aSecurityAction)) {
			return resolveFinancialApprovalRequestViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnFinanceSecurityAction.CREATE_FINANCIAL_APPROVAL_REQUEST.equals(aSecurityAction)) {
			return resolveFinancialApprovalRequestCreationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnFinanceSecurityAction.CREATE_FINANCIAL_APPROVAL_REQUEST_MESSAGE.equals(aSecurityAction)) {
			return resolveFinancialApprovalRequestMessageCreationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnFinanceSecurityAction.VIEW_FINANCIAL_APPROVAL_TYPE.equals(aSecurityAction)) {
			return resolveFinancialApprovalTypeViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnFinanceSecurityAction.MODIFY_FINANCIAL_APPROVAL_TYPE.equals(aSecurityAction)) {
			return resolveFinancialApprovalTypeModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnFinanceSecurityAction.DELETE_FINANCIAL_APPROVAL_TYPE.equals(aSecurityAction)) {
			return resolveFinancialApprovalTypeDeletionPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnFinanceSecurityAction.VIEW_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION.equals(aSecurityAction)) {
			return resolveFinancialApprovalTypeAuthorizationViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnFinanceSecurityAction.MODIFY_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION.equals(aSecurityAction)) {
			return resolveFinancialApprovalTypeAuthorizationModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnFinanceSecurityAction.DELETE_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION.equals(aSecurityAction)) {
			return resolveFinancialApprovalTypeAuthorizationDeletionPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnFinanceSecurityAction.VIEW_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_USER_LIST.equals(aSecurityAction)) {
			return resolveFinancialApprovalTypeAuthorizationUserListViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnFinanceSecurityAction.EXPORT_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_USER_LIST.equals(aSecurityAction)) {
			return resolveFinancialApprovalTypeAuthorizationUserListExportPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnFinanceSecurityAction.VIEW_FINANCIAL_APPROVAL_AUTHORIZATION_RULE.equals(aSecurityAction)) {
			return resolveFinancialApprovalAuthorizationRuleViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnFinanceSecurityAction.MODIFY_FINANCIAL_APPROVAL_AUTHORIZATION_RULE.equals(aSecurityAction)) {
			return resolveFinancialApprovalAuthorizationRuleModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnFinanceSecurityAction.DELETE_FINANCIAL_APPROVAL_AUTHORIZATION_RULE.equals(aSecurityAction)) {
			return resolveFinancialApprovalAuthorizationRuleDeletionPermissionLevel(aSessionUser, aDataId);
		}
		else {
			throw new IllegalArgumentException("Unknown security action [" + aSecurityAction + "]!");
		}
	}

	@Override
	public BCnPermissionLevel resolvePermissionLevel(BCiSessionUser aSessionUser, BCnFinanceSecurityAction aSecurityAction) {
		if (BCnFinanceSecurityAction.VIEW_FINANCIAL_APPROVAL_LIST.equals(aSecurityAction)) {
			return resolveFinancialApprovalListViewingPermissionLevel(aSessionUser);
		}
		else if (BCnFinanceSecurityAction.EXPORT_FINANCIAL_APPROVAL_LIST.equals(aSecurityAction)) {
			return resolveFinancialApprovalListExportPermissionLevel(aSessionUser);
		}
		if (BCnFinanceSecurityAction.VIEW_FINANCIAL_APPROVAL_OVERVIEW.equals(aSecurityAction)) {
			return resolveFinancialApprovalOverviewViewingPermissionLevel(aSessionUser);
		}
		else if (BCnFinanceSecurityAction.GENERATE_FINANCIAL_APPROVAL_REPORT.equals(aSecurityAction)) {
			return resolveFinancialApprovalReportGenerationPermissionLevel(aSessionUser);
		}
		else if (BCnFinanceSecurityAction.CREATE_FINANCIAL_APPROVAL_FOR_CUSTOMER.equals(aSecurityAction)) {
			return resolveFinancialApprovalCreationForCustomerPermissionLevel(aSessionUser, null);
		}
		else if (BCnFinanceSecurityAction.UPDATE_FINANCIAL_APPROVAL_AUTHORIZATIONS.equals(aSecurityAction)) {
			return resolveFinancialApprovalAuthorizationsUpdatingPermissionLevel(aSessionUser);
		}
		else if (BCnFinanceSecurityAction.VIEW_FINANCIAL_APPROVAL_AUTHORIZATION_REQUEST_SUMMARY_LIST.equals(aSecurityAction)) {
			return resolveFinancialApprovalAuthorizationRequestSummaryListViewingPermissionLevel(aSessionUser);
		}
		else if (BCnFinanceSecurityAction.VIEW_FINANCIAL_APPROVAL_AUTHORIZATION_REQUEST_LIST.equals(aSecurityAction)) {
			return resolveFinancialApprovalAuthorizationRequestListViewingPermissionLevel(aSessionUser);
		}
		else if (BCnFinanceSecurityAction.NOTIFY_FINANCIAL_APPROVAL_PENDING_AUTHORIZATIONS.equals(aSecurityAction)) {
			return resolveFinancialApprovalPendingAuthorizationsNotificationPermissionLevel(aSessionUser);
		}
		else if (BCnFinanceSecurityAction.VIEW_FINANCIAL_APPROVAL_TYPE_LIST.equals(aSecurityAction)) {
			return resolveFinancialApprovalTypeListViewingPermissionLevel(aSessionUser);
		}
		else if (BCnFinanceSecurityAction.EXPORT_FINANCIAL_APPROVAL_TYPE_LIST.equals(aSecurityAction)) {
			return resolveFinancialApprovalTypeListExportPermissionLevel(aSessionUser);
		}
		else if (BCnFinanceSecurityAction.VIEW_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_LIST.equals(aSecurityAction)) {
			return resolveFinancialApprovalAuthorizationRuleListViewingPermissionLevel(aSessionUser);
		}
		else if (BCnFinanceSecurityAction.EXPORT_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_LIST.equals(aSecurityAction)) {
			return resolveFinancialApprovalAuthorizationRuleListExportPermissionLevel(aSessionUser);
		}
		else if (BCnFinanceSecurityAction.CREATE_FINANCIAL_APPROVAL_AUTHORIZATION_RULE.equals(aSecurityAction)) {
			return resolveFinancialApprovalAuthorizationRuleCreationPermissionLevel(aSessionUser);
		}
		else {
			throw new IllegalArgumentException("Unknown security action [" + aSecurityAction + "]!");
		}
	}

	@Override
	public BCnPermissionLevel resolveFinancialApprovalListViewingPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnFinanceSecurityAction.VIEW_FINANCIAL_APPROVAL_LIST);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveFinancialApprovalListExportPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnFinanceSecurityAction.EXPORT_FINANCIAL_APPROVAL_LIST);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveFinancialApprovalOverviewViewingPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnFinanceSecurityAction.VIEW_FINANCIAL_APPROVAL_OVERVIEW);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveFinancialApprovalReportGenerationPermissionLevel(BCiSessionUser aSessionUser) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnFinanceSecurityAction.GENERATE_FINANCIAL_APPROVAL_REPORT);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveFinancialApprovalViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aFinancialApprovalId) {

		BCnPermissionLevel permissionLevel = resolveFinancialApprovalPermission(
				aSessionUser,
				BCnFinanceSecurityAction.VIEW_FINANCIAL_APPROVAL,
				aFinancialApprovalId,
				null,
				null,
				null,
				false,
				false,
				null,
				false);

		return permissionLevel;

	}

	@Override
	public BCnPermissionLevel resolveFinancialApprovalCreationForCustomerPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnFinanceSecurityAction.CREATE_FINANCIAL_APPROVAL_FOR_CUSTOMER);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
		BCcMarketEO marketEO;
		if (aCustomerId != null) {
			BCcCustomerEO customerEO = resolveCustomer(aCustomerId);
			permissionLevel = validateCustomerAccess(aSessionUser, customerEO, false);

			marketEO = customerEO.getMarket();
		}
		else {
			marketEO = systemDAO.getMarket(aSessionUser.getCurrentMarketId());
		}

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		Map<BCcDataId, Set<BCcDataId>> currentMarketMandantRestrictionMap = aSessionUser.getCurrentMarketMandantRestrictionMap();
		Set<BCcDataId> mandantIdSet = currentMarketMandantRestrictionMap.get(marketEO.getMarketId());
		boolean validMarketMandantExist = marketEO.getMarketMandantCollection().stream()
				.filter(e -> {
					if (mandantIdSet == null || mandantIdSet.contains(e.getMandantId())) {
						return true;
					}
					return false;
				}).map(e -> systemDAO.getSystemConfiguration(e.getMarketMandantId()))
				.anyMatch(e -> !e.isProtocolManagementSupported() && e.isFinancialApprovalSupported());

		if (!validMarketMandantExist) {
			permissionLevel = BCnPermissionLevel.HIDDEN;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveFinancialApprovalCreationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolId,
			BCcDataId aProtocolRequestId,
			BCcDataId aProfitabilityStudyId) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnFinanceSecurityAction.CREATE_FINANCIAL_APPROVAL);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcProtocolEO protocolEO;
		BCcProtocolRequestEO protocolRequestEO;
		BCcProfitabilityStudyEO profitabilityStudyEO;
		if (aProfitabilityStudyId != null) {
			profitabilityStudyEO = resolveProfitabilityStudy(aProfitabilityStudyId);
			protocolEO = profitabilityStudyEO.getProtocol();
			protocolRequestEO = profitabilityStudyEO.getProtocolRequest();

			if (!BCnProfitabilityStudyState.VALIDATED.equals(profitabilityStudyEO.getState())) {
				profitabilityStudyEO = null;
			}
		}
		else if (aProtocolRequestId != null) {
			protocolRequestEO = resolveProtocolRequest(aProtocolRequestId);
			protocolEO = protocolRequestEO.getProtocol();

			profitabilityStudyEO = null;
		}
		else if (aProtocolId != null) {
			protocolEO = resolveProtocol(aProtocolId);
			protocolRequestEO = null;

			profitabilityStudyEO = null;
		}
		else {
			return BCnPermissionLevel.HIDDEN;
		}

		BCcSystemConfigurationEO systemConfigurationEO = systemDAO.getSystemConfiguration(protocolEO.getMarketMandantId());
		if (!systemConfigurationEO.isFinancialApprovalSupported()) {
			return BCnPermissionLevel.HIDDEN;
		}

		if (profitabilityStudyEO == null) {

			if (systemConfigurationEO.isProfitabilityStudyMandatoryForFinancialApproval() && !protocolEO.isConfidential()) {
				return BCnPermissionLevel.HIDDEN;
			}
		}

		if (profitabilityStudyEO != null) {
			boolean financialApprovalExist = profitabilityStudyEO.getFinancialApprovalCollection().stream()
					.map(BCcFinancialApprovalEO::getFinancialApprovalState)
					.anyMatch(e -> !BCnFinancialApprovalState.CANCELED.equals(e));
			if (financialApprovalExist) {
				return BCnPermissionLevel.HIDDEN;
			}
		}
		BCcFinancialApprovalEO currentFinancialApprovalEO =
				protocolRequestEO != null ? protocolRequestEO.getCurrentFinancialApproval() : protocolEO.getCurrentFinancialApproval();
		if (currentFinancialApprovalEO != null
				&& !BCnFinancialApprovalState.CANCELED.equals(currentFinancialApprovalEO.getFinancialApprovalState())) {
			return BCnPermissionLevel.HIDDEN;
		}

		if (protocolRequestEO != null) {
			permissionLevel = validateProtocolRequestAccess(aSessionUser, protocolRequestEO, true);
			if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
				return permissionLevel;
			}

			BCnProtocolRequestState protocolRequestState = protocolRequestEO.getProtocolRequestState();
			if (!BCnProtocolRequestState.CREATED.equals(protocolRequestState)
					&& !BCnProtocolRequestState.WAITING.equals(protocolRequestState)
					&& !BCnProtocolRequestState.WAITING_FOR_FINANCE.equals(protocolRequestState)
					&& !BCnProtocolRequestState.APPROVED_BY_FINANCE.equals(protocolRequestState)
					&& !BCnProtocolRequestState.DENIED_BY_FINANCE.equals(protocolRequestState)) {
				permissionLevel = BCnPermissionLevel.DISABLED;
			}

			List<BCcProtocolRequestCarModelEO> protocolRequestCarModelList = protocolDAO.getProtocolRequestCarModelList(
					aProtocolRequestId,
					BCnProtocolRequestCarModelState.PENDING,
					null);
			if (!protocolRequestCarModelList.isEmpty()) {
				permissionLevel = BCnPermissionLevel.DISABLED;
			}
		}
		else {
			permissionLevel = validateProtocolAccess(aSessionUser, protocolEO, true);
			if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
				return permissionLevel;
			}

			BCnProtocolState protocolState = protocolEO.getProtocolState();
			if (!BCnProtocolState.CREATING.equals(protocolState)
					&& !BCnProtocolState.WAITING_FOR_FINANCE.equals(protocolState)
					&& !BCnProtocolState.APPROVED_BY_FINANCE.equals(protocolState)
					&& !BCnProtocolState.DENIED_BY_FINANCE.equals(protocolState)
					&& !BCnProtocolState.IN_PROCESS.equals(protocolState)) {
				return BCnPermissionLevel.DISABLED;
			}
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveFinancialApprovalDeletionPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aFinancialApprovalId) {

		BCnPermissionLevel permissionLevel = resolveFinancialApprovalPermission(
				aSessionUser,
				BCnFinanceSecurityAction.DELETE_FINANCIAL_APPROVAL,
				aFinancialApprovalId,
				null,
				null,
				Set.of(BCnFinancialApprovalState.IN_PROCESS),
				false,
				false,
				null,
				true);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveFinancialApprovalStateModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aFinancialApprovalId) {

		BCnPermissionLevel permissionLevel = resolveFinancialApprovalPermission(
				aSessionUser,
				BCnFinanceSecurityAction.MODIFY_FINANCIAL_APPROVAL_STATE,
				aFinancialApprovalId,
				null,
				null,
				Set.of(BCnFinancialApprovalState.IN_PROCESS, BCnFinancialApprovalState.RUNNING, BCnFinancialApprovalState.APPROVED),
				false,
				false,
				null,
				true);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveFinancialApprovalBaseDataViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aFinancialApprovalId) {

		BCnPermissionLevel permissionLevel = resolveFinancialApprovalPermission(
				aSessionUser,
				BCnFinanceSecurityAction.VIEW_FINANCIAL_APPROVAL_BASE_DATA,
				aFinancialApprovalId,
				null,
				null,
				null,
				false,
				false,
				null,
				false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveFinancialApprovalBaseDataModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aFinancialApprovalId) {

		BCnPermissionLevel permissionLevel = resolveFinancialApprovalPermission(
				aSessionUser,
				BCnFinanceSecurityAction.MODIFY_FINANCIAL_APPROVAL_BASE_DATA,
				aFinancialApprovalId,
				null,
				null,
				Set.of(BCnFinancialApprovalState.IN_PROCESS),
				false,
				false,
				null,
				true);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveFinancialApprovalMarketFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aFinancialApprovalId) {
		BCnPermissionLevel permissionLevel = resolveGeneralMarketFieldPermissionLevel(aSessionUser, aFinancialApprovalId);
		return BCnPermissionLevel.ENABLED.equals(permissionLevel) ? BCnPermissionLevel.DISABLED : permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveFinancialApprovalMandantFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			BCcDataId aProtocolRequestId,
			BCcDataId aProfitabilityStudyId,
			BCcDataId aFinancialApprovalId) {

		BCnPermissionLevel permissionLevel = resolveFinancialApprovalFieldsPermissionLevel(
				aSessionUser,
				aCustomerId,
				aProtocolId,
				aProtocolRequestId,
				aProfitabilityStudyId,
				aFinancialApprovalId,
				true,
				null,
				false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveFinancialApprovalProfitabilityStudyCodeFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			BCcDataId aProtocolRequestId,
			BCcDataId aProfitabilityStudyId,
			BCcDataId aFinancialApprovalId) {

		BCnPermissionLevel permissionLevel = resolveFinancialApprovalFieldsPermissionLevel(
				aSessionUser,
				aCustomerId,
				aProtocolId, aProtocolRequestId, aProfitabilityStudyId,
				aFinancialApprovalId,
				true,
				BCiFinancialApprovalData::getProfitabilityStudyCode,
				false);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveFinancialApprovalIsConfidentialFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			BCcDataId aProtocolRequestId,
			BCcDataId aProfitabilityStudyId,
			BCcDataId aFinancialApprovalId) {

		BCnPermissionLevel permissionLevel = resolveFinancialApprovalFieldsPermissionLevel(
				aSessionUser,
				aCustomerId,
				aProtocolId,
				aProtocolRequestId,
				aProfitabilityStudyId,
				aFinancialApprovalId,
				true,
				BCiFinancialApprovalData::getProtocolId,
				false);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		if (!aSessionUser.isCurrentConfidentialDataAccessible()) {
			return BCnPermissionLevel.DISABLED;
		}

		return permissionLevel;

	}

	@Override
	public BCnPermissionLevel resolveFinancialApprovalTotalCarCountFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			BCcDataId aProtocolRequestId,
			BCcDataId aProfitabilityStudyId,
			BCcDataId aFinancialApprovalId) {

		BCnPermissionLevel permissionLevel = resolveFinancialApprovalFieldsPermissionLevel(
				aSessionUser,
				aCustomerId,
				aProtocolId,
				aProtocolRequestId,
				aProfitabilityStudyId,
				aFinancialApprovalId,
				true,
				BCiFinancialApprovalData::getTotalCarCount,
				BCnFinancialApprovalFieldType.TOTAL_CAR_COUNT.isFieldNullable());
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveFinancialApprovalRequestedTotalCarCountFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			BCcDataId aProtocolRequestId,
			BCcDataId aProfitabilityStudyId,
			BCcDataId aFinancialApprovalId) {

		BCnPermissionLevel permissionLevel = resolveFinancialApprovalFieldsPermissionLevel(
				aSessionUser,
				aCustomerId,
				aProtocolId,
				aProtocolRequestId,
				aProfitabilityStudyId,
				aFinancialApprovalId,
				false,
				null,
				null);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveFinancialApprovalIceCarCountFieldPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aCustomerId, BCcDataId aProtocolId,
			BCcDataId aProtocolRequestId, BCcDataId aProfitabilityStudyId, BCcDataId aFinancialApprovalId) {

		BCnPermissionLevel permissionLevel = resolveFinancialApprovalFieldsPermissionLevel(
				aSessionUser,
				aCustomerId,
				aProtocolId, aProtocolRequestId, aProfitabilityStudyId,
				aFinancialApprovalId,
				false,
				BCiFinancialApprovalData::getIceCarCount,
				BCnFinancialApprovalFieldType.ICE_CAR_COUNT.isFieldNullable()
		);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveFinancialApprovalBevFieldPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aCustomerId, BCcDataId aProtocolId,
			BCcDataId aProtocolRequestId, BCcDataId aProfitabilityStudyId, BCcDataId aFinancialApprovalId) {

		BCnPermissionLevel permissionLevel = resolveFinancialApprovalFieldsPermissionLevel(
				aSessionUser,
				aCustomerId,
				aProtocolId, aProtocolRequestId, aProfitabilityStudyId,
				aFinancialApprovalId,
				false,
				BCiFinancialApprovalData::getBevPercentage,
				BCnFinancialApprovalFieldType.BEV_PERCENTAGE.isFieldNullable()
		);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveFinancialApprovalPhevFieldPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aCustomerId, BCcDataId aProtocolId,
			BCcDataId aProtocolRequestId, BCcDataId aProfitabilityStudyId, BCcDataId aFinancialApprovalId) {

		BCnPermissionLevel permissionLevel = resolveFinancialApprovalFieldsPermissionLevel(
				aSessionUser,
				aCustomerId,
				aProtocolId, aProtocolRequestId, aProfitabilityStudyId,
				aFinancialApprovalId,
				false,
				BCiFinancialApprovalData::getPhevPercentage,
				BCnFinancialApprovalFieldType.PHEV_PERCENTAGE.isFieldNullable()
		);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveFinancialApprovalGrossProfitPerCarFieldPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aCustomerId, BCcDataId aProtocolId,
			BCcDataId aProtocolRequestId, BCcDataId aProfitabilityStudyId, BCcDataId aFinancialApprovalId) {

		BCnPermissionLevel permissionLevel = resolveFinancialApprovalFieldsPermissionLevel(
				aSessionUser,
				aCustomerId,
				aProtocolId, aProtocolRequestId, aProfitabilityStudyId,
				aFinancialApprovalId,
				true,
				BCiFinancialApprovalData::getGrossProfitPerCar,
				BCnFinancialApprovalFieldType.GROSS_PROFIT_PER_CAR.isFieldNullable()
		);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveFinancialApprovalGrossProfitRatioFieldPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aCustomerId, BCcDataId aProtocolId,
			BCcDataId aProtocolRequestId, BCcDataId aProfitabilityStudyId, BCcDataId aFinancialApprovalId) {

		BCnPermissionLevel permissionLevel = resolveFinancialApprovalFieldsPermissionLevel(
				aSessionUser,
				aCustomerId,
				aProtocolId, aProtocolRequestId, aProfitabilityStudyId,
				aFinancialApprovalId,
				true,
				BCiFinancialApprovalData::getGrossProfitRatio,
				BCnFinancialApprovalFieldType.GROSS_PROFIT_RATIO.isFieldNullable()
		);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveFinancialApprovalGrossProfitGapFieldPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aCustomerId, BCcDataId aProtocolId,
			BCcDataId aProtocolRequestId, BCcDataId aProfitabilityStudyId, BCcDataId aFinancialApprovalId) {

		BCnPermissionLevel permissionLevel = resolveFinancialApprovalFieldsPermissionLevel(
				aSessionUser,
				aCustomerId,
				aProtocolId, aProtocolRequestId, aProfitabilityStudyId,
				aFinancialApprovalId,
				true,
				BCiFinancialApprovalData::getGrossProfitGap,
				BCnFinancialApprovalFieldType.GROSS_PROFIT_GAP.isFieldNullable()
		);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveFinancialApprovalExchangeRateFieldPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aCustomerId, BCcDataId aProtocolId,
			BCcDataId aProtocolRequestId, BCcDataId aProfitabilityStudyId, BCcDataId aFinancialApprovalId) {
		BCnPermissionLevel permissionLevel = resolveFinancialApprovalFieldsPermissionLevel(
				aSessionUser,
				aCustomerId,
				aProtocolId, aProtocolRequestId, aProfitabilityStudyId,
				aFinancialApprovalId,
				true,
				BCiFinancialApprovalData::getExchangeRate,
				BCnFinancialApprovalFieldType.EXCHANGE_RATE.isFieldNullable()
		);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveFinancialApprovalCustomerCategoryFieldPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aCustomerId, BCcDataId aProtocolId,
			BCcDataId aProtocolRequestId, BCcDataId aProfitabilityStudyId, BCcDataId aFinancialApprovalId) {

		BCnPermissionLevel permissionLevel = resolveFinancialApprovalFieldsPermissionLevel(
				aSessionUser,
				aCustomerId,
				aProtocolId, aProtocolRequestId, aProfitabilityStudyId,
				aFinancialApprovalId,
				true,
				BCiFinancialApprovalData::getCustomerCategoryId,
				BCnFinancialApprovalFieldType.FINANCIAL_APPROVAL_CUSTOMER_CATEGORY.isFieldNullable()
		);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveFinancialApprovalSalesTypeFieldPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aCustomerId, BCcDataId aProtocolId,
			BCcDataId aProtocolRequestId, BCcDataId aProfitabilityStudyId, BCcDataId aFinancialApprovalId) {

		BCnPermissionLevel permissionLevel = resolveFinancialApprovalFieldsPermissionLevel(
				aSessionUser,
				aCustomerId,
				aProtocolId, aProtocolRequestId, aProfitabilityStudyId,
				aFinancialApprovalId,
				true,
				BCiFinancialApprovalData::getSalesType,
				BCnFinancialApprovalFieldType.SALES_TYPE.isFieldNullable()
		);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveFinancialApprovalFinancingTypeFieldPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aCustomerId, BCcDataId aProtocolId,
			BCcDataId aProtocolRequestId, BCcDataId aProfitabilityStudyId, BCcDataId aFinancialApprovalId) {

		BCnPermissionLevel permissionLevel = resolveFinancialApprovalFieldsPermissionLevel(
				aSessionUser,
				aCustomerId,
				aProtocolId, aProtocolRequestId, aProfitabilityStudyId,
				aFinancialApprovalId,
				true,
				BCiFinancialApprovalData::getFinancingType,
				BCnFinancialApprovalFieldType.FINANCING_TYPE.isFieldNullable()
		);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveFinancialApprovalAdditionalF2mMarginFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			BCcDataId aProtocolRequestId,
			BCcDataId aProfitabilityStudyId,
			BCcDataId aFinancialApprovalId) {

		BCnPermissionLevel permissionLevel = resolveFinancialApprovalFieldsPermissionLevel(
				aSessionUser,
				aCustomerId,
				aProtocolId, aProtocolRequestId, aProfitabilityStudyId,
				aFinancialApprovalId,
				false,
				null,
				null
		);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveFinancialApprovalBuybackTypeFieldPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aCustomerId, BCcDataId aProtocolId,
			BCcDataId aProtocolRequestId, BCcDataId aProfitabilityStudyId, BCcDataId aFinancialApprovalId) {

		BCnPermissionLevel permissionLevel = resolveFinancialApprovalFieldsPermissionLevel(
				aSessionUser,
				aCustomerId,
				aProtocolId, aProtocolRequestId, aProfitabilityStudyId,
				aFinancialApprovalId,
				true,
				BCiFinancialApprovalData::getBuybackType,
				BCnFinancialApprovalFieldType.BUYBACK_TYPE.isFieldNullable()
		);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveFinancialApprovalAverageMonthlyHoldingCostFieldPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aCustomerId, BCcDataId aProtocolId,
			BCcDataId aProtocolRequestId, BCcDataId aProfitabilityStudyId, BCcDataId aFinancialApprovalId) {

		BCnPermissionLevel permissionLevel = resolveFinancialApprovalFieldsPermissionLevel(
				aSessionUser,
				aCustomerId,
				aProtocolId, aProtocolRequestId, aProfitabilityStudyId,
				aFinancialApprovalId,
				false,
				null,
				null);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveFinancialApprovalEnvisagedReturnFieldPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aCustomerId, BCcDataId aProtocolId,
			BCcDataId aProtocolRequestId, BCcDataId aProfitabilityStudyId, BCcDataId aFinancialApprovalId) {

		BCnPermissionLevel permissionLevel = resolveFinancialApprovalFieldsPermissionLevel(
				aSessionUser,
				aCustomerId,
				aProtocolId, aProtocolRequestId, aProfitabilityStudyId,
				aFinancialApprovalId,
				false,
				null,
				null);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveFinancialApprovalMaximalMileageFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			BCcDataId aProtocolRequestId,
			BCcDataId aProfitabilityStudyId,
			BCcDataId aFinancialApprovalId) {

		BCnPermissionLevel permissionLevel = resolveFinancialApprovalFieldsPermissionLevel(
				aSessionUser,
				aCustomerId,
				aProtocolId, aProtocolRequestId, aProfitabilityStudyId,
				aFinancialApprovalId,
				false,
				null,
				null);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveFinancialApprovalMinimalRetentionInMonthsFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			BCcDataId aProtocolRequestId,
			BCcDataId aProfitabilityStudyId,
			BCcDataId aFinancialApprovalId) {

		BCnPermissionLevel permissionLevel = resolveFinancialApprovalFieldsPermissionLevel(
				aSessionUser,
				aCustomerId,
				aProtocolId,
				aProtocolRequestId,
				aProfitabilityStudyId,
				aFinancialApprovalId,
				false,
				null,
				null);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveFinancialApprovalIsPaymentTermsFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			BCcDataId aProtocolRequestId,
			BCcDataId aProfitabilityStudyId,
			BCcDataId aFinancialApprovalId) {

		BCnPermissionLevel permissionLevel = resolveFinancialApprovalFieldsPermissionLevel(
				aSessionUser,
				aCustomerId,
				aProtocolId,
				aProtocolRequestId,
				aProfitabilityStudyId,
				aFinancialApprovalId,
				false,
				null,
				null);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveFinancialApprovalPaymentTermLeadTimeTypeFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			BCcDataId aProtocolRequestId,
			BCcDataId aProfitabilityStudyId,
			BCcDataId aFinancialApprovalId) {

		BCnPermissionLevel permissionLevel = resolveFinancialApprovalPaymentTermFieldPermission(
				aSessionUser,
				aCustomerId,
				aProtocolId,
				aProtocolRequestId,
				aProfitabilityStudyId,
				aFinancialApprovalId,
				true,
				null,
				null,
				true);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveFinancialApprovalPaymentTermLeadTimeFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			BCcDataId aProtocolRequestId,
			BCcDataId aProfitabilityStudyId,
			BCcDataId aFinancialApprovalId) {

		BCnPermissionLevel permissionLevel = resolveFinancialApprovalPaymentTermFieldPermission(
				aSessionUser,
				aCustomerId,
				aProtocolId,
				aProtocolRequestId,
				aProfitabilityStudyId,
				aFinancialApprovalId,
				null,
				true,
				null,
				true);
		return permissionLevel;

	}

	@Override
	public BCnPermissionLevel resolveFinancialApprovalPaymentTermLeadTimeTypeNameFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			BCcDataId aProtocolRequestId,
			BCcDataId aProfitabilityStudyId,
			BCcDataId aFinancialApprovalId) {

		BCnPermissionLevel permissionLevel = resolveFinancialApprovalPaymentTermFieldPermission(
				aSessionUser,
				aCustomerId,
				aProtocolId,
				aProtocolRequestId,
				aProfitabilityStudyId,
				aFinancialApprovalId,
				false,
				null,
				null,
				false);
		return permissionLevel;

	}

	@Override
	public BCnPermissionLevel resolveFinancialApprovalPaymentTermLeadTimeInDaysFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			BCcDataId aProtocolRequestId,
			BCcDataId aProfitabilityStudyId,
			BCcDataId aFinancialApprovalId) {

		BCnPermissionLevel permissionLevel = resolveFinancialApprovalPaymentTermFieldPermission(
				aSessionUser,
				aCustomerId,
				aProtocolId,
				aProtocolRequestId,
				aProfitabilityStudyId,
				aFinancialApprovalId,
				null,
				false,
				false,
				false);
		return permissionLevel;

	}

	private BCnPermissionLevel resolveFinancialApprovalPaymentTermFieldPermission(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			BCcDataId aProtocolRequestId,
			BCcDataId aProfitabilityStudyId,
			BCcDataId aFinancialApprovalId,
			Boolean aIsPaymentTermLeadTimeTypeReference,
			Boolean aIsPaymentTermLeadTimeReference,
			Boolean aIsDefaultPaymentTermType,
			boolean aIsReadOnly) {

		if (aIsPaymentTermLeadTimeTypeReference != null || aIsPaymentTermLeadTimeReference != null || aIsDefaultPaymentTermType != null) {
			BCcDataId paymentTermLeadTimeId = null;
			BCcDataId paymentTermLeadTimeTypeId = null;
			if (aFinancialApprovalId != null) {
				BCcFinancialApprovalEO financialApprovalEO = resolveFinancialApproval(aFinancialApprovalId);
				if (financialApprovalEO.getPaymentTermLeadTimeType() != null) {
					paymentTermLeadTimeTypeId = financialApprovalEO.getPaymentTermLeadTimeType().getPaymentTermLeadTimeTypeId();
				}
				if (financialApprovalEO.getPaymentTermLeadTime() != null) {
					paymentTermLeadTimeId = financialApprovalEO.getPaymentTermLeadTime().getPaymentTermLeadTimeId();
				}
			}
			else {
				BCiFinancialApprovalData financialApprovalData = resolveFinancialApprovalData(
						aCustomerId,
						aProtocolId,
						aProtocolRequestId,
						aProfitabilityStudyId,
						null);
				paymentTermLeadTimeTypeId = financialApprovalData.getPaymentTermLeadTimeTypeId();
				paymentTermLeadTimeId = financialApprovalData.getPaymentTermLeadTimeId();
			}
			if (aIsPaymentTermLeadTimeTypeReference != null && aIsPaymentTermLeadTimeTypeReference.equals(paymentTermLeadTimeTypeId == null)) {
				return BCnPermissionLevel.HIDDEN;
			}
			if (aIsPaymentTermLeadTimeReference != null && aIsPaymentTermLeadTimeReference.equals(paymentTermLeadTimeId == null)) {
				return BCnPermissionLevel.HIDDEN;
			}
			if (aIsDefaultPaymentTermType != null) {
				BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
				BCcPaymentTermLeadTimeTypeEO paymentTermLeadTimeTypeEO =
						paymentTermLeadTimeTypeId == null ? null : systemDAO.getPaymentTermLeadTimeType(paymentTermLeadTimeTypeId, LockMode.NONE);

				if (aIsDefaultPaymentTermType && (paymentTermLeadTimeTypeEO == null || !paymentTermLeadTimeTypeEO.isDefault())) {
					return BCnPermissionLevel.DISABLED;
				}
				if (!aIsDefaultPaymentTermType && (paymentTermLeadTimeTypeEO != null && paymentTermLeadTimeTypeEO.isDefault())) {
					return BCnPermissionLevel.DISABLED;
				}
			}

		}

		if (aIsReadOnly) {
			return BCnPermissionLevel.DISABLED;
		}

		BCnPermissionLevel permissionLevel = resolveFinancialApprovalFieldsPermissionLevel(
				aSessionUser,
				aCustomerId,
				aProtocolId,
				aProtocolRequestId,
				aProfitabilityStudyId,
				aFinancialApprovalId,
				false,
				null,
				null);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveFinancialApprovalDocumentModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			BCcDataId aProtocolRequestId,
			BCcDataId aProfitabilityStudyId,
			BCcDataId aFinancialApprovalId,
			BCcDataId aFinancialApprovalDocumentId,
			BCcDataId aDocumentId) {

		BCnPermissionLevel permissionLevel = resolveFinancialApprovalFieldsPermissionLevel(
				aSessionUser,
				aCustomerId,
				aProtocolId,
				aProtocolRequestId,
				aProfitabilityStudyId,
				aFinancialApprovalId,
				false,
				null,
				null);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return BCnPermissionLevel.DISABLED;
		}

		if (aFinancialApprovalDocumentId != null) {
			BCcFinancialApprovalDocumentEO financialApprovalDocumentEO = resolveFinancialApprovalDocument(aFinancialApprovalDocumentId);
			return BCnFinancialApprovalDocumentOriginType.USER.equals(financialApprovalDocumentEO.getOriginType())
					? BCnPermissionLevel.ENABLED
					: BCnPermissionLevel.DISABLED;
		}
		else {
			BCiFinancialApprovalData defaultFinancialApprovalData = resolveFinancialApprovalData(
					aCustomerId,
					aProtocolId,
					aProtocolRequestId,
					aProfitabilityStudyId,
					aFinancialApprovalId);

			return Objects.equals(defaultFinancialApprovalData.getDealSheetDocumentId(), aDocumentId)
					? BCnPermissionLevel.DISABLED
					: BCnPermissionLevel.ENABLED;
		}

	}

	@Override
	public BCnPermissionLevel resolveFinancialApprovalDocumentDownloadingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aFinancialApprovalDocumentId) {

		BCcFinancialApprovalDocumentEO financialApprovalDocumentEO = resolveFinancialApprovalDocument(aFinancialApprovalDocumentId);

		BCnPermissionLevel permissionLevel = resolveFinancialApprovalPermission(
				aSessionUser,
				BCnFinanceSecurityAction.DOWNLOAD_FINANCIAL_APPROVAL_DOCUMENT,
				financialApprovalDocumentEO.getFinancialApproval().getFinancialApprovalId(),
				null,
				null,
				null,
				false,
				false,
				null,
				false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveFinancialApprovalPropertiesFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			BCcDataId aProtocolRequestId,
			BCcDataId aProfitabilityStudyId,
			BCcDataId aFinancialApprovalId) {

		if (aFinancialApprovalId != null) {
			BCcFinancialApprovalEO financialApprovalEO = resolveFinancialApproval(aFinancialApprovalId);
			if (!financialApprovalEO.getOriginType().isMigration()) {
				return BCnPermissionLevel.HIDDEN;
			}
		}
		else {
			return BCnPermissionLevel.HIDDEN;
		}

		BCnPermissionLevel permissionLevel = resolveFinancialApprovalFieldsPermissionLevel(
				aSessionUser,
				aCustomerId,
				aProtocolId,
				aProtocolRequestId,
				aProfitabilityStudyId,
				aFinancialApprovalId,
				false,
				null,
				false);

		if (BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return BCnPermissionLevel.DISABLED;
		}

		return permissionLevel;
	}

	private BCnPermissionLevel resolveFinancialApprovalFieldsPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			BCcDataId aProtocolRequestId,
			BCcDataId aProfitabilityStudyId,
			BCcDataId aFinancialApprovalId,
			boolean aIsReferenceField,
			Function<BCiFinancialApprovalData, Object> aValueResolver,
			/* HPTASK simon.kohout 30.11.2022 16:33 can not be read from metadata (DataOrigin change...) */
			Boolean aIsFieldNullable) {

		BCnPermissionLevel permissionLevel;
		if (aFinancialApprovalId != null) {
			permissionLevel = resolveFinancialApprovalBaseDataModificationPermissionLevel(aSessionUser, aFinancialApprovalId);
		}
		else if (aProtocolId != null || aProtocolRequestId != null || aProfitabilityStudyId != null) {
			permissionLevel = resolveFinancialApprovalCreationPermissionLevel(
					aSessionUser,
					aProtocolId,
					aProtocolRequestId,
					aProfitabilityStudyId);
		}
		else if (aCustomerId != null) {
			permissionLevel = resolveFinancialApprovalCreationForCustomerPermissionLevel(aSessionUser, aCustomerId);
		}
		else {
			throw new IllegalArgumentException("Missing context id!");
		}

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return BCnPermissionLevel.DISABLED;
		}

		if (aIsReferenceField) {

			if (aProtocolId != null || aProtocolRequestId != null || aProfitabilityStudyId != null || aFinancialApprovalId != null) {
				if (Boolean.FALSE.equals(aIsFieldNullable) && aValueResolver != null) {

					BCiFinancialApprovalData defaultFinancialApprovalData = resolveFinancialApprovalData(
							aCustomerId, aProtocolId, aProtocolRequestId, aProfitabilityStudyId, aFinancialApprovalId);
					Object value = aValueResolver.apply(defaultFinancialApprovalData);
					if (value != null) {
						return BCnPermissionLevel.DISABLED;
					}
				}
				else {
					return BCnPermissionLevel.DISABLED;
				}
			}
		}

		return permissionLevel;
	}

	private BCiFinancialApprovalData resolveFinancialApprovalData(
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			BCcDataId aProtocolRequestId,
			BCcDataId aProfitabilityStudyId,
			BCcDataId aFinancialApprovalId) {

		if (aFinancialApprovalId == null) {
			return financialApprovalCoreService.resolveFinancialApprovalDefaultData(
					aCustomerId,
					null,
					aProtocolId,
					aProtocolRequestId,
					aProfitabilityStudyId);
		}
		else {
			BCcFinancialApprovalEO financialApprovalEO = resolveFinancialApproval(aFinancialApprovalId);
			return financialApprovalCoreService.resolveFinancialApprovalDefaultData(
					financialApprovalEO.getCustomer().getCustomerId(),
					financialApprovalEO.getMandantId(),
					financialApprovalEO.getProtocol() != null ? financialApprovalEO.getProtocol().getProtocolId() : null,
					financialApprovalEO.getProtocolRequest() != null ? financialApprovalEO.getProtocolRequest().getProtocolRequestId() : null,
					financialApprovalEO.getProfitabilityStudy() != null
							? financialApprovalEO.getProfitabilityStudy().getProfitabilityStudyId()
							: null);
		}
	}

	@Override
	public BCiFinancialApprovalSecurityCondition resolveFinancialApprovalSecurityCondition(
			BCiSessionUser aSessionUser,
			Boolean aIsProtocolManagementSupported,
			boolean aWriteableAccess) {

		BCiGeneralMarketMandantSecurityCondition generalMarketMandantSecurityCondition = resolveGeneralMarketMandantSecurityCondition(
				aSessionUser,
				aIsProtocolManagementSupported,
				true,
				null,
				true,
				aWriteableAccess);

		List<BCcDataId> financialApprovalAuthorizationGroupIdList = BCsCommonSecurityUtils.resolveAvailableFinancialApprovalAuthorizationGroupIdList(
				aSessionUser,
				getDaoManager(),
				aWriteableAccess);

		return new BCcFinancialApprovalSecurityCondition(
				generalMarketMandantSecurityCondition.getMarketMandantCondition(),
				BCsCommonSecurityUtils.resolveIsConfidentialCondition(aSessionUser),
				financialApprovalAuthorizationGroupIdList);
	}

	@Override
	public BCiFinancialApprovalFieldSecurityCondition resolveFinancialApprovalFieldSecurityCondition(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			BCcDataId aProtocolRequestId,
			BCcDataId aProfitabilityStudyId,
			BCcDataId aFinancialApprovalId) {

		Map<BCnFinancialApprovalFieldType, Boolean> nullableFieldMetadataMap = Map.ofEntries(
				new AbstractMap.SimpleEntry<>(
						BCnFinancialApprovalFieldType.FINANCIAL_APPROVAL_STATE,
						BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.FINANCIAL_APPROVAL_STATE_NULLABLE),
				new AbstractMap.SimpleEntry<>(
						BCnFinancialApprovalFieldType.RESPONSIBLE_USER,
						BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.RESPONSIBLE_USER_ID_NULLABLE),
				new AbstractMap.SimpleEntry<>(
						BCnFinancialApprovalFieldType.TOTAL_CAR_COUNT,
						BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.TOTAL_CAR_COUNT_NULLABLE),
				new AbstractMap.SimpleEntry<>(
						BCnFinancialApprovalFieldType.REQUESTED_TOTAL_CAR_COUNT,
						BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.REQUESTED_TOTAL_CAR_COUNT_NULLABLE),
				new AbstractMap.SimpleEntry<>(
						BCnFinancialApprovalFieldType.ICE_CAR_COUNT,
						BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.ICE_CAR_COUNT_NULLABLE),
				new AbstractMap.SimpleEntry<>(
						BCnFinancialApprovalFieldType.BEV_PERCENTAGE,
						BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.BEV_PERCENTAGE_NULLABLE),
				new AbstractMap.SimpleEntry<>(
						BCnFinancialApprovalFieldType.PHEV_PERCENTAGE,
						BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.PHEV_PERCENTAGE_NULLABLE),
				new AbstractMap.SimpleEntry<>(
						BCnFinancialApprovalFieldType.GROSS_PROFIT_PER_CAR,
						BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.GROSS_PROFIT_PER_CAR_NULLABLE),
				new AbstractMap.SimpleEntry<>(
						BCnFinancialApprovalFieldType.GROSS_PROFIT_RATIO,
						BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.GROSS_PROFIT_RATIO_NULLABLE),
				new AbstractMap.SimpleEntry<>(
						BCnFinancialApprovalFieldType.GROSS_PROFIT_GAP,
						BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.GROSS_PROFIT_GAP_NULLABLE),
				new AbstractMap.SimpleEntry<>(
						BCnFinancialApprovalFieldType.CO2_ICE,
						BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.CO2_ICE_NULLABLE),
				new AbstractMap.SimpleEntry<>(
						BCnFinancialApprovalFieldType.FINANCIAL_APPROVAL_CUSTOMER_CATEGORY,
						BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.FINANCIAL_APPROVAL_CUSTOMER_CATEGORY_ID_NULLABLE),
				new AbstractMap.SimpleEntry<>(
						BCnFinancialApprovalFieldType.SALES_TYPE,
						BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.SALES_TYPE_NULLABLE),
				new AbstractMap.SimpleEntry<>(
						BCnFinancialApprovalFieldType.FINANCING_TYPE,
						BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.FINANCING_TYPE_NULLABLE),
				new AbstractMap.SimpleEntry<>(
						BCnFinancialApprovalFieldType.ADDITIONAL_F2M_MARGIN,
						BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.ADDITIONAL_F2M_MARGIN_NULLABLE),
				new AbstractMap.SimpleEntry<>(
						BCnFinancialApprovalFieldType.IS_FORCED_INTERNATIONAL_VALIDATION,
						BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.IS_FORCED_INTERNATIONAL_VALIDATION_NULLABLE),
				new AbstractMap.SimpleEntry<>(
						BCnFinancialApprovalFieldType.PAYMENT_TERM_LEAD_TIME_TYPE,
						BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.PAYMENT_TERM_LEAD_TIME_TYPE_ID_NULLABLE),
				new AbstractMap.SimpleEntry<>(
						BCnFinancialApprovalFieldType.PAYMENT_TERM_LEAD_TIME,
						BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.PAYMENT_TERM_LEAD_TIME_ID_NULLABLE),
				new AbstractMap.SimpleEntry<>(
						BCnFinancialApprovalFieldType.PAYMENT_TERM_LEAD_TIME_TYPE_NAME,
						BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.PAYMENT_TERM_LEAD_TIME_TYPE_NAME_NULLABLE),
				new AbstractMap.SimpleEntry<>(
						BCnFinancialApprovalFieldType.PAYMENT_TERMS_IN_DAYS,
						BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.PAYMENT_TERM_LEAD_TIME_IN_DAYS_NULLABLE),
				new AbstractMap.SimpleEntry<>(
						BCnFinancialApprovalFieldType.PRICE_GUARANTEE_IN_MONTHS,
						BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.PRICE_GUARANTEE_IN_MONTHS_NULLABLE),
				new AbstractMap.SimpleEntry<>(
						BCnFinancialApprovalFieldType.DISCOUNT_GUARANTEE_IN_MONTHS,
						BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.DISCOUNT_GUARANTEE_IN_MONTHS_NULLABLE),
				new AbstractMap.SimpleEntry<>(
						BCnFinancialApprovalFieldType.SCHEDULED_DELIVERY_SINCE,
						BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.SCHEDULED_DELIVERY_SINCE_NULLABLE),
				new AbstractMap.SimpleEntry<>(
						BCnFinancialApprovalFieldType.SCHEDULED_DELIVERY_UNTIL,
						BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.SCHEDULED_DELIVERY_UNTIL_NULLABLE),
				new AbstractMap.SimpleEntry<>(
						BCnFinancialApprovalFieldType.IS_INTERNATIONAL_CORPORATE_CUSTOMER,
						BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.IS_INTERNATIONAL_CORPORATE_CUSTOMER_NULLABLE),
				new AbstractMap.SimpleEntry<>(
						BCnFinancialApprovalFieldType.IS_INTERNATIONAL_LONG_TERM_LEASER,
						BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.IS_INTERNATIONAL_LONG_TERM_LEASER_NULLABLE),
				new AbstractMap.SimpleEntry<>(
						BCnFinancialApprovalFieldType.EXCHANGE_RATE,
						BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.EXCHANGE_RATE_NULLABLE),
				new AbstractMap.SimpleEntry<>(
						BCnFinancialApprovalFieldType.BUYBACK_TYPE,
						BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.BUYBACK_TYPE_NULLABLE),
				new AbstractMap.SimpleEntry<>(
						BCnFinancialApprovalFieldType.AVERAGE_MONTHLY_HOLDING_COST,
						BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.AVERAGE_MONTHLY_HOLDING_COST_NULLABLE),
				new AbstractMap.SimpleEntry<>(
						BCnFinancialApprovalFieldType.ENVISAGED_RETURN_SINCE,
						BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.ENVISAGED_RETURN_SINCE_NULLABLE),
				new AbstractMap.SimpleEntry<>(
						BCnFinancialApprovalFieldType.ENVISAGED_RETURN_UNTIL,
						BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.ENVISAGED_RETURN_UNTIL_NULLABLE),
				new AbstractMap.SimpleEntry<>(
						BCnFinancialApprovalFieldType.MAXIMAL_MILEAGE,
						BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.MAXIMAL_MILEAGE_NULLABLE),
				new AbstractMap.SimpleEntry<>(
						BCnFinancialApprovalFieldType.MINIMAL_RETENTION_IN_MONTHS,
						BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.MINIMAL_RETENTION_IN_MONTHS_NULLABLE),
				new AbstractMap.SimpleEntry<>(
						BCnFinancialApprovalFieldType.IS_LATE_PAYMENT_PENALTY,
						BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.IS_LATE_PAYMENT_PENALTY_NULLABLE),
				new AbstractMap.SimpleEntry<>(
						BCnFinancialApprovalFieldType.IS_PAYMENT_TERMS,
						BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.IS_PAYMENT_TERMS_NULLABLE),
				new AbstractMap.SimpleEntry<>(
						BCnFinancialApprovalFieldType.MARKET_TYPE,
						BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.MARKET_TYPE_NULLABLE),
				new AbstractMap.SimpleEntry<>(
						BCnFinancialApprovalFieldType.IS_DELIVERED_FROM_INVENTORY,
						BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.IS_DELIVERED_FROM_INVENTORY_NULLABLE),
				new AbstractMap.SimpleEntry<>(
						BCnFinancialApprovalFieldType.IS_DECREASE_OF_CARS,
						BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.IS_DECREASE_OF_CARS_NULLABLE),
				new AbstractMap.SimpleEntry<>(
						BCnFinancialApprovalFieldType.TOTAL_CUSTOMER_INVENTORY,
						BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.TOTAL_CUSTOMER_INVENTORY_NULLABLE),
				new AbstractMap.SimpleEntry<>(
						BCnFinancialApprovalFieldType.SHARE_PER_BRAND_IN_PERCENTAGE,
						BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.SHARE_PER_BRAND_IN_PERCENTAGE_NULLABLE),
				new AbstractMap.SimpleEntry<>(
						BCnFinancialApprovalFieldType.COMMENT,
						BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.COMMENT_NULLABLE));

		List<BCnFinancialApprovalFieldType> mandatoryFieldList = Arrays.stream(BCnFinancialApprovalFieldType.values())
				.filter(e -> !e.isFieldNullable())
				.filter(e -> {
					/* We want to check only field that can be null in DB */
					Boolean nullableMetadata = nullableFieldMetadataMap.get(e);
					return Boolean.TRUE.equals(nullableMetadata);
				}).filter(e -> {

					BCnPermissionLevel permissionLevel;
					if (BCnFinancialApprovalFieldType.PAYMENT_TERM_LEAD_TIME_TYPE.equals(e)) {
						permissionLevel = resolveFinancialApprovalPaymentTermLeadTimeTypeFieldPermissionLevel(
								aSessionUser,
								aCustomerId,
								aProtocolId,
								aProtocolRequestId,
								aProfitabilityStudyId,
								aFinancialApprovalId);
					}
					else if (BCnFinancialApprovalFieldType.PAYMENT_TERM_LEAD_TIME.equals(e)) {
						permissionLevel = resolveFinancialApprovalPaymentTermLeadTimeFieldPermissionLevel(
								aSessionUser,
								aCustomerId,
								aProtocolId,
								aProtocolRequestId,
								aProfitabilityStudyId,
								aFinancialApprovalId);
					}
					else if (BCnFinancialApprovalFieldType.PAYMENT_TERM_LEAD_TIME_TYPE_NAME.equals(e)) {
						permissionLevel = resolveFinancialApprovalPaymentTermLeadTimeTypeNameFieldPermissionLevel(
								aSessionUser,
								aCustomerId,
								aProtocolId,
								aProtocolRequestId,
								aProfitabilityStudyId,
								aFinancialApprovalId);
					}
					else if (BCnFinancialApprovalFieldType.PAYMENT_TERMS_IN_DAYS.equals(e)) {
						permissionLevel = resolveFinancialApprovalPaymentTermLeadTimeInDaysFieldPermissionLevel(
								aSessionUser,
								aCustomerId,
								aProtocolId,
								aProtocolRequestId,
								aProfitabilityStudyId,
								aFinancialApprovalId);
					}
					else {
						return true;
					}
					return !BCnPermissionLevel.HIDDEN.equals(permissionLevel);
				})
				.collect(Collectors.toList());

		BCcFinancialApprovalFieldSecurityCondition financialApprovalFieldSecurityCondition = new BCcFinancialApprovalFieldSecurityCondition(
				mandatoryFieldList,
				Collections.emptyList(),
				Collections.emptyList());
		return financialApprovalFieldSecurityCondition;
	}

	@Override
	public BCnPermissionLevel resolveFinancialApprovalAuthorizationListViewingPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aFinancialApprovalId) {

		BCnPermissionLevel permissionLevel = resolveFinancialApprovalPermission(
				aSessionUser,
				BCnFinanceSecurityAction.VIEW_FINANCIAL_APPROVAL_AUTHORIZATION_LIST,
				aFinancialApprovalId,
				null,
				null,
				null,
				true,
				false,
				null,
				false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveFinancialApprovalAuthorizationListExportPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aFinancialApprovalId) {

		BCnPermissionLevel permissionLevel = resolveFinancialApprovalPermission(
				aSessionUser,
				BCnFinanceSecurityAction.EXPORT_FINANCIAL_APPROVAL_AUTHORIZATION_LIST,
				aFinancialApprovalId,
				null,
				null,
				null,
				true,
				false,
				null,
				false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveFinancialApprovalAuthorizationModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aFinancialApprovalAuthorizationId) {

		BCnPermissionLevel permissionLevel = resolveFinancialApprovalPermission(
				aSessionUser,
				BCnFinanceSecurityAction.MODIFY_FINANCIAL_APPROVAL_AUTHORIZATION,
				null,
				aFinancialApprovalAuthorizationId,
				null,
				Set.of(BCnFinancialApprovalState.RUNNING),
				true,
				true,
				Set.of(BCnFinancialApprovalAuthorizationGroupType.USER_ROLE_DEPENDENT_GROUP),
				true);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcFinancialApprovalAuthorizationEO financialApprovalAuthorizationEO = resolveFinancialApprovalAuthorization(
				aFinancialApprovalAuthorizationId);

		BCcUserRoleDefinitionEO userRoleDefinitionEO = financialApprovalAuthorizationEO.getFinancialApprovalAuthorizationGroup().getUserRoleDefinition();
		if (!BCsObjectUtils.objectsEqual(userRoleDefinitionEO.getUserRole(), aSessionUser.getCurrentUserRole())) {
			return BCnPermissionLevel.HIDDEN;
		}

		if (!BCnFinancialApprovalAuthorizationState.PENDING.equals(financialApprovalAuthorizationEO.getAuthorizationState())) {
			return BCnPermissionLevel.DISABLED;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveFinancialApprovalAuthorizationsUpdatingPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnFinanceSecurityAction.UPDATE_FINANCIAL_APPROVAL_AUTHORIZATIONS);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveFinancialApprovalAuthorizationRequestSummaryListViewingPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveFinancialApprovalPermission(
				aSessionUser,
				BCnFinanceSecurityAction.VIEW_FINANCIAL_APPROVAL_AUTHORIZATION_REQUEST_SUMMARY_LIST,
				null,
				null,
				null,
				null,
				false,
				false,
				null,
				false);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveFinancialApprovalAuthorizationRequestListViewingPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveFinancialApprovalPermission(
				aSessionUser,
				BCnFinanceSecurityAction.VIEW_FINANCIAL_APPROVAL_AUTHORIZATION_REQUEST_LIST,
				null,
				null,
				null,
				null,
				false,
				false,
				null,
				false);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveFinancialApprovalAuthorizationRequestViewingPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aFinancialApprovalAuthorizationId) {

		BCnPermissionLevel permissionLevel = resolveFinancialApprovalPermission(
				aSessionUser,
				BCnFinanceSecurityAction.VIEW_FINANCIAL_APPROVAL_AUTHORIZATION_REQUEST,
				null,
				aFinancialApprovalAuthorizationId,
				null,
				null,
				true,
				true,
				null,
				false);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcFinancialApprovalAuthorizationEO financialApprovalAuthorizationEO = resolveFinancialApprovalAuthorization(
				aFinancialApprovalAuthorizationId);

		BCcUserRoleDefinitionEO userRoleDefinitionEO = financialApprovalAuthorizationEO.getFinancialApprovalAuthorizationGroup().getUserRoleDefinition();
		if (!BCsObjectUtils.objectsEqual(userRoleDefinitionEO.getUserRole(), aSessionUser.getCurrentUserRole())) {
			return BCnPermissionLevel.HIDDEN;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveFinancialApprovalRequestListViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aFinancialApprovalId) {

		BCnPermissionLevel permissionLevel = resolveFinancialApprovalPermission(
				aSessionUser,
				BCnFinanceSecurityAction.VIEW_FINANCIAL_APPROVAL_REQUEST_LIST,
				aFinancialApprovalId,
				null,
				null,
				null,
				true,
				false,
				null,
				false);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveFinancialApprovalRequestListExportPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aFinancialApprovalId) {

		BCnPermissionLevel permissionLevel = resolveFinancialApprovalPermission(
				aSessionUser,
				BCnFinanceSecurityAction.EXPORT_FINANCIAL_APPROVAL_REQUEST_LIST,
				aFinancialApprovalId,
				null,
				null,
				null,
				true,
				false,
				null,
				false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveFinancialApprovalRequestViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aFinancialApprovalRequestId) {

		BCnPermissionLevel permissionLevel = resolveFinancialApprovalPermission(
				aSessionUser,
				BCnFinanceSecurityAction.VIEW_FINANCIAL_APPROVAL_REQUEST,
				null,
				null,
				aFinancialApprovalRequestId,
				null,
				true,
				false,
				null,
				false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveFinancialApprovalRequestCreationPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aFinancialApprovalId) {

		BCnPermissionLevel permissionLevel = resolveFinancialApprovalPermission(
				aSessionUser,
				BCnFinanceSecurityAction.CREATE_FINANCIAL_APPROVAL_REQUEST,
				aFinancialApprovalId,
				null,
				null,
				Set.of(BCnFinancialApprovalState.RUNNING),
				true,
				true,
				null,
				true);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveFinancialApprovalRequestMessageCreationPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aFinancialApprovalRequestId) {

		BCnPermissionLevel permissionLevel = resolveFinancialApprovalPermission(
				aSessionUser,
				BCnFinanceSecurityAction.CREATE_FINANCIAL_APPROVAL_REQUEST_MESSAGE,
				null,
				null,
				aFinancialApprovalRequestId,
				Set.of(BCnFinancialApprovalState.RUNNING),
				true,
				true,
				null,
				true);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcFinancialApprovalRequestEO financialApprovalRequestEO = resolveFinancialApprovalRequest(aFinancialApprovalRequestId);
		BCcFinancialApprovalEO financialApprovalEO = financialApprovalRequestEO.getFinancialApproval();

		boolean isUserParticipant = financialApprovalRequestEO.getFinancialApprovalRequestAuthorizationGroupCollection().stream()
				.map(BCcFinancialApprovalRequestAuthorizationGroupEO::getFinancialApprovalAuthorizationGroup)
				.anyMatch(e -> {
					BCnFinancialApprovalAuthorizationGroupType authorizationGroupType = e.getAuthorizationGroupType();

					if (BCnFinancialApprovalAuthorizationGroupType.FINANCIAL_APPROVAL_CREATOR.equals(authorizationGroupType)) {
						return BCsObjectUtils.objectsEqual(financialApprovalEO.getCreatedBy().getUserId(), aSessionUser.getUserId());
					}
					else if (BCnFinancialApprovalAuthorizationGroupType.USER_ROLE_DEPENDENT_GROUP.equals(authorizationGroupType)) {
						return BCsObjectUtils.objectsEqual(e.getUserRoleDefinition().getUserRole(), aSessionUser.getCurrentUserRole());
					}
					else if (BCnFinancialApprovalAuthorizationGroupType.HISTORICAL.equals(authorizationGroupType)) {
						return false;
					}
					else {
						throw new IllegalArgumentException("Unsupported authorization grou type [" + authorizationGroupType + "]!");
					}
				});
		if (!isUserParticipant) {
			return BCnPermissionLevel.DISABLED;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveFinancialApprovalRequestMessageDocumentDownloadingPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aFinancialApprovalRequestMessageDocumentId) {

		BCcFinancialApprovalRequestMessageDocumentEO financialApprovalRequestMessageDocumentEO = resolveFinancialApprovalRequestMessageDocument(
				aFinancialApprovalRequestMessageDocumentId);

		BCnPermissionLevel permissionLevel = resolveFinancialApprovalPermission(
				aSessionUser,
				BCnFinanceSecurityAction.DOWNLOAD_FINANCIAL_APPROVAL_REQUEST_MESSAGE_DOCUMENT,
				null,
				null,
				financialApprovalRequestMessageDocumentEO.getFinancialApprovalRequestMessage().getFinancialApprovalRequest().getFinancialApprovalRequestId(),
				null,
				true,
				false,
				null,
				false);

		return permissionLevel;
	}

	private BCnPermissionLevel resolveFinancialApprovalPermission(
			BCiSessionUser aSessionUser,
			BCnFinanceSecurityAction aSecurityAction,
			BCcDataId aFinancialApprovalId,
			BCcDataId aFinancialApprovalAuthorizationId,
			BCcDataId aFinancialApprovalRequestId,
			Set<BCnFinancialApprovalState> aFinanceApprovalStateSet,
			boolean aFinancialApprovalTypeRequired,
			boolean aFinancialApprovalAuthorizationGroupRequired,
			Set<BCnFinancialApprovalAuthorizationGroupType> aSupportedFinancialApprovalAuthorizationGroupTypeSet,
			boolean aWriteableAccess) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				aSecurityAction);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcFinancialApprovalEO financialApprovalEO = null;
		if (aFinancialApprovalId != null) {
			financialApprovalEO = resolveFinancialApproval(aFinancialApprovalId);
		}
		if (aFinancialApprovalAuthorizationId != null) {
			BCcFinancialApprovalAuthorizationEO financialApprovalAuthorizationEO = resolveFinancialApprovalAuthorization(
					aFinancialApprovalAuthorizationId);

			BCcFinancialApprovalAuthorizationRankingGroupEO financialApprovalAuthorizationRankingGroupEO = financialApprovalAuthorizationEO.getFinancialApprovalAuthorizationRankingGroup();
			if (financialApprovalEO != null
					&& !BCsObjectUtils.objectsEqual(financialApprovalAuthorizationRankingGroupEO.getFinancialApproval(), financialApprovalEO)) {
				throw new IllegalArgumentException("Invalid financial approval!");
			}
			financialApprovalEO = financialApprovalAuthorizationRankingGroupEO.getFinancialApproval();
		}
		if (aFinancialApprovalRequestId != null) {
			BCcFinancialApprovalRequestEO financialApprovalRequestEO = resolveFinancialApprovalRequest(
					aFinancialApprovalRequestId);

			if (financialApprovalEO != null
					&& !BCsObjectUtils.objectsEqual(financialApprovalRequestEO.getFinancialApproval(), financialApprovalEO)) {
				throw new IllegalArgumentException("Invalid financial approval!");
			}
			financialApprovalEO = financialApprovalRequestEO.getFinancialApproval();
		}

		if (financialApprovalEO != null) {
			permissionLevel = validateFinancialApprovalAccess(aSessionUser, financialApprovalEO, aWriteableAccess);
			if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
				return permissionLevel;
			}

			if (aFinanceApprovalStateSet != null && !aFinanceApprovalStateSet.contains(financialApprovalEO.getFinancialApprovalState())) {
				return BCnPermissionLevel.HIDDEN;
			}
		}

		if (aFinancialApprovalTypeRequired) {
			BCcFinancialApprovalTypeVersionEO financialApprovalTypeVersionEO =
					financialApprovalEO != null ? financialApprovalEO.getFinancialApprovalTypeVersion() : null;
			BCnDataOriginType dataOriginType = financialApprovalEO != null ? financialApprovalEO.getOriginType() : null;
			if (financialApprovalTypeVersionEO == null && (dataOriginType == null || !dataOriginType.isMigration())) {
				return BCnPermissionLevel.HIDDEN;
			}

		}

		if (aFinancialApprovalAuthorizationGroupRequired) {

			Set<BCnFinancialApprovalAuthorizationGroupType> financialApprovalAuthorizationGroupTypeSet = Objects.requireNonNullElseGet(
					aSupportedFinancialApprovalAuthorizationGroupTypeSet,
					() -> Stream.of(BCnFinancialApprovalAuthorizationGroupType.values()).collect(Collectors.toSet()));

			BCiFinanceDAO financeDAO = getDaoManager().getFinanceDAO();

			BCcFinancialApprovalEO finalFinancialApprovalEO = financialApprovalEO;
			boolean financialApprovalAuthorizationExist = financialApprovalAuthorizationGroupTypeSet.stream()
					.map(e -> {
						if (BCnFinancialApprovalAuthorizationGroupType.FINANCIAL_APPROVAL_CREATOR.equals(e)) {
							if (finalFinancialApprovalEO == null) {
								return null;
							}
							if (BCsObjectUtils.objectsEqual(finalFinancialApprovalEO.getCreatedBy().getUserId(), aSessionUser.getUserId())) {
								BCcFinancialApprovalAuthorizationGroupEO financialApprovalCreatorAuthorizationGroupEO = financeDAO.findFinancialApprovalCreatorAuthorizationGroup();
								return financialApprovalCreatorAuthorizationGroupEO;
							}
						}
						else if (BCnFinancialApprovalAuthorizationGroupType.USER_ROLE_DEPENDENT_GROUP.equals(e)) {
							BCcFinancialApprovalAuthorizationGroupEO financialApprovalAuthorizationGroupEO = financeDAO.findFinancialApprovalUserRoleDependantAuthorizationGroup(
									finalFinancialApprovalEO != null ? finalFinancialApprovalEO.getFinancialApprovalId() : null,
									aSessionUser.getCurrentUserRole());
							return financialApprovalAuthorizationGroupEO;
						}
						else if (BCnFinancialApprovalAuthorizationGroupType.HISTORICAL.equals(e)) {
							return null;
						}
						else {
							throw new IllegalArgumentException("Unsupported authorization group type [" + e + "]!");
						}
						return null;
					}).anyMatch(Objects::nonNull);

			if (!financialApprovalAuthorizationExist) {
				return BCnPermissionLevel.HIDDEN;
			}
		}

		return permissionLevel;
	}

	@Override
	public BCiFinancialApprovalRequestSecurityCondition resolveFinancialApprovalRequestSecurityCondition(
			BCiSessionUser aSessionUser,
			BCcDataId aFinancialApprovalId,
			boolean aWriteableAccess) {
		/* HPTASK simon.kohout 24.05.2022 10:14 find authorization groups of current user */
		return new BCcFinancialApprovalRequestSecurityCondition(null);
	}

	@Override
	public BCnPermissionLevel resolveFinancialApprovalTypeListViewingPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnFinanceSecurityAction.VIEW_FINANCIAL_APPROVAL_TYPE_LIST);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveFinancialApprovalTypeListExportPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnFinanceSecurityAction.EXPORT_FINANCIAL_APPROVAL_TYPE_LIST);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveFinancialApprovalTypeViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aFinancialApprovalTypeId) {

		BCnPermissionLevel permissionLevel = resolveFinancialApprovalTypePermissionLevel(
				aSessionUser,
				BCnFinanceSecurityAction.VIEW_FINANCIAL_APPROVAL_TYPE,
				aFinancialApprovalTypeId,
				null,
				null,
				false);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveFinancialApprovalInternationalTypeCreationPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnFinanceSecurityAction.CREATE_INTERNATIONAL_FINANCIAL_APPROVAL_TYPE);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		if (!aSessionUser.isCurrentMarketInternational()) {
			return BCnPermissionLevel.HIDDEN;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveFinancialApprovalNationalTypeCreationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aFinancialApprovalTypeId) {

		BCnPermissionLevel permissionLevel = resolveFinancialApprovalTypePermissionLevel(
				aSessionUser,
				BCnFinanceSecurityAction.CREATE_NATIONAL_FINANCIAL_APPROVAL_TYPE,
				aFinancialApprovalTypeId,
				true,
				null,
				false);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		if (aSessionUser.isCurrentMarketInternational() || aFinancialApprovalTypeId == null) {
			return BCnPermissionLevel.HIDDEN;
		}

		BCcFinancialApprovalTypeEO financialApprovalTypeEO = resolveFinancialApprovalType(aFinancialApprovalTypeId);
		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
		BCcMarketMandantEO marketMandantEO = systemDAO.findMarketMandant(
				aSessionUser.getCurrentMarketId(),
				financialApprovalTypeEO.getMandant().getMandant());

		if (marketMandantEO == null) {
			return BCnPermissionLevel.DISABLED;
		}
		BCcSystemConfigurationEO systemConfigurationEO = systemDAO.getSystemConfiguration(marketMandantEO.getMarketMandantId());
		if (!systemConfigurationEO.isFinancialApprovalSupported()) {
			return BCnPermissionLevel.DISABLED;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveFinancialApprovalTypeModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aFinancialApprovalTypeId) {

		BCnPermissionLevel permissionLevel = resolveFinancialApprovalTypePermissionLevel(
				aSessionUser,
				BCnFinanceSecurityAction.MODIFY_FINANCIAL_APPROVAL_TYPE,
				aFinancialApprovalTypeId,
				null,
				null,
				true);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveFinancialApprovalTypeDeletionPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aFinancialApprovalTypeId) {

		BCnPermissionLevel permissionLevel = resolveFinancialApprovalTypePermissionLevel(
				aSessionUser,
				BCnFinanceSecurityAction.DELETE_FINANCIAL_APPROVAL_TYPE,
				aFinancialApprovalTypeId,
				null,
				false,
				true);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveFinancialApprovalTypeMarketFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aFinancialApprovalTypeId) {
		return BCnPermissionLevel.DISABLED;
	}

	@Override
	public BCnPermissionLevel resolveFinancialApprovalTypeMandantFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aFinancialApprovalTypeId) {

		BCnPermissionLevel permissionLevel = resolveGeneralMandantFieldPermissionLevel(aSessionUser, aFinancialApprovalTypeId);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}
		return aSessionUser.isCurrentMarketInternational() ? BCnPermissionLevel.ENABLED : BCnPermissionLevel.DISABLED;
	}

	@Override
	public BCnPermissionLevel resolveFinancialApprovalTypeNameFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aFinancialApprovalTypeId) {
		return resolveFinancialApprovalTypeFieldPermission(aSessionUser, aFinancialApprovalTypeId, true, false);
	}

	@Override
	public BCnPermissionLevel resolveFinancialApprovalTypeCarUtilizationFieldPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aFinancialApprovalTypeId) {

		BCnPermissionLevel permissionLevel = resolveFinancialApprovalTypeFieldPermission(aSessionUser, aFinancialApprovalTypeId, true, null);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveFinancialApprovalTypeCustomerCategoryFieldPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aFinancialApprovalTypeId) {
		BCnPermissionLevel permissionLevel = resolveFinancialApprovalTypeFieldPermission(aSessionUser, aFinancialApprovalTypeId, true, null);
		return permissionLevel;
	}

	private BCnPermissionLevel resolveFinancialApprovalTypeFieldPermission(
			BCiSessionUser aSessionUser,
			BCcDataId aFinancialApprovalTypeId,
			Boolean aIsInternational,
			Boolean aIsUsed) {

		BCnFinanceSecurityAction financeSecurityAction;
		if (aFinancialApprovalTypeId == null) {
			financeSecurityAction = aSessionUser.isCurrentMarketInternational()
					? BCnFinanceSecurityAction.CREATE_INTERNATIONAL_FINANCIAL_APPROVAL_TYPE
					: BCnFinanceSecurityAction.CREATE_NATIONAL_FINANCIAL_APPROVAL_TYPE;
		}
		else {
			financeSecurityAction = BCnFinanceSecurityAction.MODIFY_FINANCIAL_APPROVAL_TYPE;
		}

		BCnPermissionLevel permissionLevel = resolveFinancialApprovalTypePermissionLevel(
				aSessionUser,
				financeSecurityAction,
				aFinancialApprovalTypeId,
				aIsInternational,
				aIsUsed,
				true);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			permissionLevel = BCnPermissionLevel.DISABLED;
		}

		return permissionLevel;
	}

	private BCnPermissionLevel resolveFinancialApprovalTypePermissionLevel(
			BCiSessionUser aSessionUser,
			BCnFinanceSecurityAction aSecurityAction,
			BCcDataId aFinancialApprovalTypeId,
			Boolean aIsInternational,
			Boolean aIsUsed,
			boolean aWriteableAccess) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, aSecurityAction);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcFinancialApprovalTypeEO financialApprovalTypeEO = null;
		if (aFinancialApprovalTypeId != null) {
			financialApprovalTypeEO = resolveFinancialApprovalType(aFinancialApprovalTypeId);
			permissionLevel = validateFinancialApprovalTypeAccess(aSessionUser, financialApprovalTypeEO, aWriteableAccess);

			if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
				return permissionLevel;
			}

		}

		if (aIsInternational != null) {
			BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

			BCcMarketEO marketEO =
					financialApprovalTypeEO != null ? financialApprovalTypeEO.getMarket() : systemDAO.getMarket(aSessionUser.getCurrentMarketId());
			if (marketEO.isInternationalMarket() != aIsInternational) {
				return BCnPermissionLevel.HIDDEN;
			}
		}

		if (Boolean.FALSE.equals(aIsUsed) && financialApprovalTypeEO != null) {
			BCiFinanceDAO financeDAO = getDaoManager().getFinanceDAO();
			boolean isUsed = financialApprovalTypeEO.getFinancialApprovalTypeVersionCollection().stream().anyMatch(e -> financeDAO.resolveIsFinancialApprovalTypeVersionReferenced(
					e.getFinancialApprovalTypeVersionId()));
			if (isUsed) {
				return BCnPermissionLevel.DISABLED;
			}
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveFinancialApprovalPendingAuthorizationsNotificationPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnFinanceSecurityAction.NOTIFY_FINANCIAL_APPROVAL_PENDING_AUTHORIZATIONS);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveFinancialApprovalTypeAuthorizationListViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aFinancialApprovalTypeId,
			BCnFinancialApprovalAuthorizationLevel aAuthorizationLevel) {

		BCnPermissionLevel permissionLevel = resolveFinancialApprovalTypePermissionLevel(
				aSessionUser,
				BCnFinanceSecurityAction.VIEW_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_LIST,
				aFinancialApprovalTypeId,
				BCnFinancialApprovalAuthorizationLevel.INTERNATIONAL.equals(aAuthorizationLevel) ? true : null,
				null,
				false);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveFinancialApprovalTypeAuthorizationListExportPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aFinancialApprovalTypeId,
			BCnFinancialApprovalAuthorizationLevel aAuthorizationLevel) {

		BCnPermissionLevel permissionLevel = resolveFinancialApprovalTypePermissionLevel(
				aSessionUser,
				BCnFinanceSecurityAction.EXPORT_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_LIST,
				aFinancialApprovalTypeId,
				BCnFinancialApprovalAuthorizationLevel.INTERNATIONAL.equals(aAuthorizationLevel) ? true : null,
				null,
				false);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveFinancialApprovalTypeAuthorizationViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aFinancialApprovalTypeAuthorizationId) {

		BCnPermissionLevel permissionLevel = resolveFinancialApprovalTypeAuthorizationPermissionLevel(
				aSessionUser,
				BCnFinanceSecurityAction.VIEW_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION,
				aFinancialApprovalTypeAuthorizationId,
				null,
				null,
				false,
				null);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveFinancialApprovalTypeAuthorizationCreationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aFinancialApprovalTypeId,
			BCnFinancialApprovalAuthorizationLevel aAuthorizationLevel) {

		BCnPermissionLevel permissionLevel = resolveFinancialApprovalTypePermissionLevel(
				aSessionUser,
				BCnFinanceSecurityAction.CREATE_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION,
				aFinancialApprovalTypeId,
				BCnFinancialApprovalAuthorizationLevel.INTERNATIONAL.equals(aAuthorizationLevel) ? true : null,
				null,
				true);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveFinancialApprovalTypeAuthorizationModificationPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aFinancialApprovalTypeAuthorizationId) {
		BCnPermissionLevel permissionLevel = resolveFinancialApprovalTypeAuthorizationPermissionLevel(
				aSessionUser,
				BCnFinanceSecurityAction.MODIFY_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION,
				aFinancialApprovalTypeAuthorizationId,
				null,
				null,
				true,
				null);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveFinancialApprovalTypeAuthorizationMandatoryFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aFinancialApprovalTypeAuthorizationId) {

		BCnPermissionLevel permissionLevel = resolveFinancialApprovalTypeAuthorizationPermissionLevel(
				aSessionUser,
				BCnFinanceSecurityAction.MODIFY_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION,
				aFinancialApprovalTypeAuthorizationId,
				null,
				true,
				true,
				null);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return BCnPermissionLevel.DISABLED;
		}
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveFinancialApprovalTypeAuthorizationDeletionPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aFinancialApprovalTypeAuthorizationId) {

		BCnPermissionLevel permissionLevel = resolveFinancialApprovalTypeAuthorizationPermissionLevel(
				aSessionUser,
				BCnFinanceSecurityAction.DELETE_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION,
				aFinancialApprovalTypeAuthorizationId,
				null,
				null,
				true,
				null);
		return permissionLevel;
	}

	private BCnPermissionLevel resolveFinancialApprovalTypeAuthorizationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCnFinanceSecurityAction aSecurityAction,
			BCcDataId aFinancialApprovalTypeAuthorizationId,
			BCcDataId aTransactionId,
			Boolean aIsInternational,
			boolean aWriteableAccess,
			BiFunction<BCcFinancialApprovalTypeAuthorizationEO, BCcFinancialApprovalTypeAuthorizationTransactionEO, BCnPermissionLevel> aPermissionLevelResolver) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, aSecurityAction);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiFinanceDAO financeDAO = daoManager.getFinanceDAO();

		BCcDataId financialApprovalTypeId = null;
		if (aFinancialApprovalTypeAuthorizationId != null) {
			BCiFinancialApprovalCoreService.BCiFinancialApprovalTypeAuthorizationDataId financialApprovalTypeAuthorizationDataId = financialApprovalCoreService.decodeFinancialApprovalTypeAuthorizationDataId(
					aFinancialApprovalTypeAuthorizationId);

			BCcFinancialApprovalTypeAuthorizationEO financialApprovalTypeAuthorizationEO = null;
			BCcFinancialApprovalTypeAuthorizationTransactionEO financialApprovalTypeAuthorizationTransactionEO = null;
			if (financialApprovalTypeAuthorizationDataId.isCompositeId()) {
				financialApprovalTypeAuthorizationTransactionEO = financeDAO.getFinancialApprovalTypeAuthorizationTransaction(
						financialApprovalTypeAuthorizationDataId.getFinancialApprovalTypeAuthorizationTransactionId(),
						LockMode.NONE);

				financialApprovalTypeId = financialApprovalTypeAuthorizationDataId.getFinancialApprovalTypeId();
			}
			else {
				financialApprovalTypeAuthorizationEO = resolveFinancialApprovalTypeAuthorization(
						financialApprovalTypeAuthorizationDataId.getFinancialApprovalTypeAuthorizationId());

				if (aTransactionId != null) {
					financialApprovalTypeAuthorizationTransactionEO = financeDAO.findFinancialApprovalTypeAuthorizationTransaction(
							aFinancialApprovalTypeAuthorizationId,
							aTransactionId);
				}

				financialApprovalTypeId = financialApprovalTypeAuthorizationEO.getFinancialApprovalTypeVersion().getFinancialApprovalType().getFinancialApprovalTypeId();
			}

			if (aPermissionLevelResolver != null) {
				permissionLevel = aPermissionLevelResolver.apply(
						financialApprovalTypeAuthorizationEO,
						financialApprovalTypeAuthorizationTransactionEO);

				if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
					return permissionLevel;
				}
			}

			if (aWriteableAccess) {
				boolean isMandatory;
				if (financialApprovalTypeAuthorizationEO != null) {
					isMandatory = financialApprovalTypeAuthorizationEO.isMandatory();
				}
				else {
					isMandatory = financialApprovalTypeAuthorizationTransactionEO.getMandatory();
				}

				if (isMandatory) {
					BCcMarketEO marketEO;
					if (financialApprovalTypeId != null) {
						BCcFinancialApprovalTypeEO financialApprovalTypeEO = resolveFinancialApprovalType(financialApprovalTypeId);
						marketEO = financialApprovalTypeEO.getMarket();
					}
					else {
						marketEO = systemDAO.getMarket(aSessionUser.getCurrentMarketId());
					}
					if (!marketEO.isInternationalMarket()) {
						return BCnPermissionLevel.DISABLED;
					}
				}
			}
		}
		permissionLevel = resolveFinancialApprovalTypeFieldPermission(aSessionUser, financialApprovalTypeId, aIsInternational, null);
		if (!aWriteableAccess && BCnPermissionLevel.DISABLED.equals(permissionLevel)) {
			permissionLevel = BCnPermissionLevel.ENABLED;
		}

		return permissionLevel;
	}

	@Override
	public BCiGeneralMarketMandantSecurityCondition resolveFinancialApprovalTypeSecurityCondition(
			BCiSessionUser aSessionUser,
			boolean aWriteableAccess) {

		BCiGeneralMarketMandantSecurityCondition generalMarketMandantSecurityCondition = resolveGeneralMarketMandantSecurityCondition(
				aSessionUser,
				null,
				true,
				null,
				false,
				aWriteableAccess);

		if (aWriteableAccess) {
			return generalMarketMandantSecurityCondition;
		}

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
		BCcMarketEO internationalMarketEO = systemDAO.getInternationalMarket();

		BCiMarketMandantCondition marketMandantCondition = generalMarketMandantSecurityCondition.getMarketMandantCondition();
		Set<BCcDataId> marketIdSet = marketMandantCondition.getMarketIdSet();

		if (marketIdSet == null || marketIdSet.contains(internationalMarketEO.getMarketId())) {
			return generalMarketMandantSecurityCondition;
		}

		boolean allMandantsAvailable = false;
		Set<BCcDataId> mandantIdSet = new HashSet<>();
		for (Set<BCcDataId> marketMandantIdSet : marketMandantCondition.getMarketMandantIdMap().values()) {
			if (marketMandantIdSet == null) {
				allMandantsAvailable = true;
				break;
			}
			else {
				mandantIdSet.addAll(marketMandantIdSet);
			}
		}

		Map<BCcDataId, Set<BCcDataId>> marketMandantIdMap = new HashMap<>(marketMandantCondition.getMarketMandantIdMap());
		marketMandantIdMap.put(internationalMarketEO.getMarketId(), allMandantsAvailable ? null : mandantIdSet);

		BCcMarketMandantCondition updatedMarketMandantCondition = new BCcMarketMandantCondition(null, marketMandantIdMap);
		return new BCcGeneralMarketMandantSecurityCondition(updatedMarketMandantCondition);
	}

	@Override
	public BCnPermissionLevel resolveFinancialApprovalTypeAuthorizationUserListViewingPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aFinancialApprovalTypeAuthorizationId) {

		BCnPermissionLevel permissionLevel = resolveFinancialApprovalTypeAuthorizationPermissionLevel(
				aSessionUser,
				BCnFinanceSecurityAction.VIEW_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_USER_LIST,
				aFinancialApprovalTypeAuthorizationId,
				null,
				null,
				false,
				null);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveFinancialApprovalTypeAuthorizationUserListExportPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aFinancialApprovalTypeAuthorizationId) {

		BCnPermissionLevel permissionLevel = resolveFinancialApprovalTypeAuthorizationPermissionLevel(
				aSessionUser,
				BCnFinanceSecurityAction.EXPORT_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_USER_LIST,
				aFinancialApprovalTypeAuthorizationId,
				null,
				null,
				false,
				null);

		return permissionLevel;
	}

	@Override
	public BCiGeneralMarketMandantSecurityCondition resolveFinancialApprovalTypeAuthorizationUserSecurityCondition(
			BCiSessionUser aSessionUser, boolean aWriteableAccess) {
		BCiGeneralMarketMandantSecurityCondition generalMarketMandantSecurityCondition = resolveGeneralMarketMandantSecurityCondition(
				aSessionUser,
				null,
				true,
				null,
				false,
				aWriteableAccess);
		return generalMarketMandantSecurityCondition;
	}

	@Override
	public BCnPermissionLevel resolveFinancialApprovalAuthorizationRuleListViewingPermissionLevel(BCiSessionUser aSessionUser) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnFinanceSecurityAction.VIEW_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_LIST);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveFinancialApprovalAuthorizationRuleListExportPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnFinanceSecurityAction.EXPORT_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_LIST);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveFinancialApprovalAuthorizationRuleViewingPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aFinancialApprovalAuthorizationRuleId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnFinanceSecurityAction.VIEW_FINANCIAL_APPROVAL_AUTHORIZATION_RULE);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcFinancialApprovalAuthorizationRuleEO authorizationRuleEO = resolveFinancialApprovalAuthorizationRule(
				aFinancialApprovalAuthorizationRuleId);
		permissionLevel = validateFinancialApprovalAuthorizationRuleAccess(aSessionUser, authorizationRuleEO, false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveFinancialApprovalAuthorizationRuleCreationPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnFinanceSecurityAction.CREATE_FINANCIAL_APPROVAL_AUTHORIZATION_RULE);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		if (!aSessionUser.isCurrentMarketInternational()) {
			return BCnPermissionLevel.HIDDEN;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveFinancialApprovalAuthorizationRuleModificationPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aFinancialApprovalAuthorizationRuleId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnFinanceSecurityAction.MODIFY_FINANCIAL_APPROVAL_AUTHORIZATION_RULE);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcFinancialApprovalAuthorizationRuleEO authorizationRuleEO = resolveFinancialApprovalAuthorizationRule(
				aFinancialApprovalAuthorizationRuleId);
		permissionLevel = validateFinancialApprovalAuthorizationRuleAccess(aSessionUser, authorizationRuleEO, true);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveFinancialApprovalAuthorizationRuleDeletionPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aFinancialApprovalAuthorizationRuleId) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnFinanceSecurityAction.DELETE_FINANCIAL_APPROVAL_AUTHORIZATION_RULE);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcFinancialApprovalAuthorizationRuleEO authorizationRuleEO = resolveFinancialApprovalAuthorizationRule(
				aFinancialApprovalAuthorizationRuleId);
		permissionLevel = validateFinancialApprovalAuthorizationRuleAccess(aSessionUser, authorizationRuleEO, true);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCiFinanceDAO financeDAO = getDaoManager().getFinanceDAO();
		boolean referenced = financeDAO.resolveIsFinancialApprovalAuthorizationRuleReferenced(aFinancialApprovalAuthorizationRuleId);
		if (referenced) {
			return BCnPermissionLevel.DISABLED;
		}

		return permissionLevel;
	}

	@Override
	public BCiGeneralMarketMandantSecurityCondition resolveFinancialApprovalAuthorizationRuleSecurityCondition(
			BCiSessionUser aSessionUser,
			boolean aAuthorizationRuleAccess,
			boolean aWriteableAccess) {

		if (aSessionUser.isCurrentMarketInternational() && aAuthorizationRuleAccess) {
			return new BCcGeneralMarketMandantSecurityCondition(null);
		}
		else {
			BCiGeneralMarketMandantSecurityCondition generalMarketMandantSecurityCondition = resolveGeneralMarketMandantSecurityCondition(
					aSessionUser,
					null,
					true,
					null,
					true,
					aWriteableAccess);
			return generalMarketMandantSecurityCondition;
		}
	}

	/**
	 * Validates whether the customer is accessible for the given user
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerEO Tested customer
	 * @param aWritableAccess Indicates whether the access mode is for writing or read-only
	 * @return permission level
	 */
	private BCnPermissionLevel validateCustomerAccess(BCiSessionUser aSessionUser, BCcCustomerEO aCustomerEO, boolean aWritableAccess) {
		BCnSecurityAccessType securityAccessType = BCsCommonSecurityUtils.validateCustomerAccess(aSessionUser, getDaoManager(), aCustomerEO);

		return resolvePermissionLevel(securityAccessType, aWritableAccess);
	}

	/**
	 * Resolves customers according to the customers identifier
	 *
	 * @param aCustomerId Customer identifier
	 * @return customer eo
	 */
	private BCcCustomerEO resolveCustomer(BCcDataId aCustomerId) {
		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcCustomerEO customerEO = customerDAO.getCustomer(aCustomerId, LockMode.NONE);
		return customerEO;
	}

	/**
	 * Validates whether the protocol is accessible for the given user
	 *
	 * @param aSessionUser Session user
	 * @param aProtocolEO Tested protocol
	 * @param aWritableAccess Indicates whether the access mode is for writing or read-only
	 * @return permission level
	 */
	private BCnPermissionLevel validateProtocolAccess(
			BCiSessionUser aSessionUser,
			BCcProtocolEO aProtocolEO,
			boolean aWritableAccess) {

		BCnSecurityAccessType securityAccessType = BCsCommonSecurityUtils.validateProtocolAccess(
				aSessionUser,
				getDaoManager(),
				aProtocolEO);

		return resolvePermissionLevel(securityAccessType, aWritableAccess);
	}

	/**
	 * Resolves protocol according to the protocol identifier
	 *
	 * @param aProtocolId Protocol identifier
	 * @return Protocol EO
	 */
	private BCcProtocolEO resolveProtocol(BCcDataId aProtocolId) {
		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcProtocolEO protocolEO = protocolDAO.getProtocol(aProtocolId, LockMode.NONE);

		return protocolEO;
	}

	/**
	 * Validates whether the protocol request is accessible for the given user
	 *
	 * @param aSessionUser Session user
	 * @param aProtocolRequestEO Tested protocol request
	 * @param aWritableAccess Indicates whether the access mode is for writing or read-only
	 * @return permission level
	 */
	private BCnPermissionLevel validateProtocolRequestAccess(
			BCiSessionUser aSessionUser,
			BCcProtocolRequestEO aProtocolRequestEO,
			boolean aWritableAccess) {

		BCnSecurityAccessType securityAccessType = BCsCommonSecurityUtils.validateProtocolRequestAccess(
				aSessionUser,
				getDaoManager(),
				aProtocolRequestEO);
		return resolvePermissionLevel(securityAccessType, aWritableAccess);
	}

	/**
	 * Resolves protocol according to the protocol request identifier
	 *
	 * @param aProtocolRequestId ProtocolRequest identifier
	 * @return ProtocolRequest EO
	 */
	private BCcProtocolRequestEO resolveProtocolRequest(BCcDataId aProtocolRequestId) {
		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcProtocolRequestEO protocolRequestEO = protocolDAO.getProtocolRequest(aProtocolRequestId, LockMode.NONE);

		return protocolRequestEO;
	}

	/**
	 * Resolves profitability study according to the profitability study identifier
	 *
	 * @param aProfitabilityStudyId ProfitabilityStudy identifier
	 * @return profitabilityStudy eo
	 */
	private BCcProfitabilityStudyEO resolveProfitabilityStudy(BCcDataId aProfitabilityStudyId) {
		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcProfitabilityStudyEO profitabilityStudyEO = protocolDAO.getProfitabilityStudy(aProfitabilityStudyId, LockMode.NONE);
		return profitabilityStudyEO;
	}

	/**
	 * Validates whether the financial approval is accessible for the given user
	 *
	 * @param aSessionUser Session user
	 * @param aFinancialApprovalEO Tested financial approval
	 * @param aWritableAccess Indicates whether the access mode is for writing or read-only
	 * @return permission level
	 */
	private BCnPermissionLevel validateFinancialApprovalAccess(
			BCiSessionUser aSessionUser,
			BCcFinancialApprovalEO aFinancialApprovalEO,
			boolean aWritableAccess) {

		BCnSecurityAccessType securityAccessType = BCsCommonSecurityUtils.validateFinancialApprovalAccess(
				aSessionUser,
				aFinancialApprovalEO);

		return resolvePermissionLevel(securityAccessType, aWritableAccess);
	}

	/**
	 * Resolves financial approval according to the financial approval identifier
	 *
	 * @param aFinancialApprovalId Financial approval identifier
	 * @return Financial approval EO
	 */
	private BCcFinancialApprovalEO resolveFinancialApproval(BCcDataId aFinancialApprovalId) {
		BCiDaoManager daoManager = getDaoManager();
		BCiFinanceDAO financeDAO = daoManager.getFinanceDAO();

		BCcFinancialApprovalEO financialApprovalEO = financeDAO.getFinancialApproval(aFinancialApprovalId, LockMode.NONE);

		return financialApprovalEO;
	}

	private BCcFinancialApprovalDocumentEO resolveFinancialApprovalDocument(BCcDataId aFinancialApprovalDocumentId) {
		BCiDaoManager daoManager = getDaoManager();
		BCiFinanceDAO financeDAO = daoManager.getFinanceDAO();

		BCcFinancialApprovalDocumentEO financialApprovalDocumentEO = financeDAO.getFinancialApprovalDocument(
				aFinancialApprovalDocumentId,
				LockMode.NONE);

		return financialApprovalDocumentEO;
	}

	/**
	 * Resolves financial approval request message document according to the financial approval request message document identifier
	 *
	 * @param aFinancialApprovalRequestMessageDocumentId Financial approval request message document identifier
	 * @return Financial approval request message document EO
	 */
	private BCcFinancialApprovalRequestMessageDocumentEO resolveFinancialApprovalRequestMessageDocument(BCcDataId aFinancialApprovalRequestMessageDocumentId) {
		BCiDaoManager daoManager = getDaoManager();
		BCiFinanceDAO financeDAO = daoManager.getFinanceDAO();

		BCcFinancialApprovalRequestMessageDocumentEO financialApprovalRequestMessageDocumentEO = financeDAO.getFinancialApprovalRequestMessageDocument(
				aFinancialApprovalRequestMessageDocumentId,
				LockMode.NONE);

		return financialApprovalRequestMessageDocumentEO;
	}

	/**
	 * Resolves financial approvalAuthorization according to the financial approvalAuthorization identifier
	 *
	 * @param aFinancialApprovalAuthorizationId Financial approvalAuthorization identifier
	 * @return Financial approvalAuthorization EO
	 */
	private BCcFinancialApprovalAuthorizationEO resolveFinancialApprovalAuthorization(BCcDataId aFinancialApprovalAuthorizationId) {
		BCiDaoManager daoManager = getDaoManager();
		BCiFinanceDAO financeDAO = daoManager.getFinanceDAO();

		BCcFinancialApprovalAuthorizationEO financialApprovalAuthorizationEO = financeDAO.getFinancialApprovalAuthorization(
				aFinancialApprovalAuthorizationId,
				LockMode.NONE);

		return financialApprovalAuthorizationEO;
	}

	/**
	 * Resolves financial approvalRequest according to the financial approvalRequest identifier
	 *
	 * @param aFinancialApprovalRequestId Financial approvalRequest identifier
	 * @return Financial approvalRequest EO
	 */
	private BCcFinancialApprovalRequestEO resolveFinancialApprovalRequest(BCcDataId aFinancialApprovalRequestId) {
		BCiDaoManager daoManager = getDaoManager();
		BCiFinanceDAO financeDAO = daoManager.getFinanceDAO();

		BCcFinancialApprovalRequestEO financialApprovalRequestEO = financeDAO.getFinancialApprovalRequest(
				aFinancialApprovalRequestId,
				LockMode.NONE);

		return financialApprovalRequestEO;
	}

	/**
	 * Resolves financial approval type according to the financial approval type identifier
	 *
	 * @param aFinancialApprovalTypeId Financial approval type identifier
	 * @return Financial approvalType EO
	 */
	private BCcFinancialApprovalTypeEO resolveFinancialApprovalType(BCcDataId aFinancialApprovalTypeId) {
		BCiDaoManager daoManager = getDaoManager();
		BCiFinanceDAO financeDAO = daoManager.getFinanceDAO();

		BCcFinancialApprovalTypeEO financialApprovalTypeEO = financeDAO.getFinancialApprovalType(aFinancialApprovalTypeId, LockMode.NONE);

		return financialApprovalTypeEO;
	}

	/**
	 * Validates whether the financial approval type is accessible for the given user
	 *
	 * @param aSessionUser Session user
	 * @param aFinancialApprovalTypeEO Tested financial approval type
	 * @param aWritableAccess Indicates whether the access mode is for writing or read-only
	 * @return permission level
	 */
	private BCnPermissionLevel validateFinancialApprovalTypeAccess(
			BCiSessionUser aSessionUser,
			BCcFinancialApprovalTypeEO aFinancialApprovalTypeEO,
			boolean aWritableAccess) {

		BCnSecurityAccessType securityAccessType = BCsCommonSecurityUtils.validateMarketMandantDependentDataAccess(
				aSessionUser,
				aFinancialApprovalTypeEO);
		if (BCnSecurityAccessType.NONE.equals(securityAccessType)
				&& !aWritableAccess && aFinancialApprovalTypeEO.getMarket().isInternationalMarket()) {

			Map<BCcDataId, Set<BCcDataId>> marketMandantRestrictionMap = aSessionUser.getCurrentMarketMandantRestrictionMap();
			boolean mandantAccess = marketMandantRestrictionMap.isEmpty() || marketMandantRestrictionMap.values().stream()
					.anyMatch(aMandantIdSet -> aMandantIdSet == null || aMandantIdSet.contains(aFinancialApprovalTypeEO.getMandantId()));
			if (mandantAccess) {
				securityAccessType = BCnSecurityAccessType.READ_ONLY;
			}
		}
		if (BCnSecurityAccessType.WRITABLE.equals(securityAccessType)) {
			BCcFinancialApprovalTypeVersionEO financialApprovalTypeVersionEO = aFinancialApprovalTypeEO.getCurrentFinancialApprovalTypeVersion();
			if (BCnFinancialApprovalTypeState.OBSOLETE.equals(financialApprovalTypeVersionEO.getFinancialApprovalTypeState())) {
				securityAccessType = BCnSecurityAccessType.READ_ONLY;
			}
		}

		return resolvePermissionLevel(securityAccessType, aWritableAccess);
	}

	/**
	 * Resolves financial approval type authorization according to the financial approval type authorization  identifier
	 *
	 * @param aFinancialApprovalTypeAuthorizationId Financial approval type authorization  identifier
	 * @return Financial approval type authorization  EO
	 */
	private BCcFinancialApprovalTypeAuthorizationEO resolveFinancialApprovalTypeAuthorization(BCcDataId aFinancialApprovalTypeAuthorizationId) {
		BCiDaoManager daoManager = getDaoManager();
		BCiFinanceDAO financeDAO = daoManager.getFinanceDAO();

		BCcFinancialApprovalTypeAuthorizationEO financialApprovalTypeAuthorizationEO = financeDAO.getFinancialApprovalTypeAuthorization(
				aFinancialApprovalTypeAuthorizationId,
				LockMode.NONE);

		return financialApprovalTypeAuthorizationEO;
	}

	/**
	 * Validates whether the financial approval authorization rule is accessible for the given user
	 *
	 * @param aSessionUser Session user
	 * @param aFinancialApprovalAuthorizationRuleEO Tested financial approval authorization rule
	 * @param aWritableAccess Indicates whether the access mode is for writing or read-only
	 * @return permission level
	 */
	private BCnPermissionLevel validateFinancialApprovalAuthorizationRuleAccess(
			BCiSessionUser aSessionUser,
			BCcFinancialApprovalAuthorizationRuleEO aFinancialApprovalAuthorizationRuleEO,
			boolean aWritableAccess) {

		BCnSecurityAccessType securityAccessType;
		if (aSessionUser.isCurrentMarketInternational()) {
			securityAccessType = BCnSecurityAccessType.WRITABLE;
		}
		else {
			BCcFinancialApprovalAuthorizationRuleVersionEO ruleVersionEO = aFinancialApprovalAuthorizationRuleEO.getCurrentFinancialApprovalAuthorizationRuleVersion();
			Collection<BCcFinancialApprovalAuthorizationRuleMarketRestrictionEO> financialApprovalAuthorizationRuleMarketRestrictionCollection = ruleVersionEO.getFinancialApprovalAuthorizationRuleMarketRestrictionCollection();

			boolean marketAccess = financialApprovalAuthorizationRuleMarketRestrictionCollection.stream().anyMatch(e -> !BCnSecurityAccessType.NONE.equals(
					BCsCommonSecurityUtils.validateMarketDependentDataAccess(aSessionUser, e)));
			securityAccessType = marketAccess ? BCnSecurityAccessType.READ_ONLY : BCnSecurityAccessType.NONE;
		}

		return resolvePermissionLevel(securityAccessType, aWritableAccess);
	}

	/**
	 * Resolves financial approval authorizationRule authorization according to the financial approval authorizationRule authorization  identifier
	 *
	 * @param aFinancialApprovalAuthorizationRuleId Financial approval authorizationRule authorization  identifier
	 * @return Financial approval authorizationRule authorization  EO
	 */
	private BCcFinancialApprovalAuthorizationRuleEO resolveFinancialApprovalAuthorizationRule(BCcDataId aFinancialApprovalAuthorizationRuleId) {
		BCiDaoManager daoManager = getDaoManager();
		BCiFinanceDAO financeDAO = daoManager.getFinanceDAO();

		BCcFinancialApprovalAuthorizationRuleEO financialApprovalAuthorizationRuleEO = financeDAO.getFinancialApprovalAuthorizationRule(
				aFinancialApprovalAuthorizationRuleId,
				LockMode.NONE);

		return financialApprovalAuthorizationRuleEO;
	}

}
