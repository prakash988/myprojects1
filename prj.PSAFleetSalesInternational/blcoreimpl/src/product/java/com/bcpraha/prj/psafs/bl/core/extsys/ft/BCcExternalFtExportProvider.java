package com.bcpraha.prj.psafs.bl.core.extsys.ft;

import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Calendar;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.stream.Collectors;

import org.apache.commons.compress.utils.FileNameUtils;
import org.apache.poi.ss.SpreadsheetVersion;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.CreationHelper;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.streaming.SXSSFWorkbook;
import org.hibernate.LockMode;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.BCiDocumentOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.spring.orm.concurrency.BCiTransactionalConcurrencyMediator;
import com.bcpraha.common.util.datatype.BCcDateRange;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.export.excel.BCsPoiUtils;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.common.BCnDataLifecycleState;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemDataExportType;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemOperationType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolBehavior;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolCarModelSetType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolDealerAccessType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolState;
import com.bcpraha.prj.psafs.bl.common.report.BCsPoiReportUtils;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCcExternalCommonExportProvider;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCcExternalDefaultExportResult;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalExportLogCommand;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalExportResult;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.car.BCiCarModelDAO;
import com.bcpraha.prj.psafs.dal.dao.extsys.BCiExternalSystemDAO;
import com.bcpraha.prj.psafs.dal.dao.protocol.BCiProtocolDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelVersionEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarModelVersionEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerBusinessTypeEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerLeaserEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemConfigurationEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemLogEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProfitabilityStudyCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcPromoCodeEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolBaseConditionCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolBaseConditionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolCarModelOptionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolCarModelVersionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolDealerAccessEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolLeaserEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolPromoCodeEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolTypeEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcCurrencyEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcKamDistrictEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSystemConfigurationEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;

/**
 * <p>
 * Title: {@link BCcExternalFtExportProvider}
 * </p>
 * <p>
 * Description: External FT export provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 09.11.2022 15:18
 */
@Service
public class BCcExternalFtExportProvider extends BCcExternalCommonExportProvider implements BCiExternalFtExportProvider {

	private static final String DATA_EXTENSION = "zip";
	private static final int BATCH_SIZE = 5000;
	private static final int ROW_ACCESS_WINDOW_SIZE = 500;
	private static final List<BCnProtocolState> PROTOCOL_STATE_LIST = List.of(
			BCnProtocolState.ACTIVE,
			BCnProtocolState.RELEASED,
			BCnProtocolState.EXPIRED,
			BCnProtocolState.CANCELED);

	@Override
	public BCiExternalExportResult exportData(
			BCiSessionUser aSessionUser,
			BCcDataId aMarketMandantId,
			BCcDataId aExternalSystemId,
			BCnExternalSystemDataExportType aExportType,
			BCiExternalExportLogCommand aExportLogCommand) {

		AtomicInteger monthCount = new AtomicInteger();
		AtomicReference<String> fileNamePattern = new AtomicReference<>();
		AtomicReference<String> currencySymbol = new AtomicReference<>();
		getTransactionalConcurrencyMediator().execute(
				() -> {

					BCiDaoManager daoManager = getDaoManager();
					BCiExternalSystemDAO externalSystemDAO = daoManager.getExternalSystemDAO();
					BCiSystemDAO systemDAO = daoManager.getSystemDAO();

					BCcExternalSystemConfigurationEO externalSystemConfigurationEO = externalSystemDAO.findExternalSystemConfiguration(
							aExternalSystemId,
							aMarketMandantId);
					if (externalSystemConfigurationEO == null) {
						throw new IllegalStateException("Configuration for FT not found");
					}
					if (externalSystemConfigurationEO.getExportFileNamePattern() == null) {
						throw new IllegalStateException("Invalid configuration");
					}
					fileNamePattern.set(externalSystemConfigurationEO.getExportFileNamePattern());

					BCcSystemConfigurationEO systemConfigurationEO = systemDAO.getSystemConfiguration(aMarketMandantId);
					monthCount.set(systemConfigurationEO.getFtExportTerminatedProtocolsThresholdInMonths());

					BCcMarketMandantEO marketMandantEO = systemDAO.getMarketMandant(aMarketMandantId);
					BCcCurrencyEO currencyEO = marketMandantEO.getMarket().getCurrency();
					currencySymbol.set(currencyEO.getCurrencySymbol());

				},
				BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND,
				"FT Export - loading configuration");

		BCcDataId externalSystemLogId = aExportLogCommand.logExport(
				aSessionUser.getUserId(),
				BCnExternalSystemOperationType.DATA_EXPORT,
				aExportType,
				0,
				null);

		BCiExternalExportResult exportResult;
		try {
			exportData(aMarketMandantId, monthCount.get(), currencySymbol.get(), externalSystemLogId, fileNamePattern.get());
			exportResult = createResult(externalSystemLogId);
		}
		catch (Throwable aException) {
			throw new RuntimeException("Data export has failed!", aException);
		}

		return exportResult;
	}

	private File exportData(
			BCcDataId aMarketMandantId,
			int aMonthCount,
			String aCurrencySymbol,
			BCcDataId aExternalSystemLogId,
			String aFileNamePattern) throws IOException {

		Date calculatedDate = calculateDate(aMonthCount);

		Workbook workbook = new SXSSFWorkbook(ROW_ACCESS_WINDOW_SIZE);
		CellStyle dateCellStyle = createDateCellStyle(workbook);
		exportProtocolCarModels(workbook, aMarketMandantId, calculatedDate, aCurrencySymbol, dateCellStyle, aExternalSystemLogId);
		exportProtocolCarModelVersions(workbook, aMarketMandantId, calculatedDate, aExternalSystemLogId);

		File exportFile = createExportFile(BCcExternalFtConfiguration.getOutputPath(), aFileNamePattern);
		try (BufferedOutputStream bos = new BufferedOutputStream(new FileOutputStream(exportFile))) {
			workbook.write(bos);
		}
		catch (Throwable aException) {
			throw new RuntimeException("FT export failed!", aException);
		}
		return exportFile;
	}

	@Override
	protected String formatFileName(String aFileName, int aCounter) {

		String baseName = FileNameUtils.getBaseName(aFileName);
		String extension = FileNameUtils.getExtension(aFileName);
		String suffix = String.format("%03d", aCounter);

		String result = "";
		if (baseName != null) {
			result += baseName + "_";
		}
		result += suffix;
		if (extension != null) {
			result += "." + extension;
		}

		return result;
	}

	private CellStyle createDateCellStyle(Workbook aWorkbook) {
		CellStyle cellStyle = aWorkbook.createCellStyle();
		CreationHelper creationHelper = aWorkbook.getCreationHelper();
		cellStyle.setDataFormat(creationHelper.createDataFormat().getFormat("dd.MM. yyyy"));
		return cellStyle;
	}

	private Date calculateDate(int aMonthCount) {

		Date currentDate = BCsDateTimeUtils.createCurrentDate();

		int yearCount = aMonthCount / 12;
		int monthCount = aMonthCount % 12;

		Calendar calendar = Calendar.getInstance();
		calendar.setTime(currentDate);
		calendar.set(Calendar.DAY_OF_MONTH, 1);
		int month = calendar.get(Calendar.MONTH);
		int year = calendar.get(Calendar.YEAR);

		if (month < monthCount) {
			monthCount -= month;
			month = 11;
			year--;
		}

		month -= monthCount;
		year -= yearCount;

		calendar.set(Calendar.MONTH, month);
		calendar.set(Calendar.YEAR, year);

		return calendar.getTime();
	}

	private void exportProtocolCarModels(
			Workbook aWorkbook,
			BCcDataId aMarketMandantId,
			Date aCalculatedDate,
			String aCurrencySymbol,
			CellStyle aDateCellStyle,
			BCcDataId aExternalSystemLogId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();
		BCiExternalSystemDAO externalSystemDAO = daoManager.getExternalSystemDAO();

		AtomicInteger rowNum = new AtomicInteger(1);
		AtomicInteger sheetNumber = new AtomicInteger(1);
		AtomicReference<Sheet> sheet = new AtomicReference<>(createProtocolCarModelSheet(
				aWorkbook,
				sheetNumber.getAndIncrement(),
				aCurrencySymbol));

		AtomicReference<BCcDataId> lastProtocolCarModelId = new AtomicReference<>(null);
		do {

			getTransactionalConcurrencyMediator().execute(
					() -> {
						List<BCcProtocolCarModelEO> protocolCarModelList = protocolDAO.getProtocolCarModelList(
								aMarketMandantId,
								PROTOCOL_STATE_LIST,
								null,
								BCcDateRange.of(aCalculatedDate, null),
								false,
								false,
								lastProtocolCarModelId.get(),
								BATCH_SIZE);

						BCcExportDataCache exportDataCache = new BCcExportDataCache();

						lastProtocolCarModelId.set(null);
						for (BCcProtocolCarModelEO protocolCarModelEO : protocolCarModelList) {
							if (rowNum.get() > SpreadsheetVersion.EXCEL2007.getLastRowIndex()) {
								sheet.set(createProtocolCarModelSheet(aWorkbook, sheetNumber.getAndIncrement(), aCurrencySymbol));
								rowNum.set(1);
							}
							exportProtocolCarModel(sheet.get().createRow(rowNum.getAndIncrement()), protocolCarModelEO, exportDataCache, aDateCellStyle);
							lastProtocolCarModelId.set(protocolCarModelEO.getProtocolCarModelId());
						}

						BCcExternalSystemLogEO externalSystemLogEO = externalSystemDAO.getExternalSystemLog(
								aExternalSystemLogId,
								LockMode.PESSIMISTIC_WRITE);
						externalSystemLogEO.setProcessedRecordCount(externalSystemLogEO.getProcessedRecordCount() + protocolCarModelList.size());

					},
					BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND,
					"FT Export batch update");

		}
		while (lastProtocolCarModelId.get() != null);

	}

	private Sheet createProtocolCarModelSheet(Workbook aWorkbook, int aNumber, String aCurrencySymbol) {
		String sheetName = aNumber > 1 ? "Discount " + aNumber : "Discount";
		Sheet sheet = aWorkbook.createSheet(sheetName);
		sheet.setDefaultColumnWidth(15);
		Row headerRow = sheet.createRow(0);
		createProtocolCarModelSheetHeader(headerRow, aCurrencySymbol);
		Cell firstCell = headerRow.getCell(headerRow.getFirstCellNum());
		Cell lastCell = headerRow.getCell(headerRow.getLastCellNum() - 1);
		sheet.setAutoFilter(new CellRangeAddress(0, 0, firstCell.getColumnIndex(), lastCell.getColumnIndex()));
		return sheet;
	}

	private void createProtocolCarModelSheetHeader(Row aRow, String aCurrencySymbol) {
		int colIdx = 0;
		createCell(aRow, colIdx++, "Account_ID");
		createCell(aRow, colIdx++, "National ID");
		createCell(aRow, colIdx++, "Customer Name");
		createCell(aRow, colIdx++, "customer care type");
		createCell(aRow, colIdx++, "owner");
		createCell(aRow, colIdx++, "portfolio");
		createCell(aRow, colIdx++, "leaser");
		createCell(aRow, colIdx++, "account type");
		createCell(aRow, colIdx++, "relation type");
		createCell(aRow, colIdx++, "parent customer name");
		createCell(aRow, colIdx++, "protocol ID");
		createCell(aRow, colIdx++, "business type");
		createCell(aRow, colIdx++, "protocol level");
		createCell(aRow, colIdx++, "sales type");
		createCell(aRow, colIdx++, "standard / tender");
		createCell(aRow, colIdx++, "promo code");
		createCell(aRow, colIdx++, "promo code name");
		createCell(aRow, colIdx++, "valid since");
		createCell(aRow, colIdx++, "valid to");
		createCell(aRow, colIdx++, "protocol state");
		createCell(aRow, colIdx++, "comment");
		createCell(aRow, colIdx++, "dealer access type");
		createCell(aRow, colIdx++, "discount ID");
		createCell(aRow, colIdx++, "volume");
		createCell(aRow, colIdx++, "valid since");
		createCell(aRow, colIdx++, "valid to");
		createCell(aRow, colIdx++, "discount line state");
		createCell(aRow, colIdx++, "car model code");
		createCell(aRow, colIdx++, "car model name");
		createCell(aRow, colIdx++, "option type");
		createCell(aRow, colIdx++, "discount %");
		createCell(aRow, colIdx++, "discount " + aCurrencySymbol);
		createCell(aRow, colIdx++, "dealer_rest_margin");
		createCell(aRow, colIdx++, "dealer_rest_margin_amount");
		createCell(aRow, colIdx++, "car_model_version_count");
		createCell(aRow, colIdx++, "protocol_car_model_version_count");
		createCell(aRow, colIdx++, "car_model_option_count");
		createCell(aRow, colIdx++, "protocol_car_model_option_count");
		createCell(aRow, colIdx++, "Migrated / native");
		createCell(aRow, colIdx++, "Dealers");
		createCell(aRow, colIdx, "Leasers");
	}

	private void exportProtocolCarModel(
			Row aRow,
			BCcProtocolCarModelEO aProtocolCarModelEO,
			BCcExportDataCache aExportDataCache,
			CellStyle aDateCellStyle) {

		BCcCustomerData customerData = aExportDataCache.getCustomerData(aProtocolCarModelEO);
		BCcProtocolData protocolData = aExportDataCache.getProtocolData(aProtocolCarModelEO);

		BCcProtocolBaseConditionCarModelEO protocolBaseConditionCarModelEO = aProtocolCarModelEO.getProtocolBaseConditionCarModel();
		BCcCarModelEO carModelEO = protocolBaseConditionCarModelEO.getCarModel();
		BCcProfitabilityStudyCarModelEO profitabilityStudyCarModelEO = aProtocolCarModelEO.getProfitabilityStudyCarModel();

		int colIdx = 0;
		createCell(aRow, colIdx++, customerData.getCustomerCode());
		createCell(aRow, colIdx++, customerData.getCustomerNationalIdent());
		createCell(aRow, colIdx++, customerData.getCustomerLegalName());
		createCell(aRow, colIdx++, customerData.getCustomerCareType());
		createCell(aRow, colIdx++, customerData.getKamResponsibleUser());
		createCell(aRow, colIdx++, customerData.getKamDistrictName());
		createCell(aRow, colIdx++, customerData.getIsLeaser());
		createCell(aRow, colIdx++, customerData.getCustomerBusinessType());
		createCell(aRow, colIdx++, customerData.getCustomerRelationType());
		createCell(aRow, colIdx++, customerData.getMasterCustomerLegalName());
		createCell(aRow, colIdx++, protocolData.getProtocolCode());
		createCell(aRow, colIdx++, protocolData.getProtocolTypeName());
		createCell(aRow, colIdx++, protocolData.getProtocolLevel());
		createCell(aRow, colIdx++, protocolData.getProtocolSalesType());
		createCell(aRow, colIdx++, protocolData.getProtocolBehaviorType());
		createCell(aRow, colIdx++, protocolData.getPromoCodes());
		createCell(aRow, colIdx++, protocolData.getPromoCodeNames());
		createCell(aRow, colIdx++, protocolData.getValidSince(), aDateCellStyle);
		createCell(aRow, colIdx++, protocolData.getValidUntil(), aDateCellStyle);
		createCell(aRow, colIdx++, protocolData.getProtocolState());
		createCell(aRow, colIdx++, protocolData.getComment());
		createCell(aRow, colIdx++, protocolData.getProtocolDealerAccessType());
		createCell(aRow, colIdx++, aProtocolCarModelEO.getProtocolCarModelCode());
		createCell(aRow, colIdx++, aProtocolCarModelEO.getCarCount());
		createCell(aRow, colIdx++, aProtocolCarModelEO.getValidSince(), aDateCellStyle);
		createCell(aRow, colIdx++, BCsPoiReportUtils.normalizeValidUntil(aProtocolCarModelEO.getValidUntil()), aDateCellStyle);
		createCell(aRow, colIdx++, localize(resolveProtocolValidityDependentDataState(aProtocolCarModelEO)));
		createCell(aRow, colIdx++, carModelEO.getCarModelCode());
		createCell(aRow, colIdx++, carModelEO.getCarModelName());
		createCell(aRow, colIdx++, localize(aProtocolCarModelEO.getDiscountType()));
		createCell(aRow, colIdx++, aProtocolCarModelEO.getDiscount());
		createCell(aRow, colIdx++, profitabilityStudyCarModelEO == null ? null : profitabilityStudyCarModelEO.getDiscountAmount());
		createCell(aRow, colIdx++, aProtocolCarModelEO.getDealerRestMargin());
		createCell(aRow, colIdx++, aProtocolCarModelEO.getDealerRestMarginAmount());
		createCell(aRow, colIdx++, carModelEO.getCarModelVersionCollection().size());
		createCell(aRow, colIdx++, aProtocolCarModelEO.getProtocolCarModelVersionCollection().stream()
				.filter(BCcProtocolCarModelVersionEO::getSelected)
				.count());
		createCell(aRow, colIdx++, carModelEO.getCarModelOptionCollection().size());
		createCell(aRow, colIdx++, aProtocolCarModelEO.getProtocolCarModelOptionCollection().stream()
				.filter(BCcProtocolCarModelOptionEO::getSelected)
				.count());
		createCell(aRow, colIdx++, protocolData.getMigrated());
		createCell(aRow, colIdx++, protocolData.getDealers());
		createCell(aRow, colIdx, protocolData.getLeasers());
	}

	private void exportProtocolCarModelVersions(
			Workbook aWorkbook,
			BCcDataId aMarketMandantId,
			Date aCalculatedDate,
			BCcDataId aExternalSystemLogId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();
		BCiExternalSystemDAO externalSystemDAO = daoManager.getExternalSystemDAO();

		AtomicInteger rowNum = new AtomicInteger(1);
		AtomicInteger sheetNumber = new AtomicInteger(1);
		AtomicReference<Sheet> sheet = new AtomicReference<>(createCarModelVersionSheet(aWorkbook, sheetNumber.getAndIncrement()));

		AtomicReference<BCcDataId> lastCarModelVersionId = new AtomicReference<>(null);
		do {
			getTransactionalConcurrencyMediator().execute(
					() -> {
						List<BCcCarModelVersionEO> carModelVersionList = carModelDAO.getCarModelVersionList(
								aMarketMandantId,
								PROTOCOL_STATE_LIST,
								null,
								BCcDateRange.of(aCalculatedDate, null),
								false,
								lastCarModelVersionId.get(),
								BATCH_SIZE);

						lastCarModelVersionId.set(null);
						for (BCcCarModelVersionEO carModelVersionEO : carModelVersionList) {
							if (rowNum.get() > SpreadsheetVersion.EXCEL2007.getLastRowIndex()) {
								sheet.set(createCarModelVersionSheet(aWorkbook, sheetNumber.getAndIncrement()));
								rowNum.set(1);
							}
							exportCarModelVersion(sheet.get().createRow(rowNum.getAndIncrement()), carModelVersionEO);
							lastCarModelVersionId.set(carModelVersionEO.getCarModelVersionId());
						}

						BCcExternalSystemLogEO externalSystemLogEO = externalSystemDAO.getExternalSystemLog(
								aExternalSystemLogId,
								LockMode.PESSIMISTIC_WRITE);
						externalSystemLogEO.setProcessedRecordCount(externalSystemLogEO.getProcessedRecordCount() + carModelVersionList.size());
					},
					BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND,
					"FT Export batch update");

		}
		while (lastCarModelVersionId.get() != null);

	}

	private void createCarModelVersionSheetHeader(Row aRow) {
		int colIdx = 0;
		createCell(aRow, colIdx++, "car model code");
		createCell(aRow, colIdx++, "car model name");
		createCell(aRow, colIdx++, "lcdv code");
		createCell(aRow, colIdx++, "car model version name");
		createCell(aRow, colIdx, "state");
	}

	private void exportCarModelVersion(Row aRow, BCcCarModelVersionEO aCarModelVersionEO) {

		BCcCarModelEO carModelEO = aCarModelVersionEO.getCarModel();
		BCcExternalCarModelVersionEO externalCarModelVersionEO = aCarModelVersionEO.getExternalCarModelVersion();

		int colIdx = 0;
		createCell(aRow, colIdx++, carModelEO.getCarModelCode());
		createCell(aRow, colIdx++, carModelEO.getCarModelName());
		createCell(aRow, colIdx++, externalCarModelVersionEO.getCarModelVersionCode());
		createCell(aRow, colIdx++, externalCarModelVersionEO.getCarModelVersionName());
		createCell(aRow, colIdx, localize(externalCarModelVersionEO.getState()));
	}

	private Sheet createCarModelVersionSheet(Workbook aWorkbook, int aNumber) {
		String sheetName = aNumber > 1 ? "LCDV mapping " + aNumber : "LCDV mapping";
		Sheet sheet = aWorkbook.createSheet(sheetName);
		sheet.setDefaultColumnWidth(15);
		Row headerRow = sheet.createRow(0);
		createCarModelVersionSheetHeader(headerRow);
		Cell firstCell = headerRow.getCell(headerRow.getFirstCellNum());
		Cell lastCell = headerRow.getCell(headerRow.getLastCellNum() - 1);
		sheet.setAutoFilter(new CellRangeAddress(0, 0, firstCell.getColumnIndex(), lastCell.getColumnIndex()));
		return sheet;
	}

	private String localize(BCiLocalizedEnumItem aItem) {
		return BCsLocalizator.getText(aItem.getLocalizationKey(), Locale.UK);
	}

	private void createCell(Row aRow, int aColIdx, Object aValue, CellStyle aCellStyle) {
		if (aValue != null) {
			BCsPoiUtils.createValueCell(aRow, aColIdx, aValue, aCellStyle);
		}
	}

	private void createCell(Row aRow, int aColIdx, Object aValue) {
		if (aValue != null) {
			BCsPoiUtils.createValueCell(aRow, aColIdx, aValue, null);
		}
	}

	private BCiExternalExportResult createResult(BCcDataId aExternalSystemLogId) {
		BCcExternalDefaultExportResult exportResult = getTransactionalConcurrencyMediator().execute(
				() -> {

					BCiDaoManager daoManager = getDaoManager();
					BCiExternalSystemDAO externalSystemDAO = daoManager.getExternalSystemDAO();

					BCcExternalSystemLogEO externalSystemLogEO = externalSystemDAO.getExternalSystemLog(
							aExternalSystemLogId,
							LockMode.PESSIMISTIC_WRITE);

					BCiDocumentOTO documentOTO = updateExternalSystemExportLog(
							externalSystemLogEO.getExternalSystemLogId(),
							/* file might be too big to store */
							null,
							externalSystemLogEO.getProcessedRecordCount(),
							DATA_EXTENSION);

					return new BCcExternalDefaultExportResult(
							externalSystemLogEO.getExternalSystemLogId(),
							documentOTO,
							externalSystemLogEO.getProcessedRecordCount());
				},
				BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND,
				"FT Export - creating result");

		return exportResult;
	}

	private BCcCustomerData resolveCustomerData(BCcCustomerEO aCustomerEO) {

		BCcCustomerEO masterCustomerEO = aCustomerEO.getMasterCustomer();
		BCcCustomerBusinessTypeEO customerBusinessTypeEO = aCustomerEO.getCustomerBusinessType();
		BCcKamDistrictEO kamDistrictEO = aCustomerEO.getFinalKamDistrict();
		BCcUserEO kamResponsibleUser = kamDistrictEO == null ? null : kamDistrictEO.getResponsibleUser();

		BCcCustomerData customerData = new BCcCustomerData();
		customerData.setCustomerCode(aCustomerEO.getCustomerCode());
		customerData.setCustomerNationalIdent(aCustomerEO.getCustomerNationalIdent());
		customerData.setCustomerLegalName(aCustomerEO.getCustomerLegalName());
		customerData.setCustomerCareType(aCustomerEO.getCustomerCareType().getItemCode());
		customerData.setKamResponsibleUser(kamResponsibleUser == null
				? null
				: BCsCommonUtils.resolveDisplayName(kamResponsibleUser.getFirstName(), kamResponsibleUser.getLastName()));
		customerData.setKamDistrictName(kamDistrictEO == null ? null : kamDistrictEO.getKamDistrictName());
		customerData.setIsLeaser(aCustomerEO.isLeaser() ? "true" : "false");
		customerData.setCustomerBusinessType(customerBusinessTypeEO == null ? null : customerBusinessTypeEO.getCustomerBusinessTypeName());
		customerData.setCustomerRelationType(aCustomerEO.getCustomerRelationType().getItemCode());
		customerData.setMasterCustomerLegalName(masterCustomerEO == null ? null : masterCustomerEO.getCustomerLegalName());
		return customerData;
	}

	private BCcProtocolData resolveProtocolData(BCcProtocolEO aProtocolEO) {

		BCcProtocolBaseConditionEO protocolBaseConditionEO = aProtocolEO.getProtocolBaseCondition();
		BCcProtocolTypeEO protocolTypeEO = protocolBaseConditionEO.getProtocolType();

		List<BCcPromoCodeEO> promoCodeList = aProtocolEO.getProtocolPromoCodeCollection().stream()
				.map(BCcProtocolPromoCodeEO::getPromoCode)
				.sorted(Comparator.comparing(BCcPromoCodeEO::getPromoCode))
				.collect(Collectors.toList());

		String promoCodes = promoCodeList.stream().map(BCcPromoCodeEO::getPromoCode).collect(Collectors.joining(", "));
		String promoCodeNames = promoCodeList.stream().map(BCcPromoCodeEO::getPromoCodeName).collect(Collectors.joining(", "));

		String dealers = null;
		if (BCnProtocolDealerAccessType.ACCESSIBLE_FOR_PARTICULAR_DEALERS.equals(aProtocolEO.getProtocolDealerAccessType())) {
			dealers = aProtocolEO.getProtocolDealerAccessCollection().stream()
					.filter(e -> !e.isDeleted() && e.isParticularDealer())
					.map(BCcProtocolDealerAccessEO::getDealer)
					.map(BCcDealerEO::getRrdiNumber)
					.collect(Collectors.joining(", "));
		}

		String leasers = aProtocolEO.getProtocolLeaserCollection().stream()
				.filter(e -> !e.isDeleted())
				.map(BCcProtocolLeaserEO::getCustomerLeaser)
				.map(BCcCustomerLeaserEO::getLeaserCustomer)
				.map(BCcCustomerEO::getCustomerCode)
				.collect(Collectors.joining(", "));

		BCcProtocolData protocolData = new BCcProtocolData();
		protocolData.setProtocolCode(aProtocolEO.getProtocolCode());
		protocolData.setProtocolTypeName(protocolTypeEO.getProtocolTypeName());
		protocolData.setProtocolLevel(protocolTypeEO.getProtocolLevel().getItemCode());
		protocolData.setProtocolSalesType(protocolTypeEO.getProtocolSalesType().getItemCode());
		protocolData.setProtocolBehaviorType(resolveProtocolBehavior(protocolTypeEO.getCarModelSetType()).getItemCode());
		protocolData.setPromoCodes(promoCodes);
		protocolData.setPromoCodeNames(promoCodeNames);
		protocolData.setValidSince(aProtocolEO.getValidSince());
		protocolData.setValidUntil(BCsPoiReportUtils.normalizeValidUntil(aProtocolEO.getValidUntil()));
		protocolData.setProtocolState(localize(aProtocolEO.getProtocolState()));
		protocolData.setComment(aProtocolEO.getComment());
		protocolData.setProtocolDealerAccessType(aProtocolEO.getProtocolDealerAccessType().getItemCode());
		protocolData.setMigrated(resolveMigrated(aProtocolEO));
		protocolData.setDealers(dealers);
		protocolData.setLeasers(leasers);
		return protocolData;
	}

	private BCnProtocolBehavior resolveProtocolBehavior(BCnProtocolCarModelSetType aProtocolCarModelSetType) {
		switch (aProtocolCarModelSetType) {
		case STANDARD:
			return BCnProtocolBehavior.STANDARD;
		case CUSTOM:
			return BCnProtocolBehavior.TENDER;
		default:
			throw new IllegalStateException("Unexpected value: " + aProtocolCarModelSetType);
		}
	}

	private BCnDataLifecycleState resolveProtocolValidityDependentDataState(BCcProtocolCarModelEO aProtocolCarModelEO) {
		Date currentDate = BCsDateTimeUtils.createCurrentDate();
		if (currentDate.before(aProtocolCarModelEO.getValidSince()) || currentDate.after(aProtocolCarModelEO.getValidUntil())) {
			return BCnDataLifecycleState.INACTIVE;
		}
		return BCnDataLifecycleState.ACTIVE;
	}

	private String resolveMigrated(BCcProtocolEO aProtocolEO) {
		if (aProtocolEO.getOriginType().isMigration()) {
			return "migrated";
		}
		else {
			return "native";
		}
	}

	private static class BCcCustomerData {

		private String customerCode;
		private String customerNationalIdent;
		private String customerLegalName;
		private String customerCareType;
		private String kamResponsibleUser;
		private String kamDistrictName;
		private String isLeaser;
		private String customerBusinessType;
		private String customerRelationType;
		private String masterCustomerLegalName;

		public String getCustomerCode() {
			return customerCode;
		}

		public void setCustomerCode(String aCustomerCode) {
			customerCode = aCustomerCode;
		}

		public String getCustomerNationalIdent() {
			return customerNationalIdent;
		}

		public void setCustomerNationalIdent(String aCustomerNationalIdent) {
			customerNationalIdent = aCustomerNationalIdent;
		}

		public String getCustomerLegalName() {
			return customerLegalName;
		}

		public void setCustomerLegalName(String aCustomerLegalName) {
			customerLegalName = aCustomerLegalName;
		}

		public String getCustomerCareType() {
			return customerCareType;
		}

		public void setCustomerCareType(String aCustomerCareType) {
			customerCareType = aCustomerCareType;
		}

		public String getKamResponsibleUser() {
			return kamResponsibleUser;
		}

		public void setKamResponsibleUser(String aKamResponsibleUser) {
			kamResponsibleUser = aKamResponsibleUser;
		}

		public String getKamDistrictName() {
			return kamDistrictName;
		}

		public void setKamDistrictName(String aKamDistrictName) {
			kamDistrictName = aKamDistrictName;
		}

		public String getIsLeaser() {
			return isLeaser;
		}

		public void setIsLeaser(String aIsLeaser) {
			isLeaser = aIsLeaser;
		}

		public String getCustomerBusinessType() {
			return customerBusinessType;
		}

		public void setCustomerBusinessType(String aCustomerBusinessType) {
			customerBusinessType = aCustomerBusinessType;
		}

		public String getCustomerRelationType() {
			return customerRelationType;
		}

		public void setCustomerRelationType(String aCustomerRelationType) {
			customerRelationType = aCustomerRelationType;
		}

		public String getMasterCustomerLegalName() {
			return masterCustomerLegalName;
		}

		public void setMasterCustomerLegalName(String aMasterCustomerLegalName) {
			masterCustomerLegalName = aMasterCustomerLegalName;
		}
	}

	private static class BCcProtocolData {

		private String protocolCode;
		private String protocolTypeName;
		private String protocolLevel;
		private String protocolSalesType;
		private String protocolBehaviorType;
		private String promoCodes;
		private String promoCodeNames;
		private Date validSince;
		private Date validUntil;
		private String protocolState;
		private String comment;
		private String protocolDealerAccessType;
		private String migrated;
		private String dealers;
		private String leasers;

		public String getProtocolCode() {
			return protocolCode;
		}

		public void setProtocolCode(String aProtocolCode) {
			protocolCode = aProtocolCode;
		}

		public String getProtocolTypeName() {
			return protocolTypeName;
		}

		public void setProtocolTypeName(String aProtocolTypeName) {
			protocolTypeName = aProtocolTypeName;
		}

		public String getProtocolLevel() {
			return protocolLevel;
		}

		public void setProtocolLevel(String aProtocolLevel) {
			protocolLevel = aProtocolLevel;
		}

		public String getProtocolSalesType() {
			return protocolSalesType;
		}

		public void setProtocolSalesType(String aProtocolSalesType) {
			protocolSalesType = aProtocolSalesType;
		}

		public String getProtocolBehaviorType() {
			return protocolBehaviorType;
		}

		public void setProtocolBehaviorType(String aProtocolBehaviorType) {
			protocolBehaviorType = aProtocolBehaviorType;
		}

		public String getPromoCodes() {
			return promoCodes;
		}

		public void setPromoCodes(String aPromoCodes) {
			promoCodes = aPromoCodes;
		}

		public String getPromoCodeNames() {
			return promoCodeNames;
		}

		public void setPromoCodeNames(String aPromoCodeNames) {
			promoCodeNames = aPromoCodeNames;
		}

		public Date getValidSince() {
			return validSince;
		}

		public void setValidSince(Date aValidSince) {
			validSince = aValidSince;
		}

		public Date getValidUntil() {
			return validUntil;
		}

		public void setValidUntil(Date aValidUntil) {
			validUntil = aValidUntil;
		}

		public String getProtocolState() {
			return protocolState;
		}

		public void setProtocolState(String aProtocolState) {
			protocolState = aProtocolState;
		}

		public String getComment() {
			return comment;
		}

		public void setComment(String aComment) {
			comment = aComment;
		}

		public String getProtocolDealerAccessType() {
			return protocolDealerAccessType;
		}

		public void setProtocolDealerAccessType(String aProtocolDealerAccessType) {
			protocolDealerAccessType = aProtocolDealerAccessType;
		}

		public String getMigrated() {
			return migrated;
		}

		public void setMigrated(String aMigrated) {
			migrated = aMigrated;
		}

		public String getDealers() {
			return dealers;
		}

		public void setDealers(String aDealers) {
			dealers = aDealers;
		}

		public String getLeasers() {
			return leasers;
		}

		public void setLeasers(String aLeasers) {
			leasers = aLeasers;
		}
	}

	private class BCcExportDataCache {

		private final Map<BCcDataId, BCcCustomerData> customerCache = new HashMap<>();
		private final Map<BCcDataId, BCcProtocolData> protocolCache = new HashMap<>();

		public BCcCustomerData getCustomerData(BCcProtocolCarModelEO aProtocolCarModelEO) {
			BCcCustomerEO customerEO = aProtocolCarModelEO.getProtocol().getCustomer();
			BCcDataId customerId = customerEO.getCustomerId();
			return customerCache.computeIfAbsent(
					customerId,
					e -> resolveCustomerData(customerEO));
		}

		public BCcProtocolData getProtocolData(BCcProtocolCarModelEO aProtocolCarModelEO) {
			BCcProtocolEO protocolEO = aProtocolCarModelEO.getProtocol();
			BCcDataId protocolId = protocolEO.getProtocolId();
			return protocolCache.computeIfAbsent(
					protocolId,
					e -> resolveProtocolData(protocolEO));
		}

	}

}
