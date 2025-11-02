package com.bcpraha.prj.hdsm.bl.facade.vbmonitor;

import java.math.BigDecimal;
import java.util.Date;

import com.bcpraha.prj.hdsm.bl.common.param.BCiCommonTestParameter;

/**
 * <p>
 * Title: {@link BCiVbMonitorGetVbMonitorDataTestParameter}
 * </p>
 * <p>
 * Description: VB monitor get vb Monitor data test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 8/21/2019 8:27 AM
 */
public interface BCiVbMonitorGetVbMonitorDataTestParameter extends BCiCommonTestParameter {

	/**
	 * @return expected sicherheitsstufe status
	 */
	Boolean getExpectedSicherheitsstufeStatus();

	/**
	 * @return Date to be tested
	 */
	Date getDateToBeTested();

	/**
	 * @return Expected columng index
	 */
	Integer getExpectedColumnIndex();

	/**
	 * @return expected row index
	 */
	Integer getExpectedRowIndex();

	/**
	 * @return expected bonus
	 */
	BigDecimal getExpectedBonus();

	/**
	 * @return Expected JVZ Vorschlag
	 */
	Integer getJvzVorschlag();

	/**
	 * @return Expected JVZ Vereinbart
	 */
	Integer getJvzVereinbart();

	/**
	 * @return Expected VB monitor periods count
	 */
	int getVbMonitorPeriodsCount();

	/**
	 * @return Current period index
	 */
	Integer getCurrentPeriodIndex();

	/**
	 * @return Expected Steigern auf count
	 */
	int getExpectedSteigernAufCount();

	/**
	 * @return the vbMonitorRequestTestParameter
	 */
	BCiVbMonitorRequestTestParameter getVbMonitorRequestTestParameter();
}
