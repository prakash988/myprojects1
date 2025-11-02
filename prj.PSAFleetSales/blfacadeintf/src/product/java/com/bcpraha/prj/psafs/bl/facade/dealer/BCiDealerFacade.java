package com.bcpraha.prj.psafs.bl.facade.dealer;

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
import com.bcpraha.prj.psafs.bl.common.grid.BCnDealerDocumentGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnDealerGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnDealerPersonGridViewType;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.to.dealer.BCiDealerItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.dealer.BCiChangedDealerCareDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.dealer.BCiChangedDealerITO;
import com.bcpraha.prj.psafs.bl.facade.to.dealer.BCiChangedDealerPersonITO;
import com.bcpraha.prj.psafs.bl.facade.to.dealer.BCiDealerBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.dealer.BCiDealerCareDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.dealer.BCiDealerDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.dealer.BCiDealerDocumentBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.dealer.BCiDealerInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.dealer.BCiDealerPersonBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.dealer.BCiDealerPersonDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.resource.BCiChangedDataDocumentITO;
import com.bcpraha.prj.psafs.bl.facade.to.resource.BCiDataDocumentDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.resource.BCiNewDataDocumentITO;

/**
 * <p>
 * Title: {@link BCiDealerFacade}
 * </p>
 * <p>
 * Description: Dealer facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev$
 * @date 13.2.2013 9:21:15
 */
@Validated
public interface BCiDealerFacade {

	/* Dealer */

	/**
	 * Finds dealers according to search pattern. At least three characters has to be entered. The
	 * method tries to find the dealer according to the number, short name or short city
	 *
	 * @param aSearchPattern Search pattern
	 * @return List of found dealers
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, String>> findDealers(String aSearchPattern);

	/**
	 * Finds dealers according to search pattern. At least three characters has to be entered. The
	 * method tries to find the dealer according to the number, short name or short city
	 *
	 * @param aMandant Mandant context (required)
	 * @param aSearchPattern Search pattern
	 * @return List of found dealers
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, String>> findDealers(@NotNull BCnMandant aMandant, String aSearchPattern);

	/**
	 * Get dealer item
	 *
	 * @param aDealerId Identifier of the dealer
	 * @return the dealer item
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiDealerItemOTO getDealerBrowseItem(@NotNull BCcDataId aDealerId);

	/**
	 * Get list of currently filtered dealerss and total count of available dealers.
	 *
	 * @param aDataFilter dealer data filter
	 * @return view for dealer data list
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiDealerBrowseViewOTO getDealerBrowseView(@Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Modify dealer grid configuration according to given view type.
	 *
	 * @param aViewType wave view type
	 * @param aGridConfiguration grid configuration to be modified
	 * @return modified grid configuration
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiGridConfigurationOTO modifyDealerGridConfiguration(
			@NotNull BCnDealerGridViewType aViewType,
			@NotNull @Valid @ValidTO BCiGridConfigurationOTO aGridConfiguration);

	/**
	 * @param aFilter data filter
	 * @return process identifier.
	 */
	@NotNull
	String getDealerBrowseExportAsyncProcess(@Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * @param aFilter data filter
	 * @return document ID identifying a stored document.
	 */
	@NotNull
	BCcDataId getDealerBrowseExport(@Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * Gets dealer info
	 *
	 * @param aDealerId Identifier of the dealer
	 * @return dealer info
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiDealerInfoOTO getDealerInfo(@NotNull BCcDataId aDealerId);

	/**
	 * Gets dealer detail
	 *
	 * @param aDealerId Identifier of the dealer
	 * @return dealer detail
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiDealerDetailOTO getDealerDetail(@NotNull BCcDataId aDealerId);

	/**
	 * Modify dealer data.
	 *
	 * @param aChangedDealerITO data to be modified
	 */
	void modifyDealer(@NotNull @Valid @ValidTO BCiChangedDealerITO aChangedDealerITO);

	/**
	 * Gets dealer care data
	 *
	 * @param aDealerId Identifier of the dealer
	 * @return the dealer care data
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiDealerCareDataOTO getDealerCareData(@NotNull BCcDataId aDealerId);

	/**
	 * Modify dealer care data.
	 *
	 * @param aChangedDealerCareDataITO data to be modified
	 */
	void modifyDealerCareData(@NotNull @Valid @ValidTO BCiChangedDealerCareDataITO aChangedDealerCareDataITO);

	/* Dealer person */

	/**
	 * Finds dealer persons according to search pattern. At least three characters has to be entered.
	 * The method tries to find the dealer person according to the first name or last name
	 *
	 * @param aDealerId Identifier of the dealer
	 * @param aSearchPattern Search pattern
	 * @param aActive Indicates whether only active dealer persons are considered
	 * @return List of found dealer persons
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, String>> findDealerPersons(BCcDataId aDealerId, String aSearchPattern, Boolean aActive);

	/**
	 * Get list of currently filtered dealer's person and total count of available dealers.
	 *
	 * @param aDealerId identifier of the dealer
	 * @param aDataFilter dealer data filter
	 * @return view for dealer data list
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiDealerPersonBrowseViewOTO getDealerPersonBrowseView(@NotNull BCcDataId aDealerId, @Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * @param aDealerId identifier of the dealer
	 * @param aFilter data filter
	 * @return process identifier.
	 */
	@NotNull
	String getDealerPersonBrowseExportAsyncProcess(@NotNull BCcDataId aDealerId, @Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * @param aDealerId identifier of the dealer
	 * @param aFilter data filter
	 * @return document ID identifying a stored document.
	 */
	@NotNull
	BCcDataId getDealerPersonBrowseExport(@NotNull BCcDataId aDealerId, @Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * Modify  grid configuration according to given view type.
	 *
	 * @param aDealerId identifier of the dealer
	 * @param aViewType task view type
	 * @param aGridConfiguration grid configuration to be modified
	 * @return modified grid filter
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiGridConfigurationOTO modifyDealerPersonConfiguration(
			@NotNull BCcDataId aDealerId,
			@NotNull BCnDealerPersonGridViewType aViewType,
			@NotNull @Valid @ValidTO BCiGridConfigurationOTO aGridConfiguration);

	/**
	 * Get detail of the dealer's person.
	 *
	 * @param aDealerPersonId identifier of the dealerPerson
	 * @return detail of the dealer's person
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiDealerPersonDetailOTO getDealerPersonDetail(@NotNull BCcDataId aDealerPersonId);

	/**
	 * Modify dealer person data.
	 *
	 * @param aChangedDealerPersonITO data to be modified
	 */
	void modifyDealerPerson(@NotNull @Valid @ValidTO BCiChangedDealerPersonITO aChangedDealerPersonITO);

	/**
	 * Gets dealer document browse view
	 *
	 * @param aDealerId dealer ID
	 * @param aDataFilter data filter
	 * @return browse view OTO
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiDealerDocumentBrowseViewOTO getDealerDocumentBrowseView(
			@NotNull BCcDataId aDealerId,
			@Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Modify  grid configuration according to given view type.
	 *
	 * @param aDealerId identifier of the dealer
	 * @param aViewType task view type
	 * @param aGridConfiguration grid configuration to be modified
	 * @return modified grid filter
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiGridConfigurationOTO modifyDealerDocumentConfiguration(
			@NotNull BCcDataId aDealerId,
			@NotNull BCnDealerDocumentGridViewType aViewType,
			@NotNull @Valid @ValidTO BCiGridConfigurationOTO aGridConfiguration);

	/**
	 * Gets dealer document browse export async process ID
	 *
	 * @param aDealerId dealer ID
	 * @param aFilter filter
	 * @return process ID
	 */
	@NotNull
	String getDealerDocumentBrowseExportAsyncProcess(@NotNull BCcDataId aDealerId, @Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * Gets dealer document export process ID
	 *
	 * @param aDealerId dealer ID
	 * @param aFilter filter
	 * @return process ID
	 */
	@NotNull
	BCcDataId getDealerDocumentBrowseExport(@NotNull BCcDataId aDealerId, @Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * Gets dealer document detail
	 *
	 * @param aDealerDocumentId dealer document ID
	 * @return dealer document detail OTO
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiDataDocumentDetailOTO getDealerDocumentDetail(@NotNull BCcDataId aDealerDocumentId);

	/**
	 * Gets dealer document detail for new dealer document
	 *
	 * @param aDealerId dealer ID
	 * @return dealer document detail template
	 */
	@NotNull
	@ValidTO
	BCiDataDocumentDetailOTO getDealerDocumentDetailForNewDealerDocument(@NotNull BCcDataId aDealerId);

	/**
	 * Creates dealer document
	 *
	 * @param aNewDealerDocumentITO new dealer document ITO
	 * @return created dealer document ID
	 */
	@NotNull
	BCcDataId createDealerDocument(@NotNull @Valid @ValidTO BCiNewDataDocumentITO aNewDealerDocumentITO);

	/**
	 * Modifies dealer document
	 *
	 * @param aChangedDealerDocumentITO changed data document ITO
	 */
	void modifyDealerDocument(@NotNull @Valid @ValidTO BCiChangedDataDocumentITO aChangedDealerDocumentITO);

	/**
	 * Deleted dealer document
	 *
	 * @param aDealerDocumentId dealer document ID
	 */
	void deleteDealerDocument(@NotNull BCcDataId aDealerDocumentId);
}
