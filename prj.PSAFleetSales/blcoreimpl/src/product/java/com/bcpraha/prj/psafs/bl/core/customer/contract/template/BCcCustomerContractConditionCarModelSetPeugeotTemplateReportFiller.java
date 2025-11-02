package com.bcpraha.prj.psafs.bl.core.customer.contract.template;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import com.bcpraha.prj.psafs.bl.common.to.customer.report.BCiCustomerContractConditionTemplateReportDataOTO;
import com.bcpraha.prj.psafs.bl.common.to.customer.report.BCiCustomerContractConditionTemplateReportItemOTO;

/**
 * <p>
 * Title: {@link BCcCustomerContractConditionCarModelSetPeugeotTemplateReportFiller}
 * </p>
 * <p>
 * Description: Car model set condition template filler
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 25.07.2018 17:01
 */
public class BCcCustomerContractConditionCarModelSetPeugeotTemplateReportFiller
		extends BCcCustomerContractConditionCarModelSetPeugeotCommonReportFiller {

	private static final Integer VALUE_COLUMN_COUNT = 51;

	/**
	 * @param aWorkbook work book
	 */
	public BCcCustomerContractConditionCarModelSetPeugeotTemplateReportFiller(XSSFWorkbook aWorkbook) {
		super(aWorkbook);
	}

	@Override
	protected BCcBonusData computeBonusList(BCiCustomerContractConditionTemplateReportItemOTO aCustomerContractConditionTemplateReportItemOTO) {
		return new BCcBonusData(VALUE_COLUMN_COUNT);
	}

	@Override
	public Workbook fill(BCiCustomerContractConditionTemplateReportDataOTO aData) {

		List<BigDecimal> discountList = new ArrayList<>();
		for (int i = 0; i < VALUE_COLUMN_COUNT; i++) {
			discountList.add(new BigDecimal(i));
		}

		Workbook workbook = fillWorkbook(aData, discountList);

		return workbook;
	}
}