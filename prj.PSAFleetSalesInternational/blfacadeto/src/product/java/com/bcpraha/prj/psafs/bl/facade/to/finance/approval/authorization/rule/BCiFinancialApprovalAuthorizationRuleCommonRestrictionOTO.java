package com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiFinancialApprovalAuthorizationRuleCommonRestrictionOTO}
 * </p>
 * <p>
 * Description: Financial approval authorization rule common restriction
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 24.06.2022 12:02
 */
@PlTO
public interface BCiFinancialApprovalAuthorizationRuleCommonRestrictionOTO extends BCiOutputDataObject {

	/**
	 * @return is restriction active
	 */
	boolean isRestrictionActive();

}
