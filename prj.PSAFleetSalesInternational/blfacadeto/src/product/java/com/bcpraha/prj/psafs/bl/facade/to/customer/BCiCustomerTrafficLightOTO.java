package com.bcpraha.prj.psafs.bl.facade.to.customer;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiCustomerTrafficLightOTO}
 * </p>
 * <p>
 * Description: The customer traffic light OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 28.10.2020 0:10
 */
@PlTO
public interface BCiCustomerTrafficLightOTO extends BCiKeyValueOTO<BCcDataId, String> {

	/**
	 * @return the color code (#rrggbb)
	 */
	String getColor();

}
