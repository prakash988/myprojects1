package com.bcpraha.prj.psafs.bl.core.extsys.psabank;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.prj.psafs.bl.common.BCsCommonConsts;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalBankProductDeletionType;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.core.car.BCiCarCoreService;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCcExternalCommonImportProvider;
import com.bcpraha.prj.psafs.bl.core.extsys.psabank.product.BCiPsaBankProduct;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.car.BCiCarDAO;
import com.bcpraha.prj.psafs.dal.dao.dealer.BCiDealerDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarBonusApplicationBankProductEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarBonusApplicationEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcExternalBankProductEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMandantEO;

/**
 * <p>
 * Title: {@link BCcExternalPsaBankImportProvider}
 * </p>
 * <p>
 * Description: External PSA bank import provider implementation
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 3/20/2019 8:34 AM
 */
@Service
public class BCcExternalPsaBankImportProvider extends BCcExternalCommonImportProvider implements BCiExternalPsaBankImportProvider {

	@Autowired
	private BCiCarCoreService carCoreService;

	@Override
	public List<BCcDataId> importData(
			List<BCiPsaBankProduct> aPsaBankProductList,
			StringBuilder aViolationCollector,
			Map<BCnMandant, Integer> aMandantEntryCountMap) {

		if (aPsaBankProductList == null || aPsaBankProductList.isEmpty()) {
			return Collections.emptyList();
		}

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiCarDAO carDAO = daoManager.getCarDAO();

		List<String> bankProductNumberList = aPsaBankProductList.stream().map(BCiPsaBankProduct::getBankProductNumber).collect(Collectors.toList());

		Map<String, BCcExternalBankProductEO> externalBankProductMap = systemDAO.getExternalBankProductMap(bankProductNumberList);

		Date currentDate = BCsDateTimeUtils.createCurrentDate();

		Set<BCcCarBonusApplicationEO> carBonusApplicationSet = new HashSet<>();
		List<BCcDataId> externalBankProductIdList = new ArrayList<>();

		List<BCcExternalBankProductEO> externalBankProductList = new ArrayList<>();
		Set<String> bankProductNumberSet = new HashSet<>();
		Set<String> vinSet = new HashSet<>();
		Set<BCcDataId> externalBankProductIdSet = new HashSet<>();

		for (BCiPsaBankProduct psaBankProduct : aPsaBankProductList) {

			BCnMandant mandant = resolveMandant(psaBankProduct.getDealerNumber());

			List<String> ident = Collections.singletonList(psaBankProduct.getBankProductNumber());

			BCcExternalBankProductEO externalBankProductEO = externalBankProductMap.get(psaBankProduct.getBankProductNumber());

			boolean externalBankProductChanged = false;

			if (externalBankProductEO == null) {
				if (psaBankProduct.isDeleted()) {
					continue;
				}
				BCcMandantEO mandantEO = systemDAO.getMandant(mandant);

				externalBankProductEO = new BCcExternalBankProductEO();
				externalBankProductEO.setMandant(mandantEO);
				externalBankProductEO.setUpdateEnabled(true);
				externalBankProductEO.setDeleted(false);
				externalBankProductEO.setBankProductDeletionType(null);

				fillExternalBankProductEO(externalBankProductEO, psaBankProduct);

				boolean isValid = validateInsert(externalBankProductEO, ident, aViolationCollector);
				if (isValid) {
					externalBankProductEO = systemDAO.insertExternalBankProduct(externalBankProductEO);
					externalBankProductChanged = true;
				}
			}
			else if (externalBankProductEO.isUpdateEnabled()) {
				externalBankProductChanged = resolveExternalBankProductChanged(externalBankProductEO, psaBankProduct);
				fillExternalBankProductEO(externalBankProductEO, psaBankProduct);
				boolean isValid = validateUpdate(externalBankProductEO, systemDAO, ident, aViolationCollector);
				if (!isValid) {
					externalBankProductChanged = false;
				}
			}
			aMandantEntryCountMap.merge(mandant, 1, Integer::sum);

			if (externalBankProductChanged) {

				externalBankProductList.add(externalBankProductEO);
				externalBankProductIdSet.add(externalBankProductEO.getExternalBankProductId());
				bankProductNumberSet.add(externalBankProductEO.getBankProductNumber());

				String vin = externalBankProductEO.getVin();
				if (StringUtils.isNotEmpty(vin)) {
					vinSet.add(vin);
				}
			}

			BCcDataId externalBankProductId = externalBankProductEO.getExternalBankProductId();
			if (externalBankProductId != null && externalBankProductEO.getInvoiceDate() == null) {
				externalBankProductIdList.add(externalBankProductId);
			}

		}

		Map<String, List<BCcCarBonusApplicationEO>> carBonusApplicationByVinMap;
		if (vinSet.isEmpty()) {
			carBonusApplicationByVinMap = Collections.emptyMap();
		}
		else {
			carBonusApplicationByVinMap = carDAO.getCarBonusApplicationByVinMap(null, vinSet, false);
		}

		Map<String, List<BCcCarBonusApplicationEO>> carBonusApplicationByBankProductNumberMap;
		if (bankProductNumberSet.isEmpty()) {
			carBonusApplicationByBankProductNumberMap = Collections.emptyMap();
		}
		else {
			carBonusApplicationByBankProductNumberMap = carDAO.getCarBonusApplicationByBankProductNumberMap(
					bankProductNumberSet,
					false);
		}

		Map<BCcDataId, BCcCarBonusApplicationBankProductEO> carBonusApplicationBankProductMap;
		if (externalBankProductIdSet.isEmpty()) {
			carBonusApplicationBankProductMap = Collections.emptyMap();
		}
		else {
			carBonusApplicationBankProductMap = carDAO.getCarBonusApplicationBankProductMap(externalBankProductIdSet);
		}

		for (BCcExternalBankProductEO externalBankProductEO : externalBankProductList) {

			Set<BCcCarBonusApplicationEO> affectedCarBonusApplicationSet =
					BCsCommonUtils.logExecutionTime(
							() -> resolveAffectedCarBonusApplicationSet(
									externalBankProductEO,
									carBonusApplicationByVinMap,
									carBonusApplicationByBankProductNumberMap,
									carBonusApplicationBankProductMap),
							"PSA BANK IMPORT - resolveAffectedCarBonusApplicationSet",
							getLogger());

			if (externalBankProductEO.isDeleted() && externalBankProductEO.isUpdateEnabled()
					&& BCnExternalBankProductDeletionType.CALCULATED.equals(externalBankProductEO.getBankProductDeletionType())) {

				if (externalBankProductEO.getInvoiceDate() != null) {
					externalBankProductEO.setDeleted(false);
					externalBankProductEO.setBankProductDeletionType(null);
				}
				else {
					for (BCcCarBonusApplicationEO carBonusApplicationEO : affectedCarBonusApplicationSet) {
						if (resolveBankProductActivation(carBonusApplicationEO, currentDate)) {
							externalBankProductEO.setDeleted(false);
							externalBankProductEO.setBankProductDeletionType(null);
							break;
						}
					}
				}
			}
			carBonusApplicationSet.addAll(affectedCarBonusApplicationSet);
		}

		systemDAO.flush();

		if (!carBonusApplicationSet.isEmpty()) {
			BCsCommonUtils.logExecutionTime(
					() -> {
						carBonusApplicationSet.forEach(aCarBonusApplication -> carCoreService.updateCarBonusApplicationData(aCarBonusApplication.getCarBonusApplicationId()));
						return null;
					},
					"PSA BANK IMPORT - updateCarBonusApplicationData - number of CBAs  = [" + carBonusApplicationSet.size() + "]",
					getLogger());
		}

		return externalBankProductIdList;
	}

	@Override
	public void afterImport(Set<BCcDataId> aImportedExternalBankProductIdSet) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiCarDAO carDAO = daoManager.getCarDAO();

		List<BCcExternalBankProductEO> externalBankProductList = systemDAO.getExternalBankProductList(null, false, false);

		Set<BCcDataId> carBonusApplicationIdSet = new HashSet<>();
		Date currentDate = BCsDateTimeUtils.createCurrentDate();
		for (BCcExternalBankProductEO externalBankProductEO : externalBankProductList) {

			BCcCarBonusApplicationBankProductEO carBonusApplicationBankProductEO = carDAO.findCarBonusApplicationBankProduct(
					externalBankProductEO.getExternalBankProductId());
			BCcCarBonusApplicationEO carBonusApplicationEO =
					carBonusApplicationBankProductEO == null ? null : carBonusApplicationBankProductEO.getCarBonusApplication();

			if (aImportedExternalBankProductIdSet.contains(externalBankProductEO.getExternalBankProductId())) {
				if (!resolveBankProductActivation(carBonusApplicationEO, currentDate)) {
					continue;
				}
			}

			if (carBonusApplicationEO != null) {
				carBonusApplicationIdSet.add(carBonusApplicationEO.getCarBonusApplicationId());
			}
			externalBankProductEO.setDeleted(true);
			externalBankProductEO.setBankProductDeletionType(BCnExternalBankProductDeletionType.CALCULATED);
		}

		for (BCcDataId carBonusApplicationId : carBonusApplicationIdSet) {
			carCoreService.updateCarBonusApplicationData(carBonusApplicationId);
		}
	}

	private BCnMandant resolveMandant(String aDealerNumber) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiDealerDAO dealerDAO = daoManager.getDealerDAO();

		BCnMandant mandant = null;

		if (aDealerNumber != null) {
			String dealerNumberSubstring = aDealerNumber.substring(1);
			if (aDealerNumber.startsWith("1")) {
				mandant = BCnMandant.PEUGEOT;
			}
			else if (aDealerNumber.startsWith("2")) {
				mandant = BCnMandant.DS;
				BCcMandantEO mandantEO = systemDAO.getMandant(mandant);
				BCcDealerEO dealerEO = dealerDAO.findDealer(mandantEO.getMandantId(), dealerNumberSubstring);
				if (dealerEO == null) {
					mandant = BCnMandant.CITROEN;

				}
			}
		}

		return mandant;
	}

	private boolean resolveBankProductActivation(
			BCcCarBonusApplicationEO aCarBonusApplicationEO,
			Date aCurrentDate) {

		BCcExternalCarEO externalCarEO = aCarBonusApplicationEO == null ? null : aCarBonusApplicationEO.getExternalCar();
		Date registrationDate = externalCarEO == null ? null : externalCarEO.getRegistrationDate();
		if (registrationDate == null
				|| BCsDateTimeUtils.daysCountBetween(registrationDate, aCurrentDate)
				<= BCsCommonConsts.BANK_PRODUCT_DEACTIVATION_REGISTRATION_DATE_DIFFERENCE_IN_DAYS) {
			return false;
		}
		return true;
	}

	private Set<BCcCarBonusApplicationEO> resolveAffectedCarBonusApplicationSet(
			BCcExternalBankProductEO aExternalBankProductEO,
			Map<String, List<BCcCarBonusApplicationEO>> aCarBonusApplicationByVinMap,
			Map<String, List<BCcCarBonusApplicationEO>> aCarBonusApplicationByBankProductNumberMap,
			Map<BCcDataId, BCcCarBonusApplicationBankProductEO> aCarBonusApplicationBankProductMap) {

		if (aExternalBankProductEO == null) {
			return Collections.emptySet();
		}

		Set<BCcCarBonusApplicationEO> affectedCarBonusApplicationSet = new HashSet<>();

		List<BCcCarBonusApplicationEO> bPNCarBonusApplicationList = aCarBonusApplicationByBankProductNumberMap.get(aExternalBankProductEO.getBankProductNumber());
		if (bPNCarBonusApplicationList != null) {
			affectedCarBonusApplicationSet.addAll(bPNCarBonusApplicationList);
		}

		String vin = aExternalBankProductEO.getVin();
		if (StringUtils.isNotEmpty(vin)) {
			List<BCcCarBonusApplicationEO> vinCarBonusApplicationList = aCarBonusApplicationByVinMap.get(vin);
			if (vinCarBonusApplicationList != null) {
				affectedCarBonusApplicationSet.addAll(vinCarBonusApplicationList);
			}
		}

		BCcCarBonusApplicationBankProductEO carBonusApplicationBankProductEO = aCarBonusApplicationBankProductMap.get(aExternalBankProductEO.getExternalBankProductId());
		if (carBonusApplicationBankProductEO != null) {
			affectedCarBonusApplicationSet.add(carBonusApplicationBankProductEO.getCarBonusApplication());
		}

		return affectedCarBonusApplicationSet;
	}

	/**
	 * Resolves whether the car bonus application payment has changed or not
	 *
	 * @param aExternalBankProductEO external bank product EO
	 * @param aPsaBankProduct the PSA bank product
	 * @return <code>true</code> if the external bank product has changed
	 */
	private boolean resolveExternalBankProductChanged(
			BCcExternalBankProductEO aExternalBankProductEO,
			BCiPsaBankProduct aPsaBankProduct) {

		Logger logger = getLogger();

		if (!BCsObjectUtils.objectsEqual(
				aExternalBankProductEO.getCustomerContractUsageTypes(),
				aPsaBankProduct.getCustomerContractUsageTypes())) {

			if (logger.isDebugEnabled()) {
				logger.debug("The bank product [" + aPsaBankProduct.getBankProductNumber() + "] has changed. CustomerContractUsageTypes: old ["
						+ aExternalBankProductEO.getCustomerContractUsageTypes() + "] new [" + aPsaBankProduct.getCustomerContractUsageTypes() + "].");
			}

			return true;
		}

		if (!BCsCommonUtils.bigDecimalsEqual(aExternalBankProductEO.getAmount(), aPsaBankProduct.getAmount())) {

			if (logger.isDebugEnabled()) {
				logger.debug("The bank product [" + aPsaBankProduct.getBankProductNumber() + "] has changed. Amount: old ["
						+ aExternalBankProductEO.getAmount() + "] new [" + aPsaBankProduct.getAmount() + "].");
			}

			return true;
		}

		if (!BCsObjectUtils.objectsEqual(aExternalBankProductEO.getInvoiceDate(), aPsaBankProduct.getInvoiceDate())) {

			if (logger.isDebugEnabled()) {
				logger.debug("The bank product [" + aPsaBankProduct.getBankProductNumber() + "] has changed. InvoiceDate: old ["
						+ aExternalBankProductEO.getInvoiceDate() + "] new [" + aPsaBankProduct.getInvoiceDate() + "].");
			}

			return true;
		}

		if (!BCsObjectUtils.objectsEqual(aExternalBankProductEO.getVin(), aPsaBankProduct.getVin())) {

			if (logger.isDebugEnabled()) {
				logger.debug("The bank product [" + aPsaBankProduct.getBankProductNumber() + "] has changed. Vin: old ["
						+ aExternalBankProductEO.getVin() + "] new [" + aPsaBankProduct.getVin() + "].");
			}

			return true;
		}

		if (aPsaBankProduct.isDeleted() != aExternalBankProductEO.isDeleted()) {

			if (logger.isDebugEnabled()) {
				logger.debug("The bank product [" + aPsaBankProduct.getBankProductNumber() + "] has changed. Deleted flag: old ["
						+ aExternalBankProductEO.isDeleted() + "] new [" + aPsaBankProduct.isDeleted() + "].");
			}

			return true;
		}

		if (aExternalBankProductEO.isDeleted()
				&& BCnExternalBankProductDeletionType.CALCULATED.equals(aExternalBankProductEO.getBankProductDeletionType())) {

			if (logger.isDebugEnabled()) {
				logger.debug("The already deleted bank product [" + aPsaBankProduct.getBankProductNumber() + "] has appeared again.");
			}

			return true;
		}

		return false;
	}

	/**
	 * Fills the external bank product EO
	 *
	 * @param aExternalBankProductEO EO to fill
	 * @param aPsaBankProduct the PSA bank product
	 */
	private void fillExternalBankProductEO(BCcExternalBankProductEO aExternalBankProductEO, BCiPsaBankProduct aPsaBankProduct) {

		aExternalBankProductEO.setBankProductNumber(aPsaBankProduct.getBankProductNumber());
		aExternalBankProductEO.setCampaignName(aPsaBankProduct.getCampaignName());
		aExternalBankProductEO.setDealerNumber(aPsaBankProduct.getDealerNumber());
		aExternalBankProductEO.setVin(aPsaBankProduct.getVin());
		aExternalBankProductEO.setRequestDate(
				aPsaBankProduct.getRequestDate() == null ? BCsDateTimeUtils.createCurrentDate() : aPsaBankProduct.getRequestDate());
		aExternalBankProductEO.setBankProductCode(aPsaBankProduct.getBankProductCode());
		aExternalBankProductEO.setBankProductName(
				aPsaBankProduct.getBankProductName() == null ? aPsaBankProduct.getBankProductCode() : aPsaBankProduct.getBankProductName());
		aExternalBankProductEO.setCustomerContractUsageTypes(aPsaBankProduct.getCustomerContractUsageTypes());
		aExternalBankProductEO.setInvoiceDate(aPsaBankProduct.getInvoiceDate());
		aExternalBankProductEO.setAmount(aPsaBankProduct.getAmount());

		if (aPsaBankProduct.isDeleted()) {
			aExternalBankProductEO.setDeleted(true);
			aExternalBankProductEO.setBankProductDeletionType(BCnExternalBankProductDeletionType.CANCELLATION);
		}
		else {
			if (BCnExternalBankProductDeletionType.CANCELLATION.equals(aExternalBankProductEO.getBankProductDeletionType())) {
				aExternalBankProductEO.setDeleted(false);
				aExternalBankProductEO.setBankProductDeletionType(null);
			}
		}
	}
}
