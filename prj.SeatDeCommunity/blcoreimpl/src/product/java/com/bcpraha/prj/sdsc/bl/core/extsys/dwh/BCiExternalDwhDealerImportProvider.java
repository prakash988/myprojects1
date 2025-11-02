package com.bcpraha.prj.sdsc.bl.core.extsys.dwh;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCiExternalDwhDealerImportProvider}
 * </p>
 * <p>
 * Description: External Dwh import provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 07.12.2018 14:40
 */
public interface BCiExternalDwhDealerImportProvider {

	/**
	 * Synchronizes (internal) dealer data
	 *
	 * @param aDealerId Identifier of (internal) dealer
	 * @param aDealerNumber the dealer number
	 * @param aSynchronizeDealerPartnership Indicates whether associated dealer partnership is synchronized as well or not
	 * @return <code>true</code> if any data has been changed; <code>false</code> when the dealer data has been already synchronized
	 */
	boolean importDealerData(BCcDataId aDealerId, String aDealerNumber, boolean aSynchronizeDealerPartnership);

	/**
	 * Synchronizes (internal) dealer partnership data
	 *
	 * @param aDealerPartnershipId Identifier of (internal) dealer partnership
	 * @return <code>true</code> if any data has been changed; <code>false</code> when the dealer partner data has been already synchronized
	 */
	boolean importDealerPartnershipData(BCcDataId aDealerPartnershipId);

}
