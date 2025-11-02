package com.bcpraha.prj.psafs.bl.core.extsys.c1st;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.spring.orm.concurrency.BCiTransactionalConcurrencyMediator;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemDataExportType;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalExportLogCommand;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;

/**
 * <p>
 * Title: {@link BCcExternalC1stExportProvider}
 * </p>
 * <p>
 * Description: External C1st Export Provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 23.09.2022 10:16
 */
@Component
public class BCcExternalC1stExportProvider extends BCcCommonExternalC1stExportProvider {

	@Autowired
	private BCcExternalC1stCustomerExportProvider externalC1stCustomerExportProvider;

	@Autowired
	private BCcExternalC1stProtocolRequestExportProvider protocolRequestExportProvider;

	@Autowired
	private BCcExternalC1stProtocolExportProvider externalC1stProtocolExportProvider;

	/**
	 * @param aSessionUser session user
	 * @param aMarketId market id
	 * @param aExportType export type
	 * @param aExportLogCommand export log command
	 */
	public void exportData(
			BCiSessionUser aSessionUser,
			BCcDataId aMarketId,
			BCnExternalSystemDataExportType aExportType,
			BCiExternalExportLogCommand aExportLogCommand) {

		getTransactionalConcurrencyMediator().execute(() -> {
					externalC1stCustomerExportProvider.exportData(aSessionUser, aMarketId, aExportType, aExportLogCommand);
					protocolRequestExportProvider.exportData(aSessionUser, aMarketId, aExportType, aExportLogCommand);
					externalC1stProtocolExportProvider.exportData(aSessionUser, aMarketId, aExportType, aExportLogCommand);
				}, BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND,
				"C1st export");

	}
}
