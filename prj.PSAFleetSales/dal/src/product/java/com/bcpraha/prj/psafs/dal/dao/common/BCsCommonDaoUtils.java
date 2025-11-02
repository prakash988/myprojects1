package com.bcpraha.prj.psafs.dal.dao.common;

import static com.bcpraha.common.hibernate.criterion.BCsCriteriaUtils.resolvePropertyName;
import static com.bcpraha.common.hibernate.criterion.BCsCriteriaUtils.resolveSqlPropertyName;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.criterion.Conjunction;
import org.hibernate.criterion.Criterion;
import org.hibernate.criterion.DetachedCriteria;
import org.hibernate.criterion.Disjunction;
import org.hibernate.criterion.Projections;
import org.hibernate.criterion.Restrictions;
import org.hibernate.criterion.Subqueries;
import org.hibernate.sql.JoinType;
import org.springframework.orm.hibernate5.HibernateTemplate;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.criterion.BCsRestrictions;
import com.bcpraha.common.hibernate.criterion.BCsSqlRestrictions;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.BCsPackUtils;
import com.bcpraha.prj.psafs.bl.common.BCsCommonConsts;
import com.bcpraha.prj.psafs.bl.common.customer.BCiCustomerDealerCondition;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerType;
import com.bcpraha.prj.psafs.bl.common.resource.BCnResourceDataFormatType;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelAttributeEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarEO;
import com.bcpraha.prj.psafs.dal.eo.common.BCiSortableEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerStatusEO;
import com.bcpraha.prj.psafs.dal.eo.resource.BCcResourceDataEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserSalesAreaEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCiMandantDependentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;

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
	 * Creates user sales area criteria
	 *
	 * @param aUserSalesAreaAlias Alias of the user sales area
	 * @param aSalesAreaAlias Alias of the sales area
	 * @param aMandantId Identifier of the mandant
	 * @param aUserIds Identifier of the users
	 * @return Criteria
	 */
	public static DetachedCriteria createUserSalesAreaCriteria(
			String aUserSalesAreaAlias,
			String aSalesAreaAlias,
			BCcDataId aMandantId,
			BCcDataId... aUserIds) {

		DetachedCriteria userCriteria = DetachedCriteria.forClass(BCcUserSalesAreaEO.class, aUserSalesAreaAlias);

		userCriteria.setProjection(Projections.id());

		userCriteria.add(Restrictions.eqProperty(
				resolvePropertyName(aSalesAreaAlias, BCcgEntityMetadata.SALES_AREA_EO.SALES_AREA_ID),
				resolvePropertyName(
						aUserSalesAreaAlias,
						BCcgEntityMetadata.USER_SALES_AREA_EO.SALES_AREA,
						BCcgEntityMetadata.SALES_AREA_EO.SALES_AREA_ID)));

		if (aMandantId != null) {

			userCriteria.add(Restrictions.eq(resolvePropertyName(
					aUserSalesAreaAlias,
					BCcgEntityMetadata.USER_SALES_AREA_EO.MANDANT,
					BCcgEntityMetadata.MANDANT_EO.MANDANT_ID), aMandantId));
		}

		if (aUserIds != null) {

			if (aUserIds.length == 1) {
				userCriteria.add(Restrictions.eq(resolvePropertyName(
						aUserSalesAreaAlias,
						BCcgEntityMetadata.USER_SALES_AREA_EO.USER,
						BCcgEntityMetadata.USER_EO.USER_ID), aUserIds[0]));
			}
			else {
				/* HPTASK simon.kohout 11.02.2020 13:32 aUserIds can it be null? what is the expected behavior? */
				userCriteria.add(BCsRestrictions.createInCriterion(
						resolvePropertyName(
								aUserSalesAreaAlias,
								BCcgEntityMetadata.USER_SALES_AREA_EO.USER,
								BCcgEntityMetadata.USER_EO.USER_ID),
						aUserIds,
						false));
			}
		}

		return userCriteria;
	}

	/**
	 * Creates dealer sales area criteria
	 *
	 * @param aDealerAlias Alias of the dealer
	 * @param aSalesAreaAlias Alias of the sales area
	 * @param aMandantId Identifier of the mandant
	 * @return Criteria
	 */
	public static DetachedCriteria createDealerSalesAreaCriteria(
			String aDealerAlias,
			String aSalesAreaAlias,
			BCcDataId aMandantId) {

		DetachedCriteria dealerCriteria = DetachedCriteria.forClass(BCcDealerEO.class, aDealerAlias);

		final String dealerSaleAreaAlias = aDealerAlias + "sa";
		final String dealerPreferredSaleAreaAlias = aDealerAlias + "psa";

		dealerCriteria.createAlias(
				resolvePropertyName(aDealerAlias, BCcgEntityMetadata.DEALER_EO.SALES_AREA),
				dealerSaleAreaAlias,
				JoinType.LEFT_OUTER_JOIN);
		dealerCriteria.createAlias(
				resolvePropertyName(aDealerAlias, BCcgEntityMetadata.DEALER_EO.PREFERRED_SALES_AREA),
				dealerPreferredSaleAreaAlias, JoinType.LEFT_OUTER_JOIN);

		dealerCriteria.setProjection(Projections.id());

		dealerCriteria.add(Restrictions.or(
				Restrictions.and(
						Restrictions.eqProperty(
								resolvePropertyName(aSalesAreaAlias, BCcgEntityMetadata.SALES_AREA_EO.SALES_AREA_ID),
								resolvePropertyName(dealerSaleAreaAlias, BCcgEntityMetadata.SALES_AREA_EO.SALES_AREA_ID)),
						Restrictions.isNull(resolvePropertyName(dealerPreferredSaleAreaAlias, BCcgEntityMetadata.SALES_AREA_EO.SALES_AREA_ID))),
				Restrictions.and(
						Restrictions.eqProperty(
								resolvePropertyName(aSalesAreaAlias, BCcgEntityMetadata.SALES_AREA_EO.SALES_AREA_ID),
								resolvePropertyName(dealerPreferredSaleAreaAlias, BCcgEntityMetadata.SALES_AREA_EO.SALES_AREA_ID)),
						Restrictions.isNotNull(resolvePropertyName(dealerPreferredSaleAreaAlias, BCcgEntityMetadata.SALES_AREA_EO.SALES_AREA_ID))
				)));

		if (aMandantId != null) {

			dealerCriteria.add(Restrictions.eq(resolvePropertyName(
					aDealerAlias,
					BCcgEntityMetadata.DEALER_EO.MANDANT,
					BCcgEntityMetadata.MANDANT_EO.MANDANT_ID), aMandantId));
		}

		return dealerCriteria;
	}

	/**
	 * Creates a criteria for finding a mandant dependent EO by provided property
	 *
	 * @param aMandantDependantEOClass mandant dependent EO class
	 * @param aMandantId mandant ID
	 * @param aMandantPropertyName property name for the mandant
	 * @param aLookupPropertyName property name to search by
	 * @param aLookupPropertyValue value to search for
	 * @param <T> type of the mandant dependent EO
	 * @return criteria that specify wanted result
	 */
	public static <T extends BCiMandantDependentEO> DetachedCriteria createMandantDependantEOByPropertyCriteria(
			Class<T> aMandantDependantEOClass,
			BCcDataId aMandantId,
			String aMandantPropertyName,
			String aLookupPropertyName,
			Object aLookupPropertyValue) {

		DetachedCriteria criteria = DetachedCriteria.forClass(aMandantDependantEOClass, "eo");

		criteria.add(Restrictions.eq(resolvePropertyName("eo", aMandantPropertyName, BCcgEntityMetadata.MANDANT_EO.MANDANT_ID), aMandantId));
		criteria.add(Restrictions.eq(resolvePropertyName("eo", aLookupPropertyName), aLookupPropertyValue));

		return criteria;
	}

	/**
	 * Creates customer dealer condition(s)
	 *
	 * @param aCustomerDealerConditions Array of customer dealer conditions
	 * @param aDealerIdPropertyName Property name of the dealerId
	 * @param aCustomerTypePropertyName Property name of the customerType
	 * @return built criterion or <code>null</code> if no criterion exists
	 */
	public static Criterion createCustomerDealerCriterion(
			BCiCustomerDealerCondition[] aCustomerDealerConditions,
			String aDealerIdPropertyName,
			String aCustomerTypePropertyName) {

		if (aCustomerDealerConditions == null) {
			return null;
		}
		if (aCustomerDealerConditions.length == 0) {
			return null;
		}

		Disjunction disjunction = Restrictions.disjunction();

		Set<BCcDataId> dealerIdSet = new HashSet<>();

		for (BCiCustomerDealerCondition customerDealerCondition : aCustomerDealerConditions) {
			BCcDataId[] dealerIds = customerDealerCondition.getDealerIds();
			if ((dealerIds != null) && (dealerIds.length > 0)) {
				dealerIdSet.addAll(Arrays.asList(dealerIds));

				BCnCustomerType[] customerTypes = customerDealerCondition.getCustomerTypes();

				Conjunction conjunction = Restrictions.conjunction();
				conjunction.add(BCsRestrictions.createInCriterion(aDealerIdPropertyName, dealerIds));
				if ((customerTypes != null) && (customerTypes.length > 0)) {
					conjunction.add(BCsRestrictions.createInCriterion(aCustomerTypePropertyName, customerTypes));
				}

				disjunction.add(conjunction);
			}
		}

		if (dealerIdSet.isEmpty()) {
			return null;
		}

		disjunction.add(Restrictions.not(BCsRestrictions.createInCriterion(aDealerIdPropertyName, dealerIdSet)));

		return disjunction;
	}

	/**
	 * Creates sql criterion for comparison of two dealer number field values. The values are
	 * normalized before comparison
	 *
	 * @param aEntityAlias1 Alias of the dealer entity #1
	 * @param aFieldName1 The name of the dealer number field #1
	 * @param aEntityAlias2 Alias of the dealer entity #2
	 * @param aFieldName2 The name of the dealer number field #2
	 * @return The sql criterion
	 */
	public static Criterion createDealerNumbersEqualCriterion(
			String aEntityAlias1,
			String aFieldName1,
			String aEntityAlias2,
			String aFieldName2) {

		String sql = createNormalizedDealerNumberSqlExpression(aEntityAlias1, aFieldName1) + " = "
				+ createNormalizedDealerNumberSqlExpression(aEntityAlias2, aFieldName2);

		Criterion criterion = BCsSqlRestrictions.sqlRestriction(sql);
		return criterion;
	}

	/**
	 * Creates normalized dealer number expression. The dealer number is normalized to 6-character
	 * string
	 *
	 * @param aEntityAlias Alias of the dealer entity
	 * @param aFieldName The name of the dealer number field
	 * @return the sql expression
	 */
	private static String createNormalizedDealerNumberSqlExpression(String aEntityAlias, String aFieldName) {

		String sqlPropertyName = resolveSqlPropertyName(aEntityAlias, aFieldName);

		return "(replicate(\'0\', 6 - len(" + sqlPropertyName + ")) + " + sqlPropertyName + ")";
	}

	/**
	 * Appends dealer activity condition
	 *
	 * @param aCriteria Criteria
	 * @param aDealerStatusAlias Alias for dealer status entity
	 */
	public static void appendDealerActivityCondition(DetachedCriteria aCriteria, String aDealerStatusAlias) {
		aCriteria.add(Restrictions.eq(
				resolvePropertyName(aDealerStatusAlias, BCcgEntityMetadata.DEALER_STATUS_EO.STATUS_CODE),
				BCsCommonDaoConsts.DEALER_STATUS_ACTIVE));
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
	 * Resolves whether given data is referenced or not
	 *
	 * @param aEntityClass The class of dependent entity
	 * @param aForeignKeyFieldName The field name for the foreign key
	 * @param aPrimaryKeyFieldName The field name for the primary key
	 * @param aDataId Identifier of the data
	 * @param aHibernateTemplate Hibernate template
	 * @return <code>true</code> if the data is referenced or not
	 */
	public static boolean resolveIsDataReferenced(
			Class<?> aEntityClass,
			String aForeignKeyFieldName,
			String aPrimaryKeyFieldName,
			BCcDataId aDataId,
			HibernateTemplate aHibernateTemplate) {

		DetachedCriteria criteria = DetachedCriteria.forClass(aEntityClass, "e");

		criteria.setProjection(Projections.count(resolvePropertyName("e", aForeignKeyFieldName, aPrimaryKeyFieldName)));
		criteria.add(Restrictions.eq(resolvePropertyName("e", aForeignKeyFieldName, aPrimaryKeyFieldName), aDataId));

		@SuppressWarnings("unchecked")
		List<Long> recordList = (List<Long>) aHibernateTemplate.findByCriteria(criteria);
		if (recordList.isEmpty()) {
			return false;
		}
		Long count = recordList.get(0);

		return (count != null) && (count > 0L);
	}

	/**
	 * Resolves whether given data is referenced or not
	 *
	 * @param aEntityClasses Array of dependent entity classes
	 * @param aForeignKeyFieldNames Array of foreign key field names
	 * @param aPrimaryKeyFieldName The field name for the primary key
	 * @param aDataId Identifier of the data
	 * @param aHibernateTemplate Hibernate template
	 * @return <code>true</code> if the data is referenced or not
	 */
	public static boolean resolveIsDataReferenced(
			Class<?>[] aEntityClasses,
			String[] aForeignKeyFieldNames,
			String aPrimaryKeyFieldName,
			BCcDataId aDataId,
			HibernateTemplate aHibernateTemplate) {

		if (aEntityClasses.length != aForeignKeyFieldNames.length) {
			throw new IllegalArgumentException("The array size of entity classes and foreign key values has to be the same!");
		}

		for (int i = 0; i < aEntityClasses.length; i++) {
			Class<?> entityClass = aEntityClasses[i];
			String foreignKeyFieldName = aForeignKeyFieldNames[i];

			boolean referenced = resolveIsDataReferenced(entityClass, foreignKeyFieldName, aPrimaryKeyFieldName, aDataId, aHibernateTemplate);
			if (referenced) {
				return true;
			}
		}

		return false;
	}

	/**
	 * Resolves referents of given data
	 *
	 * @param aEntityClass The class of dependent entity
	 * @param aForeignKeyFieldName The field name for the foreign key
	 * @param aPrimaryKeyFieldName The field name for the primary key
	 * @param aDataId Identifier of the data
	 * @param aHibernateTemplate Hibernate template
	 * @param <T> type of the referent
	 * @return <code>List<T></code> of all referent of given type
	 */
	public static <T> List<T> resolveReferentList(
			Class<T> aEntityClass,
			String aForeignKeyFieldName,
			String aPrimaryKeyFieldName,
			BCcDataId aDataId,
			HibernateTemplate aHibernateTemplate) {

		DetachedCriteria criteria = DetachedCriteria.forClass(aEntityClass, "e");

		criteria.add(Restrictions.eq(resolvePropertyName("e", aForeignKeyFieldName, aPrimaryKeyFieldName), aDataId));

		@SuppressWarnings("unchecked")
		List<T> result = (List<T>) aHibernateTemplate.findByCriteria(criteria);

		return result;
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
	 * Resolves dealer activity
	 *
	 * @param aDealerEO Dealer EO
	 * @return <code>true</code> if the dealer is active; <code>false</code> otherwise
	 */
	public static boolean resolveDealerActivity(BCcDealerEO aDealerEO) {
		if (aDealerEO == null) {
			throw new IllegalArgumentException("The dealer EO is not specified!");
		}

		BCcDealerStatusEO dealerStatusEO = aDealerEO.getDealerStatus();
		if (dealerStatusEO == null) {
			return false;
		}

		String statusCode = dealerStatusEO.getStatusCode();
		return BCsObjectUtils.objectsEqual(statusCode, BCsCommonDaoConsts.DEALER_STATUS_ACTIVE);
	}

	/**
	 * Appends customer conditions
	 *
	 * @param aCriteria Criteria
	 * @param aMandantId Identifier of the mandant
	 * @param aCustomerId Identifier of the customer
	 * @param aDealerIds Array of dealer identifiers
	 * @param aIsDealerBroker the filter for the "dealer broker" flag
	 * @param aExcludedCustomerIds Array of excluded customers
	 * @param aCustomerDealerConditions Array of customer dealer conditions
	 * @param aCustomerAlias customer entity alias
	 */
	public static void appendCustomerConditions(
			DetachedCriteria aCriteria,
			BCcDataId aMandantId,
			BCcDataId aCustomerId,
			BCcDataId[] aDealerIds,
			Boolean aIsDealerBroker,
			BCcDataId[] aExcludedCustomerIds,
			BCiCustomerDealerCondition[] aCustomerDealerConditions,
			String aCustomerAlias) {

		String dealerAlias = aCustomerAlias + "d";

		aCriteria.createAlias(resolvePropertyName(aCustomerAlias, BCcgEntityMetadata.CUSTOMER_EO.DEALER), dealerAlias);

		if (aMandantId != null) {
			aCriteria.add(Restrictions.eq(resolvePropertyName(
					dealerAlias,
					BCcgEntityMetadata.DEALER_EO.MANDANT,
					BCcgEntityMetadata.MANDANT_EO.MANDANT_ID), aMandantId));
		}

		if (aCustomerId != null) {
			aCriteria.add(Restrictions.eq(resolvePropertyName(aCustomerAlias, BCcgEntityMetadata.CUSTOMER_EO.CUSTOMER_ID), aCustomerId));
		}

		if (aDealerIds != null) {
			aCriteria.add(BCsRestrictions.createInCriterion(
					resolvePropertyName(dealerAlias, BCcgEntityMetadata.DEALER_EO.DEALER_ID),
					aDealerIds,
					false));
		}

		if (aIsDealerBroker != null) {
			if (Boolean.TRUE.equals(aIsDealerBroker)) {
				aCriteria.add(Restrictions.isNotNull(resolvePropertyName(dealerAlias, BCcgEntityMetadata.DEALER_EO.BROKER_FOR_DEALER)));
			}
			else {
				aCriteria.add(Restrictions.isNull(resolvePropertyName(dealerAlias, BCcgEntityMetadata.DEALER_EO.BROKER_FOR_DEALER)));
			}
		}

		if ((aExcludedCustomerIds != null) && (aExcludedCustomerIds.length > 0)) {
			aCriteria.add(Restrictions.not(BCsRestrictions.createInCriterion(
					resolvePropertyName(aCustomerAlias, BCcgEntityMetadata.CUSTOMER_EO.CUSTOMER_ID),
					aExcludedCustomerIds)));
		}

		if ((aCustomerDealerConditions != null) && (aCustomerDealerConditions.length > 0)) {
			Criterion customerDealerCriterion = createCustomerDealerCriterion(
					aCustomerDealerConditions,
					resolvePropertyName(dealerAlias, BCcgEntityMetadata.DEALER_EO.DEALER_ID),
					resolvePropertyName(aCustomerAlias, BCcgEntityMetadata.CUSTOMER_EO.CUSTOMER_TYPE));
			if (customerDealerCriterion != null) {
				aCriteria.add(customerDealerCriterion);
			}
		}

	}

	/**
	 * Appends customer sales area responsible user condition
	 *
	 * @param aCriteria Criteria
	 * @param aCustomerAlias Alias for the customer entity
	 * @param aMandantId Identifier of the mandant
	 * @param aSalesAreaResponsibleKamUserIds Identifiers of the sales area responsible KAM user
	 */
	public static void appendCustomerSalesAreaResponsibleKamUserCondition(
			DetachedCriteria aCriteria,
			String aCustomerAlias,
			BCcDataId aMandantId,
			BCcDataId... aSalesAreaResponsibleKamUserIds) {

		final String preferredKamSalesAreaAlias = aCustomerAlias + "psa";
		final String userPreferredKamSalesAreaAlias = "u" + preferredKamSalesAreaAlias;

		final String kamSalesAreaAlias = aCustomerAlias + "sa";
		final String userKamSalesAreaAlias = "u" + kamSalesAreaAlias;

		aCriteria.createAlias(
				resolvePropertyName(aCustomerAlias, BCcgEntityMetadata.CUSTOMER_EO.PREFERRED_KAM_SALES_AREA),
				preferredKamSalesAreaAlias,
				JoinType.LEFT_OUTER_JOIN);

		aCriteria.createAlias(
				resolvePropertyName(aCustomerAlias, BCcgEntityMetadata.CUSTOMER_EO.KAM_SALES_AREA),
				kamSalesAreaAlias,
				JoinType.LEFT_OUTER_JOIN);

		DetachedCriteria userPreferredSalesAreaCriteria = createUserSalesAreaCriteria(
				userPreferredKamSalesAreaAlias,
				preferredKamSalesAreaAlias,
				aMandantId,
				aSalesAreaResponsibleKamUserIds);
		DetachedCriteria userCustomerDealerSalesAreaCriteria = createUserSalesAreaCriteria(
				userKamSalesAreaAlias,
				kamSalesAreaAlias,
				aMandantId,
				aSalesAreaResponsibleKamUserIds);

		aCriteria.add(Restrictions.or(Restrictions.and(
				Restrictions.isNull(resolvePropertyName(preferredKamSalesAreaAlias, BCcgEntityMetadata.SALES_AREA_EO.SALES_AREA_ID)),
				Subqueries.exists(userCustomerDealerSalesAreaCriteria)), Restrictions.and(
				Restrictions.isNotNull(resolvePropertyName(preferredKamSalesAreaAlias, BCcgEntityMetadata.SALES_AREA_EO.SALES_AREA_ID)),
				Subqueries.exists(userPreferredSalesAreaCriteria))));
	}

	/**
	 * Resolves whether the target car model is the same as the source one. Two car models are the same if they are equal (the "equals" method returns true) or
	 * all car model attributes are the same
	 *
	 * @param aSourceCarModelEO the source
	 * @param aTargetCarModelEO the target
	 * @return true, if the car models are the same
	 */
	public static boolean resolveIsSameCarModel(BCcCarModelEO aSourceCarModelEO, BCcCarModelEO aTargetCarModelEO) {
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
		if (!aSourceCarModelEO.getMandant().equals(aTargetCarModelEO.getMandant())) {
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
	 * Resolves the customer contract usage type from the external car
	 *
	 * @param aExternalCarEO the external car EO
	 * @return the customer contract usage type
	 */
	public static String resolveCustomerContractUsageType(BCcExternalCarEO aExternalCarEO) {

		if (aExternalCarEO == null) {
			return null;
		}

		String customerContractUsageType = aExternalCarEO.getCustomerContractUsageType();
		if (customerContractUsageType == null) {
			return null;
		}

		Date externalCarCreateDate = aExternalCarEO.getCreateDate();
		if (externalCarCreateDate != null && externalCarCreateDate.getTime() > BCsCommonConsts.CUSTOMER_CONTRACT_USAGE_TYPE_VALIDATION_SINCE_MILLIS) {

			if (aExternalCarEO.getRegistrationDate() == null) {

				BCnMandant mandant = aExternalCarEO.getMandant().getMandant();
				Set<String> ignoredCustomerContractUsageTypeSet;
				switch (mandant) {
				case PEUGEOT:
					ignoredCustomerContractUsageTypeSet = BCsCommonDaoConsts.IGNORED_PEU_CUSTOMER_CONTRACT_USAGE_TYPE_SET;
					break;

				case CITROEN:
					ignoredCustomerContractUsageTypeSet = BCsCommonDaoConsts.IGNORED_CIT_CUSTOMER_CONTRACT_USAGE_TYPE_SET;
					break;

				case DS:
					ignoredCustomerContractUsageTypeSet = BCsCommonDaoConsts.IGNORED_DS_CUSTOMER_CONTRACT_USAGE_TYPE_SET;
					break;

				default:
					throw new IllegalStateException("Unknown mandant [" + mandant + "]!");

				}

				if (ignoredCustomerContractUsageTypeSet.contains(customerContractUsageType)) {
					return null;
				}
			}

			return customerContractUsageType;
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

}
