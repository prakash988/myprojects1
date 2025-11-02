package com.bcpraha.prj.psafs.bl.core.protocol.condition.parser;

/**
 * <p>
 * Title: {@link BCiCarModelKey}
 * </p>
 * <p>
 * Description: Car model key
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 27.07.2018 9:54
 */
public interface BCiCarModelKey {

	/**
	 * @return car model name
	 */
	String getCarModelName();

	/**
	 * @return car model code
	 */
	String getCarModelCode();

}
