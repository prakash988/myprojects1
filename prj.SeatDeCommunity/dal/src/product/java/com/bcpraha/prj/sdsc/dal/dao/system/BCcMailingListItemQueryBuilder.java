package com.bcpraha.prj.sdsc.dal.dao.system;

import java.util.HashMap;
import java.util.Map;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryDslFactory;
import com.bcpraha.prj.sdsc.bl.common.to.admin.BCcgdMailingListFlatItemOTO;
import com.bcpraha.prj.sdsc.bl.common.to.admin.BCiMailingListFlatItemOTO;
import com.bcpraha.prj.sdsc.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.sdsc.dal.dao.common.BCcCommonQueryBuilder;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcgMailingListItemEOMetadata;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.dsl.ComparableExpression;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcMailingListItemQueryBuilder}
 * </p>
 * <p>
 * Description: Mailing List Item for builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author dagmar.kalabova
 * @date 12.03.2024 14:48
 */
public class BCcMailingListItemQueryBuilder extends BCcCommonQueryBuilder<BCiMailingListFlatItemOTO> {
	private BCcgMailingListItemEOMetadata metadata;
	private final BCcDataId mailingListId;

	/**
	 * Constructs {@link BCcMailingListItemQueryBuilder}}
	 * @param aMailingListId id of related mailing list
	 */
	public BCcMailingListItemQueryBuilder(BCcDataId aMailingListId) {
		this.mailingListId = aMailingListId;
	}

	@Override
	protected void initBuilder(String aQueryBuilderAlias) {
		super.initBuilder(aQueryBuilderAlias);
		String entityAlias = resolveEntityAlias("mli", aQueryBuilderAlias);
		metadata = new BCcgMailingListItemEOMetadata(entityAlias);
	}

	@Override
	protected HibernateQuery<BCiMailingListFlatItemOTO> createQuery(BCcDataId aTransactionId) {
		HibernateQuery<BCiMailingListFlatItemOTO> query = BCsQueryDslFactory.createDetachedQueryFrom(metadata);
		query.where(metadata.mailingList.mailingListId.eq(mailingListId));

		return query;
	}

	@Override
	protected void addSingleItemPredicate(
			HibernateQuery<BCiMailingListFlatItemOTO> aQuery,	BCcDataId aItemId) {
		aQuery.where(metadata.mailingListItemId.eq(aItemId));
	}

	@Override
	protected Class<? extends BCiMailingListFlatItemOTO> getResultTypeClass() {
		return BCcgdMailingListFlatItemOTO.class;
	}

	@Override
	protected Map<String, Expression<?>> getFieldProjectionMap() {
		Map<String, Expression<?>> fieldProjectionMap = new HashMap<>(3);

		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_MAILING_LIST_FLAT_ITEM_OTO.MAILING_LIST_ITEM_ID, metadata.mailingListItemId);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_MAILING_LIST_FLAT_ITEM_OTO.EMAIL, metadata.email);
		// TODO
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_MAILING_LIST_FLAT_ITEM_OTO.CHANGE_DATE, metadata.changeDate);

		return fieldProjectionMap;
	}

	@Override
	protected ComparableExpression<?> getIdentProjection() {
		return metadata.mailingListItemId;
	}

	@Override
	protected void addDefaultOrder(HibernateQuery<BCiMailingListFlatItemOTO> aQuery) {
		aQuery.orderBy(metadata.mailingListItemId.asc());
	}
}
