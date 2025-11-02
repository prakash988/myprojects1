package com.bcpraha.prj.psafs.bl.facade.admin.carbrand;

import java.util.Iterator;

import org.springframework.security.access.AccessDeniedException;
import org.testng.annotations.DataProvider;

import com.bcpraha.common.test.param.BCcTestParameterBag;
import com.bcpraha.common.util.exception.BCxValidationException;
import com.bcpraha.prj.psafs.bl.common.system.BCsTestUserHelper;
import com.bcpraha.prj.psafs.bl.facade.common.BCsFacadeTestUtils;

/**
 * <p>
 * Title: {@link BCsCarBrandFacadeTestParameterProvider}
 * </p>
 * <p>
 * Description: Car brand facade test parameter provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 28/02/2021 18:45
 */
public final class BCsCarBrandFacadeTestParameterProvider {

	/**
	 * @return test data
	 */
	@DataProvider
	public static Iterator<Object[]> dataProvider() {
		BCcTestParameterBag parameterBag = new BCcTestParameterBag();

		/* HPTASK Hynek Noll 19/03/2021 19:21 There's no testUser for Markets besides German? -> can't test swapConfig passing e.g. for international market... */
		// [0]
		parameterBag.add(new BCcCarBrandFacadeTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				new BCcCarBrandConfigurationTestParameter(
						BCsFacadeTestUtils.createCarBrandConfigurationId(20201L),
						BCsFacadeTestUtils.createCarBrandConfigurationId(20202L),
						BCsFacadeTestUtils.createMarketId(2L),
						BCsFacadeTestUtils.createMarketId(2L),
						2020,
						2023,
						2024,
						4,
						2,
						2,
						1,
						new BCcCarBrandConfigurationExpectedExceptions(null)
				),
				new BCcCarBrandTestParameter(
						BCsFacadeTestUtils.createCarBrandId(5L),
						"Vauxhall",
						"Tesla",
						"VA",
						"TESTING",
						8,
						new BCcCarBrandExpectedExceptions(null)
				),
				new BCcExternalCarBrandTestParameter(
						BCsFacadeTestUtils.createCarBrandId(2L),
						BCsFacadeTestUtils.createMarketId(6L),
						"AC",
						new BCcExternalCarBrandExpectedExceptions(null))));

		// [1]
		parameterBag.add(new BCcCarBrandFacadeTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				new BCcCarBrandConfigurationTestParameter(
						BCsFacadeTestUtils.createCarBrandConfigurationId(20201L),
						BCsFacadeTestUtils.createCarBrandConfigurationId(21203L),
						BCsFacadeTestUtils.createMarketId(2L),
						BCsFacadeTestUtils.createMarketId(2L),
						2020,
						2022,
						2024,
						4,
						2,
						0,  // doesn't actually matter because of invalid configurations...
						0,
						new BCcCarBrandConfigurationExpectedExceptions(
								null,
								null,
								null,
								null,
								// car brand configuration for the given creationYear, creationMarketId and carBrandId already exists
								null,
								null,
								IllegalArgumentException.class,
								// car brand configurations are not for the same year
								null)
				),
				new BCcCarBrandTestParameter(
						BCsFacadeTestUtils.createCarBrandId(4L),
						"Opel",
						"Volvo",
						"OP",
						"AP",
						8,
						new BCcCarBrandExpectedExceptions(
								null,
								null,
								null,
								BCxValidationException.class,   // the new car brand code is already used
								null,
								null,
								null)
				),

				new BCcExternalCarBrandTestParameter(
						BCsFacadeTestUtils.createCarBrandId(1L),
						BCsFacadeTestUtils.createMarketId(6L),
						"PEUGEOT",
						new BCcExternalCarBrandExpectedExceptions(null))));

		// [2]
		parameterBag.add(new BCcCarBrandFacadeTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				new BCcCarBrandConfigurationTestParameter(
						BCsFacadeTestUtils.createCarBrandConfigurationId(20204L),
						BCsFacadeTestUtils.createCarBrandConfigurationId(20202L),
						BCsFacadeTestUtils.createMarketId(2L),
						BCsFacadeTestUtils.createMarketId(6L),
						2020,
						2024,
						2024,
						4,
						2,
						2,
						4,
						new BCcCarBrandConfigurationExpectedExceptions(
								null,
								null,
								null,
								IllegalArgumentException.class,  // invalid market (not German)
								null,
								null,
								null,
								null)
				),
				new BCcCarBrandTestParameter(
						BCsFacadeTestUtils.createCarBrandId(3L),
						"DS",
						"Citroen",
						"AD",
						"DiffFromCode",
						8,
						new BCcCarBrandExpectedExceptions(
								null,
								null,
								null,
								BCxValidationException.class,   // the new car brand name is already used
								BCxValidationException.class,   // -||-
								null,
								null)
				),
				new BCcExternalCarBrandTestParameter(
						BCsFacadeTestUtils.createCarBrandId(3L),
						BCsFacadeTestUtils.createMarketId(6L),
						"AD",
						new BCcExternalCarBrandExpectedExceptions(null))));

		// [3]
		parameterBag.add(new BCcCarBrandFacadeTestParameter(
				BCsTestUserHelper.TAUBE_PEUGEOT,
				new BCcCarBrandConfigurationTestParameter(
						BCsFacadeTestUtils.createCarBrandConfigurationId(20204L),
						BCsFacadeTestUtils.createCarBrandConfigurationId(20202L),
						BCsFacadeTestUtils.createMarketId(2L),
						BCsFacadeTestUtils.createMarketId(6L),
						2020,
						2024,
						2024,
						4,
						2,
						2,
						4,
						new BCcCarBrandConfigurationExpectedExceptions(
								AccessDeniedException.class,
								null,
								null,
								AccessDeniedException.class,
								null,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class)
				),
				new BCcCarBrandTestParameter(
						BCsFacadeTestUtils.createCarBrandId(3L),
						"DS",
						"Citroen",
						"AD",
						"DiffFromCode",
						8,
						new BCcCarBrandExpectedExceptions(
								null,
								null,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class)
				),
				new BCcExternalCarBrandTestParameter(BCsFacadeTestUtils.createCarBrandId(4L),
						BCsFacadeTestUtils.createMarketId(2L),
						"OP",
						new BCcExternalCarBrandExpectedExceptions(AccessDeniedException.class))));

		// [4]
		parameterBag.add(new BCcCarBrandFacadeTestParameter(
				BCsTestUserHelper.CARL_PEUGEOT,
				new BCcCarBrandConfigurationTestParameter(
						BCsFacadeTestUtils.createCarBrandConfigurationId(20204L),
						BCsFacadeTestUtils.createCarBrandConfigurationId(20202L),
						BCsFacadeTestUtils.createMarketId(2L),
						BCsFacadeTestUtils.createMarketId(6L),
						2020,
						2024,
						2024,
						4,
						2,
						2,
						4,
						new BCcCarBrandConfigurationExpectedExceptions(
								AccessDeniedException.class,
								null,
								null,
								AccessDeniedException.class,
								null,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class)
				),
				new BCcCarBrandTestParameter(
						BCsFacadeTestUtils.createCarBrandId(3L),
						"DS",
						"Citroen",
						"AD",
						"DiffFromCode",
						8,
						new BCcCarBrandExpectedExceptions(
								null,
								null,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class)
				),
				new BCcExternalCarBrandTestParameter(
						BCsFacadeTestUtils.createCarBrandId(5L),
						BCsFacadeTestUtils.createMarketId(6L),
						null,
						new BCcExternalCarBrandExpectedExceptions(AccessDeniedException.class))));

		return parameterBag.getData();
	}
}
