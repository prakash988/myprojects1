package com.bcpraha.prj.hdsm.common.to.planer.report;

import java.util.Date;
import java.util.List;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;

/**
 * <p>
 * Title: {@link BCiLwPlanerReportOTO}
 * </p>
 * <p>
 * Description: LW-Planer report OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 8/21/2019 4:29 PM
 */
public interface BCiLwPlanerReportOTO extends BCiOutputDataObject  {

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
