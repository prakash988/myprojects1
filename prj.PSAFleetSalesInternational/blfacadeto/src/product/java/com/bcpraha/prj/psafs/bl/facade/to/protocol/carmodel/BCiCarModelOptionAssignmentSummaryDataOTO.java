package com.bcpraha.prj.psafs.bl.facade.to.protocol.carmodel;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiCarModelOptionAssignmentSummaryDataOTO}
 * </p>
 * <p>
 * Description: Car model option assignment summary data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 11.11.2021 16:49
 */
@PlTO
public interface BCiCarModelOptionAssignmentSummaryDataOTO extends BCiOutputDataObject {

	/**
	 * @return car model options with discount count
	 */
	Integer getCarModelOptionWithDiscountCount();
}
