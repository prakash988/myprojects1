package com.bcpraha.prj.psafs.bl.core.bonus.payment;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusPaymentType;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.bonus.BCiBonusDAO;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcBonusEO;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcBonusLevelEO;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcBonusPaymentEO;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcBonusSaleEvaluationEO;
import com.bcpraha.prj.psafs.dal.eo.sales.BCcSaleEO;

/**
 * <p>
 * Title: {@link BCcCommonBonusPaymentCalculator}
 * </p>
 * <p>
 * Description: Common bonus payment per car calculator
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 02.04.2022 14:03
 */
public abstract class BCcCommonBonusPaymentCalculator implements BCiBonusPaymentCalculator {

	@Autowired
	private BCiDaoManager daoManager;

	protected final BCiDaoManager getDaoManager() {
		return daoManager;
	}

	protected int resolveEvaluatedCarCount(BCcDataId aBonusId) {
		BCiBonusDAO bonusDAO = getDaoManager().getBonusDAO();

		int carCount = BCsCommonUtils.coalesce(
				bonusDAO.getBonusSaleEvaluationCount(aBonusId, null, false),
				0L).intValue();
		return carCount;
	}

	protected BCcBonusLevelData resolveBonusLevelData(BCcBonusEO aBonusEO) {

		BCiBonusDAO bonusDAO = getDaoManager().getBonusDAO();

		int carCount = BCsCommonUtils.coalesce(
				bonusDAO.getBonusSaleEvaluationCount(aBonusEO.getBonusId(), null, false),
				0L).intValue();

		BCcBonusLevelEO currentBonusLevelEO = null;
		Set<BCcBonusLevelEO> reachedBonusLevelSet = new HashSet<>();
		for (BCcBonusLevelEO bonusLevelEO : aBonusEO.getBonusLevelCollection()) {
			if (bonusLevelEO.getVolumeFrom().compareTo(carCount) <= 0) {
				reachedBonusLevelSet.add(bonusLevelEO);
				if (bonusLevelEO.getVolumeTo().compareTo(carCount) > 0) {
					currentBonusLevelEO = bonusLevelEO;
				}
			}
		}

		return new BCcBonusLevelData(reachedBonusLevelSet, currentBonusLevelEO, carCount);
	}

	protected void insertBonusPayment(
			BCcBonusSaleEvaluationEO aBonusSaleEvaluationEO,
			BCcBonusLevelEO aCurrentBonusLevelEO,
			Integer aEvaluatedSaleCount,
			Set<BCcBonusPaymentEO> aPaidBonusPaymentSet) {

		BCcBonusPaymentEO bonusPaymentEO;
		if (aPaidBonusPaymentSet.isEmpty()) {
			bonusPaymentEO = createOriginalBonusPayment(aBonusSaleEvaluationEO, aCurrentBonusLevelEO, aEvaluatedSaleCount);
		}
		else {
			bonusPaymentEO = createDeltaBonusPayment(
					aBonusSaleEvaluationEO,
					aCurrentBonusLevelEO,
					aPaidBonusPaymentSet,
					aEvaluatedSaleCount);
		}

		BCiBonusDAO bonusDAO = getDaoManager().getBonusDAO();
		bonusDAO.insertBonusPayment(bonusPaymentEO);
	}

	protected BCcBonusPaymentEO createOriginalBonusPayment(
			BCcBonusSaleEvaluationEO aBonusSaleEvaluationEO,
			BCcBonusLevelEO aBonusLevelEO,
			Integer aEvaluatedSaleCount) {

		BigDecimal amount = resolveBonusPaymentAmount(aBonusLevelEO, aBonusSaleEvaluationEO.getSale());

		BCcBonusPaymentEO bonusPaymentEO = fillNewBonusPayment(
				new BCcBonusPaymentEO(),
				aBonusSaleEvaluationEO,
				aBonusLevelEO,
				aEvaluatedSaleCount,
				BCnBonusPaymentType.ORIGINAL,
				amount);
		return bonusPaymentEO;
	}

	protected BCcBonusPaymentEO createDeltaBonusPayment(
			BCcBonusSaleEvaluationEO aBonusSaleEvaluationEO,
			BCcBonusLevelEO aBonusLevelEO,
			Set<BCcBonusPaymentEO> aPaidBonusPaymentSet,
			Integer aEvaluatedSaleCount) {

		BigDecimal paidAmount = aPaidBonusPaymentSet.stream().map(BCcBonusPaymentEO::getAmount).filter(Objects::nonNull)
				.reduce(BigDecimal.ZERO, BigDecimal::add);
		BigDecimal amount = resolveBonusPaymentAmount(aBonusLevelEO, aBonusSaleEvaluationEO.getSale());
		BigDecimal deltaAmount = BCsCommonUtils.subtractBigDecimals(amount, paidAmount);

		BCcBonusPaymentEO bonusPaymentEO = fillNewBonusPayment(
				new BCcBonusPaymentEO(),
				aBonusSaleEvaluationEO,
				aBonusLevelEO,
				aEvaluatedSaleCount,
				BCnBonusPaymentType.DELTA,
				deltaAmount);
		return bonusPaymentEO;
	}

	protected abstract BigDecimal resolveBonusPaymentAmount(BCcBonusLevelEO aBonusLevelEO, BCcSaleEO aSaleEO);

	protected BigDecimal resolveBonusCalculationBaseAmount(BCcBonusLevelEO aBonusLevelEO, BCcSaleEO aSaleEO) {
		return null;
	}

	protected BigDecimal resolveBonusCalculationBasePercentage(BCcBonusLevelEO aBonusLevelEO, BCcSaleEO aSaleEO) {
		return null;
	}

	protected BCcBonusPaymentEO fillNewBonusPayment(
			BCcBonusPaymentEO aBonusPaymentEO,
			BCcBonusSaleEvaluationEO aBonusSaleEvaluationEO,
			BCcBonusLevelEO aBonusLevelEO,
			Integer aEvaluatedSaleCount,
			BCnBonusPaymentType aBonusPaymentType,
			BigDecimal aAmount) {

		BigDecimal bonusCalculationBaseAmount = resolveBonusCalculationBaseAmount(aBonusLevelEO, aBonusSaleEvaluationEO.getSale());
		BigDecimal bonusCalculationBasePercentage = resolveBonusCalculationBasePercentage(aBonusLevelEO, aBonusSaleEvaluationEO.getSale());

		aBonusPaymentEO.setBonus(aBonusLevelEO.getBonus());
		aBonusPaymentEO.setBonusSaleEvaluation(aBonusSaleEvaluationEO);
		aBonusPaymentEO.setBonusLevel(aBonusLevelEO);
		aBonusPaymentEO.setEvaluatedSaleCount(aEvaluatedSaleCount);
		aBonusPaymentEO.setBonusCalculationBaseAmount(bonusCalculationBaseAmount);
		aBonusPaymentEO.setBonusCalculationBasePercentage(bonusCalculationBasePercentage);
		aBonusPaymentEO.setPaymentType(aBonusPaymentType);
		aBonusPaymentEO.setAmount(aAmount);
		aBonusPaymentEO.setPaid(false);
		aBonusPaymentEO.setPaidBy(null);
		aBonusPaymentEO.setPaidAt(null);

		return aBonusPaymentEO;
	}

	protected static final class BCcBonusLevelData {

		private final Set<BCcBonusLevelEO> reachedBonusLevelSet;
		private final BCcBonusLevelEO currentBonusLevel;
		private final int carCount;

		public BCcBonusLevelData(
				Set<BCcBonusLevelEO> aReachedBonusLevelSet,
				BCcBonusLevelEO aCurrentBonusLevel, int aCarCount) {
			reachedBonusLevelSet = aReachedBonusLevelSet;
			currentBonusLevel = aCurrentBonusLevel;
			carCount = aCarCount;
		}

		public Set<BCcBonusLevelEO> getReachedBonusLevelSet() {
			return reachedBonusLevelSet;
		}

		public BCcBonusLevelEO getCurrentBonusLevel() {
			return currentBonusLevel;
		}

		public int getCarCount() {
			return carCount;
		}
	}
}
