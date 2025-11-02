package com.bcpraha.prj.psafs.bl.facade.sales;

import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import org.springframework.validation.annotation.Validated;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.ValidTO;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.prj.psafs.bl.common.grid.BCnSalesAnalysisGridViewType;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.facade.to.sales.BCiSalesAnalysisBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.sales.BCiSalesDetailOTO;

/**
 * <p>
 * Title: {@link BCiSalesFacade}
 * </p>
 * <p>
 * Description: sales analysis facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 2/23/2021 10:44 AM
 */
@Validated
public interface BCiSalesFacade {

	/**
	 * Updates sales
	 *
	 * @param aUpdateAllSales updates all sales record
	 */
	void updateSales(boolean aUpdateAllSales);

	/* Sales analysis */

	/**
	 * Get list of currently filtered sales analysis and their total count.
	 *
	 * @param aDataFilter sales analysis data filter
	 * @return view for sales analysis data list
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiSalesAnalysisBrowseViewOTO getSalesAnalysisBrowseView(@NotNull @Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Modify filter according to given view type.
	 *
	 * @param aViewType view type
	 * @param aGridConfigurationOTO grid configuration to be modified
	 * @return modified grid filter
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiGridConfigurationOTO modifySalesAnalysisGridConfiguration(
			@NotNull BCnSalesAnalysisGridViewType aViewType,
			@NotNull @Valid @ValidTO BCiGridConfigurationOTO aGridConfigurationOTO);

	/**
	 * Creates the asynchronous process for exporting sales analysis data
	 *
	 * @param aFilter data filter
	 * @return asynchronous process identifier.
	 */
	@NotNull
	String getSalesAnalysisBrowseExportAsyncProcess(@NotNull @Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * Gets sales detail
	 *
	 * @param aSaleId sale id
	 * @return sales detail
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiSalesDetailOTO getSalesDetail(@NotNull BCcDataId aSaleId);

	/**
	 * Updates sales data async process
	 *
	 * @param aFilter data filter
	 * @return asynchronous process identifier.
	 */
	@NotNull
	String getUpdateSelectedSalesDataAsyncProcess(@NotNull @Valid @ValidTO BCiDataFilterITO<?> aFilter);

	/**
	 * @return available market name list for filter
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<String, String>> getAvailableFilterMarketNameList();

	/**
	 * @return available mandant list for filter
	 */
	@NotNull
	List<BCnMandant> getAvailableFilterMandantList();
}
