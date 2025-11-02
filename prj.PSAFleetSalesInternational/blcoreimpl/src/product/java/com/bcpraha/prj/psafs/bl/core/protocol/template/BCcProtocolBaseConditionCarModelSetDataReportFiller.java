package com.bcpraha.prj.psafs.bl.core.protocol.template;

import java.math.BigDecimal;

import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import com.bcpraha.prj.psafs.bl.common.to.protocol.report.BCiProtocolBaseConditionTemplateReportItemOTO;

/**
 * <p>
 * Title: {@link BCcProtocolBaseConditionCarModelSetDataReportFiller}
 * </p>
 * <p>
 * Description: Protocol base condition car model set peugeot2 data report filler
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 8/20/2019 4:36 PM
 */
public class BCcProtocolBaseConditionCarModelSetDataReportFiller
		extends BCcProtocolBaseConditionCarModelSetCommonReportFiller {

	/**
	 * @param aWorkbook work book
	 * @param aCurrencySymbol currency symbol
	 */
	public BCcProtocolBaseConditionCarModelSetDataReportFiller(XSSFWorkbook aWorkbook, String aCurrencySymbol) {
		super(aWorkbook, aCurrencySymbol);
	}

	@Override
	protected BCcBonusData resolveBonusData(BCiProtocolBaseConditionTemplateReportItemOTO aProtocolBaseConditionTemplateReportItemOTO) {

		BigDecimal discount = aProtocolBaseConditionTemplateReportItemOTO.getDiscount();
		BigDecimal dealerRestMargin = aProtocolBaseConditionTemplateReportItemOTO.getDealerRestMargin();
		BigDecimal dealerRestMarginAmount = aProtocolBaseConditionTemplateReportItemOTO.getDealerRestMarginAmount();

		return new BCcBonusData(discount, dealerRestMargin, dealerRestMarginAmount);
	}
}