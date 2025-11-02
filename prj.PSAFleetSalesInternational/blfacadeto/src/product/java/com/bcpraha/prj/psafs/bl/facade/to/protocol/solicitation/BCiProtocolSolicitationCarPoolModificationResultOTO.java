package com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation;

import java.util.List;

import javax.validation.Valid;

import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiSkippableMessageOTO;

/**
 * <p>
 * Title: {@link BCiProtocolSolicitationCarPoolModificationResultOTO}
 * </p>
 * <p>
 * Description: Protocol solicitation base data modification result
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 01.03.2023 15:47
 */
@PlTO
public interface BCiProtocolSolicitationCarPoolModificationResultOTO extends BCiProtocolSolicitationCommonModificationResultOTO {

	/**
	 * @return skippable message list
	 */
	@Valid
	List<BCiSkippableMessageOTO> getSkippableMessageList();

	/**
	 * @return car pool data
	 */
	@Valid
	BCiProtocolSolicitationCarPoolDataOTO getCarPoolData();

}
