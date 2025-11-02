package com.bcpraha.prj.psafs.bl.facade.admin;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import org.springframework.validation.annotation.Validated;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.ValidTO;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.prj.psafs.bl.common.grid.BCnFinancialApprovalDocumentTypeGridViewType;
import com.bcpraha.prj.psafs.bl.facade.to.admin.finance.document.BCiChangedFinancialApprovalDocumentTypeITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.finance.document.BCiFinancialApprovalDocumentTypeBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.finance.document.BCiFinancialApprovalDocumentTypeDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.finance.document.BCiNewFinancialApprovalDocumentTypeITO;

/**
 * <p>
 * Title: {@link BCiFinancialApprovalDocumentTypeFacade}
 * </p>
 * <p>
 * Description: Financial Approval Document Type Facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 05.08.2022 7:23
 */
@Validated
public interface BCiFinancialApprovalDocumentTypeFacade {

	/**
	 * Gets financial approval document type browse view
	 *
	 * @param aDataFilter data filter
	 * @return financial approval document type browse view
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiFinancialApprovalDocumentTypeBrowseViewOTO getFinancialApprovalDocumentTypeBrowseView(
			@NotNull @Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Modifies financial approval document type grid configuration
	 *
	 * @param aViewType view type
	 * @param aGridConfiguration grid configuration
	 * @return financial approval document type grid configuration
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiGridConfigurationOTO modifyFinancialApprovalDocumentTypeGridConfiguration(
			@NotNull BCnFinancialApprovalDocumentTypeGridViewType aViewType,
			@NotNull @Valid @ValidTO BCiGridConfigurationOTO aGridConfiguration);

	/**
	 * Gets financial approval document type browse export async process
	 *
	 * @param aFilter filter
	 * @return financial approval document type browse export async process
	 */
	@NotNull
	String getFinancialApprovalDocumentTypeBrowseExportAsyncProcess(@NotNull @Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * Gets financial approval document type detail
	 *
	 * @param aFinancialApprovalDocumentTypeId financial approval document type id
	 * @return financial approval document type detail
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiFinancialApprovalDocumentTypeDetailOTO getFinancialApprovalDocumentTypeDetail(@NotNull BCcDataId aFinancialApprovalDocumentTypeId);

	/**
	 * Gets financial approval document type detail for new
	 *
	 * @return financial approval document type detail for new
	 */
	@NotNull
	@ValidTO
	BCiFinancialApprovalDocumentTypeDetailOTO getFinancialApprovalDocumentTypeDetailForNew();

	/**
	 * Creates financial approval document type
	 *
	 * @param aNewFinancialApprovalDocumentTypeITO new financial approval document type ito
	 * @return financial approval document type
	 */
	@NotNull
	BCcDataId createFinancialApprovalDocumentType(@NotNull @Valid @ValidTO BCiNewFinancialApprovalDocumentTypeITO aNewFinancialApprovalDocumentTypeITO);

	/**
	 * Modifies financial approval document type
	 *
	 * @param aChangedFinancialApprovalDocumentTypeITO changed financial approval document type ito
	 */
	void modifyFinancialApprovalDocumentType(@NotNull @Valid @ValidTO BCiChangedFinancialApprovalDocumentTypeITO aChangedFinancialApprovalDocumentTypeITO);

	/**
	 * Deletes financial approval document type
	 *
	 * @param aFinancialApprovalDocumentTypeId financial approval document type id
	 * @param aChangeTimestamp change timestamp
	 */
	void deleteFinancialApprovalDocumentType(@NotNull BCcDataId aFinancialApprovalDocumentTypeId, @NotNull Long aChangeTimestamp);

}
