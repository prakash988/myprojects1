package com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.request;

import java.util.List;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiFinancialApprovalAuthorizationRankingGroupItemOTO}
 * </p>
 * <p>
 * Description: Financial approval authorization ranking group item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 09.08.2022 10:12
 */
@PlTO
public interface BCiFinancialApprovalAuthorizationRankingGroupItemOTO extends BCiOutputDataObject {

	/**
	 * @return ranking
	 */
	Integer getRanking();

	/**
	 * @return authorization info list
	 */
	List<BCiFinancialApprovalAuthorizationInfoItemOTO> getAuthorizationInfoList();
}
