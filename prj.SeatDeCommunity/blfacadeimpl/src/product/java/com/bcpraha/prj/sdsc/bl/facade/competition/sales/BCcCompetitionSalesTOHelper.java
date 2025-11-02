package com.bcpraha.prj.sdsc.bl.facade.competition.sales;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import org.springframework.stereotype.Service;

import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdsc.bl.common.to.competition.sales.BCiCompetitionSaleRegistrationItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.sales.BCcCommonSalesTOHelper;
import com.bcpraha.prj.sdsc.bl.facade.to.competition.sales.BCiCompetitionSaleRegistrationBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.competition.sales.BCigdCompetitionSaleRegistrationBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.competition.sales.report.BCiInvalidSaleRegistrationReportDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.competition.sales.report.BCiInvalidSaleRegistrationReportItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.competition.sales.report.BCigdInvalidSaleRegistrationReportDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.competition.sales.report.BCigdInvalidSaleRegistrationReportItemOTO;
import com.bcpraha.prj.sdsc.dal.eo.competition.BCcCompetitionEO;
import com.bcpraha.prj.sdsc.dal.eo.sale.BCcSaleRegistrationEO;

/**
 * <p>
 * Title: {@link BCcCompetitionSalesTOHelper}
 * </p>
 * <p>
 * Description: Common TO helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 09.01.2019 13:38
 */
@Service
public class BCcCompetitionSalesTOHelper extends BCcCommonSalesTOHelper {

	/**
	 * Fills {@link BCiCompetitionSaleRegistrationBrowseViewOTO}
	 *
	 * @param aSaleRegistrationBrowseViewOTO TO to fill
	 * @param aItemList item list
	 * @param aCount count
	 * @param aCompetitionEO the competition EO
	 * @param aCompetitionSaleRegistrationListExportPermissionLevel permission level
	 * @param aSaleRegistrationStatisticsViewingPermissionLevel permission level
	 * @param aUserAccountGroupExistenceNotificationViewingPermissionLevel permission level
	 * @return Filled TO
	 */
	public BCigdCompetitionSaleRegistrationBrowseViewOTO fillCompetitionSaleRegistrationBrowseViewOTO(
			BCigdCompetitionSaleRegistrationBrowseViewOTO aSaleRegistrationBrowseViewOTO,
			List<BCiCompetitionSaleRegistrationItemOTO> aItemList,
			Long aCount,
			BCcCompetitionEO aCompetitionEO,
			BCnPermissionLevel aCompetitionSaleRegistrationListExportPermissionLevel,
			BCnPermissionLevel aSaleRegistrationStatisticsViewingPermissionLevel,
			BCnPermissionLevel aUserAccountGroupExistenceNotificationViewingPermissionLevel) {

		fillBaseDataList(aSaleRegistrationBrowseViewOTO, aItemList, aCount);

		aSaleRegistrationBrowseViewOTO.setCompetitionId(aCompetitionEO.getCompetitionId());

		aSaleRegistrationBrowseViewOTO.setCompetitionSaleRegistrationListExportPermissionLevel(
				aCompetitionSaleRegistrationListExportPermissionLevel);
		aSaleRegistrationBrowseViewOTO.setSaleRegistrationStatisticsViewingPermissionLevel(
				aSaleRegistrationStatisticsViewingPermissionLevel);
		aSaleRegistrationBrowseViewOTO.setUerAccountGroupExistenceNotificationViewingPermissionLevel(
				aUserAccountGroupExistenceNotificationViewingPermissionLevel);

		return aSaleRegistrationBrowseViewOTO;
	}

	/**
	 * Fills {@link BCiInvalidSaleRegistrationReportDataOTO }
	 *
	 * @param aInvalidSaleRegistrationReportDataOTO structure to be filled.
	 * @param aCompetitionName competition name.
	 * @param aSaleRegistrationTotalCount sale registration total count.
	 * @param aValidSaleRegistrationCount valid sale registration count.
	 * @param aInvalidSaleRegistrationCount invalid sale registration count.
	 * @param aSalesmanCount salesman count.
	 * @param aReportItemList report item list
	 * @return filled TO.
	 */
	public BCigdInvalidSaleRegistrationReportDataOTO fillInvalidSaleRegistrationReportDataOTO(
			BCigdInvalidSaleRegistrationReportDataOTO aInvalidSaleRegistrationReportDataOTO,
			String aCompetitionName,
			Integer aSaleRegistrationTotalCount,
			Integer aValidSaleRegistrationCount,
			Integer aInvalidSaleRegistrationCount,
			Integer aSalesmanCount,
			List<BCiInvalidSaleRegistrationReportItemOTO> aReportItemList) {

		aInvalidSaleRegistrationReportDataOTO.setCompetitionName(aCompetitionName);
		aInvalidSaleRegistrationReportDataOTO.setSaleRegistrationTotalCount(aSaleRegistrationTotalCount);
		aInvalidSaleRegistrationReportDataOTO.setInvalidSaleRegistrationCount(aInvalidSaleRegistrationCount);
		aInvalidSaleRegistrationReportDataOTO.setValidSaleRegistrationCount(aValidSaleRegistrationCount);
		aInvalidSaleRegistrationReportDataOTO.setSalesmanCount(aSalesmanCount);
		aInvalidSaleRegistrationReportDataOTO.setReportItemList(aReportItemList);

		return aInvalidSaleRegistrationReportDataOTO;
	}

	/**
	 * Fills {@link BCiInvalidSaleRegistrationReportItemOTO}
	 *
	 * @param aInvalidSaleRegistrationReportItemOTO TO to fill
	 * @param aSaleRegistrationEO sale registration EO
	 * @param aInvalidRegistrationReasons invalid registration reasons
	 * @return Filled TO
	 */
	public BCigdInvalidSaleRegistrationReportItemOTO fillInvalidSaleRegistrationReportItemOTO(
			BCigdInvalidSaleRegistrationReportItemOTO aInvalidSaleRegistrationReportItemOTO,
			BCcSaleRegistrationEO aSaleRegistrationEO,
			String[] aInvalidRegistrationReasons) {

		List<String> invalidRegistrationReasonList = aInvalidRegistrationReasons == null || aInvalidRegistrationReasons.length == 0
				? Collections.emptyList()
				: Arrays.asList(aInvalidRegistrationReasons);

		aInvalidSaleRegistrationReportItemOTO.setFirstName(aSaleRegistrationEO.getCustomerName1());
		aInvalidSaleRegistrationReportItemOTO.setLastName(aSaleRegistrationEO.getCustomerName2());
		aInvalidSaleRegistrationReportItemOTO.setDealerNumber(
				aSaleRegistrationEO.getSaleDealer() != null ? aSaleRegistrationEO.getSaleDealer().getDealerNumber() : null);
		aInvalidSaleRegistrationReportItemOTO.setCommissionNumber(aSaleRegistrationEO.getCommissionNumber());
		aInvalidSaleRegistrationReportItemOTO.setCommissionYear(aSaleRegistrationEO.getCommissionYear());
		aInvalidSaleRegistrationReportItemOTO.setRegistrationDate(aSaleRegistrationEO.getRegistrationDate());
		aInvalidSaleRegistrationReportItemOTO.setCustomerCategoryCode(aSaleRegistrationEO.getCustomerCategoryCode());
		aInvalidSaleRegistrationReportItemOTO.setVin(aSaleRegistrationEO.getVin());
		aInvalidSaleRegistrationReportItemOTO.setCarModelCode(aSaleRegistrationEO.getCarModelCode());
		aInvalidSaleRegistrationReportItemOTO.setCarModelName(aSaleRegistrationEO.getCarModelName());
		aInvalidSaleRegistrationReportItemOTO.setCarLineCode(aSaleRegistrationEO.getCarLineCode());
		aInvalidSaleRegistrationReportItemOTO.setCarModelEquipment(aSaleRegistrationEO.getCarModelEquipment());
		aInvalidSaleRegistrationReportItemOTO.setSellingDate(aSaleRegistrationEO.getSellingDate());
		aInvalidSaleRegistrationReportItemOTO.setCatalogUpe(aSaleRegistrationEO.getCatalogUpe());
		aInvalidSaleRegistrationReportItemOTO.setInvoiceUpe(aSaleRegistrationEO.getInvoiceUpe());
		aInvalidSaleRegistrationReportItemOTO.setInvalidRegistrationReasonList(invalidRegistrationReasonList);

		return aInvalidSaleRegistrationReportItemOTO;
	}
}
