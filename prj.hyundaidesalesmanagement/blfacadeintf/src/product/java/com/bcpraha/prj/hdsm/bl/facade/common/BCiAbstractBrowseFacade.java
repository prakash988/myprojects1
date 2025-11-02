package com.bcpraha.prj.hdsm.bl.facade.common;

import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import com.bcpraha.common.common.datamng.annotation.ValidTO;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.prj.hdsm.bl.common.grid.BCnVfwPlanerGridViewType;
import com.bcpraha.prj.hdsm.common.to.planer.vfwplaner.browse.BCiVfwPlanerBrowseViewOTO;

/**
 * <p>
 * Title: {@link BCiAbstractBrowseFacade}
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
 * @date 02.05.2020 0:14
 */
@Validated
public interface BCiAbstractBrowseFacade {

	/**
	 * Get export from planer grid
	 *
	 * @param aFilter data filter
	 * @return process identifier.
	 */
	@NotNull
	String getPlanerBrowseExportAsyncProcess(@Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * @return list of years supported by the Jahresreport.
	 */
	@Transactional(readOnly = true)
	List<Integer> getSupportedJahreOfJahresreport();

}
