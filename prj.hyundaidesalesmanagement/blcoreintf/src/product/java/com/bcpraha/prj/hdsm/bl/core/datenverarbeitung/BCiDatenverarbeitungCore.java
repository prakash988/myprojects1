package com.bcpraha.prj.hdsm.bl.core.datenverarbeitung;

import java.util.Date;

/**
 * <p>
 * Title: {@link BCiDatenverarbeitungCore}
 * </p>
 * <p>
 * Description: BCiDatenverarbeitungCore
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author tomas.vinkler
 * @date 1/14/2021 10:26 AM
 */
public interface BCiDatenverarbeitungCore {

	/**
	 * @return the begin date of the last data import
	 */
	Date getLastBeginSMPDataImportDate();

	/**
	 * @return return if newer source data from IT available.
	 */
	Boolean existNewerSourceDataForSMPDataImport();
}
