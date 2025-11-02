package com.bcpraha.prj.hdsm.dal.dao.meinefzg;

import static com.bcpraha.common.hibernate.criterion.BCsCriteriaUtils.resolvePropertyName;

import org.hibernate.criterion.Order;
import org.hibernate.criterion.ProjectionList;
import org.hibernate.criterion.Projections;
import org.hibernate.criterion.Restrictions;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.criterion.BCcAbstractCriteriaBuilder;
import com.bcpraha.common.hibernate.criterion.BCcDetachedCriteria;
import com.bcpraha.prj.hdsm.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.hdsm.dal.eo.meinefzg.BCcVBdMeineFahrzeugeEO;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgEOMetadata;

/**
 * <p>
 * Title: {@link BCcMeineFzgForGridCriteriaBuilder}
 * </p>
 * <p>
 * Description: Meine fahrzeuge for grid criteria builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Stefan Felber
 * @date 05.12.2019 10:11:30
 */
public class BCcMeineFzgForGridCriteriaBuilder extends BCcAbstractCriteriaBuilder<BCcDetachedCriteria> {

	private String meineFzgAlias;

	@Override
	protected void initBuilder(String aCriteriaBuilderAlias) {
		super.initBuilder(aCriteriaBuilderAlias);

		meineFzgAlias = resolveEntityAlias("mfzgcb", aCriteriaBuilderAlias);
	}

	@Override
	protected BCcDetachedCriteria createCriteria(BCcDataId aBCcDataId) {
		return BCcDetachedCriteria.forClass(BCcVBdMeineFahrzeugeEO.class, meineFzgAlias);
	}

	@Override
	protected void addSingleItemCriterion(BCcDetachedCriteria aDetachedCriteria, BCcDataId aBestellungId) {
		aDetachedCriteria.add(Restrictions.eq(
				resolvePropertyName(meineFzgAlias, BCcgEOMetadata.V_BD_MEINE_FAHRZEUGE_EO.ID_BESTELLUNG),
				aBestellungId));
	}

	@Override
	public ProjectionList buildProjectionList() {
		ProjectionList projectionList = Projections.projectionList();

		projectionList.add(
				Projections.property(resolvePropertyName(meineFzgAlias, BCcgEOMetadata.V_BD_MEINE_FAHRZEUGE_EO.ID_BESTELLUNG)),
				BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.ID_BESTELLUNG);
		projectionList.add(
				Projections.property(resolvePropertyName(meineFzgAlias, BCcgEOMetadata.V_BD_MEINE_FAHRZEUGE_EO.REGION_NAME)),
				BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.REGION);
		projectionList.add(
				Projections.property(resolvePropertyName(meineFzgAlias, BCcgEOMetadata.V_BD_MEINE_FAHRZEUGE_EO.DISTRIKT_CODE)),
				BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.DISTRIKT);
		projectionList.add(
				Projections.property(resolvePropertyName(meineFzgAlias, BCcgEOMetadata.V_BD_MEINE_FAHRZEUGE_EO.HAUPT_HAENDLER_NUMMER)),
				BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.HAUPT_HAENDLER_NUMMER);
		projectionList.add(
				Projections.property(resolvePropertyName(meineFzgAlias, BCcgEOMetadata.V_BD_MEINE_FAHRZEUGE_EO.HAUPT_HAENDLER_NAME)),
				BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.HAUPT_HAENDLER_NAME);
		projectionList.add(
				Projections.property(resolvePropertyName(meineFzgAlias, BCcgEOMetadata.V_BD_MEINE_FAHRZEUGE_EO.HAUPT_POOLING_HAENDLER_NUMMER)),
				BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.HAUPT_POOLING_HAENDLER_NUMMER);
		projectionList.add(
				Projections.property(resolvePropertyName(meineFzgAlias, BCcgEOMetadata.V_BD_MEINE_FAHRZEUGE_EO.HAUPT_POOLING_HAENDLER_NAME)),
				BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.HAUPT_POOLING_HAENDLER_NAME);
		projectionList.add(
				Projections.property(resolvePropertyName(meineFzgAlias, BCcgEOMetadata.V_BD_MEINE_FAHRZEUGE_EO.HAENDLER_NUMMER)),
				BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.HAENDLER_NUMMER);
		projectionList.add(
				Projections.property(resolvePropertyName(meineFzgAlias, BCcgEOMetadata.V_BD_MEINE_FAHRZEUGE_EO.HAENDLER_NAME)),
				BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.HAENDLER_NAME);
		projectionList.add(
				Projections.property(resolvePropertyName(meineFzgAlias, BCcgEOMetadata.V_BD_MEINE_FAHRZEUGE_EO.FGN)),
				BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.FGN);
		projectionList.add(
				Projections.property(resolvePropertyName(meineFzgAlias, BCcgEOMetadata.V_BD_MEINE_FAHRZEUGE_EO.BESTELLUNG_NUMMER)),
				BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.BESTELLUNG_NUMMER);
		projectionList.add(
				Projections.property(resolvePropertyName(meineFzgAlias, BCcgEOMetadata.V_BD_MEINE_FAHRZEUGE_EO.MODELL_GRUPPE_NAME)),
				BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.MODELL_GRUPPE_NAME);
		projectionList.add(
				Projections.property(resolvePropertyName(meineFzgAlias, BCcgEOMetadata.V_BD_MEINE_FAHRZEUGE_EO.MODELL_NAME)),
				BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.MODELL_NAME);
		projectionList.add(
				Projections.property(resolvePropertyName(meineFzgAlias, BCcgEOMetadata.V_BD_MEINE_FAHRZEUGE_EO.MODELL_BEZEICHNUNG)),
				BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.MODELL_BEZEICHNUNG);
		projectionList.add(
				Projections.property(resolvePropertyName(meineFzgAlias, BCcgEOMetadata.V_BD_MEINE_FAHRZEUGE_EO.MODELL_CODE)),
				BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.MODELL_CODE);
		projectionList.add(
				Projections.property(resolvePropertyName(meineFzgAlias, BCcgEOMetadata.V_BD_MEINE_FAHRZEUGE_EO.FSC_CODE)),
				BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.FSC_CODE);
		projectionList.add(
				Projections.property(resolvePropertyName(meineFzgAlias, BCcgEOMetadata.V_BD_MEINE_FAHRZEUGE_EO.MODELL_JAHR)),
				BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.MODELL_JAHR);
		projectionList.add(
			Projections.property(resolvePropertyName(meineFzgAlias, BCcgEOMetadata.V_BD_MEINE_FAHRZEUGE_EO.AUSSTATTUNG_VARIANTE)),
			BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.AUSSTATTUNG_VARIANTE);
		projectionList.add(
			Projections.property(resolvePropertyName(meineFzgAlias, BCcgEOMetadata.V_BD_MEINE_FAHRZEUGE_EO.FARBE_NAME_AUSSEN)),
			BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.FARBE_AUSSEN);
		projectionList.add(
			Projections.property(resolvePropertyName(meineFzgAlias, BCcgEOMetadata.V_BD_MEINE_FAHRZEUGE_EO.FARBE_NAME_INNEN)),
			BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.FARBE_INNEN);
		projectionList.add(
			Projections.property(resolvePropertyName(meineFzgAlias, BCcgEOMetadata.V_BD_MEINE_FAHRZEUGE_EO.KRAFTSTOFFART)),
			BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.KRAFTSTOFFART);
		projectionList.add(
			Projections.property(resolvePropertyName(meineFzgAlias, BCcgEOMetadata.V_BD_MEINE_FAHRZEUGE_EO.MOTORISIERUNG)),
			BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.MOTORISIERUNG);
		projectionList.add(
			Projections.property(resolvePropertyName(meineFzgAlias, BCcgEOMetadata.V_BD_MEINE_FAHRZEUGE_EO.GETRIEBE)),
			BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.GETRIEBE);
		projectionList.add(
			Projections.property(resolvePropertyName(meineFzgAlias, BCcgEOMetadata.V_BD_MEINE_FAHRZEUGE_EO.AUSSTATTUNG)),
			BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.AUSSTATTUNG);
		projectionList.add(
			Projections.property(resolvePropertyName(meineFzgAlias, BCcgEOMetadata.V_BD_MEINE_FAHRZEUGE_EO.AUFTRAGSART)),
			BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.AUFTRAGSART);
		projectionList.add(
			Projections.property(resolvePropertyName(meineFzgAlias, BCcgEOMetadata.V_BD_MEINE_FAHRZEUGE_EO.PHASE_BESTELLUNG)),
			BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.PHASE_BESTELLUNG);
		projectionList.add(
			Projections.property(resolvePropertyName(meineFzgAlias, BCcgEOMetadata.V_BD_MEINE_FAHRZEUGE_EO.STATUS)),
			BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.STATUS_BESTELLUNG);
		projectionList.add(
			Projections.property(resolvePropertyName(meineFzgAlias, BCcgEOMetadata.V_BD_MEINE_FAHRZEUGE_EO.STATUS_DATUM_VON)),
			BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.STATUS_DATUM_VON);
		projectionList.add(
			Projections.property(resolvePropertyName(meineFzgAlias, BCcgEOMetadata.V_BD_MEINE_FAHRZEUGE_EO.BESTELLUNG_DATUM)),
			BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.BESTELLUNG_DATUM);
		projectionList.add(
			Projections.property(resolvePropertyName(meineFzgAlias, BCcgEOMetadata.V_BD_MEINE_FAHRZEUGE_EO.HAENDLER_NUMMER_ALS_BESTELLUNG)),
			BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.HAENDLER_NUMMER_ALS_BESTELLUNG);
		projectionList.add(
				Projections.property(resolvePropertyName(meineFzgAlias, BCcgEOMetadata.V_BD_MEINE_FAHRZEUGE_EO.HAENDLER_NAME_ALS_BESTELLUNG)),
				BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.HAENDLER_NAME_ALS_BESTELLUNG);
		projectionList.add(
			Projections.property(resolvePropertyName(meineFzgAlias, BCcgEOMetadata.V_BD_MEINE_FAHRZEUGE_EO.ALLOKATION_DATUM)),
			BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.ALLOKATION_DATUM);
		projectionList.add(
				Projections.property(resolvePropertyName(meineFzgAlias, BCcgEOMetadata.V_BD_MEINE_FAHRZEUGE_EO.WUNSCH_LIEFER_DATUM)),
				BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.WUNSCH_LIEFER_DATUM);
		projectionList.add(
			Projections.property(resolvePropertyName(meineFzgAlias, BCcgEOMetadata.V_BD_MEINE_FAHRZEUGE_EO.IST_BESTELLUNG_STORNIERT)),
			BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.BESTELLUNG_STORNIERT);
		projectionList.add(
			Projections.property(resolvePropertyName(meineFzgAlias, BCcgEOMetadata.V_BD_MEINE_FAHRZEUGE_EO.BESTELLUNG_STORNO_DATUM)),
			BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.BESTELLUNG_STORNO_DATUM);
		projectionList.add(
			Projections.property(resolvePropertyName(meineFzgAlias, BCcgEOMetadata.V_BD_MEINE_FAHRZEUGE_EO.PRODUKTION_DATUM)),
			BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.PRODUCTION_DATUM);
		projectionList.add(
			Projections.property(resolvePropertyName(meineFzgAlias, BCcgEOMetadata.V_BD_MEINE_FAHRZEUGE_EO.ANKUNFT_IMPORTEUR_DATUM)),
			BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.ANKUNFT_IMPORTEUR_DATUM);
		projectionList.add(
			Projections.property(resolvePropertyName(meineFzgAlias, BCcgEOMetadata.V_BD_MEINE_FAHRZEUGE_EO.ANKUNFT_HAENDLER_DATUM)),
			BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.ANKUNFT_HAENDLER_DATUM);
		projectionList.add(
			Projections.property(resolvePropertyName(meineFzgAlias, BCcgEOMetadata.V_BD_MEINE_FAHRZEUGE_EO.FAKTURA_DATUM)),
			BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.FAKTURA_DATUM);
		projectionList.add(
			Projections.property(resolvePropertyName(meineFzgAlias, BCcgEOMetadata.V_BD_MEINE_FAHRZEUGE_EO.STANDTAGE_SEIT_FAKTURA)),
			BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.STANDTAGE_SEIT_FAKTURA);
		projectionList.add(
			Projections.property(resolvePropertyName(meineFzgAlias, BCcgEOMetadata.V_BD_MEINE_FAHRZEUGE_EO.STANDTAGE_KLASSE_SEIT_FAKTURA)),
			BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.STANDTAGE_KLASSE_SEIT_FAKTURA);
		projectionList.add(
			Projections.property(resolvePropertyName(meineFzgAlias, BCcgEOMetadata.V_BD_MEINE_FAHRZEUGE_EO.HAENDLER_NUMMER_ALS_FAKTURA)),
			BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.HAENDLER_NUMMER_ALS_FAKTURA);
		projectionList.add(
				Projections.property(resolvePropertyName(meineFzgAlias, BCcgEOMetadata.V_BD_MEINE_FAHRZEUGE_EO.HAENDLER_NAME_ALS_FAKTURA)),
				BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.HAENDLER_NAME_ALS_FAKTURA);
		projectionList.add(
			Projections.property(resolvePropertyName(meineFzgAlias, BCcgEOMetadata.V_BD_MEINE_FAHRZEUGE_EO.RECHNUNG_NUMMER)),
			BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.RECHNUNG_NUMMER);
		projectionList.add(
			Projections.property(resolvePropertyName(meineFzgAlias, BCcgEOMetadata.V_BD_MEINE_FAHRZEUGE_EO.UPE)),
			BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.UPE);
		projectionList.add(
			Projections.property(resolvePropertyName(meineFzgAlias, BCcgEOMetadata.V_BD_MEINE_FAHRZEUGE_EO.HEP)),
			BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.HEP);
		projectionList.add(
			Projections.property(resolvePropertyName(meineFzgAlias, BCcgEOMetadata.V_BD_MEINE_FAHRZEUGE_EO.IST_FAKTURA_STORNIERT_ODER_RUECKNAHME)),
			BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.FAKTURA_STORNIERT_ODER_RUECKNAHME);
		projectionList.add(
			Projections.property(resolvePropertyName(meineFzgAlias, BCcgEOMetadata.V_BD_MEINE_FAHRZEUGE_EO.FAKTURA_STORNO_DATUM)),
			BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.FAKTURA_STORNO_DATUM);
		projectionList.add(
			Projections.property(resolvePropertyName(meineFzgAlias, BCcgEOMetadata.V_BD_MEINE_FAHRZEUGE_EO.KFZ_RUECKNAHME_DATUM)),
			BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.KFZ_RUECKNAHME_DATUM);
		projectionList.add(
			Projections.property(resolvePropertyName(meineFzgAlias, BCcgEOMetadata.V_BD_MEINE_FAHRZEUGE_EO.KUNDENVERTRAG_DATUM)),
			BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.KUNDENVERTRAG_DATUM);
		projectionList.add(
			Projections.property(resolvePropertyName(meineFzgAlias, BCcgEOMetadata.V_BD_MEINE_FAHRZEUGE_EO.KUNDENVERTRAG_ERFASSUNG_DATUM)),
			BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.KUNDENVERTRAG_ERFASSUNG_DATUM);
		projectionList.add(
				Projections.property(resolvePropertyName(meineFzgAlias, BCcgEOMetadata.V_BD_MEINE_FAHRZEUGE_EO.KUNDENVERTRAG_ART)),
				BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.KUNDENVERTRAG_ART);
		projectionList.add(
			Projections.property(resolvePropertyName(meineFzgAlias, BCcgEOMetadata.V_BD_MEINE_FAHRZEUGE_EO.ZULASSUNG_DATUM)),
			BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.ZULASSUNG_DATUM);
		projectionList.add(
			Projections.property(resolvePropertyName(meineFzgAlias, BCcgEOMetadata.V_BD_MEINE_FAHRZEUGE_EO.ZULASSUNG_ERFASSUNG_DATUM)),
			BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.ZULASSUNG_ERFASSUNG_DATUM);
		projectionList.add(
			Projections.property(resolvePropertyName(meineFzgAlias, BCcgEOMetadata.V_BD_MEINE_FAHRZEUGE_EO.HAENDLER_NUMMER_ALS_ZULASSUNG)),
			BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.HAENDLER_NUMMER_ALS_ZULASSUNG);
		projectionList.add(
				Projections.property(resolvePropertyName(meineFzgAlias, BCcgEOMetadata.V_BD_MEINE_FAHRZEUGE_EO.HAENDLER_NAME_ALS_ZULASSUNG)),
				BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.HAENDLER_NAME_ALS_ZULASSUNG);
		projectionList.add(
			Projections.property(resolvePropertyName(meineFzgAlias, BCcgEOMetadata.V_BD_MEINE_FAHRZEUGE_EO.VERKAUFSTYP_CODE)),
			BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.VERKAUFSTYP_CODE);
		projectionList.add(
			Projections.property(resolvePropertyName(meineFzgAlias, BCcgEOMetadata.V_BD_MEINE_FAHRZEUGE_EO.VERKAUFSTYP_NAME)),
			BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.VERKAUFSTYP_NAME);
		projectionList.add(
			Projections.property(resolvePropertyName(meineFzgAlias, BCcgEOMetadata.V_BD_MEINE_FAHRZEUGE_EO.KFZ_KENNZEICHEN)),
			BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.KFZ_KENNZEICHEN);
		projectionList.add(
				Projections.property(resolvePropertyName(meineFzgAlias, BCcgEOMetadata.V_BD_MEINE_FAHRZEUGE_EO.VERKAEUFER_ID)),
				BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.VERKAEUFER_ID);
		projectionList.add(
				Projections.property(resolvePropertyName(meineFzgAlias, BCcgEOMetadata.V_BD_MEINE_FAHRZEUGE_EO.VERKAEUFER_NAME)),
				BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.VERKAEUFER_NAME);
		projectionList.add(
			Projections.property(resolvePropertyName(meineFzgAlias, BCcgEOMetadata.V_BD_MEINE_FAHRZEUGE_EO.ENDKUNDE_NAME)),
			BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.ENDKUNDE_NAME);
		projectionList.add(
			Projections.property(resolvePropertyName(meineFzgAlias, BCcgEOMetadata.V_BD_MEINE_FAHRZEUGE_EO.GROSSKUNDE_NUMMER)),
			BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.GROSSKUNDE_NUMMER);
		projectionList.add(
			Projections.property(resolvePropertyName(meineFzgAlias, BCcgEOMetadata.V_BD_MEINE_FAHRZEUGE_EO.ENDKUNDE_ZULASSUNG_DATUM)),
			BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.ENDKUNDE_ZULASSUNG_DATUM);
		projectionList.add(
			Projections.property(resolvePropertyName(meineFzgAlias, BCcgEOMetadata.V_BD_MEINE_FAHRZEUGE_EO.ENDKUNDE_ZULASSUNG_ERFASSUNG_DATUM)),
			BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.ENDKUNDE_ZULASSUNG_ERFASSUNG_DATUM);
		projectionList.add(
			Projections.property(resolvePropertyName(meineFzgAlias, BCcgEOMetadata.V_BD_MEINE_FAHRZEUGE_EO.ENDKUNDE_VERKAUFSTYP_CODE)),
			BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.ENDKUNDE_VERKAUFSTYP_CODE);
		projectionList.add(
			Projections.property(resolvePropertyName(meineFzgAlias, BCcgEOMetadata.V_BD_MEINE_FAHRZEUGE_EO.ENDKUNDE_VERKAUFSTYP_NAME)),
			BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.ENDKUNDE_VERKAUFSTYP_NAME);
		projectionList.add(
			Projections.property(resolvePropertyName(meineFzgAlias, BCcgEOMetadata.V_BD_MEINE_FAHRZEUGE_EO.ALTER_SEIT_HAENDLER_ZULASSUNG)),
			BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.ALTER_SEIT_HAENDLER_ZULASSUNG);
		projectionList.add(
			Projections.property(resolvePropertyName(meineFzgAlias, BCcgEOMetadata.V_BD_MEINE_FAHRZEUGE_EO.ALTER_KLASSE_SEIT_HAENDLER_ZULASSUNG)),
			BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.ALTER_KLASSE_SEIT_HAENDLER_ZULASSUNG);
		projectionList.add(
			Projections.property(resolvePropertyName(meineFzgAlias, BCcgEOMetadata.V_BD_MEINE_FAHRZEUGE_EO.STANDTAGE_SEIT_HAENDLER_ANKUNFT)),
			BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.STANDTAGE_SEIT_HAENDLER_ANKUNFT);

		projectionList.add(
				Projections.property(resolvePropertyName(meineFzgAlias, BCcgEOMetadata.V_BD_MEINE_FAHRZEUGE_EO.PLANNED_REG_DATE_VIN)),
				BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.PLANNED_REG_DATE_VIN);
		projectionList.add(
				Projections.property(resolvePropertyName(meineFzgAlias, BCcgEOMetadata.V_BD_MEINE_FAHRZEUGE_EO.PLANNED_REG_TYPE_VIN)),
				BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.PLANNED_REG_TYPE_VIN);
		projectionList.add(
				Projections.property(resolvePropertyName(meineFzgAlias, BCcgEOMetadata.V_BD_MEINE_FAHRZEUGE_EO.PLANNED_REG_ASAP_FLAG_VIN)),
				BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.PLANNED_REG_ASAP_FLAG_VIN);
		projectionList.add(
				Projections.property(resolvePropertyName(meineFzgAlias, BCcgEOMetadata.V_BD_MEINE_FAHRZEUGE_EO.PLANNED_REG_DATE_ORDER)),
				BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.PLANNED_REG_DATE_ORDER);
		projectionList.add(
				Projections.property(resolvePropertyName(meineFzgAlias, BCcgEOMetadata.V_BD_MEINE_FAHRZEUGE_EO.PLANNED_REG_TYPE_ORDER)),
				BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.PLANNED_REG_TYPE_ORDER);
		projectionList.add(
				Projections.property(resolvePropertyName(meineFzgAlias, BCcgEOMetadata.V_BD_MEINE_FAHRZEUGE_EO.PLANNED_REG_ASAP_FLAG_ORDER)),
				BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.PLANNED_REG_ASAP_FLAG_ORDER);
		projectionList.add(
				Projections.property(resolvePropertyName(meineFzgAlias, BCcgEOMetadata.V_BD_MEINE_FAHRZEUGE_EO.REQUESTED_DELIVERY_DATE)),
				BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.REQUESTED_DELIVERY_DATE);
		projectionList.add(
				Projections.property(resolvePropertyName(meineFzgAlias, BCcgEOMetadata.V_BD_MEINE_FAHRZEUGE_EO.VEHICLE_LOCATION_DESCRIPTION)),
				BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.VEHICLE_LOCATION_DESCRIPTION);
		projectionList.add(
				Projections.property(resolvePropertyName(meineFzgAlias, BCcgEOMetadata.V_BD_MEINE_FAHRZEUGE_EO.PRIMARY_STATUS)),
				BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.PRIMARY_STATUS);
		projectionList.add(
				Projections.property(resolvePropertyName(meineFzgAlias, BCcgEOMetadata.V_BD_MEINE_FAHRZEUGE_EO.PRIMARY_STATUS_DESCRIPTION)),
				BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.PRIMARY_STATUS_DESCRIPTION);
		projectionList.add(
				Projections.property(resolvePropertyName(meineFzgAlias, BCcgEOMetadata.V_BD_MEINE_FAHRZEUGE_EO.SECONDARY_STATUS)),
				BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.SECONDARY_STATUS);
		projectionList.add(
				Projections.property(resolvePropertyName(meineFzgAlias, BCcgEOMetadata.V_BD_MEINE_FAHRZEUGE_EO.SECONDARY_STATUS_DESCRIPTION)),
				BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.SECONDARY_STATUS_DESCRIPTION);
		projectionList.add(
				Projections.property(resolvePropertyName(meineFzgAlias, BCcgEOMetadata.V_BD_MEINE_FAHRZEUGE_EO.ETA_DATE)),
				BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.ETA_DATE);
		projectionList.add(
				Projections.property(resolvePropertyName(meineFzgAlias, BCcgEOMetadata.V_BD_MEINE_FAHRZEUGE_EO.PRODUCTION_STATUS)),
				BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.PRODUCTION_STATUS);
		projectionList.add(
				Projections.property(resolvePropertyName(meineFzgAlias, BCcgEOMetadata.V_BD_MEINE_FAHRZEUGE_EO.EXT_COLOR_CODE)),
				BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.EXT_COLOR_CODE);
		projectionList.add(
				Projections.property(resolvePropertyName(meineFzgAlias, BCcgEOMetadata.V_BD_MEINE_FAHRZEUGE_EO.INT_COLOR_CODE)),
				BCcgTOMetadata.MEINEFZG_MEINE_FZG_BROWSE_ITEM_OTO.INT_COLOR_CODE);

		return projectionList;
	}

	@Override
	protected void addDefaultOrder(BCcDetachedCriteria aDetachedCriteria) {
		aDetachedCriteria.addOrder(
				Order.asc(resolvePropertyName(meineFzgAlias, BCcgEOMetadata.V_BD_MEINE_FAHRZEUGE_EO.BESTELLUNG_NUMMER)),
				true);
	}
}
