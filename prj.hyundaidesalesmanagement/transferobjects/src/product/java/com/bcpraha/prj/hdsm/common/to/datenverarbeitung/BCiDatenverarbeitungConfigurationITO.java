package com.bcpraha.prj.hdsm.common.to.datenverarbeitung;

import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;

/**
 * <p>
 * Title: {@link BCiDatenverarbeitungConfigurationITO}
 * </p>
 * <p>
 * Description: Transfer object to be used to configure Datenverarbeitung process from outside.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Stefan Felber
 * @date 09.04 15:15:47
 */
@BlTO
public interface BCiDatenverarbeitungConfigurationITO extends BCiInputDataObject {

	/**
	 * It is possible to restrict the maximal amount of the records that has to be processed.
	 * This restriction is passed to the implementation of record processing service which is responsible itself to implement it.
	 * If the value is null, this restriction should be ignored.
	 *
	 * @return maximal amount of records that might be processed at once.
	 */
	Integer getMaxCountOfRecordsToBeProcessed();
}
