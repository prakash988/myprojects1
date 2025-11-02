package com.bcpraha.prj.psafs.bl.facade.admin.carsegment;

import java.util.Iterator;

import org.springframework.security.access.AccessDeniedException;
import org.testng.annotations.DataProvider;

import com.bcpraha.common.test.param.BCcTestParameterBag;
import com.bcpraha.common.util.exception.BCxLocalizableException;
import com.bcpraha.prj.psafs.bl.common.system.BCsTestUserHelper;
import com.bcpraha.prj.psafs.bl.facade.common.BCsFacadeTestUtils;

/**
 * <p>
 * Title: {@link BCsCarSegmentFacadeTestParameterProvider}
 * </p>
 * <p>
 * Description: Car segment facade test parameter provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 03/02/2021 20:38
 */
public class BCsCarSegmentFacadeTestParameterProvider {

	/**
	 * @return test data
	 */
	@DataProvider
	public static Iterator<Object[]> dataProvider() {
		BCcTestParameterBag parameterBag = new BCcTestParameterBag();

		// [0]
		parameterBag.add(new BCcCarSegmentFacadeTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				new BCcCarSegmentConfigurationTestParameter(
						BCsFacadeTestUtils.createCarSegmentConfigurationId(22001L),
						BCsFacadeTestUtils.createCarSegmentConfigurationId(22002L),
						2022,
						2024,
						2024,
						18,
						5,
						2,
						1,
						new BCcCarSegmentConfigurationExpectedExceptions(null, null, null, BCxLocalizableException.class, null, null, null, null)
				),
				new BCcCarSegmentTestParameter(
						BCsFacadeTestUtils.createCarSegmentId(1L),
						BCsFacadeTestUtils.createMarketId(2L),
						"Micro Car (VP)",
						"DiffFromCode",
						"M",
						"BBGun",
						0,
						new BCcCarSegmentExpectedExceptions(null)
				)
		));

		// [1]
		parameterBag.add(new BCcCarSegmentFacadeTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				new BCcCarSegmentConfigurationTestParameter(
						BCsFacadeTestUtils.createCarSegmentConfigurationId(20009L),
						BCsFacadeTestUtils.createCarSegmentConfigurationId(22003L),
						2022,
						2024,
						2024,
						18,
						5,
						3,  // doesn't actually matter because of invalid configurations...
						9,
						new BCcCarSegmentConfigurationExpectedExceptions(
								null,
								null,
								null,
//								null,
								BCxLocalizableException.class,  // car segment configuration for the given creationYear and carSegmentId already exists
								null,
								null,
								IllegalArgumentException.class,  // car segment configurations are not for the same year
								null)
				),
				new BCcCarSegmentTestParameter(
						BCsFacadeTestUtils.createCarSegmentId(9L),
						BCsFacadeTestUtils.createMarketId(2L),
						"D SUV (VP)",
						"B3",
						"D_SUV",
						"B3",
						0,
						new BCcCarSegmentExpectedExceptions(
								null,
								null,
								null,
								null,
								null,
								null,
								null)
				)
		));

		// [2]
		parameterBag.add(new BCcCarSegmentFacadeTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				new BCcCarSegmentConfigurationTestParameter(
						BCsFacadeTestUtils.createCarSegmentConfigurationId(20100L),
						BCsFacadeTestUtils.createCarSegmentConfigurationId(20005L),
						2022,
						2024,
						2024,
						18,
						5,
						5,
						100,
						new BCcCarSegmentConfigurationExpectedExceptions(
								null,
								null,
								null,
								AccessDeniedException.class,
								// car segment is estimated total -> can't create config
								null,
								AccessDeniedException.class,
								// car segment configuration for the same year as a car pool profile is, belongs to a car segment that is referenced by a car pool
								AccessDeniedException.class,
								// car segment configuration is for the estimated total -> can't modify
								null)
				),
				new BCcCarSegmentTestParameter(
						BCsFacadeTestUtils.createCarSegmentId(100L),
						BCsFacadeTestUtils.createMarketId(2L),
						"Total (estimated)",
						"DiffFromCode",
						"TOTAL",
						"1337",
						0,
						new BCcCarSegmentExpectedExceptions(
								null,
								null,
								AccessDeniedException.class,  // car segment is estimated total -> can't view
								null,
								AccessDeniedException.class,  // car segment is estimated total -> can't modify
								AccessDeniedException.class,  // car segment is referenced by a customer car pool -> can't delete
								null)
				)
		));

		// [3]
		parameterBag.add(new BCcCarSegmentFacadeTestParameter(
				BCsTestUserHelper.TAUBE_PEUGEOT,
				new BCcCarSegmentConfigurationTestParameter(
						BCsFacadeTestUtils.createCarSegmentConfigurationId(20100L),
						BCsFacadeTestUtils.createCarSegmentConfigurationId(20005L),
						2020,
						2024,
						2024,
						9,
						5,
						5,
						100,
						new BCcCarSegmentConfigurationExpectedExceptions(
								AccessDeniedException.class,
								null,
								null,
								AccessDeniedException.class,
								null,
								null,
								AccessDeniedException.class,
								AccessDeniedException.class)
				),
				new BCcCarSegmentTestParameter(
						BCsFacadeTestUtils.createCarSegmentId(100L),
						BCsFacadeTestUtils.createMarketId(2L),
						"Total (estimated)",
						"DiffFromCode",
						"TOTAL",
						"1337",
						9,
						new BCcCarSegmentExpectedExceptions(
								null,
								null,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class)
				)
		));

		// [4]
		parameterBag.add(new BCcCarSegmentFacadeTestParameter(
				BCsTestUserHelper.CARL_PEUGEOT,
				new BCcCarSegmentConfigurationTestParameter(
						BCsFacadeTestUtils.createCarSegmentConfigurationId(20100L),
						BCsFacadeTestUtils.createCarSegmentConfigurationId(20005L),
						2020,
						2024,
						2024,
						9,
						5,
						5,
						100,
						new BCcCarSegmentConfigurationExpectedExceptions(
								AccessDeniedException.class,
								null,
								null,
								AccessDeniedException.class,
								null,
								null,
								AccessDeniedException.class,
								AccessDeniedException.class)
				),
				new BCcCarSegmentTestParameter(
						BCsFacadeTestUtils.createCarSegmentId(100L),
						BCsFacadeTestUtils.createMarketId(2L),
						"Total (estimated)",
						"DiffFromCode",
						"TOTAL",
						"1337",
						9,
						new BCcCarSegmentExpectedExceptions(
								null,
								null,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class)
				)
		));

		return parameterBag.getData();
	}
}
