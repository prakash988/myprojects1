package com.bcpraha.prj.hdsm.bl.facade.datenverarbeitung;

import org.springframework.beans.factory.annotation.Autowired;

import com.bcpraha.common.spring.common.async.BCiAsyncProcessTaskExecutor;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.prj.hdsm.bl.common.system.BCnProcessType;
import com.bcpraha.prj.hdsm.bl.core.session.BCiSession;
import com.bcpraha.prj.hdsm.bl.facade.common.async.BCsProcessContextFactoryUtils;
import com.bcpraha.prj.hdsm.common.to.datenverarbeitung.BCiDatenverarbeitungConfigurationITO;
import com.bcpraha.prj.hdsm.common.to.datenverarbeitung.BCiDatenverarbeitungProgressInfoOTO;
import com.bcpraha.prj.hdsm.common.to.datenverarbeitung.BCigdDatenverarbeitungProgressInfoOTO;

/**
 * <p>
 * Title: {@link BCcNoTransactionalFacade}
 * </p>
 * <p>
 * Description:  Abstract parent of all 'no transactional' facades which are processing data (imports, exports, calculations, etc.)
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Stefan Felber
 * @date 09.04 14:33:04
 */
public abstract class BCcNoTransactionalFacade implements BCiNoTransactionalFacade {

	// There cannot be used BCiTransactionalAsyncProcessTaskExecutor, because it would start automatically a transaction.
	// But this class must not manage transactions.
	@Autowired
	private BCiAsyncProcessTaskExecutor asyncProcessExecutor;

	@Autowired
	private BCiSession session;

	/**
	 * Data processing on the highest level.
	 * This methods isn´t transactional, but it is expected that it calls several transactional methods.
	 * The aspect {@link com.bcpraha.prj.hdsm.bl.facade.common.aspect.BCcAsyncFacadeAroundAspect} is applied to this method.
	 *
	 * @param aProcessTask process task
	 * @param aConfiguration configuration for data processing service
	 * @return progress
	 */
	protected abstract BCiDatenverarbeitungProgressInfoOTO doDatenverarbeitung(
			final BCcProcessTask<BCigdDatenverarbeitungProgressInfoOTO> aProcessTask,
			final BCiDatenverarbeitungConfigurationITO aConfiguration);

	/**
	 * Before data processing can start, permissions are checked.
	 * Implementation should throw standard localized exception in case when user is not allowed to execute data processing.
	 */
	protected abstract void checkPermissionToStartDatenverarbeitung();

	/**
	 * Implementation should provide some name of async process.
	 *
	 * @return process name
	 */
	protected abstract String getAsyncProcessName();

	@Override
	public String runDatenverarbeitungAsyncProcess(BCiDatenverarbeitungConfigurationITO aConfiguration) {
		checkPermissionToStartDatenverarbeitung();

		String pId = this.asyncProcessExecutor.createAsyncProcessTask(
				(BCcProcessTask<BCigdDatenverarbeitungProgressInfoOTO> aProcess) -> doDatenverarbeitung(aProcess, aConfiguration),
				BCsProcessContextFactoryUtils.createProcessContext(
						this.session.getSessionBenutzer(),
						getAsyncProcessName(),
						true,
						BCnProcessType.DATA_IMPORT));
		return pId;
	}

	@Override
	public BCiDatenverarbeitungProgressInfoOTO runDatenverarbeitung(BCiDatenverarbeitungConfigurationITO aConfiguration) {
		checkPermissionToStartDatenverarbeitung();

		return doDatenverarbeitung(BCcProcessTask.createInstance(), aConfiguration);
	}

}
