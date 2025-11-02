package com.bcpraha.prj.psafs.bl.core.extsys.ao.data;

/**
 * <p>
 * Title: {@link BCiCarLineDependentAOData}
 * </p>
 * <p>
 * Description: Car line dependent AO data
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
public interface BCiCarLineDependentAOData extends BCiCommonAOData {

	/**
	 * @return car line identifier
	 */
	String getCarLineCode();

}
