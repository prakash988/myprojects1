package com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdbp.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.sdbp.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiChangedPromoteActionITO}
 * </p>
 * <p>
 * Description: Changed promote action ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 24.07.2019 14:31
 */
@PlTO
public interface BCiChangedPromoteActionITO extends BCiPromoteActionITO, BCiVersionable {

	/**
	 * @return promote action id
	 */
	@Nullable(BCcgTOConstraintMetadata.DPA_PROMOTE_ACTION_ENTITY.PROMOTE_ACTION_ID_NULLABLE)
	BCcDataId getPromoteActionId();

}
