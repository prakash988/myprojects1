package com.bcpraha.prj.hdsm.common.to.planer.report;

import java.util.Date;
import java.util.List;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;

/**
 * <p>
 * Title: {@link BCiPlanerReportOTO}
 * </p>
 * <p>
 * Description: BCiPlanerReportOTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author tomas.vinkler
 * @date 6/16/2020 9:06 AM
 */
public interface BCiPlanerReportOTO extends BCiOutputDataObject {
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
