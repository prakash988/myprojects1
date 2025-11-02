package com.bcpraha.prj.hdsm.dal.dao.planer.vfwfillialen;

import static com.bcpraha.common.hibernate.criterion.BCsCriteriaUtils.resolvePropertyName;

import org.hibernate.criterion.Order;
import org.hibernate.criterion.ProjectionList;
import org.hibernate.criterion.Projections;
import org.hibernate.criterion.Restrictions;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.criterion.BCcAbstractCriteriaBuilder;
import com.bcpraha.common.hibernate.criterion.BCcDetachedCriteria;
import com.bcpraha.prj.hdsm.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.hdsm.dal.eo.planer.vfwfillialenplaner.BCcVBdVfwFillialenPlanerEO;
import com.bcpraha.prj.hdsm.dal.eo.planer.vfwplaner.BCcVBdVfwPlanerEO;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgEOMetadata;

/**
 * <p>
 * Title: {@link BCcVfwFillialenPlanerBrowseCriteriaBuilder}
 * </p>
 * <p>
 * Description: Vfw Fillialen Planer Browse Criteria Builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author nishanth.valappil
 * @date 17-02-2022 17:28
 */
public class BCcVfwFillialenPlanerBrowseCriteriaBuilder extends BCcAbstractCriteriaBuilder<BCcDetachedCriteria> {

	private String vfwFillialenPlanerForGridEntityAlias;

	@Override
	protected void initBuilder(String aCriteriaBuilderAlias) {
		super.initBuilder(aCriteriaBuilderAlias);

		vfwFillialenPlanerForGridEntityAlias = resolveEntityAlias("hfgcb", aCriteriaBuilderAlias);
	}

	/* LPTASK ladislav.nagy 23.06.2020 9:08  Verify usage of BCcDataId */
	@Override
	protected BCcDetachedCriteria createCriteria(BCcDataId aTransactionId) {
		return BCcDetachedCriteria.forClass(BCcVBdVfwFillialenPlanerEO.class, vfwFillialenPlanerForGridEntityAlias);
	}

	@Override
	protected void addSingleItemCriterion(BCcDetachedCriteria aCriteria, BCcDataId aDealerId) {
		aCriteria.add(Restrictions.eq(
				resolvePropertyName(vfwFillialenPlanerForGridEntityAlias, BCcgEOMetadata.V_BD_VFW_FILLIALEN_PLANER_EO.ID_HAENDLER),
				aDealerId));
	}

	@Override
	protected ProjectionList buildProjectionList() {
		ProjectionList projectionList = Projections.projectionList();

		projectionList.add(
				Projections.property(resolvePropertyName(vfwFillialenPlanerForGridEntityAlias, BCcgEOMetadata.V_BD_VFW_FILLIALEN_PLANER_EO.ID_HAENDLER)),
				BCcgTOMetadata.PLANER_VFWFILLIALENPLANER_BROWSE_VFW_FILLIALEN_PLANER_BROWSE_VIEW_ITEM_OTO.HAENDLER_ID);
		projectionList.add(
				Projections.property(resolvePropertyName(vfwFillialenPlanerForGridEntityAlias, BCcgEOMetadata.V_BD_VFW_FILLIALEN_PLANER_EO.AKTIV)),
				BCcgTOMetadata.PLANER_VFWFILLIALENPLANER_BROWSE_VFW_FILLIALEN_PLANER_BROWSE_VIEW_ITEM_OTO.AKTIV);
		projectionList.add(
				Projections.property(resolvePropertyName(
						vfwFillialenPlanerForGridEntityAlias,
						BCcgEOMetadata.V_BD_VFW_FILLIALEN_PLANER_EO.IST_NEUWAGEN_HAENDLER)),
				BCcgTOMetadata.PLANER_VFWFILLIALENPLANER_BROWSE_VFW_FILLIALEN_PLANER_BROWSE_VIEW_ITEM_OTO.IST_NEUWAGEN_HAENDLER);
		projectionList.add(
				Projections.property(resolvePropertyName(
						vfwFillialenPlanerForGridEntityAlias,
						BCcgEOMetadata.V_BD_VFW_FILLIALEN_PLANER_EO.SALES_EROEFFNUNG_DATUM)),
				BCcgTOMetadata.PLANER_VFWFILLIALENPLANER_BROWSE_VFW_FILLIALEN_PLANER_BROWSE_VIEW_ITEM_OTO.SALES_EROEFFNUNG_DATUM);
		projectionList.add(
				Projections.property(resolvePropertyName(
						vfwFillialenPlanerForGridEntityAlias,
						BCcgEOMetadata.V_BD_VFW_FILLIALEN_PLANER_EO.SALES_KUENDIGUNG_DATUM)),
				BCcgTOMetadata.PLANER_VFWFILLIALENPLANER_BROWSE_VFW_FILLIALEN_PLANER_BROWSE_VIEW_ITEM_OTO.SALES_KUENDIGUNG_DATUM);
		projectionList.add(
				Projections.property(resolvePropertyName(vfwFillialenPlanerForGridEntityAlias, BCcgEOMetadata.V_BD_VFW_FILLIALEN_PLANER_EO.REGION_NAME)),
				BCcgTOMetadata.PLANER_VFWFILLIALENPLANER_BROWSE_VFW_FILLIALEN_PLANER_BROWSE_VIEW_ITEM_OTO.REGION_NAME);
		projectionList.add(
				Projections.property(resolvePropertyName(vfwFillialenPlanerForGridEntityAlias, BCcgEOMetadata.V_BD_VFW_FILLIALEN_PLANER_EO.DISTRIKT_CODE)),
				BCcgTOMetadata.PLANER_VFWFILLIALENPLANER_BROWSE_VFW_FILLIALEN_PLANER_BROWSE_VIEW_ITEM_OTO.DISTRIKT_CODE);
		projectionList.add(
				Projections.property(resolvePropertyName(
						vfwFillialenPlanerForGridEntityAlias,
						BCcgEOMetadata.V_BD_VFW_FILLIALEN_PLANER_EO.DISTRIKT_LEITER_NAME)),
				BCcgTOMetadata.PLANER_VFWFILLIALENPLANER_BROWSE_VFW_FILLIALEN_PLANER_BROWSE_VIEW_ITEM_OTO.DISTRIKT_LEITER_NAME);
		projectionList.add(
				Projections.property(resolvePropertyName(vfwFillialenPlanerForGridEntityAlias, BCcgEOMetadata.V_BD_VFW_FILLIALEN_PLANER_EO.IST_VFW_MESSUNG)),
				BCcgTOMetadata.PLANER_VFWFILLIALENPLANER_BROWSE_VFW_FILLIALEN_PLANER_BROWSE_VIEW_ITEM_OTO.IST_VFW_MESSUNG);
		projectionList.add(
				Projections.property(resolvePropertyName(
						vfwFillialenPlanerForGridEntityAlias,
						BCcgEOMetadata.V_BD_VFW_FILLIALEN_PLANER_EO.HAENDLER_ART_BEZEICHNUNG)),
				BCcgTOMetadata.PLANER_VFWFILLIALENPLANER_BROWSE_VFW_FILLIALEN_PLANER_BROWSE_VIEW_ITEM_OTO.HAENDLER_ART_BEZEICHNUNG);
		projectionList.add(
				Projections.property(resolvePropertyName(vfwFillialenPlanerForGridEntityAlias, BCcgEOMetadata.V_BD_VFW_FILLIALEN_PLANER_EO.HAENDLER_NUMMER)),
				BCcgTOMetadata.PLANER_VFWFILLIALENPLANER_BROWSE_VFW_FILLIALEN_PLANER_BROWSE_VIEW_ITEM_OTO.HAENDLER_NUMMER);
		projectionList.add(
				Projections.property(resolvePropertyName(vfwFillialenPlanerForGridEntityAlias, BCcgEOMetadata.V_BD_VFW_FILLIALEN_PLANER_EO.HAENDLER_NAME)),
				BCcgTOMetadata.PLANER_VFWFILLIALENPLANER_BROWSE_VFW_FILLIALEN_PLANER_BROWSE_VIEW_ITEM_OTO.HAENDLER_NAME);
		projectionList.add(
				Projections.property(resolvePropertyName(vfwFillialenPlanerForGridEntityAlias, BCcgEOMetadata.V_BD_VFW_FILLIALEN_PLANER_EO.HAENDLER_ORT)),
				BCcgTOMetadata.PLANER_VFWFILLIALENPLANER_BROWSE_VFW_FILLIALEN_PLANER_BROWSE_VIEW_ITEM_OTO.HAENDLER_ORT);
		projectionList.add(
				Projections.property(resolvePropertyName(
						vfwFillialenPlanerForGridEntityAlias,
						BCcgEOMetadata.V_BD_VFW_FILLIALEN_PLANER_EO.HAUPT_HAENDLER_NUMMER)),
				BCcgTOMetadata.PLANER_VFWFILLIALENPLANER_BROWSE_VFW_FILLIALEN_PLANER_BROWSE_VIEW_ITEM_OTO.HAUPT_HAENDLER_NUMMER);
		projectionList.add(
				Projections.property(resolvePropertyName(
						vfwFillialenPlanerForGridEntityAlias,
						BCcgEOMetadata.V_BD_VFW_FILLIALEN_PLANER_EO.HAUPT_HAENDLER_NAME)),
				BCcgTOMetadata.PLANER_VFWFILLIALENPLANER_BROWSE_VFW_FILLIALEN_PLANER_BROWSE_VIEW_ITEM_OTO.HAUPT_HAENDLER_NAME);
		projectionList.add(
				Projections.property(resolvePropertyName(
						vfwFillialenPlanerForGridEntityAlias,
						BCcgEOMetadata.V_BD_VFW_FILLIALEN_PLANER_EO.HAUPT_POOLING_HAENDLER_NUMMER)),
				BCcgTOMetadata.PLANER_VFWFILLIALENPLANER_BROWSE_VFW_FILLIALEN_PLANER_BROWSE_VIEW_ITEM_OTO.HAUPT_POOLING_HAENDLER_NUMMER);
		projectionList.add(
				Projections.property(resolvePropertyName(
						vfwFillialenPlanerForGridEntityAlias,
						BCcgEOMetadata.V_BD_VFW_FILLIALEN_PLANER_EO.HAUPT_POOLING_HAENDLER_NAME)),
				BCcgTOMetadata.PLANER_VFWFILLIALENPLANER_BROWSE_VFW_FILLIALEN_PLANER_BROWSE_VIEW_ITEM_OTO.HAUPT_POOLING_HAENDLER_NAME);
		projectionList.add(
				Projections.property(resolvePropertyName(vfwFillialenPlanerForGridEntityAlias, BCcgEOMetadata.V_BD_VFW_FILLIALEN_PLANER_EO.JVZ)),
				BCcgTOMetadata.PLANER_VFWFILLIALENPLANER_BROWSE_VFW_FILLIALEN_PLANER_BROWSE_VIEW_ITEM_OTO.JVZ);
		projectionList.add(
				Projections.property(resolvePropertyName(vfwFillialenPlanerForGridEntityAlias, BCcgEOMetadata.V_BD_VFW_FILLIALEN_PLANER_EO.JVZ_VORJAHR)),
				BCcgTOMetadata.PLANER_VFWFILLIALENPLANER_BROWSE_VFW_FILLIALEN_PLANER_BROWSE_VIEW_ITEM_OTO.JVZ_VORJAHR);
		projectionList.add(
				Projections.property(resolvePropertyName(
						vfwFillialenPlanerForGridEntityAlias,
						BCcgEOMetadata.V_BD_VFW_FILLIALEN_PLANER_EO.JVZ_EINSTUFUNG_VFW)),
				BCcgTOMetadata.PLANER_VFWFILLIALENPLANER_BROWSE_VFW_FILLIALEN_PLANER_BROWSE_VIEW_ITEM_OTO.JVZ_EINSTUFUNG_VFW);
		projectionList.add(
				Projections.property(resolvePropertyName(vfwFillialenPlanerForGridEntityAlias, BCcgEOMetadata.V_BD_VFW_FILLIALEN_PLANER_EO.JVZ_POOLING)),
				BCcgTOMetadata.PLANER_VFWFILLIALENPLANER_BROWSE_VFW_FILLIALEN_PLANER_BROWSE_VIEW_ITEM_OTO.JVZ_POOLING);
		projectionList.add(
				Projections.property(resolvePropertyName(vfwFillialenPlanerForGridEntityAlias, BCcgEOMetadata.V_BD_VFW_FILLIALEN_PLANER_EO.VFW_MINDESTENS)),
				BCcgTOMetadata.PLANER_VFWFILLIALENPLANER_BROWSE_VFW_FILLIALEN_PLANER_BROWSE_VIEW_ITEM_OTO.VFW_MINDESTENS);
		projectionList.add(
				Projections.property(resolvePropertyName(
						vfwFillialenPlanerForGridEntityAlias,
						BCcgEOMetadata.V_BD_VFW_FILLIALEN_PLANER_EO.VFW_MINDESTENS_VORJAHR)),
				BCcgTOMetadata.PLANER_VFWFILLIALENPLANER_BROWSE_VFW_FILLIALEN_PLANER_BROWSE_VIEW_ITEM_OTO.VFW_MINDESTENS_VORJAHR);
		projectionList.add(
				Projections.property(resolvePropertyName(vfwFillialenPlanerForGridEntityAlias, BCcgEOMetadata.V_BD_VFW_FILLIALEN_PLANER_EO.GEWERTET)),
				BCcgTOMetadata.PLANER_VFWFILLIALENPLANER_BROWSE_VFW_FILLIALEN_PLANER_BROWSE_VIEW_ITEM_OTO.GEWERTET);
		projectionList.add(
				Projections.property(resolvePropertyName(
						vfwFillialenPlanerForGridEntityAlias,
						BCcgEOMetadata.V_BD_VFW_FILLIALEN_PLANER_EO.GEWERTET_OHNE_KARENZ)),
				BCcgTOMetadata.PLANER_VFWFILLIALENPLANER_BROWSE_VFW_FILLIALEN_PLANER_BROWSE_VIEW_ITEM_OTO.GEWERTET_OHNE_KARENZ);
		projectionList.add(
				Projections.property(resolvePropertyName(vfwFillialenPlanerForGridEntityAlias, BCcgEOMetadata.V_BD_VFW_FILLIALEN_PLANER_EO.ANZAHL_ROT)),
				BCcgTOMetadata.PLANER_VFWFILLIALENPLANER_BROWSE_VFW_FILLIALEN_PLANER_BROWSE_VIEW_ITEM_OTO.ANZAHL_ROT);
		projectionList.add(
				Projections.property(resolvePropertyName(vfwFillialenPlanerForGridEntityAlias, BCcgEOMetadata.V_BD_VFW_FILLIALEN_PLANER_EO.ANZAHL_GRAU)),
				BCcgTOMetadata.PLANER_VFWFILLIALENPLANER_BROWSE_VFW_FILLIALEN_PLANER_BROWSE_VIEW_ITEM_OTO.ANZAHL_GRAU);
		projectionList.add(
				Projections.property(resolvePropertyName(vfwFillialenPlanerForGridEntityAlias, BCcgEOMetadata.V_BD_VFW_FILLIALEN_PLANER_EO.IST_VFW_OK)),
				BCcgTOMetadata.PLANER_VFWFILLIALENPLANER_BROWSE_VFW_FILLIALEN_PLANER_BROWSE_VIEW_ITEM_OTO.IST_VFW_OK);

		return projectionList;
	}

	@Override
	protected void addDefaultOrder(BCcDetachedCriteria aCriteria) {
		aCriteria.addOrder(
				Order.asc(resolvePropertyName(vfwFillialenPlanerForGridEntityAlias, BCcgEOMetadata.V_BD_VFW_FILLIALEN_PLANER_EO.HAENDLER_NUMMER)),
				true);
	}
}
