package com.bcpraha.prj.psafs.bl.facade.car;

import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.BCcgdKeyValueOTO;
import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.datatype.BCcDayMonthYear;
import com.bcpraha.common.util.datatype.BCcMonthYear;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.prj.psafs.bl.common.BCxInvalidDataException;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeState;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeType;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonTOResolver;
import com.bcpraha.prj.psafs.bl.facade.to.car.BCcgdCarBonusApplicationReportDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.car.BCcgdRetailCarOverviewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.car.BCcgdRetailCarPeriodStatisticOTO;
import com.bcpraha.prj.psafs.bl.facade.to.car.BCiCarBonusApplicationReportDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.car.BCiRetailCarOverviewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.car.BCiRetailCarPeriodStatisticOTO;
import com.bcpraha.prj.psafs.bl.facade.to.car.BCigdCarBonusApplicationReportDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.car.BCnRetailCarOverviewType;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.car.BCiCarDAO;
import com.bcpraha.prj.psafs.dal.dao.dealer.BCiDealerDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarBonusApplicationEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelAttributeEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarLineEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCiExternalCarModelAttributeEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcRegionEO;

/**
 * <p>
 * Title: {@link BCcCarTOResolver}
 * </p>
 * <p>
 * Description: Car TO resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 730 $
 * @date 28.2.2014 14:45:42
 */
@Service
public class BCcCarTOResolver extends BCcCommonTOResolver implements BCiCarTOResolver {

	private static final String[] PEUGEOT_CUSTOMER_CONTRACT_USAGE_TYPES = new String[] {
			"7", "G"
	};
	private static final String[] CITROEN_CUSTOMER_CONTRACT_USAGE_TYPES = new String[] {
			"8", "G"
	};
	private static final String[] DS_CUSTOMER_CONTRACT_USAGE_TYPES = new String[] {
			"8", "G"
	};

	private static final BCnCarModelAttributeState[] AVAILABLE_CAR_MODEL_ATTRIBUTE_STATES = new BCnCarModelAttributeState[] {
			BCnCarModelAttributeState.OPEN,
			BCnCarModelAttributeState.DEPRECATED
	};

	@Autowired
	private BCcCarTOHelper carTOHelper;

	@Override
	public BCiRetailCarOverviewOTO getRetailCarOverview(
			BCiSessionUser aSessionUser,
			BCnRetailCarOverviewType aOverviewType,
			BCcDataId aMandantId,
			BCcDataId aRegionId,
			BCcDataId aDealerId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiDealerDAO dealerDAO = daoManager.getDealerDAO();
		BCiCarDAO carDAO = daoManager.getCarDAO();

		final BCcDataId mandantId = aMandantId == null ? aSessionUser.getCurrentMandantId() : aMandantId;
		BCcMandantEO mandantEO = systemDAO.getMandant(mandantId);
		final BCnMandant mandant = mandantEO.getMandant();
		final BCcDealerEO dealerEO;
		final BCcRegionEO regionEO;

		BCiCarStatisticPeriods carStatisticPeriods = getCarStatisticPeriods(aSessionUser, mandantId);

		Integer currentYear = carStatisticPeriods.getCurrentYear();
		Integer currentMonth = carStatisticPeriods.getCurrentMonth();

		if (BCnRetailCarOverviewType.DEALER.equals(aOverviewType)) {
			if (aDealerId == null) {
				throw new BCxInvalidDataException("The dealer identifier is required!");
			}
			if (aRegionId != null) {
				throw new BCxInvalidDataException("The region identifier has to be null!");
			}

			dealerEO = dealerDAO.getDealer(aDealerId, LockMode.NONE);
			regionEO = null;

			if (!BCsObjectUtils.objectsEqual(dealerEO.getMandantId(), mandantId)) {
				throw new IllegalArgumentException("The selected dealer [" + aDealerId + "] is not connected to the mandant [" + mandantId + "]!");
			}
		}
		else if (BCnRetailCarOverviewType.REGION.equals(aOverviewType)) {
			if (aDealerId != null) {
				throw new BCxInvalidDataException("The dealer identifier has to be null!");
			}
			if (aRegionId == null) {
				throw new BCxInvalidDataException("The region identifier is required!");
			}

			dealerEO = null;
			regionEO = systemDAO.getRegion(aRegionId);
		}
		else if (BCnRetailCarOverviewType.MANDANT.equals(aOverviewType)) {
			if (aDealerId != null) {
				throw new BCxInvalidDataException("The dealer identifier has to be null!");
			}
			if (aRegionId != null) {
				throw new BCxInvalidDataException("The region identifier has to be null!");
			}

			dealerEO = null;
			regionEO = null;
		}
		else {
			throw new IllegalArgumentException("Unknown retail car overview type [" + aOverviewType + "]!");
		}

		final String[] customerContractUsageTypes;
		if (BCnMandant.PEUGEOT.equals(mandant)) {
			customerContractUsageTypes = PEUGEOT_CUSTOMER_CONTRACT_USAGE_TYPES;
		}
		else if (BCnMandant.CITROEN.equals(mandant)) {
			customerContractUsageTypes = CITROEN_CUSTOMER_CONTRACT_USAGE_TYPES;
		}
		else if (BCnMandant.DS.equals(mandant)) {
			customerContractUsageTypes = DS_CUSTOMER_CONTRACT_USAGE_TYPES;
		}
		else {
			throw new IllegalArgumentException("Unknwon mandant [" + mandant + "]!");
		}

		Date startSalesContractDate = resolveStartDate(aSessionUser, currentYear, null);
		Date endSalesContractDate = resolveEndDate(aSessionUser, currentYear, null);

		Integer currentYearSalesTarget;
		if (BCnRetailCarOverviewType.DEALER.equals(aOverviewType)) {
			currentYearSalesTarget = null;
		}
		else {
			currentYearSalesTarget = systemDAO.resolveRegionSalesTargetCount(mandantId, aRegionId, currentYear, null);
		}

		Integer currentYearCarRetails = carDAO.resolveRetailCarCount(
				mandantId,
				aRegionId,
				aDealerId,
				startSalesContractDate,
				endSalesContractDate,
				customerContractUsageTypes);

		startSalesContractDate = resolveStartDate(aSessionUser, currentYear, currentMonth);
		endSalesContractDate = resolveEndDate(aSessionUser, currentYear, currentMonth);

		Integer currentMonthSalesTarget;
		if (BCnRetailCarOverviewType.DEALER.equals(aOverviewType)) {
			currentMonthSalesTarget = null;
		}
		else {
			currentMonthSalesTarget = systemDAO.resolveRegionSalesTargetCount(mandantId, aRegionId, currentYear, currentMonth);
		}

		Integer currentMonthCarRetails = carDAO.resolveRetailCarCount(
				mandantId,
				aRegionId,
				aDealerId,
				startSalesContractDate,
				endSalesContractDate,
				customerContractUsageTypes);

		Date importDataReferenceDate = carDAO.resolveExternalCarExportDate(mandantId);

		BCiRetailCarPeriodStatisticOTO currentYearStatisticOTO = carTOHelper.fillRetailCarPeriodStatisticOTO(
				new BCcgdRetailCarPeriodStatisticOTO(),
				currentYearSalesTarget,
				currentYearCarRetails);
		BCiRetailCarPeriodStatisticOTO currentMonthStatisticOTO = carTOHelper.fillRetailCarPeriodStatisticOTO(
				new BCcgdRetailCarPeriodStatisticOTO(),
				currentMonthSalesTarget,
				currentMonthCarRetails);

		BCiRetailCarOverviewOTO retailCarOverviewOTO = carTOHelper.fillRetailCarOverviewOTO(
				new BCcgdRetailCarOverviewOTO(),
				aOverviewType,
				dealerEO,
				regionEO,
				mandantId,
				currentYear,
				currentMonth,
				currentYearStatisticOTO,
				currentMonthStatisticOTO,
				importDataReferenceDate);

		return retailCarOverviewOTO;
	}

	/**
	 * Resolves start date for the given year and month
	 *
	 * @param aSessionUser Session user
	 * @param aYear Year
	 * @param aMonth Month or <code>null</code>
	 * @return start date of the year or year and month
	 */
	private Date resolveStartDate(BCiSessionUser aSessionUser, Integer aYear, Integer aMonth) {

		BCcMonthYear monthYear = new BCcMonthYear();
		monthYear.setYear(aYear);
		monthYear.setMonth(aMonth);

		Date startDate = BCsDateTimeUtils.convertMonthYearToDate(monthYear, aSessionUser.getCurrentTimeZone(), aSessionUser.getCurrentLocale());
		startDate = BCsDateTimeUtils.resolveStartOfMonth(startDate, aSessionUser.getCurrentTimeZone(), aSessionUser.getCurrentLocale());

		return startDate;
	}

	/**
	 * Resolves end date for the given year and month
	 *
	 * @param aSessionUser Session user
	 * @param aYear Year
	 * @param aMonth Month or <code>null</code>
	 * @return end date of the year or year and month
	 */
	private Date resolveEndDate(BCiSessionUser aSessionUser, Integer aYear, Integer aMonth) {

		BCcMonthYear monthYear = new BCcMonthYear();
		monthYear.setYear(aYear);
		monthYear.setMonth(aMonth == null ? 12 : aMonth);

		Date endDate = BCsDateTimeUtils.convertMonthYearToDate(monthYear, aSessionUser.getCurrentTimeZone(), aSessionUser.getCurrentLocale());
		endDate = BCsDateTimeUtils.resolveEndOfMonth(endDate, aSessionUser.getCurrentTimeZone(), aSessionUser.getCurrentLocale());

		return endDate;
	}

	@Override
	public BCiCarStatisticPeriods getCarStatisticPeriods(BCiSessionUser aSessionUser, BCcDataId aMandantId) {

		Date referenceDate = BCsDateTimeUtils.createCurrentDate();

		BCcDayMonthYear dayMonthYear = BCsDateTimeUtils.createDayMonthYearOfDate(
				referenceDate,
				aSessionUser.getCurrentTimeZone(),
				aSessionUser.getCurrentLocale());

		Integer currentYear = dayMonthYear.getYear();
		Integer currentMonth = dayMonthYear.getMonth();

		Integer nextYear = currentYear;
		int nextMonth = currentMonth + 1;
		if (nextMonth == 13) {
			nextMonth = 1;
			nextYear = nextYear + 1;
		}

		Integer previousYear = currentYear;
		int previousMonth = currentMonth - 1;
		if (previousMonth == 0) {
			previousMonth = 12;
			previousYear = previousYear - 1;
		}

		return new BCcCarStatisticPeriods(previousYear, previousMonth, currentYear, currentMonth, nextYear, nextMonth);
	}

	@Override
	public BCiCarBonusApplicationReportDataOTO resolveCarBonusApplicationReportData(
			BCiSessionUser aSessionUser,
			BCcDataId aCarBonusApplicationId) {

		BCiCarDAO carDAO = getDaoManager().getCarDAO();

		BCcCarBonusApplicationEO carBonusApplicationEO = carDAO.getCarBonusApplication(aCarBonusApplicationId, LockMode.NONE);

		BCigdCarBonusApplicationReportDataOTO carBonusApplicationReportDataOTO = carTOHelper.fillCarBonusApplicationReportDataOTO(
				new BCcgdCarBonusApplicationReportDataOTO(),
				carBonusApplicationEO);
		return carBonusApplicationReportDataOTO;
	}

	@Override
	public BCiCarModelAttributeData resolveCarModelAttributeData(
			BCcDataId aCarLineId,
			BCcCarModelAttributeEO aCarModelAttributeEO) {

		BCcCarModelEO carModelEO = aCarModelAttributeEO.getCarModel();

		BCiExternalCarModelAttributeEO externalCarModelAttributeEO = null;
		if (!BCnCarModelAttributeType.MODEL_YEAR.equals(aCarModelAttributeEO.getAttributeType())) {
			externalCarModelAttributeEO = resolveExternalCarModelAttribute(
					carModelEO.getMandantId(),
					aCarLineId,
					aCarModelAttributeEO.getAttributeType(),
					aCarModelAttributeEO.getValue());
		}

		return new BCcCarModelAttributeData(aCarModelAttributeEO.getAttributeType(), aCarModelAttributeEO, externalCarModelAttributeEO);

	}

	@Override
	public BCiExternalCarModelAttributeEO resolveExternalCarModelAttribute(
			BCcDataId aMandantId,
			BCcDataId aCarLineId,
			BCnCarModelAttributeType aCarModelAttributeType,
			String aAttributeCode) {

		if (aCarModelAttributeType == null || aAttributeCode == null) {
			throw new IllegalArgumentException("Attribute type and atribute code can not be null!");
		}

		BCiCarDAO carDAO = getDaoManager().getCarDAO();
		BCiExternalCarModelAttributeEO externalCarModelAttribute;

		switch (aCarModelAttributeType) {

		case CAR_LINE:
			externalCarModelAttribute = carDAO.findExternalCarLine(aMandantId, aAttributeCode);
			break;
		case BODY:
			externalCarModelAttribute = carDAO.findExternalCarBody(aCarLineId, aAttributeCode);
			break;
		case COUNTRY:
			externalCarModelAttribute = carDAO.findExternalCarCountry(aCarLineId, aAttributeCode);
			break;
		case CUSTOMER_SEGMENT:
			externalCarModelAttribute = carDAO.findExternalCarCustomerSegment(aCarLineId, aAttributeCode);
			break;
		case DESIGN:
			externalCarModelAttribute = carDAO.findExternalCarDesign(aCarLineId, aAttributeCode);
			break;
		case ENGINE:
			externalCarModelAttribute = carDAO.findExternalCarEngine(aCarLineId, aAttributeCode);
			break;
		case FUEL:
			externalCarModelAttribute = carDAO.findExternalCarFuel(aMandantId, aAttributeCode);
			break;
		case GEAR_BOX:
			externalCarModelAttribute = carDAO.findExternalCarGearBox(aCarLineId, aAttributeCode);
			break;
		case UTILIZATION:
			externalCarModelAttribute = carDAO.findExternalCarUtilization(aMandantId, aAttributeCode);
			break;
		default:
			throw new IllegalArgumentException("Unsupported car model attribute type [" + aCarModelAttributeType + "]");
		}

		return externalCarModelAttribute;
	}

	@Override
	public List<BCiKeyValueOTO<BCcDataId, String>> getAvailableCarLineList(BCcDataId aMandantId, String aSearchPattern) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCarDAO carDAO = daoManager.getCarDAO();

		List<BCcExternalCarLineEO> externalCarLineList = carDAO.getExternalCarLineList(
				aMandantId,
				null,
				null,
				AVAILABLE_CAR_MODEL_ATTRIBUTE_STATES,
				aSearchPattern);

		List<BCiKeyValueOTO<BCcDataId, String>> keyValueList = externalCarLineList.stream()
				.map(e -> carTOHelper.fillCarLineAttributeKeyValueOTO(new BCcgdKeyValueOTO<>(), e))
				.collect(Collectors.toList());

		return keyValueList;
	}

	@Override
	public List<BCiKeyValueOTO<String, String>> getAvailableCarModelAttributeValueList(
			BCcDataId aMandantId, BCnCarModelAttributeType aCarModelAttributeType, BCcDataId aCarLineId, String aSearchPattern) {

		List<? extends BCiExternalCarModelAttributeEO> externalCarModelAttributeList = resolveExternalCarModelAttributeList(
				aMandantId,
				aCarModelAttributeType,
				aCarLineId,
				AVAILABLE_CAR_MODEL_ATTRIBUTE_STATES,
				aSearchPattern);

		List<BCiKeyValueOTO<String, String>> keyValueList = externalCarModelAttributeList.stream()
				.map(e -> carTOHelper.fillCarModelAttributeKeyValueOTO(new BCcgdKeyValueOTO<>(), e))
				.collect(Collectors.toList());

		return keyValueList;
	}

	private List<? extends BCiExternalCarModelAttributeEO> resolveExternalCarModelAttributeList(
			BCcDataId aMandantId,
			BCnCarModelAttributeType aCarModelAttributeType,
			BCcDataId aCarLineId,
			BCnCarModelAttributeState[] aCarModelAttributeStates,
			String aSearchPattern) {

		BCiCarDAO carDAO = getDaoManager().getCarDAO();

		List<? extends BCiExternalCarModelAttributeEO> externalCarModelAttributeList;
		switch (aCarModelAttributeType) {

		case CAR_LINE:
			externalCarModelAttributeList = carDAO.getExternalCarLineList(aMandantId, null, null, aCarModelAttributeStates, aSearchPattern);
			break;
		case BODY:
			externalCarModelAttributeList = carDAO.getExternalCarBodyList(
					aMandantId,
					aCarLineId,
					null,
					null,
					aCarModelAttributeStates,
					aSearchPattern);
			break;
		case COUNTRY:
			externalCarModelAttributeList = carDAO.getExternalCarCountryList(
					aMandantId,
					aCarLineId,
					null,
					null,
					aCarModelAttributeStates,
					aSearchPattern);
			break;
		case CUSTOMER_SEGMENT:
			externalCarModelAttributeList = carDAO.getExternalCarCustomerSegmentList(
					aMandantId,
					aCarLineId,
					null,
					null,
					aCarModelAttributeStates,
					aSearchPattern);
			break;
		case DESIGN:
			externalCarModelAttributeList = carDAO.getExternalCarDesignList(
					aMandantId,
					aCarLineId,
					null,
					null,
					aCarModelAttributeStates,
					aSearchPattern);
			break;
		case ENGINE:
			externalCarModelAttributeList = carDAO.getExternalCarEngineList(
					aMandantId,
					aCarLineId,
					null,
					null,
					aCarModelAttributeStates,
					aSearchPattern);
			break;
		case FUEL:
			externalCarModelAttributeList = carDAO.getExternalCarFuelList(
					aMandantId,
					null,
					null,
					aCarModelAttributeStates,
					aSearchPattern);
			break;
		case GEAR_BOX:
			externalCarModelAttributeList = carDAO.getExternalCarGearBoxList(
					aMandantId,
					aCarLineId,
					null,
					null,
					aCarModelAttributeStates,
					aSearchPattern);
			break;
		case UTILIZATION:
			externalCarModelAttributeList = carDAO.getExternalCarUtilizationList(
					aMandantId,
					null,
					null,
					aCarModelAttributeStates,
					aSearchPattern);
			break;
		default:
			throw new IllegalArgumentException("Unsupported car model attribute type [" + aCarModelAttributeType + "]");
		}

		return externalCarModelAttributeList;
	}

	private static final class BCcCarModelAttributeData implements BCiCarModelAttributeData {

		private final BCnCarModelAttributeType attributeType;
		private final BCcCarModelAttributeEO attributeEO;
		private final BCiExternalCarModelAttributeEO externalAttributeEO;

		private BCcCarModelAttributeData(
				BCnCarModelAttributeType aAttributeType,
				BCcCarModelAttributeEO aAttributeEO, BCiExternalCarModelAttributeEO aExternalAttributeEO) {

			attributeType = aAttributeType;
			attributeEO = aAttributeEO;
			externalAttributeEO = aExternalAttributeEO;
		}

		@Override
		public BCnCarModelAttributeType getAttributeType() {
			return attributeType;
		}

		@Override
		public BCcCarModelAttributeEO getAttribute() {
			return attributeEO;
		}

		@Override
		public BCiExternalCarModelAttributeEO getExternalAttribute() {
			return externalAttributeEO;
		}
	}

	private static class BCcCarStatisticPeriods implements BCiCarStatisticPeriods {

		private final Integer previousYear;
		private final Integer previousMonth;
		private final Integer currentYear;
		private final Integer currentMonth;
		private final Integer nextYear;
		private final Integer nextMonth;

		/**
		 * Constructs {@link BCcCarStatisticPeriods}
		 *
		 * @param aPreviousYear previous year
		 * @param aPreviousMonth previous month
		 * @param aCurrentYear current year
		 * @param aCurrentMonth current year
		 * @param aNextYear next year
		 * @param aNextMonth next month
		 */
		BCcCarStatisticPeriods(
				Integer aPreviousYear,
				Integer aPreviousMonth,
				Integer aCurrentYear,
				Integer aCurrentMonth,
				Integer aNextYear,
				Integer aNextMonth) {
			super();
			previousYear = aPreviousYear;
			previousMonth = aPreviousMonth;
			currentYear = aCurrentYear;
			currentMonth = aCurrentMonth;
			nextYear = aNextYear;
			nextMonth = aNextMonth;
		}

		@Override
		public Integer getPreviousYear() {
			return previousYear;
		}

		@Override
		public Integer getPreviousMonth() {
			return previousMonth;
		}

		@Override
		public Integer getCurrentYear() {
			return currentYear;
		}

		@Override
		public Integer getCurrentMonth() {
			return currentMonth;
		}

		@Override
		public Integer getNextYear() {
			return nextYear;
		}

		@Override
		public Integer getNextMonth() {
			return nextMonth;
		}

	}

}
