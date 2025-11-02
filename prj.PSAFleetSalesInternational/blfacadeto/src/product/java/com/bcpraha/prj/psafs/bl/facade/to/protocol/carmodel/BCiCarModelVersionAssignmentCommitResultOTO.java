package com.bcpraha.prj.psafs.bl.facade.to.protocol.carmodel;

import javax.validation.Valid;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiModificationResultOTO;

/**
 * <p>
 * Title: {@link BCiCarModelVersionAssignmentCommitResultOTO}
 * </p>
 * <p>
 * Description: Protocol car model version assignment result OTO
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
public interface BCiCarModelVersionAssignmentCommitResultOTO<T extends BCiOutputDataObject> extends BCiModificationResultOTO {

	/**
	 * @return is force update possible
	 */
	boolean isForceUpdatePossible();

	/**
	 * is not null if isSuccess=true
	 *
	 * @return protocol car model modification result
	 */
	@Valid
	@Nullable(value = true)
	T getModificationResult();
}
