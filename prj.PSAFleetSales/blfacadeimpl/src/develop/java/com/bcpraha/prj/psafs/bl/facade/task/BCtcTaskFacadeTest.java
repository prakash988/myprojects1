package com.bcpraha.prj.psafs.bl.facade.task;

import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.AccessDeniedException;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Factory;
import org.testng.annotations.Test;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datalist.BCiBaseDataListOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCcgdDataFilterITO;
import com.bcpraha.common.common.filter.BCiAbstractFilterNode;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.BCigdDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.common.grid.BCiGridConfigFieldITO;
import com.bcpraha.common.common.grid.BCiGridConfigSortITO;
import com.bcpraha.common.test.BCiMethodCallResult;
import com.bcpraha.common.test.BCsAssert;
import com.bcpraha.common.test.param.BCcExpectedExceptions;
import com.bcpraha.common.test.param.BCcTestParameterBag;
import com.bcpraha.common.test.param.BCiExpectedExceptions;
import com.bcpraha.common.test.param.BCiTestParameterBag;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.common.util.exception.BCxDataNotFoundException;
import com.bcpraha.common.util.filter.BCcFilterBinaryCondition;
import com.bcpraha.common.util.filter.BCnComparisonOperator;
import com.bcpraha.common.util.filter.BCnLogicalOperator;
import com.bcpraha.common.util.filter.BCsFilterUtils;
import com.bcpraha.prj.psafs.bl.common.grid.BCnTaskGridViewType;
import com.bcpraha.prj.psafs.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.psafs.bl.common.system.BCsTestUserHelper;
import com.bcpraha.prj.psafs.bl.common.task.BCnTaskState;
import com.bcpraha.prj.psafs.bl.common.task.BCnTaskTrafficLight;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiRecordPositionInResultSetOTO;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.common.to.task.BCiTaskItemOTO;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.facade.common.BCcAbstractCommonTransactionalFacadeTest;
import com.bcpraha.prj.psafs.bl.facade.common.BCsFacadeTestUtils;
import com.bcpraha.prj.psafs.bl.facade.to.task.BCcgdChangedTaskITO;
import com.bcpraha.prj.psafs.bl.facade.to.task.BCcgdNewTaskITO;
import com.bcpraha.prj.psafs.bl.facade.to.task.BCiChangedTaskITO;
import com.bcpraha.prj.psafs.bl.facade.to.task.BCiNewTaskITO;
import com.bcpraha.prj.psafs.bl.facade.to.task.BCiTaskBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.task.BCiTaskDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.task.BCiTaskOverviewItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.task.BCiTaskOverviewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.task.BCiTaskStateOTO;
import com.bcpraha.prj.psafs.bl.facade.to.task.BCigdChangedTaskITO;
import com.bcpraha.prj.psafs.bl.facade.to.task.BCigdNewTaskITO;

/**
 * <p>
 * Title: {@link BCtcTaskFacadeTest}
 * </p>
 * <p>
 * Description: Task facade test
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev$
 * @date 5.2.2013 22:08:04
 */
public class BCtcTaskFacadeTest extends BCcAbstractCommonTransactionalFacadeTest {

	@Autowired
	private BCiTaskFacade taskFacade;

	private final BCiTaskTestParameter taskTestParameter;

	/**
	 * Gets test data provider
	 *
	 * @return test data provider
	 */
	@DataProvider(name = "dataProvider")
	public static Iterator<Object[]> dataProvider() {

		BCiTestParameterBag parameterBag = new BCcTestParameterBag();

		BCiExpectedExceptions accessDeniedExceptedExceptions = new BCcExpectedExceptions(AccessDeniedException.class);

		parameterBag.add(new BCcTaskTestParameter(
				BCsTestUserHelper.SUPERVISOR_PEUGEOT,
				0,
				BCsFacadeTestUtils.createTaskId(1L),
				clearDateMillis(BCsDateTimeUtils.createCurrentDate()),
				BCnTaskState.OPEN,
				BCsFacadeTestUtils.createUserId(1L),
				null,
				BCsFacadeTestUtils.createDealerId(1002L),
				BCsFacadeTestUtils.createTaskCategoryId(3L),
				accessDeniedExceptedExceptions));
		parameterBag.add(new BCcTaskTestParameter(
				BCsTestUserHelper.SUPERVISOR_PEUGEOT,
				0,
				BCsFacadeTestUtils.createTaskId(1L),
				clearDateMillis(BCsDateTimeUtils.createCurrentDate()),
				BCnTaskState.OPEN,
				BCsFacadeTestUtils.createUserId(3L),
				null,
				BCsFacadeTestUtils.createDealerId(1004L),
				BCsFacadeTestUtils.createTaskCategoryId(3L),
				accessDeniedExceptedExceptions));
		parameterBag.add(new BCcTaskTestParameter(
				BCsTestUserHelper.KING_PEUGEOT,
				0,
				BCsFacadeTestUtils.createTaskId(2L),
				clearDateMillis(BCsDateTimeUtils.createCurrentDate()),
				BCnTaskState.IN_PROGRESS,
				BCsFacadeTestUtils.createUserId(3L),
				1024,
				BCsFacadeTestUtils.createDealerId(1001L),
				BCsFacadeTestUtils.createTaskCategoryId(2L),
				accessDeniedExceptedExceptions));
		parameterBag.add(new BCcTaskTestParameter(
				BCsTestUserHelper.KING_PEUGEOT,
				0,
				BCsFacadeTestUtils.createTaskId(3L),
				clearDateMillis(BCsDateTimeUtils.createCurrentDate()),
				BCnTaskState.IN_PROGRESS,
				BCsFacadeTestUtils.createUserId(1L),
				512,
				BCsFacadeTestUtils.createDealerId(1003L),
				BCsFacadeTestUtils.createTaskCategoryId(3L),
				accessDeniedExceptedExceptions));
		parameterBag.add(new BCcTaskTestParameter(
				BCsTestUserHelper.KING_PEUGEOT,
				0,
				BCsFacadeTestUtils.createTaskId(3L),
				clearDateMillis(BCsDateTimeUtils.createCurrentDate()),
				BCnTaskState.IN_PROGRESS,
				BCsFacadeTestUtils.createUserId(2L),
				null,
				null,
				BCsFacadeTestUtils.createTaskCategoryId(1L),
				accessDeniedExceptedExceptions));
		parameterBag.add(new BCcTaskTestParameter(
				BCsTestUserHelper.ZIMMER_PEUGEOT,
				0,
				BCsFacadeTestUtils.createTaskId(3L),
				clearDateMillis(BCsDateTimeUtils.createCurrentDate()),
				BCnTaskState.IN_PROGRESS,
				BCsFacadeTestUtils.createUserId(2L),
				null,
				null,
				BCsFacadeTestUtils.createTaskCategoryId(1L),
				accessDeniedExceptedExceptions));
		parameterBag.add(new BCcTaskTestParameter(
				BCsTestUserHelper.MEYER_PEUGEOT,
				3,
				BCsFacadeTestUtils.createTaskId(3L),
				clearDateMillis(BCsDateTimeUtils.createCurrentDate()),
				BCnTaskState.IN_PROGRESS,
				BCsFacadeTestUtils.createUserId(2L),
				null,
				null,
				BCsFacadeTestUtils.createTaskCategoryId(1L),
				accessDeniedExceptedExceptions));
		parameterBag.add(new BCcTaskTestParameter(
				BCsTestUserHelper.BERGMANN_PEUGEOT,
				3,
				BCsFacadeTestUtils.createTaskId(3L),
				clearDateMillis(BCsDateTimeUtils.createCurrentDate()),
				BCnTaskState.IN_PROGRESS,
				BCsFacadeTestUtils.createUserId(2L),
				null,
				null,
				BCsFacadeTestUtils.createTaskCategoryId(1L),
				accessDeniedExceptedExceptions));
		parameterBag.add(new BCcTaskTestParameter(
				BCsTestUserHelper.WERNER_PEUGEOT,
				0,
				BCsFacadeTestUtils.createTaskId(3L),
				clearDateMillis(BCsDateTimeUtils.createCurrentDate()),
				BCnTaskState.IN_PROGRESS,
				BCsFacadeTestUtils.createUserId(2L),
				null,
				null,
				BCsFacadeTestUtils.createTaskCategoryId(1L),
				accessDeniedExceptedExceptions));

		return parameterBag.getData();
	}

	/**
	 * Constructs {@link BCtcTaskFacadeTest}
	 *
	 * @param aTaskTestParameter Test parameter
	 */
	@Factory(dataProvider = "dataProvider")
	public BCtcTaskFacadeTest(BCiTaskTestParameter aTaskTestParameter) {
		super();
		taskTestParameter = aTaskTestParameter;
	}

	/**
	 * Tests
	 * {@link BCiTaskFacade#getTaskPositionByFilter(BCcDataId, BCcDataId, BCiDataFilterITO)}
	 */
	@Test
	public void testGetTaskPositionByFilter() {

		List<BCiGridConfigFieldITO> fieldList = Collections.emptyList();
		List<BCiGridConfigSortITO> sortList = Collections.emptyList();

		final BCigdDataFilterITO<String> dataFilterITO = new BCcgdDataFilterITO<>();
		dataFilterITO.setAdvancedCriteria(null);
		dataFilterITO.setFields(fieldList);
		dataFilterITO.setGridConfigCode(null);
		dataFilterITO.setIdGridConfig(0L);
		dataFilterITO.setName("test");
		dataFilterITO.setRecordCount(2);
		dataFilterITO.setSimpleCriteria(null);
		dataFilterITO.setSort(sortList);
		dataFilterITO.setStartIndex(0);

		BCiMethodCallResult<BCiRecordPositionInResultSetOTO> taskPositionByFilterResult = BCsAssert.assertMethodCall(
				() -> {
					BCiRecordPositionInResultSetOTO recordPositionByFilterOTO = taskFacade.getTaskPositionByFilter(
							taskTestParameter.getNewTaskDealerId(),
							taskTestParameter.getTaskId(),
							dataFilterITO);
					return recordPositionByFilterOTO;
				},
				taskTestParameter.getExpectedExceptions().getExpectedBrowseViewException());

		if (taskPositionByFilterResult.isTestSkipped()) {
			return;
		}

		BCiRecordPositionInResultSetOTO recordPositionByFilterOTO = taskPositionByFilterResult.getResult();
		Assert.assertNotNull(recordPositionByFilterOTO);
	}

	/**
	 * Tests {@link BCiTaskFacade#getTaskBrowseView(BCcDataId, BCiDataFilterITO)}
	 */
	@Test
	public void testGetTaskBrowseView() {

		BCiSessionUser sessionUser = getSessionUser();
		BCcFilterBinaryCondition<String> criteria = BCsFilterUtils.createCondition(
				BCcgTOMetadata.TASK_TASK_ITEM_OTO.RESPONSIBLE_USER_NAME,
				BCnComparisonOperator.EQUALS,
				sessionUser.getUserDisplayName());

		final BCiDataFilterITO<Object> dataFilterITO = BCsFilterUtils.createFilter(criteria);

		BCsAssert.assertMethodCall(() -> assertDataBrowseViewMethodCall(() -> {
			BCiTaskBrowseViewOTO taskBrowseViewOTO = taskFacade.getTaskBrowseView(null, dataFilterITO);
			Assert.assertNotNull(taskBrowseViewOTO);

			BCiBaseDataListOTO<BCiTaskItemOTO> taskBrowseDataOTO = taskBrowseViewOTO.getTaskBrowseData();
			return taskBrowseDataOTO;

		}, taskTestParameter.getExpectedTaskCount()), taskTestParameter.getExpectedExceptions().getExpectedBrowseViewException());

	}

	/**
	 * Tests
	 * {@link BCiTaskFacade#modifyTaskFilter(BCnTaskGridViewType, BCiAbstractFilterNode, String)}
	 */
	@Test
	public void testModifyTaskFilter() {
		final BCiSessionUser sessionUser = getSessionUser();

		final BCiAbstractFilterNode filter = BCsFilterUtils.createLogicalNode(BCnLogicalOperator.AND);

		BCiMethodCallResult<BCiAbstractFilterNode> modifyTaskFilterResult = BCsAssert.assertMethodCall(
				() -> {
					BCiAbstractFilterNode modifiedFilter = taskFacade.modifyTaskFilter(
							BCnTaskGridViewType.DEFAULT,
							filter,
							sessionUser.getUserDisplayName());
					return modifiedFilter;
				},
				taskTestParameter.getExpectedExceptions().getExpectedBrowseViewException());

		if (modifyTaskFilterResult.isTestSkipped()) {
			return;
		}

		BCiAbstractFilterNode modifiedFilter = modifyTaskFilterResult.getResult();
		Assert.assertNotNull(modifiedFilter);
	}

	/**
	 * Tests {@link BCiTaskFacade#getTaskBrowseExportAsyncProcess(BCcDataId, BCiExportDataFilterITO)}
	 */
	@Test(enabled = false)
	public void testGetTaskBrowseExportAsyncProcess() {

		final BCiExportDataFilterITO<Object> filter = BCsFilterUtils.createDefaultExportDataFilter(new String[] {
				BCcgTOMetadata.TASK_TASK_ITEM_OTO.TASK_ID, BCcgTOMetadata.TASK_TASK_ITEM_OTO.DESCRIPTION
		}, null);

		BCsAssert.assertMethodCall(() -> assertDataGenerationAsyncProcessMethodCall(() -> {
			String pId = taskFacade.getTaskBrowseExportAsyncProcess(null, filter);
			return pId;
		}, ASYNC_PROCESS_TIMEOUT_MILLIS), taskTestParameter.getExpectedExceptions().getExpectedBrowseExportException());

	}

	/**
	 * Tests {@link BCiTaskFacade#getTaskBrowseExport(BCcDataId, BCiExportDataFilterITO)}
	 */
	@Test
	public void testGetTaskBrowseExport() {

		final BCiExportDataFilterITO<Object> filter = BCsFilterUtils.createDefaultExportDataFilter(new String[] {
				BCcgTOMetadata.TASK_TASK_ITEM_OTO.TASK_ID, BCcgTOMetadata.TASK_TASK_ITEM_OTO.DESCRIPTION
		}, null);

		BCsAssert.assertMethodCall(
				() -> assertDataGenerationMethodCall(() -> taskFacade.getTaskBrowseExport(null, filter)),
				taskTestParameter.getExpectedExceptions().getExpectedBrowseExportException());

	}

	/**
	 * Tests {@link BCiTaskFacade#getUserTaskOverview(BCcDataId)}
	 */
	@Test
	public void testGetUserTaskOverview() {

		BCiMethodCallResult<BCiTaskOverviewOTO> userTaskOverviewResult = BCsAssert.assertMethodCall(() -> {
			BCiTaskOverviewOTO userTaskOverviewTO = taskFacade.getUserTaskOverview(null);
			return userTaskOverviewTO;
		}, taskTestParameter.getExpectedExceptions().getExpectedViewDetailException());

		if (userTaskOverviewResult.isTestSkipped()) {
			return;
		}

		BCiTaskOverviewOTO userTaskOverviewTO = userTaskOverviewResult.getResult();
		Assert.assertNotNull(userTaskOverviewTO);

		BCiTaskOverviewItemOTO totalTaskOverviewItemOTO = userTaskOverviewTO.getTotalTasks();
		Assert.assertEquals(totalTaskOverviewItemOTO.getTaskCount(), taskTestParameter.getExpectedTaskCount());
	}

	/**
	 * Tests {@link BCiTaskFacade#getTaskDetail(BCcDataId)}
	 */
	@Test
	public void testGetTaskDetail() {
		final BCcDataId taskId = taskTestParameter.getTaskId();

		BCiMethodCallResult<BCiTaskDetailOTO> taskDetailResult = BCsAssert.assertMethodCall(() -> {
			BCiTaskDetailOTO taskDetailOTO = taskFacade.getTaskDetail(taskId);
			return taskDetailOTO;
		}, taskTestParameter.getExpectedExceptions().getExpectedViewDetailException());

		if (taskDetailResult.isTestSkipped()) {
			return;
		}

		BCiTaskDetailOTO taskDetailOTO = taskDetailResult.getResult();
		Assert.assertNotNull(taskDetailOTO);

		Assert.assertNotNull(taskDetailOTO.getTrafficLight());
		Assert.assertNotEquals(taskDetailOTO.getTrafficLight(), BCnTaskTrafficLight.NONE);
	}

	/**
	 * Tests {@link BCiTaskFacade#getTaskDetailForNewTask(BCcDataId)}
	 */
	@Test
	public void testGetTaskDetailForNewTask() {

		BCiMethodCallResult<BCiTaskDetailOTO> taskDetailForNewTaskResult = BCsAssert.assertMethodCall(() -> {
			BCiTaskDetailOTO taskDetailOTO = taskFacade.getTaskDetailForNewTask(null);
			return taskDetailOTO;
		}, taskTestParameter.getExpectedExceptions().getExpectedCreationException());

		if (taskDetailForNewTaskResult.isTestSkipped()) {
			return;
		}

		BCiTaskDetailOTO taskDetailOTO = taskDetailForNewTaskResult.getResult();
		Assert.assertNotNull(taskDetailOTO);
	}

	/**
	 * Tests {@link BCiTaskFacade#createTask(BCiNewTaskITO)}
	 *
	 * @throws Exception Exception
	 */
	@Test
	public void testCreateTask() throws Exception {

		final String taskDescription = "Test description";

		BCcDataId documentId;
		Integer newDocumentSize = taskTestParameter.getNewDocumentSize();
		if (newDocumentSize == null) {
			documentId = null;
		}
		else {
			documentId = generateAndUploadDocument(newDocumentSize);
		}

		final BCigdNewTaskITO newTaskITO = new BCcgdNewTaskITO();
		newTaskITO.setDealerId(taskTestParameter.getNewTaskDealerId());
		newTaskITO.setTaskCategoryId(taskTestParameter.getNewTaskTaskCategoryId());
		newTaskITO.setDeadline(taskTestParameter.getNewDeadline());
		newTaskITO.setResponsibleUserId(taskTestParameter.getNewResponsibleUserId());
		newTaskITO.setDescription(taskDescription);
		newTaskITO.setDocumentId(documentId);

		BCiMethodCallResult<BCcDataId> createTaskResult = BCsAssert.assertMethodCall(() -> {
			BCcDataId taskId = taskFacade.createTask(newTaskITO);
			return taskId;

		}, taskTestParameter.getExpectedExceptions().getExpectedCreationException());
		if (createTaskResult.isTestSkipped()) {
			return;
		}

		BCcDataId taskId = createTaskResult.getResult();
		Assert.assertNotNull(taskId);

		BCiTaskDetailOTO taskDetailOTO = taskFacade.getTaskDetail(taskId);
		Assert.assertNotNull(taskDetailOTO);

		if (taskTestParameter.getNewTaskDealerId() == null) {
			Assert.assertNull(taskDetailOTO.getDealer());
		}
		else {
			Assert.assertNotNull(taskDetailOTO.getDealer());
		}
		Assert.assertNotNull(taskDetailOTO.getTaskCategory());
		Assert.assertEquals(taskDetailOTO.getDeadline(), taskTestParameter.getNewDeadline());
		Assert.assertEquals(taskDetailOTO.getState(), BCnTaskState.OPEN);
		Assert.assertNotNull(taskDetailOTO.getResponsibleUser());

		Assert.assertEquals(taskDetailOTO.getDescription(), taskDescription);

		if (documentId == null) {
			Assert.assertNull(taskDetailOTO.getDocument());
		}
		else {
			Assert.assertNotNull(taskDetailOTO.getDocument());
			Assert.assertEquals(taskDetailOTO.getDocument().getId(), documentId);
		}

		BCiTaskStateOTO[] availableStates = taskDetailOTO.getAvailableStates();
		Assert.assertEquals(availableStates.length, BCnTaskState.values().length);

		for (BCiTaskStateOTO taskStateOTO : availableStates) {
			Assert.assertEquals(taskStateOTO.getPermissionLevel(), BCnPermissionLevel.ENABLED);
		}
	}

	/**
	 * Tests {@link BCiTaskFacade#modifyTask(BCiChangedTaskITO)}
	 *
	 * @throws Exception Exception
	 */
	@Test
	public void testModifyTask() throws Exception {

		BCiMethodCallResult<BCiTaskDetailOTO> taskDetailResult = BCsAssert.assertMethodCall(() -> {
			BCiTaskDetailOTO taskDetailOTO = taskFacade.getTaskDetail(taskTestParameter.getTaskId());
			return taskDetailOTO;
		}, taskTestParameter.getExpectedExceptions().getExpectedViewDetailException());

		if (taskDetailResult.isTestSkipped()) {
			return;
		}

		BCiTaskDetailOTO oldTaskDetailOTO = taskDetailResult.getResult();
		int oldTaskHistoryListSize = oldTaskDetailOTO.getTaskHistoryList().size();
		BCiKeyValueOTO<BCcDataId, String> oldDocumentOTO = oldTaskDetailOTO.getDocument();

		final String taskComment = "Test comment";

		BCcDataId documentId;
		Integer newDocumentSize = taskTestParameter.getNewDocumentSize();
		if (newDocumentSize == null) {
			documentId = null;
		}
		else {
			documentId = generateAndUploadDocument(newDocumentSize);
		}

		Date deadline;
		BCnPermissionLevel deadlineModificationPermissionLevel = oldTaskDetailOTO.getDeadlineModificationPermissionLevel();
		if (BCnPermissionLevel.ENABLED.equals(deadlineModificationPermissionLevel)) {
			deadline = taskTestParameter.getNewDeadline();
		}
		else {
			deadline = oldTaskDetailOTO.getDeadline();
		}

		BCcDataId dealerId;
		BCnPermissionLevel dealerModificationPermissionLevel = oldTaskDetailOTO.getDealerModificationPermissionLevel();
		if (BCnPermissionLevel.ENABLED.equals(dealerModificationPermissionLevel)) {
			dealerId = taskTestParameter.getNewTaskDealerId();
		}
		else {
			BCiKeyValueOTO<BCcDataId, String> dealerOTO = oldTaskDetailOTO.getDealer();
			dealerId = dealerOTO == null ? null : dealerOTO.getId();
		}

		BCcDataId taskCategoryId;
		BCnPermissionLevel taskCategoryModificationPermissionLevel = oldTaskDetailOTO.getTaskCategoryModificationPermissionLevel();
		if (BCnPermissionLevel.ENABLED.equals(taskCategoryModificationPermissionLevel)) {
			taskCategoryId = taskTestParameter.getNewTaskTaskCategoryId();
		}
		else {
			BCiKeyValueOTO<BCcDataId, String> taskCategoryOTO = oldTaskDetailOTO.getTaskCategory();
			taskCategoryId = taskCategoryOTO == null ? null : taskCategoryOTO.getId();
		}

		String taskDescription;
		BCnPermissionLevel descriptionModificationPermissionLevel = oldTaskDetailOTO.getDescriptionModificationPermissionLevel();
		if (BCnPermissionLevel.ENABLED.equals(descriptionModificationPermissionLevel)) {
			taskDescription = "Modified description";
		}
		else {
			taskDescription = oldTaskDetailOTO.getDescription();
		}

		final BCigdChangedTaskITO changedTaskITO = new BCcgdChangedTaskITO();
		changedTaskITO.setTaskId(taskTestParameter.getTaskId());
		changedTaskITO.setDealerId(dealerId);
		changedTaskITO.setTaskCategoryId(taskCategoryId);
		changedTaskITO.setDeadline(deadline);
		changedTaskITO.setState(taskTestParameter.getNewTaskState());
		changedTaskITO.setResponsibleUserId(taskTestParameter.getNewResponsibleUserId());
		changedTaskITO.setDescription(taskDescription);
		changedTaskITO.setComment(taskComment);
		changedTaskITO.setDocumentId(documentId);
		changedTaskITO.setChangeTimestamp(oldTaskDetailOTO.getChangeTimestamp());

		BCiMethodCallResult<Void> modifyTaskResult = BCsAssert.assertMethodCall(
				() -> taskFacade.modifyTask(changedTaskITO),
				taskTestParameter.getExpectedExceptions().getExpectedModificationException());
		if (modifyTaskResult.isTestSkipped()) {
			return;
		}

		BCiTaskDetailOTO taskDetailOTO = taskFacade.getTaskDetail(taskTestParameter.getTaskId());
		Assert.assertNotNull(taskDetailOTO);

		Assert.assertEquals(taskDetailOTO.getDeadline(), deadline);
		Assert.assertEquals(taskDetailOTO.getState(), taskTestParameter.getNewTaskState());
		Assert.assertNotNull(taskDetailOTO.getResponsibleUser());
		Assert.assertEquals(taskDetailOTO.getDescription(), taskDescription);

		Assert.assertEquals(taskDetailOTO.getComment(), taskComment);

		Assert.assertEquals(taskDetailOTO.getTaskHistoryList().size(), oldTaskHistoryListSize + 1);
		if (documentId == null) {
			Assert.assertEquals(taskDetailOTO.getDocument(), oldDocumentOTO);
		}
		else {
			Assert.assertNotNull(taskDetailOTO.getDocument());
			Assert.assertEquals(taskDetailOTO.getDocument().getId(), documentId);
		}
	}

	/**
	 * Tests {@link BCiTaskFacade#deleteTask(BCcDataId)}
	 */
	@Test
	public void testDeleteTask() {

		BCiMethodCallResult<Void> deleteTaskResult = BCsAssert.assertMethodCall(
				() -> taskFacade.deleteTask(taskTestParameter.getTaskId()),
				taskTestParameter.getExpectedExceptions().getExpectedDeletionException());
		if (deleteTaskResult.isTestSkipped()) {
			return;
		}

		BCsAssert.assertMethodCall(() -> {
			taskFacade.getTaskDetail(taskTestParameter.getTaskId());
		}, BCxDataNotFoundException.class);
	}

	/**
	 * Tests {@link BCiTaskFacade#getAvailableTaskCategoryList()}
	 */
	@Test
	public void testGetAvailableTaskCategoryList() {

		List<BCiKeyValueOTO<BCcDataId, String>> availableTaskCategoryList = taskFacade.getAvailableTaskCategoryList();
		Assert.assertNotNull(availableTaskCategoryList);
	}

	@Override
	protected BCiCommonTestParameter getTestParameter() {
		return taskTestParameter;
	}

}
