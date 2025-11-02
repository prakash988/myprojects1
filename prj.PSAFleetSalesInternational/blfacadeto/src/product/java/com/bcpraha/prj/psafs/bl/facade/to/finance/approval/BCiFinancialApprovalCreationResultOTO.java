package com.bcpraha.prj.psafs.bl.facade.to.finance.approval;

import java.util.List;

import javax.validation.Valid;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiSkippableMessageOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.base.BCiFinancialApprovalDocumentOTO;

/**
 * <p>
 * Title: {@link BCiFinancialApprovalCreationResultOTO}
 * </p>
 * <p>
 * Description: Financial approval creation result
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 12.02.2024 15:31
 */
@PlTO
public interface BCiFinancialApprovalCreationResultOTO extends BCiOutputDataObject {

	/**
	 * @return is success
	 */
	boolean isSuccess();

	/**
	 * @return financial approval id
	 */
	BCcDataId getFinancialApprovalId();

	/**
	 * @return deal sheet document
	 */
	@Valid
	BCiFinancialApprovalDocumentOTO getProfitabilityStudyDocument();

	/**
	 * @return skippable message list
	 */
	List<BCiSkippableMessageOTO> getSkippableMessageList();

}
