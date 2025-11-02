package com.bcpraha.prj.psafs.bl.core.customer.contract.template;

import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import com.bcpraha.prj.psafs.bl.common.to.customer.report.BCiCustomerContractConditionTemplateReportItemOTO;

/**
 * <p>
 * Title: {@link BCcCustomerContractConditionCarModelSetPeugeot2TemplateReportFiller}
 * </p>
 * <p>
 * Description: Car model set condition citroen template filler
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 25.07.2018 13:48
 */
public class BCcCustomerContractConditionCarModelSetPeugeot2TemplateReportFiller
		extends BCcCustomerContractConditionCarModelSetPeugeot2CommonReportFiller {

	/**
	 * @param aWorkbook work book
	 */
	public BCcCustomerContractConditionCarModelSetPeugeot2TemplateReportFiller(XSSFWorkbook aWorkbook) {

		super(aWorkbook);

	}

	@Override
	protected BCcBonusData computeBonusList(BCiCustomerContractConditionTemplateReportItemOTO aCustomerContractConditionTemplateReportItemOTO) {
		return BCcBonusData.NULL_BONUS_DATA;
	}
}
