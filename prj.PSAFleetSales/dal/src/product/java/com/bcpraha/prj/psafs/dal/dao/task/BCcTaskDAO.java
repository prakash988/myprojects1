package com.bcpraha.prj.psafs.dal.dao.task;

import static com.bcpraha.common.hibernate.criterion.BCsCriteriaUtils.resolvePropertyName;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.hibernate.LockMode;
import org.hibernate.criterion.Criterion;
import org.hibernate.criterion.DetachedCriteria;
import org.hibernate.criterion.Order;
import org.hibernate.criterion.ProjectionList;
import org.hibernate.criterion.Projections;
import org.hibernate.criterion.Restrictions;
import org.hibernate.transform.Transformers;
import org.springframework.stereotype.Repository;

import com.bcpraha.common.common.datalist.BCiBaseDataListOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.hibernate.criterion.BCcDetachedCriteria;
import com.bcpraha.common.hibernate.criterion.BCsRestrictions;
import com.bcpraha.common.hibernate.filter.builder.BCsFilterDAOHelper;
import com.bcpraha.common.util.filter.BCnComparisonOperator;
import com.bcpraha.common.util.filter.builder.BCiFilterFieldBuilder;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.task.BCnTaskTrafficLight;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiRecordPositionInResultSetOTO;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.common.to.task.BCcgdTaskItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.task.BCiTaskItemOTO;
import com.bcpraha.prj.psafs.dal.dao.common.BCcCommonDAO;
import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoUtils;
import com.bcpraha.prj.psafs.dal.eo.task.BCcTaskCategoryEO;
import com.bcpraha.prj.psafs.dal.eo.task.BCcTaskEO;
import com.bcpraha.prj.psafs.dal.eo.task.BCcTaskForGridEO;
import com.bcpraha.prj.psafs.dal.eo.task.BCcTaskHistoryEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;

/**
 * <p>
 * Title: {@link BCcTaskDAO}
 * </p>
 * <p>
 * Description: Task DAO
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
 * @date 5.2.2013 11:30:50
 */
@Repository
public class BCcTaskDAO extends BCcCommonDAO implements BCiTaskDAO {

	/*
	 * Map of specific filter builders for Task list.
	 */
	private static final Map<String, BCiFilterFieldBuilder<Criterion, ?>> TASK_GRID_FIELD_BUILDER_MAP = new HashMap<>();

	static {
		BCiFilterFieldBuilder<Criterion, BCnTaskTrafficLight> taskTrafficLightFieldBuilder = (aFieldName, aComparisonOperator, aRightValue, aIsNegation, aIsCaseInsensitive) -> {

			Criterion result = null;
			if (BCnTaskTrafficLight.UNRESOLVED.equals(aRightValue.getValue())) {
				if (BCnComparisonOperator.EQUALS.equals(aComparisonOperator)) {
					result = Restrictions.not(Restrictions.eq(BCcgTOMetadata.TASK_TASK_ITEM_OTO.TRAFFIC_LIGHT, BCnTaskTrafficLight.NONE));
				}
				else {
					throw new IllegalArgumentException("Operator is not supported! [" + aComparisonOperator + "]");
				}

				if (aIsNegation) {
					result = Restrictions.not(result);
				}
			}
			return result;
		};

		TASK_GRID_FIELD_BUILDER_MAP.put(BCcgTOMetadata.TASK_TASK_ITEM_OTO.TRAFFIC_LIGHT, taskTrafficLightFieldBuilder);
	}

	@Override
	public BCcTaskCategoryEO getTaskCategory(BCcDataId aTaskCategoryId, LockMode aLockMode) {
		BCcTaskCategoryEO taskCategoryEO = resolveData(BCcTaskCategoryEO.class, aTaskCategoryId, aLockMode);
		return taskCategoryEO;
	}

	@Override
	public BCcTaskCategoryEO findTaskCategory(BCcDataId aMandantId, String aTaskCategoryName) {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcTaskCategoryEO.class, "tc");

		criteria.add(Restrictions.eq(
				resolvePropertyName(
						"tc",
						BCcgEntityMetadata.TASK_CATEGORY_EO.MANDANT,
						BCcgEntityMetadata.MANDANT_EO.MANDANT_ID),
				aMandantId));
		criteria.add(Restrictions.eq(resolvePropertyName("tc", BCcgEntityMetadata.TASK_CATEGORY_EO.TASK_CATEGORY_NAME), aTaskCategoryName));

		BCcTaskCategoryEO taskCategoryEO = findUniqueByCriteria(BCcTaskCategoryEO.class, false, criteria);

		return taskCategoryEO;
	}

	@Override
	public BCcTaskCategoryEO insertTaskCategory(BCcTaskCategoryEO aTaskCategoryEO) {
		BCcTaskCategoryEO taskCategoryEO = insertData(aTaskCategoryEO, true);
		return taskCategoryEO;
	}

	@Override
	public void deleteTaskCategory(BCcTaskCategoryEO aTaskCategoryEO) {
		deleteData(aTaskCategoryEO);
	}

	@Override
	public List<BCcTaskCategoryEO> getTaskCategoryList(BCcDataId aMandantId) {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcTaskCategoryEO.class, "tc");

		if (aMandantId != null) {
			criteria.add(Restrictions.eq(
					resolvePropertyName(
							"tc",
							BCcgEntityMetadata.TASK_CATEGORY_EO.MANDANT,
							BCcgEntityMetadata.MANDANT_EO.MANDANT_ID),
					aMandantId));
		}

		List<BCcTaskCategoryEO> recordList = findAll(criteria);
		return recordList;
	}

	@Override
	public boolean resolveIsTaskCategoryUsed(BCcDataId aTaskCategoryId) {
		boolean referenced = BCsCommonDaoUtils.resolveIsDataReferenced(
				new Class<?>[] { BCcTaskEO.class },
				new String[] { BCcgEntityMetadata.TASK_EO.TASK_CATEGORY, },
				BCcgEntityMetadata.TASK_CATEGORY_EO.TASK_CATEGORY_ID,
				aTaskCategoryId,
				getHibernateTemplate());

		return referenced;
	}

	@Override
	public BCcTaskEO getTask(BCcDataId aTaskId, LockMode aLockMode) {
		BCcTaskEO taskEO = resolveData(BCcTaskEO.class, aTaskId, aLockMode);
		return taskEO;
	}

	@Override
	public BCcTaskEO insertTask(BCcTaskEO aTaskEO, BCcTaskHistoryEO aTaskHistoryEO) {

		BCcTaskEO taskEO = insertData(aTaskEO, true);

		aTaskHistoryEO.setTask(aTaskEO);
		insertData(aTaskHistoryEO, false);

		taskEO.setLastTaskHistory(aTaskHistoryEO);
		taskEO.getTaskHistoryCollection().add(aTaskHistoryEO);

		return taskEO;
	}

	@Override
	public void updateTask(BCcTaskEO aTaskEO, BCcTaskHistoryEO aTaskHistoryEO) {

		aTaskHistoryEO.setTask(aTaskEO);
		insertData(aTaskHistoryEO, false);

		aTaskEO.setLastTaskHistory(aTaskHistoryEO);
		aTaskEO.getTaskHistoryCollection().add(aTaskHistoryEO);
		updateData(aTaskEO);
	}

	@Override
	public void deleteTask(BCcTaskEO aTaskEO) {
		deleteData(aTaskEO);
	}

	@Override
	public List<BCcTaskEO> getTaskList(BCcDataId aMandantId, BCcDataId... aResponsibleUserIds) {

		DetachedCriteria criteria = DetachedCriteria.forClass(BCcTaskEO.class, "t");
		criteria.createAlias(resolvePropertyName("t", BCcgEntityMetadata.TASK_EO.LAST_TASK_HISTORY), "lth");

		if (aMandantId != null) {
			criteria.add(Restrictions.eq(
					resolvePropertyName("t", BCcgEntityMetadata.TASK_EO.MANDANT, BCcgEntityMetadata.MANDANT_EO.MANDANT_ID),
					aMandantId));
		}

		if ((aResponsibleUserIds != null) && (aResponsibleUserIds.length > 0)) {
			criteria.add(BCsRestrictions.createInCriterion(resolvePropertyName(
					"lth",
					BCcgEntityMetadata.TASK_HISTORY_EO.RESPONSIBLE_USER,
					BCcgEntityMetadata.USER_EO.USER_ID), aResponsibleUserIds));
		}

		List<BCcTaskEO> taskList = findAll(criteria);
		return taskList;
	}

	@Override
	public Map<BCcDataId, Map<BCnMandant, Integer>> getOverdueTaskStatisticMap(Date aReferenceDate) {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcTaskEO.class, "t");
		criteria.createAlias(resolvePropertyName("t", BCcgEntityMetadata.TASK_EO.LAST_TASK_HISTORY), "lth");
		criteria.createAlias(resolvePropertyName("lth", BCcgEntityMetadata.TASK_HISTORY_EO.RESPONSIBLE_USER), "ru");
		criteria.createAlias(resolvePropertyName("t", BCcgEntityMetadata.TASK_EO.MANDANT), "m");

		ProjectionList projectionList = Projections.projectionList();
		projectionList.add(Projections.groupProperty(resolvePropertyName("ru", BCcgEntityMetadata.USER_EO.USER_ID)));
		projectionList.add(Projections.groupProperty(resolvePropertyName("m", BCcgEntityMetadata.MANDANT_EO.MANDANT)));
		projectionList.add(Projections.count(resolvePropertyName("t", BCcgEntityMetadata.TASK_EO.TASK_ID)));
		criteria.setProjection(projectionList);

		criteria.add(Restrictions.le(resolvePropertyName("lth", BCcgEntityMetadata.TASK_HISTORY_EO.DEADLINE), aReferenceDate));
		criteria.add(Restrictions.isNotNull(resolvePropertyName("lth", BCcgEntityMetadata.TASK_HISTORY_EO.RESPONSIBLE_USER)));

		List<Object[]> recordList = findAll(criteria);

		Map<BCcDataId, Map<BCnMandant, Integer>> overdueTaskStatisticMap = new HashMap<>();
		for (Object[] values : recordList) {
			BCcDataId userId = (BCcDataId) values[0];
			BCnMandant mandant = (BCnMandant) values[1];
			Long taskCount = (Long) values[2];

			Map<BCnMandant, Integer> userMap = overdueTaskStatisticMap.computeIfAbsent(userId, k -> new HashMap<>());

			userMap.put(mandant, taskCount == null ? 0 : taskCount.intValue());
		}

		return overdueTaskStatisticMap;
	}

	@Override
	public BCiRecordPositionInResultSetOTO getTaskPositionByFilter(
			BCcDataId aMandantId,
			BCcDataId aDealerId,
			BCcDataId aTaskId,
			BCiDataFilterITO<?> aDataFilter) {

		BCcDetachedCriteria listCriteria = BCcDetachedCriteria.forClass(BCcTaskForGridEO.class);
		BCsFilterDAOHelper.addFilterCriteria(listCriteria, aDataFilter, TASK_GRID_FIELD_BUILDER_MAP);
		BCsFilterDAOHelper.addOrder(listCriteria, aDataFilter);

		listCriteria.createAlias(BCcgEntityMetadata.TASK_FOR_GRID_EO.MANDANT, "m");
		listCriteria.add(Restrictions.eq(resolvePropertyName("m", BCcgEntityMetadata.MANDANT_EO.MANDANT_ID), aMandantId));
		if (aDealerId != null) {
			listCriteria.add(Restrictions.eq(BCcgEntityMetadata.TASK_FOR_GRID_EO.DEALER_ID, aDealerId));
		}

		listCriteria.addOrder(Order.asc(BCcgEntityMetadata.TASK_FOR_GRID_EO.DEADLINE), true);

		BCiRecordPositionInResultSetOTO recordPositionInResultSetOTO = resolveRecordPositionInResultSet(
				listCriteria,
				BCcgEntityMetadata.TASK_FOR_GRID_EO.TASK_ID,
				aTaskId,
				aDataFilter.getRecordCount());

		return recordPositionInResultSetOTO;
	}

	@Override
	public BCiBaseDataListOTO<BCiTaskItemOTO> getTaskBrowseData(BCcDataId aMandantId, BCcDataId aDealerId, BCiDataFilterITO<?> aDataFilter) {

		/* LIST */

		final String taskForGridEntityAlias = "tfg";

		BCcDetachedCriteria listCriteria = BCcDetachedCriteria.forClass(BCcTaskForGridEO.class, taskForGridEntityAlias);
		BCsFilterDAOHelper.addFilterCriteria(listCriteria, aDataFilter, TASK_GRID_FIELD_BUILDER_MAP);
		BCsFilterDAOHelper.addOrder(listCriteria, aDataFilter);

		// compose projection
		ProjectionList projectionList = Projections.projectionList();
		projectionList.add(Projections.property(BCcgEntityMetadata.TASK_FOR_GRID_EO.COMMENT), BCcgTOMetadata.TASK_TASK_ITEM_OTO.COMMENT);
		projectionList.add(Projections.property(BCcgEntityMetadata.TASK_FOR_GRID_EO.DEADLINE), BCcgTOMetadata.TASK_TASK_ITEM_OTO.DEADLINE);
		projectionList.add(Projections.property(BCcgEntityMetadata.TASK_FOR_GRID_EO.DEALER_ID), BCcgTOMetadata.TASK_TASK_ITEM_OTO.DEALER_ID);
		projectionList.add(
				Projections.property(BCcgEntityMetadata.TASK_FOR_GRID_EO.DEALER_NAME),
				BCcgTOMetadata.TASK_TASK_ITEM_OTO.DEALER_NAME);
		projectionList.add(
				Projections.property(BCcgEntityMetadata.TASK_FOR_GRID_EO.DEALER_NUMBER),
				BCcgTOMetadata.TASK_TASK_ITEM_OTO.DEALER_NUMBER);
		projectionList.add(
				Projections.property(BCcgEntityMetadata.TASK_FOR_GRID_EO.DESCRIPTION),
				BCcgTOMetadata.TASK_TASK_ITEM_OTO.DESCRIPTION);
		projectionList.add(
				Projections.property(BCcgEntityMetadata.TASK_FOR_GRID_EO.RESPONSIBLE_USER_NAME),
				BCcgTOMetadata.TASK_TASK_ITEM_OTO.RESPONSIBLE_USER_NAME);
		projectionList.add(Projections.property(BCcgEntityMetadata.TASK_FOR_GRID_EO.STATE), BCcgTOMetadata.TASK_TASK_ITEM_OTO.STATE);
		projectionList.add(
				Projections.property(BCcgEntityMetadata.TASK_FOR_GRID_EO.STATE_CHANGED_AT),
				BCcgTOMetadata.TASK_TASK_ITEM_OTO.STATE_CHANGED_AT);
		projectionList.add(
				Projections.property(BCcgEntityMetadata.TASK_FOR_GRID_EO.STATE_CHANGED_BY_USER_NAME),
				BCcgTOMetadata.TASK_TASK_ITEM_OTO.STATE_CHANGED_BY_USER_NAME);
		projectionList.add(
				Projections.property(BCcgEntityMetadata.TASK_FOR_GRID_EO.TASK_CATEGORY_NAME),
				BCcgTOMetadata.TASK_TASK_ITEM_OTO.TASK_CATEGORY_NAME);
		projectionList.add(
				Projections.property(BCcgEntityMetadata.TASK_FOR_GRID_EO.TASK_CREATED_AT),
				BCcgTOMetadata.TASK_TASK_ITEM_OTO.TASK_CREATED_AT);
		projectionList.add(
				Projections.property(BCcgEntityMetadata.TASK_FOR_GRID_EO.TASK_CREATED_BY_USER_NAME),
				BCcgTOMetadata.TASK_TASK_ITEM_OTO.TASK_CREATED_BY_USER_NAME);
		projectionList.add(Projections.property(BCcgEntityMetadata.TASK_FOR_GRID_EO.TASK_ID), BCcgTOMetadata.TASK_TASK_ITEM_OTO.TASK_ID);
		projectionList.add(
				Projections.property(BCcgEntityMetadata.TASK_FOR_GRID_EO.TRAFFIC_LIGHT),
				BCcgTOMetadata.TASK_TASK_ITEM_OTO.TRAFFIC_LIGHT);

		listCriteria.setProjection(projectionList);

		appendTaskConditions(listCriteria, aMandantId, aDealerId, taskForGridEntityAlias);

		// default order
		listCriteria.addOrder(Order.asc(BCcgEntityMetadata.TASK_FOR_GRID_EO.DEADLINE), true);

		listCriteria.setResultTransformer(Transformers.aliasToBean(BCcgdTaskItemOTO.class));

		List<BCiTaskItemOTO> list = findByCriteria(
				listCriteria,
				aDataFilter.getStartIndex(),
				aDataFilter.getRecordCount());

		/* COUNT */

		DetachedCriteria countCriteria = DetachedCriteria.forClass(BCcTaskForGridEO.class, taskForGridEntityAlias);

		appendTaskConditions(countCriteria, aMandantId, aDealerId, taskForGridEntityAlias);

		BCsFilterDAOHelper.addFilterCriteria(countCriteria, aDataFilter, TASK_GRID_FIELD_BUILDER_MAP);
		Long count = this.getCount(countCriteria);

		/* RESULT */

		BCiBaseDataListOTO<BCiTaskItemOTO> dataList = createDataList(list, count);
		return dataList;
	}

	/**
	 * Appends task criteria
	 *
	 * @param aCriteria Criteria
	 * @param aMandantId Identifier of the mandant
	 * @param aDealerId Identifier of the dealer
	 * @param aTaskForGridEntityAlias Alias for the "task for grid"
	 */
	private void appendTaskConditions(DetachedCriteria aCriteria, BCcDataId aMandantId, BCcDataId aDealerId, String aTaskForGridEntityAlias) {

		if (aMandantId != null) {
			aCriteria.add(Restrictions.eq(resolvePropertyName(
					aTaskForGridEntityAlias,
					BCcgEntityMetadata.TASK_FOR_GRID_EO.MANDANT,
					BCcgEntityMetadata.MANDANT_EO.MANDANT_ID), aMandantId));
		}
		if (aDealerId != null) {
			aCriteria.add(Restrictions.eq(
					resolvePropertyName(aTaskForGridEntityAlias, BCcgEntityMetadata.TASK_FOR_GRID_EO.DEALER_ID),
					aDealerId));
		}
	}

	@Override
	public Map<BCnTaskTrafficLight, Integer> getTaskOverviewMap(BCcDataId aMandantId, BCcDataId aResponsibleUserId) {

		DetachedCriteria criteria = DetachedCriteria.forClass(BCcTaskForGridEO.class, "tfg");

		ProjectionList projectionList = Projections.projectionList();
		projectionList.add(Projections.groupProperty(resolvePropertyName("tfg", BCcgEntityMetadata.TASK_FOR_GRID_EO.TRAFFIC_LIGHT)));
		projectionList.add(Projections.count(resolvePropertyName("tfg", BCcgEntityMetadata.TASK_FOR_GRID_EO.TASK_ID)));

		criteria.setProjection(projectionList);

		criteria.add(Restrictions.eq(
				resolvePropertyName(
						"tfg",
						BCcgEntityMetadata.TASK_FOR_GRID_EO.MANDANT,
						BCcgEntityMetadata.MANDANT_EO.MANDANT_ID),
				aMandantId));
		criteria.add(Restrictions.eq(resolvePropertyName("tfg", BCcgEntityMetadata.TASK_FOR_GRID_EO.RESPONSIBLE_USER_ID), aResponsibleUserId));

		List<Object[]> dataList = findAll(criteria);

		Map<BCnTaskTrafficLight, Integer> taskOverviewMap = new HashMap<>();
		for (Object[] values : dataList) {
			BCnTaskTrafficLight trafficLight = (BCnTaskTrafficLight) values[0];
			Long taskCount = (Long) values[1];

			taskOverviewMap.put(trafficLight, taskCount == null ? null : taskCount.intValue());
		}

		return taskOverviewMap;
	}

}
