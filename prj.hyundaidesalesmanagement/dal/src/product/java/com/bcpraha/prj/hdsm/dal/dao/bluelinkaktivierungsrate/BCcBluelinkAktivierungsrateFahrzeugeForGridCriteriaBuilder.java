package com.bcpraha.prj.hdsm.dal.dao.bluelinkaktivierungsrate;

import static com.bcpraha.common.hibernate.criterion.BCsCriteriaUtils.resolvePropertyName;

import org.hibernate.criterion.Order;
import org.hibernate.criterion.ProjectionList;
import org.hibernate.criterion.Projections;
import org.hibernate.criterion.Restrictions;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.criterion.BCcAbstractCriteriaBuilder;
import com.bcpraha.common.hibernate.criterion.BCcDetachedCriteria;
import com.bcpraha.prj.hdsm.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.hdsm.dal.eo.bluelinkaktivierungsrate.BCcBluelinkAktivierungsrateFahrzeugEO;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgEOMetadata;

/**
 * <p>
 * Title: {@link BCcBluelinkAktivierungsrateFahrzeugeForGridCriteriaBuilder}
 * </p>
 * <p>
 * Description: BCcBluelinkAktivierungsrateFahrzeugeForGridCriteriaBuilder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author radka.kolembusova
 * @date 28.06.2023
 */
public class BCcBluelinkAktivierungsrateFahrzeugeForGridCriteriaBuilder extends BCcAbstractCriteriaBuilder<BCcDetachedCriteria> {

	private String bluelinkAktivierungsrateFahrzeugeForGridEntityAlias;

	@Override
	protected void initBuilder(String aCriteriaBuilderAlias) {
		super.initBuilder(aCriteriaBuilderAlias);

		bluelinkAktivierungsrateFahrzeugeForGridEntityAlias = resolveEntityAlias("blaf", aCriteriaBuilderAlias);
	}

	@Override
	protected BCcDetachedCriteria createCriteria(BCcDataId aBCcDataId) {
		BCcDetachedCriteria criteria = BCcDetachedCriteria.forClass(
				BCcBluelinkAktivierungsrateFahrzeugEO.class,
				bluelinkAktivierungsrateFahrzeugeForGridEntityAlias);
		return criteria;
	}

	@Override
	protected void addSingleItemCriterion(BCcDetachedCriteria aCriteria, BCcDataId aItemId) {
		aCriteria.add(Restrictions.eq(resolvePropertyName(
				bluelinkAktivierungsrateFahrzeugeForGridEntityAlias,
				BCcgEOMetadata.BLUELINK_AKTIVIERUNGSRATE_FAHRZEUG_EO.ID_BLUELINK_FAHRZEUG), aItemId));
	}

	@Override
	protected ProjectionList buildProjectionList() {
		ProjectionList projectionList = Projections.projectionList();

		projectionList.add(
				Projections.property(resolvePropertyName(
						bluelinkAktivierungsrateFahrzeugeForGridEntityAlias,
						BCcgEOMetadata.BLUELINK_AKTIVIERUNGSRATE_FAHRZEUG_EO.DISTRIKT_CODE)),
				BCcgTOMetadata.BLUELINKAKTIVIERUNGSRATE_BLUELINK_AKTIVIERUNGSRATE_FAHRZEUGE_BROWSE_VIEW_ITEM_OTO.DISTRICT_CODE);

		projectionList.add(
				Projections.property(resolvePropertyName(
						bluelinkAktivierungsrateFahrzeugeForGridEntityAlias,
						BCcgEOMetadata.BLUELINK_AKTIVIERUNGSRATE_FAHRZEUG_EO.HAUPT_HAENDLER_NUMMER)),
				BCcgTOMetadata.BLUELINKAKTIVIERUNGSRATE_BLUELINK_AKTIVIERUNGSRATE_FAHRZEUGE_BROWSE_VIEW_ITEM_OTO.HAUPT_HAENDLER_NUMMER);

		projectionList.add(
				Projections.property(resolvePropertyName(
						bluelinkAktivierungsrateFahrzeugeForGridEntityAlias,
						BCcgEOMetadata.BLUELINK_AKTIVIERUNGSRATE_FAHRZEUG_EO.HAENDLER_NUMMER)),
				BCcgTOMetadata.BLUELINKAKTIVIERUNGSRATE_BLUELINK_AKTIVIERUNGSRATE_FAHRZEUGE_BROWSE_VIEW_ITEM_OTO.HAENDLER_NUMMER);

		projectionList.add(
				Projections.property(resolvePropertyName(
						bluelinkAktivierungsrateFahrzeugeForGridEntityAlias,
						BCcgEOMetadata.BLUELINK_AKTIVIERUNGSRATE_FAHRZEUG_EO.HAENDLER_NAME)),
				BCcgTOMetadata.BLUELINKAKTIVIERUNGSRATE_BLUELINK_AKTIVIERUNGSRATE_FAHRZEUGE_BROWSE_VIEW_ITEM_OTO.HAENDLER_NAME);

		projectionList.add(
				Projections.property(resolvePropertyName(
						bluelinkAktivierungsrateFahrzeugeForGridEntityAlias,
						BCcgEOMetadata.BLUELINK_AKTIVIERUNGSRATE_FAHRZEUG_EO.FGN)),
				BCcgTOMetadata.BLUELINKAKTIVIERUNGSRATE_BLUELINK_AKTIVIERUNGSRATE_FAHRZEUGE_BROWSE_VIEW_ITEM_OTO.FGN);
		projectionList.add(
				Projections.property(resolvePropertyName(
						bluelinkAktivierungsrateFahrzeugeForGridEntityAlias,
						BCcgEOMetadata.BLUELINK_AKTIVIERUNGSRATE_FAHRZEUG_EO.BLUELINK_STATUS)),
				BCcgTOMetadata.BLUELINKAKTIVIERUNGSRATE_BLUELINK_AKTIVIERUNGSRATE_FAHRZEUGE_BROWSE_VIEW_ITEM_OTO.BLUELINK_STATUS);
		projectionList.add(
				Projections.property(resolvePropertyName(
						bluelinkAktivierungsrateFahrzeugeForGridEntityAlias,
						BCcgEOMetadata.BLUELINK_AKTIVIERUNGSRATE_FAHRZEUG_EO.MODELL_NAME)),
				BCcgTOMetadata.BLUELINKAKTIVIERUNGSRATE_BLUELINK_AKTIVIERUNGSRATE_FAHRZEUGE_BROWSE_VIEW_ITEM_OTO.MODELL_NAME);
		projectionList.add(
				Projections.property(resolvePropertyName(
						bluelinkAktivierungsrateFahrzeugeForGridEntityAlias,
						BCcgEOMetadata.BLUELINK_AKTIVIERUNGSRATE_FAHRZEUG_EO.VERKAUFSTYP_CODE)),
				BCcgTOMetadata.BLUELINKAKTIVIERUNGSRATE_BLUELINK_AKTIVIERUNGSRATE_FAHRZEUGE_BROWSE_VIEW_ITEM_OTO.VERKAUFSTYP_CODE);

		projectionList.add(
				Projections.property(resolvePropertyName(
						bluelinkAktivierungsrateFahrzeugeForGridEntityAlias,
						BCcgEOMetadata.BLUELINK_AKTIVIERUNGSRATE_FAHRZEUG_EO.VERKAUFSTYP_NAME)),
				BCcgTOMetadata.BLUELINKAKTIVIERUNGSRATE_BLUELINK_AKTIVIERUNGSRATE_FAHRZEUGE_BROWSE_VIEW_ITEM_OTO.VERKAUFSTYP_NAME);
		projectionList.add(
				Projections.property(resolvePropertyName(
						bluelinkAktivierungsrateFahrzeugeForGridEntityAlias,
						BCcgEOMetadata.BLUELINK_AKTIVIERUNGSRATE_FAHRZEUG_EO.ZULASSUNG_ERFASSUNG_DATUM)),
				BCcgTOMetadata.BLUELINKAKTIVIERUNGSRATE_BLUELINK_AKTIVIERUNGSRATE_FAHRZEUGE_BROWSE_VIEW_ITEM_OTO.ZULASSUNG_ERFASSUNG_DATUM);

		projectionList.add(
				Projections.property(resolvePropertyName(
						bluelinkAktivierungsrateFahrzeugeForGridEntityAlias,
						BCcgEOMetadata.BLUELINK_AKTIVIERUNGSRATE_FAHRZEUG_EO.ENDKUNDE_VERKAUFSTYP_CODE)),
				BCcgTOMetadata.BLUELINKAKTIVIERUNGSRATE_BLUELINK_AKTIVIERUNGSRATE_FAHRZEUGE_BROWSE_VIEW_ITEM_OTO.ENDKUNDE_VERKAUFSTYP_CODE);
		projectionList.add(
				Projections.property(resolvePropertyName(
						bluelinkAktivierungsrateFahrzeugeForGridEntityAlias,
						BCcgEOMetadata.BLUELINK_AKTIVIERUNGSRATE_FAHRZEUG_EO.ENDKUNDE_VERKAUFSTYP_NAME)),
				BCcgTOMetadata.BLUELINKAKTIVIERUNGSRATE_BLUELINK_AKTIVIERUNGSRATE_FAHRZEUGE_BROWSE_VIEW_ITEM_OTO.ENDKUNDE_VERKAUFSTYP_NAME);
		projectionList.add(
				Projections.property(resolvePropertyName(
						bluelinkAktivierungsrateFahrzeugeForGridEntityAlias,
						BCcgEOMetadata.BLUELINK_AKTIVIERUNGSRATE_FAHRZEUG_EO.ENDKUNDEN_VERKAUFSERFASS_DATUM)),
				BCcgTOMetadata.BLUELINKAKTIVIERUNGSRATE_BLUELINK_AKTIVIERUNGSRATE_FAHRZEUGE_BROWSE_VIEW_ITEM_OTO.ENDKUNDEN_VERKAUFSERFASS_DATUM);

		return projectionList;
	}

	@Override
	protected void addDefaultOrder(BCcDetachedCriteria aCriteria) {
		aCriteria.addOrder(Order.asc(resolvePropertyName(
				bluelinkAktivierungsrateFahrzeugeForGridEntityAlias,
				BCcgEOMetadata.BLUELINK_AKTIVIERUNGSRATE_FAHRZEUG_EO.HAENDLER_NUMMER)), true);
	}
}

