package com.bcpraha.prj.psafs.dal.dao.customer;

import static com.bcpraha.common.hibernate.criterion.BCsCriteriaUtils.resolvePropertyName;

import org.hibernate.criterion.Order;
import org.hibernate.criterion.ProjectionList;
import org.hibernate.criterion.Projections;
import org.hibernate.criterion.Restrictions;
import org.hibernate.sql.JoinType;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.criterion.BCcAbstractCriteriaBuilder;
import com.bcpraha.common.hibernate.criterion.BCcDetachedCriteria;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerPersonEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;

/**
 * <p>
 * Title: {@link BCcCustomerPersonCriteriaBuilder}
 * </p>
 * <p>
 * Description: Customer person criteria builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 20.12.2017 13:53
 */
public class BCcCustomerPersonCriteriaBuilder extends BCcAbstractCriteriaBuilder<BCcDetachedCriteria> {

	private final BCcDataId customerId;

	private String salutationEntityAlias;
	private String customerPersonEntityAlias;

	/**
	 * @param aCustomerId identifier of the customer
	 */
	public BCcCustomerPersonCriteriaBuilder(BCcDataId aCustomerId) {
		customerId = aCustomerId;
	}

	@Override
	protected void initBuilder(String aCriteriaBuilderAlias) {
		super.initBuilder(aCriteriaBuilderAlias);

		customerPersonEntityAlias = resolveEntityAlias("cp", aCriteriaBuilderAlias);
		salutationEntityAlias = resolveEntityAlias("s", aCriteriaBuilderAlias);
	}

	@Override
	protected BCcDetachedCriteria createCriteria(BCcDataId aTransactionId) {
		BCcDetachedCriteria criteria = BCcDetachedCriteria.forClass(BCcCustomerPersonEO.class, customerPersonEntityAlias);

		criteria.createAlias(
				resolvePropertyName(customerPersonEntityAlias, BCcgEntityMetadata.CUSTOMER_PERSON_EO.SALUTATION),
				salutationEntityAlias,
				JoinType.LEFT_OUTER_JOIN);

		criteria.add(Restrictions.eq(resolvePropertyName(
				customerPersonEntityAlias,
				BCcgEntityMetadata.CUSTOMER_PERSON_EO.CUSTOMER,
				BCcgEntityMetadata.CUSTOMER_EO.CUSTOMER_ID), customerId));

		return criteria;
	}

	@Override
	protected void addSingleItemCriterion(BCcDetachedCriteria aCriteria, BCcDataId aItemId) {
		aCriteria.add(Restrictions.eq(
				resolvePropertyName(customerPersonEntityAlias, BCcgEntityMetadata.CUSTOMER_PERSON_EO.CUSTOMER_PERSON_ID),
				aItemId));
	}

	@Override
	protected ProjectionList buildProjectionList() {
		ProjectionList projectionList = Projections.projectionList();

		projectionList.add(
				Projections.property(resolvePropertyName(customerPersonEntityAlias, BCcgEntityMetadata.CUSTOMER_PERSON_EO.CUSTOMER_PERSON_ID)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_PERSON_ITEM_OTO.CUSTOMER_PERSON_ID);
		projectionList.add(
				Projections.property(resolvePropertyName(customerPersonEntityAlias, BCcgEntityMetadata.CUSTOMER_PERSON_EO.IS_MAIN)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_PERSON_ITEM_OTO.IS_MAIN);
		projectionList.add(
				Projections.property(resolvePropertyName(customerPersonEntityAlias, BCcgEntityMetadata.CUSTOMER_PERSON_EO.IS_DRIVER)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_PERSON_ITEM_OTO.IS_DRIVER);
		projectionList.add(
				Projections.property(resolvePropertyName(customerPersonEntityAlias, BCcgEntityMetadata.CUSTOMER_PERSON_EO.ACTIVE)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_PERSON_ITEM_OTO.IS_ACTIVE);
		projectionList.add(
				Projections.property(resolvePropertyName(customerPersonEntityAlias, BCcgEntityMetadata.CUSTOMER_PERSON_EO.JOB_NAME)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_PERSON_ITEM_OTO.JOB_NAME);
		projectionList.add(
				Projections.property(resolvePropertyName(salutationEntityAlias, BCcgEntityMetadata.SALUTATION_EO.SALUTATION_NAME)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_PERSON_ITEM_OTO.SALUTATION);
		projectionList.add(
				Projections.property(resolvePropertyName(customerPersonEntityAlias, BCcgEntityMetadata.CUSTOMER_PERSON_EO.FIRST_NAME)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_PERSON_ITEM_OTO.FIRST_NAME);
		projectionList.add(
				Projections.property(resolvePropertyName(customerPersonEntityAlias, BCcgEntityMetadata.CUSTOMER_PERSON_EO.LAST_NAME)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_PERSON_ITEM_OTO.LAST_NAME);
		projectionList.add(
				Projections.property(resolvePropertyName(customerPersonEntityAlias, BCcgEntityMetadata.CUSTOMER_PERSON_EO.STREET)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_PERSON_ITEM_OTO.STREET);
		projectionList.add(
				Projections.property(resolvePropertyName(customerPersonEntityAlias, BCcgEntityMetadata.CUSTOMER_PERSON_EO.STREET_NUMBER)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_PERSON_ITEM_OTO.STREET_NUMBER);
		projectionList.add(
				Projections.property(resolvePropertyName(customerPersonEntityAlias, BCcgEntityMetadata.CUSTOMER_PERSON_EO.CITY)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_PERSON_ITEM_OTO.CITY);
		projectionList.add(
				Projections.property(resolvePropertyName(customerPersonEntityAlias, BCcgEntityMetadata.CUSTOMER_PERSON_EO.ZIP)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_PERSON_ITEM_OTO.ZIP);
		projectionList.add(
				Projections.property(resolvePropertyName(customerPersonEntityAlias, BCcgEntityMetadata.CUSTOMER_PERSON_EO.BUSINESS_PHONE)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_PERSON_ITEM_OTO.BUSINESS_PHONE);
		projectionList.add(
				Projections.property(resolvePropertyName(customerPersonEntityAlias, BCcgEntityMetadata.CUSTOMER_PERSON_EO.PRIVATE_PHONE)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_PERSON_ITEM_OTO.PRIVATE_PHONE);
		projectionList.add(
				Projections.property(resolvePropertyName(customerPersonEntityAlias, BCcgEntityMetadata.CUSTOMER_PERSON_EO.MOBILE)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_PERSON_ITEM_OTO.MOBILE);
		projectionList.add(
				Projections.property(resolvePropertyName(customerPersonEntityAlias, BCcgEntityMetadata.CUSTOMER_PERSON_EO.EMAIL)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_PERSON_ITEM_OTO.EMAIL);

		return projectionList;
	}

	@Override
	protected void addDefaultOrder(BCcDetachedCriteria aCriteria) {

		aCriteria.addOrder(Order.asc(resolvePropertyName("cp", BCcgEntityMetadata.CUSTOMER_PERSON_EO.LAST_NAME)), true);
		aCriteria.addOrder(Order.asc(resolvePropertyName("cp", BCcgEntityMetadata.CUSTOMER_PERSON_EO.FIRST_NAME)), true);
		aCriteria.addOrder(Order.asc(resolvePropertyName("cp", BCcgEntityMetadata.CUSTOMER_PERSON_EO.CUSTOMER_PERSON_ID)), true);
	}
}
