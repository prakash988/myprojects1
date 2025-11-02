package com.bcpraha.prj.psafs.bl.facade.dealer;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.BCcgdKeyValueOTO;
import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.system.BCnSalesAreaResponsibilityType;
import com.bcpraha.prj.psafs.bl.core.dealer.BCiDealerSecurityCondition;
import com.bcpraha.prj.psafs.bl.core.dealer.BCiDealerSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonTOResolver;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.dealer.BCiDealerDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;

/**
 * <p>
 * Title: {@link BCcDealerTOResolver}
 * </p>
 * <p>
 * Description: Document TO resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 163 $
 * @date 19.3.2013 22:07:30
 */
@Service
public class BCcDealerTOResolver extends BCcCommonTOResolver implements BCiDealerTOResolver {

	@Autowired
	private BCcDealerTOHelper dealerTOHelper;

	@Autowired
	private BCiDealerSecurityResolver dealerSecurityResolver;

	@Override
	public List<BCiKeyValueOTO<BCcDataId, String>> findDealers(
			BCiSessionUser aSessionUser,
			BCnMandant aMandant,
			BCcDataId aMainDealerId,
			Boolean aIncludeMainDealer,
			Boolean aIsMandantDealer,
			Boolean aIsOwnedByMandant,
			Boolean aOnlyMainDealer,
			String aSearchPattern,
			boolean aWriteableAccess) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiDealerDAO dealerDAO = daoManager.getDealerDAO();

		BCcMandantEO mandantEO = systemDAO.getMandant(aMandant);

		BCiDealerSecurityCondition dealerSecurityCondition = dealerSecurityResolver.resolveDealerSecurityCondition(
				aSessionUser,
				aMandant,
				aWriteableAccess);

		List<BCcDealerEO> recordList = dealerDAO.resolveDealerList(
				mandantEO.getMandantId(),
				dealerSecurityCondition.getDealerIds(),
				aMainDealerId,
				aIncludeMainDealer,
				aIsOwnedByMandant,
				aIsMandantDealer,
				dealerSecurityCondition.getIsDealerBroker(),
				aOnlyMainDealer,
				aSearchPattern);

		List<BCiKeyValueOTO<BCcDataId, String>> dealerList = new ArrayList<>();
		for (BCcDealerEO dealerEO : recordList) {
			BCiKeyValueOTO<BCcDataId, String> keyValueOTO = dealerTOHelper.fillKeyValueOTO(
					new BCcgdKeyValueOTO<>(),
					dealerEO.getDealerId(),
					BCsCommonUtils.resolveDealerNameAndNumber(dealerEO.getDealerName(), dealerEO.getDealerNumber()));

			dealerList.add(keyValueOTO);
		}

		return dealerList;
	}

	@Override
	public BCcUserEO findSalesAreaResponsibleKamUser(BCcDealerEO aDealerEO) {

		BCcDataId finalKamSalesAreaId = aDealerEO.getFinalKamSalesAreaId();
		if (finalKamSalesAreaId == null) {
			return null;
		}

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		BCcUserEO salesAreaResponsibleKamUserEO = systemDAO.findResponsibleUserForSalesArea(
				aDealerEO.getMandantId(),
				finalKamSalesAreaId,
				BCnSalesAreaResponsibilityType.KEY_ACCOUNT_MANAGER);

		return salesAreaResponsibleKamUserEO;
	}

	@Override
	public BCcUserEO findSalesAreaResponsibleB2bUser(BCcDealerEO aDealerEO) {

		BCcDataId finalSalesAreaId = aDealerEO.getFinalSalesAreaId();
		if (finalSalesAreaId == null) {
			return null;
		}

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		BCcUserEO salesAreaResponsibleB2bUserEO = systemDAO.findResponsibleUserForSalesArea(
				aDealerEO.getMandantId(),
				finalSalesAreaId,
				BCnSalesAreaResponsibilityType.B2B_SMALL_FLEET);

		return salesAreaResponsibleB2bUserEO;
	}

}
