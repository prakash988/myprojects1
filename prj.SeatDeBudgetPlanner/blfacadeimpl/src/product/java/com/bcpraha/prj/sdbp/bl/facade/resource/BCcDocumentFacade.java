package com.bcpraha.prj.sdbp.bl.facade.resource;

import java.util.List;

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
import com.bcpraha.prj.sdbp.bl.common.to.resource.BCiDocumentReferenceItemOTO;
import com.bcpraha.prj.sdbp.bl.core.budget.BCiBudgetSecurityResolver;
import com.bcpraha.prj.sdbp.bl.core.extsys.BCiExternalSystemSecurityResolver;
import com.bcpraha.prj.sdbp.bl.core.metadata.BCcgdActionSecurityMetadata;
import com.bcpraha.prj.sdbp.bl.core.planning.monetary.action.BCiPromoteActionSecurityResolver;
import com.bcpraha.prj.sdbp.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.sdbp.bl.facade.common.BCcCommonFacade;
import com.bcpraha.prj.sdbp.dal.dao.resource.BCiResourceDAO;
import com.bcpraha.prj.sdbp.dal.eo.resource.BCcDocumentEO;
import com.bcpraha.prj.sdbp.dal.eo.system.BCcUserEO;

/**
 * <p>
 * Title: {@link BCcDocumentFacade}
 * </p>
 * <p>
 * Description: Document facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 367 $
 * @date 16.2.2016 21:29:06
 */
@Service
public class BCcDocumentFacade extends BCcCommonFacade implements BCiDocumentFacade {

	@Autowired
	private BCiDocumentTOResolver documentTOResolver;

	@Autowired
	private BCiPromoteActionSecurityResolver promoteActionSecurityResolver;

	@Autowired
	private BCiBudgetSecurityResolver budgetSecurityResolver;

	@Autowired
	private BCiExternalSystemSecurityResolver externalSystemSecurityResolver;

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public BCiDocumentOTO getDocument(BCcDataId aDocumentId) {

		validateDocumentAccess(getSessionUser(), aDocumentId);

		BCiDocumentOTO documentOTO = documentTOResolver.getDocument(aDocumentId);
		getEventLoggingScheduler().scheduleDocumentDownloadLogEvent(aDocumentId);
		return documentOTO;
	}

	private void validateDocumentAccess(BCiSessionUser aSessionUser, BCcDataId aDocumentId) {

		BCiResourceDAO resourceDAO = getDaoManager().getResourceDAO();

		List<BCiDocumentReferenceItemOTO> documentReferenceItemList = resourceDAO.getDocumentReferenceItemList(aDocumentId);

		if (documentReferenceItemList.isEmpty()) {
			throw new BCxDataNotFoundException("The document [" + aDocumentId + "] was not found!");
		}

		boolean isDocumentReferenced = false;
		for (BCiDocumentReferenceItemOTO documentReferenceItemOTO : documentReferenceItemList) {
			BCcDataId baselineBudgetId = documentReferenceItemOTO.getBaselineBudgetId();
			if (baselineBudgetId != null) {
				isDocumentReferenced = true;
				BCnPermissionLevel permissionLevel = budgetSecurityResolver.resolveBaselineBudgetDocumentDownloadingPermissionLevel(
						aSessionUser,
						baselineBudgetId);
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
			BCcDataId promoteActionDocumentId = documentReferenceItemOTO.getPromoteActionDocumentId();
			if (promoteActionDocumentId != null) {
				isDocumentReferenced = true;
				BCnPermissionLevel permissionLevel = promoteActionSecurityResolver.resolvePromoteActionDocumentDownloadingPermissionLevel(
						aSessionUser,
						promoteActionDocumentId);
				if (BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
					return;
				}
			}
			BCcDataId promoteActionSectionDocumentId = documentReferenceItemOTO.getPromoteActionSectionDocumentId();
			if (promoteActionSectionDocumentId != null) {
				isDocumentReferenced = true;
				BCnPermissionLevel permissionLevel = promoteActionSecurityResolver.resolvePromoteActionSelectionDocumentDownloadingPermissionLevel(
						aSessionUser,
						promoteActionSectionDocumentId);
				if (BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
					return;
				}
			}
		}

		if (!isDocumentReferenced) {
			BCcDocumentEO documentEO = resourceDAO.getDocument(aDocumentId);
			BCcUserEO createUserEO = documentEO.getCreateUser();

			if (createUserEO == null || BCsObjectUtils.objectsEqual(aSessionUser.getUserId(), createUserEO.getUserId())) {
				return;
			}
		}

		throw new AccessDeniedException("User can not download the document!");
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public BCcDataId uploadDocument(BCiDocumentITO aNewDocumentITO) {

		BCcDataId documentId = documentTOResolver.uploadDocument(aNewDocumentITO, true);
		getEventLoggingScheduler().scheduleDocumentUploadLogEvent(documentId);
		return documentId;
	}

}
