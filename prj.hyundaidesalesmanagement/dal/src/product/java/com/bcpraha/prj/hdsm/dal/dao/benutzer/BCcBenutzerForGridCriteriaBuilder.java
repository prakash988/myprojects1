package com.bcpraha.prj.hdsm.dal.dao.benutzer;

import static com.bcpraha.common.hibernate.criterion.BCsCriteriaUtils.resolvePropertyName;

import org.hibernate.criterion.Order;
import org.hibernate.criterion.ProjectionList;
import org.hibernate.criterion.Projections;
import org.hibernate.criterion.Restrictions;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.criterion.BCcAbstractCriteriaBuilder;
import com.bcpraha.common.hibernate.criterion.BCcDetachedCriteria;
import com.bcpraha.prj.hdsm.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcVBdBenutzerEO;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgEOMetadata;

/**
 * <p>
 * Title: {@link BCcBenutzerForGridCriteriaBuilder}
 * </p>
 * <p>
 * Description: User for grid criteria builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 08.12.2017 13:23
 */
public class BCcBenutzerForGridCriteriaBuilder extends BCcAbstractCriteriaBuilder<BCcDetachedCriteria> {

	private String userForGridEntityAlias;

	@Override
	protected void initBuilder(String aCriteriaBuilderAlias) {
		super.initBuilder(aCriteriaBuilderAlias);

		userForGridEntityAlias = resolveEntityAlias("ufgcb", aCriteriaBuilderAlias);
	}

	@Override
	protected BCcDetachedCriteria createCriteria(BCcDataId aTransactionId) {
		BCcDetachedCriteria criteria = BCcDetachedCriteria.forClass(BCcVBdBenutzerEO.class, userForGridEntityAlias);
		return criteria;
	}

	@Override
	protected void addSingleItemCriterion(BCcDetachedCriteria aCriteria, BCcDataId aItemId) {
		aCriteria.add(Restrictions.eq(resolvePropertyName(userForGridEntityAlias, BCcgEOMetadata.V_BD_BENUTZER_EO.ID_BENUTZER), aItemId));
	}

	@Override
	protected ProjectionList buildProjectionList() {
		ProjectionList projectionList = Projections.projectionList();
		projectionList.add(
				Projections.property(resolvePropertyName(userForGridEntityAlias, BCcgEOMetadata.V_BD_BENUTZER_EO.ID_BENUTZER)),
				BCcgTOMetadata.ADMIN_BENUTZER_BROWSE_VIEW_ITEM_OTO.ID_BENUTZER);
		projectionList.add(
				Projections.property(resolvePropertyName(userForGridEntityAlias, BCcgEOMetadata.V_BD_BENUTZER_EO.SSO_USER_NAME)),
				BCcgTOMetadata.ADMIN_BENUTZER_BROWSE_VIEW_ITEM_OTO.SSO_BENUTZER_NAME);
		projectionList.add(
				Projections.property(resolvePropertyName(userForGridEntityAlias, BCcgEOMetadata.V_BD_BENUTZER_EO.VOR_NAME)),
				BCcgTOMetadata.ADMIN_BENUTZER_BROWSE_VIEW_ITEM_OTO.VORNAME);
		projectionList.add(
				Projections.property(resolvePropertyName(userForGridEntityAlias, BCcgEOMetadata.V_BD_BENUTZER_EO.NACH_NAME)),
				BCcgTOMetadata.ADMIN_BENUTZER_BROWSE_VIEW_ITEM_OTO.NACHNAME);
		projectionList.add(
				Projections.property(resolvePropertyName(userForGridEntityAlias, BCcgEOMetadata.V_BD_BENUTZER_EO.EMAIL)),
				BCcgTOMetadata.ADMIN_BENUTZER_BROWSE_VIEW_ITEM_OTO.EMAIL);
		projectionList.add(
				Projections.property(resolvePropertyName(userForGridEntityAlias, BCcgEOMetadata.V_BD_BENUTZER_EO.HAENDLER_NUMMER)),
				BCcgTOMetadata.ADMIN_BENUTZER_BROWSE_VIEW_ITEM_OTO.HAENDLER_NUMMER);
		projectionList.add(
				Projections.property(resolvePropertyName(userForGridEntityAlias, BCcgEOMetadata.V_BD_BENUTZER_EO.HAENDLER_NAME)),
				BCcgTOMetadata.ADMIN_BENUTZER_BROWSE_VIEW_ITEM_OTO.HAENDLER_NAME);
		projectionList.add(
				Projections.property(resolvePropertyName(userForGridEntityAlias, BCcgEOMetadata.V_BD_BENUTZER_EO.ORT)),
				BCcgTOMetadata.ADMIN_BENUTZER_BROWSE_VIEW_ITEM_OTO.HAENDLER_ORT);
		projectionList.add(
				Projections.property(resolvePropertyName(userForGridEntityAlias, BCcgEOMetadata.V_BD_BENUTZER_EO.HAUPT_HAENDLER_NAME)),
				BCcgTOMetadata.ADMIN_BENUTZER_BROWSE_VIEW_ITEM_OTO.HAUPT_HAENDLER_NAME);
		projectionList.add(
				Projections.property(resolvePropertyName(userForGridEntityAlias, BCcgEOMetadata.V_BD_BENUTZER_EO.HAUPT_HAENDLER_NUMMER)),
				BCcgTOMetadata.ADMIN_BENUTZER_BROWSE_VIEW_ITEM_OTO.HAUPT_HAENDLER_NUMMER);
		projectionList.add(
				Projections.property(resolvePropertyName(userForGridEntityAlias, BCcgEOMetadata.V_BD_BENUTZER_EO.TELEFON)),
				BCcgTOMetadata.ADMIN_BENUTZER_BROWSE_VIEW_ITEM_OTO.PHONE);
		projectionList.add(
				Projections.property(resolvePropertyName(userForGridEntityAlias, BCcgEOMetadata.V_BD_BENUTZER_EO.SSO_ROLLEN)),
				BCcgTOMetadata.ADMIN_BENUTZER_BROWSE_VIEW_ITEM_OTO.SSO_BENUTZER_ROLLEN);
		projectionList.add(
				Projections.property(resolvePropertyName(userForGridEntityAlias, BCcgEOMetadata.V_BD_BENUTZER_EO.SMS_ROLLEN)),
				BCcgTOMetadata.ADMIN_BENUTZER_BROWSE_VIEW_ITEM_OTO.BENUTZER_ROLLEN);
		projectionList.add(
				Projections.property(resolvePropertyName(userForGridEntityAlias, BCcgEOMetadata.V_BD_BENUTZER_EO.DISTRIKT_LISTE)),
				BCcgTOMetadata.ADMIN_BENUTZER_BROWSE_VIEW_ITEM_OTO.DISTRIKT_LIST);
		projectionList.add(
				Projections.property(resolvePropertyName(userForGridEntityAlias, BCcgEOMetadata.V_BD_BENUTZER_EO.REGION_LISTE)),
				BCcgTOMetadata.ADMIN_BENUTZER_BROWSE_VIEW_ITEM_OTO.REGION_LIST);
		projectionList.add(
				Projections.property(resolvePropertyName(userForGridEntityAlias, BCcgEOMetadata.V_BD_BENUTZER_EO.AKTIV)),
				BCcgTOMetadata.ADMIN_BENUTZER_BROWSE_VIEW_ITEM_OTO.HAENDLER_AKTIV);
		projectionList.add(
				Projections.property(resolvePropertyName(userForGridEntityAlias, BCcgEOMetadata.V_BD_BENUTZER_EO.ANGELEGT_AM)),
				BCcgTOMetadata.ADMIN_BENUTZER_BROWSE_VIEW_ITEM_OTO.ANGELEGT_AM);
		projectionList.add(
				Projections.property(resolvePropertyName(userForGridEntityAlias, BCcgEOMetadata.V_BD_BENUTZER_EO.GEAENDERT_AM)),
				BCcgTOMetadata.ADMIN_BENUTZER_BROWSE_VIEW_ITEM_OTO.GEAENDERT_AM);
		projectionList.add(
				Projections.property(resolvePropertyName(userForGridEntityAlias, BCcgEOMetadata.V_BD_BENUTZER_EO.LETZTER_LOGIN)),
				BCcgTOMetadata.ADMIN_BENUTZER_BROWSE_VIEW_ITEM_OTO.LETZTER_LOGIN);
		projectionList.add(
				Projections.property(resolvePropertyName(userForGridEntityAlias, BCcgEOMetadata.V_BD_BENUTZER_EO.SSO_AENDERUNG_DATUM)),
				BCcgTOMetadata.ADMIN_BENUTZER_BROWSE_VIEW_ITEM_OTO.SSO_AENDERUNG_DATUM);
		projectionList.add(
				Projections.property(resolvePropertyName(userForGridEntityAlias, BCcgEOMetadata.V_BD_BENUTZER_EO.SSO_ERSTELLUNG_DATUM)),
				BCcgTOMetadata.ADMIN_BENUTZER_BROWSE_VIEW_ITEM_OTO.SSO_ERSTELLUNG_DATUM);
		projectionList.add(
				Projections.property(resolvePropertyName(userForGridEntityAlias, BCcgEOMetadata.V_BD_BENUTZER_EO.HAENDLER_ART)),
				BCcgTOMetadata.ADMIN_BENUTZER_BROWSE_VIEW_ITEM_OTO.HAENDLER_ART_BEZEICHNUNG);
		projectionList.add(
				Projections.property(resolvePropertyName(userForGridEntityAlias, BCcgEOMetadata.V_BD_BENUTZER_EO.VOR_NAME)),
				BCcgTOMetadata.ADMIN_BENUTZER_BROWSE_VIEW_ITEM_OTO.CHANGED_BY_USER_NAME);
		projectionList.add(
				Projections.property(resolvePropertyName(userForGridEntityAlias, BCcgEOMetadata.V_BD_BENUTZER_EO.FUNKTION_CODE)),
				BCcgTOMetadata.ADMIN_BENUTZER_BROWSE_VIEW_ITEM_OTO.FUNKTION_CODE);
		projectionList.add(
				Projections.property(resolvePropertyName(userForGridEntityAlias, BCcgEOMetadata.V_BD_BENUTZER_EO.FUNKTION_BEZEICHNUNG_NAME)),
				BCcgTOMetadata.ADMIN_BENUTZER_BROWSE_VIEW_ITEM_OTO.FUNKTION_BEZEICHNUNG);
		projectionList.add(
				Projections.property(resolvePropertyName(userForGridEntityAlias, BCcgEOMetadata.V_BD_BENUTZER_EO.SSO_GUID)),
				BCcgTOMetadata.ADMIN_BENUTZER_BROWSE_VIEW_ITEM_OTO.SSO_BENUTZER_IDENT);

		return projectionList;
	}

	@Override
	protected void addDefaultOrder(BCcDetachedCriteria aCriteria) {
		aCriteria.addOrder(Order.asc(resolvePropertyName(userForGridEntityAlias, BCcgEOMetadata.V_BD_BENUTZER_EO.NACH_NAME)), true);
		aCriteria.addOrder(Order.asc(resolvePropertyName(userForGridEntityAlias, BCcgEOMetadata.V_BD_BENUTZER_EO.VOR_NAME)), true);
		aCriteria.addOrder(Order.asc(resolvePropertyName(userForGridEntityAlias, BCcgEOMetadata.V_BD_BENUTZER_EO.ID_BENUTZER)), true);
	}
}
