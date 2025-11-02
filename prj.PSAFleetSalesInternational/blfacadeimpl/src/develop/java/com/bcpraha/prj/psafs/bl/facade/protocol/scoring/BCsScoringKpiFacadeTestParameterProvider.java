package com.bcpraha.prj.psafs.bl.facade.protocol.scoring;

import java.math.BigDecimal;
import java.nio.file.AccessDeniedException;
import java.util.Iterator;

import org.testng.annotations.DataProvider;

import com.bcpraha.common.test.param.BCcTestParameterBag;
import com.bcpraha.prj.psafs.bl.common.BCsCommonConsts;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnScoringKpiType;
import com.bcpraha.prj.psafs.bl.common.system.BCsTestUserHelper;
import com.bcpraha.prj.psafs.bl.facade.common.BCsFacadeTestUtils;

/**
 * <p>
 * Title: {@link BCsScoringKpiFacadeTestParameterProvider}
 * </p>
 * <p>
 * Description: ScoringKpi Facade Test ParameterProvider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Prakash Gangappa
 * @date 17-08-2023 15:06
 */
public class BCsScoringKpiFacadeTestParameterProvider {

	/**
	 * @return data provider
	 */
	@DataProvider(name = "dataProvider")
	public static Iterator<Object[]> dataProvider() {

		BCcTestParameterBag parameterBag = new BCcTestParameterBag();

		parameterBag.add(new BCcScoringKpiFacadeTestParameter(BCsTestUserHelper.SUPERVISOR_GERMANY, new BCcScoringKpiTestParameter(
				BCsFacadeTestUtils.createScoringKpiId(1L),
				BCsFacadeTestUtils.createScoringKpiValueId(111L),
				BCsFacadeTestUtils.createMarketId(2L),
				BCnScoringKpiType.CAR_POOL.getItemCode(),
				4,
				10, BigDecimal.valueOf(50, 2),
				BCsCommonConsts.IS_SCORING_TOOL_ENABLED ? new BCcScoringKpiExpectedExceptions(null):	new BCcScoringKpiExpectedExceptions(AccessDeniedException.class)
		)));

		parameterBag.add(new BCcScoringKpiFacadeTestParameter(BCsTestUserHelper.SUPERVISOR_GERMANY, new BCcScoringKpiTestParameter(
				BCsFacadeTestUtils.createScoringKpiId(2L),
				BCsFacadeTestUtils.createScoringKpiValueId(221L),
				BCsFacadeTestUtils.createMarketId(2L),
				BCnScoringKpiType.POTENTIAL_VOLUME.getItemCode(),
				4,
				221,
				BigDecimal.valueOf(50, 2),
				BCsCommonConsts.IS_SCORING_TOOL_ENABLED ? new BCcScoringKpiExpectedExceptions(null) :
						new BCcScoringKpiExpectedExceptions(AccessDeniedException.class))));

		return parameterBag.getData();
	}

}
