package com.bcpraha.prj.psafs.dal.dao.customer;

import static com.bcpraha.common.hibernate.criterion.BCsCriteriaUtils.resolvePropertyName;

import java.util.HashMap;
import java.util.Map;

import org.hibernate.criterion.Criterion;
import org.hibernate.criterion.Order;
import org.hibernate.criterion.ProjectionList;
import org.hibernate.criterion.Projections;
import org.hibernate.criterion.Restrictions;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.criterion.BCcAbstractCriteriaBuilder;
import com.bcpraha.common.hibernate.criterion.BCcDetachedCriteria;
import com.bcpraha.common.hibernate.criterion.BCsRestrictions;
import com.bcpraha.common.util.filter.BCcSingleRightValue;
import com.bcpraha.common.util.filter.BCnComparisonOperator;
import com.bcpraha.common.util.filter.builder.BCiFilterFieldBuilder;
import com.bcpraha.prj.psafs.bl.common.customer.BCiCustomerDealerCondition;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerContractState;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoUtils;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractForGridEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;

/**
 * <p>
 * Title: {@link BCcCustomerContractForGridCriteriaBuilder}
 * </p>
 * <p>
 * Description: Customer contract criteria builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 21.12.2017 9:25
 */
public class BCcCustomerContractForGridCriteriaBuilder extends BCcAbstractCriteriaBuilder<BCcDetachedCriteria> {

	private final BCcDataId mandantId;
	private final BCcDataId[] dealerIds;
	private final BCcDataId[] excludedCustomerIds;
	private final BCiCustomerDealerCondition[] customerDealerConditions;

	private String customerContractForGridEntityAlias;
	private String criteriaBuilderAlias;

	/**
	 * @param aMandantId Identifier of the mandant
	 * @param aDealerIds Array of dealer identifiers
	 * @param aExcludedCustomerIds Array of excluded customer identifiers
	 * @param aCustomerDealerConditions Array of customer dealer conditions
	 */
	public BCcCustomerContractForGridCriteriaBuilder(
			BCcDataId aMandantId,
			BCcDataId[] aDealerIds,
			BCcDataId[] aExcludedCustomerIds,
			BCiCustomerDealerCondition[] aCustomerDealerConditions) {

		mandantId = aMandantId;
		dealerIds = aDealerIds;
		excludedCustomerIds = aExcludedCustomerIds;
		customerDealerConditions = aCustomerDealerConditions;
	}

	@Override
	protected void initBuilder(String aCriteriaBuilderAlias) {
		super.initBuilder(aCriteriaBuilderAlias);

		criteriaBuilderAlias = aCriteriaBuilderAlias == null ? "ccfgcb" : aCriteriaBuilderAlias;
		customerContractForGridEntityAlias = resolveEntityAlias("ccfg");
	}

	/**
	 * Getter for property 'customerContractForGridEntityAlias'.
	 *
	 * @return Value for property 'customerContractForGridEntityAlias'.
	 */
	public String getCustomerContractForGridEntityAlias() {
		return customerContractForGridEntityAlias;
	}

	private String resolveEntityAlias(String aEntityAlias) {
		return resolveEntityAlias(criteriaBuilderAlias, aEntityAlias);
	}

	@Override
	protected BCcDetachedCriteria createCriteria(BCcDataId aTransactionId) {

		BCcDetachedCriteria criteria = BCcDetachedCriteria.forClass(BCcCustomerContractForGridEO.class, customerContractForGridEntityAlias);

		String customerEntityAlias = resolveEntityAlias("c");
		String dealerEntityAlias = resolveEntityAlias("cd");

		criteria.createAlias(
				resolvePropertyName(customerContractForGridEntityAlias, BCcgEntityMetadata.CUSTOMER_CONTRACT_FOR_GRID_EO.CUSTOMER),
				customerEntityAlias);
		criteria.createAlias(resolvePropertyName(customerEntityAlias, BCcgEntityMetadata.CUSTOMER_EO.DEALER), dealerEntityAlias);

		if (mandantId != null) {
			criteria.add(Restrictions.eq(resolvePropertyName(
					customerContractForGridEntityAlias,
					BCcgEntityMetadata.CUSTOMER_CONTRACT_FOR_GRID_EO.MANDANT,
					BCcgEntityMetadata.MANDANT_EO.MANDANT_ID), mandantId));
		}

		if (dealerIds != null) {
			criteria.add(BCsRestrictions.createInCriterion(
					resolvePropertyName(dealerEntityAlias, BCcgEntityMetadata.DEALER_EO.DEALER_ID),
					dealerIds,
					false));
		}

		if (excludedCustomerIds != null) {
			criteria.add(Restrictions.not(BCsRestrictions.createInCriterion(
					resolvePropertyName(customerContractForGridEntityAlias, BCcgEntityMetadata.CUSTOMER_CONTRACT_FOR_GRID_EO.CUSTOMER_ID),
					excludedCustomerIds)));
		}
		if ((customerDealerConditions != null) && (customerDealerConditions.length > 0)) {
			Criterion customerDealerCriterion = BCsCommonDaoUtils.createCustomerDealerCriterion(
					customerDealerConditions,
					resolvePropertyName(dealerEntityAlias, BCcgEntityMetadata.DEALER_EO.DEALER_ID),
					resolvePropertyName(customerEntityAlias, BCcgEntityMetadata.CUSTOMER_EO.CUSTOMER_TYPE));
			if (customerDealerCriterion != null) {
				criteria.add(customerDealerCriterion);
			}
		}

		return criteria;
	}

	@Override
	protected void addSingleItemCriterion(BCcDetachedCriteria aCriteria, BCcDataId aItemId) {
		aCriteria.add(Restrictions.eq(resolvePropertyName(
				customerContractForGridEntityAlias,
				BCcgEntityMetadata.CUSTOMER_CONTRACT_FOR_GRID_EO.CUSTOMER_CONTRACT_ID), aItemId));
	}

	@Override
	protected ProjectionList buildProjectionList() {

		ProjectionList projectionList = Projections.projectionList();
		projectionList.add(
				Projections.property(resolvePropertyName(
						customerContractForGridEntityAlias,
						BCcgEntityMetadata.CUSTOMER_CONTRACT_FOR_GRID_EO.CUSTOMER_CONTRACT_ID)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_CONTRACT_ITEM_OTO.CUSTOMER_CONTRACT_ID);
		projectionList.add(
				Projections.property(resolvePropertyName(
						customerContractForGridEntityAlias,
						BCcgEntityMetadata.CUSTOMER_CONTRACT_FOR_GRID_EO.BUSINESS_CUSTOMER_NUMBER)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_CONTRACT_ITEM_OTO.BUSINESS_CUSTOMER_NUMBER);
		projectionList.add(
				Projections.property(resolvePropertyName(
						customerContractForGridEntityAlias,
						BCcgEntityMetadata.CUSTOMER_CONTRACT_FOR_GRID_EO.CAR_COUNT)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_CONTRACT_ITEM_OTO.CAR_COUNT);
		projectionList.add(
				Projections.property(resolvePropertyName(
						customerContractForGridEntityAlias,
						BCcgEntityMetadata.CUSTOMER_CONTRACT_FOR_GRID_EO.CONTRACT_EXTENSION_TYPE)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_CONTRACT_ITEM_OTO.CONTRACT_EXTENSION_TYPE);
		projectionList.add(
				Projections.property(resolvePropertyName(
						customerContractForGridEntityAlias,
						BCcgEntityMetadata.CUSTOMER_CONTRACT_FOR_GRID_EO.CONTRACT_STATE)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_CONTRACT_ITEM_OTO.CONTRACT_STATE);
		projectionList.add(
				Projections.property(resolvePropertyName(
						customerContractForGridEntityAlias,
						BCcgEntityMetadata.CUSTOMER_CONTRACT_FOR_GRID_EO.CONTRACT_STATE_CHANGED_AT)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_CONTRACT_ITEM_OTO.CONTRACT_STATE_CHANGED_AT);
		projectionList.add(
				Projections.property(resolvePropertyName(
						customerContractForGridEntityAlias,
						BCcgEntityMetadata.CUSTOMER_CONTRACT_FOR_GRID_EO.CONTRACT_STATE_CHANGED_BY_USER_NAME)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_CONTRACT_ITEM_OTO.CONTRACT_STATE_CHANGED_BY_USER_NAME);
		projectionList.add(
				Projections.property(resolvePropertyName(
						customerContractForGridEntityAlias,
						BCcgEntityMetadata.CUSTOMER_CONTRACT_FOR_GRID_EO.CONTRACT_TYPE_NAME)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_CONTRACT_ITEM_OTO.CONTRACT_TYPE_NAME);
		projectionList.add(
				Projections.property(resolvePropertyName(
						customerContractForGridEntityAlias,
						BCcgEntityMetadata.CUSTOMER_CONTRACT_FOR_GRID_EO.CUSTOMER_ID)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_CONTRACT_ITEM_OTO.CUSTOMER_ID);
		projectionList.add(
				Projections.property(resolvePropertyName(
						customerContractForGridEntityAlias,
						BCcgEntityMetadata.CUSTOMER_CONTRACT_FOR_GRID_EO.CUSTOMER_NAME)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_CONTRACT_ITEM_OTO.CUSTOMER_NAME);
		projectionList.add(
				Projections.property(resolvePropertyName(
						customerContractForGridEntityAlias,
						BCcgEntityMetadata.CUSTOMER_CONTRACT_FOR_GRID_EO.DEALER_NAME)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_CONTRACT_ITEM_OTO.DEALER_NAME);
		projectionList.add(
				Projections.property(resolvePropertyName(
						customerContractForGridEntityAlias,
						BCcgEntityMetadata.CUSTOMER_CONTRACT_FOR_GRID_EO.DEALER_NUMBER)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_CONTRACT_ITEM_OTO.DEALER_NUMBER);
		projectionList.add(
				Projections.property(resolvePropertyName(
						customerContractForGridEntityAlias,
						BCcgEntityMetadata.CUSTOMER_CONTRACT_FOR_GRID_EO.RESPONSIBLE_SALES_AREA_KAM_USER_NAME)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_CONTRACT_ITEM_OTO.RESPONSIBLE_SALES_AREA_KAM_USER_NAME);
		projectionList.add(
				Projections.property(resolvePropertyName(
						customerContractForGridEntityAlias,
						BCcgEntityMetadata.CUSTOMER_CONTRACT_FOR_GRID_EO.RESPONSIBLE_SALES_AREA_B2B_USER_NAME)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_CONTRACT_ITEM_OTO.RESPONSIBLE_SALES_AREA_B2B_USER_NAME);
		projectionList.add(
				Projections.property(resolvePropertyName(
						customerContractForGridEntityAlias,
						BCcgEntityMetadata.CUSTOMER_CONTRACT_FOR_GRID_EO.RESPONSIBLE_USER_ROLE)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_CONTRACT_ITEM_OTO.RESPONSIBLE_USER_ROLE);
		projectionList.add(
				Projections.property(resolvePropertyName(
						customerContractForGridEntityAlias,
						BCcgEntityMetadata.CUSTOMER_CONTRACT_FOR_GRID_EO.KAM_SALES_AREA_NAME)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_CONTRACT_ITEM_OTO.KAM_SALES_AREA_NAME);
		projectionList.add(
				Projections.property(resolvePropertyName(
						customerContractForGridEntityAlias,
						BCcgEntityMetadata.CUSTOMER_CONTRACT_FOR_GRID_EO.SALES_AREA_NAME)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_CONTRACT_ITEM_OTO.SALES_AREA_NAME);
		projectionList.add(
				Projections.property(resolvePropertyName(
						customerContractForGridEntityAlias,
						BCcgEntityMetadata.CUSTOMER_CONTRACT_FOR_GRID_EO.VALID_SINCE)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_CONTRACT_ITEM_OTO.VALID_SINCE);
		projectionList.add(
				Projections.property(resolvePropertyName(
						customerContractForGridEntityAlias,
						BCcgEntityMetadata.CUSTOMER_CONTRACT_FOR_GRID_EO.VALID_UNTIL)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_CONTRACT_ITEM_OTO.VALID_UNTIL);

		return projectionList;
	}

	@Override
	protected void addDefaultOrder(BCcDetachedCriteria aCriteria) {

		aCriteria.addOrder(Order.asc(resolvePropertyName(
				customerContractForGridEntityAlias, BCcgEntityMetadata.CUSTOMER_CONTRACT_FOR_GRID_EO.VALID_UNTIL)), true);
		aCriteria.addOrder(Order.asc(resolvePropertyName(
				customerContractForGridEntityAlias, BCcgEntityMetadata.CUSTOMER_CONTRACT_FOR_GRID_EO.CUSTOMER_CONTRACT_ID)), true);
	}

	@Override
	protected Map<String, BCiFilterFieldBuilder<Criterion, ?>> createCustomFilterBuilderMap(
			BCcDataId aTransactionId) {

		Map<String, BCiFilterFieldBuilder<Criterion, ?>> filterFieldBuilderMap = new HashMap<>();

		filterFieldBuilderMap.put(
				BCcgTOMetadata.CUSTOMER_CUSTOMER_CONTRACT_ITEM_OTO.CONTRACT_STATE,
				new BCcCustomerContractFilterFieldBuilder(customerContractForGridEntityAlias));

		return filterFieldBuilderMap;
	}

	private static final class BCcCustomerContractFilterFieldBuilder implements BCiFilterFieldBuilder<Criterion, BCnCustomerContractState> {

		private final String entityAlias;

		/**
		 * @param aEntityAlias entity alias
		 */
		BCcCustomerContractFilterFieldBuilder(String aEntityAlias) {
			entityAlias = aEntityAlias;
		}

		@Override
		public Criterion buildFieldCondition(
				String aFieldName,
				BCnComparisonOperator aComparisonOperator,
				BCcSingleRightValue<BCnCustomerContractState> aRightValue,
				boolean aIsNegation,
				boolean aIsCaseInsensitive) {

			Criterion result = null;
			if (BCnCustomerContractState.CURRENTLY_APPLIED.equals(aRightValue.getValue())) {
				if (BCnComparisonOperator.EQUALS.equals(aComparisonOperator)) {
					result = Restrictions.in(
							resolvePropertyName(entityAlias, BCcgTOMetadata.CUSTOMER_CUSTOMER_CONTRACT_ITEM_OTO.CONTRACT_STATE),
							BCnCustomerContractState.APPLIED, BCnCustomerContractState.RECOMMENDED, BCnCustomerContractState.BACK_OFFICE_PROCESSING,
							BCnCustomerContractState.SENT_TO_KAM, BCnCustomerContractState.SENT_TO_CUSTOMER);
				}
				else {
					throw new IllegalArgumentException("Operator is not supported! [" + aComparisonOperator + "]");
				}

				if (aIsNegation) {
					result = Restrictions.not(result);
				}
			}
			return result;
		}
	}
}
