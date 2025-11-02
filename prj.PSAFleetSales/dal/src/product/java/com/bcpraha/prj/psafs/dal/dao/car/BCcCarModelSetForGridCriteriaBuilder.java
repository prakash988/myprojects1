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
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelSetForGridEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;

/**
 * <p>
 * Title: {@link BCcCarModelSetForGridCriteriaBuilder}
 * </p>
 * <p>
 * Description: Car model set criteria builder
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
public class BCcCarModelSetForGridCriteriaBuilder extends BCcAbstractCriteriaBuilder<BCcDetachedCriteria> {

	private final BCcDataId mandantId;

	private String carModelSetForGridEntityAlias;

	/**
	 * @param aMandantId identifier of the mandant
	 */
	public BCcCarModelSetForGridCriteriaBuilder(BCcDataId aMandantId) {
		mandantId = aMandantId;
	}

	@Override
	protected void initBuilder(String aCriteriaBuilderAlias) {
		super.initBuilder(aCriteriaBuilderAlias);
		carModelSetForGridEntityAlias = resolveEntityAlias("cmsfgcb", aCriteriaBuilderAlias);
	}

	@Override
	protected BCcDetachedCriteria createCriteria(BCcDataId aTransactionId) {
		BCcDetachedCriteria criteria = BCcDetachedCriteria.forClass(BCcCarModelSetForGridEO.class, carModelSetForGridEntityAlias);

		criteria.add(Restrictions.eq(resolvePropertyName(
				carModelSetForGridEntityAlias,
				BCcgEntityMetadata.CAR_MODEL_SET_FOR_GRID_EO.MANDANT,
				BCcgEntityMetadata.MANDANT_EO.MANDANT_ID), mandantId));

		return criteria;
	}

	@Override
	protected void addSingleItemCriterion(BCcDetachedCriteria aCriteria, BCcDataId aItemId) {
		aCriteria.add(Restrictions.eq(resolvePropertyName(
				carModelSetForGridEntityAlias,
				BCcgEntityMetadata.CAR_MODEL_SET_EO.CAR_MODEL_SET_ID), aItemId));
	}

	@Override
	protected ProjectionList buildProjectionList() {
		ProjectionList projectionList = Projections.projectionList();

		projectionList.add(
				Projections.property(resolvePropertyName(
						carModelSetForGridEntityAlias,
						BCcgEntityMetadata.CAR_MODEL_SET_FOR_GRID_EO.CAR_MODEL_SET_ID)),
				BCcgTOMetadata.ADMIN_CAR_MODEL_SET_ITEM_OTO.CAR_MODEL_SET_ID);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carModelSetForGridEntityAlias,
						BCcgEntityMetadata.CAR_MODEL_SET_FOR_GRID_EO.YEAR)),
				BCcgTOMetadata.ADMIN_CAR_MODEL_SET_ITEM_OTO.YEAR);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carModelSetForGridEntityAlias,
						BCcgEntityMetadata.CAR_MODEL_SET_FOR_GRID_EO.CAR_MODEL_SET_CODE)),
				BCcgTOMetadata.ADMIN_CAR_MODEL_SET_ITEM_OTO.CAR_MODEL_SET_CODE);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carModelSetForGridEntityAlias,
						BCcgEntityMetadata.CAR_MODEL_SET_FOR_GRID_EO.CAR_MODEL_SET_NAME)),
				BCcgTOMetadata.ADMIN_CAR_MODEL_SET_ITEM_OTO.CAR_MODEL_SET_NAME);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carModelSetForGridEntityAlias,
						BCcgEntityMetadata.CAR_MODEL_SET_FOR_GRID_EO.CAR_MODEL_SET_DESCRIPTION)),
				BCcgTOMetadata.ADMIN_CAR_MODEL_SET_ITEM_OTO.CAR_MODEL_SET_DESCRIPTION);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carModelSetForGridEntityAlias,
						BCcgEntityMetadata.CAR_MODEL_SET_FOR_GRID_EO.CAR_MODEL_SET_TYPE)),
				BCcgTOMetadata.ADMIN_CAR_MODEL_SET_ITEM_OTO.CAR_MODEL_SET_TYPE);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carModelSetForGridEntityAlias,
						BCcgEntityMetadata.CAR_MODEL_SET_FOR_GRID_EO.ACTIVE)),
				BCcgTOMetadata.ADMIN_CAR_MODEL_SET_ITEM_OTO.ACTIVE);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carModelSetForGridEntityAlias,
						BCcgEntityMetadata.CAR_MODEL_SET_FOR_GRID_EO.IS_USED)),
				BCcgTOMetadata.ADMIN_CAR_MODEL_SET_ITEM_OTO.USED);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carModelSetForGridEntityAlias,
						BCcgEntityMetadata.CAR_MODEL_SET_FOR_GRID_EO.CAR_MODEL_COUNT)),
				BCcgTOMetadata.ADMIN_CAR_MODEL_SET_ITEM_OTO.CAR_MODEL_COUNT);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carModelSetForGridEntityAlias,
						BCcgEntityMetadata.CAR_MODEL_SET_FOR_GRID_EO.CREATED_BY_USER_NAME)),
				BCcgTOMetadata.ADMIN_CAR_MODEL_SET_ITEM_OTO.CREATED_BY_USER_NAME);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carModelSetForGridEntityAlias,
						BCcgEntityMetadata.CAR_MODEL_SET_FOR_GRID_EO.CREATED_AT)),
				BCcgTOMetadata.ADMIN_CAR_MODEL_SET_ITEM_OTO.CREATED_AT);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carModelSetForGridEntityAlias,
						BCcgEntityMetadata.CAR_MODEL_SET_FOR_GRID_EO.CHANGED_BY_USER_NAME)),
				BCcgTOMetadata.ADMIN_CAR_MODEL_SET_ITEM_OTO.CHANGED_BY_USER_NAME);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carModelSetForGridEntityAlias,
						BCcgEntityMetadata.CAR_MODEL_SET_FOR_GRID_EO.CHANGED_AT)),
				BCcgTOMetadata.ADMIN_CAR_MODEL_SET_ITEM_OTO.CHANGED_AT);

		return projectionList;
	}

	@Override
	protected void addDefaultOrder(BCcDetachedCriteria aCriteria) {
		aCriteria.addOrder(Order.asc(resolvePropertyName(
				carModelSetForGridEntityAlias,
				BCcgEntityMetadata.CAR_MODEL_SET_FOR_GRID_EO.CAR_MODEL_SET_ID)), true);
	}
}
