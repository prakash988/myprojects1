package com.bcpraha.prj.psafs.bl.facade.system;

import java.util.Iterator;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Factory;
import org.testng.annotations.Test;

import com.bcpraha.common.test.param.BCcExpectedExceptions;
import com.bcpraha.common.test.param.BCcTestParameterBag;
import com.bcpraha.common.test.param.BCiTestParameterBag;
import com.bcpraha.prj.psafs.bl.common.system.BCsTestUserHelper;
import com.bcpraha.prj.psafs.bl.facade.common.BCcAbstractCommonTransactionalFacadeTest;

/**
 * <p>
 * Title: {@link BCtcEnumFacadeTest}
 * </p>
 * <p>
 * Description: Enum facade test
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.jurcik
 * @date 06.02.2024 14:10
 */
public class BCtcEnumFacadeTest extends BCcAbstractCommonTransactionalFacadeTest {

	@Autowired
	private BCiEnumFacade enumFacade;

	private final BCiEnumFacadeTestParameter enumFacadeTestParameter;

	/**
	 * Gets test data provider
	 *
	 * @return test data provider
	 */
	@DataProvider(name = "dataProvider")
	public static Iterator<Object[]> dataProvider() {

		BCiTestParameterBag parameterBag = new BCcTestParameterBag();

		// [0]
		parameterBag.add(
				new BCcEnumFacadeTestParameter(
						BCsTestUserHelper.SUPERVISOR_GERMANY,
						new BCcExpectedExceptions(null))
		);

		return parameterBag.getData();

	}

	@Override
	protected BCiEnumFacadeTestParameter getTestParameter() {
		return enumFacadeTestParameter;
	}

	/**
	 * Constructs {@link BCtcEnumFacadeTest}
	 *
	 * @param aEnumFacadeTestParameter Test parameter
	 */
	@Factory(dataProvider = "dataProvider")
	public BCtcEnumFacadeTest(BCiEnumFacadeTestParameter aEnumFacadeTestParameter) {
		super();
		enumFacadeTestParameter = aEnumFacadeTestParameter;
	}

	/**
	 * Tests correct localized enum loading ({@link BCiEnumFacade})
	 */
	@Test
	public void testGetEnumClasses() {
		Map<String, Class<?>> enumClasses = enumFacade.getEnumClasses();

		Assert.assertNotNull(enumClasses);
		Assert.assertFalse(enumClasses.isEmpty());
	}

}
