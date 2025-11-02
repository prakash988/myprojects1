package com.bcpraha.prj.hdsm.common.to.planer.report;

import java.util.Date;
import java.util.List;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;

/**
 * <p>
 * Title: {@link BCiVfwFillialenPlanerReportOTO}
 * </p>
 * <p>
 * Description: Vfw Fillialen Planer Report data
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author nishanth.valappil
 * @date 18-02-2022 17:08
 */
public interface BCiVfwFillialenPlanerReportOTO extends BCiOutputDataObject {

	/**
	 * @return Jahr for which is LW-Report calculated
	 */
	int getJahr();

	/**
	 * @return Report erstellt datum
	 */
	Date getReportErstellt();

	/**
	 * @return Datenstand
	 */
	Date getDatenstand();

	/**
	 * @return date for which was calculation executed
	 */
	Date getCalculationDate();

	/**
	 * @return List of haendler for specific report
	 */
	List<BCiReportHaendlerOTO> getReportHaendlerList();

}
