package com.bcpraha.prj.psafs.bl.facade.to.finance.approval.type;

import java.util.List;

import javax.validation.Valid;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalTypeCarUtilizationType;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalTypeState;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiFinancialApprovalTypeITO}
 * </p>
 * <p>
 * Description: Financial Approval Type ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 24.04.2022 11:10
 */
@PlTO
public interface BCiFinancialApprovalTypeITO extends BCiInputDataObject {

	/**
	 * @return transaction id (not null in create mode)
	 */
	@Nullable(false)
	BCcDataId getTransactionId();

	/**
	 * @return type name
	 */
	@Nullable(BCcgTOConstraintMetadata.DFA_FINANCIAL_APPROVAL_TYPE_ENTITY.FINANCIAL_APPROVAL_TYPE_NAME_NULLABLE)
	String getFinancialApprovalTypeName();

	/**
	 * @return financial approval type state
	 */
	@Nullable(BCcgTOConstraintMetadata.DFA_FINANCIAL_APPROVAL_TYPE_VERSION_ENTITY.FINANCIAL_APPROVAL_TYPE_STATE_NULLABLE)
	BCnFinancialApprovalTypeState getFinancialApprovalTypeState();

	/**
	 * @return car utilization
	 */
	@Nullable(BCcgTOConstraintMetadata.DFA_FINANCIAL_APPROVAL_TYPE_ENTITY.CAR_UTILIZATION_TYPE_NULLABLE)
	BCnFinancialApprovalTypeCarUtilizationType getCarUtilizationType();

	/**
	 * @return financial approval type customer category id list
	 */
	@Valid
	List<BCcDataId> getFinancialApprovalCustomerCategoryIdList();

}
