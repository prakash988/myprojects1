package com.bcpraha.prj.psafs.dal.dao.customer;

import static com.bcpraha.common.hibernate.criterion.BCsCriteriaUtils.resolvePropertyName;

import java.util.Date;

import org.hibernate.criterion.Disjunction;
import org.hibernate.criterion.Order;
import org.hibernate.criterion.ProjectionList;
import org.hibernate.criterion.Projections;
import org.hibernate.criterion.Restrictions;
import org.hibernate.type.BooleanType;
import org.hibernate.type.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.criterion.BCcAbstractCriteriaBuilder;
import com.bcpraha.common.hibernate.criterion.BCcDetachedCriteria;
import com.bcpraha.common.hibernate.criterion.BCsRestrictions;
import com.bcpraha.prj.psafs.bl.common.customer.BCiCustomerDealerCondition;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerType;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerPerformanceForGridEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;

/**
 * <p>
 * Title: {@link BCcCustomerPerformanceForGridCriteriaBuilder}
 * </p>
 * <p>
 * Description: Customer performance for grid criteria builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 03.01.2018 15:52
 */
public class BCcCustomerPerformanceForGridCriteriaBuilder extends BCcAbstractCriteriaBuilder<BCcDetachedCriteria> {

	private final BCcDataId mandantId;
	private final BCcDataId[] dealerIds;
	private final Boolean isDealerBroker;
	private final BCcDataId[] excludedCustomerIds;
	private final BCiCustomerDealerCondition[] customerDealerConditions;
	private final BCnCustomerType[] customerTypes;
	private final Boolean customerClassificationExists;
	private final Date lastCustomerContractMinimalDate;

	private String customerPerformanceGridEntityAlias;

	/**
	 * @param aMandantId Identifier of the mandant
	 * @param aDealerIds Array of dealer identifiers
	 * @param aIsDealerBroker the filter for the "dealer broker" flag
	 * @param aExcludedCustomerIds Array of excluded customer identifiers
	 * @param aCustomerDealerConditions Array of customer dealer conditions
	 * @param aCustomerTypes the array of the customer types
	 * @param aCustomerClassificationExists the filter for the
	 * 		"null"/"not null customer classification" flag
	 * @param aLastCustomerContractMinimalDate last customer contract minimal date
	 */
	public BCcCustomerPerformanceForGridCriteriaBuilder(
			BCcDataId aMandantId,
			BCcDataId[] aDealerIds,
			Boolean aIsDealerBroker,
			BCcDataId[] aExcludedCustomerIds,
			BCiCustomerDealerCondition[] aCustomerDealerConditions,
			BCnCustomerType[] aCustomerTypes, Boolean aCustomerClassificationExists,
			Date aLastCustomerContractMinimalDate) {

		mandantId = aMandantId;
		dealerIds = aDealerIds;
		isDealerBroker = aIsDealerBroker;
		excludedCustomerIds = aExcludedCustomerIds;
		customerDealerConditions = aCustomerDealerConditions;
		customerTypes = aCustomerTypes;
		customerClassificationExists = aCustomerClassificationExists;
		lastCustomerContractMinimalDate = aLastCustomerContractMinimalDate;
	}

	@Override
	protected void initBuilder(String aCriteriaBuilderAlias) {
		super.initBuilder(aCriteriaBuilderAlias);
		customerPerformanceGridEntityAlias = resolveEntityAlias("cpg", customerPerformanceGridEntityAlias);
	}

	/**
	 * Getter for property 'customerPerformanceGridEntityAlias'.
	 *
	 * @return Value for property 'customerPerformanceGridEntityAlias'.
	 */
	public String getCustomerPerformanceGridEntityAlias() {
		return customerPerformanceGridEntityAlias;
	}

	@Override
	protected BCcDetachedCriteria createCriteria(BCcDataId aTransactionId) {

		BCcDetachedCriteria criteria = BCcDetachedCriteria.forClass(BCcCustomerPerformanceForGridEO.class, customerPerformanceGridEntityAlias);

		BCsCustomerDaoUtils.appendCustomerConditions(
				criteria,
				mandantId,
				dealerIds,
				isDealerBroker,
				excludedCustomerIds,
				customerDealerConditions,
				resolvePropertyName(
						customerPerformanceGridEntityAlias,
						BCcgEntityMetadata.CUSTOMER_PERFORMANCE_FOR_GRID_EO.MANDANT,
						BCcgEntityMetadata.MANDANT_EO.MANDANT_ID),
				resolvePropertyName(
						customerPerformanceGridEntityAlias,
						BCcgEntityMetadata.CUSTOMER_PERFORMANCE_FOR_GRID_EO.DEALER_ID),
				resolvePropertyName(
						customerPerformanceGridEntityAlias,
						BCcgEntityMetadata.CUSTOMER_PERFORMANCE_FOR_GRID_EO.CUSTOMER_ID),
				resolvePropertyName(
						customerPerformanceGridEntityAlias,
						BCcgEntityMetadata.CUSTOMER_PERFORMANCE_FOR_GRID_EO.CUSTOMER_TYPE),
				resolvePropertyName(
						customerPerformanceGridEntityAlias,
						BCcgEntityMetadata.CUSTOMER_PERFORMANCE_FOR_GRID_EO.BROKER_FOR_DEALER_ID)
		);

		if ((customerTypes != null) && (customerTypes.length > 0)) {
			criteria.add(BCsRestrictions.createInCriterion(
					resolvePropertyName(customerPerformanceGridEntityAlias, BCcgEntityMetadata.CUSTOMER_PERFORMANCE_FOR_GRID_EO.CUSTOMER_TYPE),
					customerTypes));
		}
		if (customerClassificationExists != null) {
			if (customerClassificationExists) {
				criteria.add(Restrictions.isNotNull(resolvePropertyName(
						customerPerformanceGridEntityAlias,
						BCcgEntityMetadata.CUSTOMER_PERFORMANCE_FOR_GRID_EO.CUSTOMER_CLASSIFICATION_NAME)));
			}
			else {
				criteria.add(Restrictions.isNull(resolvePropertyName(
						customerPerformanceGridEntityAlias,
						BCcgEntityMetadata.CUSTOMER_PERFORMANCE_FOR_GRID_EO.CUSTOMER_CLASSIFICATION_NAME)));
			}
		}
		if (lastCustomerContractMinimalDate != null) {
			criteria.createAlias(
					resolvePropertyName(customerPerformanceGridEntityAlias, BCcgEntityMetadata.CUSTOMER_PERFORMANCE_FOR_GRID_EO.CUSTOMER),
					"c");
			criteria.createAlias(resolvePropertyName("c", BCcgEntityMetadata.CUSTOMER_EO.LAST_CUSTOMER_CONTRACT), "lcc");

			Disjunction disjunction = Restrictions.disjunction();

			disjunction.add(Restrictions.ge(
					resolvePropertyName("lcc", BCcgEntityMetadata.CUSTOMER_CONTRACT_EO.VALID_SINCE),
					lastCustomerContractMinimalDate));
			disjunction.add(Restrictions.ge(
					resolvePropertyName("lcc", BCcgEntityMetadata.CUSTOMER_CONTRACT_EO.VALID_UNTIL),
					lastCustomerContractMinimalDate));

			criteria.add(disjunction);
		}

		return criteria;
	}

	@Override
	protected void addSingleItemCriterion(
			BCcDetachedCriteria aCriteria, BCcDataId aItemId) {

		aCriteria.add(Restrictions.eq(resolvePropertyName(
				customerPerformanceGridEntityAlias,
				BCcgEntityMetadata.CUSTOMER_PERFORMANCE_FOR_GRID_EO.CUSTOMER_ID), aItemId));
	}

	@Override
	protected ProjectionList buildProjectionList() {

		ProjectionList projectionList = Projections.projectionList();
		projectionList.add(Projections.sqlProjection("0 as is_total", new String[] {
				"is_total"
		}, new Type[] {
				new BooleanType()
		}), BCcgTOMetadata.CUSTOMER_CUSTOMER_PERFORMANCE_ITEM_OTO.IS_TOTAL);
		projectionList.add(
				Projections.property(resolvePropertyName(
						customerPerformanceGridEntityAlias, BCcgEntityMetadata.CUSTOMER_PERFORMANCE_FOR_GRID_EO.CUSTOMER_ID)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_PERFORMANCE_ITEM_OTO.CUSTOMER_ID);
		projectionList.add(
				Projections.property(resolvePropertyName(
						customerPerformanceGridEntityAlias, BCcgEntityMetadata.CUSTOMER_PERFORMANCE_FOR_GRID_EO.BUSINESS_CUSTOMER_NUMBER)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_PERFORMANCE_ITEM_OTO.BUSINESS_CUSTOMER_NUMBER);
		projectionList.add(
				Projections.property(resolvePropertyName(
						customerPerformanceGridEntityAlias, BCcgEntityMetadata.CUSTOMER_PERFORMANCE_FOR_GRID_EO.CUSTOMER_NAME)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_PERFORMANCE_ITEM_OTO.CUSTOMER_NAME);
		projectionList.add(
				Projections.property(resolvePropertyName(
						customerPerformanceGridEntityAlias, BCcgEntityMetadata.CUSTOMER_PERFORMANCE_FOR_GRID_EO.STREET)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_PERFORMANCE_ITEM_OTO.STREET);
		projectionList.add(
				Projections.property(resolvePropertyName(
						customerPerformanceGridEntityAlias, BCcgEntityMetadata.CUSTOMER_PERFORMANCE_FOR_GRID_EO.STREET_NUMBER)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_PERFORMANCE_ITEM_OTO.STREET_NUMBER);
		projectionList.add(
				Projections.property(resolvePropertyName(
						customerPerformanceGridEntityAlias, BCcgEntityMetadata.CUSTOMER_PERFORMANCE_FOR_GRID_EO.CITY)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_PERFORMANCE_ITEM_OTO.CITY);
		projectionList.add(
				Projections.property(resolvePropertyName(
						customerPerformanceGridEntityAlias, BCcgEntityMetadata.CUSTOMER_PERFORMANCE_FOR_GRID_EO.ZIP)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_PERFORMANCE_ITEM_OTO.ZIP);
		projectionList.add(
				Projections.property(resolvePropertyName(
						customerPerformanceGridEntityAlias, BCcgEntityMetadata.CUSTOMER_PERFORMANCE_FOR_GRID_EO.DEALER_ID)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_PERFORMANCE_ITEM_OTO.DEALER_ID);
		projectionList.add(
				Projections.property(resolvePropertyName(
						customerPerformanceGridEntityAlias, BCcgEntityMetadata.CUSTOMER_PERFORMANCE_FOR_GRID_EO.DEALER_NUMBER)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_PERFORMANCE_ITEM_OTO.DEALER_NUMBER);
		projectionList.add(
				Projections.property(resolvePropertyName(
						customerPerformanceGridEntityAlias, BCcgEntityMetadata.CUSTOMER_PERFORMANCE_FOR_GRID_EO.DEALER_NAME)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_PERFORMANCE_ITEM_OTO.DEALER_NAME);
		projectionList.add(
				Projections.property(resolvePropertyName(
						customerPerformanceGridEntityAlias, BCcgEntityMetadata.CUSTOMER_PERFORMANCE_FOR_GRID_EO.RESPONSIBLE_SALES_AREA_KAM_USER_NAME)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_PERFORMANCE_ITEM_OTO.RESPONSIBLE_SALES_AREA_KAM_USER_NAME);
		projectionList.add(
				Projections.property(resolvePropertyName(
						customerPerformanceGridEntityAlias, BCcgEntityMetadata.CUSTOMER_PERFORMANCE_FOR_GRID_EO.IS_NEW_CUSTOMER)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_PERFORMANCE_ITEM_OTO.IS_NEW_CUSTOMER);
		projectionList.add(
				Projections.property(resolvePropertyName(
						customerPerformanceGridEntityAlias, BCcgEntityMetadata.CUSTOMER_PERFORMANCE_FOR_GRID_EO.CUSTOMER_TYPE)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_PERFORMANCE_ITEM_OTO.CUSTOMER_TYPE);
		projectionList.add(
				Projections.property(resolvePropertyName(
						customerPerformanceGridEntityAlias, BCcgEntityMetadata.CUSTOMER_PERFORMANCE_FOR_GRID_EO.IS_DIRECT_CUSTOMER_CARE)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_PERFORMANCE_ITEM_OTO.IS_DIRECT_CUSTOMER_CARE);
		projectionList.add(
				Projections.property(resolvePropertyName(
						customerPerformanceGridEntityAlias, BCcgEntityMetadata.CUSTOMER_PERFORMANCE_FOR_GRID_EO.CUSTOMER_CLASSIFICATION_NAME)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_PERFORMANCE_ITEM_OTO.CUSTOMER_CLASSIFICATION_NAME);
		projectionList.add(
				Projections.property(resolvePropertyName(
						customerPerformanceGridEntityAlias, BCcgEntityMetadata.CUSTOMER_PERFORMANCE_FOR_GRID_EO.CUSTOMER_RELATION_TYPE)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_PERFORMANCE_ITEM_OTO.CUSTOMER_RELATION_TYPE);
		projectionList.add(
				Projections.property(resolvePropertyName(
						customerPerformanceGridEntityAlias, BCcgEntityMetadata.CUSTOMER_PERFORMANCE_FOR_GRID_EO.CONTRACT_TYPE_NAME)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_PERFORMANCE_ITEM_OTO.CONTRACT_TYPE_NAME);
		projectionList.add(
				Projections.property(resolvePropertyName(
						customerPerformanceGridEntityAlias, BCcgEntityMetadata.CUSTOMER_PERFORMANCE_FOR_GRID_EO.CONTRACT_USAGE_TYPE)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_PERFORMANCE_ITEM_OTO.CONTRACT_USAGE_TYPE);
		projectionList.add(
				Projections.property(resolvePropertyName(
						customerPerformanceGridEntityAlias, BCcgEntityMetadata.CUSTOMER_PERFORMANCE_FOR_GRID_EO.CONTRACT_STATE)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_PERFORMANCE_ITEM_OTO.CONTRACT_STATE);
		projectionList.add(
				Projections.property(resolvePropertyName(
						customerPerformanceGridEntityAlias, BCcgEntityMetadata.CUSTOMER_PERFORMANCE_FOR_GRID_EO.CONTRACT_VALID_UNTIL)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_PERFORMANCE_ITEM_OTO.CONTRACT_VALID_UNTIL);

		projectionList.add(
				Projections.property(resolvePropertyName(
						customerPerformanceGridEntityAlias,
						BCcgEntityMetadata.CUSTOMER_PERFORMANCE_FOR_GRID_EO.PREVIOUS_YEAR_FIRST_REGISTRATION_DATE_BASED_APPLICATIONS)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_PERFORMANCE_ITEM_OTO.PREVIOUS_YEAR_FIRST_REGISTRATION_DATE_BASED_APPLICATIONS);
		projectionList.add(
				Projections.property(resolvePropertyName(
						customerPerformanceGridEntityAlias,
						BCcgEntityMetadata.CUSTOMER_PERFORMANCE_FOR_GRID_EO.PREVIOUS_YEAR_SALES_CONTRACT_DATE_BASED_APPLICATIONS)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_PERFORMANCE_ITEM_OTO.PREVIOUS_YEAR_SALES_CONTRACT_DATE_BASED_APPLICATIONS);
		projectionList.add(
				Projections.property(resolvePropertyName(
						customerPerformanceGridEntityAlias,
						BCcgEntityMetadata.CUSTOMER_PERFORMANCE_FOR_GRID_EO.CURRENT_QUARTER_SALES_TARGET)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_PERFORMANCE_ITEM_OTO.CURRENT_QUARTER_SALES_TARGET);
		projectionList.add(
				Projections.property(resolvePropertyName(
						customerPerformanceGridEntityAlias,
						BCcgEntityMetadata.CUSTOMER_PERFORMANCE_FOR_GRID_EO.CURRENT_QUARTER_FIRST_REGISTRATION_DATE_BASED_APPLICATIONS)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_PERFORMANCE_ITEM_OTO.CURRENT_QUARTER_FIRST_REGISTRATION_DATE_BASED_APPLICATIONS);
		projectionList.add(
				Projections.property(resolvePropertyName(
						customerPerformanceGridEntityAlias,
						BCcgEntityMetadata.CUSTOMER_PERFORMANCE_FOR_GRID_EO.CURRENT_QUARTER_SALES_CONTRACT_DATE_BASED_APPLICATIONS)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_PERFORMANCE_ITEM_OTO.CURRENT_QUARTER_SALES_CONTRACT_DATE_BASED_APPLICATIONS);
		projectionList.add(
				Projections.property(resolvePropertyName(
						customerPerformanceGridEntityAlias,
						BCcgEntityMetadata.CUSTOMER_PERFORMANCE_FOR_GRID_EO.CURRENT_QUARTER_FIRST_REGISTRATION_DATE_BASED_PERCENTAGE)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_PERFORMANCE_ITEM_OTO.CURRENT_QUARTER_FIRST_REGISTRATION_DATE_BASED_PERCENTAGE);
		projectionList.add(
				Projections.property(resolvePropertyName(
						customerPerformanceGridEntityAlias,
						BCcgEntityMetadata.CUSTOMER_PERFORMANCE_FOR_GRID_EO.CURRENT_QUARTER_SALES_CONTRACT_DATE_BASED_PERCENTAGE)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_PERFORMANCE_ITEM_OTO.CURRENT_QUARTER_SALES_CONTRACT_DATE_BASED_PERCENTAGE);
		projectionList.add(
				Projections.property(resolvePropertyName(
						customerPerformanceGridEntityAlias,
						BCcgEntityMetadata.CUSTOMER_PERFORMANCE_FOR_GRID_EO.CURRENT_YEAR_SALES_TARGET)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_PERFORMANCE_ITEM_OTO.CURRENT_YEAR_SALES_TARGET);
		projectionList.add(
				Projections.property(resolvePropertyName(
						customerPerformanceGridEntityAlias,
						BCcgEntityMetadata.CUSTOMER_PERFORMANCE_FOR_GRID_EO.CURRENT_YEAR_FIRST_REGISTRATION_DATE_BASED_APPLICATIONS)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_PERFORMANCE_ITEM_OTO.CURRENT_YEAR_FIRST_REGISTRATION_DATE_BASED_APPLICATIONS);
		projectionList.add(
				Projections.property(resolvePropertyName(
						customerPerformanceGridEntityAlias,
						BCcgEntityMetadata.CUSTOMER_PERFORMANCE_FOR_GRID_EO.CURRENT_YEAR_SALES_CONTRACT_DATE_BASED_APPLICATIONS)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_PERFORMANCE_ITEM_OTO.CURRENT_YEAR_SALES_CONTRACT_DATE_BASED_APPLICATIONS);
		projectionList.add(
				Projections.property(resolvePropertyName(
						customerPerformanceGridEntityAlias,
						BCcgEntityMetadata.CUSTOMER_PERFORMANCE_FOR_GRID_EO.CURRENT_YEAR_FIRST_REGISTRATION_DATE_BASED_PERCENTAGE)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_PERFORMANCE_ITEM_OTO.CURRENT_YEAR_FIRST_REGISTRATION_DATE_BASED_PERCENTAGE);
		projectionList.add(
				Projections.property(resolvePropertyName(
						customerPerformanceGridEntityAlias,
						BCcgEntityMetadata.CUSTOMER_PERFORMANCE_FOR_GRID_EO.CURRENT_YEAR_SALES_CONTRACT_DATE_BASED_PERCENTAGE)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_PERFORMANCE_ITEM_OTO.CURRENT_YEAR_SALES_CONTRACT_DATE_BASED_PERCENTAGE);
		projectionList.add(
				Projections.property(resolvePropertyName(
						customerPerformanceGridEntityAlias,
						BCcgEntityMetadata.CUSTOMER_PERFORMANCE_FOR_GRID_EO.NEXT_YEAR_SALES_TARGET)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_PERFORMANCE_ITEM_OTO.NEXT_YEAR_SALES_TARGET);

		return projectionList;
	}

	@Override
	protected void addDefaultOrder(BCcDetachedCriteria aCriteria) {
		aCriteria.addOrder(Order.asc(resolvePropertyName(
				customerPerformanceGridEntityAlias,
				BCcgEntityMetadata.CUSTOMER_PERFORMANCE_FOR_GRID_EO.CUSTOMER_NAME)), true);
		aCriteria.addOrder(Order.asc(resolvePropertyName(
				customerPerformanceGridEntityAlias,
				BCcgEntityMetadata.CUSTOMER_PERFORMANCE_FOR_GRID_EO.CUSTOMER_ID)), true);
	}
}
