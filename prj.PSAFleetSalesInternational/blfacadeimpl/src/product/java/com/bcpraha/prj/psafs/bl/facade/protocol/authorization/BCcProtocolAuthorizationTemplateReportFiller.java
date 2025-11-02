package com.bcpraha.prj.psafs.bl.facade.protocol.authorization;

import static com.bcpraha.common.util.export.excel.BCsPoiUtils.createValueCell;
import static com.bcpraha.common.util.export.excel.BCsPoiUtils.mergeColumns;

import java.math.BigDecimal;
import java.util.Comparator;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.apache.commons.lang3.tuple.Pair;
import org.apache.poi.ss.usermodel.BorderStyle;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.HorizontalAlignment;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.VerticalAlignment;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolAuthorizationRestrictionValueType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolBehavior;
import com.bcpraha.prj.psafs.bl.common.report.BCcCommonAbstractPoiReportFiller;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization.BCiProtocolAuthorizationCarModelTemplateReportItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization.BCiProtocolAuthorizationPromoCodeTemplateReportItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization.BCiProtocolAuthorizationRestrictionTemplateReportItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization.BCiProtocolAuthorizationTemplateReportDataOTO;

/**
 * <p>
 * Title: {@link BCcProtocolAuthorizationTemplateReportFiller}
 * </p>
 * <p>
 * Description: protocol authorization template report filler
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 25.05.2022 13:03
 */
public class BCcProtocolAuthorizationTemplateReportFiller extends
		BCcCommonAbstractPoiReportFiller<BCiProtocolAuthorizationTemplateReportDataOTO, XSSFWorkbook>
		implements BCiProtocolAuthorizationTemplateReportFiller {

	private final CellStyle basicCellStyle;
	private final CellStyle lockedCellStyle;
	private final CellStyle unlockedCellStyle;
	private final CellStyle lockedPercentageCellStyle;
	private final CellStyle unlockedPercentageCellStyle;
	private final CellStyle lockedAmountCellStyle;
	private final CellStyle unlockedAmountCellStyle;

	protected BCcProtocolAuthorizationTemplateReportFiller(XSSFWorkbook aWorkbook, String aCurrencySymbol) {
		super(aWorkbook);
		basicCellStyle = updateCellStyle(aWorkbook.createCellStyle(), null, true);

		lockedCellStyle = aWorkbook.createCellStyle();
		lockedCellStyle.setLocked(true);

		unlockedCellStyle = aWorkbook.createCellStyle();
		unlockedCellStyle.setLocked(false);

		short percentageDataFormat = aWorkbook.createDataFormat().getFormat("0.00%");
		lockedPercentageCellStyle = updateCellStyle(aWorkbook.createCellStyle(), percentageDataFormat, true);
		unlockedPercentageCellStyle = updateCellStyle(aWorkbook.createCellStyle(), percentageDataFormat, false);

		short amountDataFormat = aWorkbook.createDataFormat().getFormat("#,##0.00 " + aCurrencySymbol);
		lockedAmountCellStyle = updateCellStyle(aWorkbook.createCellStyle(), amountDataFormat, true);
		unlockedAmountCellStyle = updateCellStyle(aWorkbook.createCellStyle(), amountDataFormat, false);
	}

	private CellStyle updateCellStyle(CellStyle aCellStyle, Short aDataFormat, boolean aLocked) {

		if (aDataFormat != null) {
			aCellStyle.setDataFormat(aDataFormat);
		}

		aCellStyle.setAlignment(HorizontalAlignment.CENTER);
		aCellStyle.setVerticalAlignment(VerticalAlignment.CENTER);
		aCellStyle.setLocked(aLocked);

		aCellStyle.setBorderRight(BorderStyle.THIN);
		aCellStyle.setBorderLeft(BorderStyle.THIN);
		aCellStyle.setBorderTop(BorderStyle.THIN);
		aCellStyle.setBorderBottom(BorderStyle.THIN);

		aCellStyle.setRightBorderColor(IndexedColors.BLACK.getIndex());
		aCellStyle.setLeftBorderColor(IndexedColors.BLACK.getIndex());
		aCellStyle.setTopBorderColor(IndexedColors.BLACK.getIndex());
		aCellStyle.setBottomBorderColor(IndexedColors.BLACK.getIndex());

		return aCellStyle;
	}

	@Override
	public Workbook fill(BCiProtocolAuthorizationTemplateReportDataOTO aReportData) {
		Workbook workbook = getWorkbook();

		Sheet sheet = workbook.getSheetAt(0);
		sheet.setDisplayZeros(true);
		sheet.protectSheet(
				"Its the most wonderful time of the year. With the kids jingle belling And everyone telling you be of good cheer. Its the most wonderful time of the year 852!");
		List<String> discountTypeList = aReportData.getRestrictionType().getSupportedRestrictionValueTypeList().stream()
				.map(aRestrictionValueType -> BCsLocalizator.getText(aRestrictionValueType.getLocalizationKey()))
				.collect(Collectors.toList());

		createRows(sheet, aReportData);

		setHiddenInformation(sheet, aReportData);

		BCnProtocolBehavior protocolBehavior = aReportData.getProtocolBehavior();
		int headerWidth;
		if (BCnProtocolBehavior.STANDARD.equals(protocolBehavior)) {
			headerWidth = createStandardTable(sheet, aReportData, discountTypeList);
		}
		else if (BCnProtocolBehavior.TENDER.equals(protocolBehavior)) {
			headerWidth = createTenderTable(sheet, aReportData, discountTypeList);
		}
		else {
			throw new IllegalStateException("Unsupported protocol behavior [" + protocolBehavior + "]!");
		}

		int lastHiddenColumn = Math.min(
				BCsProtocolAuthorizationConsts.INFORMATION_TABLE_COLUMN_OFFSET,
				BCsProtocolAuthorizationConsts.COLUMN_OFFSET - headerWidth - 1);

		for (int i = 0; i < lastHiddenColumn; i++) {
			sheet.setColumnHidden(i, true);
		}

		createInformationTable(sheet, lastHiddenColumn + 1, aReportData);

		autoSizePromoCodeColumns(sheet, aReportData);

		return workbook;
	}

	private void createRows(Sheet aSheet, BCiProtocolAuthorizationTemplateReportDataOTO aReportData) {

		int initialRowsNumber = BCsProtocolAuthorizationConsts.ROW_OFFSET;

		int promoCodeListSize = aReportData.getPromoCodeList().size();

		BCiProtocolAuthorizationCarModelTemplateReportItemOTO totalTemplateReportItemOTO = aReportData.getTotalTemplateReportItemOTO();

		Integer numberOfRows =
				Stream.of(
								aReportData.getProtocolAuthorizationCarModelTemplateReportItemList().size() + initialRowsNumber + (
										totalTemplateReportItemOTO == null ? 0 : 1),
								promoCodeListSize,
								BCsProtocolAuthorizationConsts.LAST_HIDDEN_ROW_INDEX + 1)
						.max(Comparator.naturalOrder())
						.orElse(null);

		for (int i = 0; i < numberOfRows; i++) {
			Row row = aSheet.createRow(i);
			if (i < initialRowsNumber) {
				row.setRowStyle(lockedCellStyle);
			}
			else {
				row.setRowStyle(unlockedCellStyle);
			}
		}

		for (int i = 0; i < BCsProtocolAuthorizationConsts.COLUMN_OFFSET + promoCodeListSize; i++) {
			if (i < BCsProtocolAuthorizationConsts.COLUMN_OFFSET) {
				aSheet.setDefaultColumnStyle(i, lockedCellStyle);
			}
			else {
				aSheet.setDefaultColumnStyle(i, unlockedCellStyle);
			}
		}
	}

	private void setHiddenInformation(
			Sheet aSheet,
			BCiProtocolAuthorizationTemplateReportDataOTO aReportData) {

		aSheet.getRow(BCsProtocolAuthorizationConsts.MARKET_CODE_ROW_INDEX).createCell(BCsProtocolAuthorizationConsts.HIDDEN_COLUMN_INDEX).setCellValue(
				aReportData.getMarketCode());
		aSheet.getRow(BCsProtocolAuthorizationConsts.MANDANT_ROW_INDEX).createCell(BCsProtocolAuthorizationConsts.HIDDEN_COLUMN_INDEX).setCellValue(
				aReportData.getMandant().getItemCode());
		aSheet.getRow(BCsProtocolAuthorizationConsts.PROTOCOL_AUTHORIZATION_LEVEL_ROW_INDEX).createCell(BCsProtocolAuthorizationConsts.HIDDEN_COLUMN_INDEX).setCellValue(
				aReportData.getProtocolAuthorizationLevel().getItemCode());
		aSheet.getRow(BCsProtocolAuthorizationConsts.PROTOCOL_BEHAVIOR_ROW_INDEX).createCell(BCsProtocolAuthorizationConsts.HIDDEN_COLUMN_INDEX).setCellValue(
				aReportData.getProtocolBehavior().getItemCode());

		List<BCnProtocolAuthorizationRestrictionValueType> supportedRestrictionValueTypeList = aReportData.getRestrictionType().getSupportedRestrictionValueTypeList();
		aSheet.getRow(BCsProtocolAuthorizationConsts.RESTRICTION_TYPE_1_ROW_INDEX).createCell(BCsProtocolAuthorizationConsts.HIDDEN_COLUMN_INDEX)
				.setCellValue(supportedRestrictionValueTypeList.get(0).getItemCode());
		aSheet.getRow(BCsProtocolAuthorizationConsts.RESTRICTION_TYPE_2_ROW_INDEX).createCell(BCsProtocolAuthorizationConsts.HIDDEN_COLUMN_INDEX)
				.setCellValue(supportedRestrictionValueTypeList.size() == 1 ? "" : supportedRestrictionValueTypeList.get(1).getItemCode());

		List<BCiProtocolAuthorizationPromoCodeTemplateReportItemOTO> promoCodeList = aReportData.getPromoCodeList();
		aSheet.getRow(BCsProtocolAuthorizationConsts.PROMO_CODE_ROW_INDEX).createCell(BCsProtocolAuthorizationConsts.HIDDEN_COLUMN_INDEX)
				.setCellValue(promoCodeList.size());

		List<BCiProtocolAuthorizationCarModelTemplateReportItemOTO> carModelList = aReportData.getProtocolAuthorizationCarModelTemplateReportItemList();
		aSheet.getRow(BCsProtocolAuthorizationConsts.CAR_MODEL_ROW_INDEX).createCell(BCsProtocolAuthorizationConsts.HIDDEN_COLUMN_INDEX)
				.setCellValue((double) carModelList.size() + (aReportData.getTotalTemplateReportItemOTO() != null ? 1 : 0));

		for (int i = 0; i < promoCodeList.size(); i++) {
			aSheet.getRow(i).createCell(BCsProtocolAuthorizationConsts.PROMO_CODE_COLUMN_INDEX).setCellValue(
					promoCodeList.get(i).getPromoCodeId().getValue());
		}
	}

	//----------------STANDARD----------------------------------------------------------------------------------------

	private int createStandardTable(
			Sheet aSheet,
			BCiProtocolAuthorizationTemplateReportDataOTO aReportData,
			List<String> aDiscountTypeList) {

		int carModelCodeCellWidth = resolveCellWidth(aReportData, BCiProtocolAuthorizationCarModelTemplateReportItemOTO::getCarModelCode);
		int carModelNameCellWidth = resolveCellWidth(aReportData, BCiProtocolAuthorizationCarModelTemplateReportItemOTO::getCarModelName);
		int carLineNameCellWidth = resolveCellWidth(aReportData, BCiProtocolAuthorizationCarModelTemplateReportItemOTO::getCarLineName);
		int carLineCodeCellWidth = resolveCellWidth(aReportData, BCiProtocolAuthorizationCarModelTemplateReportItemOTO::getCarLineCode);

		createStandardHeader(
				aSheet,
				carModelCodeCellWidth,
				carModelNameCellWidth,
				carLineNameCellWidth,
				carLineCodeCellWidth);
		createPromoCodeHeader(
				aSheet,
				aReportData,
				aDiscountTypeList);
		createStandardCarModelRows(
				aSheet,
				carModelCodeCellWidth,
				carModelNameCellWidth,
				carLineNameCellWidth,
				carLineCodeCellWidth,
				aReportData);

		return carModelCodeCellWidth + carModelNameCellWidth + carLineNameCellWidth + carLineCodeCellWidth;
	}

	private int resolveCellWidth(
			BCiProtocolAuthorizationTemplateReportDataOTO aReportData,
			Function<BCiProtocolAuthorizationCarModelTemplateReportItemOTO, String> aGetTextFunction) {

		Integer maxTextLength = aReportData.getProtocolAuthorizationCarModelTemplateReportItemList().stream()
				.map(aProtocolAuthorizationCarModelTemplateReportItemOTO -> {
					String text = aGetTextFunction.apply(aProtocolAuthorizationCarModelTemplateReportItemOTO);
					return text == null ? 0 : text.length();
				})
				.max(Comparable::compareTo)
				.orElse(0);

		int cellWidth = maxTextLength / BCsProtocolAuthorizationConsts.COLUMN_WIDTH;
		cellWidth = Math.max(cellWidth, BCsProtocolAuthorizationConsts.DEFAULT_COLUMN_SPAN);
		cellWidth = Math.min(cellWidth, BCsProtocolAuthorizationConsts.MAXIMAL_COLUMN_SPAN);

		return cellWidth;
	}

	private void createStandardHeader(
			Sheet aSheet,
			int aCarModelCodeCellWidth,
			int aCarModelNameCellWidth,
			int aCarLineNameCellWidth,
			int aCarLineCodeCellWidth) {

		int headerWidth = aCarModelCodeCellWidth + aCarModelNameCellWidth + aCarLineNameCellWidth + aCarLineCodeCellWidth;

		Cell cell = createValueCell(
				aSheet.getRow(BCsProtocolAuthorizationConsts.FIRST_HEADER_ROW),
				BCsProtocolAuthorizationConsts.COLUMN_OFFSET - headerWidth,
				BCsLocalizator.getText(BCsProtocolAuthorizationConsts.PROMO_CODES),
				basicCellStyle);
		mergeColumns(cell, 1, headerWidth);

		createStandardCarModelRow(
				aSheet.getRow(BCsProtocolAuthorizationConsts.SECOND_HEADER_ROW),
				BCsLocalizator.getText(BCsProtocolAuthorizationConsts.CAR_MODEL_CODE),
				BCsLocalizator.getText(BCsProtocolAuthorizationConsts.CAR_MODEL_NAME),
				BCsLocalizator.getText(BCsProtocolAuthorizationConsts.CAR_LINE_NAME),
				BCsLocalizator.getText(BCsProtocolAuthorizationConsts.CAR_LINE_CODE),
				aCarModelCodeCellWidth,
				aCarModelNameCellWidth,
				aCarLineNameCellWidth,
				aCarLineCodeCellWidth);
	}

	private void createStandardCarModelRows(
			Sheet aSheet,
			int aCarModelCodeCellWidth,
			int aCarModelNameCellWidth,
			int aCarLineNameCellWidth,
			int aCarLineCodeCellWidth,
			BCiProtocolAuthorizationTemplateReportDataOTO aReportData) {

		int headerWidth = aCarModelCodeCellWidth + aCarModelNameCellWidth + aCarLineNameCellWidth + aCarLineCodeCellWidth;

		List<Pair<BCcDataId, BCnProtocolAuthorizationRestrictionValueType>> headerValueList = getPromoCodeRestrictionHeaderValueList(aReportData);

		int rowIndex = createTotalRow(
				aSheet,
				headerWidth,
				aReportData,
				headerValueList);

		for (BCiProtocolAuthorizationCarModelTemplateReportItemOTO carModelItemOTO : aReportData.getProtocolAuthorizationCarModelTemplateReportItemList()) {

			Row row = aSheet.getRow(rowIndex);
			createStandardCarModelRow(
					row,
					carModelItemOTO.getCarModelCode(),
					carModelItemOTO.getCarModelName(),
					carModelItemOTO.getCarLineName(),
					carModelItemOTO.getCarLineCode(),
					aCarModelCodeCellWidth,
					aCarModelNameCellWidth,
					aCarLineNameCellWidth,
					aCarLineCodeCellWidth);

			row.createCell(BCsProtocolAuthorizationConsts.CAR_MODEL_COLUMN_INDEX).setCellValue(
					carModelItemOTO.getProtocolAuthorizationCarModelId().getValue());
			row.createCell(BCsProtocolAuthorizationConsts.CAR_MODEL_IDENTIFICATION_COLUMN_INDEX).setCellValue(
					carModelItemOTO.getCarModelCode());

			createPromoCodeCells(
					row,
					headerValueList,
					carModelItemOTO.getRestrictionValueList());

			rowIndex++;
		}
	}

	private int createTotalRow(
			Sheet aSheet,
			int aHeaderWidth,
			BCiProtocolAuthorizationTemplateReportDataOTO aReportData,
			List<Pair<BCcDataId, BCnProtocolAuthorizationRestrictionValueType>> aHeaderValueList) {

		BCiProtocolAuthorizationCarModelTemplateReportItemOTO totalTemplateReportItemOTO = aReportData.getTotalTemplateReportItemOTO();
		int totalRowIndex = BCsProtocolAuthorizationConsts.ROW_OFFSET;

		if (totalTemplateReportItemOTO == null) {
			return totalRowIndex;
		}

		Row row = aSheet.getRow(totalRowIndex);

		Cell headerCell = createValueCell(
				row,
				BCsProtocolAuthorizationConsts.COLUMN_OFFSET - aHeaderWidth,
				BCsLocalizator.getText(BCsProtocolAuthorizationConsts.TOTAL),
				basicCellStyle);

		mergeColumns(headerCell, 1, aHeaderWidth);

		row.createCell(BCsProtocolAuthorizationConsts.CAR_MODEL_COLUMN_INDEX).setCellValue(
				totalTemplateReportItemOTO.getProtocolAuthorizationCarModelId().getValue());
		row.createCell(BCsProtocolAuthorizationConsts.CAR_MODEL_IDENTIFICATION_COLUMN_INDEX).setCellValue(
				BCsLocalizator.getText(BCsProtocolAuthorizationConsts.TOTAL));

		createPromoCodeCells(
				row,
				aHeaderValueList,
				totalTemplateReportItemOTO.getRestrictionValueList());

		return totalRowIndex + 1;
	}

	private void createStandardCarModelRow(
			Row aRow,
			String aCarModelCode,
			String aCarModelName,
			String aCarLineName,
			String aCarLineCode,
			int aCarModelCodeCellWidth,
			int aCarModelNameCellWidth,
			int aCarLineNameCellWidth,
			int aCarLineCodeCellWidth) {

		int headerWidth = aCarModelCodeCellWidth + aCarModelNameCellWidth + aCarLineNameCellWidth + aCarLineCodeCellWidth;

		int column = BCsProtocolAuthorizationConsts.COLUMN_OFFSET - headerWidth;

		Cell carModelCodeCell = createValueCell(
				aRow,
				column,
				aCarModelCode,
				basicCellStyle);

		mergeColumns(carModelCodeCell, 1, aCarModelCodeCellWidth);

		column = column + aCarModelCodeCellWidth;

		Cell carModelNameCell = createValueCell(
				aRow,
				column,
				aCarModelName,
				basicCellStyle);

		mergeColumns(carModelNameCell, 1, aCarModelNameCellWidth);

		column = column + aCarModelNameCellWidth;

		Cell carLineNameCell = createValueCell(
				aRow,
				column,
				aCarLineName,
				basicCellStyle);
		mergeColumns(carLineNameCell, 1, aCarLineNameCellWidth);

		column = column + aCarLineNameCellWidth;

		Cell carLineCodeCell = createValueCell(
				aRow,
				column,
				aCarLineCode,
				basicCellStyle);
		mergeColumns(carLineCodeCell, 1, aCarLineCodeCellWidth);
	}

	//----------------TENDER----------------------------------------------------------------------------------------

	private int createTenderTable(
			Sheet aSheet,
			BCiProtocolAuthorizationTemplateReportDataOTO aReportData,
			List<String> aDiscountTypeList) {

		int carLineNameCellWidth = resolveCellWidth(aReportData, BCiProtocolAuthorizationCarModelTemplateReportItemOTO::getCarLineName);
		int carLineCodeCellWidth = resolveCellWidth(aReportData, BCiProtocolAuthorizationCarModelTemplateReportItemOTO::getCarLineCode);
		int carUtilizationCellWidth = resolveCellWidth(aReportData, BCiProtocolAuthorizationCarModelTemplateReportItemOTO::getCarUtilization);

		int headerWidth = carLineNameCellWidth + carLineCodeCellWidth + carUtilizationCellWidth;

		createTenderHeader(
				aSheet,
				carLineNameCellWidth,
				carLineCodeCellWidth,
				carUtilizationCellWidth);
		createPromoCodeHeader(
				aSheet,
				aReportData,
				aDiscountTypeList);
		createTenderCarModelRows(
				aSheet,
				carLineNameCellWidth,
				carLineCodeCellWidth,
				carUtilizationCellWidth,
				aReportData);

		return headerWidth;
	}

	private void createTenderHeader(
			Sheet aSheet,
			int aCarLineNameCellWidth,
			int aCarLineCodeCellWidth,
			int aCarUtilizationCellWidth) {

		int headerWidth = aCarLineNameCellWidth + aCarLineCodeCellWidth + aCarUtilizationCellWidth;

		Cell cell = createValueCell(
				aSheet.getRow(BCsProtocolAuthorizationConsts.FIRST_HEADER_ROW),
				BCsProtocolAuthorizationConsts.COLUMN_OFFSET - headerWidth,
				BCsLocalizator.getText(BCsProtocolAuthorizationConsts.PROMO_CODES),
				basicCellStyle);
		mergeColumns(cell, 1, aCarLineNameCellWidth + aCarLineCodeCellWidth + aCarUtilizationCellWidth);

		Row row = aSheet.getRow(BCsProtocolAuthorizationConsts.SECOND_HEADER_ROW);

		createTenderCarModelRow(
				row,
				1,
				BCsLocalizator.getText(BCsProtocolAuthorizationConsts.CAR_LINE_NAME),
				BCsLocalizator.getText(BCsProtocolAuthorizationConsts.CAR_LINE_CODE),
				BCsLocalizator.getText(BCsProtocolAuthorizationConsts.CAR_UTILIZATION),
				aCarLineNameCellWidth,
				aCarLineCodeCellWidth,
				aCarUtilizationCellWidth);
	}

	private void createTenderCarModelRows(
			Sheet aSheet,
			int aCarLineNameCellWidth,
			int aCarLineCodeCellWidth,
			int aCarUtilizationCellWidth,
			BCiProtocolAuthorizationTemplateReportDataOTO aReportData) {

		int headerWidth = aCarLineNameCellWidth + aCarLineCodeCellWidth + aCarUtilizationCellWidth;

		List<Pair<BCcDataId, BCnProtocolAuthorizationRestrictionValueType>> headerValueList = getPromoCodeRestrictionHeaderValueList(aReportData);

		int rowIndex = createTotalRow(
				aSheet,
				headerWidth,
				aReportData,
				headerValueList);

		String carLineName = null;
		for (BCiProtocolAuthorizationCarModelTemplateReportItemOTO carModelItemOTO : aReportData.getProtocolAuthorizationCarModelTemplateReportItemList()) {

			Row row;
			Integer carLineRowSpan;
			if (carLineName != null) {
				if (!carLineName.equals(carModelItemOTO.getCarLineName())) {
					throw new IllegalStateException("Tender data inconsistency!");
				}
				else {
					row = aSheet.getRow(rowIndex);
					carLineName = null;
					carLineRowSpan = null;
				}
			}
			else {
				row = aSheet.getRow(rowIndex);
				carLineName = carModelItemOTO.getCarLineName();
				carLineRowSpan = 2;
			}

			createTenderCarModelRow(
					row,
					carLineRowSpan,
					carModelItemOTO.getCarLineName(),
					carModelItemOTO.getCarLineCode(),
					carModelItemOTO.getCarUtilization(),
					aCarLineNameCellWidth,
					aCarLineCodeCellWidth,
					aCarUtilizationCellWidth);

			row.createCell(BCsProtocolAuthorizationConsts.CAR_MODEL_COLUMN_INDEX).setCellValue(
					carModelItemOTO.getProtocolAuthorizationCarModelId().getValue());
			row.createCell(BCsProtocolAuthorizationConsts.CAR_MODEL_IDENTIFICATION_COLUMN_INDEX).setCellValue(
					carModelItemOTO.getCarUtilization());

			createPromoCodeCells(
					row,
					headerValueList,
					carModelItemOTO.getRestrictionValueList());

			rowIndex++;
		}
	}

	private void createTenderCarModelRow(
			Row aRow,
			Integer aCarLineRowSpan,
			String aCarLineName,
			String aCarLineCode,
			String aCarUtilization,
			int aCarLineNameCellWidth,
			int aCarLineCodeCellWidth,
			int aCarUtilizationCellWidth) {

		int headerWidth = aCarLineNameCellWidth + aCarLineCodeCellWidth + aCarUtilizationCellWidth;

		int column = BCsProtocolAuthorizationConsts.COLUMN_OFFSET - headerWidth;

		if (aCarLineRowSpan != null) {
			Cell carLineNameCell = createValueCell(
					aRow,
					column,
					aCarLineName,
					basicCellStyle);
			mergeColumns(carLineNameCell, aCarLineRowSpan, aCarLineNameCellWidth);
		}

		column = column + aCarLineNameCellWidth;

		if (aCarLineRowSpan != null) {
			Cell carLineCodeCell = createValueCell(
					aRow,
					column,
					aCarLineCode,
					basicCellStyle);
			mergeColumns(carLineCodeCell, aCarLineRowSpan, aCarLineCodeCellWidth);
		}

		column = column + aCarLineCodeCellWidth;

		Cell carUtilizationCell = createValueCell(
				aRow,
				column,
				aCarUtilization,
				basicCellStyle);
		mergeColumns(carUtilizationCell, 1, aCarUtilizationCellWidth);
	}

	//-----------------------------------------PROMO CODE PART--------------------------------------------------

	private List<Pair<BCcDataId, BCnProtocolAuthorizationRestrictionValueType>> getPromoCodeRestrictionHeaderValueList(
			BCiProtocolAuthorizationTemplateReportDataOTO aReportData) {

		return aReportData.getPromoCodeList().stream()
				.map(promoCode -> aReportData.getRestrictionType().getSupportedRestrictionValueTypeList().stream().map(restrictionValueType -> Pair.of(
						promoCode.getPromoCodeId(),
						restrictionValueType)).collect(Collectors.toList()))
				.flatMap(List::stream)
				.collect(Collectors.toList());
	}

	private void createPromoCodeHeader(
			Sheet aSheet,
			BCiProtocolAuthorizationTemplateReportDataOTO aReportData,
			List<String> aDiscountTypeList) {

		int discountTypeListSize = aDiscountTypeList.size();

		Row promoCodeRow = aSheet.getRow(BCsProtocolAuthorizationConsts.FIRST_HEADER_ROW);
		Row discountTypeRow = aSheet.getRow(BCsProtocolAuthorizationConsts.SECOND_HEADER_ROW);

		int i = 0;
		boolean someSimilarPromoCode = false;
		for (BCiProtocolAuthorizationPromoCodeTemplateReportItemOTO promoCode : aReportData.getPromoCodeList()) {
			Cell cell = createValueCell(
					promoCodeRow,
					BCsProtocolAuthorizationConsts.COLUMN_OFFSET + i,
					promoCode.getPromoCode() + (promoCode.isSimilar() ? ("\n" + promoCode.getValidSince() + "-" + promoCode.getValidUntil()) : ""),
					basicCellStyle);

			if (promoCode.isSimilar()) {
				cell.getCellStyle().setWrapText(true);
				someSimilarPromoCode = true;
			}

			if (discountTypeListSize > 1) {
				mergeColumns(cell, 1, discountTypeListSize);
			}

			for (int j = 0; j < discountTypeListSize; j++) {
				String discountTypeName = aDiscountTypeList.get(j);
				createValueCell(
						discountTypeRow,
						BCsProtocolAuthorizationConsts.COLUMN_OFFSET + i + j,
						discountTypeName,
						basicCellStyle);
			}

			i = i + discountTypeListSize;
		}

		if (someSimilarPromoCode) {
			promoCodeRow.setHeight((short) (promoCodeRow.getHeight() * 2));
		}
	}

	private void createPromoCodeCells(
			Row aRow,
			List<Pair<BCcDataId, BCnProtocolAuthorizationRestrictionValueType>> aHeaderValueList,
			List<BCiProtocolAuthorizationRestrictionTemplateReportItemOTO> aDiscountValueList) {

		int column = BCsProtocolAuthorizationConsts.COLUMN_OFFSET;

		if (aHeaderValueList.size() != aDiscountValueList.size()) {
			throw new IllegalStateException("Header promo code/discount list size must be same as discount value list!");
		}

		for (int i = 0; i < aDiscountValueList.size(); i++) {
			Pair<BCcDataId, BCnProtocolAuthorizationRestrictionValueType> headerValue = aHeaderValueList.get(i);
			BCiProtocolAuthorizationRestrictionTemplateReportItemOTO discountTemplateReportItemOTO = aDiscountValueList.get(i);

			if (!headerValue.getKey().equals(discountTemplateReportItemOTO.getPromoCodeId())
					|| !headerValue.getValue().equals(discountTemplateReportItemOTO.getRestrictionValueType())) {
				throw new IllegalStateException("Header promo code id and discount type must be same as for discount report item!");
			}

			BigDecimal value;
			BCnProtocolAuthorizationRestrictionValueType restrictionValueType = discountTemplateReportItemOTO.getRestrictionValueType();

			CellStyle cellStyle;
			if (BCnProtocolAuthorizationRestrictionValueType.PERCENTAGE.equals(restrictionValueType)) {
				cellStyle = aRow.getRowStyle().getLocked() ? lockedPercentageCellStyle : unlockedPercentageCellStyle;
				value = BCsCommonUtils.convertPercentageToNumber(discountTemplateReportItemOTO.getRestrictionValue());
			}
			else if (BCnProtocolAuthorizationRestrictionValueType.AMOUNT.equals(restrictionValueType)) {
				cellStyle = aRow.getRowStyle().getLocked() ? lockedAmountCellStyle : unlockedAmountCellStyle;
				value = discountTemplateReportItemOTO.getRestrictionValue();
			}
			else {
				throw new IllegalStateException("Unsupported restriction type [" + restrictionValueType + "]!");
			}

			Cell cell = aRow.createCell(column);
			if (value != null) {
				cell.setCellValue(value.doubleValue());
			}
			cell.setCellStyle(cellStyle);

			column = column + 1;
		}
	}

	//---------------------------INFORMATION TABLE----------------------------------------------------------
	private void createInformationTable(
			Sheet aSheet,
			int aColumn,
			BCiProtocolAuthorizationTemplateReportDataOTO aReportData) {

		int marketRowIndex = BCsProtocolAuthorizationConsts.INFORMATION_TABLE_ROW_OFFSET;

		createInformationRow(
				aSheet,
				aColumn,
				BCsProtocolAuthorizationConsts.MARKET,
				aReportData.getMarketName(),
				marketRowIndex);

		int mandantRowIndex = marketRowIndex + 1;

		createInformationRow(
				aSheet,
				aColumn,
				BCsProtocolAuthorizationConsts.MANDANT,
				BCsLocalizator.getText(aReportData.getMandant().getLocalizationKey()),
				mandantRowIndex);

		int authorizationLevelRowIndex = mandantRowIndex + 1;

		createInformationRow(
				aSheet,
				aColumn,
				BCsProtocolAuthorizationConsts.AUTHORIZATION_LEVEL,
				BCsLocalizator.getText(aReportData.getProtocolAuthorizationLevel().getLocalizationKey()),
				authorizationLevelRowIndex);

		int protocolBehaviorRowIndex = authorizationLevelRowIndex + 1;

		createInformationRow(
				aSheet,
				aColumn,
				BCsProtocolAuthorizationConsts.PROTOCOL_BEHAVIOR,
				BCsLocalizator.getText(aReportData.getProtocolBehavior().getLocalizationKey()),
				protocolBehaviorRowIndex);

		int protocolAuthorizationTypeRowIndex = protocolBehaviorRowIndex + 1;

		createInformationRow(
				aSheet,
				aColumn,
				BCsProtocolAuthorizationConsts.PROTOCOL_AUTHORIZATION_TYPE,
				BCsLocalizator.getText(aReportData.getProtocolAuthorizationType().getLocalizationKey()),
				protocolAuthorizationTypeRowIndex);
	}

	private void createInformationRow(
			Sheet aSheet,
			int aColumn,
			BCiResourceKey aName,
			String aValue,
			int aRow) {

		Row row = aSheet.getRow(aRow);

		createInformationColumn(
				row,
				aColumn,
				BCsLocalizator.getText(aName));

		createInformationColumn(
				row,
				aColumn + BCsProtocolAuthorizationConsts.INFORMATION_TABLE_COLUMN_SPAN,
				aValue);
	}

	private void createInformationColumn(
			Row aRow,
			int aColumn,
			String aValue) {

		Cell cell = createValueCell(
				aRow,
				aColumn,
				aValue,
				basicCellStyle);
		mergeColumns(cell, 1, BCsProtocolAuthorizationConsts.INFORMATION_TABLE_COLUMN_SPAN);
	}

	//-----------------------------------------------------------------------------------------------------------

	private void autoSizePromoCodeColumns(
			Sheet aSheet,
			BCiProtocolAuthorizationTemplateReportDataOTO aReportData) {

		for (int columnIndex = BCsProtocolAuthorizationConsts.COLUMN_OFFSET;
				 columnIndex < BCsProtocolAuthorizationConsts.COLUMN_OFFSET
						 + (aReportData.getPromoCodeList().size() * aReportData.getRestrictionType().getSupportedRestrictionValueTypeList().size());
				 columnIndex++) {
			aSheet.setColumnWidth(columnIndex, 5000);
		}
	}
}
