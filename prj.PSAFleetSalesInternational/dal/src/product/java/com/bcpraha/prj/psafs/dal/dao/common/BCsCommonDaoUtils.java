package com.bcpraha.prj.psafs.dal.dao.common;

import static com.bcpraha.common.hibernate.criterion.BCsCriteriaUtils.resolvePropertyName;
import static com.bcpraha.common.hibernate.querydsl.query.BCsQueryDslFactory.createDetachedQueryFrom;

import ext.java.lang.StringMetadata;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

import org.apache.commons.lang3.LocaleUtils;
import org.apache.commons.lang3.StringUtils;
import org.hibernate.criterion.DetachedCriteria;
import org.hibernate.criterion.Projections;
import org.hibernate.criterion.Restrictions;
import org.springframework.orm.hibernate5.HibernateTemplate;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCcgDataIdMetadata;
import com.bcpraha.common.hibernate.querydsl.filter.BCsQueryDslFilterExpressionUtils;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryPredicateUtils;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.BCsPackUtils;
import com.bcpraha.common.util.filter.BCnComparisonOperator;
import com.bcpraha.prj.psafs.bl.common.BCsCommonConsts;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelDefinitionType;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarUtilizationType;
import com.bcpraha.prj.psafs.bl.common.context.BCsLocaleContextHolder;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemOperationType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolSalesType;
import com.bcpraha.prj.psafs.bl.common.resource.BCnResourceDataFormatType;
import com.bcpraha.prj.psafs.bl.common.system.BCiMarketCondition;
import com.bcpraha.prj.psafs.bl.common.system.BCiMarketMandantCondition;
import com.bcpraha.prj.psafs.bl.common.system.BCnDealerBusinessType;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelAttributeEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCiCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.common.BCiSortableEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcgCustomerEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcgDealerEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCiExternalSystemDataLogEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCiExternalSystemExportableDataEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.arcad.BCcgArcadActorZoneEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.extsys.arcad.BCcgArcadZoneEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolTypeEO;
import com.bcpraha.prj.psafs.dal.eo.resource.BCcResourceDataEO;
import com.bcpraha.prj.psafs.dal.eo.resource.BCcgLocalizedValueEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.resource.BCcgResourceKeyEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.system.BCcLanguageEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcLocaleEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcgKamDistrictEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.system.BCcgMandantEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.system.BCcgMarketEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.system.BCcgMarketMandantEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.system.BCcgSalesAreaEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.system.BCcgUserEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.system.BCiMandantDependentEO;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.EntityPath;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.Ops;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.CaseBuilder;
import com.querydsl.core.types.dsl.Coalesce;
import com.querydsl.core.types.dsl.DateTimeExpression;
import com.querydsl.core.types.dsl.EntityPathBase;
import com.querydsl.core.types.dsl.Expressions;
import com.querydsl.core.types.dsl.NumberExpression;
import com.querydsl.core.types.dsl.SimpleExpression;
import com.querydsl.core.types.dsl.SimpleTemplate;
import com.querydsl.core.types.dsl.StringExpression;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCsCommonDaoUtils}
 * </p>
 * <p>
 * Description: Common DAO utils
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev$
 * @date 4.2.2013 11:26:38
 */
public final class BCsCommonDaoUtils {

	/**
	 * Constructs {@link BCsCommonDaoUtils}
	 */
	private BCsCommonDaoUtils() {
	}

	/**
	 * Calculates the ratio in percentage rounded down
	 *
	 * @param aDividend Dividend
	 * @param aDivisor Divisor
	 * @param aScale scale - careful about high numbers
	 * @return the ratio in percentage
	 */
	public static NumberExpression<BigDecimal> calculatePercentageRoundingDown(
			Expression<?> aDividend,
			Expression<?> aDivisor,
			int aScale) {

		if (aScale < 1) {
			throw new UnsupportedOperationException("Minimal scale is 1!");
			// 0 would make from 11.1 -> 11.0, not 11 ... don't know why
		}

		long pow = (long) Math.pow(10, aScale);

		return Expressions.numberOperation(BigDecimal.class, Ops.DIV,
				Expressions.numberOperation(BigDecimal.class, Ops.DIV,
						Expressions.numberOperation(Integer.class, Ops.DIV,
								Expressions.numberOperation(Integer.class, Ops.MULT, Expressions.asSimple(100 * pow), aDividend),
								aDivisor),
						Expressions.asSimple(1)),
				Expressions.asSimple(pow));
	}

	/**
	 * Creates NULL expression for particular type
	 *
	 * @param <T> The data type
	 * @param aClass the data type
	 * @return the NULL expression
	 */
	public static <T> Expression<T> createNullExpression(Class<T> aClass) {

		String value;
		if (Date.class.equals(aClass)) {
			value = "TO_DATE('20170103','YYYYMMDD')";
		}
		else {
			value = "1";
		}

		SimpleTemplate<T> nullExpression = Expressions.template(aClass, "NULLIF(" + value + "," + value + ")");
		return nullExpression;
	}

	/**
	 * Creates "currentTimestamp" expression
	 *
	 * @return the "currentTimestamp" expression
	 */
	public static DateTimeExpression<Date> createCurrentTimestampExpression() {

		DateTimeExpression<Date> currentTimestampExpression = Expressions.dateTimeTemplate(Date.class, "currentTimestamp()");
		return currentTimestampExpression;
	}

	/**
	 * Appends market condition
	 *
	 * @param aQuery the query
	 * @param aMarketCondition market condition
	 * @param aMarketPath market path
	 * @param aMarketAlias market alias
	 */
	public static void appendMarketCondition(
			HibernateQuery<?> aQuery,
			BCiMarketCondition aMarketCondition,
			EntityPath<BCcMarketEO> aMarketPath,
			String aMarketAlias) {

		if (aMarketCondition == null) {
			return;
		}

		BCcgMarketEOMetadata metadata = aMarketAlias == null ? BCcgMarketEOMetadata.market : new BCcgMarketEOMetadata(aMarketAlias);
		aQuery.innerJoin(aMarketPath, metadata);

		aQuery.where(metadata.marketId.in(aMarketCondition.getMarketIdSet(), false));
	}

	/**
	 * Appends market condition
	 *
	 * @param aQuery the query
	 * @param aMarketCondition market condition
	 * @param aMarketIdMetadata market id metadata
	 */
	public static void appendMarketCondition(
			HibernateQuery<?> aQuery,
			BCiMarketCondition aMarketCondition,
			BCcgDataIdMetadata aMarketIdMetadata) {

		if (aMarketCondition == null) {
			return;
		}
		aQuery.where(createMarketConditionPredicate(aMarketCondition, aMarketIdMetadata));
	}

	/**
	 * Creates market condition predicate
	 *
	 * @param aMarketCondition market condition
	 * @param aMarketIdMetadata market id metadata
	 * @return market condition predicate
	 */
	public static Predicate createMarketConditionPredicate(BCiMarketCondition aMarketCondition, BCcgDataIdMetadata aMarketIdMetadata) {
		return aMarketIdMetadata.in(aMarketCondition.getMarketIdSet(), false);
	}

	/**
	 * Appends market mandant condition
	 *
	 * @param aQuery the query
	 * @param aMarketMandantCondition the market mandant condition
	 * @param aMarketMandantPath market mandant path
	 * @param aMarketMandantAlias market mandant alias
	 */
	public static void appendMarketMandantCondition(
			HibernateQuery<?> aQuery,
			BCiMarketMandantCondition aMarketMandantCondition,
			EntityPath<BCcMarketMandantEO> aMarketMandantPath,
			String aMarketMandantAlias) {

		if (aMarketMandantCondition == null) {
			return;
		}
		BCcgMarketMandantEOMetadata metadata =
				aMarketMandantAlias == null ? BCcgMarketMandantEOMetadata.marketMandant : new BCcgMarketMandantEOMetadata(aMarketMandantAlias);
		aQuery.innerJoin(aMarketMandantPath, metadata);
		appendMarketMandantCondition(
				aQuery,
				aMarketMandantCondition,
				metadata.market.marketId,
				metadata.mandant.mandantId,
				metadata.marketMandantId);
	}

	/**
	 * Append market mandant condition
	 *
	 * @param aQuery the query
	 * @param aMarketMandantCondition the market mandant condition
	 * @param aMarketIdMetadata the market id metadata
	 * @param aMandantIdMetadata the mandant id metadata
	 * @param aMarketMandantIdMetadata the market mandant id metadata
	 */
	public static void appendMarketMandantCondition(
			HibernateQuery<?> aQuery,
			BCiMarketMandantCondition aMarketMandantCondition,
			BCcgDataIdMetadata aMarketIdMetadata,
			BCcgDataIdMetadata aMandantIdMetadata,
			BCcgDataIdMetadata aMarketMandantIdMetadata) {

		if (aMarketMandantCondition == null) {
			return;
		}

		Predicate marketMandantPredicate = createMarketMandantPredicate(
				aMarketMandantCondition,
				aMarketIdMetadata,
				aMandantIdMetadata,
				aMarketMandantIdMetadata);
		aQuery.where(marketMandantPredicate);
	}

	/**
	 * Create market mandant predicate
	 *
	 * @param aMarketMandantCondition the market mandant condition
	 * @param aMarketIdMetadata the market id metadata
	 * @param aMandantIdMetadata the mandant id metadata
	 * @param aMarketMandantIdMetadata the market mandant id metadata
	 * @return market mandant predicate
	 */
	public static Predicate createMarketMandantPredicate(
			BCiMarketMandantCondition aMarketMandantCondition,
			BCcgDataIdMetadata aMarketIdMetadata,
			BCcgDataIdMetadata aMandantIdMetadata,
			BCcgDataIdMetadata aMarketMandantIdMetadata) {

		BooleanBuilder conjunctionBuilder = new BooleanBuilder();

		if (aMarketMandantCondition.getMarketMandantId() != null) {
			conjunctionBuilder.and(aMarketMandantIdMetadata.eq(aMarketMandantCondition.getMarketMandantId()));
		}

		Map<BCcDataId, Set<BCcDataId>> marketMandantIdMap = aMarketMandantCondition.getMarketMandantIdMap();
		if (marketMandantIdMap != null) {
			if (marketMandantIdMap.isEmpty()) {
				conjunctionBuilder.and(Expressions.booleanTemplate("1=0"));
			}
			else {
				BooleanBuilder disjunctionBuilder = new BooleanBuilder();
				for (Map.Entry<BCcDataId, Set<BCcDataId>> entry : marketMandantIdMap.entrySet()) {
					BCcDataId marketId = entry.getKey();
					Set<BCcDataId> mandantIdSet = entry.getValue();
					if (mandantIdSet == null) {
						disjunctionBuilder.or(aMarketIdMetadata.eq(marketId));
					}
					else {
						disjunctionBuilder.or(aMarketIdMetadata.eq(marketId)
								.and(BCsQueryPredicateUtils.createInPredicate(aMandantIdMetadata, mandantIdSet, false)));
					}
				}
				conjunctionBuilder.and(disjunctionBuilder.getValue());
			}
		}
		return conjunctionBuilder.getValue();
	}

	/**
	 * Creates dealer sales area criteria
	 *
	 * @param aSalesAreaMetadata sales area metadata
	 * @param aMandantId Identifier of the mandant
	 * @return Criteria
	 */
	public static HibernateQuery<BCcDealerEO> createDealerSalesAreaQuery(BCcgSalesAreaEOMetadata aSalesAreaMetadata, BCcDataId aMandantId) {
		BCcgDealerEOMetadata dealerMetadata = BCcgDealerEOMetadata.dealer;
		HibernateQuery<BCcDealerEO> subQuery = createDetachedQueryFrom(dealerMetadata);

		subQuery.select(dealerMetadata.dealerId);

		BCcgSalesAreaEOMetadata salesArea = new BCcgSalesAreaEOMetadata("salesArea");
		BCcgSalesAreaEOMetadata preferredSalesArea = new BCcgSalesAreaEOMetadata("preferredSalesArea");

		subQuery.leftJoin(dealerMetadata.salesArea, salesArea);
		subQuery.leftJoin(dealerMetadata.preferredSalesArea, preferredSalesArea);

		subQuery.where((salesArea.salesAreaId.eq(aSalesAreaMetadata.salesAreaId).and(preferredSalesArea.isNull()))
				.or(preferredSalesArea.salesAreaId.eq(aSalesAreaMetadata.salesAreaId).and(preferredSalesArea.isNotNull())));

		if (aMandantId != null) {
			subQuery.where(dealerMetadata.marketMandant.mandant.mandantId.eq(aMandantId));
		}

		return subQuery;
	}

	/**
	 * Resolves whether given data is referenced or not
	 *
	 * @param aEntityPathBase entity path base
	 * @param aMandantEOMetadata mandant metadata
	 * @param aMandantId mandant id
	 * @param aPrimaryKeyField The field name for the primary key
	 * @param aPrimaryKey Identifier of the data
	 * @param <T> primary key type
	 * @param <S> type of the mandant dependent EO
	 * @return <code>true</code> if the data is referenced or not
	 */
	public static <T, S extends BCiMandantDependentEO> HibernateQuery<S> createMandantDependantEOByPropertyQuery(
			EntityPathBase<S> aEntityPathBase,
			BCcgMandantEOMetadata aMandantEOMetadata,
			BCcDataId aMandantId,
			SimpleExpression<T> aPrimaryKeyField,
			T aPrimaryKey) {

		HibernateQuery<S> query = createDetachedQueryFrom(aEntityPathBase);
		query.where(aMandantEOMetadata.mandantId.eq(aMandantId));
		query.where(aPrimaryKeyField.eq(aPrimaryKey));

		return query;
	}

	/**
	 * Resolves the sales area code
	 *
	 * @param aZoneCode the Arcad zone code
	 * @param aRegionCode the Arcad region code
	 * @param aDealerBusinessType the dealer business code
	 * @return the sales area code
	 */
	public static String resolveSalesAreaCode(
			String aZoneCode,
			String aRegionCode,
			BCnDealerBusinessType aDealerBusinessType) {

		String baseCode = aZoneCode + "-" + (aRegionCode == null ? "" : aRegionCode);
		if (aDealerBusinessType == null) {
			return baseCode;
		}

		return baseCode + "_" + aDealerBusinessType.getExternalArcadCode();
	}

	/**
	 * Creates the sales area code expression
	 *
	 * @param aArcadActorZoneMetadata the Arcad actor zone metadata
	 * @return the sales area code expression
	 */
	public static StringExpression createSalesAreaCodeExpression(BCcgArcadActorZoneEOMetadata aArcadActorZoneMetadata) {
		return createSalesAreaCodeExpression(
				aArcadActorZoneMetadata.regionCode,
				aArcadActorZoneMetadata.zoneCode,
				aArcadActorZoneMetadata.businessType);
	}

	/**
	 * Creates the sales area code expression
	 *
	 * @param aArcadZoneMetadata the Arcad zone metadata
	 * @return the sales area code expression
	 */
	public static StringExpression createSalesAreaCodeExpression(BCcgArcadZoneEOMetadata aArcadZoneMetadata) {
		return createSalesAreaCodeExpression(aArcadZoneMetadata.regionCode, aArcadZoneMetadata.zoneCode, aArcadZoneMetadata.businessType);
	}

	private static StringExpression createSalesAreaCodeExpression(
			StringMetadata aRegionCode,
			StringMetadata aZoneCode,
			StringMetadata aBusinessType) {

		Expression<String> regionCodeExpression = new CaseBuilder().when(aRegionCode.isNull()).then("").otherwise(
				aRegionCode);
		StringExpression baseCode = aZoneCode.append("-").append(regionCodeExpression);

		return new CaseBuilder().when(aBusinessType.isNull())
				.then(baseCode)
				.otherwise(baseCode.append("_").append(aBusinessType));

	}

	/**
	 * Appends customer sales area responsible user condition
	 *
	 * @param aQuery query
	 * @param aCustomerMetadata metadata for the customer entity
	 * @param aSalesAreaResponsibleKamUserIds Identifiers of the sales area responsible KAM user
	 */
	public static void appendCustomerResponsibleKamUserCondition(
			HibernateQuery<?> aQuery,
			BCcgCustomerEOMetadata aCustomerMetadata,
			BCcDataId... aSalesAreaResponsibleKamUserIds) {

		BCcgKamDistrictEOMetadata preferredKamDistrictMetadata = new BCcgKamDistrictEOMetadata("preferredKamDistrict");
		aQuery.leftJoin(aCustomerMetadata.preferredKamDistrict, preferredKamDistrictMetadata);

		BCcgKamDistrictEOMetadata kamDistrictMetadata = new BCcgKamDistrictEOMetadata("kamDistrict");
		aQuery.leftJoin(aCustomerMetadata.kamDistrict, kamDistrictMetadata);

		aQuery.where((preferredKamDistrictMetadata.kamDistrictId.isNull()
				.and(kamDistrictMetadata.responsibleUser.userId.in(aSalesAreaResponsibleKamUserIds, false)))
				.or(preferredKamDistrictMetadata.kamDistrictId.isNotNull()
						.and(preferredKamDistrictMetadata.responsibleUser.userId.in(aSalesAreaResponsibleKamUserIds, false))));
	}

	/**
	 * Resolves the next sequence number
	 *
	 * @param aSequenceNumber Previous sequence number
	 * @param aSize Minimal number of characters
	 * @return next sequence number
	 */
	public static String resolveNextSequenceNumber(String aSequenceNumber, int aSize) {

		if (StringUtils.isNumeric(aSequenceNumber)) {
			int number = Integer.parseInt(aSequenceNumber);
			number++;

			return StringUtils.leftPad(String.valueOf(number), aSize, '0');
		}
		else {
			throw new IllegalArgumentException("The code [" + aSequenceNumber + "] can not be increased!");
		}
	}

	/**
	 * Resolves lacale from language EO
	 *
	 * @param aLanguageEO language EO
	 * @return locale
	 */
	public static Locale resolveLocale(BCcLanguageEO aLanguageEO) {

		if (!BCsCommonConsts.SUPPORTED_LANGUAGE_ISO2_CODE_SET.contains(aLanguageEO.getIso2Code())) {
			return null;
		}

		Locale ret = null;
		String langCode = aLanguageEO.getIso2Code().toLowerCase();
		try {
			ret = LocaleUtils.toLocale(langCode);
		}
		catch (Exception ignored) {
		}
		return ret;
	}

	/**
	 * Resolves locale
	 *
	 * @param aLocaleEO locale
	 * @return locale
	 */
	public static Locale resolveLocale(BCcLocaleEO aLocaleEO) {

		Locale.Builder builder = new Locale.Builder();
		String langCode = aLocaleEO.getLanguage().getIso2Code().toLowerCase();

		builder.setLanguage(langCode);
		if (aLocaleEO.getCountry() != null) {
			builder.setRegion(aLocaleEO.getCountry().getIso2Code());
		}
		if (aLocaleEO.getVariant() != null) {
			builder.setVariant(aLocaleEO.getVariant());
		}

		Locale ret = null;
		try {
			ret = builder.build();
		}
		catch (Exception ignored) {
		}
		return ret;
	}

	/**
	 * Decodes resource binary data
	 *
	 * @param aResourceDataEO Resource data EO
	 * @return Resource binary data
	 */
	public static byte[] decodeResourceBinaryData(BCcResourceDataEO aResourceDataEO) {

		BCnResourceDataFormatType resourceDataFormatType = aResourceDataEO.getResourceDataFormatType();
		if (BCnResourceDataFormatType.BINARY.equals(resourceDataFormatType)) {
			return aResourceDataEO.getBinaryData();
		}
		else if (BCnResourceDataFormatType.ZIP.equals(resourceDataFormatType)) {
			/* data are compressed, so decompress it */

			byte[] compressedResourceBytes = aResourceDataEO.getBinaryData();
			ByteArrayOutputStream decompressedResourceByteArrayOutputStream = new ByteArrayOutputStream(compressedResourceBytes.length);

			try {
				BCsPackUtils.unzipStream(new ByteArrayInputStream(compressedResourceBytes), decompressedResourceByteArrayOutputStream);
			}
			catch (IOException ex) {
				throw new IllegalStateException("Error in unzipping the resource data!", ex);
			}

			byte[] resourceBytes = decompressedResourceByteArrayOutputStream.toByteArray();
			return resourceBytes;
		}
		else {
			throw new IllegalStateException("Unknown resource data format [" + resourceDataFormatType + "]!");
		}
	}

	/**
	 * Encodes resource binary data
	 *
	 * @param aResourceDataEO Resource data EO to fill
	 * @param aResourceBytes Array of bytes to store
	 */
	public static void encodeBinaryData(BCcResourceDataEO aResourceDataEO, byte[] aResourceBytes) {

		if (aResourceBytes == null) {
			throw new IllegalStateException("No resource data to store!");
		}

		ByteArrayOutputStream compressedResourceByteArrayOutputStream = new ByteArrayOutputStream(aResourceBytes.length);

		try {
			BCsPackUtils.zipStream(new ByteArrayInputStream(aResourceBytes), compressedResourceByteArrayOutputStream);
		}
		catch (IOException ex) {
			throw new IllegalStateException("Error in zipping of the data!", ex);
		}

		byte[] compressedAttachmentBytes = compressedResourceByteArrayOutputStream.toByteArray();

		byte[] resourceBytesToStore;
		BCnResourceDataFormatType locResourceDataFormatType;
		if (aResourceBytes.length <= compressedAttachmentBytes.length) {
			resourceBytesToStore = aResourceBytes;
			locResourceDataFormatType = BCnResourceDataFormatType.BINARY;
		}
		else {
			resourceBytesToStore = compressedAttachmentBytes;
			locResourceDataFormatType = BCnResourceDataFormatType.ZIP;
		}

		aResourceDataEO.setBinaryData(resourceBytesToStore);
		aResourceDataEO.setDataSize(aResourceBytes.length);
		aResourceDataEO.setResourceDataFormatType(locResourceDataFormatType);
		aResourceDataEO.setStoredDataSize(resourceBytesToStore.length);
		aResourceDataEO.setTextData(null);
	}

	/**
	 * Resolves whether the target car model is the same as the source one. Two car models are the same if they are equal (the "equals" method returns true) or
	 * all car model attributes are the same
	 *
	 * @param aSourceCarModelEO the source
	 * @param aTargetCarModelEO the target
	 * @return true, if the car models are the same
	 */
	public static boolean resolveIsSameCarModel(BCiCarModelEO aSourceCarModelEO, BCiCarModelEO aTargetCarModelEO) {
		if (aSourceCarModelEO == null || aTargetCarModelEO == null) {
			throw new IllegalArgumentException("Arguments has to be specified!");
		}
		if (aSourceCarModelEO.equals(aTargetCarModelEO)) {
			return true;
		}
		if (aSourceCarModelEO.getCarModelAttributeCollection().isEmpty() || aTargetCarModelEO.getCarModelAttributeCollection().isEmpty()) {
			return false;
		}
		if (aSourceCarModelEO.getCarModelAttributeCollection().size() != aTargetCarModelEO.getCarModelAttributeCollection().size()) {
			return false;
		}
		if (!aSourceCarModelEO.getMarketMandant().equals(aTargetCarModelEO.getMarketMandant())) {
			return false;
		}

		Map<String, BCcCarModelAttributeEO> sourceMap = makeCollectionCarModelAttributeMap(aSourceCarModelEO.getCarModelAttributeCollection());
		Map<String, BCcCarModelAttributeEO> targetMap = makeCollectionCarModelAttributeMap(aTargetCarModelEO.getCarModelAttributeCollection());
		Set<String> sourceKeys = sourceMap.keySet();
		for (String key : sourceKeys) {
			BCcCarModelAttributeEO carModelAttributeEO = targetMap.remove(key);
			if (carModelAttributeEO == null) {
				return false;
			}
		}
		return targetMap.isEmpty();
	}

	/**
	 * @param aCarModelAttributeCollection carModelAttributeCollection
	 * @return Map<String, BCcCarModelAttributeEO>
	 */
	public static Map<String, BCcCarModelAttributeEO> makeCollectionCarModelAttributeMap(Collection<BCcCarModelAttributeEO> aCarModelAttributeCollection) {
		Map<String, BCcCarModelAttributeEO> map = new HashMap<>();
		for (BCcCarModelAttributeEO carModelAttribute : aCarModelAttributeCollection) {
			String key = carModelAttribute.getValue() + carModelAttribute.isIncluded() + carModelAttribute.getAttributeType().getItemCode();
			map.put(key, carModelAttribute);
		}
		return map;
	}

	/**
	 * Resolves list of all dealers in the group (main dealer and its subsidiaries)
	 *
	 * @param aDealerEO Dealer EO
	 * @return list of all dealers in the group
	 */
	public static List<BCcDealerEO> resolveMainAndSubsidiaryDealerList(BCcDealerEO aDealerEO) {
		BCcDealerEO mainDealerEO;
		if (aDealerEO.getMainDealer() != null) {
			mainDealerEO = aDealerEO.getMainDealer();
		}
		else {
			mainDealerEO = aDealerEO;
		}

		List<BCcDealerEO> dealerList = new ArrayList<>();

		dealerList.add(mainDealerEO);
		Collection<BCcDealerEO> dealerSubsidiaryCollection = mainDealerEO.getDealerSubsidiaryCollection();
		dealerList.addAll(dealerSubsidiaryCollection);

		return dealerList;
	}

	/**
	 * Resolves invoice code
	 *
	 * @param aProtocolTypeEO protocol type
	 * @return invoice code
	 */
	public static String resolveInvoiceCode(BCcProtocolTypeEO aProtocolTypeEO) {
		if (aProtocolTypeEO == null) {
			return null;
		}

		BCnProtocolSalesType protocolSalesType = aProtocolTypeEO.getProtocolSalesType();
		if (BCnProtocolSalesType.DIRECT.equals(protocolSalesType)) {
			return "Brand";
		}
		if (BCnProtocolSalesType.CENTRALIZED.equals(protocolSalesType) || BCnProtocolSalesType.INDIRECT.equals(protocolSalesType)) {
			return "Dealer";
		}
		return null;
	}

	/**
	 * @param aCarUtilizationCode car utilization code
	 * @param aModelDefinitionType model definition type
	 * @return car utilization
	 */
	public static BCnCarUtilizationType resolveCarUtilizationType(
			String aCarUtilizationCode,
			BCnCarModelDefinitionType aModelDefinitionType) {
		if (BCnCarModelDefinitionType.PSA.equals(aModelDefinitionType)) {
			if (BCsCommonDaoConsts.PRIVATE_CAR_MODEL_PSA_UTILIZATION_CODE.equals(aCarUtilizationCode)) {
				return BCnCarUtilizationType.PASSENGER_CAR;
			}
			else if (BCsCommonDaoConsts.BUSINESS_CAR_MODEL_PSA_UTILIZATION_CODE.equals(aCarUtilizationCode)) {
				return BCnCarUtilizationType.COMMERCIAL_CAR;
			}
		}
		else if (BCnCarModelDefinitionType.FCA.equals(aModelDefinitionType)) {
			if (BCsCommonDaoConsts.PRIVATE_CAR_MODEL_FCA_UTILIZATION_CODE.equals(aCarUtilizationCode)) {
				return BCnCarUtilizationType.PASSENGER_CAR;
			}
			else if (BCsCommonDaoConsts.BUSINESS_CAR_MODEL_FCA_UTILIZATION_CODE.equals(aCarUtilizationCode)) {
				return BCnCarUtilizationType.COMMERCIAL_CAR;
			}
		}
		return null;
	}

	/**
	 * Resolve max sort order
	 *
	 * @param aSortableCollection {@link BCiSortableEO} Collection
	 * @return max sort order
	 */
	public static int resolveMaxSortOrder(Collection<? extends BCiSortableEO> aSortableCollection) {
		int lastSortOrder = 0;
		for (BCiSortableEO sortableEO : aSortableCollection) {
			Integer sortOrder = sortableEO.getSortOrder();
			if (lastSortOrder < sortOrder) {
				lastSortOrder = sortOrder;
			}
		}
		return lastSortOrder;
	}

	/**
	 * Resolve min and max sort order
	 *
	 * @param aSortableCollection {@link BCiSortableEO} Collection
	 * @return array of two integer values. First is minimum, second is maximum sor order. If entering collection is empty,
	 * 		[0,0] is returned
	 */
	public static int[] resolveMinAndMaxSortOrder(Collection<? extends BCiSortableEO> aSortableCollection) {
		int[] result = { 0, 0 };

		for (BCiSortableEO sortableEO : aSortableCollection) {
			Integer sortOrder = sortableEO.getSortOrder();
			if (result[0] == 0 && result[1] == 0) { //first element, result was not already set
				result[0] = sortOrder;
				result[1] = sortOrder;
			}
			if (result[0] > sortOrder) {
				result[0] = sortOrder;
			}
			if (result[1] < sortOrder) {
				result[1] = sortOrder;
			}
		}
		return result;
	}

	/**
	 * Resolves display name
	 *
	 * @param aUserMetadata user metadata
	 * @return display name
	 */
	public static StringExpression resolveDisplayName(BCcgUserEOMetadata aUserMetadata) {
		return resolveDisplayName(aUserMetadata.firstName, aUserMetadata.lastName);
	}

	/**
	 * Resolves display name
	 *
	 * @param aFirstName first name
	 * @param aLastName last name
	 * @return display name
	 */
	public static StringExpression resolveDisplayName(StringMetadata aFirstName, StringMetadata aLastName) {
		return Expressions.stringTemplate(
				"cast(function('resolvedisplayname', {0}, {1}) as java.lang.String)",
				aFirstName,
				aLastName);
	}

//	public static StringExpression resolveLocalizedValue(
//			HibernateQuery<?> aQuery,
//			BCcgDataIdMetadata aResourceKeyId,
//			StringExpression aDefaultValue,
//			String aAliasPrefix) {
//
//		String prefix = StringUtils.isEmpty(aAliasPrefix) ? "lvh" : aAliasPrefix + "lvh";
//		BCcgResourceKeyEOMetadata metadata = new BCcgResourceKeyEOMetadata(prefix + "rk");
//		aQuery.innerJoin(aMarketMandantPath, metadata);
//
//		return Expressions.stringTemplate(
//				"cast(function('resolvedisplayname', {0}, {1}) as java.lang.String)",
//				aUserMetadata.firstName,
//				aUserMetadata.lastName);
//	}

	/**
	 * Creates localized value expression
	 *
	 * @param aQuery query
	 * @param aResourceKeyIdMetadata resource key id metadata
	 * @param aAliasPrefix alias prefix
	 * @param aDefaultValue default value
	 * @return localized expression
	 */
	public static StringExpression createLocalizedValueExpression(
			HibernateQuery<?> aQuery,
			BCcgDataIdMetadata aResourceKeyIdMetadata,
			String aAliasPrefix,
			StringExpression aDefaultValue) {
		BCcgLocalizedValueEOMetadata localizedValueEOMetadata = createLocalizedValueJoin(aQuery, aResourceKeyIdMetadata, aAliasPrefix);
		StringExpression localizedExpression = resolveLocalizedValue(localizedValueEOMetadata, aDefaultValue);
		return localizedExpression;
	}

	/**
	 * Creates join to localized value in current locale
	 *
	 * @param aQuery query
	 * @param aResourceKeyIdMetadata resource key id metadata
	 * @param aAliasPrefix alias prefix
	 * @return joined metadata
	 */
	public static BCcgLocalizedValueEOMetadata createLocalizedValueJoin(
			HibernateQuery<?> aQuery,
			BCcgDataIdMetadata aResourceKeyIdMetadata,
			String aAliasPrefix) {

		String prefix = StringUtils.isEmpty(aAliasPrefix) ? "lvh" : aAliasPrefix + "lvh";
		BCcgResourceKeyEOMetadata metadata = new BCcgResourceKeyEOMetadata(prefix + "rk");
		aQuery.leftJoin(metadata).on(metadata.resourceKeyId.eq(aResourceKeyIdMetadata));

		BCcgLocalizedValueEOMetadata localizedValueMetadata = new BCcgLocalizedValueEOMetadata(prefix + "lv");
		aQuery.leftJoin(localizedValueMetadata).on(metadata.eq(localizedValueMetadata.resourceKey).and(localizedValueMetadata.locale.localeId.eq(
				BCsLocaleContextHolder.getLocaleId())));
		return localizedValueMetadata;
	}

	/**
	 * Resolves localized value
	 *
	 * @param aMetadata metadata
	 * @param aDefaultValue default value
	 * @return localized value
	 */
	public static StringExpression resolveLocalizedValue(BCcgLocalizedValueEOMetadata aMetadata, StringExpression aDefaultValue) {
		Coalesce<String> localizedValue = new Coalesce<>(
				aMetadata.value,
				aDefaultValue);
		return localizedValue.asString();
	}

	/**
	 * Creates comparison predicate (useful in custom grid filters)
	 *
	 * @param aField filtered field
	 * @param aFilterValue filter value
	 * @param aComparisonOperator comparison operator
	 * @param aIsCaseInsensitive is case in-sensitive
	 * @return predicate
	 */
	public static Predicate createComparisonPredicate(
			StringExpression aField,
			String aFilterValue,
			BCnComparisonOperator aComparisonOperator,
			boolean aIsCaseInsensitive) {

		if (BCnComparisonOperator.STARTS_WITH.equals(aComparisonOperator)) {
			if (aIsCaseInsensitive) {
				return BCsQueryDslFilterExpressionUtils.startsWithIgnoreCase(aField, aFilterValue);
			}
			else {
				return BCsQueryDslFilterExpressionUtils.startsWith(aField, aFilterValue);
			}
		}
		else if (BCnComparisonOperator.ENDS_WITH.equals(aComparisonOperator)) {
			if (aIsCaseInsensitive) {
				return aField.endsWithIgnoreCase(aFilterValue);
			}
			else {
				return aField.endsWith(aFilterValue);
			}
		}
		else if (BCnComparisonOperator.CONTAINS.equals(aComparisonOperator)) {
			if (aIsCaseInsensitive) {
				return aField.containsIgnoreCase(aFilterValue);
			}
			else {
				return aField.contains(aFilterValue);
			}
		}
		else if (BCnComparisonOperator.EQUALS.equals(aComparisonOperator)) {
			if (aIsCaseInsensitive) {
				return aField.equalsIgnoreCase(aFilterValue);
			}
			else {
				return aField.eq(aFilterValue);
			}
		}
		else if (BCnComparisonOperator.IS_NULL.equals(aComparisonOperator)) {
			return aField.isNull();
		}
		else {
			throw new IllegalArgumentException("The operator [" + aComparisonOperator + "] is not supported!");
		}
	}

	/**
	 * Creates comparison predicate (useful in custom grid filters)
	 *
	 * @param aField filtered field
	 * @param aFilterValue filter value
	 * @param aComparisonOperator comparison operator
	 * @param <T> number type
	 * @return predicate
	 */
	public static <T extends Number & Comparable<?>> Predicate createComparisonPredicate(
			NumberExpression<T> aField,
			T aFilterValue,
			BCnComparisonOperator aComparisonOperator) {

		if (BCnComparisonOperator.EQUALS.equals(aComparisonOperator)) {
			return aField.eq(aFilterValue);
		}
		else if (BCnComparisonOperator.GREATER_THAN.equals(aComparisonOperator)) {
			return aField.gt(aFilterValue);
		}
		else if (BCnComparisonOperator.GREATER_THAN_OR_EQUALS.equals(aComparisonOperator)) {
			return aField.goe(aFilterValue);
		}
		else if (BCnComparisonOperator.LESS_THAN.equals(aComparisonOperator)) {
			return aField.lt(aFilterValue);
		}
		else if (BCnComparisonOperator.LESS_THAN_OR_EQUALS.equals(aComparisonOperator)) {
			return aField.loe(aFilterValue);
		}
		else if (BCnComparisonOperator.IS_NULL.equals(aComparisonOperator)) {
			return aField.isNull();
		}
		else {
			throw new IllegalArgumentException("The operator [" + aComparisonOperator + "] is not supported!");
		}
	}

	/**
	 * Releases the external data - log connection. The log entity must be still deleted manually
	 *
	 * @param aExternalSystemDataEO external system data EO
	 * @param aExternalSystemDataLogEO external system data log EO
	 * @param <T> log type
	 * @param <S> data type
	 */
	public static <T extends BCiExternalSystemDataLogEO, S extends BCiExternalSystemExportableDataEO<T>> void releaseExternalSystemExportLog(
			S aExternalSystemDataEO,
			T aExternalSystemDataLogEO) {

		aExternalSystemDataEO.getExternalLogCollection().remove(aExternalSystemDataLogEO);
		if (BCsObjectUtils.objectsEqual(aExternalSystemDataEO.getLastExternalExportLog(), aExternalSystemDataLogEO)) {
			T lastImportLogEO = aExternalSystemDataEO.getExternalLogCollection().stream()
					.filter(e -> !BCsObjectUtils.objectsEqual(e, aExternalSystemDataLogEO))
					.filter(e -> BCsObjectUtils.objectsEqual(e.getExternalSystemLog().getExternalSystem(), aExternalSystemDataEO.getExternalSystem()))
					.filter(e -> BCnExternalSystemOperationType.DATA_EXPORT.equals(e.getExternalSystemLog().getOperationType()))
					.max(Comparator.comparing(e -> e.getExternalSystemLog().getPerformedAt()))
					.orElse(null);

			aExternalSystemDataEO.setLastExternalExportLog(lastImportLogEO);
		}
	}

	/**
	 * @param aExternalDataCollection external data collection
	 * @return is entity exported to another system
	 */
	public static boolean isDataExported(Collection<? extends BCiExternalSystemExportableDataEO<?>> aExternalDataCollection) {
		boolean isExported = aExternalDataCollection.stream().anyMatch(e -> e.getLastExternalExportLog() != null);
		return isExported;
	}

}
