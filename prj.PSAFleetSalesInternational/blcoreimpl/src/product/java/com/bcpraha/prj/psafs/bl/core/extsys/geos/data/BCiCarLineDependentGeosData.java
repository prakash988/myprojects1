package com.bcpraha.prj.psafs.bl.core.extsys.geos.data;

/**
 * <p>
 * Title: {@link BCiCarLineDependentGeosData}
 * </p>
 * <p>
 * Description: Car line dependent Geos data
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 20.07.2018 9:22
 */
public interface BCiCarLineDependentGeosData extends BCiCommonGeosData {

	/**
	 * @return car line identifier
	 */
	String getCarLineCode();

}
