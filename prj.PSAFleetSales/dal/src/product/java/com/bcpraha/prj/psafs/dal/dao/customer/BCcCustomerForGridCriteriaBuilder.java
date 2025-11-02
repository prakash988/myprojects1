package com.bcpraha.prj.psafs.dal.dao.customer;

import static com.bcpraha.common.hibernate.criterion.BCsCriteriaUtils.resolvePropertyName;

import org.hibernate.criterion.Order;
import org.hibernate.criterion.ProjectionList;
import org.hibernate.criterion.Projections;
import org.hibernate.criterion.Restrictions;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.criterion.BCcAbstractCriteriaBuilder;
import com.bcpraha.common.hibernate.criterion.BCcDetachedCriteria;
import com.bcpraha.prj.psafs.bl.common.customer.BCiCustomerDealerCondition;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerForGridEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;

/**
 * <p>
 * Title: {@link BCcCustomerForGridCriteriaBuilder}
 * </p>
 * <p>
 * Description: Customer criteria builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 21.11.2017 15:29
 */
public class BCcCustomerForGridCriteriaBuilder extends BCcAbstractCriteriaBuilder<BCcDetachedCriteria> {

	private final BCcDataId mandantId;
	private final BCcDataId[] dealerIds;
	private final Boolean isDealerBroker;
	private final BCcDataId[] excludedCustomerIds;
	private final BCiCustomerDealerCondition[] customerDealerConditions;
	private String customerForGridEntityAlias;

	/**
	 * @param aMandantId Identifier of the mandant
	 * @param aDealerIds Array of dealer identifiers
	 * @param aIsDealerBroker the filter for the "dealer broker" flag
	 * @param aExcludedCustomerIds Array of excluded customer identifiers
	 * @param aCustomerDealerConditions Array of customer dealer conditions
	 */
	public BCcCustomerForGridCriteriaBuilder(
			BCcDataId aMandantId,
			BCcDataId[] aDealerIds,
			Boolean aIsDealerBroker,
			BCcDataId[] aExcludedCustomerIds,
			BCiCustomerDealerCondition[] aCustomerDealerConditions) {
		mandantId = aMandantId;
		dealerIds = aDealerIds;
		isDealerBroker = aIsDealerBroker;
		excludedCustomerIds = aExcludedCustomerIds;
		customerDealerConditions = aCustomerDealerConditions;
	}

	@Override
	protected void initBuilder(String aCriteriaBuilderAlias) {
		super.initBuilder(aCriteriaBuilderAlias);

		customerForGridEntityAlias = resolveEntityAlias("ccb", aCriteriaBuilderAlias);
	}

	@Override
	protected BCcDetachedCriteria createCriteria(BCcDataId aTransactionId) {
		BCcDetachedCriteria criteria = BCcDetachedCriteria.forClass(BCcCustomerForGridEO.class, customerForGridEntityAlias);

		BCsCustomerDaoUtils.appendCustomerConditions(
				criteria,
				mandantId,
				dealerIds,
				isDealerBroker,
				excludedCustomerIds,
				customerDealerConditions,
				resolvePropertyName(
						customerForGridEntityAlias,
						BCcgEntityMetadata.CUSTOMER_FOR_GRID_EO.MANDANT,
						BCcgEntityMetadata.MANDANT_EO.MANDANT_ID),
				resolvePropertyName(
						customerForGridEntityAlias,
						BCcgEntityMetadata.CUSTOMER_FOR_GRID_EO.DEALER_ID),
				resolvePropertyName(
						customerForGridEntityAlias,
						BCcgEntityMetadata.CUSTOMER_FOR_GRID_EO.CUSTOMER_ID),
				resolvePropertyName(
						customerForGridEntityAlias,
						BCcgEntityMetadata.CUSTOMER_FOR_GRID_EO.CUSTOMER_TYPE),
				resolvePropertyName(
						customerForGridEntityAlias,
						BCcgEntityMetadata.CUSTOMER_FOR_GRID_EO.BROKER_FOR_DEALER_ID)
		);

		return criteria;
	}

	@Override
	protected void addSingleItemCriterion(BCcDetachedCriteria aDetachedCriteria, BCcDataId aBCcDataId) {
		aDetachedCriteria.add(Restrictions.eq(
				resolvePropertyName(customerForGridEntityAlias, BCcgEntityMetadata.CUSTOMER_FOR_GRID_EO.CUSTOMER_ID),
				aBCcDataId));
	}

	@Override
	protected ProjectionList buildProjectionList() {
		ProjectionList projectionList = Projections.projectionList();
		projectionList.add(
				Projections.property(resolvePropertyName(customerForGridEntityAlias, BCcgEntityMetadata.CUSTOMER_FOR_GRID_EO.CUSTOMER_ID)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.CUSTOMER_ID);
		projectionList.add(
				Projections.property(resolvePropertyName(
						customerForGridEntityAlias,
						BCcgEntityMetadata.CUSTOMER_FOR_GRID_EO.BUSINESS_CUSTOMER_NUMBER)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.BUSINESS_CUSTOMER_NUMBER);
		projectionList.add(
				Projections.property(resolvePropertyName(
						customerForGridEntityAlias,
						BCcgEntityMetadata.CUSTOMER_FOR_GRID_EO.CUSTOMER_NATIONAL_IDENT)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.CUSTOMER_NATIONAL_IDENT);
		projectionList.add(
				Projections.property(resolvePropertyName(customerForGridEntityAlias, BCcgEntityMetadata.CUSTOMER_FOR_GRID_EO.CUSTOMER_NAME)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.CUSTOMER_NAME);
		projectionList.add(
				Projections.property(resolvePropertyName(customerForGridEntityAlias, BCcgEntityMetadata.CUSTOMER_FOR_GRID_EO.STREET)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.STREET);
		projectionList.add(
				Projections.property(resolvePropertyName(customerForGridEntityAlias, BCcgEntityMetadata.CUSTOMER_FOR_GRID_EO.STREET_NUMBER)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.STREET_NUMBER);
		projectionList.add(
				Projections.property(resolvePropertyName(customerForGridEntityAlias, BCcgEntityMetadata.CUSTOMER_FOR_GRID_EO.CITY)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.CITY);
		projectionList.add(
				Projections.property(resolvePropertyName(customerForGridEntityAlias, BCcgEntityMetadata.CUSTOMER_FOR_GRID_EO.ZIP)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.ZIP);
		projectionList.add(
				Projections.property(resolvePropertyName(customerForGridEntityAlias, BCcgEntityMetadata.CUSTOMER_FOR_GRID_EO.CUSTOMER_BROKER_IDENT)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.CUSTOMER_BROKER_IDENT);
		projectionList.add(
				Projections.property(resolvePropertyName(customerForGridEntityAlias, BCcgEntityMetadata.CUSTOMER_FOR_GRID_EO.DEALER_ID)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.DEALER_ID);
		projectionList.add(
				Projections.property(resolvePropertyName(customerForGridEntityAlias, BCcgEntityMetadata.CUSTOMER_FOR_GRID_EO.DEALER_NUMBER)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.DEALER_NUMBER);
		projectionList.add(
				Projections.property(resolvePropertyName(customerForGridEntityAlias, BCcgEntityMetadata.CUSTOMER_FOR_GRID_EO.DEALER_NAME)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.DEALER_NAME);
		projectionList.add(
				Projections.property(resolvePropertyName(customerForGridEntityAlias, BCcgEntityMetadata.CUSTOMER_FOR_GRID_EO.IS_LOCAL_DEALER)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.IS_LOCAL_DEALER);
		projectionList.add(
				Projections.property(resolvePropertyName(
						customerForGridEntityAlias,
						BCcgEntityMetadata.CUSTOMER_FOR_GRID_EO.RESPONSIBLE_DEALER_PERSON_NAME)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.RESPONSIBLE_DEALER_PERSON_NAME);
		projectionList.add(
				Projections.property(resolvePropertyName(
						customerForGridEntityAlias,
						BCcgEntityMetadata.CUSTOMER_FOR_GRID_EO.RESPONSIBLE_SALES_AREA_KAM_USER_NAME)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.RESPONSIBLE_SALES_AREA_KAM_USER_NAME);
		projectionList.add(
				Projections.property(resolvePropertyName(
						customerForGridEntityAlias,
						BCcgEntityMetadata.CUSTOMER_FOR_GRID_EO.RESPONSIBLE_SALES_AREA_B2B_USER_NAME)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.RESPONSIBLE_SALES_AREA_B2B_USER_NAME);
		projectionList.add(
				Projections.property(resolvePropertyName(customerForGridEntityAlias, BCcgEntityMetadata.CUSTOMER_FOR_GRID_EO.KAM_SALES_AREA_NAME)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.KAM_SALES_AREA_NAME);
		projectionList.add(
				Projections.property(resolvePropertyName(customerForGridEntityAlias, BCcgEntityMetadata.CUSTOMER_FOR_GRID_EO.SALES_AREA_NAME)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.SALES_AREA_NAME);
		projectionList.add(
				Projections.property(resolvePropertyName(customerForGridEntityAlias, BCcgEntityMetadata.CUSTOMER_FOR_GRID_EO.CUSTOMER_TYPE)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.CUSTOMER_TYPE);
		projectionList.add(
				Projections.property(resolvePropertyName(
						customerForGridEntityAlias,
						BCcgEntityMetadata.CUSTOMER_FOR_GRID_EO.IS_DIRECT_CUSTOMER_CARE)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.IS_DIRECT_CUSTOMER_CARE);
		projectionList.add(
				Projections.property(resolvePropertyName(
						customerForGridEntityAlias,
						BCcgEntityMetadata.CUSTOMER_FOR_GRID_EO.CUSTOMER_CLASSIFICATION_NAME)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.CUSTOMER_CLASSIFICATION_NAME);
		projectionList.add(
				Projections.property(resolvePropertyName(
						customerForGridEntityAlias,
						BCcgEntityMetadata.CUSTOMER_FOR_GRID_EO.CUSTOMER_RELATION_TYPE)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.CUSTOMER_RELATION_TYPE);
		projectionList.add(
				Projections.property(resolvePropertyName(
						customerForGridEntityAlias,
						BCcgEntityMetadata.CUSTOMER_FOR_GRID_EO.VEHICLE_ANNUAL_DEMAND)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.VEHICLE_ANNUAL_DEMAND);
		projectionList.add(
				Projections.property(resolvePropertyName(
						customerForGridEntityAlias,
						BCcgEntityMetadata.CUSTOMER_FOR_GRID_EO.VEHICLE_ANNUAL_DEMAND_FOR_MANDANT)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.VEHICLE_ANNUAL_DEMAND_FOR_MANDANT);
		projectionList.add(
				Projections.property(resolvePropertyName(
						customerForGridEntityAlias,
						BCcgEntityMetadata.CUSTOMER_FOR_GRID_EO.VEHICLE_COUNT)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.VEHICLE_COUNT);
		projectionList.add(
				Projections.property(resolvePropertyName(customerForGridEntityAlias, BCcgEntityMetadata.CUSTOMER_FOR_GRID_EO.CONTRACT_TYPE_NAME)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.CONTRACT_TYPE_NAME);
		projectionList.add(
				Projections.property(resolvePropertyName(customerForGridEntityAlias, BCcgEntityMetadata.CUSTOMER_FOR_GRID_EO.CONTRACT_STATE)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.CONTRACT_STATE);
		projectionList.add(
				Projections.property(resolvePropertyName(customerForGridEntityAlias, BCcgEntityMetadata.CUSTOMER_FOR_GRID_EO.CONTRACT_VALID_UNTIL)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.CONTRACT_VALID_UNTIL);

		return projectionList;
	}

	@Override
	protected void addDefaultOrder(BCcDetachedCriteria aDetachedCriteria) {
		aDetachedCriteria.addOrder(Order.asc(resolvePropertyName(
				customerForGridEntityAlias,
				BCcgEntityMetadata.CUSTOMER_FOR_GRID_EO.CUSTOMER_NAME)), true);
		aDetachedCriteria.addOrder(Order.asc(resolvePropertyName(
				customerForGridEntityAlias,
				BCcgEntityMetadata.CUSTOMER_FOR_GRID_EO.CUSTOMER_ID)), true);
	}
}
