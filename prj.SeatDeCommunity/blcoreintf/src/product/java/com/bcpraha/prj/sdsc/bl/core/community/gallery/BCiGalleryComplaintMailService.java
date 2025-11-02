package com.bcpraha.prj.sdsc.bl.core.community.gallery;

import com.bcpraha.common.common.mail.BCiEmailConfigurationOTO;
import com.bcpraha.common.util.mail.BCiCommonMailService;
import com.bcpraha.prj.sdsc.bl.common.to.community.gallery.BCiGalleryComplaintMailDataOTO;

/**
 * <p>
 * Title: {@link BCiGalleryComplaintMailService}
 * </p>
 * <p>
 * Description: Gallery complaint mail service
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author sergio.kriz
 * @date 4/23/2019 4:29 PM
 */
public interface BCiGalleryComplaintMailService extends BCiCommonMailService<BCiGalleryComplaintMailDataOTO> {

	/**
	 * @param aGalleryComplaintMailDataOTO gallery complaint mail data
	 * @return email configuration
	 */
	BCiEmailConfigurationOTO prepareEmailConfiguration(BCiGalleryComplaintMailDataOTO aGalleryComplaintMailDataOTO);

}
