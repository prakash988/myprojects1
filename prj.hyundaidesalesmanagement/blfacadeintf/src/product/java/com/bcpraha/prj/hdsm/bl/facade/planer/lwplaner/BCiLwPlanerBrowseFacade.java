package com.bcpraha.prj.hdsm.bl.facade.planer.lwplaner;

import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import com.bcpraha.common.common.datamng.annotation.ValidTO;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.prj.hdsm.bl.common.grid.BCnLwPlanerGridViewType;
import com.bcpraha.prj.hdsm.bl.facade.common.BCiAbstractBrowseFacade;
import com.bcpraha.prj.hdsm.common.to.planer.lwplaner.browse.BCiLwPlanerBrowseViewOTO;

/**
 * <p>
 * Title: {@link BCiLwPlanerBrowseFacade}
 * </p>
 * <p>
 * Description: TODO: Add description
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author ladislav.nagy
 * @date 01.05.2020 23:32
 */
@Validated
public interface BCiLwPlanerBrowseFacade extends BCiAbstractBrowseFacade {

	/**
	 * Get browse view for Haendler
	 *
	 * @param aDataFilter Data filter
	 * @return browse view for Haendlers
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiLwPlanerBrowseViewOTO getPlanerBrowseView(@Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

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
			@NotNull BCnLwPlanerGridViewType aViewType,
			@NotNull @Valid @ValidTO BCiGridConfigurationOTO aGridConfiguration);

	/**
	 * @return list of years supported by the LW-Report. < 2023
	 */
	@Transactional(readOnly = true)
	List<Integer> getLwSupportedJahre();

	/**
	 * @return list of years supported by the LW(ASF)-Report. > 2022
	 */
	@Transactional(readOnly = true)
	List<Integer> getAsfSupportedJahre();
}
