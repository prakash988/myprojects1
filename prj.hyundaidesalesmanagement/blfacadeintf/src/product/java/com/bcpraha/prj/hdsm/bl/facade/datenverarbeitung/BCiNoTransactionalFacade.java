package com.bcpraha.prj.hdsm.bl.facade.datenverarbeitung;

import com.bcpraha.prj.hdsm.common.to.datenverarbeitung.BCiDatenverarbeitungConfigurationITO;
import com.bcpraha.prj.hdsm.common.to.datenverarbeitung.BCiDatenverarbeitungProgressInfoOTO;

/**
 * <p>
 * Title: {@link BCiNoTransactionalFacade}
 * </p>
 * <p>
 * Description:  A basic interface for services which require no transactional processing of data.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Stefan Felber
 * @date 09.04 13:35:31
 */
public interface BCiNoTransactionalFacade {

	/**
	 * It starts data processing asynchronously.
	 * (The client gets response immediately. The client then regularly asks the server about the current import state.)
	 *
	 * @param aConfiguration configuration for data processing service
	 * @return process ID of the started data processing service
	 */
	String runDatenverarbeitungAsyncProcess(final BCiDatenverarbeitungConfigurationITO aConfiguration);

	/**
	 * It starts data processing.
	 *
	 * @param aConfiguration configuration for data processing service
	 * @return object with final state of the progress information
	 */
	BCiDatenverarbeitungProgressInfoOTO runDatenverarbeitung(final BCiDatenverarbeitungConfigurationITO aConfiguration);

}
