package com.bcpraha.prj.psafs.bl.facade.to.protocol.request;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.grid.BCnProtocolRequestGridViewType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestState;

/**
 * <p>
 * Title: {@link BCiProtocolRequestOverviewItemOTO}
 * </p>
 * <p>
 * Description: Protocol request overview item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 23.02.2021 13:12
 */
@PlTO
public interface BCiProtocolRequestOverviewItemOTO extends BCiOutputDataObject {

	/**
	 * @return state
	 */
	@Nullable(value = true)
	BCnProtocolRequestState getState();

	/**
	 * @return count
	 */
	@Nullable(value = false)
	Integer getCount();

	/**
	 * @return grid view type
	 */
	@Nullable(value = false)
	BCnProtocolRequestGridViewType getGridViewType();

}
