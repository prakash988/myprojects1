package com.bcpraha.prj.psafs.bl.facade.to.finance.approval.type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiChangedFinancialApprovalTypeAuthorizationITO}
 * </p>
 * <p>
 * Description: Changed financial approval type authorization ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 22.06.2022 15:31
 */
@PlTO
public interface BCiChangedFinancialApprovalTypeAuthorizationITO extends BCiFinancialApprovalTypeAuthorizationITO {

	/**
	 * @return financial approval type authorization id
	 */
	@Nullable(BCcgTOConstraintMetadata.DFA_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_ENTITY.FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_ID_NULLABLE)
	BCcDataId getFinancialApprovalTypeAuthorizationId();

}
