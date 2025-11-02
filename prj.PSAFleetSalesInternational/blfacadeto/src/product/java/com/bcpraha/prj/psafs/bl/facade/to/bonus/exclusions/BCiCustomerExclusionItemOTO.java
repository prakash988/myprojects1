package com.bcpraha.prj.psafs.bl.facade.to.bonus.exclusions;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiCustomerExclusionItemOTO}
 * </p>
 * <p>
 * Description: Customer exclusion item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 10.03.2022 11:35
 */
@PlTO(idProperty = "customerId")
public interface BCiCustomerExclusionItemOTO extends BCiBonusExclusionConditionItemOTO {

	/**
	 * @return the customer identifier
	 */
	BCcDataId getCustomerId();

	/**
	 * @return the customer code
	 */
	String getCustomerCode();

	/**
	 * @return the national identification
	 */
	String getCustomerNationalIdent();

	/**
	 * @return the legal name
	 */
	String getCustomerLegalName();

}
