package com.bcpraha.prj.psafs.dal.dao.car;

import static com.bcpraha.common.hibernate.querydsl.query.BCsQueryDslFactory.createDetachedQueryFrom;

import java.util.Collections;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import org.apache.commons.lang3.StringUtils;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.car.BCiCarModelAttributeCondition;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeType;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelAttributeEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcgCarModelAttributeEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.car.BCcgCarModelEOMetadata;
import com.querydsl.core.types.dsl.Expressions;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCsCarModelDaoUtils}
 * </p>
 * <p>
 * Description: Car model DAO utils
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 26.03.2021 13:42
 */
public final class BCsCarModelDaoUtils {

	/**
	 * Constructs {@link BCsCarModelDaoUtils}
	 */
	private BCsCarModelDaoUtils() {
	}

	/**
	 * Appends car model version attribute conditions
	 *
	 * @param aQuery query
	 * @param aCarModelEOMetadata car model metadata
	 * @param aCarModelAttributeConditionMap condition map
	 */
	public static void appendCarModelVersionAttributeConditions(
			HibernateQuery<?> aQuery,
			BCcgCarModelEOMetadata aCarModelEOMetadata,
			Map<BCnCarModelAttributeType, BCiCarModelAttributeCondition> aCarModelAttributeConditionMap) {

		for (Map.Entry<BCnCarModelAttributeType, BCiCarModelAttributeCondition> entry : aCarModelAttributeConditionMap.entrySet()) {
			appendCarModelAttributeCondition(aQuery, aCarModelEOMetadata, entry.getKey(), entry.getValue());
		}

	}

	private static void appendCarModelAttributeCondition(
			HibernateQuery<?> aQuery,
			BCcgCarModelEOMetadata aCarModelEOMetadata,
			BCnCarModelAttributeType aCarModelAttributeType,
			BCiCarModelAttributeCondition aCarModelAttributeCondition) {

		String prefix = "cmac_" + StringUtils.lowerCase(aCarModelAttributeType.getItemCode());
		for (String code : aCarModelAttributeCondition.getIncludeCodeCollection()) {
			appendCarModelAttributeCondition(
					aQuery,
					aCarModelEOMetadata,
					aCarModelAttributeType,
					true,
					code,
					prefix + "_i");
		}
		for (String code : aCarModelAttributeCondition.getExcludeCodeCollection()) {
			appendCarModelAttributeCondition(aQuery, aCarModelEOMetadata, aCarModelAttributeType, false, code, prefix + "_e");
		}
	}

	private static void appendCarModelAttributeCondition(
			HibernateQuery<?> aQuery,
			BCcgCarModelEOMetadata aCarModelEOMetadata,
			BCnCarModelAttributeType aCarModelAttributeType,
			boolean aIsIncluded,
			String aValue,
			String aEntityAlias) {

		BCcgCarModelAttributeEOMetadata metadata = new BCcgCarModelAttributeEOMetadata(aEntityAlias);
		HibernateQuery<BCcDataId> subQuery = createDetachedQueryFrom(metadata);

		subQuery.where(metadata.attributeType.eq(aCarModelAttributeType));
		subQuery.where(metadata.included.eq(aIsIncluded));
		subQuery.where(metadata.value.eq(aValue));
		subQuery.where(metadata.carModel.eq(aCarModelEOMetadata));

		aQuery.where(subQuery.select(metadata.carModelAttributeId).exists());
	}

	/* Attribute value (from lcdv) conditions */

	/**
	 * Appends car model attribute value conditions
	 *
	 * @param aQuery query
	 * @param aCarModelEOMetadata metadata
	 * @param aCarModelAttributeMap attribute map
	 */
	public static void appendCarModelAttributeValueConditions(
			HibernateQuery<?> aQuery,
			BCcgCarModelEOMetadata aCarModelEOMetadata,
			Map<BCnCarModelAttributeType, String> aCarModelAttributeMap) {

		if (aCarModelAttributeMap == null) {
			return;
		}

		if (aCarModelAttributeMap.isEmpty()) {
			aQuery.where(Expressions.booleanTemplate("1=0"));
			return;
		}

		appendCarModelAttributeValueCondition(
				aQuery,
				BCnCarModelAttributeType.CAR_LINE,
				aCarModelEOMetadata,
				aCarModelAttributeMap.get(BCnCarModelAttributeType.CAR_LINE),
				"cl");
		appendCarModelAttributeValueCondition(
				aQuery,
				BCnCarModelAttributeType.BODY,
				aCarModelEOMetadata,
				aCarModelAttributeMap.get(BCnCarModelAttributeType.BODY),
				"b");
		appendCarModelAttributeValueCondition(
				aQuery,
				BCnCarModelAttributeType.DESIGN,
				aCarModelEOMetadata,
				aCarModelAttributeMap.get(BCnCarModelAttributeType.DESIGN),
				"d");
		appendCarModelAttributeValueCondition(
				aQuery,
				BCnCarModelAttributeType.ENGINE,
				aCarModelEOMetadata,
				aCarModelAttributeMap.get(BCnCarModelAttributeType.ENGINE),
				"e");
		appendCarModelAttributeValueCondition(
				aQuery,
				BCnCarModelAttributeType.GEAR_BOX,
				aCarModelEOMetadata,
				aCarModelAttributeMap.get(BCnCarModelAttributeType.GEAR_BOX),
				"gb");
		appendCarModelAttributeValueCondition(
				aQuery,
				BCnCarModelAttributeType.COUNTRY,
				aCarModelEOMetadata,
				aCarModelAttributeMap.get(BCnCarModelAttributeType.COUNTRY),
				"c");
		appendCarModelAttributeValueCondition(
				aQuery,
				BCnCarModelAttributeType.CUSTOMER_SEGMENT,
				aCarModelEOMetadata,
				aCarModelAttributeMap.get(BCnCarModelAttributeType.CUSTOMER_SEGMENT),
				"cs");
		appendCarModelAttributeValueCondition(
				aQuery,
				BCnCarModelAttributeType.FUEL,
				aCarModelEOMetadata,
				aCarModelAttributeMap.get(BCnCarModelAttributeType.FUEL),
				"f");
		appendCarModelAttributeValueCondition(
				aQuery,
				BCnCarModelAttributeType.UTILIZATION,
				aCarModelEOMetadata,
				aCarModelAttributeMap.get(BCnCarModelAttributeType.UTILIZATION),
				"u");
		appendCarModelYearAttributeValueCondition(
				aQuery,
				aCarModelEOMetadata,
				aCarModelAttributeMap.get(BCnCarModelAttributeType.MODEL_YEAR),
				"my");
		appendCarModelAttributeValueCondition(
				aQuery,
				BCnCarModelAttributeType.COMMERCIAL_CAR_MODEL,
				aCarModelEOMetadata,
				aCarModelAttributeMap.get(BCnCarModelAttributeType.COMMERCIAL_CAR_MODEL),
				"cm");
		appendCarModelAttributeValueCondition(
				aQuery,
				BCnCarModelAttributeType.COMMERCIAL_CAR_MODEL_VERSION,
				aCarModelEOMetadata,
				aCarModelAttributeMap.get(BCnCarModelAttributeType.COMMERCIAL_CAR_MODEL_VERSION),
				"cv");
		appendCarModelAttributeValueCondition(
				aQuery,
				BCnCarModelAttributeType.LOGISTIC_CAR_MODEL_VERSION,
				aCarModelEOMetadata,
				aCarModelAttributeMap.get(BCnCarModelAttributeType.LOGISTIC_CAR_MODEL_VERSION),
				"lv");
		appendCarModelAttributeValueCondition(
				aQuery,
				BCnCarModelAttributeType.SERIE,
				aCarModelEOMetadata,
				aCarModelAttributeMap.get(BCnCarModelAttributeType.SERIE),
				"s");
		appendCarModelAttributeValueCondition(
				aQuery,
				BCnCarModelAttributeType.SPECIAL_SERIE,
				aCarModelEOMetadata,
				aCarModelAttributeMap.get(BCnCarModelAttributeType.SPECIAL_SERIE),
				"ss");

	}

	/**
	 * Append car model attribute value condition
	 *
	 * @param aQuery query
	 * @param aCarModelAttributeType attribute type
	 * @param aCarModelMetadata metadata
	 * @param aCarModelAttributeCode code
	 * @param aConditionPrefix prefix
	 */
	public static void appendCarModelAttributeValueCondition(
			HibernateQuery<?> aQuery,
			BCnCarModelAttributeType aCarModelAttributeType,
			BCcgCarModelEOMetadata aCarModelMetadata,
			String aCarModelAttributeCode,
			String aConditionPrefix) {

		appendCarModelAttributeValueCondition(
				aQuery,
				aCarModelAttributeType,
				aCarModelMetadata,
				StringUtils.isNotEmpty(aCarModelAttributeCode) ? Set.of(aCarModelAttributeCode) : Collections.emptySet(),
				aConditionPrefix);
	}

	private static void appendCarModelYearAttributeValueCondition(
			HibernateQuery<?> aQuery,
			BCcgCarModelEOMetadata aCarModelMetadata,
			String aCarModelYearCode,
			String aConditionPrefix) {

		if (StringUtils.isEmpty(aCarModelYearCode)) {
			appendCarModelAttributeValueCondition(
					aQuery,
					BCnCarModelAttributeType.MODEL_YEAR,
					aCarModelMetadata,
					Collections.emptySet(),
					aConditionPrefix);
		}
		else {
			Set<String> codeSet = new HashSet<>();
			if (aCarModelYearCode.length() == 1) {
				codeSet.add(aCarModelYearCode + "*");
			}
			else {
				String partCode = StringUtils.substring(aCarModelYearCode, 0, 1);

				codeSet.add(partCode + "*");
				codeSet.add(aCarModelYearCode);
			}
			appendCarModelAttributeValueCondition(
					aQuery,
					BCnCarModelAttributeType.MODEL_YEAR,
					aCarModelMetadata,
					codeSet,
					aConditionPrefix);
		}

	}

	/**
	 * Append car model year attribute value condition
	 *
	 * @param aQuery query
	 * @param aCarModelMetadata metadata
	 * @param aCarModelYearCode year code
	 * @param aCarModelYearVersionCode year version code
	 * @param aConditionPrefix prefix
	 */
	public static void appendCarModelYearAttributeValueCondition(
			HibernateQuery<?> aQuery,
			BCcgCarModelEOMetadata aCarModelMetadata,
			String aCarModelYearCode,
			String aCarModelYearVersionCode,
			String aConditionPrefix) {

		if (StringUtils.isEmpty(aCarModelYearCode) || StringUtils.isEmpty(aCarModelYearVersionCode)) {
			appendCarModelAttributeValueCondition(
					aQuery,
					BCnCarModelAttributeType.MODEL_YEAR,
					aCarModelMetadata,
					Collections.emptySet(),
					aConditionPrefix);
		}
		else {
			appendCarModelAttributeValueCondition(
					aQuery,
					BCnCarModelAttributeType.MODEL_YEAR,
					aCarModelMetadata,
					Set.of(aCarModelYearCode + aCarModelYearVersionCode, aCarModelYearCode + "*"),
					aConditionPrefix);
		}

	}

	private static void appendCarModelAttributeValueCondition(
			HibernateQuery<?> aQuery,
			BCnCarModelAttributeType aCarModelAttributeType,
			BCcgCarModelEOMetadata aCarModelMetadata,
			Set<String> aCarModelAttributeCode,
			String aConditionPrefix) {

		if (aCarModelAttributeCode == null || aCarModelAttributeCode.isEmpty()) {
			HibernateQuery<BCcDataId> includeQuery = createCarModelAttributeValueQuery(
					aCarModelMetadata,
					aCarModelAttributeType,
					null,
					true,
					aConditionPrefix + "iq");

			aQuery.where(includeQuery.notExists());
		}
		else {
			HibernateQuery<BCcDataId> includeQuery = createCarModelAttributeValueQuery(
					aCarModelMetadata,
					aCarModelAttributeType,
					aCarModelAttributeCode,
					true,
					aConditionPrefix + "iq");
			HibernateQuery<BCcDataId> excludeQuery = createCarModelAttributeValueQuery(
					aCarModelMetadata,
					aCarModelAttributeType,
					aCarModelAttributeCode,
					false,
					aConditionPrefix + "eq");
			HibernateQuery<BCcDataId> anyExcludeQuery = createCarModelAttributeValueQuery(
					aCarModelMetadata,
					aCarModelAttributeType,
					null,
					false,
					aConditionPrefix + "aeq");
			HibernateQuery<BCcDataId> anyQuery = createCarModelAttributeValueQuery(
					aCarModelMetadata,
					aCarModelAttributeType,
					null,
					null,
					aConditionPrefix + "aq");

			aQuery.where(anyQuery.notExists().or(includeQuery.exists().or(excludeQuery.notExists().and(anyExcludeQuery.exists()))));
		}
	}

	private static HibernateQuery<BCcDataId> createCarModelAttributeValueQuery(
			BCcgCarModelEOMetadata aCarModelMetadata,
			BCnCarModelAttributeType aCarModelAttributeType,
			Set<String> aValueSet,
			Boolean aIncluded,
			String aMetadataAlias) {

		BCcgCarModelAttributeEOMetadata metadata = new BCcgCarModelAttributeEOMetadata(aMetadataAlias);
		HibernateQuery<BCcCarModelAttributeEO> query = createDetachedQueryFrom(metadata);

		if (aCarModelMetadata != null) {
			query.where(metadata.carModel.eq(aCarModelMetadata));
		}
		if (aCarModelAttributeType != null) {
			query.where(metadata.attributeType.eq(aCarModelAttributeType));
		}
		if (aValueSet != null) {
			query.where(metadata.value.in(aValueSet, false));
		}
		if (aIncluded != null) {
			query.where(metadata.included.eq(aIncluded));
		}

		return query.select(metadata.carModelAttributeId);
	}

}
