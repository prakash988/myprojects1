package com.bcpraha.prj.psafs.bl.facade.customer.contract.workflow;

import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerContractState;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractStateOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractTypeOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCigdCustomerContractBonusITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCigdNewCustomerContractITO;

/**
 * <p>
 * Title: {@link BCcCustomerContractCreationConfigurableCommand}
 * </p>
 * <p>
 * Description: Customer contract configurable creation step implementation
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author jan.milota
 * @version $Rev$
 * @date 22. 1. 2014 16:43:14
 */
public class BCcCustomerContractCreationConfigurableCommand extends BCcCustomerContractCreationCommand {

	private final BCcDataId customerDataId;
	private final BCcDataId contractTypeId;
	private final BCnCustomerContractState contractState;
	private final BCnUserRole responsibleUserRole;

	/**
	 * Constructs {@link BCcCustomerContractCreationConfigurableCommand}
	 *
	 * @param aCustomerDataId ...
	 * @param aContractTypeId ...
	 * @param aContractState ...
	 * @param aResponsibleUserRole ...
	 */
	public BCcCustomerContractCreationConfigurableCommand(
			BCcDataId aCustomerDataId,
			BCcDataId aContractTypeId,
			BCnCustomerContractState aContractState,
			BCnUserRole aResponsibleUserRole) {

		this.customerDataId = aCustomerDataId;
		this.contractTypeId = aContractTypeId;
		this.contractState = aContractState;
		this.responsibleUserRole = aResponsibleUserRole;
	}

	@Override
	public BCcDataId provideCustomerId() {
		return this.customerDataId;
	}

	@Override
	public BCcDataId selectContractTypeId(List<BCiCustomerContractTypeOTO> aAvailableContractTypeList) {
		return this.contractTypeId;
	}

	@Override
	public BCiCustomerContractStateOTO selectCustomerContractState(List<BCiCustomerContractStateOTO> aAvailableCustomerContractStateList) {

		for (BCiCustomerContractStateOTO ccsOTO : aAvailableCustomerContractStateList) {
			if (this.contractState.equals(ccsOTO.getContractState())) {
				return ccsOTO;
			}
		}

		throw new IllegalArgumentException("[" + this.contractState.getName() + "] not found in available state list!");
	}

	@Override
	public BCnUserRole selectResponsibleUserRole(List<BCnUserRole> aAvailableResponsibleUserRoleList) {
		return this.responsibleUserRole;
	}

	@Override
	public void modifyNewCustomerContractBonusITO(BCigdCustomerContractBonusITO aNewCustomerContractBonusITO) {
	}

	@Override
	public void modifyNewCustomerContractITO(BCigdNewCustomerContractITO aNewCustomerContractITO) {
	}
}
