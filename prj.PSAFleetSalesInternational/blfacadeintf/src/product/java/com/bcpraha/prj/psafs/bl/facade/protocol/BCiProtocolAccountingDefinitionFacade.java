package com.bcpraha.prj.psafs.bl.facade.protocol;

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
import com.bcpraha.prj.psafs.bl.common.grid.BCnProtocolAccountingDefinitionGridViewType;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.accounting.BCiChangedProtocolAccountingDefinitionITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.accounting.BCiNewProtocolAccountingDefinitionITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.accounting.BCiProtocolAccountingDefinitionBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.accounting.BCiProtocolAccountingDefinitionDetailOTO;

/**
 * <p>
 * Title: {@link BCiProtocolAccountingDefinitionFacade}
 * </p>
 * <p>
 * Description: Protocol accounting definition facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 18.05.2023 13:09
 */
@Validated
public interface BCiProtocolAccountingDefinitionFacade {

	/**
	 * Get list of currently filtered protocol accounting  definition and their total count.
	 *
	 * @param aDataFilter data filter
	 * @return protocol accounting  definition browse view
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiProtocolAccountingDefinitionBrowseViewOTO getProtocolAccountingDefinitionBrowseView(@NotNull @Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Modify protocol accounting  definition grid configuration according to given view type.
	 *
	 * @param aViewType view type
	 * @param aGridConfiguration grid configuration to be modified
	 * @return modified grid configuration
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiGridConfigurationOTO modifyProtocolAccountingDefinitionGridConfiguration(
			@NotNull BCnProtocolAccountingDefinitionGridViewType aViewType,
			@NotNull @Valid @ValidTO BCiGridConfigurationOTO aGridConfiguration);

	/**
	 * Creates the asynchronous process for exporting protocol accounting  definition data
	 *
	 * @param aFilter data filter
	 * @return asynchronous process identifier.
	 */
	@NotNull
	String getProtocolAccountingDefinitionBrowseExportAsyncProcess(@NotNull @Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * Creates the asynchronous process for exporting protocol accounting definition data
	 *
	 * @return asynchronous process identifier.
	 */
	@NotNull
	String getProtocolAccountingDefinitionDataImportTemplateAsyncProcess();

	/**
	 * Creates the asynchronous process for importing protocol accounting definition data
	 *
	 * @param aDocumentId the document id
	 * @return process ID
	 */
	@NotNull
	String getImportProtocolAccountingDefinitionDataAsyncProcess(@NotNull BCcDataId aDocumentId);

	/**
	 * Gets data for protocol accounting definition
	 *
	 * @param aProtocolAccountingDefinitionId protocol accounting definition identifier
	 * @return data for protocol accounting definition
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiProtocolAccountingDefinitionDetailOTO getProtocolAccountingDefinitionDetail(@NotNull BCcDataId aProtocolAccountingDefinitionId);

	/**
	 * Gets default data for protocol accounting definition
	 *
	 * @param aPromoCodeId promo code identifier
	 * @param aSubSubChannelId sub sub channel identifier
	 * @param aSourceProtocolAccountingDefinitionId source protocol accounting definition identifier (used for split)
	 * @return protocol accounting definition data
	 */
	@NotNull
	@ValidTO
	BCiProtocolAccountingDefinitionDetailOTO getProtocolAccountingDefinitionDetailForNew(
			@NotNull BCcDataId aPromoCodeId,
			@NotNull BCcDataId aSubSubChannelId,
			BCcDataId aSourceProtocolAccountingDefinitionId);

	/**
	 * Creates protocol accounting definition
	 *
	 * @param aNewProtocolAccountingDefinitionITO new protocol accounting definition data
	 * @return id of new record
	 */
	@NotNull
	BCcDataId createProtocolAccountingDefinition(@NotNull @Valid @ValidTO BCiNewProtocolAccountingDefinitionITO aNewProtocolAccountingDefinitionITO);

	/**
	 * Modifies protocol accounting definition
	 *
	 * @param aChangedProtocolAccountingDefinitionITO changed protocol accounting definition data
	 */
	void modifyProtocolAccountingDefinition(@NotNull @Valid @ValidTO BCiChangedProtocolAccountingDefinitionITO aChangedProtocolAccountingDefinitionITO);

	/**
	 * Deletes protocol accounting definition
	 *
	 * @param aProtocolAccountingDefinitionId the protocol accounting definition identifier
	 * @param aChangeTimestamp change timestamp
	 */
	void deleteProtocolAccountingDefinition(@NotNull BCcDataId aProtocolAccountingDefinitionId, @NotNull Long aChangeTimestamp);

	/**
	 * Terminates protocol accounting definition
	 *
	 * @param aProtocolAccountingDefinitionId the protocol accounting definition identifier
	 * @param aChangeTimestamp change timestamp
	 */
	void terminateProtocolAccountingDefinition(@NotNull BCcDataId aProtocolAccountingDefinitionId, @NotNull Long aChangeTimestamp);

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
