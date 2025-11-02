package com.bcpraha.prj.hdsm.bl.facade.bluelinkaktivierungsrate.job;

import org.springframework.stereotype.Service;

import com.bcpraha.common.util.report.BCiCommonReportService;
import com.bcpraha.prj.hdsm.common.to.bluelinkaktivierungsrate.BCiBluelinkAktivierungsrateFahrzeugeReportOTO;

/**
 * <p>
 * Title: {@link BCcBluelinkAktivierungsrateFahrzeugService}
 * </p>
 * <p>
 * Description: BluelinkAktivierungsrateFahrzeug Service
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author radka.kolembusova
 * @date 28.06.2023
 */
@Service
public class BCcBluelinkAktivierungsrateFahrzeugService extends BCcBluelinkAktivierungsrateFahrzeugReportService implements BCiCommonReportService<BCiBluelinkAktivierungsrateFahrzeugeReportOTO> {


    protected static final String REPORT_NAME = "BluelinkAktivierungsrate_Fahrzeuge_";
    protected static final String REPORT_EXTENSION = "xlsx";
    protected static final int REPORT_KUNDENAUFTRAGBANK_SHEET_INDEX = 0;

    protected static final int REPORT_START_DATA_ROW_INDEX = 1;



    @Override
    protected String getReportName() {
        return REPORT_NAME;
    }

    @Override
    protected String getReportExtension() {
        return REPORT_EXTENSION;
    }

    @Override
    protected int getReportKundenauftragbankSheetIndex() {
        return REPORT_KUNDENAUFTRAGBANK_SHEET_INDEX;
    }


    @Override
    protected int getReportStartDataRowIndex() {
        return REPORT_START_DATA_ROW_INDEX;
    }



}