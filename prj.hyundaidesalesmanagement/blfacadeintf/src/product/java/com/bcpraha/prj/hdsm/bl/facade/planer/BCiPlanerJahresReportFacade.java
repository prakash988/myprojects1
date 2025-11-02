package com.bcpraha.prj.hdsm.bl.facade.planer;

import javax.validation.constraints.NotNull;

import org.springframework.validation.annotation.Validated;

/**
 * <p>
 * Title: {@link BCiPlanerJahresReportFacade}
 * </p>
 * <p>
 * Description: BCiPlanerJahresReportFacade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author tomas.vinkler
 * @date 5/29/2020 12:57 PM
 */
@Validated
public interface BCiPlanerJahresReportFacade {
	/**
	 * Recalculate PlanerJahresreport asynchronously in a new main thread
	 *
	 * @param aJahr Jahr for which data should be recalculated
	 * @return ID of the asynchronous process (the client can use)
	 */
	@NotNull
	String createJahresPlanerReportAsync(@NotNull Integer aJahr);

	/**
	 * Recalculate PlanerJahresreport synchronously in the current thread
	 *
	 * @param aJahr Jahr for which data should be recalculated
	 * @return ID of document
	 */
	@NotNull
	Long createJahresPlanerReportSync(@NotNull Integer aJahr);
}
