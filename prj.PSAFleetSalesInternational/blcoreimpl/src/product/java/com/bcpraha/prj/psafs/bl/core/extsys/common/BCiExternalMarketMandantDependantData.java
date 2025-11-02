package com.bcpraha.prj.psafs.bl.core.extsys.common;

/**
 * <p>
 * Title: {@link BCiExternalMarketMandantDependantData}
 * </p>
 * <p>
 * Description: External market mandant dependant data
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 01.02.2021 15:36
 */
public interface BCiExternalMarketMandantDependantData {

	/**
	 * Gets mandant code.
	 *
	 * @return the mandant code
	 */
	String getMandantCode();

	/**
	 * Gets market code.
	 *
	 * @return the market code
	 */
	String getMarketCode();

}
