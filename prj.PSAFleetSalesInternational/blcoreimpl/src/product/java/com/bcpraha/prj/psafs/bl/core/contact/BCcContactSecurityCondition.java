package com.bcpraha.prj.psafs.bl.core.contact;

import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.system.BCiMarketMandantCondition;

/**
 * <p>
 * Title: {@link BCcContactSecurityCondition}
 * </p>
 * <p>
 * Description: Contact security condition
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @version $Rev$
 * @date 21. 11. 2013 11:45:00
 */
public class BCcContactSecurityCondition implements BCiContactSecurityCondition {

	private final BCiMarketMandantCondition marketMandantCondition;
	private final List<BCcDataId> dealerIdList;
	private final Boolean isConfidential;

	/**
	 * @param aMarketMandantCondition the market mandant condition
	 * @param aDealerIdList the dealer id list
	 * @param aIsConfidential the is confidential condition
	 */
	public BCcContactSecurityCondition(
			BCiMarketMandantCondition aMarketMandantCondition,
			List<BCcDataId> aDealerIdList, Boolean aIsConfidential) {
		marketMandantCondition = aMarketMandantCondition;
		dealerIdList = aDealerIdList;
		isConfidential = aIsConfidential;
	}

	@Override
	public BCiMarketMandantCondition getMarketMandantCondition() {
		return marketMandantCondition;
	}

	@Override
	public List<BCcDataId> getDealerIdList() {
		return dealerIdList;
	}

	@Override
	public Boolean getIsConfidential() {
		return isConfidential;
	}
}
