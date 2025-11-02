package com.bcpraha.prj.psafs.bl.facade.task;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.param.BCiExpectedExceptions;
import com.bcpraha.prj.psafs.bl.common.param.BCcCommonTestParameter;
import com.bcpraha.prj.psafs.bl.common.system.BCiUserTestParameter;
import com.bcpraha.prj.psafs.bl.common.task.BCnTaskState;


/**
 * <p>Title: {@link BCcTaskTestParameter}</p>
 * <p>Description: Task test parameter</p>
 * <p>Copyright: Copyright (c) 2013 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @date 6.2.2013 23:34:22
 * @version $Rev$
 *
 */
public class BCcTaskTestParameter extends BCcCommonTestParameter implements BCiTaskTestParameter {

	private final Integer expectedTaskCount;
	private final BCcDataId taskId;
	private final Date newDeadline;
	private final BCnTaskState newTaskState;
	private final BCcDataId newResponsibleUserId;
	private final Integer newDocumentSize;
	private final BCcDataId newTaskDealerId;
	private final BCcDataId newTaskTaskCategoryId;
	private final BCiExpectedExceptions expectedExceptions;

	/**
	 * Constructs {@link BCcTaskTestParameter}
	 * @param aUser Test user
	 * @param aExpectedTaskCount Expected number of tasks
	 * @param aTaskId Task identifier 
	 * @param aNewDeadline New deadline value
	 * @param aNewTaskState New task state value
	 * @param aNewResponsibleUserId Identifier of the new responsible user
	 * @param aNewDocumentSize Size of the new document
	 * @param aNewTaskDealerId Identifier of dealer for new task
	 * @param aNewTaskTaskCategoryId Identifier of task category for new task
	 * @param aExpectedExceptions Expected exceptions
	 */
	public BCcTaskTestParameter(
			BCiUserTestParameter aUser,
			Integer aExpectedTaskCount,
			BCcDataId aTaskId,
			Date aNewDeadline,
			BCnTaskState aNewTaskState,
			BCcDataId aNewResponsibleUserId,
			Integer aNewDocumentSize,
			BCcDataId aNewTaskDealerId,
			BCcDataId aNewTaskTaskCategoryId,
			BCiExpectedExceptions aExpectedExceptions) {
		super(aUser);
		this.expectedTaskCount = aExpectedTaskCount;
		this.taskId = aTaskId;
		this.newDeadline = aNewDeadline;
		this.newTaskState = aNewTaskState;
		this.newResponsibleUserId = aNewResponsibleUserId;
		this.newDocumentSize = aNewDocumentSize;
		this.newTaskDealerId = aNewTaskDealerId;
		this.newTaskTaskCategoryId = aNewTaskTaskCategoryId;
		this.expectedExceptions = aExpectedExceptions;
	}

	@Override
	public Integer getExpectedTaskCount() {
		return expectedTaskCount;
	}

	@Override
	public BCcDataId getTaskId() {
		return taskId;
	}

	@Override
	public Date getNewDeadline() {
		return newDeadline;
	}

	@Override
	public BCnTaskState getNewTaskState() {
		return newTaskState;
	}

	@Override
	public BCcDataId getNewResponsibleUserId() {
		return newResponsibleUserId;
	}

	@Override
	public Integer getNewDocumentSize() {
		return newDocumentSize;
	}

	@Override
	public BCcDataId getNewTaskDealerId() {
		return newTaskDealerId;
	}

	@Override
	public BCcDataId getNewTaskTaskCategoryId() {
		return newTaskTaskCategoryId;
	}

	@Override
	public BCiExpectedExceptions getExpectedExceptions() {
		return this.expectedExceptions;
	}
}
