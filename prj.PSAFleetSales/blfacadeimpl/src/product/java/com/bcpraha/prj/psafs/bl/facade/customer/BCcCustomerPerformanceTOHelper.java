package com.bcpraha.prj.psafs.bl.facade.customer;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.to.car.BCiCarBonusApplicationExternalCarItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.customer.BCiCustomerPerformanceItemOTO;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonTOHelper;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdCustomerKeyValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerKeyValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.report.BCiCustomerPerformanceReportDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.report.BCigdCustomerPerformanceReportDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.performance.BCiCustomerPerformanceBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.performance.BCiCustomerPerformanceChartValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.performance.BCiCustomerSalesTargetDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.performance.BCiCustomerSalesTargetItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.performance.BCigdCustomerPerformanceBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.performance.BCigdCustomerPerformanceChartValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.performance.BCigdCustomerPerformanceOverviewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.performance.BCigdCustomerSalesTargetDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.performance.BCigdCustomerSalesTargetItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.performance.BCnCustomerPerformaceRelevantDataType;
import com.bcpraha.prj.psafs.bl.facade.to.customer.performance.BCnCustomerPerformanceCustomerType;
import com.bcpraha.prj.psafs.bl.facade.to.customer.performance.BCnCustomerPerformanceOverviewType;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerSalesTargetEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractTypeEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;

/**
 * <p>
 * Title: {@link BCcCustomerPerformanceTOHelper}
 * </p>
 * <p>
 * Description: Customer performance TO helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @version $Rev$
 * @date 15. 11. 2016 15:54:43
 */
@Service
public class BCcCustomerPerformanceTOHelper extends BCcCommonTOHelper {

	@Autowired
	private BCcCustomerTOHelper customerTOHelper;

	/**
	 * Fills {@link BCiCustomerPerformanceBrowseViewOTO}
	 *
	 * @param aCustomerPerformanceBrowseViewOTO TO to fill
	 * @param aCustomerPerformanceItemList item list
	 * @param aCustomerPerformanceItemCount item count
	 * @param aCurrentQuarter current quarter
	 * @param aCurrentYear current year
	 * @param aCustomerPerformanceListExportPermissionLevel the permission
	 * @param aCarBonusApplicationListViewingPermissionLevel the permission
	 * @return Filled TO
	 */
	public BCigdCustomerPerformanceBrowseViewOTO fillCustomerPerformanceBrowseViewOTO(
			BCigdCustomerPerformanceBrowseViewOTO aCustomerPerformanceBrowseViewOTO,
			List<BCiCustomerPerformanceItemOTO> aCustomerPerformanceItemList,
			Long aCustomerPerformanceItemCount, Integer aCurrentQuarter,
			Integer aCurrentYear,
			BCnPermissionLevel aCustomerPerformanceListExportPermissionLevel,
			BCnPermissionLevel aCarBonusApplicationListViewingPermissionLevel) {

		fillBaseDataList(aCustomerPerformanceBrowseViewOTO, aCustomerPerformanceItemList, aCustomerPerformanceItemCount);

		aCustomerPerformanceBrowseViewOTO.setCurrentQuarter(aCurrentQuarter);
		aCustomerPerformanceBrowseViewOTO.setCurrentYear(aCurrentYear);
		aCustomerPerformanceBrowseViewOTO.setCustomerPerformanceListExportPermissionLevel(aCustomerPerformanceListExportPermissionLevel);
		aCustomerPerformanceBrowseViewOTO.setViewCarBonusApplicationListPermissionLevel(aCarBonusApplicationListViewingPermissionLevel);

		return aCustomerPerformanceBrowseViewOTO;

	}

	/**
	 * Fills {@link BCiCustomerSalesTargetItemOTO}
	 *
	 * @param aCustomerSalesTargetItemOTO TO to fill
	 * @param aPreviousCustomerSalesTargetEO customer sales target
	 * @param aSelectedCustomerSalesTargetEO customer sales target
	 * @param aSelectedSalesTarget current sales target
	 * @param aPreviousYearActual previous year actual
	 * @param aSelectedYearActual current year actual
	 * @param aMonth month
	 * @param aMonthName month name
	 * @return Filled TO
	 */
	public BCigdCustomerSalesTargetItemOTO fillCustomerSalesTargetItemOTO(
			BCigdCustomerSalesTargetItemOTO aCustomerSalesTargetItemOTO,
			BCcCustomerSalesTargetEO aPreviousCustomerSalesTargetEO,
			BCcCustomerSalesTargetEO aSelectedCustomerSalesTargetEO,
			Integer aSelectedSalesTarget,
			Integer aPreviousYearActual,
			Integer aSelectedYearActual,
			Integer aMonth,
			String aMonthName) {

		Integer previousYearTarget = null;
		if (aPreviousCustomerSalesTargetEO != null) {
			previousYearTarget = aPreviousCustomerSalesTargetEO.getSalesTarget();
		}

		BCcDataId customerSalesTargetId = null;
		Long changeTimestamp = null;
		if (aSelectedCustomerSalesTargetEO != null) {
			customerSalesTargetId = aSelectedCustomerSalesTargetEO.getCustomerSalesTargetId();
			changeTimestamp = aSelectedCustomerSalesTargetEO.getChangeTimestamp();
		}

		aCustomerSalesTargetItemOTO.setIsTotal(false);
		aCustomerSalesTargetItemOTO.setSelectedYearTarget(aSelectedSalesTarget);
		aCustomerSalesTargetItemOTO.setPreviousYearTarget(previousYearTarget);
		aCustomerSalesTargetItemOTO.setCustomerSalesTargetId(customerSalesTargetId);
		aCustomerSalesTargetItemOTO.setChangeTimestamp(changeTimestamp);
		aCustomerSalesTargetItemOTO.setPreviousYearActual(aPreviousYearActual);
		aCustomerSalesTargetItemOTO.setSelectedYearActual(aSelectedYearActual);
		aCustomerSalesTargetItemOTO.setMonth(aMonth);
		aCustomerSalesTargetItemOTO.setMonthName(aMonthName);

		return aCustomerSalesTargetItemOTO;

	}

	/**
	 * Fills total {@link BCiCustomerSalesTargetItemOTO}
	 *
	 * @param aCustomerSalesTargetItemOTO TO to fill
	 * @param aSelectedYearTarget selectedYearTarget
	 * @param aPreviousYearTarget previousYearTarget
	 * @param aPreviousYearActual selected year actual
	 * @param aSelectedYearActual selected year actual
	 * @return Filled TO
	 */
	public BCigdCustomerSalesTargetItemOTO fillCustomerSalesTargetTotalItemOTO(
			BCigdCustomerSalesTargetItemOTO aCustomerSalesTargetItemOTO,
			Integer aSelectedYearTarget,
			Integer aPreviousYearTarget,
			Integer aPreviousYearActual,
			Integer aSelectedYearActual) {

		aCustomerSalesTargetItemOTO.setIsTotal(true);
		aCustomerSalesTargetItemOTO.setSelectedYearTarget(aSelectedYearTarget);
		aCustomerSalesTargetItemOTO.setPreviousYearTarget(aPreviousYearTarget);
		aCustomerSalesTargetItemOTO.setCustomerSalesTargetId(null);
		aCustomerSalesTargetItemOTO.setChangeTimestamp(null);
		aCustomerSalesTargetItemOTO.setPreviousYearActual(aPreviousYearActual);
		aCustomerSalesTargetItemOTO.setSelectedYearActual(aSelectedYearActual);
		aCustomerSalesTargetItemOTO.setMonth(null);
		aCustomerSalesTargetItemOTO.setMonthName(null);

		return aCustomerSalesTargetItemOTO;
	}

	/**
	 * Fills {@link BCiCustomerSalesTargetDetailOTO}
	 *
	 * @param aCustomerSalesTargetDetailOTO TO to fill
	 * @param aCustomerEO customer EO
	 * @param aPreviousYear previous year
	 * @param aSelectedYear selected year
	 * @param aSalesTargetList sales target list
	 * @param aCustomerSalesTargetModificationPermissionLevel permission
	 * @return Filled TO
	 */
	public BCigdCustomerSalesTargetDetailOTO fillCustomerSalesTargetDetailOTO(
			BCigdCustomerSalesTargetDetailOTO aCustomerSalesTargetDetailOTO,
			BCcCustomerEO aCustomerEO,
			Integer aPreviousYear,
			Integer aSelectedYear,
			List<BCiCustomerSalesTargetItemOTO> aSalesTargetList,
			BCnPermissionLevel aCustomerSalesTargetModificationPermissionLevel) {

		String streetAndNumber = BCsCommonUtils.resolveStreetAndNumber(aCustomerEO.getStreet(), aCustomerEO.getStreetNumber());
		String zipAndCity = BCsCommonUtils.resolveZipAndCity(aCustomerEO.getZip(), aCustomerEO.getCity());

		aCustomerSalesTargetDetailOTO.setCustomerId(aCustomerEO.getCustomerId());
		aCustomerSalesTargetDetailOTO.setBusinessCustomerNumber(aCustomerEO.getBusinessCustomerNumber());
		aCustomerSalesTargetDetailOTO.setCustomerName(aCustomerEO.getCustomerName());
		aCustomerSalesTargetDetailOTO.setStreetAndNumber(streetAndNumber);
		aCustomerSalesTargetDetailOTO.setZipAndCity(zipAndCity);
		aCustomerSalesTargetDetailOTO.setPhone(aCustomerEO.getPhone());
		aCustomerSalesTargetDetailOTO.setPreviousYear(aPreviousYear);
		aCustomerSalesTargetDetailOTO.setSelectedYear(aSelectedYear);
		aCustomerSalesTargetDetailOTO.setSalesTargetList(aSalesTargetList);

		aCustomerSalesTargetDetailOTO.setCustomerSalesTargetModificationPermissionLevel(aCustomerSalesTargetModificationPermissionLevel);

		return aCustomerSalesTargetDetailOTO;
	}

	/**
	 * Fills {@link BCigdCustomerPerformanceChartValueOTO}
	 *
	 * @param aCustomerPerformanceChartValueOTO TO to fill
	 * @param aTarget target
	 * @param aActualFromTarget actual from target
	 * @param aActualTotal actual total
	 * @param aLabel label
	 * @return Filled TO
	 */
	public BCigdCustomerPerformanceChartValueOTO fillCustomerPerformanceChartValueOTO(
			BCigdCustomerPerformanceChartValueOTO aCustomerPerformanceChartValueOTO,
			Integer aTarget,
			Integer aActualFromTarget,
			Integer aActualTotal,
			String aLabel) {

		aCustomerPerformanceChartValueOTO.setTarget(aTarget);
		aCustomerPerformanceChartValueOTO.setActual(aActualTotal);
		aCustomerPerformanceChartValueOTO.setLabel(aLabel);

		return aCustomerPerformanceChartValueOTO;
	}

	/**
	 * Fills {@link BCigdCustomerPerformanceOverviewOTO}
	 *
	 * @param aCustomerPerformanceOverviewOTO TO to fill
	 * @param aCustomerPerformanceRelevantDataType customer performance relevant data type
	 * @param aCustomerPerformanceCustomerType customer performance customer type
	 * @param aCustomerPerformanceOverviewType overview type
	 * @param aUserEO user
	 * @param aCustomerEO customer
	 * @param aCustomerContractTypeEO customer contract type
	 * @param aChartValueList chart value list
	 * @param aQuarterChartValueList chart value list
	 * @param aYearChartValueList chart value list
	 * @return Filled TO
	 */
	public BCigdCustomerPerformanceOverviewOTO fillCustomerPerformanceOverviewOTO(
			BCigdCustomerPerformanceOverviewOTO aCustomerPerformanceOverviewOTO,
			BCnCustomerPerformaceRelevantDataType aCustomerPerformanceRelevantDataType,
			BCnCustomerPerformanceCustomerType aCustomerPerformanceCustomerType,
			BCnCustomerPerformanceOverviewType aCustomerPerformanceOverviewType,
			BCcUserEO aUserEO,
			BCcCustomerEO aCustomerEO,
			BCcCustomerContractTypeEO aCustomerContractTypeEO,
			List<BCiCustomerPerformanceChartValueOTO> aChartValueList,
			List<BCiCustomerPerformanceChartValueOTO> aQuarterChartValueList,
			List<BCiCustomerPerformanceChartValueOTO> aYearChartValueList) {

		BCiKeyValueOTO<BCcDataId, String> selectedSalesAreaResponsibleKamUser = createUserOTO(aUserEO);
		BCiCustomerKeyValueOTO selectedCustomer = aCustomerEO == null ? null : customerTOHelper.fillCustomerKeyValueOTO(
				new BCcgdCustomerKeyValueOTO(),
				aCustomerEO);
		BCiKeyValueOTO<BCcDataId, String> selectedCustomerContractType = createLibraryItemOTO(aCustomerContractTypeEO);

		aCustomerPerformanceOverviewOTO.setCustomerPerformanceRelevantDataType(aCustomerPerformanceRelevantDataType);
		aCustomerPerformanceOverviewOTO.setCustomerPerformanceCustomerType(aCustomerPerformanceCustomerType);
		aCustomerPerformanceOverviewOTO.setCustomerPerformanceOverviewType(aCustomerPerformanceOverviewType);
		aCustomerPerformanceOverviewOTO.setSelectedSalesAreaResponsibleKamUser(selectedSalesAreaResponsibleKamUser);
		aCustomerPerformanceOverviewOTO.setSelectedCustomer(selectedCustomer);
		aCustomerPerformanceOverviewOTO.setSelectedCustomerContractType(selectedCustomerContractType);

		aCustomerPerformanceOverviewOTO.setChartValueList(aChartValueList);
		aCustomerPerformanceOverviewOTO.setQuarterChartValueList(aQuarterChartValueList);
		aCustomerPerformanceOverviewOTO.setYearChartValueList(aYearChartValueList);

		return aCustomerPerformanceOverviewOTO;
	}

	/**
	 * Fills {@link BCiCustomerPerformanceReportDataOTO}
	 *
	 * @param aCustomerPerformanceReportDataOTO customer performance report data
	 * @param aMandant mandant
	 * @param aReportYear report year
	 * @param aCustomerPerformanceList customer performance list
	 * @param aCurrentQuarter current quarter
	 * @param aCurrentYear current year
	 * @param aCarBonusApplicationList car bonus application list
	 * @return filled TO
	 */
	public BCigdCustomerPerformanceReportDataOTO fillCustomerPerformanceReportData(
			BCigdCustomerPerformanceReportDataOTO aCustomerPerformanceReportDataOTO,
			BCnMandant aMandant,
			Integer aReportYear,
			List<BCiCustomerPerformanceItemOTO> aCustomerPerformanceList,
			Integer aCurrentQuarter,
			Integer aCurrentYear,
			List<BCiCarBonusApplicationExternalCarItemOTO> aCarBonusApplicationList) {

		aCustomerPerformanceReportDataOTO.setReportYear(aReportYear);
		aCustomerPerformanceReportDataOTO.setMandant(aMandant);

		aCustomerPerformanceReportDataOTO.setCustomerPerformanceList(aCustomerPerformanceList);
		aCustomerPerformanceReportDataOTO.setCurrentQuarter(aCurrentQuarter);
		aCustomerPerformanceReportDataOTO.setCurrentYear(aCurrentYear);
		aCustomerPerformanceReportDataOTO.setCarBonusApplicationExternalCarList(aCarBonusApplicationList);

		return aCustomerPerformanceReportDataOTO;
	}

}
