package com.bcpraha.prj.psafs.bl.core.car;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.LockMode;
import org.slf4j.Logger;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.spring.common.AutowiredLogger;
import com.bcpraha.common.spring.common.context.BCsApplicationContext;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.prj.psafs.bl.common.BCsCommonConsts;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.BCxInvalidDataException;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarBonusApplicationFaultType;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarBonusApplicationFinancingType;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarBonusApplicationState;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeState;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeType;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelType;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemDataExportType;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.core.common.BCcCommonCoreService;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.car.BCiCarDAO;
import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoConsts;
import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoUtils;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarBonusApplicationBankProductEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarBonusApplicationEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarBonusApplicationFaultEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarBonusApplicationLogEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarBonusApplicationPaymentEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelAttributeEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelSetEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelSetItemEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarModelVersionEO;
import com.bcpraha.prj.psafs.dal.eo.common.BCiCurrentUserProvider;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractCarModelBonusEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractPeriodEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemLogEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcExternalBankProductEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSystemConfigurationEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcCarCoreService}
 * </p>
 * <p>
 * Description: The car core service
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @version $Rev$
 * @date 24. 3. 2014 11:35:15
 */
@Service
public class BCcCarCoreService extends BCcCommonCoreService implements BCiCarCoreService {

	@AutowiredLogger
	private Logger logger = null;

	private static final BCnCarModelAttributeType[] SPECIFIED_ATTRIBUTE_ORDER = {
			BCnCarModelAttributeType.CAR_LINE,
			BCnCarModelAttributeType.ENGINE,
			BCnCarModelAttributeType.BODY,
			BCnCarModelAttributeType.MODEL_YEAR,
			BCnCarModelAttributeType.DESIGN,
			BCnCarModelAttributeType.COUNTRY,
			BCnCarModelAttributeType.CUSTOMER_SEGMENT,
			BCnCarModelAttributeType.GEAR_BOX,
			BCnCarModelAttributeType.FUEL,
			BCnCarModelAttributeType.UTILIZATION,
	};

	private static final BCnCarModelAttributeType[] LCDV_SPECIFIED_ATTRIBUTE_ORDER = {
			BCnCarModelAttributeType.CAR_LINE,
			BCnCarModelAttributeType.ENGINE,
			BCnCarModelAttributeType.BODY,
			BCnCarModelAttributeType.MODEL_YEAR,
			BCnCarModelAttributeType.DESIGN,
			BCnCarModelAttributeType.COUNTRY,
			BCnCarModelAttributeType.CUSTOMER_SEGMENT,
			BCnCarModelAttributeType.GEAR_BOX,
			BCnCarModelAttributeType.FUEL,
			BCnCarModelAttributeType.UTILIZATION,
	};

	@Override
	public void normalizeCarBonusApplicationBankProductNumber(BCcDataId aCarBonusApplicationId) {
		BCiCarDAO carDAO = getDaoManager().getCarDAO();

		BCcCarBonusApplicationEO carBonusApplicationEO = carDAO.getCarBonusApplication(aCarBonusApplicationId, LockMode.NONE);

		String bankProductNumber = BCsCommonUtils.normalizeBankProductNumber(carBonusApplicationEO.getBankProductNumber());
		carBonusApplicationEO.setBankProductNumber(bankProductNumber);
	}

	@Override
	public String updateCarBonusApplicationData(BCcDataId aCarBonusApplicationId) {
		BCiCarDAO carDAO = getDaoManager().getCarDAO();

		BCcCarBonusApplicationEO carBonusApplicationEO = carDAO.getCarBonusApplication(aCarBonusApplicationId, LockMode.NONE);

		String externalCarUpdateResult = updateCarBonusApplicationExternalCar(carBonusApplicationEO);
		updateCarBonusApplicationExternalBankProduct(carBonusApplicationEO);

		updateCarBonusApplicationState(carBonusApplicationEO);

		return externalCarUpdateResult;
	}

	private boolean updateCarBonusApplicationExternalBankProduct(BCcCarBonusApplicationEO aCarBonusApplicationEO) {

		BCiDaoManager daoManager = getDaoManager();

		if (aCarBonusApplicationEO.isDeleted()) {
			Collection<BCcCarBonusApplicationBankProductEO> carBonusApplicationBankProductCollection = aCarBonusApplicationEO.getCarBonusApplicationBankProductCollection();
			if (!carBonusApplicationBankProductCollection.isEmpty()) {
				BCiCarDAO carDAO = daoManager.getCarDAO();

				List<BCcCarBonusApplicationBankProductEO> carBonusApplicationBankProductList = new ArrayList<>(
						carBonusApplicationBankProductCollection);
				for (BCcCarBonusApplicationBankProductEO carBonusApplicationBankProductEO : carBonusApplicationBankProductList) {
					carDAO.deleteCarBonusApplicationBankProduct(carBonusApplicationBankProductEO);
				}
			}

			return false;
		}

		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcExternalCarEO externalCarEO = aCarBonusApplicationEO.getExternalCar();
		String vin = externalCarEO == null ? null : externalCarEO.getVin();

		BCcExternalBankProductEO externalBankProductEO = null;
		String bankProductNumber = aCarBonusApplicationEO.getBankProductNumber();
		if (bankProductNumber != null) {
			externalBankProductEO = systemDAO.findExternalBankProduct(bankProductNumber, false);
		}

		List<BCcExternalBankProductEO> externalBankProductList;
		if (vin != null) {
			externalBankProductList = systemDAO.getExternalBankProductList(vin, false, null);
			if (externalBankProductEO != null && externalBankProductEO.getVin() == null) {
				externalBankProductList.add(externalBankProductEO);
			}
			else if (externalBankProductEO == null && bankProductNumber != null && !externalBankProductList.isEmpty()) {
				if (aCarBonusApplicationEO.getOriginalBankProductNumber() == null) {
					aCarBonusApplicationEO.setOriginalBankProductNumber(bankProductNumber);
				}
				aCarBonusApplicationEO.setBankProductNumber(externalBankProductList.get(0).getBankProductNumber());
			}
		}
		else if (externalBankProductEO != null) {
			externalBankProductList = Collections.singletonList(externalBankProductEO);
		}
		else {
			externalBankProductList = Collections.emptyList();
		}

		boolean changed = updateExternalBankProductRelations(aCarBonusApplicationEO, vin, externalBankProductList);

		if (externalBankProductList.isEmpty()
				&& BCnCarBonusApplicationFinancingType.BANK_PRODUCT.equals(aCarBonusApplicationEO.getCarBonusApplicationFinancingType())) {

			Date registrationDate = externalCarEO == null ? null : externalCarEO.getRegistrationDate();
			if (registrationDate != null) {

				if (BCsDateTimeUtils.daysCountBetween(registrationDate, BCsDateTimeUtils.createCurrentDate())
						> BCsCommonConsts.BANK_PRODUCT_DEACTIVATION_REGISTRATION_DATE_DIFFERENCE_IN_DAYS) {
					aCarBonusApplicationEO.setCarBonusApplicationFinancingType(BCnCarBonusApplicationFinancingType.OTHER);
					aCarBonusApplicationEO.setBankProductNumber(null);
					aCarBonusApplicationEO.setOriginalBankProductNumber(null);
				}
			}
		}

		return changed;
	}

	private boolean updateExternalBankProductRelations(
			BCcCarBonusApplicationEO aCarBonusApplicationEO,
			String aExternalCarVin,
			Collection<BCcExternalBankProductEO> aExternalBankProductCollection) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCarDAO carDAO = daoManager.getCarDAO();

		boolean changed = false;

		Map<BCcExternalBankProductEO, BCcCarBonusApplicationBankProductEO> externalBankProductMap =
				aCarBonusApplicationEO.getCarBonusApplicationBankProductCollection()
						.stream()
						.collect(Collectors.toMap(BCcCarBonusApplicationBankProductEO::getExternalBankProduct, e -> e));

		Set<BCcCarBonusApplicationEO> oldChangedCarBonusApplicationSet = new HashSet<>();
		for (BCcExternalBankProductEO externalBankProductEO : aExternalBankProductCollection) {

			if (externalBankProductMap.remove(externalBankProductEO) != null) {
				continue;
			}

			BCcCarBonusApplicationBankProductEO oldCarBonusApplicationBankProductEO = carDAO.findCarBonusApplicationBankProduct(
					externalBankProductEO.getExternalBankProductId());

			BCcCarBonusApplicationEO oldCarBonusApplicationEO =
					oldCarBonusApplicationBankProductEO == null ? null : oldCarBonusApplicationBankProductEO.getCarBonusApplication();

			BCcExternalCarEO externalCarEO = oldCarBonusApplicationEO == null ? null : oldCarBonusApplicationEO.getExternalCar();
			String vin = externalCarEO == null ? null : externalCarEO.getVin();

			if (oldCarBonusApplicationEO == null) {
				changed = true;
				insertCarBonusApplicationBankProduct(externalBankProductEO, aCarBonusApplicationEO);

				String msg = "The external bank product without relation was assigned via ";
				msg = aExternalCarVin != null
						? msg + "vin [" + aExternalCarVin + "]!"
						: msg + "bank product number [" + externalBankProductEO.getBankProductNumber() + "]!";
				insertCarBonusApplicationLog(aCarBonusApplicationEO, msg);
			}
			else if (aExternalCarVin != null || !Objects.equals(vin, externalBankProductEO.getVin())) {

				oldChangedCarBonusApplicationSet.add(oldCarBonusApplicationEO);
				changed = true;
				carDAO.deleteCarBonusApplicationBankProduct(oldCarBonusApplicationBankProductEO);

				String deleteMsg =
						"Relation to external bank product was deleted because new relation was found via ";
				deleteMsg =
						aExternalCarVin != null ? deleteMsg + "vin!" : deleteMsg + "bank product number and old relation wasn't via vin!";
				insertCarBonusApplicationLog(oldCarBonusApplicationEO, deleteMsg);

				carDAO.flush();
				insertCarBonusApplicationBankProduct(externalBankProductEO, aCarBonusApplicationEO);

				String insertMsg = "The external bank product was assigned via ";
				insertMsg = aExternalCarVin != null
						? insertMsg + "vin [" + aExternalCarVin + "]!"
						: insertMsg + "bank product number [" + externalBankProductEO.getBankProductNumber() + "]!";
				insertCarBonusApplicationLog(aCarBonusApplicationEO, insertMsg);
			}
		}

		if (!externalBankProductMap.isEmpty()) {
			changed = true;
			externalBankProductMap.forEach((aKey, aValue) -> {
				carDAO.deleteCarBonusApplicationBankProduct(aValue);
				insertCarBonusApplicationLog(
						aCarBonusApplicationEO,
						"Relation to external bank product was deleted [" + aKey.getBankProductNumber() + "]!");
			});

		}

		for (BCcCarBonusApplicationEO carBonusApplicationEO : oldChangedCarBonusApplicationSet) {
			updateCarBonusApplicationState(carBonusApplicationEO);
		}

		return changed;
	}

	private BCcCarBonusApplicationBankProductEO insertCarBonusApplicationBankProduct(
			BCcExternalBankProductEO aExternalBankProductEO,
			BCcCarBonusApplicationEO aCarBonusApplicationEO) {

		BCcCarBonusApplicationBankProductEO carBonusApplicationBankProductEO = new BCcCarBonusApplicationBankProductEO();

		BCiCarDAO carDAO = getDaoManager().getCarDAO();

		carBonusApplicationBankProductEO.setExternalBankProduct(aExternalBankProductEO);
		carBonusApplicationBankProductEO.setCarBonusApplication(aCarBonusApplicationEO);

		return carDAO.insertCarBonusApplicationBankProduct(carBonusApplicationBankProductEO);
	}

	/**
	 * Updates the car bonus application external car
	 *
	 * @param aCarBonusApplicationEO the car bonus application EO
	 * @return the update result
	 */
	private String updateCarBonusApplicationExternalCar(BCcCarBonusApplicationEO aCarBonusApplicationEO) {

		BCcExternalCarEO externalCarEO = aCarBonusApplicationEO.getExternalCar();
		if (aCarBonusApplicationEO.isDeleted()) {
			if (externalCarEO != null) {
				aCarBonusApplicationEO.setExternalCar(null);
			}
			return null;
		}

		String orderNumber = aCarBonusApplicationEO.getOrderNumber();

		String carBonusApplicationNumber = "CBA [" + aCarBonusApplicationEO.getCarBonusApplicationNumber() + "]: ";

		if (externalCarEO != null) {
			if (BCsObjectUtils.objectsEqual(orderNumber, externalCarEO.getOrderNumber())) {
				return null;
			}

			BCnCarBonusApplicationState carBonusApplicationState = aCarBonusApplicationEO.getCarBonusApplicationState();
			if (BCnCarBonusApplicationState.PAID.equals(carBonusApplicationState)
					|| BCnCarBonusApplicationState.TRANSMITTED_TO_PROFLEETS.equals(carBonusApplicationState)
					|| BCnCarBonusApplicationState.TRANSMITTED_TO_ESSOR.equals(carBonusApplicationState)) {

				String msg =
						carBonusApplicationNumber + "The application with order number [" + orderNumber + "] in state [" + carBonusApplicationState
								+ "] is connected to the car with order number [" + externalCarEO.getOrderNumber() + "]!";
				getLog().warn(msg);
				return msg;
			}
		}

		BCiCarDAO carDAO = getDaoManager().getCarDAO();

		BCcDataId mandantId = aCarBonusApplicationEO.getMandantId();

		BCcExternalCarEO foundExternalCarEO = carDAO.findExternalCar(mandantId, null, orderNumber, null, null);
		if (foundExternalCarEO == null) {
			String msg = "External car could not have been found! orderNumber: [" + orderNumber + "]";
			removeExternalCarRelation(aCarBonusApplicationEO, true, msg);

			msg = carBonusApplicationNumber + msg;
			getLog().debug(msg);
			return msg;
		}

		if (!foundExternalCarEO.isIgnoreDealer()) {

			boolean success = false;
			String externalCarDealerNumber = foundExternalCarEO.getDealerNumber();

			List<BCcDealerEO> mainAndSubsidiaryDealerList = BCsCommonDaoUtils.resolveMainAndSubsidiaryDealerList(aCarBonusApplicationEO.getDealer());
			for (BCcDealerEO dealerEO : mainAndSubsidiaryDealerList) {
				if (BCsCommonUtils.dealerNumbersEqual(dealerEO.getDealerNumber(), externalCarDealerNumber)) {
					success = true;
					break;
				}
			}

			if (!success) {
				String msg =
						"CBA's dealer and externalCar's dealer could not have been matched! Order number: [" + foundExternalCarEO.getOrderNumber()
								+ "], vin: [" + foundExternalCarEO.getVin() + "] externalCarId: [" + foundExternalCarEO.getExternalCarId() + "]";

				removeExternalCarRelation(aCarBonusApplicationEO, true, msg);

				msg = carBonusApplicationNumber + msg;
				getLog().debug(msg);
				return msg;
			}
		}

		if (!BCsObjectUtils.objectsEqual(externalCarEO, foundExternalCarEO)) {

			aCarBonusApplicationEO.setExternalCar(foundExternalCarEO);

			updateCarBonusApplicationState(aCarBonusApplicationEO);

			String msg =
					"The external car with order number [" + foundExternalCarEO.getOrderNumber() + "] and vin [" + foundExternalCarEO.getVin()
							+ "] was assigned!";
			insertCarBonusApplicationLog(aCarBonusApplicationEO, msg);
		}
		return null;
	}

	/**
	 * Removes the external car relation
	 *
	 * @param aCarBonusApplicationEO the car bonus application
	 * @param aExternalCarNotFound Indicates whether the external car was found or not
	 * @param aDescription the reason for removing the external car relation
	 */
	private void removeExternalCarRelation(
			BCcCarBonusApplicationEO aCarBonusApplicationEO,
			boolean aExternalCarNotFound,
			String aDescription) {

		boolean isUpdateCarBonusApplicationState = false;
		BCcExternalCarEO externalCarEO = aCarBonusApplicationEO.getExternalCar();
		if (externalCarEO == null) {
			if (aExternalCarNotFound && (aCarBonusApplicationEO.getCarBonusApplicationExportLog() == null)) {
				Date referenceDate = aCarBonusApplicationEO.getCreateDate();
				if (referenceDate == null) {
					referenceDate = aCarBonusApplicationEO.getChangeDate();
				}

				BCiDaoManager daoManager = getDaoManager();
				BCiSystemDAO systemDAO = daoManager.getSystemDAO();
				BCcSystemConfigurationEO systemConfigurationEO = systemDAO.getSystemConfiguration(aCarBonusApplicationEO.getMandantId());
				Integer maxDifferenceInDays = systemConfigurationEO.getMaxDifferenceBetweenNewApplicationAndMissingExternalCarInDays();
				long maxDifference = BCsDateTimeUtils.MILLISECONDS_PER_DAY * maxDifferenceInDays;

				Date currentDate = BCsDateTimeUtils.createCurrentDate();
				Long difference = BCsDateTimeUtils.dateDifference(currentDate, referenceDate);
				if (difference > maxDifference) {
					BCcUserEO userEO = systemDAO.findUser(BCsCommonDaoConsts.SYSTEM_USER_LOGIN_NAME, true);

					BCiCarDAO carDAO = daoManager.getCarDAO();

					int orderNumberIndex = carDAO.findNextCarBonusApplicationOrderNumberIndex(
							aCarBonusApplicationEO.getMandantId(),
							aCarBonusApplicationEO.getOrderNumber());

					aCarBonusApplicationEO.setOrderNumberIndex(orderNumberIndex);
					aCarBonusApplicationEO.setDeleted(true);
					aCarBonusApplicationEO.setDeletedBy(userEO);
					aCarBonusApplicationEO.setDeletedAt(currentDate);

					isUpdateCarBonusApplicationState = true;
				}
			}
		}
		else {
			if (aExternalCarNotFound || (aCarBonusApplicationEO.getCarBonusApplicationExportLog() == null)) {
				aCarBonusApplicationEO.setExternalCar(null);

				insertCarBonusApplicationLog(aCarBonusApplicationEO, aDescription);

				isUpdateCarBonusApplicationState = true;
			}
		}

		if (isUpdateCarBonusApplicationState) {
			updateCarBonusApplicationState(aCarBonusApplicationEO);
		}
	}

	/**
	 * Inserts the car bonus application
	 *
	 * @param aCarBonusApplicationEO the car bonus application
	 * @param aDescription the description
	 */
	private void insertCarBonusApplicationLog(BCcCarBonusApplicationEO aCarBonusApplicationEO, String aDescription) {

		BCiCarDAO carDAO = getDaoManager().getCarDAO();

		Date currentDate = BCsDateTimeUtils.createCurrentDate();

		BCcCarBonusApplicationLogEO carBonusApplicationLogEO = new BCcCarBonusApplicationLogEO();
		carBonusApplicationLogEO.setCarBonusApplication(aCarBonusApplicationEO);
		carBonusApplicationLogEO.setReferenceDate(currentDate);
		carBonusApplicationLogEO.setDescription(aDescription);

		carDAO.insertCarBonusApplicationLog(carBonusApplicationLogEO);
	}

	@Override
	public void updateCarBonusApplicationState(BCcDataId aCarBonusApplicationId) {
		BCiDaoManager daoManager = getDaoManager();
		BCiCarDAO carDAO = daoManager.getCarDAO();

		BCcCarBonusApplicationEO carBonusApplicationEO = carDAO.getCarBonusApplication(aCarBonusApplicationId, LockMode.NONE);

		updateCarBonusApplicationState(carBonusApplicationEO);
	}

	/**
	 * Updates the car bonus application state
	 *
	 * @param aCarBonusApplicationEO the car bonus application EO
	 */
	private void updateCarBonusApplicationState(BCcCarBonusApplicationEO aCarBonusApplicationEO) {
		BCcCarBonusApplicationStateResult carBonusApplicationStateResult = resolveCarBonusApplicationState(aCarBonusApplicationEO);

		BCnCarBonusApplicationState newCarBonusApplicationState = carBonusApplicationStateResult.getCarBonusApplicationState();
		Set<BCnCarBonusApplicationFaultType> carBonusApplicationFaultTypeSet = carBonusApplicationStateResult.getCarBonusApplicationFaultTypeSet();

		if (newCarBonusApplicationState.equals(BCnCarBonusApplicationState.FAULTY) && carBonusApplicationFaultTypeSet.isEmpty()) {
			throw new IllegalStateException(
					"BCnCarBonusApplicationState.FAULTY must be defined with at least one BCnCarBonusApplicationFaultType.");
		}
		if (!newCarBonusApplicationState.equals(BCnCarBonusApplicationState.FAULTY) && !carBonusApplicationFaultTypeSet.isEmpty()) {
			throw new IllegalStateException("CarBonusApplicationFaultTypeSet must be empty if BCnCarBonusApplicationState isn't FAULTY.");
		}

		BCnCarBonusApplicationState oldCarBonusApplicationState = aCarBonusApplicationEO.getCarBonusApplicationState();

		aCarBonusApplicationEO.setCarBonusApplicationState(newCarBonusApplicationState);
		aCarBonusApplicationEO.setChargedBack(carBonusApplicationStateResult.isChargedBack());

		if (!Objects.equals(newCarBonusApplicationState, oldCarBonusApplicationState)) {
			BCiCurrentUserProvider currentUserProvider = BCsApplicationContext.getApplicationContext().getBean(BCiCurrentUserProvider.class);
			BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
			BCcUserEO currentUserEO = systemDAO.getUser(currentUserProvider.getCurrentUserId(), LockMode.NONE);

			aCarBonusApplicationEO.setCarBonusApplicationStateChangedBy(currentUserEO);
			aCarBonusApplicationEO.setCarBonusApplicationStateChangedAt(BCsDateTimeUtils.createCurrentDate());
		}

		Map<BCnCarBonusApplicationFaultType, BCcCarBonusApplicationFaultEO> carBonusApplicationFaultMap =
				aCarBonusApplicationEO.getCarBonusApplicationFaultCollection().stream()
						.collect(Collectors.toMap(BCcCarBonusApplicationFaultEO::getApplicationFaultType, e -> e));

		BCiDaoManager daoManager = getDaoManager();
		BCiCarDAO carDAO = daoManager.getCarDAO();

		for (BCnCarBonusApplicationFaultType carBonusApplicationFaultType : carBonusApplicationFaultTypeSet) {
			BCcCarBonusApplicationFaultEO carBonusApplicationFaultEO = carBonusApplicationFaultMap.remove(carBonusApplicationFaultType);

			if (carBonusApplicationFaultEO == null) {
				carBonusApplicationFaultEO = new BCcCarBonusApplicationFaultEO();
				carBonusApplicationFaultEO.setCarBonusApplication(aCarBonusApplicationEO);
				carBonusApplicationFaultEO.setApplicationFaultType(carBonusApplicationFaultType);

				carDAO.insertCarBonusApplicationFault(carBonusApplicationFaultEO);
			}
		}

		carBonusApplicationFaultMap.forEach((aKey, aValue) -> carDAO.deleteCarBonusApplicationFault(aValue));
	}

	/**
	 * Resolves the car bonus application state
	 *
	 * @param aCarBonusApplicationEO the car bonus application EO
	 * @return the car bonus application state
	 */
	private BCcCarBonusApplicationStateResult resolveCarBonusApplicationState(BCcCarBonusApplicationEO aCarBonusApplicationEO) {
		if (aCarBonusApplicationEO.isDeleted()) {
			return new BCcCarBonusApplicationStateResult(BCnCarBonusApplicationState.DELETED, Collections.emptySet(), false);
		}

		BigDecimal amount = aCarBonusApplicationEO.getCarBonusApplicationPaymentCollection()
				.stream()
				.map(BCcCarBonusApplicationPaymentEO::getAmount)
				.reduce(BigDecimal.ZERO, BigDecimal::add);

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		if (amount != null && !amount.equals(BigDecimal.ZERO)) {
			boolean chargedBackStateResult = isChargedBack(aCarBonusApplicationEO);
			return new BCcCarBonusApplicationStateResult(BCnCarBonusApplicationState.PAID, Collections.emptySet(), chargedBackStateResult);
		}

		BCcExternalSystemLogEO carBonusApplicationExportLogEO = aCarBonusApplicationEO.getCarBonusApplicationExportLog();
		if (carBonusApplicationExportLogEO != null) {

			BCnExternalSystemDataExportType dataExportType = carBonusApplicationExportLogEO.getDataExportType();
			boolean chargedBackStateResult = isChargedBack(aCarBonusApplicationEO);
			if (dataExportType == BCnExternalSystemDataExportType.PROFLEETS) {
				return new BCcCarBonusApplicationStateResult(
						BCnCarBonusApplicationState.TRANSMITTED_TO_PROFLEETS,
						Collections.emptySet(),
						chargedBackStateResult);
			}
			else if (dataExportType == BCnExternalSystemDataExportType.ESSOR_CAR_BONUS_APPLICATION) {
				return new BCcCarBonusApplicationStateResult(
						BCnCarBonusApplicationState.TRANSMITTED_TO_ESSOR,
						Collections.emptySet(),
						chargedBackStateResult);
			}
			else {
				throw new IllegalStateException("Unexpected data export type [" + dataExportType + "]!");
			}
		}

		BCcSystemConfigurationEO systemConfigurationEO = systemDAO.getSystemConfiguration(aCarBonusApplicationEO.getMandantId());

		BCcExternalCarEO externalCarEO = aCarBonusApplicationEO.getExternalCar();
		Date registrationDate = externalCarEO == null ? null : externalCarEO.getRegistrationDate();

		BCcCarBonusApplicationStateResult faultyStateResult = getFaultyStateResult(aCarBonusApplicationEO, systemConfigurationEO);
		if (faultyStateResult != null) {
			return faultyStateResult;
		}

		BCcCarBonusApplicationStateResult incompleteStateResult = getIncompleteStateResult(aCarBonusApplicationEO);
		if (incompleteStateResult != null) {
			return incompleteStateResult;
		}

		if (registrationDate == null) {
			return new BCcCarBonusApplicationStateResult(BCnCarBonusApplicationState.APPLIED, Collections.emptySet(), false);
		}

		Date salesContractDate = externalCarEO.getSalesContractDate();
		if (salesContractDate == null) {
			salesContractDate = aCarBonusApplicationEO.getSalesContractDate();
		}

		BCcCarModelSetEO carModelSetEO = aCarBonusApplicationEO.getCustomerContractCarModelBonus().getCustomerContractPeriod().getCustomerContractCondition().getCarModelSet();
		Date profleetsApplicationExportSince = systemConfigurationEO.getProfleetsApplicationExportSince();
		Date profleetsApplicationExportUntil = systemConfigurationEO.getProfleetsApplicationExportUntil();

		if (salesContractDate.before(profleetsApplicationExportSince) || carModelSetEO == null) {
			return new BCcCarBonusApplicationStateResult(BCnCarBonusApplicationState.PREPARED_FOR_ESSOR, Collections.emptySet(), false);
		}
		else if (profleetsApplicationExportUntil != null && salesContractDate.after(profleetsApplicationExportUntil)) {
			return new BCcCarBonusApplicationStateResult(BCnCarBonusApplicationState.PREPARED_FOR_ESSOR, Collections.emptySet(), false);
		}
		else {
			return new BCcCarBonusApplicationStateResult(BCnCarBonusApplicationState.PREPARED_FOR_PROFLEETS, Collections.emptySet(), false);
		}
	}

	private boolean isChargedBack(BCcCarBonusApplicationEO aCarBonusApplicationEO) {

		String customerContractUsageType = resolveCustomerContractUsageType(aCarBonusApplicationEO);

		Collection<BCcCarBonusApplicationBankProductEO> carBonusApplicationBankProductCollection = aCarBonusApplicationEO.getCarBonusApplicationBankProductCollection();

		for (BCcCarBonusApplicationBankProductEO carBonusApplicationBankProductEO : carBonusApplicationBankProductCollection) {
			BCcExternalBankProductEO externalBankProductEO = carBonusApplicationBankProductEO.getExternalBankProduct();

			boolean valid = validateCarBonusApplicationBankProduct(
					aCarBonusApplicationEO,
					externalBankProductEO,
					customerContractUsageType,
					true);
			if (!valid) {
				return true;
			}
		}
		return false;
	}

	private BCcCarBonusApplicationStateResult getIncompleteStateResult(BCcCarBonusApplicationEO aCarBonusApplicationEO) {

		BCnCarBonusApplicationFinancingType carBonusApplicationFinancingType = aCarBonusApplicationEO.getCarBonusApplicationFinancingType();
		if (carBonusApplicationFinancingType != BCnCarBonusApplicationFinancingType.BANK_PRODUCT) {
			return null;
		}

		Collection<BCcCarBonusApplicationBankProductEO> carBonusApplicationBankProductCollection = aCarBonusApplicationEO.getCarBonusApplicationBankProductCollection();
		carBonusApplicationBankProductCollection = carBonusApplicationBankProductCollection.stream()
				.filter(aCarBonusApplicationBankProductEO -> BCsObjectUtils.objectsEqual(
						aCarBonusApplicationBankProductEO.getExternalBankProduct().getBankProductNumber(),
						aCarBonusApplicationEO.getBankProductNumber()))
				.collect(Collectors.toList());

		if (carBonusApplicationBankProductCollection.isEmpty()) {
			return new BCcCarBonusApplicationStateResult(BCnCarBonusApplicationState.INCOMPLETE, Collections.emptySet(), false);
		}

		return null;
	}

	private BCcCarBonusApplicationStateResult getFaultyStateResult(BCcCarBonusApplicationEO aCarBonusApplicationEO, BCcSystemConfigurationEO aSystemConfigurationEO) {

		Set<BCnCarBonusApplicationFaultType> carBonusApplicationFaultTypeSet = new HashSet<>();

		BCcExternalCarEO externalCarEO = aCarBonusApplicationEO.getExternalCar();

		if (externalCarEO != null) {

			BCcCustomerContractCarModelBonusEO customerContractCarModelBonusEO = aCarBonusApplicationEO.getCustomerContractCarModelBonus();
			BCcCustomerContractPeriodEO customerContractPeriodEO = customerContractCarModelBonusEO.getCustomerContractPeriod();
			Date salesContractDate = externalCarEO.getSalesContractDate();
			if (salesContractDate != null) {

				Date maxApplicationSalesContractDate = aSystemConfigurationEO.getMaxApplicationSalesContractDate();

				if (maxApplicationSalesContractDate != null && salesContractDate.after(maxApplicationSalesContractDate)) {
					carBonusApplicationFaultTypeSet.add(BCnCarBonusApplicationFaultType.SALES_CONTRACT_DATE);
				}
				else {
					int compareSince = customerContractPeriodEO.getValidSince().compareTo(salesContractDate);
					int compareUntil = customerContractPeriodEO.getValidUntil().compareTo(salesContractDate);
					if (compareSince > 0 || compareUntil < 0) {
						carBonusApplicationFaultTypeSet.add(BCnCarBonusApplicationFaultType.SALES_CONTRACT_DATE);
					}
				}
			}

			String externalCarLcdvCode = externalCarEO.getLcdvCode();
			BCcCarModelEO carModel = customerContractCarModelBonusEO.getCustomerContractConditionCarModel().getCarModel();
			BCcDataId foundCarModelId = resolveCarModel(Collections.singletonList(carModel.getCarModelId()), externalCarLcdvCode);
			if (!BCsObjectUtils.objectsEqual(carModel.getCarModelId(), foundCarModelId)) {
				carBonusApplicationFaultTypeSet.add(BCnCarBonusApplicationFaultType.LCDV_CODE);
			}

			String externalCarCustomerContractUsageType = BCsCommonDaoUtils.resolveCustomerContractUsageType(externalCarEO);
			if (externalCarCustomerContractUsageType != null) {
				String customerContractCustomerContractUsageType = customerContractPeriodEO.getCustomerContract().getLastCustomerContractHistory().getContractUsageType();
				if (!StringUtils.equalsIgnoreCase(externalCarCustomerContractUsageType, customerContractCustomerContractUsageType)) {
					carBonusApplicationFaultTypeSet.add(BCnCarBonusApplicationFaultType.CUSTOMER_CONTRACT_USAGE_TYPE);
				}
			}
		}

		Collection<BCcCarBonusApplicationBankProductEO> carBonusApplicationBankProductCollection = aCarBonusApplicationEO.getCarBonusApplicationBankProductCollection();
		if (!carBonusApplicationBankProductCollection.isEmpty()) {

			String customerContractUsageType = resolveCustomerContractUsageType(aCarBonusApplicationEO);

			for (BCcCarBonusApplicationBankProductEO carBonusApplicationBankProductEO : carBonusApplicationBankProductCollection) {
				BCcExternalBankProductEO externalBankProductEO = carBonusApplicationBankProductEO.getExternalBankProduct();

				boolean valid = validateCarBonusApplicationBankProduct(
						aCarBonusApplicationEO,
						externalBankProductEO,
						customerContractUsageType,
						false);
				if (!valid) {
					carBonusApplicationFaultTypeSet.add(BCnCarBonusApplicationFaultType.BANK_PRODUCT);
					break;
				}
			}
		}

		if (carBonusApplicationFaultTypeSet.isEmpty()) {
			return null;
		}
		return new BCcCarBonusApplicationStateResult(BCnCarBonusApplicationState.FAULTY, carBonusApplicationFaultTypeSet, false);
	}

	/**
	 * Resolves the customer contract usage type from the car bonus application
	 *
	 * @param aCarBonusApplicationEO the car bonus application EO
	 * @return the customer contract usage type
	 */
	private String resolveCustomerContractUsageType(BCcCarBonusApplicationEO aCarBonusApplicationEO) {

		BCcExternalCarEO externalCarEO = aCarBonusApplicationEO.getExternalCar();
		String customerContractUsageType = BCsCommonDaoUtils.resolveCustomerContractUsageType(externalCarEO);
		if (customerContractUsageType != null) {
			return customerContractUsageType;
		}

		return aCarBonusApplicationEO.getCustomerContractCarModelBonus().getCustomerContractPeriod().getCustomerContract().getLastCustomerContractHistory().getContractUsageType();
	}

	private static class BCcCarBonusApplicationStateResult {

		private final BCnCarBonusApplicationState carBonusApplicationState;
		private final Set<BCnCarBonusApplicationFaultType> carBonusApplicationFaultTypeSet;
		private final boolean isChargedBack;

		BCcCarBonusApplicationStateResult(
				BCnCarBonusApplicationState aCarBonusApplicationState,
				Set<BCnCarBonusApplicationFaultType> aCarBonusApplicationFaultTypeSet,
				boolean aIsChargedBack) {
			carBonusApplicationState = aCarBonusApplicationState;
			carBonusApplicationFaultTypeSet = aCarBonusApplicationFaultTypeSet;
			isChargedBack = aIsChargedBack;
		}

		public BCnCarBonusApplicationState getCarBonusApplicationState() {
			return carBonusApplicationState;
		}

		public Set<BCnCarBonusApplicationFaultType> getCarBonusApplicationFaultTypeSet() {
			return carBonusApplicationFaultTypeSet;
		}

		public boolean isChargedBack() {
			return isChargedBack;
		}
	}

	@Override
	public boolean validateCarBonusApplicationBankProduct(
			BCcDataId aCarBonusApplicationId,
			BCcDataId aExternalBankProductId,
			String aCustomerContractUsageType,
			boolean aCheckInvoiceDate) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiCarDAO carDAO = daoManager.getCarDAO();

		BCcCarBonusApplicationEO carBonusApplicationEO =
				aCarBonusApplicationId == null ? null : carDAO.getCarBonusApplication(aCarBonusApplicationId, LockMode.NONE);

		BCcExternalBankProductEO externalBankProductEO = systemDAO.getExternalBankProduct(aExternalBankProductId, LockMode.NONE);

		return validateCarBonusApplicationBankProduct(
				carBonusApplicationEO,
				externalBankProductEO,
				aCustomerContractUsageType,
				aCheckInvoiceDate);
	}

	/**
	 * Validates the external bank product
	 *
	 * @param aCarBonusApplicationEO the car bonus application EO
	 * @param aExternalBankProductEO the external bank product EO
	 * @param aCustomerContractUsageType the customer contract usage type
	 * @param aCheckInvoiceDate it indicates whether the invoice date is checked
	 * @return true if teh external bank product is valid
	 */
	private boolean validateCarBonusApplicationBankProduct(
			BCcCarBonusApplicationEO aCarBonusApplicationEO,
			BCcExternalBankProductEO aExternalBankProductEO,
			String aCustomerContractUsageType,
			boolean aCheckInvoiceDate) {

		Date referenceDate = aCarBonusApplicationEO == null ? null : aCarBonusApplicationEO.getCreateDate();
		if (referenceDate == null) {
			referenceDate = BCsDateTimeUtils.createCurrentDate();
		}

		if (referenceDate.getTime() < BCsCommonConsts.CAR_BONUS_APPLICATION_BANK_PRODUCT_VALIDATION_SINCE_MILLIS) {
			return true;
		}

		Set<String> customerContractUsageTypeSet = aExternalBankProductEO.getCustomerContractUsageTypeSet();

		if (!customerContractUsageTypeSet.contains(aCustomerContractUsageType)
				&& aExternalBankProductEO.getAmount() != null
				&& !BCsCommonUtils.bigDecimalsEqual(aExternalBankProductEO.getAmount(), BigDecimal.ZERO)
				&& (!aCheckInvoiceDate || aExternalBankProductEO.getInvoiceDate() != null)) {

			return false;
		}

		return true;
	}

	@Override
	public BCcDataId resolveCarModel(Collection<BCcDataId> aCarModelIdCollection, String aLcdvCode) {

		if (StringUtils.isEmpty(aLcdvCode)) {
			return null;
		}

		BCiCarDAO carDAO = getDaoManager().getCarDAO();

		Map<BCnCarModelAttributeType, String> parsedCarModelAttributeMap = new HashMap<>();

		List<BCcDataId> carModelIdList = new ArrayList<>();
		BCcDataId mandantId = null;
		for (BCcDataId carModelId : aCarModelIdCollection) {

			BCcCarModelEO carModelEO = carDAO.getCarModel(carModelId, LockMode.NONE);
			Map<BCnCarModelAttributeType, List<BCcCarModelAttributeEO>> carModelAttributeMap = carModelEO.getCarModelAttributeCollection().stream()
					.collect(Collectors.groupingBy(BCcCarModelAttributeEO::getAttributeType));

			if (carModelAttributeMap.isEmpty()) {
				continue;
			}

			if (mandantId == null) {
				mandantId = carModelEO.getMandantId();
				resolveCarModeAttributeMap(parsedCarModelAttributeMap, mandantId, aLcdvCode);
			}
			else if (!mandantId.equals(carModelEO.getMandantId())) {
				throw new IllegalStateException("Mandant has to be same in all of carModels!");
			}

			boolean validCarModel = Stream.of(LCDV_SPECIFIED_ATTRIBUTE_ORDER)
					.allMatch(e -> {
						List<BCcCarModelAttributeEO> carModelAttributeList = carModelAttributeMap.get(e);
						String carModelAttributeCode = parsedCarModelAttributeMap.get(e);
						return isCarModelAttributeValid(carModelAttributeCode, carModelAttributeList);
					});

			if (validCarModel) {
				carModelIdList.add(carModelEO.getCarModelId());
			}
		}

		if (carModelIdList.size() > 1) {
			throw new IllegalArgumentException(
					"There are multiple car model assignments for lcdv code [" + aLcdvCode + "]" + "Possible car models :[" + StringUtils.join(
							carModelIdList,
							",") + "]");
		}

		return carModelIdList.isEmpty() ? null : carModelIdList.get(0);
	}

	private Map<BCnCarModelAttributeType, String> resolveCarModeAttributeMap(
			Map<BCnCarModelAttributeType, String> aCarModelAttributeMap,
			BCcDataId aMandantId,
			String aLcdvCode) {

		if (StringUtils.isEmpty(aLcdvCode)) {
			return aCarModelAttributeMap;
		}

		int i = 0;
		aCarModelAttributeMap.put(
				BCnCarModelAttributeType.CAR_LINE,
				StringUtils.substring(aLcdvCode, i, i + BCcgMetadata.ECA_EXTERNAL_CAR_LINE_ENTITY.CAR_LINE_CODE_LENGTH));
		i += BCcgMetadata.ECA_EXTERNAL_CAR_LINE_ENTITY.CAR_LINE_CODE_LENGTH;

		aCarModelAttributeMap.put(
				BCnCarModelAttributeType.BODY,
				StringUtils.substring(aLcdvCode, i, i + BCcgMetadata.ECA_EXTERNAL_CAR_BODY_ENTITY.CAR_BODY_CODE_LENGTH));
		i += BCcgMetadata.ECA_EXTERNAL_CAR_BODY_ENTITY.CAR_BODY_CODE_LENGTH;

		aCarModelAttributeMap.put(
				BCnCarModelAttributeType.DESIGN,
				StringUtils.substring(aLcdvCode, i, i + BCcgMetadata.ECA_EXTERNAL_CAR_DESIGN_ENTITY.CAR_DESIGN_CODE_LENGTH));
		i += BCcgMetadata.ECA_EXTERNAL_CAR_DESIGN_ENTITY.CAR_DESIGN_CODE_LENGTH;

		aCarModelAttributeMap.put(
				BCnCarModelAttributeType.ENGINE,
				StringUtils.substring(aLcdvCode, i, i + BCcgMetadata.ECA_EXTERNAL_CAR_ENGINE_ENTITY.CAR_ENGINE_CODE_LENGTH));
		i += BCcgMetadata.ECA_EXTERNAL_CAR_ENGINE_ENTITY.CAR_ENGINE_CODE_LENGTH;

		aCarModelAttributeMap.put(
				BCnCarModelAttributeType.GEAR_BOX,
				StringUtils.substring(aLcdvCode, i, i + BCcgMetadata.ECA_EXTERNAL_CAR_GEAR_BOX_ENTITY.CAR_GEAR_BOX_CODE_LENGTH));
		i += BCcgMetadata.ECA_EXTERNAL_CAR_GEAR_BOX_ENTITY.CAR_GEAR_BOX_CODE_LENGTH;

		aCarModelAttributeMap.put(
				BCnCarModelAttributeType.COUNTRY,
				StringUtils.substring(aLcdvCode, i, i + BCcgMetadata.ECA_EXTERNAL_CAR_COUNTRY_ENTITY.CAR_COUNTRY_CODE_LENGTH));
		i += BCcgMetadata.ECA_EXTERNAL_CAR_COUNTRY_ENTITY.CAR_COUNTRY_CODE_LENGTH;

		aCarModelAttributeMap.put(
				BCnCarModelAttributeType.CUSTOMER_SEGMENT,
				StringUtils.substring(aLcdvCode, i, i + BCcgMetadata.ECA_EXTERNAL_CAR_CUSTOMER_SEGMENT_ENTITY.CAR_CUSTOMER_SEGMENT_CODE_LENGTH));
		i += BCcgMetadata.ECA_EXTERNAL_CAR_CUSTOMER_SEGMENT_ENTITY.CAR_CUSTOMER_SEGMENT_CODE_LENGTH;

		aCarModelAttributeMap.put(
				BCnCarModelAttributeType.MODEL_YEAR,
				StringUtils.substring(aLcdvCode, i, i + 2));

		BCiCarDAO carDAO = getDaoManager().getCarDAO();
		BCcExternalCarModelVersionEO externalCarModelVersionEO = carDAO.findExternalCarModelVersion(aMandantId, aLcdvCode);
		if (externalCarModelVersionEO != null) {
			String carFuelCode = externalCarModelVersionEO.getCarFuelCode();
			if (carFuelCode != null) {
				aCarModelAttributeMap.put(BCnCarModelAttributeType.FUEL, carFuelCode);
			}
			String carUtilizationCode = externalCarModelVersionEO.getCarUtilizationCode();
			if (carUtilizationCode != null) {
				aCarModelAttributeMap.put(BCnCarModelAttributeType.UTILIZATION, carUtilizationCode);
			}
		}
		else {
			String carUtilizationCode;

			String carLineUtilizationCode = StringUtils.substring(aLcdvCode, 0, 1);
			if ("1".equals(carLineUtilizationCode)) {
				carUtilizationCode = BCsCommonDaoConsts.PRIVATE_CAR_MODEL_UTILIZATION_CODE;
			}
			else if ("2".equals(carLineUtilizationCode)) {
				carUtilizationCode = BCsCommonDaoConsts.BUSINESS_CAR_MODEL_UTILIZATION_CODE;
			}
			else {
				carUtilizationCode = null;
			}
			if (carUtilizationCode != null) {
				aCarModelAttributeMap.put(BCnCarModelAttributeType.UTILIZATION, carUtilizationCode);
			}
		}

		return aCarModelAttributeMap;
	}

	private boolean isCarModelAttributeValid(
			String aCarModelAttributeCode,
			List<BCcCarModelAttributeEO> aCarModelAttributeList) {

		if (aCarModelAttributeList == null || aCarModelAttributeList.isEmpty()) {
			return true;
		}

		BCcCarModelAttributeEO firstCarModelAttribute = aCarModelAttributeList.get(0);
		boolean included = firstCarModelAttribute.isIncluded();
		boolean isModelYearType = firstCarModelAttribute.getAttributeType().equals(BCnCarModelAttributeType.MODEL_YEAR);

		for (BCcCarModelAttributeEO carModelAttributeEO : aCarModelAttributeList) {
			String carModelAttributeCode = aCarModelAttributeCode;
			if (isModelYearType && carModelAttributeEO.getValue().endsWith("*")) {
				carModelAttributeCode = aCarModelAttributeCode.charAt(0) + "*";
			}
			if (included) {
				if (StringUtils.equalsIgnoreCase(carModelAttributeCode, carModelAttributeEO.getValue())) {
					return true;
				}
			}
			else {
				if (StringUtils.equalsIgnoreCase(carModelAttributeCode, carModelAttributeEO.getValue())) {
					return false;
				}
			}
		}

		return !included;
	}

	@Override
	public List<BCcDataId> updateImportedCarModelSets(
			BCiSessionUser aSessionUser,
			BCnMandant aMandant,
			Integer aYear) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCarDAO carDAO = daoManager.getCarDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcMandantEO mandantEO = systemDAO.getMandant(aMandant);
		BCcUserEO userEO = systemDAO.getUser(aSessionUser.getUserId(), LockMode.NONE);
		Date currentDate = BCsDateTimeUtils.createCurrentDate();

		List<BCcCarModelSetEO> carModelSetList = carDAO.getCarModelSetList(mandantEO.getMandantId(), aYear, BCnCarModelType.IMPORT);
		if (carModelSetList.isEmpty()) {

			String carModelSetCode = carDAO.generateCarModelSetCode(
					mandantEO,
					BCnCarModelType.IMPORT,
					aYear);
			String carModelSetName = resolveImportedCarModelSetName(mandantEO, aYear);

			BCcCarModelSetEO carModelSetEO = new BCcCarModelSetEO();
			carModelSetEO.setMandant(mandantEO);
			carModelSetEO.setYear(aYear);
			carModelSetEO.setCarModelSetCode(carModelSetCode);
			carModelSetEO.setCarModelSetName(carModelSetName);
			carModelSetEO.setCarModelSetDescription(null);
			carModelSetEO.setCarModelSetType(BCnCarModelType.IMPORT);
			carModelSetEO.setActive(true);
			carModelSetEO.setCreatedBy(userEO);
			carModelSetEO.setCreatedAt(currentDate);
			carModelSetEO.setChangedBy(userEO);
			carModelSetEO.setChangedAt(currentDate);

			carDAO.insertCarModelSet(carModelSetEO);

			carModelSetList = Collections.singletonList(carModelSetEO);
		}

		Set<BCcCarModelEO> carModelSet = updateImportedCarModels(aSessionUser, mandantEO, aYear);
		List<BCcDataId> carModelSetIdList = new ArrayList<>();
		for (BCcCarModelSetEO carModelSetEO : carModelSetList) {
			updateCarModelSetItems(carModelSet, carModelSetEO);
			carModelSetIdList.add(carModelSetEO.getCarModelSetId());
		}

		return carModelSetIdList;
	}

	private Set<BCcCarModelEO> updateImportedCarModels(
			BCiSessionUser aSessionUser,
			BCcMandantEO aMandantEO,
			Integer aYear) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCarDAO carDAO = daoManager.getCarDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcUserEO userEO = systemDAO.getUser(aSessionUser.getUserId(), LockMode.NONE);
		Date currentDate = BCsDateTimeUtils.createCurrentDate();

		List<BCcExternalCarModelVersionEO> externalCarModelVersionList = carDAO.getExternalCarModelVersionList(
				aMandantEO.getMandantId(),
				null,
				null,
				BCnCarModelAttributeState.OPEN,
				BCnCarModelAttributeState.DEPRECATED);

		Set<BCcCarModelEO> importedCarModelSet = new LinkedHashSet<>();
		Map<BCcDataId, BCcCarModelUpdateData> carModelUpdateDataMap = new HashMap<>();

		for (BCcExternalCarModelVersionEO externalCarModelVersionEO : externalCarModelVersionList) {

			String fullLcdvCode = externalCarModelVersionEO.getLcdvCode();
			String lcdvCode = StringUtils.substring(fullLcdvCode, 0, 14);

			List<BCcCarModelEO> carModelList = carDAO.getCarModelList(
					aMandantEO.getMandantId(),
					aYear,
					BCnCarModelType.IMPORT,
					lcdvCode,
					externalCarModelVersionEO.getCarUtilizationCode(),
					null,
					null);

			if (carModelList.size() > 1) {
				throw new BCxInvalidDataException("There is multiple car models with lcdv code [" + lcdvCode + "]");
			}

			BCcCarModelEO carModelEO;
			String carModelVersionName = externalCarModelVersionEO.getCarModelVersionName();
			boolean carModelNameUpdated = false;
			if (carModelList.isEmpty()) {

				String carModelName = resolveCarModelName(
						aMandantEO,
						null,
						aYear,
						BCnCarModelType.IMPORT,
						lcdvCode,
						externalCarModelVersionEO.getCarUtilizationCode(),
						carModelVersionName);
				String carModelCode = carDAO.generateCarModelCode(aMandantEO, BCnCarModelType.IMPORT, aYear);

				carModelEO = new BCcCarModelEO();
				carModelEO.setMandant(aMandantEO);
				carModelEO.setYear(aYear);
				carModelEO.setCarModelCode(carModelCode);
				carModelEO.setCarModelName(carModelName);
				carModelEO.setCarModelType(BCnCarModelType.IMPORT);
				carModelEO.setLcdvCode(lcdvCode);
				carModelEO.setFullLcdvCode(externalCarModelVersionEO.getLcdvCode());
				carModelEO.setCarModelDescription(externalCarModelVersionEO.getLcdvCode());
				carModelEO.setActive(true);
				carModelEO.setSpecificCarModel(true);
				carModelEO.setState(externalCarModelVersionEO.getState());
				carModelEO.setSignificant(externalCarModelVersionEO.isSignificant());
				carModelEO.setUpdateEnabled(true);

				carModelEO.setChangedBy(userEO);
				carModelEO.setChangedAt(currentDate);
				carModelEO.setCreatedBy(userEO);
				carModelEO.setCreatedAt(currentDate);

				carDAO.insertCarModel(carModelEO);
			}
			else {
				carModelEO = carModelList.get(0);

				String oldCarModelName = carModelEO.getCarModelName();
				if (carModelEO.isUpdateEnabled()) {

					String newCarModelName = resolveCarModelName(
							aMandantEO,
							carModelEO,
							aYear,
							BCnCarModelType.IMPORT,
							lcdvCode,
							externalCarModelVersionEO.getCarUtilizationCode(),
							carModelVersionName
					);
					if (!StringUtils.equals(oldCarModelName, newCarModelName)) {
						carModelEO.setCarModelName(newCarModelName);
						carModelNameUpdated = true;
					}
				}
			}

			importedCarModelSet.add(carModelEO);

			BCcCarModelUpdateData carModelUpdateData = carModelUpdateDataMap.computeIfAbsent(
					carModelEO.getCarModelId(),
					(aCarModelId) -> new BCcCarModelUpdateData(externalCarModelVersionEO.getState(), externalCarModelVersionEO.isSignificant()));
			resolveCarModelUpdateData(carModelUpdateData, externalCarModelVersionEO);

			if (!carModelEO.isUpdateEnabled()) {
				continue;
			}

			if (!StringUtils.equalsIgnoreCase(fullLcdvCode, carModelEO.getFullLcdvCode())) {
				continue;
			}

			Map<BCnCarModelAttributeType, List<BCcCarModelAttributeEO>> carModelAttributeMap = carModelEO.getCarModelAttributeCollection().stream().collect(
					Collectors.groupingBy(BCcCarModelAttributeEO::getAttributeType));

			boolean carLineUpdated = updateCarModelAttribute(
					carModelEO,
					carModelAttributeMap,
					BCnCarModelAttributeType.CAR_LINE,
					externalCarModelVersionEO.getCarLineCode());
			boolean carBodyUpdated = updateCarModelAttribute(
					carModelEO,
					carModelAttributeMap,
					BCnCarModelAttributeType.BODY,
					externalCarModelVersionEO.getCarBodyCode());
			boolean carDesignUpdated = updateCarModelAttribute(
					carModelEO,
					carModelAttributeMap,
					BCnCarModelAttributeType.DESIGN,
					externalCarModelVersionEO.getCarDesignCode());
			boolean carEngineUpdated = updateCarModelAttribute(
					carModelEO,
					carModelAttributeMap,
					BCnCarModelAttributeType.ENGINE,
					externalCarModelVersionEO.getCarEngineCode());
			boolean carGearBoxUpdated = updateCarModelAttribute(
					carModelEO,
					carModelAttributeMap,
					BCnCarModelAttributeType.GEAR_BOX,
					externalCarModelVersionEO.getCarGearBoxCode());
			boolean carCountryUpdated = updateCarModelAttribute(
					carModelEO,
					carModelAttributeMap,
					BCnCarModelAttributeType.COUNTRY,
					externalCarModelVersionEO.getCarCountryCode());
			boolean carCustomerSegmentUpdated = updateCarModelAttribute(
					carModelEO,
					carModelAttributeMap,
					BCnCarModelAttributeType.CUSTOMER_SEGMENT,
					externalCarModelVersionEO.getCarCustomerSegmentCode());
			boolean carUtilizationUpdated = updateCarModelAttribute(
					carModelEO,
					carModelAttributeMap,
					BCnCarModelAttributeType.UTILIZATION,
					externalCarModelVersionEO.getCarUtilizationCode());

			boolean carModelAttributeRemoved = !carModelAttributeMap.isEmpty();

			for (List<BCcCarModelAttributeEO> carModelAttributeList : carModelAttributeMap.values()) {
				for (BCcCarModelAttributeEO carModelAttributeEO : carModelAttributeList) {
					carDAO.deleteCarModelAttribute(carModelAttributeEO);
				}
			}

			boolean carModelAttributesUpdated =
					carModelNameUpdated || carModelAttributeRemoved || carLineUpdated || carBodyUpdated || carDesignUpdated || carEngineUpdated
							|| carGearBoxUpdated || carCountryUpdated || carCustomerSegmentUpdated || carUtilizationUpdated;

			if (carModelAttributesUpdated) {
				carModelEO.setChangedBy(userEO);
				carModelEO.setChangedAt(currentDate);
			}
		}

		carDAO.flush();

		List<BCcCarModelEO> carModelList = carDAO.getCarModelList(
				aMandantEO.getMandantId(),
				aYear,
				BCnCarModelType.IMPORT,
				null,
				null,
				null,
				null);

		for (BCcCarModelEO carModelEO : carModelList) {

			BCcCarModelUpdateData carModelUpdateData = carModelUpdateDataMap.get(carModelEO.getCarModelId());

			BCnCarModelAttributeState carModelAttributeState =
					carModelUpdateData != null ? carModelUpdateData.getAttributeState() : BCnCarModelAttributeState.CLOSED;
			boolean isSignificant = carModelUpdateData != null && carModelUpdateData.isSignificant;
			boolean active = BCnCarModelAttributeState.OPEN.equals(carModelAttributeState) || BCnCarModelAttributeState.DEPRECATED.equals(
					carModelAttributeState);

			boolean carModelUpdated = false;

			if (!BCsObjectUtils.objectsEqual(carModelAttributeState, carModelEO.getState())) {
				carModelUpdated = true;
				carModelEO.setState(carModelAttributeState);
			}
			if (!BCsObjectUtils.objectsEqual(isSignificant, carModelEO.getSignificant())) {
				carModelUpdated = true;
				carModelEO.setSignificant(isSignificant);
			}
			if (active != carModelEO.isActive()) {
				carModelUpdated = true;
				carModelEO.setActive(active);
			}

			if (carModelUpdated) {
				carModelEO.setChangedBy(userEO);
				carModelEO.setChangedAt(currentDate);
			}
		}

		return importedCarModelSet;

	}

	private void resolveCarModelUpdateData(
			BCcCarModelUpdateData aCarModelUpdateData,
			BCcExternalCarModelVersionEO aExternalCarModelVersionEO) {

		BCnCarModelAttributeState currentAttributeState = aCarModelUpdateData.getAttributeState();
		BCnCarModelAttributeState externalState = aExternalCarModelVersionEO.getState();

		BCnCarModelAttributeState newState;
		if (BCnCarModelAttributeState.OPEN.equals(currentAttributeState) || BCnCarModelAttributeState.OPEN.equals(externalState)) {
			newState = BCnCarModelAttributeState.OPEN;
		}
		else if (BCnCarModelAttributeState.DEPRECATED.equals(currentAttributeState)
				|| BCnCarModelAttributeState.DEPRECATED.equals(externalState)) {
			newState = BCnCarModelAttributeState.DEPRECATED;
		}
		else {
			newState = BCnCarModelAttributeState.CLOSED;
		}

		boolean isSignificant = aCarModelUpdateData.isSignificant || aExternalCarModelVersionEO.isSignificant();
		aCarModelUpdateData.setAttributeState(newState);
		aCarModelUpdateData.setSignificant(isSignificant);

	}

	private boolean updateCarModelAttribute(
			BCcCarModelEO aCarModelEO,
			Map<BCnCarModelAttributeType, List<BCcCarModelAttributeEO>> aCarModelAttributeMap,
			BCnCarModelAttributeType aCarModelAttributeType,
			String aCarModelAttributeCode) {

		if (StringUtils.isEmpty(aCarModelAttributeCode)) {
			return false;
		}

		BCiCarDAO carDAO = getDaoManager().getCarDAO();
		List<BCcCarModelAttributeEO> carModelAttributeList = aCarModelAttributeMap.remove(
				aCarModelAttributeType);

		boolean attributeDeleted = false;
		boolean insertAttribute = true;
		if (carModelAttributeList != null) {
			for (BCcCarModelAttributeEO carModelAttributeEO : carModelAttributeList) {
				if (StringUtils.equalsIgnoreCase(carModelAttributeEO.getValue(), aCarModelAttributeCode)) {
					insertAttribute = false;
				}
				else {
					carDAO.deleteCarModelAttribute(carModelAttributeEO);
					attributeDeleted = true;
				}
			}
		}

		if (insertAttribute) {

			BCcCarModelAttributeEO carModelAttributeEO = new BCcCarModelAttributeEO();
			carModelAttributeEO.setCarModel(aCarModelEO);
			carModelAttributeEO.setAttributeType(aCarModelAttributeType);
			carModelAttributeEO.setIncluded(true);
			carModelAttributeEO.setValue(aCarModelAttributeCode);

			carDAO.insertCarModelAttribute(carModelAttributeEO);
		}

		return attributeDeleted || insertAttribute;
	}

	private String resolveCarModelName(
			BCcMandantEO aMandantEO,
			BCcCarModelEO aCarModelEO,
			Integer aYear,
			BCnCarModelType aCarModelType,
			String aLcdvCode,
			String aCarUtilizationCode,
			String aCarModelName) {

		BCiCarDAO carDAO = getDaoManager().getCarDAO();

		String carModelName = aCarModelName;

		List<BCcCarModelEO> carModelList = carDAO.getCarModelList(
				aMandantEO.getMandantId(),
				aYear,
				aCarModelType,
				aLcdvCode,
				null,
				null,
				null);

		if (!carModelList.isEmpty()) {

			boolean addCarUtilizationCodeSuffix = false;
			for (BCcCarModelEO currCarModelEO : carModelList) {
				if (currCarModelEO.equals(aCarModelEO)) {
					continue;
				}
				String currCarModelName = currCarModelEO.getCarModelName();
				Collection<BCcCarModelAttributeEO> carModelAttributeCollection = currCarModelEO.getCarModelAttributeCollection();
				String currCarUtilizationCode = carModelAttributeCollection.stream()
						.filter(cma -> cma.getAttributeType().equals(BCnCarModelAttributeType.UTILIZATION))
						.findAny()
						.map(BCcCarModelAttributeEO::getValue)
						.orElse(null);
				String origCarModelName = resolveOriginalCarModelName(currCarModelName, currCarUtilizationCode);
				if (origCarModelName.equals(carModelName)) {
					addCarUtilizationCodeSuffix = true;

					if (currCarUtilizationCode != null && currCarModelEO.isUpdateEnabled()) {
						String currCarUtilizationCodeSuffix = " (" + currCarUtilizationCode + ")";
						if (!currCarModelName.contains(currCarUtilizationCodeSuffix)) {
							currCarModelName = currCarModelName + currCarUtilizationCodeSuffix;
							String currCarModelRomanSuffix = resolveCarModelNameRomanSuffix(
									aMandantEO,
									aCarModelEO,
									aYear,
									aCarModelType,
									currCarModelName);
							currCarModelName = currCarModelName + currCarModelRomanSuffix;
							currCarModelEO.setCarModelName(currCarModelName);
						}
					}

				}
			}
			if (addCarUtilizationCodeSuffix) {
				carModelName = carModelName + " (" + aCarUtilizationCode + ")";
			}
		}

		String carModelNameRomanSuffix = resolveCarModelNameRomanSuffix(aMandantEO, aCarModelEO, aYear, aCarModelType, carModelName);
		carModelName = carModelName + carModelNameRomanSuffix;

		return carModelName;
	}

	private String resolveCarModelNameRomanSuffix(
			BCcMandantEO aMandantEO,
			BCcCarModelEO aCarModelEO,
			Integer aYear,
			BCnCarModelType aCarModelType,
			String aCarModelName) {

		BCiCarDAO carDAO = getDaoManager().getCarDAO();

		String carModelName;
		String carModelRomanSuffix = "";
		BCcCarModelEO carModelEO = carDAO.findCarModelByName(aMandantEO.getMandantId(), aYear, aCarModelType, aCarModelName);
		int i = 0;

		while (carModelEO != null && !BCsObjectUtils.objectsEqual(aCarModelEO, carModelEO)) {
			i++;
			carModelRomanSuffix = " " + BCsCommonUtils.convertIntegerToRoman(i);
			carModelName = aCarModelName + carModelRomanSuffix;
			carModelEO = carDAO.findCarModelByName(aMandantEO.getMandantId(), aYear, aCarModelType, carModelName);
		}

		return carModelRomanSuffix;
	}

	private String resolveOriginalCarModelName(String aName, String aCarUtilizationCode) {
		String carUtilizationCodeSuffix = "(" + aCarUtilizationCode + ")";
		String name = aName;
		String[] splitName = aName.split(" ");
		// strip the utilization code suffix if the name ends with it
		if (splitName.length > 1 && splitName[splitName.length - 1].equals(carUtilizationCodeSuffix)) {
			List<String> shortenedSplitString = Arrays.stream(splitName).limit(splitName.length - 1).collect(Collectors.toList());
			name = String.join(" ", shortenedSplitString);
		}
		/* strip the utilization code suffix and the suffix after it. In current implementation it can only be the Roman Number suffix
		   and this way is much easier thant to recognise if the ending is a roman number */
		else if (splitName.length > 2 && splitName[splitName.length - 2].equals(carUtilizationCodeSuffix)) {
			List<String> shortenedSplitString = Arrays.stream(splitName).limit(splitName.length - 2).collect(Collectors.toList());
			name = String.join(" ", shortenedSplitString);
		}

		return name.strip();
	}

	private String resolveImportedCarModelSetName(BCcMandantEO aMandantEO, Integer aYear) {

		BCiCarDAO carDAO = getDaoManager().getCarDAO();

		String defaultCarModelSetName = "Sonderzusage " + aYear;
		String carModelSetName = defaultCarModelSetName;
		BCcCarModelSetEO carModelSetEO = carDAO.findCarModelSetByName(aMandantEO.getMandantId(), aYear, carModelSetName);
		int i = 0;

		while (carModelSetEO != null) {
			i++;
			carModelSetName = defaultCarModelSetName + " " + BCsCommonUtils.convertIntegerToRoman(i);
			carModelSetEO = carDAO.findCarModelSetByName(aMandantEO.getMandantId(), aYear, carModelSetName);
		}

		return carModelSetName;
	}

	/**
	 * Updates car model set items. The order of elements in input collection is used as new sort order of the car model set items
	 *
	 * @param aCarModelCollection Collection of the car models that should be inserted/updated in model set. This order of elements is used as new sort order of car model set items.
	 * @param aCarModelSetEO car model set EO
	 */
	private void updateCarModelSetItems(Collection<BCcCarModelEO> aCarModelCollection, BCcCarModelSetEO aCarModelSetEO) {

		if (aCarModelCollection.isEmpty()) {
			return;
		}

		BCiCarDAO carDAO = getDaoManager().getCarDAO();

		int sortOrder = BCsCommonDaoUtils.resolveMaxSortOrder(aCarModelSetEO.getCarModelSetItemCollection()) + aCarModelCollection.size();
		Map<BCcDataId, BCcCarModelSetItemEO> carModelMap = aCarModelSetEO.getCarModelSetItemCollection().stream()
				.collect(Collectors.toMap(e -> e.getCarModel().getCarModelId(), e -> e));

		for (BCcCarModelEO carModelEO : aCarModelCollection) {
			sortOrder++;
			BCcCarModelSetItemEO carModelSetItemEO = carModelMap.remove(carModelEO.getCarModelId());

			if (carModelSetItemEO == null) {
				carModelSetItemEO = new BCcCarModelSetItemEO();
				carModelSetItemEO.setCarModel(carModelEO);
				carModelSetItemEO.setCarModelSet(aCarModelSetEO);
				carModelSetItemEO.setSortOrder(sortOrder);

				carDAO.insertCarModelSetItem(carModelSetItemEO);
			}
			else {
				carModelSetItemEO.setSortOrder(sortOrder);
			}
		}

		AtomicInteger atomicSortOrder = new AtomicInteger(++sortOrder);
		carModelMap.values().stream()
				.sorted(Comparator.comparing(BCcCarModelSetItemEO::getSortOrder))
				.forEach(e -> {
					logger.warn("The [" + e.getCarModel().getCarModelId() + "] is not part of imported cars for [" + aCarModelSetEO.getCarModelSetId()
							+ "].!");
					e.setSortOrder(atomicSortOrder.getAndIncrement());
				});

		carDAO.flush();

		atomicSortOrder.set(1);
		aCarModelSetEO.getCarModelSetItemCollection().stream()
				.sorted(Comparator.comparing(BCcCarModelSetItemEO::getSortOrder))
				.forEach(e -> e.setSortOrder(atomicSortOrder.getAndIncrement()));

	}

	@Override
	public List<BCcDataId> validateCarModelSet(List<BCcDataId> aCarModelIdList) {
		if (SPECIFIED_ATTRIBUTE_ORDER.length != BCnCarModelAttributeType.values().length) {
			throw new IllegalStateException(
					"private constant variable SPECIFIED_ATTRIBUTE_TYPE does not contain all BCnCarModelAttributeType values!");
		}

		if (aCarModelIdList.isEmpty()) {
			return Collections.emptyList();
		}

		BCiCarDAO carDAO = getDaoManager().getCarDAO();

		List<BCcCarModelEO> carModelList = carDAO.getCarModelList(aCarModelIdList);

		if (carModelList.size() != aCarModelIdList.size()) {
			throw new IllegalArgumentException(
					"Some car model wasn't found or the list of car model identifiers contains the same car model identifier twice!");
		}

		Map<BCcDataId, Map<BCnCarModelAttributeType, BCcCarModelAttributesSet>> carModelAttributeMap = carModelList.stream()
				.collect(Collectors.toMap(BCcCarModelEO::getCarModelId, aCarModelEO -> aCarModelEO.getCarModelAttributeCollection().stream()
						.collect(Collectors.groupingBy(
								BCcCarModelAttributeEO::getAttributeType,
								Collectors.collectingAndThen(Collectors.toList(), BCcCarModelAttributesSet::new)))));

		List<BCcDataId> result = new ArrayList<>();

		validateCarModelAttribute(carModelAttributeMap, new HashSet<>(aCarModelIdList), result, 0);

		return result;
	}

	/**
	 * Function divides a List of carModelSetIds to a different groups based on actual BCnCarModelAttributeType.
	 * These groups are stored as List in map, every list consist of carModelSetIds with same value for given attribute.
	 * There are two special cases, when a carModelId is put to group not so intuitively.
	 * <p>
	 * 1. CarModelSet has value for given Attribute. InThat means carModelSet has no restriction for that Attribute and therefor,
	 * we put a car model set to all groups.
	 * <p>
	 * 2. CarModelSet negate all possible values for given Attribute. That means, no other carModelSet is similar, only the one with all possible values negated.
	 * That means, we create a special group in map with StringUtils.EMPTY key and put all these carModelSets here.
	 * <p>
	 * At the end, the function is recursively called upon groups with more than one car with next Attribute.
	 *
	 * @param aCarModelAttributeMap a map of cars and its carModelAttributeCollection grouped by BCnCarModelAttributeType
	 * @param aUnresolvedCarModelIdList a List of cars that has not been yet distinguished
	 * @param aResult a List of carModelId that have non-distinguishable attributes
	 * @param aAttributeIndent index to the SPECIFIED_ATTRIBUTE_ORDER array
	 */
	private void validateCarModelAttribute(
			Map<BCcDataId, Map<BCnCarModelAttributeType, BCcCarModelAttributesSet>> aCarModelAttributeMap,
			Set<BCcDataId> aUnresolvedCarModelIdList,
			List<BCcDataId> aResult,
			int aAttributeIndent) {

		if (aAttributeIndent == SPECIFIED_ATTRIBUTE_ORDER.length) { //if there is nothing columns to compare
			aResult.addAll(aUnresolvedCarModelIdList); //unresolved results
			return;
		}
		BCnCarModelAttributeType actualAttribute = SPECIFIED_ATTRIBUTE_ORDER[aAttributeIndent];

		Map<String, Set<BCcDataId>> possibleValuesMap = new HashMap<>();
		//possible values map
		possibleValuesMap.put(StringUtils.EMPTY, new HashSet<>());

		for (BCcDataId carModelId : aUnresolvedCarModelIdList) {
			BCcCarModelAttributesSet carModelAttributeSet = aCarModelAttributeMap.get(carModelId).get(actualAttribute);
			if (carModelAttributeSet == null) {
				continue;
			}
			for (String value : carModelAttributeSet.getAttributes()) {
				if (!possibleValuesMap.containsKey(value)) {
					possibleValuesMap.put(value, new HashSet<>());
					if (BCnCarModelAttributeType.MODEL_YEAR.equals(actualAttribute)) {
						if (value.length() != 2 || value.startsWith("*")) {
							throw new IllegalArgumentException("Car model year attribute code must have 2 characters and can't start with star!");
						}
						if (value.endsWith("*")) {
							possibleValuesMap.put(value.substring(0, 1), new HashSet<>());
						}
					}
				}
			}
		}

		for (BCcDataId carModelId : aUnresolvedCarModelIdList) {
			BCcCarModelAttributesSet carModelAttributeSet = aCarModelAttributeMap.get(carModelId).get(actualAttribute);
			if (carModelAttributeSet == null) { //if car model does not have attribute
				possibleValuesMap.values().forEach(aCarModelSet -> aCarModelSet.add(carModelId));
				continue;
			}
			Set<String> carModelAttributeValueSet = carModelAttributeSet.getAttributes();

			if (!carModelAttributeSet.isIncluded()) {//if not included find opposite
				carModelAttributeValueSet = negateAttributes(carModelAttributeValueSet, possibleValuesMap, actualAttribute);
			}

			//check car list of attributes
			for (String attributeValue : carModelAttributeValueSet) {
				possibleValuesMap.get(attributeValue).add(carModelId);
				if (BCnCarModelAttributeType.MODEL_YEAR.equals(actualAttribute)) {
					if (attributeValue.endsWith("*")) {
						possibleValuesMap.entrySet().stream()
								.filter(aEntry -> !aEntry.getKey().equals(StringUtils.EMPTY) && aEntry.getKey().charAt(0) == attributeValue.charAt(0))
								.forEach(aEntry -> aEntry.getValue().add(carModelId));
					}
				}
			}
		}

		for (Map.Entry<String, Set<BCcDataId>> entry : possibleValuesMap.entrySet()) {
			Set<BCcDataId> carModelIdSet = entry.getValue();
			if (carModelIdSet.size() > 1) {
				if (!isSubset(carModelIdSet, entry.getKey(), possibleValuesMap)) {
					validateCarModelAttribute(aCarModelAttributeMap, carModelIdSet, aResult, aAttributeIndent + 1);
				}
			}
		}
	}

	private Set<String> negateAttributes(
			Set<String> aNegativeValueSet,
			Map<String, Set<BCcDataId>> aPossibleValuesMap,
			BCnCarModelAttributeType aActualAttribute) {

		Set<String> possibleValues = new HashSet<>(aPossibleValuesMap.keySet());

		if (BCnCarModelAttributeType.MODEL_YEAR.equals(aActualAttribute)) {
			possibleValues = possibleValues.stream()
					.filter(aValue -> {
						if (aValue.endsWith("*")) {
							return false;
						}
						if (aValue.equals(StringUtils.EMPTY)) {
							return true;
						}
						if (aNegativeValueSet.contains(aValue)) {
							return false;
						}
						return !aNegativeValueSet.contains(aValue.charAt(0) + "*");
					})
					.collect(Collectors.toSet());
		}
		else {
			possibleValues.removeAll(aNegativeValueSet);
		}
		return possibleValues;
	}

	private boolean isSubset(Set<BCcDataId> aCarModelIdSet, String aSkipValue, Map<String, Set<BCcDataId>> aAllCarModelIdSets) {
		for (Map.Entry<String, Set<BCcDataId>> entry : aAllCarModelIdSets.entrySet()) {
			if (entry.getKey().equals(aSkipValue)) {
				continue;
			}
			if (aCarModelIdSet.size() > entry.getValue().size()) {
				continue;
			}
			if (entry.getValue().containsAll(aCarModelIdSet) && entry.getValue().size() != aCarModelIdSet.size()) {
				return true;
			}
		}
		return false;
	}

	private static class BCcCarModelAttributesSet {

		private boolean included;
		private Set<String> attributes;

		/**
		 * This class represents the set of CarModelAttribute values of one certain BCnCarModelAttributeType. I do not use just simple set of BCcCarModelAttributeEOs because of
		 * negation operations done later in recursive function.
		 *
		 * @param aCarModelAttributeList list of carModelAttributes of one BCnCarModelAttributeType
		 */
		BCcCarModelAttributesSet(List<BCcCarModelAttributeEO> aCarModelAttributeList) {
			if (aCarModelAttributeList != null && !aCarModelAttributeList.isEmpty()) {
				included = aCarModelAttributeList.get(0).isIncluded();
				attributes = aCarModelAttributeList.stream().map(BCcCarModelAttributeEO::getValue).collect(Collectors.toCollection(HashSet::new));
			}
		}

		public boolean isIncluded() {
			return included;
		}

		public Set<String> getAttributes() {
			return attributes;
		}
	}

	private static final class BCcCarModelUpdateData {

		private BCnCarModelAttributeState attributeState;
		private boolean isSignificant;

		/**
		 * @param aAttributeState attribute state
		 * @param aIsSignificant is significant
		 */
		BCcCarModelUpdateData(BCnCarModelAttributeState aAttributeState, boolean aIsSignificant) {
			attributeState = aAttributeState;
			isSignificant = aIsSignificant;
		}

		/**
		 * Gets attributeState
		 *
		 * @return attributeState
		 */
		public BCnCarModelAttributeState getAttributeState() {
			return attributeState;
		}

		/**
		 * Sets attributeState
		 *
		 * @param aAttributeState attributeState
		 */
		public void setAttributeState(BCnCarModelAttributeState aAttributeState) {
			attributeState = aAttributeState;
		}

		/**
		 * Gets isSignificant
		 *
		 * @return isSignificant
		 */
		public boolean isSignificant() {
			return isSignificant;
		}

		/**
		 * Sets isSignificant
		 *
		 * @param aSignificant isSignificant
		 */
		public void setSignificant(boolean aSignificant) {
			isSignificant = aSignificant;
		}

	}

}