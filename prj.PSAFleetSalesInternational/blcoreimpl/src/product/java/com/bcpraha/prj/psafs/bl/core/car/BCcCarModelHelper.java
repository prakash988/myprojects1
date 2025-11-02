package com.bcpraha.prj.psafs.bl.core.car;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Stack;
import java.util.function.Predicate;
import java.util.stream.Collectors;

import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Component;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.prj.psafs.bl.common.car.BCiCarModelAttributeCondition;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeState;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeType;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelDefinitionType;
import com.bcpraha.prj.psafs.bl.core.common.BCcCommonHelper;
import com.bcpraha.prj.psafs.dal.dao.car.BCiCarModelDAO;
import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoConsts;
import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoUtils;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelAttributeEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelOptionEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelVersionEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCiCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarModelOptionEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarModelVersionEO;

/**
 * <p>
 * Title: {@link BCcCarModelHelper}
 * </p>
 * <p>
 * Description: Car Model Helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 02.11.2020 14:10
 */
@Component
public class BCcCarModelHelper extends BCcCommonHelper {

	private static final int CAR_LINE_LENGTH = 4;
	private static final int CAR_BODY_LENGTH = 2;
	private static final int CAR_DESIGN_LENGTH = 1;
	private static final int CAR_ENGINE_LENGTH = 2;
	private static final int CAR_GEAR_BOX_LENGTH = 1;
	private static final int CAR_COUNTRY_LENGTH = 2;
	private static final int CAR_CUSTOMER_SEGMENT_LENGTH = 2;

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
			BCnCarModelAttributeType.COMMERCIAL_CAR_MODEL,
			BCnCarModelAttributeType.COMMERCIAL_CAR_MODEL_VERSION,
			BCnCarModelAttributeType.LOGISTIC_CAR_MODEL_VERSION,
			BCnCarModelAttributeType.SERIE,
			BCnCarModelAttributeType.SPECIAL_SERIE
	};

	/**
	 * Finds the the car model attributes for lcdv code.
	 *
	 * @param aExternalCarModelVersionEO the lcdv code
	 * @return the map of car model attributes
	 */
	public Map<BCnCarModelAttributeType, String> resolveCarModelAttributes(
			BCcExternalCarModelVersionEO aExternalCarModelVersionEO) {

		if (aExternalCarModelVersionEO == null) {
			return Collections.emptyMap();
		}

		Map<BCnCarModelAttributeType, String> parsedCarModelAttributeMap = resolveCarModeAttributeMap(
				new HashMap<>(),
				aExternalCarModelVersionEO);

		return parsedCarModelAttributeMap;
	}

	/**
	 * Finds the the car model attributes for lcdv code.
	 *
	 * @param aMarketMandantId market mandant id
	 * @param aLcdvCode the lcdv code
	 * @return the map of car model attributes
	 */
	public Map<BCnCarModelAttributeType, String> parseCarModelAttributesFromLcdvCode(BCcDataId aMarketMandantId, String aLcdvCode) {

		Map<BCnCarModelAttributeType, String> carModelAttributeMap = new HashMap<>();
		if (StringUtils.isEmpty(aLcdvCode)) {
			return carModelAttributeMap;
		}

		int i = 0;
		carModelAttributeMap.put(
				BCnCarModelAttributeType.CAR_LINE,
				StringUtils.substring(aLcdvCode, i, i + CAR_LINE_LENGTH));
		i += CAR_LINE_LENGTH;

		carModelAttributeMap.put(
				BCnCarModelAttributeType.BODY,
				StringUtils.substring(aLcdvCode, i, i + CAR_BODY_LENGTH));
		i += CAR_BODY_LENGTH;

		carModelAttributeMap.put(
				BCnCarModelAttributeType.DESIGN,
				StringUtils.substring(aLcdvCode, i, i + CAR_DESIGN_LENGTH));
		i += CAR_DESIGN_LENGTH;

		carModelAttributeMap.put(
				BCnCarModelAttributeType.ENGINE,
				StringUtils.substring(aLcdvCode, i, i + CAR_ENGINE_LENGTH));
		i += CAR_ENGINE_LENGTH;

		carModelAttributeMap.put(
				BCnCarModelAttributeType.GEAR_BOX,
				StringUtils.substring(aLcdvCode, i, i + CAR_GEAR_BOX_LENGTH));
		i += CAR_GEAR_BOX_LENGTH;

		carModelAttributeMap.put(
				BCnCarModelAttributeType.COUNTRY,
				StringUtils.substring(aLcdvCode, i, i + CAR_COUNTRY_LENGTH));
		i += CAR_COUNTRY_LENGTH;

		carModelAttributeMap.put(
				BCnCarModelAttributeType.CUSTOMER_SEGMENT,
				StringUtils.substring(aLcdvCode, i, i + CAR_CUSTOMER_SEGMENT_LENGTH));
		i += CAR_CUSTOMER_SEGMENT_LENGTH;

		carModelAttributeMap.put(
				BCnCarModelAttributeType.MODEL_YEAR,
				StringUtils.substring(aLcdvCode, i, i + 2));

		String carUtilizationCode;
		String carLineUtilizationCode = StringUtils.substring(aLcdvCode, 0, 1);
		if ("1".equals(carLineUtilizationCode)) {
			carUtilizationCode = BCsCommonDaoConsts.PRIVATE_CAR_MODEL_PSA_UTILIZATION_CODE;
		}
		else if ("2".equals(carLineUtilizationCode)) {
			carUtilizationCode = BCsCommonDaoConsts.BUSINESS_CAR_MODEL_PSA_UTILIZATION_CODE;
		}
		else {
			carUtilizationCode = null;
		}
		if (carUtilizationCode != null) {
			carModelAttributeMap.put(BCnCarModelAttributeType.UTILIZATION, carUtilizationCode);
		}

		return carModelAttributeMap;
	}

	private Map<BCnCarModelAttributeType, String> resolveCarModeAttributeMap(
			Map<BCnCarModelAttributeType, String> aCarModelAttributeMap,
			BCcExternalCarModelVersionEO aExternalCarModelVersionEO) {

		if (aExternalCarModelVersionEO == null) {
			return aCarModelAttributeMap;
		}

		BCnCarModelDefinitionType carModelDefinitionType = aExternalCarModelVersionEO.getCarModelDefinitionType();

		appendCarModelAttribute(
				aCarModelAttributeMap,
				carModelDefinitionType,
				BCnCarModelAttributeType.CAR_LINE,
				aExternalCarModelVersionEO.getCarLineCode());
		appendCarModelAttribute(
				aCarModelAttributeMap,
				carModelDefinitionType,
				BCnCarModelAttributeType.COMMERCIAL_CAR_MODEL,
				aExternalCarModelVersionEO.getCommercialCarModelCode());
		appendCarModelAttribute(
				aCarModelAttributeMap,
				carModelDefinitionType,
				BCnCarModelAttributeType.COMMERCIAL_CAR_MODEL_VERSION,
				aExternalCarModelVersionEO.getCommercialCarModelVersionCode());
		appendCarModelAttribute(
				aCarModelAttributeMap,
				carModelDefinitionType,
				BCnCarModelAttributeType.LOGISTIC_CAR_MODEL_VERSION,
				aExternalCarModelVersionEO.getLogisticCarModelVersionCode());
		appendCarModelAttribute(
				aCarModelAttributeMap,
				carModelDefinitionType,
				BCnCarModelAttributeType.SERIE,
				aExternalCarModelVersionEO.getCarModelSerieCode());
		appendCarModelAttribute(
				aCarModelAttributeMap,
				carModelDefinitionType,
				BCnCarModelAttributeType.SPECIAL_SERIE,
				aExternalCarModelVersionEO.getCarModelSpecialSerieCode());
		appendCarModelAttribute(
				aCarModelAttributeMap,
				carModelDefinitionType,
				BCnCarModelAttributeType.BODY,
				aExternalCarModelVersionEO.getCarBodyCode());
		appendCarModelAttribute(
				aCarModelAttributeMap,
				carModelDefinitionType,
				BCnCarModelAttributeType.DESIGN,
				aExternalCarModelVersionEO.getCarDesignCode());
		appendCarModelAttribute(
				aCarModelAttributeMap,
				carModelDefinitionType,
				BCnCarModelAttributeType.ENGINE,
				aExternalCarModelVersionEO.getCarEngineCode());
		appendCarModelAttribute(
				aCarModelAttributeMap,
				carModelDefinitionType,
				BCnCarModelAttributeType.GEAR_BOX,
				aExternalCarModelVersionEO.getCarGearBoxCode());
		appendCarModelAttribute(
				aCarModelAttributeMap,
				carModelDefinitionType,
				BCnCarModelAttributeType.COUNTRY,
				aExternalCarModelVersionEO.getCarCountryCode());
		appendCarModelAttribute(
				aCarModelAttributeMap,
				carModelDefinitionType,
				BCnCarModelAttributeType.CUSTOMER_SEGMENT,
				aExternalCarModelVersionEO.getCarCustomerSegmentCode());
		appendCarModelAttribute(
				aCarModelAttributeMap,
				carModelDefinitionType,
				BCnCarModelAttributeType.MODEL_YEAR,
				aExternalCarModelVersionEO.getCarModelYearCode() + aExternalCarModelVersionEO.getCarModelYearVersionCode());
		appendCarModelAttribute(
				aCarModelAttributeMap,
				carModelDefinitionType,
				BCnCarModelAttributeType.UTILIZATION,
				aExternalCarModelVersionEO.getCarUtilizationCode());
		appendCarModelAttribute(
				aCarModelAttributeMap,
				carModelDefinitionType,
				BCnCarModelAttributeType.FUEL,
				aExternalCarModelVersionEO.getCarFuelCode());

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

	/**
	 * Resolves car model attribute condition map
	 *
	 * @param aCarModelEO car model EO
	 * @return car model attribute condition map
	 */
	public Map<BCnCarModelAttributeType, BCiCarModelAttributeCondition> resolveCarModelAttributeConditionMap(BCiCarModelEO aCarModelEO) {

		Map<BCnCarModelAttributeType, BCiCarModelAttributeCondition> attributeConditionMap = aCarModelEO.getCarModelAttributeCollection().stream()
				.collect(Collectors.groupingBy(
						BCcCarModelAttributeEO::getAttributeType,
						Collectors.collectingAndThen(Collectors.toSet(), BCcCarModelAttributeCondition::new)));

		return attributeConditionMap;
	}

	/**
	 * Resolves the car model attribute value
	 *
	 * @param aAttributeConditionMap the car model attribute map
	 * @param aAttributeType the car model attribute
	 * @return the attribute value
	 */
	public String resolveCarModelAttributeValue(
			Map<BCnCarModelAttributeType, BCiCarModelAttributeCondition> aAttributeConditionMap,
			BCnCarModelAttributeType aAttributeType) {

		BCiCarModelAttributeCondition carModelAttributeCondition = aAttributeConditionMap.get(aAttributeType);
		Collection<String> includeCodeCollection = carModelAttributeCondition.getIncludeCodeCollection();
		Collection<String> excludeCodeCollection = carModelAttributeCondition.getExcludeCodeCollection();

		if (!excludeCodeCollection.isEmpty()) {
			throw new IllegalStateException("Data inconsistancy - car line attribute is exluded");
		}

		if (includeCodeCollection.size() > 1) {
			throw new IllegalStateException("Data inconsistancy - more than one car line attribute found");
		}

		return includeCodeCollection.stream().findAny().orElse(null);
	}

	/**
	 * Check that the otherCarModel contains at least the same (or more) lcdv codes as the first car model
	 *
	 * @param aCarModelEO car model
	 * @param aOtherCarModelEO tested car model
	 * @return true if other car model contains superset of first model lcdv codes
	 */
	public boolean resolveIsCarModelLcdvDefinitionSuperior(BCcCarModelEO aCarModelEO, BCcCarModelEO aOtherCarModelEO) {

		Map<BCnCarModelAttributeType, BCiCarModelAttributeCondition> attributeConditionMap = resolveCarModelAttributeConditionMap(aCarModelEO);
		Map<BCnCarModelAttributeType, BCiCarModelAttributeCondition> otherAttributeConditionMap = resolveCarModelAttributeConditionMap(
				aOtherCarModelEO);

		boolean isCarModelLcdvDefinitionSuperior = resolveIsCarModelLcdvDefinitionSuperior(
				aCarModelEO.getMarketMandantId(),
				attributeConditionMap,
				otherAttributeConditionMap);
		return isCarModelLcdvDefinitionSuperior;
	}

	/**
	 * @param aMarketMandantId the market mandant id
	 * @param aAttributeConditionMap attribute condition map
	 * @param aOtherAttributeConditionMap tested attribute condition map
	 * @return true if other car model contains superset of first model lcdv codes
	 */
	public boolean resolveIsCarModelLcdvDefinitionSuperior(
			BCcDataId aMarketMandantId,
			Map<BCnCarModelAttributeType, BCiCarModelAttributeCondition> aAttributeConditionMap,
			Map<BCnCarModelAttributeType, BCiCarModelAttributeCondition> aOtherAttributeConditionMap) {

		BCiCarModelDAO carModelDAO = getDaoManager().getCarModelDAO();

		List<BCcExternalCarModelVersionEO> externalCarModelVersionList = carModelDAO.getExternalCarModelVersionList(
				aMarketMandantId,
				aAttributeConditionMap,
				false,
				BCnCarModelAttributeState.OPEN,
				BCnCarModelAttributeState.DEPRECATED);

		List<BCcExternalCarModelVersionEO> otherExternalCarModelVersionList = carModelDAO.getExternalCarModelVersionList(
				aMarketMandantId,
				aOtherAttributeConditionMap,
				false,
				BCnCarModelAttributeState.OPEN,
				BCnCarModelAttributeState.DEPRECATED);

		externalCarModelVersionList.removeAll(otherExternalCarModelVersionList);
		return externalCarModelVersionList.isEmpty();
	}

	/**
	 * Return car models which contains at least one of given versions
	 *
	 * @param aCarModelList car model list
	 * @param aExternalCarModelVersionList version list
	 * @param aAdditionalCarModelRelevanceResolver additional relevance resolver
	 * @return relevant car model id set
	 */
	public Set<BCcDataId> resolveRelevantCarModels(
			List<BCcCarModelEO> aCarModelList,
			List<BCcExternalCarModelVersionEO> aExternalCarModelVersionList,
			Predicate<BCcCarModelEO> aAdditionalCarModelRelevanceResolver) {

		Set<BCcDataId> externalCarModelVersionIdSet = new HashSet<>();
		BCcExternalCarModelVersionDescriptorNode externalCarModelVersionDescriptorNode = new BCcExternalCarModelVersionDescriptorNode(
				null,
				null);
		aExternalCarModelVersionList.forEach(e -> {
			resolveExternalCarModelVersionDescriptorNode(e, externalCarModelVersionDescriptorNode);
			externalCarModelVersionIdSet.add(e.getExternalCarModelVersionId());
		});

		Set<BCcDataId> relevantCarModelIdSet = aCarModelList.stream()
				.filter(aCarModelEO -> {
					if (aAdditionalCarModelRelevanceResolver != null) {
						boolean isRelevant = aAdditionalCarModelRelevanceResolver.test(aCarModelEO);
						if (isRelevant) {
							return true;
						}
					}

					return resolveIsRelevantCarModel(externalCarModelVersionDescriptorNode, externalCarModelVersionIdSet, aCarModelEO);
				})
				.map(BCcCarModelEO::getCarModelId).collect(Collectors.toSet());
		return relevantCarModelIdSet;
	}

	private boolean resolveIsRelevantCarModel(
			BCcExternalCarModelVersionDescriptorNode aExternalCarModelVersionDescriptorNode,
			Set<BCcDataId> aExternalCarModelVersionIdSet,
			BCiCarModelEO aCarModelEO) {

		boolean carModelVersionExist = aCarModelEO.getCarModelVersionCollection().stream().anyMatch(e -> aExternalCarModelVersionIdSet.contains(
				e.getExternalCarModelVersion().getExternalCarModelVersionId()));
		if (carModelVersionExist) {
			return true;
		}

		Map<BCnCarModelAttributeType, List<BCcCarModelAttributeEO>> carModelAttributeTypeListMap = aCarModelEO.getCarModelAttributeCollection().stream()
				.collect(Collectors.groupingBy(BCcCarModelAttributeEO::getAttributeType));

		// invalid models
		if (carModelAttributeTypeListMap.isEmpty()) {
			return false;
		}

		Stack<BCcExternalCarModelVersionDescriptorNode> stack = new Stack<>();
		stack.push(aExternalCarModelVersionDescriptorNode);
		while (!stack.isEmpty()) {
			BCcExternalCarModelVersionDescriptorNode externalCarModelVersionDescriptorNode = stack.pop();

			BCnCarModelAttributeType carModelAttributeType = externalCarModelVersionDescriptorNode.getCarModelAttributeType();
			List<BCcCarModelAttributeEO> carModelAttributeList = carModelAttributeTypeListMap.get(carModelAttributeType);
			boolean isValidAttribute = resolveIsValidAttribute(
					carModelAttributeList,
					externalCarModelVersionDescriptorNode.getCarModelAttributeCode());
			if (isValidAttribute) {
				if (externalCarModelVersionDescriptorNode.getNextCarModelAttributeType() == null) {
					return true;
				}
				externalCarModelVersionDescriptorNode.getExternalCarModelVersionDescriptorNodeList().forEach(stack::push);
			}
		}

		return false;
	}

	private boolean resolveIsValidAttribute(List<BCcCarModelAttributeEO> aCarModelAttributeList, String aAttributeCode) {
		if (aCarModelAttributeList == null || aCarModelAttributeList.isEmpty()) {
			return true;
		}
		BCcCarModelAttributeEO firstCarModelAttributeEO = aCarModelAttributeList.get(0);
		BCnCarModelAttributeType attributeType = firstCarModelAttributeEO.getAttributeType();
		boolean included = firstCarModelAttributeEO.isIncluded();

		if (aAttributeCode == null) {
			return !included;
		}

		boolean containsCode = aCarModelAttributeList.stream().anyMatch(aCarModelAttributeEO -> {
			String value = aCarModelAttributeEO.getValue();
			if (BCnCarModelAttributeType.MODEL_YEAR.equals(attributeType) && value.length() == 2 && value.endsWith("*")) {
				return BCsObjectUtils.objectsEqual(StringUtils.substring(aAttributeCode, 0, 1), StringUtils.substring(value, 0, 1));
			}
			return BCsObjectUtils.objectsEqual(value, aAttributeCode);
		});

		return included == containsCode;

	}

	private void resolveExternalCarModelVersionDescriptorNode(
			BCcExternalCarModelVersionEO aExternalCarModelVersionEO,
			BCcExternalCarModelVersionDescriptorNode aExternalCarModelVersionDescriptorNode) {

		Map<BCnCarModelAttributeType, String> carModelAttributeMap = resolveCarModeAttributeMap(new HashMap<>(), aExternalCarModelVersionEO);

		BCcExternalCarModelVersionDescriptorNode nextExternalCarModelVersionDescriptorNode = aExternalCarModelVersionDescriptorNode;
		while (nextExternalCarModelVersionDescriptorNode != null) {
			String carModelAttributeCode = carModelAttributeMap.get(nextExternalCarModelVersionDescriptorNode.getNextCarModelAttributeType());
			nextExternalCarModelVersionDescriptorNode = nextExternalCarModelVersionDescriptorNode.addNextExternalCarModelVersionDescriptorNode(
					carModelAttributeCode);
		}

	}

	private void appendCarModelAttribute(
			Map<BCnCarModelAttributeType, String> aCarModelAttributeCodeMap,
			BCnCarModelDefinitionType aCarModelDefinitionType,
			BCnCarModelAttributeType aCarModelAttributeType,
			String aCarModelAttributeCode) {

		if (StringUtils.isEmpty(aCarModelAttributeCode)) {
			return;
		}
		boolean isSupportedCarModelAttribute = aCarModelAttributeType.resolveIsSupportedCarModelAttribute(aCarModelDefinitionType);
		if (!isSupportedCarModelAttribute) {
			return;
		}

		aCarModelAttributeCodeMap.put(aCarModelAttributeType, aCarModelAttributeCode);
	}

	/**
	 * Validates car model set
	 *
	 * @param aCarModelCollection the car model collection
	 * @param <T> car model
	 * @return the invalid car model id list
	 */
	public <T extends BCiCarModelEO> List<T> validateCarModelSet(Collection<T> aCarModelCollection) {
		if (SPECIFIED_ATTRIBUTE_ORDER.length != BCnCarModelAttributeType.values().length) {
			throw new IllegalStateException(
					"private constant variable SPECIFIED_ATTRIBUTE_TYPE does not contain all BCnCarModelAttributeType values!");
		}

		Map<T, Map<BCnCarModelAttributeType, BCcCarModelAttributesSet>> carModelAttributeMap = aCarModelCollection.stream()
				.collect(Collectors.toMap(aCarModelEO -> aCarModelEO, aCarModelEO -> aCarModelEO.getCarModelAttributeCollection().stream()
						.collect(Collectors.groupingBy(
								BCcCarModelAttributeEO::getAttributeType,
								Collectors.collectingAndThen(Collectors.toList(), BCcCarModelAttributesSet::new)))));

		List<T> result = new ArrayList<>();

		Set<T> carModelSet = new HashSet<>(aCarModelCollection);

		validateCarModelAttribute(carModelAttributeMap, carModelSet, result, 0);

		return result;
	}

	/**
	 * Function divides a List of carModelSets to a different groups based on actual BCnCarModelAttributeType.
	 * These groups are stored as List in map, every list consist of carModelSetIds with same value for given attribute.
	 * There are two special cases, when a carModelId is put to group not so intuitively.
	 *
	 * 1. CarModelSet has value for given Attribute. InThat means carModelSet has no restriction for that Attribute and therefore,
	 * we put a car model set to all groups.
	 *
	 * 2. CarModelSet negate all possible values for given Attribute. That means, no other carModelSet is similar, only the one with all possible values negated.
	 * That means, we create a special group in map with StringUtils.EMPTY key and put all these carModelSets here.
	 *
	 * At the end, the function is recursively called upon groups with more than one car with next Attribute.
	 *
	 * @param aCarModelAttributeMap a map of cars and its carModelAttributeCollection grouped by BCnCarModelAttributeType
	 * @param aUnresolvedCarModelList a List of cars that has not been yet distinguished
	 * @param aResult a List of carModelId that have non-distinguishable attributes
	 * @param aAttributeIndent index to the SPECIFIED_ATTRIBUTE_ORDER array
	 */
	private <T extends BCiCarModelEO> void validateCarModelAttribute(
			Map<T, Map<BCnCarModelAttributeType, BCcCarModelAttributesSet>> aCarModelAttributeMap,
			Set<T> aUnresolvedCarModelList,
			List<T> aResult,
			int aAttributeIndent) {

		if (aAttributeIndent == SPECIFIED_ATTRIBUTE_ORDER.length) { //if there is nothing columns to compare
			aResult.addAll(aUnresolvedCarModelList); //unresolved results
			return;
		}
		BCnCarModelAttributeType actualAttribute = SPECIFIED_ATTRIBUTE_ORDER[aAttributeIndent];

		Map<String, Set<T>> possibleValuesMap = new HashMap<>();
		//possible values map
		possibleValuesMap.put(StringUtils.EMPTY, new HashSet<>());

		for (T carModelEO : aUnresolvedCarModelList) {
			BCcCarModelAttributesSet carModelAttributeSet = aCarModelAttributeMap.get(carModelEO).get(actualAttribute);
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

		for (T carModelEO : aUnresolvedCarModelList) {
			BCcCarModelAttributesSet carModelAttributeSet = aCarModelAttributeMap.get(carModelEO).get(actualAttribute);
			if (carModelAttributeSet == null) { //if car model does not have attribute
				possibleValuesMap.values().forEach(aCarModelSet -> aCarModelSet.add(carModelEO));
				continue;
			}
			Set<String> carModelAttributeValueSet = carModelAttributeSet.getAttributes();

			if (!carModelAttributeSet.isIncluded()) {//if not included find opposite
				carModelAttributeValueSet = negateAttributes(carModelAttributeValueSet, possibleValuesMap, actualAttribute);
			}

			//check car list of attributes
			for (String attributeValue : carModelAttributeValueSet) {
				possibleValuesMap.get(attributeValue).add(carModelEO);
				if (BCnCarModelAttributeType.MODEL_YEAR.equals(actualAttribute)) {
					if (attributeValue.endsWith("*")) {
						possibleValuesMap.entrySet().stream()
								.filter(aEntry -> !aEntry.getKey().equals(StringUtils.EMPTY) && aEntry.getKey().charAt(0) == attributeValue.charAt(0))
								.forEach(aEntry -> aEntry.getValue().add(carModelEO));
					}
				}
			}
		}

		Set<Set<T>> furtherValidatedCarModelSets = new HashSet<>();
		for (Map.Entry<String, Set<T>> entry : possibleValuesMap.entrySet()) {
			Set<T> carModelSet = entry.getValue();
			if (carModelSet.size() > 1) {
				if (!isSubset(carModelSet, entry.getKey(), possibleValuesMap)) {
					if (!furtherValidatedCarModelSets.contains(carModelSet)) {
						furtherValidatedCarModelSets.add(carModelSet);
						validateCarModelAttribute(aCarModelAttributeMap, carModelSet, aResult, aAttributeIndent + 1);
					}
				}
			}
		}
	}

	private <T extends BCiCarModelEO> Set<String> negateAttributes(
			Set<String> aNegativeValueSet,
			Map<String, Set<T>> aPossibleValuesMap,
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

	private <T extends BCiCarModelEO> boolean isSubset(Set<T> aCarModelSet, String aSkipValue, Map<String, Set<T>> aAllCarModelSets) {
		for (Map.Entry<String, Set<T>> entry : aAllCarModelSets.entrySet()) {
			if (entry.getKey().equals(aSkipValue)) {
				continue;
			}
			if (aCarModelSet.size() > entry.getValue().size()) {
				continue;
			}
			if (entry.getValue().containsAll(aCarModelSet) && entry.getValue().size() != aCarModelSet.size()) {
				return true;
			}
		}
		return false;
	}

	/**
	 * Resolves car model option
	 *
	 * @param aCarModelEO car model EO
	 * @param aCarModelOptionEO car model option
	 * @return car model option
	 */
	public BCcCarModelOptionEO resolveCarModelOption(BCcCarModelEO aCarModelEO, BCcCarModelOptionEO aCarModelOptionEO) {
		if (aCarModelEO == null) {
			return aCarModelOptionEO;
		}

		if (BCsObjectUtils.objectsEqual(aCarModelEO, aCarModelOptionEO.getCarModel())) {
			return aCarModelOptionEO;
		}

		BCiCarModelDAO carModelDAO = getDaoManager().getCarModelDAO();
		BCcCarModelOptionEO carModelOptionEO = carModelDAO.findCarModelOption(
				aCarModelEO.getCarModelId(),
				aCarModelOptionEO.getExternalCarModelOptionId());

		if (carModelOptionEO != null) {
			return carModelOptionEO;
		}

		if (!BCsCommonDaoUtils.resolveIsSameCarModel(aCarModelEO, aCarModelOptionEO.getEffectiveCarModel())) {
			return null;
		}

		BCcExternalCarModelOptionEO externalCarModelOptionEO = aCarModelOptionEO.getExternalCarModelOption();

		BCcCarModelOptionEO newCarModelOptionEO = new BCcCarModelOptionEO();
		newCarModelOptionEO.setCarModel(aCarModelEO);
		newCarModelOptionEO.setExternalCarModelOption(externalCarModelOptionEO);
		newCarModelOptionEO.setValidSince(aCarModelOptionEO.getValidSince());
		newCarModelOptionEO.setValidUntil(aCarModelOptionEO.getValidUntil());
		newCarModelOptionEO.setMinimalPrice(aCarModelOptionEO.getMinimalPrice());
		newCarModelOptionEO.setMaximalPrice(aCarModelOptionEO.getMaximalPrice());
		newCarModelOptionEO.setDeleted(true);
		newCarModelOptionEO.setSortOrder(externalCarModelOptionEO.getSortOrder());

		carModelDAO.insertCarModelOption(newCarModelOptionEO);
		return newCarModelOptionEO;
	}

	/**
	 * Resolves car model version
	 *
	 * @param aCarModelEO cr model EO
	 * @param aCarModelVersionEO car model version
	 * @return car model version
	 */
	public BCcCarModelVersionEO resolveCarModelVersion(BCcCarModelEO aCarModelEO, BCcCarModelVersionEO aCarModelVersionEO) {

		if (aCarModelEO == null) {
			return aCarModelVersionEO;
		}

		if (BCsObjectUtils.objectsEqual(aCarModelEO, aCarModelVersionEO.getCarModel())) {
			return aCarModelVersionEO;
		}

		BCiCarModelDAO carModelDAO = getDaoManager().getCarModelDAO();

		BCcExternalCarModelVersionEO externalCarModelVersionEO = aCarModelVersionEO.getExternalCarModelVersion();
		BCcCarModelVersionEO carModelVersionEO = carModelDAO.findCarModelVersion(
				aCarModelEO.getCarModelId(),
				externalCarModelVersionEO.getExternalCarModelVersionId());

		if (carModelVersionEO != null) {
			return carModelVersionEO;
		}

		if (!BCsCommonDaoUtils.resolveIsSameCarModel(aCarModelEO, aCarModelVersionEO.getEffectiveCarModel())) {
			return null;
		}

		carModelVersionEO = new BCcCarModelVersionEO();
		carModelVersionEO.setCarModel(aCarModelEO);
		carModelVersionEO.setExternalCarModelVersion(externalCarModelVersionEO);
		carModelVersionEO.setDeleted(true);
		carModelVersionEO.setSortOrder(externalCarModelVersionEO.getSortOrder());

		carModelDAO.insertCarModelVersion(carModelVersionEO);

		return carModelVersionEO;

	}

	private static final class BCcCarModelAttributeCondition implements BCiCarModelAttributeCondition {

		private final Set<String> includeCodeSet = new HashSet<>();
		private final Set<String> excludeCodeSet = new HashSet<>();

		private BCcCarModelAttributeCondition(Collection<BCcCarModelAttributeEO> aCarModelAttributeCollection) {

			for (BCcCarModelAttributeEO carModelAttributeEO : aCarModelAttributeCollection) {
				if (carModelAttributeEO.isIncluded()) {
					includeCodeSet.add(carModelAttributeEO.getValue());
				}
				else {
					excludeCodeSet.add(carModelAttributeEO.getValue());
				}
			}
		}

		/**
		 * Gets includeCodeSet
		 *
		 * @return value of includeCodeSet
		 */
		public Collection<String> getIncludeCodeCollection() {
			return includeCodeSet;
		}

		/**
		 * Gets excludeCodeSet
		 *
		 * @return value of excludeCodeSet
		 */
		public Collection<String> getExcludeCodeCollection() {
			return excludeCodeSet;
		}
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

	private static final class BCcExternalCarModelVersionDescriptorNode {

		private final String carModelAttributeCode;
		private final BCnCarModelAttributeType carModelAttributeType;
		private final BCnCarModelAttributeType nextCarModelAttributeType;
		private final Map<String, BCcExternalCarModelVersionDescriptorNode> externalCarModelVersionDescriptorNodeMap = new HashMap<>();

		private BCcExternalCarModelVersionDescriptorNode(
				BCnCarModelAttributeType aCarModelAttributeType,
				String aCarModelAttributeCode) {
			carModelAttributeType = aCarModelAttributeType;
			carModelAttributeCode = aCarModelAttributeCode;

			if (carModelAttributeType == null) {
				nextCarModelAttributeType = SPECIFIED_ATTRIBUTE_ORDER[0];
			}
			else {
				int currentIndex = Arrays.asList(SPECIFIED_ATTRIBUTE_ORDER).indexOf(carModelAttributeType);
				if (currentIndex + 1 == SPECIFIED_ATTRIBUTE_ORDER.length) {
					nextCarModelAttributeType = null;
				}
				else {
					nextCarModelAttributeType = SPECIFIED_ATTRIBUTE_ORDER[currentIndex + 1];
				}
			}
		}

		private BCnCarModelAttributeType getCarModelAttributeType() {
			return carModelAttributeType;
		}

		private BCnCarModelAttributeType getNextCarModelAttributeType() {
			return nextCarModelAttributeType;
		}

		private String getCarModelAttributeCode() {
			return carModelAttributeCode;
		}

		private BCcExternalCarModelVersionDescriptorNode addNextExternalCarModelVersionDescriptorNode(String aCarModelAttributeCode) {
			BCcExternalCarModelVersionDescriptorNode externalCarModelVersionDescriptorNode = externalCarModelVersionDescriptorNodeMap.get(
					aCarModelAttributeCode);
			if (externalCarModelVersionDescriptorNode != null) {
				return externalCarModelVersionDescriptorNode;
			}
			if (nextCarModelAttributeType == null) {
				return null;
			}

			BCcExternalCarModelVersionDescriptorNode newExternalCarModelVersionDescriptorNode = new BCcExternalCarModelVersionDescriptorNode(
					nextCarModelAttributeType,
					aCarModelAttributeCode);
			externalCarModelVersionDescriptorNodeMap.put(aCarModelAttributeCode, newExternalCarModelVersionDescriptorNode);

			return newExternalCarModelVersionDescriptorNode;
		}

		private Collection<BCcExternalCarModelVersionDescriptorNode> getExternalCarModelVersionDescriptorNodeList() {
			return externalCarModelVersionDescriptorNodeMap.values();
		}

	}

}
