package com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdbp.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.sdbp.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiChangedPromoteActionVersionITO}
 * </p>
 * <p>
 * Description: Changed promote action version ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 21.02.2020 8:52
 */
@PlTO
public interface BCiChangedPromoteActionVersionITO extends BCiPromoteActionVersionITO, BCiVersionable {

	/**
	 * @return promote action version id
	 */
	@Nullable(BCcgTOConstraintMetadata.DPA_PROMOTE_ACTION_VERSION_ENTITY.PROMOTE_ACTION_VERSION_ID_NULLABLE)
	BCcDataId getPromoteActionVersionId();

}
