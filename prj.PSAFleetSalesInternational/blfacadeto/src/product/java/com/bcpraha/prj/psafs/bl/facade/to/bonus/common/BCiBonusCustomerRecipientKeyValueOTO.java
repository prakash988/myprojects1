package com.bcpraha.prj.psafs.bl.facade.to.bonus.common;

import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerKeyValueOTO;

/**
 * <p>
 * Title: {@link BCiBonusCustomerRecipientKeyValueOTO}
 * </p>
 * <p>
 * Description: The bonus customer recipient key value OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 04.08.2021 14:23
 */
@PlTO
public interface BCiBonusCustomerRecipientKeyValueOTO extends BCiCustomerKeyValueOTO {

	/**
	 * @return the street and street number
	 */
	String getStreetAndNumber();

	/**
	 * @return the zip and city
	 */
	String getZipAndCity();

}
