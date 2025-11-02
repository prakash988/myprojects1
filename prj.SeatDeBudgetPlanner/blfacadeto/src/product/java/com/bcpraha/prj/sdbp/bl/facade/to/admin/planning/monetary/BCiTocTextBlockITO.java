package com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.monetary;

import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.sdbp.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiTocTextBlockITO}
 * </p>
 * <p>
 * Description: Toc Text Block ITO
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
public interface BCiTocTextBlockITO extends BCiInputDataObject {

	/**
	 * Gets toc category id
	 *
	 * @return toc category id
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPA_TOC_TEXT_BLOCK_ENTITY.TOC_CATEGORY_ID_NULLABLE)
	BCcDataId getTocCategoryId();

	/**
	 * Gets keyword.
	 *
	 * @return the keyword
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPA_TOC_TEXT_BLOCK_ENTITY.KEYWORD_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DPA_TOC_TEXT_BLOCK_ENTITY.KEYWORD_LENGTH)
	String getKeyword();

	/**
	 * Is active boolean.
	 *
	 * @return the boolean
	 */
	boolean isActive();

	/**
	 * Is for internal boolean.
	 *
	 * @return the boolean
	 */
	boolean isForInternal();

	/**
	 * Is for dealer boolean.
	 *
	 * @return the boolean
	 */
	boolean isForDealer();

	/**
	 * Is for customer boolean.
	 *
	 * @return the boolean
	 */
	boolean isForCustomer();

	/**
	 * Gets formatted text.
	 *
	 * @return the formatted text
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPA_TOC_TEXT_BLOCK_ENTITY.FORMATTED_TEXT_NULLABLE)
	String getFormattedText();

	/**
	 * Is for important boolean.
	 *
	 * @return the boolean
	 */
	boolean isImportant();
}
