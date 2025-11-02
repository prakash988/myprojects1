package com.bcpraha.prj.sdbp.dal.eo.car;

import com.bcpraha.prj.sdbp.bl.common.car.BCnCarBrand;

/**
 * <p>
 * Title: {@link BCiCarBrandDependentEO}
 * </p>
 * <p>
 * Description: The car brand dependent EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 28.03.2022 22:52
 */
public interface BCiCarBrandDependentEO {

	/**
	 * @return the car brand
	 */
	BCnCarBrand getCarBrand();

}
