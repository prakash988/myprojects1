package com.bcpraha.prj.psafs.bl.common.to.admin.finance.tooltip;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalFieldType;

/**
 * <p>
 * Title: {@link BCiFinancialApprovalTooltipItemOTO}
 * </p>
 * <p>
 * Description: Financial Approval Field Tooltip Item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 08.08.2022 16:42
 */
@PlTO(idProperty = "financialApprovalTooltipId")
@BlTO
public interface BCiFinancialApprovalTooltipItemOTO extends BCiOutputDataObject {

	/**
	 * Gets financial approval tooltip id.
	 *
	 * @return the financial approval tooltip id
	 */
	BCcDataId getFinancialApprovalTooltipId();

	/**
	 * Gets financial approval field type.
	 *
	 * @return financial approval field type
	 */
	BCnFinancialApprovalFieldType getFinancialApprovalFieldType();

	/**
	 * Gets tooltip.
	 *
	 * @return tooltip
	 */
	String getTooltip();

	/**
	 * Gets created by user name.
	 *
	 * @return created by user name
	 */
	String getCreatedByUserName();

	/**
	 * Gets created at.
	 *
	 * @return created at
	 */
	Date getCreatedAt();

	/**
	 * Gets changed by user name.
	 *
	 * @return changed by user name
	 */
	String getChangedByUserName();

	/**
	 * Gets changed at.
	 *
	 * @return changed at
	 */
	Date getChangedAt();
}
