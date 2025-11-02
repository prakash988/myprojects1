package com.bcpraha.prj.sdsc.bl.common.to.community.gallery;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.prj.sdsc.bl.common.system.BCnDepartment;

/**
 * <p>
 * Title: {@link BCiGalleryComplaintMailDataOTO}
 * </p>
 * <p>
 * Description: Gallery media complaint mail data
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author sergio.kriz
 * @date 4/24/2019 9:17 AM
 */
public interface BCiGalleryComplaintMailDataOTO extends BCiOutputDataObject {

	/**
	 * @return department
	 */
	BCnDepartment getDepartment();

	/**
	 * @return Url that will be placed in the complaint email body
	 */
	String getUrl();
}
