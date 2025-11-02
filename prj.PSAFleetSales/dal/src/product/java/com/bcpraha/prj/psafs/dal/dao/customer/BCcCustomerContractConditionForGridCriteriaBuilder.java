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
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractConditionForGridEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;

/**
 * <p>
 * Title: {@link BCcCustomerContractConditionForGridCriteriaBuilder}
 * </p>
 * <p>
 * Description: Customer contract condition for grid criteria builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 8/13/2019 3:56 PM
 */
public class BCcCustomerContractConditionForGridCriteriaBuilder extends BCcAbstractCriteriaBuilder<BCcDetachedCriteria> {

	private final BCcDataId mandantId;

	private String customerContractConditionForGridEntityAlias;

	/**
	 * @param aMandantId identifier of the mandant
	 */
	public BCcCustomerContractConditionForGridCriteriaBuilder(BCcDataId aMandantId) {
		mandantId = aMandantId;
	}

	@Override
	protected void initBuilder(String aCriteriaBuilderAlias) {
		super.initBuilder(aCriteriaBuilderAlias);

		customerContractConditionForGridEntityAlias = resolveEntityAlias("cccfg", aCriteriaBuilderAlias);
	}

	@Override
	protected BCcDetachedCriteria createCriteria(BCcDataId aTransactionId) {
		BCcDetachedCriteria criteria = BCcDetachedCriteria.forClass(
				BCcCustomerContractConditionForGridEO.class,
				customerContractConditionForGridEntityAlias);

		criteria.add(Restrictions.eq(resolvePropertyName(
				customerContractConditionForGridEntityAlias,
				BCcgEntityMetadata.CUSTOMER_CONTRACT_CONDITION_FOR_GRID_EO.MANDANT_ID), mandantId));

		return criteria;
	}

	@Override
	protected void addSingleItemCriterion(BCcDetachedCriteria aCriteria, BCcDataId aItemId) {
		aCriteria.add(Restrictions.eq(resolvePropertyName(
				customerContractConditionForGridEntityAlias,
				BCcgEntityMetadata.CUSTOMER_CONTRACT_CONDITION_FOR_GRID_EO.CUSTOMER_CONTRACT_CONDITION_ID), aItemId));
	}

	@Override
	protected ProjectionList buildProjectionList() {

		ProjectionList projectionList = Projections.projectionList();

		projectionList.add(
				Projections.property(resolvePropertyName(
						customerContractConditionForGridEntityAlias,
						BCcgEntityMetadata.CUSTOMER_CONTRACT_CONDITION_FOR_GRID_EO.CUSTOMER_CONTRACT_CONDITION_ID)),
				BCcgTOMetadata.ADMIN_CUSTOMER_CONTRACT_CONDITION_ITEM_OTO.CUSTOMER_CONTRACT_CONDITION_ID);
		projectionList.add(
				Projections.property(resolvePropertyName(
						customerContractConditionForGridEntityAlias,
						BCcgEntityMetadata.CUSTOMER_CONTRACT_CONDITION_FOR_GRID_EO.CUSTOMER_CONTRACT_TYPE_NAME)),
				BCcgTOMetadata.ADMIN_CUSTOMER_CONTRACT_CONDITION_ITEM_OTO.CUSTOMER_CONTRACT_TYPE_NAME);
		projectionList.add(
				Projections.property(resolvePropertyName(
						customerContractConditionForGridEntityAlias,
						BCcgEntityMetadata.CUSTOMER_CONTRACT_CONDITION_FOR_GRID_EO.CAR_MODEL_SET_CODE)),
				BCcgTOMetadata.ADMIN_CUSTOMER_CONTRACT_CONDITION_ITEM_OTO.CAR_MODEL_SET_CODE);
		projectionList.add(
				Projections.property(resolvePropertyName(
						customerContractConditionForGridEntityAlias,
						BCcgEntityMetadata.CUSTOMER_CONTRACT_CONDITION_FOR_GRID_EO.CAR_MODEL_SET_NAME)),
				BCcgTOMetadata.ADMIN_CUSTOMER_CONTRACT_CONDITION_ITEM_OTO.CAR_MODEL_SET_NAME);
		projectionList.add(
				Projections.property(resolvePropertyName(
						customerContractConditionForGridEntityAlias,
						BCcgEntityMetadata.CUSTOMER_CONTRACT_CONDITION_FOR_GRID_EO.IS_ACTIVE)),
				BCcgTOMetadata.ADMIN_CUSTOMER_CONTRACT_CONDITION_ITEM_OTO.ACTIVE);
		projectionList.add(
				Projections.property(resolvePropertyName(
						customerContractConditionForGridEntityAlias,
						BCcgEntityMetadata.CUSTOMER_CONTRACT_CONDITION_FOR_GRID_EO.VALID_SINCE)),
				BCcgTOMetadata.ADMIN_CUSTOMER_CONTRACT_CONDITION_ITEM_OTO.VALID_SINCE);
		projectionList.add(
				Projections.property(resolvePropertyName(
						customerContractConditionForGridEntityAlias,
						BCcgEntityMetadata.CUSTOMER_CONTRACT_CONDITION_FOR_GRID_EO.VALID_UNTIL)),
				BCcgTOMetadata.ADMIN_CUSTOMER_CONTRACT_CONDITION_ITEM_OTO.VALID_UNTIL);
		projectionList.add(
				Projections.property(resolvePropertyName(
						customerContractConditionForGridEntityAlias,
						BCcgEntityMetadata.CUSTOMER_CONTRACT_CONDITION_FOR_GRID_EO.CAR_MODEL_COUNT)),
				BCcgTOMetadata.ADMIN_CUSTOMER_CONTRACT_CONDITION_ITEM_OTO.CAR_MODEL_COUNT);
		projectionList.add(
				Projections.property(resolvePropertyName(
						customerContractConditionForGridEntityAlias,
						BCcgEntityMetadata.CUSTOMER_CONTRACT_CONDITION_FOR_GRID_EO.CREATED_AT)),
				BCcgTOMetadata.ADMIN_CUSTOMER_CONTRACT_CONDITION_ITEM_OTO.CREATED_AT);
		projectionList.add(
				Projections.property(resolvePropertyName(
						customerContractConditionForGridEntityAlias,
						BCcgEntityMetadata.CUSTOMER_CONTRACT_CONDITION_FOR_GRID_EO.CREATED_BY_USER_NAME)),
				BCcgTOMetadata.ADMIN_CUSTOMER_CONTRACT_CONDITION_ITEM_OTO.CREATED_BY_USER_NAME);
		projectionList.add(
				Projections.property(resolvePropertyName(
						customerContractConditionForGridEntityAlias,
						BCcgEntityMetadata.CUSTOMER_CONTRACT_CONDITION_FOR_GRID_EO.DOCUMENT_ID)),
				BCcgTOMetadata.ADMIN_CUSTOMER_CONTRACT_CONDITION_ITEM_OTO.DOCUMENT_ID);
		projectionList.add(
				Projections.property(resolvePropertyName(
						customerContractConditionForGridEntityAlias,
						BCcgEntityMetadata.CUSTOMER_CONTRACT_CONDITION_FOR_GRID_EO.DOCUMENT_NAME)),
				BCcgTOMetadata.ADMIN_CUSTOMER_CONTRACT_CONDITION_ITEM_OTO.DOCUMENT_NAME);
		projectionList.add(
				Projections.property(resolvePropertyName(
						customerContractConditionForGridEntityAlias,
						BCcgEntityMetadata.CUSTOMER_CONTRACT_CONDITION_FOR_GRID_EO.CUSTOMER_CONTRACT_COUNT)),
				BCcgTOMetadata.ADMIN_CUSTOMER_CONTRACT_CONDITION_ITEM_OTO.CUSTOMER_CONTRACT_COUNT);
		projectionList.add(
				Projections.property(resolvePropertyName(
						customerContractConditionForGridEntityAlias,
						BCcgEntityMetadata.CUSTOMER_CONTRACT_CONDITION_FOR_GRID_EO.CAR_BONUS_APPLICATION_COUNT)),
				BCcgTOMetadata.ADMIN_CUSTOMER_CONTRACT_CONDITION_ITEM_OTO.CAR_BONUS_APPLICATION_COUNT);

		return projectionList;
	}

	@Override
	protected void addDefaultOrder(BCcDetachedCriteria aCriteria) {

		aCriteria.addOrder(Order.asc(resolvePropertyName(
				customerContractConditionForGridEntityAlias,
				BCcgEntityMetadata.CUSTOMER_CONTRACT_CONDITION_FOR_GRID_EO.CUSTOMER_CONTRACT_CONDITION_ID)), true);
	}
}
