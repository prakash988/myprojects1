package com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule;

import java.util.List;

import javax.validation.Valid;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiModificationResultOTO;

/**
 * <p>
 * Title: {@link BCiFinancialApprovalAuthorizationRuleModificationResultOTO}
 * </p>
 * <p>
 * Description: Financial approval authorization rule modification result OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 24.06.2022 15:59
 */
@PlTO
public interface BCiFinancialApprovalAuthorizationRuleModificationResultOTO extends BCiModificationResultOTO {

	/**
	 * @return identifier of the financial approval authorization rule
	 */
	BCcDataId getFinancialApprovalAuthorizationRuleId();

	/**
	 * @return overlapping restrictions
	 */
	@Valid
	List<BCiFinancialApprovalAuthorizationRuleOverlappingRestrictionOTO> getOverlappingRestrictionList();

}
