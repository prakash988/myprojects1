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
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerUserForGridEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;

/**
 * <p>
 * Title: {@link BCcCustomerUserForGridCriteriaBuilder}
 * </p>
 * <p>
 * Description: Customer user criteria builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 18.12.2017 14:49
 */
public class BCcCustomerUserForGridCriteriaBuilder extends BCcAbstractCriteriaBuilder<BCcDetachedCriteria> {

	private final BCcDataId mandantId;
	private final BCcDataId customerId;

	private String customerUserForGridEntityAlias;

	/**
	 *
	 * @param aMandantId identifier of the mandant
	 * @param aCustomerId identifier of the customer
	 */
	public BCcCustomerUserForGridCriteriaBuilder(BCcDataId aMandantId, BCcDataId aCustomerId) {
		mandantId = aMandantId;
		customerId = aCustomerId;
	}

	@Override
	protected void initBuilder(String aCriteriaBuilderAlias) {
		super.initBuilder(aCriteriaBuilderAlias);

		customerUserForGridEntityAlias = resolveEntityAlias("cu", aCriteriaBuilderAlias);
	}

	@Override
	protected BCcDetachedCriteria createCriteria(BCcDataId aTransactionId) {
		BCcDetachedCriteria criteria = BCcDetachedCriteria.forClass(BCcCustomerUserForGridEO.class, customerUserForGridEntityAlias);

		criteria.add(Restrictions.eq(resolvePropertyName(
				customerUserForGridEntityAlias,
				BCcgEntityMetadata.CUSTOMER_USER_FOR_GRID_EO.MANDANT_ID), mandantId));
		if (customerId != null) {
			criteria.add(Restrictions.eq(resolvePropertyName(
					customerUserForGridEntityAlias,
					BCcgEntityMetadata.CUSTOMER_USER_FOR_GRID_EO.CUSTOMER_ID), customerId));
		}

		return criteria;
	}

	@Override
	protected void addSingleItemCriterion(BCcDetachedCriteria aCriteria, BCcDataId aItemId) {
		aCriteria.add(Restrictions.eq(resolvePropertyName(customerUserForGridEntityAlias, BCcgEntityMetadata.CUSTOMER_USER_FOR_GRID_EO.USER_ID),
				aItemId));
	}

	@Override
	protected ProjectionList buildProjectionList() {
		ProjectionList projectionList = Projections.projectionList();

		projectionList.add(
				Projections.property(resolvePropertyName(
						customerUserForGridEntityAlias,
						BCcgEntityMetadata.CUSTOMER_USER_FOR_GRID_EO.CUSTOMER_USER_ID)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_USER_ITEM_OTO.CUSTOMER_USER_ID);
		projectionList.add(
				Projections.property(resolvePropertyName(
						customerUserForGridEntityAlias,
						BCcgEntityMetadata.CUSTOMER_USER_FOR_GRID_EO.BUSINESS_CUSTOMER_NUMBER)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_USER_ITEM_OTO.BUSINESS_CUSTOMER_NUMBER);
		projectionList.add(
				Projections.property(resolvePropertyName(
						customerUserForGridEntityAlias,
						BCcgEntityMetadata.CUSTOMER_USER_FOR_GRID_EO.CUSTOMER_NAME)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_USER_ITEM_OTO.CUSTOMER_NAME);
		projectionList.add(
				Projections.property(resolvePropertyName(customerUserForGridEntityAlias, BCcgEntityMetadata.CUSTOMER_USER_FOR_GRID_EO.SALUTATION)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_USER_ITEM_OTO.SALUTATION);
		projectionList.add(
				Projections.property(resolvePropertyName(customerUserForGridEntityAlias, BCcgEntityMetadata.CUSTOMER_USER_FOR_GRID_EO.FIRST_NAME)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_USER_ITEM_OTO.FIRST_NAME);
		projectionList.add(
				Projections.property(resolvePropertyName(customerUserForGridEntityAlias, BCcgEntityMetadata.CUSTOMER_USER_FOR_GRID_EO.LAST_NAME)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_USER_ITEM_OTO.LAST_NAME);
		projectionList.add(
				Projections.property(resolvePropertyName(customerUserForGridEntityAlias, BCcgEntityMetadata.CUSTOMER_USER_FOR_GRID_EO.JOB_NAME)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_USER_ITEM_OTO.JOB_NAME);
		projectionList.add(
				Projections.property(resolvePropertyName(customerUserForGridEntityAlias, BCcgEntityMetadata.CUSTOMER_USER_FOR_GRID_EO.STREET)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_USER_ITEM_OTO.STREET);
		projectionList.add(
				Projections.property(resolvePropertyName(
						customerUserForGridEntityAlias,
						BCcgEntityMetadata.CUSTOMER_USER_FOR_GRID_EO.STREET_NUMBER)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_USER_ITEM_OTO.STREET_NUMBER);
		projectionList.add(
				Projections.property(resolvePropertyName(customerUserForGridEntityAlias, BCcgEntityMetadata.CUSTOMER_USER_FOR_GRID_EO.CITY)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_USER_ITEM_OTO.CITY);
		projectionList.add(
				Projections.property(resolvePropertyName(customerUserForGridEntityAlias, BCcgEntityMetadata.CUSTOMER_USER_FOR_GRID_EO.ZIP)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_USER_ITEM_OTO.ZIP);
		projectionList.add(
				Projections.property(resolvePropertyName(
						customerUserForGridEntityAlias,
						BCcgEntityMetadata.CUSTOMER_USER_FOR_GRID_EO.BUSINESS_PHONE)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_USER_ITEM_OTO.BUSINESS_PHONE);
		projectionList.add(
				Projections.property(resolvePropertyName(customerUserForGridEntityAlias, BCcgEntityMetadata.CUSTOMER_USER_FOR_GRID_EO.FAX)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_USER_ITEM_OTO.FAX);
		projectionList.add(
				Projections.property(resolvePropertyName(customerUserForGridEntityAlias, BCcgEntityMetadata.CUSTOMER_USER_FOR_GRID_EO.EMAIL)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_USER_ITEM_OTO.EMAIL);
		projectionList.add(
				Projections.property(resolvePropertyName(customerUserForGridEntityAlias, BCcgEntityMetadata.CUSTOMER_USER_FOR_GRID_EO.USER_ROLE)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_USER_ITEM_OTO.USER_ROLE);
		projectionList.add(
				Projections.property(resolvePropertyName(
						customerUserForGridEntityAlias,
						BCcgEntityMetadata.CUSTOMER_USER_FOR_GRID_EO.CREATE_BY_USER_NAME)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_USER_ITEM_OTO.CREATE_BY_USER_NAME);
		projectionList.add(
				Projections.property(resolvePropertyName(customerUserForGridEntityAlias, BCcgEntityMetadata.CUSTOMER_USER_FOR_GRID_EO.CREATED_AT)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_USER_ITEM_OTO.CREATED_AT);
		projectionList.add(
				Projections.property(resolvePropertyName(customerUserForGridEntityAlias, BCcgEntityMetadata.CUSTOMER_USER_FOR_GRID_EO.ACTIVE)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_USER_ITEM_OTO.ACTIVE);

		return projectionList;
	}

	@Override
	protected void addDefaultOrder(BCcDetachedCriteria aCriteria) {

		aCriteria.addOrder(Order.asc(resolvePropertyName(customerUserForGridEntityAlias, BCcgEntityMetadata.CUSTOMER_USER_FOR_GRID_EO.LAST_NAME)), true);
		aCriteria.addOrder(Order.asc(resolvePropertyName(customerUserForGridEntityAlias, BCcgEntityMetadata.CUSTOMER_USER_FOR_GRID_EO.FIRST_NAME)), true);
		aCriteria.addOrder(Order.asc(resolvePropertyName(customerUserForGridEntityAlias, BCcgEntityMetadata.CUSTOMER_USER_FOR_GRID_EO.CUSTOMER_USER_ID)), true);

	}
}
