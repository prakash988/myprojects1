package com.bcpraha.prj.hdsm.bl.facade.common.export;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.BCiDocumentITO;
import com.bcpraha.common.common.BCiDocumentOTO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.common.util.common.BCsFileUtils;
import com.bcpraha.common.util.common.BCsObjectUtils;
import com.bcpraha.common.util.export.BCiDataExportExecutor;
import com.bcpraha.common.util.export.BCiDataExportService;
import com.bcpraha.common.util.export.BCiExportDataCommand;
import com.bcpraha.prj.hdsm.bl.facade.resource.BCiDocumentTOResolver;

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
 * @date 7.2.2013 12:34:48
 * @version $Rev: 1440 $
 */
@Service
public class BCcDataExportExecutor implements BCiDataExportExecutor<Long> {

	@Autowired
	@Qualifier("xlsExportService")
	private BCiDataExportService xlsExportService;

	@Autowired
	private BCiDocumentTOResolver documentTOResolver;

	@Override
	public Long exportData(
			final BCiExportDataFilterITO<?> aDataFilter,
			final BCcProcessTask<Long> aProcessTask,
			final BCiExportDataCommand<BCiExportDataFilterITO<?>> aDataCommand) {
		return this.exportData(this.xlsExportService, aDataFilter, aProcessTask, aDataCommand);
	}

	@Override
	public Long exportData(
			BCiDataExportService aDataExportService,
			BCiExportDataFilterITO<?> aDataFilter,
			BCcProcessTask<Long> aProcessTask,
			BCiExportDataCommand<BCiExportDataFilterITO<?>> aDataCommand) {

		BCcProcessTask<Long> processTask = aProcessTask;
		if (processTask == null) {
			processTask = BCcProcessTask.createInstance();
		}

		BCiDocumentOTO generateReport = aDataExportService.generateDataExport(
				aDataFilter,
				processTask,
				BCsObjectUtils.<BCiExportDataCommand<BCiExportDataFilterITO<?>>> castObject(aDataCommand));
		BCiDocumentITO documentForInsert = BCsFileUtils.createDocumentForInsert(generateReport);
		Long documentId = this.documentTOResolver.uploadDocument(documentForInsert);
		processTask.setData(documentId);
		return documentId;
	}

}
