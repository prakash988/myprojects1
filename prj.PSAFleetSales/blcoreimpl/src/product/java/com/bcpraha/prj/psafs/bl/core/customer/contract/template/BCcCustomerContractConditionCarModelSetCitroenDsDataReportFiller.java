package com.bcpraha.prj.psafs.bl.core.customer.contract.template;

import java.math.BigDecimal;
import java.util.List;

import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import com.bcpraha.prj.psafs.bl.common.to.customer.report.BCiCustomerContractConditionBonusTemplateReportItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.customer.report.BCiCustomerContractConditionTemplateReportItemOTO;

/**
 * <p>
 * Title: {@link BCcCustomerContractConditionCarModelSetCitroenDsDataReportFiller}
 * </p>
 * <p>
 * Description: customer contract condition car model set citroen ds data report filler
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
public class BCcCustomerContractConditionCarModelSetCitroenDsDataReportFiller
		extends BCcCustomerContractConditionCarModelSetCitroenDsCommonReportFiller {

	/**
	 * @param aWorkbook work book
	 */
	public BCcCustomerContractConditionCarModelSetCitroenDsDataReportFiller(XSSFWorkbook aWorkbook) {
		super(aWorkbook);
	}

	@Override
	protected BCcBonusData computeBonusList(BCiCustomerContractConditionTemplateReportItemOTO aCustomerContractConditionTemplateReportItemOTO) {
		String actionCode = aCustomerContractConditionTemplateReportItemOTO.getActionCode();

		List<BCiCustomerContractConditionBonusTemplateReportItemOTO> bonusList = aCustomerContractConditionTemplateReportItemOTO.getBonusList();

		int bonusSize = bonusList.size();
		if (bonusSize > 1) {
			throw new IllegalStateException(
					"BCcCustomerContractConditionCarModelEO must have only one default BCcCustomerContractConditionCarModelBonusEO!");
		}

		BigDecimal discount = null;
		BigDecimal bonus = null;
		BigDecimal actionBonus = null;

		if (bonusSize == 1) {
			BCiCustomerContractConditionBonusTemplateReportItemOTO bonusOTO = bonusList.get(0);

			if (!bonusOTO.isDefaultBonus()) {
				throw new IllegalStateException(
						"BCcCustomerContractConditionCarModelEO must have one default BCcCustomerContractConditionCarModelBonusEO!");
			}

			discount = bonusOTO.getDiscount();
			bonus = bonusOTO.getBonus();
			actionBonus = bonusOTO.getActionBonus();
		}

		return new BCcBonusData(discount, bonus, actionBonus, actionCode);
	}
}
