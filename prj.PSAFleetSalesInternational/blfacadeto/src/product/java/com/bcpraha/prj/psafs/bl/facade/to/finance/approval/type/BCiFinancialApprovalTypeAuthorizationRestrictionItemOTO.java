package com.bcpraha.prj.psafs.bl.facade.to.finance.approval.type;

import java.math.BigDecimal;

import javax.validation.constraints.Max;
import javax.validation.constraints.Min;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.BCsCommonConsts;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiFinancialApprovalTypeAuthorizationRestrictionItemOTO}
 * </p>
 * <p>
 * Description: Financial approval type authorization volume restriction item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 22.06.2022 16:48
 */
@PlTO
public interface BCiFinancialApprovalTypeAuthorizationRestrictionItemOTO extends BCiOutputDataObject {

	/**
	 * @return market id
	 */
	@Nullable(BCcgTOConstraintMetadata.DFA_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_RESTRICTION_ENTITY.MARKET_ID_NULLABLE)
	BCcDataId getMarketId();

	/**
	 * @return market name
	 */
	@Nullable(BCcgTOConstraintMetadata.DFA_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_RESTRICTION_ENTITY.MARKET_ID_NULLABLE)
	String getMarketName();

	/**
	 * @return volume threshold
	 */
	@Min(1)
	@Nullable(BCcgTOConstraintMetadata.DFA_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_RESTRICTION_ENTITY.VOLUME_THRESHOLD_NULLABLE)
	Integer getVolumeThreshold();

	/**
	 * @return volume threshold
	 */
	@Min(BCsCommonConsts.MINIMAL_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_MARGIN_THRESHOLD)
	@Max(BCsCommonConsts.MAXIMAL_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_MARGIN_THRESHOLD)
	@Nullable(BCcgTOConstraintMetadata.DFA_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_RESTRICTION_ENTITY.MARGIN_THRESHOLD_NULLABLE)
	BigDecimal getMarginThreshold();

}
