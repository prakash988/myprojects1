package com.bcpraha.prj.psafs.bl.facade.to.bonus.exclusions;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiLeaserExclusionItemOTO}
 * </p>
 * <p>
 * Description: Leaser exclusion item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 06.08.2021 15:02
 */
@PlTO(idProperty = "leaserId")
public interface BCiLeaserExclusionItemOTO extends BCiBonusExclusionConditionItemOTO {

	/**
	 * @return the customer identifier
	 */
	BCcDataId getLeaserId();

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
