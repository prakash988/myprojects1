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
import com.bcpraha.prj.psafs.bl.common.grid.BCnProtocolAuthorizationCarModelGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnProtocolAuthorizationInconsistencyGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnProtocolAuthorizationRestrictionHistoryGridViewType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolAuthorizationLevel;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolAuthorizationType;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization.BCiChangedProtocolAuthorizationRestrictionITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization.BCiProtocolAuthorizationCarModelBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization.BCiProtocolAuthorizationCarModelGridConfigurationOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization.BCiProtocolAuthorizationDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization.BCiProtocolAuthorizationFilterITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization.BCiProtocolAuthorizationFilterOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization.BCiProtocolAuthorizationInconsistencyBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization.BCiProtocolAuthorizationRestrictionDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization.BCiProtocolAuthorizationRestrictionHistoryBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization.BCiProtocolAuthorizationRestrictionModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization.BCiProtocolAuthorizationRestrictionSearchResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization.BCnProtocolAuthorizationRestrictionType;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiMandantKeyValueOTO;

/**
 * <p>
 * Title: {@link BCiProtocolAuthorizationFacade}
 * </p>
 * <p>
 * Description: Protocol authorization facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 7.10.2021 16:04
 */
@Validated
public interface BCiProtocolAuthorizationFacade {

	/* The protocol authorization data / header */

	/**
	 * Gets the protocol authorization data
	 *
	 * @param aProtocolAuthorizationId protocol authorization id
	 * @param aProtocolAuthorizationType protocol authorization type
	 * @param aProtocolAuthorizationFilterITO the protocol authorization filter
	 * @return the protocol authorization data
	 */
	@NotNull
	@ValidTO
	BCiProtocolAuthorizationDataOTO getProtocolAuthorizationData(
			BCcDataId aProtocolAuthorizationId,
			@NotNull BCnProtocolAuthorizationType aProtocolAuthorizationType,
			@Valid @ValidTO BCiProtocolAuthorizationFilterITO aProtocolAuthorizationFilterITO);

	/**
	 * Gets the protocol authorization data
	 *
	 * @param aProtocolAuthorizationFilterITO the protocol authorization filter
	 * @return protocol authorization filter
	 */
	@NotNull
	@ValidTO
	BCiProtocolAuthorizationFilterOTO getProtocolAuthorizationFilter(@NotNull BCiProtocolAuthorizationFilterITO aProtocolAuthorizationFilterITO);

	/**
	 * Creates the asynchronous process for exporting protocol authorization data
	 *
	 * @param aProtocolAuthorizationFilterITO the protocol authorization filter
	 * @param aDataFilterITO filter
	 * @return asynchronous process identifier.
	 */
	@NotNull
	String getProtocolAuthorizationDataExportAsyncProcess(
			@NotNull @Valid @ValidTO BCiProtocolAuthorizationFilterITO aProtocolAuthorizationFilterITO,
			@NotNull @Valid @ValidTO BCiDataFilterITO<?> aDataFilterITO);

	/**
	 * Creates the asynchronous process for importing protocol authorization data
	 *
	 * @param aProtocolAuthorizationFilterITO the protocol authorization filter
	 * @param aDocumentId the document id
	 * @return process ID
	 */
	@NotNull
	String getImportProtocolAuthorizationDataAsyncProcess(
			@NotNull @Valid @ValidTO BCiProtocolAuthorizationFilterITO aProtocolAuthorizationFilterITO,
			@NotNull BCcDataId aDocumentId);

	/* The protocol authorization car model browse grid */

	/**
	 * @param aProtocolAuthorizationFilterITO the protocol authorization filter
	 * @param aDataFilter protocol request data filter
	 * @return view for protocol authorization  car model data list
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiProtocolAuthorizationCarModelBrowseViewOTO getProtocolAuthorizationCarModelBrowseView(
			@NotNull @Valid @ValidTO BCiProtocolAuthorizationFilterITO aProtocolAuthorizationFilterITO,
			@NotNull @Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Modify filter according to given view type.
	 *
	 * @param aProtocolAuthorizationFilterITO the protocol authorization filter
	 * @param aViewType view type
	 * @param aGridConfigurationOTO grid configuration to be modified
	 * @return modified grid filter
	 */
	@ValidTO
	@NotNull
	@Valid
	BCiProtocolAuthorizationCarModelGridConfigurationOTO modifyProtocolAuthorizationCarModelGridConfiguration(
			@NotNull @Valid @ValidTO BCiProtocolAuthorizationFilterITO aProtocolAuthorizationFilterITO,
			@NotNull BCnProtocolAuthorizationCarModelGridViewType aViewType,
			@ValidTO @NotNull @Valid BCiGridConfigurationOTO aGridConfigurationOTO);

	/**
	 * Creates the asynchronous process for exporting protocol authorization car model grid data
	 *
	 * @param aProtocolAuthorizationFilterITO the protocol authorization filter
	 * @param aFilter data filter
	 * @return asynchronous process identifier.
	 */
	@NotNull
	String getProtocolAuthorizationCarModelBrowseExportAsyncProcess(
			@NotNull @Valid @ValidTO BCiProtocolAuthorizationFilterITO aProtocolAuthorizationFilterITO,
			@NotNull @Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * @param aProtocolAuthorizationRestrictionId protocol authorization restriction id
	 * @param aProtocolAuthorizationFilterITO the protocol authorization filter
	 * @param aFilter data filter
	 * @return search result
	 */
	@ValidTO
	@NotNull
	@Valid
	BCiProtocolAuthorizationRestrictionSearchResultOTO findProtocolAuthorizationRestriction(
			@NotNull BCcDataId aProtocolAuthorizationRestrictionId,
			@NotNull @Valid @ValidTO BCiProtocolAuthorizationFilterITO aProtocolAuthorizationFilterITO,
			@NotNull @Valid @ValidTO BCiDataFilterITO<?> aFilter);

	/* Protocol authorization discount detail */

	/**
	 * Gets the protocol authorization restriction detail
	 *
	 * @param aProtocolAuthorizationRestrictionId the identifier of the protocol authorization restriction
	 * @return the protocol authorization restriction detail
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiProtocolAuthorizationRestrictionDetailOTO getProtocolAuthorizationRestrictionDetail(@NotNull BCcDataId aProtocolAuthorizationRestrictionId);

	/**
	 * Modifies the protocol authorization restriction
	 *
	 * @param aChangedProtocolAuthorizationRestrictionITO the changed protocol authorization restriction
	 * @param aProtocolAuthorizationFilterITO the protocol authorization filter
	 * @param aForceUpdate It indicates the user ignores the indicated warnings and commits the modification anyway
	 * @return the modification result
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiProtocolAuthorizationRestrictionModificationResultOTO modifyProtocolAuthorizationRestriction(
			@NotNull @Valid @ValidTO BCiChangedProtocolAuthorizationRestrictionITO aChangedProtocolAuthorizationRestrictionITO,
			@NotNull @Valid @ValidTO BCiProtocolAuthorizationFilterITO aProtocolAuthorizationFilterITO,
			boolean aForceUpdate);


	/* The protocol authorization discount history browse grid */

	/**
	 * @param aProtocolAuthorizationRestrictionId the identifier of the protocol authorization restriction
	 * @param aDataFilter protocol authorization restriction history data filter
	 * @return view for protocol authorization restriction history data list
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiProtocolAuthorizationRestrictionHistoryBrowseViewOTO getProtocolAuthorizationRestrictionHistoryBrowseView(
			@NotNull BCcDataId aProtocolAuthorizationRestrictionId,
			@NotNull @Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Modify filter according to given view type.
	 *
	 * @param aProtocolAuthorizationRestrictionId the identifier of the protocol authorization restriction
	 * @param aViewType view type
	 * @param aGridConfigurationOTO grid configuration to be modified
	 * @return modified grid filter
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiGridConfigurationOTO modifyProtocolAuthorizationRestrictionHistoryGridConfiguration(
			@NotNull BCcDataId aProtocolAuthorizationRestrictionId,
			@NotNull BCnProtocolAuthorizationRestrictionHistoryGridViewType aViewType,
			@NotNull @Valid @ValidTO BCiGridConfigurationOTO aGridConfigurationOTO);

	/**
	 * Creates the asynchronous process for exporting protocol authorization restriction history grid data
	 *
	 * @param aProtocolAuthorizationRestrictionId the identifier of the protocol authorization restriction
	 * @param aFilter data filter
	 * @return asynchronous process identifier.
	 */
	@NotNull
	String getProtocolAuthorizationRestrictionHistoryBrowseExportAsyncProcess(
			@NotNull BCcDataId aProtocolAuthorizationRestrictionId,
			@NotNull @Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * Gets browse view for the protocol authorization inconsistency
	 *
	 * @param aDataFilter Data filter
	 * @return browse view for the protocol authorization inconsistency
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiProtocolAuthorizationInconsistencyBrowseViewOTO getProtocolAuthorizationInconsistencyBrowseView(
			@NotNull @Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Modify protocol authorization inconsistency grid configuration according to given view type.
	 *
	 * @param aProtocolAuthorizationId identifier of the protocol authorization
	 * @param aViewType protocol authorization inconsistency view type
	 * @param aGridConfiguration grid configuration to be modified
	 * @return modified grid configuration
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiGridConfigurationOTO modifyProtocolAuthorizationInconsistencyGridConfiguration(
			BCcDataId aProtocolAuthorizationId,
			@NotNull BCnProtocolAuthorizationInconsistencyGridViewType aViewType,
			@NotNull @Valid @ValidTO BCiGridConfigurationOTO aGridConfiguration);

	/**
	 * @param aFilter data filter
	 * @return process identifier.
	 */
	@NotNull
	String getProtocolAuthorizationInconsistencyBrowseExportAsyncProcess(@NotNull @Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * @return available market list
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, String>> getAvailableMarketList();

	/**
	 * @param aMarketId the market id
	 * @return available mandant list
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiMandantKeyValueOTO> getAvailableMandantList(@NotNull BCcDataId aMarketId);

	/**
	 * @return the available protocol authorization levels
	 */
	@NotNull
	List<BCnProtocolAuthorizationLevel> getAvailableProtocolAuthorizationLevelList();

	/**
	 * Gets the list of available discount types
	 *
	 * @param aMarketId the market id
	 * @param aMandantId the mandant id
	 * @return the list of available discount types
	 */
	@NotNull
	List<BCnProtocolAuthorizationRestrictionType> getAvailableDiscountTypeList(@NotNull BCcDataId aMarketId, @NotNull BCcDataId aMandantId);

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
