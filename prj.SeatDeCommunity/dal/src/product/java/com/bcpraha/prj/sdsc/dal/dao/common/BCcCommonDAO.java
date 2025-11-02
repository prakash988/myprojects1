package com.bcpraha.prj.sdsc.dal.dao.common;

import java.util.List;
import java.util.function.BiConsumer;
import java.util.function.Supplier;

import org.hibernate.LockMode;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import org.hibernate.search.FullTextSession;
import org.hibernate.search.Search;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.spring.orm.hibernate.BCcAbstractCommonQueryDslDAO;
import com.bcpraha.common.spring.orm.hibernate.BCcQueryDslTemplate;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.prj.sdsc.bl.common.to.common.BCcgdRecordPositionInResultSetOTO;
import com.bcpraha.prj.sdsc.bl.common.to.common.BCiRecordPositionInResultSetOTO;
import com.bcpraha.prj.sdsc.bl.common.to.common.BCigdRecordPositionInResultSetOTO;
import com.bcpraha.prj.sdsc.dal.eo.common.BCcCommonEO;
import com.bcpraha.prj.sdsc.dal.eo.common.BCcCommonPersistentEO;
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
public abstract class BCcCommonDAO extends BCcAbstractCommonQueryDslDAO<BCcDataId, BCcCommonEO, BCcCommonPersistentEO>
		implements BCiCommonDAO {

	/**
	 * Constructs {@link BCcCommonDAO}
	 */
	public BCcCommonDAO() {
		super();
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

	@Override
	protected <T> List<T> findAll(HibernateQuery<T> aQuery, Integer aStartIndex, Integer aRecordCount) {
		return super.findAll(
				aQuery,
				aStartIndex == null || aStartIndex < 0 ? null : aStartIndex,
				aRecordCount == null || aRecordCount < 0 ? null : aRecordCount);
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

	@Override
	public void initFullTextIndex() {
		FullTextSession fullTextSession = getFullTextSession();
		try {
			fullTextSession.createIndexer().startAndWait();
		}
		catch (InterruptedException exception) {
			getLog().error("Fulltext indexer has failed!", exception);
			Thread.currentThread().interrupt();
		}
	}

	protected FullTextSession getFullTextSession() {
		SessionFactory sessionFactory = this.getSafeHibernateTemplate().getSessionFactory();
		if (sessionFactory == null) {
			throw new IllegalStateException("The session factory is not available!");
		}
		FullTextSession fullTextSession = Search.getFullTextSession(sessionFactory.getCurrentSession());

		return fullTextSession;
	}

	protected BCcFullTextSearchExecutor getFullTextSearchExecutor() {
		BCcFullTextSearchExecutor fullTextSearchExecutor = new BCcFullTextSearchExecutor(new BCcQueryDslTemplate(getSessionFactory()));
		return fullTextSearchExecutor;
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
