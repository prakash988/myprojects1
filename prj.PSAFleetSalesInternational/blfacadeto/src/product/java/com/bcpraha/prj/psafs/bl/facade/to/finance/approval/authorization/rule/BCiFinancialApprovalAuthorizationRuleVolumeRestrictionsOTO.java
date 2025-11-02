package com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule;

import java.util.List;

import javax.validation.Valid;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiFinancialApprovalAuthorizationRuleVolumeRestrictionsOTO}
 * </p>
 * <p>
 * Description: Financial approval authorization volume rule detail OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 23.06.2022 15:57
 */
@PlTO
public interface BCiFinancialApprovalAuthorizationRuleVolumeRestrictionsOTO extends BCiOutputDataObject {

	/**
	 * @return passenger car mandant restriction list
	 */
	@Valid
	List<BCiFinancialApprovalAuthorizationRuleVolumeMandantRestrictionOTO> getPassengerCarMandantRestrictionList();

	/**
	 * @return commercial car mandant restriction list
	 */
	@Valid
	List<BCiFinancialApprovalAuthorizationRuleVolumeMandantRestrictionOTO> getCommercialCarMandantRestrictionList();

}
