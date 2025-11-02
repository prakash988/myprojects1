package com.bcpraha.prj.psafs.bl.facade.to.admin;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiCarModelModificationResultOTO}
 * </p>
 * <p>
 * Description: Car model modification result OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 09.08.2018 9:02
 */
@PlTO
public interface BCiCarModelModificationResultOTO extends BCiOutputDataObject {

	/**
	 * @return is success
	 */
	boolean isSuccess();

	/**
	 * @return is car model used in contract
	 */
	boolean isCarModelUsedInContracts();

	/**
	 * @return customer contract count
	 */
	Integer getCustomerContractCount();

	/**
	 * @return car bonus application count
	 */
	Integer getCarBonusApplicationCount();

}
