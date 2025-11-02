package com.bcpraha.prj.psafs.dal.eo.system;

/**
 * <p>
 * Title: {@link BCiBenefitAssignmentEO}
 * </p>
 * <p>
 * Description: Benefit assignment EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 02.11.2022 11:45
 */
public interface BCiBenefitAssignmentEO {

	/**
	 * @return benefit
	 */
	BCcBenefitEO getBenefit();

	/**
	 * @return benefit name
	 */
	String getBenefitName();

	/**
	 * @return description
	 */
	String getDescription();

	/**
	 * @param aDescription description
	 */
	void setDescription(String aDescription);

}
