package com.bcpraha.prj.psafs.bl.facade.to.customer.contract;

import java.math.BigDecimal;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiCustomerContractConditionBonusOTO}
 * </p>
 * <p>
 * Description: The customer contract condition bonus
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 29. 12. 2014 15:38:12
 * @version $Rev: $
 */
@PlTO
public interface BCiCustomerContractConditionBonusOTO extends BCiOutputDataObject {

	/**
	 * @return the discount
	 */
	BigDecimal getDiscount();

	/**
	 * @return the bonus
	 */
	BigDecimal getBonus();

	/**
	 * @return the action bonus
	 */
	BigDecimal getActionBonus();

}
