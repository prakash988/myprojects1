package com.bcpraha.prj.psafs.bl.facade.customer.contract;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.filter.BCcFilterBinaryCondition;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerContractState;
import com.bcpraha.prj.psafs.bl.common.param.BCcCommonTestParameter;
import com.bcpraha.prj.psafs.bl.common.system.BCiUserTestParameter;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;

/**
 * <p>
 * Title: {@link BCcCustomerContractTestParameter}
 * </p>
 * <p>
 * Description: Customer contract facade test parameter implementation
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author jan.milota
 * @date 15. 1. 2014 10:46:43
 * @version $Rev$
 */
public class BCcCustomerContractTestParameter extends BCcCommonTestParameter implements BCiCustomerContractTestParameter {

	private final BCnUserRole customerContractOverviewResponsibleUserRole;
	private final BCcDataId customerContractOverviewSalesAreaResponsibleUserId;
	private final BCcFilterBinaryCondition<?> customerContractFilterCondition;
	private final Integer expectedContractCount;
	private final BCcDataId customerContractId;
	private final BCcDataId customerContractPeriodId;
	private final BCcDataId customerId;
	private final Date newCustomerContractValidSince;
	private final Date newCustomerContractValidUntil;
	private final BCcDataId customerContractTypeId;
	private final BCnCustomerContractState customerContractState;
	private final BCcDataId carLineId;
	private final BCiCustomerContractExpectedExceptions expectedExceptions;

	/**
	 * Constructs {@link BCcCustomerContractTestParameter}
	 *
	 * @param aUser Test user
	 * @param aCustomerContractOverviewResponsibleUserRole ...
	 * @param aCustomerContractOverviewSalesAreaResponsibleUserId ...
	 * @param aCustomerContractFilterCondition ...
	 * @param aExpectedContractCount ...
	 * @param aCustomerContractId ...
	 * @param aCustomerContractPeriodId ...
	 * @param aCustomerId ...
	 * @param aNewCustomerContractValidSince ...
	 * @param aNewCustomerContractValidUntil ...
	 * @param aCustomerContractTypeId ...
	 * @param aCustomerContractState ...
	 * @param aCarLineId ...
	 * @param aExpectedExceptions ...
	 */
	public BCcCustomerContractTestParameter(
			BCiUserTestParameter aUser,
			BCnUserRole aCustomerContractOverviewResponsibleUserRole,
			BCcDataId aCustomerContractOverviewSalesAreaResponsibleUserId,
			BCcFilterBinaryCondition<?> aCustomerContractFilterCondition,
			Integer aExpectedContractCount,
			BCcDataId aCustomerContractId,
			BCcDataId aCustomerContractPeriodId,
			BCcDataId aCustomerId,
			Date aNewCustomerContractValidSince,
			Date aNewCustomerContractValidUntil,
			BCcDataId aCustomerContractTypeId,
			BCnCustomerContractState aCustomerContractState,
			BCcDataId aCarLineId,
			BCiCustomerContractExpectedExceptions aExpectedExceptions) {

		super(aUser);
		this.customerContractOverviewResponsibleUserRole = aCustomerContractOverviewResponsibleUserRole;
		this.customerContractOverviewSalesAreaResponsibleUserId = aCustomerContractOverviewSalesAreaResponsibleUserId;
		this.customerContractFilterCondition = aCustomerContractFilterCondition;
		this.expectedContractCount = aExpectedContractCount;
		this.customerContractId = aCustomerContractId;
		this.customerContractPeriodId = aCustomerContractPeriodId;
		this.customerId = aCustomerId;
		this.newCustomerContractValidSince = aNewCustomerContractValidSince;
		this.newCustomerContractValidUntil = aNewCustomerContractValidUntil;
		this.customerContractTypeId = aCustomerContractTypeId;
		this.customerContractState = aCustomerContractState;
		this.carLineId = aCarLineId;
		this.expectedExceptions = aExpectedExceptions;
	}

	@Override
	public BCiCustomerContractExpectedExceptions getExpectedExceptions() {
		return this.expectedExceptions;
	}

	@Override
	public BCnUserRole getCustomerContractOverviewResponsibleUserRole() {
		return this.customerContractOverviewResponsibleUserRole;
	}

	@Override
	public BCcDataId getCustomerContractOverviewSalesAreaResponsibleUserId() {
		return this.customerContractOverviewSalesAreaResponsibleUserId;
	}

	@Override
	public BCcFilterBinaryCondition<?> getCustomerContractFilterCondition() {
		return this.customerContractFilterCondition;
	}

	@Override
	public Integer getExpectedCustomerContractCount() {
		return this.expectedContractCount;
	}

	@Override
	public BCcDataId getCustomerContractId() {
		return this.customerContractId;
	}

	@Override
	public BCcDataId getCustomerContractPeriodId() {
		return this.customerContractPeriodId;
	}

	@Override
	public BCcDataId getCustomerId() {
		return this.customerId;
	}

	@Override
	public Date getNewCustomerContractValidSince() {
		return this.newCustomerContractValidSince;
	}

	@Override
	public Date getNewCustomerContractValidUntil() {
		return this.newCustomerContractValidUntil;
	}

	@Override
	public BCcDataId getCustomerContractTypeId() {
		return this.customerContractTypeId;
	}

	@Override
	public BCnCustomerContractState getCustomerContractState() {
		return this.customerContractState;
	}

	@Override
	public BCcDataId getCarLineId() {
		return carLineId;
	}

}
