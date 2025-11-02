package com.bcpraha.prj.psafs.bl.facade.to.resource.localization;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiLocalizedValueOTO}
 * </p>
 * <p>
 * Description: Localized value
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 30.05.2023 11:39
 */
@PlTO
public interface BCiLocalizedValueOTO extends BCiOutputDataObject {

	/**
	 * @return locale id
	 */
	@Nullable(BCcgTOConstraintMetadata.DRE_LOCALIZED_VALUE_ENTITY.LOCALE_ID_NULLABLE)
	BCcDataId getLocaleId();

	/**
	 * @return language id
	 */
	@Nullable(BCcgTOConstraintMetadata.DRE_LOCALIZED_VALUE_ENTITY.LOCALE_ID_NULLABLE
			|| BCcgTOConstraintMetadata.LSY_LOCALE_ENTITY.LANGUAGE_ID_NULLABLE)
	BCcDataId getLanguageId();

	/**
	 * @return language name
	 */
	@Nullable(BCcgTOConstraintMetadata.DRE_LOCALIZED_VALUE_ENTITY.LOCALE_ID_NULLABLE
			|| BCcgTOConstraintMetadata.LSY_LOCALE_ENTITY.LANGUAGE_ID_NULLABLE)
	String getLanguageName();

	/**
	 * @return language iso2 code
	 */
	@Nullable(BCcgTOConstraintMetadata.DRE_LOCALIZED_VALUE_ENTITY.LOCALE_ID_NULLABLE
			|| BCcgTOConstraintMetadata.LSY_LOCALE_ENTITY.LANGUAGE_ID_NULLABLE)
	String getLanguageIso2Code();

	/**
	 * @return value
	 */
	@Nullable(BCcgTOConstraintMetadata.DRE_LOCALIZED_VALUE_ENTITY.VALUE_NULLABLE)
	String getValue();

}
