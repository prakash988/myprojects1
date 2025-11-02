package com.bcpraha.prj.sdsc.dal.dao.prize;

import ext.java.lang.IntegerMetadata;

import java.util.Collections;
import java.util.Set;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCcgDataIdMetadata;
import com.bcpraha.prj.sdsc.dal.dao.common.BCcCommonQueryBuilder;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcAbstractPrizeForGridQueryBuilder}
 * </p>
 * <p>
 * Description: Abstract prize for grid query builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 21/11/2020 11:50
 */
public abstract class BCcAbstractPrizeForGridQueryBuilder<T> extends BCcCommonQueryBuilder<T> {

	private final BCcDataId departmentId;
	private final Set<BCcDataId> salesmanIdSet;
	private final Integer prizeAvailableYear;

	/**
	 * @param aDepartmentId the department id
	 * @param aSalesmanIdSet salesman id set
	 * @param aPrizeAvailableYear prize available year
	 */
	public BCcAbstractPrizeForGridQueryBuilder(BCcDataId aDepartmentId, Set<BCcDataId> aSalesmanIdSet, Integer aPrizeAvailableYear) {
		departmentId = aDepartmentId;
		salesmanIdSet = aSalesmanIdSet != null ? Collections.unmodifiableSet(aSalesmanIdSet) : null;
		prizeAvailableYear = aPrizeAvailableYear;
	}

	@Override
	protected HibernateQuery<T> createQuery(BCcDataId aTransactionId) {
		HibernateQuery<T> query = createQuery();

		if (departmentId != null) {
			query.where(getDepartmentIdMetadata().eq(departmentId));
		}
		if (salesmanIdSet != null) {
			query.where(getSalesmanIdMetadata().in(salesmanIdSet, false));
		}
		if (prizeAvailableYear != null) {
			query.where(getPrizeAvailableYearMetadata().eq(prizeAvailableYear));
		}

		return query;
	}

	protected abstract HibernateQuery<T> createQuery();

	/**
	 * @return the "salesmanId" metadata field
	 */
	protected abstract BCcgDataIdMetadata getDepartmentIdMetadata();

	/**
	 * @return the "salesmanId" metadata field
	 */
	protected abstract BCcgDataIdMetadata getSalesmanIdMetadata();

	/**
	 * @return the "isBlueChip" metadata field
	 */
	protected abstract IntegerMetadata getPrizeAvailableYearMetadata();

}
