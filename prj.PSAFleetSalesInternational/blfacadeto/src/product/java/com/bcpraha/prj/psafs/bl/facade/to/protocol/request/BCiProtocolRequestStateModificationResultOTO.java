package com.bcpraha.prj.psafs.bl.facade.to.protocol.request;

import java.util.List;

import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiSkippableMessageOTO;

/**
 * <p>
 * Title: {@link BCiProtocolRequestStateModificationResultOTO}
 * </p>
 * <p>
 * Description: Protocol request state modification result
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 20.07.2021 12:19
 */
@PlTO
public interface BCiProtocolRequestStateModificationResultOTO extends BCiModificationResultOTO {

	/**
	 * @return chained message list
	 */
	List<BCiSkippableMessageOTO> getSkippableMessageList();

}
