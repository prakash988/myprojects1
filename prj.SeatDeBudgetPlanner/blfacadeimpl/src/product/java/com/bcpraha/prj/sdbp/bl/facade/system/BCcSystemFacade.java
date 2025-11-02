package com.bcpraha.prj.sdbp.bl.facade.system;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.bcpraha.common.spring.security.access.Authorize;
import com.bcpraha.prj.sdbp.bl.core.metadata.BCcgdActionSecurityMetadata;
import com.bcpraha.prj.sdbp.bl.core.system.BCiSystemCoreService;
import com.bcpraha.prj.sdbp.bl.facade.common.BCcCommonFacade;

/**
 * <p>
 * Title: {@link BCcSystemFacade}
 * </p>
 * <p>
 * Description: System facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 658 $
 * @date 7.2.2013 16:41:25
 */
@Service
public class BCcSystemFacade extends BCcCommonFacade implements BCiSystemFacade {

	@Autowired
	private BCiSystemCoreService systemCoreService;

	@Override
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SYSTEM_SECURITY_ACTION.CLEAN_DATABASE)
	public void cleanDatabase(Integer aTemporaryDataMaxAge) {
		systemCoreService.cleanDatabase(aTemporaryDataMaxAge);
	}
}
