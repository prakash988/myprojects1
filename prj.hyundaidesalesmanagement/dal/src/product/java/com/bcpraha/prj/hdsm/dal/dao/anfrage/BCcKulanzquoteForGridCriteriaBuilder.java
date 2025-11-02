package com.bcpraha.prj.hdsm.dal.dao.anfrage;

import static com.bcpraha.common.hibernate.criterion.BCsCriteriaUtils.resolvePropertyName;

import org.hibernate.criterion.Order;
import org.hibernate.criterion.ProjectionList;
import org.hibernate.criterion.Projections;
import org.hibernate.criterion.Restrictions;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.criterion.BCcAbstractCriteriaBuilder;
import com.bcpraha.common.hibernate.criterion.BCcDetachedCriteria;
import com.bcpraha.prj.hdsm.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.hdsm.dal.eo.anfrage.BCcVBdKulanzquoteEO;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgEOMetadata;

/**
 * <p>
 * Title: {@link BCcKulanzquoteForGridCriteriaBuilder}
 * </p>
 * <p>
 * Description: Kulanz quote For Grid Criteria Builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author nishanth.valappil
 * @date 29-05-2023 10:30
 */
public class BCcKulanzquoteForGridCriteriaBuilder extends BCcAbstractCriteriaBuilder<BCcDetachedCriteria> {
	private String kulanzquoteAlias;

	@Override
	protected void initBuilder(String aCriteriaBuilderAlias) {
		super.initBuilder(aCriteriaBuilderAlias);

		kulanzquoteAlias = resolveEntityAlias("kulanzquote", aCriteriaBuilderAlias);
	}


	@Override
	protected BCcDetachedCriteria createCriteria(BCcDataId aTransactionId) {
		BCcDetachedCriteria criteria = BCcDetachedCriteria.forClass(BCcVBdKulanzquoteEO.class, kulanzquoteAlias);
		return criteria;
	}

	@Override
	protected void addSingleItemCriterion(BCcDetachedCriteria aCriteria, BCcDataId aItemId) {
		aCriteria.add(Restrictions.eq(resolvePropertyName(kulanzquoteAlias, BCcgEOMetadata.V_BD_KULANZQUOTE_EO.ID_HAENDLER), aItemId));
	}

	@Override
	protected ProjectionList buildProjectionList() {
		ProjectionList projectionList = Projections.projectionList();

		projectionList.add(
				Projections.property(resolvePropertyName(kulanzquoteAlias, BCcgEOMetadata.V_BD_KULANZQUOTE_EO.ID_HAENDLER)),
				BCcgTOMetadata.ANFRAGE_KULANZQUOTE_BROWSE_VIEW_ITEM_OTO.ID_HAENDLER);

		projectionList.add(
				Projections.property(resolvePropertyName(kulanzquoteAlias, BCcgEOMetadata.V_BD_KULANZQUOTE_EO.IS_ACTIVE)),
				BCcgTOMetadata.ANFRAGE_KULANZQUOTE_BROWSE_VIEW_ITEM_OTO.ACTIVE);

		projectionList.add(
				Projections.property(resolvePropertyName(kulanzquoteAlias, BCcgEOMetadata.V_BD_KULANZQUOTE_EO.IS_NEUWAGEN_HAENDLER)),
				BCcgTOMetadata.ANFRAGE_KULANZQUOTE_BROWSE_VIEW_ITEM_OTO.NEUWAGEN_HAENDLER);


		projectionList.add(
				Projections.property(resolvePropertyName(kulanzquoteAlias, BCcgEOMetadata.V_BD_KULANZQUOTE_EO.REGION)),
				BCcgTOMetadata.ANFRAGE_KULANZQUOTE_BROWSE_VIEW_ITEM_OTO.REGION);

		projectionList.add(
				Projections.property(resolvePropertyName(kulanzquoteAlias, BCcgEOMetadata.V_BD_KULANZQUOTE_EO.DISTRIKT)),
				BCcgTOMetadata.ANFRAGE_KULANZQUOTE_BROWSE_VIEW_ITEM_OTO.DISTRIKT);

		projectionList.add(
				Projections.property(resolvePropertyName(kulanzquoteAlias, BCcgEOMetadata.V_BD_KULANZQUOTE_EO.DISTRIKT_LEITER)),
				BCcgTOMetadata.ANFRAGE_KULANZQUOTE_BROWSE_VIEW_ITEM_OTO.DISTRIKT_LEITER);

		projectionList.add(
				Projections.property(resolvePropertyName(kulanzquoteAlias, BCcgEOMetadata.V_BD_KULANZQUOTE_EO.HAENDLER_ART)),
				BCcgTOMetadata.ANFRAGE_KULANZQUOTE_BROWSE_VIEW_ITEM_OTO.HAENDLER_ART);

		projectionList.add(
				Projections.property(resolvePropertyName(kulanzquoteAlias, BCcgEOMetadata.V_BD_KULANZQUOTE_EO.HAENDLER_NUMMER)),
				BCcgTOMetadata.ANFRAGE_KULANZQUOTE_BROWSE_VIEW_ITEM_OTO.HAENDLER_NUMMER);

		projectionList.add(
				Projections.property(resolvePropertyName(kulanzquoteAlias, BCcgEOMetadata.V_BD_KULANZQUOTE_EO.HAENDLER_NAME)),
				BCcgTOMetadata.ANFRAGE_KULANZQUOTE_BROWSE_VIEW_ITEM_OTO.HAENDLER_NAME);

		projectionList.add(
				Projections.property(resolvePropertyName(kulanzquoteAlias, BCcgEOMetadata.V_BD_KULANZQUOTE_EO.HAENDLER_ORT)),
				BCcgTOMetadata.ANFRAGE_KULANZQUOTE_BROWSE_VIEW_ITEM_OTO.HAENDLER_ORT);

		projectionList.add(
				Projections.property(resolvePropertyName(kulanzquoteAlias, BCcgEOMetadata.V_BD_KULANZQUOTE_EO.HAUPT_HAENDLER_NUMMER)),
				BCcgTOMetadata.ANFRAGE_KULANZQUOTE_BROWSE_VIEW_ITEM_OTO.HAUPT_HAENDLER_NUMMER);

		projectionList.add(
				Projections.property(resolvePropertyName(kulanzquoteAlias, BCcgEOMetadata.V_BD_KULANZQUOTE_EO.HAUPT_HAENDLER_NAME)),
				BCcgTOMetadata.ANFRAGE_KULANZQUOTE_BROWSE_VIEW_ITEM_OTO.HAUPT_HAENDLER_NAME);

		projectionList.add(
				Projections.property(resolvePropertyName(kulanzquoteAlias, BCcgEOMetadata.V_BD_KULANZQUOTE_EO.HAUPT_POOLING_HAENDLER_NUMMER)),
				BCcgTOMetadata.ANFRAGE_KULANZQUOTE_BROWSE_VIEW_ITEM_OTO.HAUPT_POOLING_HAENDLER_NUMMER);

		projectionList.add(
				Projections.property(resolvePropertyName(kulanzquoteAlias, BCcgEOMetadata.V_BD_KULANZQUOTE_EO.HAUPT_POOLING_HAENDLER_NAME)),
				BCcgTOMetadata.ANFRAGE_KULANZQUOTE_BROWSE_VIEW_ITEM_OTO.HAUPT_POOLING_HAENDLER_NAME);

		projectionList.add(
				Projections.property(resolvePropertyName(kulanzquoteAlias, BCcgEOMetadata.V_BD_KULANZQUOTE_EO.JVZ)),
				BCcgTOMetadata.ANFRAGE_KULANZQUOTE_BROWSE_VIEW_ITEM_OTO.JVZ);

		projectionList.add(
				Projections.property(resolvePropertyName(kulanzquoteAlias, BCcgEOMetadata.V_BD_KULANZQUOTE_EO.JVZ_VORJAHR)),
				BCcgTOMetadata.ANFRAGE_KULANZQUOTE_BROWSE_VIEW_ITEM_OTO.JVZ_VORJAHR);

		projectionList.add(
				Projections.property(resolvePropertyName(kulanzquoteAlias, BCcgEOMetadata.V_BD_KULANZQUOTE_EO.JVZ_JAHR)),
				BCcgTOMetadata.ANFRAGE_KULANZQUOTE_BROWSE_VIEW_ITEM_OTO.JVZ_JAHR);

		projectionList.add(
				Projections.property(resolvePropertyName(kulanzquoteAlias, BCcgEOMetadata.V_BD_KULANZQUOTE_EO.JVZ_VOR_JAHR_JAHR)),
				BCcgTOMetadata.ANFRAGE_KULANZQUOTE_BROWSE_VIEW_ITEM_OTO.JVZ_VORJAHR_JAHR);

		projectionList.add(
				Projections.property(resolvePropertyName(kulanzquoteAlias, BCcgEOMetadata.V_BD_KULANZQUOTE_EO.HDL_GRP_JAHR)),
				BCcgTOMetadata.ANFRAGE_KULANZQUOTE_BROWSE_VIEW_ITEM_OTO.HDL_GRP_JAHR);

		return projectionList;
	}

	@Override
	protected void addDefaultOrder(BCcDetachedCriteria aCriteria) {
		aCriteria.addOrder(Order.asc(resolvePropertyName(kulanzquoteAlias, BCcgEOMetadata.V_BD_KULANZQUOTE_EO.HAENDLER_NUMMER)), true);
		aCriteria.addOrder(Order.asc(resolvePropertyName(kulanzquoteAlias, BCcgEOMetadata.V_BD_KULANZQUOTE_EO.ID_HAENDLER)), true);
	}
}
