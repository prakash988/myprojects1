package com.bcpraha.prj.sdsc.bl.facade.prize;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.datatype.BCsCalendarUtils;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.prj.sdsc.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnPrizeState;
import com.bcpraha.prj.sdsc.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.sdsc.bl.core.system.BCiSystemCoreService;
import com.bcpraha.prj.sdsc.bl.facade.common.BCcCommonTOResolver;
import com.bcpraha.prj.sdsc.bl.facade.system.BCcSystemTOHelper;
import com.bcpraha.prj.sdsc.bl.facade.system.BCiSystemTOResolver;
import com.bcpraha.prj.sdsc.bl.facade.to.prize.report.BCcgdProfitTaxationReportDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.prize.report.BCcgdProfitTaxationReportItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.prize.report.BCiProfitTaxationReportDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.prize.report.BCiProfitTaxationReportItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.system.BCcgdSystemNotificationOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.system.BCiSystemNotificationOTO;
import com.bcpraha.prj.sdsc.dal.dao.BCiDaoManager;
import com.bcpraha.prj.sdsc.dal.dao.prize.BCiPrizeDAO;
import com.bcpraha.prj.sdsc.dal.dao.salesman.BCiSalesmanDAO;
import com.bcpraha.prj.sdsc.dal.eo.prize.BCcPrizeDefinitionEO;
import com.bcpraha.prj.sdsc.dal.eo.prize.BCcPrizeEO;
import com.bcpraha.prj.sdsc.dal.eo.salesman.BCcSalesmanEO;

/**
 * <p>
 * Title: {@link BCcPrizeTOResolver}
 * </p>
 * <p>
 * Description: Prize TO Resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 5/15/2019 2:22 PM
 */
@Service
public class BCcPrizeTOResolver extends BCcCommonTOResolver implements BCiPrizeTOResolver {

	@Autowired
	private BCcPrizeTOHelper prizeTOHelper;

	@Autowired
	private BCiSystemTOResolver systemTOResolver;

	@Autowired
	private BCcSystemTOHelper systemTOHelper;

	@Autowired
	private BCiSystemCoreService systemCoreService;

	@Override
	public BCiProfitTaxationReportDataOTO resolveProfitTaxationReportData(
			BCiSessionUser aSessionUser,
			BCcDataId aSalesmanId,
			Integer aYear) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSalesmanDAO salesmanDAO = daoManager.getSalesmanDAO();
		BCiPrizeDAO prizeDAO = daoManager.getPrizeDAO();

		BigDecimal totalPrice = BigDecimal.ZERO;
		List<BCiProfitTaxationReportItemOTO> reportItemList = new ArrayList<>();

		Calendar calendar = BCsCalendarUtils.getCalendarInstance(aSessionUser.getCurrentTimeZone(), aSessionUser.getCurrentLocale());
		calendar.set(aYear, Calendar.JANUARY, 1);
		Date startDate = BCsDateTimeUtils.getStartOfMonth(calendar);

		calendar.set(Calendar.MONTH, Calendar.DECEMBER);
		Date endDate = BCsDateTimeUtils.getEndOfMonth(calendar);

		Set<BCcDataId> salesmanIdSet = systemCoreService.resolveGroupedSalesmanIdSet(aSessionUser.getCurrentDepartmentId(), aSalesmanId);

		List<BCcPrizeEO> prizeList = prizeDAO.getPrizeList(
				aSessionUser.getCurrentDepartmentId(),
				salesmanIdSet,
				null,
				BCnPrizeState.ACCEPTED,
				null,
				startDate,
				endDate);
		prizeList = prizeList.stream().sorted(Comparator.comparing(BCcPrizeEO::getPrizeAvailableAt)).collect(Collectors.toList());

		for (BCcPrizeEO prizeEO : prizeList) {

			BCcPrizeDefinitionEO prizeDefinitionEO = prizeEO.getPrizeDefinition();

			Integer prizeCount = prizeEO.getPrizeCount();
			BigDecimal price = BCsCommonUtils.multiplyBigDecimals(
					prizeDefinitionEO.getPrice(),
					BigDecimal.valueOf(prizeCount.longValue()),
					2,
					false);

			totalPrice = totalPrice.add(price);

			Date prizeAvailableAt = prizeEO.getPrizeAvailableAt();
			BCiProfitTaxationReportItemOTO profitTaxationReportItemOTO = prizeTOHelper.fillProfitTaxationReportItemOTO(
					new BCcgdProfitTaxationReportItemOTO(),
					prizeDefinitionEO,
					prizeCount,
					price,
					prizeAvailableAt);
			reportItemList.add(profitTaxationReportItemOTO);

		}

		BCcSalesmanEO salesmanEO = salesmanDAO.getSalesman(aSalesmanId, LockMode.NONE);
		BCiProfitTaxationReportDataOTO profitTaxationReportDataOTO = prizeTOHelper.fillProfitTaxationReportDataOTO(
				new BCcgdProfitTaxationReportDataOTO(),
				salesmanEO,
				aYear,
				reportItemList,
				totalPrice);

		return profitTaxationReportDataOTO;
	}

	@Override
	public void appendPrizeNotification(BCiSessionUser aSessionUser, List<BCiSystemNotificationOTO> aSystemNotificationList) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSalesmanDAO salesmanDAO = daoManager.getSalesmanDAO();
		BCiPrizeDAO prizeDAO = daoManager.getPrizeDAO();

		BCcDataId salesmanId = aSessionUser.getCurrentSalesmanId();

		if (salesmanId == null) {
			return;
		}

		BCcSalesmanEO salesmanEO = salesmanDAO.getSalesman(salesmanId, LockMode.NONE);
		Long prizeCount = prizeDAO.getPrizeCount(aSessionUser.getCurrentDepartmentId(), salesmanEO.getSalesmanId(), null, BCnPrizeState.NEW);

		if (prizeCount < 1) {
			return;
		}

		BCiSystemNotificationOTO systemNotificationOTO = prizeTOHelper.fillSystemNotificationOTO(
				new BCcgdSystemNotificationOTO(),
				salesmanEO);
		aSystemNotificationList.add(systemNotificationOTO);
	}
}

