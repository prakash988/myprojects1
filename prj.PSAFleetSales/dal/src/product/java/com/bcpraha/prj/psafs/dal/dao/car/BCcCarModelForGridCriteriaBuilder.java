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
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelForGridEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;

/**
 * <p>
 * Title: {@link BCcCarModelForGridCriteriaBuilder}
 * </p>
 * <p>
 * Description: Car model criteria builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Tomas Zvara
 * @date 31.5.2018 09:44
 */
public class BCcCarModelForGridCriteriaBuilder extends BCcAbstractCriteriaBuilder<BCcDetachedCriteria> {

	private final BCcDataId mandantId;

	private String carModelForGridEntityAlias;

	/**
	 * @param aMandantId identifier of the mandant
	 */
	public BCcCarModelForGridCriteriaBuilder(BCcDataId aMandantId) {
		mandantId = aMandantId;
	}

	@Override
	protected void initBuilder(String aCriteriaBuilderAlias) {
		super.initBuilder(aCriteriaBuilderAlias);
		carModelForGridEntityAlias = resolveEntityAlias("cmfgcb", aCriteriaBuilderAlias);
	}

	@Override
	protected BCcDetachedCriteria createCriteria(BCcDataId aTransactionId) {
		BCcDetachedCriteria criteria = BCcDetachedCriteria.forClass(BCcCarModelForGridEO.class, carModelForGridEntityAlias);

		criteria.add(Restrictions.eq(resolvePropertyName(
				carModelForGridEntityAlias,
				BCcgEntityMetadata.CAR_MODEL_FOR_GRID_EO.MANDANT,
				BCcgEntityMetadata.MANDANT_EO.MANDANT_ID), mandantId));

		return criteria;
	}

	@Override
	protected void addSingleItemCriterion(BCcDetachedCriteria aCriteria, BCcDataId aItemId) {
		aCriteria.add(Restrictions.eq(resolvePropertyName(
				carModelForGridEntityAlias,
				BCcgEntityMetadata.CAR_MODEL_EO.CAR_MODEL_ID), aItemId));
	}

	@Override
	protected ProjectionList buildProjectionList() {
		ProjectionList projectionList = Projections.projectionList();

		projectionList.add(
				Projections.property(resolvePropertyName(
						carModelForGridEntityAlias,
						BCcgEntityMetadata.CAR_MODEL_FOR_GRID_EO.CAR_MODEL_ID)),
				BCcgTOMetadata.ADMIN_CAR_MODEL_FLAT_ITEM_OTO.CAR_MODEL_ID);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carModelForGridEntityAlias,
						BCcgEntityMetadata.CAR_MODEL_FOR_GRID_EO.YEAR)),
				BCcgTOMetadata.ADMIN_CAR_MODEL_FLAT_ITEM_OTO.YEAR);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carModelForGridEntityAlias,
						BCcgEntityMetadata.CAR_MODEL_FOR_GRID_EO.CAR_MODEL_CODE)),
				BCcgTOMetadata.ADMIN_CAR_MODEL_FLAT_ITEM_OTO.CAR_MODEL_CODE);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carModelForGridEntityAlias,
						BCcgEntityMetadata.CAR_MODEL_FOR_GRID_EO.CAR_MODEL_NAME)),
				BCcgTOMetadata.ADMIN_CAR_MODEL_FLAT_ITEM_OTO.CAR_MODEL_NAME);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carModelForGridEntityAlias,
						BCcgEntityMetadata.CAR_MODEL_FOR_GRID_EO.CAR_MODEL_DESCRIPTION)),
				BCcgTOMetadata.ADMIN_CAR_MODEL_FLAT_ITEM_OTO.CAR_MODEL_DESCRIPTION);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carModelForGridEntityAlias,
						BCcgEntityMetadata.CAR_MODEL_FOR_GRID_EO.CAR_MODEL_TYPE)),
				BCcgTOMetadata.ADMIN_CAR_MODEL_FLAT_ITEM_OTO.CAR_MODEL_TYPE);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carModelForGridEntityAlias,
						BCcgEntityMetadata.CAR_MODEL_FOR_GRID_EO.ACTIVE)),
				BCcgTOMetadata.ADMIN_CAR_MODEL_FLAT_ITEM_OTO.IS_ACTIVE);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carModelForGridEntityAlias,
						BCcgEntityMetadata.CAR_MODEL_FOR_GRID_EO.IS_USED)),
				BCcgTOMetadata.ADMIN_CAR_MODEL_FLAT_ITEM_OTO.IS_USED);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carModelForGridEntityAlias,
						BCcgEntityMetadata.CAR_MODEL_FOR_GRID_EO.SIGNIFICANT)),
				BCcgTOMetadata.ADMIN_CAR_MODEL_FLAT_ITEM_OTO.SIGNIFICANT);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carModelForGridEntityAlias,
						BCcgEntityMetadata.CAR_MODEL_FOR_GRID_EO.STATE)),
				BCcgTOMetadata.ADMIN_CAR_MODEL_FLAT_ITEM_OTO.STATE);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carModelForGridEntityAlias,
						BCcgEntityMetadata.CAR_MODEL_FOR_GRID_EO.CAR_LINE_CODE)),
				BCcgTOMetadata.ADMIN_CAR_MODEL_FLAT_ITEM_OTO.CAR_LINE_CODE);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carModelForGridEntityAlias,
						BCcgEntityMetadata.CAR_MODEL_FOR_GRID_EO.CAR_LINE_NAME)),
				BCcgTOMetadata.ADMIN_CAR_MODEL_FLAT_ITEM_OTO.CAR_LINE_NAME);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carModelForGridEntityAlias,
						BCcgEntityMetadata.CAR_MODEL_FOR_GRID_EO.CAR_BODY_CONDITION)),
				BCcgTOMetadata.ADMIN_CAR_MODEL_FLAT_ITEM_OTO.CAR_BODY_CONDITION);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carModelForGridEntityAlias,
						BCcgEntityMetadata.CAR_MODEL_FOR_GRID_EO.IS_CAR_BODY_CONDITION_INCLUDED)),
				BCcgTOMetadata.ADMIN_CAR_MODEL_FLAT_ITEM_OTO.CAR_BODY_CONDITION_INCLUDED);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carModelForGridEntityAlias,
						BCcgEntityMetadata.CAR_MODEL_FOR_GRID_EO.CAR_DESIGN_CONDITION)),
				BCcgTOMetadata.ADMIN_CAR_MODEL_FLAT_ITEM_OTO.CAR_DESIGN_CONDITION);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carModelForGridEntityAlias,
						BCcgEntityMetadata.CAR_MODEL_FOR_GRID_EO.IS_CAR_DESIGN_CONDITION_INCLUDED)),
				BCcgTOMetadata.ADMIN_CAR_MODEL_FLAT_ITEM_OTO.CAR_DESIGN_CONDITION_INCLUDED);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carModelForGridEntityAlias,
						BCcgEntityMetadata.CAR_MODEL_FOR_GRID_EO.CAR_ENGINE_CONDITION)),
				BCcgTOMetadata.ADMIN_CAR_MODEL_FLAT_ITEM_OTO.CAR_ENGINE_CONDITION);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carModelForGridEntityAlias,
						BCcgEntityMetadata.CAR_MODEL_FOR_GRID_EO.IS_CAR_ENGINE_CONDITION_INCLUDED)),
				BCcgTOMetadata.ADMIN_CAR_MODEL_FLAT_ITEM_OTO.CAR_ENGINE_CONDITION_INCLUDED);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carModelForGridEntityAlias,
						BCcgEntityMetadata.CAR_MODEL_FOR_GRID_EO.CAR_GEAR_BOX_CONDITION)),
				BCcgTOMetadata.ADMIN_CAR_MODEL_FLAT_ITEM_OTO.CAR_GEAR_BOX_CONDITION);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carModelForGridEntityAlias,
						BCcgEntityMetadata.CAR_MODEL_FOR_GRID_EO.IS_CAR_GEAR_BOX_CONDITION_INCLUDED)),
				BCcgTOMetadata.ADMIN_CAR_MODEL_FLAT_ITEM_OTO.CAR_GEAR_BOX_CONDITION_INCLUDED);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carModelForGridEntityAlias,
						BCcgEntityMetadata.CAR_MODEL_FOR_GRID_EO.COUNTRY_CONDITION)),
				BCcgTOMetadata.ADMIN_CAR_MODEL_FLAT_ITEM_OTO.COUNTRY_CONDITION);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carModelForGridEntityAlias,
						BCcgEntityMetadata.CAR_MODEL_FOR_GRID_EO.IS_COUNTRY_CONDITION_INCLUDED)),
				BCcgTOMetadata.ADMIN_CAR_MODEL_FLAT_ITEM_OTO.COUNTRY_CONDITION_INCLUDED);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carModelForGridEntityAlias,
						BCcgEntityMetadata.CAR_MODEL_FOR_GRID_EO.CUSTOMER_SEGMENT_CONDITION)),
				BCcgTOMetadata.ADMIN_CAR_MODEL_FLAT_ITEM_OTO.CUSTOMER_SEGMENT_CONDITION);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carModelForGridEntityAlias,
						BCcgEntityMetadata.CAR_MODEL_FOR_GRID_EO.IS_CUSTOMER_SEGMENT_CONDITION_INCLUDED)),
				BCcgTOMetadata.ADMIN_CAR_MODEL_FLAT_ITEM_OTO.CUSTOMER_SEGMENT_CONDITION_INCLUDED);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carModelForGridEntityAlias,
						BCcgEntityMetadata.CAR_MODEL_FOR_GRID_EO.CAR_MODEL_YEAR_CONDITION)),
				BCcgTOMetadata.ADMIN_CAR_MODEL_FLAT_ITEM_OTO.CAR_MODEL_YEAR_CONDITION);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carModelForGridEntityAlias,
						BCcgEntityMetadata.CAR_MODEL_FOR_GRID_EO.IS_CAR_MODEL_YEAR_CONDITION_INCLUDED)),
				BCcgTOMetadata.ADMIN_CAR_MODEL_FLAT_ITEM_OTO.CAR_MODEL_YEAR_CONDITION_INCLUDED);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carModelForGridEntityAlias,
						BCcgEntityMetadata.CAR_MODEL_FOR_GRID_EO.CAR_FUEL_TYPE_CONDITION)),
				BCcgTOMetadata.ADMIN_CAR_MODEL_FLAT_ITEM_OTO.CAR_FUEL_TYPE_CONDITION);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carModelForGridEntityAlias,
						BCcgEntityMetadata.CAR_MODEL_FOR_GRID_EO.IS_CAR_FUEL_TYPE_CONDITION_INCLUDED)),
				BCcgTOMetadata.ADMIN_CAR_MODEL_FLAT_ITEM_OTO.CAR_FUEL_TYPE_CONDITION_INCLUDED);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carModelForGridEntityAlias,
						BCcgEntityMetadata.CAR_MODEL_FOR_GRID_EO.CAR_UTILIZATION_TYPE_CONDITION)),
				BCcgTOMetadata.ADMIN_CAR_MODEL_FLAT_ITEM_OTO.CAR_UTILIZATION_CONDITION);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carModelForGridEntityAlias,
						BCcgEntityMetadata.CAR_MODEL_FOR_GRID_EO.IS_CAR_UTILIZATION_TYPE_CONDITION_INCLUDED)),
				BCcgTOMetadata.ADMIN_CAR_MODEL_FLAT_ITEM_OTO.CAR_UTILIZATION_TYPE_CONDITION_INCLUDED);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carModelForGridEntityAlias,
						BCcgEntityMetadata.CAR_MODEL_FOR_GRID_EO.IS_SPECIFIC_CAR_MODEL)),
				BCcgTOMetadata.ADMIN_CAR_MODEL_FLAT_ITEM_OTO.SPECIFIC_CAR_MODEL);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carModelForGridEntityAlias,
						BCcgEntityMetadata.CAR_MODEL_FOR_GRID_EO.LCDV_CODE)),
				BCcgTOMetadata.ADMIN_CAR_MODEL_FLAT_ITEM_OTO.LCDV_CODE);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carModelForGridEntityAlias,
						BCcgEntityMetadata.CAR_MODEL_FOR_GRID_EO.CREATED_BY_USER_NAME)),
				BCcgTOMetadata.ADMIN_CAR_MODEL_FLAT_ITEM_OTO.CREATED_BY_USER_NAME);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carModelForGridEntityAlias,
						BCcgEntityMetadata.CAR_MODEL_FOR_GRID_EO.CREATED_AT)),
				BCcgTOMetadata.ADMIN_CAR_MODEL_FLAT_ITEM_OTO.CREATED_AT);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carModelForGridEntityAlias,
						BCcgEntityMetadata.CAR_MODEL_FOR_GRID_EO.CHANGED_BY_USER_NAME)),
				BCcgTOMetadata.ADMIN_CAR_MODEL_FLAT_ITEM_OTO.CHANGED_BY_USER_NAME);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carModelForGridEntityAlias,
						BCcgEntityMetadata.CAR_MODEL_FOR_GRID_EO.CHANGED_AT)),
				BCcgTOMetadata.ADMIN_CAR_MODEL_FLAT_ITEM_OTO.CHANGED_AT);
		return projectionList;
	}

	@Override
	protected void addDefaultOrder(BCcDetachedCriteria aCriteria) {
		aCriteria.addOrder(Order.asc(resolvePropertyName(
				carModelForGridEntityAlias,
				BCcgEntityMetadata.CAR_MODEL_FOR_GRID_EO.CAR_MODEL_ID)), true);
	}
}