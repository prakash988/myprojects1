package com.bcpraha.prj.sdbp.bl.core.planning.parameter.cache;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCcStockPlanningParameterCacheValue}
 * </p>
 * <p>
 * Description: Stock Planning Parameter Cache Value
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 22.09.2021 12:39
 */
public class BCcStockPlanningParameterCacheValue {

	private final BCcDataId stockPlanningParameterId;
	private final int stockInDays;
	private final Date validSince;
	private final Date validUntil;

	/**
	 * Instantiates a new stock planning parameter cache value.
	 *
	 * @param aStockPlanningParameterId the a stock planning parameter id
	 * @param aStockInDays the a stock in days
	 * @param aValidSince the a valid since
	 * @param aValidUntil the a valid until
	 */
	public BCcStockPlanningParameterCacheValue(
			BCcDataId aStockPlanningParameterId,
			int aStockInDays,
			Date aValidSince,
			Date aValidUntil) {

		stockPlanningParameterId = aStockPlanningParameterId;
		stockInDays = aStockInDays;
		validSince = aValidSince;
		validUntil = aValidUntil;
	}

	/**
	 * Gets stock planning parameter id.
	 *
	 * @return the stock planning parameter id
	 */
	public BCcDataId getStockPlanningParameterId() {
		return stockPlanningParameterId;
	}

	/**
	 * Gets stock in days.
	 *
	 * @return the stock in days
	 */
	public int getStockInDays() {
		return stockInDays;
	}

	/**
	 * Gets valid since.
	 *
	 * @return the valid since
	 */
	public Date getValidSince() {
		return validSince;
	}

	/**
	 * Gets valid until.
	 *
	 * @return the valid until
	 */
	public Date getValidUntil() {
		return validUntil;
	}
}
