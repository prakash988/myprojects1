package com.bcpraha.prj.psafs.bl.core.extsys.arcad;

import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.core.extsys.arcad.dealer.BCiArcadDealer;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalCommonImportProvider;

/**
 * <p>
 * Title: {@link BCiExternalArcadImportProvider}
 * </p>
 * <p>
 * Description: External arcad import provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author jan.milota
 * @date 9. 12. 2013 10:14:44
 * @version $Rev$
 */
public interface BCiExternalArcadImportProvider extends BCiExternalCommonImportProvider {

	/**
	 * @param aMandant the mandant of the dealer
	 * @param aDealer the dealer data to import
	 * @param aViolationCollector The violation collector
	 * @return true if the import was successful
	 */
	boolean importData(BCnMandant aMandant, BCiArcadDealer aDealer, StringBuilder aViolationCollector);
}