package com.bcpraha.prj.psafs.bl.facade.protocol.channel;

import java.text.ParseException;
import java.util.Date;
import java.util.Iterator;

import org.springframework.security.access.AccessDeniedException;
import org.testng.annotations.DataProvider;

import com.bcpraha.common.test.param.BCcTestParameterBag;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.prj.psafs.bl.common.system.BCsTestUserHelper;
import com.bcpraha.prj.psafs.bl.facade.common.BCsFacadeTestUtils;

/**
 * <p>
 * Title: {@link BCsSubSubChannelFacadeTestParameterProvider}
 * </p>
 * <p>
 * Description: sub sub channel facade test parameter provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 20.04.2023 23:23
 */
public final class BCsSubSubChannelFacadeTestParameterProvider {

	/**
	 * Constructs {@link BCsSubSubChannelFacadeTestParameterProvider}}
	 */
	public BCsSubSubChannelFacadeTestParameterProvider() {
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
			validSinceForCreate2 = BCsDateTimeUtils.parseDateStringInDefaultFormat("2024-12-30");
			validUntilForCreate2 = BCsDateTimeUtils.parseDateStringInDefaultFormat("2024-12-31");
			validSinceForCreate3 = BCsDateTimeUtils.parseDateStringInDefaultFormat("2024-12-31");
			validUntilForCreate3 = BCsDateTimeUtils.parseDateStringInDefaultFormat("2025-01-01");
			validSinceForCreate4 = BCsDateTimeUtils.parseDateStringInDefaultFormat("2024-12-31");
			validUntilForCreate4 = BCsDateTimeUtils.parseDateStringInDefaultFormat("2025-01-01");
			validSinceForModify = BCsDateTimeUtils.parseDateStringInDefaultFormat("2023-09-01");
			validUntilForModify = BCsDateTimeUtils.parseDateStringInDefaultFormat("2023-12-31");
			validSinceForModify2 = BCsDateTimeUtils.parseDateStringInDefaultFormat("2023-06-02");
			validUntilForModify2 = BCsDateTimeUtils.parseDateStringInDefaultFormat("2023-06-30");
			validSinceForModify3 = BCsDateTimeUtils.parseDateStringInDefaultFormat("2023-06-01");
			validUntilForModify3 = BCsDateTimeUtils.parseDateStringInDefaultFormat("2023-06-29");
		}
		catch (ParseException ex) {
			throw new IllegalStateException(ex);
		}

		// [0]
		parameterBag.add(new BCcSubSubChannelFacadeTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				new BCcSubSubChannelTestParameter(
						BCsFacadeTestUtils.createMarketId(2L),
						null,
						validSinceForCreate,
						validUntilForCreate,
						currentDate,
						currentDate,
						"0A",
						null,
						2,
						new BCcSubSubChannelExpectedExceptions(null))));

		// [1]
		parameterBag.add(new BCcSubSubChannelFacadeTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				new BCcSubSubChannelTestParameter(
						BCsFacadeTestUtils.createMarketId(2L),
						null,
						validSinceForCreate2,
						validUntilForCreate2,
						currentDate,
						currentDate,
						"0B",
						null,
						2,
						new BCcSubSubChannelExpectedExceptions(null))));

		// [2]
		parameterBag.add(new BCcSubSubChannelFacadeTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				new BCcSubSubChannelTestParameter(
						BCsFacadeTestUtils.createMarketId(2L),
						null,
						validSinceForCreate3,
						validUntilForCreate3,
						validSinceForModify,
						validUntilForModify,
						"0C",
						null,
						2,
						new BCcSubSubChannelExpectedExceptions(null))));

		// [3]
		parameterBag.add(new BCcSubSubChannelFacadeTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				new BCcSubSubChannelTestParameter(
						BCsFacadeTestUtils.createMarketId(2L),
						null,
						validSinceForCreate4,
						validUntilForCreate4,
						validSinceForModify2,
						validUntilForModify2,
						"0D",
						null,
						2,
						new BCcSubSubChannelExpectedExceptions(null))));

		// [4]
		parameterBag.add(new BCcSubSubChannelFacadeTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				new BCcSubSubChannelTestParameter(
						BCsFacadeTestUtils.createMarketId(2L),
						null,
						validSinceForCreate,
						validUntilForCreate,
						validSinceForModify3,
						validUntilForModify3,
						"0E",
						null,
						2,
						new BCcSubSubChannelExpectedExceptions(null))));

		// [5]
		parameterBag.add(new BCcSubSubChannelFacadeTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				new BCcSubSubChannelTestParameter(
						BCsFacadeTestUtils.createMarketId(2L),
						null,
						validSinceForCreate,
						validUntilForCreate,
						validSinceForModify,
						validUntilForModify,
						"0F",
						null,
						2,
						new BCcSubSubChannelExpectedExceptions(null))));

		// [6]
		parameterBag.add(new BCcSubSubChannelFacadeTestParameter(
				BCsTestUserHelper.TAUBE_PEUGEOT,
				new BCcSubSubChannelTestParameter(
						BCsFacadeTestUtils.createMarketId(2L),
						null,
						validSinceForCreate,
						validUntilForCreate,
						validSinceForModify,
						validUntilForModify,
						"0G",
						null,
						0,
						new BCcSubSubChannelExpectedExceptions(AccessDeniedException.class))));

		// [7]
		parameterBag.add(new BCcSubSubChannelFacadeTestParameter(
				BCsTestUserHelper.CARL_PEUGEOT,
				new BCcSubSubChannelTestParameter(
						BCsFacadeTestUtils.createMarketId(2L),
						null,
						validSinceForCreate,
						validUntilForCreate,
						validSinceForModify,
						validUntilForModify,
						"0H",
						null,
						2,
						new BCcSubSubChannelExpectedExceptions(
								null,
								null,
								null,
								AccessDeniedException.class,
								null,
								null,
								AccessDeniedException.class))));

		return parameterBag.getData();
	}
}
