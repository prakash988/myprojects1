package com.bcpraha.prj.psafs.bl.core.customer;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Objects;
import java.util.Optional;
import java.util.Properties;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

import org.apache.commons.lang3.StringUtils;
import org.apache.poi.openxml4j.exceptions.InvalidFormatException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bcpraha.common.common.BCiDocumentOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.BCsStreamUtils;
import com.bcpraha.common.util.datamng.exception.BCxDataParserException;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.exception.BCxLocalizableException;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.BCxInvalidDataException;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerContractBonusType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerContractConditionTemplateType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerContractPeriodSplitStrategyType;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.core.car.BCiCarCoreService;
import com.bcpraha.prj.psafs.bl.core.common.BCcCommonCoreService;
import com.bcpraha.prj.psafs.bl.core.customer.contract.BCcContractConditionValidator;
import com.bcpraha.prj.psafs.bl.core.customer.contract.BCcCustomerContractBonusDataResolver;
import com.bcpraha.prj.psafs.bl.core.customer.contract.BCcCustomerContractBonusTypeResolver;
import com.bcpraha.prj.psafs.bl.core.customer.contract.BCiContractConditionBonusValue;
import com.bcpraha.prj.psafs.bl.core.customer.contract.BCiCustomerContractBonusData;
import com.bcpraha.prj.psafs.bl.core.customer.contract.BCiCustomerContractBonusDataResolver;
import com.bcpraha.prj.psafs.bl.core.customer.contract.BCiCustomerContractBonusTypeResolver;
import com.bcpraha.prj.psafs.bl.core.customer.contract.parser.BCcCarModelCodeKey;
import com.bcpraha.prj.psafs.bl.core.customer.contract.parser.BCcCarModelNameKey;
import com.bcpraha.prj.psafs.bl.core.customer.contract.parser.BCcCarModelSetCitroenDsContractConditionParser;
import com.bcpraha.prj.psafs.bl.core.customer.contract.parser.BCcCarModelSetPeugeot2ContractConditionParser;
import com.bcpraha.prj.psafs.bl.core.customer.contract.parser.BCcCarModelSetPeugeotContractConditionParser;
import com.bcpraha.prj.psafs.bl.core.customer.contract.parser.BCcCitroenContractConditionParser;
import com.bcpraha.prj.psafs.bl.core.customer.contract.parser.BCcContractConditionData;
import com.bcpraha.prj.psafs.bl.core.customer.contract.parser.BCcPeugeot2ContractConditionParser;
import com.bcpraha.prj.psafs.bl.core.customer.contract.parser.BCcPeugeotContractConditionParser;
import com.bcpraha.prj.psafs.bl.core.customer.contract.parser.BCiCarModelKey;
import com.bcpraha.prj.psafs.bl.core.customer.contract.parser.BCiContractConditionData;
import com.bcpraha.prj.psafs.bl.core.customer.contract.parser.BCiContractConditionParser;
import com.bcpraha.prj.psafs.bl.core.resource.BCsResourceUtils;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.car.BCiCarDAO;
import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoUtils;
import com.bcpraha.prj.psafs.dal.dao.customer.BCiCustomerDAO;
import com.bcpraha.prj.psafs.dal.dao.resource.BCiResourceDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelSetEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelSetItemEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractCarModelBonusAdvertisingSubsidyEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractCarModelBonusEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractConditionCarModelBonusEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractConditionCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractConditionEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractConditionSpecialBonusEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractConditionVolumeBonusEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractHistoryEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractPeriodEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractTypeEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractTypeGroupEO;
import com.bcpraha.prj.psafs.dal.eo.resource.BCcDocumentEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSystemConfigurationEO;

/**
 * <p>
 * Title: {@link BCcCustomerContractConditionCoreService}
 * </p>
 * <p>
 * Description: Customer contract condition service implementation.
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
 * @date Jul 18, 2014 10:53:59 AM
 */
@Service
public class BCcCustomerContractConditionCoreService extends BCcCommonCoreService implements BCiCustomerContractConditionCoreService {

	@Autowired
	private BCiCarCoreService carCoreService;

	public static final int BIG_DECIMAL_SCALE = 2;

	private static final BigDecimal DEPENDENT_VALUE_DIFFERENCE_OFFSET = new BigDecimal("0.01").setScale(
			BIG_DECIMAL_SCALE,
			RoundingMode.UP);
	private static final BigDecimal MAX_DISCOUNT = new BigDecimal("99.99").setScale(BIG_DECIMAL_SCALE, RoundingMode.UP);
	private static final BigDecimal MAX_CAR_COUNT = new BigDecimal("999.99").setScale(BIG_DECIMAL_SCALE, RoundingMode.UP);

	private Map<String, Boolean> createRecommendedDiscountMap(List<BCcCustomerContractTypeEO> aCustomerContractTypeList) {
		Map<String, Boolean> recommendedDiscountMap = new HashMap<>();
		for (BCcCustomerContractTypeEO customerContractType : aCustomerContractTypeList) {
			recommendedDiscountMap.put(
					customerContractType.getCustomerContractTypeName(),
					customerContractType.isDefaultDiscountRecommendedPerDefault());
		}
		return recommendedDiscountMap;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	public BCcDataId verifyCustomerContractConditions(BCnMandant aMandant, Date aValidSince, Date aValidUntil, BCcDataId aDocumentId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcDataId mandantId = systemDAO.getMandant(aMandant).getMandantId();
		List<BCcCustomerContractTypeEO> customerContractTypeList = customerDAO.getCustomerContractTypeList(
				mandantId,
				null,
				null,
				true,
				null,
				null);
		Map<BCcCustomerContractTypeEO, BCcCustomerContractConditionEO> lastCustomerContractConditionMap = resolveLastCustomerContractConditionMap(
				customerContractTypeList);

		Date newValidSince = BCsDateTimeUtils.resolveStartOfDay(
				aValidSince,
				LocaleContextHolder.getTimeZone(),
				LocaleContextHolder.getLocale());
		Date newValidUntil = BCsDateTimeUtils.resolveEndOfDay(aValidUntil, LocaleContextHolder.getTimeZone(), LocaleContextHolder.getLocale());
		Map<String, Boolean> recommendedDiscountMap = createRecommendedDiscountMap(customerContractTypeList);

		BCiContractConditionData<? extends BCiCarModelKey> parsedData = parseContractConditionData(
				aMandant,
				recommendedDiscountMap,
				aDocumentId);

		validateCustomerContractConditionDates(
				lastCustomerContractConditionMap.values(),
				newValidSince,
				newValidUntil,
				parsedData.getConditionMap().keySet());
		validateCarModelSet(mandantId, parsedData);

		BCiContractConditionData<? extends BCiCarModelKey> actualData = resolveActualContractConditionData(
				customerContractTypeList,
				lastCustomerContractConditionMap,
				parsedData.getCarModelKeyClass());

		BCiDocumentOTO documentOTO = new BCcContractConditionValidator().validateConditions(parsedData, actualData);

		BCcDocumentEO documentEO = BCsResourceUtils.insertDocument(daoManager, documentOTO, true);

		return documentEO.getDocumentId();
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	public void importCustomerContractConditions(BCnMandant aMandant, Date aValidSince, Date aValidUntil, BCcDataId aDocumentId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiCarDAO carDAO = daoManager.getCarDAO();
		BCiResourceDAO resourceDAO = daoManager.getResourceDAO();

		BCcDataId mandantId = systemDAO.getMandant(aMandant).getMandantId();
		List<BCcCustomerContractTypeEO> customerContractTypeList = customerDAO.getCustomerContractTypeList(
				mandantId,
				null,
				null,
				true,
				null,
				null
		);
		Map<BCcCustomerContractTypeEO, BCcCustomerContractConditionEO> lastCustomerContractConditionMap = resolveLastCustomerContractConditionMap(
				customerContractTypeList);

		Date newValidSince = BCsDateTimeUtils.resolveStartOfDay(
				aValidSince,
				LocaleContextHolder.getTimeZone(),
				LocaleContextHolder.getLocale());
		Date newValidUntil = BCsDateTimeUtils.resolveEndOfDay(aValidUntil, LocaleContextHolder.getTimeZone(), LocaleContextHolder.getLocale());
		Map<String, Boolean> recommendedDiscountMap = createRecommendedDiscountMap(customerContractTypeList);

		BCiContractConditionData<? extends BCiCarModelKey> parsedData = parseContractConditionData(
				aMandant,
				recommendedDiscountMap,
				aDocumentId);
		Map<String, ? extends Map<? extends BCiCarModelKey, Map<BigDecimal, BCiContractConditionBonusValue>>> conditionMap = parsedData.getConditionMap();

		validateCustomerContractConditionDates(lastCustomerContractConditionMap.values(), newValidSince, newValidUntil, conditionMap.keySet());
		validateCarModelSet(mandantId, parsedData);

		for (BCcCustomerContractTypeEO customerContractTypeEO : customerContractTypeList) {

			String contractTypeName = customerContractTypeEO.getCustomerContractTypeName();

			Map<? extends BCiCarModelKey, Map<BigDecimal, BCiContractConditionBonusValue>> carModelMap = conditionMap.remove(contractTypeName);

			if (carModelMap == null) {
				continue;
			}

			BCcCustomerContractConditionEO lastCustomerContractConditionEO = lastCustomerContractConditionMap.get(customerContractTypeEO);
			if (lastCustomerContractConditionEO != null) {

				Date lastValidUntil = lastCustomerContractConditionEO.getValidUntil();
				if (newValidSince.compareTo(lastValidUntil) <= 0) {
					lastValidUntil = BCsDateTimeUtils.add(newValidSince, -1);
					lastCustomerContractConditionEO.setValidUntil(lastValidUntil);
					customerDAO.flush();
				}
			}

			/* Default customer contract condition setting */
			BCnCustomerContractBonusType customerContractBonusType = customerContractTypeEO.getCustomerContractBonusType();
			boolean isCarCountRequired = customerContractTypeEO.isCarCountRequiredPerDefault();

			Integer recommendedMaximalCarCount = null;
			if (BCnCustomerContractBonusType.CAR_COUNT_DEPENDENT_BONUS.equals(customerContractBonusType)) {
				recommendedMaximalCarCount = 16;
			}

			String carModelSetCode = parsedData.getCarModelSetCode(contractTypeName);
			BCcCarModelSetEO carModelSetEO = null;
			if (StringUtils.isNotEmpty(carModelSetCode)) {
				carModelSetEO = carDAO.findCarModelSet(mandantId, carModelSetCode);

				if (carModelSetEO == null) {
					throw new BCxInvalidDataException("Invalid car model set code [" + carModelSetCode + "]!");
				}
			}

			BCcDocumentEO documentEO = resourceDAO.getDocument(aDocumentId);

			BCcCustomerContractConditionEO newCustomerContractConditionEO = new BCcCustomerContractConditionEO();
			newCustomerContractConditionEO.setCustomerContractType(customerContractTypeEO);
			newCustomerContractConditionEO.setDocument(documentEO);
			newCustomerContractConditionEO.setValidSince(newValidSince);
			newCustomerContractConditionEO.setValidUntil(newValidUntil);
			newCustomerContractConditionEO.setCarModelSet(carModelSetEO);
			newCustomerContractConditionEO.setNotUsedCarModelsAllowed(customerContractTypeEO.isNotUsedCarModelsAllowedPerDefault());
			newCustomerContractConditionEO.setCarCountRequired(isCarCountRequired);
			newCustomerContractConditionEO.setDefaultBonusShown(!isCarCountRequired);
			newCustomerContractConditionEO.setDefaultDiscountRecommended(customerContractTypeEO.isDefaultDiscountRecommendedPerDefault());
			newCustomerContractConditionEO.setRecommendedMaximalCarCount(recommendedMaximalCarCount);

			customerDAO.insertCustomerContractCondition(newCustomerContractConditionEO);

			/* Generation of the car model list including the bonus setting */
			insertCustomerContractConditionCarModelList(newCustomerContractConditionEO, parsedData, carModelMap);

			if (BCnCustomerContractBonusType.CAR_COUNT_DEPENDENT_BONUS.equals(customerContractBonusType)) {
				/* Generation of the default volume bonus configuration */
				generateDefaultCustomerContractConditionVolumeBonusList(newCustomerContractConditionEO);
			}

			if (lastCustomerContractConditionEO != null) {
				/* Copy the previous special bonus */
				copyPreviousCustomerContractConditionSpecialBonusList(lastCustomerContractConditionEO, newCustomerContractConditionEO);
			}
		}

		if (!conditionMap.isEmpty()) {
			Set<String> leftoverTypes = conditionMap.keySet();
			String typeNames = StringUtils.join(leftoverTypes.iterator(), ", ");
			throw new BCxInvalidDataException("The following contract types have not been found in the DB! [" + typeNames + "]");
		}
	}

	@Override
	public void splitCustomerContractPeriod(
			BCcDataId aCustomerContractPeriodId,
			BCnCustomerContractPeriodSplitStrategyType aCustomerContractPeriodSplitStrategyType,
			String aCarModelMapping) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcCustomerContractPeriodEO customerContractPeriodEO = customerDAO.getCustomerContractPeriod(aCustomerContractPeriodId, LockMode.NONE);
		BCcCustomerContractEO customerContractEO = customerContractPeriodEO.getCustomerContract();
		BCcCustomerContractHistoryEO lastCustomerContractHistoryEO = customerContractEO.getLastCustomerContractHistory();
		BCcCustomerContractTypeEO customerContractTypeEO = lastCustomerContractHistoryEO.getContractType();

		BCcSystemConfigurationEO systemConfigurationEO = systemDAO.getSystemConfiguration(customerContractTypeEO.getCustomerContractTypeGroup().getMandantId());
		Date customerContractPeriodSplitRequiredSince = systemConfigurationEO.getCustomerContractPeriodSplitRequiredSince();

		Date originalValidSince = customerContractPeriodEO.getValidSince();
		Date originalValidUntil = customerContractPeriodEO.getValidUntil();

		if (originalValidSince.before(customerContractPeriodSplitRequiredSince)) {
			return;
		}

		BCcCustomerContractConditionEO lastCustomerContractConditionEO = customerDAO.findLastCustomerContractCondition(customerContractTypeEO.getCustomerContractTypeId());

		List<BCcCustomerContractConditionEO> customerContractConditionList = customerDAO.resolveCustomerContractConditionList(
				customerContractTypeEO.getCustomerContractTypeId(),
				originalValidSince,
				originalValidUntil,
				null,
				null);

		if (customerContractConditionList.isEmpty()) {
			throw new IllegalStateException("Invalid customer contract period [" + aCustomerContractPeriodId
					+ "]! No customer contract condition exists!");
		}

		/* Split the periods */
		List<BCcCustomerContractPeriodEO> newCustomerContractPeriodList = new ArrayList<>(
				customerContractConditionList.size());

		boolean validCustomerContractPeriod = false;

		for (BCcCustomerContractConditionEO customerContractConditionEO : customerContractConditionList) {
			Date validSince = customerContractConditionEO.getValidSince();
			if (validSince.before(originalValidSince)) {
				validSince = originalValidSince;
			}

			Date validUntil = customerContractConditionEO.getValidUntil();
			if (validUntil.after(originalValidUntil)) {
				validUntil = originalValidUntil;
			}
			else {
				if (BCsObjectUtils.objectsEqual(customerContractConditionEO, lastCustomerContractConditionEO)) {
					validUntil = originalValidUntil;
				}
			}

			if (!BCsObjectUtils.objectsEqual(customerContractPeriodEO.getCustomerContractCondition(), customerContractConditionEO)) {

				BCcCustomerContractPeriodEO newCustomerContractPeriodEO = new BCcCustomerContractPeriodEO();
				newCustomerContractPeriodEO.setCustomerContract(customerContractEO);
				newCustomerContractPeriodEO.setCustomerContractCondition(customerContractConditionEO);
				newCustomerContractPeriodEO.setValidSince(validSince);
				newCustomerContractPeriodEO.setValidUntil(validUntil);

				customerDAO.insertCustomerContractPeriod(newCustomerContractPeriodEO);

				newCustomerContractPeriodList.add(newCustomerContractPeriodEO);
			}
			else {
				validCustomerContractPeriod = true;

				if (customerContractPeriodEO.getValidSince().before(validSince)) {
					customerContractPeriodEO.setValidSince(validSince);
				}

				if (customerContractPeriodEO.getValidUntil().after(validUntil)) {
					customerContractPeriodEO.setValidUntil(validUntil);
				}
			}
		}

		if (!validCustomerContractPeriod) {
			throw new IllegalStateException("The existing customer contract condition "
					+ customerContractPeriodEO.getCustomerContractCondition().getCustomerContractConditionId()
					+ " is no longer available for the customer contract period [" + aCustomerContractPeriodId + "]!");
		}

		if (newCustomerContractPeriodList.isEmpty()) {
			return;
		}

		BCnCustomerContractBonusType customerContractBonusType = customerContractTypeEO.getCustomerContractBonusType();
		BCiCustomerContractBonusTypeResolver customerContractBonusTypeResolver = BCcCustomerContractBonusTypeResolver.getResolver(
				customerContractBonusType);

		BCiCustomerContractBonusDataResolver customerContractBonusDataResolver = BCcCustomerContractBonusDataResolver.getResolver(
				aCustomerContractPeriodSplitStrategyType);

		Map<BCcCarModelEO, BCcCarModelEO> carModelPairMap = resolveCarModelMapping(
				customerContractPeriodEO,
				aCarModelMapping);

		/* Loading of available car models */
		Map<BCcCustomerContractPeriodEO, Map<BCcCarModelEO, BCcCustomerContractConditionCarModelEO>> customerContractPeriodCarModelMap = new HashMap<>();

		for (BCcCustomerContractPeriodEO newCustomerContractPeriodEO : newCustomerContractPeriodList) {

			BCcCustomerContractConditionEO customerContractConditionEO = newCustomerContractPeriodEO.getCustomerContractCondition();
			List<BCcCustomerContractConditionCarModelEO> customerContractConditionCarModelList = customerDAO.resolveCustomerContractConditionCarModelList(
					customerContractConditionEO.getCustomerContractConditionId(),
					newCustomerContractPeriodEO.getCustomerContractPeriodId());

			Set<BCcCarModelEO> carModelToReplaceSet = new HashSet<>(carModelPairMap.values());
			Map<BCcCarModelEO, BCcCustomerContractConditionCarModelEO> carModelMap = new HashMap<>();
			for (BCcCustomerContractConditionCarModelEO customerContractConditionCarModelEO : customerContractConditionCarModelList) {

				if (customerContractConditionCarModelEO.isActive()) {
					carModelMap.put(customerContractConditionCarModelEO.getCarModel(), customerContractConditionCarModelEO);
					carModelToReplaceSet.remove(customerContractConditionCarModelEO.getCarModel());
				}
			}

			if (!carModelToReplaceSet.isEmpty()) {

				String[] carModelCodes = carModelToReplaceSet.stream().map(BCcCarModelEO::getCarModelCode).toArray(String[]::new);

				String codes = StringUtils.join(carModelCodes, ",");

				throw new IllegalArgumentException("Customer contract period (id:[" + newCustomerContractPeriodEO.getCustomerContractPeriodId()
						+ "]) does not contain all car models, what should replace another car model! car model codes:[" + codes + "]");
			}

			customerContractPeriodCarModelMap.put(newCustomerContractPeriodEO, carModelMap);
		}

		/* Copy the customer contract car model bonus data */
		Collection<BCcCustomerContractCarModelBonusEO> customerContractCarModelBonusCollection = customerContractPeriodEO.getCustomerContractCarModelBonusCollection();

		List<BCcCustomerContractCarModelBonusEO> customerContractCarModelBonusList = new ArrayList<>(
				customerContractCarModelBonusCollection);
		customerContractCarModelBonusList.sort((aO1, aO2) -> {

			BCcCustomerContractConditionCarModelEO customerContractConditionCarModelEO1 = aO1.getCustomerContractConditionCarModel();
			BCcCustomerContractConditionCarModelEO customerContractConditionCarModelEO2 = aO2.getCustomerContractConditionCarModel();

			int result = customerContractConditionCarModelEO1.getSortOrder().compareTo(customerContractConditionCarModelEO2.getSortOrder());
			return result;
		});

		for (BCcCustomerContractCarModelBonusEO customerContractCarModelBonusEO : customerContractCarModelBonusList) {

			BCcCustomerContractConditionCarModelEO customerContractConditionCarModelEO = customerContractCarModelBonusEO.getCustomerContractConditionCarModel();
			BCcCarModelEO carModelEO = customerContractConditionCarModelEO.getCarModel();

			BigDecimal dependentValue = customerContractBonusTypeResolver.resolveDependentValue(customerContractCarModelBonusEO);

			BCcCustomerContractConditionCarModelBonusEO customerContractConditionCarModelBonusEO = customerContractBonusTypeResolver.findCustomerContractConditionCarModelBonus(
					customerContractConditionCarModelEO.getCustomerContractConditionCarModelId(),
					dependentValue,
					false);

			for (BCcCustomerContractPeriodEO newCustomerContractPeriodEO : newCustomerContractPeriodList) {

				BCcCustomerContractConditionEO customerContractConditionEO = newCustomerContractPeriodEO.getCustomerContractCondition();
				boolean carCountRequired = customerContractConditionEO.isCarCountRequired();

				Map<BCcCarModelEO, BCcCustomerContractConditionCarModelEO> carModelMap = customerContractPeriodCarModelMap.get(
						newCustomerContractPeriodEO);
				if (carModelMap == null) {
					throw new IllegalStateException("The car model map doesn't exist for the customer contract period ["
							+ newCustomerContractPeriodEO.getCustomerContractPeriodId() + "]!");
				}

				BCcCustomerContractConditionCarModelEO newCustomerContractConditionCarModelEO;
				if (customerContractConditionCarModelEO.getCustomerContractPeriod() != null) {
					Integer sortOrder = customerDAO.resolveMaximalCustomerContractConditionCarModelSortOrder(customerContractConditionEO.getCustomerContractConditionId());
					sortOrder = sortOrder == null ? 1 : sortOrder + 5;

					newCustomerContractConditionCarModelEO = new BCcCustomerContractConditionCarModelEO();
					newCustomerContractConditionCarModelEO.setCustomerContractCondition(customerContractConditionEO);
					newCustomerContractConditionCarModelEO.setCarModel(carModelEO);
					newCustomerContractConditionCarModelEO.setCustomerContractPeriod(newCustomerContractPeriodEO);
					newCustomerContractConditionCarModelEO.setActive(true);
					newCustomerContractConditionCarModelEO.setActionCode(customerContractConditionCarModelEO.getActionCode());
					newCustomerContractConditionCarModelEO.setSortOrder(sortOrder);

					customerDAO.insertCustomerContractConditionCarModel(newCustomerContractConditionCarModelEO);
				}
				else {
					BCcCarModelEO replacedCarModelEO = carModelPairMap.get(carModelEO);
					if (replacedCarModelEO != null) {
						carModelEO = replacedCarModelEO;
					}
					newCustomerContractConditionCarModelEO = carModelMap.remove(carModelEO);
					if (newCustomerContractConditionCarModelEO == null) {
						Set<BCcCarModelEO> carModelKeys = carModelMap.keySet();
						boolean carModelFound = false;
						for (BCcCarModelEO carModelKey : carModelKeys) {
							if (BCsCommonDaoUtils.resolveIsSameCarModel(carModelKey, carModelEO)) {
								carModelFound = true;
								newCustomerContractConditionCarModelEO = carModelMap.remove(carModelKey);
								break;
							}
						}
						if (!carModelFound) {
							continue;
						}
					}
				}

				BCcCustomerContractConditionCarModelBonusEO newCustomerContractConditionCarModelBonusEO = customerContractBonusTypeResolver.findCustomerContractConditionCarModelBonus(
						newCustomerContractConditionCarModelEO.getCustomerContractConditionCarModelId(),
						null,
						true);

				BigDecimal newDependentValue;
				if (newCustomerContractConditionCarModelBonusEO != null) {
					newDependentValue = newCustomerContractConditionCarModelBonusEO.getDependentValueFrom();
				}
				else {
					newDependentValue = customerContractBonusTypeResolver.resolveDependentValue(customerContractCarModelBonusEO);

					newCustomerContractConditionCarModelBonusEO = customerContractBonusTypeResolver.findCustomerContractConditionCarModelBonus(
							newCustomerContractConditionCarModelEO.getCustomerContractConditionCarModelId(),
							newDependentValue,
							false);
				}

				Integer newCarCount;
				BigDecimal newDiscount;
				if (BCnCustomerContractBonusType.DISCOUNT_DEPENDENT_BONUS.equals(customerContractBonusType)) {
					newCarCount = customerContractCarModelBonusEO.getCarCount();
					newDiscount = newDependentValue;
				}
				else if (BCnCustomerContractBonusType.CAR_COUNT_DEPENDENT_BONUS.equals(customerContractBonusType)) {
					newCarCount = newDependentValue == null ? customerContractCarModelBonusEO.getCarCount() : newDependentValue.intValue();
					newDiscount = customerContractCarModelBonusEO.getDiscount();
				}
				else {
					throw new IllegalArgumentException("Unknown customer contract bonus type [" + customerContractBonusType + "]!");
				}

				BCiCustomerContractBonusData customerContractBonusData = customerContractBonusDataResolver.resolveCustomerContractBonusData(
						customerContractCarModelBonusEO,
						customerContractConditionCarModelBonusEO,
						newCustomerContractConditionCarModelBonusEO,
						newCarCount,
						newDiscount);

				String newCarModelComment = customerContractBonusData.getCarModelComment();
				newCarCount = customerContractBonusData.getCarCount();
				newDiscount = customerContractBonusData.getDiscount();
				BigDecimal newBonus = customerContractBonusData.getBonus();
				BigDecimal newVolumeBonus = customerContractBonusData.getVolumeBonus();
				BigDecimal newActionBonus = customerContractBonusData.getActionBonus();
				String newBonusComment = customerContractBonusData.getBonusComment();

				if (carCountRequired && (newCarCount == null || newCarCount <= 0)) {
					newDiscount = null;
					newBonus = null;
					newActionBonus = null;
					newBonusComment = null;
				}

				BCcCustomerContractCarModelBonusEO newCustomerContractCarModelBonusEO = new BCcCustomerContractCarModelBonusEO();
				newCustomerContractCarModelBonusEO.setCustomerContractPeriod(newCustomerContractPeriodEO);
				newCustomerContractCarModelBonusEO.setCustomerContractConditionCarModel(newCustomerContractConditionCarModelEO);
				newCustomerContractCarModelBonusEO.setCarModelComment(newCarModelComment);
				newCustomerContractCarModelBonusEO.setCarCount(newCarCount);
				newCustomerContractCarModelBonusEO.setDiscount(newDiscount);
				newCustomerContractCarModelBonusEO.setBonus(newBonus);
				newCustomerContractCarModelBonusEO.setVolumeBonus(newVolumeBonus);
				newCustomerContractCarModelBonusEO.setActionBonus(newActionBonus);
				newCustomerContractCarModelBonusEO.setBonusComment(newBonusComment);
				newCustomerContractCarModelBonusEO.setAdvertisingSubsidy(customerContractCarModelBonusEO.getAdvertisingSubsidy());

				customerDAO.insertCustomerContractCarModelBonus(newCustomerContractCarModelBonusEO);

				Collection<BCcCustomerContractCarModelBonusAdvertisingSubsidyEO> customerContractCarModelBonusAdvertisingSubsidyCollection = customerContractCarModelBonusEO.getCustomerContractCarModelBonusAdvertisingSubsidyCollection();
				for (BCcCustomerContractCarModelBonusAdvertisingSubsidyEO customerContractCarModelBonusAdvertisingSubsidyEO : customerContractCarModelBonusAdvertisingSubsidyCollection) {

					BCcCustomerContractCarModelBonusAdvertisingSubsidyEO newCustomerContractCarModelBonusAdvertisingSubsidyEO = new BCcCustomerContractCarModelBonusAdvertisingSubsidyEO();
					newCustomerContractCarModelBonusAdvertisingSubsidyEO.setCustomerContractCarModelBonus(newCustomerContractCarModelBonusEO);
					newCustomerContractCarModelBonusAdvertisingSubsidyEO.setCustomerContractAdvertisingSubsidy(
							customerContractCarModelBonusAdvertisingSubsidyEO.getCustomerContractAdvertisingSubsidy());
					newCustomerContractCarModelBonusAdvertisingSubsidyEO.setAdvertisingSubsidy(customerContractCarModelBonusAdvertisingSubsidyEO.getAdvertisingSubsidy());

					customerDAO.insertCustomerContractCarModelBonusAdvertisingSubsidy(newCustomerContractCarModelBonusAdvertisingSubsidyEO);
				}
			}
		}

		for (BCcCustomerContractPeriodEO newCustomerContractPeriodEO : newCustomerContractPeriodList) {

			BCcCustomerContractConditionEO customerContractConditionEO = newCustomerContractPeriodEO.getCustomerContractCondition();
			if (!customerContractConditionEO.isNotUsedCarModelsAllowed()) {
				continue;
			}

			boolean carCountRequired = customerContractConditionEO.isCarCountRequired();
			Map<BCcCarModelEO, BCcCustomerContractConditionCarModelEO> carModelMap = customerContractPeriodCarModelMap.get(
					newCustomerContractPeriodEO);
			if (carModelMap == null) {
				throw new IllegalStateException("The car model map doesn't exist for the customer contract period ["
						+ newCustomerContractPeriodEO.getCustomerContractPeriodId() + "]!");
			}

			for (BCcCustomerContractConditionCarModelEO newCustomerContractConditionCarModelEO : carModelMap.values()) {

				BCcCustomerContractConditionCarModelBonusEO defaultCustomerContractConditionCarModelBonusEO = customerContractBonusTypeResolver.findCustomerContractConditionCarModelBonus(
						newCustomerContractConditionCarModelEO.getCustomerContractConditionCarModelId(),
						null,
						true);

				boolean insertNewCarModel = (customerContractEO.getGlobalAdvertisingSubsidy() != null)
						|| (defaultCustomerContractConditionCarModelBonusEO != null);

				if (insertNewCarModel) {
					BigDecimal newDiscount = null;
					BigDecimal newBonus = null;
					BigDecimal newActionBonus = null;

					if (defaultCustomerContractConditionCarModelBonusEO != null && !carCountRequired) {
						BigDecimal newDependentValue = defaultCustomerContractConditionCarModelBonusEO.getDependentValueFrom();
						newBonus = defaultCustomerContractConditionCarModelBonusEO.getBonus();
						newActionBonus = defaultCustomerContractConditionCarModelBonusEO.getActionBonus();

						if (BCnCustomerContractBonusType.DISCOUNT_DEPENDENT_BONUS.equals(customerContractBonusType)) {
							newDiscount = newDependentValue;
						}
						else if (BCnCustomerContractBonusType.CAR_COUNT_DEPENDENT_BONUS.equals(customerContractBonusType)) {
							newDiscount = null;
						}
						else {
							throw new IllegalArgumentException("Unknown customer contract bonus type [" + customerContractBonusType + "]!");
						}
					}

					BCcCustomerContractCarModelBonusEO newCustomerContractCarModelBonusEO = new BCcCustomerContractCarModelBonusEO();
					newCustomerContractCarModelBonusEO.setCustomerContractPeriod(newCustomerContractPeriodEO);
					newCustomerContractCarModelBonusEO.setCustomerContractConditionCarModel(newCustomerContractConditionCarModelEO);
					newCustomerContractCarModelBonusEO.setCarModelComment(null);
					newCustomerContractCarModelBonusEO.setCarCount(null);
					newCustomerContractCarModelBonusEO.setDiscount(newDiscount);
					newCustomerContractCarModelBonusEO.setBonus(newBonus);
					newCustomerContractCarModelBonusEO.setVolumeBonus(null);
					newCustomerContractCarModelBonusEO.setActionBonus(newActionBonus);
					newCustomerContractCarModelBonusEO.setBonusComment(null);
					newCustomerContractCarModelBonusEO.setAdvertisingSubsidy(customerContractEO.getGlobalAdvertisingSubsidy());

					customerDAO.insertCustomerContractCarModelBonus(newCustomerContractCarModelBonusEO);
				}
			}
		}

		customerDAO.flush();

		if (BCnCustomerContractBonusType.CAR_COUNT_DEPENDENT_BONUS.equals(customerContractBonusType)) {
			/* Update of the volume bonus */
			for (BCcCustomerContractPeriodEO newCustomerContractPeriodEO : newCustomerContractPeriodList) {
				updateCustomerContractPeriodVolumeBonus(newCustomerContractPeriodEO.getCustomerContractPeriodId());
			}
		}
	}

	private Map<BCcCarModelEO, BCcCarModelEO> resolveCarModelMapping(
			BCcCustomerContractPeriodEO aCustomerContractPeriodEO,
			String aCarModelMapping) {

		if (StringUtils.isEmpty(aCarModelMapping)) {
			return Collections.emptyMap();
		}

		Properties properties = new Properties();
		try {
			Reader inputStringReader = new StringReader(aCarModelMapping);
			properties.load(inputStringReader);
		}
		catch (IOException ex) {
			throw new IllegalArgumentException("Wrong format of carModelMapping!", ex);
		}

		if (properties.isEmpty()) {
			return Collections.emptyMap();
		}

		BCiCarDAO carDAO = getDaoManager().getCarDAO();

		BCcCustomerContractEO customerContractEO = aCustomerContractPeriodEO.getCustomerContract();
		BCcMandantEO mandantEO = customerContractEO.getDealer().getMandant();

		List<BCcCustomerContractConditionCarModelEO> customerContractConditionCarModelCollection = aCustomerContractPeriodEO.getCustomerContractCondition().getCustomerContractConditionCarModelCollection();

		Set<BCcCarModelEO> carModelSet = customerContractConditionCarModelCollection.stream()
				.map(BCcCustomerContractConditionCarModelEO::getCarModel)
				.collect(Collectors.toSet());

		Map<BCcCarModelEO, BCcCarModelEO> carModelMap = properties.entrySet().stream().map(aEntry -> {

			String key = aEntry.getKey().toString();
			String value = aEntry.getValue().toString();

			BCcCarModelEO carModelEO1 = carDAO.findCarModelByCode(mandantEO.getMandantId(), key);
			BCcCarModelEO carModelEO2 = carDAO.findCarModelByCode(mandantEO.getMandantId(), value);

			if (carModelEO1 == null) {
				throw new IllegalArgumentException("Car model with code[" + key + "], mandant[" + mandantEO.getMandantName() + "] does not exist!");
			}
			if (carModelEO2 == null) {
				throw new IllegalArgumentException(
						"Car model with code[" + value + "], mandant[" + mandantEO.getMandantName() + "] does not exist!");
			}
			if (BCnCarModelType.CUSTOM.equals(carModelEO1.getCarModelType())) {
				throw new IllegalArgumentException("Custom car model (code:[" + key + "]) can't be replaced!");
			}
			if (BCnCarModelType.CUSTOM.equals(carModelEO2.getCarModelType())) {
				throw new IllegalArgumentException("Car model can't be replaced by custom car model (code:[" + value + "])!");
			}
			if (!carModelSet.contains(carModelEO1)) {
				throw new IllegalArgumentException("Customer contract period(id:[" + aCustomerContractPeriodEO.getCustomerContractPeriodId()
						+ "]) must contain car model(code:[" + key + "]) what should be replaced!");
			}
			if (carModelSet.contains(carModelEO2)) {
				throw new IllegalArgumentException("Customer contract period(id:[" + aCustomerContractPeriodEO.getCustomerContractPeriodId()
						+ "]) can't contain car model(code:[" + value + "]) what should replace another car model!");
			}
			return new BCcCarModelEO[] { carModelEO1, carModelEO2 };
		}).collect(Collectors.toMap(aO -> aO[0], aO -> aO[1]));

		long districtValuesSize = carModelMap.values().stream().distinct().count();
		long valuesSize = carModelMap.size();

		if (districtValuesSize != valuesSize) {
			throw new IllegalArgumentException("Car model mapping must be unique!");
		}

		return carModelMap;
	}

	@Override
	public void updateCustomerContractPeriodVolumeBonus(BCcDataId aCustomerContractPeriodId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcCustomerContractPeriodEO customerContractPeriodEO = customerDAO.getCustomerContractPeriod(aCustomerContractPeriodId, LockMode.NONE);
		BCcCustomerContractConditionEO customerContractConditionEO = customerContractPeriodEO.getCustomerContractCondition();

		List<BCcCustomerContractConditionVolumeBonusEO> customerContractConditionVolumeBonusCollection = customerContractConditionEO.getCustomerContractConditionVolumeBonusCollection();
		boolean volumeBonusSupported = !customerContractConditionVolumeBonusCollection.isEmpty();

		Integer totalCarCount = null;

		Collection<BCcCustomerContractCarModelBonusEO> customerContractCarModelBonusCollection = customerContractPeriodEO.getCustomerContractCarModelBonusCollection();
		for (BCcCustomerContractCarModelBonusEO customerContractCarModelBonusEO : customerContractCarModelBonusCollection) {

			if (volumeBonusSupported) {
				Integer carCount = customerContractCarModelBonusEO.getCarCount();
				if (carCount == null) {
					customerContractCarModelBonusEO.setVolumeBonus(null);
				}
				else {
					totalCarCount = BCsCommonUtils.sumIntegers(totalCarCount, carCount);
				}
			}
			else {
				customerContractCarModelBonusEO.setVolumeBonus(null);
			}
		}

		if (volumeBonusSupported && (totalCarCount != null)) {
			BCcCustomerContractConditionVolumeBonusEO customerContractConditionVolumeBonusEO = customerDAO.findCustomerContractConditionVolumeBonus(
					customerContractConditionEO.getCustomerContractConditionId(),
					totalCarCount);

			BigDecimal volumeBonus = customerContractConditionVolumeBonusEO == null ? null : customerContractConditionVolumeBonusEO.getBonus();

			for (BCcCustomerContractCarModelBonusEO customerContractCarModelBonusEO : customerContractCarModelBonusCollection) {

				Integer carCount = customerContractCarModelBonusEO.getCarCount();
				if (carCount != null) {
					customerContractCarModelBonusEO.setVolumeBonus(volumeBonus);
				}
			}
		}
	}

	private void validateCustomerContractConditionDates(
			Collection<BCcCustomerContractConditionEO> aLastCustomerContractConditionCollection,
			Date aValidSince,
			Date aValidUntil,
			Set<String> aPresentContractTypeNameSet) {

		if (aValidSince == null || aValidUntil == null) {
			throw new IllegalArgumentException("The start and end dates have to be set!");
		}

		if (aValidSince.compareTo(aValidUntil) >= 0) {
			throw new IllegalArgumentException("The start date has to be smaller than the end date! startDate: [" + aValidSince + "], endDate: ["
					+ aValidUntil + "]");
		}

		for (BCcCustomerContractConditionEO lastCustomerContractCondition : aLastCustomerContractConditionCollection) {
			if (lastCustomerContractCondition != null) {
				String customerContractTypeName = lastCustomerContractCondition.getCustomerContractType().getCustomerContractTypeName();
				if ((aPresentContractTypeNameSet == null || aPresentContractTypeNameSet.contains(customerContractTypeName))
						&& aValidSince.compareTo(lastCustomerContractCondition.getValidSince()) < 0) {
					throw new BCxLocalizableException(
							BCsLocalizator.getText(BCrgPSAFSBundle.CUSTOMER_CONTRACT_CONDITIONSTARTDATEDATETOOBIGERROR),
							null);
				}
			}
		}
	}

	private <S extends BCiCarModelKey> void validateCarModelSet(
			BCcDataId aMandantId, BCiContractConditionData<S> aParsedData) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCarDAO carDAO = daoManager.getCarDAO();

		Map<String, Map<S, Map<BigDecimal, BCiContractConditionBonusValue>>> conditionMap = aParsedData.getConditionMap();

		for (Entry<String, Map<S, Map<BigDecimal, BCiContractConditionBonusValue>>> entry : conditionMap.entrySet()) {
			String contractTypeName = entry.getKey();
			Map<S, Map<BigDecimal, BCiContractConditionBonusValue>> carModelConditionMap = entry.getValue();

			String carModelSetCode = aParsedData.getCarModelSetCode(contractTypeName);
			if (StringUtils.isEmpty(carModelSetCode)) {
				continue;
			}

			BCcCarModelSetEO carModelSetEO = carDAO.findCarModelSet(aMandantId, carModelSetCode);
			if (carModelSetEO == null) {
				throw new BCxInvalidDataException("Cant find car model set [" + carModelSetCode + "]!");
			}

			if (!carModelSetEO.isActive()) {
				throw new IllegalStateException("The car model set [" + carModelSetEO.getCarModelSetId() + "] is not active!");
			}

			Set<S> expectedCarModelKeySet = carModelSetEO.getCarModelSetItemCollection().stream()
					.map(BCcCarModelSetItemEO::getCarModel)
					.map(e -> createCarModelKey(e, aParsedData.getCarModelKeyClass()))
					.collect(Collectors.toSet());

			Set<S> carModelKeySet = carModelConditionMap != null ? carModelConditionMap.keySet() : Collections.emptySet();

			for (S carModelKey : carModelKeySet) {
				if (!expectedCarModelKeySet.remove(carModelKey)) {
					throw new BCxInvalidDataException("The car model [" + carModelKey.getCarModelCode() + "/" + carModelKey.getCarModelName()
							+ " is not part of the car model set [" + carModelSetCode + "]");
				}
			}

			if (!expectedCarModelKeySet.isEmpty()) {
				String carModelInfo = expectedCarModelKeySet.stream().map(e -> e.getCarModelCode() + "/"
						+ e.getCarModelName()).collect(Collectors.joining(","));

				throw new BCxInvalidDataException(
						"The car models [" + carModelInfo + " missiong condition specification [" + carModelSetCode + "]");
			}
		}

	}

	private Map<BCcCustomerContractTypeEO, BCcCustomerContractConditionEO> resolveLastCustomerContractConditionMap(
			List<BCcCustomerContractTypeEO> aContractTypeList) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		Map<BCcCustomerContractTypeEO, BCcCustomerContractConditionEO> result = new HashMap<>();
		for (BCcCustomerContractTypeEO customerContractTypeEO : aContractTypeList) {
			BCcCustomerContractConditionEO lastCustomerContractConditionEO = customerDAO.findLastCustomerContractCondition(customerContractTypeEO.getCustomerContractTypeId());
			result.put(customerContractTypeEO, lastCustomerContractConditionEO);
		}

		return result;
	}

	private <S extends BCiCarModelKey> BCiContractConditionData<S> resolveActualContractConditionData(
			List<BCcCustomerContractTypeEO> aCustomerContractTypeList,
			Map<BCcCustomerContractTypeEO, BCcCustomerContractConditionEO> aLastCustomerContractConditionMap,
			Class<S> aCarModelKeyClass) {

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

		BCiContractConditionData<S> result = new BCcContractConditionData<>(aCarModelKeyClass);

		for (BCcCustomerContractTypeEO customerContractTypeEO : aCustomerContractTypeList) {

			BCcCustomerContractConditionEO customerContractConditionEO = aLastCustomerContractConditionMap.get(customerContractTypeEO);
			if (customerContractConditionEO == null) {
				continue;
			}

			String contractType = customerContractTypeEO.getCustomerContractTypeName();

			BCcCarModelSetEO carModelSetEO = customerContractConditionEO.getCarModelSet();
			if (carModelSetEO != null) {
				result.putCarModelSetCode(contractType, carModelSetEO.getCarModelSetCode());
			}

			List<BCcCustomerContractConditionCarModelEO> customerContractConditionCarModelList = customerDAO.resolveCustomerContractConditionCarModelList(
					customerContractConditionEO.getCustomerContractConditionId(),
					null);
			for (BCcCustomerContractConditionCarModelEO contractConditionCarModelEO : customerContractConditionCarModelList) {
				if (!contractConditionCarModelEO.isActive()) {
					continue;
				}

				BCcCarModelEO carModelEO = contractConditionCarModelEO.getCarModel();
				S carModelKey = createCarModelKey(carModelEO, aCarModelKeyClass);

				Collection<BCcCustomerContractConditionCarModelBonusEO> customerContractConditionCarModelBonusCollection = contractConditionCarModelEO.getCustomerContractConditionCarModelBonusCollection();
				for (BCcCustomerContractConditionCarModelBonusEO customerContractConditionCarModelBonusEO : customerContractConditionCarModelBonusCollection) {

					BigDecimal dependentValue = customerContractConditionCarModelBonusEO.getDependentValueFrom();
					BigDecimal bonus = customerContractConditionCarModelBonusEO.getBonus();
					BigDecimal actionBonus = customerContractConditionCarModelBonusEO.getActionBonus();
					boolean isDefault = customerContractConditionCarModelBonusEO.isDefault();

					String actionCode = null;
					BCcCustomerContractConditionCarModelEO customerContractConditionCarModelEO = customerContractConditionCarModelBonusEO.getCustomerContractConditionCarModel();
					if (customerContractConditionCarModelEO != null) {
						actionCode = customerContractConditionCarModelEO.getActionCode();
					}

					result.put(contractType, carModelKey, dependentValue, bonus, actionCode, actionBonus, isDefault);
				}
			}
		}

		return result;
	}

	private BCiContractConditionData<? extends BCiCarModelKey> parseContractConditionData(
			BCnMandant aMandant,
			Map<String, Boolean> aRecommendedDiscountMap,
			BCcDataId aDocumentId) {

		BCiDaoManager daoManager = getDaoManager();
		BCcDocumentEO documentEO = daoManager.getResourceDAO().getDocument(aDocumentId);

		byte[] binaryData = BCsCommonDaoUtils.decodeResourceBinaryData(documentEO.getResourceData());
		ByteArrayInputStream is = new ByteArrayInputStream(binaryData);

		try {
			Workbook workbook = WorkbookFactory.create(is);

			BCiContractConditionParser<? extends BCiCarModelKey> parser = createContractConditionParser(
					aMandant,
					aRecommendedDiscountMap,
					workbook
			);
			BCiContractConditionData<? extends BCiCarModelKey> data = parser.parse(workbook);
			return data;
		}
		catch (InvalidFormatException e) {
			throw new BCxDataParserException("The provided document is in wrong format!");
		}
		catch (IOException e) {
			throw new BCxDataParserException("The provided document could not have been opened!");
		}
		finally {
			BCsStreamUtils.closeStream(is);
		}
	}

	private BCiContractConditionParser<? extends BCiCarModelKey> createContractConditionParser(
			BCnMandant aMandant,
			Map<String, Boolean> aRecommendedDiscountMap, Workbook aWorkbook) {

		String parserCode = resolveContractConditionParserCode(aWorkbook);
		switch (aMandant) {
		case PEUGEOT:
			if (StringUtils.equalsIgnoreCase(parserCode, BCnCustomerContractConditionTemplateType.PEU_2.getTemplateCode())) {
				return new BCcPeugeot2ContractConditionParser();
			}
			else if (StringUtils.equalsIgnoreCase(parserCode, BCnCustomerContractConditionTemplateType.CAR_MODEL_SET_PEU_1.getTemplateCode())) {
				return new BCcCarModelSetPeugeotContractConditionParser();
			}
			else if (StringUtils.equalsIgnoreCase(parserCode, BCnCustomerContractConditionTemplateType.CAR_MODEL_SET_PEU_2.getTemplateCode())) {
				return new BCcCarModelSetPeugeot2ContractConditionParser(aRecommendedDiscountMap);
			}
			else {
				return new BCcPeugeotContractConditionParser();
			}
		case CITROEN:
			if (StringUtils.equalsIgnoreCase(parserCode, BCnCustomerContractConditionTemplateType.CAR_MODEL_SET_CIT.getTemplateCode())) {
				return new BCcCarModelSetCitroenDsContractConditionParser(aRecommendedDiscountMap);
			}
			else {
				return new BCcCitroenContractConditionParser();
			}
		case DS:
			if (StringUtils.equalsIgnoreCase(parserCode, BCnCustomerContractConditionTemplateType.CAR_MODEL_SET_DS.getTemplateCode())) {
				return new BCcCarModelSetCitroenDsContractConditionParser(aRecommendedDiscountMap);
			}
			else {
				throw new IllegalArgumentException("Unsupported parser [" + parserCode + "]");
			}
		default:
			throw new IllegalArgumentException("Unknown mandant! [" + aMandant + "]");
		}
	}

	private String resolveContractConditionParserCode(Workbook aWorkbook) {

		String parserCode = Optional.of(aWorkbook.getSheetAt(0))
				.map(sheet -> sheet.getRow(0))
				.map(row -> row.getCell(0))
				.filter(cell -> CellType.STRING.equals(cell.getCellTypeEnum()))
				.map(Cell::getStringCellValue)
				.map(StringUtils::trim)
				.orElse(null);

		return parserCode;
	}

	/**
	 * Inserts the list of car models for the customer contract conditions
	 *
	 * @param aCustomerContractConditionEO the customer contract condition EO
	 * @param aContractConditionData the contract condition data
	 * @param aCarModelMap the car model map for the customer contract condition
	 */
	private void insertCustomerContractConditionCarModelList(
			BCcCustomerContractConditionEO aCustomerContractConditionEO,
			BCiContractConditionData<? extends BCiCarModelKey> aContractConditionData,
			Map<? extends BCiCarModelKey, Map<BigDecimal, BCiContractConditionBonusValue>> aCarModelMap) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();
		BCiCarDAO carDAO = daoManager.getCarDAO();

		BCcCustomerContractTypeEO customerContractTypeEO = aCustomerContractConditionEO.getCustomerContractType();
		String contractTypeName = customerContractTypeEO.getCustomerContractTypeName();
		BCnCustomerContractBonusType customerContractBonusType = customerContractTypeEO.getCustomerContractBonusType();

		BCcCustomerContractTypeGroupEO customerContractTypeGroupEO = customerContractTypeEO.getCustomerContractTypeGroup();
		BCcDataId mandantId = customerContractTypeGroupEO.getMandantId();

		BigDecimal maxDependentValue;
		if (BCnCustomerContractBonusType.DISCOUNT_DEPENDENT_BONUS.equals(customerContractBonusType)) {
			maxDependentValue = MAX_DISCOUNT;
		}
		else if (BCnCustomerContractBonusType.CAR_COUNT_DEPENDENT_BONUS.equals(customerContractBonusType)) {
			maxDependentValue = MAX_CAR_COUNT;
		}
		else {
			throw new IllegalArgumentException("Unknown customer contract bonus type [" + customerContractBonusType + "]!");
		}

		int sortOrder = -5;

		for (Entry<? extends BCiCarModelKey, Map<BigDecimal, BCiContractConditionBonusValue>> carModelEntry : aCarModelMap.entrySet()) {

			sortOrder += 5;

			BCiCarModelKey carModelKey = carModelEntry.getKey();
			String carModelName = carModelKey.getCarModelName();

			String carModelCode = carModelKey.getCarModelCode();
			BCcCarModelEO carModelEO;
			if (StringUtils.isNotEmpty(carModelCode)) {
				carModelEO = carDAO.findCarModelByCode(mandantId, carModelCode);
			}
			else {
				carModelEO = carDAO.findLastCarModelByName(mandantId, carModelName);
			}

			if (carModelEO == null) {
				throw new BCxInvalidDataException("The car model [" + carModelName + " , " + carModelCode + "] has not been found in the DB!");
			}

			@SuppressWarnings("unchecked")
			String actionCode = ((BCiContractConditionData<BCiCarModelKey>) aContractConditionData).getActionCode(contractTypeName, carModelKey);

			BCcCustomerContractConditionCarModelEO newCustomerContractConditionCarModelEO = new BCcCustomerContractConditionCarModelEO();
			newCustomerContractConditionCarModelEO.setCustomerContractCondition(aCustomerContractConditionEO);
			newCustomerContractConditionCarModelEO.setCarModel(carModelEO);
			newCustomerContractConditionCarModelEO.setCustomerContractPeriod(null);
			newCustomerContractConditionCarModelEO.setActionCode(actionCode);
			newCustomerContractConditionCarModelEO.setSortOrder(sortOrder);
			newCustomerContractConditionCarModelEO.setActive(true);

			customerDAO.insertCustomerContractConditionCarModel(newCustomerContractConditionCarModelEO);

			Map<BigDecimal, BCiContractConditionBonusValue> dependentValueBonusMap = carModelEntry.getValue();

			BigDecimal dependentValueFrom = null;
			BigDecimal dependentValueTo = null;
			BCiContractConditionBonusValue bonus = null;

			for (Entry<BigDecimal, BCiContractConditionBonusValue> dependentValueBonusEntry : dependentValueBonusMap.entrySet()) {

				BigDecimal dependentValue = dependentValueBonusEntry.getKey();

				if (dependentValue == null || dependentValue.doubleValue() < 0) {
					getLog().info("The \"dependent value\" is missing! contractType: [" + contractTypeName + "], car model: [" + carModelName + "]");
					continue;
				}

				if (dependentValueFrom == null) {
					dependentValueFrom = dependentValue;
					bonus = dependentValueBonusEntry.getValue();
					continue;
				}

				if (bonus == null || bonus.getBonus() == null) {
					getLog().info(
							"Bonus is missing! contractType: [" + contractTypeName + "], car model: [" + carModelName + "], dipendent value: ["
									+ dependentValue + "]");
					continue;
				}

				dependentValueTo = dependentValue.subtract(DEPENDENT_VALUE_DIFFERENCE_OFFSET);

				BCcCustomerContractConditionCarModelBonusEO newCustomerContractConditionCarModelBonusEO = fillCustomerContractConditionCarModelBonusEO(
						new BCcCustomerContractConditionCarModelBonusEO(),
						newCustomerContractConditionCarModelEO,
						customerContractTypeEO,
						dependentValueFrom,
						dependentValueTo,
						bonus);

				customerDAO.insertCustomerContractConditionCarModelBonus(newCustomerContractConditionCarModelBonusEO);

				dependentValueFrom = dependentValue;
				bonus = dependentValueBonusEntry.getValue();
			}

			if (dependentValueTo != null && bonus != null && bonus.getBonus() != null && dependentValueTo.compareTo(maxDependentValue) < 0) {

				BCcCustomerContractConditionCarModelBonusEO newCustomerContractConditionCarModelBonusEO = fillCustomerContractConditionCarModelBonusEO(
						new BCcCustomerContractConditionCarModelBonusEO(),
						newCustomerContractConditionCarModelEO,
						customerContractTypeEO,
						dependentValueTo.add(DEPENDENT_VALUE_DIFFERENCE_OFFSET),
						maxDependentValue,
						bonus);

				customerDAO.insertCustomerContractConditionCarModelBonus(newCustomerContractConditionCarModelBonusEO);
			}
		}
	}

	private <S extends BCiCarModelKey> S createCarModelKey(BCcCarModelEO aCarModelEO, Class<S> aCarModelKeyClass) {

		S carModelKey;
		if (BCcCarModelNameKey.class.equals(aCarModelKeyClass)) {
			carModelKey = aCarModelKeyClass.cast(new BCcCarModelNameKey(aCarModelEO.getCarModelCode(), aCarModelEO.getCarModelName()));
		}
		else if (BCcCarModelCodeKey.class.equals(aCarModelKeyClass)) {
			carModelKey = aCarModelKeyClass.cast(new BCcCarModelCodeKey(aCarModelEO.getCarModelCode(), aCarModelEO.getCarModelName()));
		}
		else {
			throw new IllegalArgumentException("Unsupported car model key class! [" + aCarModelKeyClass + "]");
		}

		return carModelKey;
	}

	/**
	 * Generates the default volume bonus for the customer contract conditions
	 *
	 * @param aCustomerContractConditionEO the customer contract condition EO
	 */
	private void generateDefaultCustomerContractConditionVolumeBonusList(BCcCustomerContractConditionEO aCustomerContractConditionEO) {

		insertCustomerContractConditionVolumeBonus(aCustomerContractConditionEO, 3, 5, BigDecimal.valueOf(0.5));
		insertCustomerContractConditionVolumeBonus(aCustomerContractConditionEO, 6, 8, BigDecimal.valueOf(1));
		insertCustomerContractConditionVolumeBonus(aCustomerContractConditionEO, 9, 11, BigDecimal.valueOf(1.5));
		insertCustomerContractConditionVolumeBonus(aCustomerContractConditionEO, 12, 9999, BigDecimal.valueOf(2));
	}

	/**
	 * Inserts customer contract condition volume bonus
	 *
	 * @param aCustomerContractConditionEO the customer contract condition EO
	 * @param aVolumeFrom the volume "from" value
	 * @param aVolumeTo the volume "to" value
	 * @param aBonus the bonus
	 */
	private void insertCustomerContractConditionVolumeBonus(
			BCcCustomerContractConditionEO aCustomerContractConditionEO,
			Integer aVolumeFrom,
			Integer aVolumeTo,
			BigDecimal aBonus) {
		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

		BCcCustomerContractConditionVolumeBonusEO volumeBonusEO = new BCcCustomerContractConditionVolumeBonusEO();
		volumeBonusEO.setCustomerContractCondition(aCustomerContractConditionEO);
		volumeBonusEO.setVolumeFrom(aVolumeFrom);
		volumeBonusEO.setVolumeTo(aVolumeTo);
		volumeBonusEO.setBonus(aBonus);

		customerDAO.insertCustomerContractConditionVolumeBonus(volumeBonusEO);
	}

	/**
	 * Copies the list of customer contract condition special bonuses
	 *
	 * @param aPreviousCustomerContractConditionEO the previous customer contract condition
	 * @param aNewCustomerContractConditionEO the new customer contract condition
	 */
	private void copyPreviousCustomerContractConditionSpecialBonusList(
			BCcCustomerContractConditionEO aPreviousCustomerContractConditionEO,
			BCcCustomerContractConditionEO aNewCustomerContractConditionEO) {

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

		List<BCcCustomerContractConditionSpecialBonusEO> customerContractConditionSpecialBonusCollection = aPreviousCustomerContractConditionEO.getCustomerContractConditionSpecialBonusCollection();
		for (BCcCustomerContractConditionSpecialBonusEO customerContractConditionSpecialBonusEO : customerContractConditionSpecialBonusCollection) {

			BCcCustomerContractConditionSpecialBonusEO newCustomerContractConditionSpecialBonusEO = new BCcCustomerContractConditionSpecialBonusEO();
			newCustomerContractConditionSpecialBonusEO.setCustomerContractCondition(aNewCustomerContractConditionEO);
			newCustomerContractConditionSpecialBonusEO.setActionCode(customerContractConditionSpecialBonusEO.getActionCode());
			newCustomerContractConditionSpecialBonusEO.setActionName(customerContractConditionSpecialBonusEO.getActionName());
			newCustomerContractConditionSpecialBonusEO.setAvailable(customerContractConditionSpecialBonusEO.isAvailable());
			newCustomerContractConditionSpecialBonusEO.setApplicable(customerContractConditionSpecialBonusEO.isApplicable());
			newCustomerContractConditionSpecialBonusEO.setBankProduct(customerContractConditionSpecialBonusEO.isBankProduct());
			newCustomerContractConditionSpecialBonusEO.setSpecialBonusApplicationComment(customerContractConditionSpecialBonusEO.getSpecialBonusApplicationComment());
			newCustomerContractConditionSpecialBonusEO.setReadonly(customerContractConditionSpecialBonusEO.isReadonly());

			customerDAO.insertCustomerContractConditionSpecialBonus(newCustomerContractConditionSpecialBonusEO);
		}
	}

	/**
	 * Fills the customer contract condition car model bonus
	 *
	 * @param aCustomerContractConditionCarModelBonusEO the customer contract condition car model EO
	 * @param aCustomerContractConditionCarModelEO the car model EO
	 * @param aCustomerContractTypeEO the customer contract type EO
	 * @param aDependentValueFrom the dependent "from" value
	 * @param aDependentValueTo the dependent "to" value
	 * @param aBonus the bonus
	 * @return the filled EO
	 */
	private BCcCustomerContractConditionCarModelBonusEO fillCustomerContractConditionCarModelBonusEO(
			BCcCustomerContractConditionCarModelBonusEO aCustomerContractConditionCarModelBonusEO,
			BCcCustomerContractConditionCarModelEO aCustomerContractConditionCarModelEO,
			BCcCustomerContractTypeEO aCustomerContractTypeEO,
			BigDecimal aDependentValueFrom,
			BigDecimal aDependentValueTo,
			BCiContractConditionBonusValue aBonus) {

		BigDecimal actionBonus = aBonus.getActionBonus();
		if (!aCustomerContractTypeEO.isActionBonusSupported() && actionBonus != null) {
			throw new BCxInvalidDataException("The action bonus is not supported for this contract type! customerContractType: ["
					+ aCustomerContractTypeEO.getCustomerContractTypeName() + "]");
		}

		aCustomerContractConditionCarModelBonusEO.setCustomerContractConditionCarModel(aCustomerContractConditionCarModelEO);
		aCustomerContractConditionCarModelBonusEO.setDependentValueFrom(aDependentValueFrom);
		aCustomerContractConditionCarModelBonusEO.setDependentValueTo(aDependentValueTo);
		aCustomerContractConditionCarModelBonusEO.setBonus(aBonus.getBonus());
		aCustomerContractConditionCarModelBonusEO.setActionBonus(actionBonus);
		aCustomerContractConditionCarModelBonusEO.setDefault(aBonus.isDefault());

		return aCustomerContractConditionCarModelBonusEO;
	}

	@Override
	public void updateCustomerContractConditionCarModels(BCnMandant aMandant, BCcDataId aCarModelSetId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCarDAO carDAO = daoManager.getCarDAO();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcCarModelSetEO carModelSetEO = carDAO.getCarModelSet(aCarModelSetId, LockMode.NONE);

		List<BCcCustomerContractConditionEO> customerContractConditionList = customerDAO.resolveCustomerContractConditionList(
				null,
				null,
				null,
				aCarModelSetId,
				null);

		for (BCcCustomerContractConditionEO customerContractConditionEO : customerContractConditionList) {

			List<BCcCustomerContractConditionCarModelEO> customerContractConditionCarModelCollection = customerContractConditionEO.getCustomerContractConditionCarModelCollection();
			Collection<BCcCarModelSetItemEO> carModelSetItemCollection = carModelSetEO.getCarModelSetItemCollection();

			int sortOrder = BCsCommonDaoUtils.resolveMaxSortOrder(customerContractConditionCarModelCollection) + carModelSetItemCollection.size();

			Map<BCcDataId, BCcCustomerContractConditionCarModelEO> carModelMap = customerContractConditionCarModelCollection.stream()
					.filter(e -> e.getCustomerContractPeriod() == null)
					.collect(Collectors.toMap(e -> e.getCarModel().getCarModelId(), e -> e));

			for (BCcCarModelSetItemEO carModelSetItemEO : carModelSetItemCollection) {
				BCcCarModelEO carModelEO = carModelSetItemEO.getCarModel();
				sortOrder++;

				BCcCustomerContractConditionCarModelEO customerContractConditionCarModelEO = carModelMap.remove(carModelEO.getCarModelId());
				if (customerContractConditionCarModelEO == null) {
					customerContractConditionCarModelEO = new BCcCustomerContractConditionCarModelEO();
					customerContractConditionCarModelEO.setCustomerContractCondition(customerContractConditionEO);
					customerContractConditionCarModelEO.setCarModel(carModelEO);
					customerContractConditionCarModelEO.setActive(carModelEO.isActive());
					customerContractConditionCarModelEO.setActionCode(null);
					customerContractConditionCarModelEO.setSortOrder(sortOrder);

					customerDAO.insertCustomerContractConditionCarModel(customerContractConditionCarModelEO);
				}
				else {
					customerContractConditionCarModelEO.setSortOrder(sortOrder);
				}
			}
			AtomicInteger atomicSortOrder = new AtomicInteger(++sortOrder);

			customerContractConditionCarModelCollection.stream().sorted(Comparator.comparing(BCcCustomerContractConditionCarModelEO::getSortOrder))
					.forEach(e -> e.setSortOrder(atomicSortOrder.getAndIncrement()));

			carDAO.flush();

			atomicSortOrder.set(1);

			customerContractConditionCarModelCollection.stream()
					.sorted(Comparator.comparing(BCcCustomerContractConditionCarModelEO::getSortOrder))
					.forEach(e -> e.setSortOrder(atomicSortOrder.getAndIncrement()));
		}

	}

	@Override
	public List<String> duplicateCustomerContractCarModelBonuses(
			BCcDataId aCustomerContractPeriodId,
			List<BCcDataId> aSimilarCarModelIdList) {

		if (aSimilarCarModelIdList.size() < 2) {
			return Collections.emptyList();
		}
//------------------------------------------------
		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcCustomerContractPeriodEO customerContractPeriodEO = customerDAO.getCustomerContractPeriod(aCustomerContractPeriodId, LockMode.NONE);
		Collection<BCcCustomerContractCarModelBonusEO> customerContractCarModelBonusCollection = customerContractPeriodEO.getCustomerContractCarModelBonusCollection();
		if (customerContractCarModelBonusCollection.isEmpty()) {
			return Collections.emptyList();
		}
//---------------------------------------------------
		BCiCarDAO carDAO = daoManager.getCarDAO();
		List<BCcCarModelEO> similarCarModelList = aSimilarCarModelIdList.stream()
				.map(carModelId -> carDAO.getCarModel(carModelId, LockMode.NONE))
				.collect(Collectors.toList());

		BCcMandantEO mandantEO = similarCarModelList.get(0).getMandant();
		boolean isSameMandant = similarCarModelList.stream()
				.allMatch(carModelEO -> BCsObjectUtils.objectsEqual(carModelEO.getMandant(), mandantEO));
		if (!isSameMandant) {
			String simpleCarModelListString = similarCarModelList.stream().map(aCarModelEO -> aCarModelEO.getCarModelId().toString()).collect(
					Collectors.joining(
							", "));
			throw new IllegalStateException("SimilarCarModels" + simpleCarModelListString + " don't have the same mandant!");
		}
//-----------------------------------------------
		BCcCustomerContractConditionEO customerContractConditionEO = customerContractPeriodEO.getCustomerContractCondition();
		BCcCarModelSetEO carModelSetEO = customerContractConditionEO.getCarModelSet();

		if (carModelSetEO != null) {

			for (BCcCarModelEO similarCarModelEO : similarCarModelList) {

				Collection<BCcCarModelSetItemEO> similarCarModelSetItemCollection = similarCarModelEO.getCarModelSetItemCollection();

				boolean carModelIsFromSet = similarCarModelSetItemCollection.stream()
						.map(BCcCarModelSetItemEO::getCarModelSet)
						.anyMatch(similarCarModelSetEO -> Objects.equals(carModelSetEO, similarCarModelSetEO));

				if (!carModelIsFromSet) {
					throw new IllegalStateException("The BCcCarModelEO [" + similarCarModelEO.getCarModelId()
							+ "] should be in the BCcCarModelSetEO of the BCcCustomerContractPeriodEO ["
							+ customerContractPeriodEO.getCustomerContractPeriodId() + "]!");
				}
			}
		}

//----------------------------------------------
		List<BCcCustomerContractCarModelBonusEO> intersectionCustomerContractCarModelBonusList = customerContractCarModelBonusCollection.stream()
				.filter(customerContractCarModelBonusEO -> similarCarModelList.contains(customerContractCarModelBonusEO.getCustomerContractConditionCarModel().getCarModel()))
				.collect(Collectors.toList());

		if (!intersectionCustomerContractCarModelBonusList.isEmpty()) {

			if (intersectionCustomerContractCarModelBonusList.size() == 1) {
				return addAllSimilarCarModels(similarCarModelList, intersectionCustomerContractCarModelBonusList, customerContractConditionEO);
			}
			else {
				BCcCustomerContractCarModelBonusEO first = intersectionCustomerContractCarModelBonusList.get(0);
				BigDecimal discount = first.getDiscount();
				BigDecimal bonus = first.getBonus();

				boolean sameDiscountAndBonus = intersectionCustomerContractCarModelBonusList.stream()
						.allMatch(customerContractCarModel -> BCsCommonUtils.bigDecimalsEqual(customerContractCarModel.getDiscount(), discount)
								&& BCsCommonUtils.bigDecimalsEqual(customerContractCarModel.getBonus(), bonus));

				if (sameDiscountAndBonus) {
					return addAllSimilarCarModels(similarCarModelList, intersectionCustomerContractCarModelBonusList, customerContractConditionEO);
				}
			}
		}
		return Collections.emptyList();
	}

	private List<String> addAllSimilarCarModels(
			List<BCcCarModelEO> aSimilarCarModelList,
			List<BCcCustomerContractCarModelBonusEO> aIntersectionCustomerContractCarModelList,
			BCcCustomerContractConditionEO aCustomerContractConditionEO) {

		Set<BCcCarModelEO> intersectionCaModelSet = aIntersectionCustomerContractCarModelList.stream()
				.map(customerContractCarModelEO -> customerContractCarModelEO.getCustomerContractConditionCarModel().getCarModel())
				.collect(Collectors.toSet());

		List<BCcCarModelEO> similarCarModelToDuplicateList = aSimilarCarModelList.stream()
				.filter(carModelEO -> !intersectionCaModelSet.contains(carModelEO))
				.collect(Collectors.toList());

		BCcCustomerContractCarModelBonusEO customerContractCarModelBonusEO = aIntersectionCustomerContractCarModelList.get(0);

		BCcCustomerContractPeriodEO customerContractPeriodEO = customerContractCarModelBonusEO.getCustomerContractPeriod();
		Collection<BCcCustomerContractCarModelBonusEO> customerContractCarModelBonusCollection = customerContractPeriodEO.getCustomerContractCarModelBonusCollection();

		boolean existCustomCarModel = customerContractCarModelBonusCollection.stream()
				.anyMatch(bonusEO -> bonusEO.getCustomerContractConditionCarModel().getCustomerContractPeriod() != null);

		List<String> messageList = new ArrayList<>();
		if (existCustomCarModel) {

			List<BCcDataId> carModelIdList = customerContractCarModelBonusCollection.stream()
					.map(aCustomerContractCarModelBonusEO -> aCustomerContractCarModelBonusEO.getCustomerContractConditionCarModel().getCarModel().getCarModelId())
					.collect(Collectors.toList());

			carModelIdList.addAll(similarCarModelToDuplicateList.stream()
					.map(BCcCarModelEO::getCarModelId)
					.collect(Collectors.toList()));

			List<BCcDataId> conflictCarModelIdList = carCoreService.validateCarModelSet(carModelIdList);

			if (conflictCarModelIdList != null && !conflictCarModelIdList.isEmpty()) {

				StringBuilder message = new StringBuilder("Duplication CustomerContractCarModelBonuses failed! Some carModels are in conflict! "
						+ "BusinessCustomerNumber: "
						+ customerContractPeriodEO.getCustomerContract().getCustomer().getBusinessCustomerNumber()
						+ ", customer contract period: ["
						+ customerContractPeriodEO.getCustomerContractPeriodId()
						+ "]("
						+ BCsCommonUtils.formatShortDate(
						customerContractPeriodEO.getValidSince(),
						LocaleContextHolder.getTimeZone(),
						LocaleContextHolder.getLocale())
						+ ", "
						+ BCsCommonUtils.formatShortDate(
						customerContractPeriodEO.getValidUntil(),
						LocaleContextHolder.getTimeZone(),
						LocaleContextHolder.getLocale())
						+ "), similarCarModelToDuplicate: ");

				for (BCcCarModelEO carModelEO : similarCarModelToDuplicateList) {
					message.append("[ id: ");
					message.append(carModelEO.getCarModelId().getValue());
					message.append("car model name: ");
					message.append(carModelEO.getCarModelName());
					message.append(", LCDV code: ");
					message.append(carModelEO.getLcdvCode());
					message.append("] ");
				}

				message.append(", carModels in conflict:");

				for (BCcDataId carModelId : conflictCarModelIdList) {
					message.append("[").append(carModelId.getValue()).append("] ");
				}

				messageList.add(message.toString());
				return messageList;
			}
		}

		for (BCcCarModelEO carModelEO : similarCarModelToDuplicateList) {
			String message = copyCustomerContractCarModelBonus(
					carModelEO,
					customerContractCarModelBonusEO,
					aCustomerContractConditionEO);
			messageList.add(message);
		}
		return messageList;
	}

	private String copyCustomerContractCarModelBonus(
			BCcCarModelEO aCarModelEO,
			BCcCustomerContractCarModelBonusEO aOriginalCustomerContractCarModelBonusEO,
			BCcCustomerContractConditionEO aCustomerContractConditionEO) {

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

		BCcCustomerContractConditionCarModelEO customerContractConditionCarModelEO = customerDAO.findCustomerContractConditionCarModel(
				aCustomerContractConditionEO.getCustomerContractConditionId(),
				null,
				aCarModelEO.getCarModelId());

		if (customerContractConditionCarModelEO == null) {
			throw new IllegalStateException("A BCcCustomerContractConditionCarModelEO with BCcCustomerContractConditionEO ["
					+ aCustomerContractConditionEO.getCustomerContractConditionId() + "] and BCcCarModelEO [" + aCarModelEO.getCarModelId()
					+ "] should exist!");
		}

		BCcCustomerContractCarModelBonusEO customerContractCarModelBonusEO = new BCcCustomerContractCarModelBonusEO();
		customerContractCarModelBonusEO.setCustomerContractPeriod(aOriginalCustomerContractCarModelBonusEO.getCustomerContractPeriod());
		customerContractCarModelBonusEO.setCustomerContractConditionCarModel(customerContractConditionCarModelEO);
		customerContractCarModelBonusEO.setCarCount(aOriginalCustomerContractCarModelBonusEO.getCarCount());
		customerContractCarModelBonusEO.setDiscount(aOriginalCustomerContractCarModelBonusEO.getDiscount());
		customerContractCarModelBonusEO.setBonus(aOriginalCustomerContractCarModelBonusEO.getBonus());
		customerContractCarModelBonusEO.setVolumeBonus(aOriginalCustomerContractCarModelBonusEO.getVolumeBonus());
		customerContractCarModelBonusEO.setActionBonus(aOriginalCustomerContractCarModelBonusEO.getActionBonus());
		customerContractCarModelBonusEO.setAdvertisingSubsidy(aOriginalCustomerContractCarModelBonusEO.getAdvertisingSubsidy());
		customerContractCarModelBonusEO.setCarModelComment(aOriginalCustomerContractCarModelBonusEO.getCarModelComment());
		customerContractCarModelBonusEO.setBonusComment(aOriginalCustomerContractCarModelBonusEO.getBonusComment());
		customerContractCarModelBonusEO.setActionCode(aOriginalCustomerContractCarModelBonusEO.getActionCode());

		customerContractCarModelBonusEO = customerDAO.insertCustomerContractCarModelBonus(
				customerContractCarModelBonusEO);

		Collection<BCcCustomerContractCarModelBonusAdvertisingSubsidyEO> originalCustomerContractCarModelBonusAdvertisingSubsidyCollection =
				aOriginalCustomerContractCarModelBonusEO.getCustomerContractCarModelBonusAdvertisingSubsidyCollection();

		for (BCcCustomerContractCarModelBonusAdvertisingSubsidyEO originalCustomerContractCarModelBonusAdvertisingSubsidyEO : originalCustomerContractCarModelBonusAdvertisingSubsidyCollection) {
			copyCustomerContractCarModelBonusAdvertisingSubsidy(
					customerContractCarModelBonusEO,
					originalCustomerContractCarModelBonusAdvertisingSubsidyEO);
		}
		BCcCustomerContractPeriodEO customerContractPeriodEO = customerContractCarModelBonusEO.getCustomerContractPeriod();
		return
				"Duplicated CustomerContractCarModelBonusEO ["
						+ customerContractCarModelBonusEO.getCustomerContractCarModelBonusId()
						+ "] for businessCustomerNumber: "
						+ customerContractPeriodEO.getCustomerContract().getCustomer().getBusinessCustomerNumber()
						+ ", customer contract period: ("
						+ BCsCommonUtils.formatShortDate(
						customerContractPeriodEO.getValidSince(),
						LocaleContextHolder.getTimeZone(),
						LocaleContextHolder.getLocale())
						+ ", "
						+ BCsCommonUtils.formatShortDate(
						customerContractPeriodEO.getValidUntil(),
						LocaleContextHolder.getTimeZone(),
						LocaleContextHolder.getLocale())
						+ "), car model name: "
						+ customerContractConditionCarModelEO.getCarModel().getCarModelName()
						+ ", LCDV code: "
						+ customerContractConditionCarModelEO.getCarModel().getLcdvCode()
						+ " with car count: "
						+ customerContractCarModelBonusEO.getCarCount()
						+ ", discount: "
						+ customerContractCarModelBonusEO.getDiscount()
						+ ", bonus: "
						+ customerContractCarModelBonusEO.getBonus();
	}

	private void copyCustomerContractCarModelBonusAdvertisingSubsidy(
			BCcCustomerContractCarModelBonusEO aCustomerContractCarModelBonusEO,
			BCcCustomerContractCarModelBonusAdvertisingSubsidyEO aOriginalCustomerContractCarModelBonusAdvertisingSubsidyEO) {

		BCcCustomerContractCarModelBonusAdvertisingSubsidyEO customerContractCarModelBonusAdvertisingSubsidyEO = new BCcCustomerContractCarModelBonusAdvertisingSubsidyEO();

		customerContractCarModelBonusAdvertisingSubsidyEO.setCustomerContractCarModelBonus(aCustomerContractCarModelBonusEO);
		customerContractCarModelBonusAdvertisingSubsidyEO.setCustomerContractAdvertisingSubsidy(
				aOriginalCustomerContractCarModelBonusAdvertisingSubsidyEO.getCustomerContractAdvertisingSubsidy());
		customerContractCarModelBonusAdvertisingSubsidyEO.setAdvertisingSubsidy(aOriginalCustomerContractCarModelBonusAdvertisingSubsidyEO.getAdvertisingSubsidy());

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();
		customerDAO.insertCustomerContractCarModelBonusAdvertisingSubsidy(customerContractCarModelBonusAdvertisingSubsidyEO);
	}
}
