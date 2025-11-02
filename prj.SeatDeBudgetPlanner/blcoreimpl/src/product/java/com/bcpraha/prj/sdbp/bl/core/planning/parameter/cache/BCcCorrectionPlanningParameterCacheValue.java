package com.bcpraha.prj.sdbp.bl.core.planning.parameter.cache;

import java.util.Date;
import java.util.Objects;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdbp.bl.common.planning.parameter.BCnPlanningParameterType;

/**
 * <p>
 * Title: {@link BCcCorrectionPlanningParameterCacheValue}
 * </p>
 * <p>
 * Description: Correction planning parameter cache value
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
public class BCcCorrectionPlanningParameterCacheValue {

	private final BCcDataId correctionPlanningParameterId;
	private final BCnPlanningParameterType planningParameterType;
	private final int correctionValue;
	private final Date validSince;
	private final Date validUntil;

	/**
	 * Instantiates a new correction planning parameter cache value.
	 *
	 * @param aCorrectionPlanningParameterId the correction planning parameter id
	 * @param aPlanningParameterType the planning parameter type
	 * @param aCorrectionValue the correction value
	 * @param aValidSince the valid since
	 * @param aValidUntil the valid until
	 */
	public BCcCorrectionPlanningParameterCacheValue(
			BCcDataId aCorrectionPlanningParameterId,
			BCnPlanningParameterType aPlanningParameterType,
			int aCorrectionValue,
			Date aValidSince,
			Date aValidUntil) {

		correctionPlanningParameterId = aCorrectionPlanningParameterId;
		planningParameterType = aPlanningParameterType;
		correctionValue = aCorrectionValue;
		validSince = aValidSince;
		validUntil = aValidUntil;
	}

	/**
	 * Gets correction planning parameter id.
	 *
	 * @return the correction planning parameter id
	 */
	public BCcDataId getCorrectionPlanningParameterId() {
		return correctionPlanningParameterId;
	}

	/**
	 * Gets correction value.
	 *
	 * @return the correction value
	 */
	public int getCorrectionValue() {
		return correctionValue;
	}

	/**
	 * Gets planning parameter type.
	 *
	 * @return the planning parameter type
	 */
	public BCnPlanningParameterType getPlanningParameterType() {
		return planningParameterType;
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

	@Override
	public boolean equals(Object aOther) {
		if (this == aOther) {
			return true;
		}
		if (aOther == null || getClass() != aOther.getClass()) {
			return false;
		}
		BCcCorrectionPlanningParameterCacheValue that = (BCcCorrectionPlanningParameterCacheValue) aOther;
		return correctionPlanningParameterId.equals(that.correctionPlanningParameterId);
	}

	@Override
	public int hashCode() {
		return Objects.hash(correctionPlanningParameterId);
	}
}
