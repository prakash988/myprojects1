package com.bcpraha.prj.psafs.bl.facade.to.customer.report;

import java.util.List;

import com.bcpraha.prj.psafs.bl.facade.to.common.BCiCommonLocalizedReportDataOTO;

/**
 * <p>
 * Title: {@link BCiCustomerSubsidiaryReportDataOTO}
 * </p>
 * <p>
 * Description: subsidiary report data
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 27.12.2022 9:25
 */
public interface BCiCustomerSubsidiaryReportDataOTO extends BCiCommonLocalizedReportDataOTO {

	/**
	 * @return customer legal name
	 */
	String getCustomerLegalName();

	/**
	 * @return the customer national ident
	 */
	String getCustomerNationalIdent();

	/**
	 * @return the list of subsidiaries
	 */
	List<BCiCustomerSubsidiaryReportItemOTO> getSubsidiaryList();
}
