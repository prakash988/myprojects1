package com.bcpraha.prj.hdsm.common.to.planer.report;

import java.util.Date;
import java.util.List;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;

/**
 * <p>
 * Title: {@link BCiFbcVfwPlanerReportOTO}
 * </p>
 * <p>
 * Description: FBC-Planer Report OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author tomas.vinkler
 * @date 14/10/2021
 */
public interface BCiFbcVfwPlanerReportOTO extends BCiOutputDataObject {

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