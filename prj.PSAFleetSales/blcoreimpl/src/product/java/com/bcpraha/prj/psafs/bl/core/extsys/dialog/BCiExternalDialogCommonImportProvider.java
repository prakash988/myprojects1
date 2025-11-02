package com.bcpraha.prj.psafs.bl.core.extsys.dialog;

import java.util.List;

import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalCommonImportProvider;
import com.bcpraha.prj.psafs.bl.core.extsys.dialog.car.BCiGlobalDialogCarData;

/**
 * <p>
 * Title: {@link BCiExternalDialogCommonImportProvider}
 * </p>
 * <p>
 * Description: External DIALOG common import provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author jan.milota
 * @date 13. 2. 2014 13:16:38
 * @version $Rev$
 */
public interface BCiExternalDialogCommonImportProvider<T> extends BCiExternalCommonImportProvider {

	/**
	 * Imports Dialog cars
	 * 
	 * @param aMandant mandant
	 * @param aCarList car data container
	 * @param aGlobalCarData The global car data
	 * @param aViolationCollector The violation collector
	 * @return <code>true</code> if data was successfully imported
	 */
	boolean importData(BCnMandant aMandant, List<T> aCarList, BCiGlobalDialogCarData aGlobalCarData, StringBuilder aViolationCollector);
}
