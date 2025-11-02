package com.bcpraha.prj.psafs.bl.facade.to.protocol.carmodel;

import javax.validation.Valid;

import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiModificationResultOTO;

/**
 * <p>
 * Title: {@link BCiCarModelVersionAssignmentModificationResultOTO}
 * </p>
 * <p>
 * Description: Car model version assignment modification result OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 11.11.2021 16:26
 */
@PlTO
public interface BCiCarModelVersionAssignmentModificationResultOTO extends BCiModificationResultOTO {

	/**
	 * @return summary data
	 */
	@Valid
	BCiCarModelVersionAssignmentSummaryDataOTO getSummaryData();

	/**
	 * @return summary item
	 */
	@Valid
	BCiCarModelVersionAssignmentItemOTO getSummaryItem();

	/**
	 * @return current car model version assignment item
	 */
	@Valid
	BCiCarModelVersionAssignmentItemOTO getCurrentCarModelVersionAssignmentItem();

}
