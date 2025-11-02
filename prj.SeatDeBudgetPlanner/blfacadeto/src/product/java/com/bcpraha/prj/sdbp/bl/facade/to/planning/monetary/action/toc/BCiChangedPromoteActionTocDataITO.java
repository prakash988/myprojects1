package com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.toc;

import java.util.List;

import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdbp.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.sdbp.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiChangedPromoteActionTocDataITO}
 * </p>
 * <p>
 * Description: Promote action toc data ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 08.09.2022 16:32
 */
@PlTO
public interface BCiChangedPromoteActionTocDataITO extends BCiInputDataObject, BCiVersionable {

	/**
	 * @return promote action version id
	 */
	@NotNull
	BCcDataId getPromoteActionVersionId();

	/**
	 * @return toc text block id list
	 */
	@NotNull
	List<BCcDataId> getTocTextBlockIdList();

	/**
	 * Gets toc description
	 *
	 * @return toc description
	 */
	@Size(max = BCcgTOConstraintMetadata.DPA_PROMOTE_ACTION_VERSION_ENTITY.TOC_DESCRIPTION_LENGTH)
	String getTocDescription();

}
