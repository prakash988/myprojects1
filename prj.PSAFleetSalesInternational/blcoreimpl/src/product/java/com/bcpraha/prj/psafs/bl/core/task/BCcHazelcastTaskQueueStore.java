package com.bcpraha.prj.psafs.bl.core.task;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.type.BCcEntityDependentDataId;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcTaskHazelcastQueueItemEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;
import com.hazelcast.collection.QueueStore;

/**
 * <p>
 * Title: {@link BCcHazelcastTaskQueueStore}
 * </p>
 * <p>
 * Description: Hazelcast task queue store
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 07.02.2024 23:13
 */
public class BCcHazelcastTaskQueueStore implements QueueStore<BCcDataId> {

	@Autowired
	private BCiDaoManager daoManager;

	@Override
	@Transactional(rollbackFor = Throwable.class)
	public void store(Long aKey, BCcDataId aValue) {
		insertTaskHazelcastQueueItem(aKey, aValue);
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	public void storeAll(Map<Long, BCcDataId> aMap) {
		aMap.forEach(this::insertTaskHazelcastQueueItem);
	}

	private void insertTaskHazelcastQueueItem(Long aKey, BCcDataId aValue) {

		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcDataId taskHazelcastQueueItemId = createTaskHazelcastQueueItemId(aKey);

		BCcTaskHazelcastQueueItemEO taskHazelcastQueueItemEO = new BCcTaskHazelcastQueueItemEO();
		taskHazelcastQueueItemEO.setTaskHazelcastQueueItemId(taskHazelcastQueueItemId);
		taskHazelcastQueueItemEO.setTaskId(aValue);

		systemDAO.insertTaskHazelcastQueueItem(taskHazelcastQueueItemEO);
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	public void delete(Long aKey) {

		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcDataId dataId = createTaskHazelcastQueueItemId(aKey);
		BCcTaskHazelcastQueueItemEO taskHazelcastQueueItemEO = systemDAO.getTaskHazelcastQueueItem(dataId, LockMode.PESSIMISTIC_WRITE);

		deleteTaskHazelcastQueueItem(taskHazelcastQueueItemEO);
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	public void deleteAll(Collection<Long> aKeys) {

		List<BCcTaskHazelcastQueueItemEO> taskHazelcastQueueItemList = resolveTaskHazelcastQueueItemList(aKeys);
		taskHazelcastQueueItemList.forEach(this::deleteTaskHazelcastQueueItem);

	}

	private void deleteTaskHazelcastQueueItem(BCcTaskHazelcastQueueItemEO aTaskHazelcastQueueItemEO) {
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		systemDAO.deleteTaskHazelcastQueueItem(aTaskHazelcastQueueItemEO);
	}

	@Override
	@Transactional(readOnly = true)
	public BCcDataId load(Long aKey) {

		BCcDataId hazelcastTaskQueueStoreItemId = createTaskHazelcastQueueItemId(aKey);

		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCcTaskHazelcastQueueItemEO taskHazelcastQueueItemEO = systemDAO.getTaskHazelcastQueueItem(
				hazelcastTaskQueueStoreItemId,
				LockMode.NONE);

		return taskHazelcastQueueItemEO.getTaskId();
	}

	@Override
	@Transactional(readOnly = true)
	public Map<Long, BCcDataId> loadAll(Collection<Long> aKeys) {

		List<BCcTaskHazelcastQueueItemEO> taskHazelcastQueueItemList = resolveTaskHazelcastQueueItemList(aKeys);
		Map<Long, BCcDataId> map = taskHazelcastQueueItemList.stream()
				.collect(Collectors.toMap(e -> getLongFromId(e.getTaskHazelcastQueueItemId()), BCcTaskHazelcastQueueItemEO::getTaskId));

		return map;
	}

	private List<BCcTaskHazelcastQueueItemEO> resolveTaskHazelcastQueueItemList(Collection<Long> aKeyCollection) {

		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		Collection<BCcDataId> idList = aKeyCollection
				.stream()
				.map(BCcHazelcastTaskQueueStore::createTaskHazelcastQueueItemId)
				.collect(Collectors.toList());

		List<BCcTaskHazelcastQueueItemEO> taskHazelcastQueueItemList = systemDAO.getTaskHazelcastQueueItemList(idList);
		return taskHazelcastQueueItemList;
	}

	@Override
	@Transactional(readOnly = true)
	public Set<Long> loadAllKeys() {
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		Collection<BCcDataId> taskHazelcastQueueItemCollection = systemDAO.getTaskHazelcastQueueItemIdList();

		Set<Long> result = taskHazelcastQueueItemCollection
				.stream()
				.map(BCcHazelcastTaskQueueStore::getLongFromId)
				.collect(Collectors.toSet());
		return result;
	}

	private static BCcDataId createTaskHazelcastQueueItemId(Long aLongId) {
		return new BCcEntityDependentDataId(
				aLongId,
				BCcgMetadata.DSY_TASK_HAZELCAST_QUEUE_ITEM_ENTITY.TASK_HAZELCAST_QUEUE_ITEM_ID_ROOT_PRIMARY_KEY);
	}

	private static Long getLongFromId(BCcDataId aDataId) {
		if (aDataId == null) {
			return null;
		}

		Object id = BCcEntityDependentDataId.resolveDataIdValue(aDataId);
		Long longId = (Long) id;

		return longId;
	}

}
