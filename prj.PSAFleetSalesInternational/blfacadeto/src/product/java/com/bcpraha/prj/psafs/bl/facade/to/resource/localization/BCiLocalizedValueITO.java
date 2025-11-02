package com.bcpraha.prj.psafs.bl.facade.to.resource.localization;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiLocalizedValueITO}
 * </p>
 * <p>
 * Description: Localization value ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 30.05.2023 11:52
 */
@PlTO
public interface BCiLocalizedValueITO extends BCiInputDataObject {

	/**
	 * @return locale id
	 */
	@Nullable(BCcgTOConstraintMetadata.DRE_LOCALIZED_VALUE_ENTITY.LOCALE_ID_NULLABLE)
	BCcDataId getLocaleId();

	/**
	 * @return value
	 */
	@Nullable(BCcgTOConstraintMetadata.DRE_LOCALIZED_VALUE_ENTITY.VALUE_NULLABLE)
	String getValue();

}
