package com.bcpraha.prj.psafs.bl.facade.car.report;

import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.stereotype.Service;

import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.report.BCiReportDataCommand;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;
import com.bcpraha.prj.psafs.bl.facade.common.report.BCcAbstractPsafsJasperReportService;
import com.bcpraha.prj.psafs.bl.facade.to.car.BCiCarBonusApplicationReportDataOTO;

/**
 * <p>
 * Title: {@link BCcCarBonusApplicationReportService}
 * </p>
 * <p>
 * Description: Car bonus application report service implementation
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
 * @date 7. 4. 2014 13:57:34
 */
@Service
public class BCcCarBonusApplicationReportService extends BCcAbstractPsafsJasperReportService<BCiCarBonusApplicationReportDataOTO> implements
		BCiCarBonusApplicationReportService {

	@Override
	protected String getRootDirectory() {
		return resolveMandantDirectory("com/bcpraha/prj/psafs/bl/facade/jasperreport/carbonusapplication/");
	}

	@Override
	protected String getSubreportDirectory() {
		return getRootDirectory();
	}

	@Override
	protected String getReportTemplateFileName() {
		return "carBonusApplication.jasper";
	}

	@Override
	protected String getReportName(BCiReportDataCommand<BCiCarBonusApplicationReportDataOTO> aDataCommand) {

		BCiCarBonusApplicationReportDataOTO data = aDataCommand.getData();

		return data.getBusinessCustomerNumber()
				+ BCsLocalizator.getText(BCrgPSAFSBundle.CAR_FACADE_CARBONUSREPORT)
				+ BCsCommonUtils.formatDateTime(
				BCsDateTimeUtils.createCurrentDate(),
				"yyyyMMdd",
				LocaleContextHolder.getTimeZone(),
				LocaleContextHolder.getLocale());
	}

}
