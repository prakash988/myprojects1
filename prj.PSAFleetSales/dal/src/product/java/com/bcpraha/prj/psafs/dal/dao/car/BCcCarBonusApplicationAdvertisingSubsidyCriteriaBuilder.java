package com.bcpraha.prj.psafs.dal.dao.car;

import static com.bcpraha.common.hibernate.criterion.BCsCriteriaUtils.resolvePropertyName;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import org.hibernate.criterion.Criterion;
import org.hibernate.criterion.Order;
import org.hibernate.criterion.ProjectionList;
import org.hibernate.criterion.Projections;
import org.hibernate.criterion.Restrictions;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.criterion.BCcDetachedCriteria;
import com.bcpraha.common.util.filter.builder.BCiFilterFieldBuilder;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarBonusApplicationPaymentType;
import com.bcpraha.prj.psafs.bl.common.customer.BCiCustomerDealerCondition;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarBonusApplicationAdvertisingSubsidyForGridEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;

/**
 * <p>
 * Title: {@link BCcCarBonusApplicationAdvertisingSubsidyCriteriaBuilder}
 * </p>
 * <p>
 * Description: Car bonus application criteria builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 3/29/2019 3:07 PM
 */
public class BCcCarBonusApplicationAdvertisingSubsidyCriteriaBuilder extends BCcAbstractCarBonusApplicationCriteriaBuilder {
	private String carBonusApplicationAdvertisingSubsidyForGridEntityAlias = null;

	/**
	 * @param aMandantId Identifier of the mandant
	 * @param aCustomerId Identifier of the customer
	 * @param aDealerIds Array of dealer identifiers (connected to the customers)
	 * @param aIsDealerBroker the filter for the "dealer broker" flag
	 * @param aExcludedCustomerIds Array of excluded customer identifiers
	 * @param aCustomerDealerConditions Array of customer dealer conditions
	 * @param aCreatedByDealerIds Array of dealers (that created the car bonus application)
	 */
	public BCcCarBonusApplicationAdvertisingSubsidyCriteriaBuilder(
			BCcDataId aMandantId,
			BCcDataId aCustomerId,
			BCcDataId[] aDealerIds,
			Boolean aIsDealerBroker,
			BCcDataId[] aExcludedCustomerIds,
			BCiCustomerDealerCondition[] aCustomerDealerConditions,
			BCcDataId[] aCreatedByDealerIds) {

		super(aMandantId, aCustomerId, aDealerIds, aIsDealerBroker, aExcludedCustomerIds, aCustomerDealerConditions, aCreatedByDealerIds);
	}

	@Override
	protected void initBuilder(String aCriteriaBuilderAlias) {
		super.initBuilder(aCriteriaBuilderAlias);

		carBonusApplicationAdvertisingSubsidyForGridEntityAlias = resolveEntityAlias("cbaasfg", aCriteriaBuilderAlias);
	}

	/**
	 * Getter for property 'carBonusApplicationAdvertisingSubsidyForGridEntityAlias'.
	 *
	 * @return Value for property 'carBonusApplicationAdvertisingSubsidyForGridEntityAlias'.
	 */
	public String getCarBonusApplicationAdvertisingSubsidyForGridEntityAlias() {
		return carBonusApplicationAdvertisingSubsidyForGridEntityAlias;
	}

	@Override
	protected BCcDetachedCriteria createCriteria(BCcDataId aTransactionId) {
		BCcDetachedCriteria criteria = BCcDetachedCriteria.forClass(
				BCcCarBonusApplicationAdvertisingSubsidyForGridEO.class,
				carBonusApplicationAdvertisingSubsidyForGridEntityAlias);

		appendCarBonusApplicationConditions(criteria);

		return criteria;
	}

	@Override
	protected String getCarBonusApplicationMandantFieldName() {
		return resolvePropertyName(
				carBonusApplicationAdvertisingSubsidyForGridEntityAlias,
				BCcgEntityMetadata.CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_FOR_GRID_EO.MANDANT);
	}

	@Override
	protected String getCarBonusApplicationCustomerFieldName() {
		return resolvePropertyName(
				carBonusApplicationAdvertisingSubsidyForGridEntityAlias,
				BCcgEntityMetadata.CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_FOR_GRID_EO.CUSTOMER);
	}

	@Override
	protected String getCarBonusApplicationCustomerIdFieldName() {
		return resolvePropertyName(
				carBonusApplicationAdvertisingSubsidyForGridEntityAlias,
				BCcgEntityMetadata.CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_FOR_GRID_EO.CUSTOMER_ID);
	}

	@Override
	protected String getCarBonusApplicationDealerIdFieldName() {
		return resolvePropertyName(
				carBonusApplicationAdvertisingSubsidyForGridEntityAlias,
				BCcgEntityMetadata.CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_FOR_GRID_EO.DEALER_ID);
	}

	@Override
	protected void addSingleItemCriterion(
			BCcDetachedCriteria aCriteria, BCcDataId aItemId) {
		aCriteria.add(Restrictions.eq(resolvePropertyName(
				carBonusApplicationAdvertisingSubsidyForGridEntityAlias,
				BCcgEntityMetadata.CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_FOR_GRID_EO.CAR_BONUS_APPLICATION_ID), aItemId));
	}

	@Override
	protected ProjectionList buildProjectionList() {
		ProjectionList projectionList = Projections.projectionList();
		projectionList.add(
				Projections.property(resolvePropertyName(
						carBonusApplicationAdvertisingSubsidyForGridEntityAlias,
						BCcgEntityMetadata.CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_FOR_GRID_EO.DEALER_NUMBER_FOR_CUSTOMER)),
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_ITEM_OTO.DEALER_NUMBER_FOR_CUSTOMER);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carBonusApplicationAdvertisingSubsidyForGridEntityAlias,
						BCcgEntityMetadata.CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_FOR_GRID_EO.APPLICATION_ADVERTISING_SUBSIDY_STATE)),
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_ITEM_OTO.APPLICATION_ADVERTISING_SUBSIDY_STATE);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carBonusApplicationAdvertisingSubsidyForGridEntityAlias,
						BCcgEntityMetadata.CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_FOR_GRID_EO.CAR_BONUS_APPLICATION_ID)),
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_ITEM_OTO.CAR_BONUS_APPLICATION_ID);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carBonusApplicationAdvertisingSubsidyForGridEntityAlias,
						BCcgEntityMetadata.CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_FOR_GRID_EO.CUSTOMER_ID)),
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_ITEM_OTO.CUSTOMER_ID);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carBonusApplicationAdvertisingSubsidyForGridEntityAlias,
						BCcgEntityMetadata.CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_FOR_GRID_EO.BUSINESS_CUSTOMER_NUMBER)),
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_ITEM_OTO.BUSINESS_CUSTOMER_NUMBER);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carBonusApplicationAdvertisingSubsidyForGridEntityAlias,
						BCcgEntityMetadata.CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_FOR_GRID_EO.CUSTOMER_NAME)),
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_ITEM_OTO.CUSTOMER_NAME);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carBonusApplicationAdvertisingSubsidyForGridEntityAlias,
						BCcgEntityMetadata.CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_FOR_GRID_EO.DEALER_NUMBER)),
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_ITEM_OTO.DEALER_NUMBER);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carBonusApplicationAdvertisingSubsidyForGridEntityAlias,
						BCcgEntityMetadata.CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_FOR_GRID_EO.DEALER_NAME)),
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_ITEM_OTO.DEALER_NAME);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carBonusApplicationAdvertisingSubsidyForGridEntityAlias,
						BCcgEntityMetadata.CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_FOR_GRID_EO.APPLICATION_NUMBER)),
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_ITEM_OTO.APPLICATION_NUMBER);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carBonusApplicationAdvertisingSubsidyForGridEntityAlias,
						BCcgEntityMetadata.CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_FOR_GRID_EO.APPLICATION_CREATED_AT)),
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_ITEM_OTO.APPLICATION_CREATED_AT);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carBonusApplicationAdvertisingSubsidyForGridEntityAlias,
						BCcgEntityMetadata.CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_FOR_GRID_EO.APPLICATION_CREATED_BY_USER_NAME)),
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_ITEM_OTO.APPLICATION_CREATED_BY_USER_NAME);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carBonusApplicationAdvertisingSubsidyForGridEntityAlias,
						BCcgEntityMetadata.CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_FOR_GRID_EO.CUSTOMER_CONTRACT_TYPE_NAME)),
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_ITEM_OTO.CUSTOMER_CONTRACT_TYPE_NAME);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carBonusApplicationAdvertisingSubsidyForGridEntityAlias,
						BCcgEntityMetadata.CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_FOR_GRID_EO.DISCOUNT)),
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_ITEM_OTO.DISCOUNT);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carBonusApplicationAdvertisingSubsidyForGridEntityAlias,
						BCcgEntityMetadata.CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_FOR_GRID_EO.BONUS)),
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_ITEM_OTO.BONUS);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carBonusApplicationAdvertisingSubsidyForGridEntityAlias,
						BCcgEntityMetadata.CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_FOR_GRID_EO.EXTERNAL_VIN)),
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_ITEM_OTO.EXTERNAL_VIN);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carBonusApplicationAdvertisingSubsidyForGridEntityAlias,
						BCcgEntityMetadata.CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_FOR_GRID_EO.EXTERNAL_CAR_LICENCE_PLATE)),
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_ITEM_OTO.EXTERNAL_LICENCE_PLATE);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carBonusApplicationAdvertisingSubsidyForGridEntityAlias,
						BCcgEntityMetadata.CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_FOR_GRID_EO.EXTERNAL_SALES_CONTRACT_DATE)),
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_ITEM_OTO.EXTERNAL_SALES_CONTRACT_DATE);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carBonusApplicationAdvertisingSubsidyForGridEntityAlias,
						BCcgEntityMetadata.CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_FOR_GRID_EO.EXTERNAL_SALES_CONTRACT_NUMBER)),
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_ITEM_OTO.EXTERNAL_SALES_CONTRACT_NUMBER);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carBonusApplicationAdvertisingSubsidyForGridEntityAlias,
						BCcgEntityMetadata.CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_FOR_GRID_EO.EXTERNAL_REGISTRATION_DATE)),
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_ITEM_OTO.EXTERNAL_REGISTRATION_DATE);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carBonusApplicationAdvertisingSubsidyForGridEntityAlias,
						BCcgEntityMetadata.CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_FOR_GRID_EO.EXTERNAL_CUSTOMER_NAME)),
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_ITEM_OTO.EXTERNAL_CUSTOMER_NAME);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carBonusApplicationAdvertisingSubsidyForGridEntityAlias,
						BCcgEntityMetadata.CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_FOR_GRID_EO.EXTERNAL_CAR_LINE_NAME)),
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_ITEM_OTO.EXTERNAL_CAR_LINE_NAME);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carBonusApplicationAdvertisingSubsidyForGridEntityAlias,
						BCcgEntityMetadata.CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_FOR_GRID_EO.AMOUNT)),
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_ITEM_OTO.AMOUNT);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carBonusApplicationAdvertisingSubsidyForGridEntityAlias,
						BCcgEntityMetadata.CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_FOR_GRID_EO.PAYMENT_NUMBER)),
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_ITEM_OTO.PAYMENT_NUMBER);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carBonusApplicationAdvertisingSubsidyForGridEntityAlias,
						BCcgEntityMetadata.CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_FOR_GRID_EO.PAYMENT_DATE)),
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_ITEM_OTO.PAYMENT_DATE);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carBonusApplicationAdvertisingSubsidyForGridEntityAlias,
						BCcgEntityMetadata.CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_FOR_GRID_EO.IS_MORE_PAYMENTS)),
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_ITEM_OTO.MORE_PAYMENTS);

		return projectionList;
	}

	@Override
	protected void addDefaultOrder(BCcDetachedCriteria aCriteria) {
		aCriteria.addOrder(Order.asc(resolvePropertyName(
				carBonusApplicationAdvertisingSubsidyForGridEntityAlias,
				BCcgEntityMetadata.CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_FOR_GRID_EO.CAR_BONUS_APPLICATION_ID)), true);
	}

	@Override
	protected Map<String, BCiFilterFieldBuilder<Criterion, ?>> createCustomFilterBuilderMap(BCcDataId aTransactionId) {
		Map<String, BCiFilterFieldBuilder<Criterion, ?>> filterFieldBuilderMap = new HashMap<>();

		filterFieldBuilderMap.put(
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_ITEM_OTO.PAYMENT_NUMBER,
				new BCcPaymentFieldBuilder<String>(
						resolvePropertyName(
								carBonusApplicationAdvertisingSubsidyForGridEntityAlias,
								BCcgEntityMetadata.CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_FOR_GRID_EO.CAR_BONUS_APPLICATION_ID),
						BCcgEntityMetadata.CAR_BONUS_APPLICATION_PAYMENT_EO.PAYMENT_NUMBER,
						BCnCarBonusApplicationPaymentType.ADVERTISING_SUBSIDY)
		);
		filterFieldBuilderMap.put(
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_ITEM_OTO.PAYMENT_DATE,
				new BCcPaymentFieldBuilder<Date>(
						resolvePropertyName(
								carBonusApplicationAdvertisingSubsidyForGridEntityAlias,
								BCcgEntityMetadata.CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_FOR_GRID_EO.CAR_BONUS_APPLICATION_ID),
						BCcgEntityMetadata.CAR_BONUS_APPLICATION_PAYMENT_EO.PAYMENT_DATE,
						BCnCarBonusApplicationPaymentType.ADVERTISING_SUBSIDY));

		return filterFieldBuilderMap;
	}
}
