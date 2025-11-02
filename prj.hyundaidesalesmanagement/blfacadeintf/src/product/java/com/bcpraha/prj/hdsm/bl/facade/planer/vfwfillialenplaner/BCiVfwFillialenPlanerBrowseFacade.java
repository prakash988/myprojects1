package com.bcpraha.prj.hdsm.bl.facade.planer.vfwfillialenplaner;

import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import org.springframework.transaction.annotation.Transactional;

import com.bcpraha.common.common.datamng.annotation.ValidTO;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.prj.hdsm.bl.common.grid.BCnVfwFillialenPlanerGridViewType;
import com.bcpraha.prj.hdsm.bl.facade.common.BCiAbstractBrowseFacade;
import com.bcpraha.prj.hdsm.common.to.planer.vfwfillialenplaner.browse.BCiVfwFillialenPlanerBrowseViewOTO;

/**
 * <p>
 * Title: {@link BCiVfwFillialenPlanerBrowseFacade}
 * </p>
 * <p>
 * Description: Vfw Fillialen Planer Browse Facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author nishanth.valappil
 * @date 18-02-2022 16:47
 */
public interface BCiVfwFillialenPlanerBrowseFacade extends BCiAbstractBrowseFacade {

	/**
	 * Get browse view for Haendler
	 *
	 * @param aDataFilter Data filter
	 * @return browse view for Haendlers
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiVfwFillialenPlanerBrowseViewOTO getPlanerBrowseView(@Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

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
			@NotNull BCnVfwFillialenPlanerGridViewType aViewType,
			@NotNull @Valid @ValidTO BCiGridConfigurationOTO aGridConfiguration);

	/**
	 * @return list of years supported by the VFW-Report.
	 */
	@Transactional(readOnly = true)
	List<Integer> getSupportedJahreOfVfwReport();
}