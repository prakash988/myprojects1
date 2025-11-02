package com.bcpraha.prj.sdsc.bl.core.resources;

import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdsc.bl.core.common.BCcCommonSecurityResolver;
import com.bcpraha.prj.sdsc.bl.core.session.BCiSessionUser;

/**
 * <p>
 * Title: {@link BCcDocumentSecurityResolver}
 * </p>
 * <p>
 * Description: Document security resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 4. 8. 2016 15:50:35
 * @version $Rev$
 */
@Service
public class BCcDocumentSecurityResolver extends BCcCommonSecurityResolver<BCnDocumentSecurityAction> implements
		BCiDocumentSecurityResolver {

	@Override
	public Class<BCnDocumentSecurityAction> getSecurityActionClass() {
		return BCnDocumentSecurityAction.class;
	}

	@Override
	public BCnPermissionLevel resolvePermissionLevel(BCiSessionUser aSessionUser, BCcDataId aDataId, BCnDocumentSecurityAction aSecurityAction) {
		throw new IllegalArgumentException("Unknown security action [" + aSecurityAction + "]!");
	}

	@Override
	public BCnPermissionLevel resolvePermissionLevel(BCiSessionUser aSessionUser, BCnDocumentSecurityAction aSecurityAction) {
		throw new UnsupportedOperationException("Method resolvePermissionLevel not yet implemented.");
	}

}
