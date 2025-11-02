package com.bcpraha.prj.psafs.dal.dao.common;

import java.io.Serializable;
import java.util.List;
import java.util.function.BiConsumer;
import java.util.function.Supplier;

import org.hibernate.LockMode;
import org.hibernate.query.Query;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.hibernate.eo.BCcAbstractCommonEO;
import com.bcpraha.common.spring.orm.hibernate.BCcAbstractCommonQueryDslDAO;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.to.common.BCcgdRecordPositionInResultSetOTO;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiRecordPositionInResultSetOTO;
import com.bcpraha.prj.psafs.bl.common.to.common.BCigdRecordPositionInResultSetOTO;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonEO;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.dsl.EntityPathBase;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcCommonDAO}
 * </p>
 * <p>
 * Description: Common DAO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 27.03.2020 14:34
 */
public abstract class BCcCommonDAO extends BCcAbstractCommonQueryDslDAO<BCcDataId, BCcAbstractCommonEO, BCcCommonPersistentEO> implements BCiCommonDAO {

	/**
	 * Constructs {@link BCcCommonDAO}
	 */
	public BCcCommonDAO() {
		super();
	}

	@Override
	public void clear() {
		getSafeHibernateTemplate().clear();
	}

	@Override
	public void flush() {
		getSafeHibernateTemplate().flush();
	}

	@Override
	public void evict(BCcCommonEO aCommonEO) {
		getSafeHibernateTemplate().evict(aCommonEO);
	}

	/**
	 * Loads the data for the given entity
	 *
	 * @param <T> EO type
	 * @param aEntityClass Entity class
	 * @param aDataId Identifier of the data
	 * @param aLockMode Lock mode
	 * @return data for the given entity
	 */
	protected <T extends BCcCommonEO> T resolveData(Class<T> aEntityClass, BCcDataId aDataId, LockMode aLockMode) {
		T dataEO = getSafeHibernateTemplate().get(aEntityClass, aDataId, aLockMode);
		if (dataEO == null) {
			throw createDataNotFoundException("Entity " + aEntityClass.getSimpleName() + " [" + aDataId + "] was not found!");
		}
		return dataEO;
	}

	/**
	 * Finds the list of the records
	 *
	 * @param <T> the data type
	 * @param aQuery query
	 * @param aDataFilter the data filter
	 * @return the list of the records
	 */
	protected <T> List<T> findAll(HibernateQuery<T> aQuery, BCiDataFilterITO<?> aDataFilter) {

		List<T> recordList;
		if (aDataFilter == null) {
			recordList = this.findAll(aQuery);
		}
		else {
			recordList = this.findAll(aQuery, aDataFilter.getStartIndex(), aDataFilter.getRecordCount());
		}
		return recordList;
	}

	/**
	 * Resolves record position in the result set
	 *
	 * @param aQuery query
	 * @param aDataIdProperty Property name of dataId field
	 * @param aDataId Unique data identifier
	 * @param aRecordCount Number of records per a page
	 * @return record position in the result set
	 */
	protected BCiRecordPositionInResultSetOTO resolveRecordPositionInResultSet(
			HibernateQuery<BCcDataId> aQuery,
			Expression<?> aDataIdProperty,
			BCcDataId aDataId,
			int aRecordCount) {

		aQuery.select(aDataIdProperty);

		int currentPage = 1;
		int currentRowIndex = 0;
		boolean recordFound = false;

		List<BCcDataId> recordList = findAll(aQuery);
		for (BCcDataId dataId : recordList) {
			if (BCsObjectUtils.objectsEqual(dataId, aDataId)) {
				recordFound = true;
				break;
			}

			currentRowIndex++;
			if (currentRowIndex >= aRecordCount) {
				currentPage++;
				currentRowIndex = 0;
			}
		}

		BCigdRecordPositionInResultSetOTO recordPositionInResultSetOTO = new BCcgdRecordPositionInResultSetOTO();
		recordPositionInResultSetOTO.setIsRecordFound(recordFound);
		recordPositionInResultSetOTO.setRecordId(aDataId);
		recordPositionInResultSetOTO.setPage(recordFound ? currentPage : -1);
		recordPositionInResultSetOTO.setRowIndex(recordFound ? currentRowIndex : -1);

		return recordPositionInResultSetOTO;
	}

	/**
	 * Inserts data
	 *
	 * @param <T> EO type
	 * @param aNewDataEO Data to insert
	 * @param aReloadData Indicates whether the data has to be reloaded
	 * @return Inserted data
	 */
	protected <T extends BCcCommonPersistentEO> T insertData(T aNewDataEO, boolean aReloadData) {
		Serializable dataId = getSafeHibernateTemplate().save(aNewDataEO);
		if (aReloadData) {
			@SuppressWarnings("unchecked")
			T loadedDataEO = (T) getSafeHibernateTemplate().load(aNewDataEO.getClass(), dataId);
			return loadedDataEO;
		}
		else {
			return aNewDataEO;
		}
	}

	/**
	 * Updates data
	 *
	 * @param <T> EO type
	 * @param aDataEO Data to update
	 */
	protected <T extends BCcCommonPersistentEO> void updateData(T aDataEO) {
		getSafeHibernateTemplate().update(aDataEO);
	}

	/**
	 * Deletes data
	 *
	 * @param <T> EO type
	 * @param aDataEO Data to delete
	 */
	protected <T extends BCcCommonPersistentEO> void deleteData(T aDataEO) {
		getSafeHibernateTemplate().delete(aDataEO);
	}

	@Override
	protected boolean getExist(HibernateQuery<?> aQuery) {
		/* HPTASK simon.kohout 12.04.2021 12:11 temp fix - should be fixed in libs... */
		long count = BCsCommonUtils.coalesce(getCount(aQuery), 0L);
		return count > 0;
	}

	protected <T extends BCcCommonPersistentEO, U extends EntityPathBase<T>> T findOrCreateNumberSequence(
			U aMetadata,
			BiConsumer<HibernateQuery<T>, U> aQueryConditionMethod,
			Supplier<T> aInsertMethod) {

		HibernateQuery<T> query = createDetachedQueryFrom(aMetadata);

		if (aQueryConditionMethod != null) {
			aQueryConditionMethod.accept(query, aMetadata);
		}

		query.setLockMode(aMetadata, LockMode.PESSIMISTIC_WRITE);

		T numberSequenceEO = findUniqueByQuery(query, false);
		if (numberSequenceEO != null) {
			return numberSequenceEO;
		}

		numberSequenceEO = aInsertMethod.get();
		return numberSequenceEO;
	}

	protected String resolveCurrentDatabaseSchemaVersion() {
		String currentDatabaseSchemaVersion = getSafeHibernateTemplate().execute(aSession -> {
			Query<?> query = aSession.createNativeQuery("SELECT currentSchemaVersion()");
			String result1 = (String) query.getSingleResult();
			return result1;
		});

		return currentDatabaseSchemaVersion;
	}

	@Override
	protected void logExpectedDataNotFoundException(String aMessage, Throwable aException) {
		/* Do nothing */
	}

}
