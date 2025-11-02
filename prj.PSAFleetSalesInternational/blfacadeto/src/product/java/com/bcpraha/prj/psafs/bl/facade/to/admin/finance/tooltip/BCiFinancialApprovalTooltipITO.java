package com.bcpraha.prj.psafs.bl.facade.to.admin.finance.tooltip;

import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalFieldType;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiFinancialApprovalTooltipITO}
 * </p>
 * <p>
 * Description: financial approval tooltip ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 04.10.2022 13:35
 */
@PlTO
public interface BCiFinancialApprovalTooltipITO extends BCiInputDataObject {

	/**
	 * Gets financial approval field type.
	 *
	 * @return financial approval field type
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DFA_FINANCIAL_APPROVAL_TOOLTIP_ENTITY.FINANCIAL_APPROVAL_FIELD_TYPE_NULLABLE)
	BCnFinancialApprovalFieldType getFinancialApprovalFieldType();

	/**
	 * Gets tooltip.
	 *
	 * @return tooltip
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DFA_FINANCIAL_APPROVAL_TOOLTIP_ENTITY.TOOLTIP_NULLABLE)
	String getTooltip();
}
