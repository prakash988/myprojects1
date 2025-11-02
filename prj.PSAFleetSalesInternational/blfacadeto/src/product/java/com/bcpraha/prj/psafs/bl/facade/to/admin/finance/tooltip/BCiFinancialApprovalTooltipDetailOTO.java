package com.bcpraha.prj.psafs.bl.facade.to.admin.finance.tooltip;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalFieldType;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiFinancialApprovalTooltipDetailOTO}
 * </p>
 * <p>
 * Description: financial approval tooltip detail OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 04.10.2022 13:29
 */
@PlTO
@BlTO
public interface BCiFinancialApprovalTooltipDetailOTO extends BCiOutputDataObject, BCiVersionable {

	/**
	 * Gets financial approval tooltip id.
	 *
	 * @return the financial approval tooltip id
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DFA_FINANCIAL_APPROVAL_TOOLTIP_ENTITY.FINANCIAL_APPROVAL_TOOLTIP_ID_NULLABLE)
	BCcDataId getFinancialApprovalTooltipId();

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

	/**
	 * Gets created by user name.
	 *
	 * @return created by user name
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DFA_FINANCIAL_APPROVAL_TOOLTIP_ENTITY.CREATED_BY_NULLABLE)
	String getCreatedByUserName();

	/**
	 * Gets created at.
	 *
	 * @return created at
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DFA_FINANCIAL_APPROVAL_TOOLTIP_ENTITY.CREATED_AT_NULLABLE)
	Date getCreatedAt();

	/**
	 * Gets changed by user name.
	 *
	 * @return changed by user name
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DFA_FINANCIAL_APPROVAL_TOOLTIP_ENTITY.CHANGED_BY_NULLABLE)
	String getChangedByUserName();

	/**
	 * Gets changed at.
	 *
	 * @return changed at
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DFA_FINANCIAL_APPROVAL_TOOLTIP_ENTITY.CHANGED_AT_NULLABLE)
	Date getChangedAt();

	/* Action permissions */

	/**
	 * Indicates whether financial approval tooltip can be modified or not
	 *
	 * @return permission level for the financial approval tooltip modification
	 */
	BCnPermissionLevel getFinancialApprovalTooltipModificationPermissionLevel();

	/**
	 * Indicates whether financial approval tooltip be deleted or not
	 *
	 * @return permission level for the financial approval tooltip deletion
	 */
	BCnPermissionLevel getFinancialApprovalTooltipDeletionPermissionLevel();
}
