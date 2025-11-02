package com.bcpraha.prj.sdbp.dal.dao.planning.monetary;

import java.util.HashMap;
import java.util.Map;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.querydsl.query.BCcQueryBuilder;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryDslFactory;
import com.bcpraha.prj.sdbp.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.sdbp.bl.common.to.planning.monetary.action.BCcgdTocTextBlockItemOTO;
import com.bcpraha.prj.sdbp.bl.common.to.planning.monetary.action.BCiTocTextBlockItemOTO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcgTocTextBlockForGridEOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcgTocTextBlockTransactionEOMetadata;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.dsl.CaseBuilder;
import com.querydsl.core.types.dsl.ComparableExpression;
import com.querydsl.core.types.dsl.Expressions;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcTocTextBlockQueryBuilder}
 * </p>
 * <p>
 * Description: Toc Text Block Query Builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 01.09.2022 10:22
 */
public class BCcTocTextBlockQueryBuilder extends BCcQueryBuilder<BCiTocTextBlockItemOTO> {

	private BCcgTocTextBlockForGridEOMetadata metadata;

	private BCcgTocTextBlockTransactionEOMetadata transactionMetadata;

	private final Boolean active;

	/**
	 * Constructs {@link BCcTocTextBlockQueryBuilder}
	 *
	 * @param aActive active
	 */
	public BCcTocTextBlockQueryBuilder(Boolean aActive) {
		active = aActive;
	}

	@Override
	protected void initBuilder(String aQueryBuilderAlias) {
		String entityAlias = resolveEntityAlias("ttbfg", aQueryBuilderAlias);
		metadata = new BCcgTocTextBlockForGridEOMetadata(entityAlias);
		transactionMetadata = null;
	}

	@Override
	protected HibernateQuery<BCiTocTextBlockItemOTO> createQuery(BCcDataId aTransactionId) {
		HibernateQuery<BCiTocTextBlockItemOTO> query = BCsQueryDslFactory.createDetachedQueryFrom(metadata);

		if (aTransactionId != null) {
			transactionMetadata = BCcgTocTextBlockTransactionEOMetadata.tocTextBlockTransaction;
			query.leftJoin(transactionMetadata).on(
					Expressions.allOf(
							metadata.tocTextBlockId.eq(transactionMetadata.tocTextBlock.tocTextBlockId),
							transactionMetadata.transaction.transactionId.eq(aTransactionId)));

			query.where(transactionMetadata.isNull().or(transactionMetadata.isExcluded.isFalse()));
		}

		if (active != null) {
			query.where(metadata.active.eq(active));
		}

		return query;
	}

	@Override
	protected void addSingleItemPredicate(HibernateQuery<BCiTocTextBlockItemOTO> aQuery, BCcDataId aItemId) {
		aQuery.where(metadata.tocTextBlockId.eq(aItemId));
	}

	@Override
	protected Class<? extends BCiTocTextBlockItemOTO> getResultTypeClass() {
		return BCcgdTocTextBlockItemOTO.class;
	}

	@Override
	protected Map<String, Expression<?>> getFieldProjectionMap() {

		Map<String, Expression<?>> fieldProjectionMap = new HashMap<>(25);

		fieldProjectionMap.put(
				BCcgTOMetadata.PLANNING_MONETARY_ACTION_TOC_TEXT_BLOCK_ITEM_OTO.IS_SELECTED,
				transactionMetadata == null
						? Expressions.asBoolean(false)
						: new CaseBuilder()
								.when(transactionMetadata.isNull())
								.then(false)
								.otherwise(transactionMetadata.isSelected));

		fieldProjectionMap.put(
				BCcgTOMetadata.PLANNING_MONETARY_ACTION_TOC_TEXT_BLOCK_ITEM_OTO.TOC_TEXT_BLOCK_ID,
				metadata.tocTextBlockId);
		fieldProjectionMap.put(
				BCcgTOMetadata.PLANNING_MONETARY_ACTION_TOC_TEXT_BLOCK_ITEM_OTO.TOC_TEXT_BLOCK_CODE,
				metadata.tocTextBlockCode);
		fieldProjectionMap.put(
				BCcgTOMetadata.PLANNING_MONETARY_ACTION_TOC_TEXT_BLOCK_ITEM_OTO.TOC_CATEGORY_NAME,
				metadata.categoryName);
		fieldProjectionMap.put(
				BCcgTOMetadata.PLANNING_MONETARY_ACTION_TOC_TEXT_BLOCK_ITEM_OTO.KEYWORD,
				metadata.keyword);
		fieldProjectionMap.put(
				BCcgTOMetadata.PLANNING_MONETARY_ACTION_TOC_TEXT_BLOCK_ITEM_OTO.ACTIVE,
				metadata.active);
		fieldProjectionMap.put(
				BCcgTOMetadata.PLANNING_MONETARY_ACTION_TOC_TEXT_BLOCK_ITEM_OTO.USED,
				metadata.isUsed);
		fieldProjectionMap.put(
				BCcgTOMetadata.PLANNING_MONETARY_ACTION_TOC_TEXT_BLOCK_ITEM_OTO.FOR_INTERNAL,
				metadata.isForInternal);
		fieldProjectionMap.put(
				BCcgTOMetadata.PLANNING_MONETARY_ACTION_TOC_TEXT_BLOCK_ITEM_OTO.FOR_DEALER,
				metadata.isForDealer);
		fieldProjectionMap.put(
				BCcgTOMetadata.PLANNING_MONETARY_ACTION_TOC_TEXT_BLOCK_ITEM_OTO.FOR_CUSTOMER,
				metadata.isForCustomer);
		fieldProjectionMap.put(
				BCcgTOMetadata.PLANNING_MONETARY_ACTION_TOC_TEXT_BLOCK_ITEM_OTO.FORMATTED_TEXT,
				metadata.formattedText);
		fieldProjectionMap.put(
				BCcgTOMetadata.PLANNING_MONETARY_ACTION_TOC_TEXT_BLOCK_ITEM_OTO.PLAIN_TEXT,
				metadata.plainText);
		fieldProjectionMap.put(
				BCcgTOMetadata.PLANNING_MONETARY_ACTION_TOC_TEXT_BLOCK_ITEM_OTO.IS_IMPORTANT,
				metadata.isImportant);
		fieldProjectionMap.put(
				BCcgTOMetadata.PLANNING_MONETARY_ACTION_TOC_TEXT_BLOCK_ITEM_OTO.CREATED_BY_USER_NAME,
				metadata.createdByUserName);
		fieldProjectionMap.put(
				BCcgTOMetadata.PLANNING_MONETARY_ACTION_TOC_TEXT_BLOCK_ITEM_OTO.CREATED_AT,
				metadata.createdAt);
		fieldProjectionMap.put(
				BCcgTOMetadata.PLANNING_MONETARY_ACTION_TOC_TEXT_BLOCK_ITEM_OTO.CHANGED_BY_USER_NAME,
				metadata.changedByUserName);
		fieldProjectionMap.put(
				BCcgTOMetadata.PLANNING_MONETARY_ACTION_TOC_TEXT_BLOCK_ITEM_OTO.CHANGED_AT,
				metadata.changedAt);

		return fieldProjectionMap;
	}

	@Override
	protected ComparableExpression<BCcDataId> getIdProjection() {
		return metadata.tocTextBlockId;
	}

	@Override
	protected void addDefaultOrder(HibernateQuery<BCiTocTextBlockItemOTO> aQuery) {
		aQuery.orderBy(metadata.tocTextBlockId.asc());
	}
}
