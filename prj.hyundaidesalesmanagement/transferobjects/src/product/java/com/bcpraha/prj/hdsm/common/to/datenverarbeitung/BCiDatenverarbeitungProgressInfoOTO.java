package com.bcpraha.prj.hdsm.common.to.datenverarbeitung;

import java.util.Date;
import java.util.List;

import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;

/**
 * <p>
 * Title: {@link BCiDatenverarbeitungProgressInfoOTO}
 * </p>
 * <p>
 * Description: OTO with information about the data processing progress (how many records have been
 * processed, amount of errors, ... all messages that have to be shown in the log up to now...)
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Stefan Felber
 * @date 09.04 15:27:01
 */
@BlTO
public interface BCiDatenverarbeitungProgressInfoOTO extends BCiInputDataObject {

	/**
	 * @return Count of all records waiting for the processing.
	 */
	Integer getCountOfAllWaitingToProcess();

	/**
	 * @return count of records that the system tried to import (incl. failed records).
	 */
	Integer getCountOfAllManagedRecords();

	/**
	 * @return Count of records that were ignored by the data processing
	 */
	Integer getCountOfIgnored();

	/**
	 * @return Count of errors that happen during the data processing
	 */
	Integer getCountOfErrors();

	/**
	 * @return starting timestamp of the data processing
	 */
	Date getStartDate();

	/**
	 * @return information about an error that happened during the processing. Just this string is sent to PL because in case of error the
	 * 		sending is stopped immediately.
	 */
	String getErrorMessage();

	/**
	 * @return ID of the running Datenverarbeitung. It might be null during the data processing, but when the data processing is going to be finished
	 * 		it has to be set.
	 */
	Long getIdDatenverarbeitung();

	/**
	 * @return data list
	 */
	List<BCiDatenverarbeitungMeldungOTO> getProcessTaskDataList();
}
