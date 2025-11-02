package com.bcpraha.prj.psafs.bl.facade.to.customer.contract;

import javax.validation.Valid;

import com.bcpraha.common.common.BCiMessageOTO;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>Title: {@link BCiNewCustomerContractPeriodForModificationOTO}</p>
 * <p>Description: The new customer contract period for modification OTO</p>
 * <p>Copyright: Copyright (c) 2015 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author roman.kunovsky
 * @date 18. 2. 2015 9:10:29
 * @version $Rev: $
 *
 */
@PlTO
public interface BCiNewCustomerContractPeriodForModificationOTO extends BCiOutputDataObject {

	/**
	 * @return the customer contract bonus if the {@link #isNewCustomerContractPeriodCreated()} is <code>true</code>
	 */
	@Valid
	@Nullable(true)
	BCiCustomerContractBonusOTO getCustomerContractBonus();
	
	/**
	 * @return the affected customer contract bonus
	 */
	@Valid
	@Nullable(false)
	BCiCustomerContractBonusOTO getAffectedCustomerContractBonus();

	/**
	 * @return indicates whether the new contract period can be created
	 */
	boolean isNewCustomerContractPeriodCreated();

	/**
	 * @return message
	 */
	@Valid
	BCiMessageOTO getMessage();	
	
}
