package com.bcpraha.prj.psafs.bl.core.finance;

import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarUtilizationType;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalTypeCarUtilizationType;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.core.common.BCiDataModificationContext;

/**
 * <p>
 * Title: {@link BCiFinancialApprovalCoreService}
 * </p>
 * <p>
 * Description: Financial Approval Core Service
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 10.06.2022 11:45
 */
public interface BCiFinancialApprovalCoreService {

	/**
	 * @param aFinancialApprovalId financial approval id
	 */
	void generateFinancialApprovalAuthorizations(BCcDataId aFinancialApprovalId);

	/**
	 * Updates the financial approval authorizations
	 *
	 * @param aModificationContext the data modification context
	 * @param aFinancialApprovalId financial approval id
	 */
	void updateFinancialApprovalAuthorizations(
			BCiDataModificationContext aModificationContext,
			BCcDataId aFinancialApprovalId);

	/**
	 * @param aFinancialApprovalId financial approval id
	 * @param aIsInternational is international
	 * @return financial approval type id
	 */
	BCiFinancialApprovalTypeAssignmentResult resolveFinancialApprovalTypeAssignment(BCcDataId aFinancialApprovalId, Boolean aIsInternational);

	/**
	 * @param aCustomerId customer id
	 * @param aMandantId mandant id (optional)
	 * @param aProtocolId protocol id
	 * @param aProtocolRequestId protocol request id
	 * @param aProfitabilityStudyId profitability study id
	 * @return default data
	 */
	BCiFinancialApprovalData resolveFinancialApprovalDefaultData(
			BCcDataId aCustomerId,
			BCcDataId aMandantId,
			BCcDataId aProtocolId,
			BCcDataId aProtocolRequestId,
			BCcDataId aProfitabilityStudyId);

	/**
	 * @param aProtocolId protocol id
	 * @param aProtocolRequestId protocol request id
	 * @param aProfitabilityStudyId profitability study id
	 * @return utilization type
	 */
	BCnFinancialApprovalTypeCarUtilizationType resolveDefaultFinancialApprovalTypeCarUtilizationType(
			BCcDataId aProtocolId,
			BCcDataId aProtocolRequestId,
			BCcDataId aProfitabilityStudyId);

	/**
	 * Generates the financial approval state history
	 *
	 * @param aModificationContext The data modification context
	 * @param aFinancialApprovalId the identifier of the financial approval
	 */
	void generateFinancialApprovalStateHistory(BCiDataModificationContext aModificationContext, BCcDataId aFinancialApprovalId);

	/**
	 * Resolves default name for new financial approval type
	 *
	 * @param aMarketId market id
	 * @param aSourceFinancialApprovalTypeId source financial approval type id
	 * @return approval type name
	 */
	String resolveFinancialApprovalTypeDefaultName(
			BCcDataId aMarketId,
			BCcDataId aSourceFinancialApprovalTypeId);

	/**
	 * Initialize the financial approval type transaction
	 *
	 * @param aMarketId market id
	 * @param aFinancialApprovalTypeId financial approval type id
	 * @param aSourceFinancialApprovalTypeId source financial approval type id
	 * @param aTransactionId the identifier of the transaction
	 */
	void initializeFinancialApprovalTypeTransaction(
			BCcDataId aMarketId,
			BCcDataId aFinancialApprovalTypeId,
			BCcDataId aSourceFinancialApprovalTypeId,
			BCcDataId aTransactionId);

	/**
	 * Creates national copy of international approval type
	 *
	 * @param aModificationContext modification context
	 * @param aMarketId market id
	 * @param aSourceFinancialApprovalTypeId source financial approval type id
	 * @return financial approval type id
	 */
	BCcDataId createNationalFinancialApprovalType(
			BCiDataModificationContext aModificationContext,
			BCcDataId aMarketId,
			BCcDataId aSourceFinancialApprovalTypeId);

	/**
	 * Resolves financial approval type version that can be modified (current unused or creates a new version)
	 *
	 * @param aModificationContext modification context
	 * @param aFinancialApprovalTypeId financial approval type id
	 * @return financial approval type version id
	 */
	BCcDataId resolveModifiableFinancialApprovalTypeVersion(
			BCiDataModificationContext aModificationContext,
			BCcDataId aFinancialApprovalTypeId);

	/**
	 * Validates financial approval type
	 *
	 * @param aFinancialApprovalTypeId financial approval type id
	 */
	void validateFinancialApprovalType(BCcDataId aFinancialApprovalTypeId);

	/**
	 * Mark the given version (and all previous + all referenced) as obsolete
	 *
	 * @param aFinancialApprovalTypeId financial approval type version id
	 */
	void markFinancialApprovalTypeAsObsolete(BCcDataId aFinancialApprovalTypeId);

	/**
	 * Encodes financial approval type authorization id data
	 *
	 * @param aFinancialApprovalTypeId financial approval type id
	 * @param aFinancialApprovalTypeAuthorizationId financial approval type authorization id
	 * @param aFinancialApprovalTypeAuthorizationTransactionId financial approval type authorization transaction id
	 * @return financial approval type authorization id
	 */
	BCcDataId encodeFinancialApprovalTypeAuthorizationDataId(
			BCcDataId aFinancialApprovalTypeId,
			BCcDataId aFinancialApprovalTypeAuthorizationId,
			BCcDataId aFinancialApprovalTypeAuthorizationTransactionId);

	/**
	 * Decodes financial approval type authorization id
	 *
	 * @param aFinancialApprovalTypeAuthorizationId financial approval type authorization id
	 * @return decoded financial approval type authorization id data
	 */
	BCiFinancialApprovalTypeAuthorizationDataId decodeFinancialApprovalTypeAuthorizationDataId(BCcDataId aFinancialApprovalTypeAuthorizationId);

	/**
	 * @param aFinancialApprovalAuthorizationRuleId rule id
	 * @return overlapping restriction list
	 */
	List<BCiFinancialApprovalRuleOverlappingRestriction> validateFinancialApprovalAuthorizationRuleOverlapping(BCcDataId aFinancialApprovalAuthorizationRuleId);

	/**
	 * Resolves financial approval authorization rule version that can be modified (current unused or creates a new version)
	 *
	 * @param aModificationContext modification context
	 * @param aFinancialApprovalRuleId financial approval authorization rule id
	 * @return financial approval authorization rule version id
	 */
	BCcDataId resolveModifiableFinancialApprovalRuleVersion(
			BCiDataModificationContext aModificationContext,
			BCcDataId aFinancialApprovalRuleId);

	interface BCiFinancialApprovalTypeAuthorizationDataId {

		/**
		 * @return is composite
		 */
		boolean isCompositeId();

		/**
		 * @return financial approval type id (might be null even for composites)
		 */
		BCcDataId getFinancialApprovalTypeId();

		/**
		 * @return financial approval type authorization id
		 */
		BCcDataId getFinancialApprovalTypeAuthorizationId();

		/**
		 * @return financial approval type authorization transaction id
		 */
		BCcDataId getFinancialApprovalTypeAuthorizationTransactionId();
	}

	interface BCiFinancialApprovalRuleOverlappingRestriction {

		/**
		 * @return car utilization type
		 */
		BCnCarUtilizationType getCarUtilizationType();

		/**
		 * @return mandant
		 */
		BCnMandant getMandant();

		/**
		 * @return overlapping rule name list
		 */
		List<String> getOverlappingRuleNameList();
	}

}
