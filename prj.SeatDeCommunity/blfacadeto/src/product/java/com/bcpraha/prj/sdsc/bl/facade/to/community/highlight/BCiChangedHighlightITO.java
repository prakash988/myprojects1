package com.bcpraha.prj.sdsc.bl.facade.to.community.highlight;

import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdsc.bl.common.to.common.BCiVersionable;

/**
 * <p>
 * Title: {@link BCiChangedHighlightITO}
 * </p>
 * <p>
 * Description: Changed highlight ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 01.03.2019 12:05
 */
@PlTO
public interface BCiChangedHighlightITO extends BCiHighlightITO, BCiVersionable {

	/**
	 * @return the highlightId
	 */
	@NotNull
	BCcDataId getHighlightId();

	/**
	 * The image identifier. If null the image data must be considered
	 *
	 * @return the image identifier
	 */
	@Nullable(value = true)
	BCcDataId getImageId();

}
