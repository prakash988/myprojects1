package com.bcpraha.prj.psafs.dal.eo.system;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.validation.constraints.Size;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcTaskExecutorEO}
 * </p>
 * <p>
 * Description: Task executor EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.jurcik
 * @date 09.02.2024 9:55
 */
@Entity
@Table(name = BCcgMetadata.DSY_TASK_EXECUTOR_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DSY_TASK_EXECUTOR_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DSY_TASK_EXECUTOR_ENTITY.SEQUENCE_NAME)
})
public class BCcTaskExecutorEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DSY_TASK_EXECUTOR_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSY_TASK_EXECUTOR_ENTITY.TASK_EXECUTOR_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DSY_TASK_EXECUTOR_ENTITY.TASK_EXECUTOR_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_TASK_EXECUTOR_ENTITY.TASK_EXECUTOR_ID_NULLABLE, unique = true)
	private BCcDataId taskExecutorId;

	@Nullable(BCcgMetadata.DSY_TASK_EXECUTOR_ENTITY.EXECUTOR_NAME_NULLABLE)
	@Size(max = BCcgMetadata.DSY_TASK_EXECUTOR_ENTITY.EXECUTOR_NAME_LENGTH)
	@Column(name = BCcgMetadata.DSY_TASK_EXECUTOR_ENTITY.EXECUTOR_NAME_FIELD_NAME, nullable = BCcgMetadata.DSY_TASK_EXECUTOR_ENTITY.EXECUTOR_NAME_NULLABLE, length = BCcgMetadata.DSY_TASK_EXECUTOR_ENTITY.EXECUTOR_NAME_LENGTH)
	private String executorName;

	@Nullable(BCcgMetadata.DSY_TASK_EXECUTOR_ENTITY.LAST_CHECKIN_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DSY_TASK_EXECUTOR_ENTITY.LAST_CHECKIN_AT_FIELD_NAME, nullable = BCcgMetadata.DSY_TASK_EXECUTOR_ENTITY.LAST_CHECKIN_AT_NULLABLE)
	private Date lastCheckinAt;

	/**
	 * {@link BCcTaskExecutorEO}
	 */
	public BCcTaskExecutorEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getTaskExecutorId();
	}

	/**
	 * @return the taskExecutorId
	 */
	public BCcDataId getTaskExecutorId() {
		return taskExecutorId;
	}

	/**
	 * @return the executorName
	 */
	public String getExecutorName() {
		return executorName;
	}

	/**
	 * @param aExecutorName the executorName
	 */
	public void setExecutorName(String aExecutorName) {
		executorName = aExecutorName;
	}

	/**
	 * @return the lastCheckinAt
	 */
	public Date getLastCheckinAt() {
		return lastCheckinAt;
	}

	/**
	 * @param aLastCheckinAt the lastCheckinAt
	 */
	public void setLastCheckinAt(Date aLastCheckinAt) {
		lastCheckinAt = aLastCheckinAt;
	}
}
