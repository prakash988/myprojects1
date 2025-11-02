package com.bcpraha.prj.psafs.bl.core.task;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import javax.annotation.PostConstruct;

import org.apache.commons.lang3.tuple.Pair;
import org.hibernate.LockMode;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeansException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.spring.orm.concurrency.BCiTransactionalConcurrencyMediator;
import com.bcpraha.common.spring.orm.util.BCsConcurrencyUtils;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.task.BCnTaskState;
import com.bcpraha.prj.psafs.bl.common.task.BCnTaskType;
import com.bcpraha.prj.psafs.bl.core.common.BCiTransactionalOptimisticConcurrencyMediator;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionCoreService;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcTaskEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcTaskExecutorEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserSessionEO;

/**
 * <p>
 * Title: {@link BCcTaskManager}
 * </p>
 * <p>
 * Description: Task manager
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 06.02.2024 14:39
 */
public class BCcTaskManager implements BCiTaskManager, ApplicationContextAware {

	private static final long TASK_EXECUTOR_LIFE_SPAN = 600000L;
	public static final int EXECUTION_PAGE_SIZE = 100;
	public static final int EXECUTION_BUFFER_SIZE = 10;

	private BCcDataId taskExecutorId;

	private Map<BCnTaskType, BCiTaskDetail<?>> taskMap;

	private ApplicationContext applicationContext;

	@Autowired
	private BCiSessionCoreService sessionCoreService;

	@Autowired
	private BCiTransactionalConcurrencyMediator transactionalConcurrencyMediator;

	@Autowired
	private BCiTransactionalOptimisticConcurrencyMediator transactionalOptimisticConcurrencyMediator;

	@Autowired
	private BCiDaoManager daoManager;

	@Autowired
	private BCiTaskDetailSerializer taskDetailSerializer;

	private final Logger log = LoggerFactory.getLogger(BCcTaskManager.class);

	/**
	 * Initializes the external system provider
	 */
	@PostConstruct
	protected void initialize() {
		initNewTaskExecutorWithTransaction();
		initAndLoadTaskMap();
	}

	protected void initNewTaskExecutorWithTransaction() {
		transactionalConcurrencyMediator.execute(
				this::initExecutor,
				BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND,
				"Task executor creation"
		);
	}

	protected synchronized void initExecutor() {

		log.info("Initializing new task executor...");

		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcTaskExecutorEO taskExecutorEO = new BCcTaskExecutorEO();
		taskExecutorEO.setExecutorName(BCsCommonUtils.resolveServerInfo());
		taskExecutorEO.setLastCheckinAt(BCsDateTimeUtils.createCurrentDate());
		systemDAO.insertTaskExecutor(taskExecutorEO);
		setTaskExecutorId(taskExecutorEO.getTaskExecutorId());

		log.info("Task Executor initialized: {}", taskExecutorId);
	}

	private void initAndLoadTaskMap() {
		@SuppressWarnings("rawtypes")
		Map<String, BCiTaskDetail> taskBeans = applicationContext.getBeansOfType(BCiTaskDetail.class);
		taskMap = taskBeans.values().stream().collect(Collectors.toUnmodifiableMap(
				BCiTaskDetail::getScheduledTaskType,
				e -> (BCiTaskDetail<?>) e));
	}

	@Override
	public <T extends Serializable> BCcDataId scheduleTask(
			BCiSessionUser aSessionUser,
			BCiTaskDetail<T> aTaskDetail,
			T aTaskParameter) {

		BCiTaskDetail<?> scheduledTask = taskMap.get(aTaskDetail.getScheduledTaskType());
		if (scheduledTask == null) {
			throw new IllegalStateException("Unregistered task type: " + aTaskDetail.getScheduledTaskType());
		}

		BCcDataId newTaskId = createNewTask(aSessionUser, aTaskDetail, aTaskParameter);
		getLog().info("Task created [" + newTaskId + "] Parameters [" + aTaskParameter + "]");
		return newTaskId;
	}

	private <T extends Serializable> BCcDataId createNewTask(
			BCiSessionUser aSessionUser,
			BCiTaskDetail<T> aTaskDetail,
			T aTaskParameter) {

		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCcUserSessionEO userSessionEO = systemDAO.getUserSession(aSessionUser.getUserSessionId(), LockMode.NONE);
		Date currentDate = BCsDateTimeUtils.createCurrentDate();

		byte[] parameter = taskDetailSerializer.encodeTaskParameter(aTaskDetail, aTaskParameter);
		BCcTaskEO taskEO = new BCcTaskEO();
		taskEO.setTaskType(aTaskDetail.getScheduledTaskType());
		taskEO.setTaskState(BCnTaskState.CREATED);
		taskEO.setTaskExecutor(null);
		taskEO.setUserSession(userSessionEO);
		taskEO.setEncodedParameters(parameter);
		taskEO.setCreatedAt(currentDate);
		taskEO.setScheduledAt(null);
		taskEO.setStartedAt(null);
		taskEO.setPerformedAt(null);
		taskEO.setTaskResult(null);

		systemDAO.insertTask(taskEO);
		return taskEO.getTaskId();
	}

	@Override
	public void executeTask(BCcDataId aTaskId) {

		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		Throwable exception = null;

		log.info("Task execution starting - {}", aTaskId);

		try {
			transactionalConcurrencyMediator.execute(() -> {

				BCcTaskEO taskEO = systemDAO.getTask(aTaskId, LockMode.PESSIMISTIC_WRITE);
				BCcTaskExecutorEO taskExecutorEO = systemDAO.getTaskExecutor(taskExecutorId, LockMode.NONE);

				updateTaskState(taskEO, BCnTaskState.RUNNING, BCnTaskState.WAITING);
				taskEO.setTaskExecutor(taskExecutorEO);

			}, BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND, "Preparing task for execution");
		}
		catch (Throwable aException) {

			log.error("Task preparation failed, reseting task. [" + aTaskId + "]", aException);
			transactionalConcurrencyMediator.execute(
					() -> resetTask(aTaskId),
					BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND,
					"Reseting task" + aTaskId);
			return;
		}

		Authentication originalAuthentication = SecurityContextHolder.getContext().getAuthentication();
		try {
			Pair<BCiTaskDetail<?>, byte[]> taskDetailAndStringParameter = transactionalConcurrencyMediator.execute(
					() -> {

						BCcTaskEO taskEO = systemDAO.getTask(aTaskId, LockMode.NONE);
						sessionCoreService.login(taskEO.getUserSession().getUserSessionId());

						BCiTaskDetail<?> taskDetail = taskMap.get(taskEO.getTaskType());
						if (taskDetail == null) {
							throw new IllegalStateException("No task detail available for type: " + taskEO.getTaskType());
						}

						return Pair.of(taskDetail, taskEO.getEncodedParameters());

					},
					BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND,
					"Retrieving task details before execution");

			executeTask(taskDetailAndStringParameter.getKey(), taskDetailAndStringParameter.getValue());

			log.info("Task execution finished.");
		}
		catch (Throwable ex) {
			exception = ex;
			log.error("Task execution failed,[" + aTaskId + "]", ex);
		}
		finally {
			Throwable finalException = exception;
			transactionalConcurrencyMediator.execute(
					() -> {
						BCcTaskEO taskEO = systemDAO.getTask(aTaskId, LockMode.PESSIMISTIC_WRITE);

						if (finalException == null) {
							taskEO.setTaskResult(null);
							updateTaskState(taskEO, BCnTaskState.DONE, BCnTaskState.RUNNING);
						}
						else {
							taskEO.setTaskResult(finalException.toString());
							updateTaskState(taskEO, BCnTaskState.ERROR, BCnTaskState.RUNNING);
						}
						taskEO.setTaskExecutor(null);

					},
					BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND,
					"Task" + aTaskId + " execution finished");

			SecurityContextHolder.getContext().setAuthentication(originalAuthentication);
		}
	}

	private <T extends Serializable> void executeTask(BCiTaskDetail<T> aTaskDetail, byte[] aEncodedValue) {
		T taskParameter = taskDetailSerializer.decodeTaskParameter(aTaskDetail, aEncodedValue);
		aTaskDetail.executeTask(taskParameter);
	}

	private void updateTaskState(BCcTaskEO aTaskEO, BCnTaskState aNewTaskState, BCnTaskState... aExpectedCurrentStates) {
		if (aExpectedCurrentStates.length > 0 && Arrays.stream(aExpectedCurrentStates).noneMatch(e -> e.equals(aTaskEO.getTaskState()))) {
			throw new IllegalStateException("Executed task lies in the unexpected state: " + aTaskEO.getTaskState());
		}

		aTaskEO.setTaskState(aNewTaskState);
		Date currentDate = BCsDateTimeUtils.createCurrentDate();

		switch (aNewTaskState) {
		case CREATED:
			aTaskEO.setCreatedAt(currentDate);
			aTaskEO.setScheduledAt(null);
			aTaskEO.setStartedAt(null);
			aTaskEO.setPerformedAt(null);
			break;
		case WAITING:
			aTaskEO.setScheduledAt(currentDate);
			aTaskEO.setStartedAt(null);
			aTaskEO.setPerformedAt(null);
			break;
		case RUNNING:
			aTaskEO.setStartedAt(currentDate);
			aTaskEO.setPerformedAt(null);
			break;
		case DONE:
		case ERROR:
			aTaskEO.setPerformedAt(currentDate);
			break;
		default:
			throw new IllegalStateException("Unexpected task state: " + aNewTaskState);
		}
	}

	/**
	 * Keeps executor alive (= either creates new executor or sets last checkin date to current date)
	 */
	@Scheduled(fixedDelayString = "300000")
	public void keepAlive() {
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		transactionalConcurrencyMediator.execute(() -> {
					BCcTaskExecutorEO taskExecutor = systemDAO.findTaskExecutor(taskExecutorId, LockMode.PESSIMISTIC_WRITE);
					if (taskExecutor == null) {
						initExecutor();
					}
					else {
						taskExecutor.setLastCheckinAt(BCsDateTimeUtils.createCurrentDate());
					}
				}, BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND,
				"Keep executor alive"
		);

	}

	/**
	 * Recovers stale tasks:
	 * 1) Get all outdated executors
	 * 2) Reset all tasks connected to these executors
	 * 3) Delete those outdated executors
	 */
	@Override
	public void executeTasksRecovery() {

		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		List<BCcDataId> outdatedExecutors = transactionalConcurrencyMediator.execute(
				() -> systemDAO.getTaskExecutorList(resolveCurrentDateMinusTaskExecutorLifeSpan()).stream()
						.map(BCcTaskExecutorEO::getTaskExecutorId)
						.collect(Collectors.toList()),
				BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND,
				"Get task executors");

		if (outdatedExecutors.isEmpty()) {
			return;
		}
		log.info("Outdated task executors found: {}", outdatedExecutors);

		outdatedExecutors.forEach(e -> BCsConcurrencyUtils.executeInPagedBatch(
						(BCcDataId aLastTaskId, Integer aRecordCount) -> systemDAO.getTaskIdList(List.of(e), null, aLastTaskId, aRecordCount),
						(aTaskId) -> {
							log.info("Resetting task {}", aTaskId);
							resetTask(aTaskId);
						},
						EXECUTION_PAGE_SIZE,
						EXECUTION_BUFFER_SIZE,
						transactionalOptimisticConcurrencyMediator,
						BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND
				)
		);

		transactionalOptimisticConcurrencyMediator.execute(
				() -> outdatedExecutors.forEach((e) -> {
							log.info("Deleting executor: {}", e);
							BCcTaskExecutorEO taskExecutorEO = systemDAO.getTaskExecutor(e, LockMode.NONE);
							systemDAO.deleteTaskExecutor(taskExecutorEO);
						}
				),
				BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND,
				"Delete redundant task executors"
		);

		log.info("Task recovery finished.");

	}

	private void resetTask(BCcDataId aTaskId) {
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCcTaskEO taskEO = systemDAO.getTask(aTaskId, LockMode.PESSIMISTIC_WRITE);
		updateTaskState(taskEO, BCnTaskState.CREATED, BCnTaskState.values());
		taskEO.setTaskExecutor(null);
		taskEO.setTaskResult(null);
	}

	private Date resolveCurrentDateMinusTaskExecutorLifeSpan() {
		return new Date(BCsDateTimeUtils.getDateMillis(BCsDateTimeUtils.createCurrentDate()) - TASK_EXECUTOR_LIFE_SPAN);
	}

	@Override
	public void setApplicationContext(ApplicationContext aApplicationContext) throws BeansException {
		applicationContext = aApplicationContext;
	}

	/**
	 * @return the taskExecutorId
	 */
	protected BCcDataId getTaskExecutorId() {
		return taskExecutorId;
	}

	/**
	 * @param aTaskExecutorId the taskExecutorId
	 */
	protected void setTaskExecutorId(BCcDataId aTaskExecutorId) {
		taskExecutorId = aTaskExecutorId;
	}

	/**
	 * @return the daoManager
	 */
	protected BCiDaoManager getDaoManager() {
		return daoManager;
	}

	/**
	 * @return the log
	 */
	protected Logger getLog() {
		return log;
	}
}
