package com.bcpraha.prj.hdsm.dal.dao.common;

import static com.bcpraha.common.hibernate.criterion.BCsCriteriaUtils.resolvePropertyName;
import static com.bcpraha.common.hibernate.criterion.BCsCriteriaUtils.resolveSqlPropertyName;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.criterion.Criterion;
import org.hibernate.criterion.DetachedCriteria;
import org.hibernate.criterion.Projections;
import org.hibernate.criterion.Restrictions;
import org.hibernate.sql.JoinType;
import org.springframework.orm.hibernate5.HibernateTemplate;

import com.bcpraha.common.hibernate.criterion.BCsSqlRestrictions;
import com.bcpraha.common.util.BCsPackUtils;
import com.bcpraha.prj.hdsm.bl.common.resource.BCnResourceDataFormatType;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcBenutzerVerantwortlichFuerDistriktEO;
import com.bcpraha.prj.hdsm.dal.eo.common.BCiSortableEO;
import com.bcpraha.prj.hdsm.dal.eo.document.BCcDokumentEO;
import com.bcpraha.prj.hdsm.dal.eo.haendler.BCcHaendlerEO;
import com.bcpraha.prj.hdsm.dal.eo.haendler.BCcHaendlerInHaendlerGruppeEO;
import com.bcpraha.prj.hdsm.dal.eo.resource.BCcResourceDataEO;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgEOMetadata;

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
 * @version $Rev: 4673 $
 * @date 4.2.2013 11:26:38
 */
public final class BCsCommonDaoUtils {

	/**
	 * Constructs {@link BCsCommonDaoUtils}
	 */
	private BCsCommonDaoUtils() {
	}

	/**
	 * Creates user district criteria
	 *
	 * @param aUserDistrictAlias Alias of the user district
	 * @param aDistrictAlias Alias of the district
	 * @param aUserIds Identifier of the users
	 * @return Criteria
	 */
	public static DetachedCriteria createUserDistrictCriteria(
			String aUserDistrictAlias,
			String aDistrictAlias,
			Long... aUserIds) {

		final String saleAreaAlias = aUserDistrictAlias + "sa";

		DetachedCriteria userCriteria = DetachedCriteria.forClass(BCcBenutzerVerantwortlichFuerDistriktEO.class, aUserDistrictAlias);
		userCriteria.createAlias(resolvePropertyName(aUserDistrictAlias, BCcgEOMetadata.BENUTZER_VERANTWORTLICH_FUER_DISTRIKT_EO.DISTRIKT), saleAreaAlias);

		userCriteria.setProjection(Projections.id());

		userCriteria.add(Restrictions.eqProperty(
				resolvePropertyName(aDistrictAlias, BCcgEOMetadata.DISTRIKT_EO.ID_DISTRIKT),
				resolvePropertyName(saleAreaAlias, BCcgEOMetadata.DISTRIKT_EO.ID_DISTRIKT)));

		if (aUserIds != null) {
			String userAlias = aUserDistrictAlias + "u";
			userCriteria.createAlias(resolvePropertyName(aUserDistrictAlias, BCcgEOMetadata.BENUTZER_VERANTWORTLICH_FUER_DISTRIKT_EO.BENUTZER), userAlias);

			if (aUserIds.length == 1) {
				userCriteria.add(Restrictions.eq(resolvePropertyName(userAlias, BCcgEOMetadata.BENUTZER_EO.ID_BENUTZER), aUserIds[0]));
			}
			else {
				userCriteria.add(Restrictions.in(resolvePropertyName(userAlias, BCcgEOMetadata.BENUTZER_EO.ID_BENUTZER), (Object[]) aUserIds));
			}
		}

		return userCriteria;
	}

	/**
	 * Creates haendler district criteria
	 *
	 * @param aDealerAlias Alias of the haendler
	 * @param aDistrictAlias Alias of the district
	 * @return Criteria
	 */
	public static DetachedCriteria createDealerDistrictCriteria(
			String aDealerAlias,
			String aDistrictAlias) {

		DetachedCriteria dealerCriteria = DetachedCriteria.forClass(BCcHaendlerEO.class, aDealerAlias);

		final String dealerDistrictAlias = aDealerAlias + "d";

		dealerCriteria.createAlias(
				resolvePropertyName(aDealerAlias, BCcgEOMetadata.HAENDLER_EO.DISTRIKT),
				dealerDistrictAlias,
				JoinType.LEFT_OUTER_JOIN);

		dealerCriteria.setProjection(Projections.id());

		Restrictions.and(
				Restrictions.eqProperty(
						resolvePropertyName(aDistrictAlias, BCcgEOMetadata.DISTRIKT_EO.ID_DISTRIKT),
						resolvePropertyName(dealerDistrictAlias, BCcgEOMetadata.DISTRIKT_EO.ID_DISTRIKT)),
				Restrictions.isNull(resolvePropertyName(dealerDistrictAlias, BCcgEOMetadata.DISTRIKT_EO.ID_DISTRIKT)));

		return dealerCriteria;
	}

	/**
	 * Creates sql criterion for comparison of two haendler number field values. The values are
	 * normalized before comparison
	 *
	 * @param aEntityAlias1 Alias of the haendler entity #1
	 * @param aFieldName1 The name of the haendler number field #1
	 * @param aEntityAlias2 Alias of the haendler entity #2
	 * @param aFieldName2 The name of the haendler number field #2
	 * @return The sql criterion
	 */
	public static Criterion createDealerNumbersEqualCriterion(
			String aEntityAlias1,
			String aFieldName1,
			String aEntityAlias2,
			String aFieldName2) {

		String sql = createNormalizedDealerNumberSqlExpression(aEntityAlias1, aFieldName1) + " = "
				+ createNormalizedDealerNumberSqlExpression(aEntityAlias2, aFieldName2);

		return BCsSqlRestrictions.sqlRestriction(sql);
	}

	/**
	 * Creates normalized haendler number expression. The haendler number is normalized to 6-character
	 * string
	 *
	 * @param aEntityAlias Alias of the haendler entity
	 * @param aFieldName The name of the haendler number field
	 * @return the sql expression
	 */
	private static String createNormalizedDealerNumberSqlExpression(String aEntityAlias, String aFieldName) {

		String sqlPropertyName = resolveSqlPropertyName(aEntityAlias, aFieldName);

		return "(replicate(\'0\', 6 - len(" + sqlPropertyName + ")) + " + sqlPropertyName + ")";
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
			int number = Integer.valueOf(aSequenceNumber);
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
			Long aDataId,
			HibernateTemplate aHibernateTemplate) {

		DetachedCriteria criteria = DetachedCriteria.forClass(aEntityClass, "e");
		criteria.createAlias(resolvePropertyName("e", aForeignKeyFieldName), "d");

		criteria.setProjection(Projections.count(resolvePropertyName("d", aPrimaryKeyFieldName)));
		criteria.add(Restrictions.eq(resolvePropertyName("d", aPrimaryKeyFieldName), aDataId));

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
			Long aDataId,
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
			Long aDataId,
			HibernateTemplate aHibernateTemplate) {

		DetachedCriteria criteria = DetachedCriteria.forClass(aEntityClass, "e");
		criteria.createAlias(resolvePropertyName("e", aForeignKeyFieldName), "d");

		criteria.add(Restrictions.eq(resolvePropertyName("d", aPrimaryKeyFieldName), aDataId));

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
	 *  @param aDokumentEO Resource data EO to fill
	 * @param aResourceBytes Array of bytes to store
	 */
	public static void encodeBinaryData(BCcDokumentEO aDokumentEO, byte[] aResourceBytes) {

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

		aDokumentEO.setDokDatei(resourceBytesToStore);
		aDokumentEO.setKompressionTyp(locResourceDataFormatType.getItemCode());
	}

	/**
	 * Resolves list of all dealers in the group (main haendler and its subsidiaries)
	 *
	 * @param aHaendlerEO Dealer EO
	 * @return list of all dealers in the group
	 */
	public static List<BCcHaendlerEO> resolveMainAndSubsidiaryDealerList(BCcHaendlerEO aHaendlerEO, int aJahr) {

		BCcHaendlerInHaendlerGruppeEO haendlerGroup = aHaendlerEO.getHaendlerGruppeForYear(aJahr);
		BCcHaendlerEO haendlerHaupt = haendlerGroup != null ? haendlerGroup.getHaendlerHauptStatistik() : aHaendlerEO;

		List<BCcHaendlerEO> haendlerList = new ArrayList<>();
		if (haendlerHaupt != null) {
			haendlerList.add(haendlerHaupt);
		}

		return haendlerList;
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
