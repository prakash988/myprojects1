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
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarBonusApplicationForGridEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;

/**
 * <p>
 * Title: {@link BCcCarBonusApplicationCriteriaBuilder}
 * </p>
 * <p>
 * Description: Car bonus application criteria builder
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
public class BCcCarBonusApplicationCriteriaBuilder extends BCcAbstractCarBonusApplicationCriteriaBuilder {

	private String carBonusApplicationForGridEntityAlias = null;

	/**
	 * @param aMandantId Identifier of the mandant
	 * @param aCustomerId Identifier of the customer
	 * @param aDealerIds Array of dealer identifiers (connected to the customers)
	 * @param aIsDealerBroker the filter for the "dealer broker" flag
	 * @param aExcludedCustomerIds Array of excluded customer identifiers
	 * @param aCustomerDealerConditions Array of customer dealer conditions
	 * @param aCreatedByDealerIds Array of dealers (that created the car bonus application)
	 */
	public BCcCarBonusApplicationCriteriaBuilder(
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

		carBonusApplicationForGridEntityAlias = resolveEntityAlias("cbafg", aCriteriaBuilderAlias);
	}

	/**
	 * Getter for property 'carBonusApplicationForGridEntityAlias'.
	 *
	 * @return Value for property 'carBonusApplicationForGridEntityAlias'.
	 */
	public String getCarBonusApplicationForGridEntityAlias() {
		return carBonusApplicationForGridEntityAlias;
	}

	@Override
	protected BCcDetachedCriteria createCriteria(BCcDataId aTransactionId) {
		BCcDetachedCriteria criteria = BCcDetachedCriteria.forClass(
				BCcCarBonusApplicationForGridEO.class,
				carBonusApplicationForGridEntityAlias);

		appendCarBonusApplicationConditions(criteria);

		return criteria;
	}

	@Override
	protected String getCarBonusApplicationMandantFieldName() {
		return resolvePropertyName(carBonusApplicationForGridEntityAlias, BCcgEntityMetadata.CAR_BONUS_APPLICATION_FOR_GRID_EO.MANDANT);
	}

	@Override
	protected String getCarBonusApplicationCustomerFieldName() {
		return resolvePropertyName(carBonusApplicationForGridEntityAlias, BCcgEntityMetadata.CAR_BONUS_APPLICATION_FOR_GRID_EO.CUSTOMER);
	}

	@Override
	protected String getCarBonusApplicationCustomerIdFieldName() {
		return resolvePropertyName(carBonusApplicationForGridEntityAlias, BCcgEntityMetadata.CAR_BONUS_APPLICATION_FOR_GRID_EO.CUSTOMER_ID);
	}

	@Override
	protected String getCarBonusApplicationDealerIdFieldName() {
		return resolvePropertyName(carBonusApplicationForGridEntityAlias, BCcgEntityMetadata.CAR_BONUS_APPLICATION_FOR_GRID_EO.DEALER_ID);
	}

	@Override
	protected void addSingleItemCriterion(
			BCcDetachedCriteria aCriteria, BCcDataId aItemId) {
		aCriteria.add(Restrictions.eq(resolvePropertyName(
				carBonusApplicationForGridEntityAlias,
				BCcgEntityMetadata.CAR_BONUS_APPLICATION_FOR_GRID_EO.CAR_BONUS_APPLICATION_ID), aItemId));
	}

	@Override
	protected ProjectionList buildProjectionList() {
		ProjectionList projectionList = Projections.projectionList();
		projectionList.add(
				Projections.property(resolvePropertyName(
						carBonusApplicationForGridEntityAlias,
						BCcgEntityMetadata.CAR_BONUS_APPLICATION_FOR_GRID_EO.CAR_BONUS_APPLICATION_ID)),
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ITEM_OTO.CAR_BONUS_APPLICATION_ID);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carBonusApplicationForGridEntityAlias,
						BCcgEntityMetadata.CAR_BONUS_APPLICATION_FOR_GRID_EO.CUSTOMER_ID)),
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ITEM_OTO.CUSTOMER_ID);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carBonusApplicationForGridEntityAlias,
						BCcgEntityMetadata.CAR_BONUS_APPLICATION_FOR_GRID_EO.BUSINESS_CUSTOMER_NUMBER)),
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ITEM_OTO.BUSINESS_CUSTOMER_NUMBER);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carBonusApplicationForGridEntityAlias,
						BCcgEntityMetadata.CAR_BONUS_APPLICATION_FOR_GRID_EO.CUSTOMER_NAME)),
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ITEM_OTO.CUSTOMER_NAME);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carBonusApplicationForGridEntityAlias,
						BCcgEntityMetadata.CAR_BONUS_APPLICATION_FOR_GRID_EO.RESPONSIBLE_SALES_AREA_KAM_USER_NAME)),
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ITEM_OTO.RESPONSIBLE_SALES_AREA_KAM_USER_NAME);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carBonusApplicationForGridEntityAlias,
						BCcgEntityMetadata.CAR_BONUS_APPLICATION_FOR_GRID_EO.RESPONSIBLE_SALES_AREA_B2B_USER_NAME)),
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ITEM_OTO.RESPONSIBLE_SALES_AREA_B2B_USER_NAME);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carBonusApplicationForGridEntityAlias,
						BCcgEntityMetadata.CAR_BONUS_APPLICATION_FOR_GRID_EO.TOTAL_VEHICLE_COUNT)),
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ITEM_OTO.TOTAL_VEHICLE_COUNT);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carBonusApplicationForGridEntityAlias,
						BCcgEntityMetadata.CAR_BONUS_APPLICATION_FOR_GRID_EO.ESTIMATED_TOTAL_VEHICLE_COUNT)),
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ITEM_OTO.ESTIMATED_TOTAL_VEHICLE_COUNT);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carBonusApplicationForGridEntityAlias,
						BCcgEntityMetadata.CAR_BONUS_APPLICATION_FOR_GRID_EO.DEALER_NUMBER)),
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ITEM_OTO.DEALER_NUMBER);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carBonusApplicationForGridEntityAlias,
						BCcgEntityMetadata.CAR_BONUS_APPLICATION_FOR_GRID_EO.DEALER_NAME)),
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ITEM_OTO.DEALER_NAME);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carBonusApplicationForGridEntityAlias,
						BCcgEntityMetadata.CAR_BONUS_APPLICATION_FOR_GRID_EO.APPLICATION_NUMBER)),
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ITEM_OTO.APPLICATION_NUMBER);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carBonusApplicationForGridEntityAlias,
						BCcgEntityMetadata.CAR_BONUS_APPLICATION_FOR_GRID_EO.APPLICATION_STATE)),
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ITEM_OTO.APPLICATION_STATE);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carBonusApplicationForGridEntityAlias,
						BCcgEntityMetadata.CAR_BONUS_APPLICATION_FOR_GRID_EO.APPLICATION_STATE_CHANGED_BY_USER_NAME)),
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ITEM_OTO.APPLICATION_STATE_CHANGED_BY_USER_NAME);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carBonusApplicationForGridEntityAlias,
						BCcgEntityMetadata.CAR_BONUS_APPLICATION_FOR_GRID_EO.APPLICATION_STATE_CHANGED_AT)),
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ITEM_OTO.APPLICATION_STATE_CHANGED_AT);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carBonusApplicationForGridEntityAlias,
						BCcgEntityMetadata.CAR_BONUS_APPLICATION_FOR_GRID_EO.APPLICATION_FAULTS)),
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ITEM_OTO.APPLICATION_FAULTS);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carBonusApplicationForGridEntityAlias,
						BCcgEntityMetadata.CAR_BONUS_APPLICATION_FOR_GRID_EO.IS_CHARGED_BACK)),
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ITEM_OTO.CHARGED_BACK);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carBonusApplicationForGridEntityAlias,
						BCcgEntityMetadata.CAR_BONUS_APPLICATION_FOR_GRID_EO.APPLICATION_EXPORTED_AT)),
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ITEM_OTO.APPLICATION_EXPORTED_AT);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carBonusApplicationForGridEntityAlias,
						BCcgEntityMetadata.CAR_BONUS_APPLICATION_FOR_GRID_EO.APPLICATION_CREATED_AT)),
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ITEM_OTO.APPLICATION_CREATED_AT);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carBonusApplicationForGridEntityAlias,
						BCcgEntityMetadata.CAR_BONUS_APPLICATION_FOR_GRID_EO.APPLICATION_CREATED_BY_USER_NAME)),
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ITEM_OTO.APPLICATION_CREATED_BY_USER_NAME);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carBonusApplicationForGridEntityAlias,
						BCcgEntityMetadata.CAR_BONUS_APPLICATION_FOR_GRID_EO.CUSTOMER_CONTRACT_TYPE_NAME)),
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ITEM_OTO.CUSTOMER_CONTRACT_TYPE_NAME);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carBonusApplicationForGridEntityAlias,
						BCcgEntityMetadata.CAR_BONUS_APPLICATION_FOR_GRID_EO.SALES_CONTRACT_DATE)),
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ITEM_OTO.SALES_CONTRACT_DATE);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carBonusApplicationForGridEntityAlias,
						BCcgEntityMetadata.CAR_BONUS_APPLICATION_FOR_GRID_EO.CURRENT_SALES_CONTRACT_DATE)),
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ITEM_OTO.CURRENT_SALES_CONTRACT_DATE);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carBonusApplicationForGridEntityAlias,
						BCcgEntityMetadata.CAR_BONUS_APPLICATION_FOR_GRID_EO.ORDER_NUMBER)),
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ITEM_OTO.ORDER_NUMBER);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carBonusApplicationForGridEntityAlias,
						BCcgEntityMetadata.CAR_BONUS_APPLICATION_FOR_GRID_EO.CAR_MODEL_NAME)),
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ITEM_OTO.CAR_MODEL_NAME);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carBonusApplicationForGridEntityAlias,
						BCcgEntityMetadata.CAR_BONUS_APPLICATION_FOR_GRID_EO.DISCOUNT)),
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ITEM_OTO.DISCOUNT);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carBonusApplicationForGridEntityAlias,
						BCcgEntityMetadata.CAR_BONUS_APPLICATION_FOR_GRID_EO.BONUS)),
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ITEM_OTO.BONUS);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carBonusApplicationForGridEntityAlias,
						BCcgEntityMetadata.CAR_BONUS_APPLICATION_FOR_GRID_EO.EMPLOYEE_CERTIFICATE_NUMBER)),
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ITEM_OTO.EMPLOYEE_CERTIFICATE_NUMBER);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carBonusApplicationForGridEntityAlias,
						BCcgEntityMetadata.CAR_BONUS_APPLICATION_FOR_GRID_EO.BANK_PRODUCT_NUMBER)),
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ITEM_OTO.BANK_PRODUCT_NUMBER);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carBonusApplicationForGridEntityAlias,
						BCcgEntityMetadata.CAR_BONUS_APPLICATION_FOR_GRID_EO.FINANCING_PROVIDER_NAME)),
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ITEM_OTO.FINANCING_PROVIDER_NAME);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carBonusApplicationForGridEntityAlias,
						BCcgEntityMetadata.CAR_BONUS_APPLICATION_FOR_GRID_EO.EXTERNAL_VIN)),
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ITEM_OTO.EXTERNAL_VIN);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carBonusApplicationForGridEntityAlias,
						BCcgEntityMetadata.CAR_BONUS_APPLICATION_FOR_GRID_EO.EXTERNAL_CAR_LICENCE_PLATE)),
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ITEM_OTO.EXTERNAL_LICENCE_PLATE);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carBonusApplicationForGridEntityAlias,
						BCcgEntityMetadata.CAR_BONUS_APPLICATION_FOR_GRID_EO.EXTERNAL_SALES_CONTRACT_DATE)),
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ITEM_OTO.EXTERNAL_SALES_CONTRACT_DATE);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carBonusApplicationForGridEntityAlias,
						BCcgEntityMetadata.CAR_BONUS_APPLICATION_FOR_GRID_EO.EXTERNAL_SALES_CONTRACT_NUMBER)),
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ITEM_OTO.EXTERNAL_SALES_CONTRACT_NUMBER);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carBonusApplicationForGridEntityAlias,
						BCcgEntityMetadata.CAR_BONUS_APPLICATION_FOR_GRID_EO.EXTERNAL_REGISTRATION_DATE)),
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ITEM_OTO.EXTERNAL_REGISTRATION_DATE);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carBonusApplicationForGridEntityAlias,
						BCcgEntityMetadata.CAR_BONUS_APPLICATION_FOR_GRID_EO.EXTERNAL_CUSTOMER_NAME)),
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ITEM_OTO.EXTERNAL_CUSTOMER_NAME);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carBonusApplicationForGridEntityAlias,
						BCcgEntityMetadata.CAR_BONUS_APPLICATION_FOR_GRID_EO.EXTERNAL_CAR_LINE_NAME)),
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ITEM_OTO.EXTERNAL_CAR_LINE_NAME);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carBonusApplicationForGridEntityAlias,
						BCcgEntityMetadata.CAR_BONUS_APPLICATION_FOR_GRID_EO.EXTERNAL_CAR_VERSION)),
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ITEM_OTO.EXTERNAL_CAR_VERSION);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carBonusApplicationForGridEntityAlias,
						BCcgEntityMetadata.CAR_BONUS_APPLICATION_FOR_GRID_EO.EXTERNAL_CAR_FUEL_CODE)),
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ITEM_OTO.EXTERNAL_CAR_FUEL_CODE);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carBonusApplicationForGridEntityAlias,
						BCcgEntityMetadata.CAR_BONUS_APPLICATION_FOR_GRID_EO.EXTERNAL_CUSTOMER_CONTRACT_USAGE_TYPE)),
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ITEM_OTO.EXTERNAL_CUSTOMER_CONTRACT_USAGE_TYPE);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carBonusApplicationForGridEntityAlias,
						BCcgEntityMetadata.CAR_BONUS_APPLICATION_FOR_GRID_EO.AMOUNT)),
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ITEM_OTO.AMOUNT);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carBonusApplicationForGridEntityAlias,
						BCcgEntityMetadata.CAR_BONUS_APPLICATION_FOR_GRID_EO.PAYMENT_NUMBER)),
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ITEM_OTO.PAYMENT_NUMBER);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carBonusApplicationForGridEntityAlias,
						BCcgEntityMetadata.CAR_BONUS_APPLICATION_FOR_GRID_EO.PAYMENT_DATE)),
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ITEM_OTO.PAYMENT_DATE);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carBonusApplicationForGridEntityAlias,
						BCcgEntityMetadata.CAR_BONUS_APPLICATION_FOR_GRID_EO.IS_MORE_PAYMENTS)),
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ITEM_OTO.MORE_PAYMENTS);

		return projectionList;
	}

	@Override
	protected void addDefaultOrder(BCcDetachedCriteria aCriteria) {
		aCriteria.addOrder(Order.asc(resolvePropertyName(
				carBonusApplicationForGridEntityAlias,
				BCcgEntityMetadata.CAR_BONUS_APPLICATION_FOR_GRID_EO.CAR_BONUS_APPLICATION_ID)), true);
	}

	@Override
	protected Map<String, BCiFilterFieldBuilder<Criterion, ?>> createCustomFilterBuilderMap(BCcDataId aTransactionId) {
		Map<String, BCiFilterFieldBuilder<Criterion, ?>> filterFieldBuilderMap = new HashMap<>();

		filterFieldBuilderMap.put(
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ITEM_OTO.PAYMENT_NUMBER,
				new BCcPaymentFieldBuilder<String>(
						resolvePropertyName(
								carBonusApplicationForGridEntityAlias,
								BCcgEntityMetadata.CAR_BONUS_APPLICATION_FOR_GRID_EO.CAR_BONUS_APPLICATION_ID),
						BCcgEntityMetadata.CAR_BONUS_APPLICATION_PAYMENT_EO.PAYMENT_NUMBER,
						BCnCarBonusApplicationPaymentType.CUSTOMER_CONTRACT)
		);
		filterFieldBuilderMap.put(
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ITEM_OTO.PAYMENT_DATE,
				new BCcPaymentFieldBuilder<Date>(
						resolvePropertyName(
								carBonusApplicationForGridEntityAlias,
								BCcgEntityMetadata.CAR_BONUS_APPLICATION_FOR_GRID_EO.CAR_BONUS_APPLICATION_ID),
						BCcgEntityMetadata.CAR_BONUS_APPLICATION_PAYMENT_EO.PAYMENT_DATE,
						BCnCarBonusApplicationPaymentType.CUSTOMER_CONTRACT));

		return filterFieldBuilderMap;
	}

}