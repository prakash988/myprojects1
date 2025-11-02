package com.bcpraha.prj.sdbp.bl.core.planning.parameter.cache;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCcTransportPlanningParameterCacheValue}
 * </p>
 * <p>
 * Description: Transport Planning Parameter Cache Value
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
public class BCcTransportPlanningParameterCacheValue {

	private final BCcDataId transportPlanningParameterId;
	private final int transitInDays;
	private final int transshipInDays;
	private final int transitToDealerInDays;
	private final Date validSince;
	private final Date validUntil;

	/**
	 * Instantiates a new transport planning parameter cache value.
	 *
	 * @param aTransportPlanningParameterId the transport planning parameter id
	 * @param aTransitInDays the transit in days
	 * @param aTransshipInDays the transship in days
	 * @param aTransitToDealerInDays the transit to dealer in days
	 * @param aValidSince the valid since
	 * @param aValidUntil the valid until
	 */
	public BCcTransportPlanningParameterCacheValue(
			BCcDataId aTransportPlanningParameterId,
			int aTransitInDays,
			int aTransshipInDays,
			int aTransitToDealerInDays,
			Date aValidSince,
			Date aValidUntil) {

		transportPlanningParameterId = aTransportPlanningParameterId;
		transitInDays = aTransitInDays;
		transshipInDays = aTransshipInDays;
		transitToDealerInDays = aTransitToDealerInDays;
		validSince = aValidSince;
		validUntil = aValidUntil;
	}

	/**
	 * Gets transport planning parameter id.
	 *
	 * @return the transport planning parameter id
	 */
	public BCcDataId getTransportPlanningParameterId() {
		return transportPlanningParameterId;
	}

	/**
	 * Gets transit in days.
	 *
	 * @return the transit in days
	 */
	public int getTransitInDays() {
		return transitInDays;
	}

	/**
	 * Gets transship in days.
	 *
	 * @return the transship in days
	 */
	public int getTransshipInDays() {
		return transshipInDays;
	}

	/**
	 * Gets transit to dealer in days.
	 *
	 * @return the transit to dealer in days
	 */
	public int getTransitToDealerInDays() {
		return transitToDealerInDays;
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
