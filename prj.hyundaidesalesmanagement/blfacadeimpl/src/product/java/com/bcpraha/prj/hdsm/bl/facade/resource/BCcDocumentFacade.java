package com.bcpraha.prj.hdsm.bl.facade.resource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bcpraha.common.common.BCiDocumentITO;
import com.bcpraha.common.common.BCiDocumentOTO;
import com.bcpraha.common.spring.security.access.Authorize;
import com.bcpraha.prj.hdsm.bl.core.metadata.BCcgdActionSecurityMetadata;
import com.bcpraha.prj.hdsm.bl.facade.common.BCcCommonFacade;


/**
 * <p>Title: {@link BCcDocumentFacade}</p>
 * <p>Description: Document facade</p>
 * <p>Copyright: Copyright (c) 2013 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @date 11.2.2013 16:32:06
 * @version $Rev: 367 $
 *
 */
@Service
public class BCcDocumentFacade extends BCcCommonFacade implements BCiDocumentFacade {

	@Autowired
	private BCiDocumentTOResolver documentTOResolver;
	
	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public BCiDocumentOTO getDocument(Long aDocumentId) {
		
		BCiDocumentOTO documentOTO = documentTOResolver.getDocument(aDocumentId);
		return documentOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public Long uploadDocument(BCiDocumentITO aNewDocumentITO) {
		
		Long documentId = documentTOResolver.uploadDocument(aNewDocumentITO);
		return documentId;
	}

}
