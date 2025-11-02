package com.bcpraha.prj.psafs.bl.facade.admin;

import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeType;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelAttributeEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCiExternalCarModelAttributeEO;

/**
 * <p>
 * Title: {@link BCiCarModelAttributeData}
 * </p>
 * <p>
 * Description: Car model attribute data
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 20.07.2018 12:53
 */
public interface BCiCarModelAttributeData {

	/**
	 * @return attribute type
	 */
	BCnCarModelAttributeType getAttributeType();

	/**
	 * @return car model attribute
	 */
	BCcCarModelAttributeEO getAttribute();

	/**
	 * @return external attribute
	 */
	BCiExternalCarModelAttributeEO getExternalAttribute();

}
