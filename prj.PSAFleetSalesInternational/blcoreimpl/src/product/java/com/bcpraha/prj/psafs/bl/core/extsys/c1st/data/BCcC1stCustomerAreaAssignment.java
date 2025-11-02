package com.bcpraha.prj.psafs.bl.core.extsys.c1st.data;

/**
 * <p>
 * Title: {@link BCcC1stCustomerAreaAssignment}
 * </p>
 * <p>
 * Description: c1st customer area assignment
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 06.10.2022 15:57
 */
public class BCcC1stCustomerAreaAssignment implements BCiC1stCustomerAreaAssignment{

	private String customerCode;
	private String customerCareUserRole;
	private String customerAreaAssignmentCode;
	private String responsibleUserIdent;
	private String responsibleUserName;
	private String customerAreaMandantCode;

	@Override
	public String getCustomerCode() {
		return customerCode;
	}

	/**
	 * @param aCustomerCode the customer code
	 */
	public void setCustomerCode(String aCustomerCode) {
		customerCode = aCustomerCode;
	}

	@Override
	public String getCustomerCareUserRole() {
		return customerCareUserRole;
	}

	/**
	 * @param aCustomerCareUserRole the customer care user role
	 */
	public void setCustomerCareUserRole(String aCustomerCareUserRole) {
		customerCareUserRole = aCustomerCareUserRole;
	}

	@Override
	public String getCustomerAreaAssignmentCode() {
		return customerAreaAssignmentCode;
	}

	/**
	 * @param aCustomerAreaAssignmentCode the customer area assignment code
	 */
	public void setCustomerAreaAssignmentCode(String aCustomerAreaAssignmentCode) {
		customerAreaAssignmentCode = aCustomerAreaAssignmentCode;
	}

	@Override
	public String getResponsibleUserIdent() {
		return responsibleUserIdent;
	}

	/**
	 * @param aResponsibleUserIdent the responsible user ident
	 */
	public void setResponsibleUserIdent(String aResponsibleUserIdent) {
		responsibleUserIdent = aResponsibleUserIdent;
	}

	@Override
	public String getResponsibleUserName() {
		return responsibleUserName;
	}

	/**
	 * @param aResponsibleUserName the responsible user name
	 */
	public void setResponsibleUserName(String aResponsibleUserName) {
		responsibleUserName = aResponsibleUserName;
	}

	@Override
	public String getCustomerAreaMandantCode() {
		return customerAreaMandantCode;
	}

	/**
	 * @param aCustomerAreaMandantCode the customer area mandant code
	 */
	public void setCustomerAreaMandantCode(String aCustomerAreaMandantCode) {
		customerAreaMandantCode = aCustomerAreaMandantCode;
	}
}
