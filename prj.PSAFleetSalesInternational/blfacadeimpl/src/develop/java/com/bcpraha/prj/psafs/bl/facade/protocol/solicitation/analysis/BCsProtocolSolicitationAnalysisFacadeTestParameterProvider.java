package com.bcpraha.prj.psafs.bl.facade.protocol.solicitation.analysis;

import java.math.BigDecimal;
import java.text.ParseException;
import java.util.Date;
import java.util.Iterator;

import org.springframework.security.access.AccessDeniedException;
import org.testng.annotations.DataProvider;

import com.bcpraha.common.test.param.BCcTestParameterBag;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.exception.BCxLocalizableException;
import com.bcpraha.prj.psafs.bl.common.BCsCommonConsts;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.system.BCsTestUserHelper;
import com.bcpraha.prj.psafs.bl.facade.common.BCsFacadeTestUtils;

/**
 * <p>
 * Title: {@link BCsProtocolSolicitationAnalysisFacadeTestParameterProvider}
 * </p>
 * <p>
 * Description: Protocol solicitation analysis facade test parameter provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 14.11.2023 11:18
 */
public class BCsProtocolSolicitationAnalysisFacadeTestParameterProvider {
	/**
	 * Constructs {@link BCsProtocolSolicitationAnalysisFacadeTestParameterProvider}}
	 */
	public BCsProtocolSolicitationAnalysisFacadeTestParameterProvider() {
	}

	/**
	 * Gets test data provider
	 *
	 * @return test data provider
	 */
	@DataProvider(name = "dataProvider")
	public static Iterator<Object[]> dataProvider() {

		BCcTestParameterBag parameterBag = new BCcTestParameterBag();

		Date validSince;
		Date validUntil;
		try {
			validSince = BCsCommonUtils.normalizeValidSince(BCsDateTimeUtils.createCurrentDate(), 1);
			validUntil = BCsDateTimeUtils.parseDateStringInDefaultFormat("2024-12-31");
		}
		catch (ParseException ex) {
			throw new IllegalStateException(ex);
		}

		// [0]
		parameterBag.add(new BCcProtocolSolicitationAnalysisFacadeTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				new BCcProtocolSolicitationAnalysisTestParameter(
						BCsFacadeTestUtils.createMarketId(2L),
						BCsFacadeTestUtils.createMandantId(1L),
						BCsFacadeTestUtils.createScoringGroupId(1L),
						null,
						4,
						BCsCommonConsts.IS_SCORING_TOOL_ENABLED
								? new BCcProtocolSolicitationAnalysisExpectedExceptions(null)
								: new BCcProtocolSolicitationAnalysisExpectedExceptions(
										AccessDeniedException.class)),
				new BCcScoringGroupChangeRequestTestParameter(
						BCsFacadeTestUtils.createMarketId(2L),
						BCsFacadeTestUtils.createMandantId(1L),
						BCsFacadeTestUtils.createScoringGroupId(1L),
						BCsFacadeTestUtils.createCarModelSetId(1L),
						BCsFacadeTestUtils.createScoringGroupProtocolTypeId(11L),
						1,
						BCsFacadeTestUtils.createCarModelId(10101L),
						new BigDecimal(10),
						validSince,
						validUntil,
						BCsCommonConsts.IS_SCORING_GROUP_CHANGE_REQUEST_ENABLED
								? new BCcScoringGroupChangeRequestExpectedExceptions(
								null,
								null,
								BCxLocalizableException.class,
								null,
								null)
								: new BCcScoringGroupChangeRequestExpectedExceptions(AccessDeniedException.class))));
		// [1]
		parameterBag.add(new BCcProtocolSolicitationAnalysisFacadeTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				new BCcProtocolSolicitationAnalysisTestParameter(
						BCsFacadeTestUtils.createMarketId(2L),
						BCsFacadeTestUtils.createMandantId(1L),
						BCsFacadeTestUtils.createScoringGroupId(1L),
						null,
						4,
						BCsCommonConsts.IS_SCORING_TOOL_ENABLED
								? new BCcProtocolSolicitationAnalysisExpectedExceptions(null)
								: new BCcProtocolSolicitationAnalysisExpectedExceptions(
										AccessDeniedException.class)),
				new BCcScoringGroupChangeRequestTestParameter(
						BCsFacadeTestUtils.createMarketId(2L),
						BCsFacadeTestUtils.createMandantId(1L),
						BCsFacadeTestUtils.createScoringGroupId(1L),
						null,
						BCsFacadeTestUtils.createScoringGroupProtocolTypeId(11L),
						1,
						BCsFacadeTestUtils.createCarModelId(11503L),
						new BigDecimal(10),
						validSince,
						validUntil,
						BCsCommonConsts.IS_SCORING_GROUP_CHANGE_REQUEST_ENABLED
								? new BCcScoringGroupChangeRequestExpectedExceptions(null)
								: new BCcScoringGroupChangeRequestExpectedExceptions(AccessDeniedException.class))));

		return parameterBag.getData();
	}
}
