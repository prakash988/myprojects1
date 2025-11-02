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
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerSelectionMemberForGridEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;

/**
 * <p>
 * Title: {@link BCcCustomerSelectionMemberForGridCriteriaBuilder}
 * </p>
 * <p>
 * Description: Customer selection member for grid criteria builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 04.01.2018 13:12
 */
public class BCcCustomerSelectionMemberForGridCriteriaBuilder extends BCcAbstractCriteriaBuilder<BCcDetachedCriteria> {

	private final BCcDataId customerSelectionId;

	private String customerSelectionMemberForGridEntityAlias;

	/**
	 * @param aCustomerSelectionId identifier of the customer selection
	 */
	public BCcCustomerSelectionMemberForGridCriteriaBuilder(BCcDataId aCustomerSelectionId) {
		customerSelectionId = aCustomerSelectionId;
	}

	@Override
	protected void initBuilder(String aCriteriaBuilderAlias) {
		super.initBuilder(aCriteriaBuilderAlias);

		customerSelectionMemberForGridEntityAlias = resolveEntityAlias("csmfg", aCriteriaBuilderAlias);
	}

	@Override
	protected BCcDetachedCriteria createCriteria(BCcDataId aTransactionId) {

		BCcDetachedCriteria criteria = BCcDetachedCriteria.forClass(
				BCcCustomerSelectionMemberForGridEO.class,
				customerSelectionMemberForGridEntityAlias);

		criteria.add(Restrictions.eq(
				resolvePropertyName(
						customerSelectionMemberForGridEntityAlias,
						BCcgEntityMetadata.CUSTOMER_SELECTION_MEMBER_FOR_GRID_EO.CUSTOMER_SELECTION_ID),
				customerSelectionId));

		return criteria;
	}

	@Override
	protected void addSingleItemCriterion(BCcDetachedCriteria aCriteria, BCcDataId aItemId) {
		aCriteria.add(Restrictions.eq(resolvePropertyName(
				customerSelectionMemberForGridEntityAlias,
				BCcgEntityMetadata.CUSTOMER_SELECTION_MEMBER_FOR_GRID_EO.CUSTOMER_SELECTION_MEMBER_ID), aItemId));
	}

	@Override
	protected ProjectionList buildProjectionList() {

		ProjectionList projectionList = Projections.projectionList();
		projectionList.add(
				Projections.property(resolvePropertyName(
						customerSelectionMemberForGridEntityAlias,
						BCcgEntityMetadata.CUSTOMER_SELECTION_MEMBER_FOR_GRID_EO.CUSTOMER_SELECTION_MEMBER_ID)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_SELECTION_MEMBER_ITEM_OTO.CUSTOMER_SELECTION_MEMBER_ID);
		projectionList.add(
				Projections.property(resolvePropertyName(
						customerSelectionMemberForGridEntityAlias,
						BCcgEntityMetadata.CUSTOMER_SELECTION_MEMBER_FOR_GRID_EO.CUSTOMER_ID)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_SELECTION_MEMBER_ITEM_OTO.CUSTOMER_ID);
		projectionList.add(
				Projections.property(resolvePropertyName(
						customerSelectionMemberForGridEntityAlias,
						BCcgEntityMetadata.CUSTOMER_SELECTION_MEMBER_FOR_GRID_EO.CUSTOMER_PERSON_ID)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_SELECTION_MEMBER_ITEM_OTO.CUSTOMER_PERSON_ID);
		projectionList.add(
				Projections.property(resolvePropertyName(
						customerSelectionMemberForGridEntityAlias,
						BCcgEntityMetadata.CUSTOMER_SELECTION_MEMBER_FOR_GRID_EO.DEALER_NUMBER)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_SELECTION_MEMBER_ITEM_OTO.DEALER_NUMBER);
		projectionList.add(
				Projections.property(resolvePropertyName(
						customerSelectionMemberForGridEntityAlias,
						BCcgEntityMetadata.CUSTOMER_SELECTION_MEMBER_FOR_GRID_EO.DEALER_NAME)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_SELECTION_MEMBER_ITEM_OTO.DEALER_NAME);
		projectionList.add(
				Projections.property(resolvePropertyName(
						customerSelectionMemberForGridEntityAlias,
						BCcgEntityMetadata.CUSTOMER_SELECTION_MEMBER_FOR_GRID_EO.BUSINESS_CUSTOMER_NUMBER)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_SELECTION_MEMBER_ITEM_OTO.BUSINESS_CUSTOMER_NUMBER);
		projectionList.add(
				Projections.property(resolvePropertyName(
						customerSelectionMemberForGridEntityAlias,
						BCcgEntityMetadata.CUSTOMER_SELECTION_MEMBER_FOR_GRID_EO.CUSTOMER_NAME)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_SELECTION_MEMBER_ITEM_OTO.CUSTOMER_NAME);
		projectionList.add(
				Projections.property(resolvePropertyName(
						customerSelectionMemberForGridEntityAlias,
						BCcgEntityMetadata.CUSTOMER_SELECTION_MEMBER_FOR_GRID_EO.CUSTOMER_PERSON_NAME)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_SELECTION_MEMBER_ITEM_OTO.CUSTOMER_PERSON_NAME);
		projectionList.add(
				Projections.property(resolvePropertyName(
						customerSelectionMemberForGridEntityAlias,
						BCcgEntityMetadata.CUSTOMER_SELECTION_MEMBER_FOR_GRID_EO.STREET)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_SELECTION_MEMBER_ITEM_OTO.STREET);
		projectionList.add(
				Projections.property(resolvePropertyName(
						customerSelectionMemberForGridEntityAlias,
						BCcgEntityMetadata.CUSTOMER_SELECTION_MEMBER_FOR_GRID_EO.STREET_NUMBER)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_SELECTION_MEMBER_ITEM_OTO.STREET_NUMBER);
		projectionList.add(
				Projections.property(resolvePropertyName(
						customerSelectionMemberForGridEntityAlias,
						BCcgEntityMetadata.CUSTOMER_SELECTION_MEMBER_FOR_GRID_EO.CITY)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_SELECTION_MEMBER_ITEM_OTO.CITY);
		projectionList.add(
				Projections.property(resolvePropertyName(
						customerSelectionMemberForGridEntityAlias,
						BCcgEntityMetadata.CUSTOMER_SELECTION_MEMBER_FOR_GRID_EO.ZIP)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_SELECTION_MEMBER_ITEM_OTO.ZIP);
		projectionList.add(
				Projections.property(resolvePropertyName(
						customerSelectionMemberForGridEntityAlias,
						BCcgEntityMetadata.CUSTOMER_SELECTION_MEMBER_FOR_GRID_EO.PHONE)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_SELECTION_MEMBER_ITEM_OTO.PHONE);
		projectionList.add(
				Projections.property(resolvePropertyName(
						customerSelectionMemberForGridEntityAlias,
						BCcgEntityMetadata.CUSTOMER_SELECTION_MEMBER_FOR_GRID_EO.EMAIL)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_SELECTION_MEMBER_ITEM_OTO.EMAIL);
		projectionList.add(
				Projections.property(resolvePropertyName(
						customerSelectionMemberForGridEntityAlias,
						BCcgEntityMetadata.CUSTOMER_SELECTION_MEMBER_FOR_GRID_EO.CUSTOMER_BRANCH_NAME)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_SELECTION_MEMBER_ITEM_OTO.CUSTOMER_BRANCH_NAME);
		projectionList.add(
				Projections.property(resolvePropertyName(
						customerSelectionMemberForGridEntityAlias,
						BCcgEntityMetadata.CUSTOMER_SELECTION_MEMBER_FOR_GRID_EO.CUSTOMER_INTERESTS)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_SELECTION_MEMBER_ITEM_OTO.CUSTOMER_INTERESTS);

		return projectionList;

	}

	@Override
	protected void addDefaultOrder(BCcDetachedCriteria aCriteria) {

		aCriteria.addOrder(Order.asc(resolvePropertyName(
				customerSelectionMemberForGridEntityAlias,
				BCcgEntityMetadata.CUSTOMER_SELECTION_MEMBER_FOR_GRID_EO.CUSTOMER_NAME)), true);
		aCriteria.addOrder(Order.asc(resolvePropertyName(
				customerSelectionMemberForGridEntityAlias,
				BCcgEntityMetadata.CUSTOMER_SELECTION_MEMBER_FOR_GRID_EO.CUSTOMER_PERSON_NAME)), true);
		aCriteria.addOrder(Order.asc(resolvePropertyName(
				customerSelectionMemberForGridEntityAlias,
				BCcgEntityMetadata.CUSTOMER_SELECTION_MEMBER_FOR_GRID_EO.CUSTOMER_SELECTION_MEMBER_ID)), true);

	}
}
