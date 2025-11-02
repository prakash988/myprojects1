package com.bcpraha.prj.hdsm.bl.facade.system;

import java.util.Iterator;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.AccessDeniedException;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Factory;
import org.testng.annotations.Test;

import com.bcpraha.common.test.param.BCcTestParameterBag;
import com.bcpraha.common.test.param.BCiTestParameterBag;
import com.bcpraha.lib.customers.common.quartz.bl.facade.to.job.BCiQuartzJobBrowseViewOTO;
import com.bcpraha.prj.hdsm.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.hdsm.bl.common.system.BCsTestBenutzerHelper;
import com.bcpraha.prj.hdsm.bl.facade.common.BCcAbstractCommonTransactionalFacadeTest;
import com.bcpraha.prj.hdsm.common.to.system.BCiDatenverarbeitungDatenstandOTO;

/**
 * <p>
 * Title: {@link BCtcSystemFacadeTest}
 * </p>
 * <p>
 * Description: System facade test
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: $
 * @date 5.2.2013 22:08:04
 */
public class BCtcSystemFacadeTest extends BCcAbstractCommonTransactionalFacadeTest {

	@Autowired
	private BCiSystemFacade systemFacade;

	private final BCiSystemTestParameter systemTestParameter;

	/**
	 * Gets test data provider
	 *
	 * @return test data provider
	 */
	@DataProvider(name = "dataProvider")
	public static Iterator<Object[]> dataProvider() {

		BCiTestParameterBag parameterBag = new BCcTestParameterBag();

		String oldPassword = "1";
		String newPassword = "2";

		Long peugeotSystemMessageId = 1L;/*BCsFacadeTestUtils.createSystemMessageId(1L);/
		Long citroenSystemMessageId = 1L/*BCsFacadeTestUtils.createSystemMessageId(1001L);*/

		BCiSystemExpectedExceptions accessDeniedExceptions = new BCcSystemExpectedExceptions(
				AccessDeniedException.class,
				AccessDeniedException.class);
		// SUPERVISOR

		// [0]
		parameterBag.add(new BCcSystemTestParameter(
				BCsTestBenutzerHelper.SYSTEM_ADMINISTRATOR,
				"Brow",
				1,
				oldPassword,
				newPassword,
				peugeotSystemMessageId,
				accessDeniedExceptions));

		return parameterBag.getData();
	}

	/**
	 * Constructs {@link BCtcSystemFacadeTest}
	 *
	 * @param aTaskTestParameter Test patameter
	 */
	@Factory(dataProvider = "dataProvider")
	public BCtcSystemFacadeTest(BCiSystemTestParameter aTaskTestParameter) {
		super();
		systemTestParameter = aTaskTestParameter;
	}


	/**
	 * Tests {@link BCiSystemFacade#confirmSystemMessage(Long)} (BCcDataId)}
	 */
	public void testConfirmSystemMessage() {

		if (systemTestParameter.getSystemMessageId() == null) {
			return;
		}

		systemFacade.confirmSystemMessage(systemTestParameter.getSystemMessageId());
	}

	/**
	 * Test {@link BCiSystemFacade#getDatenstand()}
	 */
	@Test
	public void testGetDatenstand() {
		BCiDatenverarbeitungDatenstandOTO datestand = systemFacade.getDatenstand();
		Assert.assertNotNull(datestand);
		/* LPTASK ladislav.nagy 10.06.2020 11:08  Test the enhanced interface */
	}

	/**
	 * Test {@link BCiSystemFacade#getQuartzJobBrowseView()}
	 */
	@Test
	public void testGetQuartzJobBrowseView() {
		BCiQuartzJobBrowseViewOTO result = systemFacade.getQuartzJobBrowseView();

		Assert.assertNotNull(result);
	}

	@Override
	protected BCiCommonTestParameter getTestParameter() {
		return systemTestParameter;
	}

}
