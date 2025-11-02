package com.bcpraha.prj.psafs.bl.facade.protocol;

import java.util.Collection;

/**
 * <p>
 * Title: {@link BCiProfitabilityStudyCarModelVersionTestParameter}
 * </p>
 * <p>
 * Description: Car Model Version Test Parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 07.02.2022 15:59
 */
public interface BCiProfitabilityStudyCarModelVersionTestParameter {

	/**
	 * Gets LCDV code.
	 *
	 * @return the LCDV code
	 */
	String getCarModelVersionCode();

	/**
	 * Gets car model option code collection.
	 *
	 * @return the car model option code collection
	 */
	Collection<String> getCarModelOptionCodeCollection();
}
