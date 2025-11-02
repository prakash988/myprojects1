package com.bcpraha.prj.hdsm.dal.dao.common;

import java.io.Serializable;
import java.util.List;

import org.hibernate.LockMode;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.spring.orm.hibernate.BCcAbstractCommonQueryDslDAO;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.prj.hdsm.common.to.common.BCcgdRecordPositionInResultSetOTO;
import com.bcpraha.prj.hdsm.common.to.common.BCiRecordPositionInResultSetOTO;
import com.bcpraha.prj.hdsm.common.to.common.BCigdRecordPositionInResultSetOTO;
import com.bcpraha.prj.hdsm.dal.eo.common.BCcCommonEO;
import com.bcpraha.prj.hdsm.dal.eo.common.BCcCommonPersistentEO;
import com.querydsl.core.types.Expression;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcCommonQueryDslDAO}
 * </p>
 * <p>
 * Description: TODO: Add description
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vaclav.pustejovsky
 * @date 05.10.2020 11:51
 */
public class BCcCommonQueryDslDAO extends BCcAbstractCommonQueryDslDAO implements BCiCommonDAO {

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
	protected <T extends BCcCommonEO> T resolveData(Class<T> aEntityClass, Long aDataId, LockMode aLockMode) {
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

		List<T> recordList = this.findAll(aQuery, aDataFilter.getStartIndex(), aDataFilter.getRecordCount());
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
}
