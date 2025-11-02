package com.bcpraha.prj.psafs.bl.facade.dealer;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.BCcgdKeyValueOTO;
import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.system.BCnSalesAreaType;
import com.bcpraha.prj.psafs.bl.core.dealer.BCiDealerSecurityCondition;
import com.bcpraha.prj.psafs.bl.core.dealer.BCiDealerSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonTOResolver;
import com.bcpraha.prj.psafs.bl.facade.system.BCcSystemTOHelper;
import com.bcpraha.prj.psafs.bl.facade.to.dealer.BCcgdDealerInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.dealer.BCiDealerInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.dealer.BCigdDealerInfoOTO;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.dealer.BCiDealerDAO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSalesAreaEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSalesAreaRelationEO;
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
	private BCcSystemTOHelper systemTOHelper;

	@Autowired
	private BCiDealerSecurityResolver dealerSecurityResolver;

	@Override
	public List<BCiKeyValueOTO<BCcDataId, String>> findDealers(
			BCiSessionUser aSessionUser,
			BCcDataId aMarketMandantId,
			List<BCcDataId> aExcludedDealerIdList,
			BCcDataId aMainDealerId,
			Boolean aIncludeMainDealer,
			Boolean aOnlyMainDealer,
			Boolean aActive,
			String aSearchPattern,
			boolean aWriteableAccess) {

		BCiDaoManager daoManager = getDaoManager();
		BCiDealerDAO dealerDAO = daoManager.getDealerDAO();

		BCiDealerSecurityCondition dealerSecurityCondition = dealerSecurityResolver.resolveDealerSecurityCondition(
				aSessionUser,
				aWriteableAccess);

		List<BCcDealerEO> recordList = dealerDAO.getDealerList(
				dealerSecurityCondition.getMarketMandantCondition(),
				null,
				null,
				aMarketMandantId,
				dealerSecurityCondition.getDealerIdList(),
				aExcludedDealerIdList,
				null,
				aMainDealerId,
				aIncludeMainDealer,
				aOnlyMainDealer,
				aActive,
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
	public BCiDealerInfoOTO getDealerInfo(BCiSessionUser aSessionUser, BCcDealerEO aDealerEO) {
		BCcgdDealerInfoOTO dealerInfoOTO = getDealerInfo(aSessionUser, aDealerEO, new BCcgdDealerInfoOTO());
		return dealerInfoOTO;
	}

	@Override
	public <T extends BCiDealerInfoOTO> T getDealerInfo(BCiSessionUser aSessionUser, BCcDealerEO aDealerEO, T aDealerInfoOTO) {

		BCcUserEO responsibleZoneManagerUserEO = findResponsibleZoneManagerUser(aDealerEO);

		BCnPermissionLevel marketFieldPermissionLevel = dealerSecurityResolver.resolveDealerMarketFieldPermissionLevel(
				aSessionUser,
				aDealerEO.getDealerId());
		BCnPermissionLevel mandantFieldPermissionLevel = dealerSecurityResolver.resolveDealerMandantFieldPermissionLevel(
				aSessionUser,
				aDealerEO.getDealerId());

		BCiKeyValueOTO<BCcDataId, String> salesAreaOTO;
		BCcSalesAreaEO salesAreaEO = aDealerEO.getSalesArea();
		if (salesAreaEO == null) {
			salesAreaOTO = null;
		}
		else {
			salesAreaOTO = systemTOHelper.fillSalesAreaKeyValueOTO(new BCcgdKeyValueOTO<>(), salesAreaEO);
		}

		BCigdDealerInfoOTO dealerInfoOTO = dealerTOHelper.fillDealerInfoOTO(
				(BCigdDealerInfoOTO) aDealerInfoOTO,
				aDealerEO,
				responsibleZoneManagerUserEO,
				salesAreaOTO,
				marketFieldPermissionLevel,
				mandantFieldPermissionLevel);

		@SuppressWarnings("unchecked")
		T infoOTO = (T) dealerInfoOTO;
		return infoOTO;
	}

	@Override
	public BCcUserEO findResponsibleZoneManagerUser(BCcDealerEO aDealerEO) {

		BCcSalesAreaEO finalSalesAreaEO = aDealerEO.getFinalSalesArea();
		if (finalSalesAreaEO == null) {
			return null;
		}

		BCcUserEO userEO = finalSalesAreaEO.getMasterSalesAreaRelationCollection().stream()
				.map(BCcSalesAreaRelationEO::getMasterSalesArea)
				.filter(e -> BCnSalesAreaType.ZONE_MANAGER.equals(e.getSalesAreaType()))
				.map(BCcSalesAreaEO::getResponsibleUser)
				.filter(Objects::nonNull)
				.findFirst()
				.orElse(null);

		return userEO;
	}

}
