package com.bcpraha.prj.psafs.bl.facade.admin;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import org.springframework.validation.annotation.Validated;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.ValidTO;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.prj.psafs.bl.common.grid.BCnFinancialApprovalRequestTypeGridViewType;
import com.bcpraha.prj.psafs.bl.facade.to.admin.finance.request.BCiChangedFinancialApprovalRequestTypeITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.finance.request.BCiFinancialApprovalRequestTypeBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.finance.request.BCiFinancialApprovalRequestTypeDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.finance.request.BCiNewFinancialApprovalRequestTypeITO;

/**
 * <p>
 * Title: {@link BCiFinancialApprovalRequestTypeFacade}
 * </p>
 * <p>
 * Description: Financial Approval Request Type Facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 05.08.2022 12:00
 */
@Validated
public interface BCiFinancialApprovalRequestTypeFacade {

	/**
	 * Gets browse view for the financial approval request type
	 *
	 * @param aDataFilter Data filter
	 * @return browse view for the financial approval request type
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiFinancialApprovalRequestTypeBrowseViewOTO getFinancialApprovalRequestTypeBrowseView(@NotNull @Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Modify financial approval request type grid configuration according to given view type.
	 *
	 * @param aViewType financial approval request type view type
	 * @param aGridConfiguration grid configuration to be modified
	 * @return modified grid configuration
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiGridConfigurationOTO modifyFinancialApprovalRequestTypeGridConfiguration(
			@NotNull BCnFinancialApprovalRequestTypeGridViewType aViewType,
			@NotNull @Valid @ValidTO BCiGridConfigurationOTO aGridConfiguration);

	/**
	 * @param aFilter data filter
	 * @return process identifier.
	 */
	@NotNull
	String getFinancialApprovalRequestTypeBrowseExportAsyncProcess(@NotNull @Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * Gets financial approval request type detail
	 *
	 * @param aFinancialApprovalRequestTypeId the identifier of the financial approval request type
	 * @return financial approval request type detail
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiFinancialApprovalRequestTypeDetailOTO getFinancialApprovalRequestTypeDetail(@NotNull BCcDataId aFinancialApprovalRequestTypeId);

	/**
	 * Gets financial approval request type detail
	 *
	 * @return financial approval request type
	 */
	@NotNull
	@ValidTO
	BCiFinancialApprovalRequestTypeDetailOTO getFinancialApprovalRequestTypeDetailForNew();

	/**
	 * Creates new financial approval request type
	 *
	 * @param aNewFinancialApprovalRequestTypeITO the input data
	 * @return identifier of the new financial approval request type
	 */
	@NotNull
	BCcDataId createFinancialApprovalRequestType(@NotNull @Valid @ValidTO BCiNewFinancialApprovalRequestTypeITO aNewFinancialApprovalRequestTypeITO);

	/**
	 * Modifies financial approval request type
	 *
	 * @param aChangedFinancialApprovalRequestTypeITO the input data
	 */
	void modifyFinancialApprovalRequestType(@NotNull @Valid @ValidTO BCiChangedFinancialApprovalRequestTypeITO aChangedFinancialApprovalRequestTypeITO);

	/**
	 * Deletes financial approval request type
	 *
	 * @param aFinancialApprovalRequestTypeId the identifier of the financial approval request type
	 * @param aChangeTimestamp change time stamp
	 */
	void deleteFinancialApprovalRequestType(@NotNull BCcDataId aFinancialApprovalRequestTypeId, @NotNull Long aChangeTimestamp);
}
