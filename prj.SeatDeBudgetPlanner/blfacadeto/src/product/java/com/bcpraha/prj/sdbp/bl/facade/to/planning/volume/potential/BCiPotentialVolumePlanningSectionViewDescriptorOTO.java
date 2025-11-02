package com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.potential;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiPotentialVolumePlanningSectionViewDescriptorOTO}
 * </p>
 * <p>
 * Description: Potential based volume plan section view descriptor
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 22.09.2021 14:29
 */
@PlTO
public interface BCiPotentialVolumePlanningSectionViewDescriptorOTO extends BCiOutputDataObject {

	/**
	 * @return potential based volume plan section
	 */
	@Nullable(false)
	BCcDataId getPotentialBasedVolumePlanningSectionId();

	/**
	 * @return view ident
	 */
	String getViewIdent();

	/**
	 * @return the view title
	 */
	String getTitle();

}
