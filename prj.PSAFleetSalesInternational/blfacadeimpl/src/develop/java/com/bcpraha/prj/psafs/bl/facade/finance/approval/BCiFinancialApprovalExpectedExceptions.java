package com.bcpraha.prj.psafs.bl.facade.finance.approval;

import com.bcpraha.common.test.param.BCiExpectedExceptions;

/**
 * <p>
 * Title: {@link BCiFinancialApprovalExpectedExceptions}
 * </p>
 * <p>
 * Description: Financial Approval Expected Exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 20.04.2022 16:01
 */
public interface BCiFinancialApprovalExpectedExceptions extends BCiExpectedExceptions {

	/**
	 * @return expected financial approval authorization overview viewing exception
	 */
	Class<?> getExpectedFinancialApprovalAuthorizationOverviewViewingException();

	/**
	 * @return expected financial approval authorization groups finding exception
	 */
	Class<?> getExpectedFinancialApprovalAuthorizationGroupsFindingException();

	/**
	 * @return expected financial approval report generation exception
	 */
	Class<?> getExpectedFinancialApprovalReportGenerationException();

	/**
	 * @return expected financial approval detail for new viewing exception
	 */
	Class<?> getExpectedFinancialApprovalDetailForNewViewingException();

	/**
	 * @return expected financial approval base data viewing exception
	 */
	Class<?> getExpectedFinancialApprovalBaseDataViewingException();

	/**
	 * @return expected financial approval base data modification exception
	 */
	Class<?> getExpectedFinancialApprovalValidationException();

	/**
	 * @return expected financial approval state modification exception
	 */
	Class<?> getExpectedFinancialApprovalStateModificationException();

	/**
	 * @return expected get available mandant list exception
	 */
	Class<?> getExpectedGetAvailableMandantListException();

	/**
	 * @return expected get available responsible user list exception
	 */
	Class<?> getExpectedGetAvailableResponsibleUserListException();

	/**
	 * @return expected get available financial approval sales type list exception
	 */
	Class<?> getExpectedGetAvailableFinancialApprovalSalesTypeListException();

	/**
	 * @return expected get available financial approval group list exception
	 */
	Class<?> getExpectedGetAvailableFinancialApprovalGroupListException();

	/**
	 * @return expected get available protocol financing type list exception
	 */
	Class<?> getExpectedGetAvailableProtocolFinancingTypeListException();

	/**
	 * @return expected get available financial approval customer category list exception
	 */
	Class<?> getExpectedGetAvailableFinancialApprovalCustomerCategoryListException();

	/**
	 * @return expected get available financial approval car segment list exception
	 */
	Class<?> getExpectedGetAvailableFinancialApprovalCarSegmentListException();

	/**
	 * @return expected get available filter market name list exception
	 */
	Class<?> getExpectedGetAvailableFilterMarketNameListException();

	/**
	 * @return expected get available filter mandant name list exception
	 */
	Class<?> getExpectedGetAvailableFilterMandantListException();
}
