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
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerInterestForGridEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;

/**
 * <p>
 * Title: {@link BCcCustomerInterestForGridCriteriaBuilder}
 * </p>
 * <p>
 * Description: Customer interest criteria builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 08.12.2017 14:28
 */
public class BCcCustomerInterestForGridCriteriaBuilder extends BCcAbstractCriteriaBuilder<BCcDetachedCriteria> {

	private final BCcDataId mandantId;

	private String customerInterestForGridEntityAlias;

	/**
	 * @param aMandantId identifier of the mandant
	 */
	public BCcCustomerInterestForGridCriteriaBuilder(BCcDataId aMandantId) {
		mandantId = aMandantId;
	}

	@Override
	protected void initBuilder(String aCriteriaBuilderAlias) {
		super.initBuilder(aCriteriaBuilderAlias);
		customerInterestForGridEntityAlias = resolveEntityAlias("cifgcb", aCriteriaBuilderAlias);
	}

	@Override
	protected BCcDetachedCriteria createCriteria(BCcDataId aTransactionId) {
		BCcDetachedCriteria criteria = BCcDetachedCriteria.forClass(BCcCustomerInterestForGridEO.class, customerInterestForGridEntityAlias);
		criteria.add(Restrictions.eq(resolvePropertyName(
				customerInterestForGridEntityAlias,
				BCcgEntityMetadata.CUSTOMER_INTEREST_FOR_GRID_EO.MANDANT_ID), mandantId));

		return criteria;
	}

	@Override
	protected void addSingleItemCriterion(BCcDetachedCriteria aCriteria, BCcDataId aItemId) {
		aCriteria.add(Restrictions.eq(resolvePropertyName(
				customerInterestForGridEntityAlias,
				BCcgEntityMetadata.CUSTOMER_INTEREST_FOR_GRID_EO.CUSTOMER_INTEREST_ID), aItemId));
	}

	@Override
	protected ProjectionList buildProjectionList() {
		ProjectionList projectionList = Projections.projectionList();
		projectionList.add(
				Projections.property(resolvePropertyName(
						customerInterestForGridEntityAlias,
						BCcgEntityMetadata.CUSTOMER_INTEREST_FOR_GRID_EO.CUSTOMER_INTEREST_ID)),
				BCcgTOMetadata.ADMIN_CUSTOMER_INTEREST_ITEM_OTO.CUSTOMER_INTEREST_ID);
		projectionList.add(
				Projections.property(resolvePropertyName(
						customerInterestForGridEntityAlias,
						BCcgEntityMetadata.CUSTOMER_INTEREST_FOR_GRID_EO.CUSTOMER_INTEREST_GROUP_NAME)),
				BCcgTOMetadata.ADMIN_CUSTOMER_INTEREST_ITEM_OTO.CUSTOMER_INTEREST_GROUP_NAME);
		projectionList.add(
				Projections.property(resolvePropertyName(
						customerInterestForGridEntityAlias,
						BCcgEntityMetadata.CUSTOMER_INTEREST_FOR_GRID_EO.CUSTOMER_INTEREST_NAME)),
				BCcgTOMetadata.ADMIN_CUSTOMER_INTEREST_ITEM_OTO.CUSTOMER_INTEREST_NAME);
		projectionList.add(
				Projections.property(resolvePropertyName(
						customerInterestForGridEntityAlias,
						BCcgEntityMetadata.CUSTOMER_INTEREST_FOR_GRID_EO.CUSTOMER_INTEREST_TYPE)),
				BCcgTOMetadata.ADMIN_CUSTOMER_INTEREST_ITEM_OTO.CUSTOMER_INTEREST_TYPE);
		projectionList.add(
				Projections.property(resolvePropertyName(
						customerInterestForGridEntityAlias,
						BCcgEntityMetadata.CUSTOMER_INTEREST_FOR_GRID_EO.IS_ACTIVE)),
				BCcgTOMetadata.ADMIN_CUSTOMER_INTEREST_ITEM_OTO.IS_ACTIVE);
		projectionList.add(
				Projections.property(resolvePropertyName(
						customerInterestForGridEntityAlias,
						BCcgEntityMetadata.CUSTOMER_INTEREST_FOR_GRID_EO.CREATED_BY_USER_NAME)),
				BCcgTOMetadata.ADMIN_CUSTOMER_INTEREST_ITEM_OTO.CREATED_BY_USER_NAME);
		projectionList.add(
				Projections.property(resolvePropertyName(
						customerInterestForGridEntityAlias,
						BCcgEntityMetadata.CUSTOMER_INTEREST_FOR_GRID_EO.CREATED_AT)),
				BCcgTOMetadata.ADMIN_CUSTOMER_INTEREST_ITEM_OTO.CREATED_AT);

		return projectionList;
	}

	@Override
	protected void addDefaultOrder(BCcDetachedCriteria aCriteria) {

		aCriteria.addOrder(Order.asc(resolvePropertyName(
				customerInterestForGridEntityAlias,
				BCcgEntityMetadata.CUSTOMER_INTEREST_FOR_GRID_EO.CUSTOMER_INTEREST_NAME)), true);
		aCriteria.addOrder(Order.asc(resolvePropertyName(
				customerInterestForGridEntityAlias,
				BCcgEntityMetadata.CUSTOMER_INTEREST_FOR_GRID_EO.CUSTOMER_INTEREST_ID)), true);
	}
}
