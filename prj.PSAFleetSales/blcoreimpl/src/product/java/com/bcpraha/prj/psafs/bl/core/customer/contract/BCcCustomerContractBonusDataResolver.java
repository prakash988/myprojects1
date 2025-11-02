package com.bcpraha.prj.psafs.bl.core.customer.contract;

import java.math.BigDecimal;

import org.springframework.context.ApplicationContext;

import com.bcpraha.common.spring.common.context.BCsApplicationContext;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerContractPeriodSplitStrategyType;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractCarModelBonusEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractConditionCarModelBonusEO;

/**
 * <p>
 * Title: {@link BCcCustomerContractBonusDataResolver}
 * </p>
 * <p>
 * Description: customer contract bonus data resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 10/4/2019 3:07 PM
 */
public abstract class BCcCustomerContractBonusDataResolver implements BCiCustomerContractBonusDataResolver {

	/**
	 * Gets the strategy according to the customer contract bonus type
	 *
	 * @param aCustomerContractPeriodSplitStrategyType the customer contract period split strategy type
	 * @return the strategy
	 */
	public static BCiCustomerContractBonusDataResolver getResolver(BCnCustomerContractPeriodSplitStrategyType aCustomerContractPeriodSplitStrategyType) {

		String beanName;
		if (BCnCustomerContractPeriodSplitStrategyType.COPY_PREVIOUS_BETTER_MANUALLY_CHANGED_CONTRACT_CONDITIONS.equals(
				aCustomerContractPeriodSplitStrategyType)) {
			beanName = BCiCustomerContractBonusDataResolver.USE_BETTER_CUSTOMER_CONTRACT_BONUS_DATA_RESOLVER_BEAN_NAME;
		}
		else if (BCnCustomerContractPeriodSplitStrategyType.USE_NEW_CONTRACT_CONDITIONS.equals(aCustomerContractPeriodSplitStrategyType)) {
			beanName = BCiCustomerContractBonusDataResolver.USE_NEW_CUSTOMER_CONTRACT_BONUS_DATA_RESOLVER_BEAN_NAME;
		}
		else if (BCnCustomerContractPeriodSplitStrategyType.COPY_PREVIOUS_CONTRACT_CONDITIONS.equals(aCustomerContractPeriodSplitStrategyType)) {
			beanName = BCiCustomerContractBonusDataResolver.COPY_PREVIOUS_CUSTOMER_CONTRACT_BONUS_DATA_RESOLVER_BEAN_NAME;
		}
		else {
			throw new IllegalArgumentException("Unknown customer period split strategy type [" + aCustomerContractPeriodSplitStrategyType + "]!");
		}

		ApplicationContext applicationContext = BCsApplicationContext.getApplicationContext();
		BCiCustomerContractBonusDataResolver customerContractBonusDataResolver = applicationContext.getBean(
				beanName,
				BCiCustomerContractBonusDataResolver.class);
		return customerContractBonusDataResolver;
	}

	protected boolean resolveBonusChangedManually(
			BCcCustomerContractConditionCarModelBonusEO aOriginalCustomerContractConditionCarModelBonusEO,
			BCcCustomerContractCarModelBonusEO aOriginalCustomerContractCarModelBonusEO) {

		BigDecimal originalBonus = aOriginalCustomerContractConditionCarModelBonusEO == null ? null
				: aOriginalCustomerContractConditionCarModelBonusEO.getBonus();
		BigDecimal originalActionBonus = aOriginalCustomerContractConditionCarModelBonusEO == null ? null
				: aOriginalCustomerContractConditionCarModelBonusEO.getActionBonus();

		boolean bonusChangedManually = BCsObjectUtils.compare(aOriginalCustomerContractCarModelBonusEO.getBonus(), originalBonus, false) != 0;
		boolean actionBonusChangedManually = BCsObjectUtils.compare(
				aOriginalCustomerContractCarModelBonusEO.getActionBonus(),
				originalActionBonus,
				false) != 0;

		return bonusChangedManually || actionBonusChangedManually;
	}

	protected static final class BCcCustomerContractBonusData implements BCiCustomerContractBonusData {

		private final String carModelComment;
		private final Integer carCount;
		private final BigDecimal discount;
		private final BigDecimal bonus;
		private final BigDecimal volumeBonus;
		private final BigDecimal actionBonus;
		private final String bonusComment;

		public BCcCustomerContractBonusData(
				String aCarModelComment,
				Integer aCarCount,
				BigDecimal aDiscount,
				BigDecimal aBonus,
				BigDecimal aVolumeBonus,
				BigDecimal aActionBonus,
				String aBonusComment) {
			carModelComment = aCarModelComment;
			carCount = aCarCount;
			discount = aDiscount;
			bonus = aBonus;
			volumeBonus = aVolumeBonus;
			actionBonus = aActionBonus;
			bonusComment = aBonusComment;
		}

		@Override
		public String getCarModelComment() {
			return carModelComment;
		}

		@Override
		public Integer getCarCount() {
			return carCount;
		}

		@Override
		public BigDecimal getDiscount() {
			return discount;
		}

		@Override
		public BigDecimal getBonus() {
			return bonus;
		}

		@Override
		public BigDecimal getVolumeBonus() {
			return volumeBonus;
		}

		@Override
		public BigDecimal getActionBonus() {
			return actionBonus;
		}

		@Override
		public String getBonusComment() {
			return bonusComment;
		}
	}
}
