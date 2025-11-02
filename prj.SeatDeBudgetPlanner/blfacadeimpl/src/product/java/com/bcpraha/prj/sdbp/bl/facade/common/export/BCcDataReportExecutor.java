package com.bcpraha.prj.sdbp.bl.facade.common.export;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.BCiDocumentITO;
import com.bcpraha.common.common.BCiDocumentOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.spring.orm.concurrency.BCiTransactionalConcurrencyMediator;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.common.util.common.BCsFileUtils;
import com.bcpraha.common.util.report.BCiCommonReportService;
import com.bcpraha.common.util.report.BCiDataReportExecutor;
import com.bcpraha.common.util.report.BCiReportDataCommand;
import com.bcpraha.prj.sdbp.bl.facade.resource.BCiDocumentTOResolver;

/**
 * <p>
 * Title: {@link BCcDataReportExecutor}
 * </p>
 * <p>
 * Description: Common data export executor implementation.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.zakutny
 * @version $Rev: 1011 $
 * @date 7.2.2013 12:34:48
 */
@Service
public class BCcDataReportExecutor implements BCiDataReportExecutor<BCcDataId> {

	@Autowired
	private BCiDocumentTOResolver documentTOResolver;

	@Autowired
	private BCiTransactionalConcurrencyMediator transactionalConcurrencyMediator;

	@Override
	public <T extends BCiOutputDataObject> BCcDataId generateReport(
			final BCiCommonReportService<T> aReportDataService,
			final BCcProcessTask<BCcDataId> aProcessTask,
			final BCiReportDataCommand<T> aDataCommand) {

		BCcProcessTask<BCcDataId> processTask = aProcessTask;
		if (processTask == null) {
			processTask = BCcProcessTask.createInstance();
		}

		BCiDocumentOTO generatedReport = aReportDataService.generate(aDataCommand);
		final BCiDocumentITO documentForInsert = BCsFileUtils.createDocumentForInsert(generatedReport);

		BCcDataId documentId = transactionalConcurrencyMediator.execute(
				() -> documentTOResolver.uploadDocument(documentForInsert, false),
				BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND,
				"Report generation - insert document");

		processTask.setData(documentId);
		return documentId;
	}

}