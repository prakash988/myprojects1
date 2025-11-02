package com.bcpraha.prj.hdsm.common.to.planer.report;

import java.util.Date;
import java.util.List;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;

/**
 * <p>
 * Title: {@link BCiVfwPlanerReportOTO}
 * </p>
 * <p>
 * Description: VFW-Planer Report OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 9/23/2019 1:45 PM
 */
public interface BCiVfwPlanerReportOTO extends BCiOutputDataObject {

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