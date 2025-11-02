package com.bcpraha.prj.psafs.bl.core.bonus;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.stereotype.Component;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.datatype.BCcDateRange;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusCalculationType;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusRecipientType;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusSalesEvaluationType;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusState;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnReferenceDateType;
import com.bcpraha.prj.psafs.bl.core.bonus.payment.BCcBonusPaymentAmountPerCarCalculator;
import com.bcpraha.prj.psafs.bl.core.bonus.payment.BCcBonusPaymentAmountPerThresholdCalculator;
import com.bcpraha.prj.psafs.bl.core.bonus.payment.BCcBonusPaymentPricePercentageCalculator;
import com.bcpraha.prj.psafs.bl.core.bonus.payment.BCcBonusPaymentSoldPricePercentageCalculator;
import com.bcpraha.prj.psafs.bl.core.bonus.payment.BCiBonusPaymentCalculator;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.bonus.BCiBonusDAO;
import com.bcpraha.prj.psafs.dal.dao.sales.BCiSalesDAO;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcBonusEO;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcBonusPaymentEO;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcBonusSaleEvaluationEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolEO;
import com.bcpraha.prj.psafs.dal.eo.sales.BCcSaleEO;

/**
 * <p>
 * Title: {@link BCcBonusPaymentProvider}
 * </p>
 * <p>
 * Description: Bonus payment provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 15.03.2022 14:50
 */
@Component
public class BCcBonusPaymentProvider implements ApplicationContextAware {

	@Autowired
	private BCiDaoManager daoManager;

	@Autowired
	private BCcBonusPaymentAmountPerCarCalculator bonusPaymentAmountPerCarCalculator;

	@Autowired
	private BCcBonusPaymentPricePercentageCalculator bonusPaymentPricePercentageCalculator;

	@Autowired
	private BCcBonusPaymentSoldPricePercentageCalculator bonusPaymentSoldPricePercentageCalculator;

	@Autowired
	private BCcBonusPaymentAmountPerThresholdCalculator bonusPaymentAmountPerThresholdCalculator;

	private ApplicationContext applicationContext;

	@Override
	public void setApplicationContext(ApplicationContext aApplicationContext) {
		applicationContext = aApplicationContext;
	}

	/**
	 * Evaluates sale
	 *
	 * @param aSaleEO sale EO
	 * @param aBonusSaleEvaluatorResolver bonus sale evaluator resolver
	 * @param aForceBonusPaymentEvaluation force bonus payment evaluation
	 */
	public void evaluateSale(
			BCcSaleEO aSaleEO,
			BCiBonusSaleEvaluatorResolver aBonusSaleEvaluatorResolver,
			boolean aForceBonusPaymentEvaluation) {

		BCiBonusSaleEvaluatorResolver bonusSaleEvaluatorResolver = Objects.requireNonNullElseGet(
				aBonusSaleEvaluatorResolver,
				() -> this.applicationContext.getBean(BCiBonusSaleEvaluatorResolver.class));

		BCiBonusDAO bonusDAO = daoManager.getBonusDAO();

		BCcProtocolEO protocolEO = aSaleEO.getEffectiveProtocol();
		List<BCcDataId> bonusIdList;
		if (protocolEO == null) {
			bonusIdList = Collections.emptyList();
		}
		else {
			bonusIdList = bonusDAO.getBonusIdList(
					new BCnBonusState[] {
							BCnBonusState.ACTIVE, BCnBonusState.RELEASED, BCnBonusState.EXPIRED
					},
					protocolEO.getProtocolId(),
					true,
					true,
					aSaleEO.getOrderDate(),
					aSaleEO.getEffectiveDeliveryDate(),
					aSaleEO.getRegistrationDate(),
					null,
					null,
					null);
		}

		Map<BCcDataId, BCcBonusSaleEvaluationEO> bonusSaleEvaluationMap = aSaleEO.getBonusSaleEvaluationCollection().stream()
				.collect(Collectors.toMap(e -> e.getBonus().getBonusId(), e -> e));

		for (BCcDataId bonusId : bonusIdList) {
			BCcBonusEO bonusEO = bonusDAO.getBonus(bonusId, LockMode.PESSIMISTIC_WRITE);
			BCcBonusSaleEvaluationEO bonusSaleEvaluationEO = bonusSaleEvaluationMap.remove(bonusId);

			BCiBonusSaleEvaluator bonusSaleEvaluator = bonusSaleEvaluatorResolver.getBonusSaleEvaluator(bonusId);
			evaluateSale(bonusEO, aSaleEO, bonusSaleEvaluationEO, bonusSaleEvaluator);

			if (aForceBonusPaymentEvaluation) {
				if (bonusSaleEvaluationEO != null) {
					List<BCcBonusPaymentEO> bonusPaymentList = new ArrayList<>(bonusSaleEvaluationEO.getBonusPaymentCollection());
					for (BCcBonusPaymentEO bonusPaymentEO : bonusPaymentList) {
						if (!bonusPaymentEO.isPaid()) {
							bonusDAO.deleteBonusPayment(bonusPaymentEO);
						}
					}
				}

				bonusEO.setBonusPaymentUpdateRequired(true);
			}
		}

		deleteBonusSaleEvaluations(bonusSaleEvaluationMap.values());

	}

	private void evaluateSale(
			BCcBonusEO aBonusEO,
			BCcSaleEO aSaleEO,
			BCcBonusSaleEvaluationEO aBonusSaleEvaluationEO,
			BCiBonusSaleEvaluator aBonusSaleEvaluator) {

		BCiBonusDAO bonusDAO = daoManager.getBonusDAO();

		BCnBonusSaleEvaluationResultType bonusSaleEvaluationResultType = aBonusSaleEvaluator.evaluateSale(aSaleEO.getSaleId());
		boolean deleted = false;
		if (BCnBonusSaleEvaluationResultType.INVALID.equals(bonusSaleEvaluationResultType)) {
			if (aBonusSaleEvaluationEO == null) {
				return;
			}
			deleted = true;
		}

		BCnBonusSalesEvaluationType bonusSalesEvaluationType = bonusSaleEvaluationResultType.getBonusSalesEvaluationType();
		boolean changed = false;
		BCcBonusSaleEvaluationEO updatedBonusSaleEvaluationEO;
		if (aBonusSaleEvaluationEO == null) {
			changed = true;
			updatedBonusSaleEvaluationEO = new BCcBonusSaleEvaluationEO();
			updatedBonusSaleEvaluationEO.setSale(aSaleEO);
			updatedBonusSaleEvaluationEO.setBonus(aBonusEO);
		}
		else {
			if (deleted && aBonusSaleEvaluationEO.isDeleted()) {
				return;
			}
			if (BCsObjectUtils.objectsEqual(bonusSalesEvaluationType, aBonusSaleEvaluationEO.getEvaluationType())) {
				return;
			}

			updatedBonusSaleEvaluationEO = bonusDAO.getBonusSaleEvaluation(
					aBonusSaleEvaluationEO.getBonusSaleEvaluationId(),
					LockMode.PESSIMISTIC_WRITE);
		}

		if (deleted) {
			changed = BCsCommonUtils.updateValue(
					true,
					updatedBonusSaleEvaluationEO.isDeleted(),
					updatedBonusSaleEvaluationEO::setDeleted,
					false);
		}
		else {
			changed = BCsCommonUtils.updateValue(
					bonusSalesEvaluationType,
					updatedBonusSaleEvaluationEO.getEvaluationType(),
					updatedBonusSaleEvaluationEO::setEvaluationType,
					changed);
			changed = BCsCommonUtils.updateValue(
					false,
					updatedBonusSaleEvaluationEO.isDeleted(),
					updatedBonusSaleEvaluationEO::setDeleted,
					changed);
		}

		if (changed) {
			updatedBonusSaleEvaluationEO.setEvaluatedAt(BCsDateTimeUtils.createCurrentDate());
			aBonusEO.setBonusPaymentUpdateRequired(true);
		}
		if (updatedBonusSaleEvaluationEO.getBonusSaleEvaluationId() == null) {
			bonusDAO.insertBonusSaleEvaluation(updatedBonusSaleEvaluationEO);
		}
	}

	private void deleteBonusSaleEvaluations(Collection<BCcBonusSaleEvaluationEO> aBonusSaleEvaluationCollection) {
		for (BCcBonusSaleEvaluationEO bonusSaleEvaluationEO : aBonusSaleEvaluationCollection) {
			if (!bonusSaleEvaluationEO.isDeleted()) {
				bonusSaleEvaluationEO.setDeleted(true);
				bonusSaleEvaluationEO.setEvaluatedAt(BCsDateTimeUtils.createCurrentDate());

				BCcBonusEO bonusEO = bonusSaleEvaluationEO.getBonus();
				bonusEO.setBonusPaymentUpdateRequired(true);
			}
		}
	}

	/**
	 * Updates bonus sale evaluations
	 *
	 * @param aBonusEO bonus EO
	 */
	public void updateBonusSaleEvaluations(BCcBonusEO aBonusEO) {

		BCiBonusDAO bonusDAO = daoManager.getBonusDAO();
		BCiSalesDAO salesDAO = daoManager.getSalesDAO();

		Set<BCcDataId> protocolIdSet = aBonusEO.getBonusProtocolCollection().stream().map(e -> e.getProtocol().getProtocolId()).collect(
				Collectors.toSet());
		if (BCnBonusRecipientType.LEASER.equals(aBonusEO.getBonusRecipientType()) && aBonusEO.getTripartiteSalesInclusionType() != null) {
			aBonusEO.getBonusCustomerCollection().stream()
					.flatMap(e -> e.getCustomer().getLeaserCustomerCollection().stream())
					.flatMap(e -> e.getProtocolLeaserCollection().stream()).map(e -> e.getProtocol().getProtocolId())
					.forEach(protocolIdSet::add);
		}

		BCcDateRange orderDateRange = null;
		BCcDateRange effectiveDeliveryDateRange = null;
		BCcDateRange registrationDateRange = null;

		if (BCnReferenceDateType.ORDER.equals(aBonusEO.getReferenceDateType())) {
			orderDateRange = BCcDateRange.of(aBonusEO.getValidSince(), aBonusEO.getValidUntil());
		}
		else if (BCnReferenceDateType.DELIVERY.equals(aBonusEO.getReferenceDateType())) {
			effectiveDeliveryDateRange = BCcDateRange.of(aBonusEO.getValidSince(), aBonusEO.getValidUntil());
		}
		else if (BCnReferenceDateType.REGISTRATION.equals(aBonusEO.getReferenceDateType())) {
			registrationDateRange = BCcDateRange.of(aBonusEO.getValidSince(), aBonusEO.getValidUntil());
		}
		else {
			throw new IllegalStateException("Unsupported reference date type [" + aBonusEO.getReferenceDateType() + "]");
		}

		List<BCcSaleEO> saleList = salesDAO.getSaleList(
				null,
				null,
				false,
				orderDateRange,
				effectiveDeliveryDateRange,
				registrationDateRange,
				protocolIdSet,
				null,
				null);
		List<BCcBonusSaleEvaluationEO> bonusSaleEvaluationList = bonusDAO.getBonusSaleEvaluationList(
				aBonusEO.getBonusId(),
				null,
				null,
				null,
				null,
				null);
		Map<BCcSaleEO, BCcBonusSaleEvaluationEO> saleEvaluationMap = bonusSaleEvaluationList.stream().collect(Collectors.toMap(
				BCcBonusSaleEvaluationEO::getSale,
				e -> e));

		BCiBonusSaleEvaluatorResolver bonusSaleEvaluatorResolver = this.applicationContext.getBean(BCiBonusSaleEvaluatorResolver.class);
		BCiBonusSaleEvaluator bonusSaleEvaluator = bonusSaleEvaluatorResolver.getBonusSaleEvaluator(aBonusEO.getBonusId());

		for (BCcSaleEO saleEO : saleList) {
			BCcBonusSaleEvaluationEO bonusSaleEvaluationEO = saleEvaluationMap.remove(saleEO);
			evaluateSale(aBonusEO, saleEO, bonusSaleEvaluationEO, bonusSaleEvaluator);
		}
		deleteBonusSaleEvaluations(saleEvaluationMap.values());

		aBonusEO.setBonusSaleEvaluationUpdateRequired(false);
	}

	/**
	 * Updates bonus sale payments
	 *
	 * @param aBonusEO bonus EO
	 */
	public void updateBonusSalePayments(BCcBonusEO aBonusEO) {

		BCnBonusCalculationType bonusCalculationType = aBonusEO.getBonusCalculationType();

		BCiBonusPaymentCalculator bonusPaymentCalculator;
		if (BCnBonusCalculationType.AMOUNT_PER_CAR.equals(bonusCalculationType)) {
			bonusPaymentCalculator = bonusPaymentAmountPerCarCalculator;
		}
		else if (BCnBonusCalculationType.PRICE_PERCENTAGE.equals(bonusCalculationType)) {
			bonusPaymentCalculator = bonusPaymentPricePercentageCalculator;
		}
		else if (BCnBonusCalculationType.SOLD_PRICE_PERCENTAGE.equals(bonusCalculationType)) {
			bonusPaymentCalculator = bonusPaymentSoldPricePercentageCalculator;
		}
		else if (BCnBonusCalculationType.AMOUNT_PER_THRESHOLD.equals(bonusCalculationType)) {
			bonusPaymentCalculator = bonusPaymentAmountPerThresholdCalculator;
		}
		else {
			throw new IllegalArgumentException("Unsupported bonus payment calculation [" + bonusCalculationType + "]!");
		}

		bonusPaymentCalculator.updateBonusPayments(aBonusEO);
		aBonusEO.setBonusPaymentUpdateRequired(false);
	}
}
