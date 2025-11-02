package com.bcpraha.prj.hdsm.bl.facade.retailforecast;

import static com.bcpraha.common.util.common.BCsExceptionFactory.localizableException;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.List;
import java.util.stream.Collectors;

import org.apache.commons.io.FileUtils;
import org.apache.commons.io.IOUtils;
import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.ss.usermodel.BorderStyle;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.HorizontalAlignment;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;

import com.bcpraha.common.common.BCcgdDocumentOTO;
import com.bcpraha.common.common.BCiDocumentOTO;
import com.bcpraha.common.common.BCigdDocumentOTO;
import com.bcpraha.common.common.enums.BCnMessageType;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.resmng.i18n.BCsResourceManagementUtils;
import com.bcpraha.common.util.report.BCiReportDataCommand;
import com.bcpraha.prj.hdsm.bl.common.BCsCommonConsts;
import com.bcpraha.prj.hdsm.bl.common.BCsCommonUtils;
import com.bcpraha.prj.hdsm.bl.common.i18n.BCrgHDSMBundle;
import com.bcpraha.prj.hdsm.bl.common.report.BCsPoiReportUtils;
import com.bcpraha.prj.hdsm.bl.common.retailforecast.BCnRFExportTyp;
import com.bcpraha.prj.hdsm.bl.core.system.BCiDocumentCore;
import com.bcpraha.prj.hdsm.common.to.retailforecast.BCcgdRFReportOTO;
import com.bcpraha.prj.hdsm.common.to.retailforecast.BCiRFReportOTO;
import com.bcpraha.prj.hdsm.dal.dao.planer.BCiCommonPlanerDAO;
import com.bcpraha.prj.hdsm.dal.dao.retailforecast.BCiRetailForecastDAO;
import com.bcpraha.prj.hdsm.dal.eo.document.BCcDokumentEO;

public abstract class BCcRFReportService {
    @Autowired
    protected BCiRetailForecastDAO retailForecastDAO;

    @Autowired
    protected BCiCommonPlanerDAO planerDAO;

    @Autowired
    protected BCiDocumentCore documentCore;

    protected static final String PLACEHOLDER_YEAR = "#YEAR#";  // replace by e.g. 2020
    protected static final String PLACEHOLDER_MONAT = "#MONAT#";  // replace by e.g. 9
    protected static final String PLACEHOLDER_DATUM_ERSTELLT = "#DATUM_ERSTELLT#";  // replace by e.g. 31.05.2020 07:59:09
    protected static final String PLACEHOLDER_MONAT_OR_STCHTAG = "#MONAT_OR_STCHTAG#";  // replace by e.g. 31.05.2020 07:59:09
    protected static final String PLACEHOLDER_DATUM_AKTUELL_TEST = "#AKTUELL_TEST_DATUM#";  // replace by e.g. 31.05.2020
    protected static final String PLACEHOLDER_DISTRIKT = "#DISTRIKT#";


    protected static final String REPORT_EXTENSION = "xlsx";
    protected static final int ACTIONTYP_COL_INDEX = 42;
    protected static final int ACTION_COL_INDEX = 1;
    protected static final int REPORT_SHEET_MODEL_SET_COUNT_BY_2_COL_INDEX = 9;
    protected static final int REPORT_SHEET_MODEL_SET_COUNT_BY_2_ROW_INDEX = 3;

    protected static final int REPORT_SECOND_SHEET_START_DATA_ROW_INDEX = 8;
    protected static final int REPORT_SECOND_SHEET_COL_COUNT_BEFORE_MODEL_SET = 5;
    protected static final int REPORT_SECOND_SHEET_COL_COUNT_AFTER_MODELSET = 11;
    protected static final int REPORT_SECOND_SHEET_HEADER_ROW_INDEX = 7;

    protected abstract String getReportName();

    protected abstract int getDataStartIndex();
    protected abstract int getHeaderRowIndex();
    protected abstract int getSheetIndex();
    protected abstract String getProgramCode();
    protected abstract int getStichTagId();
    protected abstract int getColCountBeforeModelSet(); // count of column before modelset
    protected abstract int getColCountAfterModelSet();// count of column after model set

   public BCiDocumentOTO generate(BCiReportDataCommand<BCiRFReportOTO> aReportDataCommand){
        try {
            Workbook workbook;

            // get data
            BCiRFReportOTO reportData = aReportDataCommand.getData();
            // get template
            BCiDocumentOTO reportSablone = getReportTemplateDokument(getProgramCode());
            if (reportSablone == null) return null;
                // create workbook
                try (
                        InputStream is = new ByteArrayInputStream(reportSablone.getDocumentData());
                        ByteArrayInputStream bais = new ByteArrayInputStream(IOUtils.toByteArray(is))) {
                        workbook = WorkbookFactory.create(bais);


               }

            //reportData.getRFExportTyp()

            // fill template
            Workbook reportWorkbook = fillTemplateWorkbook(workbook, reportData);



            // create documentOTO and write woorkbook
            try (ByteArrayOutputStream baos = new ByteArrayOutputStream()) {
                try {  reportWorkbook.write(baos);

                    BCigdDocumentOTO documentOTO = new BCcgdDocumentOTO();
                documentOTO.setDocumentData(baos.toByteArray());
                documentOTO.setDocumentExtension(REPORT_EXTENSION);
                DateFormat dateFormat = new SimpleDateFormat("yyyyMMdd_HHmmss");
                String dfDatum = dateFormat.format(Calendar.getInstance().getTime());
                documentOTO.setDocumentName(String.format("%1$s_%2$s", getReportName(), dfDatum));

                reportWorkbook.close();
                baos.flush();
                baos.close();

                    //Require for automated test , do not delete.
                    //FileUtils.writeByteArrayToFile(new File(getReportName()+"."+REPORT_EXTENSION), documentOTO.getDocumentData());

                    return documentOTO;
                } catch (Exception e) {
                    e.printStackTrace();
                        baos.flush();
                        baos.close();
                }


            }


        }
        catch (IOException e) {
            String msg = String.format("Fehler beim Generieren des %1$s", getReportName());
            throw localizableException(msg, BCnMessageType.ERROR);
        }
        return null;
    }

    protected BCiDocumentOTO getReportTemplateDokument(String aProgramCode) {

        return  resolveDocumentOto(retailForecastDAO.getTemplateByProgramCode(aProgramCode)) ;

    }
    public BCiDocumentOTO resolveDocumentOto(BCcDokumentEO aDocumentEntity) {
        if (aDocumentEntity == null) {
            return null;
        }

        // replace all white spaces by underscore character
        String dokName = aDocumentEntity.getDokName();
        if (dokName != null) {
            dokName = dokName.replaceAll("\\s", "_");
        }

        BCigdDocumentOTO result = new BCcgdDocumentOTO();
        result.setDocumentData(aDocumentEntity.getDokDatei());
        result.setDocumentExtension(aDocumentEntity.getErweiterung());
        result.setDocumentName(dokName);

        return result;
    }

    protected CellStyle getCollStyle(Row aRow, int aColumnIndex) {
        return aRow.getCell(aColumnIndex) != null ? aRow.getCell(aColumnIndex).getCellStyle() : null;
    }

    protected Workbook fillTemplateWorkbook(Workbook aWorkbook, BCiRFReportOTO aReportData) {
        if (!(aWorkbook instanceof XSSFWorkbook)) {
            throw new IllegalArgumentException("Unsupported workbook class. XSSFWorkbook is required!");
        }

        aWorkbook = fillSheet(aWorkbook, aReportData);

        BCsPoiReportUtils.setCreator(aWorkbook);

        return aWorkbook;
    }

    protected Workbook fillSheet(Workbook aWorkbook, BCiRFReportOTO aReportData) {

       BCnRFExportTyp exportTyp  = aReportData.getRFExportTyp();
       Integer aJahr = exportTyp == BCnRFExportTyp.UEBERSICHT ? null: aReportData.getJahr();
       Long aStichtagId = exportTyp == BCnRFExportTyp.UEBERSICHT ? aReportData.getIdStichtag(): null;
        //var modellSet = exportTyp == BCnRFExportTyp.UEBERSICHT ? retailForecastDAO.getModellSetNameForReportHeader(exportTyp,aStichtagId,aJahr)
        //         : aReportData.getModellSetList().stream().map(m-> m.getModellSetName()).collect(Collectors.toList());

        List<String> modellSet = aReportData.getModellSetNameList();
        // header
        aWorkbook = this.fillHeader(aWorkbook, aReportData,modellSet,getSheetIndex());

        if(exportTyp == BCnRFExportTyp.UEBERSICHT) //fill second sheet header
        aWorkbook = this.fillHeader(aWorkbook, aReportData,modellSet,getSheetIndex() + 1);
        // rows
        aWorkbook = this.fillRows(aWorkbook, aReportData,modellSet.stream().count());

        if(exportTyp == BCnRFExportTyp.UEBERSICHT)
            aWorkbook = this.fillRowsInSecondSheet(aWorkbook, aReportData,modellSet.stream().count());

        return aWorkbook;
    }

    protected Workbook fillRowsInSecondSheet(Workbook aWorkbook, BCiRFReportOTO aReportData,Long modelSetCount) {
        Sheet sheet = aWorkbook.getSheetAt(getSheetIndex()+1);

        int rowIndex = REPORT_SECOND_SHEET_START_DATA_ROW_INDEX;
        var reportDataArray = aReportData.getErfassungListReportData().stream().collect(Collectors.toList());

        for (List<Object[]> reportData :reportDataArray) {

            for (Object[] rowData : reportData) {
                var row = sheet.getRow(rowIndex);
                if (row == null)
                    row = sheet.createRow(rowIndex);

                BCsPoiReportUtils.createValueCell(
                    row,
                    ACTIONTYP_COL_INDEX,
                    rowData[0] == null ? "" : rowData[0],
                    getCollStyle(row, ACTIONTYP_COL_INDEX));

                var initialColCount = REPORT_SECOND_SHEET_COL_COUNT_BEFORE_MODEL_SET - 1;
                int startIndexOfTarget = initialColCount + modelSetCount.intValue();
                int additionalColCount = REPORT_SECOND_SHEET_COL_COUNT_AFTER_MODELSET;
                if (additionalColCount > 0) {
                    sheet.setColumnWidth(startIndexOfTarget, 400);
                }

                BCsPoiReportUtils.createValueCell(row, startIndexOfTarget, "", getCollStyle(row, startIndexOfTarget));
                startIndexOfTarget++;

                int lastIndexOfTarget = initialColCount + additionalColCount;

                for (int COL_INDEX = 1; COL_INDEX < rowData.length; COL_INDEX++) {
                    CellStyle cellStyle = null;

                    if ((COL_INDEX == 2 || COL_INDEX == 3) && rowData[COL_INDEX] != null) {
                        cellStyle = aWorkbook.createCellStyle();
                        cellStyle.setAlignment(HorizontalAlignment.CENTER);
                    }

                    if (COL_INDEX > initialColCount && COL_INDEX <= lastIndexOfTarget) {
                        BCsPoiReportUtils.createValueCell(row, startIndexOfTarget, rowData[COL_INDEX], cellStyle);
                        startIndexOfTarget++;
                    }

                    else if (!(COL_INDEX > initialColCount && COL_INDEX <= lastIndexOfTarget)) {
                        var cellIndex = COL_INDEX <= initialColCount ? COL_INDEX - 1 : COL_INDEX - additionalColCount - 1;
                        BCsPoiReportUtils.createValueCell(row, cellIndex, rowData[COL_INDEX], cellStyle);
                    }

                }
                rowIndex++;

            }

        }
        return aWorkbook;
    }
    protected Workbook fillRows(Workbook aWorkbook, BCiRFReportOTO aReportData,Long modelSetCount) {
        Sheet sheet = aWorkbook.getSheetAt(getSheetIndex());

        int rowIndex = getDataStartIndex();
        var exportType = aReportData.getRFExportTyp();
        var reportData = aReportData.getUebersichtReportData().stream().collect(Collectors.toList());


        for (Object[] rowData : reportData) {
            var  row = sheet.getRow(rowIndex);
            if(row == null) row = sheet.createRow(rowIndex);

            BCsPoiReportUtils.createValueCell(row, ACTIONTYP_COL_INDEX, rowData[0] == null ? "" : rowData[0], getCollStyle(row, ACTIONTYP_COL_INDEX));

            var initialColCount = getColCountBeforeModelSet() -1;
            int startIndexOfTarget = initialColCount + modelSetCount.intValue();
            int additionalColCount = getColCountAfterModelSet();
            if(additionalColCount > 0) {
                sheet.setColumnWidth(startIndexOfTarget, 400);
            }

            BCsPoiReportUtils.createValueCell(row, startIndexOfTarget, "", getCollStyle(row, startIndexOfTarget));
            startIndexOfTarget++;

            int lastIndexOfTarget = initialColCount + additionalColCount;


            for(int COL_INDEX=1; COL_INDEX<rowData.length; COL_INDEX++){
                CellStyle cellStyle = null;

                if((COL_INDEX == 2 || COL_INDEX ==3) && rowData[COL_INDEX] != null) {
                    cellStyle = aWorkbook.createCellStyle();
                    cellStyle.setAlignment(HorizontalAlignment.CENTER);
                }

                if(COL_INDEX >initialColCount && COL_INDEX <=lastIndexOfTarget ){
                    BCsPoiReportUtils.createValueCell(row, startIndexOfTarget, rowData[COL_INDEX], cellStyle);
                    startIndexOfTarget++;
                }

                else if(!(COL_INDEX >initialColCount &&  COL_INDEX <=lastIndexOfTarget  ) ){
                    var cellIndex = COL_INDEX <= initialColCount?COL_INDEX-1:COL_INDEX-additionalColCount-1;
                    BCsPoiReportUtils.createValueCell(row, cellIndex, rowData[COL_INDEX],cellStyle );
                }

            }
            rowIndex++;

        }



        return aWorkbook;
    }

    protected Workbook fillHeader(Workbook aWorkbook, BCiRFReportOTO aReportData,List<String> modellSet,int aSheetIndex) {
        Sheet sheet = aWorkbook.getSheetAt(aSheetIndex);
        int rowIndex = 1;
        // ==========================
        // Replace placeholders
        // ==========================
        for (Row row : sheet) {
            for (Cell cell : row) {
                if (CellType.STRING == cell.getCellType()) {

                    if (cell.getStringCellValue().contains(PLACEHOLDER_YEAR)) {
                        String jahrAsString = String.valueOf(aReportData.getJahr());
                        String newCellValue = cell.getStringCellValue().replace(PLACEHOLDER_YEAR, jahrAsString);
                        cell.setCellValue(newCellValue);
                    }
                    if (cell.getStringCellValue().contains(PLACEHOLDER_DISTRIKT)) {
                        String distriktString = aReportData.getDistriktName();
                        String newCellValue = cell.getStringCellValue().replace(PLACEHOLDER_DISTRIKT, distriktString);
                        cell.setCellValue(newCellValue);
                    }
                    if (cell.getStringCellValue().contains(PLACEHOLDER_MONAT)) {
                        String monatAsString = String.valueOf(aReportData.getMonat());
                        String newCellValue = cell.getStringCellValue().replace(PLACEHOLDER_MONAT, monatAsString);
                        cell.setCellValue(newCellValue);
                    }
                    if (cell.getStringCellValue().contains(PLACEHOLDER_DATUM_ERSTELLT)) {
                        String calculationDatumAsString = BCsCommonUtils.formatShortDateAndTime(
                                aReportData.getReportErstellt(),
                                BCsCommonConsts.DEFAULT_TIME_ZONE,
                                BCsCommonConsts.DEFAULT_LOCALE);
                        String newCellValue = cell.getStringCellValue().replace(PLACEHOLDER_DATUM_ERSTELLT, calculationDatumAsString);
                        cell.setCellValue(newCellValue);
                    }

                    if (cell.getStringCellValue().contains(PLACEHOLDER_MONAT_OR_STCHTAG)) {

                        String monatOrStchtagString = String.valueOf(aReportData.getMonatStchtag());
                        String newCellValue = cell.getStringCellValue().replace(PLACEHOLDER_MONAT_OR_STCHTAG, monatOrStchtagString);
                        cell.setCellValue(newCellValue);
                    }
                }

            }
            rowIndex++;
            if (rowIndex > getDataStartIndex()) {
                break;
            }
        }

        boolean IsUebersichtSecondSheet  =(aReportData.getRFExportTyp() == BCnRFExportTyp.UEBERSICHT && aSheetIndex == getSheetIndex() +1 );

        Long modelSetCount =  modellSet.stream().count();
        var colCountBeforeModelSet = IsUebersichtSecondSheet? REPORT_SECOND_SHEET_COL_COUNT_BEFORE_MODEL_SET: getColCountBeforeModelSet();
        var colCountAfterModelSet = IsUebersichtSecondSheet? REPORT_SECOND_SHEET_COL_COUNT_AFTER_MODELSET : getColCountAfterModelSet();
        var headerRowIndex = IsUebersichtSecondSheet? REPORT_SECOND_SHEET_HEADER_ROW_INDEX :getHeaderRowIndex();
        var initialColCount = colCountBeforeModelSet;
        int startIndexOfTotal = initialColCount + modelSetCount.intValue();

        if(IsUebersichtSecondSheet ||aReportData.getRFExportTyp() == BCnRFExportTyp.LIMIT || aReportData.getRFExportTyp() == BCnRFExportTyp.ERFASSUNG)
        {
            var  row = sheet.getRow(REPORT_SHEET_MODEL_SET_COUNT_BY_2_ROW_INDEX);
            if(row == null)  row = sheet.createRow(REPORT_SHEET_MODEL_SET_COUNT_BY_2_ROW_INDEX);
            var colStyleAT = getCollStyle(row, REPORT_SHEET_MODEL_SET_COUNT_BY_2_COL_INDEX);
            BCsPoiReportUtils.createValueCell(row, REPORT_SHEET_MODEL_SET_COUNT_BY_2_COL_INDEX, Math.floor(modelSetCount/2), colStyleAT);
        }
        if(aReportData.getRFExportTyp() == BCnRFExportTyp.UEBERSICHT || aReportData.getRFExportTyp() == BCnRFExportTyp.ERFASSUNG)
        {

            var rowNum = headerRowIndex -1;
            var  row = sheet.getRow(rowNum);
            if(row == null)   row = sheet.createRow(headerRowIndex -1);

            var cellStyle = aWorkbook.createCellStyle();
            cellStyle.setAlignment(HorizontalAlignment.CENTER);

            var startIndexCol = startIndexOfTotal;

            sheet.addMergedRegion(new CellRangeAddress(rowNum, rowNum, startIndexCol, startIndexCol + 1));
            var cell = BCsPoiReportUtils.createValueCell(row, startIndexCol, "Gesamt", cellStyle);

            startIndexCol = startIndexCol + 2;

            sheet.addMergedRegion(new CellRangeAddress(rowNum, rowNum, startIndexCol, startIndexCol + 2));
            cell = BCsPoiReportUtils.createValueCell(row, startIndexCol, "Vergleich FC vorig", cellStyle);

            startIndexCol = startIndexCol + 3;

            sheet.addMergedRegion(new CellRangeAddress(rowNum, rowNum, startIndexCol, startIndexCol + 1));
            BCsPoiReportUtils.createValueCell(row, startIndexCol, "Vgl. zu Distriktziel", cellStyle);

            startIndexCol = startIndexCol + 2;

            sheet.addMergedRegion(new CellRangeAddress(rowNum, rowNum, startIndexCol, startIndexCol + 1));
            BCsPoiReportUtils.createValueCell(row, startIndexCol, "Vgl. zu Händlerziel", cellStyle);

            startIndexCol = startIndexCol + 2;

//            var colStyle = getCollStyle(row, startIndexCol);
//            colStyle.setAlignment(HorizontalAlignment.LEFT);
            BCsPoiReportUtils.createValueCell(row, startIndexCol, "   Vgl. zu Händlerziel 80%", null);
        }


        Row row = sheet.getRow(headerRowIndex);
        if(row == null) row = sheet.createRow(headerRowIndex);

        int ColIndex = colCountBeforeModelSet -1;
        for(String set : modellSet){
            //var setl = set.length() - 4;
            //            var charWidth = 330;
            //            var width  = (charWidth * set.length())-(int)Math.floor(setl > 0 ? charWidth*(set.length()/4):-charWidth);
            //            sheet.setColumnWidth(ColIndex,width);

            BCsPoiReportUtils.createValueCell(row, ColIndex, set, getCollStyle(row, ColIndex));
            ColIndex++;
        }
        int additionalColCount =startIndexOfTotal +  colCountAfterModelSet;
        for(int i = startIndexOfTotal; i<additionalColCount; i++){
            String colName = "";
            if(i== startIndexOfTotal) colName =  "TOTAL FC aktuell";//BCsLocalizator.getText(BCrgHDSMBundle.TOTAL);
            if(i== startIndexOfTotal+1) colName = "Anteil Kanäle FC aktuell ";//BCsLocalizator.getText(BCrgHDSMBundle.ANTEIL_KANALE);


            if(i== startIndexOfTotal+2) colName = "Total FC vorig";
            if(i== startIndexOfTotal+3) colName = "Anteil Kanäle % FC vorig";
            if(i== startIndexOfTotal+4) colName = "Änderung FC vorig vs. FC aktuell";

            if(i== startIndexOfTotal+5) colName = BCsLocalizator.getText(BCrgHDSMBundle.ZIEL_ERREICHUNG);
            if(i== startIndexOfTotal+6) colName = "Diff. Distrikt Ziel";

            if(i== startIndexOfTotal+7) colName = BCsLocalizator.getText(BCrgHDSMBundle.ZIEL_ERREICHUNG);
            if(i== startIndexOfTotal+8) colName = BCsLocalizator.getText(BCrgHDSMBundle.DIFF_HANDLER_ZIEL);

            if(i== startIndexOfTotal+9) colName = BCsLocalizator.getText(BCrgHDSMBundle.ZIEL_ERREICHUNG);
            if(i== startIndexOfTotal+10) colName = BCsLocalizator.getText(BCrgHDSMBundle.DIFF_HANDLER_ZIEL);

            BCsPoiReportUtils.createValueCell(row, i, colName, getCollStyle(row, i));
        }

        return aWorkbook;
    }

}


