package com.bcpraha.prj.hdsm.bl.facade.planer;

import org.springframework.beans.factory.annotation.Autowired;
import org.testng.Assert;
import org.testng.annotations.Factory;
import org.testng.annotations.Test;

import com.bcpraha.prj.hdsm.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.hdsm.bl.facade.common.BCcAbstractCommonTransactionalFacadeTest;

/**
 * <p>
 * Title: {@link BCtcPlanerJahresReportFacadeTest}
 * </p>
 * <p>
 * Description: BCtcPlanerJahresReportFacadeTest
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author tomas.vinkler
 * @date 6/2/2020 12:31 PM
 */
public class BCtcPlanerJahresReportFacadeTest extends BCcAbstractCommonTransactionalFacadeTest {

	@Autowired
	private BCiPlanerJahresReportFacade facade;

	private BCiPlanerFacadeTestParameter planerFacadeTestParameter;

	/**
	 * Constructs {@link BCtcPlanerJahresReportFacadeTest}
	 *
	 * @param aLwPlanerFacadeTestParameter Test parameter
	 */
	@Factory(dataProvider = "dataProvider", dataProviderClass = BCsPlanerFacadeTestParameterProvider.class)
	public BCtcPlanerJahresReportFacadeTest(BCiPlanerFacadeTestParameter aLwPlanerFacadeTestParameter) {
		super();
		planerFacadeTestParameter = aLwPlanerFacadeTestParameter;
	}

	/**
	 * Test get parameter
	 *
	 * @return BCiCommonTestParameter object
	 */
	@Override
	protected BCiCommonTestParameter getTestParameter() {
		return this.planerFacadeTestParameter;
	}

	@Test(enabled = false)
	public void testCreateJahresPlanerReportSync() {
		Long result = facade.createJahresPlanerReportSync(2021);

		Assert.assertNotNull(result);
	}

}
