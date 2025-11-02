package com.bcpraha.prj.psafs.bl.facade.to.customer.contract;

import java.math.BigDecimal;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiCustomerContractCarModelOTO}
 * </p>
 * <p>
 * Description: Customer contract car model OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author roman.kunovsky
 * @date 19. 3. 2014 14:52:12
 * @version $Rev$
 */
@PlTO
public interface BCiCustomerContractCarModelOTO extends BCiKeyValueOTO<BCcDataId, String> {

	/**
	 * @return the minimal discount associated with the particular customer contract car model
	 */
	BigDecimal getMinimalDiscount();

	/**
	 * @return discount associated with the particular customer contract car model
	 */
	BigDecimal getDiscount();

	/**
	 * @return bonus associated with the particular customer contract car model
	 */
	BigDecimal getBonus();

}
