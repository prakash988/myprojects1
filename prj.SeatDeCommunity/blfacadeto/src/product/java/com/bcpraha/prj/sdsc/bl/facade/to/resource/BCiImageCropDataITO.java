package com.bcpraha.prj.sdsc.bl.facade.to.resource;

import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiImageCropDataITO}
 * </p>
 * <p>
 * Description: Image crop data ITO.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author jan.milota
 * @version $Rev:$
 * @date 19.01.2017 17:07:41
 */
@PlTO
public interface BCiImageCropDataITO extends BCiInputDataObject {

	/**
	 * @return the X origin point
	 */
	Integer getX();

	/**
	 * @return the Y origin point
	 */
	Integer getY();

	/**
	 * @return the crop width
	 */
	Integer getWidth();

	/**
	 * @return the crop height
	 */
	Integer getHeight();
}
