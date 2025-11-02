package com.bcpraha.prj.psafs.bl.common.to.admin.finance.document;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiFinancialApprovalDocumentTypeItemOTO}
 * </p>
 * <p>
 * Description: Financial Approval Document Type Item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 05.08.2022 14:07
 */
@PlTO(idProperty = "financialApprovalDocumentTypeId")
@BlTO
public interface BCiFinancialApprovalDocumentTypeItemOTO extends BCiOutputDataObject {

	/**
	 * Gets financial approval document type id
	 *
	 * @return financial approval document type id
	 */
	BCcDataId getFinancialApprovalDocumentTypeId();

	/**
	 * Gets financial approval document type name
	 *
	 * @return financial approval document type name
	 */
	String getFinancialApprovalDocumentTypeName();

}
