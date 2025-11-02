package com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.toc;

import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdbp.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.sdbp.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiPromoteActionTocDataOTO}
 * </p>
 * <p>
 * Description: Promote action TOC data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 31.08.2022 16:55
 */
@PlTO
public interface BCiPromoteActionTocDataOTO extends BCiOutputDataObject, BCiVersionable {

	/**
	 * @return promote action version id
	 */
	@NotNull
	BCcDataId getPromoteActionVersionId();

	/**
	 * Gets toc description
	 *
	 * @return toc description
	 */
	@Size(max = BCcgTOConstraintMetadata.DPA_PROMOTE_ACTION_VERSION_ENTITY.TOC_DESCRIPTION_LENGTH)
	String getTocDescription();

	/**
	 * @return toc text block list
	 */
	@Valid
	List<BCiPromoteActionTocTextBlockItemOTO> getTocTextBlockList();

	/**
	 * @return promote action TOC modification permission level
	 */
	BCnPermissionLevel getPromoteActionTocDataModificationPermissionLevel();

	/**
	 * Gets promote action toc dealer document generation permission level
	 *
	 * @return promote action toc dealer document generation permission level
	 */
	BCnPermissionLevel getPromoteActionTocDealerDocumentGenerationPermissionLevel();

	/**
	 * Gets promote action toc customer document generation permission level
	 *
	 * @return promote action toc customer document generation permission level
	 */
	BCnPermissionLevel getPromoteActionTocCustomerDocumentGenerationPermissionLevel();

	/**
	 * Gets promote action toc internal document generation permission level
	 *
	 * @return promote action toc internal document generation permission level
	 */
	BCnPermissionLevel getPromoteActionTocInternalDocumentGenerationPermissionLevel();

}
