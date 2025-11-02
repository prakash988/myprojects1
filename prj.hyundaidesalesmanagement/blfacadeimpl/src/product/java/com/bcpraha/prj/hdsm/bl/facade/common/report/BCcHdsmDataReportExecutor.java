package com.bcpraha.prj.hdsm.bl.facade.common.report;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.BCiDocumentITO;
import com.bcpraha.common.common.BCiDocumentOTO;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.spring.common.aop.BCiCommonAdvisedCommand;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.common.util.common.BCsFileUtils;
import com.bcpraha.common.util.report.BCiCommonReportService;
import com.bcpraha.common.util.report.BCiReportDataCommand;
import com.bcpraha.prj.hdsm.bl.core.common.BCiCommonConcurrencyAdvisor;
import com.bcpraha.prj.hdsm.bl.facade.resource.BCiDocumentTOResolver;

/**
 * <p>
 * Title: {@link BCcHdsmDataReportExecutor}
 * </p>
 * <p>
 * Description: HDSM data export executor implementation
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author jan.milota
 * @date 9. 4. 2014 17:26:41
 * @version $Rev$
 */
@Service
public class BCcHdsmDataReportExecutor implements BCiHdsmDataReportExecutor {

	@Autowired
	private BCiDocumentTOResolver documentTOResolver;

	@Autowired
	private BCiCommonConcurrencyAdvisor concurrencyAdvisor;

	@Override
	public <T extends BCiOutputDataObject> Long generateReport(
			final BCiCommonReportService<T> aReportDataService,
			final BCcProcessTask<Long> aProcessTask,
			final BCiReportDataCommand<T> aDataCommand) {

		BCcProcessTask<Long> processTask = aProcessTask;
		if (processTask == null) {
			processTask = BCcProcessTask.createInstance();
		}

		BCiDocumentOTO generatedReport = aReportDataService.generate(aDataCommand);
		final BCiDocumentITO documentForInsert = BCsFileUtils.createDocumentForInsert(generatedReport);

		Long documentId = concurrencyAdvisor.executeAdvisedWrapped(new BCiCommonAdvisedCommand<Long>() {

			@Override
			public Long execute() {
				return documentTOResolver.uploadDocument(documentForInsert);
			}

			@Override
			public String getDescription() {
				return "Report generation - insert document";
			}
		});

		processTask.setData(documentId);
		return documentId;
	}
}
