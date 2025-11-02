package com.bcpraha.prj.sdsc.dal.dao.community.highlight;

import java.util.HashMap;
import java.util.Map;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryDslFactory;
import com.bcpraha.prj.sdsc.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.sdsc.bl.common.to.community.highlight.BCcgdHighlightItemOTO;
import com.bcpraha.prj.sdsc.bl.common.to.community.highlight.BCiHighlightItemOTO;
import com.bcpraha.prj.sdsc.dal.dao.common.BCcCommonQueryBuilder;
import com.bcpraha.prj.sdsc.dal.eo.community.highlight.BCcgHighlightForGridEOMetadata;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.dsl.ComparableExpression;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcHighlightForGridQueryBuilder}
 * </p>
 * <p>
 * Description: Highlight For Grid criteria builder.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author sergio.kriz
 * @date 3/5/2019 10:39 AM
 */
public class BCcHighlightForGridQueryBuilder extends BCcCommonQueryBuilder<BCiHighlightItemOTO> {

	private final BCcDataId departmentId;

	private BCcgHighlightForGridEOMetadata metadata;

	/**
	 * Constructs {@link BCcHighlightForGridQueryBuilder}}
	 *
	 * @param aDepartmentId the department id
	 */
	public BCcHighlightForGridQueryBuilder(BCcDataId aDepartmentId) {
		super();
		departmentId = aDepartmentId;
	}

	@Override
	protected void initBuilder(String aQueryBuilderAlias) {
		super.initBuilder(aQueryBuilderAlias);
		String entityAlias = resolveEntityAlias("hfg", aQueryBuilderAlias);
		metadata = new BCcgHighlightForGridEOMetadata(entityAlias);
	}

	@Override
	protected HibernateQuery<BCiHighlightItemOTO> createQuery(BCcDataId aTransactionId) {
		HibernateQuery<BCiHighlightItemOTO> query = BCsQueryDslFactory.createDetachedQueryFrom(metadata);

		if (departmentId != null) {
			query.where(metadata.departmentId.eq(departmentId));
		}

		return query;
	}

	@Override
	protected void addSingleItemPredicate(HibernateQuery<BCiHighlightItemOTO> aQuery, BCcDataId aItemId) {
		aQuery.where(metadata.highlightId.eq(aItemId));
	}

	@Override
	protected Class<? extends BCiHighlightItemOTO> getResultTypeClass() {
		return BCcgdHighlightItemOTO.class;
	}

	@Override
	protected Map<String, Expression<?>> getFieldProjectionMap() {
		Map<String, Expression<?>> fieldProjectionMap = new HashMap<>(9);

		fieldProjectionMap.put(BCcgTOMetadata.COMMUNITY_HIGHLIGHT_HIGHLIGHT_ITEM_OTO.TEXT, metadata.text);
		fieldProjectionMap.put(BCcgTOMetadata.COMMUNITY_HIGHLIGHT_HIGHLIGHT_ITEM_OTO.ACTIVE, metadata.active);
		fieldProjectionMap.put(BCcgTOMetadata.COMMUNITY_HIGHLIGHT_HIGHLIGHT_ITEM_OTO.HIGHLIGHT_ID, metadata.highlightId);
		fieldProjectionMap.put(BCcgTOMetadata.COMMUNITY_HIGHLIGHT_HIGHLIGHT_ITEM_OTO.IMAGE_ID, metadata.imageId);
		fieldProjectionMap.put(BCcgTOMetadata.COMMUNITY_HIGHLIGHT_HIGHLIGHT_ITEM_OTO.CHANGED_AT, metadata.changedAt);
		fieldProjectionMap.put(BCcgTOMetadata.COMMUNITY_HIGHLIGHT_HIGHLIGHT_ITEM_OTO.LINK_URL, metadata.linkUrl);
		fieldProjectionMap.put(BCcgTOMetadata.COMMUNITY_HIGHLIGHT_HIGHLIGHT_ITEM_OTO.TITLE, metadata.title);
		fieldProjectionMap.put(BCcgTOMetadata.COMMUNITY_HIGHLIGHT_HIGHLIGHT_ITEM_OTO.CHANGED_BY_USER_NAME, metadata.changedByUserName);
		fieldProjectionMap.put(BCcgTOMetadata.COMMUNITY_HIGHLIGHT_HIGHLIGHT_ITEM_OTO.SORT_ORDER, metadata.sortOrder);

		return fieldProjectionMap;
	}

	@Override
	protected ComparableExpression<?> getIdentProjection() {
		return metadata.highlightId;
	}

	@Override
	protected void addDefaultOrder(HibernateQuery<BCiHighlightItemOTO> aQuery) {
		aQuery.orderBy(metadata.highlightId.asc());
	}

}
