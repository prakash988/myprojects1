package com.bcpraha.prj.sdbp.bl.core.planning.parameter.cache;

import java.util.Date;

import com.bcpraha.common.common.BCcHashCodeBuilder;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.prj.sdbp.bl.core.common.BCcDatedCache;

/**
 * <p>
 * Title: {@link BCcStockPlanningParameterCacheKey}
 * </p>
 * <p>
 * Description: Stock Planning Parameter Cache Key
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 15.09.2021 14:22
 */
public class BCcStockPlanningParameterCacheKey implements BCcDatedCache.BCiCacheKey {

	private final BCcDataId carModelId;
	private final BCcDataId customerCategoryId;
	private final Date relevantDate;

	/**
	 * @param aCarModelId car model id
	 * @param aCustomerCategoryId customer category id
	 * @param aRelevantDate relevant date
	 */
	public BCcStockPlanningParameterCacheKey(
			BCcDataId aCarModelId,
			BCcDataId aCustomerCategoryId,
			Date aRelevantDate) {

		carModelId = aCarModelId;
		customerCategoryId = aCustomerCategoryId;
		relevantDate = aRelevantDate;
	}

	/**
	 * @return car model id
	 */
	public BCcDataId getCarModelId() {
		return carModelId;
	}

	/**
	 * @return customer category id
	 */
	public BCcDataId getCustomerCategoryId() {
		return customerCategoryId;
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

		BCcStockPlanningParameterCacheKey obj = (BCcStockPlanningParameterCacheKey) aObject;
		return BCsObjectUtils.objectsEqual(customerCategoryId, obj.getCustomerCategoryId())
				&& BCsObjectUtils.objectsEqual(carModelId, obj.getCarModelId());
	}

	@Override
	public int hashCode() {
		BCcHashCodeBuilder builder = new BCcHashCodeBuilder();
		builder.append(carModelId);
		builder.append(customerCategoryId);

		return builder.toHashCode();
	}
}
