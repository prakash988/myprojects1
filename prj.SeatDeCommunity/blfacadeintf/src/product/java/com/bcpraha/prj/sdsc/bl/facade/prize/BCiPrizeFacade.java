package com.bcpraha.prj.sdsc.bl.facade.prize;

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
import com.bcpraha.prj.sdsc.bl.common.competition.BCnPrizeRefusalDeadlineNotificationType;
import com.bcpraha.prj.sdsc.bl.common.grid.BCnAcceptedPrizeGridViewType;
import com.bcpraha.prj.sdsc.bl.common.grid.BCnNewPrizeGridViewType;
import com.bcpraha.prj.sdsc.bl.common.grid.BCnPrizeGridViewType;
import com.bcpraha.prj.sdsc.bl.common.grid.BCnRefusedPrizeGridViewType;
import com.bcpraha.prj.sdsc.bl.facade.to.common.view.BCiViewConfigurationOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.prize.BCiAcceptedPrizeBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.prize.BCiNewPrizeBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.prize.BCiPrizeAcceptanceDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.prize.BCiPrizeAcceptanceITO;
import com.bcpraha.prj.sdsc.bl.facade.to.prize.BCiPrizeBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.prize.BCiPrizeITO;
import com.bcpraha.prj.sdsc.bl.facade.to.prize.BCiPrizeModificationDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.prize.BCiPrizeModificationResultOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.prize.BCiRefusedPrizeBrowseViewOTO;

/**
 * <p>
 * Title: {@link BCiPrizeFacade}
 * </p>
 * <p>
 * Description: The prize facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 30.04.2019 9:13
 */
@Validated
public interface BCiPrizeFacade {

	/**
	 * Modifies the prize overview for the salesman view configuration
	 *
	 * @param aViewConfigurationOTO view configuration
	 * @return modified view configuration
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiViewConfigurationOTO modifySalesmanPrizeViewConfiguration(@NotNull @Valid @ValidTO BCiViewConfigurationOTO aViewConfigurationOTO);

	/* New prize browse */

	/**
	 * Gets the new prize browse view
	 *
	 * @param aPrizeAvailableYear the year. If the year is not defined, the current year is used
	 * @param aDataFilter data filter
	 * @return the new prize browse view
	 */

	@NotNull
	@Valid
	@ValidTO
	BCiNewPrizeBrowseViewOTO getNewPrizeBrowseView(Integer aPrizeAvailableYear, @Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Modify the new prize grid configuration according to given view type.
	 *
	 * @param aViewType the view type
	 * @param aGridConfiguration grid configuration to be modified
	 * @return modified grid configuration
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiGridConfigurationOTO modifyNewPrizeGridConfiguration(
			@NotNull BCnNewPrizeGridViewType aViewType,
			@NotNull @Valid @ValidTO BCiGridConfigurationOTO aGridConfiguration);

	/**
	 * @param aPrizeAvailableYear the year
	 * @param aFilter data filter
	 * @return process identifier.
	 */
	@NotNull
	String getNewPrizeBrowseExportAsyncProcess(@NotNull Integer aPrizeAvailableYear, @Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * Gets prize acceptance data OTO
	 *
	 * @param aPrizeId the identifier of the prize
	 * @return prize acceptance data
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiPrizeAcceptanceDataOTO getPrizeAcceptanceData(@NotNull BCcDataId aPrizeId);

	/**
	 * Decide prize acceptance
	 *
	 * @param aPrizeAcceptanceITO prize acceptance data
	 */
	void decidePrizeAcceptance(@NotNull @Valid @ValidTO BCiPrizeAcceptanceITO aPrizeAcceptanceITO);


	/* Accepted prize browse */

	/**
	 * Gets the accepted prize browse view
	 *
	 * @param aPrizeAvailableYear the year. If the year is not defined, the current year is used
	 * @param aDataFilter data filter
	 * @return the accepted prize browse view
	 */

	@NotNull
	@Valid
	@ValidTO
	BCiAcceptedPrizeBrowseViewOTO getAcceptedPrizeBrowseView(Integer aPrizeAvailableYear, @Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Modify the accepted prize grid configuration according to given view type.
	 *
	 * @param aViewType the view type
	 * @param aGridConfiguration grid configuration to be modified
	 * @return modified grid configuration
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiGridConfigurationOTO modifyAcceptedPrizeGridConfiguration(
			@NotNull BCnAcceptedPrizeGridViewType aViewType,
			@NotNull @Valid @ValidTO BCiGridConfigurationOTO aGridConfiguration);

	/**
	 * @param aPrizeAvailableYear the year
	 * @param aFilter data filter
	 * @return process identifier.
	 */
	@NotNull
	String getAcceptedPrizeBrowseExportAsyncProcess(@NotNull Integer aPrizeAvailableYear, @Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * Generates the "profit taxation" report for the current logged user
	 *
	 * @param aYear the year
	 * @return process identifier.
	 */
	@NotNull
	String getProfitTaxationReportAsyncProcess(@NotNull Integer aYear);

	/**
	 * @return available years
	 */
	@NotNull
	List<Integer> getAvailableProfitTaxationYearList();

	/* Refused prize browse */

	/**
	 * Gets the refused prize browse view
	 *
	 * @param aPrizeAvailableYear the year. If the year is not defined, the current year is used
	 * @param aDataFilter data filter
	 * @return the refused prize browse view
	 */

	@NotNull
	@Valid
	@ValidTO
	BCiRefusedPrizeBrowseViewOTO getRefusedPrizeBrowseView(Integer aPrizeAvailableYear, @Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Modify the refused prize grid configuration according to given view type.
	 *
	 * @param aViewType the view type
	 * @param aGridConfiguration grid configuration to be modified
	 * @return modified grid configuration
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiGridConfigurationOTO modifyRefusedPrizeGridConfiguration(
			@NotNull BCnRefusedPrizeGridViewType aViewType,
			@NotNull @Valid @ValidTO BCiGridConfigurationOTO aGridConfiguration);

	/**
	 * @param aPrizeAvailableYear the year
	 * @param aFilter data filter
	 * @return process identifier.
	 */
	@NotNull
	String getRefusedPrizeBrowseExportAsyncProcess(@NotNull Integer aPrizeAvailableYear, @Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * Notifies prize winners about the prize refusal deadline
	 *
	 * @param aPrizeRefusalDeadlineNotificationType prize refusal deadline notification type
	 */
	void notifyPrizeRefusalDeadline(@NotNull BCnPrizeRefusalDeadlineNotificationType aPrizeRefusalDeadlineNotificationType);

	/**
	 * Modifies the prize list view configuration
	 *
	 * @param aViewConfigurationOTO view configuration
	 * @return modified view configuration
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiViewConfigurationOTO modifyPrizeListViewConfiguration(@NotNull @Valid @ValidTO BCiViewConfigurationOTO aViewConfigurationOTO);


	/* Prize browse (for admins) */

	/**
	 * Gets the prize browse view
	 *
	 * @param aSalesmanId the identifier of the salesman
	 * @param aPrizeAvailableYear the year. If the year is not defined, the current year is used
	 * @param aActive active
	 * @param aDataFilter data filter
	 * @return the prize browse view
	 */

	@NotNull
	@Valid
	@ValidTO
	BCiPrizeBrowseViewOTO getPrizeBrowseView(
			BCcDataId aSalesmanId,
			Integer aPrizeAvailableYear,
			Boolean aActive,
			@Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Modify the prize grid configuration according to given view type.
	 *
	 * @param aViewType the view type
	 * @param aGridConfiguration grid configuration to be modified
	 * @return modified grid configuration
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiGridConfigurationOTO modifyPrizeGridConfiguration(
			@NotNull BCnPrizeGridViewType aViewType,
			@NotNull @Valid @ValidTO BCiGridConfigurationOTO aGridConfiguration);

	/**
	 * @param aSalesmanId the salesman identifier
	 * @param aPrizeAvailableYear the year
	 * @param aActive active
	 * @param aFilter data filter
	 * @return process identifier.
	 */
	@NotNull
	String getPrizeBrowseExportAsyncProcess(
			BCcDataId aSalesmanId, Integer aPrizeAvailableYear,
			Boolean aActive,
			@Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * @param aPrizeId the identifier of the prize
	 * @return available prize document list
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, String>> getAvailablePrizeDocumentList(@NotNull BCcDataId aPrizeId);

	/**
	 * Gets prize modification data OTO
	 *
	 * @param aPrizeId the identifier of the prize
	 * @return prize modification data
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiPrizeModificationDataOTO getPrizeModificationData(
			@NotNull BCcDataId aPrizeId);

	/**
	 * Modifies prize acceptance
	 *
	 * @param aPrizeITO prize data
	 * @param aFilterSalesmanId the salesman identifier
	 * @param aDataFilterITO data filter
	 * @return result
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiPrizeModificationResultOTO modifyPrize(
			@NotNull @Valid @ValidTO BCiPrizeITO aPrizeITO,
			BCcDataId aFilterSalesmanId,
			@NotNull @Valid @ValidTO BCiDataFilterITO<?> aDataFilterITO);

	/**
	 * Generates competition prizes
	 */
	void generateCompetitionPrizes();

	/**
	 * Gets async process for prize import
	 *
	 * @param aDocumentId the identifier of the document
	 * @return the identifier of the async process
	 */
	String getImportPrizesAsyncProcess(@NotNull BCcDataId aDocumentId);

	/**
	 * Accepts prizes whose refusal deadlines have passed
	 */
	void acceptPrizes();

	/**
	 * Update prizes "isTaxPaidBySeat" field
	 */
	void updatePrizesTaxation();


	/* Support function */

	/**
	 * Gets available year list
	 *
	 * @return available year list
	 */
	@NotNull
	List<Integer> getAvailableYearList();

}
