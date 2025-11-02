package com.bcpraha.prj.psafs.bl.core.extsys.dialog;

import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.i18n.LocaleContextHolder;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.common.BCsDateUtils;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.core.car.BCiCarCoreService;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCcExternalCommonImportProvider;
import com.bcpraha.prj.psafs.bl.core.extsys.dialog.car.BCiDialogCarLcdvCode;
import com.bcpraha.prj.psafs.bl.core.extsys.dialog.car.BCiDialogDataIdentification;
import com.bcpraha.prj.psafs.bl.core.extsys.dialog.car.BCiGlobalDialogCarData;
import com.bcpraha.prj.psafs.bl.core.extsys.dialog.car.BCnExternalDialogDataIdentificationType;
import com.bcpraha.prj.psafs.bl.core.extsys.dialog.car.BCnExternalDialogDataOperationType;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.car.BCiCarDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarBonusApplicationEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarBonusApplicationLogEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMandantEO;

/**
 * <p>
 * Title: {@link BCcExternalDialogCommonImportProvider}
 * </p>
 * <p>
 * Description: External DIALOG common import provider implementation
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author jan.milota
 * @version $Rev$
 * @date 13. 2. 2014 13:17:43
 */
public abstract class BCcExternalDialogCommonImportProvider<T> extends BCcExternalCommonImportProvider implements
		BCiExternalDialogCommonImportProvider<T> {

	@Autowired
	private BCiCarCoreService carCoreService;

	@Override
	public boolean importData(
			BCnMandant aMandant,
			List<T> aCarList,
			BCiGlobalDialogCarData aGlobalCarData,
			StringBuilder aViolationCollector) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCarDAO carDAO = daoManager.getCarDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcMandantEO mandantEO = systemDAO.getMandant(aMandant);

		for (T car : aCarList) {
			BCiDialogDataIdentification dataIdentification;
			if (car instanceof BCiDialogDataIdentification) {
				dataIdentification = (BCiDialogDataIdentification) car;
			}
			else {
				getLogger().warn("[SKIPPED] The car identification is missing!");
				continue;
			}

			BCnExternalDialogDataIdentificationType dataIdentificationType = dataIdentification.getDataIdentificationType();
			if (BCnExternalDialogDataIdentificationType.NO_DATA.equals(dataIdentificationType)) {
				Date exportDate = resolveExportDate(car);
				if (exportDate != null) {
					aGlobalCarData.setExportDate(exportDate);
				}
				/* Skipped because of no relevant data */
				continue;
			}

			String carIdentification = dataIdentification.getCarIdentification();
			if (carIdentification == null) {
				getLogger().warn("[SKIPPED] The car identification is missing!");
				continue;
			}

			BCcExternalCarEO externalCarEO = findExternalCar(mandantEO.getMandantId(), car);

			BCnExternalDialogDataOperationType operationType = dataIdentification.getOperationType();
			if (BCnExternalDialogDataOperationType.DELETE.equals(operationType)) {
				if (externalCarEO != null) {
					boolean possibleToDelete = resolveIsPossibleToDeleteCar(dataIdentification);
					if (possibleToDelete) {
						boolean referenced = carDAO.resolveIsExternalCarReferenced(externalCarEO.getExternalCarId());
						if (!referenced) {
							carDAO.deleteExternalCar(externalCarEO);
						}
					}
				}
				continue;
			}

			carIdentification = carIdentification + " (" + dataIdentification.getFileName() + ")";
			List<String> ident = Collections.singletonList(carIdentification);

			boolean isExternalCarValid;

			if (externalCarEO == null) {
				String orderNumber = resolveOrderNumber(car);
				if (orderNumber == null) {
					if (isOrderNumberSupported()) {
						getLogger().debug("[SKIPPED] The car order number is missing for the car [" + carIdentification + "]!");
					}
					continue;
				}

				String vin = resolveVin(car);
				BCcExternalCarEO externalCarByVinEO;
				if (vin != null) {
					externalCarByVinEO = carDAO.findExternalCar(mandantEO.getMandantId(), vin, null, null, null);
				}
				else {
					externalCarByVinEO = null;
				}

				String productionOrderNumber = resolveProductionOrderNumber(car);
				BCcExternalCarEO externalCarByProductionOrderNumberEO;
				if (productionOrderNumber != null) {
					externalCarByProductionOrderNumberEO = carDAO.findExternalCar(mandantEO.getMandantId(), null, null, productionOrderNumber, null);
				}
				else {
					externalCarByProductionOrderNumberEO = null;
				}

				String salesContractNumber = resolveSalesContractNumber(car);
				BCcExternalCarEO externalCarBySalesContractNumberEO;
				if (salesContractNumber != null) {
					externalCarBySalesContractNumberEO = carDAO.findExternalCar(mandantEO.getMandantId(), null, null, null, salesContractNumber);
				}
				else {
					externalCarBySalesContractNumberEO = null;
				}

				externalCarEO = new BCcExternalCarEO();
				externalCarEO.setMandant(mandantEO);
				externalCarEO.setOrderNumber(orderNumber);
				externalCarEO.setIgnoreDealer(false);

				fillExternalCarEO(externalCarEO, car, aGlobalCarData);
				isExternalCarValid = validateInsert(externalCarEO, ident, aViolationCollector);
				if (isExternalCarValid) {
					boolean insert = resolveExternalCarDuplicates(
							externalCarEO,
							null,
							externalCarByVinEO,
							externalCarByProductionOrderNumberEO,
							externalCarBySalesContractNumberEO,
							aViolationCollector);
					if (insert) {
						carDAO.insertExternalCar(externalCarEO);
					}
				}
			}
			else {
				Date globalExportDate = aGlobalCarData.getExportDate();
				Date carExportDate = externalCarEO.getExportDate();
				if ((globalExportDate != null) && (carExportDate != null)) {
					/* Check whether the external car record can be updated because of data age */
					if (carExportDate.after(globalExportDate)) {
						continue;
					}
				}

				String newOrderNumber = resolveOrderNumber(car);
				if ((newOrderNumber == null) && isOrderNumberSupported()) {
					boolean possibleToDeleteCar = resolveIsPossibleToDeleteCarWithoutOrderNumber(car);
					if (possibleToDeleteCar) {
						String message = "[DELETION REQUEST] The car order number is missing for the car [" + carIdentification
								+ "]! The car can't be no longer stored without the order number.";

						aViolationCollector.append("\n").append(message);
						getLogger().debug(message);

						deleteExternalCar(externalCarEO, aViolationCollector);
					}
					else {
						getLogger().debug(
								"[SKIPPED] The order number is missing for the car [" + carIdentification + "]! The update has been skipped!");
					}

					continue;
				}
				String newVin = resolveVin(car);
				String newProductionOrderNumber = resolveProductionOrderNumber(car);
				String newSalesContractNumber = resolveSalesContractNumber(car);

				String previousOrderNumber = externalCarEO.getOrderNumber();
				String previousVin = externalCarEO.getVin();
				String previousProductionOrderNumber = externalCarEO.getProductionOrderNumber();
				String previousSalesContractNumber = externalCarEO.getSalesContractNumber();

				BCcExternalCarEO externalCarByOrderNumberEO = null;
				BCcExternalCarEO externalCarByVinEO = null;
				BCcExternalCarEO externalCarByProductionOrderNumberEO = null;
				BCcExternalCarEO externalCarBySalesContractNumberEO = null;

				if (isOrderNumberSupported() && !BCsObjectUtils.objectsEqual(newOrderNumber, previousOrderNumber)) {
					externalCarByOrderNumberEO = carDAO.findExternalCar(mandantEO.getMandantId(), null, newOrderNumber, null, null);
				}
				if ((newVin != null) && !BCsObjectUtils.objectsEqual(newVin, previousVin)) {
					externalCarByVinEO = carDAO.findExternalCar(mandantEO.getMandantId(), newVin, null, null, null);
				}
				if ((newProductionOrderNumber != null) && !BCsObjectUtils.objectsEqual(newProductionOrderNumber, previousProductionOrderNumber)) {
					externalCarByProductionOrderNumberEO = carDAO.findExternalCar(
							mandantEO.getMandantId(),
							null,
							null,
							newProductionOrderNumber,
							null);
				}
				if ((newSalesContractNumber != null) && !BCsObjectUtils.objectsEqual(newSalesContractNumber, previousSalesContractNumber)) {
					externalCarBySalesContractNumberEO = carDAO.findExternalCar(
							mandantEO.getMandantId(),
							null,
							null,
							null,
							newSalesContractNumber);
				}

				boolean carBonusApplicationUpdateRequired = fillExternalCarEO(externalCarEO, car, aGlobalCarData);
				isExternalCarValid = validateUpdate(externalCarEO, carDAO, ident, aViolationCollector);
				if (isExternalCarValid) {
					boolean externalCarExists = resolveExternalCarDuplicates(
							externalCarEO,
							externalCarByOrderNumberEO,
							externalCarByVinEO,
							externalCarByProductionOrderNumberEO,
							externalCarBySalesContractNumberEO,
							aViolationCollector);

					if (externalCarExists && carBonusApplicationUpdateRequired) {

						List<BCcCarBonusApplicationEO> carBonusApplicationList = carDAO.getCarBonusApplicationList(
								externalCarEO.getMandantId(),
								externalCarEO.getExternalCarId(),
								false);

						for (BCcCarBonusApplicationEO carBonusApplicationEO : carBonusApplicationList) {
							carCoreService.updateCarBonusApplicationData(carBonusApplicationEO.getCarBonusApplicationId());
						}
					}
				}
			}

			systemDAO.flush();
		}

		return true;
	}

	/**
	 * Finds the external car
	 *
	 * @param aMandantId the identifier of the mandant
	 * @param aCar the data identification
	 * @return the external car
	 */
	protected BCcExternalCarEO findExternalCar(BCcDataId aMandantId, T aCar) {
		BCiCarDAO carDAO = getDaoManager().getCarDAO();

		if (!(aCar instanceof BCiDialogDataIdentification)) {
			return null;
		}
		BCiDialogDataIdentification dataIdentification = (BCiDialogDataIdentification) aCar;

		BCnExternalDialogDataIdentificationType dataIdentificationType = dataIdentification.getDataIdentificationType();
		String carIdentification = dataIdentification.getCarIdentification();
		if (carIdentification == null) {
			throw new IllegalStateException("The car identification is missing!");
		}
		carIdentification = carIdentification.toUpperCase();

		String orderNumber = null;
		String vin = null;
		String productionOrderNumber = null;
		String salesContractNumber = null;

		if (BCnExternalDialogDataIdentificationType.VIN.equals(dataIdentificationType)) {
			if (carIdentification.length() == 6) {
				orderNumber = carIdentification;
			}
			else if (carIdentification.length() == 8) {
				salesContractNumber = carIdentification;
			}
			else if (carIdentification.length() == 17) {
				vin = carIdentification;
			}
		}
		else if (BCnExternalDialogDataIdentificationType.NO_VIN.equals(dataIdentificationType)) {
			if (carIdentification.length() == 17) {
				vin = carIdentification;
			}
			else {
				productionOrderNumber = carIdentification;
			}
		}

		BCcExternalCarEO externalCarEO;
		if ((vin == null) && (orderNumber == null) && (productionOrderNumber == null) && (salesContractNumber == null)) {
			externalCarEO = null;
		}
		else {
			externalCarEO = carDAO.findExternalCar(aMandantId, vin, orderNumber, productionOrderNumber, salesContractNumber);
		}
		if ((externalCarEO == null) && (orderNumber == null)) {
			orderNumber = resolveOrderNumber(aCar);
			if (orderNumber != null) {
				externalCarEO = carDAO.findExternalCar(aMandantId, null, orderNumber, null, null);
			}
		}
		return externalCarEO;
	}

	/**
	 * Resolves the external car duplicates
	 * @param aExternalCarEO the external car to be updated
	 * @param aExternalCarByOrderNumberEO the external car with the same order number
	 * @param aExternalCarByVinEO the external car with the same VIN
	 * @param aExternalCarByProductionOrderNumberEO the external car with the same production order
* 		number
	 * @param aExternalCarBySalesContractNumberEO the external car with the same sales contract number
	 * @param aViolationCollector the collector of violation messages
	 *
	 * @return external car duplicates
	 */
	protected boolean resolveExternalCarDuplicates(
			BCcExternalCarEO aExternalCarEO,
			BCcExternalCarEO aExternalCarByOrderNumberEO,
			BCcExternalCarEO aExternalCarByVinEO,
			BCcExternalCarEO aExternalCarByProductionOrderNumberEO,
			BCcExternalCarEO aExternalCarBySalesContractNumberEO,
			StringBuilder aViolationCollector) {

		BCiCarDAO carDAO = getDaoManager().getCarDAO();

		boolean evicted = false;

		if (aExternalCarByProductionOrderNumberEO != null) {
			if (BCsObjectUtils.objectsEqual(aExternalCarEO, aExternalCarByProductionOrderNumberEO)) {
				throw new IllegalStateException("The updated external car is the same as found duplicated car!");
			}

			BCcExternalCarEO olderExternalCarEO = resolveOlderExternalCar(aExternalCarEO, aExternalCarByProductionOrderNumberEO);
			if (BCsObjectUtils.objectsEqual(olderExternalCarEO, aExternalCarEO)) {
				aExternalCarEO.setProductionOrderNumber(null);
			}
			else {
				if (aExternalCarEO.getExternalCarId() != null) {
					carDAO.evict(aExternalCarEO);
				}
				evicted = true;

				aExternalCarByProductionOrderNumberEO.setProductionOrderNumber(null);
			}
		}

		if (aExternalCarBySalesContractNumberEO != null) {
			if (BCsObjectUtils.objectsEqual(aExternalCarEO, aExternalCarBySalesContractNumberEO)) {
				throw new IllegalStateException("The updated external car is the same as found duplicated car!");
			}

			BCcExternalCarEO olderExternalCarEO = resolveOlderExternalCar(aExternalCarEO, aExternalCarBySalesContractNumberEO);
			if (BCsObjectUtils.objectsEqual(olderExternalCarEO, aExternalCarEO)) {
				aExternalCarEO.setSalesContractNumber(null);
			}
			else {
				if (aExternalCarEO.getExternalCarId() != null) {
					carDAO.evict(aExternalCarEO);
				}
				evicted = true;

				aExternalCarBySalesContractNumberEO.setSalesContractNumber(null);
			}
		}


		if (aExternalCarByOrderNumberEO != null) {
			AtomicBoolean evictedValue = new AtomicBoolean(evicted);
			boolean externalCarExists = resolveExternalCarDuplicity(
					aExternalCarEO,
					aExternalCarByOrderNumberEO,
					aViolationCollector,
					evictedValue);
			if (!externalCarExists) {
				return false;
			}
			evicted = evictedValue.get();
		}

		if (aExternalCarByVinEO != null) {
			AtomicBoolean evictedValue = new AtomicBoolean(evicted);
			boolean externalCarExists = resolveExternalCarDuplicity(aExternalCarEO, aExternalCarByVinEO, aViolationCollector, evictedValue);
			if (!externalCarExists) {
				return false;
			}
			evicted = evictedValue.get();
		}

		if (evicted) {
			carDAO.flush();
			if (aExternalCarEO.getExternalCarId() != null) {
				carDAO.updateExternalCar(aExternalCarEO);
			}
		}

		if ((aExternalCarEO.getExternalCarId() != null) && ((aExternalCarByOrderNumberEO != null) || (aExternalCarByVinEO != null))) {
			carDAO.flush();

			List<BCcCarBonusApplicationEO> carBonusApplicationList = carDAO.getCarBonusApplicationList(
					aExternalCarEO.getMandantId(),
					aExternalCarEO.getExternalCarId(),
					null);

			getLogger().debug(
					"[DUPLICATION] Duplicated cars have been found and deleted. The CBAs [" + carBonusApplicationList.size() + "] for the car ["
							+ aExternalCarEO.getOrderNumber() + "] will be recalculated!");

			for (BCcCarBonusApplicationEO carBonusApplicationEO : carBonusApplicationList) {
				carCoreService.updateCarBonusApplicationData(carBonusApplicationEO.getCarBonusApplicationId());
			}
		}

		return true;
	}

	/**
	 * Resolves the external car duplicity
	 *
	 * @param aExternalCarEO the external car
	 * @param aDuplicatedExternalCarEO the duplicated external car
	 * @param aViolationCollector the violation collector
	 * @param aEvicted the evicted flag
	 * @return true if the external car still exists
	 */
	private boolean resolveExternalCarDuplicity(
			BCcExternalCarEO aExternalCarEO,
			BCcExternalCarEO aDuplicatedExternalCarEO,
			StringBuilder aViolationCollector,
			AtomicBoolean aEvicted) {
		if (BCsObjectUtils.objectsEqual(aExternalCarEO, aDuplicatedExternalCarEO)) {
			throw new IllegalStateException("The updated external car is the same as found duplicated car!");
		}

		BCcExternalCarEO olderExternalCarEO = resolveOlderExternalCar(aExternalCarEO, aDuplicatedExternalCarEO);

		if (!aEvicted.get()) {
			if (aExternalCarEO.getExternalCarId() != null) {
				BCiCarDAO carDAO = getDaoManager().getCarDAO();

				carDAO.evict(aExternalCarEO);
			}
			aEvicted.set(true);
		}

		if (BCsObjectUtils.objectsEqual(olderExternalCarEO, aExternalCarEO)) {
			if (aExternalCarEO.getExternalCarId() != null) {
				deleteExternalCar(aExternalCarEO, aViolationCollector);
			}
			return false;
		}
		else {
			deleteExternalCar(aDuplicatedExternalCarEO, aViolationCollector);
		}

		return true;
	}

	/**
	 * Deletes the external car
	 *
	 * @param aExternalCarEO the external car
	 * @param aViolationCollector the collector of the violation messages
	 */
	protected void deleteExternalCar(BCcExternalCarEO aExternalCarEO, StringBuilder aViolationCollector) {

		BCiCarDAO carDAO = getDaoManager().getCarDAO();

		String registrationDateValue = aExternalCarEO.getRegistrationDate() == null ? null : BCsCommonUtils.formatShortDate(
				aExternalCarEO.getRegistrationDate(),
				LocaleContextHolder.getTimeZone(),
				LocaleContextHolder.getLocale());

		String message = "The car [" + aExternalCarEO.getOrderNumber() + ", " + aExternalCarEO.getVin() + ", " + registrationDateValue
				+ "] has been deleted!";

		List<BCcCarBonusApplicationEO> carBonusApplicationList = carDAO.getCarBonusApplicationList(
				aExternalCarEO.getMandantId(),
				aExternalCarEO.getExternalCarId(),
				null);

		if (!carBonusApplicationList.isEmpty()) {
			Date currentDate = BCsDateTimeUtils.createCurrentDate();

			getLogger().debug(
					"[DELETION] Update of the associated CBAs [" + carBonusApplicationList.size() + "] with the external car ["
							+ aExternalCarEO.getExternalCarId() + "]!");

			/* ... and recalculate the car bonus applications */
			for (BCcCarBonusApplicationEO carBonusApplicationEO : carBonusApplicationList) {
				if (carBonusApplicationEO.getCarBonusApplicationExportLog() != null) {
					throw new IllegalStateException("The car bonus application [" + carBonusApplicationEO.getCarBonusApplicationId()
							+ "] with the external car [" + aExternalCarEO.getExternalCarId() + "] has been already exported. The car can't be deleted!");
				}

				carBonusApplicationEO.setExternalCar(null);

				BCcCarBonusApplicationLogEO carBonusApplicationLogEO = new BCcCarBonusApplicationLogEO();
				carBonusApplicationLogEO.setCarBonusApplication(carBonusApplicationEO);
				carBonusApplicationLogEO.setReferenceDate(currentDate);
				carBonusApplicationLogEO.setDescription(message);

				carDAO.insertCarBonusApplicationLog(carBonusApplicationLogEO);

				carCoreService.updateCarBonusApplicationState(carBonusApplicationEO.getCarBonusApplicationId());
			}
			carDAO.flush();
		}

		aViolationCollector.append("\n").append("[DELETED] ").append(message);
		getLogger().debug("[DELETED] " + message);

		carDAO.deleteExternalCar(aExternalCarEO);
		carDAO.flush();
	}

	/**
	 * Indicates whether the data contains the order number field
	 *
	 * @return <code>true</code> if the order number field is supported; <code>false</code> otherwise
	 */
	protected abstract boolean isOrderNumberSupported();

	/**
	 * Resolves the order number
	 *
	 * @param aCar the source data
	 * @return the order number
	 */
	protected abstract String resolveOrderNumber(T aCar);

	/**
	 * Resolves the VIN
	 *
	 * @param aCar the source data
	 * @return the VIN
	 */
	protected String resolveVin(T aCar) {
		if (aCar instanceof BCiDialogDataIdentification) {
			BCiDialogDataIdentification dataIdentification = (BCiDialogDataIdentification) aCar;

			String carIdentification = dataIdentification.getCarIdentification();
			if (carIdentification.length() == 17) {
				return carIdentification.toUpperCase();
			}
		}
		return null;
	}

	/**
	 * Resolves the production order number
	 *
	 * @param aCar the source data
	 * @return the production order number
	 */
	protected abstract String resolveProductionOrderNumber(T aCar);

	/**
	 * Resolves the sales contract number
	 *
	 * @param aCar the source data
	 * @return the sales contract number
	 */
	protected abstract String resolveSalesContractNumber(T aCar);

	/**
	 * Resolves the export date
	 *
	 * @param aCar the car data
	 * @return the export date
	 */
	protected abstract Date resolveExportDate(T aCar);

	/**
	 * Parses "export date"
	 *
	 * @param aDateValue the date value
	 * @return the export
	 */
	protected Date parseExportDate(String aDateValue) {

		try {
			Date exportDate = BCsDateUtils.parseDate(aDateValue, new String[] {
					"yyyyMMdd"
			}, LocaleContextHolder.getLocale(), LocaleContextHolder.getTimeZone());
			return exportDate;
		}
		catch (Exception ex) {
			return null;
		}
	}

	/**
	 * Resolves the external car which is older
	 *
	 * @param aExternalCarEO1 the external car #1
	 * @param aExternalCarEO2 the external car #2
	 * @return the external car
	 */
	protected BCcExternalCarEO resolveOlderExternalCar(BCcExternalCarEO aExternalCarEO1, BCcExternalCarEO aExternalCarEO2) {
		Date exportDate1 = aExternalCarEO1.getExportDate();
		Date exportDate2 = aExternalCarEO2.getExportDate();

		if (exportDate1 == null || exportDate2 == null) {
			return null;
		}

		if (exportDate1.before(exportDate2)) {
			return aExternalCarEO1;
		}
		else {
			return aExternalCarEO2;
		}
	}

	/**
	 * Resolves whether the car can be deleted or NOT
	 *
	 * @param aDataIdentification the car data identification
	 * @return <code>true</code> if the car can be deleted; <code>false</code> otherwise
	 */
	protected abstract boolean resolveIsPossibleToDeleteCar(BCiDialogDataIdentification aDataIdentification);

	/**
	 * Resolves whether the car without order number can be deleted or not
	 *
	 * @param aCar the data data
	 * @return <code>true</code> if the car can be deleted; <code>false</code> otherwise
	 */
	protected abstract boolean resolveIsPossibleToDeleteCarWithoutOrderNumber(T aCar);

	/**
	 * Fills external car EO
	 *
	 * @param aExternalCarEO the EO to fill
	 * @param aCar Source data
	 * @param aGlobalCarData The global car data
	 * @return true if the changes are relevant for associated car bonus application updates
	 */
	protected abstract boolean fillExternalCarEO(BCcExternalCarEO aExternalCarEO, T aCar, BCiGlobalDialogCarData aGlobalCarData);

	/**
	 * Fills external car EO (LCDV code data)
	 *
	 * @param aExternalCarEO the EO to fill
	 * @param aCarLcdvCode Source data
	 */
	protected void fillExternalCarLcdvCodeEO(BCcExternalCarEO aExternalCarEO, BCiDialogCarLcdvCode aCarLcdvCode) {

		aExternalCarEO.setCarLineCode(aCarLcdvCode.getCarLineCode());
		aExternalCarEO.setCarBodyCode(aCarLcdvCode.getCarBodyCode());
		aExternalCarEO.setCarDesignCode(aCarLcdvCode.getCarDesignCode());
		aExternalCarEO.setCarEngineType(aCarLcdvCode.getCarEngineType());
		aExternalCarEO.setCarGearType(aCarLcdvCode.getCarGearType());
		aExternalCarEO.setCarCountryCode(aCarLcdvCode.getCarCountryCode());
		aExternalCarEO.setCarCustomerSegment(aCarLcdvCode.getCarCustomerSegment());
		aExternalCarEO.setCarModelYear(aCarLcdvCode.getCarModelYear());
		aExternalCarEO.setCarModelYearVersion(aCarLcdvCode.getCarModelYearVersion());
		aExternalCarEO.setCarExternalEquipment(aCarLcdvCode.getCarExternalEquipment());
		aExternalCarEO.setCarExternalColourCode(aCarLcdvCode.getCarExternalColourCode());
		aExternalCarEO.setCarInternalEquipment(aCarLcdvCode.getCarInternalEquipment());
		aExternalCarEO.setCarInternalColourCode(aCarLcdvCode.getCarInternalColourCode());
	}

}
