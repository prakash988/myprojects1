package com.bcpraha.prj.psafs.bl.facade.admin;

import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import org.springframework.validation.annotation.Validated;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.ValidTO;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalFieldType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnFinancialApprovalTooltipGridViewType;
import com.bcpraha.prj.psafs.bl.facade.to.admin.finance.tooltip.BCiChangedFinancialApprovalTooltipITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.finance.tooltip.BCiFinancialApprovalTooltipBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.finance.tooltip.BCiFinancialApprovalTooltipDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.finance.tooltip.BCiNewFinancialApprovalTooltipITO;

/**
 * <p>
 * Title: {@link BCiFinancialApprovalTooltipFacade}
 * </p>
 * <p>
 * Description: Financial Approval Tooltip Facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 08.08.2022 16:37
 */
@Validated
public interface BCiFinancialApprovalTooltipFacade {

	/**
	 * Gets browse view for the financial approval tooltip
	 *
	 * @param aDataFilter Data filter
	 * @return browse view for the financial approval tooltip
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiFinancialApprovalTooltipBrowseViewOTO getFinancialApprovalTooltipBrowseView(@NotNull @Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Modify financial approval tooltip grid configuration according to given view type.
	 *
	 * @param aViewType financial approval tooltip view type
	 * @param aGridConfiguration grid configuration to be modified
	 * @return modified grid configuration
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiGridConfigurationOTO modifyFinancialApprovalTooltipGridConfiguration(
			@NotNull BCnFinancialApprovalTooltipGridViewType aViewType,
			@NotNull @Valid @ValidTO BCiGridConfigurationOTO aGridConfiguration);

	/**
	 * @param aFilter data filter
	 * @return process identifier.
	 */
	@NotNull
	String getFinancialApprovalTooltipBrowseExportAsyncProcess(@NotNull @Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * Gets financial approval tooltip detail
	 *
	 * @param aFinancialApprovalTooltipId the identifier of the financial approval tooltip
	 * @return financial approval tooltip detail
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiFinancialApprovalTooltipDetailOTO getFinancialApprovalTooltipDetail(@NotNull BCcDataId aFinancialApprovalTooltipId);

	/**
	 * Gets financial approval tooltip detail
	 *
	 * @return financial approval tooltip
	 */
	@NotNull
	@ValidTO
	BCiFinancialApprovalTooltipDetailOTO getFinancialApprovalTooltipDetailForNew();

	/**
	 * Creates new financial approval tooltip
	 *
	 * @param aNewFinancialApprovalTooltipITO the input data
	 * @return identifier of the new financial approval  tooltip
	 */
	@NotNull
	BCcDataId createFinancialApprovalTooltip(@NotNull @Valid @ValidTO BCiNewFinancialApprovalTooltipITO aNewFinancialApprovalTooltipITO);

	/**
	 * Modifies financial approval tooltip
	 *
	 * @param aChangedFinancialApprovalTooltipITO the input data
	 */
	void modifyFinancialApprovalTooltip(@NotNull @Valid @ValidTO BCiChangedFinancialApprovalTooltipITO aChangedFinancialApprovalTooltipITO);

	/**
	 * Deletes financial approval tooltip
	 *
	 * @param aFinancialApprovalTooltipId the identifier of the financial approval tooltip
	 * @param aChangeTimestamp change time stamp
	 */
	void deleteFinancialApprovalTooltip(@NotNull BCcDataId aFinancialApprovalTooltipId, @NotNull Long aChangeTimestamp);

	/**
	 * Gets list of available financial approval field types for the financial approval tooltip
	 *
	 * @param aFinancialApprovalTooltipId the identifier of the financial approval tooltip
	 * @return list of available financial approval field types for the financial approval tooltip
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCnFinancialApprovalFieldType> getAvailableFinancialApprovalFieldTypeList(BCcDataId aFinancialApprovalTooltipId);
}
