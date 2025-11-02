package com.bcpraha.prj.psafs.bl.facade.to.resource;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiImageOTO}
 * </p>
 * <p>
 * Description: Image OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2015 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Simon Kohout
 * @date 4. 12. 2015 14:58:50
 * @version $Rev$
 */
@PlTO
public interface BCiImageOTO extends BCiOutputDataObject {

	/**
	 * @return image title
	 */
	String getImageTitle();

	/**
	 * @return image alternative text
	 */
	String getImageAlternativeText();

	/**
	 * @return image extension
	 */
	String getImageExtension();

	/**
	 * @return image base 64 data
	 */
	String getImageBase64Data();

}
