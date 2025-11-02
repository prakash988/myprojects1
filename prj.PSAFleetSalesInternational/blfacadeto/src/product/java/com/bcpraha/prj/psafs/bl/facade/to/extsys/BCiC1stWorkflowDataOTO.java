package com.bcpraha.prj.psafs.bl.facade.to.extsys;

import com.bcpraha.common.common.BCiMessageOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.common.datamng.annotation.ValidTO;

/**
 * <p>
 * Title: {@link BCiC1stWorkflowDataOTO}
 * </p>
 * <p>
 * Description: C1st workflow data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 25.01.2021 14:24
 */
@PlTO
public interface BCiC1stWorkflowDataOTO extends BCiOutputDataObject {

	/**
	 * @return workflow type
	 */
	@Nullable(value = false)
	BCnC1stWorkflowType getWorkflowType();

	/**
	 * @return message
	 */
	@ValidTO
	BCiMessageOTO getMessage();

	/**
	 * @return customer id
	 */
	BCcDataId getCustomerId();

	/**
	 * @return protocol id
	 */
	BCcDataId getProtocolId();

	/**
	 * @return dealer id
	 */
	BCcDataId getDealerId();

}
