package com.bcpraha.prj.hdsm.bl.core.planer;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCcLwPlanerSecurityCondition}
 * </p>
 * <p>
 * Description: Dealer security condition
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author roman.kunovsky
 * @date 21. 11. 2013 11:45:00
 * @version $Rev$
 */
/* LPTASK ladislav.nagy 23.06.2020 20:59 What meaning does it have? Can I delete it? It seems it is not used anywhere. */
public class BCcLwPlanerSecurityCondition implements BCiPlanerSecurityCondition {

	private final BCcDataId[] dealerIds;

	/**
	 * Constructs {@link BCcLwPlanerSecurityCondition}
	 * 
	 * @param aHaendlerIds Array of available haendlers
	 */
	public BCcLwPlanerSecurityCondition(BCcDataId[] aHaendlerIds) {
		super();
		dealerIds = aHaendlerIds;
	}

	@Override
	public BCcDataId[] getHaendlerIds() {
		return dealerIds;
	}

}
