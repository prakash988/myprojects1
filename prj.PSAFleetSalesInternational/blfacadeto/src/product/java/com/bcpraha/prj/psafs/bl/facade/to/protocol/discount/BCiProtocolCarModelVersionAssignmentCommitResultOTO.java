package com.bcpraha.prj.psafs.bl.facade.to.protocol.discount;

import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.carmodel.BCiCarModelVersionAssignmentCommitResultOTO;

/**
 * <p>
 * Title: {@link BCiProtocolCarModelVersionAssignmentCommitResultOTO}
 * </p>
 * <p>
 * Description: Protocol car model version assignment commit result OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 01.03.2022 13:11
 */
@PlTO
public interface BCiProtocolCarModelVersionAssignmentCommitResultOTO
		extends BCiCarModelVersionAssignmentCommitResultOTO<BCiProtocolCarModelModificationResultOTO> {

}
