package com.bcpraha.prj.psafs.bl.facade.to.customer.contract;

import java.util.List;

import javax.validation.Valid;

import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;

/**
 * <p>
 * Title: {@link BCiCurrentCustomerContractDetailOTO}
 * </p>
 * <p>
 * Description: The current customer contract OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2015 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 25. 11. 2015 13:03:03
 * @version $Rev$
 */
@PlTO
public interface BCiCurrentCustomerContractDetailOTO extends BCiCustomerContractInfoOTO {

	/**
	 * Gets the list of the car models within the contract
	 * 
	 * @return the list of the car models within the contract
	 */
	@Valid
	List<BCiCustomerContractCarModelBonusInfoOTO> getCarModelBonusList();

	/**
	 * Indicates whether "customer contract Appendix A report" can be generated or not
	 * 
	 * @return permission level for the "customer contract Appendix A report" generation
	 */
	BCnPermissionLevel getCurrentCustomerContractAppendixAReportGenerationPermissionLevel();

	/**
	 * Indicates whether "customer contract employee certificate" can be created or not
	 * 
	 * @return permission level for the "customer contract employee certificate" creation
	 */
	BCnPermissionLevel getCustomerContractEmployeeCertificateCreationPermissionLevel();

}
