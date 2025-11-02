package com.bcpraha.prj.psafs.dal.dao.customer;

import static com.bcpraha.common.hibernate.criterion.BCsCriteriaUtils.resolvePropertyName;

import org.hibernate.criterion.Order;
import org.hibernate.criterion.ProjectionList;
import org.hibernate.criterion.Projections;
import org.hibernate.criterion.Restrictions;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.criterion.BCcAbstractCriteriaBuilder;
import com.bcpraha.common.hibernate.criterion.BCcDetachedCriteria;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerSelectionForGridEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;

/**
 * <p>
 * Title: {@link BCcCustomerSelectionForGridCriteriaBuilder}
 * </p>
 * <p>
 * Description: Customer selection for grid criteria builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 04.01.2018 11:38
 */
public class BCcCustomerSelectionForGridCriteriaBuilder extends BCcAbstractCriteriaBuilder<BCcDetachedCriteria> {

	private final BCcDataId mandantId;

	private String customerSelectionForGridEntityAlias;

	/**
	 * @param aMandantId identifier of the mandant
	 */
	public BCcCustomerSelectionForGridCriteriaBuilder(BCcDataId aMandantId) {
		mandantId = aMandantId;
	}

	@Override
	protected void initBuilder(String aCriteriaBuilderAlias) {
		super.initBuilder(aCriteriaBuilderAlias);

		customerSelectionForGridEntityAlias = resolveEntityAlias("csfg", aCriteriaBuilderAlias);
	}

	@Override
	protected BCcDetachedCriteria createCriteria(BCcDataId aTransactionId) {

		BCcDetachedCriteria criteria = BCcDetachedCriteria.forClass(BCcCustomerSelectionForGridEO.class, customerSelectionForGridEntityAlias);
		criteria.add(Restrictions.eq(resolvePropertyName(
				customerSelectionForGridEntityAlias,
				BCcgEntityMetadata.CUSTOMER_SELECTION_FOR_GRID_EO.MANDANT_ID), mandantId));

		return criteria;
	}

	@Override
	protected void addSingleItemCriterion(BCcDetachedCriteria aCriteria, BCcDataId aItemId) {
		aCriteria.add(Restrictions.eq(resolvePropertyName(
				customerSelectionForGridEntityAlias,
				BCcgEntityMetadata.CUSTOMER_SELECTION_FOR_GRID_EO.CUSTOMER_SELECTION_ID), aItemId));

	}

	@Override
	protected ProjectionList buildProjectionList() {

		ProjectionList projectionList = Projections.projectionList();

		projectionList.add(
				Projections.property(resolvePropertyName(
						customerSelectionForGridEntityAlias,
						BCcgEntityMetadata.CUSTOMER_SELECTION_FOR_GRID_EO.CUSTOMER_SELECTION_ID)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_SELECTION_ITEM_OTO.CUSTOMER_SELECTION_ID);
		projectionList.add(
				Projections.property(resolvePropertyName(
						customerSelectionForGridEntityAlias,
						BCcgEntityMetadata.CUSTOMER_SELECTION_FOR_GRID_EO.CUSTOMER_SELECTION_NAME)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_SELECTION_ITEM_OTO.CUSTOMER_SELECTION_NAME);
		projectionList.add(
				Projections.property(resolvePropertyName(
						customerSelectionForGridEntityAlias,
						BCcgEntityMetadata.CUSTOMER_SELECTION_FOR_GRID_EO.CUSTOMER_COUNT)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_SELECTION_ITEM_OTO.CUSTOMER_COUNT);
		projectionList.add(
				Projections.property(resolvePropertyName(
						customerSelectionForGridEntityAlias,
						BCcgEntityMetadata.CUSTOMER_SELECTION_FOR_GRID_EO.CUSTOMER_PERSON_COUNT)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_SELECTION_ITEM_OTO.CUSTOMER_PERSON_COUNT);
		projectionList.add(
				Projections.property(resolvePropertyName(
						customerSelectionForGridEntityAlias,
						BCcgEntityMetadata.CUSTOMER_SELECTION_FOR_GRID_EO.CREATE_BY_USER_NAME)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_SELECTION_ITEM_OTO.CREATE_BY_USER_NAME);
		projectionList.add(
				Projections.property(resolvePropertyName(
						customerSelectionForGridEntityAlias,
						BCcgEntityMetadata.CUSTOMER_SELECTION_FOR_GRID_EO.CREATED_AT)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_SELECTION_ITEM_OTO.CREATED_AT);
		projectionList.add(
				Projections.property(resolvePropertyName(
						customerSelectionForGridEntityAlias,
						BCcgEntityMetadata.CUSTOMER_SELECTION_FOR_GRID_EO.CHANGED_BY_USER_NAME)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_SELECTION_ITEM_OTO.CHANGED_BY_USER_NAME);
		projectionList.add(
				Projections.property(resolvePropertyName(
						customerSelectionForGridEntityAlias,
						BCcgEntityMetadata.CUSTOMER_SELECTION_FOR_GRID_EO.CHANGED_AT)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_SELECTION_ITEM_OTO.CHANGED_AT);
		projectionList.add(
				Projections.property(resolvePropertyName(
						customerSelectionForGridEntityAlias,
						BCcgEntityMetadata.CUSTOMER_SELECTION_FOR_GRID_EO.EXPORTED_BY_USER_NAME)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_SELECTION_ITEM_OTO.EXPORTED_BY_USER_NAME);
		projectionList.add(
				Projections.property(resolvePropertyName(
						customerSelectionForGridEntityAlias,
						BCcgEntityMetadata.CUSTOMER_SELECTION_FOR_GRID_EO.EXPORTED_AT)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_SELECTION_ITEM_OTO.EXPORTED_AT);

		return projectionList;
	}

	@Override
	protected void addDefaultOrder(BCcDetachedCriteria aCriteria) {
		aCriteria.addOrder(Order.asc(resolvePropertyName(
				customerSelectionForGridEntityAlias,
				BCcgEntityMetadata.CUSTOMER_SELECTION_FOR_GRID_EO.CUSTOMER_SELECTION_NAME)), true);
		aCriteria.addOrder(Order.asc(resolvePropertyName(
				customerSelectionForGridEntityAlias,
				BCcgEntityMetadata.CUSTOMER_SELECTION_FOR_GRID_EO.CUSTOMER_SELECTION_ID)), true);
	}
}
