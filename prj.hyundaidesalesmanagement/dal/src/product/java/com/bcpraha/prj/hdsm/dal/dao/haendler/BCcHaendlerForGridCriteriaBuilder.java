package com.bcpraha.prj.hdsm.dal.dao.haendler;

import static com.bcpraha.common.hibernate.criterion.BCsCriteriaUtils.resolvePropertyName;

import org.hibernate.criterion.Order;
import org.hibernate.criterion.ProjectionList;
import org.hibernate.criterion.Projections;
import org.hibernate.criterion.Restrictions;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.criterion.BCcAbstractCriteriaBuilder;
import com.bcpraha.common.hibernate.criterion.BCcDetachedCriteria;
import com.bcpraha.prj.hdsm.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.hdsm.dal.eo.haendler.BCcVBdHaendlerEO;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgEOMetadata;

/**
 * <p>
 * Title: {@link BCcHaendlerForGridCriteriaBuilder}
 * </p>
 * <p>
 * Description: BCcHaendlerrForGridCriteriaBuilder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author tomas.vinkler
 * @date 7/16/2020 2:24 PM
 */
public class BCcHaendlerForGridCriteriaBuilder extends BCcAbstractCriteriaBuilder<BCcDetachedCriteria> {

	private String haendlerForGridEntityAlias;

	@Override
	protected void initBuilder(String aCriteriaBuilderAlias) {
		super.initBuilder(aCriteriaBuilderAlias);

		haendlerForGridEntityAlias = resolveEntityAlias("hfgcb", aCriteriaBuilderAlias);
	}

	@Override
	protected BCcDetachedCriteria createCriteria(BCcDataId aBCcDataId) {
		BCcDetachedCriteria criteria = BCcDetachedCriteria.forClass(BCcVBdHaendlerEO.class, haendlerForGridEntityAlias);
		return criteria;
	}

	@Override
	protected void addSingleItemCriterion(BCcDetachedCriteria aCriteria, BCcDataId aItemId) {
		aCriteria.add(Restrictions.eq(resolvePropertyName(haendlerForGridEntityAlias, BCcgEOMetadata.V_BD_HAENDLER_EO.ID_HAENDLER), aItemId));
	}

	@Override
	protected ProjectionList buildProjectionList() {
		ProjectionList projectionList = Projections.projectionList();

		projectionList.add(
				Projections.property(resolvePropertyName(haendlerForGridEntityAlias, BCcgEOMetadata.V_BD_HAENDLER_EO.ID_HAENDLER)),
				BCcgTOMetadata.HAENDLER_HAENDLER_BROWSE_VIEW_ITEM_OTO.ID_HAENDLER);

		projectionList.add(
				Projections.property(resolvePropertyName(haendlerForGridEntityAlias, BCcgEOMetadata.V_BD_HAENDLER_EO.IS_ACTIVE)),
				BCcgTOMetadata.HAENDLER_HAENDLER_BROWSE_VIEW_ITEM_OTO.ACTIVE);

		projectionList.add(
				Projections.property(resolvePropertyName(haendlerForGridEntityAlias, BCcgEOMetadata.V_BD_HAENDLER_EO.IS_NEUWAGEN_HAENDLER)),
				BCcgTOMetadata.HAENDLER_HAENDLER_BROWSE_VIEW_ITEM_OTO.NEUWAGEN_HAENDLER);

		projectionList.add(
				Projections.property(resolvePropertyName(haendlerForGridEntityAlias, BCcgEOMetadata.V_BD_HAENDLER_EO.SALES_EROFFNUNG)),
				BCcgTOMetadata.HAENDLER_HAENDLER_BROWSE_VIEW_ITEM_OTO.SALES_EROFFNUNG);

		projectionList.add(
				Projections.property(resolvePropertyName(haendlerForGridEntityAlias, BCcgEOMetadata.V_BD_HAENDLER_EO.SALES_KUENDIGUNG)),
				BCcgTOMetadata.HAENDLER_HAENDLER_BROWSE_VIEW_ITEM_OTO.SALES_KUENDIGUNG);

		projectionList.add(
				Projections.property(resolvePropertyName(haendlerForGridEntityAlias, BCcgEOMetadata.V_BD_HAENDLER_EO.REGION)),
				BCcgTOMetadata.HAENDLER_HAENDLER_BROWSE_VIEW_ITEM_OTO.REGION);

		projectionList.add(
				Projections.property(resolvePropertyName(haendlerForGridEntityAlias, BCcgEOMetadata.V_BD_HAENDLER_EO.DISTRIKT)),
				BCcgTOMetadata.HAENDLER_HAENDLER_BROWSE_VIEW_ITEM_OTO.DISTRIKT);

		projectionList.add(
				Projections.property(resolvePropertyName(haendlerForGridEntityAlias, BCcgEOMetadata.V_BD_HAENDLER_EO.DISTRIKT_LEITER)),
				BCcgTOMetadata.HAENDLER_HAENDLER_BROWSE_VIEW_ITEM_OTO.DISTRIKT_LEITER);

		projectionList.add(
				Projections.property(resolvePropertyName(haendlerForGridEntityAlias, BCcgEOMetadata.V_BD_HAENDLER_EO.HAENDLER_ART)),
				BCcgTOMetadata.HAENDLER_HAENDLER_BROWSE_VIEW_ITEM_OTO.HAENDLER_ART);

		projectionList.add(
				Projections.property(resolvePropertyName(haendlerForGridEntityAlias, BCcgEOMetadata.V_BD_HAENDLER_EO.HAENDLER_NUMMER)),
				BCcgTOMetadata.HAENDLER_HAENDLER_BROWSE_VIEW_ITEM_OTO.HAENDLER_NUMMER);

		projectionList.add(
				Projections.property(resolvePropertyName(haendlerForGridEntityAlias, BCcgEOMetadata.V_BD_HAENDLER_EO.HAENDLER_NAME)),
				BCcgTOMetadata.HAENDLER_HAENDLER_BROWSE_VIEW_ITEM_OTO.HAENDLER_NAME);

		projectionList.add(
				Projections.property(resolvePropertyName(haendlerForGridEntityAlias, BCcgEOMetadata.V_BD_HAENDLER_EO.HAENDLER_ORT)),
				BCcgTOMetadata.HAENDLER_HAENDLER_BROWSE_VIEW_ITEM_OTO.HAENDLER_ORT);

		projectionList.add(
				Projections.property(resolvePropertyName(haendlerForGridEntityAlias, BCcgEOMetadata.V_BD_HAENDLER_EO.HAUPT_HAENDLER_NUMMER)),
				BCcgTOMetadata.HAENDLER_HAENDLER_BROWSE_VIEW_ITEM_OTO.HAUPT_HAENDLER_NUMMER);

		projectionList.add(
				Projections.property(resolvePropertyName(haendlerForGridEntityAlias, BCcgEOMetadata.V_BD_HAENDLER_EO.HAUPT_HAENDLER_NAME)),
				BCcgTOMetadata.HAENDLER_HAENDLER_BROWSE_VIEW_ITEM_OTO.HAUPT_HAENDLER_NAME);

		projectionList.add(
				Projections.property(resolvePropertyName(haendlerForGridEntityAlias, BCcgEOMetadata.V_BD_HAENDLER_EO.HAUPT_POOLING_HAENDLER_NUMMER)),
				BCcgTOMetadata.HAENDLER_HAENDLER_BROWSE_VIEW_ITEM_OTO.HAUPT_POOLING_HAENDLER_NUMMER);

		projectionList.add(
				Projections.property(resolvePropertyName(haendlerForGridEntityAlias, BCcgEOMetadata.V_BD_HAENDLER_EO.HAUPT_POOLING_HAENDLER_NAME)),
				BCcgTOMetadata.HAENDLER_HAENDLER_BROWSE_VIEW_ITEM_OTO.HAUPT_POOLING_HAENDLER_NAME);

		projectionList.add(
				Projections.property(resolvePropertyName(haendlerForGridEntityAlias, BCcgEOMetadata.V_BD_HAENDLER_EO.JVZ)),
				BCcgTOMetadata.HAENDLER_HAENDLER_BROWSE_VIEW_ITEM_OTO.JVZ);

		projectionList.add(
				Projections.property(resolvePropertyName(haendlerForGridEntityAlias, BCcgEOMetadata.V_BD_HAENDLER_EO.JVZ_VORJAHR)),
				BCcgTOMetadata.HAENDLER_HAENDLER_BROWSE_VIEW_ITEM_OTO.JVZ_VORJAHR);

		return projectionList;
	}

	@Override
	protected void addDefaultOrder(BCcDetachedCriteria aCriteria) {
		aCriteria.addOrder(Order.asc(resolvePropertyName(haendlerForGridEntityAlias, BCcgEOMetadata.V_BD_HAENDLER_EO.HAENDLER_NUMMER)), true);
		aCriteria.addOrder(Order.asc(resolvePropertyName(haendlerForGridEntityAlias, BCcgEOMetadata.V_BD_HAENDLER_EO.ID_HAENDLER)), true);
	}
}
