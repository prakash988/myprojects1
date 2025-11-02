package com.bcpraha.prj.psafs.bl.core.dealer;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.core.common.BCiDataModificationContext;

/**
 * <p>
 * Title: {@link BCiDealerCoreService}
 * </p>
 * <p>
 * Description: Dealer core service
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 30.03.2023 16:43
 */
public interface BCiDealerCoreService {

	/**
	 * Finds dealer by ident (e.g. RRDI,webdac)
	 *
	 * @param aMarketMandantId the identifier of the market mandant
	 * @param aDealerIdent dealer ident
	 * @param aWebdacOic the webdac oic
	 * @param aIsActive the activity condition
	 * @return dealer identifier or null
	 */
	BCcDataId findDealer(BCcDataId aMarketMandantId, String aDealerIdent, String aWebdacOic, Boolean aIsActive);

	/**
	 * Updates dealer activity
	 *
	 * @param aModificationContext session user
	 * @param aDealerId identifier of the dealer
	 */
	void updateDealerActivity(BCiDataModificationContext aModificationContext, BCcDataId aDealerId);

}
