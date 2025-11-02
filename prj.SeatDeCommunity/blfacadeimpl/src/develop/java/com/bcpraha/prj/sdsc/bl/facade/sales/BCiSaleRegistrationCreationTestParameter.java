package com.bcpraha.prj.sdsc.bl.facade.sales;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdsc.bl.common.sale.BCnSaleRegistrationType;

/**
 * <p>
 * Title: {@link BCiSaleRegistrationCreationTestParameter}
 * </p>
 * <p>
 * Description: Sales registration creation test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 22.01.2019 14:35
 */
public interface BCiSaleRegistrationCreationTestParameter {

	/**
	 * @return emulated salesman id
	 */
	BCcDataId getEmulatedSalesmanId();

	/**
	 * @return sale registration type
	 */
	BCnSaleRegistrationType getSaleRegistrationType();

	/**
	 * @return commission number
	 */
	String getCommissionNumber();

	/**
	 * @return commission year
	 */
	Integer getCommissionYear();

	/**
	 * @return vin
	 */
	String getVin();

	/**
	 * @return is skip external car validation
	 */
	boolean isSkipExternalCarValidation();

	/**
	 * @return expected is success
	 */
	boolean isExpectedSuccess();

	/**
	 * @return expected message count
	 */
	Integer getExpectedMessageCount();

}
