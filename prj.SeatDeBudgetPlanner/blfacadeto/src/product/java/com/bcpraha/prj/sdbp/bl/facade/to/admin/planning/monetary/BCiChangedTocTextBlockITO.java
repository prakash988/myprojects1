package com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.monetary;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdbp.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.sdbp.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiChangedTocTextBlockITO}
 * </p>
 * <p>
 * Description: Changed TOC text block ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 31.08.2022 16:30
 */
@PlTO
public interface BCiChangedTocTextBlockITO extends BCiTocTextBlockITO, BCiVersionable {

	/**
	 * Gets toc text block id.
	 *
	 * @return the toc text block id
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPA_TOC_TEXT_BLOCK_ENTITY.TOC_TEXT_BLOCK_ID_NULLABLE)
	BCcDataId getTocTextBlockId();
}
