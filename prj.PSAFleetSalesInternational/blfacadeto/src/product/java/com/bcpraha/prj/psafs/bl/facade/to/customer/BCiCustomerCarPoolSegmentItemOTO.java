package com.bcpraha.prj.psafs.bl.facade.to.customer;

import java.util.Map;

import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.facade.to.car.BCiCarPoolSegmentItemOTO;

/**
 * <p>
 * Title: {@link BCiCustomerCarPoolSegmentItemOTO}
 * </p>
 * <p>
 * Description: Customer car pool segment item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 16.12.2020 11:26
 */
@PlTO
public interface BCiCustomerCarPoolSegmentItemOTO extends BCiCarPoolSegmentItemOTO {

	/**
	 * {@link BCiCustomerCarPoolDescriptionOTO#getIdent()} is used as the map key
	 *
	 * @return the map of the car counts
	 */
	@Nullable(false)
	Map<String, Integer> getCarCountMap();

}
