package com.bcpraha.prj.psafs.bl.core.customer.contract;

import com.bcpraha.common.common.BCiDocumentOTO;
import com.bcpraha.prj.psafs.bl.core.customer.contract.parser.BCiCarModelKey;
import com.bcpraha.prj.psafs.bl.core.customer.contract.parser.BCiContractConditionData;

/**
 * <p>
 * Title: {@link BCiContractConditionValidator}
 * </p>
 * <p>
 * Description: Contract condition validator.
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
 * @date Jul 21, 2014 2:02:45 PM
 */
public interface BCiContractConditionValidator {

	/**
	 * @param aParsedData parsed data
	 * @param aActualData actual data
	 * @return validation document
	 */
	BCiDocumentOTO validateConditions(
			BCiContractConditionData<? extends BCiCarModelKey> aParsedData,
			BCiContractConditionData<? extends BCiCarModelKey> aActualData);

}
