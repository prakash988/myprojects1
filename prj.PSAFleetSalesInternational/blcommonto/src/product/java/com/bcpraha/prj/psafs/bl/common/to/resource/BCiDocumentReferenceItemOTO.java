package com.bcpraha.prj.psafs.bl.common.to.resource;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;

/**
 * <p>
 * Title: {@link BCiDocumentReferenceItemOTO}
 * </p>
 * <p>
 * Description: document reference item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 14.11.2022 9:28
 */
@BlTO
public interface BCiDocumentReferenceItemOTO extends BCiOutputDataObject {

	/**
	 * @return the identifier of the document
	 */
	BCcDataId getDocumentId();

	/**
	 * @return the identifier of the contact document
	 */
	BCcDataId getContactDocumentId();

	/**
	 * @return the identifier of the customer document
	 */
	BCcDataId getCustomerDocumentId();

	/**
	 * @return the identifier of the customer
	 */
	BCcDataId getCustomerId();

	/**
	 * @return the identifier of the customer report document
	 */
	BCcDataId getCustomerReportDocumentId();

	/**
	 * @return the identifier of the dealer document
	 */
	BCcDataId getDealerDocumentId();

	/**
	 * @return the identifier of the external system log
	 */
	BCcDataId getExternalSystemLogId();

	/**
	 * @return the identifier of the financial approval document
	 */
	BCcDataId getFinancialApprovalDocumentId();

	/**
	 * @return the identifier of the financial approval request message document
	 */
	BCcDataId getFinancialApprovalRequestMessageDocumentId();

	/**
	 * @return the identifier of the protocol base condition
	 */
	BCcDataId getProtocolBaseConditionId();

	/**
	 * @return the identifier of the protocol base condition history
	 */
	BCcDataId getProtocolBaseConditionHistoryId();

	/**
	 * @return identifier of protocol mass operation
	 */
	BCcDataId getProtocolMassOperationId();

	/**
	 * @return the identifier of the profitability study
	 */
	BCcDataId getProfitabilityStudyId();

	/**
	 * @return the identifier of the protocol solicitation document
	 */
	BCcDataId getProtocolSolicitationDocumentId();

}
