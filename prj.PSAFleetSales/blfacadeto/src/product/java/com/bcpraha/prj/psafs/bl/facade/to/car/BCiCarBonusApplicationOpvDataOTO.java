package com.bcpraha.prj.psafs.bl.facade.to.car;

import java.util.Date;

import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiCarBonusApplicationOpvDataOTO}
 * </p>
 * <p>
 * Description: The car bonus application OPV data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 07.01.2019 15:31
 */
@PlTO
public interface BCiCarBonusApplicationOpvDataOTO extends BCiOutputDataObject {

	/**
	 * @return the order number
	 */
	@NotNull
	String getOrderNumber();

	/**
	 * @return the sales contract date
	 */
	@NotNull
	Date getSalesContractDate();

	/**
	 * @return the LCDV code
	 */
	@NotNull
	String getLcdvCode();

	/**
	 * @return the customer contract usage type
	 */
	String getCustomerContractUsageType();

}
