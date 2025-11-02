package com.bcpraha.prj.sdsc.bl.core.competition;

import java.util.Set;

import org.hibernate.LockMode;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdsc.bl.core.common.BCcCommonCoreService;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.common.BCsCompetitionProviderUtils;
import com.bcpraha.prj.sdsc.dal.dao.dealer.BCiDealerDAO;
import com.bcpraha.prj.sdsc.dal.eo.dealer.BCcDealerEO;

/**
 * <p>
 * Title: {@link BCcCompetitionCoreService}
 * </p>
 * <p>
 * Description: Competition core service
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @version $Rev$
 * @date 20. 4. 2017 9:15:51
 */
@Service
public class BCcCompetitionCoreService extends BCcCommonCoreService implements BCiCompetitionCoreService {

	@Override
	public boolean resolveIsDealerGroup(BCcDataId aSalesmanDealerId, BCcDataId aDealerId, Integer aYear) {
		BCiDealerDAO dealerDAO = getDaoManager().getDealerDAO();

		BCcDealerEO salesmanDealerEO = dealerDAO.getDealer(aSalesmanDealerId, LockMode.NONE);
		BCcDealerEO dealerEO = dealerDAO.getDealer(aDealerId, LockMode.NONE);

		return BCsCompetitionProviderUtils.resolveIsDealerGroup(salesmanDealerEO, dealerEO, aYear);
	}

	@Override
	public Set<String> resolveGroupedDealerNumberSet(BCcDataId aDealerId, Integer aYear) {
		BCiDealerDAO dealerDAO = getDaoManager().getDealerDAO();

		BCcDealerEO dealerEO = dealerDAO.getDealer(aDealerId, LockMode.NONE);

		Set<String> dealerNumberSet = BCsCompetitionProviderUtils.resolveGroupedDealerNumberSet(dealerEO, aYear);
		return dealerNumberSet;
	}
}
