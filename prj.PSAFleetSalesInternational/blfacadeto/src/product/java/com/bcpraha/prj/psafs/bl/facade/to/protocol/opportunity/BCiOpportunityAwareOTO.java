package com.bcpraha.prj.psafs.bl.facade.to.protocol.opportunity;

import javax.validation.Valid;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;

/**
 * <p>
 * Title: {@link BCiOpportunityAwareOTO}
 * </p>
 * <p>
 * Description: Opportunity aware OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 05.09.2022 15:26
 */
public interface BCiOpportunityAwareOTO extends BCiOutputDataObject {

	/**
	 * @return opportunity relevant data OTO
	 */
	@Valid
	BCiOpportunityDataOTO getOpportunityData();

}
