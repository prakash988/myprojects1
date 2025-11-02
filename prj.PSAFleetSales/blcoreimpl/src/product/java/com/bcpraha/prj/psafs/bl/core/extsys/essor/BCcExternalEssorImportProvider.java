package com.bcpraha.prj.psafs.bl.core.extsys.essor;

import java.math.BigDecimal;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Supplier;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarBonusApplicationPaymentType;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.core.car.BCiCarCoreService;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCcExternalCommonImportProvider;
import com.bcpraha.prj.psafs.bl.core.extsys.essor.payment.BCiEssorPayment;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.car.BCiCarDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarBonusApplicationEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarBonusApplicationPaymentEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractCarModelBonusEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractPeriodEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMandantEO;

/**
 * <p>
 * Title: {@link BCcExternalEssorImportProvider}
 * </p>
 * <p>
 * Description: External ESSOR import provider implementation
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author jan.milota
 * @version $Rev$
 * @date 12. 12. 2013 10:45:42
 */
@Service
public class BCcExternalEssorImportProvider extends BCcExternalCommonImportProvider implements BCiExternalEssorImportProvider {

	@Autowired
	private BCiCarCoreService carCoreService;

	@Override
	public boolean importData(BCnMandant aMandant, List<BCiEssorPayment> aEssorPaymentList, StringBuilder aViolationCollector) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCarDAO carDAO = daoManager.getCarDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcMandantEO mandantEO = systemDAO.getMandant(aMandant);

		Set<String> supportedOperationTypeSet = resolveSupportedOperationTypeSet(aMandant);

		Set<String> vinSet = new HashSet<>();
		Set<String> paymentIdentSet = new HashSet<>();
		for (BCiEssorPayment essorPayment : aEssorPaymentList) {

			String paymentIdent = essorPayment.getNumRef();
			String vin = essorPayment.getVin();
			String operationTypeCode = essorPayment.getTypeOper();

			if (!supportedOperationTypeSet.contains(operationTypeCode)) {
				getLogger().info(
						"[SKIPPED] The type of operation [" + operationTypeCode + "] is not supported! PaymentIdent: [" + paymentIdent + "]");
				continue;
			}

			vinSet.add(vin);
			paymentIdentSet.add(paymentIdent);
		}

		if (vinSet.isEmpty()) {
			return true;
		}

		Map<String, List<BCcCarBonusApplicationEO>> carBonusApplicationMap =
				BCsCommonUtils.logExecutionTime(
						() -> carDAO.getCarBonusApplicationByVinMap(mandantEO.getMandantId(), vinSet, false),
						"ESSOR IMPORT - getCarBonusApplicationMap - number of VINs  = [" + vinSet.size() + "]",
						getLogger());

		String[] paymentIdents = paymentIdentSet.toArray(new String[0]);
		Map<String, BCcCarBonusApplicationPaymentEO> paymentMap =
				BCsCommonUtils.logExecutionTime(
						() -> carDAO.getCarBonusApplicationPaymentMap(paymentIdents),
						"ESSOR IMPORT - getCarBonusApplicationPaymentMap - number of paymetIdents  = [" + paymentIdents.length + "]",
						getLogger());

		Set<BCcCustomerContractEO> affectedCustomerContractSet = new HashSet<>();

		for (BCiEssorPayment essorPayment : aEssorPaymentList) {

			String paymentIdent = essorPayment.getNumRef();
			String vin = essorPayment.getVin();
			String operationTypeCode = essorPayment.getTypeOper();

			if (!supportedOperationTypeSet.contains(operationTypeCode)) {
				continue;
			}

//			BCcCarBonusApplicationPaymentEO paymentEO = carDAO.findCarBonusApplicationPayment(paymentIdent);
			BCcCarBonusApplicationPaymentEO paymentEO = paymentMap.get(paymentIdent);

			List<BCcCarBonusApplicationEO> carBonusApplicationList;
			boolean updateContracts;

			List<String> dataIdent = Collections.singletonList(paymentIdent);
			boolean isPaymentValid;

			Supplier<List<BCcCarBonusApplicationEO>> carBonusApplicationListSupplier = () -> carBonusApplicationMap.getOrDefault(
					vin,
					Collections.emptyList());

			if (paymentEO == null) {
				carBonusApplicationList = BCsCommonUtils.logExecutionTime(
						carBonusApplicationListSupplier,
						"ESSOR IMPORT - getCarBonusApplicationList VIN = [" + vin + "]",
						getLogger());

				if (carBonusApplicationList.isEmpty()) {
					getLogger().warn(
							"[SKIPPED] Cannot create the payment - the car bonus application has not been found! PaymentIdent: [" + paymentIdent + "]");

					updateContracts = true;
				}
				else if (carBonusApplicationList.size() > 1) {
					getLogger().warn(
							"[SKIPPED] Cannot create the payment - the external car with the payment's VIN is connected to multiple car bonus applications! PaymentIdent: ["
									+ paymentIdent + "]");

					updateContracts = true;
				}
				else {
					BCcCarBonusApplicationEO carBonusApplicationEO = carBonusApplicationList.get(0);

					paymentEO = new BCcCarBonusApplicationPaymentEO();
					paymentEO.setCarBonusApplication(carBonusApplicationEO);
					paymentEO.setExternalPaymentIdent(paymentIdent);
					fillCarBonusApplicationPaymentEO(paymentEO, essorPayment);

					isPaymentValid = validateInsert(paymentEO, dataIdent, aViolationCollector);
					if (isPaymentValid) {
						paymentEO = carDAO.insertCarBonusApplicationPayment(paymentEO);
					}
					updateContracts = isPaymentValid;

					carCoreService.updateCarBonusApplicationState(carBonusApplicationEO.getCarBonusApplicationId());
				}
			}
			else {
				BCcCarBonusApplicationEO paymentCarBonusApplicationEO = paymentEO.getCarBonusApplication();
				BCcExternalCarEO externalCarEO = paymentCarBonusApplicationEO.getExternalCar();
				String externalCarVin = externalCarEO == null ? null : externalCarEO.getVin();

				boolean paymentChanged = resolveCarBonusApplicationPaymentChanged(paymentEO, essorPayment);

				if (paymentChanged || vin == null || !vin.equalsIgnoreCase(externalCarVin)) {
					carBonusApplicationList = BCsCommonUtils.logExecutionTime(
							carBonusApplicationListSupplier,
							"ESSOR IMPORT - getCarBonusApplicationList VIN = [" + vin + "]",
							getLogger());

					if (carBonusApplicationList.isEmpty()) {
						getLogger().warn("[DELETED] The car bonus application has not been found! PaymentIdent: [" + paymentIdent + "]");
						carDAO.deleteCarBonusApplicationPayment(paymentEO);

						updateContracts = true;
					}
					else if (carBonusApplicationList.size() > 1) {
						getLogger().warn(
								"[DELETED] The external car with the payment's VIN is connected to multiple car bonus applications! PaymentIdent: ["
										+ paymentIdent + "]");
						carDAO.deleteCarBonusApplicationPayment(paymentEO);

						updateContracts = true;
					}
					else {
						BCcCarBonusApplicationEO carBonusApplicationEO = carBonusApplicationList.get(0);

						if (!BCsObjectUtils.objectsEqual(carBonusApplicationEO, paymentCarBonusApplicationEO)) {

							getLogger().warn(
									"[SWAPPED] The car bonus application found for the payment's VIN differs from the car bonus application associated with the payment! PaymentIdent: ["
											+ paymentIdent + "]");

							paymentCarBonusApplicationEO.getCarBonusApplicationPaymentCollection().remove(paymentEO);
							paymentEO.setCarBonusApplication(carBonusApplicationEO);
							carBonusApplicationEO.getCarBonusApplicationPaymentCollection().add(paymentEO);

							carCoreService.updateCarBonusApplicationState(carBonusApplicationEO.getCarBonusApplicationId());
						}

						if (paymentChanged) {
							fillCarBonusApplicationPaymentEO(paymentEO, essorPayment);
							validateUpdate(paymentEO, carDAO, dataIdent, aViolationCollector);
						}

						updateContracts = paymentChanged;
					}

					carCoreService.updateCarBonusApplicationState(paymentCarBonusApplicationEO.getCarBonusApplicationId());
				}
				else {
					carBonusApplicationList = Collections.emptyList();
					updateContracts = false;
				}
			}

			if (updateContracts) {
				getLogger().debug("ESSOR IMPORT update contracts for VIN = [" + vin + "]");

				for (BCcCarBonusApplicationEO carBonusApplicationEO : carBonusApplicationList) {
					BCcCustomerContractEO customerContractEO = resolveCustomerContract(carBonusApplicationEO);
					affectedCustomerContractSet.add(customerContractEO);
				}
				if (paymentEO != null) {
					BCcCustomerContractEO customerContractEO =
							resolveCustomerContract(paymentEO.getCarBonusApplication());
					affectedCustomerContractSet.add(customerContractEO);
				}

			}

		}

		/* Update of all applications of all affected contracts */
		BCsCommonUtils.logExecutionTime(() -> {

			for (BCcCustomerContractEO customerContractEO : affectedCustomerContractSet) {
				if (customerContractEO.isAdvertisingSubsidySupported()) {
					List<BCcCarBonusApplicationEO> carBonusApplicationList = carDAO.getCarBonusApplicationList(
							customerContractEO.getCustomerContractId(),
							null);
					for (BCcCarBonusApplicationEO carBonusApplicationEO : carBonusApplicationList) {
						carBonusApplicationEO.setAdvertisingSubsidyExportRequired(true);
					}
				}
			}

			return null;
		}, "ESSOR IMPORT - Update of all applications of all affected contracts ", getLogger());

		return true;
	}

	/**
	 * Resolves whether the car bonus application payment has changed or not
	 *
	 * @param aCarBonusApplicationPaymentEO the payment EO
	 * @param aEssorPayment the ESSOR payment
	 * @return <code>true</code> if the car bonus application payment has changed
	 */
	private boolean resolveCarBonusApplicationPaymentChanged(
			BCcCarBonusApplicationPaymentEO aCarBonusApplicationPaymentEO,
			BCiEssorPayment aEssorPayment) {

		BigDecimal amount = resolveCarBonusApplicationPaymentAmount(aEssorPayment);

		if (!BCsObjectUtils.objectsEqual(aCarBonusApplicationPaymentEO.getActionCode(), aEssorPayment.getCodeOper())) {
			return true;
		}
		if (!BCsObjectUtils.objectsEqual(aCarBonusApplicationPaymentEO.getActionDescription(), aEssorPayment.getLibOper())) {
			return true;
		}
		if (!BCsObjectUtils.objectsEqual(aCarBonusApplicationPaymentEO.getAmount(), amount)) {
			return true;
		}
		if (!BCsCommonUtils.bigDecimalsEqual(aCarBonusApplicationPaymentEO.getCarPrice(), aEssorPayment.getKndNetto())) {
			return true;
		}
		if (!BCsObjectUtils.objectsEqual(aCarBonusApplicationPaymentEO.getDealerNumber(), aEssorPayment.getClient())) {
			return true;
		}
		if (!BCsObjectUtils.objectsEqual(aCarBonusApplicationPaymentEO.getInvoiceDate(), aEssorPayment.getDateDGar())) {
			return true;
		}
		if (!BCsObjectUtils.objectsEqual(aCarBonusApplicationPaymentEO.getInvoiceNumber(), aEssorPayment.getRechNr())) {
			return true;
		}
		if (!BCsObjectUtils.objectsEqual(aCarBonusApplicationPaymentEO.getPaymentDate(), aEssorPayment.getTagesDat())) {
			return true;
		}
		if (!BCsObjectUtils.objectsEqual(aCarBonusApplicationPaymentEO.getPaymentNumber(), aEssorPayment.getBelegNr())) {
			return true;
		}

		return false;

	}

	/**
	 * Fills the car bonus application payment EO
	 *
	 * @param aCarBonusApplicationPaymentEO the payment EO
	 * @param aEssorPayment the ESSOR payment
	 */
	private void fillCarBonusApplicationPaymentEO(
			BCcCarBonusApplicationPaymentEO aCarBonusApplicationPaymentEO,
			BCiEssorPayment aEssorPayment) {

		BCcMandantEO mandantEO = aCarBonusApplicationPaymentEO.getCarBonusApplication().getMandant();

		BigDecimal amount = resolveCarBonusApplicationPaymentAmount(aEssorPayment);
		BCnCarBonusApplicationPaymentType paymentType = resolveCarBonusApplicationPaymentType(mandantEO.getMandant(), aEssorPayment);

		aCarBonusApplicationPaymentEO.setActionCode(aEssorPayment.getCodeOper());
		aCarBonusApplicationPaymentEO.setActionDescription(aEssorPayment.getLibOper());
		aCarBonusApplicationPaymentEO.setAmount(amount);
		aCarBonusApplicationPaymentEO.setCarPrice(aEssorPayment.getKndNetto());
		aCarBonusApplicationPaymentEO.setDealerNumber(aEssorPayment.getClient());
		aCarBonusApplicationPaymentEO.setInvoiceDate(aEssorPayment.getDateDGar());
		aCarBonusApplicationPaymentEO.setInvoiceNumber(aEssorPayment.getRechNr());
		aCarBonusApplicationPaymentEO.setPaymentDate(aEssorPayment.getTagesDat());
		aCarBonusApplicationPaymentEO.setPaymentNumber(aEssorPayment.getBelegNr());
		aCarBonusApplicationPaymentEO.setPaymentType(paymentType);
		aCarBonusApplicationPaymentEO.setExternalPaymentCreatedAt(aEssorPayment.getErstellt());
	}

	/**
	 * Resolves the car bonus application payment amount
	 *
	 * @param aEssorPayment the essor payment
	 * @return the amount
	 */
	private BigDecimal resolveCarBonusApplicationPaymentAmount(BCiEssorPayment aEssorPayment) {

		String bookingType = aEssorPayment.getIndDeCr();
		bookingType = bookingType == null ? null : bookingType.toUpperCase();

		BigDecimal amount = aEssorPayment.getMontant();
		amount = amount == null ? null
				: (("C".equals(bookingType) && amount.signum() < 0) || ("D".equals(bookingType) && amount.signum() > 0) ? amount.negate() : amount);

		return amount;
	}

	/**
	 * Resolves the car bonus application payment type
	 *
	 * @param aMandant the mandant
	 * @param aEssorPayment the essor payment
	 * @return the payment type
	 */
	private BCnCarBonusApplicationPaymentType resolveCarBonusApplicationPaymentType(BCnMandant aMandant, BCiEssorPayment aEssorPayment) {

		String codeOper = aEssorPayment.getCodeOper();

		if (BCnMandant.PEUGEOT.equals(aMandant)) {
			if ("19BMX003".equals(codeOper) || "20BMX003".equals(codeOper) || "21BMX003".equals(codeOper) || "22BMX003".equals(codeOper)) {
				return BCnCarBonusApplicationPaymentType.ADVERTISING_SUBSIDY;
			}
			else if ("19PROFLEET".equals(codeOper) || "20PROFLEET".equals(codeOper) || "21PROFLEET".equals(codeOper) || "22PROFLEET".equals(codeOper)) {
				return BCnCarBonusApplicationPaymentType.CUSTOMER_CONTRACT;
			}
		}
		else if (BCnMandant.CITROEN.equals(aMandant)) {
			if ("WKZGCI2019".equals(codeOper) || "WKZGCI2020".equals(codeOper) || "WKZGCI2021".equals(codeOper) || "WKZGCI2022".equals(codeOper)) {
				return BCnCarBonusApplicationPaymentType.ADVERTISING_SUBSIDY;
			}
			else if ("PROFLC2019".equals(codeOper) || "PROFLC2020".equals(codeOper) || "PROFLC2021".equals(codeOper) || "PROFLC2022".equals(codeOper)) {
				return BCnCarBonusApplicationPaymentType.CUSTOMER_CONTRACT;
			}
		}
		else if (BCnMandant.DS.equals(aMandant)) {
			if ("WKZGDS2019".equals(codeOper) || "WKZGDS2020".equals(codeOper) || "WKZGDS2021".equals(codeOper) || "WKZGDS2022".equals(codeOper)) {
				return BCnCarBonusApplicationPaymentType.ADVERTISING_SUBSIDY;
			}
			else if ("PROFLD2019".equals(codeOper) || "PROFLD2020".equals(codeOper) || "PROFLD2021".equals(codeOper) || "PROFLD2022".equals(codeOper)) {
				return BCnCarBonusApplicationPaymentType.CUSTOMER_CONTRACT;
			}
		}
		else {
			throw new IllegalStateException("Unknown mandant [" + aMandant + "]!");
		}
		return BCnCarBonusApplicationPaymentType.UNKNOWN;
	}

	/**
	 * Resolves the related customer contract from the car bonus application
	 *
	 * @param aCarBonusApplicationEO the car bonus application
	 * @return the customer contract
	 */
	private BCcCustomerContractEO resolveCustomerContract(BCcCarBonusApplicationEO aCarBonusApplicationEO) {
		BCcCustomerContractCarModelBonusEO customerContractCarModelBonusEO = aCarBonusApplicationEO.getCustomerContractCarModelBonus();
		BCcCustomerContractPeriodEO customerContractPeriodEO = customerContractCarModelBonusEO.getCustomerContractPeriod();
		return customerContractPeriodEO.getCustomerContract();
	}

	/**
	 * Resolves the supported operation types
	 *
	 * @param aMandant the mandant
	 * @return the operation types
	 */
	private Set<String> resolveSupportedOperationTypeSet(BCnMandant aMandant) {

		Set<String> supportedOperationTypeSet = new HashSet<>();

		if (BCnMandant.PEUGEOT.equals(aMandant)) {
			supportedOperationTypeSet.add("AU");
		}
		else if (BCnMandant.CITROEN.equals(aMandant) || BCnMandant.DS.equals(aMandant)) {
			supportedOperationTypeSet.add("FF");
			supportedOperationTypeSet.add("VJ");
		}
		else {
			throw new IllegalStateException("Unknown mandant [" + aMandant + "]!");
		}

		return supportedOperationTypeSet;
	}

}
