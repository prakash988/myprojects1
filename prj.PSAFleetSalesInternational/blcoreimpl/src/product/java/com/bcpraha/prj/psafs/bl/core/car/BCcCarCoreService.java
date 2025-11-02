package com.bcpraha.prj.psafs.bl.core.car;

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
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.tuple.Pair;
import org.hibernate.LockMode;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.enums.BCnMessageType;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.BCxInvalidDataException;
import com.bcpraha.prj.psafs.bl.common.car.BCiCarModelAttributeCondition;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeState;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeType;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelDefinitionType;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelType;
import com.bcpraha.prj.psafs.bl.common.car.BCxCarModelOverlappingException;
import com.bcpraha.prj.psafs.bl.common.car.BCxCarModelSetOverlappingException;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;
import com.bcpraha.prj.psafs.bl.common.system.BCnDataOriginType;
import com.bcpraha.prj.psafs.bl.common.to.car.BCiExternalCarModelOptionItemOTO;
import com.bcpraha.prj.psafs.bl.core.common.BCcCommonCoreService;
import com.bcpraha.prj.psafs.bl.core.protocol.BCcProtocolBaseConditionHelper;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.car.BCiCarModelDAO;
import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoUtils;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCalculatedCarModelAttributeConditionsEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelAttributeEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelAttributeHistoryEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelHistoryEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelOptionEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelSetEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelSetItemEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelTransactionEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelVersionEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCiCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarLineEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarModelOptionEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarModelVersionEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCommercialCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSystemConfigurationEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;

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

	private final Logger logger = LoggerFactory.getLogger(BCcCarCoreService.class);

	@Autowired
	private BCcCarModelHelper carModelHelper;

	@Autowired
	private BCcProtocolBaseConditionHelper protocolBaseConditionHelper;

	@Override
	public List<BCcDataId> updateImportedCarModelSets(
			BCiSessionUser aSessionUser,
			BCcDataId aMarketMandantId,
			Integer aYear) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcMarketMandantEO marketMandantEO = systemDAO.getMarketMandant(aMarketMandantId);
		BCcUserEO userEO = systemDAO.getUser(aSessionUser.getUserId(), LockMode.NONE);
		Date currentDate = BCsDateTimeUtils.createCurrentDate();

		List<BCcCarModelSetEO> carModelSetList = carModelDAO.getCarModelSetList(
				marketMandantEO.getMarketMandantId(),
				null,
				aYear,
				BCnCarModelType.IMPORT);
		if (carModelSetList.isEmpty()) {

			String carModelSetCode = getBusinessCodeGeneratorProvider().generateCarModelSetCode(
					marketMandantEO.getMarketMandantId(),
					BCnCarModelType.IMPORT,
					aYear);
			String carModelSetName = resolveImportedCarModelSetName(marketMandantEO, aYear);

			BCcCarModelSetEO carModelSetEO = new BCcCarModelSetEO();
			carModelSetEO.setMarketMandant(marketMandantEO);
			carModelSetEO.setOriginType(BCnDataOriginType.APPLICATION);
			carModelSetEO.setYear(aYear);
			carModelSetEO.setCarModelSetCode(carModelSetCode);
			carModelSetEO.setCarModelSetName(carModelSetName);
			carModelSetEO.setCarModelSetDescription(null);
			carModelSetEO.setCarModelSetType(BCnCarModelType.IMPORT);
			carModelSetEO.setActive(true);
			carModelSetEO.setAvailableForDealers(false);
			carModelSetEO.setCreatedBy(userEO);
			carModelSetEO.setCreatedAt(currentDate);
			carModelSetEO.setChangedBy(userEO);
			carModelSetEO.setChangedAt(currentDate);

			carModelDAO.insertCarModelSet(carModelSetEO);

			carModelSetList = Collections.singletonList(carModelSetEO);
		}

		Set<BCcCarModelEO> carModelSet = updateImportedCarModels(aSessionUser, marketMandantEO, aYear);
		List<BCcDataId> carModelSetIdList = new ArrayList<>();
		for (BCcCarModelSetEO carModelSetEO : carModelSetList) {
			updateCarModelSetItems(carModelSet, carModelSetEO);
			carModelSetIdList.add(carModelSetEO.getCarModelSetId());
		}

		return carModelSetIdList;
	}

	private Set<BCcCarModelEO> updateImportedCarModels(
			BCiSessionUser aSessionUser,
			BCcMarketMandantEO aMarketMandantEO,
			Integer aYear) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcUserEO userEO = systemDAO.getUser(aSessionUser.getUserId(), LockMode.NONE);
		Date currentDate = BCsDateTimeUtils.createCurrentDate();

		List<BCcExternalCarModelVersionEO> externalCarModelVersionList = carModelDAO.getExternalCarModelVersionList(
				aMarketMandantEO.getMarketMandantId(),
				null,
				null,
				null,
				false,
				new BCnCarModelAttributeState[] {
						BCnCarModelAttributeState.OPEN,
						BCnCarModelAttributeState.DEPRECATED
				});

		Set<BCcCarModelEO> importedCarModelSet = new LinkedHashSet<>();
		Map<BCcDataId, BCcCarModelUpdateData> carModelUpdateDataMap = new HashMap<>();
		Set<BCcDataId> carModelIdSet = new HashSet<>();

		/* Commercial car model name cache */
		Map<Pair<String, String>, String> commercialCarModelNameMap = new HashMap<>();

		for (BCcExternalCarModelVersionEO externalCarModelVersionEO : externalCarModelVersionList) {

			BCnCarModelDefinitionType carModelDefinitionType = BCnCarModelDefinitionType.resolveCarModelDefinitionType(aMarketMandantEO.getMandant().getMandant());

			String fullCarModelVersionCode = externalCarModelVersionEO.getCarModelVersionCode();
			String carModelVersionCode;
			String carModelVersionCodeCondition;
			Map<BCnCarModelAttributeType, String> relevantCarModelAttributeMap;
			if (BCnCarModelDefinitionType.PSA.equals(carModelDefinitionType)) {
				carModelVersionCode = StringUtils.substring(fullCarModelVersionCode, 0, 14);
				carModelVersionCodeCondition = carModelVersionCode;
				relevantCarModelAttributeMap = null;
			}
			else if (BCnCarModelDefinitionType.FCA.equals(carModelDefinitionType)) {
				carModelVersionCode = fullCarModelVersionCode;
				carModelVersionCodeCondition = null;
				Map<BCnCarModelAttributeType, String> carModelAttributeMap = carModelHelper.resolveCarModelAttributes(
						externalCarModelVersionEO);
				relevantCarModelAttributeMap = new HashMap<>();
				carModelAttributeMap.entrySet().stream()
						.filter(e ->
								BCnCarModelAttributeType.CAR_LINE.equals(e.getKey())
										|| BCnCarModelAttributeType.UTILIZATION.equals(e.getKey())
										|| BCnCarModelAttributeType.COMMERCIAL_CAR_MODEL.equals(e.getKey())
										|| BCnCarModelAttributeType.LOGISTIC_CAR_MODEL_VERSION.equals(e.getKey())
										|| BCnCarModelAttributeType.SERIE.equals(e.getKey())
										|| BCnCarModelAttributeType.SPECIAL_SERIE.equals(e.getKey()))
						.forEach(e -> relevantCarModelAttributeMap.putIfAbsent(e.getKey(), e.getValue()));
			}
			else {
				throw new IllegalArgumentException("Unsupported model definition type [" + carModelDefinitionType + "]");
			}

			List<BCcCarModelEO> carModelList = carModelDAO.getCarModelList(
					aMarketMandantEO.getMarketMandantId(),
					null,
					aYear,
					List.of(BCnCarModelType.IMPORT),
					carModelVersionCodeCondition,
					externalCarModelVersionEO.getCarUtilizationCode(),
					relevantCarModelAttributeMap,
					null,
					null);

			if (carModelList.size() > 1) {
				throw new BCxInvalidDataException("There is multiple car models with lcdv code [" + fullCarModelVersionCode + "]");
			}

			BCcCarModelEO carModelEO;
			String carModelVersionName = resolveCarModelVersionName(externalCarModelVersionEO, commercialCarModelNameMap);
			boolean carModelNameUpdated = false;
			if (carModelList.isEmpty()) {

				String carModelName = resolveCarModelName(
						aMarketMandantEO,
						null,
						aYear,
						BCnCarModelType.IMPORT,
						carModelVersionCode,
						externalCarModelVersionEO.getCarUtilizationCode(),
						carModelVersionName);
				String carModelCode = getBusinessCodeGeneratorProvider().generateCarModelCode(
						aMarketMandantEO.getMarketMandantId(),
						BCnCarModelType.IMPORT,
						aYear);

				carModelEO = new BCcCarModelEO();
				carModelEO.setMarketMandant(aMarketMandantEO);
				carModelEO.setOriginType(BCnDataOriginType.APPLICATION);
				carModelEO.setYear(aYear);
				carModelEO.setCarModelCode(carModelCode);
				carModelEO.setCarModelName(carModelName);
				carModelEO.setCarModelType(BCnCarModelType.IMPORT);
				carModelEO.setCarModelDefinitionType(carModelDefinitionType);
				carModelEO.setCarModelVersionCode(carModelVersionCode);
				carModelEO.setFullCarModelVersionCode(externalCarModelVersionEO.getCarModelVersionCode());
				carModelEO.setCarModelDescription(externalCarModelVersionEO.getCarModelVersionCode());
				carModelEO.setActive(true);
				carModelEO.setSpecificCarModel(true);
				carModelEO.setState(externalCarModelVersionEO.getState());
				carModelEO.setSignificant(externalCarModelVersionEO.isSignificant());
				carModelEO.setUpdateEnabled(true);

				carModelEO.setChangedBy(userEO);
				carModelEO.setChangedAt(currentDate);
				carModelEO.setCreatedBy(userEO);
				carModelEO.setCreatedAt(currentDate);

				carModelEO = carModelDAO.insertCarModel(carModelEO);
				insertCarModelHistory(carModelEO);
			}
			else {
				carModelEO = carModelList.get(0);

				String oldCarModelName = carModelEO.getCarModelName();
				if (!StringUtils.equals(oldCarModelName, carModelVersionName) && carModelEO.isUpdateEnabled()) {

					String newCarModelName = resolveCarModelName(
							aMarketMandantEO,
							carModelEO,
							aYear,
							BCnCarModelType.IMPORT,
							carModelVersionCode,
							externalCarModelVersionEO.getCarUtilizationCode(),
							carModelVersionName);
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

			if (!StringUtils.equalsIgnoreCase(fullCarModelVersionCode, carModelEO.getFullCarModelVersionCode())) {
				continue;
			}

			Map<BCnCarModelAttributeType, List<BCcCarModelAttributeEO>> carModelAttributeMap = carModelEO.getCarModelAttributeCollection().stream().collect(
					Collectors.groupingBy(BCcCarModelAttributeEO::getAttributeType));

			boolean carLineUpdated = updateCarModelAttribute(
					carModelEO,
					carModelAttributeMap,
					BCnCarModelAttributeType.CAR_LINE,
					externalCarModelVersionEO.getCarLineCode());
			boolean carUtilizationUpdated = updateCarModelAttribute(
					carModelEO,
					carModelAttributeMap,
					BCnCarModelAttributeType.UTILIZATION,
					externalCarModelVersionEO.getCarUtilizationCode());
			boolean carBodyUpdated = false;
			boolean carDesignUpdated = false;
			boolean carEngineUpdated = false;
			boolean carGearBoxUpdated = false;
			boolean carCountryUpdated = false;
			boolean carCustomerSegmentUpdated = false;
			boolean commercialCarModelUpdated = false;
			boolean logisticCarVersionUpdated = false;
			boolean carModelSerieUpdated = false;
			boolean carModelSpecialSerieUpdated = false;

			if (BCnCarModelDefinitionType.PSA.equals(carModelDefinitionType)) {
				carBodyUpdated = updateCarModelAttribute(
						carModelEO,
						carModelAttributeMap,
						BCnCarModelAttributeType.BODY,
						externalCarModelVersionEO.getCarBodyCode());
				carDesignUpdated = updateCarModelAttribute(
						carModelEO,
						carModelAttributeMap,
						BCnCarModelAttributeType.DESIGN,
						externalCarModelVersionEO.getCarDesignCode());
				carEngineUpdated = updateCarModelAttribute(
						carModelEO,
						carModelAttributeMap,
						BCnCarModelAttributeType.ENGINE,
						externalCarModelVersionEO.getCarEngineCode());
				carGearBoxUpdated = updateCarModelAttribute(
						carModelEO,
						carModelAttributeMap,
						BCnCarModelAttributeType.GEAR_BOX,
						externalCarModelVersionEO.getCarGearBoxCode());
				carCountryUpdated = updateCarModelAttribute(
						carModelEO,
						carModelAttributeMap,
						BCnCarModelAttributeType.COUNTRY,
						externalCarModelVersionEO.getCarCountryCode());
				carCustomerSegmentUpdated = updateCarModelAttribute(
						carModelEO,
						carModelAttributeMap,
						BCnCarModelAttributeType.CUSTOMER_SEGMENT,
						externalCarModelVersionEO.getCarCustomerSegmentCode());
			}
			else {
				commercialCarModelUpdated = updateCarModelAttribute(
						carModelEO,
						carModelAttributeMap,
						BCnCarModelAttributeType.COMMERCIAL_CAR_MODEL,
						externalCarModelVersionEO.getCommercialCarModelCode());
				logisticCarVersionUpdated = updateCarModelAttribute(
						carModelEO,
						carModelAttributeMap,
						BCnCarModelAttributeType.LOGISTIC_CAR_MODEL_VERSION,
						externalCarModelVersionEO.getLogisticCarModelVersionCode());
				carModelSerieUpdated = updateCarModelAttribute(
						carModelEO,
						carModelAttributeMap,
						BCnCarModelAttributeType.SERIE,
						externalCarModelVersionEO.getCarModelSerieCode());
				carModelSpecialSerieUpdated = updateCarModelAttribute(
						carModelEO,
						carModelAttributeMap,
						BCnCarModelAttributeType.SPECIAL_SERIE,
						externalCarModelVersionEO.getCarModelSpecialSerieCode());
			}

			boolean carModelAttributeRemoved = !carModelAttributeMap.isEmpty();

			for (List<BCcCarModelAttributeEO> carModelAttributeList : carModelAttributeMap.values()) {
				for (BCcCarModelAttributeEO carModelAttributeEO : carModelAttributeList) {
					carModelDAO.deleteCarModelAttribute(carModelAttributeEO);
				}
			}

			boolean carModelAttributesUpdated =
					carModelNameUpdated || carModelAttributeRemoved || carLineUpdated || carBodyUpdated || carDesignUpdated || carEngineUpdated
							|| carGearBoxUpdated || carCountryUpdated || carCustomerSegmentUpdated || carUtilizationUpdated || commercialCarModelUpdated
							|| logisticCarVersionUpdated || carModelSerieUpdated || carModelSpecialSerieUpdated;

			if (carModelAttributesUpdated) {
				carModelEO.setChangedBy(userEO);
				carModelEO.setChangedAt(currentDate);

				calculateCarModelAttributeConditions(carModelEO.getCarModelId());
				boolean updateProtocolBaseConditionOptions = updateCarModelVersionsAndOptions(carModelEO, null, false);
				insertCarModelHistory(carModelEO);

				if (updateProtocolBaseConditionOptions) {
					carModelIdSet.add(carModelEO.getCarModelId());
				}
			}
		}

		carModelDAO.flush();

		List<BCcCarModelEO> carModelList = carModelDAO.getCarModelList(
				aMarketMandantEO.getMarketMandantId(),
				null,
				aYear,
				List.of(BCnCarModelType.IMPORT),
				null,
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

			boolean carModelUpdated = updateValue(carModelAttributeState, carModelEO.getState(), carModelEO::setState, false);
			carModelUpdated = updateValue(isSignificant, carModelEO.getSignificant(), carModelEO::setSignificant, carModelUpdated);
			carModelUpdated = updateValue(active, carModelEO.isActive(), carModelEO::setActive, carModelUpdated);

			if (carModelUpdated) {
				carModelEO.setChangedBy(userEO);
				carModelEO.setChangedAt(currentDate);
			}
		}

		protocolBaseConditionHelper.updateProtocolBaseConditionOptions(carModelIdSet);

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

		BCiCarModelDAO carModelDAO = getDaoManager().getCarModelDAO();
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
					carModelDAO.deleteCarModelAttribute(carModelAttributeEO);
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

			carModelDAO.insertCarModelAttribute(carModelAttributeEO);
		}

		return attributeDeleted || insertAttribute;
	}

	private String resolveCarModelVersionName(
			BCcExternalCarModelVersionEO aExternalCarModelVersionEO,
			Map<Pair<String, String>, String> aCommercialCarModelNameMap) {
		BCnCarModelDefinitionType carModelDefinitionType = aExternalCarModelVersionEO.getCarModelDefinitionType();
		String carModelVersionName = aExternalCarModelVersionEO.getCarModelVersionName();

		if (BCnCarModelDefinitionType.PSA.equals(carModelDefinitionType)) {
			return carModelVersionName;
		}
		else if (BCnCarModelDefinitionType.FCA.equals(carModelDefinitionType)) {
			BCiCarModelDAO carModelDAO = getDaoManager().getCarModelDAO();

			String carLineCode = aExternalCarModelVersionEO.getCarLineCode();
			String commercialCarModelCode = aExternalCarModelVersionEO.getCommercialCarModelCode();

			Pair<String, String> key = Pair.of(carLineCode, commercialCarModelCode);
			String commercialCarModelName;
			if (aCommercialCarModelNameMap.containsKey(key)) {
				commercialCarModelName = aCommercialCarModelNameMap.get(key);
			}
			else {
				BCcExternalCommercialCarModelEO externalCommercialCarModelEO = carModelDAO.findExternalCommercialCarModel(
						aExternalCarModelVersionEO.getMarketMandantId(),
						carLineCode,
						commercialCarModelCode);
				commercialCarModelName = externalCommercialCarModelEO == null ? null : externalCommercialCarModelEO.getCommercialCarModelName();
				aCommercialCarModelNameMap.put(key, commercialCarModelName);
			}
			if (StringUtils.isEmpty(commercialCarModelName)) {
				return carModelVersionName;
			}

			return commercialCarModelName + " - " + carModelVersionName;
		}
		else {
			throw new IllegalStateException("Unknown car model definition type [" + carModelDefinitionType + "]!");
		}
	}

	private String resolveCarModelName(
			BCcMarketMandantEO aMarketMandantEO,
			BCcCarModelEO aCarModelEO,
			Integer aYear,
			BCnCarModelType aCarModelType,
			String aCarModelVersionCode,
			String aCarUtilizationCode,
			String aCarModelName) {

		BCiCarModelDAO carModelDAO = getDaoManager().getCarModelDAO();

		String carModelName = aCarModelName;

		List<BCcCarModelEO> carModelList = carModelDAO.getCarModelList(
				aMarketMandantEO.getMarketMandantId(),
				null,
				aYear,
				aCarModelType == null ? null : List.of(aCarModelType),
				aCarModelVersionCode,
				null,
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
							currCarModelName = resolveCarModelNameWithRomanSuffix(
									aMarketMandantEO,
									aCarModelEO,
									aYear,
									aCarModelType,
									currCarModelName);
							currCarModelEO.setCarModelName(currCarModelName);
							insertCarModelHistory(currCarModelEO);
						}
					}

				}
			}
			if (addCarUtilizationCodeSuffix) {
				carModelName = carModelName + " (" + aCarUtilizationCode + ")";
			}
		}

		carModelName = resolveCarModelNameWithRomanSuffix(aMarketMandantEO, aCarModelEO, aYear, aCarModelType, carModelName);

		return carModelName;
	}

	private String resolveCarModelNameWithRomanSuffix(
			BCcMarketMandantEO aMarketMandantEO,
			BCcCarModelEO aCarModelEO,
			Integer aYear,
			BCnCarModelType aCarModelType,
			String aCarModelName) {

		BCiCarModelDAO carModelDAO = getDaoManager().getCarModelDAO();

		return BCsCommonUtils.resolveUniqueValue(
				aCarModelName,
				(aValue) -> {
					BCcCarModelEO carModelEO = carModelDAO.findCarModelByName(aMarketMandantEO.getMarketMandantId(), aYear, aCarModelType, aValue);
					return carModelEO != null && !BCsObjectUtils.objectsEqual(aCarModelEO, carModelEO);
				},
				(aValue, aIndex) -> aValue + " " + BCsCommonUtils.convertIntegerToRoman(aIndex));
	}

	private String resolveOriginalCarModelName(String aName, String aCarUtilizationCode) {
		String carUtilizationCodeSuffix = "(" + aCarUtilizationCode + ")";
		String name = aName;
		String[] splitName = aName.split(" ");
		// strip the utilization code suffix if the name ends with it
		if (splitName.length > 1 && splitName[splitName.length - 1].equals(carUtilizationCodeSuffix)) {
			List<String> shortenedSplitString = Arrays.stream(splitName).limit(splitName.length - 1L).collect(Collectors.toList());
			name = String.join(" ", shortenedSplitString);
		}
		/* strip the utilization code suffix and the suffix after it. In current implementation it can only be the Roman Number suffix
		   and this way is much easier thant to recognise if the ending is a roman number */
		else if (splitName.length > 2 && splitName[splitName.length - 2].equals(carUtilizationCodeSuffix)) {
			List<String> shortenedSplitString = Arrays.stream(splitName).limit(splitName.length - 2L).collect(Collectors.toList());
			name = String.join(" ", shortenedSplitString);
		}

		return name.strip();
	}

	private String resolveImportedCarModelSetName(BCcMarketMandantEO aMarketMandantEO, Integer aYear) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcSystemConfigurationEO systemConfigurationEO = systemDAO.getSystemConfiguration(
				aMarketMandantEO.getMarketId(),
				aMarketMandantEO.getMandantId());

		String defaultCarModelSetName = systemConfigurationEO.getImportedCarModelSetName() + " (" + aYear + ")";
		String carModelSetName = defaultCarModelSetName;
		BCcCarModelSetEO carModelSetEO = carModelDAO.findCarModelSetByName(aMarketMandantEO.getMarketMandantId(), aYear, carModelSetName);
		int i = 0;

		while (carModelSetEO != null) {
			i++;
			carModelSetName = defaultCarModelSetName + " " + BCsCommonUtils.convertIntegerToRoman(i);
			carModelSetEO = carModelDAO.findCarModelSetByName(aMarketMandantEO.getMarketMandantId(), aYear, carModelSetName);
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

		BCiCarModelDAO carModelDAO = getDaoManager().getCarModelDAO();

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

				carModelDAO.insertCarModelSetItem(carModelSetItemEO);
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

		carModelDAO.flush();

		normalizeCarModelsSortOrder(aCarModelSetEO.getCarModelSetId());

	}

	@Override
	public List<BCcDataId> validateCarModelSet(Collection<BCcDataId> aCarModelIdCollection, boolean aThrowException) {

		if (aCarModelIdCollection.isEmpty()) {
			return Collections.emptyList();
		}

		List<BCcCarModelEO> carModelList = getDaoManager().getCarModelDAO().getCarModelList(aCarModelIdCollection);

		if (aCarModelIdCollection.size() != carModelList.size()) {
			throw new IllegalArgumentException(
					"Some car model wasn't found or the list of car model identifiers contains the same car model identifier twice!");
		}

		List<BCcCarModelEO> carModelEOList = carModelHelper.validateCarModelSet(carModelList);

		if (!aThrowException || carModelEOList.isEmpty()) {
			List<BCcDataId> carModelIdList = carModelEOList.stream().map(BCcCarModelEO::getCarModelId).collect(Collectors.toList());
			return carModelIdList;
		}

		List<BCxCarModelOverlappingException.BCcCarModel> invalidModelList = carModelEOList.stream().map(e -> new BCxCarModelOverlappingException.BCcCarModel(
						e.getCarModelId(),
						e.getCarModelName(),
						e.getCarModelCode(),
						null,
						null))
				.collect(Collectors.toList());

		BCxCarModelOverlappingException.BCcOverlappingPeriod overlappingPeriod = new BCxCarModelOverlappingException.BCcOverlappingPeriod(
				null,
				null,
				invalidModelList);

		throw new BCxCarModelOverlappingException(
				null,
				null,
				BCsLocalizator.getText(BCrgPSAFSBundle.CAR_CORE_OVERLAPPINGMODELSMSG),
				BCsLocalizator.getText(BCrgPSAFSBundle.CAR_CORE_OVERLAPPINGMODELSHINT),
				List.of(overlappingPeriod));
	}

	@Override
	public void normalizeCarModelsSortOrder(BCcDataId aCarModelSetId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();

		//get data for normalization
		BCcCarModelSetEO carModelSetEO = carModelDAO.getCarModelSet(aCarModelSetId, LockMode.NONE);
		Collection<BCcCarModelSetItemEO> carModelSetItemCollection = carModelSetEO.getCarModelSetItemCollection();

		if (carModelSetItemCollection.isEmpty()) {
			return;
		}

		List<BCcCarModelSetItemEO> sortedCarModelSetItemList = carModelSetItemCollection.stream()
				.sorted(Comparator.comparing(BCcCarModelSetItemEO::getSortOrder))
				.collect(Collectors.toList());

		AtomicInteger minSortOrder = new AtomicInteger(Integer.MAX_VALUE);
		AtomicInteger maxSortOrder = new AtomicInteger(Integer.MIN_VALUE);
		AtomicBoolean isNormalized = new AtomicBoolean();
		AtomicInteger counter = new AtomicInteger(0);
		carModelSetItemCollection.stream().sorted(Comparator.comparing(BCcCarModelSetItemEO::getSortOrder)).forEach(carModelSetItem -> {
			int i = counter.incrementAndGet();
			Integer sortOrder = carModelSetItem.getSortOrder();
			if (sortOrder != null) {
				if (sortOrder.compareTo(minSortOrder.get()) < 0) {
					minSortOrder.set(sortOrder);
				}
				if (sortOrder.compareTo(maxSortOrder.get()) > 0) {
					maxSortOrder.set(sortOrder);
				}
				if (isNormalized.get() && !sortOrder.equals(i)) {
					isNormalized.set(false);
				}
			}
			else {
				isNormalized.set(false);
			}

		});

		//if it is already normalized, stop
		if (isNormalized.get()) {
			return;
		}

		carModelDAO.flush();

		// clear the required space if needed
		if (minSortOrder.get() <= sortedCarModelSetItemList.size()) {
			Integer offset = maxSortOrder.get() + sortedCarModelSetItemList.size();
			normalizeCarModelSetSortOrderWithOffset(sortedCarModelSetItemList, offset);
			carModelDAO.flush();
		}

		//normalize
		normalizeCarModelSetSortOrderWithOffset(sortedCarModelSetItemList, 0);

	}

	private void normalizeCarModelSetSortOrderWithOffset(List<BCcCarModelSetItemEO> aCarModelSetItemList, Integer aOffset) {
		AtomicInteger atomicSortOrder = new AtomicInteger(aOffset);
		aCarModelSetItemList.forEach(aItem -> aItem.setSortOrder(atomicSortOrder.incrementAndGet()));
	}

	@Override
	public void validateCarModel(BCcDataId aCarModelId) {

		BCiCarModelDAO carModelDAO = getDaoManager().getCarModelDAO();
		BCcCarModelEO carModelEO = carModelDAO.getCarModel(aCarModelId, LockMode.NONE);

		List<BCxCarModelSetOverlappingException.BCcCarModelSet> carModelSetList = carModelEO.getCarModelSetItemCollection().stream()
				.map(BCcCarModelSetItemEO::getCarModelSet)
				.filter(e -> {
					List<BCcCarModelEO> carModelList = e.getCarModelSetItemCollection().stream()
							.map(BCcCarModelSetItemEO::getCarModel)
							.collect(Collectors.toList());

					List<BCcCarModelEO> invalidCarModelList = carModelHelper.validateCarModelSet(carModelList);
					return !invalidCarModelList.isEmpty();
				})
				.map(e -> new BCxCarModelSetOverlappingException.BCcCarModelSet(
						e.getCarModelSetName(),
						e.getCarModelSetCode())).collect(Collectors.toList());

		if (!carModelSetList.isEmpty()) {
			throw new BCxCarModelSetOverlappingException(
					BCsLocalizator.getText(BCrgPSAFSBundle.CAR_CORE_OVERLAPPINGMODELSETSMSG),
					BCsLocalizator.getText(BCrgPSAFSBundle.CAR_CORE_OVERLAPPINGMODELSETHINT),
					BCnMessageType.ERROR,
					carModelSetList);
		}
	}

	@Override
	public Map<BCnCarModelAttributeType, BCiCarModelAttributeCondition> resolveCarModelAttributeConditionMap(BCcDataId aCarModelId) {

		BCiCarModelDAO carModelDAO = getDaoManager().getCarModelDAO();
		BCcCarModelEO carModelEO = carModelDAO.getCarModel(aCarModelId, LockMode.NONE);

		Map<BCnCarModelAttributeType, BCiCarModelAttributeCondition> attributeConditionMap = carModelHelper.resolveCarModelAttributeConditionMap(
				carModelEO);
		return attributeConditionMap;
	}

	@Override
	public boolean resolveIsCarModelLcdvDefinitionSuperior(
			BCcDataId aCarModelId,
			Map<BCnCarModelAttributeType, BCiCarModelAttributeCondition> aCarModelAttributeConditionMap) {

		BCiCarModelDAO carModelDAO = getDaoManager().getCarModelDAO();
		BCcCarModelEO carModelEO = carModelDAO.getCarModel(aCarModelId, LockMode.NONE);

		Map<BCnCarModelAttributeType, BCiCarModelAttributeCondition> attributeConditionMap = carModelHelper.resolveCarModelAttributeConditionMap(
				carModelEO);

		boolean isCarModelLcdvDefinitionSuperior = carModelHelper.resolveIsCarModelLcdvDefinitionSuperior(
				carModelEO.getMarketMandantId(),
				attributeConditionMap,
				aCarModelAttributeConditionMap);
		return isCarModelLcdvDefinitionSuperior;
	}

	@Override
	public void calculateCarModelAttributeConditions(BCcDataId aCarModelId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();

		BCcCarModelEO carModelEO = carModelDAO.getCarModel(aCarModelId, LockMode.NONE);
		Map<BCnCarModelAttributeType, BCiCarModelAttributeCondition> attributeConditionMap = carModelHelper.resolveCarModelAttributeConditionMap(
				carModelEO);

		BCcCalculatedCarModelAttributeConditionsEO calculatedCarModelAttributeConditionsEO = carModelEO.getCalculatedCarModelAttributeConditions();

		if (attributeConditionMap.isEmpty()) {
			if (calculatedCarModelAttributeConditionsEO != null) {
				carModelDAO.deleteCalculatedCarModelAttributeConditions(calculatedCarModelAttributeConditionsEO);
			}
			return;
		}

		if (calculatedCarModelAttributeConditionsEO == null) {
			calculatedCarModelAttributeConditionsEO = new BCcCalculatedCarModelAttributeConditionsEO();
		}

		String carLineCode = carModelHelper.resolveCarModelAttributeValue(attributeConditionMap, BCnCarModelAttributeType.CAR_LINE);
		calculatedCarModelAttributeConditionsEO.setCarLineCode(carLineCode);

		if (StringUtils.isEmpty(carLineCode)) {
			throw new IllegalStateException("The car line code doesn't exist for the car model [" + aCarModelId + "]");
		}

		BCcExternalCarLineEO externalCarLineEO = carModelDAO.findExternalCarLine(carModelEO.getMarketMandantId(), carLineCode);
		calculatedCarModelAttributeConditionsEO.setCarLineName(externalCarLineEO == null ? null : externalCarLineEO.getCarLineName());

		Pair<String, Boolean> bodyCondition = resolveCarModelAttributeConditionPair(attributeConditionMap, BCnCarModelAttributeType.BODY);
		calculatedCarModelAttributeConditionsEO.setBodyCondition(bodyCondition.getLeft());
		calculatedCarModelAttributeConditionsEO.setBodyConditionIncluded(bodyCondition.getRight());

		Pair<String, Boolean> designCondition = resolveCarModelAttributeConditionPair(attributeConditionMap, BCnCarModelAttributeType.DESIGN);
		calculatedCarModelAttributeConditionsEO.setDesignCondition(designCondition.getLeft());
		calculatedCarModelAttributeConditionsEO.setDesignConditionIncluded(designCondition.getRight());

		Pair<String, Boolean> engineCondition = resolveCarModelAttributeConditionPair(attributeConditionMap, BCnCarModelAttributeType.ENGINE);
		calculatedCarModelAttributeConditionsEO.setEngineCondition(engineCondition.getLeft());
		calculatedCarModelAttributeConditionsEO.setEngineConditionIncluded(engineCondition.getRight());

		Pair<String, Boolean> gearBoxCondition = resolveCarModelAttributeConditionPair(
				attributeConditionMap,
				BCnCarModelAttributeType.GEAR_BOX);
		calculatedCarModelAttributeConditionsEO.setGearBoxCondition(gearBoxCondition.getLeft());
		calculatedCarModelAttributeConditionsEO.setGearBoxConditionIncluded(gearBoxCondition.getRight());

		Pair<String, Boolean> countryCondition = resolveCarModelAttributeConditionPair(attributeConditionMap, BCnCarModelAttributeType.COUNTRY);
		calculatedCarModelAttributeConditionsEO.setCountryCondition(countryCondition.getLeft());
		calculatedCarModelAttributeConditionsEO.setCountryConditionIncluded(countryCondition.getRight());

		Pair<String, Boolean> customerSegmentCondition = resolveCarModelAttributeConditionPair(
				attributeConditionMap,
				BCnCarModelAttributeType.CUSTOMER_SEGMENT);
		calculatedCarModelAttributeConditionsEO.setCustomerSegmentCondition(customerSegmentCondition.getLeft());
		calculatedCarModelAttributeConditionsEO.setCustomerSegmentConditionIncluded(customerSegmentCondition.getRight());

		Pair<String, Boolean> modelYearCondition = resolveCarModelAttributeConditionPair(
				attributeConditionMap,
				BCnCarModelAttributeType.MODEL_YEAR);
		calculatedCarModelAttributeConditionsEO.setModelYearCondition(modelYearCondition.getLeft());
		calculatedCarModelAttributeConditionsEO.setModelYearConditionIncluded(modelYearCondition.getRight());

		Pair<String, Boolean> fuelCondition = resolveCarModelAttributeConditionPair(attributeConditionMap, BCnCarModelAttributeType.FUEL);
		calculatedCarModelAttributeConditionsEO.setFuelTypeCondition(fuelCondition.getLeft());
		calculatedCarModelAttributeConditionsEO.setFuelTypeConditionIncluded(fuelCondition.getRight());

		Pair<String, Boolean> utilizationTypeCondition = resolveCarModelAttributeConditionPair(
				attributeConditionMap,
				BCnCarModelAttributeType.UTILIZATION);
		calculatedCarModelAttributeConditionsEO.setUtilizationTypeCondition(utilizationTypeCondition.getLeft());
		calculatedCarModelAttributeConditionsEO.setUtilizationTypeConditionIncluded(utilizationTypeCondition.getRight());

		Pair<String, Boolean> commercialCarModelCondition = resolveCarModelAttributeConditionPair(
				attributeConditionMap,
				BCnCarModelAttributeType.COMMERCIAL_CAR_MODEL);
		calculatedCarModelAttributeConditionsEO.setCommercialCarModelCondition(commercialCarModelCondition.getLeft());
		calculatedCarModelAttributeConditionsEO.setCommercialCarModelConditionIncluded(commercialCarModelCondition.getRight());

		Pair<String, Boolean> commercialCarModelVersionCondition = resolveCarModelAttributeConditionPair(
				attributeConditionMap,
				BCnCarModelAttributeType.COMMERCIAL_CAR_MODEL_VERSION);
		calculatedCarModelAttributeConditionsEO.setCommercialCarModelVersionCondition(commercialCarModelVersionCondition.getLeft());
		calculatedCarModelAttributeConditionsEO.setCommercialCarModelVersionConditionIncluded(commercialCarModelVersionCondition.getRight());

		Pair<String, Boolean> logisticCarModelVersionCondition = resolveCarModelAttributeConditionPair(
				attributeConditionMap,
				BCnCarModelAttributeType.LOGISTIC_CAR_MODEL_VERSION);
		calculatedCarModelAttributeConditionsEO.setLogisticCarModelVersionCondition(logisticCarModelVersionCondition.getLeft());
		calculatedCarModelAttributeConditionsEO.setLogisticCarModelVersionConditionIncluded(logisticCarModelVersionCondition.getRight());

		Pair<String, Boolean> serieCondition = resolveCarModelAttributeConditionPair(
				attributeConditionMap,
				BCnCarModelAttributeType.SERIE);
		calculatedCarModelAttributeConditionsEO.setSerieCondition(serieCondition.getLeft());
		calculatedCarModelAttributeConditionsEO.setSerieConditionIncluded(serieCondition.getRight());

		Pair<String, Boolean> specialSerieCondition = resolveCarModelAttributeConditionPair(
				attributeConditionMap,
				BCnCarModelAttributeType.SPECIAL_SERIE);
		calculatedCarModelAttributeConditionsEO.setSpecialSerieCondition(specialSerieCondition.getLeft());
		calculatedCarModelAttributeConditionsEO.setSpecialSerieConditionIncluded(specialSerieCondition.getRight());

		if (calculatedCarModelAttributeConditionsEO.getCarModel() == null) {
			calculatedCarModelAttributeConditionsEO.setCarModel(carModelEO);
			carModelDAO.insertCalculatedCarModelAttributeConditions(calculatedCarModelAttributeConditionsEO);
		}
	}

	private Pair<String, Boolean> resolveCarModelAttributeConditionPair(
			Map<BCnCarModelAttributeType, BCiCarModelAttributeCondition> aAttributeConditionMap,
			BCnCarModelAttributeType aAttributeType) {

		BCiCarModelAttributeCondition carModelAttributeCondition = aAttributeConditionMap.get(aAttributeType);
		if (carModelAttributeCondition == null) {
			return Pair.of(null, false);
		}
		Collection<String> includeCodeCollection = carModelAttributeCondition.getIncludeCodeCollection();
		Collection<String> excludeCodeCollection = carModelAttributeCondition.getExcludeCodeCollection();

		if (!includeCodeCollection.isEmpty() && !excludeCodeCollection.isEmpty()) {
			throw new IllegalStateException("Data inconsistancy - an attribute has included and excluded values");
		}

		if (!includeCodeCollection.isEmpty()) {
			return Pair.of(String.join(", ", includeCodeCollection), true);
		}
		else if (!excludeCodeCollection.isEmpty()) {
			return Pair.of(String.join(", ", excludeCodeCollection), false);
		}
		else {
			return Pair.of(null, false);
		}
	}

	@Override
	public void generateCarModelHistory(BCcDataId aCarModelId) {
		BCiCarModelDAO carModelDAO = getDaoManager().getCarModelDAO();

		BCcCarModelEO carModelEO = carModelDAO.getCarModel(aCarModelId, LockMode.NONE);
		insertCarModelHistory(carModelEO);
	}

	private void insertCarModelHistory(BCcCarModelEO aCarModelEO) {

		BCiCarModelDAO carModelDAO = getDaoManager().getCarModelDAO();

		BCcCarModelHistoryEO carModelHistoryEO = new BCcCarModelHistoryEO();
		carModelHistoryEO.setCarModel(aCarModelEO);
		carModelHistoryEO.setCarModelName(aCarModelEO.getCarModelName());
		carModelHistoryEO.setCarModelDescription(aCarModelEO.getCarModelDescription());
		carModelHistoryEO.setChangedBy(aCarModelEO.getChangedBy());
		carModelHistoryEO.setChangedAt(aCarModelEO.getChangedAt());

		carModelDAO.insertCarModelHistory(carModelHistoryEO);

		aCarModelEO.getCarModelAttributeCollection().forEach(e -> {
			BCcCarModelAttributeHistoryEO carModelAttributeHistoryEO = new BCcCarModelAttributeHistoryEO();
			carModelAttributeHistoryEO.setCarModelHistory(carModelHistoryEO);
			carModelAttributeHistoryEO.setAttributeType(e.getAttributeType());
			carModelAttributeHistoryEO.setIncluded(e.isIncluded());
			carModelAttributeHistoryEO.setValue(e.getValue());

			carModelDAO.insertCarModelAttributeHistory(carModelAttributeHistoryEO);
		});
	}

	@Override
	public Map<BCnCarModelAttributeType, String> resolveCarModelAttributeMap(BCcDataId aMarketMandantId, String aCarModelVersionCode) {

		BCiCarModelDAO carModelDAO = getDaoManager().getCarModelDAO();
		BCcExternalCarModelVersionEO externalCarModelVersionEO = carModelDAO.findExternalCarModelVersion(
				aMarketMandantId,
				aCarModelVersionCode);

		Map<BCnCarModelAttributeType, String> carModelAttributeMap = carModelHelper.resolveCarModelAttributes(externalCarModelVersionEO);
		return carModelAttributeMap;
	}

	@Override
	public boolean updateCarModelVersionsAndOptions(BCcDataId aCarModelId, boolean aUpdateProtocolBaseCondition) {

		BCiCarModelDAO carModelDAO = getDaoManager().getCarModelDAO();
		BCcCarModelEO carModelEO = carModelDAO.getCarModel(aCarModelId, LockMode.NONE);

		return updateCarModelVersionsAndOptions(carModelEO, null, aUpdateProtocolBaseCondition);
	}

	@Override
	public void updateCarModelTransactionVersionsAndOptions(BCcDataId aCarModelTransactionId) {
		BCiCarModelDAO carModelDAO = getDaoManager().getCarModelDAO();
		BCcCarModelTransactionEO carModelTransactionEO = carModelDAO.getCarModelTransaction(aCarModelTransactionId, LockMode.NONE);

		updateCarModelVersionsAndOptions(null, carModelTransactionEO, true);
	}

	private boolean updateCarModelVersionsAndOptions(
			BCcCarModelEO aCarModelEO,
			BCcCarModelTransactionEO aCarModelTransactionEO,
			boolean aUpdateProtocolBaseCondition) {

		if (aCarModelEO == null && aCarModelTransactionEO == null) {
			throw new IllegalArgumentException();
		}
		if (aCarModelEO != null && aCarModelTransactionEO != null) {
			throw new IllegalArgumentException();
		}
		BCiCarModelEO carModelEO;
		carModelEO = Objects.requireNonNullElse(aCarModelEO, aCarModelTransactionEO);

		BCiDaoManager daoManager = getDaoManager();
		BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();

		Map<BCnCarModelAttributeType, BCiCarModelAttributeCondition> carModelAttributeConditionMap = carModelHelper.resolveCarModelAttributeConditionMap(
				carModelEO);
		List<BCcExternalCarModelVersionEO> externalCarModelVersionList;
		if (!carModelAttributeConditionMap.isEmpty()) {
			externalCarModelVersionList = carModelDAO.getExternalCarModelVersionList(
					carModelEO.getMarketMandantId(),
					carModelAttributeConditionMap,
					false);
		}
		else {
			externalCarModelVersionList = Collections.emptyList();
		}

		Collection<BCcCarModelVersionEO> carModelVersionCollection = carModelEO.getCarModelVersionCollection();
		Map<BCcDataId, BCcCarModelVersionEO> carModelVersionMap = carModelVersionCollection.stream()
				.collect(Collectors.toMap(e -> e.getExternalCarModelVersion().getExternalCarModelVersionId(), e -> e));

		BCcCarModelVersionEO defaultCarModelVersionEO = carModelEO.getDefaultCarModelVersion();
		boolean isDefaultVersionInvalid = true;

		for (BCcExternalCarModelVersionEO externalCarModelVersionEO : externalCarModelVersionList) {
			BCcCarModelVersionEO carModelVersionEO = carModelVersionMap.remove(externalCarModelVersionEO.getExternalCarModelVersionId());
			if (carModelVersionEO == null) {
				carModelVersionEO = new BCcCarModelVersionEO();
				carModelVersionEO.setCarModel(aCarModelEO);
				carModelVersionEO.setCarModelTransaction(aCarModelTransactionEO);
				carModelVersionEO.setExternalCarModelVersion(externalCarModelVersionEO);
			}
			else if (BCsObjectUtils.objectsEqual(defaultCarModelVersionEO, carModelVersionEO)) {
				isDefaultVersionInvalid = false;
			}

			carModelVersionEO.setDeleted(false);
			carModelVersionEO.setSortOrder(externalCarModelVersionEO.getSortOrder());

			if (carModelVersionEO.getCarModelVersionId() == null) {
				carModelDAO.insertCarModelVersion(carModelVersionEO);
			}
		}

		for (BCcCarModelVersionEO carModelVersionEO : carModelVersionMap.values()) {
			boolean isCarModelVersionReferenced = carModelDAO.resolveIsCarModelVersionReferenced(carModelVersionEO.getCarModelVersionId());
			if (isCarModelVersionReferenced) {
				carModelVersionEO.setDeleted(true);
			}
			else {
				carModelDAO.deleteCarModelVersion(carModelVersionEO);
			}
		}
		if (isDefaultVersionInvalid) {
			carModelEO.setDefaultCarModelVersion(null);
		}

		carModelEO.setCarModelVersionDataGenerated(true);
		carModelDAO.flush();

		Map<BCcExternalCarModelOptionEO, BCiExternalCarModelOptionItemOTO> externalCarModelOptionMap = carModelDAO.getExternalCarModelOptionMap(
				aCarModelEO != null ? aCarModelEO.getCarModelId() : null,
				aCarModelTransactionEO != null ? aCarModelTransactionEO.getCarModelTransactionId() : null,
				false,
				false);
		Map<BCcExternalCarModelOptionEO, BCcCarModelOptionEO> carModelOptionMap = carModelEO.getCarModelOptionCollection().stream().collect(
				Collectors.toMap(
						BCcCarModelOptionEO::getExternalCarModelOption,
						e -> e));

		boolean carModelOptionChanged = false;

		for (Map.Entry<BCcExternalCarModelOptionEO, BCiExternalCarModelOptionItemOTO> entry : externalCarModelOptionMap.entrySet()) {
			BCcExternalCarModelOptionEO externalCarModelOptionEO = entry.getKey();
			BCiExternalCarModelOptionItemOTO externalCarModelOptionItemOTO = entry.getValue();

			BCcCarModelOptionEO carModelOptionEO = carModelOptionMap.remove(externalCarModelOptionEO);
			if (carModelOptionEO == null) {
				carModelOptionEO = new BCcCarModelOptionEO();
				carModelOptionEO.setCarModel(aCarModelEO);
				carModelOptionEO.setCarModelTransaction(aCarModelTransactionEO);
				carModelOptionEO.setExternalCarModelOption(externalCarModelOptionEO);
			}

			carModelOptionEO.setValidSince(externalCarModelOptionItemOTO.getMinimalValidSince());
			carModelOptionEO.setValidUntil(externalCarModelOptionItemOTO.getMaximalValidUntil());
			carModelOptionEO.setMinimalPrice(externalCarModelOptionItemOTO.getMinimalPrice());
			carModelOptionEO.setMaximalPrice(externalCarModelOptionItemOTO.getMaximalPrice());
			carModelOptionEO.setDeleted(false);
			carModelOptionEO.setSortOrder(externalCarModelOptionEO.getSortOrder());

			if (carModelOptionEO.getCarModelOptionId() == null) {
				carModelDAO.insertCarModelOption(carModelOptionEO);
				carModelOptionChanged = true;
			}
		}

		for (BCcCarModelOptionEO carModelOptionEO : carModelOptionMap.values()) {
			boolean isCarModelOptionReferenced = carModelDAO.resolveIsCarModelOptionReferenced(carModelOptionEO.getCarModelOptionId());
			if (isCarModelOptionReferenced) {
				carModelOptionEO.setDeleted(true);
			}
			else {
				carModelDAO.deleteCarModelOption(carModelOptionEO);
				carModelOptionChanged = true;
			}
		}

		if (aUpdateProtocolBaseCondition && carModelOptionChanged && aCarModelEO != null) {
			protocolBaseConditionHelper.updateProtocolBaseConditionOptions(Collections.singletonList(aCarModelEO.getCarModelId()));
		}

		carModelEO.setCarModelOptionDataGenerated(true);

		return carModelOptionChanged;
	}

	@Override
	public BCcDataId resolveCarModelOption(BCcDataId aCarModelId, BCcDataId aCarModelOptionId) {
		BCiCarModelDAO carModelDAO = getDaoManager().getCarModelDAO();

		BCcCarModelEO carModelEO = carModelDAO.getCarModel(aCarModelId, LockMode.NONE);
		BCcCarModelOptionEO carModelOptionEO = carModelDAO.getCarModelOption(aCarModelOptionId, LockMode.NONE);

		BCcCarModelOptionEO recalculatedCarModelOptionEO = carModelHelper.resolveCarModelOption(
				carModelEO,
				carModelOptionEO);
		return recalculatedCarModelOptionEO != null ? recalculatedCarModelOptionEO.getCarModelOptionId() : null;
	}

	@Override
	public BCcDataId resolveCarModelVersion(BCcDataId aCarModelId, BCcDataId aCarModelVersionId) {
		BCiCarModelDAO carModelDAO = getDaoManager().getCarModelDAO();

		BCcCarModelEO carModelEO = carModelDAO.getCarModel(aCarModelId, LockMode.NONE);
		BCcCarModelVersionEO carModelVersionEO = carModelDAO.getCarModelVersion(aCarModelVersionId, LockMode.NONE);

		BCcCarModelVersionEO recalculatedCarModelVersionEO = carModelHelper.resolveCarModelVersion(carModelEO, carModelVersionEO);
		return recalculatedCarModelVersionEO != null ? recalculatedCarModelVersionEO.getCarModelVersionId() : null;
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
