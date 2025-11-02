package com.bcpraha.prj.hdsm.dal.dao.common;

import java.io.Serializable;
import java.util.List;

import org.hibernate.LockMode;
import org.hibernate.criterion.DetachedCriteria;
import org.hibernate.criterion.Projections;

import com.bcpraha.common.common.datalist.BCcgdBaseDataListOTO;
import com.bcpraha.common.common.datalist.BCiBaseDataListOTO;
import com.bcpraha.common.common.datalist.BCigdBaseDataListOTO;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.spring.orm.hibernate.BCcAbstractCommonCriteriaDAO;
import com.bcpraha.common.spring.orm.hibernate.BCcAbstractCommonDAO;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.prj.hdsm.common.to.common.BCcgdRecordPositionInResultSetOTO;
import com.bcpraha.prj.hdsm.common.to.common.BCiRecordPositionInResultSetOTO;
import com.bcpraha.prj.hdsm.common.to.common.BCigdRecordPositionInResultSetOTO;
import com.bcpraha.prj.hdsm.dal.eo.common.BCcCommonEO;
import com.bcpraha.prj.hdsm.dal.eo.common.BCcCommonPersistentEO;

/**
 * <p>
 * Title: {@link BCcCommonDAO}
 * </p>
 * <p>
 * Description: Common DAO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @date 1.2.2013 20:33:24
 * @version $Rev: 3409 $
 */
public abstract class BCcCommonDAO extends BCcAbstractCommonCriteriaDAO implements BCiCommonDAO {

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
	 * Loads the data for the given entity, with LockMode set to NONE.
	 *
	 * @param aEntityClass Entity class
	 * @param aDataId Identifier of the data
	 * @return data for the given entity
	 */
	protected <T extends BCcCommonEO> T resolveData(Class<T> aEntityClass, Long aDataId) {
		T dataEO = getSafeHibernateTemplate().get(aEntityClass, aDataId, LockMode.NONE);
		if (dataEO == null) {
			throw createDataNotFoundException("Entity " + aEntityClass.getSimpleName() + " [" + aDataId + "] was not found!");
		}
		return dataEO;
	}

	/**
	 * Finds the list of the records
	 *
	 * @param <T> the data type
	 * @param aCriteria the criteria
	 * @param aDataFilter the data filter
	 * @return the list of the records
	 */
	protected <T> List<T> findByCriteria(DetachedCriteria aCriteria, BCiDataFilterITO<?> aDataFilter) {

		List<T> recordList = this.findByCriteria(aCriteria, aDataFilter.getStartIndex(), aDataFilter.getRecordCount());

		return recordList;
	}

	/**
	 * Resolves record position in the result set
	 *
	 * @param aCriteria Criteria
	 * @param aDataIdPropertyName Property name of dataId field
	 * @param aDataId Unique data identifier
	 * @param aRecordCount Number of records per a page
	 * @return record position in the result set
	 */
	protected <T extends BCcCommonEO> BCiRecordPositionInResultSetOTO resolveRecordPositionInResultSet(
			DetachedCriteria aCriteria,
			String aDataIdPropertyName,
			Long aDataId,
			int aRecordCount) {

		aCriteria.setProjection(Projections.property(aDataIdPropertyName));

		int currentPage = 1;
		int currentRowIndex = 0;
		boolean recordFound = false;

		List<Long> recordList = findAll(aCriteria);
		for (Long dataId : recordList) {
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
	 * @param aDataEO Data to update
	 */
	protected <T extends BCcCommonPersistentEO> void updateData(T aDataEO) {
		getSafeHibernateTemplate().update(aDataEO);
	}

	/**
	 * Deletes data
	 *
	 * @param aDataEO Data to delete
	 */
	protected <T extends BCcCommonPersistentEO> void deleteData(T aDataEO) {
		getSafeHibernateTemplate().delete(aDataEO);
	}

	/**
	 * Creates data list
	 *
	 * @param aData data list
	 * @param aTotalCount Number of total records
	 * @return data list
	 */
	protected <T extends BCiOutputDataObject> BCiBaseDataListOTO<T> createDataList(List<T> aData, Long aTotalCount) {

		BCigdBaseDataListOTO<T> baseDataListOTO = new BCcgdBaseDataListOTO<>();
		baseDataListOTO.setData(aData);
		baseDataListOTO.setTotalCount(aTotalCount);
		return baseDataListOTO;
	}

}
