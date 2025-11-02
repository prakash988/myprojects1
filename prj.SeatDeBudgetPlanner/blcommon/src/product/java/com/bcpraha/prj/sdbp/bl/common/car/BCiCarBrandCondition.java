package com.bcpraha.prj.sdbp.bl.common.car;

import java.util.Set;

/**
 * <p>
 * Title: {@link BCiCarBrandCondition}
 * </p>
 * <p>
 * Description: The car brand condition
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 28.03.2022 22:35
 */
public interface BCiCarBrandCondition {

	/**
	 * @return the car brand set
	 */
	Set<BCnCarBrand> getCarBrandSet();

}
