package com.bcpraha.prj.psafs.bl.core.extsys.opv;

import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.to.extsys.BCiOpvRequestValidationResultOTO;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalCommonProvider;

/**
 * <p>
 * Title: {@link BCiExternalOpvProvider}
 * </p>
 * <p>
 * Description: External OPV provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author roman.kunovsky
 * @date 20. 1. 2015 14:08:20
 * @version $Rev$
 */
public interface BCiExternalOpvProvider extends BCiExternalCommonProvider {

	/**
	 * Validates the OPV request
	 * 
	 * @param aMandant the mandant
	 * @param aDealerNumber the dealer number
	 * @return the validation result
	 */
	BCiOpvRequestValidationResultOTO validateOpvRequest(BCnMandant aMandant, String aDealerNumber);

}
