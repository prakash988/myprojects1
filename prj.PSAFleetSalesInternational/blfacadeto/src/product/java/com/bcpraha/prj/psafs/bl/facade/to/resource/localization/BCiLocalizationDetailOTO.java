package com.bcpraha.prj.psafs.bl.facade.to.resource.localization;

import java.util.List;

import javax.validation.Valid;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiLocalizationDetailOTO}
 * </p>
 * <p>
 * Description: Localization detail OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 30.05.2023 11:38
 */
@PlTO
public interface BCiLocalizationDetailOTO extends BCiOutputDataObject {

	/**
	 * Gets resource key id.
	 *
	 * @return resource key
	 */
	@Nullable(BCcgTOConstraintMetadata.DRE_RESOURCE_KEY_ENTITY.RESOURCE_KEY_ID_NULLABLE)
	BCcDataId getResourceKeyId();

	/**
	 * @return default value
	 */
	String getDefaultValue();

	/**
	 * Gets localization value list.
	 *
	 * @return the localization value list
	 */
	@Valid
	@Nullable(false)
	List<BCiLocalizedValueOTO> getLocalizedValueList();

	/* Permission level */

	/**
	 * @return modification permission level
	 */
	BCnPermissionLevel getLocalizationModificationPermissionLevel();
}
