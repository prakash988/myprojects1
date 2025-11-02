package com.bcpraha.prj.psafs.bl.core.protocol;

import java.math.BigDecimal;
import java.util.Comparator;
import java.util.Date;

import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalCancellationReason;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnDiscountType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestTransformType;
import com.bcpraha.prj.psafs.bl.core.common.BCcCommonHelper;
import com.bcpraha.prj.psafs.bl.core.common.BCiDataModificationContext;
import com.bcpraha.prj.psafs.bl.core.extsys.BCiExternalSystemNotifier;
import com.bcpraha.prj.psafs.bl.core.extsys.BCnExternalSystemNotificationType;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.finance.BCiFinanceDAO;
import com.bcpraha.prj.psafs.dal.dao.protocol.BCiProtocolDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalStateHistoryEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProfitabilityStudyEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolBaseConditionCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestStateHistoryEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;

/**
 * <p>
 * Title: {@link BCcProtocolRequestHelper}
 * </p>
 * <p>
 * Description: Protocol request helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 13.10.2022 15:47
 */
@Component
public class BCcProtocolRequestHelper extends BCcCommonHelper {

	@Autowired
	private BCiExternalSystemNotifier externalSystemNotifier;

	/**
	 * Updates protocol request state
	 *
	 * @param aModificationContext the data modification context
	 * @param aProtocolRequestEO protocol request EO
	 * @param aCurrentDate current date
	 */
	public void updateProtocolRequestState(
			BCiDataModificationContext aModificationContext,
			BCcProtocolRequestEO aProtocolRequestEO,
			Date aCurrentDate) {

		BCnProtocolRequestState protocolRequestState = aProtocolRequestEO.getProtocolRequestState();
		if (!BCnProtocolRequestState.WAITING.equals(protocolRequestState)
				&& !BCnProtocolRequestState.WAITING_FOR_FINANCE.equals(protocolRequestState)
				&& !BCnProtocolRequestState.APPROVED_BY_FINANCE.equals(protocolRequestState)
				&& !BCnProtocolRequestState.DENIED_BY_FINANCE.equals(protocolRequestState)) {
			return;
		}

		BCcFinancialApprovalEO financialApprovalEO = null;
		BCnProtocolRequestState newProtocolRequestState;
		if (aProtocolRequestEO.getCurrentFinancialApproval() != null) {
			financialApprovalEO = aProtocolRequestEO.getCurrentFinancialApproval();
		}
		else if (aProtocolRequestEO.getCurrentProfitabilityStudy() != null) {
			BCcProfitabilityStudyEO profitabilityStudyEO = aProtocolRequestEO.getCurrentProfitabilityStudy();
			financialApprovalEO = profitabilityStudyEO.getFinancialApprovalCollection().stream()
					.filter(e -> !BCnFinancialApprovalState.CANCELED.equals(e.getFinancialApprovalState()))
					.max(Comparator.comparing(BCcFinancialApprovalEO::getCreatedAt))
					.orElseGet(() -> profitabilityStudyEO.getFinancialApprovalCollection().stream()
							.max(Comparator.comparing(BCcFinancialApprovalEO::getCreatedAt))
							.orElse(null));
		}

		if (financialApprovalEO == null || BCnFinancialApprovalState.CANCELED.equals(financialApprovalEO.getFinancialApprovalState())) {
			newProtocolRequestState = BCnProtocolRequestState.WAITING;
		}
		else if (financialApprovalEO.getFinancialApprovalState().isOpen()) {
			newProtocolRequestState = BCnProtocolRequestState.WAITING_FOR_FINANCE;
		}
		else if (financialApprovalEO.getFinancialApprovalState().isApproved()) {
			newProtocolRequestState = BCnProtocolRequestState.APPROVED_BY_FINANCE;
		}
		else {
			newProtocolRequestState = BCnProtocolRequestState.DENIED_BY_FINANCE;
		}

		boolean changed = BCsCommonUtils.updateValue(
				newProtocolRequestState,
				aProtocolRequestEO.getProtocolRequestState(),
				aProtocolRequestEO::setProtocolRequestState,
				false);
		if (changed) {
			BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
			BCcUserEO modificationUserEO = systemDAO.getUser(aModificationContext.getModificationUserId(), LockMode.NONE);

			aProtocolRequestEO.setProtocolRequestStateChangedBy(modificationUserEO);
			aProtocolRequestEO.setProtocolRequestStateChangedAt(aModificationContext.getModificationDate());

			insertProtocolRequestStateHistory(aModificationContext, aProtocolRequestEO, financialApprovalEO);

			externalSystemNotifier.notifyExternalSystem(
					BCnExternalSystemNotificationType.PROTOCOL_REQUEST_STATE_UPDATE,
					aProtocolRequestEO.getProtocolRequestId());
		}

	}

	/**
	 * Inserts the protocol request state history
	 *
	 * @param aModificationContext the modification context
	 * @param aProtocolRequestEO the protocol request EO
	 * @param aFinancialApprovalEO the financial approval EO
	 */
	public void insertProtocolRequestStateHistory(
			BCiDataModificationContext aModificationContext,
			BCcProtocolRequestEO aProtocolRequestEO,
			BCcFinancialApprovalEO aFinancialApprovalEO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcFinancialApprovalStateHistoryEO lastFinancialApprovalStateHistoryEO;
		if (aFinancialApprovalEO == null) {
			lastFinancialApprovalStateHistoryEO = null;
		}
		else {
			if (!BCsObjectUtils.objectsEqual(aProtocolRequestEO, aFinancialApprovalEO.getProtocolRequest())) {
				throw new IllegalArgumentException(
						"Invalid protocol request context! The financial approval [" + aFinancialApprovalEO.getFinancialApprovalId()
								+ "] doesn't belong to the protocol request [" + aProtocolRequestEO.getProtocolRequestId() + "]!");
			}
			lastFinancialApprovalStateHistoryEO = aFinancialApprovalEO.getLastFinancialApprovalStateHistory();
		}

		BCcUserEO modificationUserEO = systemDAO.getUser(aModificationContext.getModificationUserId(), LockMode.NONE);

		BCcProtocolRequestStateHistoryEO protocolRequestStateHistoryEO = new BCcProtocolRequestStateHistoryEO();
		protocolRequestStateHistoryEO.setProtocolRequest(aProtocolRequestEO);
		protocolRequestStateHistoryEO.setProtocolRequestState(aProtocolRequestEO.getProtocolRequestState());
		protocolRequestStateHistoryEO.setFinancialApprovalStateHistory(lastFinancialApprovalStateHistoryEO);
		protocolRequestStateHistoryEO.setChangedBy(modificationUserEO);
		protocolRequestStateHistoryEO.setChangedAt(aModificationContext.getModificationDate());

		protocolDAO.insertProtocolRequestStateHistory(protocolRequestStateHistoryEO);

		aProtocolRequestEO.setLastProtocolRequestStateHistory(protocolRequestStateHistoryEO);
	}

	/**
	 * Resolves effective data for car model
	 *
	 * @param aProtocolRequestCarModelEO protocol request car model EO
	 * @return protocol request car model effective data
	 */
	public BCiProtocolRequestCarModelEffectiveData resolveProtocolRequestCarModelEffectiveData(BCcProtocolRequestCarModelEO aProtocolRequestCarModelEO) {

		BCnProtocolRequestTransformType transformType = aProtocolRequestCarModelEO.getTransformType();
		BCcCarModelEO carModelEO = resolveRelevantCarModel(
				aProtocolRequestCarModelEO.getProtocolCarModel(),
				aProtocolRequestCarModelEO.getProtocolBaseConditionCarModel(),
				aProtocolRequestCarModelEO.getCarModel());

		Integer carCount;
		BigDecimal discount;
		BCnDiscountType discountType;
		BigDecimal dealerRestMargin;
		BigDecimal dealerRestMarginAmount;
		if (BCnProtocolRequestTransformType.NEW_CAR_MODEL.equals(transformType)
				|| BCnProtocolRequestTransformType.CHANGED_DISCOUNT.equals(transformType)
				|| BCnProtocolRequestTransformType.CHANGED_CAR_MODEL_OPTIONS_OR_VERSIONS.equals(transformType)) {

			carCount = aProtocolRequestCarModelEO.getRequestedCarCount();
			discount = aProtocolRequestCarModelEO.getRequestedDiscount();
			discountType = aProtocolRequestCarModelEO.getRequestedDiscountType();
			dealerRestMargin = aProtocolRequestCarModelEO.getRequestedDealerRestMargin();
			dealerRestMarginAmount = aProtocolRequestCarModelEO.getRequestedDealerRestMarginAmount();
		}
		else {
			carCount = aProtocolRequestCarModelEO.getCurrentCarCount();
			discount = aProtocolRequestCarModelEO.getCurrentDiscount();
			discountType = aProtocolRequestCarModelEO.getCurrentDiscountType();
			dealerRestMargin = aProtocolRequestCarModelEO.getCurrentDealerRestMargin();
			dealerRestMarginAmount = aProtocolRequestCarModelEO.getCurrentDealerRestMarginAmount();
		}

		return new BCcProtocolRequestCarModelEffectiveData(
				carModelEO != null ? carModelEO.getCarModelId() : null,
				carCount,
				discount,
				discountType,
				dealerRestMargin,
				dealerRestMarginAmount);

	}

	/**
	 * @param aProtocolCarModelEO protocol car model EO
	 * @param aProtocolBaseConditionCarModelEO protocol base condition car model EO
	 * @param aCarModelEO car model EO
	 * @return relevant car model
	 */
	public BCcCarModelEO resolveRelevantCarModel(
			BCcProtocolCarModelEO aProtocolCarModelEO,
			BCcProtocolBaseConditionCarModelEO aProtocolBaseConditionCarModelEO,
			BCcCarModelEO aCarModelEO) {

		BCcCarModelEO relevantCarModelEO;
		if (aCarModelEO != null) {
			relevantCarModelEO = aCarModelEO;
		}
		else if (aProtocolBaseConditionCarModelEO != null) {
			relevantCarModelEO = aProtocolBaseConditionCarModelEO.getCarModel();
		}
		else if (aProtocolCarModelEO != null) {
			relevantCarModelEO = aProtocolCarModelEO.getProtocolBaseConditionCarModel().getCarModel();
		}
		else {
			throw new IllegalStateException("Invalid protocol request car model!");
		}

		if (relevantCarModelEO == null) {
			throw new IllegalStateException("Car model cant be null!");
		}

		return relevantCarModelEO;
	}

	private static final class BCcProtocolRequestCarModelEffectiveData implements BCiProtocolRequestCarModelEffectiveData {
		private final BCcDataId carModelId;
		private final Integer carCount;
		private final BigDecimal discount;
		private final BCnDiscountType discountType;
		private final BigDecimal dealerRestMargin;
		private final BigDecimal dealerRestMarginAmount;

		private BCcProtocolRequestCarModelEffectiveData(
				BCcDataId aCarModelId, Integer aCarCount,
				BigDecimal aDiscount,
				BCnDiscountType aDiscountType,
				BigDecimal aDealerRestMargin,
				BigDecimal aDealerRestMarginAmount) {
			carModelId = aCarModelId;
			carCount = aCarCount;
			discountType = aDiscountType;
			discount = aDiscount;
			dealerRestMargin = aDealerRestMargin;
			dealerRestMarginAmount = aDealerRestMarginAmount;
		}

		@Override
		public BCcDataId getCarModelId() {
			return carModelId;
		}

		public Integer getCarCount() {
			return carCount;
		}

		public BigDecimal getDiscount() {
			return discount;
		}

		public BCnDiscountType getDiscountType() {
			return discountType;
		}

		public BigDecimal getDealerRestMargin() {
			return dealerRestMargin;
		}

		public BigDecimal getDealerRestMarginAmount() {
			return dealerRestMarginAmount;
		}
	}

}
