package com.bcpraha.prj.hdsm.bl.facade.kundenauftragsbank;

import com.bcpraha.common.util.report.BCiCommonReportService;
import com.bcpraha.prj.hdsm.bl.common.kundenauftragsbank.BCnKundenauftragsbankNodeTyp;
import com.bcpraha.prj.hdsm.common.to.kundenauftragsbank.BCiKundenauftragsbankReportOTO;
import org.springframework.stereotype.Service;

/**
 * <p>
 * Title: {@link BCcKundenauftragbankService}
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
 * @author nishanth.valappil
 * @date 09.11.2022 12:57
 */
@Service
public class BCcKundenauftragbankService extends BCcKundenauftragsbankReportService implements BCiCommonReportService<BCiKundenauftragsbankReportOTO> {

    protected static final String PLACEHOLDER_DATUM = "#DATUM#";  // replace by e.g. DD.MM.yyyy
    protected static final String PLACEHOLDER_DATUM_ERSTELLT = "#DATUM_ERSTELLT#";  // replace by e.g. 31.05.2020 07:59:09
    protected static final String PLACEHOLDER_MONAT1 = "#MONAT1#";
    protected static final String PLACEHOLDER_MONAT2 = "#MONAT2#";
    protected static final String PLACEHOLDER_MONAT3 = "#MONAT3#";

    protected static final String REPORT_NAME = "KundenauftragsbankReport";
    protected static final String REPORT_EXTENSION = "xlsx";
    protected static final int REPORT_KUNDENAUFTRAGBANK_SHEET_INDEX = 0;
    protected static final int REPORT_HAENDLERLISTE_SHEET_INDEX = 1;
    protected static final int REPORT_FIRST_SHEET_START_DATA_ROW_INDEX = 6;
    protected static final int REPORT_SECOND_SHEET_START_DATA_ROW_INDEX = 6;

    protected static final int REPORT_NODE_TYPE_COL_INDEX = 55;
    protected static final int REPORT_MODELL_SET_WERK_COL_INDEX = 56;
    protected static final int REPORT_NODE_TYPE_OBJECT_INDEX = 18;
    protected static final int REPORT_MODELL_SET_WERK_OBJECT_INDEX = 19;

    protected static final int REPORT_SHEET_HEADER_ROW_INDEX = 5;
    protected static final int REPORT_SHEET_START_DATA_ROW_INDEX = 6;
    protected static final int REPORT_EZ_ZIEL_OBJECT_INDEX = 14;
    protected static final int REPORT_KUNDENAUFTRAGSRECHWEITE_OBJECT_INDEX = 17;




    @Override
    protected   String getPlaceholderDatum() {
        return PLACEHOLDER_DATUM;
    }

    @Override
    String getPlaceholderMonat1() {
        return PLACEHOLDER_MONAT1;
    }

    @Override
    String getPlaceholderMonat2() {
        return PLACEHOLDER_MONAT2;
    }

    @Override
    String getPlaceholderMonat3() {
        return PLACEHOLDER_MONAT3;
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
    protected  int getReportKundenauftragbankSheetIndex() {
        return REPORT_KUNDENAUFTRAGBANK_SHEET_INDEX;
    }

    @Override
    protected  int getReportHaendlerlisteSheetIndex() {
        return REPORT_HAENDLERLISTE_SHEET_INDEX;
    }

    @Override
    protected  int getReportFirstSheetStartDataRowIndex() {
        return REPORT_FIRST_SHEET_START_DATA_ROW_INDEX;
    }

    @Override
    protected  int getReportSecondSheetStartDataRowIndex() {
        return REPORT_SECOND_SHEET_START_DATA_ROW_INDEX;
    }

    @Override
    protected  int getReportNodeTypeColIndex() {
        return REPORT_NODE_TYPE_COL_INDEX;
    }

    @Override
    protected  int getReportModellSetWerkColIndex() {
        return REPORT_MODELL_SET_WERK_COL_INDEX;
    }

    @Override
    protected  int getReportNodeTypeObjectIndex() {
        return REPORT_NODE_TYPE_OBJECT_INDEX;
    }

    @Override
    protected  int getReportModellSetWerkObjectIndex() {
        return REPORT_MODELL_SET_WERK_OBJECT_INDEX;
    }

    @Override
    protected  int getReportSheetHeaderRowIndex() {
        return REPORT_SHEET_HEADER_ROW_INDEX;
    }

    @Override
    protected  int getReportSheetStartDataRowIndex() {
        return REPORT_SHEET_START_DATA_ROW_INDEX;
    }

    @Override
    int getReportEzZielObjectIndex() {
        return REPORT_EZ_ZIEL_OBJECT_INDEX;
    }

    @Override
    int getReportKundenauftragsreichweiteObjectIndex() {
        return REPORT_KUNDENAUFTRAGSRECHWEITE_OBJECT_INDEX;
    }

}
