package com.bcpraha.prj.psafs.bl.core.customer.contract.template;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import com.bcpraha.prj.psafs.bl.common.to.customer.report.BCiCustomerContractConditionBonusTemplateReportItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.customer.report.BCiCustomerContractConditionTemplateReportDataOTO;
import com.bcpraha.prj.psafs.bl.common.to.customer.report.BCiCustomerContractConditionTemplateReportItemOTO;

/**
 * <p>
 * Title: {@link BCcCustomerContractConditionCarModelSetPeugeotDataReportFiller}
 * </p>
 * <p>
 * Description: customer contract condition car model set peugeot data report filler
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 8/20/2019 4:35 PM
 */
public class BCcCustomerContractConditionCarModelSetPeugeotDataReportFiller
		extends BCcCustomerContractConditionCarModelSetPeugeotCommonReportFiller {

	private int discountListSize = 0;
	private final Set<BigDecimal> discountSet;

	/**
	 * @param aWorkbook work book
	 */
	public BCcCustomerContractConditionCarModelSetPeugeotDataReportFiller(XSSFWorkbook aWorkbook) {
		super(aWorkbook);
		discountSet = new HashSet<>();
	}

	@Override
	protected BCcBonusData computeBonusList(BCiCustomerContractConditionTemplateReportItemOTO aCustomerContractConditionTemplateReportItemOTO) {

		List<BCiCustomerContractConditionBonusTemplateReportItemOTO> customerContractConditionTemplateReportItemList
				= aCustomerContractConditionTemplateReportItemOTO.getBonusList();

		if (customerContractConditionTemplateReportItemList.size() != discountListSize) {
			throw new IllegalStateException("Size of bonusList must be same in each BCiCustomerContractConditionTemplateReportItemOTO!");
		}

		List<BigDecimal> defaultDiscountList = new ArrayList<>();

		List<BigDecimal> bonusList = customerContractConditionTemplateReportItemList.stream()
				.sorted(Comparator.comparing(BCiCustomerContractConditionBonusTemplateReportItemOTO::getDiscount))
				.map(aCustomerContractConditionBonusTemplateReportItemOTO -> {

					BigDecimal discount = aCustomerContractConditionBonusTemplateReportItemOTO.getDiscount();

					if (!discountSet.contains(discount)) {
						throw new IllegalStateException(
								"Each bonusList must contain same discounts in each BCiCustomerContractConditionTemplateReportItemOTO!");
					}

					if (aCustomerContractConditionBonusTemplateReportItemOTO.isDefaultBonus()) {
						defaultDiscountList.add(discount);
					}

					return aCustomerContractConditionBonusTemplateReportItemOTO.getBonus();
				})
				.collect(Collectors.toList());

		if (defaultDiscountList.size() != 1) {
			throw new IllegalStateException("CustomerContractConditionTemplateReportItemOTO must have one default bonus!");
		}

		return new BCcBonusData(bonusList, defaultDiscountList.get(0));

	}

	@Override
	public Workbook fill(BCiCustomerContractConditionTemplateReportDataOTO aData) {

		List<BCiCustomerContractConditionTemplateReportItemOTO> reportItemList = aData.getReportItemList();

		if (!reportItemList.isEmpty()) {
			BCiCustomerContractConditionTemplateReportItemOTO customerContractConditionTemplateReportItemOTO = reportItemList.get(0);

			for (BCiCustomerContractConditionBonusTemplateReportItemOTO bonusTemplateReportItemOTO : customerContractConditionTemplateReportItemOTO.getBonusList()) {
				discountSet.add(bonusTemplateReportItemOTO.getDiscount());
			}
		}

		List<BigDecimal> discountList = discountSet.stream()
				.sorted(BigDecimal::compareTo)
				.collect(Collectors.toList());

		discountListSize = discountList.size();

		Workbook workbook = fillWorkbook(
				aData,
				discountList);
		return workbook;
	}
}
