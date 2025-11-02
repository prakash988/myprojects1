package com.bcpraha.prj.hdsm.bl.facade.kundenauftragsbank.job;

import com.bcpraha.common.util.report.BCiCommonReportService;
import com.bcpraha.prj.hdsm.common.to.kundenauftragsbank.BCiKundenauftragsbankFahrzeugeReportOTO;
import org.springframework.stereotype.Service;


/**
 * <p>
 * Title: {@link BCcKundenauftragsbankFahrzeugService}
 * </p>
 * <p>
 * Description: KundenauftragsbankFahrzeug Service
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author nishanth.valappil
 * @date 12.12.2022 22:18
 */
@Service
public class BCcKundenauftragsbankFahrzeugService extends BCcKundenauftragsbankFahrzeugReportService implements BCiCommonReportService<BCiKundenauftragsbankFahrzeugeReportOTO> {


    protected static final String REPORT_NAME = "Kundenauftragsbank_Fahrzeuge_";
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