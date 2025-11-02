package com.bcpraha.prj.psafs.bl.facade.customer.contract.workflow;

import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerContractState;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractBonusOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCigdChangedCustomerContractITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCigdCustomerContractBonusITO;

/**
 * <p>
 * Title: {@link BCcCustomerContractStateModificationCommand}
 * </p>
 * <p>
 * Description: Customer contract state modification command
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author jan.milota
 * @date 27. 1. 2014 9:51:12
 * @version $Rev$
 */
public class BCcCustomerContractStateModificationCommand extends BCcCustomerContractModificationCommand {

	private final BCnCustomerContractState state;
	private final BCnUserRole role;

	/**
	 * Constructs {@link BCcCustomerContractStateModificationCommand}
	 * 
	 * @param aState ...
	 * @param aResponsibleUserRole ...
	 */
	public BCcCustomerContractStateModificationCommand(BCnCustomerContractState aState, BCnUserRole aResponsibleUserRole) {
		this.state = aState;
		this.role = aResponsibleUserRole;
	}

	@Override
	public void modifyCustomerContractBonusITO(
			BCigdCustomerContractBonusITO aCustomerContractBonusITO,
			BCiCustomerContractBonusOTO aCurrentData) {}

	@Override
	public void modifyChangedCustomerContractITO(
			BCigdChangedCustomerContractITO aChangedCustomerContractITO,
			BCiCustomerContractDetailOTO aCurrentData) {

		aChangedCustomerContractITO.setContractState(this.state);
		aChangedCustomerContractITO.setResponsibleUserRole(this.role);
	}
}
