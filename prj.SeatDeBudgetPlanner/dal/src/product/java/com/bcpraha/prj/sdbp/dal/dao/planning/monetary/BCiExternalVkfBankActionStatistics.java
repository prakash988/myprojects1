package com.bcpraha.prj.sdbp.dal.dao.planning.monetary;

import java.math.BigDecimal;

/**
 * <p>
 * Title: {@link BCiExternalVkfBankActionStatistics}
 * </p>
 * <p>
 * Description: External VKF bank action statistics
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 16.06.2020 12:36
 */
public interface BCiExternalVkfBankActionStatistics {

	/**
	 * @return vkf bank action group ident
	 */
	Long getVkfBankActionGroupIdent();

	/**
	 * @return car count
	 */
	Integer getCarCount();

	/**
	 * @return amount sum
	 */
	BigDecimal getAmountSum();

}
