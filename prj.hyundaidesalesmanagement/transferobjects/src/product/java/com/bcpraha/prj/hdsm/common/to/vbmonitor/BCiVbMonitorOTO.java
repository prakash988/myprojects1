package com.bcpraha.prj.hdsm.common.to.vbmonitor;

import java.util.List;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiVbMonitorOTO}
 * </p>
 * <p>
 * Description: VB Monitor Data main OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Stefan Felber
 * @date 13.08 12:40:55
 */
@PlTO
public interface BCiVbMonitorOTO extends BCiOutputDataObject {

	/**
	 * @return JVZ Vorschlag
	 */
	Integer getJvzVorschlag();

	/**
	 * @return JVZ Vereinbart
	 */
	Integer getJvzVereinbart();

	/**
	 * @return Sicherheitsstufe status
	 */
	Boolean getSicherheitsstufeStatus();

	/**
	 * @return Get VB monitor JVZ stufe
	 */
	BCiVbMonitorJvzStufeOTO getVbMonitorJvzStufe();

	/**
	 * @return Get VB monitor ErreichungStufe
	 */
	BCiVbMonitorErreichungStufeOTO getVbMonitorErreichungStufe();

	/**
	 * @return row index to table of JVZ Stufe. This row represents Haendler Stufe.
	 */
	Integer getRowIndexToSelect();

	//////////////////////////////////////////////////////////////////////////////
	// Data for Periods/Quartals
	//////////////////////////////////////////////////////////////////////////////

	/**
	 * @return VB monitor periode list
	 */
	List<BCiVbMonitorPeriodOTO> getVbMonitorPeriods();


}
