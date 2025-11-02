package com.bcpraha.prj.sdbp.dal.dao.planning.monetary;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.querydsl.query.BCcQueryBuilder;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryDslFactory;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryPredicateUtils;
import com.bcpraha.prj.sdbp.bl.common.planning.monetary.BCnPromoteActionVersionState;
import com.bcpraha.prj.sdbp.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.sdbp.bl.common.to.planning.monetary.action.BCcgdTocTextBlockPromoteActionItemOTO;
import com.bcpraha.prj.sdbp.bl.common.to.planning.monetary.action.BCiTocTextBlockPromoteActionItemOTO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcgTocTextBlockPromoteActionForGridEOMetadata;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.dsl.ComparableExpression;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcTocTextBlockPromoteActionQueryBuilder}
 * </p>
 * <p>
 * Description: Toc Text Block Promote Action Query Builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.jurcik
 * @date 10.10.2023 15:31
 */
public class BCcTocTextBlockPromoteActionQueryBuilder extends BCcQueryBuilder<BCiTocTextBlockPromoteActionItemOTO> {

	private BCcgTocTextBlockPromoteActionForGridEOMetadata metadata;

	private final BCcDataId tocTextBlockId;
	private final Collection<BCnPromoteActionVersionState> promoteActionVersionStateCollection;

	/**
	 * Constructs this class
	 *
	 * @param aTocTextBlockId toc text block id
	 * @param aPromoteActionVersionStateCollection the collection of the promote action version states
	 */
	public BCcTocTextBlockPromoteActionQueryBuilder(
			BCcDataId aTocTextBlockId,
			Collection<BCnPromoteActionVersionState> aPromoteActionVersionStateCollection) {
		tocTextBlockId = aTocTextBlockId;
		promoteActionVersionStateCollection = aPromoteActionVersionStateCollection;
	}

	@Override
	protected void initBuilder(String aQueryBuilderAlias) {
		String entityAlias = resolveEntityAlias("ttbpafg", aQueryBuilderAlias);
		metadata = new BCcgTocTextBlockPromoteActionForGridEOMetadata(entityAlias);
	}

	@Override
	protected HibernateQuery<BCiTocTextBlockPromoteActionItemOTO> createQuery(BCcDataId aTransactionId) {
		HibernateQuery<BCiTocTextBlockPromoteActionItemOTO> query = BCsQueryDslFactory.createDetachedQueryFrom(metadata);

		if (tocTextBlockId != null) {
			query.where(metadata.tocTextBlockId.eq(tocTextBlockId));
		}
		if (promoteActionVersionStateCollection != null) {
			query.where(BCsQueryPredicateUtils.createInPredicate(metadata.promoteActionVersionState, promoteActionVersionStateCollection, false));
		}

		return query;
	}

	@Override
	protected void addSingleItemPredicate(HibernateQuery<BCiTocTextBlockPromoteActionItemOTO> aQuery, BCcDataId aItemId) {
		aQuery.where(metadata.tocTextBlockPromoteActionId.eq(aItemId));
	}

	@Override
	protected Class<? extends BCiTocTextBlockPromoteActionItemOTO> getResultTypeClass() {
		return BCcgdTocTextBlockPromoteActionItemOTO.class;
	}

	@Override
	protected Map<String, Expression<?>> getFieldProjectionMap() {

		Map<String, Expression<?>> fieldProjectionMap = new HashMap<>();

		fieldProjectionMap.put(
				BCcgTOMetadata.PLANNING_MONETARY_ACTION_TOC_TEXT_BLOCK_PROMOTE_ACTION_ITEM_OTO.TOC_TEXT_BLOCK_PROMOTE_ACTION_ID,
				metadata.tocTextBlockPromoteActionId);
		fieldProjectionMap.put(
				BCcgTOMetadata.PLANNING_MONETARY_ACTION_TOC_TEXT_BLOCK_PROMOTE_ACTION_ITEM_OTO.PROMOTE_ACTION_CODE,
				metadata.promoteActionCode);
		fieldProjectionMap.put(
				BCcgTOMetadata.PLANNING_MONETARY_ACTION_TOC_TEXT_BLOCK_PROMOTE_ACTION_ITEM_OTO.PROMOTE_ACTION_NAME,
				metadata.promoteActionName);
		fieldProjectionMap.put(
				BCcgTOMetadata.PLANNING_MONETARY_ACTION_TOC_TEXT_BLOCK_PROMOTE_ACTION_ITEM_OTO.YEAR,
				metadata.year);
		fieldProjectionMap.put(
				BCcgTOMetadata.PLANNING_MONETARY_ACTION_TOC_TEXT_BLOCK_PROMOTE_ACTION_ITEM_OTO.PROMOTE_ACTION_VERSION_STATE,
				metadata.promoteActionVersionState);
		fieldProjectionMap.put(
				BCcgTOMetadata.PLANNING_MONETARY_ACTION_TOC_TEXT_BLOCK_PROMOTE_ACTION_ITEM_OTO.VERSION_NUMBER,
				metadata.versionNumber);

		return fieldProjectionMap;
	}

	@Override
	protected ComparableExpression<BCcDataId> getIdProjection() {
		return metadata.tocTextBlockPromoteActionId;
	}
}
