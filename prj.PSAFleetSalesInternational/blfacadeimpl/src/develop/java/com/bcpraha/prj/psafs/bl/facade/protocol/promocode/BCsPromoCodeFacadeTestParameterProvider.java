package com.bcpraha.prj.psafs.bl.facade.protocol.promocode;

import java.text.ParseException;
import java.util.Date;
import java.util.Iterator;

import org.springframework.security.access.AccessDeniedException;
import org.testng.annotations.DataProvider;

import com.bcpraha.common.test.param.BCcExpectedExceptions;
import com.bcpraha.common.test.param.BCcTestParameterBag;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.exception.BCxValidationException;
import com.bcpraha.prj.psafs.bl.common.system.BCsTestUserHelper;
import com.bcpraha.prj.psafs.bl.facade.common.BCsFacadeTestUtils;

/**
 * <p>
 * Title: {@link BCsPromoCodeFacadeTestParameterProvider}
 * </p>
 * <p>
 * Description: promo code facade test parameter provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 8/26/2020 9:42 AM
 */
public final class BCsPromoCodeFacadeTestParameterProvider {

	/**
	 * Constructs {@link BCsPromoCodeFacadeTestParameterProvider}}
	 */
	public BCsPromoCodeFacadeTestParameterProvider() {
	}

	/**
	 * Gets test data provider
	 *
	 * @return test data provider
	 */
	@DataProvider(name = "dataProvider")
	public static Iterator<Object[]> dataProvider() {

		BCcTestParameterBag parameterBag = new BCcTestParameterBag();

		Date currentDate = BCsDateTimeUtils.createCurrentDate();

		Date validSinceForCreate;
		Date validUntilForCreate;
		Date validSinceForCreate2;
		Date validUntilForCreate2;
		Date validSinceForCreate3;
		Date validUntilForCreate3;
		Date validSinceForCreate4;
		Date validUntilForCreate4;
		Date validSinceForModify;
		Date validUntilForModify;
		Date validSinceForModify2;
		Date validUntilForModify2;
		Date validSinceForModify3;
		Date validUntilForModify3;
		try {
			validSinceForCreate = BCsDateTimeUtils.parseDateStringInDefaultFormat("2025-01-01");
			validUntilForCreate = BCsDateTimeUtils.parseDateStringInDefaultFormat("2025-01-02");
			validSinceForCreate2 = BCsDateTimeUtils.parseDateStringInDefaultFormat("2019-12-30");
			validUntilForCreate2 = BCsDateTimeUtils.parseDateStringInDefaultFormat("2019-12-31");
			validSinceForCreate3 = BCsDateTimeUtils.parseDateStringInDefaultFormat("2020-12-31");
			validUntilForCreate3 = BCsDateTimeUtils.parseDateStringInDefaultFormat("2021-01-01");
			validSinceForCreate4 = BCsDateTimeUtils.parseDateStringInDefaultFormat("2019-12-31");
			validUntilForCreate4 = BCsDateTimeUtils.parseDateStringInDefaultFormat("2020-01-01");
			validSinceForModify = BCsDateTimeUtils.parseDateStringInDefaultFormat("2020-01-01");
			validUntilForModify = BCsDateTimeUtils.parseDateStringInDefaultFormat("2024-12-31");
			validSinceForModify2 = BCsDateTimeUtils.parseDateStringInDefaultFormat("2020-01-02");
			validUntilForModify2 = BCsDateTimeUtils.parseDateStringInDefaultFormat("2021-06-30");
			validSinceForModify3 = BCsDateTimeUtils.parseDateStringInDefaultFormat("2020-01-01");
			validUntilForModify3 = BCsDateTimeUtils.parseDateStringInDefaultFormat("2021-06-29");
		}
		catch (ParseException ex) {
			throw new IllegalStateException(ex);
		}

		// [0]
		parameterBag.add(new BCcPromoCodeFacadeTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				new BCcPromoCodeGroupTestParameter(
						BCsFacadeTestUtils.createPromoCodeGroupId(1L),
						null,
						3,
						new BCcExpectedExceptions(
								null,
								null,
								null,
								null,
								null,
								AccessDeniedException.class)),
				new BCcPromoCodeTestParameter(
						BCsFacadeTestUtils.createMarketId(2L),
						BCsFacadeTestUtils.createMandantId(1L),
						BCsFacadeTestUtils.createPromoCodeId(101L),
						BCsFacadeTestUtils.createPromoCodeGroupId(1L),
						validSinceForCreate,
						validUntilForCreate,
						currentDate,
						currentDate,
						"AA",
						"promo code name",
						"a",
						null,
						10,
						new BCcPromoCodeExpectedExceptions(null))));

		// [1]
		parameterBag.add(new BCcPromoCodeFacadeTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				new BCcPromoCodeGroupTestParameter(
						BCsFacadeTestUtils.createPromoCodeGroupId(1L),
						null,
						3,
						new BCcExpectedExceptions(
								null,
								null,
								null,
								null,
								null,
								AccessDeniedException.class)),
				new BCcPromoCodeTestParameter(
						BCsFacadeTestUtils.createMarketId(2L),
						BCsFacadeTestUtils.createMandantId(2L),
						BCsFacadeTestUtils.createPromoCodeId(102L),
						BCsFacadeTestUtils.createPromoCodeGroupId(1L),
						validSinceForCreate2,
						validUntilForCreate2,
						currentDate,
						currentDate,
						"AA",
						"promo code name2",
						"a",
						null,
						10,
						new BCcPromoCodeExpectedExceptions(null))));

		// [2]
		parameterBag.add(new BCcPromoCodeFacadeTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				new BCcPromoCodeGroupTestParameter(
						BCsFacadeTestUtils.createPromoCodeGroupId(1L),
						null,
						3,
						new BCcExpectedExceptions(
								null,
								null,
								null,
								null,
								null,
								AccessDeniedException.class)),
				new BCcPromoCodeTestParameter(
						BCsFacadeTestUtils.createMarketId(2L),
						BCsFacadeTestUtils.createMandantId(1L),
						BCsFacadeTestUtils.createPromoCodeId(1001L),
						BCsFacadeTestUtils.createPromoCodeGroupId(1001L),
						validSinceForCreate3,
						validUntilForCreate3,
						validSinceForModify,
						validUntilForModify,
						"XA",
						"Promo code XA",
						"a",
						null,
						10,
						new BCcPromoCodeExpectedExceptions(
								null,
								null,
								null,
								BCxValidationException.class,
								null,
								AccessDeniedException.class,
								null))));

		// [3]
		parameterBag.add(new BCcPromoCodeFacadeTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				new BCcPromoCodeGroupTestParameter(
						BCsFacadeTestUtils.createPromoCodeGroupId(1L),
						null,
						3,
						new BCcExpectedExceptions(
								null,
								null,
								null,
								null,
								null,
								AccessDeniedException.class)),
				new BCcPromoCodeTestParameter(
						BCsFacadeTestUtils.createMarketId(2L),
						BCsFacadeTestUtils.createMandantId(1L),
						BCsFacadeTestUtils.createPromoCodeId(1002L),
						null,
						validSinceForCreate4,
						validUntilForCreate4,
						validSinceForModify2,
						validUntilForModify2,
						"XB",
						"Promo code XB",
						"b",
						null,
						10,
						new BCcPromoCodeExpectedExceptions(
								null,
								null,
								null,
								BCxValidationException.class,
								BCxValidationException.class,
								AccessDeniedException.class,
								null))));

		// [4]
		parameterBag.add(new BCcPromoCodeFacadeTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				new BCcPromoCodeGroupTestParameter(
						BCsFacadeTestUtils.createPromoCodeGroupId(1L),
						null,
						3,
						new BCcExpectedExceptions(
								null,
								null,
								null,
								null,
								null,
								AccessDeniedException.class)),
				new BCcPromoCodeTestParameter(
						BCsFacadeTestUtils.createMarketId(2L),
						BCsFacadeTestUtils.createMandantId(1L),
						BCsFacadeTestUtils.createPromoCodeId(1011L),
						BCsFacadeTestUtils.createPromoCodeGroupId(1011L),
						validSinceForCreate,
						validUntilForCreate,
						validSinceForModify3,
						validUntilForModify3,
						"YA",
						"Promo code YA",
						"a",
						null,
						10,
						new BCcPromoCodeExpectedExceptions(
								null,
								null,
								null,
								null,
								BCxValidationException.class,
								AccessDeniedException.class,
								null))));

		// [5]
		parameterBag.add(new BCcPromoCodeFacadeTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				new BCcPromoCodeGroupTestParameter(
						BCsFacadeTestUtils.createPromoCodeGroupId(1L),
						null,
						3,
						new BCcExpectedExceptions(
								null,
								null,
								null,
								null,
								null,
								AccessDeniedException.class)),
				new BCcPromoCodeTestParameter(
						BCsFacadeTestUtils.createMarketId(2L),
						BCsFacadeTestUtils.createMandantId(1L),
						BCsFacadeTestUtils.createPromoCodeId(1012L),
						null,
						validSinceForCreate,
						validUntilForCreate,
						validSinceForModify,
						validUntilForModify,
						"YB",
						"Promo code YB",
						"y",
						null,
						10,
						new BCcPromoCodeExpectedExceptions(
								null,
								null,
								null,
								null,
								null,
								AccessDeniedException.class,
								null))));

		// [6]
		parameterBag.add(new BCcPromoCodeFacadeTestParameter(
				BCsTestUserHelper.TAUBE_PEUGEOT,
				new BCcPromoCodeGroupTestParameter(
						BCsFacadeTestUtils.createPromoCodeGroupId(1L),
						null,
						3,
						new BCcExpectedExceptions(AccessDeniedException.class)),
				new BCcPromoCodeTestParameter(
						BCsFacadeTestUtils.createMarketId(2L),
						BCsFacadeTestUtils.createMandantId(1L),
						BCsFacadeTestUtils.createPromoCodeId(1012L),
						null,
						validSinceForCreate,
						validUntilForCreate,
						validSinceForModify,
						validUntilForModify,
						"YB",
						"Promo code YB",
						"y",
						null,
						9,
						new BCcPromoCodeExpectedExceptions(AccessDeniedException.class))));

		// [7]
		parameterBag.add(new BCcPromoCodeFacadeTestParameter(
				BCsTestUserHelper.CARL_PEUGEOT,
				new BCcPromoCodeGroupTestParameter(
						BCsFacadeTestUtils.createPromoCodeGroupId(1L),
						null,
						3,
						new BCcExpectedExceptions(
								null,
								null,
								null,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class)),
				new BCcPromoCodeTestParameter(
						BCsFacadeTestUtils.createMarketId(2L),
						BCsFacadeTestUtils.createMandantId(1L),
						BCsFacadeTestUtils.createPromoCodeId(1012L),
						null,
						validSinceForCreate,
						validUntilForCreate,
						validSinceForModify,
						validUntilForModify,
						"YB",
						"Promo code YB",
						"y",
						null,
						9,
						new BCcPromoCodeExpectedExceptions(
								null,
								null,
								null,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class))));

		return parameterBag.getData();
	}
}
