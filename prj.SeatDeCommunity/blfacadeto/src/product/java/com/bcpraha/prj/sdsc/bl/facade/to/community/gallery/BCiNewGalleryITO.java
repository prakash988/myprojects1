package com.bcpraha.prj.sdsc.bl.facade.to.community.gallery;

import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiNewGalleryITO}
 * </p>
 * <p>
 * Description: New gallery ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 25.03.2019 16:45
 */
@PlTO
public interface BCiNewGalleryITO extends BCiGalleryITO {

	/**
	 * @return image id list
	 */
	List<BCcDataId> getImageIdList();

}
