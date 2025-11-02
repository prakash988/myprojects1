package com.bcpraha.prj.psafs.bl.core.extsys.carpool;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCiExternalCarPoolData}
 * </p>
 * <p>
 * Description: external car pool data
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 25.09.2023 15:14
 */
public interface BCiExternalCarPoolData {

	/**
	 * @return car segment id
	 */
	BCcDataId getCarSegmentId();

	/**
	 * @return car brand id
	 */
	BCcDataId getCarBrandId();

	/**
	 * @return car brand name
	 */
	String getCarBrandName();

	/**
	 * @return is other car brands
	 */
	boolean isOtherCarBrands();

	/**
	 * @return car count
	 */
	Integer getCarCount();

}
