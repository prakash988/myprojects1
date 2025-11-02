package com.bcpraha.prj.psafs.dal.dao.car;

import static com.bcpraha.common.hibernate.criterion.BCsCriteriaUtils.resolvePropertyName;

import org.hibernate.criterion.Criterion;
import org.hibernate.criterion.DetachedCriteria;
import org.hibernate.criterion.Projections;
import org.hibernate.criterion.Restrictions;
import org.hibernate.criterion.Subqueries;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.criterion.BCcAbstractCriteriaBuilder;
import com.bcpraha.common.hibernate.criterion.BCcDetachedCriteria;
import com.bcpraha.common.hibernate.criterion.BCsRestrictions;
import com.bcpraha.common.hibernate.filter.builder.BCsFilterDAOHelper;
import com.bcpraha.common.util.filter.BCcFilterBinaryCondition;
import com.bcpraha.common.util.filter.BCcSingleLeftFieldValue;
import com.bcpraha.common.util.filter.BCcSingleRightValue;
import com.bcpraha.common.util.filter.BCnComparisonOperator;
import com.bcpraha.common.util.filter.builder.BCiFilterFieldBuilder;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarBonusApplicationPaymentType;
import com.bcpraha.prj.psafs.bl.common.customer.BCiCustomerDealerCondition;
import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoUtils;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarBonusApplicationPaymentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;

/**
 * <p>
 * Title: {@link BCcAbstractCarBonusApplicationCriteriaBuilder}
 * </p>
 * <p>
 * Description: Car bonus application aCriteria builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 03.01.2018 12:29
 */
public abstract class BCcAbstractCarBonusApplicationCriteriaBuilder extends BCcAbstractCriteriaBuilder<BCcDetachedCriteria> {

	private final BCcDataId mandantId;
	private final BCcDataId customerId;
	private final BCcDataId[] dealerIds;
	private final Boolean isDealerBroker;
	private final BCcDataId[] excludedCustomerIds;
	private final BCiCustomerDealerCondition[] customerDealerConditions;
	private final BCcDataId[] createdByDealerIds;

	/**
	 * @param aMandantId Identifier of the mandant
	 * @param aCustomerId Identifier of the customer
	 * @param aDealerIds Array of dealer identifiers (connected to the customers)
	 * @param aIsDealerBroker the filter for the "dealer broker" flag
	 * @param aExcludedCustomerIds Array of excluded customer identifiers
	 * @param aCustomerDealerConditions Array of customer dealer conditions
	 * @param aCreatedByDealerIds Array of dealers (that created the car bonus application)
	 */
	public BCcAbstractCarBonusApplicationCriteriaBuilder(
			BCcDataId aMandantId,
			BCcDataId aCustomerId,
			BCcDataId[] aDealerIds,
			Boolean aIsDealerBroker,
			BCcDataId[] aExcludedCustomerIds,
			BCiCustomerDealerCondition[] aCustomerDealerConditions,
			BCcDataId[] aCreatedByDealerIds) {

		mandantId = aMandantId;
		customerId = aCustomerId;
		dealerIds = aDealerIds;
		isDealerBroker = aIsDealerBroker;
		excludedCustomerIds = aExcludedCustomerIds;
		customerDealerConditions = aCustomerDealerConditions;
		createdByDealerIds = aCreatedByDealerIds;
	}

	/**
	 * Appends general conditions
	 *
	 * @param aCriteria the criteria
	 */
	protected void appendCarBonusApplicationConditions(BCcDetachedCriteria aCriteria) {
		aCriteria.createAlias(getCarBonusApplicationCustomerFieldName(), "c");
		aCriteria.createAlias(resolvePropertyName("c", BCcgEntityMetadata.CUSTOMER_EO.DEALER), "cd");

		if (mandantId != null) {
			aCriteria.add(Restrictions.eq(
					resolvePropertyName(getCarBonusApplicationMandantFieldName(), BCcgEntityMetadata.MANDANT_EO.MANDANT_ID),
					mandantId));
		}
		if (customerId != null) {
			aCriteria.add(Restrictions.eq(
					getCarBonusApplicationCustomerIdFieldName(),
					customerId));
		}
		if (dealerIds != null) {
			if (dealerIds.length == 0) {
				/* It leads always to FALSE */
				aCriteria.add(Restrictions.isNull(getCarBonusApplicationCustomerIdFieldName()));
			}
			else {
				aCriteria.add(BCsRestrictions.createInCriterion(resolvePropertyName("cd", BCcgEntityMetadata.DEALER_EO.DEALER_ID), dealerIds));
			}
		}
		if (isDealerBroker != null) {
			if (Boolean.TRUE.equals(isDealerBroker)) {
				aCriteria.add(Restrictions.isNotNull(resolvePropertyName("cd", BCcgEntityMetadata.DEALER_EO.BROKER_FOR_DEALER)));
			}
			else {
				aCriteria.add(Restrictions.isNull(resolvePropertyName("cd", BCcgEntityMetadata.DEALER_EO.BROKER_FOR_DEALER)));
			}
		}
		if (excludedCustomerIds != null) {
			aCriteria.add(Restrictions.or(
					Restrictions.isNull(getCarBonusApplicationCustomerIdFieldName()),
					Restrictions.not(BCsRestrictions.createInCriterion(
							getCarBonusApplicationCustomerIdFieldName(),
							excludedCustomerIds))));
		}
		if ((customerDealerConditions != null) && (customerDealerConditions.length > 0)) {
			Criterion customerDealerCriterion = BCsCommonDaoUtils.createCustomerDealerCriterion(
					customerDealerConditions,
					resolvePropertyName("cd", BCcgEntityMetadata.DEALER_EO.DEALER_ID),
					resolvePropertyName("c", BCcgEntityMetadata.CUSTOMER_EO.CUSTOMER_TYPE));
			if (customerDealerCriterion != null) {
				aCriteria.add(customerDealerCriterion);
			}
		}
		if (createdByDealerIds != null) {
			if (createdByDealerIds.length == 0) {
				/* It leads always to FALSE */
				aCriteria.add(Restrictions.isNull(getCarBonusApplicationCustomerIdFieldName()));
			}
			else {
				aCriteria.add(BCsRestrictions.createInCriterion(
						getCarBonusApplicationDealerIdFieldName(),
						createdByDealerIds));
			}
		}

	}

	/**
	 * @return the name of the mandant field connected to the car bonus application
	 */
	protected abstract String getCarBonusApplicationMandantFieldName();

	/**
	 * @return the name of the customer field connected to the car bonus application
	 */
	protected abstract String getCarBonusApplicationCustomerFieldName();

	/**
	 * @return the name of the customer identifier field connected to the car bonus application
	 */
	protected abstract String getCarBonusApplicationCustomerIdFieldName();

	/**
	 * @return the name of the dealer identifier field connected to the car bonus application
	 */
	protected abstract String getCarBonusApplicationDealerIdFieldName();

	protected static final class BCcPaymentFieldBuilder<T> implements BCiFilterFieldBuilder<Criterion, T> {

		private final String carBonusApplicationIdFieldName;
		private final String fieldName;
		private final BCnCarBonusApplicationPaymentType paymentType;

		/**
		 * @param aCarBonusApplicationIdFieldName entity alias
		 * @param aFieldName field name
		 * @param aPaymentType the payment type
		 */
		public BCcPaymentFieldBuilder(
				String aCarBonusApplicationIdFieldName,
				String aFieldName,
				BCnCarBonusApplicationPaymentType aPaymentType) {
			carBonusApplicationIdFieldName = aCarBonusApplicationIdFieldName;
			fieldName = aFieldName;
			paymentType = aPaymentType;
		}

		@Override
		public Criterion buildFieldCondition(
				String aFieldName,
				BCnComparisonOperator aComparisonOperator,
				BCcSingleRightValue<T> aRightValue,
				boolean aIsNegation,
				boolean aIsCaseInsensitive) {

			BCcSingleLeftFieldValue leftFieldValue = new BCcSingleLeftFieldValue();
			leftFieldValue.setFieldName(resolvePropertyName("cbap", fieldName));

			BCcFilterBinaryCondition<T> condition = new BCcFilterBinaryCondition<>();
			condition.setLeftFieldValue(leftFieldValue);
			condition.setComparisonOperator(aComparisonOperator);
			condition.setRightValue(aRightValue);
			condition.setNegation(false);
			condition.setCaseInsensitive(aIsCaseInsensitive);

			Criterion filterCriteria = BCsFilterDAOHelper.createFilterCriteria(condition, null, null);

			DetachedCriteria criteria = DetachedCriteria.forClass(BCcCarBonusApplicationPaymentEO.class, "cbap");
			criteria.setProjection(Projections.id());
			criteria.add(Restrictions.eq(
					resolvePropertyName("cbap", BCcgEntityMetadata.CAR_BONUS_APPLICATION_PAYMENT_EO.PAYMENT_TYPE),
					paymentType));
			criteria.add(Restrictions.eqProperty(
					resolvePropertyName(
							"cbap",
							BCcgEntityMetadata.CAR_BONUS_APPLICATION_PAYMENT_EO.CAR_BONUS_APPLICATION,
							BCcgEntityMetadata.CAR_BONUS_APPLICATION_EO.CAR_BONUS_APPLICATION_ID), carBonusApplicationIdFieldName));
			criteria.add(filterCriteria);

			Criterion result = Subqueries.exists(criteria);

			if (aIsNegation) {
				result = Restrictions.not(result);
			}

			return result;
		}
	}
}