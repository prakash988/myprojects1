package com.bcpraha.prj.psafs.dal.dao.contact;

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
import com.bcpraha.common.util.filter.BCcSingleRightValue;
import com.bcpraha.common.util.filter.BCnComparisonOperator;
import com.bcpraha.common.util.filter.builder.BCiFilterFieldBuilder;
import com.bcpraha.prj.psafs.bl.common.contact.BCnContactTrafficLight;
import com.bcpraha.prj.psafs.bl.common.customer.BCiCustomerDealerCondition;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.dal.eo.contact.BCcContactForGridEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;

/**
 * <p>
 * Title: {@link BCcContactForGridCriteriaBuilder}
 * </p>
 * <p>
 * Description: Contact for grid criteria builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 24.11.2017 8:31
 */
public class BCcContactForGridCriteriaBuilder extends BCcAbstractCriteriaBuilder<BCcDetachedCriteria> {

	private final BCcDataId mandantId;
	private final BCcDataId[] dealerIds;
	private final Boolean isDealerBroker;
	private final BCcDataId[] excludedCustomerIds;
	private final BCiCustomerDealerCondition[] customerDealerConditions;
	private final BCcDataId dealerId;
	private final BCcDataId customerId;
	private final Boolean isConfidential;

	private String contactForGridEntityAlias;

	/**
	 * @param aMandantId Identifier of the mandant
	 * @param aDealerIds Array of available dealers or <code>null</code>
	 * @param aIsDealerBroker the filter for the "dealer broker" flag
	 * @param aExcludedCustomerIds Array of excluded customers or <code>null</code>
	 * @param aCustomerDealerConditions Array of customer dealer conditions
	 * @param aDealerId Identifier of the dealer
	 * @param aCustomerId Identifier of the customer
	 * @param aIsConfidential Filter for the "isConfidential" field
	 */
	public BCcContactForGridCriteriaBuilder(
			BCcDataId aMandantId,
			BCcDataId[] aDealerIds,
			Boolean aIsDealerBroker,
			BCcDataId[] aExcludedCustomerIds,
			BCiCustomerDealerCondition[] aCustomerDealerConditions,
			BCcDataId aDealerId, BCcDataId aCustomerId, Boolean aIsConfidential) {

		mandantId = aMandantId;
		dealerIds = aDealerIds;
		isDealerBroker = aIsDealerBroker;
		excludedCustomerIds = aExcludedCustomerIds;
		customerDealerConditions = aCustomerDealerConditions;
		dealerId = aDealerId;
		customerId = aCustomerId;
		isConfidential = aIsConfidential;

	}

	@Override
	protected void initBuilder(String aCriteriaBuilderAlias) {
		super.initBuilder(aCriteriaBuilderAlias);

		contactForGridEntityAlias = resolveEntityAlias("cfg", aCriteriaBuilderAlias);
	}

	@Override
	protected BCcDetachedCriteria createCriteria(BCcDataId aTransactionId) {

		BCcDetachedCriteria criteria = BCcDetachedCriteria.forClass(BCcContactForGridEO.class, contactForGridEntityAlias);

		BCsContactDaoUtils.appendContactConditions(
				criteria,
				mandantId,
				dealerIds,
				isDealerBroker,
				excludedCustomerIds,
				customerDealerConditions,
				dealerId,
				customerId,
				isConfidential,
				contactForGridEntityAlias);

		return criteria;
	}

	@Override
	protected void addSingleItemCriterion(BCcDetachedCriteria aCriteria, BCcDataId aItemId) {
		aCriteria.add(Restrictions.eq(resolvePropertyName(
				contactForGridEntityAlias,
				BCcgEntityMetadata.CONTACT_FOR_GRID_EO.CONTACT_ID), aItemId));
	}

	@Override
	protected ProjectionList buildProjectionList() {

		ProjectionList projectionList = Projections.projectionList();
		projectionList.add(
				Projections.property(resolvePropertyName(contactForGridEntityAlias, BCcgEntityMetadata.CONTACT_FOR_GRID_EO.CONTACT_ID)),
				BCcgTOMetadata.CONTACT_CONTACT_ITEM_OTO.CONTACT_ID);
		projectionList.add(
				Projections.property(resolvePropertyName(contactForGridEntityAlias, BCcgEntityMetadata.CONTACT_FOR_GRID_EO.DEALER_ID)),
				BCcgTOMetadata.CONTACT_CONTACT_ITEM_OTO.DEALER_ID);
		projectionList.add(
				Projections.property(resolvePropertyName(contactForGridEntityAlias, BCcgEntityMetadata.CONTACT_FOR_GRID_EO.CUSTOMER_ID)),
				BCcgTOMetadata.CONTACT_CONTACT_ITEM_OTO.CUSTOMER_ID);
		projectionList.add(
				Projections.property(resolvePropertyName(contactForGridEntityAlias, BCcgEntityMetadata.CONTACT_FOR_GRID_EO.CONTACT_TARGET_TYPE)),
				BCcgTOMetadata.CONTACT_CONTACT_ITEM_OTO.CONTACT_TARGET_TYPE);
		projectionList.add(
				Projections.property(resolvePropertyName(contactForGridEntityAlias, BCcgEntityMetadata.CONTACT_FOR_GRID_EO.CONTACT_TARGET_TITLE)),
				BCcgTOMetadata.CONTACT_CONTACT_ITEM_OTO.CONTACT_TARGET_TITLE);
		projectionList.add(
				Projections.property(resolvePropertyName(contactForGridEntityAlias, BCcgEntityMetadata.CONTACT_FOR_GRID_EO.CONTACT_TARGET_NUMBER)),
				BCcgTOMetadata.CONTACT_CONTACT_ITEM_OTO.CONTACT_TARGET_NUMBER);
		projectionList.add(
				Projections.property(resolvePropertyName(contactForGridEntityAlias, BCcgEntityMetadata.CONTACT_FOR_GRID_EO.CONTACT_TARGET_NAME)),
				BCcgTOMetadata.CONTACT_CONTACT_ITEM_OTO.CONTACT_TARGET_NAME);
		projectionList.add(
				Projections.property(resolvePropertyName(contactForGridEntityAlias, BCcgEntityMetadata.CONTACT_FOR_GRID_EO.CONTACT_TARGET_ZIP)),
				BCcgTOMetadata.CONTACT_CONTACT_ITEM_OTO.CONTACT_TARGET_ZIP);
		projectionList.add(
				Projections.property(resolvePropertyName(contactForGridEntityAlias, BCcgEntityMetadata.CONTACT_FOR_GRID_EO.CONTACT_TARGET_CITY)),
				BCcgTOMetadata.CONTACT_CONTACT_ITEM_OTO.CONTACT_TARGET_CITY);
		projectionList.add(
				Projections.property(resolvePropertyName(
						contactForGridEntityAlias,
						BCcgEntityMetadata.CONTACT_FOR_GRID_EO.CUSTOMER_CLASSIFICATION_NAME)),
				BCcgTOMetadata.CONTACT_CONTACT_ITEM_OTO.CUSTOMER_CLASSIFICATION_NAME);
		projectionList.add(
				Projections.property(resolvePropertyName(contactForGridEntityAlias, BCcgEntityMetadata.CONTACT_FOR_GRID_EO.TRAFFIC_LIGHT)),
				BCcgTOMetadata.CONTACT_CONTACT_ITEM_OTO.TRAFFIC_LIGHT);
		projectionList.add(
				Projections.property(resolvePropertyName(contactForGridEntityAlias, BCcgEntityMetadata.CONTACT_FOR_GRID_EO.CONTACT_TYPE)),
				BCcgTOMetadata.CONTACT_CONTACT_ITEM_OTO.CONTACT_TYPE);
		projectionList.add(
				Projections.property(resolvePropertyName(contactForGridEntityAlias, BCcgEntityMetadata.CONTACT_FOR_GRID_EO.CONTACT_STATE)),
				BCcgTOMetadata.CONTACT_CONTACT_ITEM_OTO.CONTACT_STATE);
		projectionList.add(
				Projections.property(resolvePropertyName(contactForGridEntityAlias, BCcgEntityMetadata.CONTACT_FOR_GRID_EO.CONTACT_CATEGORY_NAME)),
				BCcgTOMetadata.CONTACT_CONTACT_ITEM_OTO.CONTACT_CATEGORY_NAME);
		projectionList.add(
				Projections.property(resolvePropertyName(contactForGridEntityAlias, BCcgEntityMetadata.CONTACT_FOR_GRID_EO.CONTACT_START_DATE)),
				BCcgTOMetadata.CONTACT_CONTACT_ITEM_OTO.CONTACT_START_DATE);
		projectionList.add(
				Projections.property(resolvePropertyName(contactForGridEntityAlias, BCcgEntityMetadata.CONTACT_FOR_GRID_EO.RESPONSIBLE_USER_NAME)),
				BCcgTOMetadata.CONTACT_CONTACT_ITEM_OTO.RESPONSIBLE_USER_NAME);
		projectionList.add(
				Projections.property(resolvePropertyName(
						contactForGridEntityAlias,
						BCcgEntityMetadata.CONTACT_FOR_GRID_EO.CONTACT_CREATED_BY_USER_NAME)),
				BCcgTOMetadata.CONTACT_CONTACT_ITEM_OTO.CONTACT_CREATED_BY_USER_NAME);
		projectionList.add(
				Projections.property(resolvePropertyName(contactForGridEntityAlias, BCcgEntityMetadata.CONTACT_FOR_GRID_EO.CONTACT_CREATED_AT)),
				BCcgTOMetadata.CONTACT_CONTACT_ITEM_OTO.CONTACT_CREATED_AT);
		projectionList.add(
				Projections.property(resolvePropertyName(contactForGridEntityAlias, BCcgEntityMetadata.CONTACT_FOR_GRID_EO.CONTACT_PARTICIPANTS)),
				BCcgTOMetadata.CONTACT_CONTACT_ITEM_OTO.CONTACT_PARTICIPANTS);
		projectionList.add(
				Projections.property(resolvePropertyName(contactForGridEntityAlias, BCcgEntityMetadata.CONTACT_FOR_GRID_EO.IS_CONFIDENTIAL)),
				BCcgTOMetadata.CONTACT_CONTACT_ITEM_OTO.IS_CONFIDENTIAL);

		return projectionList;
	}

	@Override
	protected void addDefaultOrder(BCcDetachedCriteria aCriteria) {
		aCriteria.addOrder(Order.asc(resolvePropertyName(
				contactForGridEntityAlias,
				BCcgEntityMetadata.CONTACT_FOR_GRID_EO.CONTACT_ID)));
	}

	@Override
	protected Map<String, BCiFilterFieldBuilder<Criterion, ?>> createCustomFilterBuilderMap(
			BCcDataId aTransactionId) {
		Map<String, BCiFilterFieldBuilder<Criterion, ?>> filterFieldBuilderMap = new HashMap<>();

		filterFieldBuilderMap.put(
				BCcgTOMetadata.CONTACT_CONTACT_ITEM_OTO.TRAFFIC_LIGHT,
				new BCcContactTrafficLightFilterFieldBuilder(contactForGridEntityAlias));

		return filterFieldBuilderMap;
	}

	private static final class BCcContactTrafficLightFilterFieldBuilder implements BCiFilterFieldBuilder<Criterion, BCnContactTrafficLight> {

		private final String contactForGridEntityAlias;

		/**
		 * @param aContactForGridEntityAlias entity alias
		 */
		BCcContactTrafficLightFilterFieldBuilder(String aContactForGridEntityAlias) {
			contactForGridEntityAlias = aContactForGridEntityAlias;
		}

		@Override
		public Criterion buildFieldCondition(
				String aFieldName,
				BCnComparisonOperator aComparisonOperator,
				BCcSingleRightValue<BCnContactTrafficLight> aRightValue,
				boolean aIsNegation,
				boolean aIsCaseInsensitive) {

			Criterion result = null;
			if (BCnContactTrafficLight.PLANNED.equals(aRightValue.getValue())) {
				if (BCnComparisonOperator.EQUALS.equals(aComparisonOperator)) {
					result = Restrictions.not(Restrictions.eq(resolvePropertyName(
							contactForGridEntityAlias,
							BCcgEntityMetadata.CONTACT_FOR_GRID_EO.TRAFFIC_LIGHT), BCnContactTrafficLight.CLOSED));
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
