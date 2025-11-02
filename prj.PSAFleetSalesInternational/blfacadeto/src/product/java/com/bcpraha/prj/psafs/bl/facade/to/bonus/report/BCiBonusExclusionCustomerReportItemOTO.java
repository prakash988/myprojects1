package com.bcpraha.prj.psafs.bl.facade.to.bonus.report;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;

/**
 * <p>
 * Title: {@link BCiBonusExclusionCustomerReportItemOTO}
 * </p>
 * <p>
 * Description: bonus exclusion customer report item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 3/24/2022 1:19 PM
 */
public interface BCiBonusExclusionCustomerReportItemOTO extends BCiOutputDataObject {

	/**
	 * @return the customer national ident
	 */
	String getCustomerNationalIdent();

	/**
	 * @return the legal name of customer
	 */
	String getCustomerLegalName();

	/**
	 * @return the zip
	 */
	String getZip();

	/**
	 * @return the city
	 */
	String getCity();
}
