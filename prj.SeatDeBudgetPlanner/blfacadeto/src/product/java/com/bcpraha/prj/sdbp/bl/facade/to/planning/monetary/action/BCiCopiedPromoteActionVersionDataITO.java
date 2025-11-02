package com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action;

import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiCopiedPromoteActionVersionDataITO}
 * </p>
 * <p>
 * Description: Copied promote action version data ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 21.02.2020 9:09
 */
@PlTO
public interface BCiCopiedPromoteActionVersionDataITO
		extends BCiCommonPromoteActionDataITO<BCiChangedPromoteActionITO, BCiNewPromoteActionVersionITO> {

	/**
	 * @return the identifier of the source promote action version
	 */
	@NotNull
	BCcDataId getSourcePromoteActionVersionId();

}
