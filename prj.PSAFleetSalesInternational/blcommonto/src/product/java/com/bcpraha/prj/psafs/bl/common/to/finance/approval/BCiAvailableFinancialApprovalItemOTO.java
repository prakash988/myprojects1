package com.bcpraha.prj.psafs.bl.common.to.finance.approval;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiAvailableFinancialApprovalItemOTO}
 * </p>
 * <p>
 * Description: Available financial approval item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.jurcik
 * @date 21.08.2024 13:45
 */
@BlTO
@PlTO(idProperty = "financialApprovalId")
public interface BCiAvailableFinancialApprovalItemOTO extends BCiOutputDataObject {

	/**
	 * @return Financial approval id
	 */
	BCcDataId getFinancialApprovalId();

	/**
	 * @return customer id
	 */
	BCcDataId getCustomerId();

	/**
	 * @return the customerCode
	 */
	String getCustomerCode();

	/**
	 * @return customer national identifier
	 */
	String getCustomerNationalIdent();

	/**
	 * @return customer legal name
	 */
	String getCustomerLegalName();

	/**
	 * @return protocol id
	 */
	BCcDataId getProtocolId();

	/**
	 * @return protocol code
	 */
	String getProtocolCode();

	/**
	 * @return profitability study code
	 */
	String getProfitabilityStudyCode();

	/**
	 * @return financial approval code
	 */
	String getFinancialApprovalCode();

	/**
	 * @return the changedByUserName
	 */
	String getChangedByUserName();

	/**
	 * @return changed at
	 */
	Date getChangedAt();
}
