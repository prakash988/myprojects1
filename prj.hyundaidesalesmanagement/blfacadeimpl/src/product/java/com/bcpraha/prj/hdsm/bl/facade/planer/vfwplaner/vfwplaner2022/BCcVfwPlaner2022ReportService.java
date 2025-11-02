package com.bcpraha.prj.hdsm.bl.facade.planer.vfwplaner.vfwplaner2022;

import org.springframework.stereotype.Service;

import com.bcpraha.common.util.report.BCiCommonReportService;
import com.bcpraha.prj.hdsm.bl.common.planer.BCnModellSetGruppe;
import com.bcpraha.prj.hdsm.bl.facade.planer.BCcAbstractPlaner2020PlusReportService;
import com.bcpraha.prj.hdsm.common.to.planer.report.BCiPlanerReportOTO;

/**
 * <p>
 * Title: {@link BCcVfwPlaner2022ReportService}
 * </p>
 * <p>
 * Description: TODO: Add description
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vaclav.pustejovsky
 * @date 06.01.2022 11:18
 */

@Service
public class BCcVfwPlaner2022ReportService  extends BCcAbstractPlaner2020PlusReportService
		implements BCiCommonReportService<BCiPlanerReportOTO> {

	private static final String REPORT_NAME = "VFW-Report";
	private static final BCnModellSetGruppe REPORT_MODELL_SET_GRUPPE = BCnModellSetGruppe.VFW;
	private static final int REPORT_MODEL_GROUP_START_INDEX = 23;
	//private static final int REPORT_UBERSICHT_GESAMT_START_IDNEX = 51;

	@Override
	protected String getReportName() {
		return REPORT_NAME;
	}

	@Override
	protected BCnModellSetGruppe getReportModellSetGruppe() {
		return REPORT_MODELL_SET_GRUPPE;
	}

	@Override
	protected int getModelGroupStartIndex() {
		return REPORT_MODEL_GROUP_START_INDEX;
	}

	/*@Override
	protected int getUbersichtGesamtStartIndex() {
		return REPORT_UBERSICHT_GESAMT_START_IDNEX;
	}*/
}
