package com.bcpraha.prj.hdsm.bl.facade.planer.lwplaner;

import javax.validation.constraints.NotNull;

import com.bcpraha.prj.hdsm.bl.facade.planer.BCiAbstractPlanerFacade;

/**
 * <p>
 * Title: {@link BCiAbstractLwPlanerFacade}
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
 * @date 02.05.2020 1:27
 */
public interface BCiAbstractLwPlanerFacade extends BCiAbstractPlanerFacade {

	/**
	 * Recalculate LW-Planer report in main thread
	 *
	 * @param aJahr Jahr for which data should be recalculated
	 * @return ID of document
	 */
	@NotNull
	Long createLwPlanerReportSync(@NotNull Integer aJahr);

	/**
	 * Recalculate LW-Planer report data in async task
	 *
	 * @param aJahr Jahr for which data should be recalculated
	 * @return ID of async process
	 */
	@NotNull
	String createLwPlanerReportAsync(@NotNull Integer aJahr);

}
