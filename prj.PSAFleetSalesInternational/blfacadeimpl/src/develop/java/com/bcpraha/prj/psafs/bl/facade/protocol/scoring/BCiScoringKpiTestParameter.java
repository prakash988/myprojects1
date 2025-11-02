package com.bcpraha.prj.psafs.bl.facade.protocol.scoring;

import java.math.BigDecimal;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.param.BCiExpectedExceptionsProvider;

/**
 * <p>
 * Title: {@link BCiScoringKpiTestParameter}
 * </p>
 * <p>
 * Description: ScoringKpiTestParameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Prakash Gangappa
 * @date 17-08-2023 15:24
 */
public interface BCiScoringKpiTestParameter extends BCiExpectedExceptionsProvider<BCiScoringKpiExpectedExceptions> {

	/**
	 * @return ScoringKpi Id
	 */
	BCcDataId getScoringKpiId();

	/**
	 * @return ScoringKpiValue Id
	 */
	BCcDataId getScoringKpiValueId();

	/**
	 * @return market id
	 */
	BCcDataId getMarketId();

	/**
	 * @return ScoringKpiType
	 */
	String getScoringKpiType();

	/**
	 * @return expected number of found ScoringKpi
	 */
	int getExpectedScoringKpiCount();

	/**
	 * @return volumnFrom
	 */
	int getVolumeFrom();

	/**
	 * @return points
	 */
	BigDecimal getPoints();

}
