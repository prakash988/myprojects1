package com.bcpraha.prj.psafs.dal.eo.car.extsys;

import java.util.Date;

/**
 * <p>
 * Title: {@link BCiExternalCarModelAttributeEO}
 * </p>
 * <p>
 * Description: External car model attribute EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 19.07.2018 10:29
 */
public interface BCiExternalCarModelAttributeEO {

	/**
	 * @return import date
	 */
	Date getImportDate();

	/**
	 * @return attribute code
	 */
	String getAttributeCode();

	/**
	 * @return attribute name
	 */
	String getAttributeName();

}
