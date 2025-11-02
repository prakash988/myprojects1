package com.bcpraha.prj.psafs.bl.facade.to.finance.approval.type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiChangedFinancialApprovalTypeITO}
 * </p>
 * <p>
 * Description: New Financial Approval Type ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 24.04.2022 11:09
 */
@PlTO
public interface BCiChangedFinancialApprovalTypeITO extends BCiFinancialApprovalTypeITO, BCiVersionable {

	/**
	 * @return source financial approval type id
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DFA_FINANCIAL_APPROVAL_TYPE_ENTITY.FINANCIAL_APPROVAL_TYPE_ID_NULLABLE)
	BCcDataId getFinancialApprovalTypeId();

}
