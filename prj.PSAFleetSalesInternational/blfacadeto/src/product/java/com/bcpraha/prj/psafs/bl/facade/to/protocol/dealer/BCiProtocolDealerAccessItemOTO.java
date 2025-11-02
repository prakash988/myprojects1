package com.bcpraha.prj.psafs.bl.facade.to.protocol.dealer;

import java.util.Date;

import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.common.BCnDataLifecycleState;
import com.bcpraha.prj.psafs.bl.facade.to.dealer.BCiDealerInfoOTO;

/**
 * <p>
 * Title: {@link BCiProtocolDealerAccessItemOTO}
 * </p>
 * <p>
 * Description: Dealer access item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 15.03.2021 10:49
 */
@PlTO
public interface BCiProtocolDealerAccessItemOTO extends BCiDealerInfoOTO {

	/**
	 * @return the valid since
	 */
	Date getValidSince();

	/**
	 * @return the valid until
	 */
	Date getValidUntil();

	/**
	 * @return the minimal valid since value; NULL represents no limitation
	 */
	Date getMinimalValidSince();

	/**
	 * @return the maximal valid until value; NULL represents no limitation
	 */
	Date getMaximalValidUntil();

	/**
	 * @return is default validity period
	 */
	boolean isDefaultValidityPeriod();

	/**
	 * @return the state
	 */
	BCnDataLifecycleState getState();

	/**
	 * @return the permission level for deactivation of the dealer access
	 */
	BCnPermissionLevel getDealerAccessDeactivationPermissionLevel();

	/**
	 * @return the permission level for removing the dealer access from the list
	 */
	BCnPermissionLevel getDealerAccessRemovalPermissionLevel();

}
