package com.bcpraha.prj.psafs.bl.facade.admin;

import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import org.springframework.validation.annotation.Validated;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.ValidTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.carbrand.BCiCarBrandConfigurationBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.carbrand.BCiCarBrandConfigurationItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.carbrand.BCiCarBrandDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.carbrand.BCiChangedCarBrandITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.carbrand.BCiExternalCarBrandDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.carbrand.BCiExternalCarBrandDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.carbrand.BCiNewCarBrandITO;

/**
 * <p>
 * Title: {@link BCiCarBrandFacade}
 * </p>
 * <p>
 * Description: Car brand facade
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
public interface BCiCarBrandFacade {

	/**
	 * Gets car brand configuration browse view.
	 *
	 * @param aMarketId the market id
	 * @param aYear the year
	 * @return the car brand configuration browse view
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiCarBrandConfigurationBrowseViewOTO getCarBrandConfigurationBrowseView(BCcDataId aMarketId, Integer aYear);

	/**
	 * Create car brand configuration b ci car brand configuration item oto.
	 *
	 * @param aMarketId the market id
	 * @param aCarBrandId the car brand id
	 * @param aYear the year
	 * @return the b ci car brand configuration item oto
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiCarBrandConfigurationItemOTO createCarBrandConfiguration(
			@NotNull BCcDataId aMarketId,
			@NotNull BCcDataId aCarBrandId,
			@NotNull Integer aYear);

	/**
	 * Swap car brand configuration sort order.
	 *
	 * @param aFirstCarBrandConfigurationId the first car brand configuration id
	 * @param aSecondCarBrandConfigurationId the second car brand configuration id
	 */
	void swapCarBrandConfigurationSortOrder(
			@NotNull BCcDataId aFirstCarBrandConfigurationId,
			@NotNull BCcDataId aSecondCarBrandConfigurationId);

	/**
	 * Delete car brand configuration.
	 *
	 * @param aCarBrandConfigurationId the car brand configuration id
	 * @param aChangeTimestamp the change timestamp
	 */
	void deleteCarBrandConfiguration(@NotNull BCcDataId aCarBrandConfigurationId, @NotNull Long aChangeTimestamp);

	/**
	 * Copy yearly configurations.
	 *
	 * @param aSourceYear the source year
	 * @param aMarketId the market id
	 */
	void copyCarBrandConfigurations(@NotNull Integer aSourceYear, @NotNull BCcDataId aMarketId);

	/**
	 * Gets car brand detail.
	 *
	 * @param aCarBrandId the car brand id
	 * @return the car brand detail
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiCarBrandDetailOTO getCarBrandDetail(@NotNull BCcDataId aCarBrandId);

	/**
	 * Gets car brand detail for new.
	 *
	 * @return the car brand detail for new
	 */
	@NotNull
	@ValidTO
	BCiCarBrandDetailOTO getCarBrandDetailForNew();

	/**
	 * Create car brand b cc data id.
	 *
	 * @param aNewCarBrandITO the new car brand ito
	 * @return the b cc data id
	 */
	BCcDataId createCarBrand(@NotNull @Valid @ValidTO BCiNewCarBrandITO aNewCarBrandITO);

	/**
	 * Modify car brand.
	 *
	 * @param aChangedCarBrandITO the changed car brand ito
	 */
	void modifyCarBrand(@NotNull @Valid @ValidTO BCiChangedCarBrandITO aChangedCarBrandITO);

	/**
	 * Delete car brand.
	 *
	 * @param aCarBrandId the car brand id
	 * @param aChangeTimestamp the change timestamp
	 */
	void deleteCarBrand(@NotNull BCcDataId aCarBrandId, @NotNull Long aChangeTimestamp);

	/**
	 * Gets external car brand data
	 *
	 * @param aCarBrandId car brand id
	 * @param aMarketId market id
	 * @return external car brand data
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiExternalCarBrandDataOTO getExternalCarBrandData(@NotNull BCcDataId aCarBrandId, @NotNull BCcDataId aMarketId);

	/**
	 * @param aExternalCarBrandDataITO input data
	 */
	void modifyExternalCarBrandData(@NotNull @Valid @ValidTO BCiExternalCarBrandDataITO aExternalCarBrandDataITO);

	/**
	 * Gets available car brand list.
	 *
	 * @param aMarketId the market id
	 * @param aYear the year
	 * @return the available car brand list
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, String>> getAvailableCarBrandList(@NotNull BCcDataId aMarketId, @NotNull Integer aYear);

	/**
	 * Gets available car brand configuration year list.
	 *
	 * @param aMarketId the market id
	 * @return the available car brand configuration year list
	 */
	@NotNull
	@Valid
	List<Integer> getAvailableCarBrandConfigurationYearList(@NotNull BCcDataId aMarketId);

	/**
	 * @return available market list
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, String>> getAvailableMarketList();

}
