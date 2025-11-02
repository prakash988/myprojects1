package com.bcpraha.prj.psafs.bl.facade.to.admin.paymentterm;

import javax.validation.constraints.Min;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiPaymentTermApprovalTypeAuthorizationItemOTO}
 * </p>
 * <p>
 * Description: Payment term approval authorization group item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 05.04.2023 16:30
 */
@PlTO
public interface BCiPaymentTermApprovalTypeAuthorizationItemOTO extends BCiOutputDataObject {

	/**
	 * @return ranking
	 */
	@Min(1)
	@Nullable(BCcgTOConstraintMetadata.DSY_PAYMENT_TERM_APPROVAL_AUTHORIZATION_ENTITY.RANKING_NULLABLE)
	Integer getRanking();

	/**
	 * @return payment term approval authorization group
	 */
	@Nullable(BCcgTOConstraintMetadata.DSY_PAYMENT_TERM_APPROVAL_AUTHORIZATION_ENTITY.PAYMENT_TERM_APPROVAL_AUTHORIZATION_GROUP_ID_NULLABLE)
	BCiKeyValueOTO<BCcDataId, String> getPaymentTermApprovalAuthorizationGroup();

}
