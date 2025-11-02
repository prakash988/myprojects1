package com.bcpraha.prj.psafs.bl.facade.protocol.authorization;

import java.math.BigDecimal;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolAuthorizationRestrictionValueType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolAuthorizationType;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization.BCiProtocolAuthorizationFilterITO;

/**
 * <p>
 * Title: {@link BCiProtocolAuthorizationTOResolver}
 * </p>
 * <p>
 * Description: protocol authorization TO resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 10/25/2021 6:21 PM
 */
public interface BCiProtocolAuthorizationTOResolver {

	/**
	 * Parses the document and updates the protocol authorization data accordingly
	 *
	 * @param aSessionUser session user
	 * @param aProtocolAuthorizationId protocol authorization id
	 * @param aProtocolAuthorizationFilterITO protocol authorization filter
	 * @param aDocumentId identifier of the document
	 * @param aProcessTask processTask
	 */
	void updateProtocolAuthorizationData(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolAuthorizationId,
			BCiProtocolAuthorizationFilterITO aProtocolAuthorizationFilterITO,
			BCcDataId aDocumentId,
			BCcProcessTask<Void> aProcessTask);

	/**
	 * Resolves minimal restriction value
	 *
	 * @param aProtocolAuthorizationType protocol authorization type
	 * @param aRestrictionValueType restriction value type
	 * @return minimal restriction value
	 */
	BigDecimal resolveMinimalRestrictionValue(
			BCnProtocolAuthorizationType aProtocolAuthorizationType,
			BCnProtocolAuthorizationRestrictionValueType aRestrictionValueType);

	/**
	 * Resolves maximal restriction value
	 *
	 * @param aProtocolAuthorizationType protocol authorization type
	 * @param aRestrictionValueType restriction value type
	 * @return maximal restriction value
	 */
	BigDecimal resolveMaximalRestrictionValue(
			BCnProtocolAuthorizationType aProtocolAuthorizationType,
			BCnProtocolAuthorizationRestrictionValueType aRestrictionValueType);

}
