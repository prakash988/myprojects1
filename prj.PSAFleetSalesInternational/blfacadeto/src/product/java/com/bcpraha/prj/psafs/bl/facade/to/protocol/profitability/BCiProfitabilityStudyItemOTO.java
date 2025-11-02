package com.bcpraha.prj.psafs.bl.facade.to.protocol.profitability;

import java.util.Date;

import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiProfitabilityStudyItemOTO}
 * </p>
 * <p>
 * Description: Profitability study item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 25.06.2021 9:57
 */
@PlTO
public interface BCiProfitabilityStudyItemOTO extends BCiProfitabilityStudyInfoOTO {

	/**
	 * @return car model count
	 */
	Integer getCarModelCount();

	/**
	 * @return the created at
	 */
	Date getCreatedAt();

	/**
	 * @return the created by user name
	 */
	String getCreatedByUserName();

}
