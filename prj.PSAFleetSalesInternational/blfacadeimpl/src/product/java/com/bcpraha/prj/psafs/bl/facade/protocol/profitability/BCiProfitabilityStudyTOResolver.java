package com.bcpraha.prj.psafs.bl.facade.protocol.profitability;

import com.bcpraha.common.common.BCiMessageOTO;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.profitability.BCiProfitabilityStudyDataOTO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProfitabilityStudyEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestEO;

/**
 * <p>
 * Title: {@link BCiProfitabilityStudyTOResolver}
 * </p>
 * <p>
 * Description: Profitability study TO resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 25.06.2021 10:48
 */
public interface BCiProfitabilityStudyTOResolver {

	/**
	 * @param aSessionUser session user
	 * @param aProtocolEO the protocol
	 * @param aIsCurrentProfitabilityStudyInvalid reset current profitability study (current study is moved to history)
	 * @return profitability study data OTO
	 */
	BCiProfitabilityStudyDataOTO getProfitabilityStudyData(
			BCiSessionUser aSessionUser,
			BCcProtocolEO aProtocolEO,
			boolean aIsCurrentProfitabilityStudyInvalid);

	/**
	 * @param aSessionUser session user
	 * @param aProtocolRequestEO protocol request EO
	 * @return study data OTO
	 */
	BCiProfitabilityStudyDataOTO getProfitabilityStudyData(BCiSessionUser aSessionUser, BCcProtocolRequestEO aProtocolRequestEO);

	/**
	 * @param aProfitabilityStudyEO profitability study EO
	 * @return invalidation message
	 */
	BCiMessageOTO getProfitabilityStudyInvalidationMessage(BCcProfitabilityStudyEO aProfitabilityStudyEO);

}
