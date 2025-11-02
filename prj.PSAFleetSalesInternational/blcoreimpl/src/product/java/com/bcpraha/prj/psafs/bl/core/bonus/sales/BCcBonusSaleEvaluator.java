package com.bcpraha.prj.psafs.bl.core.bonus.sales;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.apache.commons.collections4.list.UnmodifiableList;
import org.hibernate.LockMode;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.datatype.BCcDateRange;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusExclusionConditionType;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusRecipientType;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusType;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnReferenceDateType;
import com.bcpraha.prj.psafs.bl.core.bonus.BCiBonusSaleEvaluator;
import com.bcpraha.prj.psafs.bl.core.bonus.BCnBonusSaleEvaluationResultType;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.bonus.BCiBonusDAO;
import com.bcpraha.prj.psafs.dal.dao.sales.BCiSalesDAO;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcBonusCarUtilizationExclusionEO;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcBonusEO;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcBonusExclusionEO;
import com.bcpraha.prj.psafs.dal.eo.sales.BCcSaleEO;

/**
 * <p>
 * Title: {@link BCcBonusSaleEvaluator}
 * </p>
 * <p>
 * Description: Bonus sale evaluator
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 15.03.2022 15:36
 */
public class BCcBonusSaleEvaluator implements BCiBonusSaleEvaluator {

	private final BCiDaoManager daoManager;

	private final BCcDateRange validPeriod;
	private final BCnReferenceDateType referenceDateType;
	private final List<BCiBonusCondition> bonusConditionList;

	/**
	 * @param aDaoManager sale loader
	 * @param aBonusEO bonus EO
	 */
	public BCcBonusSaleEvaluator(BCiDaoManager aDaoManager, BCcBonusEO aBonusEO) {
		daoManager = aDaoManager;

		referenceDateType = aBonusEO.getReferenceDateType();
		validPeriod = BCcDateRange.of(aBonusEO.getValidSince(), aBonusEO.getValidUntil());

		List<BCnBonusConditionType> bonusConditionTypeList = loadBonusConditionConfiguration(aBonusEO);

		bonusConditionList = new UnmodifiableList<>(initBonusConditions(daoManager, aBonusEO, bonusConditionTypeList));
	}

	private List<BCnBonusConditionType> loadBonusConditionConfiguration(BCcBonusEO aBonusEO) {
		List<BCnBonusConditionType> bonusConditionTypeList = new ArrayList<>();

		bonusConditionTypeList.add(BCnBonusConditionType.RECIPIENT_CONDITION);

		boolean customerExclusionSupported =
				BCnBonusRecipientType.LEASER.equals(aBonusEO.getBonusRecipientType()) && aBonusEO.getTripartiteSalesInclusionType() != null;

		BCnBonusType bonusType = aBonusEO.getBonusType();
		if (BCnBonusType.VOLUME.equals(bonusType)) {
			bonusConditionTypeList.add(BCnBonusConditionType.SUBSIDIARY_EXCLUSION);
			bonusConditionTypeList.add(BCnBonusConditionType.LEASER_EXCLUSION);
			bonusConditionTypeList.add(BCnBonusConditionType.CAR_UTILIZATION_EXCLUSION);
			bonusConditionTypeList.add(BCnBonusConditionType.CAR_MODEL_EXCLUSION);

			if (customerExclusionSupported) {
				bonusConditionTypeList.add(BCnBonusConditionType.CUSTOMER_EXCLUSION);
			}
		}
		else if (BCnBonusType.RANGE.equals(bonusType)) {
			bonusConditionTypeList.add(BCnBonusConditionType.SUBSIDIARY_EXCLUSION);
			bonusConditionTypeList.add(BCnBonusConditionType.LEASER_EXCLUSION);
			bonusConditionTypeList.add(BCnBonusConditionType.CAR_MODEL_INCLUSION);
			if (customerExclusionSupported) {
				bonusConditionTypeList.add(BCnBonusConditionType.CUSTOMER_EXCLUSION);
			}
		}
		else if (BCnBonusType.LUMP.equals(bonusType)) {
			bonusConditionTypeList.add(BCnBonusConditionType.SUBSIDIARY_EXCLUSION);
			bonusConditionTypeList.add(BCnBonusConditionType.LEASER_EXCLUSION);
			bonusConditionTypeList.add(BCnBonusConditionType.CAR_UTILIZATION_EXCLUSION);
			bonusConditionTypeList.add(BCnBonusConditionType.CAR_MODEL_INCLUSION);
			if (customerExclusionSupported) {
				bonusConditionTypeList.add(BCnBonusConditionType.CUSTOMER_EXCLUSION);
			}
		}
		else {
			throw new IllegalStateException("Unsupported bonus type [" + bonusType + "]!");
		}

		return bonusConditionTypeList;
	}

	protected List<BCiBonusCondition> initBonusConditions(
			BCiDaoManager aDaoManager,
			BCcBonusEO aBonusEO,
			List<BCnBonusConditionType> aSupportedBonusConditionTypeList) {

		List<BCiBonusCondition> bonusExclusionList = new ArrayList<>();
		bonusExclusionList.add(new BCcBonusRecipientCondition(aBonusEO));

		if (aSupportedBonusConditionTypeList.contains(BCnBonusConditionType.CAR_MODEL_INCLUSION)) {
			bonusExclusionList.add(new BCcCarModelBonusBonusCondition(aBonusEO));
		}

		for (BCcBonusExclusionEO bonusExclusionEO : aBonusEO.getBonusExclusionCollection()) {
			BCnBonusExclusionConditionType bonusExclusionConditionType = bonusExclusionEO.getBonusExclusionConditionType();

			if (BCnBonusExclusionConditionType.CUSTOMER.equals(bonusExclusionConditionType)
					&& aSupportedBonusConditionTypeList.contains(BCnBonusConditionType.CUSTOMER_EXCLUSION)) {
				bonusExclusionList.add(new BCcCustomerBasedBonusExclusion(bonusExclusionEO));
			}
			else if (BCnBonusExclusionConditionType.CUSTOMER_SUBSIDIARY.equals(bonusExclusionConditionType)
					&& aSupportedBonusConditionTypeList.contains(BCnBonusConditionType.SUBSIDIARY_EXCLUSION)) {
				bonusExclusionList.add(new BCcCustomerBasedBonusExclusion(bonusExclusionEO));
			}
			else if (BCnBonusExclusionConditionType.LEASER.equals(bonusExclusionConditionType)
					&& aSupportedBonusConditionTypeList.contains(BCnBonusConditionType.LEASER_EXCLUSION)) {
				bonusExclusionList.add(new BCcCustomerBasedBonusExclusion(bonusExclusionEO));
			}
			else if (BCnBonusExclusionConditionType.UTILIZATION.equals(bonusExclusionConditionType)
					&& aSupportedBonusConditionTypeList.contains(BCnBonusConditionType.CAR_UTILIZATION_EXCLUSION)) {
				BCiBonusDAO bonusDAO = aDaoManager.getBonusDAO();
				BCcBonusCarUtilizationExclusionEO bonusCarUtilizationExclusionEO = bonusDAO.getBonusCarUtilizationExclusion(
						bonusExclusionEO.getBonusExclusionId(),
						LockMode.NONE);

				bonusExclusionList.add(new BCcCarUtilizationBonusExclusionCondition(aDaoManager, bonusCarUtilizationExclusionEO));
			}
			else if (BCnBonusExclusionConditionType.CAR_MODEL.equals(bonusExclusionConditionType)
					&& aSupportedBonusConditionTypeList.contains(BCnBonusConditionType.CAR_MODEL_EXCLUSION)) {
				bonusExclusionList.add(new BCcCarModelBonusExclusion(bonusExclusionEO));
			}
			else {
				/* HPTASK simon.kohout 02.04.2022 0:02 log */
			}
		}
		return bonusExclusionList;
	}

	@Override
	public BCnBonusSaleEvaluationResultType evaluateSale(BCcDataId aSaleId) {
		BCiSalesDAO salesDAO = daoManager.getSalesDAO();
		BCcSaleEO saleEO = salesDAO.getSale(aSaleId, LockMode.NONE);

		boolean isSaleRelevant = resolveIsSaleRelevant(saleEO);
		if (!isSaleRelevant) {
			return BCnBonusSaleEvaluationResultType.INVALID;
		}

		boolean isValid = true;
		for (BCiBonusCondition bonusCondition : bonusConditionList) {
			BCnBonusSaleEvaluationResultType bonusEvaluationType = bonusCondition.evaluateCondition(saleEO, resolveReferentDate(saleEO));
			if (BCnBonusSaleEvaluationResultType.INVALID.equals(bonusEvaluationType)) {
				return BCnBonusSaleEvaluationResultType.INVALID;
			}
			if (BCnBonusSaleEvaluationResultType.COUNTED.equals(bonusEvaluationType)) {
				isValid = false;
			}
		}

		return isValid ? BCnBonusSaleEvaluationResultType.VALID : BCnBonusSaleEvaluationResultType.COUNTED;
	}

	private boolean resolveIsSaleRelevant(BCcSaleEO aSaleEO) {

		if (aSaleEO.getEffectiveDeliveryDate() == null) {
			return false;
		}

		Date referentDate = resolveReferentDate(aSaleEO);
		if (referentDate == null) {
			return false;
		}

		BCcDateRange validPeriod = getValidPeriod();
		return BCsCommonUtils.resolveIsInDateRange(validPeriod, referentDate);
	}

	private Date resolveReferentDate(BCcSaleEO aSaleEO) {
		if (BCnReferenceDateType.DELIVERY.equals(this.referenceDateType)) {
			return aSaleEO.getEffectiveDeliveryDate();
		}
		else if (BCnReferenceDateType.REGISTRATION.equals(this.referenceDateType)) {
			return aSaleEO.getRegistrationDate();
		}
		else if (BCnReferenceDateType.ORDER.equals(this.referenceDateType)) {
			return aSaleEO.getOrderDate();
		}
		throw new IllegalStateException("Unsupported reference date type!");
	}

	private BCcDateRange getValidPeriod() {
		return validPeriod;
	}

}
