package com.bcpraha.prj.psafs.bl.core.extsys.c1st;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerCareType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnOpportunityType;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalCommonProvider;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;

/**
 * <p>
 * Title: {@link BCiExternalC1stProvider}
 * </p>
 * <p>
 * Description: External C1st provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 27.01.2021 16:24
 */
public interface BCiExternalC1stProvider extends BCiExternalCommonProvider {

	/**
	 * Resolves mandant
	 *
	 * @param aCountryCode country code (optional)
	 * @param aBrandCode brand code
	 * @return mandant
	 */
	BCnMandant resolveMandant(String aCountryCode, String aBrandCode);

	/**
	 * Create or update customer
	 *
	 * @param aSessionUser session user market mandant id
	 * @param aMarketId market mandant id
	 * @param aExternalCustomerIdent the external customer identification
	 * @param aForceCustomerCreation force customer creation
	 * @return customer id
	 */
	BCiCustomerRequestResult resolveCustomer(
			BCiSessionUser aSessionUser,
			BCcDataId aMarketId,
			String aExternalCustomerIdent,
			boolean aForceCustomerCreation);

	/**
	 * @param aSessionUser session user
	 * @param aExternalOpportunityType external opportunity type
	 * @param aMarketMandantId market mandant id
	 * @param aCustomerId customer id
	 * @param aDealerId dealer id
	 * @param aProtocolId protocol id
	 * @param aOpportunityCode the opportunity code
	 * @param aOpportunityName the opportunity name
	 * @return opportunity id
	 */
	BCcDataId createOrUpdateOpportunity(
			BCiSessionUser aSessionUser,
			BCnOpportunityType aExternalOpportunityType,
			BCcDataId aMarketMandantId,
			BCcDataId aCustomerId,
			BCcDataId aDealerId,
			BCcDataId aProtocolId,
			String aOpportunityCode,
			String aOpportunityName);

	/**
	 * @param aSessionUser session user
	 * @param aMarketId market id
	 */
	void exportData(BCiSessionUser aSessionUser, BCcDataId aMarketId);

	/**
	 * Exports internal data
	 *
	 * @param aSessionUser session user
	 * @param aMarketId market id
	 * @param aCustomerCareType customer care type
	 * @param aOnlyActiveOrApprovedProtocols active or approved protocols
	 * @param aProcessTask process task
	 * @return document id
	 */
	BCcDataId exportInitData(
			BCiSessionUser aSessionUser,
			BCcDataId aMarketId,
			BCnCustomerCareType aCustomerCareType,
			boolean aOnlyActiveOrApprovedProtocols,
			BCcProcessTask<?> aProcessTask);

	interface BCiCustomerRequestResult {

		/**
		 * @return customer id
		 */
		BCcDataId getCustomerId();

		/**
		 * @return error type
		 */
		BCnCustomerRequestErrorType getErrorType();

		/**
		 * @return error message
		 */
		String getErrorMessage();

	}

	enum BCnCustomerRequestErrorType {
		GENERAL,
		CUSTOMER_NOT_FOUND
	}

}
