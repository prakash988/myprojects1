package com.bcpraha.prj.psafs.bl.core.protocol.template;

import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import com.bcpraha.prj.psafs.bl.common.to.protocol.report.BCiProtocolBaseConditionTemplateReportItemOTO;

/**
 * <p>
 * Title: {@link BCcProtocolBaseConditionCarModelSetTemplateReportFiller}
 * </p>
 * <p>
 * Description: Protocol base condition citroen template filler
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
public class BCcProtocolBaseConditionCarModelSetTemplateReportFiller
		extends BCcProtocolBaseConditionCarModelSetCommonReportFiller {

	/**
	 * @param aWorkbook work book
	 * @param aCurrencySymbol currency symbol
	 */
	public BCcProtocolBaseConditionCarModelSetTemplateReportFiller(XSSFWorkbook aWorkbook, String aCurrencySymbol) {

		super(aWorkbook, aCurrencySymbol);

	}

	@Override
	protected BCcBonusData resolveBonusData(BCiProtocolBaseConditionTemplateReportItemOTO aProtocolBaseConditionTemplateReportItemOTO) {
		return BCcBonusData.NULL_BONUS_DATA;
	}
}
