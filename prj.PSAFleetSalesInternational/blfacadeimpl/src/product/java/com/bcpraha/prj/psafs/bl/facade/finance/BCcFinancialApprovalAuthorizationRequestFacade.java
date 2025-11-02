package com.bcpraha.prj.psafs.bl.facade.finance;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.spring.security.access.Authorize;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalAuthorizationState;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalState;
import com.bcpraha.prj.psafs.bl.common.to.finance.approval.request.BCiFinancialApprovalRequestItemOTO;
import com.bcpraha.prj.psafs.bl.core.extsys.BCnExternalSystemNotificationType;
import com.bcpraha.prj.psafs.bl.core.finance.BCiFinanceSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.finance.BCiFinancialApprovalCoreService;
import com.bcpraha.prj.psafs.bl.core.finance.BCiFinancialApprovalRequestSecurityCondition;
import com.bcpraha.prj.psafs.bl.core.finance.BCiFinancialApprovalSecurityCondition;
import com.bcpraha.prj.psafs.bl.core.metadata.BCcgdActionSecurityMetadata;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonFacade;
import com.bcpraha.prj.psafs.bl.facade.common.BCcDataModificationContext;
import com.bcpraha.prj.psafs.bl.facade.common.EntityLock;
import com.bcpraha.prj.psafs.bl.facade.finance.approval.BCiFinancialApprovalTOResolver;
import com.bcpraha.prj.psafs.bl.facade.finance.approval.authorization.BCcFinancialApprovalAuthorizationRequestTOHelper;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.request.BCcgdFinancialApprovalAuthorizationRequestItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.request.BCcgdFinancialApprovalAuthorizationRequestListOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.request.BCcgdFinancialApprovalAuthorizationRequestOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.request.BCcgdFinancialApprovalAuthorizationRequestSummaryItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.request.BCcgdFinancialApprovalAuthorizationRequestSummaryListOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.request.BCiFinancialApprovalAuthorizationRequestItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.request.BCiFinancialApprovalAuthorizationRequestListOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.request.BCiFinancialApprovalAuthorizationRequestOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.request.BCiFinancialApprovalAuthorizationRequestSummaryItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.request.BCiFinancialApprovalAuthorizationRequestSummaryListOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.request.BCigdFinancialApprovalAuthorizationRequestOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.request.BCigdFinancialApprovalAuthorizationRequestSummaryItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.request.BCnFinancialApprovalAuthorizationRequestFilterType;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.request.BCiFinancialApprovalRequestDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.request.BCiNewFinancialApprovalRequestMessageITO;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoConsts;
import com.bcpraha.prj.psafs.dal.dao.finance.BCiFinanceDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalAuthorizationEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalAuthorizationGroupEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalRequestEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalRequestMessageEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcCurrencyEO;

/**
 * <p>
 * Title: {@link BCcFinancialApprovalAuthorizationRequestFacade}
 * </p>
 * <p>
 * Description: Financial approval authorization request facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 09.08.2022 11:10
 */
@Service
public class BCcFinancialApprovalAuthorizationRequestFacade extends BCcCommonFacade
		implements BCiFinancialApprovalAuthorizationRequestFacade {

	private static final String FINANCIAL_APPROVAL_AUTHORIZATION_ID_PARAM_NAME = "aFinancialApprovalAuthorizationId";

	@Autowired
	private BCiFinancialApprovalCoreService financialApprovalCoreService;

	@Autowired
	private BCiFinanceSecurityResolver financeSecurityResolver;

	@Autowired
	private BCiFinancialApprovalTOResolver financialApprovalTOResolver;

	@Autowired
	private BCcFinancialApprovalAuthorizationRequestTOHelper financialApprovalAuthorizationRequestTOHelper;

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.FINANCE_SECURITY_ACTION.VIEW_FINANCIAL_APPROVAL_AUTHORIZATION_REQUEST_SUMMARY_LIST)
	public BCiFinancialApprovalAuthorizationRequestSummaryListOTO getFinancialApprovalAuthorizationRequestSummaryList() {

		BCiSessionUser sessionUser = getSessionUser();

		List<BCiFinancialApprovalAuthorizationRequestSummaryItemOTO> summaryList = Stream.of(BCnFinancialApprovalAuthorizationRequestFilterType.values())
				.map(e -> resolveFinancialApprovalAuthorizationRequestSummaryItemOTO(sessionUser, e))
				.collect(Collectors.toList());

		BCiFinancialApprovalAuthorizationRequestSummaryListOTO financialApprovalAuthorizationRequestSummaryListOTO = financialApprovalAuthorizationRequestTOHelper.fillFinancialApprovalAuthorizationRequestSummaryListOTO(
				new BCcgdFinancialApprovalAuthorizationRequestSummaryListOTO(),
				summaryList);
		return financialApprovalAuthorizationRequestSummaryListOTO;
	}

	private BCiFinancialApprovalAuthorizationRequestSummaryItemOTO resolveFinancialApprovalAuthorizationRequestSummaryItemOTO(
			BCiSessionUser aSessionUser,
			BCnFinancialApprovalAuthorizationRequestFilterType aFilterType) {

		BCiFinanceDAO financeDAO = getDaoManager().getFinanceDAO();

		Set<BCnFinancialApprovalState> financialApprovalStateSet = resolveFinancialApprovalStateSet(aFilterType);
		Set<BCnFinancialApprovalAuthorizationState> financialApprovalAuthorizationStateSet = resolveFinancialApprovalAuthorizationStateSet(
				aFilterType);

		BCiFinancialApprovalSecurityCondition financialApprovalSecurityCondition = financeSecurityResolver.resolveFinancialApprovalSecurityCondition(
				aSessionUser,
				null,
				false);

		Long financialApprovalAuthorizationCount = financeDAO.getFinancialApprovalAuthorizationCount(
				financialApprovalSecurityCondition.getMarketMandantCondition(),
				financialApprovalSecurityCondition.getIsConfidential(),
				null,
				aSessionUser.getCurrentUserRole(),
				financialApprovalStateSet,
				financialApprovalAuthorizationStateSet);

		BCigdFinancialApprovalAuthorizationRequestSummaryItemOTO financialApprovalAuthorizationRequestSummaryItemOTO = financialApprovalAuthorizationRequestTOHelper.fillFinancialApprovalAuthorizationRequestSummaryItemOTO(
				new BCcgdFinancialApprovalAuthorizationRequestSummaryItemOTO(),
				financialApprovalAuthorizationCount,
				aFilterType);

		return financialApprovalAuthorizationRequestSummaryItemOTO;
	}

	private Set<BCnFinancialApprovalAuthorizationState> resolveFinancialApprovalAuthorizationStateSet(
			BCnFinancialApprovalAuthorizationRequestFilterType aFilterType) {

		if (BCnFinancialApprovalAuthorizationRequestFilterType.PENDING.equals(aFilterType)) {
			return Set.of(BCnFinancialApprovalAuthorizationState.PENDING);
		}
		if (BCnFinancialApprovalAuthorizationRequestFilterType.OPEN.equals(aFilterType)) {
			return Set.of(
					BCnFinancialApprovalAuthorizationState.NONE,
					BCnFinancialApprovalAuthorizationState.EXPIRED,
					BCnFinancialApprovalAuthorizationState.ACCEPTED,
					BCnFinancialApprovalAuthorizationState.REFUSED);
		}
		if (BCnFinancialApprovalAuthorizationRequestFilterType.CLOSED.equals(aFilterType)) {
			return null;
		}

		throw new IllegalArgumentException("Unsupported filter type [" + aFilterType + "]!");
	}

	private Set<BCnFinancialApprovalState> resolveFinancialApprovalStateSet(
			BCnFinancialApprovalAuthorizationRequestFilterType aFilterType) {

		if (BCnFinancialApprovalAuthorizationRequestFilterType.PENDING.equals(aFilterType)) {
			return Set.of(BCnFinancialApprovalState.RUNNING);
		}
		if (BCnFinancialApprovalAuthorizationRequestFilterType.OPEN.equals(aFilterType)) {
			return Set.of(BCnFinancialApprovalState.RUNNING);
		}
		if (BCnFinancialApprovalAuthorizationRequestFilterType.CLOSED.equals(aFilterType)) {
			return Set.of(
					BCnFinancialApprovalState.APPROVED,
					BCnFinancialApprovalState.WON,
					BCnFinancialApprovalState.LOST,
					BCnFinancialApprovalState.REJECTED);
		}

		throw new IllegalArgumentException("Unsupported filter type [" + aFilterType + "]!");
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.FINANCE_SECURITY_ACTION.VIEW_FINANCIAL_APPROVAL_AUTHORIZATION_REQUEST_LIST)
	public BCiFinancialApprovalAuthorizationRequestListOTO getFinancialApprovalAuthorizationRequestList(
			BCnFinancialApprovalAuthorizationRequestFilterType aFilterType) {

		BCiFinanceDAO financeDAO = getDaoManager().getFinanceDAO();

		BCiFinancialApprovalSecurityCondition financialApprovalSecurityCondition = financeSecurityResolver.resolveFinancialApprovalSecurityCondition(
				getSessionUser(),
				null,
				false);

		List<BCcFinancialApprovalAuthorizationEO> financialApprovalAuthorizationList = financeDAO.getFinancialApprovalAuthorizationList(
				financialApprovalSecurityCondition.getMarketMandantCondition(),
				financialApprovalSecurityCondition.getIsConfidential(),
				getSessionUser().getCurrentUserRole(),
				resolveFinancialApprovalStateSet(aFilterType),
				resolveFinancialApprovalAuthorizationStateSet(aFilterType));

		List<BCiFinancialApprovalAuthorizationRequestItemOTO> requestList = financialApprovalAuthorizationList.stream().map(
				e -> financialApprovalAuthorizationRequestTOHelper.fillFinancialApprovalAuthorizationRequestItemOTO(
						new BCcgdFinancialApprovalAuthorizationRequestItemOTO(),
						e)).collect(Collectors.toList());

		BCiFinancialApprovalAuthorizationRequestListOTO financialApprovalAuthorizationRequestListOTO = financialApprovalAuthorizationRequestTOHelper.fillFinancialApprovalAuthorizationRequestListOTO(
				new BCcgdFinancialApprovalAuthorizationRequestListOTO(),
				aFilterType,
				requestList);
		return financialApprovalAuthorizationRequestListOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.FINANCE_SECURITY_ACTION.VIEW_FINANCIAL_APPROVAL_AUTHORIZATION_REQUEST, paramName = FINANCIAL_APPROVAL_AUTHORIZATION_ID_PARAM_NAME)
	public BCiFinancialApprovalAuthorizationRequestOTO getFinancialApprovalAuthorizationRequest(BCcDataId aFinancialApprovalAuthorizationId) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();
		BCiFinanceDAO financeDAO = daoManager.getFinanceDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcFinancialApprovalAuthorizationEO financialApprovalAuthorizationEO = financeDAO.getFinancialApprovalAuthorization(
				aFinancialApprovalAuthorizationId,
				LockMode.NONE);
		BCcFinancialApprovalEO financialApprovalEO = financialApprovalAuthorizationEO.getFinancialApprovalAuthorizationRankingGroup().getFinancialApproval();

		BCcCurrencyEO exchangeCurrencyEO = systemDAO.findCurrencyByIso3Code(BCsCommonDaoConsts.DEFAULT_FINANCIAL_APPROVAL_CURRENCY_ISO3_CODE);

		BCiFinancialApprovalRequestSecurityCondition financialApprovalRequestSecurityCondition = financeSecurityResolver.resolveFinancialApprovalRequestSecurityCondition(
				sessionUser, financialApprovalEO.getFinancialApprovalId(), false);
		List<BCiFinancialApprovalRequestItemOTO> financialApprovalRequestItemList = financeDAO.getFinancialApprovalRequestItemList(
				financialApprovalEO.getFinancialApprovalId(),
				financialApprovalRequestSecurityCondition.getFinancialApprovalAuthorizationGroupIdCollection(),
				null);

		BCnPermissionLevel financialApprovalAuthorizationModificationPermissionLevel = financeSecurityResolver.resolveFinancialApprovalAuthorizationModificationPermissionLevel(
				sessionUser,
				financialApprovalAuthorizationEO.getFinancialApprovalAuthorizationId());

		BCigdFinancialApprovalAuthorizationRequestOTO financialApprovalAuthorizationRequestOTO = financialApprovalAuthorizationRequestTOHelper.fillFinancialApprovalAuthorizationRequestOTO(
				new BCcgdFinancialApprovalAuthorizationRequestOTO(),
				financialApprovalAuthorizationEO,
				exchangeCurrencyEO,
				financialApprovalRequestItemList, financialApprovalAuthorizationModificationPermissionLevel);
		return financialApprovalAuthorizationRequestOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.FINANCE_SECURITY_ACTION.MODIFY_FINANCIAL_APPROVAL_AUTHORIZATION, paramName = FINANCIAL_APPROVAL_AUTHORIZATION_ID_PARAM_NAME)
	@EntityLock(entityClass = BCcFinancialApprovalAuthorizationEO.class, idParamName = FINANCIAL_APPROVAL_AUTHORIZATION_ID_PARAM_NAME)
	public void acceptFinancialApprovalAuthorizationRequest(BCcDataId aFinancialApprovalAuthorizationId, String aComment) {

		BCiSessionUser sessionUser = getSessionUser();

		updateFinancialApprovalAuthorizationRequestData(
				sessionUser,
				aFinancialApprovalAuthorizationId,
				BCnFinancialApprovalAuthorizationState.ACCEPTED,
				aComment);
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.FINANCE_SECURITY_ACTION.MODIFY_FINANCIAL_APPROVAL_AUTHORIZATION, paramName = FINANCIAL_APPROVAL_AUTHORIZATION_ID_PARAM_NAME)
	@EntityLock(entityClass = BCcFinancialApprovalAuthorizationEO.class, idParamName = FINANCIAL_APPROVAL_AUTHORIZATION_ID_PARAM_NAME)
	public void rejectFinancialApprovalAuthorizationRequest(BCcDataId aFinancialApprovalAuthorizationId, String aComment) {

		BCiSessionUser sessionUser = getSessionUser();

		updateFinancialApprovalAuthorizationRequestData(
				sessionUser,
				aFinancialApprovalAuthorizationId,
				BCnFinancialApprovalAuthorizationState.REFUSED,
				aComment);
	}

	private void updateFinancialApprovalAuthorizationRequestData(
			BCiSessionUser aSessionUser,
			BCcDataId aFinancialApprovalAuthorizationId,
			BCnFinancialApprovalAuthorizationState aFinancialApprovalAuthorizationState,
			String aComment) {

		BCiDaoManager daoManager = getDaoManager();
		BCiFinanceDAO financeDAO = daoManager.getFinanceDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcFinancialApprovalAuthorizationEO financialApprovalAuthorizationEO = financeDAO.getFinancialApprovalAuthorization(
				aFinancialApprovalAuthorizationId,
				LockMode.PESSIMISTIC_WRITE);

		boolean changed = updateValue(
				aComment,
				financialApprovalAuthorizationEO.getComment(),
				financialApprovalAuthorizationEO::setComment,
				false);

		changed = updateValue(
				aFinancialApprovalAuthorizationState,
				financialApprovalAuthorizationEO.getAuthorizationState(),
				financialApprovalAuthorizationEO::setAuthorizationState,
				changed);

		if (changed) {

			BCcDataModificationContext modificationContext = createModificationContext(aSessionUser);

			financialApprovalAuthorizationEO.setChangedBy(modificationContext.getModificationUser());
			financialApprovalAuthorizationEO.setChangedAt(modificationContext.getModificationDate());

			financialApprovalCoreService.updateFinancialApprovalAuthorizations(
					modificationContext,
					financialApprovalAuthorizationEO.getFinancialApprovalAuthorizationRankingGroup().getFinancialApproval().getFinancialApprovalId());
			getExternalSystemNotifier().notifyExternalSystem(
					BCnExternalSystemNotificationType.FINANCIAL_APPROVAL_AUTHORIZATION_UPDATE,
					financialApprovalAuthorizationEO.getFinancialApprovalAuthorizationId());
		}
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.FINANCE_SECURITY_ACTION.VIEW_FINANCIAL_APPROVAL_REQUEST, paramName = "aFinancialApprovalRequestId")
	public BCiFinancialApprovalRequestDetailOTO getFinancialApprovalRequestDetail(
			BCcDataId aFinancialApprovalRequestId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiFinanceDAO financeDAO = daoManager.getFinanceDAO();

		BCcFinancialApprovalRequestEO financialApprovalRequestEO = financeDAO.getFinancialApprovalRequest(
				aFinancialApprovalRequestId,
				LockMode.NONE);

		BCiFinancialApprovalRequestDetailOTO financialApprovalRequestDetailOTO = financialApprovalTOResolver.getFinancialApprovalRequestDetail(
				getSessionUser(),
				financialApprovalRequestEO);

		return financialApprovalRequestDetailOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.FINANCE_SECURITY_ACTION.CREATE_FINANCIAL_APPROVAL_REQUEST_MESSAGE, paramName = "aNewFinancialApprovalRequestMessageITO.financialApprovalRequestId")
	@EntityLock(entityClass = BCcFinancialApprovalRequestEO.class, idParamName = "aNewFinancialApprovalRequestMessageITO.financialApprovalRequestId")
	public BCcDataId createFinancialApprovalRequestMessage(BCiNewFinancialApprovalRequestMessageITO aNewFinancialApprovalRequestMessageITO) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiFinanceDAO financeDAO = daoManager.getFinanceDAO();

		BCcDataModificationContext modificationContext = createModificationContext(sessionUser);
		BCcFinancialApprovalRequestEO financialApprovalRequestEO = financeDAO.getFinancialApprovalRequest(
				aNewFinancialApprovalRequestMessageITO.getFinancialApprovalRequestId(),
				LockMode.PESSIMISTIC_WRITE);

		BCcFinancialApprovalAuthorizationGroupEO financialApprovalAuthorizationGroupEO = financialApprovalTOResolver.resolveCurrentUserFinancialApprovalAuthorizationGroup(
				sessionUser,
				financialApprovalRequestEO.getFinancialApproval(),
				true);
		BCcFinancialApprovalRequestMessageEO financialApprovalRequestMessageEO = financialApprovalTOResolver.createFinancialApprovalRequestMessage(
				aNewFinancialApprovalRequestMessageITO,
				financialApprovalRequestEO,
				financialApprovalAuthorizationGroupEO,
				modificationContext);
		return financialApprovalRequestMessageEO.getFinancialApprovalRequestMessageId();
	}
}
