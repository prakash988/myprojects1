package com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation;

import javax.validation.Valid;

import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiModificationResultOTO;

/**
 * <p>
 * Title: {@link BCiProtocolSolicitationCarModelDataModificationResultOTO}
 * </p>
 * <p>
 * Description: Protocol solicitation car models data modification result
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 04.09.2023 9:47
 */
@PlTO
public interface BCiProtocolSolicitationCarModelDataModificationResultOTO extends BCiModificationResultOTO {

	/**
	 * @return protocol solicitation data
	 */
	@Valid
	BCiProtocolSolicitationDataOTO getNewProtocolSolicitationData();

	/* HPTASK simon.kohout 04.09.2023 10:40 permission, flag for commit volume/commit transaction */

}
