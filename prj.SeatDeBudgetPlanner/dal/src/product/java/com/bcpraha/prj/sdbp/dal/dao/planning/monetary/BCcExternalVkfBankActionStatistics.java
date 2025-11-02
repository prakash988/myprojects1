package com.bcpraha.prj.sdbp.dal.dao.planning.monetary;

import java.math.BigDecimal;

/**
 * <p>
 * Title: {@link BCcExternalVkfBankActionStatistics}
 * </p>
 * <p>
 * Description: External VKF bank action statistics
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 19.06.2020 13:34
 */
public class BCcExternalVkfBankActionStatistics implements BCiExternalVkfBankActionStatistics {

	private final Long vkfBankActionGroupIdent;
	private final Integer carCount;
	private final BigDecimal amountSum;

	/**
	 * @param aVkfBankActionGroupIdent ident
	 * @param aCarCount car count
	 * @param aAmountSum amount sum
	 */
	public BCcExternalVkfBankActionStatistics(Long aVkfBankActionGroupIdent, Long aCarCount, BigDecimal aAmountSum) {
		vkfBankActionGroupIdent = aVkfBankActionGroupIdent;
		carCount = aCarCount != null ? aCarCount.intValue() : null;
		amountSum = aAmountSum;
	}

	@Override
	public Long getVkfBankActionGroupIdent() {
		return vkfBankActionGroupIdent;
	}

	@Override
	public Integer getCarCount() {
		return carCount;
	}

	@Override
	public BigDecimal getAmountSum() {
		return amountSum;
	}
}