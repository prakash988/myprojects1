package com.bcpraha.prj.psafs.bl.facade.to.protocol;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolResponsibleUserGroup;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolState;

/**
 * <p>
 * Title: {@link BCiProtocolOverviewItemOTO}
 * </p>
 * <p>
 * Description: Protocol overview state item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 23.02.2021 15:11
 */
@PlTO
public interface BCiProtocolOverviewItemOTO extends BCiOutputDataObject {

	/**
	 * @return state
	 */
	@Nullable(value = true)
	BCnProtocolState getState();

	/**
	 * @return responsible user group
	 */
	@Nullable(value = true)
	BCnProtocolResponsibleUserGroup getResponsibleUserGroup();

	/**
	 * @return protocol count
	 */
	@Nullable(value = false)
	Integer getProtocolCount();

}
