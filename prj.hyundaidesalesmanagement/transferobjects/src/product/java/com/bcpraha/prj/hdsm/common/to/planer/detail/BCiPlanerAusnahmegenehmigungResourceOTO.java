package com.bcpraha.prj.hdsm.common.to.planer.detail;

import java.util.Date;

import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.common.scheduler.BCiResourceOTO;

/**
 * <p>
 * Title: {@link BCiPlanerAusnahmegenehmigungResourceOTO}
 * </p>
 * <p>
 * Description: Special type of {@link BCiResourceOTO} which is used for Ausnahmegenehmigung in LW planer Uebersicht sub tab.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Stefan Felber
 * @date 12.02 16:08:19
 */
@PlTO
public interface BCiPlanerAusnahmegenehmigungResourceOTO extends BCiPlanerResourceOTO {

	/**
	 * @return Unique identification of Ausnahmegenehmigung
	 */
	Long getIdAusnahmegenehmigung();

	/**
	 * @return Benutzer name which is responsible for Ausnahmegenehmigung
	 */
	String getBenutzerName();

	/**
	 * @return date when Ausnahmegenehmigung was executed
	 */
	Date getDate();

}
