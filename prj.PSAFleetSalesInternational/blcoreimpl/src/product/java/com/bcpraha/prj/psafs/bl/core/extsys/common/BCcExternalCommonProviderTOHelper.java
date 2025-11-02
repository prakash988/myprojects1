package com.bcpraha.prj.psafs.bl.core.extsys.common;

import java.math.BigDecimal;
import java.util.Date;
import java.util.TimeZone;

import com.bcpraha.lib.customer.psa.ws.common.BCcDateInterval;
import com.bcpraha.lib.customer.psa.ws.common.BCcPercentOrMoneyAmountData;
import com.bcpraha.lib.customer.psa.ws.common.BCiDateInterval;
import com.bcpraha.lib.ws.to.common.BCcMoneyAmount;
import com.bcpraha.lib.ws.to.common.BCnIso3CurrencyCode;
import com.bcpraha.prj.psafs.bl.common.context.BCsLocaleContextHolder;
import com.bcpraha.prj.psafs.dal.eo.system.BCcCurrencyEO;

/**
 * <p>
 * Title: {@link BCcExternalCommonProviderTOHelper}
 * </p>
 * <p>
 * Description: The external common provider TO helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 06.02.2022 13:27
 */
public abstract class BCcExternalCommonProviderTOHelper {

	protected BCiDateInterval createDateInterval(Date aStartDate, Date aEndDate) {

		if (aStartDate == null && aEndDate == null) {
			return null;
		}

		TimeZone timeZone = BCsLocaleContextHolder.getTimeZone();

		BCcDateInterval dateInterval = new BCcDateInterval();
		dateInterval.setStartDate(aStartDate == null ? null : aStartDate.toInstant().atZone(timeZone.toZoneId()).toLocalDate());
		dateInterval.setEndDate(aEndDate == null ? null : aEndDate.toInstant().atZone(timeZone.toZoneId()).toLocalDate());

		return dateInterval;
	}

	protected BCcMoneyAmount createMoneyAmount(BigDecimal aAmount, BCcCurrencyEO aCurrencyEO) {
		if (aAmount == null) {
			return null;
		}

		if (aCurrencyEO == null) {
			throw new IllegalArgumentException("The currency is not specified!");
		}

		BCnIso3CurrencyCode currencyCode = BCnIso3CurrencyCode.fromValue(aCurrencyEO.getIso3Code());
		if (currencyCode == null) {
			throw new IllegalStateException("The currency [" + aCurrencyEO.getIso3Code() + "] can't be converted!");
		}

		return new BCcMoneyAmount(aAmount, currencyCode);
	}

	protected BCcPercentOrMoneyAmountData createPercentOrMoneyAmountData(
			BigDecimal aPercentage,
			BigDecimal aAmount,
			BCcCurrencyEO aCurrencyEO) {

		if (aPercentage == null && aAmount == null) {
			return null;
		}
		if (aPercentage != null && aAmount != null) {
			throw new IllegalArgumentException("Either only percentage or only amount has to be specified!");
		}

		if (aPercentage != null) {
			return new BCcPercentOrMoneyAmountData(aPercentage);
		}
		else {
			return new BCcPercentOrMoneyAmountData(createMoneyAmount(aAmount, aCurrencyEO));
		}
	}
}
