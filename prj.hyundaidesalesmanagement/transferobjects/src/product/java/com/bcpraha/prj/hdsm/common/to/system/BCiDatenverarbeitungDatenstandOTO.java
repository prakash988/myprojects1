package com.bcpraha.prj.hdsm.common.to.system;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiDatenverarbeitungDatenstandOTO}
 * </p>
 * <p>
 * Description: Datenverarbeitung datenstand
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 7/22/2019 10:23 AM
 */
@PlTO
public interface BCiDatenverarbeitungDatenstandOTO extends BCiOutputDataObject {

	/**
	 * @return State of the source data. It means a timestamp that the source come from.
	 */
	Date getLastImportedDatenstand();

	/**
	 * @return When exactly IT prepared the last in the meantime already imported data for the import in HMD SMS.
	 */
	Date getTimestampWhenLastImportedDatenstandWasPreparedForImportByHmdIt();

	/**
	 * @return When exactly HMD SMS imported the last prepared source data for the first time.
	 */
	Date getTimestampWhenLastImportedDatenstandWasImportedForTheFirstTime();

	/**
	 * @return Timestamp of newer Datenstand that has not been imported yet
	 */
	Date getNewerNotImportedDatenstand();

	/**
	 *
	 * @return Timestamp when exactly was the newer Datenstand prepared by IT (it means the newest Datenstand that has not been imported yet).
	 */
	Date getTimestampWhenNewerNotImportedDatenstandWasPreparedForImportByHmdIt();

	/**
	 * @return Information whether the user has to be informed about a newer Datenstand in the header. It means a Datenstand that has not been imported yet.
	 */
	Boolean getShowInformationABoutNewerNotImportedDatenstandDirectlyInTheHeader();


//	/**
//	 * Get Datenverarbeitung Datenstad
//	 *
//	 * @return Datenverarbeitung Datenstad
//	 */
//	Date getDatenstand();
}
