package com.bcpraha.prj.sdbp.bl.facade.planning.volume.forecast.parser;

import static com.bcpraha.common.util.common.BCsExceptionFactory.localizableException;

import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.bcpraha.common.common.enums.BCnMessageType;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.util.datatype.BCnMonth;
import com.bcpraha.prj.sdbp.bl.common.car.BCnCarBrand;
import com.bcpraha.prj.sdbp.bl.common.i18n.BCrgSDBPBundle;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnPlanningMonth;
import com.bcpraha.prj.sdbp.bl.facade.planning.volume.forecast.BCcVolumeForecastPlanningTOHelper;
import com.bcpraha.prj.sdbp.bl.facade.planning.volume.forecast.BCsVolumeForecastPlanConsts;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.forecast.parser.BCcgdVolumeForecastPlanDataITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.forecast.parser.BCcgdVolumeForecastPlanItemITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.forecast.parser.BCiVolumeForecastPlanDataITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.forecast.parser.BCiVolumeForecastPlanItemITO;

/**
 * <p>
 * Title: {@link BCcVolumeForecastPlanParser}
 * </p>
 * <p>
 * Description: Volume forecast plan parser
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 25.05.2022 13:52
 */
@Component
public class BCcVolumeForecastPlanParser {

	@Autowired
	private BCcVolumeForecastPlanningTOHelper volumeForecastPlanningTOHelper;

	/**
	 * @param aInputStream input stream
	 * @return plan data
	 */
	public BCiVolumeForecastPlanDataITO parse(InputStream aInputStream) {

		try (Workbook wb = WorkbookFactory.create(aInputStream)) {

			Sheet sheet = wb.getSheetAt(0);

			Cell fileFormatCell = sheet.getRow(0).getCell(BCsVolumeForecastPlanConsts.DATA_CODE_COLUMN_INDEX);
			if (fileFormatCell == null || fileFormatCell.getStringCellValue() == null || !fileFormatCell.getStringCellValue().equals(
					BCsVolumeForecastPlanConsts.VALID_FORMAT_CODE)) {
				throw localizableException(
						BCsLocalizator.getText(BCrgSDBPBundle.PLANNING_VOLUME_FORECAST_PARSER_WRONGFILEFORMAT), BCnMessageType.ERROR);
			}

			Map<Integer, BCnPlanningMonth> monthMap = resolveMonthMap(sheet);

			List<BCiVolumeForecastPlanItemITO> planItemList = new ArrayList<>();
			String carModelCode = null;
			BCnCarBrand carBrand = null;
			String carModelName = null;
			String customerCategoryCode;

			int lastRowNum = BCsVolumeForecastPlanConsts.VALUES_START_ROW_INDEX - 2;
			for (Row row : sheet) {
				int rowNum = row.getRowNum();

				if (rowNum < BCsVolumeForecastPlanConsts.VALUES_START_ROW_INDEX) {
					continue;
				}

				Cell codeCell = row.getCell(BCsVolumeForecastPlanConsts.DATA_CODE_COLUMN_INDEX);
				String code;
				if (codeCell == null || codeCell.getCellType() != CellType.STRING || codeCell.getStringCellValue().isBlank()) {
					throw new IllegalStateException("The (carModel/customerCategory) code has to be a nonempty string (text).");
				}
				else {
					code = codeCell.getStringCellValue();
				}

				if (code.equals(BCsVolumeForecastPlanConsts.TOTAL_CUSTOMER_CATEGORIES_SECTION_CODE)) { // total (gesamt) section
					break;
				}

				String name = row.getCell(BCsVolumeForecastPlanConsts.DATA_NAME_COLUMN_INDEX).getStringCellValue();

				if (rowNum > lastRowNum + 1) {  // car model row

					Cell carBrandCell = row.getCell(BCsVolumeForecastPlanConsts.CAR_BRAND_COLUMN_INDEX);
					if (carBrandCell == null || carBrandCell.getCellType() != CellType.STRING || carBrandCell.getStringCellValue().isBlank()) {
						throw new IllegalStateException("The car brand has to be a nonempty string.");
					}
					else {
						String carBrandItemCode = carBrandCell.getStringCellValue();
						carBrand = BCnCarBrand.findItem(carBrandItemCode);
						if (carBrand == null) {
							throw new IllegalStateException("Invalid car brand item code. Car brand not found for item code: " + carBrandItemCode);
						}
					}

					carModelCode = code;
					carModelName = name;
				}
				else { // customer category row
					customerCategoryCode = code;

					Map<BCnMonth, BigDecimal> valueMap = new HashMap<>();

					for (Map.Entry<Integer, BCnPlanningMonth> monthEntry : monthMap.entrySet()) {
						Integer columnIndex = monthEntry.getKey();
						BCnPlanningMonth month = monthEntry.getValue();

						Cell cell = row.getCell(columnIndex);

						BigDecimal cellValue;
						if (cell == null || cell.getCellType() == CellType.BLANK) {
							throw localizableException(
									BCsLocalizator.getText(BCrgSDBPBundle.PLANNING_VOLUME_FORECAST_PARSER_MISSINGVALUE,
											carModelName,
											name),
									BCnMessageType.ERROR);
						}
						else if (cell.getCellType() == CellType.NUMERIC) {
							cellValue = BigDecimal.valueOf(cell.getNumericCellValue());
						}
						else {
							throw localizableException(
									BCsLocalizator.getText(BCrgSDBPBundle.PLANNING_VOLUME_FORECAST_PARSER_WRONGVALUEFORMAT,
											carModelName,
											name),
									BCnMessageType.ERROR);
						}

						valueMap.put(month.getMonth(), cellValue);
					}

					BCiVolumeForecastPlanItemITO planItem = volumeForecastPlanningTOHelper.fillVolumeForecastPlanItemITO(
							new BCcgdVolumeForecastPlanItemITO(),
							carModelCode,
							carBrand,
							customerCategoryCode,
							valueMap);

					planItemList.add(planItem);
				}

				lastRowNum = rowNum;
			}

			BCiVolumeForecastPlanDataITO data = volumeForecastPlanningTOHelper.fillVolumeForecastPlanDataITO(
					new BCcgdVolumeForecastPlanDataITO(),
					planItemList);

			return data;
		}
		catch (IOException e) {
			throw new IllegalStateException("Error while reading the file");
		}
	}

	private Map<Integer, BCnPlanningMonth> resolveMonthMap(Sheet aSheet) {
		Map<Integer, BCnPlanningMonth> monthMap = new HashMap<>();
		Row monthRow = aSheet.getRow(BCsVolumeForecastPlanConsts.MONTH_ROW_INDEX);

		for (Cell monthCell : monthRow) {
			int columnIndex = monthCell.getColumnIndex();
			String monthShortName = monthCell.getStringCellValue();
			BCnPlanningMonth month = BCnPlanningMonth.findMonthByShortName(monthShortName);

			monthMap.put(columnIndex, month);
		}

		return monthMap;
	}
}