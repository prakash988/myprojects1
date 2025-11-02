package com.bcpraha.prj.psafs.bl.core.common.export;

import java.util.Date;

import com.bcpraha.prj.psafs.bl.common.to.common.BCiCellValueOTO;
import com.bcpraha.prj.psafs.bl.common.to.finance.approval.authorization.rule.BCiFinancialApprovalAuthorizationRuleMandantRestrictionFlatCellValueOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.authorization.BCiProtocolAuthorizationRestrictionFlatCellValueOTO;

/**
 * <p>
 * Title: {@link BCsPsafsDataExportServiceUtils}
 * </p>
 * <p>
 * Description: The PSAFS data export service utils
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 22.10.2021 18:24
 */
public class BCsPsafsDataExportServiceUtils {

	/**
	 * Converts the values for the export
	 *
	 * @param aValue the original value
	 * @return the converted values
	 */
	public static Object convertValue(Object aValue) {

		Object value = aValue;

		if (value instanceof BCiProtocolAuthorizationRestrictionFlatCellValueOTO) {
			value = ((BCiProtocolAuthorizationRestrictionFlatCellValueOTO) value).getRestrictionValue();
		}
		if (value instanceof BCiFinancialApprovalAuthorizationRuleMandantRestrictionFlatCellValueOTO) {
			value = true;
		}
		if (value instanceof BCiCellValueOTO) {
			value = ((BCiCellValueOTO<?>) value).getValue();
		}

		// If the value is a Date, truncate the trailing milliseconds (01.01.2014 23:59:59.999 ->
		// 01.01.2014 23:59:59.000)
		if (value instanceof Date) {
			Date d = (Date) value;
			d.setTime((d.getTime() / 1000) * 1000);
		}

		return value;
	}

}
