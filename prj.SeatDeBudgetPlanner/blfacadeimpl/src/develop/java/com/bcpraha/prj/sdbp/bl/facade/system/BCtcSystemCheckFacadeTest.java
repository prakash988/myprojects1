package com.bcpraha.prj.sdbp.bl.facade.system;

import java.util.Iterator;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Factory;
import org.testng.annotations.Test;

import com.bcpraha.common.test.param.BCcTestParameterBag;
import com.bcpraha.common.test.param.BCiTestParameterBag;
import com.bcpraha.prj.sdbp.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.sdbp.bl.common.system.BCsTestUserHelper;
import com.bcpraha.prj.sdbp.bl.facade.common.BCcAbstractCommonTransactionalFacadeTest;
import com.bcpraha.prj.sdbp.bl.facade.to.system.BCiSystemCheckItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.system.BCnSystemCheckType;

/**
 * <p>
 * Title: {@link BCtcSystemCheckFacadeTest}
 * </p>
 * <p>
 * Description: Session facade test
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 1212 $
 * @date 5.2.2013 22:08:04
 */
public class BCtcSystemCheckFacadeTest extends BCcAbstractCommonTransactionalFacadeTest {

	@Autowired
	private BCiSystemCheckFacade systemCheckFacade;

	private final BCiSystemCheckTestParameter systemCheckTestParameter;

	/**
	 * Gets test data provider
	 *
	 * @return test data provider
	 */
	@DataProvider(name = "dataProvider")
	public static Iterator<Object[]> dataProvider() {

		BCiTestParameterBag parameterBag = new BCcTestParameterBag();

		parameterBag.add(new BCcSystemCheckTestParameter(BCsTestUserHelper.ADMINISTRATOR_BROWN));

		return parameterBag.getData();
	}

	/**
	 * Constructs {@link BCtcSystemCheckFacadeTest}
	 *
	 * @param aSystemCheckTestParameter Test parameter
	 */
	@Factory(dataProvider = "dataProvider")
	public BCtcSystemCheckFacadeTest(BCiSystemCheckTestParameter aSystemCheckTestParameter) {
		super();
		systemCheckTestParameter = aSystemCheckTestParameter;
	}

	/**
	 * Tests {@link BCiSystemCheckFacade#getSystemCheckItemList(java.util.Set)}
	 */
	@Test
	public void testGetSystemCheckItemList() {
		List<BCiSystemCheckItemOTO> systemCheckItemList = systemCheckFacade.getSystemCheckItemList(null);
		Assert.assertNotNull(systemCheckItemList);

		Assert.assertEquals(systemCheckItemList.size(), BCnSystemCheckType.values().length);
	}

	@Override
	protected BCiCommonTestParameter getTestParameter() {
		return systemCheckTestParameter;
	}

}
