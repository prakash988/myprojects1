package com.bcpraha.prj.psafs.bl.facade.admin;

import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import org.springframework.validation.annotation.Validated;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.ValidTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.carsegment.BCiCarSegmentConfigurationBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.carsegment.BCiCarSegmentConfigurationItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.carsegment.BCiCarSegmentDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.carsegment.BCiChangedCarSegmentITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.carsegment.BCiNewCarSegmentITO;

/**
 * <p>
 * Title: {@link BCiCarSegmentFacade}
 * </p>
 * <p>
 * Description: Car segment facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 02.02.2021 12:11
 */
@Validated
public interface BCiCarSegmentFacade {

	/**
	 * Gets car segment configuration browse view.
	 *
	 * @param aYear the year
	 * @return the car segment configuration browse view
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiCarSegmentConfigurationBrowseViewOTO getCarSegmentConfigurationBrowseView(Integer aYear);

	/**
	 * Create car segment configuration b ci car segment configuration item oto.
	 *
	 * @param aCarSegmentId the car segment id
	 * @param aYear the year
	 * @return the b ci car segment configuration item oto
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiCarSegmentConfigurationItemOTO createCarSegmentConfiguration(@NotNull BCcDataId aCarSegmentId, @NotNull Integer aYear);

	/**
	 * Swap car segment configuration sort order.
	 *
	 * @param aFirstCarSegmentConfigurationId the first car segment configuration id
	 * @param aSecondCarSegmentConfigurationId the second car segment configuration id
	 */
	void swapCarSegmentConfigurationSortOrder(
			@NotNull BCcDataId aFirstCarSegmentConfigurationId,
			@NotNull BCcDataId aSecondCarSegmentConfigurationId);

	/**
	 * Delete car segment configuration.
	 *
	 * @param aCarSegmentConfigurationId the car segment configuration id
	 * @param aChangeTimestamp the change timestamp
	 */
	void deleteCarSegmentConfiguration(@NotNull BCcDataId aCarSegmentConfigurationId, @NotNull Long aChangeTimestamp);

	/**
	 * Copy yearly configurations.
	 *
	 * @param aSourceYear the source year
	 */
	void copyCarSegmentConfigurations(@NotNull Integer aSourceYear);

	/**
	 * Gets car segment detail.
	 *
	 * @param aCarSegmentId the car segment id
	 * @return the car segment detail
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiCarSegmentDetailOTO getCarSegmentDetail(@NotNull BCcDataId aCarSegmentId);

	/**
	 * Gets car segment detail for new.
	 *
	 * @return the car segment detail for new
	 */
	@NotNull
	@ValidTO
	BCiCarSegmentDetailOTO getCarSegmentDetailForNew();

	/**
	 * Create car segment b cc data id.
	 *
	 * @param aNewCarSegmentITO the new car segment ito
	 * @return the b cc data id
	 */
	BCcDataId createCarSegment(@NotNull @Valid @ValidTO BCiNewCarSegmentITO aNewCarSegmentITO);

	/**
	 * Modify car segment.
	 *
	 * @param aChangedCarSegmentITO the changed car segment ito
	 */
	void modifyCarSegment(@NotNull @Valid @ValidTO BCiChangedCarSegmentITO aChangedCarSegmentITO);

	/**
	 * Delete car segment.
	 *
	 * @param aCarSegmentId the car segment id
	 * @param aChangeTimestamp the change timestamp
	 */
	void deleteCarSegment(@NotNull BCcDataId aCarSegmentId, @NotNull Long aChangeTimestamp);

	/**
	 * Gets available car segment list.
	 *
	 * @param aYear the year
	 * @return the available car segment list
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, String>> getAvailableCarSegmentList(@NotNull Integer aYear);

	/**
	 * Gets available car segment configuration year list.
	 *
	 * @return the available car segment configuration year list
	 */
	@NotNull
	@Valid
	List<Integer> getAvailableCarSegmentConfigurationYearList();

}
