package com.bcpraha.prj.psafs.bl.core.task;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.testng.Assert;
import org.testng.annotations.Factory;
import org.testng.annotations.Test;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.BCiMethodCallResult;
import com.bcpraha.common.test.BCsAssert;
import com.bcpraha.prj.psafs.bl.common.system.BCiUserTestParameter;
import com.bcpraha.prj.psafs.bl.common.system.BCsTestUserHelper;
import com.bcpraha.prj.psafs.bl.common.task.BCnTaskState;
import com.bcpraha.prj.psafs.bl.core.common.BCcAbstractCommonTransactionalCoreTest;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.core.task.dummy.BCcDummyTaskDetail;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcTaskEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcTaskExecutorEO;

/**
 * <p>
 * Title: {@link BCtcTaskManagementTest}
 * </p>
 * <p>
 * Description: Task Management Test
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.jurcik
 * @date 06.03.2024 12:18
 */
public class BCtcTaskManagementTest extends BCcAbstractCommonTransactionalCoreTest {

	private final BCiUserTestParameter userTestParameter = BCsTestUserHelper.SUPERVISOR_GERMANY;

	@Autowired
	private BCiTaskManager taskManager;

	@Autowired
	private BCiTaskDetailSerializer taskDetailSerializer;

	private final BCiTaskManagementTestParameter taskManagementTestParameter;

	/**
	 * Constructs {@link BCtcTaskManagementTest}
	 *
	 * @param aTaskManagementTestParameter Test parameter
	 */
	@Factory(dataProvider = "dataProvider", dataProviderClass = BCsTaskManagementTestParameterProvider.class)
	public BCtcTaskManagementTest(BCiTaskManagementTestParameter aTaskManagementTestParameter) {
		super();
		taskManagementTestParameter = aTaskManagementTestParameter;
	}

	@Override
	protected BCiUserTestParameter getUserTestParameter() {
		return userTestParameter;
	}

	/**
	 * Tests {@link BCcTaskManager#executeTasksRecovery()}
	 */
	@Test
	public void testTaskRecovery() {

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		List<BCcDataId> tasklist = systemDAO.getTaskIdList(
				List.of(taskManagementTestParameter.getOutdatedTaskExecutorId()),
				BCnTaskState.RUNNING,
				null,
				null);

		Assert.assertEquals(tasklist.size(), taskManagementTestParameter.getExpectedInProcessTaskCount());

		BCsAssert.assertMethodCall(
				() -> taskManager.executeTasksRecovery(),
				taskManagementTestParameter.getExpectedExceptions().getExpectedTaskRecoveryException()
		);

		tasklist.forEach(
				(e) -> {
					BCcTaskEO task = systemDAO.getTask(e, LockMode.NONE);
					Assert.assertEquals(task.getTaskState(), BCnTaskState.CREATED);
				}
		);

		BCcTaskExecutorEO taskExecutorEO = systemDAO.findTaskExecutor(taskManagementTestParameter.getOutdatedTaskExecutorId(), LockMode.NONE);
		Assert.assertNull(taskExecutorEO);
	}

	/**
	 * Tests {@link com.bcpraha.prj.psafs.bl.core.task.BCiTaskManager#scheduleTask(BCiSessionUser, BCiTaskDetail, Serializable)}
	 */
	@Test
	public void testTaskCreationAndExecution() {

		// Create and schedule task

		BCcDummyTaskDetail taskDetail = new BCcDummyTaskDetail();

		List<BCcDataId> taskList = new ArrayList<>();

		for (int i = 0; i < taskManagementTestParameter.getAmountOfTasksToBeCreated(); ++i) {


			BCiMethodCallResult<BCcDataId> methodCallResult = BCsAssert.assertMethodCall(
					() -> taskManager.scheduleTask(getSessionUser(), taskDetail, taskManagementTestParameter.getDataToEncode()),
					taskManagementTestParameter.getExpectedExceptions().getExpectedTaskScheduleException()
			);

			if (methodCallResult.isTestSkipped()) {
				continue;
			}
			Assert.assertNotNull(methodCallResult.getResult());

			taskList.add(methodCallResult.getResult());
		}

		checkTasksState(BCnTaskState.DONE, taskList);

		// Check whether data that were (encoded -> saved in DB -> loaded from DB -> decoded) changed in the process
		checkEncodedDataWithOriginal(taskManagementTestParameter.getDataToEncode(), taskList, taskDetail);

	}

	private void checkEncodedDataWithOriginal(String aDataToEncode, List<BCcDataId> aTasks, BCiTaskDetail<String> aTaskDetail) {

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		aTasks.forEach((e) -> {
			BCcTaskEO task = systemDAO.getTask(e, LockMode.NONE);
			Assert.assertEquals(
					taskDetailSerializer.decodeTaskParameter(aTaskDetail, task.getEncodedParameters()),
					aDataToEncode,
					"Decoded data from DB are different from their original pre-encoded value!");
		});

	}

	private void checkTasksState(BCnTaskState aTaskState, Collection<BCcDataId> aTasks) {
		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		aTasks.forEach((e) -> {
			BCcTaskEO task = systemDAO.getTask(e, LockMode.NONE);
			Assert.assertEquals(task.getTaskState(), aTaskState);
		});
	}

}
