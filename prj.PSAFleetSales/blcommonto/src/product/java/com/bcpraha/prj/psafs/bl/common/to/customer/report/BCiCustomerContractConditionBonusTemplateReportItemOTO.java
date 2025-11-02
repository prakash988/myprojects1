package com.bcpraha.prj.psafs.bl.common.to.customer.report;

import java.math.BigDecimal;

import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;

/**
 * <p>
 * Title: {@link BCiCustomerContractConditionBonusTemplateReportItemOTO}
 * </p>
 * <p>
 * Description: The customer contract condition bonus template report item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 20.08.2019 11:23
 */
public interface BCiCustomerContractConditionBonusTemplateReportItemOTO extends BCiOutputDataObject {

	/**
	 * @return the discount
	 */
	@NotNull
	BigDecimal getDiscount();

	/**
	 * @return the bonus
	 */
	@NotNull
	BigDecimal getBonus();

	/**
	 * @return the action bonus
	 */
	BigDecimal getActionBonus();

	/**
	 * @return indicates the default bonus
	 */
	boolean isDefaultBonus();

}
