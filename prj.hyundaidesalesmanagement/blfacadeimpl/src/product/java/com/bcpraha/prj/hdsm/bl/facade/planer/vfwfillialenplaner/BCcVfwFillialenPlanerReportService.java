package com.bcpraha.prj.hdsm.bl.facade.planer.vfwfillialenplaner;

import org.springframework.stereotype.Service;

import com.bcpraha.common.util.report.BCiCommonReportService;
import com.bcpraha.prj.hdsm.bl.common.planer.BCnModellSetGruppe;
import com.bcpraha.prj.hdsm.bl.facade.planer.BCcAbstractPlaner2020PlusReportService;
import com.bcpraha.prj.hdsm.common.to.planer.report.BCiPlanerReportOTO;

/**
 * <p>
 * Title: {@link BCcVfwFillialenPlanerReportService}
 * </p>
 * <p>
 * Description: Vfw Fillialen Planer Report Service
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author nishanth.valappil
 * @date 18-02-2022 16:34
 */
@Service
public class BCcVfwFillialenPlanerReportService extends BCcAbstractPlaner2020PlusReportService
		implements BCiCommonReportService<BCiPlanerReportOTO> {

	private static final String REPORT_NAME = "VFW-Filialen-Report";
	private static final BCnModellSetGruppe REPORT_MODELL_SET_GRUPPE = BCnModellSetGruppe.VFW_FILLIALEN;
	private static final int REPORT_MODEL_GROUP_START_INDEX = 25;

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

}