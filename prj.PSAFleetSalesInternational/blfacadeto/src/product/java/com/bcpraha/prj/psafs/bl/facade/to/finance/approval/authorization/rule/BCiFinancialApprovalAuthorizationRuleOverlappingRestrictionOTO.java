package com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiFinancialApprovalAuthorizationRuleOverlappingRestrictionOTO}
 * </p>
 * <p>
 * Description: Financial approval authorization rule overlapping restriction OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 24.06.2022 16:02
 */
@PlTO
public interface BCiFinancialApprovalAuthorizationRuleOverlappingRestrictionOTO extends BCiOutputDataObject {

	/**
	 * @return field ident
	 */
	@Nullable(false)
	String getFieldIdent();

	/**
	 * @return overlapping authorization rule name
	 */
	@Nullable(false)
	String getOverlappingAuthorizationRuleNames();

}
