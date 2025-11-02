package com.bcpraha.prj.hdsm.bl.facade.vbmonitor;

import java.math.BigDecimal;
import java.util.Date;

import com.bcpraha.prj.hdsm.bl.common.param.BCcCommonTestParameter;
import com.bcpraha.prj.hdsm.bl.common.system.BCiBenutzerTestParameter;

/**
 * <p>
 * Title: {@link BCcVbMonitorGetVbMonitorDataTestParameter}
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
public class BCcVbMonitorGetVbMonitorDataTestParameter extends BCcCommonTestParameter implements BCiVbMonitorGetVbMonitorDataTestParameter {

	/**
	 * Vb monitor request test parameter
	 */
	private final BCiVbMonitorRequestTestParameter vbMonitorRequestTestParameter;

	/**
	 * Sicherheitsstufe status
	 */
	private final boolean sicherheitsstufeStatus;

	/**
	 * Date to be tested
	 */
	private final Date dateToBeTested;

	/**
	 * Expected column index
	 */
	private final Integer expectedColumnIndex;

	/**
	 * Expected row index
	 */
	private final Integer expectedRowIndex;

	/**
	 * Expected periods count
	 */
	private final Integer expectedPeriodsCount;

	/**
	 * Expected bonus
	 */
	private final BigDecimal expectedBonus;

	/**
	 * Expected JVZ vereinbart
	 */
	private final Integer expectedJvzVereinbart;

	/**
	 * Expected JVZ vorschlag
	 */
	private final Integer expectedJvzVorschlag;

	/**
	 * Current period index
	 */
	private final Integer currentPeriodIndex;

	/**
	 * Expected steigern auf count
	 */
	private final int expectedSteigernAufCount;

	/**
	 * Constructs {@link BCcCommonTestParameter}
	 *
	 * @param aUserTestParameter user test parameter
	 * @param aVbMonitorRequestTestParameter VB monitor request test parameter
	 * @param aSicherheitsstufeStatus Sicherheitsstufe status
	 * @param aDateToBeTested date to be tested
	 * @param aExpectedColumnIndex expected colum nindex
	 * @param aExpectedRowIndex expected row index
	 * @param aExpectedPeriodsCount expected periods count
	 * @param aExpectedBonus expected bonus
	 * @param aExpectedJvzVereinbart expected jvz vereinbart
	 * @param aExpectedJvzVorschlag expected jvz vorschlag
	 * @param aCurrentPeriodIndex current period index
	 * @param aExpectedSteigernAufCount expected steigern auf count
	 */
	public BCcVbMonitorGetVbMonitorDataTestParameter(
			BCiBenutzerTestParameter aUserTestParameter,
			BCiVbMonitorRequestTestParameter aVbMonitorRequestTestParameter,
			boolean aSicherheitsstufeStatus,
			Date aDateToBeTested,
			Integer aExpectedColumnIndex,
			Integer aExpectedRowIndex,
			Integer aExpectedPeriodsCount,
			BigDecimal aExpectedBonus,
			Integer aExpectedJvzVereinbart,
			Integer aExpectedJvzVorschlag,
			Integer aCurrentPeriodIndex,
			int aExpectedSteigernAufCount) {
		super(aUserTestParameter);
		vbMonitorRequestTestParameter = aVbMonitorRequestTestParameter;
		sicherheitsstufeStatus = aSicherheitsstufeStatus;
		dateToBeTested = aDateToBeTested;
		expectedColumnIndex = aExpectedColumnIndex;
		expectedRowIndex = aExpectedRowIndex;
		expectedPeriodsCount = aExpectedPeriodsCount;
		expectedBonus = aExpectedBonus;
		expectedJvzVereinbart = aExpectedJvzVereinbart;
		expectedJvzVorschlag = aExpectedJvzVorschlag;
		currentPeriodIndex = aCurrentPeriodIndex;
		expectedSteigernAufCount = aExpectedSteigernAufCount;
	}

	/**
	 * @return expected sicherheitsstufe status
	 */
	@Override
	public Boolean getExpectedSicherheitsstufeStatus() {
		return sicherheitsstufeStatus;
	}

	/**
	 * @return Date to be tested
	 */
	@Override
	public Date getDateToBeTested() {
		return dateToBeTested;
	}

	/**
	 * @return Expected columng index
	 */
	@Override
	public Integer getExpectedColumnIndex() {
		return expectedColumnIndex;
	}

	/**
	 * @return expected row index
	 */
	@Override
	public Integer getExpectedRowIndex() {
		return expectedRowIndex;
	}

	/**
	 * @return expected bonus
	 */
	@Override
	public BigDecimal getExpectedBonus() {
		return expectedBonus;
	}

	/**
	 * @return Expected JVZ Vorschlag
	 */
	@Override
	public Integer getJvzVorschlag() {
		return expectedJvzVorschlag;
	}

	/**
	 * @return Expected JVZ Vereinbart
	 */
	@Override
	public Integer getJvzVereinbart() {
		return expectedJvzVereinbart;
	}

	/**
	 * @return Expected VB monitor periods count
	 */
	@Override
	public int getVbMonitorPeriodsCount() {
		return expectedPeriodsCount;
	}

	/**
	 * Current period index
	 */
	@Override
	public Integer getCurrentPeriodIndex() {
		return currentPeriodIndex;
	}

	/**
	 * @return Expected Steigern auf count
	 */
	@Override
	public int getExpectedSteigernAufCount() {
		return expectedSteigernAufCount;
	}

	/**
	 * @return the vbMonitorRequestTestParameter
	 */
	@Override
	public BCiVbMonitorRequestTestParameter getVbMonitorRequestTestParameter() {
		return vbMonitorRequestTestParameter;
	}
}
