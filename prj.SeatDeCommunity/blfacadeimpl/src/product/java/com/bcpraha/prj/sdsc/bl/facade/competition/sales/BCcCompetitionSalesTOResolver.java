package com.bcpraha.prj.sdsc.bl.facade.competition.sales;

import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdsc.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.BCiCompetitionProviders;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.BCiSalesCompetitionProvider;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.common.BCiSaleRegistrationStatus;
import com.bcpraha.prj.sdsc.bl.facade.common.BCcCommonTOResolver;
import com.bcpraha.prj.sdsc.bl.facade.to.competition.sales.report.BCcgdInvalidSaleRegistrationReportDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.competition.sales.report.BCcgdInvalidSaleRegistrationReportItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.competition.sales.report.BCiInvalidSaleRegistrationReportDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.competition.sales.report.BCiInvalidSaleRegistrationReportItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.competition.sales.report.BCigdInvalidSaleRegistrationReportItemOTO;
import com.bcpraha.prj.sdsc.dal.dao.competition.BCiCompetitionDAO;
import com.bcpraha.prj.sdsc.dal.dao.sale.BCiSaleRegistrationDAO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.BCcSalesCompetitionEO;
import com.bcpraha.prj.sdsc.dal.eo.sale.BCcSaleRegistrationEO;

/**
 * <p>
 * Title: {@link BCcCompetitionSalesTOResolver}
 * </p>
 * <p>
 * Description: Competition Sales TO Resolver.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author sergio.kriz
 * @date 2/7/2019 11:30 AM
 */

@Service
public class BCcCompetitionSalesTOResolver extends BCcCommonTOResolver implements BCiCompetitionSalesTOResolver {

	@Autowired
	private BCiCompetitionProviders competitionProviders;

	@Autowired
	private BCcCompetitionSalesTOHelper competitionSalesTOHelper;

	@Override
	public BCiInvalidSaleRegistrationReportDataOTO resolveInvalidSaleRegistrationReportData(BCcDataId aCompetitionId) {

		BCiCompetitionDAO competitionDAO = getDaoManager().getCompetitionDAO();
		BCiSaleRegistrationDAO saleRegistrationDAO = getDaoManager().getSaleRegistrationDAO();

		BCcSalesCompetitionEO salesCompetitionEO = competitionDAO.getCompetition(BCcSalesCompetitionEO.class, aCompetitionId, LockMode.NONE);
		BCiSalesCompetitionProvider provider = competitionProviders.getProvider(salesCompetitionEO.getCompetitionId());

		Date registrationStartDate = salesCompetitionEO.getSaleRegistrationStartDate();
		Date registrationEndDate = salesCompetitionEO.getSaleRegistrationEndDate();
		Date sellingStartDate = salesCompetitionEO.getSellingStartDate();
		Date sellingEndDate = salesCompetitionEO.getSellingEndDate();

		Integer saleRegistrationTotalCount = BCsCommonUtils.coalesce(saleRegistrationDAO.getSaleRegistrationCount(
				salesCompetitionEO.getDepartmentId(),
				null,
				null,
				registrationStartDate,
				registrationEndDate,
				sellingStartDate,
				sellingEndDate,
				true,
				null,
				null,
				null,
				null,
				null,
				null), 0L).intValue();

		Integer invalidSaleRegistrationCount = BCsCommonUtils.coalesce(saleRegistrationDAO.getSaleRegistrationCount(
				salesCompetitionEO.getDepartmentId(),
				null,
				aCompetitionId,
				registrationStartDate,
				registrationEndDate,
				sellingStartDate,
				sellingEndDate,
				true,
				null,
				null,
				null,
				null,
				null,
				null), 0L).intValue();

		Integer validSaleRegistrationCount = saleRegistrationTotalCount - invalidSaleRegistrationCount;

		Integer salesmanCount = BCsCommonUtils.coalesce(saleRegistrationDAO.getSaleRegistrationSalesmanCount(
				salesCompetitionEO.getDepartmentId(),
				aCompetitionId,
				null,
				registrationStartDate,
				registrationEndDate,
				sellingStartDate,
				sellingEndDate, true), 0L).intValue();

		List<BCcSaleRegistrationEO> saleRegistrationList = saleRegistrationDAO.getSaleRegistrationList(
				salesCompetitionEO.getDepartmentId(),
				null,
				aCompetitionId,
				null,
				null,
				null,
				registrationStartDate,
				registrationEndDate,
				sellingStartDate,
				sellingEndDate,
				true,
				null,
				null, null);

		List<BCiInvalidSaleRegistrationReportItemOTO> invalidSaleRegistrationReportItemList = saleRegistrationList
				.stream()
				.map(saleRegistrationEO -> {
					BCiSaleRegistrationStatus saleRegistrationStatus = provider.resolveSaleRegistrationStatus(saleRegistrationEO.getSaleRegistrationId());

					BCigdInvalidSaleRegistrationReportItemOTO invalidSaleRegistrationReportItemOTO = competitionSalesTOHelper.fillInvalidSaleRegistrationReportItemOTO(
							new BCcgdInvalidSaleRegistrationReportItemOTO(),
							saleRegistrationEO,
							saleRegistrationStatus.getStatus());

					return invalidSaleRegistrationReportItemOTO;
				})
				.collect(Collectors.toList());

		BCiInvalidSaleRegistrationReportDataOTO invalidSaleRegistrationReportDataOTO = competitionSalesTOHelper.fillInvalidSaleRegistrationReportDataOTO(
				new BCcgdInvalidSaleRegistrationReportDataOTO(),
				salesCompetitionEO.getCompetitionName(),
				saleRegistrationTotalCount,
				validSaleRegistrationCount,
				invalidSaleRegistrationCount,
				salesmanCount,
				invalidSaleRegistrationReportItemList);

		return invalidSaleRegistrationReportDataOTO;
	}
}
