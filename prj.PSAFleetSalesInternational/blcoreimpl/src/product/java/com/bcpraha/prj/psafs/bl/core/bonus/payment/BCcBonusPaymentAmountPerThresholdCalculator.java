package com.bcpraha.prj.psafs.bl.core.bonus.payment;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.springframework.stereotype.Component;

import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusSalesEvaluationType;
import com.bcpraha.prj.psafs.dal.dao.bonus.BCiBonusDAO;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcBonusEO;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcBonusLevelEO;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcBonusPaymentEO;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcBonusSaleEvaluationEO;
import com.bcpraha.prj.psafs.dal.eo.sales.BCcSaleEO;

/**
 * <p>
 * Title: {@link BCcBonusPaymentAmountPerThresholdCalculator}
 * </p>
 * <p>
 * Description: Bonus pyment amount per threshold calculator
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 02.04.2022 14:05
 */
@Component
public class BCcBonusPaymentAmountPerThresholdCalculator extends BCcCommonBonusPaymentCalculator implements BCiBonusPaymentCalculator {

	@Override
	public void updateBonusPayments(BCcBonusEO aBonusEO) {

		BCiBonusDAO bonusDAO = getDaoManager().getBonusDAO();
		BCcBonusLevelData bonusLevelData = resolveBonusLevelData(aBonusEO);

		Set<BCcBonusLevelEO> reachedBonusLevelSet = bonusLevelData.getReachedBonusLevelSet();
		List<BCcBonusPaymentEO> bonusPaymentList = bonusDAO.getBonusPaymentList(aBonusEO.getBonusId(), null, null, null);

		Set<BCcBonusPaymentEO> paidBonusPaymentSet = new HashSet<>();
		for (BCcBonusPaymentEO bonusPaymentEO : bonusPaymentList) {
			BCcBonusLevelEO bonusLevelEO = bonusPaymentEO.getBonusLevel();

			boolean validLevel = reachedBonusLevelSet.contains(bonusLevelEO);
			if (!validLevel) {
				if (bonusPaymentEO.isPaid()) {
					return;
				}
				bonusDAO.deleteBonusPayment(bonusPaymentEO);
			}

			BCcBonusSaleEvaluationEO bonusSaleEvaluationEO = bonusPaymentEO.getBonusSaleEvaluation();
			if (bonusSaleEvaluationEO.isDeleted() || !BCnBonusSalesEvaluationType.PAID.equals(bonusSaleEvaluationEO.getEvaluationType())) {
				if (!bonusPaymentEO.isPaid()) {
					bonusDAO.deleteBonusPayment(bonusPaymentEO);
				}
			}
			paidBonusPaymentSet.add(bonusPaymentEO);
		}

		BCcBonusLevelEO currentBonusLevelEO = bonusLevelData.getCurrentBonusLevel();
		if (currentBonusLevelEO == null) {
			return;
		}

		boolean isCurrentBonusLevelPaid = paidBonusPaymentSet.stream().anyMatch(e -> BCsObjectUtils.objectsEqual(
				e.getBonusLevel(),
				currentBonusLevelEO));
		if (isCurrentBonusLevelPaid) {
			return;
		}

		List<BCcBonusSaleEvaluationEO> bonusSaleEvaluationList = bonusDAO.getBonusSaleEvaluationList(
				aBonusEO.getBonusId(),
				null,
				BCnBonusSalesEvaluationType.PAID,
				false,
				false,
				1);

		if (bonusSaleEvaluationList.isEmpty()) {
			return;
		}

		BCcBonusSaleEvaluationEO bonusSaleEvaluationEO = bonusSaleEvaluationList.get(0);
		insertBonusPayment(bonusSaleEvaluationEO, currentBonusLevelEO, bonusLevelData.getCarCount(), paidBonusPaymentSet);
	}

	@Override
	protected BigDecimal resolveBonusPaymentAmount(BCcBonusLevelEO aBonusLevelEO, BCcSaleEO aSaleEO) {
		return aBonusLevelEO.getBonusValue();
	}
}
