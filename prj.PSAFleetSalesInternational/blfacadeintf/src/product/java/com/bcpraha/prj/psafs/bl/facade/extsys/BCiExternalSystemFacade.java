package com.bcpraha.prj.psafs.bl.facade.extsys;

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
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerCareType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnExternalSystemLogGridViewType;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.facade.to.extsys.BCiC1stLoginDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.extsys.BCiC1stRequestDataTO;
import com.bcpraha.prj.psafs.bl.facade.to.extsys.BCiC1stWorkflowDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.extsys.BCiExternalSystemExportSchedulerITO;
import com.bcpraha.prj.psafs.bl.facade.to.extsys.BCiExternalSystemExportSchedulerOTO;
import com.bcpraha.prj.psafs.bl.facade.to.extsys.BCiExternalSystemLogBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.extsys.BCnExternalSystemExportType;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiMandantKeyValueOTO;

/**
 * <p>
 * Title: {@link BCiExternalSystemFacade}
 * </p>
 * <p>
 * Description: External system facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 715 $
 * @date 17.3.2014 16:19:18
 */
@Validated
public interface BCiExternalSystemFacade {

	/**
	 * Validates C1st request
	 *
	 * @param aRequestTypeCode request code
	 * @param aCountryCode country code
	 * @param aBrandCode brand code
	 * @param aLocaleCode locale code
	 * @param aExternalCustomerIdent the external customer identification
	 * @param aCustomerTypeCode customer type code
	 * @param aExternalCustomerIdentForProtocolSolicitation external customer ident for solicitation
	 * @param aProtocolCode the protocol code
	 * @param aOpportunityCode the opportunity code
	 * @param aOpportunityName the opportunity name
	 * @param aDealerNumber dealer number
	 * @param aWebdacOic dealer webdac oic
	 * @return c1st request data
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiC1stRequestDataTO validateC1stRequest(
			String aRequestTypeCode,
			String aCountryCode,
			String aBrandCode,
			String aLocaleCode,
			String aExternalCustomerIdent,
			String aCustomerTypeCode,
			String aExternalCustomerIdentForProtocolSolicitation,
			String aProtocolCode,
			String aOpportunityCode,
			String aOpportunityName,
			String aDealerNumber,
			String aWebdacOic);

	/**
	 * Gets C1ST login data
	 *
	 * @param aCountryCode country code
	 * @param aBrandCode brand code
	 * @param aDealerNumber the dealer number
	 * @param aWebdacOic dealer webdac oic
	 * @return C1ST login data
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiC1stLoginDataOTO getC1stLoginData(String aCountryCode, String aBrandCode, String aDealerNumber, String aWebdacOic);

	/**
	 * Gets C1st workflow data
	 *
	 * @param aC1stRequestDataTO request data
	 * @return workflow data
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiC1stWorkflowDataOTO getC1stWorkflowData(@NotNull @Valid @ValidTO BCiC1stRequestDataTO aC1stRequestDataTO);

	/**
	 * Gets default data for external system export scheduler
	 *
	 * @return scheduler data
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiExternalSystemExportSchedulerOTO getExternalSystemExportScheduler();

	/**
	 * Schedules external system export
	 *
	 * @param aExternalSystemExportSchedulerITO data
	 * @return process identifier.
	 */
	@NotNull
	String getScheduleExternalSystemDataExportAsyncProcess(@NotNull @Valid @ValidTO BCiExternalSystemExportSchedulerITO aExternalSystemExportSchedulerITO);

	/**
	 * schedules ifdb init export
	 *
	 * @param aOnlyActiveOrApprovedProtocolsIncluded only active or approved protocols
	 */
	void scheduleExternalIfdbInitDataExport(boolean aOnlyActiveOrApprovedProtocolsIncluded);

	/**
	 * @param aExportType export type
	 * @return available market list
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, String>> getAvailableMarketListForExport(@NotNull BCnExternalSystemExportType aExportType);

	/**
	 * @param aMarketId the market id
	 * @param aExportType export type
	 * @return available mandant list for filter
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiMandantKeyValueOTO> getAvailableMandantListForExport(
			@NotNull BCcDataId aMarketId,
			@NotNull BCnExternalSystemExportType aExportType);

	/**
	 * Schedules external fad init export
	 *
	 * @return process identifier.
	 */
	@NotNull
	String getScheduleExternalFadInitDataExportAsyncProcess();

	/* External System Log Browse View*/

	/**
	 * Gets browse view for the external system logs
	 *
	 * @param aDataFilter Data filter
	 * @return browse view for the external system logs
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiExternalSystemLogBrowseViewOTO getExternalSystemLogBrowseView(@NotNull @Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Modify filter according to given view type.
	 *
	 * @param aViewType View type
	 * @param aGridConfiguration grid filter to be modified
	 * @return modified grid filter
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiGridConfigurationOTO modifyExternalSystemLogGridConfiguration(
			@NotNull BCnExternalSystemLogGridViewType aViewType,
			@NotNull @Valid @ValidTO BCiGridConfigurationOTO aGridConfiguration);

	/**
	 * @param aFilter data filter
	 * @return process identifier.
	 */
	@NotNull
	String getExternalSystemLogBrowseExportAsyncProcess(@NotNull @Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * gets external system log operation result
	 *
	 * @param aExternalSystemLogItemId external system log ID
	 * @return resolved operation result
	 */
	@NotNull
	String getExternalSystemLogItemOperationResult(@NotNull BCcDataId aExternalSystemLogItemId);

	/**
	 * Update external arcad data
	 */
	void updateExternalArcadData();

	/**
	 * Import external arcad data
	 */
	void importExternalArcadData();

	/**
	 * Import external Geos data
	 */
	void importExternalGeosData();

	/**
	 * Import external Geos data
	 */
	void importExternalFpcData();

	/**
	 * Import external Geos data
	 */
	void importExternalCronosData();

	/**
	 * Executes after import process
	 */
	void executeExternalCronosAfterImportOperation();

	/**
	 * Import external Isis data
	 */
	void importExternalIsisData();

	/**
	 * Exports external reclid data
	 */
	void exportExternalReclidData();

	/**
	 * Exports optimized external reclid data
	 */
	void exportExternalOptimizedReclidData();

	/**
	 * Exports external ifdb data
	 */
	void exportExternalIfdbData();

	/**
	 * Exports external FT data
	 */
	void exportExternalFtData();

	/**
	 * Exports external FAD data
	 */
	void exportExternalFadData();

	/**
	 * Exports external FAD data async process
	 *
	 * @return process identifier.
	 */
	String getImportExternalFadDataAsyncProcess();

	/**
	 * Exports external reclid data
	 */
	void exportExternalDialogData();

	/**
	 * Exports c1st data
	 */
	void exportExternalC1stData();

	/**
	 * @param aCustomerCareType care type
	 * @param aIsOnlyActiveOrApprovedProtocols only active/approved protocols
	 * @return process identifier.
	 */
	@NotNull
	String getExportC1stInitDataAsyncProcess(BCnCustomerCareType aCustomerCareType, boolean aIsOnlyActiveOrApprovedProtocols);

	/**
	 * @return available market name list for filter
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<String, String>> getAvailableFilterMarketNameListForExternalSystemLog();

	/**
	 * @return available mandant list for filter
	 */
	@NotNull
	List<BCnMandant> getAvailableFilterMandantListExternalSystemLog();
}
