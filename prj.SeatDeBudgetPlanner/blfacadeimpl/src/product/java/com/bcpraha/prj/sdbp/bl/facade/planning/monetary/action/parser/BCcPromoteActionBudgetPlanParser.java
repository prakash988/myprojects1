package com.bcpraha.prj.sdbp.bl.facade.planning.monetary.action.parser;

import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.util.ArrayList;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.bcpraha.prj.sdbp.bl.common.car.BCnCarBrand;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnDataSourceType;
import com.bcpraha.prj.sdbp.bl.facade.planning.monetary.action.BCcPromoteActionTOHelper;
import com.bcpraha.prj.sdbp.bl.facade.planning.monetary.action.BCsPromoteActionBudgetPlanConsts;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.plan.BCcgdPromoteActionBudgetPlanCarBrandDataItemITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.plan.BCcgdPromoteActionBudgetPlanCarModelDataItemITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.plan.BCcgdPromoteActionBudgetPlanCustomerCategoryDataItemITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.plan.BCcgdPromoteActionBudgetPlanDataITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.plan.BCiPromoteActionBudgetPlanCarBrandDataItemITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.plan.BCiPromoteActionBudgetPlanCarModelDataItemITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.plan.BCiPromoteActionBudgetPlanCustomerCategoryDataItemITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.plan.BCiPromoteActionBudgetPlanDataITO;

/**
 * <p>
 * Title: {@link BCcPromoteActionBudgetPlanParser}
 * </p>
 * <p>
 * Description: Promote Action Plan Parser
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 14.02.2020 11:17
 */
@Component
public class BCcPromoteActionBudgetPlanParser implements BCiPromoteActionBudgetPlanParser {

	private static final int START_ROW_INDEX = BCsPromoteActionBudgetPlanConsts.ROW_OFFSET + 2;

	@Autowired
	private BCcPromoteActionTOHelper promoteActionTOHelper;

	@Override
	public BCiPromoteActionBudgetPlanDataITO parse(InputStream aInputStream) {

		try (Workbook wb = WorkbookFactory.create(aInputStream)) {

			Sheet sheet = wb.getSheetAt(0);
			Cell cell = sheet.getRow(0).getCell(BCsPromoteActionBudgetPlanConsts.DATA_CODE_COLUMN_INDEX);

			if (cell == null
					|| cell.getStringCellValue() == null
					|| !cell.getStringCellValue().equals(BCsPromoteActionBudgetPlanConsts.VALID_FORMAT_CODE)) {
				throw new IllegalStateException("The excel file does not have the required format");
			}

			String dataSourceTypeString = sheet.getRow(4).getCell(7).getStringCellValue();
			BCnDataSourceType dataSourceType = null;
			for (BCnDataSourceType currDataSourceType : BCnDataSourceType.values()) {
				if (dataSourceTypeString.equals(currDataSourceType.getText())) {
					dataSourceType = currDataSourceType;
				}
			}
			if (dataSourceType == null) {
				throw new IllegalStateException("Unknown Data source type");
			}

			boolean waitingForNewBrand = true;
			ArrayList<BCiPromoteActionBudgetPlanCustomerCategoryDataItemITO> customerCategoryDataItemList = new ArrayList<>();
			ArrayList<BCiPromoteActionBudgetPlanCarBrandDataItemITO> carBrandDataItemList = new ArrayList<>();
			ArrayList<BCiPromoteActionBudgetPlanCarModelDataItemITO> carModelDataItemList = new ArrayList<>();

			int lastRowNum = 0;
			for (Row row : sheet) {
				int rowNum = row.getRowNum();

				if (rowNum < START_ROW_INDEX) {
					continue;
				}

				Cell customerCategoryCodeCell = row.getCell(BCsPromoteActionBudgetPlanConsts.DATA_CODE_COLUMN_INDEX);
				String code;
				if (customerCategoryCodeCell == null
						|| customerCategoryCodeCell.getCellType() == CellType.BLANK
						|| customerCategoryCodeCell.getCellType() == CellType.NUMERIC
						|| customerCategoryCodeCell.getCellType() == CellType.FORMULA
						|| customerCategoryCodeCell.getStringCellValue().isBlank()) {
					code = null;
				}
				else {
					code = customerCategoryCodeCell.getStringCellValue();
				}

				if (code != null && code.equals(BCsPromoteActionBudgetPlanConsts.TOTAL_CUSTOMER_CATEGORIES_SECTION_CODE)) {
					break;
				}
				else if (rowNum > lastRowNum + 1) {
					waitingForNewBrand = true;
					carBrandDataItemList = new ArrayList<>();

					BCiPromoteActionBudgetPlanCustomerCategoryDataItemITO customerCategoryDataItem = promoteActionTOHelper.fillPromoteActionBudgetPlanCustomerCategoryDataItemITO(
							new BCcgdPromoteActionBudgetPlanCustomerCategoryDataItemITO(),
							code,
							carBrandDataItemList);
					customerCategoryDataItemList.add(customerCategoryDataItem);
				}
				else if (code == null) {
					waitingForNewBrand = true;
				}
				else { //car model row
					if (waitingForNewBrand) { //car model row with new brand
						String carBrandString = row.getCell(BCsPromoteActionBudgetPlanConsts.CAR_BRAND_NAME_COLUMN_INDEX).getStringCellValue();
						BCnCarBrand carBrand = BCnCarBrand.valueOf(carBrandString);
						carModelDataItemList = new ArrayList<>();

						BCiPromoteActionBudgetPlanCarBrandDataItemITO carBrandDataItem = promoteActionTOHelper.fillPromoteActionBudgetPlanCarBrandDataItemITO(
								new BCcgdPromoteActionBudgetPlanCarBrandDataItemITO(),
								carBrand,
								carModelDataItemList);
						carBrandDataItemList.add(carBrandDataItem);
						waitingForNewBrand = false;
					}

					BigDecimal averageUpe = resolveBigDecimalValue(row.getCell(BCsPromoteActionBudgetPlanConsts.AVERAGE_UPE_COLUMN_INDEX));
					Integer totalVolumeValue = resolveIntegerValue(row.getCell(BCsPromoteActionBudgetPlanConsts.TOTAL_VOLUME_VALUE_COLUMN_INDEX));
					Integer volumeValue = resolveIntegerValue(row.getCell(BCsPromoteActionBudgetPlanConsts.VOLUME_VALUE_COLUMN_INDEX));

					BigDecimal plannedBudgetPerCar = resolveBigDecimalValue(row.getCell(BCsPromoteActionBudgetPlanConsts.BUDGET_PER_CAR_COLUMN_INDEX));
					BigDecimal plannedBudgetPerCarRate = resolveBigDecimalValue(row.getCell(BCsPromoteActionBudgetPlanConsts.BUDGET_PER_CAR_RATE_COLUMN_INDEX));
					Integer plannedVolumeValue = resolveIntegerValue(row.getCell(BCsPromoteActionBudgetPlanConsts.PLANNED_VOLUME_VALUE_COLUMN_INDEX));
					BigDecimal plannedVolumeRate = resolveBigDecimalValue(row.getCell(BCsPromoteActionBudgetPlanConsts.PLANNED_VOLUME_VALUE_RATE_COLUMN_INDEX));

					BCiPromoteActionBudgetPlanCarModelDataItemITO carModelDataItem = promoteActionTOHelper.fillPromoteActionBudgetPlanCarModelDataItemITO(
							new BCcgdPromoteActionBudgetPlanCarModelDataItemITO(),
							code,
							averageUpe,
							totalVolumeValue,
							volumeValue,
							plannedBudgetPerCar,
							plannedBudgetPerCarRate,
							plannedVolumeValue,
							plannedVolumeRate);
					carModelDataItemList.add(carModelDataItem);
				}

				lastRowNum = rowNum;

			}

			BCiPromoteActionBudgetPlanDataITO data = promoteActionTOHelper.fillPromoteActionBudgetPlanDataITO(
					new BCcgdPromoteActionBudgetPlanDataITO(),
					dataSourceType,
					customerCategoryDataItemList);

			return data;
		}
		catch (IOException e) {
			throw new IllegalStateException("Error while reading the file");
		}
	}

	private BigDecimal resolveBigDecimalValue(Cell aCell) {
		if (aCell.getCellType() == CellType.BLANK) {
			return null;
		}
		else {
			double numericValue = aCell.getNumericCellValue();
			return BigDecimal.valueOf(numericValue);
		}
	}

	private Integer resolveIntegerValue(Cell aCell) {
		if (aCell.getCellType() == CellType.BLANK) {
			return null;
		}
		else {
			double numericValue = aCell.getNumericCellValue();
			long longValue = Math.round(numericValue);
			return (int) longValue;
		}
	}
}
