package com.bcpraha.prj.psafs.bl.facade.to.finance.approval.base;

import java.util.List;
import java.util.Map;

import javax.validation.Valid;

import com.bcpraha.common.common.BCiFieldDescriptorOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;

/**
 * <p>
 * Title: {@link BCiFinancialApprovalBaseDataOTO}
 * </p>
 * <p>
 * Description: Financial Approval Base Data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 20.04.2022 18:56
 */
@PlTO
@BlTO
public interface BCiFinancialApprovalBaseDataOTO extends BCiFinancialApprovalCommonBaseDataOTO, BCiVersionable {

	/* FA context (modification) */

	/**
	 * @return customer id
	 */
	BCcDataId getCustomerId();

	/**
	 * @return protocol id
	 */
	BCcDataId getProtocolId();

	/**
	 * @return protocol request id
	 */
	BCcDataId getProtocolRequestId();

	/**
	 * @return profitability study id
	 */
	BCcDataId getProfitabilityStudyId();

	/**
	 * @return financial approval properties
	 */
	String getFinancialApprovalProperties();

	/* Other data */

	/**
	 * @return show warning for delayed profitability study document
	 */
	boolean isDelayedProfitabilityStudyDocumentWarning();

	/**
	 * @return document list
	 */
	@Valid
	List<BCiFinancialApprovalDocumentOTO> getDocumentList();

	/**
	 * @return tooltip map
	 */
	Map<String, String> getTooltipMap();

	/**
	 * @return list of field descriptors
	 */
	@Valid
	List<BCiFieldDescriptorOTO> getFieldDescriptorList();

	/* Field permissions */

	/**
	 * Indicates whether field can be modified or not
	 *
	 * @return permission level for field modification
	 */
	BCnPermissionLevel getProfitabilityStudyCodeFieldPermissionLevel();

	/**
	 * Indicates whether field can be modified or not
	 *
	 * @return permission level for field modification
	 */
	BCnPermissionLevel getFinancialApprovalPropertiesFieldPermissionLevel();

	/**
	 * Indicates whether field can be modified or not
	 *
	 * @return permission level for field modification
	 */
	BCnPermissionLevel getIsConfidentialFieldPermissionLevel();

	/**
	 * Indicates whether field can be modified or not
	 *
	 * @return permission level for field modification
	 */
	BCnPermissionLevel getTotalCarCountFieldPermissionLevel();

	/**
	 * Indicates whether field can be modified or not
	 *
	 * @return permission level for field modification
	 */
	BCnPermissionLevel getRequestedTotalCarCountFieldPermissionLevel();

	/**
	 * Indicates whether field can be modified or not
	 *
	 * @return permission level for field modification
	 */
	BCnPermissionLevel getBevPercentageFieldPermissionLevel();

	/**
	 * Indicates whether field can be modified or not
	 *
	 * @return permission level for field modification
	 */
	BCnPermissionLevel getPhevPercentageFieldPermissionLevel();

	/**
	 * Indicates whether field can be modified or not
	 *
	 * @return permission level for field modification
	 */
	BCnPermissionLevel getGrossProfitPerCarFieldPermissionLevel();

	/**
	 * Indicates whether field can be modified or not
	 *
	 * @return permission level for field modification
	 */
	BCnPermissionLevel getGrossProfitRatioFieldPermissionLevel();

	/**
	 * Indicates whether field can be modified or not
	 *
	 * @return permission level for field modification
	 */
	BCnPermissionLevel getGrossProfitGapFieldPermissionLevel();

	/**
	 * Indicates whether field can be modified or not
	 *
	 * @return permission level for field modification
	 */
	BCnPermissionLevel getExchangeRateFieldPermissionLevel();

	/**
	 * Indicates whether field can be modified or not
	 *
	 * @return permission level for field modification
	 */
	BCnPermissionLevel getCustomerCategoryFieldPermissionLevel();

	/**
	 * Indicates whether field can be modified or not
	 *
	 * @return permission level for field modification
	 */
	BCnPermissionLevel getSalesTypeFieldPermissionLevel();

	/**
	 * Indicates whether field can be modified or not
	 *
	 * @return permission level for field modification
	 */
	BCnPermissionLevel getFinancingTypeFieldPermissionLevel();

	/**
	 * Indicates whether field can be modified or not
	 *
	 * @return permission level for field modification
	 */
	BCnPermissionLevel getAdditionalF2mMarginFieldPermissionLevel();

	/**
	 * Indicates whether field can be modified or not
	 *
	 * @return permission level for field modification
	 */
	BCnPermissionLevel getBuybackTypeFieldPermissionLevel();

	/**
	 * Indicates whether field can be modified or not
	 *
	 * @return permission level for field modification
	 */
	BCnPermissionLevel getMaximalMileageFieldPermissionLevel();

	/**
	 * Indicates whether field can be modified or not
	 *
	 * @return permission level for field modification
	 */
	BCnPermissionLevel getMinimalRetentionInMonthsFieldPermissionLevel();

	/**
	 * Indicates whether field can be modified or not
	 *
	 * @return permission level for field modification
	 */
	BCnPermissionLevel getEnvisagedReturnFieldPermissionLevel();

	/**
	 * Indicates whether field can be modified or not
	 *
	 * @return permission level for field modification
	 */
	BCnPermissionLevel getAverageMonthlyHoldingCostFieldPermissionLevel();

	/**
	 * Indicates whether field can be modified or not
	 *
	 * @return permission level for field modification
	 */
	BCnPermissionLevel getIsPaymentTermsFieldPermissionLevel();

	/**
	 * Indicates whether field can be modified or not
	 *
	 * @return permission level for field modification
	 */
	BCnPermissionLevel getPaymentTermLeadTimeTypeFieldPermissionLevel();

	/**
	 * Indicates whether field can be modified or not
	 *
	 * @return permission level for field modification
	 */
	BCnPermissionLevel getPaymentTermLeadTimeFieldPermissionLevel();

	/**
	 * Indicates whether field can be modified or not
	 *
	 * @return permission level for field modification
	 */
	BCnPermissionLevel getPaymentTermLeadTimeTypeNameFieldPermissionLevel();

	/**
	 * Indicates whether field can be modified or not
	 *
	 * @return permission level for field modification
	 */
	BCnPermissionLevel getPaymentTermLeadTimeInDaysFieldPermissionLevel();


	/* Action Securities */

	/**
	 * Indicates whether "financial approval base data" can be modified or not
	 *
	 * @return permission level for the "financial approval base data" modification
	 */
	BCnPermissionLevel getFinancialApprovalBaseDataModificationPermissionLevel();
}
