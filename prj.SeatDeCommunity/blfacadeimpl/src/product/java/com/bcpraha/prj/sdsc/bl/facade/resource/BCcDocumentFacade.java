package com.bcpraha.prj.sdsc.bl.facade.resource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bcpraha.common.common.BCiDocumentITO;
import com.bcpraha.common.common.BCiDocumentOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.spring.security.access.Authorize;
import com.bcpraha.prj.sdsc.bl.core.metadata.BCcgdActionSecurityMetadata;
import com.bcpraha.prj.sdsc.bl.facade.common.BCcCommonFacade;

/**
 * <p>
 * Title: {@link BCcDocumentFacade}
 * </p>
 * <p>
 * Description: Document facade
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
 * @date 16.2.2016 21:29:06
 */
@Service
public class BCcDocumentFacade extends BCcCommonFacade implements BCiDocumentFacade {

	@Autowired
	private BCiDocumentTOResolver documentTOResolver;

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public BCiDocumentOTO getDocument(BCcDataId aDocumentId) {

		BCiDocumentOTO documentOTO = documentTOResolver.getDocument(aDocumentId);
		return documentOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public BCcDataId uploadDocument(BCiDocumentITO aNewDocumentITO) {

		BCcDataId documentId = documentTOResolver.uploadDocument(aNewDocumentITO);
		return documentId;
	}
}
