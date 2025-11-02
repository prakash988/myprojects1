package com.bcpraha.prj.hdsm.common.to.vbmonitor;

import java.util.List;

import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiVbMonitorPeriodOTO}
 * </p>
 * <p>
 * Description: Oto represent a periode
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 8/16/2019 10:29 AM
 */
@PlTO
public interface BCiVbMonitorPeriodOTO extends BCiVbMonitorZieleErreichungOTO {

	/**
	 * @return id of vb period
	 */
	Long getId();

	/**
	 * @return kurzname
	 */
	String getKurzname();

	/**
	 * @return column index in Erreichung Stufe for specific period
	 */
	Integer getColumnIndexToSelect();

	/**
	 * @return information if period is aktiv
	 */
	boolean getIstAktiv();

	/**
	 * @return list of forecast for the current period only. Periods in the past does not have forecast.
	 */
	List<BCiVbMonitorZieleErreichungOTO> getSteigernAufList();

}
