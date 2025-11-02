package com.bcpraha.prj.psafs.bl.facade.protocol.scoring;

import java.math.BigDecimal;
import java.text.ParseException;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;

import org.springframework.security.access.AccessDeniedException;
import org.testng.annotations.DataProvider;

import com.bcpraha.common.test.param.BCcExpectedExceptions;
import com.bcpraha.common.test.param.BCcTestParameterBag;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.filter.BCcFilterBinaryCondition;
import com.bcpraha.common.util.filter.BCnComparisonOperator;
import com.bcpraha.common.util.filter.BCsFilterUtils;
import com.bcpraha.prj.psafs.bl.common.BCsCommonConsts;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnScoringGroupPromoCodeSelectionType;
import com.bcpraha.prj.psafs.bl.common.system.BCsTestUserHelper;
import com.bcpraha.prj.psafs.bl.facade.common.BCsFacadeTestUtils;

/**
 * <p>
 * Title: {@link BCsScoringGroupFacadeTestParameterProvider}
 * </p>
 * <p>
 * Description: BCsScoringGroupFacadeTestParameterProvider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 13.07.2023 14:42
 */
public final class BCsScoringGroupFacadeTestParameterProvider {

	/**
	 * Constructs {@link BCsScoringGroupFacadeTestParameterProvider}}
	 */
	public BCsScoringGroupFacadeTestParameterProvider() {
	}

	/**
	 * Gets test data provider
	 *
	 * @return test data provider
	 */
	@DataProvider(name = "dataProvider")
	public static Iterator<Object[]> dataProvider() {

		BCcTestParameterBag parameterBag = new BCcTestParameterBag();

		BCcFilterBinaryCondition<BigDecimal> condition = BCsFilterUtils.createCondition(
				"scoring_level_2",
				BCnComparisonOperator.EQUALS, BigDecimal.valueOf(10.0));
		Calendar fixedDate = Calendar.getInstance();
		fixedDate.set(2024, Calendar.SEPTEMBER, 8);

		Date validSince;
		Date validUntil;
		Date validUntil2;
		try {
			validSince = BCsCommonUtils.normalizeValidSince(BCsDateTimeUtils.parseDateStringInDefaultFormat("2024-10-01"));
			validUntil = BCsCommonUtils.normalizeValidUntil(BCsDateTimeUtils.parseDateStringInDefaultFormat("2024-12-31"));
			validUntil2 = BCsCommonUtils.normalizeValidUntil(BCsDateTimeUtils.parseDateStringInDefaultFormat("2024-10-31"));
		}
		catch (ParseException ex) {
			throw new IllegalStateException(ex);
		}

		Date todayValidSince = BCsCommonUtils.normalizeValidSince(BCsDateTimeUtils.createCurrentDate());

		//[0]
		parameterBag.add(new BCcScoringGroupFacadeTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				new BCcScoringGroupTestParameter(
						BCsFacadeTestUtils.createScoringGroupId(1L),
						BCsFacadeTestUtils.createMarketId(2L),
						BCsFacadeTestUtils.createMandantId(1L),
						null,
						null,
						null,
						true,
						null,
						BCnScoringGroupPromoCodeSelectionType.AUTOMATIC,
						null,
						Arrays.asList(BCsFacadeTestUtils.createProtocolTypeId(5005L), BCsFacadeTestUtils.createProtocolTypeId(5006L)),
						Collections.singletonList(BCsFacadeTestUtils.createProtocolBaseConditionId(515L)),
						1,
						false,
						null,
						null,
						null,
						1,
						BCsCommonConsts.IS_SCORING_TOOL_ENABLED
								? new BCcScoringGroupExpectedExceptions(null)
								: new BCcScoringGroupExpectedExceptions(AccessDeniedException.class)),
				new BCcScoringGroupCarModelTestParameter(
						BCsFacadeTestUtils.createScoringGroupId(1L),
						condition,
						4,
						fixedDate.getTime(),
						BCsCommonConsts.IS_SCORING_TOOL_ENABLED ? new BCcExpectedExceptions(null)
								: new BCcExpectedExceptions(AccessDeniedException.class))));

		//[1]
		parameterBag.add(new BCcScoringGroupFacadeTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				new BCcScoringGroupTestParameter(
						BCsFacadeTestUtils.createScoringGroupId(1L),
						BCsFacadeTestUtils.createMarketId(2L),
						BCsFacadeTestUtils.createMandantId(1L),
						null,
						null,
						null,
						false,
						null,
						BCnScoringGroupPromoCodeSelectionType.MANUAL,
						null,
						Collections.singletonList(BCsFacadeTestUtils.createProtocolTypeId(5005L)),
						Collections.singletonList(BCsFacadeTestUtils.createProtocolBaseConditionId(517L)),
						1,
						false,
						null,
						null,
						null,
						2,
						BCsCommonConsts.IS_SCORING_TOOL_ENABLED
								? new BCcScoringGroupExpectedExceptions(null)
								: new BCcScoringGroupExpectedExceptions(AccessDeniedException.class)),
				new BCcScoringGroupCarModelTestParameter(
						BCsFacadeTestUtils.createScoringGroupId(1L),
						condition,
						4,
						fixedDate.getTime(),
						BCsCommonConsts.IS_SCORING_TOOL_ENABLED ? new BCcExpectedExceptions(null)
								: new BCcExpectedExceptions(AccessDeniedException.class))));

		//[2]
		parameterBag.add(new BCcScoringGroupFacadeTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				new BCcScoringGroupTestParameter(
						BCsFacadeTestUtils.createScoringGroupId(1L),
						BCsFacadeTestUtils.createMarketId(2L),
						BCsFacadeTestUtils.createMandantId(1L),
						null,
						null,
						null,
						false,
						null,
						BCnScoringGroupPromoCodeSelectionType.MANUAL,
						null,
						Collections.emptyList(),
						Collections.singletonList(BCsFacadeTestUtils.createProtocolBaseConditionId(517L)),
						1,
						true,
						BCsFacadeTestUtils.createCarModelSetId(1101L),
						todayValidSince,
						validUntil,
						3,
						BCsCommonConsts.IS_SCORING_TOOL_ENABLED
								? new BCcScoringGroupExpectedExceptions(null)
								: new BCcScoringGroupExpectedExceptions(AccessDeniedException.class)),
				new BCcScoringGroupCarModelTestParameter(
						BCsFacadeTestUtils.createScoringGroupId(1L),
						condition,
						4,
						fixedDate.getTime(),
						BCsCommonConsts.IS_SCORING_TOOL_ENABLED ? new BCcExpectedExceptions(null)
								: new BCcExpectedExceptions(AccessDeniedException.class))));

		//[3]
		parameterBag.add(new BCcScoringGroupFacadeTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				new BCcScoringGroupTestParameter(
						BCsFacadeTestUtils.createScoringGroupId(1L),
						BCsFacadeTestUtils.createMarketId(2L),
						BCsFacadeTestUtils.createMandantId(1L),
						null,
						validSince,
						validUntil2,
						false,
						null,
						BCnScoringGroupPromoCodeSelectionType.MANUAL,
						null,
						Collections.emptyList(),
						Collections.singletonList(BCsFacadeTestUtils.createProtocolBaseConditionId(517L)),
						1,
						true,
						BCsFacadeTestUtils.createCarModelSetId(1101L),
						validSince,
						validUntil,
						3,
						BCsCommonConsts.IS_SCORING_TOOL_ENABLED
								? new BCcScoringGroupExpectedExceptions(null)
								: new BCcScoringGroupExpectedExceptions(AccessDeniedException.class)),
				new BCcScoringGroupCarModelTestParameter(
						BCsFacadeTestUtils.createScoringGroupId(1L),
						condition,
						4,
						fixedDate.getTime(),
						BCsCommonConsts.IS_SCORING_TOOL_ENABLED ? new BCcExpectedExceptions(null)
								: new BCcExpectedExceptions(AccessDeniedException.class))));

		//[4]
		parameterBag.add(new BCcScoringGroupFacadeTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				new BCcScoringGroupTestParameter(
						BCsFacadeTestUtils.createScoringGroupId(1L),
						BCsFacadeTestUtils.createMarketId(2L),
						BCsFacadeTestUtils.createMandantId(1L),
						null,
						validSince,
						validUntil2,
						true,
						null,
						BCnScoringGroupPromoCodeSelectionType.AUTOMATIC,
						null,
						Collections.emptyList(),
						Collections.singletonList(BCsFacadeTestUtils.createProtocolBaseConditionId(517L)),
						1,
						true,
						BCsFacadeTestUtils.createCarModelSetId(1101L),
						validSince,
						validUntil,
						3,
						BCsCommonConsts.IS_SCORING_TOOL_ENABLED
								? new BCcScoringGroupExpectedExceptions(null)
								: new BCcScoringGroupExpectedExceptions(AccessDeniedException.class)),
				new BCcScoringGroupCarModelTestParameter(
						BCsFacadeTestUtils.createScoringGroupId(1L),
						condition,
						4,
						fixedDate.getTime(),
						BCsCommonConsts.IS_SCORING_TOOL_ENABLED ? new BCcExpectedExceptions(null)
								: new BCcExpectedExceptions(AccessDeniedException.class))));

		//[5]
		parameterBag.add(new BCcScoringGroupFacadeTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				new BCcScoringGroupTestParameter(
						BCsFacadeTestUtils.createScoringGroupId(1L),
						BCsFacadeTestUtils.createMarketId(2L),
						BCsFacadeTestUtils.createMandantId(1L),
						null,
						validSince,
						validUntil2,
						true,
						null,
						BCnScoringGroupPromoCodeSelectionType.AUTOMATIC,
						null,
						Collections.singletonList(BCsFacadeTestUtils.createProtocolTypeId(5005L)),
						Collections.singletonList(BCsFacadeTestUtils.createProtocolBaseConditionId(517L)),
						1,
						true,
						BCsFacadeTestUtils.createCarModelSetId(1101L),
						validSince,
						validUntil2,
						2,
						BCsCommonConsts.IS_SCORING_TOOL_ENABLED
								? new BCcScoringGroupExpectedExceptions(null)
								: new BCcScoringGroupExpectedExceptions(AccessDeniedException.class)),
				new BCcScoringGroupCarModelTestParameter(
						BCsFacadeTestUtils.createScoringGroupId(1L),
						condition,
						4,
						fixedDate.getTime(),
						BCsCommonConsts.IS_SCORING_TOOL_ENABLED ? new BCcExpectedExceptions(null)
								: new BCcExpectedExceptions(AccessDeniedException.class))));

		return parameterBag.getData();
	}
}
