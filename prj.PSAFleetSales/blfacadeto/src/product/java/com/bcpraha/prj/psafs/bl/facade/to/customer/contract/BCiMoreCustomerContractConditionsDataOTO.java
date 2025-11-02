package com.bcpraha.prj.psafs.bl.facade.to.customer.contract;

import java.util.List;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerContractState;

/**
 * <p>
 * Title: {@link BCiMoreCustomerContractConditionsDataOTO}
 * </p>
 * <p>
 * Description: More customer contract conditions data
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author roman.kunovsky
 * @date 12. 8. 2014 9:56:24
 * @version $Rev$
 */
@PlTO
public interface BCiMoreCustomerContractConditionsDataOTO extends BCiOutputDataObject {

	/**
	 * Indicates whether there some old car models in the previous customer contract conditions
	 * 
	 * @return <code>true</code> if some old car models exist; <code>false</code> otherwise
	 */
	boolean isOldCarModelsInPreviousConditions();

	/**
	 * @return the list of affected old car models. The list is empty if the {@link #isOldCarModelsInPreviousConditions()} is <code>false</code>.
	 */
	List<String> getAffectedCarModelNameList();

	/**
	 * @return the new recommended contract state. It's <code>null</code> if the {@link #isOldCarModelsInPreviousConditions()} is <code>false</code>.
	 */
	BCnCustomerContractState getRecommendedContractState();

}
