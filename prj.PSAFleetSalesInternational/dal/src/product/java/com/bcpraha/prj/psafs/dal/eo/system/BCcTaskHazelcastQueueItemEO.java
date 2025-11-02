package com.bcpraha.prj.psafs.dal.eo.system;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcTaskHazelcastQueueItemEO}
 * </p>
 * <p>
 * Description: Task hazelcast queue item EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.jurcik
 * @date 09.02.2024 12:25
 */
@Entity
@Table(name = BCcgMetadata.DSY_TASK_HAZELCAST_QUEUE_ITEM_ENTITY.ENTITY_NAME)
public class BCcTaskHazelcastQueueItemEO extends BCcCommonPersistentEO {

	@Id
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSY_TASK_HAZELCAST_QUEUE_ITEM_ENTITY.TASK_HAZELCAST_QUEUE_ITEM_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DSY_TASK_HAZELCAST_QUEUE_ITEM_ENTITY.TASK_HAZELCAST_QUEUE_ITEM_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_TASK_HAZELCAST_QUEUE_ITEM_ENTITY.TASK_HAZELCAST_QUEUE_ITEM_ID_NULLABLE, unique = true)
	private BCcDataId taskHazelcastQueueItemId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSY_TASK_ENTITY.TASK_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DSY_TASK_HAZELCAST_QUEUE_ITEM_ENTITY.TASK_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_TASK_HAZELCAST_QUEUE_ITEM_ENTITY.TASK_ID_NULLABLE)
	private BCcDataId taskId;

	@Override
	protected Object getBusinessKey() {
		return getTaskHazelcastQueueItemId();
	}

	/**
	 * @return the taskHazelcastQueueItemId
	 */
	public BCcDataId getTaskHazelcastQueueItemId() {
		return taskHazelcastQueueItemId;
	}

	/**
	 * @param aTaskHazelcastQueueItemId the taskHazelcastQueueItemId
	 */
	public void setTaskHazelcastQueueItemId(BCcDataId aTaskHazelcastQueueItemId) {
		taskHazelcastQueueItemId = aTaskHazelcastQueueItemId;
	}

	/**
	 * @return the taskId
	 */
	public BCcDataId getTaskId() {
		return taskId;
	}

	/**
	 * @param aTaskId the taskId
	 */
	public void setTaskId(BCcDataId aTaskId) {
		taskId = aTaskId;
	}
}
