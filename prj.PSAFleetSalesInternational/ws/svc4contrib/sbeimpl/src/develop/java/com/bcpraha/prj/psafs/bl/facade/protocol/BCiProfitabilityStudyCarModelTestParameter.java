package com.bcpraha.prj.psafs.bl.facade.protocol;

import java.util.List;

import com.bcpraha.lib.customer.psa.ws.BCnPsaBrand;

/**
 * <p>
 * Title: {@link BCiProfitabilityStudyCarModelTestParameter}
 * </p>
 * <p>
 * Description: profitability study car model test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 7/23/2021 15:16 PM
 */
public interface BCiProfitabilityStudyCarModelTestParameter {

	/**
	 * @return psa brand
	 */
	BCnPsaBrand getBrand();

	/**
	 * @return iso 2 country code
	 */
	String getCountryIso2Code();

	/**
	 * @return lcdv code list
	 */
	List<String> getCarModelVersionCodeList();

	/**
	 * @return expected exception
	 */
	Class<?> getExpectedException();

}
