package com.bcpraha.prj.psafs.bl.facade.customer.contract.workflow;

import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractBonusOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCigdChangedCustomerContractITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCigdCustomerContractBonusITO;

/**
 * <p>
 * Title: {@link BCcCustomerContractResponsibleUserRoleModificationCommand}
 * </p>
 * <p>
 * Description: Customer contract responsible user role modification command implementation
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author jan.milota
 * @date 27. 1. 2014 11:26:02
 * @version $Rev$
 *
 */
public class BCcCustomerContractResponsibleUserRoleModificationCommand extends BCcCustomerContractModificationCommand {

	private final BCnUserRole role;

	/**
	 * Constructs {@link BCcCustomerContractResponsibleUserRoleModificationCommand}
	 * @param aRole ...
	 */
	public BCcCustomerContractResponsibleUserRoleModificationCommand(BCnUserRole aRole){
		this.role = aRole;
	}
	
	@Override
	public void modifyCustomerContractBonusITO(
			BCigdCustomerContractBonusITO aCustomerContractBonusITO,
			BCiCustomerContractBonusOTO aCurrentData) {
	}

	@Override
	public void modifyChangedCustomerContractITO(
			BCigdChangedCustomerContractITO aChangedCustomerContractITO,
			BCiCustomerContractDetailOTO aCurrentData) {
		
		aChangedCustomerContractITO.setResponsibleUserRole(this.role);
	}

}
