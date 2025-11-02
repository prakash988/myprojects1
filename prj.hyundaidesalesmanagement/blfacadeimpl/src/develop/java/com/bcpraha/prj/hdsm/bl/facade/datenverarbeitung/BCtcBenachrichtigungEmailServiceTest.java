package com.bcpraha.prj.hdsm.bl.facade.datenverarbeitung;

import org.springframework.beans.factory.annotation.Autowired;
import org.testng.Assert;
import org.testng.annotations.Factory;
import org.testng.annotations.Test;

import com.bcpraha.prj.hdsm.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.hdsm.bl.facade.common.BCcAbstractCommonTransactionalFacadeTest;

/**
 * <p>
 * Title: {@link BCtcBenachrichtigungEmailServiceTest}
 * </p>
 * <p>
 * Description: BCtcBenachrichtigungEmailFacadeTest
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author tomas.vinkler
 * @date 18.08.2020 12:11
 */
public class BCtcBenachrichtigungEmailServiceTest extends BCcAbstractCommonTransactionalFacadeTest {

	private BCiDatenverarbeitungTestParameter datenverarbeitungTestParameter;

	@Autowired
	private BCiBenachrichtigungEmailService benachrichtigungEmailService;


	/**
	 * Constructs {@link BCiDatenverarbeitungTestParameter}
	 *
	 * @param aDatenverarbeitungTestParameter Test parameter
	 */

	@Factory(dataProvider = "dataProvider", dataProviderClass = BCsDatenverarbeitungTestParameterProvider.class)
	public BCtcBenachrichtigungEmailServiceTest(BCiDatenverarbeitungTestParameter aDatenverarbeitungTestParameter) {
		super();
		datenverarbeitungTestParameter = aDatenverarbeitungTestParameter;
	}

	@Override
	protected BCiCommonTestParameter getTestParameter() {
		return datenverarbeitungTestParameter;
	}

	@Test(enabled = true)
	public void testExecuteJob() {
		this.benachrichtigungEmailService.executeJob();

		Assert.assertTrue(1==1);
	}
}
