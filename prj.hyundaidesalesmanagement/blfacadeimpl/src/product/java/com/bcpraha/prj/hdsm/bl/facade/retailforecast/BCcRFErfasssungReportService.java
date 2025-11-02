package com.bcpraha.prj.hdsm.bl.facade.retailforecast;

import com.bcpraha.common.util.report.BCiCommonReportService;
import com.bcpraha.prj.hdsm.common.to.retailforecast.BCiRFReportOTO;
import org.springframework.stereotype.Service;

@Service
public class BCcRFErfasssungReportService extends BCcRFReportService  implements BCiCommonReportService<BCiRFReportOTO> {
    private static final String REPORT_NAME = "RF_Erfassung-Report";
    protected static final String REPORT_SCHABLONE_PROGRAM_CODE = "RF_ERFASSUNG";

    protected static final int REPORT_SHEET_RF_INDEX = 0;
    protected static final int REPORT_SHEET_START_DATA_ROW_INDEX = 8;
    protected static final int REPORT_STOCHTAG_ID = 4;
    protected static final int REPORT_COL_COUNT_BEFORE_MODEL_SET = 5;
    protected static final int REPORT_COL_COUNT_AFTER_MODELSET = 11;

    protected static final int REPORT_SHEET_HEADER_ROW_INDEX = 7;

    @Override
    protected  int getColCountBeforeModelSet() { return REPORT_COL_COUNT_BEFORE_MODEL_SET;  }

    @Override
    protected  int getColCountAfterModelSet() { return REPORT_COL_COUNT_AFTER_MODELSET; }

    @Override
    protected String getReportName() {
        return REPORT_NAME;
    }

    @Override
    protected int getDataStartIndex() {
        return REPORT_SHEET_START_DATA_ROW_INDEX;
    }

    @Override
    protected int getHeaderRowIndex() {
        return REPORT_SHEET_HEADER_ROW_INDEX;
    }

    @Override
    protected int getSheetIndex() {
        return REPORT_SHEET_RF_INDEX;
    }

    @Override
    protected String getProgramCode() {
        return REPORT_SCHABLONE_PROGRAM_CODE;
    }

    @Override
    protected int getStichTagId() {
        return REPORT_STOCHTAG_ID;
    }


}
