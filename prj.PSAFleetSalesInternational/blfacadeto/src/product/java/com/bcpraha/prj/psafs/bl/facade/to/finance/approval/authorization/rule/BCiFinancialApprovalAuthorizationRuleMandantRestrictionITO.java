package com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiFinancialApprovalAuthorizationRuleMandantRestrictionITO}
 * </p>
 * <p>
 * Description: Financial approval authorization rule mandant restriction id
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 24.06.2022 15:04
 */
@PlTO
public interface BCiFinancialApprovalAuthorizationRuleMandantRestrictionITO extends BCiInputDataObject {

	/**
	 * @return get mandant id
	 */
	@Nullable(false)
	BCcDataId getMandantId();

}
