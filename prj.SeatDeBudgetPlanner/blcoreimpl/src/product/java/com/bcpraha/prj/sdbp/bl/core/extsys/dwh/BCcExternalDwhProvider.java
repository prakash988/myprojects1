package com.bcpraha.prj.sdbp.bl.core.extsys.dwh;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.spring.orm.concurrency.BCiTransactionalConcurrencyMediator.BCnCommandType;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.prj.sdbp.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdbp.bl.common.extsys.BCnExternalSystemOperationType;
import com.bcpraha.prj.sdbp.bl.common.extsys.BCnExternalSystemType;
import com.bcpraha.prj.sdbp.bl.common.i18n.BCrgSDBPBundle;
import com.bcpraha.prj.sdbp.bl.core.extsys.common.BCcExternalCommonProvider;
import com.bcpraha.prj.sdbp.bl.core.session.BCiSessionUser;

/**
 * <p>
 * Title: {@link BCcExternalDwhProvider}
 * </p>
 * <p>
 * Description: External DWH provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 8/24/2021 11:51 AM
 */
@Service
public class BCcExternalDwhProvider extends BCcExternalCommonProvider implements BCiExternalDwhProvider {

	@Autowired
	private BCiExternalDwhImportProvider dwhImportProvider;

	@Override
	public void importExternalData(final BCiSessionUser aSessionUser, BCcProcessTask<BCcDataId> aProcessTask) {

		if (aProcessTask != null) {
			aProcessTask.setMessage(BCsLocalizator.getText(BCrgSDBPBundle.EXTSYS_MESSAGE_PROCESSING_FILES));
		}

		StringBuilder violationCollector = new StringBuilder();
		appendMessage(violationCollector, "The import has started...");

		BCcDataId externalSystemLogId = logExternalSystemOperation(
				getExternalSystemId(),
				aSessionUser.getUserId(),
				BCnExternalSystemOperationType.DATA_IMPORT,
				violationCollector.toString(),
				null
		);

		Long count = BCsCommonUtils.logDuration(
				() -> getTransactionalConcurrencyMediator().execute(
						() -> getDaoManager().getCarDAO().countExternalDwhCars(true),
						BCnCommandType.NO_TRANSACTIONAL_COMMAND,
						"DWG import - data analysis"),
				500,
				"getDaoManager().getCarDAO().countExternalDwhCar()",
				getLogger());

		appendMessage(violationCollector, "Data scanning finished! [" + count + "] entries will be processed.");
		updateExternalSystemLog(externalSystemLogId, violationCollector.toString(), null);

		importExternalPageableData(
				aSessionUser,
				aProcessTask,
				externalSystemLogId,
				count,
				dwhImportProvider,
				violationCollector,
				"DWH car import");
	}

	@Override
	protected BCnExternalSystemType getExternalSystemType() {
		return BCnExternalSystemType.DWH;
	}
}
