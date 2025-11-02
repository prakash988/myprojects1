package com.bcpraha.prj.hdsm.dal.penetrationsRate;

import static com.bcpraha.common.hibernate.criterion.BCsCriteriaUtils.resolvePropertyName;

import org.hibernate.criterion.Order;
import org.hibernate.criterion.ProjectionList;
import org.hibernate.criterion.Projections;
import org.hibernate.criterion.Restrictions;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.criterion.BCcAbstractCriteriaBuilder;
import com.bcpraha.common.hibernate.criterion.BCcDetachedCriteria;
import com.bcpraha.prj.hdsm.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.hdsm.dal.eo.penetrationsRate.BCcPenetrationFahrzeugEO;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgEOMetadata;

/**
 * <p>
 * Title: {@link BCcPenetrationsRateFahrzeugeForGridCriteriaBuilder}
 * </p>
 * <p>
 * Description: BCcPenetrationsRateFahrzeugeForGridCriteriaBuilder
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
public class BCcPenetrationsRateFahrzeugeForGridCriteriaBuilder extends BCcAbstractCriteriaBuilder<BCcDetachedCriteria> {

	private String penetrationsRateFahrzeugeForGridEntityAlias;

	@Override
	protected void initBuilder(String aCriteriaBuilderAlias) {
		super.initBuilder(aCriteriaBuilderAlias);

		penetrationsRateFahrzeugeForGridEntityAlias = resolveEntityAlias("blaf", aCriteriaBuilderAlias);
	}

	@Override
	protected BCcDetachedCriteria createCriteria(BCcDataId aBCcDataId) {
		BCcDetachedCriteria criteria = BCcDetachedCriteria.forClass(
				BCcPenetrationFahrzeugEO.class,
				penetrationsRateFahrzeugeForGridEntityAlias);
		return criteria;
	}

	@Override
	protected void addSingleItemCriterion(BCcDetachedCriteria aCriteria, BCcDataId aItemId) {
		aCriteria.add(Restrictions.eq(resolvePropertyName(
				penetrationsRateFahrzeugeForGridEntityAlias,
				BCcgEOMetadata.PENETRATION_FAHRZEUG_EO.ID_PENETRATIONS_RATE_FAHRZEUG), aItemId));
	}

	@Override
	protected ProjectionList buildProjectionList() {
		ProjectionList projectionList = Projections.projectionList();

		projectionList.add(
				Projections.property(resolvePropertyName(
						penetrationsRateFahrzeugeForGridEntityAlias,
						BCcgEOMetadata.PENETRATION_FAHRZEUG_EO.DISTRIKT_CODE)),
				BCcgTOMetadata.PENETRATIONS_RATE_PENETRATIONS_RATE_FAHRZEUGE_BROWSE_VIEW_ITEM_OTO.DISTRICT_CODE);

		projectionList.add(
				Projections.property(resolvePropertyName(
						penetrationsRateFahrzeugeForGridEntityAlias,
						BCcgEOMetadata.PENETRATION_FAHRZEUG_EO.HAUPT_HAENDLER_NUMMER)),
				BCcgTOMetadata.PENETRATIONS_RATE_PENETRATIONS_RATE_FAHRZEUGE_BROWSE_VIEW_ITEM_OTO.HAUPT_HAENDLER_NUMMER);

		projectionList.add(
				Projections.property(resolvePropertyName(
						penetrationsRateFahrzeugeForGridEntityAlias,
						BCcgEOMetadata.PENETRATION_FAHRZEUG_EO.HAENDLER_NUMMER)),
				BCcgTOMetadata.PENETRATIONS_RATE_PENETRATIONS_RATE_FAHRZEUGE_BROWSE_VIEW_ITEM_OTO.HAENDLER_NUMMER);

		projectionList.add(
				Projections.property(resolvePropertyName(
						penetrationsRateFahrzeugeForGridEntityAlias,
						BCcgEOMetadata.PENETRATION_FAHRZEUG_EO.HAENDLER_NAME)),
				BCcgTOMetadata.PENETRATIONS_RATE_PENETRATIONS_RATE_FAHRZEUGE_BROWSE_VIEW_ITEM_OTO.HAENDLER_NAME);

		projectionList.add(
				Projections.property(resolvePropertyName(
						penetrationsRateFahrzeugeForGridEntityAlias,
						BCcgEOMetadata.PENETRATION_FAHRZEUG_EO.FGN)),
				BCcgTOMetadata.PENETRATIONS_RATE_PENETRATIONS_RATE_FAHRZEUGE_BROWSE_VIEW_ITEM_OTO.FGN);

		projectionList.add(
				Projections.property(resolvePropertyName(
						penetrationsRateFahrzeugeForGridEntityAlias,
						BCcgEOMetadata.PENETRATION_FAHRZEUG_EO.BANK_NAME)),
				BCcgTOMetadata.PENETRATIONS_RATE_PENETRATIONS_RATE_FAHRZEUGE_BROWSE_VIEW_ITEM_OTO.BANKNAME);

		projectionList.add(
				Projections.property(resolvePropertyName(
						penetrationsRateFahrzeugeForGridEntityAlias,
						BCcgEOMetadata.PENETRATION_FAHRZEUG_EO.MODELL_NAME)),
				BCcgTOMetadata.PENETRATIONS_RATE_PENETRATIONS_RATE_FAHRZEUGE_BROWSE_VIEW_ITEM_OTO.MODELL_NAME);

		projectionList.add(
				Projections.property(resolvePropertyName(
						penetrationsRateFahrzeugeForGridEntityAlias,
						BCcgEOMetadata.PENETRATION_FAHRZEUG_EO.ENDKUNDE_VERKAUFSTYP_CODE)),
				BCcgTOMetadata.PENETRATIONS_RATE_PENETRATIONS_RATE_FAHRZEUGE_BROWSE_VIEW_ITEM_OTO.ENDKUNDE_VERKAUFSTYP_CODE);

		projectionList.add(
				Projections.property(resolvePropertyName(
						penetrationsRateFahrzeugeForGridEntityAlias,
						BCcgEOMetadata.PENETRATION_FAHRZEUG_EO.ENDKUNDE_VERKAUFSTYP_NAME)),
				BCcgTOMetadata.PENETRATIONS_RATE_PENETRATIONS_RATE_FAHRZEUGE_BROWSE_VIEW_ITEM_OTO.ENDKUNDE_VERKAUFSTYP_NAME);

		projectionList.add(
				Projections.property(resolvePropertyName(
						penetrationsRateFahrzeugeForGridEntityAlias,
						BCcgEOMetadata.PENETRATION_FAHRZEUG_EO.ENDKUNDEN_VERKAUFSERFASS_DATUM)),
				BCcgTOMetadata.PENETRATIONS_RATE_PENETRATIONS_RATE_FAHRZEUGE_BROWSE_VIEW_ITEM_OTO.ENDKUNDE_ZULASSUNG_ERFASSUNG_DATUM);

		projectionList.add(
				Projections.property(resolvePropertyName(
						penetrationsRateFahrzeugeForGridEntityAlias,
						BCcgEOMetadata.PENETRATION_FAHRZEUG_EO.ENDKUNDE_ZULASSUNG_DATUM)),
				BCcgTOMetadata.PENETRATIONS_RATE_PENETRATIONS_RATE_FAHRZEUGE_BROWSE_VIEW_ITEM_OTO.ENDKUNDE_ZULASSUNG_DATUM);

		return projectionList;
	}

	@Override
	protected void addDefaultOrder(BCcDetachedCriteria aCriteria) {
		aCriteria.addOrder(Order.asc(resolvePropertyName(
				penetrationsRateFahrzeugeForGridEntityAlias,
				BCcgEOMetadata.PENETRATION_FAHRZEUG_EO.HAENDLER_NUMMER)), true);
	}
}

