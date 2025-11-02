package com.bcpraha.prj.sdsc.bl.core.sales;

import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.function.Consumer;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.spring.orm.concurrency.BCiTransactionalConcurrencyMediator;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.datatype.BCsCalendarUtils;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.exception.BCxDataNotFoundException;
import com.bcpraha.prj.sdsc.bl.common.BCxFatalException;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnCompetitionGroupType;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnCompetitionType;
import com.bcpraha.prj.sdsc.bl.common.sale.BCnCarType;
import com.bcpraha.prj.sdsc.bl.common.sale.BCnSaleRegistrationState;
import com.bcpraha.prj.sdsc.bl.common.system.BCnDepartment;
import com.bcpraha.prj.sdsc.bl.core.common.BCcCommonCoreService;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.BCiCompetitionProviders;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.common.BCsCompetitionProviderUtils;
import com.bcpraha.prj.sdsc.bl.core.extsys.dwh.BCiExternalDwhProvider;
import com.bcpraha.prj.sdsc.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.sdsc.dal.dao.BCiDaoManager;
import com.bcpraha.prj.sdsc.dal.dao.common.BCsCommonDaoConsts;
import com.bcpraha.prj.sdsc.dal.dao.competition.BCiCompetitionDAO;
import com.bcpraha.prj.sdsc.dal.dao.dealer.BCiDealerDAO;
import com.bcpraha.prj.sdsc.dal.dao.sale.BCiSaleRegistrationDAO;
import com.bcpraha.prj.sdsc.dal.dao.salesman.BCiSalesmanDAO;
import com.bcpraha.prj.sdsc.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.sdsc.dal.eo.competition.BCcCompetitionEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.BCcSalesCompetitionEO;
import com.bcpraha.prj.sdsc.dal.eo.dealer.BCcDealerEO;
import com.bcpraha.prj.sdsc.dal.eo.sale.BCcExternalGsCarEO;
import com.bcpraha.prj.sdsc.dal.eo.sale.BCcSaleRegistrationEO;
import com.bcpraha.prj.sdsc.dal.eo.salesman.BCcSalesmanEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcExternalDwhUserEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcUserAccountGroupEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcUserEO;

/**
 * <p>
 * Title: {@link BCcSaleRegistrationCoreService}
 * </p>
 * <p>
 * Description: Sales core service
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 23.01.2019 14:16
 */
@Service
public class BCcSaleRegistrationCoreService extends BCcCommonCoreService implements BCiSaleRegistrationCoreService {

	@Autowired
	private BCiCompetitionProviders competitionProviders;

	@Autowired
	private BCiExternalDwhProvider externalDwhProvider;

	@Override
	public void updateAllSaleRegistrations(
			BCiSessionUser aSessionUser,
			BCnDepartment aDepartment,
			boolean aOnlyIncompleteSaleRegistrations,
			Boolean aUpdatedCarDataExist,
			Collection<BCcDataId> aSalesmanIdCollection) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSaleRegistrationDAO saleRegistrationDAO = daoManager.getSaleRegistrationDAO();

		Date currentDate = BCsDateTimeUtils.createCurrentDate();
		BCcSaleRegistrationScope saleRegistrationScope = getTransactionalConcurrencyMediator().execute(
				() -> resolveSaleRegistrationScope(aSessionUser, aDepartment, currentDate),
				BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND,
				"Resolves sales registration dates.");

		if (saleRegistrationScope.getSaleRegistrationStartDate() == null || saleRegistrationScope.getSaleRegistrationEndDate() == null) {
			throw new BCxFatalException("The sale registration dates are not specified!");
		}

		int recordCount = 100;
		BCcDataId lastSaleRegistrationId = null;

		HashSet<BCcDataId> extraUpdatedSaleRegistrationIdSet = new HashSet<>();

		boolean finished = false;
		while (!finished) {

			final BCcDataId finalLastSaleRegistrationId = lastSaleRegistrationId;
			List<BCcDataId> saleRegistrationIdList = getTransactionalConcurrencyMediator().execute(
					() -> saleRegistrationDAO.getSaleRegistrationIdList(
							saleRegistrationScope.getDepartmentId(),
							saleRegistrationScope.getSaleRegistrationStartDate(),
							saleRegistrationScope.getSaleRegistrationEndDate(),
							saleRegistrationScope.getSellingStartDate(),
							saleRegistrationScope.getSellingEndDate(),
							true,
							aOnlyIncompleteSaleRegistrations,
							aUpdatedCarDataExist,
							aSalesmanIdCollection,
							finalLastSaleRegistrationId,
							null,
							recordCount),
					BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND,
					"Loads the sales registration id list.");

			for (BCcDataId saleRegistrationId : saleRegistrationIdList) {

				if (extraUpdatedSaleRegistrationIdSet.contains(saleRegistrationId)) {
					continue;
				}

				getTransactionalConcurrencyMediator().execute(
						() -> {

							BCcSaleRegistrationEO salesRegistrationEO;
							try {
								salesRegistrationEO = saleRegistrationDAO.getSalesRegistration(
										saleRegistrationId,
										LockMode.PESSIMISTIC_WRITE);
							}
							catch (BCxDataNotFoundException exception) {
								getLog().warn("Sale registration can not be found [" + saleRegistrationId + "] - SKIPPED!");
								return;
							}

							updateSaleRegistration(
									aSessionUser,
									salesRegistrationEO.getSaleRegistrationId(),
									true,
									extraUpdatedSaleRegistrationIdSet);
						},
						BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND,
						"The sale registration [" + saleRegistrationId + "] update!"
				);
			}

			finished = saleRegistrationIdList.isEmpty();
			if (!finished) {
				lastSaleRegistrationId = saleRegistrationIdList.get(saleRegistrationIdList.size() - 1);
			}
		}
	}

	@Override
	public void updateSaleRegistration(
			BCiSessionUser aSessionUser,
			BCcDataId aSaleRegistrationId,
			boolean aForceEvaluation) {

		updateSaleRegistration(aSessionUser, aSaleRegistrationId, aForceEvaluation, null);
	}

	private void updateSaleRegistration(
			BCiSessionUser aSessionUser,
			BCcDataId aSaleRegistrationId,
			boolean aForceEvaluation,
			Set<BCcDataId> aExtraUpdatedSaleRegistrationIdSet) {

		BCiSaleRegistrationDAO saleRegistrationDAO = getDaoManager().getSaleRegistrationDAO();
		// the record should be locked in parent scope
		BCcSaleRegistrationEO salesRegistrationEO = saleRegistrationDAO.getSalesRegistration(aSaleRegistrationId, LockMode.NONE);

		if (salesRegistrationEO.isUpdateEnabled()) {
			updateSaleRegistrationData(salesRegistrationEO);
			updateSaleRegistrationState(aSessionUser, salesRegistrationEO, (saleRegistrationId) -> {
				if (aExtraUpdatedSaleRegistrationIdSet != null) {
					aExtraUpdatedSaleRegistrationIdSet.add(saleRegistrationId);
				}
				competitionProviders.evaluateSaleRegistration(saleRegistrationId, aForceEvaluation, aForceEvaluation);
			});
		}
		competitionProviders.evaluateSaleRegistration(salesRegistrationEO.getSaleRegistrationId(), aForceEvaluation, aForceEvaluation);
	}

	private void updateSaleRegistrationData(BCcSaleRegistrationEO aSaleRegistrationEO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSaleRegistrationDAO saleRegistrationDAO = daoManager.getSaleRegistrationDAO();
		BCiDealerDAO dealerDAO = daoManager.getDealerDAO();

		BCcExternalGsCarEO externalCarEO = saleRegistrationDAO.findExternalGsCar(
				aSaleRegistrationEO.getCommissionNumber(),
				aSaleRegistrationEO.getCommissionYear());

		if (externalCarEO == null) {
			/* Simulate empty external car */
			externalCarEO = new BCcExternalGsCarEO();
		}

		aSaleRegistrationEO.setVin(externalCarEO.getVin());
		aSaleRegistrationEO.setCarBrand(externalCarEO.getCarBrand());
		BCnCarType externalCarType = resolveExternalCarType(externalCarEO.getUsedCar());
		aSaleRegistrationEO.setCarType(externalCarType);
		aSaleRegistrationEO.setCarLineName(externalCarEO.getCarLineName());
		aSaleRegistrationEO.setCarModelCode(externalCarEO.getCarModelCode());
		aSaleRegistrationEO.setCarModelName(externalCarEO.getCarModelName());
		aSaleRegistrationEO.setCarModelEquipment(externalCarEO.getCarModelEquipment());
		aSaleRegistrationEO.setCarFuelType(externalCarEO.getCarFuelType());
		aSaleRegistrationEO.setCarPrCodes(externalCarEO.getCarPrCodes());
		aSaleRegistrationEO.setCarActionCodes(externalCarEO.getCarActionCodes());
		aSaleRegistrationEO.setCarDeliveredDirectly(externalCarEO.getCarDeliveredDirectly());
		aSaleRegistrationEO.setCustomerCategoryCode(externalCarEO.getCustomerCategoryCode());
		aSaleRegistrationEO.setWholesaleContractNumber(externalCarEO.getWholesaleContractNumber());
		aSaleRegistrationEO.setCustomerName1(externalCarEO.getCustomerName1());
		aSaleRegistrationEO.setCustomerName2(externalCarEO.getCustomerName2());
		aSaleRegistrationEO.setSellingDate(externalCarEO.getSellingDate());
		aSaleRegistrationEO.setCustomerSaleReportingDate(externalCarEO.getCustomerSaleReportingDate());
		aSaleRegistrationEO.setSaleReportingDate(externalCarEO.getSaleReportingDate());
		aSaleRegistrationEO.setFirstRegistrationDate(externalCarEO.getFirstRegistrationDate());
		aSaleRegistrationEO.setCatalogUpe(externalCarEO.getCatalogUpe());
		aSaleRegistrationEO.setInvoiceUpe(externalCarEO.getInvoiceUpe());
		aSaleRegistrationEO.setSalesmanNumber(externalCarEO.getSalesmanNumber());
		aSaleRegistrationEO.setExternalCarChangedAt(externalCarEO.getChangedAt());

		BCcDealerEO saleDealerEO = aSaleRegistrationEO.getSaleDealer();
		if (externalCarEO.getDealerNumber() == null) {
			if (saleDealerEO != null) {
				aSaleRegistrationEO.setSaleDealer(null);
			}
		}
		else {
			if ((saleDealerEO == null) || (!BCsObjectUtils.objectsEqual(saleDealerEO.getDealerNumber(), externalCarEO.getDealerNumber()))) {

				BCcDealerEO dealerEO = dealerDAO.findDealer(externalCarEO.getDealerNumber());
				if (dealerEO == null) {
					dealerEO = new BCcDealerEO();
					dealerEO.setDealerNumber(externalCarEO.getDealerNumber());
					dealerEO = dealerDAO.insertDealer(dealerEO);

					dealerDAO.flush();
					externalDwhProvider.importDealerData(dealerEO.getDealerId(), null);
				}
				aSaleRegistrationEO.setSaleDealer(dealerEO);
			}
		}
	}

	private void updateSaleRegistrationState(
			BCiSessionUser aSessionUser,
			BCcSaleRegistrationEO aSaleRegistrationEO,
			Consumer<BCcDataId> aUpdatedSaleRegistrationIdConsumer) {

		if (BCnSaleRegistrationState.DELETED.equals(aSaleRegistrationEO.getRegistrationState())) {
			return;
		}

		BCiSaleRegistrationDAO saleRegistrationDAO = getDaoManager().getSaleRegistrationDAO();

		BCcExternalGsCarEO externalCarEO = saleRegistrationDAO.findExternalGsCar(
				aSaleRegistrationEO.getCommissionNumber(),
				aSaleRegistrationEO.getCommissionYear());

		boolean isRegistrationValid = validateExistingSaleRegistration(
				aSessionUser,
				aSaleRegistrationEO.getDepartmentId(),
				aSaleRegistrationEO.getSalesman(),
				externalCarEO);
		if (isRegistrationValid && BCnSaleRegistrationState.INVALID.equals(aSaleRegistrationEO.getRegistrationState())) {

			List<BCcSaleRegistrationEO> conflictingValidSaleRegistrationList = saleRegistrationDAO.getSaleRegistrationList(
					aSaleRegistrationEO.getDepartmentId(),
					null,
					null,
					null,
					aSaleRegistrationEO.getCommissionNumber(),
					aSaleRegistrationEO.getCommissionYear(),
					null,
					null,
					null,
					null,
					null,
					BCnSaleRegistrationState.VALID,
					null,
					null);

			boolean shouldChangeToValid = true;
			if (!conflictingValidSaleRegistrationList.isEmpty()) {
				Integer nextInvalidSaleRegistrationIndex = null;
				Set<BCcDataId> groupedSalesmanIdSet = resolveGroupedSalesmanIdSet(
						aSaleRegistrationEO.getDepartmentId(),
						aSaleRegistrationEO.getSalesman(),
						true);

				for (BCcSaleRegistrationEO conflictingValidSaleRegistrationEO : conflictingValidSaleRegistrationList) {

					if (nextInvalidSaleRegistrationIndex == null) {
						nextInvalidSaleRegistrationIndex = resolveNextInvalidSaleRegistrationIndex(
								aSaleRegistrationEO.getDepartmentId(),
								aSaleRegistrationEO.getCommissionNumber(),
								aSaleRegistrationEO.getCommissionYear());
					}

					if (!conflictingValidSaleRegistrationEO.isUpdateEnabled()) {
						throw new IllegalStateException(
								"The registration must be updated but the update is disabled. There is new valid valid registration for this commission number/year ["
										+ aSaleRegistrationEO.getCommissionNumber() + "/" + aSaleRegistrationEO.getCommissionYear() + "]");
					}

					updateSaleRegistrationData(conflictingValidSaleRegistrationEO);
					boolean isConflictingRegistrationStillValid = validateExistingSaleRegistration(
							aSessionUser,
							conflictingValidSaleRegistrationEO.getDepartmentId(),
							conflictingValidSaleRegistrationEO.getSalesman(),
							externalCarEO);

					if (isConflictingRegistrationStillValid) {
						if (externalCarEO == null || externalCarEO.getSalesmanNumber() == null || groupedSalesmanIdSet.contains(
								conflictingValidSaleRegistrationEO.getSalesmanId())) {
							// they're both valid because the salesman number changed to null, making them both valid. Or the registration was created by the same user
							// in that case, the one that was originally should remain valid
							shouldChangeToValid = false;
							continue;
						}

						throw new IllegalStateException("Two registrations with the same combination of commissionNumber and commissionYear are valid ["
								+ aSaleRegistrationEO.getCommissionNumber() + "/" + aSaleRegistrationEO.getCommissionYear() + "]");
					}

					conflictingValidSaleRegistrationEO.setRegistrationIndex(nextInvalidSaleRegistrationIndex++);
					conflictingValidSaleRegistrationEO.setRegistrationState(BCnSaleRegistrationState.INVALID);
					conflictingValidSaleRegistrationEO.setRegistrationStateChangedAt(BCsDateTimeUtils.createCurrentDate());

					aUpdatedSaleRegistrationIdConsumer.accept(conflictingValidSaleRegistrationEO.getSaleRegistrationId());

				}
			}

			if (shouldChangeToValid) {
				saleRegistrationDAO.flush();

				aSaleRegistrationEO.setRegistrationIndex(0);
				aSaleRegistrationEO.setRegistrationState(BCnSaleRegistrationState.VALID);
				aSaleRegistrationEO.setRegistrationStateChangedAt(BCsDateTimeUtils.createCurrentDate());
			}
		}
		else if (!isRegistrationValid && BCnSaleRegistrationState.VALID.equals(aSaleRegistrationEO.getRegistrationState())) {
			int saleRegistrationIndex = resolveNextInvalidSaleRegistrationIndex(
					aSaleRegistrationEO.getDepartmentId(),
					aSaleRegistrationEO.getCommissionNumber(),
					aSaleRegistrationEO.getCommissionYear());

			aSaleRegistrationEO.setRegistrationIndex(saleRegistrationIndex);
			aSaleRegistrationEO.setRegistrationState(BCnSaleRegistrationState.INVALID);
			aSaleRegistrationEO.setRegistrationStateChangedAt(BCsDateTimeUtils.createCurrentDate());
		}
	}

	private int resolveNextInvalidSaleRegistrationIndex(
			BCcDataId aDepartmentId,
			String aCommissionNumber,
			Integer aCommissionYear) {
		BCiSaleRegistrationDAO saleRegistrationDAO = getDaoManager().getSaleRegistrationDAO();

		List<BCcSaleRegistrationEO> saleRegistrationList = saleRegistrationDAO.getSaleRegistrationList(
				aDepartmentId,
				null,
				null,
				null,
				aCommissionNumber,
				aCommissionYear,
				null,
				null,
				null,
				null,
				null,
				BCnSaleRegistrationState.INVALID,
				null,
				null);

		int highestIndex = saleRegistrationList.stream()
				.mapToInt(BCcSaleRegistrationEO::getRegistrationIndex)
				.max()
				.orElse(0);

		return highestIndex + 1;
	}

	/**
	 * Resolves external car type
	 *
	 * @param aExternalUsedCar External used car flag
	 * @return external car type
	 */
	private BCnCarType resolveExternalCarType(Boolean aExternalUsedCar) {
		if (Boolean.TRUE.equals(aExternalUsedCar)) {
			return BCnCarType.USED_CAR;
		}
		else if (Boolean.FALSE.equals(aExternalUsedCar)) {
			return BCnCarType.NEW_CAR;
		}
		else {
			return null;
		}
	}

	private BCcSaleRegistrationScope resolveSaleRegistrationScope(
			BCiSessionUser aSessionUser,
			BCnDepartment aDepartment,
			Date aSaleRegistrationReferenceDate) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCompetitionDAO competitionDAO = daoManager.getCompetitionDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcDataId departmentId = aDepartment != null ? systemDAO.getDepartment(aDepartment).getDepartmentId() : null;

		Date saleRegistrationStartDate = null;
		Date saleRegistrationEndDate = null;
		Date sellingStartDate = null;
		Date sellingEndDate = null;

		List<BCcCompetitionEO> competitionList = competitionDAO.getCompetitionList(
				departmentId,
				null,
				aSaleRegistrationReferenceDate,
				aSaleRegistrationReferenceDate,
				null,
				null,
				null,
				null,
				null,
				BCnCompetitionGroupType.SALESMAN_COMPETITION,
				null,
				null,
				null);

		for (BCcCompetitionEO competitionEO : competitionList) {
			BCnCompetitionType competitionType = competitionEO.getCompetitionType();
			if (BCnCompetitionType.SALESMAN_TIP.equals(competitionType)) {
				continue;
			}

			BCcSalesCompetitionEO salesCompetitionEO = competitionDAO.getCompetition(
					BCcSalesCompetitionEO.class,
					competitionEO.getCompetitionId(),
					LockMode.NONE);

			saleRegistrationStartDate = resolveMinimalStartDate(saleRegistrationStartDate, salesCompetitionEO.getSaleRegistrationStartDate());
			saleRegistrationEndDate = resolveMaximalEndDate(saleRegistrationEndDate, salesCompetitionEO.getSaleRegistrationEndDate());
			sellingStartDate = resolveMinimalStartDate(sellingStartDate, salesCompetitionEO.getSellingStartDate());
			sellingEndDate = resolveMaximalEndDate(sellingEndDate, salesCompetitionEO.getSellingEndDate());
		}

		if (saleRegistrationStartDate == null && saleRegistrationEndDate == null) {
			Calendar calendar = BCsCalendarUtils.getCalendarInstance(aSessionUser.getCurrentTimeZone(), aSessionUser.getCurrentLocale());
			calendar.add(Calendar.MONTH, -3);

			saleRegistrationStartDate = calendar.getTime();
			saleRegistrationEndDate = BCsDateTimeUtils.createCurrentDate();
		}

		BCcSaleRegistrationScope saleRegistrationScope = new BCcSaleRegistrationScope(
				departmentId,
				saleRegistrationStartDate,
				saleRegistrationEndDate,
				sellingStartDate,
				sellingEndDate);

		return saleRegistrationScope;
	}

	private Date resolveMinimalStartDate(Date aStartDate, Date aCompetitionStartDate) {
		if (aStartDate == null) {
			return aCompetitionStartDate;
		}
		else if (aStartDate.after(aCompetitionStartDate)) {
			return aCompetitionStartDate;
		}
		else {
			return aStartDate;
		}
	}

	private Date resolveMaximalEndDate(Date aEndDate, Date aCompetitionEndDate) {
		if (aEndDate == null) {
			return aCompetitionEndDate;
		}
		else if (aEndDate.before(aCompetitionEndDate)) {
			return aCompetitionEndDate;
		}
		else {
			return aEndDate;
		}

	}

	private boolean validateExistingSaleRegistration(
			BCiSessionUser aSessionUser,
			BCcDataId aDepartmentId,
			BCcSalesmanEO aSalesmanEO,
			BCcExternalGsCarEO aExternalGsCarEO) {

		boolean isValid = validateSaleRegistration(aSessionUser, aDepartmentId, aSalesmanEO, aExternalGsCarEO, (a) -> {
		});

		if (isValid) {
			return true;
		}

		BCiDaoManager daoManager = getDaoManager();
		BCiSalesmanDAO salesmanDAO = daoManager.getSalesmanDAO();

		Set<BCcDataId> salesmanIdSet = resolveGroupedSalesmanIdSet(aDepartmentId, aSalesmanEO, true);
		isValid = salesmanIdSet.stream()
				.filter(e -> !BCsObjectUtils.objectsEqual(aSalesmanEO.getSalesmanId(), e))
				.anyMatch(e -> {
					BCcSalesmanEO salesmanEO = salesmanDAO.getSalesman(e, LockMode.NONE);
					return validateSaleRegistration(aSessionUser, aDepartmentId, salesmanEO, aExternalGsCarEO, (a) -> {
					});
				});

		return isValid;
	}

	private boolean validateSaleRegistration(
			BCiSessionUser aSessionUser,
			BCcDataId aDepartmentId,
			BCcSalesmanEO aSalesmanEO,
			BCcExternalGsCarEO aExternalGsCarEO,
			Consumer<BCnSaleRegistrationValidationRuleType> aInvalidRuleTypeConsumer) {

		if (aExternalGsCarEO == null) {
			return true;
		}

		boolean validRegistration = true;

		String dealerNumber = aExternalGsCarEO.getDealerNumber();
		String carSalesmanNumber = aExternalGsCarEO.getSalesmanNumber();
		String customerCategoryCode = aExternalGsCarEO.getCustomerCategoryCode();
		String salesmanNumber = resolveSalesmanNumber(aDepartmentId, aSalesmanEO);

		if (carSalesmanNumber != null && !BCsObjectUtils.objectsEqual(salesmanNumber, carSalesmanNumber)) {
			carSalesmanNumber = StringUtils.leftPad(carSalesmanNumber, BCsCommonDaoConsts.DEFAULT_SALESMAN_NUMBER.length(), '0');

			if (!BCsObjectUtils.objectsEqual(carSalesmanNumber, BCsCommonDaoConsts.DEFAULT_SALESMAN_NUMBER)
					|| !BCsObjectUtils.objectsEqual(customerCategoryCode, BCsCommonDaoConsts.DEMO_CAR_CUSTOMER_CATEGORY_CODE)) {
				aInvalidRuleTypeConsumer.accept(BCnSaleRegistrationValidationRuleType.INVALID_SALESMAN_NUMBER);
				validRegistration = false;
			}
		}

		if (dealerNumber != null) {
			BCiDealerDAO dealerDAO = getDaoManager().getDealerDAO();

			BCcDealerEO salesmanDealerEO = aSalesmanEO.getDealer();
			BCcDealerEO dealerEO = dealerDAO.findDealer(dealerNumber);

			Integer currentYear = BCsDateTimeUtils.createYearOfDate(
					BCsDateTimeUtils.createCurrentDate(),
					aSessionUser.getCurrentTimeZone(),
					aSessionUser.getCurrentLocale());

			boolean isDealerGroup = BCsCompetitionProviderUtils.resolveIsDealerGroup(
					salesmanDealerEO,
					dealerEO,
					currentYear);

			if (!isDealerGroup) {
				aInvalidRuleTypeConsumer.accept(BCnSaleRegistrationValidationRuleType.INVALID_DEALER_NUMBER);
				validRegistration = false;
			}
		}

		return validRegistration;
	}

	private String resolveSalesmanNumber(BCcDataId aDepartmentId, BCcSalesmanEO aSalesmanEO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcUserEO userEO = aSalesmanEO.getUser();
		BCcExternalDwhUserEO externalDwhUserEO = systemDAO.findExternalUser(userEO.getPortalUserId());

		if (externalDwhUserEO != null) {
			return externalDwhUserEO.getSalesmanNumber();
		}

		if (aSalesmanEO.getExternalSalesmanNumber() != null) {
			return aSalesmanEO.getExternalSalesmanNumber();
		}

		BCcUserAccountGroupEO userAccountGroupEO = systemDAO.findUserAccountGroup(aDepartmentId, userEO.getUserId());
		if (userAccountGroupEO == null) {
			return null;
		}

		externalDwhUserEO = systemDAO.findExternalUser(userEO.getPortalUserId());
		return externalDwhUserEO == null ? null : externalDwhUserEO.getSalesmanNumber();
	}

	@Override
	public boolean validateNewSaleRegistration(
			BCiSessionUser aSessionUser,
			BCcDataId aSalesmanId,
			String aCommissionNumber,
			Integer aCommissionYear,
			Consumer<BCnSaleRegistrationValidationRuleType> aInvalidRuleTypeConsumer) {

		BCiDaoManager daoManager = getDaoManager();

		BCiSalesmanDAO salesmanDAO = daoManager.getSalesmanDAO();
		BCiSaleRegistrationDAO saleRegistrationDAO = daoManager.getSaleRegistrationDAO();

		BCcSalesmanEO salesmanEO = salesmanDAO.getSalesman(aSalesmanId, LockMode.NONE);
		BCcExternalGsCarEO externalGsCarEO = saleRegistrationDAO.findExternalGsCar(
				aCommissionNumber,
				aCommissionYear);

		return validateSaleRegistration(
				aSessionUser,
				aSessionUser.getCurrentDepartmentId(),
				salesmanEO,
				externalGsCarEO,
				aInvalidRuleTypeConsumer);
	}

	private static final class BCcSaleRegistrationScope {

		private final BCcDataId departmentId;
		private final Date saleRegistrationStartDate;
		private final Date saleRegistrationEndDate;
		private final Date sellingStartDate;
		private final Date sellingEndDate;

		private BCcSaleRegistrationScope(
				BCcDataId aDepartmentId,
				Date aSaleRegistrationStartDate,
				Date aSaleRegistrationEndDate,
				Date aSellingStartDate,
				Date aSellingEndDate) {
			departmentId = aDepartmentId;
			saleRegistrationStartDate = aSaleRegistrationStartDate;
			saleRegistrationEndDate = aSaleRegistrationEndDate;
			sellingStartDate = aSellingStartDate;
			sellingEndDate = aSellingEndDate;
		}

		/**
		 * @return the departmentId
		 */
		public BCcDataId getDepartmentId() {
			return departmentId;
		}

		/**
		 * @return the saleRegistrationStartDate
		 */
		public Date getSaleRegistrationStartDate() {
			return saleRegistrationStartDate;
		}

		/**
		 * @return the saleRegistrationEndDate
		 */
		public Date getSaleRegistrationEndDate() {
			return saleRegistrationEndDate;
		}

		/**
		 * @return the sellingStartDate
		 */
		public Date getSellingStartDate() {
			return sellingStartDate;
		}

		/**
		 * @return the sellingEndDate
		 */
		public Date getSellingEndDate() {
			return sellingEndDate;
		}
	}
}
