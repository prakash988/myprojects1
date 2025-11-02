package com.bcpraha.prj.psafs.dal.dao.contact;

import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.system.BCiMarketMandantCondition;
import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoUtils;
import com.bcpraha.prj.psafs.dal.dao.customer.BCsCustomerDaoUtils;
import com.bcpraha.prj.psafs.dal.eo.contact.BCcgContactForGridEOMetadata;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.jpa.hibernate.HibernateQuery;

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
	 * @param aQuery query
	 * @param aMarketMandantCondition market mandant condition
	 * @param aDealerIdList List of the available dealer identifiers
	 * @param aDealerId Identifier of the dealer
	 * @param aCustomerId Identifier of the customer
	 * @param aIsConfidential Filter for the "is confidential field"
	 * @param aMetadata Metadata for the contact entity
	 */
	public static void appendContactConditions(
			HibernateQuery<?> aQuery,
			BCiMarketMandantCondition aMarketMandantCondition,
			List<BCcDataId> aDealerIdList,
			BCcDataId aDealerId,
			BCcDataId aCustomerId,
			Boolean aIsConfidential,
			BCcgContactForGridEOMetadata aMetadata) {

		if (aMarketMandantCondition != null) {

			BooleanBuilder booleanBuilder = new BooleanBuilder();

			booleanBuilder.or(aMetadata.dealerId.isNotNull()
					.and(BCsCommonDaoUtils.createMarketMandantPredicate(
							aMarketMandantCondition,
							aMetadata.marketId,
							aMetadata.mandantId,
							aMetadata.marketMandantId)));
			booleanBuilder.or(aMetadata.customerId.isNotNull()
					.and(BCsCommonDaoUtils.createMarketConditionPredicate(
							aMarketMandantCondition,
							aMetadata.marketId)));

			aQuery.where(booleanBuilder.getValue());
		}

		if (aDealerId != null) {
			aQuery.where(aMetadata.dealerId.eq(aDealerId));
		}
		if (aDealerIdList != null) {
			BooleanBuilder booleanBuilder = new BooleanBuilder();

			booleanBuilder.or(aMetadata.dealerId.isNotNull()
					.and(aMetadata.dealerId.in(aDealerIdList, false)));
			booleanBuilder.or(aMetadata.customerId.isNotNull()
					.and(BCsCustomerDaoUtils.createCustomerDealerPredicate(aDealerIdList, aMetadata.customerId, null)));

			aQuery.where(booleanBuilder.getValue());
		}
		if (aCustomerId != null) {
			aQuery.where(aMetadata.customerId.eq(aCustomerId));
		}
		if (aIsConfidential != null) {
			aQuery.where(aMetadata.isConfidential.eq(aIsConfidential));
		}
	}

}
