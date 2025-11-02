package com.bcpraha.prj.psafs.dal.eo.system;

import java.util.Date;

import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.psafs.bl.common.task.BCnTaskState;
import com.bcpraha.prj.psafs.bl.common.task.BCnTaskType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.system.BCcTaskStateEnumUserType;
import com.bcpraha.prj.psafs.dal.common.system.BCcTaskTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcTaskEO}
 * </p>
 * <p>
 * Description: Task EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.jurcik
 * @date 08.02.2024 15:06
 */
@Entity
@Table(name = BCcgMetadata.DSY_TASK_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DSY_TASK_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DSY_TASK_ENTITY.SEQUENCE_NAME)
})
public class BCcTaskEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DSY_TASK_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSY_TASK_ENTITY.TASK_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DSY_TASK_ENTITY.TASK_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_TASK_ENTITY.TASK_ID_NULLABLE, unique = true)
	private BCcDataId taskId;

	@Nullable(BCcgMetadata.DSY_TASK_ENTITY.TASK_TYPE_CODE_NULLABLE)
	@Type(type = BCcTaskTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DSY_TASK_ENTITY.TASK_TYPE_CODE_FIELD_NAME, nullable = BCcgMetadata.DSY_TASK_ENTITY.TASK_TYPE_CODE_NULLABLE, length = BCcgMetadata.DSY_TASK_ENTITY.TASK_TYPE_CODE_LENGTH)
	private BCnTaskType taskType;

	@Nullable(BCcgMetadata.DSY_TASK_ENTITY.TASK_STATE_NULLABLE)
	@Type(type = BCcTaskStateEnumUserType.PATH)
	@Column(name = BCcgMetadata.DSY_TASK_ENTITY.TASK_STATE_FIELD_NAME, nullable = BCcgMetadata.DSY_TASK_ENTITY.TASK_STATE_NULLABLE, length = BCcgMetadata.DSY_TASK_ENTITY.TASK_STATE_LENGTH)
	private BCnTaskState taskState;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSY_TASK_ENTITY.TASK_EXECUTOR_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSY_TASK_ENTITY.TASK_EXECUTOR_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_TASK_ENTITY.TASK_EXECUTOR_ID_NULLABLE)
	private BCcTaskExecutorEO taskExecutor;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSY_TASK_ENTITY.USER_SESSION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSY_TASK_ENTITY.USER_SESSION_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_TASK_ENTITY.USER_SESSION_ID_NULLABLE)
	private BCcUserSessionEO userSession;

	@Basic(fetch = FetchType.LAZY)
	@Column(name = BCcgMetadata.DSY_TASK_ENTITY.ENCODED_PARAMETERS_FIELD_NAME, nullable = BCcgMetadata.DSY_TASK_ENTITY.ENCODED_PARAMETERS_NULLABLE)
	private byte[] encodedParameters;

	@Nullable(BCcgMetadata.DSY_TASK_ENTITY.CREATED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DSY_TASK_ENTITY.CREATED_AT_FIELD_NAME, nullable = BCcgMetadata.DSY_TASK_ENTITY.CREATED_AT_NULLABLE)
	private Date createdAt;

	@Nullable(BCcgMetadata.DSY_TASK_ENTITY.SCHEDULED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DSY_TASK_ENTITY.SCHEDULED_AT_FIELD_NAME, nullable = BCcgMetadata.DSY_TASK_ENTITY.SCHEDULED_AT_NULLABLE)
	private Date scheduledAt;

	@Nullable(BCcgMetadata.DSY_TASK_ENTITY.STARTED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DSY_TASK_ENTITY.STARTED_AT_FIELD_NAME, nullable = BCcgMetadata.DSY_TASK_ENTITY.STARTED_AT_NULLABLE)
	private Date startedAt;

	@Nullable(BCcgMetadata.DSY_TASK_ENTITY.PERFORMED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DSY_TASK_ENTITY.PERFORMED_AT_FIELD_NAME, nullable = BCcgMetadata.DSY_TASK_ENTITY.PERFORMED_AT_NULLABLE)
	private Date performedAt;

	@Nullable(BCcgMetadata.DSY_TASK_ENTITY.TASK_RESULT_NULLABLE)
	@Column(name = BCcgMetadata.DSY_TASK_ENTITY.TASK_RESULT_FIELD_NAME, nullable = BCcgMetadata.DSY_TASK_ENTITY.TASK_RESULT_NULLABLE)
	private String taskResult;

	@Override
	protected Object getBusinessKey() {
		return getTaskId();
	}

	/**
	 * @return the taskId
	 */
	public BCcDataId getTaskId() {
		return taskId;
	}

	/**
	 * @return the taskType
	 */
	public BCnTaskType getTaskType() {
		return taskType;
	}

	/**
	 * @param aTaskType the taskType
	 */
	public void setTaskType(BCnTaskType aTaskType) {
		taskType = aTaskType;
	}

	/**
	 * @return the taskState
	 */
	public BCnTaskState getTaskState() {
		return taskState;
	}

	/**
	 * @param aTaskState the taskState
	 */
	public void setTaskState(BCnTaskState aTaskState) {
		taskState = aTaskState;
	}

	/**
	 * @return the taskExecutor
	 */
	public BCcTaskExecutorEO getTaskExecutor() {
		return taskExecutor;
	}

	/**
	 * @param aTaskExecutor the taskExecutor
	 */
	public void setTaskExecutor(BCcTaskExecutorEO aTaskExecutor) {
		taskExecutor = aTaskExecutor;
	}

	/**
	 * @return the userSession
	 */
	public BCcUserSessionEO getUserSession() {
		return userSession;
	}

	/**
	 * @param aUserSession the userSession
	 */
	public void setUserSession(BCcUserSessionEO aUserSession) {
		userSession = aUserSession;
	}

	/**
	 * @return the encodedParameters
	 */
	public byte[] getEncodedParameters() {
		return encodedParameters;
	}

	/**
	 * @param aEncodedParameters the encodedParameters
	 */
	public void setEncodedParameters(byte[] aEncodedParameters) {
		encodedParameters = aEncodedParameters;
	}

	/**
	 * @return the createdAt
	 */
	public Date getCreatedAt() {
		return createdAt;
	}

	/**
	 * @param aCreatedAt the createdAt
	 */
	public void setCreatedAt(Date aCreatedAt) {
		createdAt = aCreatedAt;
	}

	/**
	 * @return the scheduledAt
	 */
	public Date getScheduledAt() {
		return scheduledAt;
	}

	/**
	 * @param aScheduledAt the scheduledAt
	 */
	public void setScheduledAt(Date aScheduledAt) {
		scheduledAt = aScheduledAt;
	}

	/**
	 * @return the startedAt
	 */
	public Date getStartedAt() {
		return startedAt;
	}

	/**
	 * @param aStartedAt the startedAt
	 */
	public void setStartedAt(Date aStartedAt) {
		startedAt = aStartedAt;
	}

	/**
	 * @return the performedAt
	 */
	public Date getPerformedAt() {
		return performedAt;
	}

	/**
	 * @param aPerformedAt the performedAt
	 */
	public void setPerformedAt(Date aPerformedAt) {
		performedAt = aPerformedAt;
	}

	/**
	 * @return the taskResult
	 */
	public String getTaskResult() {
		return taskResult;
	}

	/**
	 * @param aTaskResult the taskResult
	 */
	public void setTaskResult(String aTaskResult) {
		taskResult = aTaskResult;
	}
}
