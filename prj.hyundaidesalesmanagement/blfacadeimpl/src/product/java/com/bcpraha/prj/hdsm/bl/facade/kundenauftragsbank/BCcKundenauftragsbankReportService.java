package com.bcpraha.prj.hdsm.bl.facade.kundenauftragsbank;

import com.bcpraha.common.common.BCcgdDocumentOTO;
import com.bcpraha.common.common.BCiDocumentOTO;
import com.bcpraha.common.common.BCigdDocumentOTO;
import com.bcpraha.common.common.enums.BCnMessageType;
import com.bcpraha.common.util.report.BCiReportDataCommand;
import com.bcpraha.prj.hdsm.bl.common.BCsCommonConsts;
import com.bcpraha.prj.hdsm.bl.common.BCsCommonUtils;
import com.bcpraha.prj.hdsm.bl.common.kundenauftragsbank.BCnKundenauftragsbankNodeTyp;
import com.bcpraha.prj.hdsm.bl.common.report.BCsPoiReportUtils;
import com.bcpraha.prj.hdsm.bl.common.system.reportschablone.BCnReportSchabloneProgramCode;
import com.bcpraha.prj.hdsm.bl.core.system.BCiDocumentCore;
import com.bcpraha.prj.hdsm.common.to.kundenauftragsbank.BCiKundenauftragsbankReportOTO;
import com.bcpraha.prj.hdsm.dal.dao.retailforecast.BCiRetailForecastDAO;
import com.bcpraha.prj.hdsm.dal.eo.document.BCcDokumentEO;
import org.apache.commons.io.IOUtils;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import static com.bcpraha.common.util.common.BCsExceptionFactory.localizableException;

/**
 * <p>
 * Title: {@link BCcKundenauftragsbankReportService}
 * </p>
 * <p>
 * Description: Generates Kundenauftragsbank Report excel
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author nishanth.valappil
 * @date 09.11.2022 09:02
 */

public abstract class BCcKundenauftragsbankReportService {


    @Autowired
    private BCiDocumentCore documentCore;

    @Autowired
    protected BCiRetailForecastDAO retailForecastDAO;



    abstract String getPlaceholderDatum();

    abstract String getPlaceholderMonat1();

    abstract String getPlaceholderMonat2();

    abstract String getPlaceholderMonat3();

    abstract String getPlaceholderDatumErstellt();

    abstract String getReportName();

    abstract String getReportExtension();

    abstract int getReportKundenauftragbankSheetIndex();

    abstract int getReportHaendlerlisteSheetIndex();

    abstract int getReportFirstSheetStartDataRowIndex();

    abstract int getReportSecondSheetStartDataRowIndex();

    abstract int getReportNodeTypeColIndex();

    abstract int getReportModellSetWerkColIndex();

    abstract int getReportNodeTypeObjectIndex();

    abstract int getReportModellSetWerkObjectIndex();

    abstract int getReportSheetHeaderRowIndex();

    abstract int getReportSheetStartDataRowIndex();

    abstract int getReportEzZielObjectIndex();

    abstract int getReportKundenauftragsreichweiteObjectIndex();


    public BCiDocumentOTO generate(BCiReportDataCommand<BCiKundenauftragsbankReportOTO> aReportDataCommand) {
        try {
            Workbook workbook;

            // get data
            BCiKundenauftragsbankReportOTO reportData = aReportDataCommand.getData();
            // get template
            BCiDocumentOTO reportSablone = getReportTemplateDokument();
            if (reportSablone == null) return null;
            // create workbook
            try (
                    InputStream is = new ByteArrayInputStream(reportSablone.getDocumentData());
                    ByteArrayInputStream bais = new ByteArrayInputStream(IOUtils.toByteArray(is))) {
                workbook = WorkbookFactory.create(bais);


            }

            Workbook reportWorkbook = fillTemplateWorkbook(workbook, reportData);

            try (ByteArrayOutputStream baos = new ByteArrayOutputStream()) {
                try {
                    reportWorkbook.write(baos);

                    BCigdDocumentOTO documentOTO = new BCcgdDocumentOTO();
                    documentOTO.setDocumentData(baos.toByteArray());
                    documentOTO.setDocumentExtension(getReportExtension());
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


        } catch (IOException e) {
            String msg = String.format("Fehler beim Generieren des %1$s", getReportName());
            throw localizableException(msg, BCnMessageType.ERROR);
        }
        return null;
    }

    protected BCiDocumentOTO getReportTemplateDokument() {

        return resolveDocumentOto(retailForecastDAO.getTemplateByProgramCode(BCnReportSchabloneProgramCode.KUNDENAUFTRAGSBANK.getItemCode()));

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

    protected Workbook fillTemplateWorkbook(Workbook aWorkbook, BCiKundenauftragsbankReportOTO aReportData) {
        if (!(aWorkbook instanceof XSSFWorkbook)) {
            throw new IllegalArgumentException("Unsupported workbook class. XSSFWorkbook is required!");
        }

        aWorkbook = fillSheet(aWorkbook, aReportData);

        BCsPoiReportUtils.setCreator(aWorkbook);

        return aWorkbook;
    }

    protected Workbook fillSheet(Workbook aWorkbook, BCiKundenauftragsbankReportOTO aReportData) {

        // header
        aWorkbook = this.fillHeader(aWorkbook, aReportData, getReportKundenauftragbankSheetIndex());

        // rows
        if(aReportData.getIdHaendler() == null)
        aWorkbook = this.fillRows(aWorkbook, aReportData.getKundenauftragsbankReportData(),getReportKundenauftragbankSheetIndex(),false);

        aWorkbook = this.fillHeader(aWorkbook, aReportData, getReportHaendlerlisteSheetIndex());

        //row second sheet
        aWorkbook = this.fillRows(aWorkbook, aReportData.getKundenauftragsbankReportData(),getReportHaendlerlisteSheetIndex(),aReportData.getIdHaendler() != null);

        if(aReportData.getIdHaendler() != null) aWorkbook.removeSheetAt(getReportKundenauftragbankSheetIndex());


        return aWorkbook;
    }



    protected Workbook fillRows(Workbook aWorkbook, List<Object[]> aReportData,int aSheetIndex, boolean aIstHaendler) {
        Sheet sheet = aWorkbook.getSheetAt(aSheetIndex);
        int rowIndex = getReportSheetStartDataRowIndex();
        try {
            for (Object[] rowData : aReportData) {
                var row = sheet.getRow(rowIndex);
                if (row == null) row = sheet.createRow(rowIndex);
                if (aSheetIndex == getReportHaendlerlisteSheetIndex() && (rowData[getReportNodeTypeObjectIndex()] == BCnKundenauftragsbankNodeTyp.GESAMT.getItemCode() || rowData[getReportNodeTypeObjectIndex()] == BCnKundenauftragsbankNodeTyp.REGION.getItemCode()
                        || rowData[getReportNodeTypeObjectIndex()] == BCnKundenauftragsbankNodeTyp.GROUP_MODEL.getItemCode()))
                    continue;
                else if(aSheetIndex == getReportKundenauftragbankSheetIndex() && rowData[getReportNodeTypeObjectIndex()] == BCnKundenauftragsbankNodeTyp.MODEL.getItemCode())
                    continue;


                CellStyle cellStyle = aWorkbook.createCellStyle();
                CellStyle hiddenCellStyle = aWorkbook.createCellStyle();
                hiddenCellStyle.setHidden(true);
                cellStyle.setAlignment(HorizontalAlignment.LEFT);
                for (int COL_INDEX = 0; COL_INDEX < rowData.length; COL_INDEX++) {

                    if(aSheetIndex == getReportHaendlerlisteSheetIndex()  && aIstHaendler && COL_INDEX >= getReportEzZielObjectIndex()){
                        continue;
                    }
                    else if (COL_INDEX == getReportNodeTypeObjectIndex())
                        BCsPoiReportUtils.createValueCell(row, getReportNodeTypeColIndex(), rowData[COL_INDEX], hiddenCellStyle);
                    else if (COL_INDEX == getReportModellSetWerkObjectIndex())
                        BCsPoiReportUtils.createValueCell(row, getReportModellSetWerkColIndex(), rowData[COL_INDEX], hiddenCellStyle);
                    else {
                        BCsPoiReportUtils.createValueCell(row, COL_INDEX, rowData[COL_INDEX], cellStyle);

                    }

                }
                rowIndex++;

            }
        }
        catch(Exception e){
            throw new IllegalStateException("Error while processing data: "+ e.getMessage());
        }


        return aWorkbook;
    }

    protected Workbook fillHeader(Workbook aWorkbook, BCiKundenauftragsbankReportOTO aReportData, int aSheetIndex) {
        Sheet sheet = aWorkbook.getSheetAt(aSheetIndex);
        var monatList = aReportData.getLast3MonthsNames();
        int rowIndex = 1;
        int colIndex = 0;
        // ==========================
        // Replace placeholders
        // ==========================
        for (Row row : sheet) {
            colIndex = 0;
            for (Cell cell : row) {
                if (CellType.STRING == cell.getCellType()) {

                    if (cell.getStringCellValue().contains(getPlaceholderDatum())) {
                        String stringDate= BCsCommonUtils.formatShortDate(Calendar.getInstance().getTime(), BCsCommonConsts.DEFAULT_TIME_ZONE, BCsCommonConsts.DEFAULT_LOCALE);
                        String newCellValue = cell.getStringCellValue().replace(getPlaceholderDatum(), stringDate);
                        cell.setCellValue(newCellValue);
                    }

                    if (cell.getStringCellValue().contains(getPlaceholderDatumErstellt())) {
                        String calculationDatumAsString = BCsCommonUtils.formatShortDateAndTime(
                                //aReportData.getReportErstellt(),
                                new Date(),
                                BCsCommonConsts.DEFAULT_TIME_ZONE,
                                BCsCommonConsts.DEFAULT_LOCALE);
                        String newCellValue = cell.getStringCellValue().replace(getPlaceholderDatumErstellt(), calculationDatumAsString);
                        cell.setCellValue(newCellValue);
                    }

                    if (cell.getStringCellValue().contains(getPlaceholderMonat1())) {

                        String newCellValue = cell.getStringCellValue().replace(getPlaceholderMonat1(), monatList.get(0));
                        cell.setCellValue(newCellValue);
                    }
                    if (cell.getStringCellValue().contains(getPlaceholderMonat2())) {

                        String newCellValue = cell.getStringCellValue().replace(getPlaceholderMonat2(), monatList.get(1));
                        cell.setCellValue(newCellValue);
                    }
                    if (cell.getStringCellValue().contains(getPlaceholderMonat3())) {

                        String newCellValue = cell.getStringCellValue().replace(getPlaceholderMonat3(), monatList.get(2));
                        cell.setCellValue(newCellValue);
                    }

                }
                //removing non accessible column header for haendler
                if(rowIndex >= getReportSheetHeaderRowIndex() && aSheetIndex == getReportHaendlerlisteSheetIndex() && !aReportData.getViewLastColumns()  && colIndex >= getReportEzZielObjectIndex() && colIndex <= getReportKundenauftragsreichweiteObjectIndex()){
                    CellStyle borderStyle = aWorkbook.createCellStyle();
                    borderStyle.setBorderRight(BorderStyle.NONE);
                    borderStyle.setBorderBottom(BorderStyle.NONE);
                    borderStyle.setBorderTop(BorderStyle.NONE);
                    cell.setCellStyle(borderStyle);
                    cell.setCellValue("");
                }

                colIndex++;
            }
            rowIndex++;
            if (rowIndex > getReportSheetStartDataRowIndex()) {
                break;
            }
        }
        return aWorkbook;
    }

}
