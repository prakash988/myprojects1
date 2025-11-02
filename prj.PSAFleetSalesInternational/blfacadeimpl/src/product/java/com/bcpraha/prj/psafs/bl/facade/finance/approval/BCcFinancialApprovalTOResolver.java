package com.bcpraha.prj.psafs.bl.facade.finance.approval;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.BCcgdKeyValueOTO;
import com.bcpraha.common.common.BCcgdMessageOTO;
import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.BCiMessageOTO;
import com.bcpraha.common.common.BCigdMessageOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.enums.BCnMessageType;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;
import com.bcpraha.prj.psafs.bl.core.finance.BCiFinanceSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonTOResolver;
import com.bcpraha.prj.psafs.bl.facade.common.BCcDataModificationContext;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.request.BCcgdFinancialApprovalRequestDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.request.BCcgdFinancialApprovalRequestMessageOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.request.BCiFinancialApprovalRequestDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.request.BCiFinancialApprovalRequestMessageITO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.request.BCiFinancialApprovalRequestMessageOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.request.BCigdFinancialApprovalRequestDetailOTO;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.finance.BCiFinanceDAO;
import com.bcpraha.prj.psafs.dal.dao.resource.BCiResourceDAO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalAuthorizationGroupEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalRequestAuthorizationGroupEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalRequestEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalRequestMessageDocumentEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalRequestMessageEO;
import com.bcpraha.prj.psafs.dal.eo.resource.BCcDocumentEO;

/**
 * <p>
 * Title: {@link BCcFinancialApprovalTOResolver}
 * </p>
 * <p>
 * Description: Financial approval TO resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 31.08.2022 15:27
 */
@Service
public class BCcFinancialApprovalTOResolver extends BCcCommonTOResolver implements BCiFinancialApprovalTOResolver {

	@Autowired
	private BCiFinanceSecurityResolver financeSecurityResolver;

	@Autowired
	private BCcFinancialApprovalTOHelper financialApprovalTOHelper;

	@Override
	public BCiFinancialApprovalRequestDetailOTO getFinancialApprovalRequestDetail(
			BCiSessionUser aSessionUser, BCcFinancialApprovalRequestEO aFinancialApprovalRequestEO) {

		BCcFinancialApprovalEO financialApprovalEO = aFinancialApprovalRequestEO.getFinancialApproval();

		List<BCiFinancialApprovalRequestMessageOTO> messageList = new ArrayList<>();
		List<BCcFinancialApprovalRequestMessageEO> financialApprovalRequestMessageList = new ArrayList<>();
		aFinancialApprovalRequestEO.getFinancialApprovalRequestMessageCollection().stream()
				.sorted(Comparator.comparing(BCcFinancialApprovalRequestMessageEO::getCreatedAt))
				.forEach(aFinancialApprovalRequestMessageEO -> {
					financialApprovalRequestMessageList.add(aFinancialApprovalRequestMessageEO);
					messageList.add(financialApprovalTOHelper.fillFinancialApprovalRequestMessageOTO(
							new BCcgdFinancialApprovalRequestMessageOTO(),
							aFinancialApprovalRequestMessageEO));
				});

		if (financialApprovalRequestMessageList.isEmpty()) {
			throw new IllegalStateException(
					"Message for financialApprovalRequest[" + aFinancialApprovalRequestEO.getFinancialApprovalRequestId() + "] is missing!");
		}
		BCcFinancialApprovalRequestMessageEO latestMessage = financialApprovalRequestMessageList.get(
				financialApprovalRequestMessageList.size() - 1);

		BCcFinancialApprovalAuthorizationGroupEO creatorFinancialApprovalAuthorizationGroupEO = null;
		List<BCiKeyValueOTO<BCcDataId, String>> financialApprovalGroupList = new ArrayList<>();
		for (BCcFinancialApprovalRequestAuthorizationGroupEO financialApprovalRequestAuthorizationGroupEO : aFinancialApprovalRequestEO.getFinancialApprovalRequestAuthorizationGroupCollection()) {
			if (financialApprovalRequestAuthorizationGroupEO.isCreator()) {
				if (creatorFinancialApprovalAuthorizationGroupEO != null) {
					throw new IllegalStateException("Mutliple reuqest creators!");
				}
				creatorFinancialApprovalAuthorizationGroupEO = financialApprovalRequestAuthorizationGroupEO.getFinancialApprovalAuthorizationGroup();
			}
			else {
				financialApprovalGroupList.add(financialApprovalTOHelper.fillFinancialApprovalAuthorizationGroupKeyValueOTO(
						new BCcgdKeyValueOTO<>(),
						financialApprovalRequestAuthorizationGroupEO.getFinancialApprovalAuthorizationGroup(),
						financialApprovalEO));
			}
		}

		if (creatorFinancialApprovalAuthorizationGroupEO == null) {
			throw new IllegalStateException(
					"Cretor financialApprovalRequestAuthorizationGroup for financialApprovalRequest["
							+ aFinancialApprovalRequestEO.getFinancialApprovalRequestId()
							+ "] is missing!");
		}

		BCnPermissionLevel financialApprovalRequestMessageCreationPermissionLevel = financeSecurityResolver.resolveFinancialApprovalRequestMessageCreationPermissionLevel(
				aSessionUser,
				aFinancialApprovalRequestEO.getFinancialApprovalRequestId());

		BCigdFinancialApprovalRequestDetailOTO financialApprovalRequestDetailOTO = financialApprovalTOHelper.fillFinancialApprovalRequestDetailOTO(
				new BCcgdFinancialApprovalRequestDetailOTO(),
				aFinancialApprovalRequestEO,
				latestMessage,
				creatorFinancialApprovalAuthorizationGroupEO,
				financialApprovalGroupList,
				messageList,
				financialApprovalRequestMessageCreationPermissionLevel);

		return financialApprovalRequestDetailOTO;

	}

	@Override
	public BCcFinancialApprovalRequestMessageEO createFinancialApprovalRequestMessage(
			BCiFinancialApprovalRequestMessageITO aFinancialApprovalRequestMessageITO,
			BCcFinancialApprovalRequestEO aFinancialApprovalRequestEO,
			BCcFinancialApprovalAuthorizationGroupEO aFinancialApprovalAuthorizationGroupEO,
			BCcDataModificationContext aModificationContext) {

		BCiDaoManager daoManager = getDaoManager();
		BCiFinanceDAO financeDAO = daoManager.getFinanceDAO();

		BCcFinancialApprovalRequestMessageEO financialApprovalRequestMessageEO = new BCcFinancialApprovalRequestMessageEO();
		financialApprovalRequestMessageEO.setFinancialApprovalRequest(aFinancialApprovalRequestEO);
		financialApprovalRequestMessageEO.setMessage(aFinancialApprovalRequestMessageITO.getMessage());
		financialApprovalRequestMessageEO.setCreatedBy(aModificationContext.getModificationUser());
		financialApprovalRequestMessageEO.setCreatedAt(aModificationContext.getModificationDate());
		financialApprovalRequestMessageEO.setCreatedByAuthorizationGroup(aFinancialApprovalAuthorizationGroupEO);

		financeDAO.insertFinancialApprovalRequestMessage(financialApprovalRequestMessageEO);

		aFinancialApprovalRequestEO.setChangedBy(aModificationContext.getModificationUser());
		aFinancialApprovalRequestEO.setChangedAt(aModificationContext.getModificationDate());

		aFinancialApprovalRequestMessageITO.getDocumentIdList()
				.forEach(aDocumentId -> createFinancialApprovalRequestMessageDocument(aDocumentId, financialApprovalRequestMessageEO));

		return financialApprovalRequestMessageEO;

	}

	private void createFinancialApprovalRequestMessageDocument(
			BCcDataId aDocumentId,
			BCcFinancialApprovalRequestMessageEO aFinancialApprovalRequestMessageEO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiFinanceDAO financeDAO = daoManager.getFinanceDAO();
		BCiResourceDAO resourceDAO = daoManager.getResourceDAO();

		BCcDocumentEO documentEO = resourceDAO.getDocument(aDocumentId);

		BCcFinancialApprovalRequestMessageDocumentEO financialApprovalRequestMessageDocumentEO = new BCcFinancialApprovalRequestMessageDocumentEO();
		financialApprovalRequestMessageDocumentEO.setDocument(documentEO);
		financialApprovalRequestMessageDocumentEO.setFinancialApprovalRequestMessage(aFinancialApprovalRequestMessageEO);

		financeDAO.insertFinancialApprovalRequestMessageDocument(financialApprovalRequestMessageDocumentEO);
	}

	@Override
	public BCcFinancialApprovalAuthorizationGroupEO resolveCurrentUserFinancialApprovalAuthorizationGroup(
			BCiSessionUser aSessionUser,
			BCcFinancialApprovalEO aFinancialApprovalEO,
			boolean aFinancialApprovalAuthorizationGroupRequired) {

		BCiFinanceDAO financeDAO = getDaoManager().getFinanceDAO();

		BCcFinancialApprovalAuthorizationGroupEO financialApprovalAuthorizationGroupEO = null;
		if (BCsObjectUtils.objectsEqual(aSessionUser.getUserId(), aFinancialApprovalEO.getCreatedBy().getUserId())) {
			financialApprovalAuthorizationGroupEO = financeDAO.findFinancialApprovalCreatorAuthorizationGroup();
		}

		if (financialApprovalAuthorizationGroupEO == null) {
			financialApprovalAuthorizationGroupEO = financeDAO.findFinancialApprovalUserRoleDependantAuthorizationGroup(
					aFinancialApprovalEO.getFinancialApprovalId(),
					aSessionUser.getCurrentUserRole());
		}

		if (aFinancialApprovalAuthorizationGroupRequired && financialApprovalAuthorizationGroupEO == null) {
			throw new IllegalStateException("Authorization group does not exist for [" + aFinancialApprovalEO.getFinancialApprovalId() + "/"
					+ aSessionUser.getCurrentUserRole() + "]!");
		}

		return financialApprovalAuthorizationGroupEO;
	}

	@Override
	public BCiMessageOTO getFinancialApprovalCancellationMessage(BCcFinancialApprovalEO aFinancialApprovalEO) {

		BCigdMessageOTO messageOTO = financialApprovalTOHelper.fillMessageOTO(
				new BCcgdMessageOTO(),
				BCnMessageType.WARNING,
				BCsLocalizator.getText(BCrgPSAFSBundle.FINANCIALAPPROVAL_FACADE_CANCELLATIONMESSAGE));
		return messageOTO;
	}
}