package com.bcpraha.prj.psafs.bl.facade.to.finance.approval.request;

import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiFinancialApprovalRequestMessageITO}
 * </p>
 * <p>
 * Description: New financial approval request message ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 20.05.2022 10:48
 */
@PlTO
public interface BCiFinancialApprovalRequestMessageITO extends BCiInputDataObject {

	/**
	 * @return message
	 */
	@Nullable(BCcgTOConstraintMetadata.DFA_FINANCIAL_APPROVAL_REQUEST_MESSAGE_ENTITY.MESSAGE_NULLABLE)
	String getMessage();

	/**
	 * @return document list
	 */
	@Nullable(value = true)
	List<BCcDataId> getDocumentIdList();

}
