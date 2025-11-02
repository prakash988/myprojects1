package com.bcpraha.prj.psafs.bl.facade.to.finance.approval.type;

import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.Min;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalAuthorizationLevel;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalAuthorizationType;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiFinancialApprovalTypeAuthorizationITO}
 * </p>
 * <p>
 * Description: Financial approval type authorization detail OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 22.06.2022 12:54
 */
@PlTO
public interface BCiFinancialApprovalTypeAuthorizationITO extends BCiInputDataObject {

	/**
	 * @return financial approval type id
	 */
	@Nullable(true)
	BCcDataId getFinancialApprovalTypeId();

	/**
	 * @return transaction id
	 */
	@Nullable(false)
	BCcDataId getTransactionId();

	/**
	 * @return change timestamp
	 */
	@Nullable(true)
	Long getChangeTimestamp();

	/**
	 * @return authorization group id
	 */
	@Nullable(BCcgTOConstraintMetadata.DFA_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_ENTITY.FINANCIAL_APPROVAL_AUTHORIZATION_GROUP_ID_NULLABLE)
	BCcDataId getAuthorizationGroupId();

	/**
	 * @return ranking
	 */
	@Nullable(BCcgTOConstraintMetadata.DFA_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_ENTITY.RANKING_NULLABLE)
	@Min(1)
	Integer getRanking();

	/**
	 * @return authorization level
	 */
	@Nullable(BCcgTOConstraintMetadata.DFA_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_ENTITY.AUTHORIZATION_LEVEL_NULLABLE)
	BCnFinancialApprovalAuthorizationLevel getAuthorizationLevel();

	/**
	 * @return authorization type
	 */
	@Nullable(BCcgTOConstraintMetadata.DFA_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_ENTITY.AUTHORIZATION_TYPE_NULLABLE)
	BCnFinancialApprovalAuthorizationType getAuthorizationType();

	/**
	 * @return is buyback
	 */
	boolean isBuyback();

	/**
	 * @return is f2m
	 */
	boolean isF2m();

	/**
	 * @return is mandatory
	 */
	boolean isMandatory();

	/* Market restrictions */

	/**
	 * @return market restriction type
	 */
	BCnFinancialApprovalTypeAuthorizationMarketRestrictionType getMarketRestrictionType();

	/**
	 * @return ids of restricted markets
	 */
	List<BCcDataId> getMarketRestrictionIdList();

	/* Volume restriction */

	/**
	 * @return volume restriction list
	 */
	@Valid
	List<BCiFinancialApprovalTypeAuthorizationRestrictionItemITO> getRestrictionList();

}
