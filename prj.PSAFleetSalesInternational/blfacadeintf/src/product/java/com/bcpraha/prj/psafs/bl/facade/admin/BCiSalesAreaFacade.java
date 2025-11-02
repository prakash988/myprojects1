package com.bcpraha.prj.psafs.bl.facade.admin;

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
import com.bcpraha.prj.psafs.bl.common.grid.BCnSalesAreaGridViewType;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.system.BCnSalesAreaType;
import com.bcpraha.prj.psafs.bl.facade.to.admin.salesarea.BCiChangedSalesAreaITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.salesarea.BCiNewSalesAreaITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.salesarea.BCiSalesAreaBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.salesarea.BCiSalesAreaDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiMandantKeyValueOTO;

/**
 * <p>
 * Title: {@link BCiSalesAreaFacade}
 * </p>
 * <p>
 * Description: Sales Area Facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 25/06/2021 13:17
 */
@Validated
public interface BCiSalesAreaFacade {

	/**
	 * Gets browse view for the sales area
	 *
	 * @param aSalesAreaType sales area type
	 * @param aDataFilter Data filter
	 * @return browse view for the sales area
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiSalesAreaBrowseViewOTO getSalesAreaBrowseView(
			@NotNull BCnSalesAreaType aSalesAreaType,
			@NotNull @Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Modify grid configuration according to given view type.
	 *
	 * @param aSalesAreaType sales area type
	 * @param aViewType view type
	 * @param aGridConfiguration grid configuration to be modified
	 * @return modified grid configuration
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiGridConfigurationOTO modifySalesAreaGridConfiguration(
			@NotNull BCnSalesAreaType aSalesAreaType,
			@NotNull BCnSalesAreaGridViewType aViewType,
			@NotNull @Valid @ValidTO BCiGridConfigurationOTO aGridConfiguration);

	/**
	 * @param aSalesAreaType sales area type
	 * @param aFilter data filter
	 * @return process identifier.
	 */
	@NotNull
	String getSalesAreaBrowseExportAsyncProcess(
			@NotNull BCnSalesAreaType aSalesAreaType,
			@NotNull @Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * Gets sales area detail
	 *
	 * @param aSalesAreaId the identifier of the sales area
	 * @return sales area detail
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiSalesAreaDetailOTO getSalesAreaDetail(@NotNull BCcDataId aSalesAreaId);

	/**
	 * Gets sales area detail
	 *
	 * @param aSalesAreaType the sales area type
	 * @return sales area detail
	 */
	@NotNull
	@ValidTO
	BCiSalesAreaDetailOTO getSalesAreaDetailForNew(@NotNull BCnSalesAreaType aSalesAreaType);

	/**
	 * Creates sales area
	 *
	 * @param aNewSalesAreaITO the input data
	 * @return sales area id
	 */
	@NotNull
	BCcDataId createSalesArea(@ValidTO @NotNull @Valid BCiNewSalesAreaITO aNewSalesAreaITO);

	/**
	 * Modifies sales area
	 *
	 * @param aChangedSalesAreaITO the input data
	 */
	void modifySalesArea(@ValidTO @NotNull @Valid BCiChangedSalesAreaITO aChangedSalesAreaITO);

	/**
	 * Deletes kam district
	 *
	 * @param aSalesAreaId the identifier of the sales area
	 * @param aChangeTimestamp change time stamp
	 */
	void deleteSalesArea(@NotNull BCcDataId aSalesAreaId, @NotNull Long aChangeTimestamp);

	/**
	 * @param aMarketId the identifier of the market
	 * @param aMandantId the identifier of the mandant
	 * @param aSalesAreaType sales area type
	 * @param aSearchPattern a pattern to search by
	 * @return available responsible user list
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, String>> getAvailableResponsibleUserList(
			@NotNull BCcDataId aMarketId,
			@NotNull BCcDataId aMandantId,
			@NotNull BCnSalesAreaType aSalesAreaType,
			String aSearchPattern);

	/**
	 * @param aMarketId the identifier of the market
	 * @param aMandantId the identifier of the mandant
	 * @param aSalesAreaId the identifier of the sales area (optional)
	 * @param aSalesAreaType sales area type
	 * @return dealer (slave) sales area list
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, String>> getAvailableDealerSalesAreaList(
			@NotNull BCcDataId aMarketId,
			@NotNull BCcDataId aMandantId,
			BCcDataId aSalesAreaId,
			@NotNull BCnSalesAreaType aSalesAreaType);

	/**
	 * @return available market list
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, String>> getAvailableMarketList();

	/**
	 * @param aMarketId the market id
	 * @return available mandant list for filter
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiMandantKeyValueOTO> getAvailableMandantList(@NotNull BCcDataId aMarketId);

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
