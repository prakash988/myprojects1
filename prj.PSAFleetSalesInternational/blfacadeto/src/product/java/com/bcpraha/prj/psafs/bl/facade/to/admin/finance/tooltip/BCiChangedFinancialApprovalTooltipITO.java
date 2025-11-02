package com.bcpraha.prj.psafs.bl.facade.to.admin.finance.tooltip;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiChangedFinancialApprovalTooltipITO}
 * </p>
 * <p>
 * Description: changed financial approval tooltip ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 04.10.2022 13:39
 */
@PlTO
public interface BCiChangedFinancialApprovalTooltipITO extends BCiFinancialApprovalTooltipITO, BCiVersionable {

	/**
	 * Gets financial approval tooltip id.
	 *
	 * @return the financial approval tooltip id
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DFA_FINANCIAL_APPROVAL_TOOLTIP_ENTITY.FINANCIAL_APPROVAL_TOOLTIP_ID_NULLABLE)
	BCcDataId getFinancialApprovalTooltipId();
}
