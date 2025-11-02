package com.bcpraha.prj.hdsm.dal.dao.planer.lwplaner;

import static com.bcpraha.common.hibernate.criterion.BCsCriteriaUtils.resolvePropertyName;

import org.hibernate.criterion.Order;
import org.hibernate.criterion.ProjectionList;
import org.hibernate.criterion.Projections;
import org.hibernate.criterion.Restrictions;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.criterion.BCcAbstractCriteriaBuilder;
import com.bcpraha.common.hibernate.criterion.BCcDetachedCriteria;
import com.bcpraha.prj.hdsm.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.hdsm.dal.eo.planer.lwplaner.BCcVBdLwPlanerEO;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgEOMetadata;

/**
 * <p>
 * Title: {@link BCcLwPlanerBrowseCriteriaBuilder}
 * </p>
 * <p>
 * Description: Haendler for grid criteria builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 22.11.2017 16:08
 */
public class BCcLwPlanerBrowseCriteriaBuilder extends BCcAbstractCriteriaBuilder<BCcDetachedCriteria> {

	private String lwPlanerForGridEntityAlias;

	@Override
	protected void initBuilder(String aCriteriaBuilderAlias) {
		super.initBuilder(aCriteriaBuilderAlias);

		lwPlanerForGridEntityAlias = resolveEntityAlias("hfgcb", aCriteriaBuilderAlias);
	}

	/* LPTASK ladislav.nagy 23.06.2020 9:08  Verify usage of BCcDataId */
	@Override
	protected BCcDetachedCriteria createCriteria(BCcDataId aTransactionId) {
		return BCcDetachedCriteria.forClass(BCcVBdLwPlanerEO.class, lwPlanerForGridEntityAlias);
	}

	@Override
	protected void addSingleItemCriterion(BCcDetachedCriteria aCriteria, BCcDataId aDealerId) {
		aCriteria.add(Restrictions.eq(
				resolvePropertyName(lwPlanerForGridEntityAlias, BCcgEOMetadata.V_BD_LW_PLANER_EO.ID_HAENDLER),
				aDealerId));
	}

	@Override
	protected ProjectionList buildProjectionList() {
		ProjectionList projectionList = Projections.projectionList();

		projectionList.add(
				Projections.property(resolvePropertyName(lwPlanerForGridEntityAlias, BCcgEOMetadata.V_BD_LW_PLANER_EO.ID_HAENDLER)),
				BCcgTOMetadata.PLANER_LWPLANER_BROWSE_LW_PLANER_BROWSE_VIEW_ITEM_OTO.HAENDLER_ID);
		projectionList.add(
				Projections.property(resolvePropertyName(lwPlanerForGridEntityAlias, BCcgEOMetadata.V_BD_LW_PLANER_EO.IS_ACTIVE)),
				BCcgTOMetadata.PLANER_LWPLANER_BROWSE_LW_PLANER_BROWSE_VIEW_ITEM_OTO.AKTIV);
		projectionList.add(
				Projections.property(resolvePropertyName(lwPlanerForGridEntityAlias, BCcgEOMetadata.V_BD_LW_PLANER_EO.IS_NEUWAGEN_HAENDLER)),
				BCcgTOMetadata.PLANER_LWPLANER_BROWSE_LW_PLANER_BROWSE_VIEW_ITEM_OTO.IS_NEUWAGEN_HAENDLER);
		projectionList.add(
				Projections.property(resolvePropertyName(lwPlanerForGridEntityAlias, BCcgEOMetadata.V_BD_LW_PLANER_EO.SALES_EROFFNUNG)),
				BCcgTOMetadata.PLANER_LWPLANER_BROWSE_LW_PLANER_BROWSE_VIEW_ITEM_OTO.SALES_EROFFNUNG);
		projectionList.add(
				Projections.property(resolvePropertyName(lwPlanerForGridEntityAlias, BCcgEOMetadata.V_BD_LW_PLANER_EO.SALES_KUENDIGUNG)),
				BCcgTOMetadata.PLANER_LWPLANER_BROWSE_LW_PLANER_BROWSE_VIEW_ITEM_OTO.SALES_KUENDIGUNG);
		projectionList.add(
				Projections.property(resolvePropertyName(lwPlanerForGridEntityAlias, BCcgEOMetadata.V_BD_LW_PLANER_EO.REGION)),
				BCcgTOMetadata.PLANER_LWPLANER_BROWSE_LW_PLANER_BROWSE_VIEW_ITEM_OTO.REGION);
		projectionList.add(
				Projections.property(resolvePropertyName(lwPlanerForGridEntityAlias, BCcgEOMetadata.V_BD_LW_PLANER_EO.DISTRIKT)),
				BCcgTOMetadata.PLANER_LWPLANER_BROWSE_LW_PLANER_BROWSE_VIEW_ITEM_OTO.DISTRIKT);
		projectionList.add(
				Projections.property(resolvePropertyName(lwPlanerForGridEntityAlias, BCcgEOMetadata.V_BD_LW_PLANER_EO.DISTRIKT_LEITER)),
				BCcgTOMetadata.PLANER_LWPLANER_BROWSE_LW_PLANER_BROWSE_VIEW_ITEM_OTO.DISTRIKT_LEITER);
		projectionList.add(
				Projections.property(resolvePropertyName(lwPlanerForGridEntityAlias, BCcgEOMetadata.V_BD_LW_PLANER_EO.IS_LW_MESSUNG)),
				BCcgTOMetadata.PLANER_LWPLANER_BROWSE_LW_PLANER_BROWSE_VIEW_ITEM_OTO.IS_LW_MESSUNG);
		projectionList.add(
				Projections.property(resolvePropertyName(lwPlanerForGridEntityAlias, BCcgEOMetadata.V_BD_LW_PLANER_EO.HAENDLER_ART)),
				BCcgTOMetadata.PLANER_LWPLANER_BROWSE_LW_PLANER_BROWSE_VIEW_ITEM_OTO.HAENDLER_ART);
		projectionList.add(
				Projections.property(resolvePropertyName(lwPlanerForGridEntityAlias, BCcgEOMetadata.V_BD_LW_PLANER_EO.HAENDLER_NUMMER)),
				BCcgTOMetadata.PLANER_LWPLANER_BROWSE_LW_PLANER_BROWSE_VIEW_ITEM_OTO.HAENDLER_NUMMER);
		projectionList.add(
				Projections.property(resolvePropertyName(lwPlanerForGridEntityAlias, BCcgEOMetadata.V_BD_LW_PLANER_EO.HAENDLER_NAME)),
				BCcgTOMetadata.PLANER_LWPLANER_BROWSE_LW_PLANER_BROWSE_VIEW_ITEM_OTO.HAENDLER_NAME);
		projectionList.add(
				Projections.property(resolvePropertyName(lwPlanerForGridEntityAlias, BCcgEOMetadata.V_BD_LW_PLANER_EO.HAENDLER_ORT)),
				BCcgTOMetadata.PLANER_LWPLANER_BROWSE_LW_PLANER_BROWSE_VIEW_ITEM_OTO.HAENDLER_ORT);
		projectionList.add(
				Projections.property(resolvePropertyName(lwPlanerForGridEntityAlias, BCcgEOMetadata.V_BD_LW_PLANER_EO.HAUPT_HAENDLER_NUMMER)),
				BCcgTOMetadata.PLANER_LWPLANER_BROWSE_LW_PLANER_BROWSE_VIEW_ITEM_OTO.HAUPT_HAENDLER_NUMMER);
		projectionList.add(
				Projections.property(resolvePropertyName(lwPlanerForGridEntityAlias, BCcgEOMetadata.V_BD_LW_PLANER_EO.HAUPT_HAENDLER_NAME)),
				BCcgTOMetadata.PLANER_LWPLANER_BROWSE_LW_PLANER_BROWSE_VIEW_ITEM_OTO.HAUPT_HAENDLER_NAME);
		projectionList.add(
				Projections.property(resolvePropertyName(lwPlanerForGridEntityAlias, BCcgEOMetadata.V_BD_LW_PLANER_EO.HAUPT_POOLING_HAENDLER_NUMMER)),
				BCcgTOMetadata.PLANER_LWPLANER_BROWSE_LW_PLANER_BROWSE_VIEW_ITEM_OTO.HAUPT_POOLING_HAENDLER_NUMMER);
		projectionList.add(
				Projections.property(resolvePropertyName(lwPlanerForGridEntityAlias, BCcgEOMetadata.V_BD_LW_PLANER_EO.HAUPT_POOLING_HAENDLER_NAME)),
				BCcgTOMetadata.PLANER_LWPLANER_BROWSE_LW_PLANER_BROWSE_VIEW_ITEM_OTO.HAUPT_POOLING_HAENDLER_NAME);
		projectionList.add(
				Projections.property(resolvePropertyName(lwPlanerForGridEntityAlias, BCcgEOMetadata.V_BD_LW_PLANER_EO.JVZ)),
				BCcgTOMetadata.PLANER_LWPLANER_BROWSE_LW_PLANER_BROWSE_VIEW_ITEM_OTO.JVZ);
		projectionList.add(
				Projections.property(resolvePropertyName(lwPlanerForGridEntityAlias, BCcgEOMetadata.V_BD_LW_PLANER_EO.JVZ_VORJAHR)),
				BCcgTOMetadata.PLANER_LWPLANER_BROWSE_LW_PLANER_BROWSE_VIEW_ITEM_OTO.JVZ_VORJAHR);
		projectionList.add(
				Projections.property(resolvePropertyName(lwPlanerForGridEntityAlias, BCcgEOMetadata.V_BD_LW_PLANER_EO.JVZ_EINSTUFUNG_LW)),
				BCcgTOMetadata.PLANER_LWPLANER_BROWSE_LW_PLANER_BROWSE_VIEW_ITEM_OTO.JVZ_EINSTUFUNG_LW);
		projectionList.add(
				Projections.property(resolvePropertyName(lwPlanerForGridEntityAlias, BCcgEOMetadata.V_BD_LW_PLANER_EO.JVZ_POOLING)),
				BCcgTOMetadata.PLANER_LWPLANER_BROWSE_LW_PLANER_BROWSE_VIEW_ITEM_OTO.JVZ_POOLING);
		projectionList.add(
				Projections.property(resolvePropertyName(lwPlanerForGridEntityAlias, BCcgEOMetadata.V_BD_LW_PLANER_EO.LW_MINDESTENS)),
				BCcgTOMetadata.PLANER_LWPLANER_BROWSE_LW_PLANER_BROWSE_VIEW_ITEM_OTO.LW_MINDESTENS);
		projectionList.add(
				Projections.property(resolvePropertyName(lwPlanerForGridEntityAlias, BCcgEOMetadata.V_BD_LW_PLANER_EO.LW_MINDESTENS_VORJAHR)),
				BCcgTOMetadata.PLANER_LWPLANER_BROWSE_LW_PLANER_BROWSE_VIEW_ITEM_OTO.LW_MINDESTENS_VORJAHR);
		projectionList.add(
				Projections.property(resolvePropertyName(lwPlanerForGridEntityAlias, BCcgEOMetadata.V_BD_LW_PLANER_EO.GEWERTET)),
				BCcgTOMetadata.PLANER_LWPLANER_BROWSE_LW_PLANER_BROWSE_VIEW_ITEM_OTO.GEWERTET);
		projectionList.add(
				Projections.property(resolvePropertyName(lwPlanerForGridEntityAlias, BCcgEOMetadata.V_BD_LW_PLANER_EO.GEWERTET_OHNE_KARENZ)),
				BCcgTOMetadata.PLANER_LWPLANER_BROWSE_LW_PLANER_BROWSE_VIEW_ITEM_OTO.GEWERTET_OHNE_KARENZ);
		projectionList.add(
				Projections.property(resolvePropertyName(lwPlanerForGridEntityAlias, BCcgEOMetadata.V_BD_LW_PLANER_EO.ANZAHL_ROT)),
				BCcgTOMetadata.PLANER_LWPLANER_BROWSE_LW_PLANER_BROWSE_VIEW_ITEM_OTO.ANZAHL_ROT);
		projectionList.add(
				Projections.property(resolvePropertyName(lwPlanerForGridEntityAlias, BCcgEOMetadata.V_BD_LW_PLANER_EO.ANZAHL_GRAU)),
				BCcgTOMetadata.PLANER_LWPLANER_BROWSE_LW_PLANER_BROWSE_VIEW_ITEM_OTO.ANZAHL_GRAU);
		projectionList.add(
				Projections.property(resolvePropertyName(lwPlanerForGridEntityAlias, BCcgEOMetadata.V_BD_LW_PLANER_EO.IS_LW_OK)),
				BCcgTOMetadata.PLANER_LWPLANER_BROWSE_LW_PLANER_BROWSE_VIEW_ITEM_OTO.IS_LW_OK);

		return projectionList;
	}

	@Override
	protected void addDefaultOrder(BCcDetachedCriteria aCriteria) {
		aCriteria.addOrder(
				Order.asc(resolvePropertyName(lwPlanerForGridEntityAlias, BCcgEOMetadata.V_BD_LW_PLANER_EO.HAENDLER_NUMMER)),
				true);
	}
}
