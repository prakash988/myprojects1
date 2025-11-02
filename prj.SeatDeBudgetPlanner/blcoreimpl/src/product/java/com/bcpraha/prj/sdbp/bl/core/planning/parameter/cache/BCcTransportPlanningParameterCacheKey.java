package com.bcpraha.prj.sdbp.bl.core.planning.parameter.cache;

import java.util.Date;

import com.bcpraha.common.common.BCcHashCodeBuilder;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.prj.sdbp.bl.core.common.BCcDatedCache;

/**
 * <p>
 * Title: {@link BCcTransportPlanningParameterCacheKey}
 * </p>
 * <p>
 * Description: Transport Planning Parameter Cache Key
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 15.09.2021 14:23
 */
public class BCcTransportPlanningParameterCacheKey implements BCcDatedCache.BCiCacheKey {

	private final BCcDataId carModelId;
	private final BCcDataId transshipPointId;
	private final Date relevantDate;

	/**
	 * @param aCarModelId car model id
	 * @param aTransshipPointId transship point id
	 * @param aRelevantDate relevant date
	 */
	public BCcTransportPlanningParameterCacheKey(
			BCcDataId aCarModelId,
			BCcDataId aTransshipPointId,
			Date aRelevantDate) {

		carModelId = aCarModelId;
		transshipPointId = aTransshipPointId;
		relevantDate = aRelevantDate;
	}

	/**
	 * @return car model id
	 */
	public BCcDataId getCarModelId() {
		return carModelId;
	}

	/**
	 * @return transship point id
	 */
	public BCcDataId getTransshipPointId() {
		return transshipPointId;
	}

	@Override
	public Date getRelevantDate() {
		return relevantDate;
	}

	@Override
	public boolean equals(Object aObject) {

		if (this == aObject) {
			return true;
		}
		if (aObject == null) {
			return false;
		}
		if (!this.getClass().equals(aObject.getClass())) {
			return false;
		}

		BCcTransportPlanningParameterCacheKey obj = (BCcTransportPlanningParameterCacheKey) aObject;
		return BCsObjectUtils.objectsEqual(carModelId, obj.getCarModelId())
				&& BCsObjectUtils.objectsEqual(transshipPointId, obj.getTransshipPointId());
	}

	@Override
	public int hashCode() {
		BCcHashCodeBuilder builder = new BCcHashCodeBuilder();
		builder.append(carModelId);
		builder.append(transshipPointId);

		return builder.toHashCode();
	}
}
