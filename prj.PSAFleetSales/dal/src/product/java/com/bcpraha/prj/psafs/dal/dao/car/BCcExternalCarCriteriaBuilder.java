package com.bcpraha.prj.psafs.dal.dao.car;

import static com.bcpraha.common.hibernate.criterion.BCsCriteriaUtils.resolvePropertyName;

import org.hibernate.criterion.Order;
import org.hibernate.criterion.ProjectionList;
import org.hibernate.criterion.Projections;
import org.hibernate.criterion.Restrictions;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.criterion.BCcAbstractCriteriaBuilder;
import com.bcpraha.common.hibernate.criterion.BCcDetachedCriteria;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarForGridEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;

/**
 * <p>
 * Title: {@link BCcExternalCarCriteriaBuilder}
 * </p>
 * <p>
 * Description: External car criteria builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 4/25/2019 6:45 AM
 */
public class BCcExternalCarCriteriaBuilder extends BCcAbstractCriteriaBuilder<BCcDetachedCriteria> {
	private String externalCarForGridEntityAlias = null;

	private final BCcDataId mandantId;

	/**
	 * @param aMandantId mandant id
	 */
	public BCcExternalCarCriteriaBuilder(BCcDataId aMandantId) {
		mandantId = aMandantId;
	}

	@Override
	protected void initBuilder(String aCriteriaBuilderAlias) {
		super.initBuilder(aCriteriaBuilderAlias);

		externalCarForGridEntityAlias = resolveEntityAlias("ecfg", aCriteriaBuilderAlias);
	}

	@Override
	protected BCcDetachedCriteria createCriteria(BCcDataId aDataId) {
		BCcDetachedCriteria criteria = BCcDetachedCriteria.forClass(BCcExternalCarForGridEO.class, externalCarForGridEntityAlias);

		if (mandantId != null) {
			criteria.add(Restrictions.eq(resolvePropertyName(
					externalCarForGridEntityAlias,
					BCcgEntityMetadata.EXTERNAL_CAR_FOR_GRID_EO.MANDANT,
					BCcgEntityMetadata.MANDANT_EO.MANDANT_ID), mandantId));
		}

		return criteria;
	}

	@Override
	protected void addSingleItemCriterion(BCcDetachedCriteria aCriteria, BCcDataId aItemId) {
		aCriteria.add(Restrictions.eq(resolvePropertyName(
				externalCarForGridEntityAlias,
				BCcgEntityMetadata.EXTERNAL_CAR_FOR_GRID_EO.EXTERNAL_CAR_ID), aItemId));
	}

	@Override
	protected ProjectionList buildProjectionList() {
		ProjectionList projectionList = Projections.projectionList();

		projectionList.add(
				Projections.property(resolvePropertyName(
						externalCarForGridEntityAlias,
						BCcgEntityMetadata.EXTERNAL_CAR_FOR_GRID_EO.EXTERNAL_CAR_ID)),
				BCcgTOMetadata.CAR_EXTERNAL_CAR_ITEM_OTO.EXTERNAL_CAR_ID);
		projectionList.add(
				Projections.property(resolvePropertyName(
						externalCarForGridEntityAlias,
						BCcgEntityMetadata.EXTERNAL_CAR_FOR_GRID_EO.CAR_BONUS_APPLICATION_ID)),
				BCcgTOMetadata.CAR_EXTERNAL_CAR_ITEM_OTO.CAR_BONUS_APPLICATION_ID);
		projectionList.add(
				Projections.property(resolvePropertyName(
						externalCarForGridEntityAlias,
						BCcgEntityMetadata.EXTERNAL_CAR_FOR_GRID_EO.APPLICATION_NUMBER)),
				BCcgTOMetadata.CAR_EXTERNAL_CAR_ITEM_OTO.APPLICATION_NUMBER);
		projectionList.add(
				Projections.property(resolvePropertyName(
						externalCarForGridEntityAlias,
						BCcgEntityMetadata.EXTERNAL_CAR_FOR_GRID_EO.APPLICATION_STATE)),
				BCcgTOMetadata.CAR_EXTERNAL_CAR_ITEM_OTO.APPLICATION_STATE);
		projectionList.add(
				Projections.property(resolvePropertyName(
						externalCarForGridEntityAlias,
						BCcgEntityMetadata.EXTERNAL_CAR_FOR_GRID_EO.CUSTOMER_CONTRACT_TYPE_NAME)),
				BCcgTOMetadata.CAR_EXTERNAL_CAR_ITEM_OTO.CUSTOMER_CONTRACT_TYPE_NAME);
		projectionList.add(
				Projections.property(resolvePropertyName(
						externalCarForGridEntityAlias,
						BCcgEntityMetadata.EXTERNAL_CAR_FOR_GRID_EO.BUSINESS_CUSTOMER_NUMBER)),
				BCcgTOMetadata.CAR_EXTERNAL_CAR_ITEM_OTO.BUSINESS_CUSTOMER_NUMBER);
		projectionList.add(
				Projections.property(resolvePropertyName(
						externalCarForGridEntityAlias,
						BCcgEntityMetadata.EXTERNAL_CAR_FOR_GRID_EO.CUSTOMER_NAME)),
				BCcgTOMetadata.CAR_EXTERNAL_CAR_ITEM_OTO.CUSTOMER_NAME);
		projectionList.add(
				Projections.property(resolvePropertyName(
						externalCarForGridEntityAlias,
						BCcgEntityMetadata.EXTERNAL_CAR_FOR_GRID_EO.ORDER_NUMBER)),
				BCcgTOMetadata.CAR_EXTERNAL_CAR_ITEM_OTO.ORDER_NUMBER);
		projectionList.add(
				Projections.property(resolvePropertyName(
						externalCarForGridEntityAlias,
						BCcgEntityMetadata.EXTERNAL_CAR_FOR_GRID_EO.ORDER_DATE)),
				BCcgTOMetadata.CAR_EXTERNAL_CAR_ITEM_OTO.ORDER_DATE);
		projectionList.add(
				Projections.property(resolvePropertyName(
						externalCarForGridEntityAlias,
						BCcgEntityMetadata.EXTERNAL_CAR_FOR_GRID_EO.PRODUCTION_ORDER_NUMBER)),
				BCcgTOMetadata.CAR_EXTERNAL_CAR_ITEM_OTO.PRODUCTION_ORDER_NUMBER);
		projectionList.add(
				Projections.property(resolvePropertyName(
						externalCarForGridEntityAlias,
						BCcgEntityMetadata.EXTERNAL_CAR_FOR_GRID_EO.SALES_CONTRACT_NUMBER)),
				BCcgTOMetadata.CAR_EXTERNAL_CAR_ITEM_OTO.SALES_CONTRACT_NUMBER);
		projectionList.add(
				Projections.property(resolvePropertyName(
						externalCarForGridEntityAlias,
						BCcgEntityMetadata.EXTERNAL_CAR_FOR_GRID_EO.SALES_CONTRACT_DATE)),
				BCcgTOMetadata.CAR_EXTERNAL_CAR_ITEM_OTO.SALES_CONTRACT_DATE);
		projectionList.add(
				Projections.property(resolvePropertyName(
						externalCarForGridEntityAlias,
						BCcgEntityMetadata.EXTERNAL_CAR_FOR_GRID_EO.REGISTRATION_DATE)),
				BCcgTOMetadata.CAR_EXTERNAL_CAR_ITEM_OTO.REGISTRATION_DATE);
		projectionList.add(
				Projections.property(resolvePropertyName(
						externalCarForGridEntityAlias,
						BCcgEntityMetadata.EXTERNAL_CAR_FOR_GRID_EO.VIN)),
				BCcgTOMetadata.CAR_EXTERNAL_CAR_ITEM_OTO.VIN);
		projectionList.add(
				Projections.property(resolvePropertyName(
						externalCarForGridEntityAlias,
						BCcgEntityMetadata.EXTERNAL_CAR_FOR_GRID_EO.CAR_LINE_CODE)),
				BCcgTOMetadata.CAR_EXTERNAL_CAR_ITEM_OTO.CAR_LINE_CODE);
		projectionList.add(
				Projections.property(resolvePropertyName(
						externalCarForGridEntityAlias,
						BCcgEntityMetadata.EXTERNAL_CAR_FOR_GRID_EO.CAR_LINE_NAME)),
				BCcgTOMetadata.CAR_EXTERNAL_CAR_ITEM_OTO.CAR_LINE_NAME);
		projectionList.add(
				Projections.property(resolvePropertyName(
						externalCarForGridEntityAlias,
						BCcgEntityMetadata.EXTERNAL_CAR_FOR_GRID_EO.CAR_BODY_CODE)),
				BCcgTOMetadata.CAR_EXTERNAL_CAR_ITEM_OTO.CAR_BODY_CODE);
		projectionList.add(
				Projections.property(resolvePropertyName(
						externalCarForGridEntityAlias,
						BCcgEntityMetadata.EXTERNAL_CAR_FOR_GRID_EO.CAR_DESIGN_CODE)),
				BCcgTOMetadata.CAR_EXTERNAL_CAR_ITEM_OTO.CAR_DESIGN_CODE);
		projectionList.add(
				Projections.property(resolvePropertyName(
						externalCarForGridEntityAlias,
						BCcgEntityMetadata.EXTERNAL_CAR_FOR_GRID_EO.CAR_ENGINE_TYPE)),
				BCcgTOMetadata.CAR_EXTERNAL_CAR_ITEM_OTO.CAR_ENGINE_TYPE);
		projectionList.add(
				Projections.property(resolvePropertyName(
						externalCarForGridEntityAlias,
						BCcgEntityMetadata.EXTERNAL_CAR_FOR_GRID_EO.CAR_GEAR_TYPE)),
				BCcgTOMetadata.CAR_EXTERNAL_CAR_ITEM_OTO.CAR_GEAR_TYPE);
		projectionList.add(
				Projections.property(resolvePropertyName(
						externalCarForGridEntityAlias,
						BCcgEntityMetadata.EXTERNAL_CAR_FOR_GRID_EO.CAR_COUNTRY_CODE)),
				BCcgTOMetadata.CAR_EXTERNAL_CAR_ITEM_OTO.CAR_COUNTRY_CODE);
		projectionList.add(
				Projections.property(resolvePropertyName(
						externalCarForGridEntityAlias,
						BCcgEntityMetadata.EXTERNAL_CAR_FOR_GRID_EO.CAR_CUSTOMER_SEGMENT)),
				BCcgTOMetadata.CAR_EXTERNAL_CAR_ITEM_OTO.CAR_CUSTOMER_SEGMENT);
		projectionList.add(
				Projections.property(resolvePropertyName(
						externalCarForGridEntityAlias,
						BCcgEntityMetadata.EXTERNAL_CAR_FOR_GRID_EO.CAR_MODEL_YEAR)),
				BCcgTOMetadata.CAR_EXTERNAL_CAR_ITEM_OTO.CAR_MODEL_YEAR);
		projectionList.add(
				Projections.property(resolvePropertyName(
						externalCarForGridEntityAlias,
						BCcgEntityMetadata.EXTERNAL_CAR_FOR_GRID_EO.CAR_MODEL_YEAR_VERSION)),
				BCcgTOMetadata.CAR_EXTERNAL_CAR_ITEM_OTO.CAR_MODEL_YEAR_VERSION);
		projectionList.add(
				Projections.property(resolvePropertyName(
						externalCarForGridEntityAlias,
						BCcgEntityMetadata.EXTERNAL_CAR_FOR_GRID_EO.CAR_MODEL_VERSION)),
				BCcgTOMetadata.CAR_EXTERNAL_CAR_ITEM_OTO.CAR_MODEL_VERSION);
		projectionList.add(
				Projections.property(resolvePropertyName(
						externalCarForGridEntityAlias,
						BCcgEntityMetadata.EXTERNAL_CAR_FOR_GRID_EO.CAR_EXTERNAL_EQUIPMENT)),
				BCcgTOMetadata.CAR_EXTERNAL_CAR_ITEM_OTO.CAR_EXTERNAL_EQUIPMENT);
		projectionList.add(
				Projections.property(resolvePropertyName(
						externalCarForGridEntityAlias,
						BCcgEntityMetadata.EXTERNAL_CAR_FOR_GRID_EO.CAR_EXTERNAL_EQUIPMENT_NAME)),
				BCcgTOMetadata.CAR_EXTERNAL_CAR_ITEM_OTO.CAR_EXTERNAL_EQUIPMENT_NAME);
		projectionList.add(
				Projections.property(resolvePropertyName(
						externalCarForGridEntityAlias,
						BCcgEntityMetadata.EXTERNAL_CAR_FOR_GRID_EO.CAR_EXTERNAL_COLOUR_CODE)),
				BCcgTOMetadata.CAR_EXTERNAL_CAR_ITEM_OTO.CAR_EXTERNAL_COLOUR_CODE);
		projectionList.add(
				Projections.property(resolvePropertyName(
						externalCarForGridEntityAlias,
						BCcgEntityMetadata.EXTERNAL_CAR_FOR_GRID_EO.CAR_EXTERNAL_COLOUR_NAME)),
				BCcgTOMetadata.CAR_EXTERNAL_CAR_ITEM_OTO.CAR_EXTERNAL_COLOUR_NAME);
		projectionList.add(
				Projections.property(resolvePropertyName(
						externalCarForGridEntityAlias,
						BCcgEntityMetadata.EXTERNAL_CAR_FOR_GRID_EO.CAR_INTERNAL_EQUIPMENT)),
				BCcgTOMetadata.CAR_EXTERNAL_CAR_ITEM_OTO.CAR_INTERNAL_EQUIPMENT);
		projectionList.add(
				Projections.property(resolvePropertyName(
						externalCarForGridEntityAlias,
						BCcgEntityMetadata.EXTERNAL_CAR_FOR_GRID_EO.CAR_INTERNAL_EQUIPMENT_NAME)),
				BCcgTOMetadata.CAR_EXTERNAL_CAR_ITEM_OTO.CAR_INTERNAL_EQUIPMENT_NAME);
		projectionList.add(
				Projections.property(resolvePropertyName(
						externalCarForGridEntityAlias,
						BCcgEntityMetadata.EXTERNAL_CAR_FOR_GRID_EO.CAR_INTERNAL_COLOUR_CODE)),
				BCcgTOMetadata.CAR_EXTERNAL_CAR_ITEM_OTO.CAR_INTERNAL_COLOUR_CODE);
		projectionList.add(
				Projections.property(resolvePropertyName(
						externalCarForGridEntityAlias,
						BCcgEntityMetadata.EXTERNAL_CAR_FOR_GRID_EO.CAR_INTERNAL_COLOUR_NAME)),
				BCcgTOMetadata.CAR_EXTERNAL_CAR_ITEM_OTO.CAR_INTERNAL_COLOUR_NAME);
		projectionList.add(
				Projections.property(resolvePropertyName(
						externalCarForGridEntityAlias,
						BCcgEntityMetadata.EXTERNAL_CAR_FOR_GRID_EO.CAR_FUEL_CODE)),
				BCcgTOMetadata.CAR_EXTERNAL_CAR_ITEM_OTO.CAR_FUEL_CODE);
		projectionList.add(
				Projections.property(resolvePropertyName(
						externalCarForGridEntityAlias,
						BCcgEntityMetadata.EXTERNAL_CAR_FOR_GRID_EO.CAR_TAX_CODE)),
				BCcgTOMetadata.CAR_EXTERNAL_CAR_ITEM_OTO.CAR_TAX_CODE);
		projectionList.add(
				Projections.property(resolvePropertyName(
						externalCarForGridEntityAlias,
						BCcgEntityMetadata.EXTERNAL_CAR_FOR_GRID_EO.CAR_UTILIZATION_CODE)),
				BCcgTOMetadata.CAR_EXTERNAL_CAR_ITEM_OTO.CAR_UTILIZATION_CODE);
		projectionList.add(
				Projections.property(resolvePropertyName(
						externalCarForGridEntityAlias,
						BCcgEntityMetadata.EXTERNAL_CAR_FOR_GRID_EO.LCDV_CODE)),
				BCcgTOMetadata.CAR_EXTERNAL_CAR_ITEM_OTO.LCDV_CODE);
		projectionList.add(
				Projections.property(resolvePropertyName(
						externalCarForGridEntityAlias,
						BCcgEntityMetadata.EXTERNAL_CAR_FOR_GRID_EO.CAR_LICENCE_PLATE)),
				BCcgTOMetadata.CAR_EXTERNAL_CAR_ITEM_OTO.CAR_LICENCE_PLATE);
		projectionList.add(
				Projections.property(resolvePropertyName(
						externalCarForGridEntityAlias,
						BCcgEntityMetadata.EXTERNAL_CAR_FOR_GRID_EO.CUSTOMER_CONTRACT_USAGE_TYPE)),
				BCcgTOMetadata.CAR_EXTERNAL_CAR_ITEM_OTO.CUSTOMER_CONTRACT_USAGE_TYPE);
		projectionList.add(
				Projections.property(resolvePropertyName(
						externalCarForGridEntityAlias,
						BCcgEntityMetadata.EXTERNAL_CAR_FOR_GRID_EO.CUSTOMER_CARE_TYPE)),
				BCcgTOMetadata.CAR_EXTERNAL_CAR_ITEM_OTO.CUSTOMER_CARE_TYPE);
		projectionList.add(
				Projections.property(resolvePropertyName(
						externalCarForGridEntityAlias,
						BCcgEntityMetadata.EXTERNAL_CAR_FOR_GRID_EO.CUSTOMER_SALUTATION_TYPE)),
				BCcgTOMetadata.CAR_EXTERNAL_CAR_ITEM_OTO.CUSTOMER_SALUTATION_TYPE);
		projectionList.add(
				Projections.property(resolvePropertyName(
						externalCarForGridEntityAlias,
						BCcgEntityMetadata.EXTERNAL_CAR_FOR_GRID_EO.CUSTOMER_NAME1)),
				BCcgTOMetadata.CAR_EXTERNAL_CAR_ITEM_OTO.CUSTOMER_NAME1);
		projectionList.add(
				Projections.property(resolvePropertyName(
						externalCarForGridEntityAlias,
						BCcgEntityMetadata.EXTERNAL_CAR_FOR_GRID_EO.CUSTOMER_NAME2)),
				BCcgTOMetadata.CAR_EXTERNAL_CAR_ITEM_OTO.CUSTOMER_NAME2);
		projectionList.add(
				Projections.property(resolvePropertyName(
						externalCarForGridEntityAlias,
						BCcgEntityMetadata.EXTERNAL_CAR_FOR_GRID_EO.CUSTOMER_STREET_AND_NUMBER)),
				BCcgTOMetadata.CAR_EXTERNAL_CAR_ITEM_OTO.CUSTOMER_STREET_AND_NUMBER);
		projectionList.add(
				Projections.property(resolvePropertyName(
						externalCarForGridEntityAlias,
						BCcgEntityMetadata.EXTERNAL_CAR_FOR_GRID_EO.CUSTOMER_STREET_AND_NUMBER2)),
				BCcgTOMetadata.CAR_EXTERNAL_CAR_ITEM_OTO.CUSTOMER_STREET_AND_NUMBER2);
		projectionList.add(
				Projections.property(resolvePropertyName(
						externalCarForGridEntityAlias,
						BCcgEntityMetadata.EXTERNAL_CAR_FOR_GRID_EO.CUSTOMER_CITY)),
				BCcgTOMetadata.CAR_EXTERNAL_CAR_ITEM_OTO.CUSTOMER_CITY);
		projectionList.add(
				Projections.property(resolvePropertyName(
						externalCarForGridEntityAlias,
						BCcgEntityMetadata.EXTERNAL_CAR_FOR_GRID_EO.CUSTOMER_ZIP)),
				BCcgTOMetadata.CAR_EXTERNAL_CAR_ITEM_OTO.CUSTOMER_ZIP);
		projectionList.add(
				Projections.property(resolvePropertyName(
						externalCarForGridEntityAlias,
						BCcgEntityMetadata.EXTERNAL_CAR_FOR_GRID_EO.CUSTOMER_REGION)),
				BCcgTOMetadata.CAR_EXTERNAL_CAR_ITEM_OTO.CUSTOMER_REGION);
		projectionList.add(
				Projections.property(resolvePropertyName(
						externalCarForGridEntityAlias,
						BCcgEntityMetadata.EXTERNAL_CAR_FOR_GRID_EO.CUSTOMER_COUNTRY)),
				BCcgTOMetadata.CAR_EXTERNAL_CAR_ITEM_OTO.CUSTOMER_COUNTRY);
		projectionList.add(
				Projections.property(resolvePropertyName(
						externalCarForGridEntityAlias,
						BCcgEntityMetadata.EXTERNAL_CAR_FOR_GRID_EO.CUSTOMER_PHONE)),
				BCcgTOMetadata.CAR_EXTERNAL_CAR_ITEM_OTO.CUSTOMER_PHONE);
		projectionList.add(
				Projections.property(resolvePropertyName(
						externalCarForGridEntityAlias,
						BCcgEntityMetadata.EXTERNAL_CAR_FOR_GRID_EO.CUSTOMER_BIRTHDAY)),
				BCcgTOMetadata.CAR_EXTERNAL_CAR_ITEM_OTO.CUSTOMER_BIRTHDAY);
		projectionList.add(
				Projections.property(resolvePropertyName(
						externalCarForGridEntityAlias,
						BCcgEntityMetadata.EXTERNAL_CAR_FOR_GRID_EO.DEALER_NUMBER)),
				BCcgTOMetadata.CAR_EXTERNAL_CAR_ITEM_OTO.DEALER_NUMBER);
		projectionList.add(
				Projections.property(resolvePropertyName(
						externalCarForGridEntityAlias,
						BCcgEntityMetadata.EXTERNAL_CAR_FOR_GRID_EO.DEALER_SUBSIDIARY_NUMBER)),
				BCcgTOMetadata.CAR_EXTERNAL_CAR_ITEM_OTO.DEALER_SUBSIDIARY_NUMBER);
		projectionList.add(
				Projections.property(resolvePropertyName(
						externalCarForGridEntityAlias,
						BCcgEntityMetadata.EXTERNAL_CAR_FOR_GRID_EO.SALESMAN_NUMBER)),
				BCcgTOMetadata.CAR_EXTERNAL_CAR_ITEM_OTO.SALESMAN_NUMBER);
		projectionList.add(
				Projections.property(resolvePropertyName(
						externalCarForGridEntityAlias,
						BCcgEntityMetadata.EXTERNAL_CAR_FOR_GRID_EO.EXPORT_DATE)),
				BCcgTOMetadata.CAR_EXTERNAL_CAR_ITEM_OTO.EXPORT_DATE);

		return projectionList;
	}

	@Override
	protected void addDefaultOrder(BCcDetachedCriteria aCriteria) {
		aCriteria.addOrder(Order.asc(resolvePropertyName(
				externalCarForGridEntityAlias,
				BCcgEntityMetadata.EXTERNAL_CAR_FOR_GRID_EO.EXTERNAL_CAR_ID)), true);
	}
}
