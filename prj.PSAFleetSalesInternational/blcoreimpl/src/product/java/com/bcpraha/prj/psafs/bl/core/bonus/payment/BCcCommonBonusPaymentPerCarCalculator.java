package com.bcpraha.prj.psafs.bl.core.bonus.payment;

import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusSalesEvaluationType;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.bonus.BCiBonusDAO;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcBonusEO;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcBonusLevelEO;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcBonusPaymentEO;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcBonusSaleEvaluationEO;

/**
 * <p>
 * Title: {@link BCcCommonBonusPaymentPerCarCalculator}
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
public abstract class BCcCommonBonusPaymentPerCarCalculator extends BCcCommonBonusPaymentCalculator implements BCiBonusPaymentCalculator {

	@Autowired
	private BCiDaoManager daoManager;

	@Override
	public void updateBonusPayments(BCcBonusEO aBonusEO) {

		BCiBonusDAO bonusDAO = daoManager.getBonusDAO();

		BCcBonusLevelData bonusLevelData = resolveBonusLevelData(aBonusEO);

		Set<BCcBonusLevelEO> reachedBonusLevelSet = bonusLevelData.getReachedBonusLevelSet();
		Set<BCcDataId> validBonusLevelIdSet = reachedBonusLevelSet.stream()
				.map(BCcBonusLevelEO::getBonusLevelId).collect(Collectors.toSet());

		List<BCcBonusPaymentEO> bonusPaymentList = bonusDAO.getBonusPaymentList(aBonusEO.getBonusId(), false, validBonusLevelIdSet, false);
		for (BCcBonusPaymentEO bonusPaymentEO : bonusPaymentList) {
			bonusDAO.deleteBonusPayment(bonusPaymentEO);
		}

		bonusDAO.flush();

		BCcBonusLevelEO currentBonusLevelEO = bonusLevelData.getCurrentBonusLevel();
		if (currentBonusLevelEO == null) {
			return;
		}

		List<BCcBonusSaleEvaluationEO> bonusSaleEvaluationList = bonusDAO.getBonusSaleEvaluationList(
				aBonusEO.getBonusId(),
				currentBonusLevelEO.getBonusLevelId(),
				BCnBonusSalesEvaluationType.PAID,
				null,
				false,
				null);

		for (BCcBonusSaleEvaluationEO bonusSaleEvaluationEO : bonusSaleEvaluationList) {
			Collection<BCcBonusPaymentEO> bonusPaymentCollection = bonusSaleEvaluationEO.getBonusPaymentCollection();

			Set<BCcBonusPaymentEO> paidBonusPaymentSet = new HashSet<>();
			Set<BCcBonusPaymentEO> deletedBonusPaymentSet = new HashSet<>();
			boolean isOverPayed = false;
			for (BCcBonusPaymentEO bonusPaymentEO : bonusPaymentCollection) {
				if (!reachedBonusLevelSet.contains(bonusPaymentEO.getBonusLevel())) {
					isOverPayed = true;
				}
				if (bonusPaymentEO.isPaid()) {
					paidBonusPaymentSet.add(bonusPaymentEO);
				}
				else {
					deletedBonusPaymentSet.add(bonusPaymentEO);
				}
			}

			if (isOverPayed) {
				continue;
			}

			deletedBonusPaymentSet.forEach(bonusDAO::deleteBonusPayment);
			insertBonusPayment(bonusSaleEvaluationEO, currentBonusLevelEO, bonusLevelData.getCarCount(), paidBonusPaymentSet);
		}
	}

}
