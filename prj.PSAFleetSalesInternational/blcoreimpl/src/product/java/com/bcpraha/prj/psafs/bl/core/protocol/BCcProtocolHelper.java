package com.bcpraha.prj.psafs.bl.core.protocol;

import java.util.Comparator;
import java.util.Date;
import java.util.List;

import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.datatype.BCcDateRange;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolDealerAccessType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolLevel;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolResponsibleUserGroup;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolState;
import com.bcpraha.prj.psafs.bl.core.common.BCcCommonHelper;
import com.bcpraha.prj.psafs.bl.core.common.BCiDataModificationContext;
import com.bcpraha.prj.psafs.bl.core.extsys.BCiExternalSystemNotifier;
import com.bcpraha.prj.psafs.bl.core.extsys.BCnExternalSystemNotificationType;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.protocol.BCiProtocolDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalStateHistoryEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProfitabilityStudyEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolDealerAccessEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolDealerAccessHistoryEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolHistoryEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolPromoCodeHistoryEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestStateHistoryEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSystemConfigurationEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;

/**
 * <p>
 * Title: {@link BCcProtocolHelper}
 * </p>
 * <p>
 * Description: Protocol helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 07.11.2022 16:55
 */
@Component
public class BCcProtocolHelper extends BCcCommonHelper {

	@Autowired
	private BCiExternalSystemNotifier externalSystemNotifier;

	/**
	 * Updates the protocol
	 *
	 * @param aModificationContext the data modification context
	 * @param aProtocolEO Protocol EO
	 * @param aCurrentDate the current date
	 * @return changed flag
	 */
	public boolean updateProtocolState(
			BCiDataModificationContext aModificationContext,
			BCcProtocolEO aProtocolEO,
			Date aCurrentDate) {

		BCnProtocolState protocolState = aProtocolEO.getProtocolState();
		BCnProtocolResponsibleUserGroup responsibleUserGroup = aProtocolEO.getResponsibleUserGroup();

		if (BCnProtocolState.RELEASED.equals(protocolState) || BCnProtocolState.EXPIRED.equals(protocolState)) {
			Date validSince = aProtocolEO.getValidSince();
			if (aCurrentDate.after(validSince)) {
				protocolState = BCnProtocolState.ACTIVE;
				responsibleUserGroup = null;
			}
		}

		BCcFinancialApprovalEO financialApprovalEO = null;

		if (BCnProtocolState.ACTIVE.equals(protocolState)) {
			Date validUntil = aProtocolEO.getValidUntil();
			if (aCurrentDate.after(validUntil)) {
				protocolState = BCnProtocolState.EXPIRED;
				responsibleUserGroup = null;
			}
		}
		else if (BCnProtocolState.IN_PROCESS.equals(protocolState) || BCnProtocolState.WAITING_FOR_FINANCE.equals(protocolState)
				|| BCnProtocolState.APPROVED_BY_FINANCE.equals(protocolState)
				|| BCnProtocolState.DENIED_BY_FINANCE.equals(protocolState)) {

			if (aProtocolEO.getCurrentFinancialApproval() != null) {
				financialApprovalEO = aProtocolEO.getCurrentFinancialApproval();
			}
			else if (aProtocolEO.getCurrentProfitabilityStudy() != null) {
				BCcProfitabilityStudyEO profitabilityStudyEO = aProtocolEO.getCurrentProfitabilityStudy();

				financialApprovalEO = profitabilityStudyEO.getFinancialApprovalCollection().stream()
						.filter(e -> !BCnFinancialApprovalState.CANCELED.equals(e.getFinancialApprovalState()))
						.max(Comparator.comparing(BCcFinancialApprovalEO::getCreatedAt))
						.orElseGet(() -> profitabilityStudyEO.getFinancialApprovalCollection().stream()
								.max(Comparator.comparing(BCcFinancialApprovalEO::getCreatedAt))
								.orElse(null));
			}

			if (financialApprovalEO == null || BCnFinancialApprovalState.CANCELED.equals(financialApprovalEO.getFinancialApprovalState())) {
				protocolState = BCnProtocolState.IN_PROCESS;
			}
			else if (financialApprovalEO.getFinancialApprovalState().isOpen()) {
				protocolState = BCnProtocolState.WAITING_FOR_FINANCE;
			}
			else if (financialApprovalEO.getFinancialApprovalState().isApproved()) {
				protocolState = BCnProtocolState.APPROVED_BY_FINANCE;
			}
			else {
				protocolState = BCnProtocolState.DENIED_BY_FINANCE;
			}
		}

		boolean protocolStateChanged = !BCsObjectUtils.objectsEqual(protocolState, aProtocolEO.getProtocolState());
		boolean responsibleUserGroupChanged = !BCsObjectUtils.objectsEqual(responsibleUserGroup, aProtocolEO.getResponsibleUserGroup());

		if (protocolStateChanged || responsibleUserGroupChanged) {
			BCiDaoManager daoManager = getDaoManager();
			BCiSystemDAO systemDAO = daoManager.getSystemDAO();

			BCcUserEO modificationUserEO = systemDAO.getUser(aModificationContext.getModificationUserId(), LockMode.NONE);

			aProtocolEO.setProtocolState(protocolState);
			aProtocolEO.setResponsibleUserGroup(responsibleUserGroup);

			if (protocolStateChanged) {
				aProtocolEO.setProtocolStateChangedBy(modificationUserEO);
				aProtocolEO.setProtocolStateChangedAt(aModificationContext.getModificationDate());
			}

			aProtocolEO.setChangedBy(modificationUserEO);
			aProtocolEO.setChangedAt(aModificationContext.getModificationDate());

			insertProtocolHistory(aProtocolEO, null, financialApprovalEO);
		}

		boolean dataChanged = protocolStateChanged || responsibleUserGroupChanged;
		if (dataChanged) {
			externalSystemNotifier.notifyExternalSystem(BCnExternalSystemNotificationType.PROTOCOL_UPDATE, aProtocolEO.getProtocolId());
		}

		return dataChanged;
	}

	/**
	 * Inserts protocol history
	 *
	 * @param aProtocolEO protocol
	 * @param aProtocolRequestEO protocol request
	 * @param aFinancialApprovalEO the financial approval EO
	 */
	public void insertProtocolHistory(
			BCcProtocolEO aProtocolEO,
			BCcProtocolRequestEO aProtocolRequestEO,
			BCcFinancialApprovalEO aFinancialApprovalEO) {

		BCcUserEO protocolOwnerUserEO = resolveProtocolOwner(aProtocolEO);

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		BCcProtocolRequestStateHistoryEO lastProtocolRequestStateHistoryEO;
		if (aProtocolRequestEO == null) {
			lastProtocolRequestStateHistoryEO = null;
		}
		else {
			if (!BCsObjectUtils.objectsEqual(aProtocolEO, aProtocolRequestEO.getProtocol())) {
				throw new IllegalArgumentException("Invalid protocol context! The protocol request [" + aProtocolRequestEO.getProtocolRequestId()
						+ "] doesn't belong to the protocol [" + aProtocolEO.getProtocolId() + "]!");
			}
			lastProtocolRequestStateHistoryEO = aProtocolRequestEO.getLastProtocolRequestStateHistory();
		}

		BCcFinancialApprovalStateHistoryEO lastFinancialApprovalStateHistoryEO;
		if (aFinancialApprovalEO == null) {
			lastFinancialApprovalStateHistoryEO = null;
		}
		else {
			if (!BCsObjectUtils.objectsEqual(aProtocolEO, aFinancialApprovalEO.getProtocol())) {
				throw new IllegalArgumentException(
						"Invalid protocol context! The financial approval [" + aFinancialApprovalEO.getFinancialApprovalId()
								+ "] doesn't belong to the protocol [" + aProtocolEO.getProtocolId() + "]!");
			}
			lastFinancialApprovalStateHistoryEO = aFinancialApprovalEO.getLastFinancialApprovalStateHistory();
		}

		BCcProtocolHistoryEO protocolHistoryEO = new BCcProtocolHistoryEO();
		protocolHistoryEO.setProtocol(aProtocolEO);
		protocolHistoryEO.setKamDistrict(aProtocolEO.getKamDistrict());
		protocolHistoryEO.setSalesArea(aProtocolEO.getSalesArea());
		protocolHistoryEO.setProtocolOwnerUser(protocolOwnerUserEO);
		protocolHistoryEO.setValidSince(aProtocolEO.getValidSince());
		protocolHistoryEO.setValidUntil(aProtocolEO.getValidUntil());
		protocolHistoryEO.setProtocolState(aProtocolEO.getProtocolState());
		protocolHistoryEO.setResponsibleUserGroup(aProtocolEO.getResponsibleUserGroup());
		protocolHistoryEO.setProtocolFinancingType(aProtocolEO.getProtocolFinancingType());
		protocolHistoryEO.setTcoCode(aProtocolEO.getTcoCode());
		protocolHistoryEO.setCashCcbCode(aProtocolEO.getCashCcbCode());
		protocolHistoryEO.setLeaserCcbCode(aProtocolEO.getLeaserCcbCode());
		protocolHistoryEO.setSentToCustomer(aProtocolEO.isSentToCustomer());
		protocolHistoryEO.setSigned(aProtocolEO.isSigned());
		protocolHistoryEO.setComment(aProtocolEO.getComment());
		protocolHistoryEO.setInternalComment(aProtocolEO.getInternalComment());
		protocolHistoryEO.setConfidential(aProtocolEO.isConfidential());
		protocolHistoryEO.setProtocolDealerAccessType(aProtocolEO.getProtocolDealerAccessType());
		protocolHistoryEO.setProtocolRequest(aProtocolRequestEO);
		protocolHistoryEO.setProtocolRequestStateHistory(lastProtocolRequestStateHistoryEO);
		protocolHistoryEO.setFinancialApprovalStateHistory(lastFinancialApprovalStateHistoryEO);
		protocolHistoryEO.setChangedBy(aProtocolEO.getChangedBy());
		protocolHistoryEO.setChangedAt(aProtocolEO.getChangedAt());

		protocolDAO.insertProtocolHistory(protocolHistoryEO);
		aProtocolEO.setLastProtocolHistory(protocolHistoryEO);

		aProtocolEO.getProtocolPromoCodeCollection().forEach(e -> {
			BCcProtocolPromoCodeHistoryEO protocolPromoCodeHistoryEO = new BCcProtocolPromoCodeHistoryEO();
			protocolPromoCodeHistoryEO.setProtocolHistory(protocolHistoryEO);
			protocolPromoCodeHistoryEO.setPromoCode(e.getPromoCode());

			protocolDAO.insertProtocolPromoCodeHistory(protocolPromoCodeHistoryEO);
		});
	}

	/**
	 * Resolves protocol owner
	 *
	 * @param aProtocolEO protocol
	 * @return owner user
	 */
	public BCcUserEO resolveProtocolOwner(BCcProtocolEO aProtocolEO) {

		BCcUserEO userEO;
		if (aProtocolEO.getKamDistrict() != null) {
			userEO = aProtocolEO.getKamDistrict().getResponsibleUser();
		}
		else if (aProtocolEO.getSalesArea() != null) {
			userEO = aProtocolEO.getSalesArea().getResponsibleUser();
		}
		else {
			return null;
		}

		return userEO;
	}

	/**
	 * Updates dealer protocols
	 *
	 * @param aModificationContext the data modification context
	 * @param aDealerEO dealer
	 */
	public void updateDealerProtocols(BCiDataModificationContext aModificationContext, BCcDealerEO aDealerEO) {
		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcMarketMandantEO marketMandantEO = aDealerEO.getMarketMandant();

		BCcSystemConfigurationEO systemConfigurationEO = systemDAO.getSystemConfiguration(marketMandantEO.getMarketMandantId());
		Date tomorrowDate = BCsCommonUtils.normalizeValidSince(BCsDateTimeUtils.createCurrentDate(), 1);
		boolean nonParticularProtocolDealerAccessSupported =
				aDealerEO.isActive() && systemConfigurationEO.isLocalProtocolAccessibleForAllDealers();

		if (!nonParticularProtocolDealerAccessSupported) {
			BCcDateRange activeAt = BCcDateRange.of(tomorrowDate, null);
			List<BCcProtocolDealerAccessEO> protocolDealerAccessList = protocolDAO.getProtocolDealerAccessList(
					aDealerEO.getDealerId(),
					false,
					null,
					activeAt,
					null,
					null,
					BCnProtocolState.getOpenStateSet());

			for (BCcProtocolDealerAccessEO protocolDealerAccessEO : protocolDealerAccessList) {
				deleteProtocolDealerAccess(aModificationContext, protocolDealerAccessEO);
			}
		}
		else {
			BCcDateRange terminatedAt = BCcDateRange.of(null, tomorrowDate);

			List<BCcProtocolDealerAccessEO> protocolDealerAccessList = protocolDAO.getProtocolDealerAccessList(
					aDealerEO.getDealerId(),
					null,
					null,
					null,
					terminatedAt,
					BCnProtocolDealerAccessType.ACCESSIBLE_FOR_ALL_DEALERS,
					BCnProtocolState.getOpenStateSet());
			for (BCcProtocolDealerAccessEO protocolDealerAccessEO : protocolDealerAccessList) {
				protocolDealerAccessEO.setValidSince(null);
				protocolDealerAccessEO.setValidUntil(null);
				protocolDealerAccessEO.setParticularDealer(false);
				protocolDealerAccessEO.setDeleted(false);
				insertProtocolDealerAccessHistory(aModificationContext, protocolDealerAccessEO);
				externalSystemNotifier.notifyExternalSystem(
						BCnExternalSystemNotificationType.PROTOCOL_DEALER_ACCESS_UPDATE,
						protocolDealerAccessEO.getProtocolDealerAccessId());
			}

			List<BCcProtocolEO> protocolList = protocolDAO.getProtocolList(
					null,
					marketMandantEO.getMarketMandantId(),
					null,
					null,
					null,
					null,
					null,
					null,
					null,
					aDealerEO.getDealerId(),
					BCnProtocolDealerAccessType.ACCESSIBLE_FOR_ALL_DEALERS,
					null,
					null,
					null,
					null,
					null,
					null,
					BCnProtocolLevel.LOCAL,
					null,
					null,
					null,
					null,
					null,
					null,
					null,
					null,
					null,
					null,
					BCnProtocolState.getOpenStates());

			for (BCcProtocolEO protocolEO : protocolList) {

				BCcProtocolDealerAccessEO protocolDealerAccessEO = new BCcProtocolDealerAccessEO();
				protocolDealerAccessEO.setProtocol(protocolEO);
				protocolDealerAccessEO.setDealer(aDealerEO);
				protocolDealerAccessEO.setValidSince(null);
				protocolDealerAccessEO.setValidUntil(null);
				protocolDealerAccessEO.setParticularDealer(false);
				protocolDealerAccessEO.setDeleted(false);

				protocolDAO.insertProtocolDealerAccess(protocolDealerAccessEO);
				insertProtocolDealerAccessHistory(aModificationContext, protocolDealerAccessEO);

				externalSystemNotifier.notifyExternalSystem(
						BCnExternalSystemNotificationType.PROTOCOL_DEALER_ACCESS_UPDATE,
						protocolDealerAccessEO.getProtocolDealerAccessId());
			}

		}
	}

	/**
	 * Deletes protocol dealer access
	 *
	 * @param aModificationContext the data modification context
	 * @param aProtocolDealerAccessEO protocol dealer access EO
	 */
	public void deleteProtocolDealerAccess(
			BCiDataModificationContext aModificationContext,
			BCcProtocolDealerAccessEO aProtocolDealerAccessEO) {
		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		if (aProtocolDealerAccessEO.isParticularDealer()) {
			aProtocolDealerAccessEO.setDeleted(true);
		}
		else {
			aProtocolDealerAccessEO.setValidSince(aProtocolDealerAccessEO.getEffectiveValidSince());
			aProtocolDealerAccessEO.setValidUntil(BCsCommonUtils.normalizeValidUntil(BCsDateTimeUtils.createCurrentDate()));
		}

		insertProtocolDealerAccessHistory(aModificationContext, aProtocolDealerAccessEO);
		if (!aProtocolDealerAccessEO.isExported()) {
			protocolDAO.deleteProtocolDealerAccess(aProtocolDealerAccessEO);
		}
		else {
			externalSystemNotifier.notifyExternalSystem(
					BCnExternalSystemNotificationType.PROTOCOL_DEALER_ACCESS_UPDATE,
					aProtocolDealerAccessEO.getProtocolDealerAccessId());
		}
	}

	/**
	 * Insert protocol dealer access history
	 *
	 * @param aModificationContext the data modification context
	 * @param aProtocolDealerAccessEO protocol dealer access EO
	 */
	public void insertProtocolDealerAccessHistory(
			BCiDataModificationContext aModificationContext,
			BCcProtocolDealerAccessEO aProtocolDealerAccessEO) {

		if (!aProtocolDealerAccessEO.isParticularDealer()) {
			return;
		}

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcUserEO currentUserEO = systemDAO.getUser(aModificationContext.getModificationUserId(), LockMode.NONE);

		BCcProtocolEO protocolEO = aProtocolDealerAccessEO.getProtocol();

		BCcProtocolDealerAccessHistoryEO protocolDealerAccessHistoryEO = new BCcProtocolDealerAccessHistoryEO();
		protocolDealerAccessHistoryEO.setProtocolHistory(resolveLastProtocolHistory(protocolEO));
		protocolDealerAccessHistoryEO.setProtocolDealerAccess(aProtocolDealerAccessEO);
		protocolDealerAccessHistoryEO.setDealer(aProtocolDealerAccessEO.getDealer());
		protocolDealerAccessHistoryEO.setValidSince(aProtocolDealerAccessEO.getValidSince());
		protocolDealerAccessHistoryEO.setValidUntil(aProtocolDealerAccessEO.getValidUntil());
		protocolDealerAccessHistoryEO.setDeleted(aProtocolDealerAccessEO.isDeleted());
		protocolDealerAccessHistoryEO.setChangedBy(currentUserEO);
		protocolDealerAccessHistoryEO.setChangedAt(aModificationContext.getModificationDate());

		protocolDAO.insertProtocolDealerAccessHistory(protocolDealerAccessHistoryEO);

		protocolEO.setChangedBy(currentUserEO);
		protocolEO.setChangedAt(aModificationContext.getModificationDate());
	}

	/**
	 * @param aProtocolEO protocol EO
	 * @return last protocol history
	 */
	public BCcProtocolHistoryEO resolveLastProtocolHistory(BCcProtocolEO aProtocolEO) {
		if (aProtocolEO.getLastProtocolHistory() != null) {
			return aProtocolEO.getLastProtocolHistory();
		}

		insertProtocolHistory(aProtocolEO, null, null);
		return aProtocolEO.getLastProtocolHistory();
	}

}
