package com.bcpraha.prj.psafs.bl.facade.resource;

import java.util.List;

import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bcpraha.common.common.BCiDocumentITO;
import com.bcpraha.common.common.BCiDocumentOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.spring.security.access.Authorize;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.common.util.exception.BCxDataNotFoundException;
import com.bcpraha.prj.psafs.bl.common.to.resource.BCiDocumentReferenceItemOTO;
import com.bcpraha.prj.psafs.bl.core.contact.BCiContactSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.customer.BCiCustomerSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.dealer.BCiDealerSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.extsys.BCiExternalSystemSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.finance.BCiFinanceSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.metadata.BCcgdActionSecurityMetadata;
import com.bcpraha.prj.psafs.bl.core.protocol.BCiProtocolSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.core.system.BCiSystemSecurityResolver;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonFacade;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.protocol.BCiProtocolDAO;
import com.bcpraha.prj.psafs.dal.dao.resource.BCiResourceDAO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolBaseConditionHistoryEO;
import com.bcpraha.prj.psafs.dal.eo.resource.BCcDocumentEO;

/**
 * <p>Title: {@link BCcDocumentFacade}</p>
 * <p>Description: Document facade</p>
 * <p>Copyright: Copyright (c) 2013 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @version $Rev$
 * @date 11.2.2013 16:32:06
 */
@Service
public class BCcDocumentFacade extends BCcCommonFacade implements BCiDocumentFacade {

	@Autowired
	private BCiDocumentTOResolver documentTOResolver;

	@Autowired
	private BCiContactSecurityResolver contactSecurityResolver;

	@Autowired
	private BCiCustomerSecurityResolver customerSecurityResolver;

	@Autowired
	private BCiDealerSecurityResolver dealerSecurityResolver;

	@Autowired
	private BCiExternalSystemSecurityResolver externalSystemSecurityResolver;

	@Autowired
	private BCiFinanceSecurityResolver financeSecurityResolver;

	@Autowired
	private BCiProtocolSecurityResolver protocolSecurityResolver;

	@Autowired
	private BCiSystemSecurityResolver systemSecurityResolver;

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public BCiDocumentOTO getDocument(BCcDataId aDocumentId) {

		validateDocumentDownload(getSessionUser(), aDocumentId);

		BCiDocumentOTO documentOTO = documentTOResolver.getDocument(aDocumentId);
		return documentOTO;
	}

	private void validateDocumentDownload(BCiSessionUser aSessionUser, BCcDataId aDocumentId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiResourceDAO resourceDAO = daoManager.getResourceDAO();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		List<BCiDocumentReferenceItemOTO> documentReferenceItemList = resourceDAO.getDocumentReferenceItemList(aDocumentId);

		if (documentReferenceItemList.isEmpty()) {
			throw new BCxDataNotFoundException("The document [" + aDocumentId + "] was not found!");
		}

		boolean isDocumentReferenced = false;
		for (BCiDocumentReferenceItemOTO documentReferenceItemOTO : documentReferenceItemList) {
			BCcDataId contactDocumentId = documentReferenceItemOTO.getContactDocumentId();
			if (contactDocumentId != null) {
				isDocumentReferenced = true;
				BCnPermissionLevel permissionLevel = contactSecurityResolver.resolveContactDocumentDownloadingPermissionLevel(
						aSessionUser,
						contactDocumentId);
				if (BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
					return;
				}
			}

			BCcDataId customerDocumentId = documentReferenceItemOTO.getCustomerDocumentId();
			if (customerDocumentId != null) {
				isDocumentReferenced = true;
				BCnPermissionLevel permissionLevel = customerSecurityResolver.resolveCustomerDocumentDownloadingPermissionLevel(
						aSessionUser,
						customerDocumentId);
				if (BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
					return;
				}
			}

			BCcDataId customerId = documentReferenceItemOTO.getCustomerId();
			if (customerId != null) {
				isDocumentReferenced = true;
				BCnPermissionLevel permissionLevel = customerSecurityResolver.resolveExternalSlaveCustomerDocumentDownloadingPermissionLevel(
						aSessionUser,
						customerId);
				if (BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
					return;
				}
			}

			BCcDataId customerReportDocumentId = documentReferenceItemOTO.getCustomerReportDocumentId();
			if (customerReportDocumentId != null) {
				isDocumentReferenced = true;
				BCnPermissionLevel permissionLevel = customerSecurityResolver.resolveCustomerReportDocumentDownloadingPermissionLevel(
						aSessionUser,
						customerReportDocumentId);
				if (BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
					return;
				}
			}

			BCcDataId dealerDocumentId = documentReferenceItemOTO.getDealerDocumentId();
			if (dealerDocumentId != null) {
				isDocumentReferenced = true;
				BCnPermissionLevel permissionLevel = dealerSecurityResolver.resolveDealerDocumentDownloadingPermissionLevel(
						aSessionUser,
						dealerDocumentId);
				if (BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
					return;
				}
			}

			BCcDataId externalSystemLogId = documentReferenceItemOTO.getExternalSystemLogId();
			if (externalSystemLogId != null) {
				isDocumentReferenced = true;
				BCnPermissionLevel permissionLevel = externalSystemSecurityResolver.resolveExternalSystemLogDocumentDownloadingPermissionLevel(
						aSessionUser,
						externalSystemLogId);
				if (BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
					return;
				}
			}

			BCcDataId financialApprovalDocumentId = documentReferenceItemOTO.getFinancialApprovalDocumentId();
			if (financialApprovalDocumentId != null) {
				isDocumentReferenced = true;
				BCnPermissionLevel permissionLevel = financeSecurityResolver.resolveFinancialApprovalDocumentDownloadingPermissionLevel(
						aSessionUser,
						financialApprovalDocumentId);
				if (BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
					return;
				}
			}

			BCcDataId financialApprovalRequestMessageDocumentId = documentReferenceItemOTO.getFinancialApprovalRequestMessageDocumentId();
			if (financialApprovalRequestMessageDocumentId != null) {
				isDocumentReferenced = true;
				BCnPermissionLevel permissionLevel = financeSecurityResolver.resolveFinancialApprovalRequestMessageDocumentDownloadingPermissionLevel(
						aSessionUser,
						financialApprovalRequestMessageDocumentId);
				if (BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
					return;
				}
			}

			BCcDataId protocolBaseConditionId = documentReferenceItemOTO.getProtocolBaseConditionId();
			if (protocolBaseConditionId != null) {
				isDocumentReferenced = true;
				BCnPermissionLevel permissionLevel = protocolSecurityResolver.resolveProtocolBaseConditionBaseDownloadingPermissionLevel(
						aSessionUser,
						protocolBaseConditionId);
				if (BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
					return;
				}
			}

			BCcDataId protocolBaseConditionHistoryId = documentReferenceItemOTO.getProtocolBaseConditionHistoryId();
			if (protocolBaseConditionHistoryId != null) {
				isDocumentReferenced = true;

				BCcProtocolBaseConditionHistoryEO protocolBaseConditionHistoryEO = protocolDAO.getProtocolBaseConditionHistory(
						protocolBaseConditionHistoryId,
						LockMode.NONE);

				BCnPermissionLevel permissionLevel = protocolSecurityResolver.resolveProtocolBaseConditionBaseDownloadingPermissionLevel(
						aSessionUser,
						protocolBaseConditionHistoryEO.getProtocolBaseCondition().getProtocolBaseConditionId());
				if (BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
					return;
				}
			}

			BCcDataId protocolMassOperationId = documentReferenceItemOTO.getProtocolMassOperationId();
			if (protocolMassOperationId != null) {
				isDocumentReferenced = true;
				BCnPermissionLevel permissionLevel = protocolSecurityResolver.resolveProtocolMassOperationDocumentDownloadingPermissionLevel(
						aSessionUser,
						protocolMassOperationId);
				if (BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
					return;
				}
			}

			BCcDataId profitabilityStudyId = documentReferenceItemOTO.getProfitabilityStudyId();
			if (profitabilityStudyId != null) {
				isDocumentReferenced = true;
				BCnPermissionLevel permissionLevel = protocolSecurityResolver.resolveProfitabilityStudyDealSheetDownloadingPermissionLevel(
						aSessionUser,
						profitabilityStudyId);
				if (BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
					return;
				}
			}

			BCcDataId protocolSolicitationDocumentId = documentReferenceItemOTO.getProtocolSolicitationDocumentId();
			if (protocolSolicitationDocumentId != null) {
				isDocumentReferenced = true;
				BCnPermissionLevel permissionLevel = protocolSecurityResolver.resolveProtocolRequestSolicitationDocumentDownloadingPermissionLevel(
						aSessionUser,
						protocolSolicitationDocumentId);
				if (BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
					return;
				}
			}
		}

		if (!isDocumentReferenced) {
			BCcDocumentEO documentEO = resourceDAO.getDocument(aDocumentId);

			BCcDataId createUserId = documentEO.getCreateUserId();

			if (createUserId == null || BCsObjectUtils.objectsEqual(aSessionUser.getUserId(), createUserId)) {
				return;
			}
		}

		throw new AccessDeniedException("User can not download the document!");
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public BCcDataId uploadDocument(BCiDocumentITO aNewDocumentITO) {

		BCcDataId documentId = documentTOResolver.uploadDocument(aNewDocumentITO);
		return documentId;
	}

}
