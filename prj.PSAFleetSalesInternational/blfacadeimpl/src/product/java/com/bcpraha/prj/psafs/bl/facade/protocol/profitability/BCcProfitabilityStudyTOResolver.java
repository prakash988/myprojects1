package com.bcpraha.prj.psafs.bl.facade.protocol.profitability;

import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.BCcgdMessageOTO;
import com.bcpraha.common.common.BCiMessageOTO;
import com.bcpraha.common.common.BCigdMessageOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.enums.BCnMessageType;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalState;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProfitabilityStudyState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolProfitabilityStudyState;
import com.bcpraha.prj.psafs.bl.core.extsys.BCiExternalProviderManager;
import com.bcpraha.prj.psafs.bl.core.extsys.contrib.BCiExternalContribProvider;
import com.bcpraha.prj.psafs.bl.core.finance.BCiFinanceSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.protocol.BCiProtocolSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonTOResolver;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.profitability.BCcgdProfitabilityStudyDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.profitability.BCcgdProfitabilityStudyInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.profitability.BCcgdProfitabilityStudyItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.profitability.BCiProfitabilityStudyDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.profitability.BCiProfitabilityStudyInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.profitability.BCiProfitabilityStudyItemOTO;
import com.bcpraha.prj.psafs.dal.dao.protocol.BCiProtocolDAO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProfitabilityStudyEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestEO;

/**
 * <p>
 * Title: {@link BCcProfitabilityStudyTOResolver}
 * </p>
 * <p>
 * Description: Profitability study
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 25.06.2021 17:54
 */
@Service
public class BCcProfitabilityStudyTOResolver extends BCcCommonTOResolver implements BCiProfitabilityStudyTOResolver {

	@Autowired
	private BCcProfitabilityStudyTOHelper profitabilityStudyTOHelper;

	@Autowired
	private BCiProtocolSecurityResolver protocolSecurityResolver;

	@Autowired
	private BCiFinanceSecurityResolver financeSecurityResolver;

	@Autowired
	private BCiExternalProviderManager externalProviderManager;

	@Override
	public BCiProfitabilityStudyDataOTO getProfitabilityStudyData(
			BCiSessionUser aSessionUser,
			BCcProtocolEO aProtocolEO,
			boolean aIsCurrentProfitabilityStudyInvalid) {

		BCcProfitabilityStudyEO currentProfitabilityStudyEO;
		BCnProtocolProfitabilityStudyState protocolProfitabilityStudyState;
		Collection<BCcProfitabilityStudyEO> profitabilityStudyCollection;
		if (aIsCurrentProfitabilityStudyInvalid) {
			currentProfitabilityStudyEO = null;
			protocolProfitabilityStudyState = BCnProtocolProfitabilityStudyState.NOT_STARTED;
			profitabilityStudyCollection = aProtocolEO.getProfitabilityStudyCollection();
		}
		else {
			currentProfitabilityStudyEO = aProtocolEO.getCurrentProfitabilityStudy();

			protocolProfitabilityStudyState = resolveProtocolProfitabilityStudyState(currentProfitabilityStudyEO);

			profitabilityStudyCollection = aProtocolEO.getProfitabilityStudyCollection().stream()
					.filter(BCcProfitabilityStudyEO::isHistoricalProtocolProfitabilityStudy)
					.collect(Collectors.toList());
		}

		BCiProfitabilityStudyDataOTO profitabilityStudyDataOTO = resolveProfitabilityStudyData(
				aSessionUser,
				aProtocolEO.getProtocolId(),
				null,
				currentProfitabilityStudyEO,
				protocolProfitabilityStudyState,
				profitabilityStudyCollection);

		return profitabilityStudyDataOTO;
	}

	@Override
	public BCiProfitabilityStudyDataOTO getProfitabilityStudyData(BCiSessionUser aSessionUser, BCcProtocolRequestEO aProtocolRequestEO) {

		BCcProfitabilityStudyEO currentProfitabilityStudyEO = aProtocolRequestEO.getCurrentProfitabilityStudy();
		BCnProtocolProfitabilityStudyState protocolProfitabilityStudyState = resolveProtocolProfitabilityStudyState(currentProfitabilityStudyEO);

		Collection<BCcProfitabilityStudyEO> profitabilityStudyCollection;
		if (currentProfitabilityStudyEO != null) {
			profitabilityStudyCollection = aProtocolRequestEO.getProfitabilityStudyCollection().stream()
					.filter(e -> !BCsObjectUtils.objectsEqual(e.getProfitabilityStudyId(), currentProfitabilityStudyEO.getProfitabilityStudyId()))
					.collect(Collectors.toList());
		}
		else {
			profitabilityStudyCollection = aProtocolRequestEO.getProfitabilityStudyCollection();
		}

		BCiProfitabilityStudyDataOTO profitabilityStudyDataOTO = resolveProfitabilityStudyData(
				aSessionUser,
				aProtocolRequestEO.getProtocol().getProtocolId(),
				aProtocolRequestEO.getProtocolRequestId(),
				currentProfitabilityStudyEO,
				protocolProfitabilityStudyState,
				profitabilityStudyCollection);
		return profitabilityStudyDataOTO;
	}

	private BCiProfitabilityStudyDataOTO resolveProfitabilityStudyData(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolId,
			BCcDataId aProtocolRequestId,
			BCcProfitabilityStudyEO aCurrentProfitabilityStudyEO,
			BCnProtocolProfitabilityStudyState aProtocolProfitabilityStudyState,
			Collection<BCcProfitabilityStudyEO> aProfitabilityStudyCollection) {

		BCiExternalContribProvider contribProvider = externalProviderManager.getContribProvider();

		BCcDataId currentProfitabilityStudyId = null;
		Date expiredAt = null;
		BCiProfitabilityStudyInfoOTO currentProfitabilityStudyOTO = null;
		BCcFinancialApprovalEO currentFinancialApprovalEO = null;
		if (aCurrentProfitabilityStudyEO != null) {
			currentProfitabilityStudyId = aCurrentProfitabilityStudyEO.getProfitabilityStudyId();
			expiredAt = aCurrentProfitabilityStudyEO.getExpiredAt();

			String externalProfitabilityStudyUrl = contribProvider.getExternalProfitabilityStudyUrl(aCurrentProfitabilityStudyEO.getProfitabilityStudyId());
			currentProfitabilityStudyOTO = profitabilityStudyTOHelper.fillProfitabilityStudyInfoOTO(
					new BCcgdProfitabilityStudyInfoOTO(),
					aCurrentProfitabilityStudyEO,
					externalProfitabilityStudyUrl);

			currentFinancialApprovalEO = resolveFinancialApproval(aCurrentProfitabilityStudyEO);
		}

		if (currentFinancialApprovalEO == null) {
			BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
			if (aProtocolRequestId != null) {
				BCcProtocolRequestEO protocolRequestEO = protocolDAO.getProtocolRequest(aProtocolRequestId, LockMode.NONE);
				currentFinancialApprovalEO = protocolRequestEO.getCurrentFinancialApproval();
			}
			else if (aProtocolId != null) {
				BCcProtocolEO protocolEO = protocolDAO.getProtocol(aProtocolId, LockMode.NONE);
				currentFinancialApprovalEO = protocolEO.getCurrentFinancialApproval();
			}
			if (currentFinancialApprovalEO != null
					&& BCnFinancialApprovalState.CANCELED.equals(currentFinancialApprovalEO.getFinancialApprovalState())) {
				currentFinancialApprovalEO = null;
			}
		}

		List<BCiProfitabilityStudyItemOTO> profitabilityStudyItemList = aProfitabilityStudyCollection.stream()
				.map(aProfitabilityStudyEO -> profitabilityStudyTOHelper.fillProfitabilityStudyItemOTO(
						new BCcgdProfitabilityStudyItemOTO(),
						aProfitabilityStudyEO,
						contribProvider.getExternalProfitabilityStudyUrl(aProfitabilityStudyEO.getProfitabilityStudyId())))
				.collect(Collectors.toList());

		BCnPermissionLevel profitabilityStudyDataViewingPermissionLevel = protocolSecurityResolver.resolveProfitabilityStudyDataViewingPermissionLevel(
				aSessionUser,
				aProtocolId,
				aProtocolRequestId,
				true);
		BCnPermissionLevel profitabilityStudyCreationPermissionLevel = protocolSecurityResolver.resolveProfitabilityStudyCreationPermissionLevel(
				aSessionUser, aProtocolId, aProtocolRequestId);
		BCnPermissionLevel profitabilityStudyManualCreationPermissionLevel = protocolSecurityResolver.resolveProfitabilityStudyManualCreationPermissionLevel(
				aSessionUser,
				aProtocolId,
				aProtocolRequestId);
		BCnPermissionLevel profitabilityStudyAutomaticCreationPermissionLevel = protocolSecurityResolver.resolveProfitabilityStudyAutomaticCreationPermissionLevel(
				aSessionUser,
				aProtocolId,
				aProtocolRequestId);
		BCnPermissionLevel profitabilityStudyDataUpdateSchedulingPermissionLevel = protocolSecurityResolver.resolveProfitabilityStudyDataUpdateSchedulingPermissionLevel(
				aSessionUser,
				currentProfitabilityStudyId);
		BCnPermissionLevel externalProfitabilityStudyViewingPermissionLevel = protocolSecurityResolver.resolveExternalProfitabilityStudyViewingPermissionLevel(
				aSessionUser,
				currentProfitabilityStudyId);
		BCnPermissionLevel profitabilityStudyMessageListViewingPermissionLevel = protocolSecurityResolver.resolveProfitabilityStudyMessageListViewingPermissionLevel(
				aSessionUser,
				currentProfitabilityStudyId);
		BCnPermissionLevel financialApprovalCreationPermissionLevel = financeSecurityResolver.resolveFinancialApprovalCreationPermissionLevel(
				aSessionUser,
				aProtocolId,
				aProtocolRequestId,
				currentProfitabilityStudyId);
		BCnPermissionLevel financialApprovalViewingPermissionLevel =
				currentFinancialApprovalEO != null ? financeSecurityResolver.resolveFinancialApprovalViewingPermissionLevel(
						aSessionUser,
						currentFinancialApprovalEO.getFinancialApprovalId()) : BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel protocolFinancialApprovalStateFieldViewingPermissionLevel = protocolSecurityResolver.resolveProtocolFinancialApprovalDataViewingPermissionLevel(
				aSessionUser,
				aProtocolId,
				aProtocolRequestId);

		BCiProfitabilityStudyDataOTO profitabilityStudyDataOTO = profitabilityStudyTOHelper.fillProfitabilityStudyDataOTO(
				new BCcgdProfitabilityStudyDataOTO(),
				currentProfitabilityStudyOTO,
				aProtocolProfitabilityStudyState,
				expiredAt,
				profitabilityStudyItemList,
				currentFinancialApprovalEO,
				profitabilityStudyDataViewingPermissionLevel,
				profitabilityStudyCreationPermissionLevel,
				profitabilityStudyManualCreationPermissionLevel,
				profitabilityStudyAutomaticCreationPermissionLevel,
				profitabilityStudyDataUpdateSchedulingPermissionLevel,
				externalProfitabilityStudyViewingPermissionLevel,
				profitabilityStudyMessageListViewingPermissionLevel,
				protocolFinancialApprovalStateFieldViewingPermissionLevel,
				financialApprovalCreationPermissionLevel,
				financialApprovalViewingPermissionLevel);

		return profitabilityStudyDataOTO;
	}

	private BCcFinancialApprovalEO resolveFinancialApproval(BCcProfitabilityStudyEO aProfitabilityStudyEO) {

		BCcFinancialApprovalEO lastFinancialApprovalEO = null;
		for (BCcFinancialApprovalEO financialApprovalEO : aProfitabilityStudyEO.getFinancialApprovalCollection()) {
			if (financialApprovalEO.getFinancialApprovalState().isOpen()) {
				return financialApprovalEO;
			}
			if (BCnFinancialApprovalState.CANCELED.equals(financialApprovalEO.getFinancialApprovalState())) {
				continue;
			}
			if (lastFinancialApprovalEO == null || lastFinancialApprovalEO.getChangedAt() == null
					|| (financialApprovalEO.getChangedAt() != null
					&& financialApprovalEO.getChangedAt().compareTo(lastFinancialApprovalEO.getChangeDate()) > 0)) {
				lastFinancialApprovalEO = financialApprovalEO;
			}
		}

		return lastFinancialApprovalEO;
	}

	private BCnProtocolProfitabilityStudyState resolveProtocolProfitabilityStudyState(BCcProfitabilityStudyEO aProfitabilityStudyEO) {

		BCnProfitabilityStudyState state = aProfitabilityStudyEO != null ? aProfitabilityStudyEO.getState() : null;

		BCnProtocolProfitabilityStudyState protocolProfitabilityStudyState;
		if (aProfitabilityStudyEO == null || BCnProfitabilityStudyState.REJECTED.equals(state)) {
			protocolProfitabilityStudyState = BCnProtocolProfitabilityStudyState.NOT_STARTED;
		}
		else if (BCnProfitabilityStudyState.VALIDATED.equals(state)) {
			protocolProfitabilityStudyState = BCnProtocolProfitabilityStudyState.VALIDATED;
		}
		else if (BCnProfitabilityStudyState.CREATED.equals(state) || BCnProfitabilityStudyState.IN_PROCESS.equals(state)) {
			if (!aProfitabilityStudyEO.getProfitabilityStudyMessageCollection().isEmpty()) {
				protocolProfitabilityStudyState = BCnProtocolProfitabilityStudyState.ERROR;
			}
			else {
				protocolProfitabilityStudyState = BCnProtocolProfitabilityStudyState.IN_PROCESS;
			}

		}

		else {
			throw new IllegalStateException("Unsupported state [" + state + "]");
		}

		return protocolProfitabilityStudyState;
	}

	@Override
	public BCiMessageOTO getProfitabilityStudyInvalidationMessage(BCcProfitabilityStudyEO aProfitabilityStudyEO) {

		BCigdMessageOTO messageOTO = profitabilityStudyTOHelper.fillMessageOTO(
				new BCcgdMessageOTO(),
				BCnMessageType.WARNING,
				BCsLocalizator.getText(BCrgPSAFSBundle.PROFITABILITYSTUDY_FACADE_INVALIDATEDMESSAGE));
		return messageOTO;
	}
}