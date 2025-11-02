package com.bcpraha.prj.psafs.bl.facade.to.resource.localization;

import java.util.List;

import javax.validation.Valid;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiLocalizationITO}
 * </p>
 * <p>
 * Description: Localization ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 30.05.2023 11:58
 */
@PlTO
public interface BCiLocalizationITO extends BCiInputDataObject {

	/**
	 * Gets resource key id.
	 *
	 * @return resource key
	 */
	@Nullable(BCcgTOConstraintMetadata.DRE_RESOURCE_KEY_ENTITY.RESOURCE_KEY_ID_NULLABLE)
	BCcDataId getResourceKeyId();

	/**
	 * Gets localization value list.
	 *
	 * @return the localization value list
	 */
	@Valid
	@Nullable(false)
	List<BCiLocalizedValueITO> getLocalizedValueList();

}
