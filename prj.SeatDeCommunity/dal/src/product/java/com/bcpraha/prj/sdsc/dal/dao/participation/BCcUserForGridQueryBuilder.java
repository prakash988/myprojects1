package com.bcpraha.prj.sdsc.dal.dao.participation;

import java.util.HashMap;
import java.util.Map;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryDslFactory;
import com.bcpraha.prj.sdsc.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.sdsc.bl.common.to.participation.BCcgdUserItemOTO;
import com.bcpraha.prj.sdsc.bl.common.to.participation.BCiUserItemOTO;
import com.bcpraha.prj.sdsc.dal.dao.common.BCcCommonQueryBuilder;
import com.bcpraha.prj.sdsc.dal.eo.participation.BCcgUserForGridEOMetadata;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.dsl.ComparableExpression;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcUserForGridQueryBuilder}
 * </p>
 * <p>
 * Description: User for grid query builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 01/12/2020 19:11
 */
public class BCcUserForGridQueryBuilder extends BCcCommonQueryBuilder<BCiUserItemOTO> {

	private BCcgUserForGridEOMetadata metadata;
	private final BCcDataId departmentId;

	/**
	 * @param aDepartmentId department id
	 */
	public BCcUserForGridQueryBuilder(BCcDataId aDepartmentId) {
		departmentId = aDepartmentId;
	}

	@Override
	protected void initBuilder(String aQueryBuilderAlias) {
		super.initBuilder(aQueryBuilderAlias);

		String entityAlias = resolveEntityAlias("ufg", aQueryBuilderAlias);
		metadata = new BCcgUserForGridEOMetadata(entityAlias);
	}

	@Override
	protected HibernateQuery<BCiUserItemOTO> createQuery(BCcDataId aTransactionId) {
		HibernateQuery<BCiUserItemOTO> query = BCsQueryDslFactory.createDetachedQueryFrom(metadata);

		if (departmentId != null) {
			query.where(metadata.departmentId.eq(departmentId));
		}

		return query;
	}

	@Override
	protected void addSingleItemPredicate(HibernateQuery<BCiUserItemOTO> aQuery, BCcDataId aItemId) {
		aQuery.where(metadata.userId.eq(aItemId));
	}

	@Override
	protected Class<? extends BCiUserItemOTO> getResultTypeClass() {
		return BCcgdUserItemOTO.class;
	}

	@Override
	protected Map<String, Expression<?>> getFieldProjectionMap() {
		Map<String, Expression<?>> fieldProjectionMap = new HashMap<>(9);

		fieldProjectionMap.put(BCcgTOMetadata.PARTICIPATION_USER_ITEM_OTO.USER_ID, metadata.userId);
		fieldProjectionMap.put(BCcgTOMetadata.PARTICIPATION_USER_ITEM_OTO.USER_STATE, metadata.userState);
		fieldProjectionMap.put(BCcgTOMetadata.PARTICIPATION_USER_ITEM_OTO.DISPLAY_NAME, metadata.displayName);
		fieldProjectionMap.put(BCcgTOMetadata.PARTICIPATION_USER_ITEM_OTO.REGION, metadata.regionName);
		fieldProjectionMap.put(BCcgTOMetadata.PARTICIPATION_USER_ITEM_OTO.DISTRICT, metadata.districtName);
		fieldProjectionMap.put(BCcgTOMetadata.PARTICIPATION_USER_ITEM_OTO.SEAT_SALESMAN_NUMBER, metadata.salesmanNumber);
		fieldProjectionMap.put(BCcgTOMetadata.PARTICIPATION_USER_ITEM_OTO.DEALER_NUMBER, metadata.dealerNumber);
		fieldProjectionMap.put(BCcgTOMetadata.PARTICIPATION_USER_ITEM_OTO.REGISTRATION_DATE, metadata.registrationDate);
		fieldProjectionMap.put(BCcgTOMetadata.PARTICIPATION_USER_ITEM_OTO.LAST_LOGIN_DATE, metadata.lastLoginDate);

		return fieldProjectionMap;
	}

	@Override
	protected ComparableExpression<?> getIdentProjection() {
		return metadata.userId;
	}

	@Override
	protected void addDefaultOrder(HibernateQuery<BCiUserItemOTO> aQuery) {
		aQuery.orderBy(metadata.userId.asc());
	}
}
