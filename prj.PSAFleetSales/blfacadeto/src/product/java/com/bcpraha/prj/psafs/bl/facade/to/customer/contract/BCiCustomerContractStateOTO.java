package com.bcpraha.prj.psafs.bl.facade.to.customer.contract;

import java.util.List;

import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerContractState;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;

/**
 * <p>Title: {@link BCiCustomerContractStateOTO}</p>
 * <p>Description: Customer contract state OTO</p>
 * <p>Copyright: Copyright (c) 2014 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author roman.kunovsky
 * @date 20. 1. 2014 10:38:12
 * @version $Rev$
 *
 */
@PlTO
public interface BCiCustomerContractStateOTO extends BCiOutputDataObject {

	/**
	 * @return the customer contract state
	 */
	@NotNull
	BCnCustomerContractState getContractState();
	
	/**
	 * @return the list of available responsible user roles
	 */
	@NotNull
	List<BCnUserRole> getAvailableResponsibleUserRoleList();
	
	/**
	 * @return the default user role; can be <code>null</code>
	 */
	BCnUserRole getDefaultResponsibleUserRole();
	
	/**
	 * Indicates whether contract state is highlighted
	 * @return <code>true</code> if contract state is highlighted; otherwise <code>false</code>
	 */
	boolean isHighlighted();
	
}
