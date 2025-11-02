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
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerDocumentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;

/**
 * <p>
 * Title: {@link BCcCustomerDocumentCriteriaBuilder}
 * </p>
 * <p>
 * Description: Customer document criteria builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 20.12.2017 14:51
 */
public class BCcCustomerDocumentCriteriaBuilder extends BCcAbstractCriteriaBuilder<BCcDetachedCriteria> {

	private final BCcDataId customerId;
	private final Boolean isInternal;

	private String customerDocumentEntityAlias;
	private String documentEntityAlias;

	/**
	 * @param aCustomerId identifier of the customer
	 * @param aIsInternal is internal
	 */
	public BCcCustomerDocumentCriteriaBuilder(BCcDataId aCustomerId, Boolean aIsInternal) {
		customerId = aCustomerId;
		isInternal = aIsInternal;
	}

	@Override
	protected void initBuilder(String aCriteriaBuilderAlias) {
		super.initBuilder(aCriteriaBuilderAlias);

		customerDocumentEntityAlias = resolveEntityAlias("cd", aCriteriaBuilderAlias);
		documentEntityAlias = resolveEntityAlias("d", aCriteriaBuilderAlias);
	}

	@Override
	protected BCcDetachedCriteria createCriteria(BCcDataId aTransactionId) {
		BCcDetachedCriteria listCriteria = BCcDetachedCriteria.forClass(BCcCustomerDocumentEO.class, customerDocumentEntityAlias);

		listCriteria.createAlias(
				resolvePropertyName(customerDocumentEntityAlias, BCcgEntityMetadata.CUSTOMER_DOCUMENT_EO.DOCUMENT),
				documentEntityAlias,
				JoinType.LEFT_OUTER_JOIN);

		listCriteria.add(Restrictions.eq(resolvePropertyName(
				customerDocumentEntityAlias,
				BCcgEntityMetadata.CUSTOMER_DOCUMENT_EO.CUSTOMER,
				BCcgEntityMetadata.CUSTOMER_EO.CUSTOMER_ID), customerId));

		if (isInternal != null) {
			listCriteria.add(Restrictions.eq(
					resolvePropertyName(customerDocumentEntityAlias, BCcgEntityMetadata.CUSTOMER_DOCUMENT_EO.IS_INTERNAL),
					isInternal));
		}

		return listCriteria;
	}

	@Override
	protected void addSingleItemCriterion(BCcDetachedCriteria aCriteria, BCcDataId aItemId) {
		aCriteria.add(Restrictions.eq(resolvePropertyName(
				customerDocumentEntityAlias,
				BCcgEntityMetadata.CUSTOMER_DOCUMENT_EO.CUSTOMER_DOCUMENT_ID), aItemId));
	}

	@Override
	protected ProjectionList buildProjectionList() {
		ProjectionList projectionList = Projections.projectionList();

		projectionList.add(
				Projections.property(resolvePropertyName(
						customerDocumentEntityAlias,
						BCcgEntityMetadata.CUSTOMER_DOCUMENT_EO.CUSTOMER_DOCUMENT_ID)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_DOCUMENT_ITEM_OTO.DATA_DOCUMENT_ID);
		projectionList.add(
				Projections.property(resolvePropertyName(customerDocumentEntityAlias, BCcgEntityMetadata.CUSTOMER_DOCUMENT_EO.KEYWORD)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_DOCUMENT_ITEM_OTO.KEYWORD);
		projectionList.add(
				Projections.property(resolvePropertyName(customerDocumentEntityAlias, BCcgEntityMetadata.CUSTOMER_DOCUMENT_EO.DESCRIPTION)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_DOCUMENT_ITEM_OTO.DESCRIPTION);
		projectionList.add(
				Projections.property(resolvePropertyName(customerDocumentEntityAlias, BCcgEntityMetadata.CUSTOMER_DOCUMENT_EO.IS_INTERNAL)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_DOCUMENT_ITEM_OTO.IS_INTERNAL);
		projectionList.add(
				Projections.property(resolvePropertyName(documentEntityAlias, BCcgEntityMetadata.DOCUMENT_EO.DOCUMENT_ID)),
				BCcgTOMetadata.RESOURCE_DATA_DOCUMENT_ITEM_OTO.DOCUMENT_ID);
		projectionList.add(
				Projections.property(resolvePropertyName(documentEntityAlias, BCcgEntityMetadata.DOCUMENT_EO.DOCUMENT_NAME)),
				BCcgTOMetadata.RESOURCE_DATA_DOCUMENT_ITEM_OTO.DOCUMENT_NAME);

		return projectionList;
	}

	@Override
	protected void addDefaultOrder(BCcDetachedCriteria aCriteria) {

		aCriteria.addOrder(Order.asc(resolvePropertyName(customerDocumentEntityAlias, BCcgEntityMetadata.CUSTOMER_DOCUMENT_EO.KEYWORD)), true);
		aCriteria.addOrder(
				Order.asc(resolvePropertyName(customerDocumentEntityAlias, BCcgEntityMetadata.CUSTOMER_DOCUMENT_EO.DESCRIPTION)),
				true);
		aCriteria.addOrder(Order.asc(resolvePropertyName(
				customerDocumentEntityAlias,
				BCcgEntityMetadata.CUSTOMER_DOCUMENT_EO.CUSTOMER_DOCUMENT_ID)), true);
	}
}
