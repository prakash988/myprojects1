package com.bcpraha.prj.psafs.bl.facade.to.protocol.opportunity;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiOpportunityITO}
 * </p>
 * <p>
 * Description: Opportunity ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 05.09.2022 15:33
 */
@PlTO
public interface BCiOpportunityITO extends BCiInputDataObject {

	/**
	 * @return opportunity id
	 */
	@Nullable(true)
	BCcDataId getOpportunityId();
}
