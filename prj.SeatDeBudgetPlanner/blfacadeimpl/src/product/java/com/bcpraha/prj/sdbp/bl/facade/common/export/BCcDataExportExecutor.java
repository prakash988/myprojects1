package com.bcpraha.prj.sdbp.bl.facade.common.export;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.BCiDocumentITO;
import com.bcpraha.common.common.BCiDocumentOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.spring.orm.concurrency.BCiTransactionalConcurrencyMediator;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.common.util.common.BCsFileUtils;
import com.bcpraha.common.util.common.BCsObjectUtils;
import com.bcpraha.common.util.export.BCiDataExportExecutor;
import com.bcpraha.common.util.export.BCiDataExportService;
import com.bcpraha.common.util.export.BCiExportDataCommand;
import com.bcpraha.prj.sdbp.bl.facade.resource.BCiDocumentTOResolver;

/**
 * <p>
 * Title: {@link BCcDataExportExecutor}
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
 * @version $Rev: 1440 $
 * @date 7.2.2013 12:34:48
 */
@Service
public class BCcDataExportExecutor implements BCiDataExportExecutor<BCcDataId> {

	@Autowired
	@Qualifier("xlsExportService")
	private BCiDataExportService xlsExportService;

	@Autowired
	private BCiDocumentTOResolver documentTOResolver;

	@Autowired
	private BCiTransactionalConcurrencyMediator transactionalConcurrencyMediator;

	@Override
	public BCcDataId exportData(
			final BCiExportDataFilterITO<?> aDataFilter,
			final BCcProcessTask<BCcDataId> aProcessTask,
			final BCiExportDataCommand<BCiExportDataFilterITO<?>> aDataCommand) {
		return this.exportData(this.xlsExportService, aDataFilter, aProcessTask, aDataCommand);
	}

	@Override
	public BCcDataId exportData(
			BCiDataExportService aDataExportService,
			BCiExportDataFilterITO<?> aDataFilter,
			BCcProcessTask<BCcDataId> aProcessTask,
			BCiExportDataCommand<BCiExportDataFilterITO<?>> aDataCommand) {

		BCcProcessTask<BCcDataId> processTask = aProcessTask;
		if (processTask == null) {
			processTask = BCcProcessTask.createInstance();
		}

		BCiDocumentOTO generateReport = aDataExportService.generateDataExport(
				aDataFilter,
				processTask,
				BCsObjectUtils.castObject(aDataCommand));
		BCiDocumentITO documentForInsert = BCsFileUtils.createDocumentForInsert(generateReport);

		BCcDataId documentId = transactionalConcurrencyMediator.execute(
				() -> this.documentTOResolver.uploadDocument(documentForInsert, false),
				BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND,
				"Upload document");
		processTask.setData(documentId);
		return documentId;
	}

}
