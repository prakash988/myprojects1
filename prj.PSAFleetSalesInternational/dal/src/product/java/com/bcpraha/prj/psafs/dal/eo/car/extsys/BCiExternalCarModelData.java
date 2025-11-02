package com.bcpraha.prj.psafs.dal.eo.car.extsys;

import java.util.Date;

/**
 * <p>
 * Title: {@link BCiExternalCarModelData}
 * </p>
 * <p>
 * Description: External car model data
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 09.03.2023 10:53
 */
public interface BCiExternalCarModelData {

	/**
	 * @return the importDate
	 */
	Date getImportDate();

	/**
	 * @param aImportDate the importDate
	 */
	void setImportDate(Date aImportDate);

}
