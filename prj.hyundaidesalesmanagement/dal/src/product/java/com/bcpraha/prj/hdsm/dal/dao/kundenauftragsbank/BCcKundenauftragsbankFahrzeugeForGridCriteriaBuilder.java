package com.bcpraha.prj.hdsm.dal.dao.kundenauftragsbank;

import static com.bcpraha.common.hibernate.criterion.BCsCriteriaUtils.resolvePropertyName;

import org.hibernate.criterion.Order;
import org.hibernate.criterion.ProjectionList;
import org.hibernate.criterion.Projections;
import org.hibernate.criterion.Restrictions;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.criterion.BCcAbstractCriteriaBuilder;
import com.bcpraha.common.hibernate.criterion.BCcDetachedCriteria;
import com.bcpraha.prj.hdsm.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.hdsm.dal.eo.kundenauftragsbank.BCcVBdKundenauftragsbankFahrzeugEO;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgEOMetadata;

/**
 * <p>
 * Title: {@link BCcKundenauftragsbankFahrzeugeForGridCriteriaBuilder}
 * </p>
 * <p>
 * Description: BCcKundenauftragsbankFahrzeugeForGridCriteriaBuilder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vaclav.pustejovsky
 * @date 25.11.2022 9:26
 */
public class BCcKundenauftragsbankFahrzeugeForGridCriteriaBuilder extends BCcAbstractCriteriaBuilder<BCcDetachedCriteria> {

	private String kundenauftragsbankFahrzeugeForGridEntityAlias;

	@Override
	protected void initBuilder(String aCriteriaBuilderAlias) {
		super.initBuilder(aCriteriaBuilderAlias);

		kundenauftragsbankFahrzeugeForGridEntityAlias = resolveEntityAlias("kab", aCriteriaBuilderAlias);
	}

	@Override
	protected BCcDetachedCriteria createCriteria(BCcDataId aBCcDataId) {
		BCcDetachedCriteria criteria = BCcDetachedCriteria.forClass(BCcVBdKundenauftragsbankFahrzeugEO.class, kundenauftragsbankFahrzeugeForGridEntityAlias);
		return criteria;
	}

	@Override
	protected void addSingleItemCriterion(BCcDetachedCriteria aCriteria, BCcDataId aItemId) {
		aCriteria.add(Restrictions.eq(resolvePropertyName(kundenauftragsbankFahrzeugeForGridEntityAlias, BCcgEOMetadata.V_BD_HAENDLER_EO.ID_HAENDLER), aItemId));
	}

	@Override
	protected ProjectionList buildProjectionList() {
		ProjectionList projectionList = Projections.projectionList();

		projectionList.add(
				Projections.property(resolvePropertyName(kundenauftragsbankFahrzeugeForGridEntityAlias, BCcgEOMetadata.V_BD_KUNDENAUFTRAGSBANK_FAHRZEUG_EO.HAUPT_HAENDLER_NUMMER)),
				BCcgTOMetadata.KUNDENAUFTRAGSBANK_KUNDENAUFTRAGSBANK_FAHRZEUGE_BROWSE_VIEW_ITEM_OTO.HAUPT_HDL_NR);

		projectionList.add(
				Projections.property(resolvePropertyName(kundenauftragsbankFahrzeugeForGridEntityAlias, BCcgEOMetadata.V_BD_KUNDENAUFTRAGSBANK_FAHRZEUG_EO.DISTRIKT_CODE)),
				BCcgTOMetadata.KUNDENAUFTRAGSBANK_KUNDENAUFTRAGSBANK_FAHRZEUGE_BROWSE_VIEW_ITEM_OTO.DISTRIKT);

		projectionList.add(
				Projections.property(resolvePropertyName(kundenauftragsbankFahrzeugeForGridEntityAlias, BCcgEOMetadata.V_BD_KUNDENAUFTRAGSBANK_FAHRZEUG_EO.FGN)),
				BCcgTOMetadata.KUNDENAUFTRAGSBANK_KUNDENAUFTRAGSBANK_FAHRZEUGE_BROWSE_VIEW_ITEM_OTO.FGN);

		projectionList.add(
				Projections.property(resolvePropertyName(kundenauftragsbankFahrzeugeForGridEntityAlias, BCcgEOMetadata.V_BD_KUNDENAUFTRAGSBANK_FAHRZEUG_EO.HAENDLER_NUMMER)),
				BCcgTOMetadata.KUNDENAUFTRAGSBANK_KUNDENAUFTRAGSBANK_FAHRZEUGE_BROWSE_VIEW_ITEM_OTO.HDL_NR);

		projectionList.add(
				Projections.property(resolvePropertyName(kundenauftragsbankFahrzeugeForGridEntityAlias, BCcgEOMetadata.V_BD_KUNDENAUFTRAGSBANK_FAHRZEUG_EO.HAENDLER_NAME)),
				BCcgTOMetadata.KUNDENAUFTRAGSBANK_KUNDENAUFTRAGSBANK_FAHRZEUGE_BROWSE_VIEW_ITEM_OTO.HDL_NAME);

		projectionList.add(
				Projections.property(resolvePropertyName(kundenauftragsbankFahrzeugeForGridEntityAlias, BCcgEOMetadata.V_BD_KUNDENAUFTRAGSBANK_FAHRZEUG_EO.BESTELLUNG_NUMMER)),
				BCcgTOMetadata.KUNDENAUFTRAGSBANK_KUNDENAUFTRAGSBANK_FAHRZEUGE_BROWSE_VIEW_ITEM_OTO.BESTELL_NR);

		projectionList.add(
				Projections.property(resolvePropertyName(kundenauftragsbankFahrzeugeForGridEntityAlias, BCcgEOMetadata.V_BD_KUNDENAUFTRAGSBANK_FAHRZEUG_EO.FSC_CODE)),
				BCcgTOMetadata.KUNDENAUFTRAGSBANK_KUNDENAUFTRAGSBANK_FAHRZEUGE_BROWSE_VIEW_ITEM_OTO.FSC_CODE);

		projectionList.add(
				Projections.property(resolvePropertyName(kundenauftragsbankFahrzeugeForGridEntityAlias, BCcgEOMetadata.V_BD_KUNDENAUFTRAGSBANK_FAHRZEUG_EO.MODELL_NAME)),
				BCcgTOMetadata.KUNDENAUFTRAGSBANK_KUNDENAUFTRAGSBANK_FAHRZEUGE_BROWSE_VIEW_ITEM_OTO.MODELL);

		projectionList.add(
				Projections.property(resolvePropertyName(kundenauftragsbankFahrzeugeForGridEntityAlias, BCcgEOMetadata.V_BD_KUNDENAUFTRAGSBANK_FAHRZEUG_EO.MODELL_BEZEICHNUNG)),
				BCcgTOMetadata.KUNDENAUFTRAGSBANK_KUNDENAUFTRAGSBANK_FAHRZEUGE_BROWSE_VIEW_ITEM_OTO.MODELLBEZEICHNUNG);

		projectionList.add(
				Projections.property(resolvePropertyName(kundenauftragsbankFahrzeugeForGridEntityAlias, BCcgEOMetadata.V_BD_KUNDENAUFTRAGSBANK_FAHRZEUG_EO.FARBE_NAME_AUSSEN)),
				BCcgTOMetadata.KUNDENAUFTRAGSBANK_KUNDENAUFTRAGSBANK_FAHRZEUGE_BROWSE_VIEW_ITEM_OTO.FARBE);

		projectionList.add(
				Projections.property(resolvePropertyName(kundenauftragsbankFahrzeugeForGridEntityAlias, BCcgEOMetadata.V_BD_KUNDENAUFTRAGSBANK_FAHRZEUG_EO.ENDE_KUNDE_NAME)),
				BCcgTOMetadata.KUNDENAUFTRAGSBANK_KUNDENAUFTRAGSBANK_FAHRZEUGE_BROWSE_VIEW_ITEM_OTO.ENDKUNDEN_NAME);

		projectionList.add(
				Projections.property(resolvePropertyName(kundenauftragsbankFahrzeugeForGridEntityAlias, BCcgEOMetadata.V_BD_KUNDENAUFTRAGSBANK_FAHRZEUG_EO.KUNDENVERTRAG_DATUM)),
				BCcgTOMetadata.KUNDENAUFTRAGSBANK_KUNDENAUFTRAGSBANK_FAHRZEUGE_BROWSE_VIEW_ITEM_OTO.KD_VERTRAGSDATUM);

		projectionList.add(
				Projections.property(resolvePropertyName(kundenauftragsbankFahrzeugeForGridEntityAlias, BCcgEOMetadata.V_BD_KUNDENAUFTRAGSBANK_FAHRZEUG_EO.KUNDENVERTRAG_ART)),
				BCcgTOMetadata.KUNDENAUFTRAGSBANK_KUNDENAUFTRAGSBANK_FAHRZEUGE_BROWSE_VIEW_ITEM_OTO.KD_VERTRAGSART);

		projectionList.add(
				Projections.property(resolvePropertyName(kundenauftragsbankFahrzeugeForGridEntityAlias, BCcgEOMetadata.V_BD_KUNDENAUFTRAGSBANK_FAHRZEUG_EO.HAENDLER_NUMMER_AKL_ZULASSUNG)),
				BCcgTOMetadata.KUNDENAUFTRAGSBANK_KUNDENAUFTRAGSBANK_FAHRZEUGE_BROWSE_VIEW_ITEM_OTO.ZULASSUNG_HDL_NR);

		projectionList.add(
				Projections.property(resolvePropertyName(kundenauftragsbankFahrzeugeForGridEntityAlias, BCcgEOMetadata.V_BD_KUNDENAUFTRAGSBANK_FAHRZEUG_EO.PLAN_ZULASSUNG_DATUM)),
				BCcgTOMetadata.KUNDENAUFTRAGSBANK_KUNDENAUFTRAGSBANK_FAHRZEUGE_BROWSE_VIEW_ITEM_OTO.GEPLANTES_ERSTZULASSUNGSDATUM);

		projectionList.add(
				Projections.property(resolvePropertyName(kundenauftragsbankFahrzeugeForGridEntityAlias, BCcgEOMetadata.V_BD_KUNDENAUFTRAGSBANK_FAHRZEUG_EO.STATUS)),
				BCcgTOMetadata.KUNDENAUFTRAGSBANK_KUNDENAUFTRAGSBANK_FAHRZEUGE_BROWSE_VIEW_ITEM_OTO.PRODUKTIONSSTATUS);

		projectionList.add(
				Projections.property(resolvePropertyName(kundenauftragsbankFahrzeugeForGridEntityAlias, BCcgEOMetadata.V_BD_KUNDENAUFTRAGSBANK_FAHRZEUG_EO.VERKAUFSTYP_NAME)),
				BCcgTOMetadata.KUNDENAUFTRAGSBANK_KUNDENAUFTRAGSBANK_FAHRZEUGE_BROWSE_VIEW_ITEM_OTO.ZULASSUNGSTYP);

		projectionList.add(
				Projections.property(resolvePropertyName(kundenauftragsbankFahrzeugeForGridEntityAlias, BCcgEOMetadata.V_BD_KUNDENAUFTRAGSBANK_FAHRZEUG_EO.FAKTURA_DATUM)),
				BCcgTOMetadata.KUNDENAUFTRAGSBANK_KUNDENAUFTRAGSBANK_FAHRZEUGE_BROWSE_VIEW_ITEM_OTO.FAKTURIERT_AM);

		projectionList.add(
				Projections.property(resolvePropertyName(kundenauftragsbankFahrzeugeForGridEntityAlias, BCcgEOMetadata.V_BD_KUNDENAUFTRAGSBANK_FAHRZEUG_EO.ANKUNFT_HAENDLER_DATUM)),
				BCcgTOMetadata.KUNDENAUFTRAGSBANK_KUNDENAUFTRAGSBANK_FAHRZEUGE_BROWSE_VIEW_ITEM_OTO.ANKUNFT_HDL_AM);

		projectionList.add(
				Projections.property(resolvePropertyName(kundenauftragsbankFahrzeugeForGridEntityAlias, BCcgEOMetadata.V_BD_KUNDENAUFTRAGSBANK_FAHRZEUG_EO.STAND_TAGE_SEIT_FAKTURA)),
				BCcgTOMetadata.KUNDENAUFTRAGSBANK_KUNDENAUFTRAGSBANK_FAHRZEUGE_BROWSE_VIEW_ITEM_OTO.STANDTAGE_SEIT_FAKTURIERUNG);

		projectionList.add(
				Projections.property(resolvePropertyName(kundenauftragsbankFahrzeugeForGridEntityAlias, BCcgEOMetadata.V_BD_KUNDENAUFTRAGSBANK_FAHRZEUG_EO.ZULASSUNG_DATUM)),
				BCcgTOMetadata.KUNDENAUFTRAGSBANK_KUNDENAUFTRAGSBANK_FAHRZEUGE_BROWSE_VIEW_ITEM_OTO.ZULASSUNG_DATUM);

		projectionList.add(
				Projections.property(resolvePropertyName(kundenauftragsbankFahrzeugeForGridEntityAlias, BCcgEOMetadata.V_BD_KUNDENAUFTRAGSBANK_FAHRZEUG_EO.ZULASSUNG_ERFASST_AM)),
				BCcgTOMetadata.KUNDENAUFTRAGSBANK_KUNDENAUFTRAGSBANK_FAHRZEUGE_BROWSE_VIEW_ITEM_OTO.ZULASSUNG_ERFASST_AM);

		projectionList.add(
				Projections.property(resolvePropertyName(kundenauftragsbankFahrzeugeForGridEntityAlias, BCcgEOMetadata.V_BD_KUNDENAUFTRAGSBANK_FAHRZEUG_EO.STANDTAGE_SEIT_LIEFERUNG)),
				BCcgTOMetadata.KUNDENAUFTRAGSBANK_KUNDENAUFTRAGSBANK_FAHRZEUGE_BROWSE_VIEW_ITEM_OTO.STANDTAGE_SEIT_LIEFERUNG);

		return projectionList;
	}

	@Override
	protected void addDefaultOrder(BCcDetachedCriteria aCriteria) {
		aCriteria.addOrder(Order.asc(resolvePropertyName(kundenauftragsbankFahrzeugeForGridEntityAlias, BCcgEOMetadata.V_BD_KUNDENAUFTRAGSBANK_FAHRZEUG_EO.ID_BESTELLUNG)), true);
	}
}

