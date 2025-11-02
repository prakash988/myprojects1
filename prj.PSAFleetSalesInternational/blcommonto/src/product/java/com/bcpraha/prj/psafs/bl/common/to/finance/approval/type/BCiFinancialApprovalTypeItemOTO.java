package com.bcpraha.prj.psafs.bl.common.to.finance.approval.type;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalTypeCarUtilizationType;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalTypeState;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;

/**
 * <p>
 * Title: {@link BCiFinancialApprovalTypeItemOTO}
 * </p>
 * <p>
 * Description: Financial Approval Type Item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 24.04.2022 10:47
 */
@BlTO
@PlTO(idProperty = "financialApprovalTypeId")
public interface BCiFinancialApprovalTypeItemOTO extends BCiOutputDataObject {

	/**
	 * @return financial approval type id
	 */
	BCcDataId getFinancialApprovalTypeId();

	/**
	 * @return market name
	 */
	String getMarketName();

	/**
	 * @return mandant
	 */
	BCnMandant getMandant();

	/**
	 * @return financial approval type code
	 */
	String getFinancialApprovalTypeCode();

	/**
	 * @return financial approval type name
	 */
	String getFinancialApprovalTypeName();

	/**
	 * @return the customer category names
	 */
	String getCustomerCategoryNames();

	/**
	 * @return car utilization type
	 */
	BCnFinancialApprovalTypeCarUtilizationType getCarUtilizationType();

	/**
	 * @return highest ranking
	 */
	Integer getHighestRanking();

	/**
	 * @return is used
	 */
	boolean getIsUsed();

	/**
	 * @return financial approval type state
	 */
	BCnFinancialApprovalTypeState getFinancialApprovalTypeState();

	/**
	 * @return created by user name
	 */
	String getCreatedByUserName();

	/**
	 * @return created at
	 */
	Date getCreatedAt();

	/**
	 * @return changed by user name
	 */
	String getChangedByUserName();

	/**
	 * @return changed at
	 */
	Date getChangedAt();
}
