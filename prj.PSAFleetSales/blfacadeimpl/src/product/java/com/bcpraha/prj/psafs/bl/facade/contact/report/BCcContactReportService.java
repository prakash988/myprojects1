package com.bcpraha.prj.psafs.bl.facade.contact.report;

import java.util.Date;

import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.stereotype.Service;

import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.report.BCiReportDataCommand;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.facade.common.report.BCcAbstractPsafsJasperReportService;
import com.bcpraha.prj.psafs.bl.facade.to.contact.report.BCiContactReportDataOTO;

/**
 * <p>
 * Title: {@link BCcContactReportService}
 * </p>
 * <p>
 * Description: Closed contact report service implementation.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.zakutny
 * @version $Rev: 601 $
 * @date 13.5.2013 14:52:04
 */
@Service
public class BCcContactReportService extends BCcAbstractPsafsJasperReportService<BCiContactReportDataOTO> implements
		BCiContactReportService {

	@Override
	protected String getRootDirectory() {
		return "com/bcpraha/prj/psafs/bl/facade/jasperreport/contact/";
	}

	@Override
	protected String getSubreportDirectory() {
		return getRootDirectory();
	}

	@Override
	protected String getReportTemplateFileName() {
		return "contact.jasper";
	}

	@Override
	protected String getReportName(BCiReportDataCommand<BCiContactReportDataOTO> aDataCommand) {
		Date contactStartDate = BCsDateTimeUtils.createCurrentDate();
		return "Kontaktbericht_"
				+ BCsCommonUtils.formatDateTime(
				contactStartDate,
				"yyyyMMdd-HHmmss",
				LocaleContextHolder.getTimeZone(),
				LocaleContextHolder.getLocale());
	}

}
