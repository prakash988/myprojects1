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
import com.bcpraha.prj.psafs.bl.common.grid.BCnSubSubChannelGridViewType;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.channel.BCiChangedSubSubChannelITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.channel.BCiNewSubSubChannelITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.channel.BCiSubSubChannelBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.channel.BCiSubSubChannelDetailOTO;

/**
 * <p>
 * Title: {@link BCiSubSubChannelFacade}
 * </p>
 * <p>
 * Description: Sub sub channel facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 19.04.2023 10:07
 */
@Validated
public interface BCiSubSubChannelFacade {

	/**
	 * Get list of currently filtered sub sub channel and their total count.
	 *
	 * @param aDataFilter data filter
	 * @return sub sub channel browse view
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiSubSubChannelBrowseViewOTO getSubSubChannelBrowseView(@NotNull @Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Modify sub sub channel grid configuration according to given view type.
	 *
	 * @param aViewType the view type
	 * @param aGridConfiguration grid configuration to be modified
	 * @return modified grid configuration
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiGridConfigurationOTO modifySubSubChannelGridConfiguration(
			@NotNull BCnSubSubChannelGridViewType aViewType,
			@NotNull @Valid @ValidTO BCiGridConfigurationOTO aGridConfiguration);

	/**
	 * Creates the asynchronous process for exporting sub sub channel data
	 *
	 * @param aFilter data filter
	 * @return asynchronous process identifier.
	 */
	@NotNull
	String getSubSubChannelBrowseExportAsyncProcess(@NotNull @Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * Gets sub sub channel detail
	 *
	 * @param aSubSubChannelId the identifier of the sub sub channel
	 * @return sub sub channel detail
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiSubSubChannelDetailOTO getSubSubChannelDetail(@NotNull BCcDataId aSubSubChannelId);

	/**
	 * Gets sub sub channel detail
	 *
	 * @return sub sub channel detail
	 */
	@NotNull
	@ValidTO
	BCiSubSubChannelDetailOTO getSubSubChannelDetailForNew();

	/**
	 * Creates new sub sub channel
	 *
	 * @param aNewSubSubChannelITO the input data
	 * @return identifier of the new sub sub channel
	 */
	@NotNull
	BCcDataId createSubSubChannel(@NotNull @Valid @ValidTO BCiNewSubSubChannelITO aNewSubSubChannelITO);

	/**
	 * Modifies sub sub channel
	 *
	 * @param aChangedSubSubChannelITO the input data
	 */
	void modifySubSubChannel(@NotNull @Valid @ValidTO BCiChangedSubSubChannelITO aChangedSubSubChannelITO);

	/**
	 * Deletes sub sub channel
	 *
	 * @param aSubSubChannelId the identifier of the sub sub channel
	 * @param aChangeTimestamp change time stamp
	 */
	void deleteSubSubChannel(@NotNull BCcDataId aSubSubChannelId, @NotNull Long aChangeTimestamp);

	/**
	 * Terminates sub sub channel
	 *
	 * @param aSubSubChannelId the identifier of the sub sub channel
	 * @param aChangeTimestamp change time stamp
	 */
	void terminateSubSubChannel(@NotNull BCcDataId aSubSubChannelId, @NotNull Long aChangeTimestamp);

	/**
	 * @return available market list
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, String>> getAvailableMarketList();

	/**
	 * @return available market name list for filter
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<String, String>> getAvailableFilterMarketNameList();

}
