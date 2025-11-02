package com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule;

import java.util.List;

import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;

/**
 * <p>
 * Title: {@link BCiFinancialApprovalAuthorizationRuleGridConfigurationOTO}
 * </p>
 * <p>
 * Description: Financial approval authorization rule grid configuration
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 14.07.2022 15:04
 */
@PlTO
public interface BCiFinancialApprovalAuthorizationRuleGridConfigurationOTO extends BCiGridConfigurationOTO {

	/**
	 * @return the dynamic field definition list
	 */
	List<BCiFinancialApprovalAuthorizationRuleMandantRestrictionFieldDefinitionOTO> getMandantRestrictionFieldDefinitionList();

}
