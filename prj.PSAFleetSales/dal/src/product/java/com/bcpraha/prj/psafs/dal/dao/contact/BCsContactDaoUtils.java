package com.bcpraha.prj.psafs.dal.dao.contact;

import static com.bcpraha.common.hibernate.criterion.BCsCriteriaUtils.resolvePropertyName;

import org.hibernate.criterion.Criterion;
import org.hibernate.criterion.DetachedCriteria;
import org.hibernate.criterion.Restrictions;
import org.hibernate.sql.JoinType;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.criterion.BCsRestrictions;
import com.bcpraha.prj.psafs.bl.common.customer.BCiCustomerDealerCondition;
import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoUtils;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;

/**
 * <p>
 * Title: {@link BCsContactDaoUtils}
 * </p>
 * <p>
 * Description: Contact dao utils
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 24.11.2017 8:46
 */
public class BCsContactDaoUtils {

	/**
	 * Appends contact criteria
	 *
	 * @param aCriteria Criteria
	 * @param aMandantId Identifier of the mandant
	 * @param aDealerIds Array of the available dealer identifiers
	 * @param aIsDealerBroker the filter for the "dealer broker" flag
	 * @param aExcludedCustomerIds Array of the excluded customer identifiers
	 * @param aCustomerDealerConditions Array of customer dealer conditions
	 * @param aDealerId Identifier of the dealer
	 * @param aCustomerId Identifier of the customer
	 * @param aIsConfidential Filter for the "is confidentail field"
	 * @param aContactEntityAlias Alias for the contact entity
	 */
	public static void appendContactConditions(
			DetachedCriteria aCriteria,
			BCcDataId aMandantId,
			BCcDataId[] aDealerIds,
			Boolean aIsDealerBroker,
			BCcDataId[] aExcludedCustomerIds,
			BCiCustomerDealerCondition[] aCustomerDealerConditions,
			BCcDataId aDealerId,
			BCcDataId aCustomerId,
			Boolean aIsConfidential,
			String aContactEntityAlias) {

		aCriteria.createAlias(
				resolvePropertyName(aContactEntityAlias, BCcgEntityMetadata.CONTACT_FOR_GRID_EO.CUSTOMER),
				"c",
				JoinType.LEFT_OUTER_JOIN);
		aCriteria.createAlias(resolvePropertyName("c", BCcgEntityMetadata.CUSTOMER_EO.DEALER), "cd", JoinType.LEFT_OUTER_JOIN);

		if (aMandantId != null) {
			aCriteria.add(Restrictions.eq(
					resolvePropertyName(aContactEntityAlias, BCcgEntityMetadata.CONTACT_FOR_GRID_EO.MANDANT_ID),
					aMandantId));
		}
		if (aDealerIds != null) {
			aCriteria.add(Restrictions.or(
					BCsRestrictions.createInCriterion(resolvePropertyName(aContactEntityAlias, BCcgEntityMetadata.CONTACT_FOR_GRID_EO.DEALER_ID),
							aDealerIds, false),
					BCsRestrictions.createInCriterion(resolvePropertyName("cd", BCcgEntityMetadata.DEALER_EO.DEALER_ID), aDealerIds, false)));
		}
		if (aIsDealerBroker != null) {
			aCriteria.createAlias(
					resolvePropertyName(aContactEntityAlias, BCcgEntityMetadata.CONTACT_FOR_GRID_EO.DEALER),
					"d",
					JoinType.LEFT_OUTER_JOIN);

			if (Boolean.TRUE.equals(aIsDealerBroker)) {
				aCriteria.add(Restrictions.or(
						Restrictions.isNotNull(resolvePropertyName("d", BCcgEntityMetadata.DEALER_EO.BROKER_FOR_DEALER)),
						Restrictions.isNotNull(resolvePropertyName("cd", BCcgEntityMetadata.DEALER_EO.BROKER_FOR_DEALER))));
			}
			else {
				aCriteria.add(Restrictions.and(
						Restrictions.isNull(resolvePropertyName("d", BCcgEntityMetadata.DEALER_EO.BROKER_FOR_DEALER)),
						Restrictions.isNull(resolvePropertyName("cd", BCcgEntityMetadata.DEALER_EO.BROKER_FOR_DEALER))));
			}
		}
		if (aExcludedCustomerIds != null) {
			aCriteria.add(Restrictions.or(
					Restrictions.isNull(resolvePropertyName(aContactEntityAlias, BCcgEntityMetadata.CONTACT_FOR_GRID_EO.CUSTOMER_ID)),
					Restrictions.not(BCsRestrictions.createInCriterion(resolvePropertyName(
							aContactEntityAlias,
							BCcgEntityMetadata.CONTACT_FOR_GRID_EO.CUSTOMER_ID), aExcludedCustomerIds))));
		}
		if ((aCustomerDealerConditions != null) && (aCustomerDealerConditions.length > 0)) {
			Criterion customerDealerCriterion = BCsCommonDaoUtils.createCustomerDealerCriterion(
					aCustomerDealerConditions,
					resolvePropertyName("cd", BCcgEntityMetadata.DEALER_EO.DEALER_ID),
					resolvePropertyName("c", BCcgEntityMetadata.CUSTOMER_EO.CUSTOMER_TYPE));

			if (customerDealerCriterion != null) {
				aCriteria.add(Restrictions.or(
						Restrictions.isNull(resolvePropertyName(aContactEntityAlias, BCcgEntityMetadata.CONTACT_FOR_GRID_EO.CUSTOMER_ID)),
						customerDealerCriterion));
			}
		}
		if (aDealerId != null) {
			aCriteria.add(Restrictions.eq(resolvePropertyName(aContactEntityAlias, BCcgEntityMetadata.CONTACT_FOR_GRID_EO.DEALER_ID), aDealerId));
		}
		if (aCustomerId != null) {
			aCriteria.add(Restrictions.eq(
					resolvePropertyName(aContactEntityAlias, BCcgEntityMetadata.CONTACT_FOR_GRID_EO.CUSTOMER_ID),
					aCustomerId));
		}
		if (aIsConfidential != null) {
			aCriteria.add(Restrictions.eq(
					resolvePropertyName(aContactEntityAlias, BCcgEntityMetadata.CONTACT_FOR_GRID_EO.IS_CONFIDENTIAL),
					aIsConfidential));
		}
	}

}
