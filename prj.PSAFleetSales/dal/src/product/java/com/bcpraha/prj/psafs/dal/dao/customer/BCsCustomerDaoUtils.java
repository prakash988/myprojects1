package com.bcpraha.prj.psafs.dal.dao.customer;

import org.hibernate.criterion.Criterion;
import org.hibernate.criterion.DetachedCriteria;
import org.hibernate.criterion.Restrictions;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.criterion.BCsRestrictions;
import com.bcpraha.prj.psafs.bl.common.customer.BCiCustomerDealerCondition;
import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoUtils;

/**
 * <p>
 * Title: {@link BCsCustomerDaoUtils}
 * </p>
 * <p>
 * Description: Customer DAO utils
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 22.11.2017 9:41
 */
public class BCsCustomerDaoUtils {

	/**
	 * Appends customer criteria
	 *
	 * @param aCriteria Criteria
	 * @param aMandantId Identifier of the mandant
	 * @param aDealerIds Array of dealer identifiers
	 * @param aIsDealerBroker the filter for the "dealer broker" flag
	 * @param aExcludedCustomerIds Array of excluded customer identifiers
	 * @param aCustomerDealerConditions Array of customer dealer conditions
	 * @param aMandantIdPropertyName mandant id property name
	 * @param aDealerIdPropertyName dealer id property name
	 * @param aCustomerIdPropertyName customer id property name
	 * @param aCustomerTypePropertyName customer type property name
	 * @param aBrokedForDealerIdPropertyName broked for dealer property name
	 */
	public static void appendCustomerConditions(
			DetachedCriteria aCriteria,
			BCcDataId aMandantId,
			BCcDataId[] aDealerIds,
			Boolean aIsDealerBroker,
			BCcDataId[] aExcludedCustomerIds,
			BCiCustomerDealerCondition[] aCustomerDealerConditions,
			String aMandantIdPropertyName,
			String aDealerIdPropertyName,
			String aCustomerIdPropertyName,
			String aCustomerTypePropertyName,
			String aBrokedForDealerIdPropertyName) {

		if (aMandantId != null) {
			aCriteria.add(Restrictions.eq(aMandantIdPropertyName, aMandantId));
		}
		if (aDealerIds != null) {
			aCriteria.add(BCsRestrictions.createInCriterion(aDealerIdPropertyName, aDealerIds, false));
		}
		if (aIsDealerBroker != null) {
			if (Boolean.TRUE.equals(aIsDealerBroker)) {
				aCriteria.add(Restrictions.isNotNull(aBrokedForDealerIdPropertyName));
			}
			else {
				aCriteria.add(Restrictions.isNull(aBrokedForDealerIdPropertyName));
			}
		}
		if ((aExcludedCustomerIds != null) && (aExcludedCustomerIds.length > 0)) {
			aCriteria.add(Restrictions.not(BCsRestrictions.createInCriterion(aCustomerIdPropertyName, aExcludedCustomerIds)));
		}
		if ((aCustomerDealerConditions != null) && (aCustomerDealerConditions.length > 0)) {
			Criterion customerDealerCriterion = BCsCommonDaoUtils.createCustomerDealerCriterion(
					aCustomerDealerConditions,
					aDealerIdPropertyName,
					aCustomerTypePropertyName);
			if (customerDealerCriterion != null) {
				aCriteria.add(customerDealerCriterion);
			}
		}
	}
}
