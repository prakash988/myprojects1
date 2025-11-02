package com.bcpraha.prj.psafs.bl.facade.to.protocol.request;

import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.carmodel.BCiCarModelVersionAssignmentCommitResultOTO;

/**
 * <p>
 * Title: {@link BCiProtocolRequestCarModelVersionAssignmentCommitResultOTO}
 * </p>
 * <p>
 * Description: Protocol request car model version assignment commit result
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 01.03.2022 14:03
 */
@PlTO
public interface BCiProtocolRequestCarModelVersionAssignmentCommitResultOTO extends
		BCiCarModelVersionAssignmentCommitResultOTO<BCiProtocolRequestCarModelModificationResultOTO> {
}
