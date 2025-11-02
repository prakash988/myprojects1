package com.bcpraha.prj.psafs.bl.facade.system;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.testng.Assert;
import org.testng.annotations.Factory;
import org.testng.annotations.Test;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.BCiMethodCallResult;
import com.bcpraha.common.test.BCsAssert;
import com.bcpraha.prj.psafs.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.psafs.bl.common.task.BCnTaskState;
import com.bcpraha.prj.psafs.bl.facade.common.BCcAbstractCommonTransactionalFacadeTest;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiFinancingTypeOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiLanguageKeyValueOTO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcTaskEO;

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
	 * Constructs {@link BCtcSystemFacadeTest}
	 *
	 * @param aTaskTestParameter Test parameter
	 */
	@Factory(dataProvider = "dataProvider", dataProviderClass = BCsSystemFacadeTestParameterProvider.class)
	public BCtcSystemFacadeTest(BCiSystemTestParameter aTaskTestParameter) {
		super();
		systemTestParameter = aTaskTestParameter;
	}

	/**
	 * Tests {@link BCiSystemFacade#findUsers(String)}
	 */
	@Test
	public void testFindUsers() {
		List<BCiKeyValueOTO<BCcDataId, String>> userList = systemFacade.findUsers(systemTestParameter.getSearchPattern());
		Assert.assertNotNull(userList);

		Assert.assertEquals(userList.size(), systemTestParameter.getExpectedUserCount().intValue());
	}

	/**
	 * Tests {@link BCiSystemFacade#getRegionList()}
	 */
	@Test
	public void testGetRegionList() {

		List<BCiKeyValueOTO<BCcDataId, String>> regionList = systemFacade.getRegionList();
		Assert.assertNotNull(regionList);
	}

	/**
	 * Tests {@link BCiSystemFacade#getSalutationList()}
	 */
	@Test
	public void testGetSalutationList() {

		List<BCiKeyValueOTO<BCcDataId, String>> salutationList = systemFacade.getSalutationList();
		Assert.assertNotNull(salutationList);
	}

	/**
	 * Tests {@link BCiSystemFacade#getJobList(boolean)}
	 */
	@Test
	public void testGetJobList() {

		List<BCiKeyValueOTO<BCcDataId, String>> jobList = systemFacade.getJobList(false);
		Assert.assertNotNull(jobList);

		jobList = systemFacade.getJobList(true);
		Assert.assertNotNull(jobList);
	}

	/**
	 * Tests {@link BCiSystemFacade#getFinancingTypeList()}
	 */
	@Test
	public void testGetFinancingTypeList() {
		List<BCiFinancingTypeOTO> financingTypeList = systemFacade.getFinancingTypeList();
		Assert.assertNotNull(financingTypeList);
	}

	/**
	 * Tests {@link BCiSystemFacade#changeUserLanguage(BCcDataId)}
	 */
	@Test
	public void testChangeLanguage() {

		List<BCiLanguageKeyValueOTO> availableLanguageList = systemFacade.getAvailableLanguageList();
		Assert.assertNotNull(availableLanguageList);
		Assert.assertFalse(availableLanguageList.isEmpty());

		for (BCiLanguageKeyValueOTO keyValueOTO : availableLanguageList) {
			systemFacade.changeUserLanguage(keyValueOTO.getId());
		}

	}

	/**
	 * Tests {@link BCiSystemFacade#cleanDatabase(int)}
	 */
	@Test
	public void testCleanDatabase() {

		BCsAssert.assertMethodCall(
				() -> systemFacade.cleanDatabase(systemTestParameter.getTemporaryDataMaxAge()),
				systemTestParameter.getExpectedExceptions().getExpectedCleanDatabaseException());
	}

	/**
	 * Tests {@link BCiSystemFacade#updateTasks()}
	 */
	@Test
	public void testUpdateTasks() {

		BCiMethodCallResult<Void> methodCallResult = BCsAssert.assertMethodCall(
				() -> systemFacade.updateTasks(),
				systemTestParameter.getExpectedExceptions().getExpectedTaskUpdateException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		List<BCcTaskEO> taskList = systemDAO.getTaskList(
				null,
				BCnTaskState.DONE,
				null,
				null,
				null);
		Assert.assertEquals(taskList.size(), systemTestParameter.getExpectedDoneTaskCount());
	}

	@Override
	protected BCiCommonTestParameter getTestParameter() {
		return systemTestParameter;
	}

}
