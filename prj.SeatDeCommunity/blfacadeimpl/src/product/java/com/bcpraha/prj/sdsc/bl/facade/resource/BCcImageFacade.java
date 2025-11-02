package com.bcpraha.prj.sdsc.bl.facade.resource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bcpraha.common.common.BCiDocumentITO;
import com.bcpraha.common.common.BCiDocumentOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.spring.security.access.Authorize;
import com.bcpraha.prj.sdsc.bl.common.resource.BCnImageType;
import com.bcpraha.prj.sdsc.bl.core.metadata.BCcgdActionSecurityMetadata;
import com.bcpraha.prj.sdsc.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.sdsc.bl.facade.common.BCcCommonFacade;
import com.bcpraha.prj.sdsc.bl.facade.to.resource.BCiImageCropDataITO;
import com.bcpraha.prj.sdsc.dal.eo.resource.BCcImageEO;

/**
 * <p>
 * Title: {@link BCcImageFacade}
 * </p>
 * <p>
 * Description: Image facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 367 $
 * @date 18.10.2016 16:31:06
 */
@Service
public class BCcImageFacade extends BCcCommonFacade implements BCiImageFacade {

	@Autowired
	private BCiImageTOResolver imageTOResolver;

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public BCiDocumentOTO getImage(BCcDataId aImageId, BCnImageType aImageType) {

		BCiDocumentOTO imageOTO = imageTOResolver.getImage(aImageId, aImageType);
		return imageOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public BCcDataId uploadImage(BCiDocumentITO aNewImageITO, BCiImageCropDataITO aImageCropDataITO) {

		BCiSessionUser sessionUser = getSessionUser();

		BCcImageEO imageEO = imageTOResolver.uploadImage(
				sessionUser,
				aNewImageITO,
				aImageCropDataITO,
				BCnImageType.LARGE,
				BCnImageType.MEDIUM,
				BCnImageType.SMALL);
		return imageEO.getImageId();
	}
}
