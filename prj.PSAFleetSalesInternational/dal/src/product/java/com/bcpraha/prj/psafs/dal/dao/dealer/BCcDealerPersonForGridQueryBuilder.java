package com.bcpraha.prj.psafs.dal.dao.dealer;

import java.util.HashMap;
import java.util.Map;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.querydsl.query.BCcQueryBuilder;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryDslFactory;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.common.to.dealer.BCcgdDealerPersonItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.dealer.BCiDealerPersonItemOTO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcgDealerPersonForGridEOMetadata;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.dsl.ComparableExpression;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcDealerPersonForGridQueryBuilder}
 * </p>
 * <p>
 * Description: Dealer person for grid query builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 7/13/2020 1:21 PM
 */
public class BCcDealerPersonForGridQueryBuilder extends BCcQueryBuilder<BCiDealerPersonItemOTO> {

	private final BCcDataId dealerId;
	private BCcgDealerPersonForGridEOMetadata metadata;

	/**
	 * @param aDealerId identifier of the dealer
	 */
	public BCcDealerPersonForGridQueryBuilder(BCcDataId aDealerId) {
		dealerId = aDealerId;
	}

	@Override
	protected void initBuilder(String aQueryBuilderAlias) {
		super.initBuilder(aQueryBuilderAlias);
		String entityAlias = resolveEntityAlias("dpfgqb", aQueryBuilderAlias);
		metadata = new BCcgDealerPersonForGridEOMetadata(entityAlias);
	}

	@Override
	protected HibernateQuery<BCiDealerPersonItemOTO> createQuery(BCcDataId aTransactionId) {
		HibernateQuery<BCiDealerPersonItemOTO> query = BCsQueryDslFactory.createDetachedQueryFrom(metadata);
		query.where(metadata.dealer.dealerId.eq(dealerId));

		return query;
	}

	@Override
	protected void addSingleItemPredicate(HibernateQuery<BCiDealerPersonItemOTO> aQuery, BCcDataId aItemId) {
		aQuery.where(metadata.dealerPersonId.eq(aItemId));
	}

	@Override
	protected Class<? extends BCiDealerPersonItemOTO> getResultTypeClass() {
		return BCcgdDealerPersonItemOTO.class;
	}

	@Override
	protected Map<String, Expression<?>> getFieldProjectionMap() {

		Map<String, Expression<?>> fieldProjectionMap = new HashMap<>(10);

		fieldProjectionMap.put(BCcgTOMetadata.DEALER_DEALER_PERSON_ITEM_OTO.DEALER_PERSON_ID, metadata.dealerPersonId);
		fieldProjectionMap.put(BCcgTOMetadata.DEALER_DEALER_PERSON_ITEM_OTO.SALUTATION, metadata.salutation);
		fieldProjectionMap.put(BCcgTOMetadata.DEALER_DEALER_PERSON_ITEM_OTO.FIRST_NAME, metadata.firstName);
		fieldProjectionMap.put(BCcgTOMetadata.DEALER_DEALER_PERSON_ITEM_OTO.LAST_NAME, metadata.lastName);
		fieldProjectionMap.put(BCcgTOMetadata.DEALER_DEALER_PERSON_ITEM_OTO.PHONE, metadata.phone);
		fieldProjectionMap.put(BCcgTOMetadata.DEALER_DEALER_PERSON_ITEM_OTO.EMAIL, metadata.email);
		fieldProjectionMap.put(BCcgTOMetadata.DEALER_DEALER_PERSON_ITEM_OTO.MOBILE, metadata.mobile);
		fieldProjectionMap.put(BCcgTOMetadata.DEALER_DEALER_PERSON_ITEM_OTO.IS_ACTIVE, metadata.isActive);
		fieldProjectionMap.put(BCcgTOMetadata.DEALER_DEALER_PERSON_ITEM_OTO.SSO_USER_IDENT, metadata.ssoUserIdent);
		fieldProjectionMap.put(BCcgTOMetadata.DEALER_DEALER_PERSON_ITEM_OTO.JOB_NAME, metadata.jobName);

		return fieldProjectionMap;
	}

	@Override
	protected ComparableExpression<BCcDataId> getIdentProjection() {
		return metadata.dealerPersonId;
	}

	@Override
	protected void addDefaultOrder(HibernateQuery<BCiDealerPersonItemOTO> aQuery) {
		aQuery.orderBy(metadata.dealerPersonId.asc());
	}
}
