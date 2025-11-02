package com.bcpraha.prj.sdbp.bl.facade.budget.baseline.parser;

import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.prj.sdbp.bl.facade.budget.baseline.BCcBaselineBudgetTOHelper;
import com.bcpraha.prj.sdbp.bl.facade.budget.baseline.BCsBaselineBudgetPlanConsts;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.baseline.BCcgdBaselineBudgetCarModelItemITO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.baseline.BCcgdBaselineBudgetCustomerCategoryItemITO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.baseline.BCcgdBaselineBudgetPlanDataITO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.baseline.BCiBaselineBudgetCarModelItemITO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.baseline.BCiBaselineBudgetCustomerCategoryItemITO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.baseline.BCiBaselineBudgetPlanDataITO;

/**
 * <p>
 * Title: {@link BCcBaselineBudgetPlanParser}
 * </p>
 * <p>
 * Description: Baseline Budget Plan Data Parser
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 12.03.2021 10:17
 */
@Service
public class BCcBaselineBudgetPlanParser implements BCiBaselineBudgetPlanParser {

	@Autowired
	private BCcBaselineBudgetTOHelper baselineBudgetTOHelper;

	@Override
	public BCiBaselineBudgetPlanDataITO parse(InputStream aInputStream) {
		try (Workbook wb = WorkbookFactory.create(aInputStream)) {

			List<BCiBaselineBudgetCustomerCategoryItemITO> customerCategoryItemList = new ArrayList<>();
			for (Sheet sheet : wb) {
				String customerCategoryCode = null;

				List<BCiBaselineBudgetCarModelItemITO> carModelItemList = new ArrayList<>();
				for (Row row : sheet) {

					// skip header
					if (row.getRowNum() == BCsBaselineBudgetPlanConsts.VALID_FORMAT_CODE_ROW_NUM) {
						Cell cell = sheet.getRow(BCsBaselineBudgetPlanConsts.VALID_FORMAT_CODE_ROW_NUM).getCell(BCsBaselineBudgetPlanConsts.HIDDEN_COLUMN_INDEX);
						if (cell == null || !cell.getStringCellValue().equals(BCsBaselineBudgetPlanConsts.VALID_FORMAT_CODE)) {
							throw new IllegalStateException("The excel file does not have the required format");
						}
						continue;
					}
					else if (row.getRowNum() == BCsBaselineBudgetPlanConsts.CUSTOMER_CATEGORY_CODE_ROW_NUM) {
						Cell cell = sheet.getRow(BCsBaselineBudgetPlanConsts.CUSTOMER_CATEGORY_CODE_ROW_NUM)
								.getCell(BCsBaselineBudgetPlanConsts.HIDDEN_COLUMN_INDEX);
						if (cell == null) {
							throw new IllegalStateException("The excel file does not have the required format");
						}
						customerCategoryCode = cell.getStringCellValue();
						continue;
					}
					String carModelCode = row.getCell(BCsBaselineBudgetPlanConsts.CAR_MODEL_CODE_COLUMN_INDEX).getStringCellValue();
					BigDecimal upe = resolveBigDecimalValue(row.getCell(BCsBaselineBudgetPlanConsts.UPE_COLUMN_INDEX));
					BigDecimal budget = resolveBigDecimalValue(row.getCell(BCsBaselineBudgetPlanConsts.BUDGET_COLUMN_INDEX));
					BigDecimal leasingRate = resolvePercentageValue(row.getCell(BCsBaselineBudgetPlanConsts.LEASING_RATE_INDEX));
					BigDecimal financingRate = resolvePercentageValue(row.getCell(BCsBaselineBudgetPlanConsts.FINANCING_RATE_COLUMN_INDEX));
					BigDecimal serviceRate = resolvePercentageValue(row.getCell(BCsBaselineBudgetPlanConsts.SERVICE_RATE_COLUMN_INDEX));
					BigDecimal maintenanceRate = resolvePercentageValue(row.getCell(BCsBaselineBudgetPlanConsts.MAINTENANCE_RATE_COLUMN_INDEX));

					BCiBaselineBudgetCarModelItemITO carModelItemITO = baselineBudgetTOHelper.fillBaselineBudgetCarModelItemITO(
							new BCcgdBaselineBudgetCarModelItemITO(),
							carModelCode,
							upe,
							budget,
							leasingRate,
							financingRate,
							serviceRate,
							maintenanceRate);
					carModelItemList.add(carModelItemITO);

				}
				if (customerCategoryCode == null) {
					throw new IllegalStateException("The excel file does not have the required format");
				}
				BCiBaselineBudgetCustomerCategoryItemITO customerCategoryItemITO = baselineBudgetTOHelper.fillBaselineBudgetCustomerCategoryItemITO(
						new BCcgdBaselineBudgetCustomerCategoryItemITO(),
						customerCategoryCode,
						carModelItemList);
				customerCategoryItemList.add(customerCategoryItemITO);

			}
			BCiBaselineBudgetPlanDataITO aPlanDataITO = baselineBudgetTOHelper.fillBaselineBudgetPlanDataITO(
					new BCcgdBaselineBudgetPlanDataITO(),
					customerCategoryItemList);
			return aPlanDataITO;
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
			double numeric = aCell.getNumericCellValue();
			return BigDecimal.valueOf(numeric);
		}
	}

	private BigDecimal resolvePercentageValue(Cell aCell) {
		BigDecimal value = resolveBigDecimalValue(aCell);
		if (value == null) {
			return null;
		}

		return value.multiply(BigDecimal.valueOf(100));
	}
}
