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
import com.bcpraha.prj.psafs.bl.common.grid.BCnProtocolTypeGridViewType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolLevel;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolSalesType;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.type.BCiChangedProtocolTypeITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.type.BCiNewProtocolTypeITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.type.BCiProtocolTypeBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.type.BCiProtocolTypeDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiMandantKeyValueOTO;

/**
 * <p>
 * Title: {@link BCiProtocolTypeFacade}
 * </p>
 * <p>
 * Description: protocol type facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 8/18/2020 3:21 PM
 */
@Validated
public interface BCiProtocolTypeFacade {

	/**
	 * Get list of currently filtered protocol types and their total count.
	 *
	 * @param aDataFilter data filter
	 * @return protocol type browse view
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiProtocolTypeBrowseViewOTO getProtocolTypeBrowseView(@NotNull @Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Modify protocol type grid configuration according to given view type.
	 *
	 * @param aViewType the view type
	 * @param aGridConfiguration grid configuration to be modified
	 * @return modified grid configuration
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiGridConfigurationOTO modifyProtocolTypeGridConfiguration(
			@NotNull BCnProtocolTypeGridViewType aViewType,
			@NotNull @Valid @ValidTO BCiGridConfigurationOTO aGridConfiguration);

	/**
	 * Creates the asynchronous process for exporting protocol type data
	 *
	 * @param aFilter data filter
	 * @return asynchronous process identifier.
	 */
	@NotNull
	String getProtocolTypeBrowseExportAsyncProcess(@NotNull @Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * Gets protocol type detail
	 *
	 * @param aProtocolTypeId the identifier of the protocol type
	 * @return protocol type detail
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiProtocolTypeDetailOTO getProtocolTypeDetail(@NotNull BCcDataId aProtocolTypeId);

	/**
	 * Gets protocol type detail
	 *
	 * @return protocol type detail
	 */
	@NotNull
	@ValidTO
	BCiProtocolTypeDetailOTO getProtocolTypeDetailForNew();

	/**
	 * Creates new protocol type
	 *
	 * @param aNewProtocolTypeITO the input data
	 * @return identifier of the new protocol type
	 */
	@NotNull
	BCcDataId createProtocolType(@NotNull @Valid @ValidTO BCiNewProtocolTypeITO aNewProtocolTypeITO);

	/**
	 * Modifies protocol type
	 *
	 * @param aChangedProtocolTypeITO the input data
	 */
	void modifyProtocolType(@NotNull @Valid @ValidTO BCiChangedProtocolTypeITO aChangedProtocolTypeITO);

	/**
	 * Deletes protocol type
	 *
	 * @param aProtocolTypeId the identifier of the protocol type
	 * @param aChangeTimestamp change time stamp
	 */
	void deleteProtocolType(@NotNull BCcDataId aProtocolTypeId, @NotNull Long aChangeTimestamp);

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
	 * Gets available protocol sales types for given protocol level
	 *
	 * @param aProtocolLevel the protocol level
	 * @return the available protocol sales types
	 */
	List<BCnProtocolSalesType> getAvailableProtocolSalesTypeList(@NotNull BCnProtocolLevel aProtocolLevel);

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
