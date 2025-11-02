package com.bcpraha.prj.hdsm.bl.facade.datenverarbeitung;

import java.util.concurrent.CopyOnWriteArrayList;

import com.bcpraha.prj.hdsm.common.to.datenverarbeitung.BCcgdDatenverarbeitungProgressInfoOTO;
import com.bcpraha.prj.hdsm.common.to.datenverarbeitung.BCiDatenverarbeitungProgressInfoOTO;
import com.bcpraha.prj.hdsm.common.to.datenverarbeitung.BCigdDatenverarbeitungProgressInfoOTO;

/**
 * <p>
 * Title: {@link BCsDatenverarbeitungFacadeHelper}
 * </p>
 * <p>
 * Description: Helper methods for the Datenverarbeitung facade methods.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Stefan Felber
 * @date 09.04.2019 7:18 AM
 */
public class BCsDatenverarbeitungFacadeHelper {

	/**
	 * @return initialize {@link BCiDatenverarbeitungProgressInfoOTO}
	 */
	public static BCigdDatenverarbeitungProgressInfoOTO initDatenverarbeitungProgressInfoOto() {
		BCigdDatenverarbeitungProgressInfoOTO item = new BCcgdDatenverarbeitungProgressInfoOTO();
		reinitDatenverarbeitungProgressInfoOto(item);
		return item;
	}

	/**
	 * @param aOto TO to be reinitialized to default state
	 */
	public static void reinitDatenverarbeitungProgressInfoOto(final BCigdDatenverarbeitungProgressInfoOTO aOto) {
		aOto.setCountOfAllWaitingToProcess(0);
		aOto.setCountOfAllManagedRecords(0);
		aOto.setCountOfIgnored(0);
		aOto.setCountOfErrors(0);
		aOto.setProcessTaskDataList(new CopyOnWriteArrayList<>());
		aOto.setErrorMessage(null);
		aOto.setStartDate(null);
		aOto.setIdDatenverarbeitung(null);
	}

}
