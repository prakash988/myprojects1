package com.bcpraha.prj.hdsm.dal.dao.vbmonitor;

import static com.bcpraha.common.hibernate.criterion.BCsCriteriaUtils.resolvePropertyName;

import org.hibernate.criterion.Order;
import org.hibernate.criterion.ProjectionList;
import org.hibernate.criterion.Projections;
import org.hibernate.criterion.Restrictions;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.criterion.BCcAbstractCriteriaBuilder;
import com.bcpraha.common.hibernate.criterion.BCcDetachedCriteria;
import com.bcpraha.prj.hdsm.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.hdsm.dal.eo.vbmonitor.BCcVBdMonitorVolumenbonusEO;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgEOMetadata;

/**
 * <p>
 * Title: {@link BCcVbMonitorForGridCriteriaBuilder}
 * </p>
 * <p>
 * Description: Criteria builder for VB-Monitor browse
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 7/15/2019 2:35 PM
 */
public class BCcVbMonitorForGridCriteriaBuilder extends BCcAbstractCriteriaBuilder<BCcDetachedCriteria> {

	private String vbMonitorAlias;

	@Override
	protected void initBuilder(String aCriteriaBuilderAlias) {
		super.initBuilder(aCriteriaBuilderAlias);

		vbMonitorAlias = resolveEntityAlias("hfgcb", aCriteriaBuilderAlias);
	}

	@Override
	protected BCcDetachedCriteria createCriteria(BCcDataId aTransactionId) {
		return BCcDetachedCriteria.forClass(BCcVBdMonitorVolumenbonusEO.class, vbMonitorAlias);
	}

	@Override
	protected void addSingleItemCriterion(BCcDetachedCriteria aCriteria, BCcDataId aDealerId) {
		aCriteria.add(Restrictions.eq(
				resolvePropertyName(vbMonitorAlias, BCcgEOMetadata.V_BD_MONITOR_VOLUMENBONUS_EO.ID_HANDLER),
				aDealerId));
	}

	@Override
	protected ProjectionList buildProjectionList() {
		ProjectionList projectionList = Projections.projectionList();

		projectionList.add(
				Projections.property(resolvePropertyName(vbMonitorAlias, BCcgEOMetadata.V_BD_MONITOR_VOLUMENBONUS_EO.ID_HANDLER)),
				BCcgTOMetadata.VBMONITOR_VB_MONITOR_BROWSE_ITEM_OTO.ID_HANDLER);
		projectionList.add(
				Projections.property(resolvePropertyName(vbMonitorAlias, BCcgEOMetadata.V_BD_MONITOR_VOLUMENBONUS_EO.AKTIV)),
				BCcgTOMetadata.VBMONITOR_VB_MONITOR_BROWSE_ITEM_OTO.AKTIV);
		projectionList.add(
				Projections.property(resolvePropertyName(vbMonitorAlias, BCcgEOMetadata.V_BD_MONITOR_VOLUMENBONUS_EO.ANZAHL_ZULASSUNGEN_IM_AKT_JAHR)),
				BCcgTOMetadata.VBMONITOR_VB_MONITOR_BROWSE_ITEM_OTO.ANZAHL_ZULASSUNGEN_IM_AKT_JAHR);
		projectionList.add(
				Projections.property(resolvePropertyName(vbMonitorAlias, BCcgEOMetadata.V_BD_MONITOR_VOLUMENBONUS_EO.IST_NEUWAGEN_HAENDLER_ART)),
				BCcgTOMetadata.VBMONITOR_VB_MONITOR_BROWSE_ITEM_OTO.IST_NEUWAGEN_HAENDLER);
		projectionList.add(
				Projections.property(resolvePropertyName(vbMonitorAlias, BCcgEOMetadata.V_BD_MONITOR_VOLUMENBONUS_EO.SALES_EROEFFNUNG_DATUM)),
				BCcgTOMetadata.VBMONITOR_VB_MONITOR_BROWSE_ITEM_OTO.SALES_EROEFFNUNG_DATUM);
		projectionList.add(
				Projections.property(resolvePropertyName(vbMonitorAlias, BCcgEOMetadata.V_BD_MONITOR_VOLUMENBONUS_EO.SALES_KUENDIGUNG_DATUM)),
				BCcgTOMetadata.VBMONITOR_VB_MONITOR_BROWSE_ITEM_OTO.SALES_KUENDIGUNG_DATUM);
		projectionList.add(
				Projections.property(resolvePropertyName(vbMonitorAlias, BCcgEOMetadata.V_BD_MONITOR_VOLUMENBONUS_EO.REGION_NAME)),
				BCcgTOMetadata.VBMONITOR_VB_MONITOR_BROWSE_ITEM_OTO.REGION_NAME);
		projectionList.add(
				Projections.property(resolvePropertyName(vbMonitorAlias, BCcgEOMetadata.V_BD_MONITOR_VOLUMENBONUS_EO.DISTRIKT_CODE)),
				BCcgTOMetadata.VBMONITOR_VB_MONITOR_BROWSE_ITEM_OTO.DISTRIKT_CODE);
		projectionList.add(
				Projections.property(resolvePropertyName(vbMonitorAlias, BCcgEOMetadata.V_BD_MONITOR_VOLUMENBONUS_EO.DISTRIKT_LEITER_NAME)),
				BCcgTOMetadata.VBMONITOR_VB_MONITOR_BROWSE_ITEM_OTO.DISTRIKT_LEITER_NAME);
		projectionList.add(
				Projections.property(resolvePropertyName(vbMonitorAlias, BCcgEOMetadata.V_BD_MONITOR_VOLUMENBONUS_EO.IST_LW_HALTUNG)),
				BCcgTOMetadata.VBMONITOR_VB_MONITOR_BROWSE_ITEM_OTO.IST_LW_HALTUNG);
		projectionList.add(
				Projections.property(resolvePropertyName(vbMonitorAlias, BCcgEOMetadata.V_BD_MONITOR_VOLUMENBONUS_EO.HAENDLER_ART_BEZEICHNUNG)),
				BCcgTOMetadata.VBMONITOR_VB_MONITOR_BROWSE_ITEM_OTO.HAENDLER_ART);
		projectionList.add(
				Projections.property(resolvePropertyName(vbMonitorAlias, BCcgEOMetadata.V_BD_MONITOR_VOLUMENBONUS_EO.HAENDLER_NUMMER)),
				BCcgTOMetadata.VBMONITOR_VB_MONITOR_BROWSE_ITEM_OTO.HAENDLER_NUMMER);
		projectionList.add(
				Projections.property(resolvePropertyName(vbMonitorAlias, BCcgEOMetadata.V_BD_MONITOR_VOLUMENBONUS_EO.HAENDLER_NAME)),
				BCcgTOMetadata.VBMONITOR_VB_MONITOR_BROWSE_ITEM_OTO.HAENDLER_NAME);
		projectionList.add(
				Projections.property(resolvePropertyName(vbMonitorAlias, BCcgEOMetadata.V_BD_MONITOR_VOLUMENBONUS_EO.HAENDLER_ORT)),
				BCcgTOMetadata.VBMONITOR_VB_MONITOR_BROWSE_ITEM_OTO.HAENDLER_ORT);
		projectionList.add(
				Projections.property(resolvePropertyName(vbMonitorAlias, BCcgEOMetadata.V_BD_MONITOR_VOLUMENBONUS_EO.HAUPT_HAENDLER_NUMMER)),
				BCcgTOMetadata.VBMONITOR_VB_MONITOR_BROWSE_ITEM_OTO.HAUPT_HAENDLER_NUMMER);
		projectionList.add(
				Projections.property(resolvePropertyName(vbMonitorAlias, BCcgEOMetadata.V_BD_MONITOR_VOLUMENBONUS_EO.HAUPT_HAENDLER_NAME)),
				BCcgTOMetadata.VBMONITOR_VB_MONITOR_BROWSE_ITEM_OTO.HAUPT_HAENDLER_NAME);
		projectionList.add(
				Projections.property(resolvePropertyName(vbMonitorAlias, BCcgEOMetadata.V_BD_MONITOR_VOLUMENBONUS_EO.JVZ)),
				BCcgTOMetadata.VBMONITOR_VB_MONITOR_BROWSE_ITEM_OTO.JVZ);
		projectionList.add(
				Projections.property(resolvePropertyName(vbMonitorAlias, BCcgEOMetadata.V_BD_MONITOR_VOLUMENBONUS_EO.JVZ_VORJAHR)),
				BCcgTOMetadata.VBMONITOR_VB_MONITOR_BROWSE_ITEM_OTO.JVZ_VORJAHR);
		projectionList.add(
				Projections.property(resolvePropertyName(vbMonitorAlias, BCcgEOMetadata.V_BD_MONITOR_VOLUMENBONUS_EO.JVZ_EINSTUFUNG_VB)),
				BCcgTOMetadata.VBMONITOR_VB_MONITOR_BROWSE_ITEM_OTO.JVZ_EINSTUFUNG_VB);
		projectionList.add(
				Projections.property(resolvePropertyName(vbMonitorAlias, BCcgEOMetadata.V_BD_MONITOR_VOLUMENBONUS_EO.IST_LW_HALTUNG)),
				BCcgTOMetadata.VBMONITOR_VB_MONITOR_BROWSE_ITEM_OTO.IST_LW_HALTUNG);
		projectionList.add(
				Projections.property(resolvePropertyName(vbMonitorAlias, BCcgEOMetadata.V_BD_MONITOR_VOLUMENBONUS_EO.IST_HGSI_VORJAHR)),
				BCcgTOMetadata.VBMONITOR_VB_MONITOR_BROWSE_ITEM_OTO.IST_HGSI_VORJAHR);
		projectionList.add(
				Projections.property(resolvePropertyName(vbMonitorAlias, BCcgEOMetadata.V_BD_MONITOR_VOLUMENBONUS_EO.IST_VB_MESSUNG)),
				BCcgTOMetadata.VBMONITOR_VB_MONITOR_BROWSE_ITEM_OTO.IST_VB_MESSUNG);
		projectionList.add(
				Projections.property(resolvePropertyName(vbMonitorAlias, BCcgEOMetadata.V_BD_MONITOR_VOLUMENBONUS_EO.IST80_PROZENT_ZIELERREICH)),
				BCcgTOMetadata.VBMONITOR_VB_MONITOR_BROWSE_ITEM_OTO.IST80_PROZENT_ZIELERREICH);

		return projectionList;
	}

	@Override
	protected void addDefaultOrder(BCcDetachedCriteria aCriteria) {
		aCriteria.addOrder(
				Order.asc(resolvePropertyName(vbMonitorAlias, BCcgEOMetadata.V_BD_MONITOR_VOLUMENBONUS_EO.HAENDLER_NUMMER)),
				true);
	}
}