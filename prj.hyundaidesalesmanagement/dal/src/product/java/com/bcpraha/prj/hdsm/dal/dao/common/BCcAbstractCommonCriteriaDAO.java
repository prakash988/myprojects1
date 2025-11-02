package com.bcpraha.prj.hdsm.dal.dao.common;

import org.hibernate.criterion.DetachedCriteria;

/**
 * <p>
 * Title: {@link BCcAbstractCommonCriteriaDAO}
 * </p>
 * <p>
 * Description: TODO: Add description
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author nishanth.valappil
 * @date 22-08-2023 12:58
 */
//public abstract class BCcAbstractCommonCriteriaDAO
//		extends com.bcpraha.common.spring.orm.hibernate.BCcAbstractCommonCriteriaDAO
//		implements BCiAbstractCommonCriteriaDAO {
//
//	/**
//	 * If you want to verify whether a query would return at least one record, but you are not interested how the records look like,
//	 * then you can use this method. It selects only the first record and not all records
//	 * @param aCriteria criteria representing the query
//	 * @return true if the query returns at least one record. Otherwise false.
//	 */
//	protected boolean returnsAtLeastOneRow(DetachedCriteria aCriteria) {
//		return this.getHibernateTemplate().findByCriteria(aCriteria, 0, 1).size() > 0;
//	}
//
//	@Override
//	public void clear() {
//		getSafeHibernateTemplate().clear();
//	}
//
//	@Override
//	public void flush() {
//		getSafeHibernateTemplate().flush();
//	}
//}
