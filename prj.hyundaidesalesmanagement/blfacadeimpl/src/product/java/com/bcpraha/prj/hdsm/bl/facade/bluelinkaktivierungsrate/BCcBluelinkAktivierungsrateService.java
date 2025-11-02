package com.bcpraha.prj.hdsm.bl.facade.bluelinkaktivierungsrate;

import org.springframework.stereotype.Service;

import com.bcpraha.common.util.report.BCiCommonReportService;
import com.bcpraha.prj.hdsm.common.to.bluelinkaktivierungsrate.BCiBluelinkAktivierungsrateReportOTO;

/**
 * <p>
 * Title: {@link BCcBluelinkAktivierungsrateService}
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
 * @author radka.kolembusova
 * @date 23.06.2023
 */
@Service
public class BCcBluelinkAktivierungsrateService extends BCcBluelinkAktivierungsrateReportService implements
    BCiCommonReportService<BCiBluelinkAktivierungsrateReportOTO> {

    protected static final String PLACEHOLDER_DATUM = "#DATUM#";  // replace by e.g. DD.MM.yyyy
    protected static final String PLACEHOLDER_DATUM_ERSTELLT = "#DATUM_ERSTELLT#";  // replace by e.g. 31.05.2020 07:59:09

    protected static final String REPORT_NAME = "BluelinkAktivierungsrateReport";
    protected static final String REPORT_EXTENSION = "xlsx";
    protected static final int REPORT_BLUELINK_SHEET_INDEX = 0;
    protected static final int REPORT_SHEET_HEADER_ROW_INDEX = 5;
    protected static final int REPORT_SHEET_START_DATA_ROW_INDEX = 6;
    protected static final int REPORT_NODE_TYPE_OBJECT_INDEX = 9;
    protected static final int REPORT_NODE_TYPE_COL_INDEX = 51;


    @Override
    protected  int getReportNodeTypeObjectIndex() {
        return REPORT_NODE_TYPE_OBJECT_INDEX;
    }
    @Override
    protected  int getReportNodeTypeColIndex() {
        return REPORT_NODE_TYPE_COL_INDEX;
    }

    @Override
    protected   String getPlaceholderDatum() {
        return PLACEHOLDER_DATUM;
    }
    @Override
    protected  String getPlaceholderDatumErstellt() {
        return PLACEHOLDER_DATUM_ERSTELLT;
    }

    @Override
    protected  String getReportName() {
        return REPORT_NAME;
    }

    @Override
    protected  String getReportExtension() {
        return REPORT_EXTENSION;
    }

    @Override
    protected  int getReportSheetStartDataRowIndex() {
        return REPORT_SHEET_START_DATA_ROW_INDEX;
    }

}
