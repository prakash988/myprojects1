package com.bcpraha.prj.hdsm.common.to.planer.report;

import java.util.Date;
import java.util.List;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;

/**
 * <p>
 * Title: {@link BCiPlanerJahresReportOTO}
 * </p>
 * <p>
 * Description: BCiPlanerJahresReportOTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author tomas.vinkler
 * @date 5/29/2020 4:47 PM
 */
public interface BCiPlanerJahresReportOTO extends BCiOutputDataObject {

	Integer getJahr();
	/**
	 * @return date when the report was evaluated in format 31.07.2020 14:08:59
	 */
	Date getReportErstelltAm();

	/**
	 * @return date that are the KPI-Ziele from in format 31.07.2020 14:08:59
	 */
	Date getDatenstand();

	/**
	 * @return list of report itmes
	 */
	List<BCiPlanerJahresReportItemOTO> getReportItems();
}
