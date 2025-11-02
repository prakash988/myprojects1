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
import com.bcpraha.prj.psafs.bl.common.grid.BCnKamDistrictGridViewType;
import com.bcpraha.prj.psafs.bl.facade.to.admin.kamdistrict.BCiChangedKamDistrictITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.kamdistrict.BCiKamDistrictBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.kamdistrict.BCiKamDistrictDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.kamdistrict.BCiNewKamDistrictITO;

/**
 * <p>
 * Title: {@link BCiKamDistrictFacade}
 * </p>
 * <p>
 * Description: Kam district facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 02.12.2020 16:33
 */
@Validated
public interface BCiKamDistrictFacade {

	/**
	 * Gets browse view for the kam district
	 *
	 * @param aDataFilter Data filter
	 * @return browse view for the kam district
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiKamDistrictBrowseViewOTO getKamDistrictBrowseView(@NotNull @Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Modify kam district grid configuration according to given view type.
	 *
	 * @param aViewType kam district view type
	 * @param aGridConfiguration grid configuration to be modified
	 * @return modified grid configuration
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiGridConfigurationOTO modifyKamDistrictGridConfiguration(
			@NotNull BCnKamDistrictGridViewType aViewType,
			@NotNull @Valid @ValidTO BCiGridConfigurationOTO aGridConfiguration);

	/**
	 * @param aFilter data filter
	 * @return process identifier.
	 */
	@NotNull
	String getKamDistrictBrowseExportAsyncProcess(@NotNull @Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * Gets kam district detail
	 *
	 * @param aKamDistrictId the identifier of the kam district
	 * @return kam district detail
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiKamDistrictDetailOTO getKamDistrictDetail(@NotNull BCcDataId aKamDistrictId);

	/**
	 * Gets kam district detail
	 *
	 * @return kam district
	 */
	@NotNull
	@ValidTO
	BCiKamDistrictDetailOTO getKamDistrictDetailForNew();

	/**
	 * Creates new kam district
	 *
	 * @param aNewKamDistrictITO the input data
	 * @return identifier of the new kam district
	 */
	@NotNull
	BCcDataId createKamDistrict(@NotNull @Valid @ValidTO BCiNewKamDistrictITO aNewKamDistrictITO);

	/**
	 * Modifies kam district
	 *
	 * @param aChangedKamDistrictITO the input data
	 */
	void modifyKamDistrict(@NotNull @Valid @ValidTO BCiChangedKamDistrictITO aChangedKamDistrictITO);

	/**
	 * Deletes kam district
	 *
	 * @param aKamDistrictId the identifier of the kam district
	 * @param aChangeTimestamp change time stamp
	 */
	void deleteKamDistrict(@NotNull BCcDataId aKamDistrictId, @NotNull Long aChangeTimestamp);

	/**
	 * @param aMarketId the identifier of the market
	 * @param aSearchPattern a pattern to search by
	 * @return available responsible user list
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, String>> getAvailableResponsibleUserList(@NotNull BCcDataId aMarketId, String aSearchPattern);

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
