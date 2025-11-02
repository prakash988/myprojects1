package com.bcpraha.prj.psafs.bl.facade.contact.report;

import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.stereotype.Service;

import com.bcpraha.common.util.report.BCiReportDataCommand;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.facade.common.report.BCcAbstractPsafsJasperReportService;
import com.bcpraha.prj.psafs.bl.facade.to.contact.report.BCiContactFrequencyReportDataOTO;

/**
 * <p>
 * Title: {@link BCcContactFrequencyReportService}
 * </p>
 * <p>
 * Description: Contact frequency report service implementation
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author jan.milota
 * @version $Rev$
 * @date Jun 26, 2014 1:27:44 PM
 */
@Service
public class BCcContactFrequencyReportService extends BCcAbstractPsafsJasperReportService<BCiContactFrequencyReportDataOTO> implements
		BCiContactFrequencyReportService {

	@Override
	protected String getReportTemplateFileName() {
		return "contactFrequency.jasper";
	}

	@Override
	protected String getReportName(BCiReportDataCommand<BCiContactFrequencyReportDataOTO> aDataCommand) {
		return "Kontaktfrequenz-KAM_"
				+ BCsCommonUtils.formatDateTime(
				aDataCommand.getData().getExportDate(),
				"yyyyMMdd-HHmmss",
				LocaleContextHolder.getTimeZone(),
				LocaleContextHolder.getLocale());
	}

	@Override
	protected String getRootDirectory() {
		return "com/bcpraha/prj/psafs/bl/facade/jasperreport/contactfrequency/";
	}

	@Override
	protected String getSubreportDirectory() {
		return getRootDirectory();
	}

	@Override
	protected BCnReportExporterDescriptor getExporterDescriptor() {
		return BCnReportExporterDescriptor.XLS;
	}
}
