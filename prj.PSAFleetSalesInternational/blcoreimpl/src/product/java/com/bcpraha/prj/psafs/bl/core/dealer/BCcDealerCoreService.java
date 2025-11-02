package com.bcpraha.prj.psafs.bl.core.dealer;

import java.util.Date;
import java.util.Map;
import java.util.Objects;
import java.util.function.BiFunction;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.prj.psafs.bl.common.system.BCnDealerBusinessType;
import com.bcpraha.prj.psafs.bl.core.common.BCcCommonCoreService;
import com.bcpraha.prj.psafs.bl.core.common.BCiDataModificationContext;
import com.bcpraha.prj.psafs.bl.core.protocol.BCcProtocolHelper;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.dealer.BCiDealerDAO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerSalesAreaEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSalesAreaEO;

/**
 * <p>
 * Title: {@link BCcDealerCoreService}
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
 * @date 30.03.2023 16:45
 */
@Service
public class BCcDealerCoreService extends BCcCommonCoreService implements BCiDealerCoreService {

	@Autowired
	private BCcProtocolHelper protocolHelper;

	@Override
	public BCcDataId findDealer(BCcDataId aMarketMandantId, String aDealerIdent, String aWebdacOic, Boolean aIsActive) {

		if (StringUtils.isEmpty(aDealerIdent)) {
			return null;
		}

		BCiDaoManager daoManager = getDaoManager();
		BCiDealerDAO dealerDAO = daoManager.getDealerDAO();

		Stream<BiFunction<BCcDataId, String, BCcDealerEO>> dealerSearchFunctionStream;
		if (Character.isDigit(aDealerIdent.charAt(0)) || aWebdacOic != null) {
			dealerSearchFunctionStream = Stream.of(
					dealerDAO::findDealerByWebDacNumber,
					dealerDAO::findDealerByRrdiNumber,
					dealerDAO::findDealerByFrrBrsNumber);
		}
		else {
			dealerSearchFunctionStream = Stream.of(
					dealerDAO::findDealerByRrdiNumber,
					dealerDAO::findDealerByWebDacNumber,
					dealerDAO::findDealerByFrrBrsNumber);
		}

		BCcDataId dealerId = dealerSearchFunctionStream
				.map(e -> e.apply(aMarketMandantId, aDealerIdent))
				.filter(Objects::nonNull)
				.filter(e -> aIsActive == null || e.isActive() == aIsActive)
				.map(BCcDealerEO::getDealerId)
				.findFirst()
				.orElse(null);
		return dealerId;
	}

	@Override
	public void updateDealerActivity(BCiDataModificationContext aModificationContext, BCcDataId aDealerId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiDealerDAO dealerDAO = daoManager.getDealerDAO();

		Date currentDate = BCsDateTimeUtils.createCurrentDate();
		BCcDealerEO dealerEO = dealerDAO.getDealer(aDealerId, LockMode.NONE);

		BCcSalesAreaEO salesAreaEO = resolveDealerSalesArea(dealerEO, currentDate);
		dealerEO.setSalesArea(salesAreaEO);

		dealerEO.setUsedBusinessType(salesAreaEO != null ? salesAreaEO.getBusinessType() : null);
		boolean isDealerActive = resolveIsDealerActive(dealerEO, currentDate);

		boolean dealerActivityChanged = updateValue(isDealerActive, dealerEO.isActive(), dealerEO::setActive, false);
		if (dealerActivityChanged) {
			protocolHelper.updateDealerProtocols(aModificationContext, dealerEO);
		}
	}

	private BCcSalesAreaEO resolveDealerSalesArea(BCcDealerEO aDealerEO, Date aCurrentDate) {

		Map<BCnDealerBusinessType, BCcSalesAreaEO> salesAreaMap = aDealerEO.getDealerSalesAreaCollection().stream()
				.filter(e -> e.getValidUntil() == null || !e.getValidUntil().before(aCurrentDate))
				.filter(e -> {
					BCcSalesAreaEO salesAreaEO = e.getSalesArea();
					return salesAreaEO.getValidUntil() == null || !salesAreaEO.getValidUntil().before(aCurrentDate);
				}).collect(Collectors.toMap(
						aDealerSalesAreaEO -> aDealerSalesAreaEO.getSalesArea().getBusinessType(),
						BCcDealerSalesAreaEO::getSalesArea,
						(aO, aO2) -> aO));

		BCcSalesAreaEO salesAreaEO = null;
		if (resolveDealerIsNewCarActive(aDealerEO, aCurrentDate)) {
			salesAreaEO = salesAreaMap.get(BCnDealerBusinessType.NEW_CARS);
		}

		if (salesAreaEO != null) {
			return salesAreaEO;
		}

		if (resolveDealerIsCommercialCarActive(aDealerEO, aCurrentDate)) {
			salesAreaEO = salesAreaMap.get(BCnDealerBusinessType.COMMERCIAL_CARS);
		}

		return salesAreaEO;
	}

	private boolean resolveDealerIsNewCarActive(BCcDealerEO aDealerEO, Date aCurrentDate) {
		if (!aDealerEO.isNewCarsActivities()) {
			return false;
		}

		return aDealerEO.getNewCarsActivitiesTerminatedAt() == null || !aDealerEO.getNewCarsActivitiesTerminatedAt().before(aCurrentDate);
	}

	private boolean resolveDealerIsCommercialCarActive(BCcDealerEO aDealerEO, Date aCurrentDate) {
		if (!aDealerEO.isCommercialCarsActivities()) {
			return false;
		}

		return aDealerEO.getCommercialCarsActivitiesTerminatedAt() == null || !aDealerEO.getCommercialCarsActivitiesTerminatedAt().before(
				aCurrentDate);
	}

	private boolean resolveIsDealerActive(BCcDealerEO aDealerEO, Date aCurrentDate) {

		if (aDealerEO.getSalesArea() == null || aDealerEO.getUsedBusinessType() == null) {
			return false;
		}

		boolean isActive = false;
		if (BCnDealerBusinessType.NEW_CARS.equals(aDealerEO.getUsedBusinessType())) {
			isActive = resolveDealerIsNewCarActive(aDealerEO, aCurrentDate);
		}
		else if (BCnDealerBusinessType.COMMERCIAL_CARS.equals(aDealerEO.getUsedBusinessType())) {
			isActive = resolveDealerIsCommercialCarActive(aDealerEO, aCurrentDate);
		}

		return isActive;
	}

}
