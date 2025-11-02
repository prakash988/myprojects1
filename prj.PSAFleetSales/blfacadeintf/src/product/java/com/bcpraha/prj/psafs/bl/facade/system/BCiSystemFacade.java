package com.bcpraha.prj.psafs.bl.facade.system;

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
import com.bcpraha.prj.psafs.bl.common.system.BCnExternalBankProductGridViewType;
import com.bcpraha.prj.psafs.bl.common.system.BCnFinancingProviderContext;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiExternalBankProductBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiFinancingTypeOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiSalesAreaOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiSystemContactPersonOTO;

/**
 * <p>
 * Title: {@link BCiSystemFacade}
 * </p>
 * <p>
 * Description: System facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 715 $
 * @date 7.2.2013 16:19:18
 */
@Validated
public interface BCiSystemFacade {

	/**
	 * Cleans temporary files from the database
	 *
	 * @param aTemporaryDataMaxAge Max age in hours when the temporary data are stored in the database
	 */
	void cleanDatabase(int aTemporaryDataMaxAge);

	/**
	 * Finds users according to search pattern. At least three characters has to be entered. The
	 * method tries to find the user according to the first name or last name
	 *
	 * @param aSearchPattern Search pattern
	 * @return List of found users
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, String>> findUsers(String aSearchPattern);

	/**
	 * Finds responsible user for the given sales area
	 *
	 * @param aSalesAreaId The identifier of the sales area
	 * @return the found user or <code>null</code>
	 */
	@Valid
	@ValidTO
	BCiKeyValueOTO<BCcDataId, String> findResponsibleUserForSalesArea(@NotNull BCcDataId aSalesAreaId);

	/**
	 * Change the password of the current logged user.
	 *
	 * @param aOriginalPassword the original password
	 * @param aNewPassword the new password
	 */
	void changeUserPassword(@NotNull String aOriginalPassword, @NotNull String aNewPassword);

	/**
	 * Gives consent to personal data processing
	 */
	void giveConsentToPersonalDataProcessing();

	/**
	 * Withdraws consent to personal data processing
	 */
	void withdrawConsentToPersonalDataProcessing();

	/**
	 * Finds the KAM sales area according to the Zip code
	 *
	 * @param aZipCode the zip code
	 * @param aIncludeSalesAreaResponsibleKamUsers Indicates whether sales area responsible "KAM"
	 * 		users are included
	 * @return found KAM sales area or <code>null</code>
	 */
	@Valid
	@ValidTO
	BCiSalesAreaOTO findKamSalesArea(
			@NotNull String aZipCode,
			boolean aIncludeSalesAreaResponsibleKamUsers);

	/**
	 * Gets sales area
	 *
	 * @param aSalesAreaId the identifier of the sales area
	 * @param aIncludeSalesAreaResponsibleKamUsers Indicates whether sales area responsible "KAM"
	 * 		users are included
	 * @param aIncludeSalesAreaResponsibleB2bUsers Indicates whether sales area responsible "B2B"
	 * 		users are included
	 * @return the sales area
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiSalesAreaOTO getSalesArea(
			@NotNull BCcDataId aSalesAreaId,
			boolean aIncludeSalesAreaResponsibleKamUsers,
			boolean aIncludeSalesAreaResponsibleB2bUsers);

	/**
	 * Gets list of all sales areas
	 *
	 * @param aIncludeSalesAreaResponsibleKamUsers Indicates whether sales area responsible "KAM"
	 * 		users are included
	 * @param aIncludeSalesAreaResponsibleB2bUsers Indicates whether sales area responsible "B2B"
	 * 		users are included
	 * @param aIsKamSalesArea Include kam sales area
	 * @return list of all sales areas
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiSalesAreaOTO> getSalesAreaList(
			boolean aIncludeSalesAreaResponsibleKamUsers,
			boolean aIncludeSalesAreaResponsibleB2bUsers,
			Boolean aIsKamSalesArea);

	/**
	 * Gets list of all sales areas
	 *
	 * @param aMandant Mandant context (required)
	 * @param aIncludeSalesAreaResponsibleKamUsers Indicates whether sales area responsible "KAM"
	 * 		users are included
	 * @param aIncludeSalesAreaResponsibleB2bUsers Indicates whether sales area responsible "KAM"
	 * 		users are included
	 * @param aIsKamSalesArea Include kam sales area
	 * @return list of all sales areas
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiSalesAreaOTO> getSalesAreaList(
			BCnMandant aMandant,
			boolean aIncludeSalesAreaResponsibleKamUsers,
			boolean aIncludeSalesAreaResponsibleB2bUsers,
			Boolean aIsKamSalesArea);

	/**
	 * Gets list of all sales area names
	 *
	 * @param aAssignedToActiveDealers Indicates whether only sales areas from active dealers are
	 * 		selected
	 * @param aIsKamSalesArea Include kam sales area
	 * @return list of all sales area names
	 */
	@NotNull
	List<String> getSalesAreaNameList(boolean aAssignedToActiveDealers, Boolean aIsKamSalesArea);

	/**
	 * Gets list of all sales area names
	 *
	 * @param aMandant Mandant context (required)
	 * @param aAssignedToActiveDealers Indicates whether only sales areas from active dealers are
	 * 		selected
	 * @param aIsKamSalesArea Include kam sales area
	 * @return list of all sales area names
	 */
	@NotNull
	List<String> getSalesAreaNameList(BCnMandant aMandant, boolean aAssignedToActiveDealers, Boolean aIsKamSalesArea);

	/**
	 * @return list of regions
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, String>> getRegionList();

	/**
	 * Gets list of all salutations
	 *
	 * @return list of all salutations
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, String>> getSalutationList();

	/**
	 * Gets list of jobs
	 *
	 * @param aOnlyDealerJobs Indicates whether only dealer jobs are returned
	 * @return list of jobs
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, String>> getJobList(boolean aOnlyDealerJobs);

	/**
	 * Gets list of financing types
	 *
	 * @return list of financing types
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiFinancingTypeOTO> getFinancingTypeList();

	/**
	 * Gets list of financing providers
	 *
	 * @param aFinancingTypeId Identifier of the financing type
	 * @return list of financing providers
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, String>> getFinancingProviderList(@NotNull BCcDataId aFinancingTypeId);

	/**
	 * Gets list of financing providers
	 *
	 * @param aFinancingProviderContext the financing provider context
	 * @return list of financing providers
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, String>> getFinancingProviderList(@NotNull BCnFinancingProviderContext aFinancingProviderContext);

	/**
	 * Confirms that the user has read the system message
	 *
	 * @param aSystemMessageId Identifier of the system message
	 */
	void confirmSystemMessage(@NotNull BCcDataId aSystemMessageId);

	/**
	 * Gets the list of system contact persons
	 *
	 * @return the list of system contact persons
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiSystemContactPersonOTO> getSystemContactPersonList();

	/**
	 * Gets the KAM sales area report
	 *
	 * @return document ID
	 */
	@NotNull
	BCcDataId getKamSalesAreaReport();

	/**
	 * Get identifier of a generation process.
	 *
	 * @return process ID
	 */
	@NotNull
	String getKamSalesAreaReportAsyncProcess();

	/* External bank product */

	/**
	 * Get list of currently filtered external bank product and total count of available data.
	 *
	 * @param aDataFilter external bank product data filter
	 * @return view for external bank product data list
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiExternalBankProductBrowseViewOTO getExternalBankProductBrowseView(@Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Modify filter according to given view type.
	 *
	 * @param aViewType the view type
	 * @param aGridConfigurationOTO grid filter to be modified
	 * @return modified grid filter
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiGridConfigurationOTO modifyExternalBankProductGridConfiguration(
			@NotNull BCnExternalBankProductGridViewType aViewType,
			@NotNull @Valid @ValidTO BCiGridConfigurationOTO aGridConfigurationOTO);

	/**
	 * @param aFilter data filter
	 * @return document ID identifying a stored document.
	 */
	@NotNull
	BCcDataId getExternalBankProductBrowseExport(@Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * @param aFilter data filter
	 * @return process identifier.
	 */
	@NotNull
	String getExternalBankProductBrowseExportAsyncProcess(@Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

}
