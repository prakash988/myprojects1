package com.bcpraha.prj.psafs.bl.facade.protocol;

import java.util.Collection;

/**
 * <p>
 * Title: {@link BCiProfitabilityStudyCarModelTestParameter}
 * </p>
 * <p>
 * Description: Car Model Test Parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 07.02.2022 13:50
 */
public interface BCiProfitabilityStudyCarModelTestParameter {

	/**
	 * Gets car model code.
	 *
	 * @return the car model code
	 */
	String getCarModelCode();

	/**
	 * Gets car model option code collection.
	 *
	 * @return the car model option code collection
	 */
	Collection<String> getCarModelOptionCodeCollection();

	/**
	 * Gets car model version test parameter collection.
	 *
	 * @return the car model version test parameter collection
	 */
	Collection<BCiProfitabilityStudyCarModelVersionTestParameter> getProfitabilityStudyCarModelVersionTestParameterCollection();
}
