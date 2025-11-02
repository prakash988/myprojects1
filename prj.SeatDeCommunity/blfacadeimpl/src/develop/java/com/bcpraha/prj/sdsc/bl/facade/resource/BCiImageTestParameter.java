package com.bcpraha.prj.sdsc.bl.facade.resource;

import com.bcpraha.prj.sdsc.bl.common.param.BCiCommonTestParameter;

/**
 * <p>
 * Title: {@link BCiImageTestParameter}
 * </p>
 * <p>
 * Description: Image test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @date 19.10.2016 22:12:26
 * @version $Rev: 403 $
 */
public interface BCiImageTestParameter extends BCiCommonTestParameter {

	/**
	 * Gets image data
	 * 
	 * @return the image data
	 */
	byte[] getImageData();

}
