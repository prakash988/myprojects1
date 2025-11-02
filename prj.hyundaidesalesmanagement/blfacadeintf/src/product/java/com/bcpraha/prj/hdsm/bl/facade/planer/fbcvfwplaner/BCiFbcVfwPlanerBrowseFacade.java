package com.bcpraha.prj.hdsm.bl.facade.planer.fbcvfwplaner;

import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import org.springframework.transaction.annotation.Transactional;

import com.bcpraha.common.common.datamng.annotation.ValidTO;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.prj.hdsm.bl.common.grid.BCnFbcVfwPlanerGridViewType;
import com.bcpraha.prj.hdsm.bl.facade.common.BCiAbstractBrowseFacade;
import com.bcpraha.prj.hdsm.common.to.planer.fbcvfwplaner.browse.BCiFbcVfwPlanerBrowseViewOTO;

/**
 * <p>
 * Title: {@link BCiFbcVfwPlanerBrowseFacade}
 * </p>
 * <p>
 * Description: BCiFbcPlanerBrowseFacade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author tomas.vinkler
 * @date 14.10.2021
 */
public interface BCiFbcVfwPlanerBrowseFacade extends BCiAbstractBrowseFacade {

	/**
	 * Get browse view for Haendler
	 *
	 * @param aDataFilter Data filter
	 * @return browse view for Haendlers
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiFbcVfwPlanerBrowseViewOTO getPlanerBrowseView(@Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Modify Haendler grid configuration according to given view type.
	 *
	 * @param aViewType wave car model view type
	 * @param aGridConfiguration grid configuration to be modified
	 * @return modified grid configuration
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiGridConfigurationOTO modifyPlanerGridConfiguration(
			@NotNull BCnFbcVfwPlanerGridViewType aViewType,
			@NotNull @Valid @ValidTO BCiGridConfigurationOTO aGridConfiguration);

	/**
	 * @return list of years supported by the VFW-Report.
	 */
	@Transactional(readOnly = true)
	List<Integer> getSupportedJahreOfFbcReport();
}
