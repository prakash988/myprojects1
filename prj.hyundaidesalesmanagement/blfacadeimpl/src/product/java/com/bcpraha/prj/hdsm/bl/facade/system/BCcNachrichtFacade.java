package com.bcpraha.prj.hdsm.bl.facade.system;

import static com.bcpraha.common.util.common.BCsExceptionFactory.localizableException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.enums.BCnMessageType;
import com.bcpraha.common.spring.security.access.Authorize;
import com.bcpraha.prj.hdsm.bl.core.metadata.BCcgdActionSecurityMetadata;
import com.bcpraha.prj.hdsm.bl.core.system.BCiNachrichtCore;
import com.bcpraha.prj.hdsm.bl.facade.common.BCcCommonFacade;
import com.bcpraha.prj.hdsm.common.to.system.BCiNachrichtITO;
import com.bcpraha.prj.hdsm.common.to.system.BCiNachrichtOTO;

/**
 * <p>
 * Title: {@link BCcNachrichtFacade}
 * </p>
 * <p>
 * Description: BCcNachrichtFacade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author tomas.vinkler
 * @date 7/1/2020 8:35 AM
 */
@Service
public class BCcNachrichtFacade extends BCcCommonFacade implements BCiNachrichtFacade {

	@Autowired
	private BCiNachrichtCore nachrichtCore;

	@Override
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public String getHomeNachricht() {
		return nachrichtCore.getHomeNachricht();
	}

	@Override
	@Authorize(actionName = BCcgdActionSecurityMetadata.NACHRICHT_SECURITY_ACTION.VIEW_NACHRICHT)
	public BCiNachrichtOTO getNachricht() {
		return nachrichtCore.getNachricht();
	}

	@Override
	@Authorize(actionName = BCcgdActionSecurityMetadata.NACHRICHT_SECURITY_ACTION.MODIFY_NACHRICHT)
	public void saveNachricht(BCiNachrichtITO aNachrichtITO) {

		if (aNachrichtITO.getIstHomeNachricht() && (aNachrichtITO.getNachrichtText() == null || aNachrichtITO.getNachrichtText().isEmpty())) {
			throw localizableException("Ein Text der Nachricht muss erfasst werden.", BCnMessageType.WARNING);
		}

		nachrichtCore.saveNachricht(aNachrichtITO);
	}
}
