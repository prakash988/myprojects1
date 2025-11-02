package com.bcpraha.prj.sdbp.bl.facade.admin;

import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import org.springframework.validation.annotation.Validated;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.ValidTO;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.prj.sdbp.bl.common.car.BCnCarBrand;
import com.bcpraha.prj.sdbp.bl.common.grid.BCnCarModelGridViewType;
import com.bcpraha.prj.sdbp.bl.common.grid.BCnCarModelSetGridViewType;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnPlanningInstrumentType;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.car.BCiAvailableCarModelSetMemberItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.car.BCiCarModelBrowseViewOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.car.BCiCarModelDetailOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.car.BCiCarModelSetBrowseViewOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.car.BCiCarModelSetDetailOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.car.BCiChangedCarModelITO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.car.BCiChangedCarModelSetITO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.car.BCiNewCarModelITO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.car.BCiNewCarModelSetITO;

/**
 * <p>
 * Title: {@link BCiCarModelFacade}
 * </p>
 * <p>
 * Description: Car model facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 07.07.2023 16:17
 */
@Validated
public interface BCiCarModelFacade {

	/**
	 * Gets browse view for the car models
	 *
	 * @param aDataFilter Data filter
	 * @return browse view for the car models
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiCarModelBrowseViewOTO getCarModelBrowseView(
			@NotNull @Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Modify car model set grid configuration according to given view type.
	 *
	 * @param aViewType car model view type
	 * @param aGridConfiguration grid configuration to be modified
	 * @return modified grid configuration
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiGridConfigurationOTO modifyCarModelGridConfiguration(
			@NotNull BCnCarModelGridViewType aViewType,
			@NotNull @Valid @ValidTO BCiGridConfigurationOTO aGridConfiguration);

	/**
	 * @param aFilter data filter
	 * @return process identifier.
	 */
	@NotNull
	String getCarModelBrowseExportAsyncProcess(@NotNull @Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * @param aFilter data filter
	 * @return document ID identifying a stored document.
	 */
	@NotNull
	BCcDataId getCarModelBrowseExport(@NotNull @Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * Gets car model  detail
	 *
	 * @param aCarModelId the identifier of the car model
	 * @return car model  detail
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiCarModelDetailOTO getCarModelDetail(@NotNull BCcDataId aCarModelId);

	/**
	 * Gets car model  detail
	 *
	 * @return car model  detail
	 */
	@NotNull
	@ValidTO
	BCiCarModelDetailOTO getCarModelDetailForNew();

	/**
	 * Creates new car model
	 *
	 * @param aNewCarModelITO the input data
	 * @return identifier of the new car model
	 */
	@NotNull
	BCcDataId createCarModel(@NotNull @Valid @ValidTO BCiNewCarModelITO aNewCarModelITO);

	/**
	 * Modifies car model
	 *
	 * @param aChangedCarModelITO the input data
	 */
	void modifyCarModel(@NotNull @Valid @ValidTO BCiChangedCarModelITO aChangedCarModelITO);

	/**
	 * Deletes car model
	 *
	 * @param aCarModelId the identifier of the car model
	 * @param aChangeTimestamp change timestamp
	 */
	void deleteCarModel(@NotNull BCcDataId aCarModelId, @NotNull Long aChangeTimestamp);

	/* Car model set */

	/**
	 * Gets browse view for the car model sets
	 *
	 * @param aDataFilter Data filter
	 * @return browse view for the car model sets
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiCarModelSetBrowseViewOTO getCarModelSetBrowseView(@NotNull @Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Modify car model set grid configuration according to given view type.
	 *
	 * @param aViewType car model set view type
	 * @param aGridConfiguration grid configuration to be modified
	 * @return modified grid configuration
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiGridConfigurationOTO modifyCarModelSetGridConfiguration(
			@NotNull BCnCarModelSetGridViewType aViewType,
			@NotNull @Valid @ValidTO BCiGridConfigurationOTO aGridConfiguration);

	/**
	 * @param aFilter data filter
	 * @return process identifier.
	 */
	@NotNull
	String getCarModelSetBrowseExportAsyncProcess(@NotNull @Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * @param aFilter data filter
	 * @return document ID identifying a stored document.
	 */
	@NotNull
	BCcDataId getCarModelSetBrowseExport(@NotNull @Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * Gets car model set detail
	 *
	 * @param aCarModelSetId the identifier of the car model set
	 * @return car model set detail
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiCarModelSetDetailOTO getCarModelSetDetail(@NotNull BCcDataId aCarModelSetId);

	/**
	 * Gets car model set detail
	 *
	 * @return car model set detail
	 */
	@NotNull
	@ValidTO
	BCiCarModelSetDetailOTO getCarModelSetDetailForNew();

	/**
	 * Creates new car model set
	 *
	 * @param aNewCarModelSetITO the input data
	 * @return identifier of the new car model set
	 */
	@NotNull
	BCcDataId createCarModelSet(@NotNull @Valid @ValidTO BCiNewCarModelSetITO aNewCarModelSetITO);

	/**
	 * Modifies car model set
	 *
	 * @param aChangedCarModelSetITO the input data
	 */
	void modifyCarModelSet(@NotNull @Valid @ValidTO BCiChangedCarModelSetITO aChangedCarModelSetITO);

	/**
	 * Deletes car model set
	 *
	 * @param aCarModelSetId the identifier of the car model set
	 * @param aChangeTimestamp change timestamp
	 */
	void deleteCarModelSet(@NotNull BCcDataId aCarModelSetId, Long aChangeTimestamp);

	/**
	 * Gets available car models
	 *
	 * @param aCarModelSetId car model set id
	 * @return available car models
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiAvailableCarModelSetMemberItemOTO> getAvailableCarModelSetMemberItemList(BCcDataId aCarModelSetId);

	/**
	 * Gets available years for car model set
	 *
	 * @param aCarModelSetId car model set id (null - for new car model set)
	 * @param aPlanningInstrumentType the planning instrument type (for ensuring compatibility between year and planning instrument)
	 * @return available car model set years
	 */
	@NotNull
	List<Integer> getAvailableYearList(
			BCcDataId aCarModelSetId,
			BCnPlanningInstrumentType aPlanningInstrumentType);

	/**
	 * Gets available years for car model set
	 *
	 * @param aCarModelSetId car model set id (null - for new car model set)
	 * @param aYear the year (for ensuring compatibility between year and planning instrument)
	 * @return available planning instrument types for model set
	 */
	@NotNull
	List<BCnPlanningInstrumentType> getAvailablePlanningInstrumentTypeList(BCcDataId aCarModelSetId, Integer aYear);

	/**
	 * Gets available car brand list
	 *
	 * @return available car brand list
	 */
	@NotNull
	List<BCnCarBrand> getAvailableCarBrandList();

}
