package com.bcpraha.prj.psafs.bl.core.extsys.carpool;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCcExternalCarPoolData}
 * </p>
 * <p>
 * Description: TODO: Add description
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 25.09.2023 15:05
 */
public class BCcExternalCarPoolData implements BCiExternalCarPoolData {

	private final BCcDataId carSegmentId;
	private final BCcDataId carBrandId;
	private final String carBrandName;
	private final boolean isOtherCarBrands;
	private final Integer carCount;

	/**
	 * @param aCarSegmentId car segment id
	 * @param aCarBrandId car brand id
	 * @param aCarBrandName car brand name
	 * @param aIsOtherCarBrands is other car brands
	 * @param aCarCount car count
	 */
	public BCcExternalCarPoolData(
			BCcDataId aCarSegmentId,
			BCcDataId aCarBrandId,
			String aCarBrandName,
			boolean aIsOtherCarBrands,
			Integer aCarCount) {
		carSegmentId = aCarSegmentId;
		carBrandId = aCarBrandId;
		carBrandName = aCarBrandName;
		isOtherCarBrands = aIsOtherCarBrands;
		carCount = aCarCount;
	}

	@Override
	public BCcDataId getCarSegmentId() {
		return carSegmentId;
	}

	@Override
	public BCcDataId getCarBrandId() {
		return carBrandId;
	}

	@Override
	public String getCarBrandName() {
		return carBrandName;
	}

	public boolean isOtherCarBrands() {
		return isOtherCarBrands;
	}

	@Override
	public Integer getCarCount() {
		return carCount;
	}
}