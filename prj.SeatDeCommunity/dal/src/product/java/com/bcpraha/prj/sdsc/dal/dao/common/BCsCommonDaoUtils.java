package com.bcpraha.prj.sdsc.dal.dao.common;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Collection;
import java.util.Date;

import org.apache.commons.lang3.StringUtils;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCcgDataIdMetadata;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryDslFactory;
import com.bcpraha.common.hibernate.type.BCcEntityDependentDataId;
import com.bcpraha.common.util.BCsPackUtils;
import com.bcpraha.prj.sdsc.bl.common.resource.BCnResourceDataFormatType;
import com.bcpraha.prj.sdsc.bl.common.system.BCnUserState;
import com.bcpraha.prj.sdsc.dal.eo.common.BCiSortableEO;
import com.bcpraha.prj.sdsc.dal.eo.community.forum.BCcForumCategoryEO;
import com.bcpraha.prj.sdsc.dal.eo.community.forum.BCcgForumCategoryEOMetadata;
import com.bcpraha.prj.sdsc.dal.eo.community.forum.BCcgForumEOMetadata;
import com.bcpraha.prj.sdsc.dal.eo.community.forum.BCcgForumTopicEOMetadata;
import com.bcpraha.prj.sdsc.dal.eo.community.gallery.BCcgGalleryEOMetadata;
import com.bcpraha.prj.sdsc.dal.eo.community.gallery.BCcgGalleryMediaEOMetadata;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.BCcSalesmanGroupEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.BCcgSalesmanGroupEOMetadata;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcLotteryPeriodEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcLotteryPrizeCategoryEO;
import com.bcpraha.prj.sdsc.dal.eo.resource.BCcResourceDataEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcgUserEOMetadata;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCsCommonDaoUtils}
 * </p>
 * <p>
 * Description: Common DAO utils
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 15.09.2021 11:58
 */
public final class BCsCommonDaoUtils {

	/**
	 * Constructs {@link BCsCommonDaoUtils}
	 */
	private BCsCommonDaoUtils() {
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
	 * Resolve max sort order
	 *
	 * @param aSortableCollection {@link BCiSortableEO} Collection
	 * @return max sort order
	 */
	public static int resolveMaxSortOrder(Collection<? extends BCiSortableEO> aSortableCollection) {
		return aSortableCollection.stream().map(BCiSortableEO::getSortOrder).max(Integer::compare).orElse(0);
	}

	/**
	 * Appends the user conditions
	 *
	 * @param aQuery the query
	 * @param aUserMetadata the metadata of the user entity
	 * @param aUserState the user state flag
	 */
	public static void appendUserConditions(
			HibernateQuery<?> aQuery,
			BCcgUserEOMetadata aUserMetadata,
			BCnUserState aUserState) {

		if (aUserState != null) {
			aQuery.where(aUserMetadata.state.eq(aUserState));
		}
	}

	/**
	 * Appends the forum conditions
	 *
	 * @param aQuery the query
	 * @param aForumMetadata the metadata of the forum entity
	 * @param aDepartmentId the department id
	 * @param aActive the "activity" filter
	 * @param aVisible the "visibility" filter
	 * @param aForumCategoryExists the "existence" of the category
	 */
	public static void appendForumConditions(
			HibernateQuery<?> aQuery,
			BCcgForumEOMetadata aForumMetadata,
			BCcDataId aDepartmentId,
			Boolean aActive,
			Boolean aVisible,
			Boolean aForumCategoryExists) {

		if (aDepartmentId != null) {
			aQuery.where(aForumMetadata.department.departmentId.eq(aDepartmentId));
		}
		if (aActive != null) {
			aQuery.where(aForumMetadata.active.eq(aActive));
		}
		if (aVisible != null) {
			aQuery.where(aForumMetadata.visible.eq(aVisible));
		}
		if (aForumCategoryExists != null) {
			BCcgForumCategoryEOMetadata forumCategoryMetadata = BCcgForumCategoryEOMetadata.forumCategory;
			HibernateQuery<BCcForumCategoryEO> subQuery = BCsQueryDslFactory.createDetachedQueryFrom(forumCategoryMetadata);

			subQuery.where(forumCategoryMetadata.forum.forumId.eq(aForumMetadata.forumId));

			subQuery.select(forumCategoryMetadata.forumCategoryId);

			if (aForumCategoryExists) {
				aQuery.where(subQuery.exists());
			}
			else {
				aQuery.where(subQuery.notExists());
			}
		}
	}

	/**
	 * Appends the forum category conditions
	 *
	 * @param aQuery the query
	 * @param aForumCategoryMetadata the metadata of the forum category entity
	 * @param aForumId the identifier of the forum
	 * @param aActive the "activity" filter
	 * @param aVisible the "visibility" filter
	 */
	public static void appendForumCategoryConditions(
			HibernateQuery<?> aQuery,
			BCcgForumCategoryEOMetadata aForumCategoryMetadata,
			BCcDataId aForumId,
			Boolean aActive,
			Boolean aVisible) {

		if (aForumId != null) {
			aQuery.where(aForumCategoryMetadata.forum.forumId.eq(aForumId));
		}
		if (aActive != null) {
			aQuery.where(aForumCategoryMetadata.active.eq(aActive));
		}
		if (aVisible != null) {
			aQuery.where(aForumCategoryMetadata.visible.eq(aVisible));
		}
	}

	/**
	 * Appends the forum topic conditions
	 *
	 * @param aQuery the query
	 * @param aForumTopicMetadata the metadata of the forum topic entity
	 * @param aDepartmentId the department identifier
	 * @param aForumIds the array of forum identifier
	 * @param aForumCategoryId the identifier of the forum category
	 * @param aForumTopicIds the array of forum topic identifiers
	 * @param aActive the "activity" filter
	 * @param aVisible the "visibility" filter
	 * @param aVisibleSince the "visible since" filter (visibleSince &lt;= aVisibleSince)
	 * @param aVisibleForUserId the topic is visible for its author even if visibleSince &gt; aVisibleSince
	 */
	public static void appendForumTopicConditions(
			HibernateQuery<?> aQuery,
			BCcgForumTopicEOMetadata aForumTopicMetadata,
			BCcDataId aDepartmentId,
			BCcDataId[] aForumIds,
			BCcDataId aForumCategoryId,
			BCcDataId[] aForumTopicIds,
			Boolean aActive,
			Boolean aVisible,
			Date aVisibleSince,
			BCcDataId aVisibleForUserId) {

		if (aDepartmentId != null || aForumIds != null || aForumCategoryId != null) {
			BCcgForumCategoryEOMetadata forumCategoryMetadata = BCcgForumCategoryEOMetadata.forumCategory;
			aQuery.innerJoin(aForumTopicMetadata.forumCategory, forumCategoryMetadata);

			if (aDepartmentId != null) {
				aQuery.where(forumCategoryMetadata.forum.department.departmentId.eq(aDepartmentId));
			}
			if (aForumIds != null) {
				aQuery.where(forumCategoryMetadata.forum.forumId.in(aForumIds, true));
			}
			if (aForumCategoryId != null) {
				aQuery.where(forumCategoryMetadata.forumCategoryId.eq(aForumCategoryId));
			}
		}
		if (aForumTopicIds != null) {
			aQuery.where(aForumTopicMetadata.forumTopicId.in(aForumTopicIds, true));
		}
		if (aActive != null) {
			aQuery.where(aForumTopicMetadata.active.eq(aActive));
		}
		if (aVisible != null) {
			aQuery.where(aForumTopicMetadata.visible.eq(aVisible));
		}
		if (aVisibleSince != null) {
			BooleanBuilder booleanBuilder = new BooleanBuilder();

			booleanBuilder.or(aForumTopicMetadata.visibleSince.isNull());
			booleanBuilder.or(aForumTopicMetadata.visibleSince.loe(aVisibleSince));

			if (aVisibleForUserId != null) {
				booleanBuilder.or(aForumTopicMetadata.createUserId.eq(aVisibleForUserId));
			}

			aQuery.where(booleanBuilder.getValue());
		}
	}

	/**
	 * Appends the gallery conditions
	 *
	 * @param aQuery the query
	 * @param aGalleryMetadata the metadata of the gallery entity
	 * @param aDepartmentId the department id
	 * @param aGalleryIds array of gallery
	 * @param aActive the "activity" filter
	 * @param aVisible the "visibility" filter
	 */
	public static void appendGalleryConditions(
			HibernateQuery<?> aQuery,
			BCcgGalleryEOMetadata aGalleryMetadata,
			BCcDataId aDepartmentId,
			BCcDataId[] aGalleryIds,
			Boolean aActive,
			Boolean aVisible) {

		if (aDepartmentId != null) {
			aQuery.where(aGalleryMetadata.department.departmentId.eq(aDepartmentId));
		}
		if (aActive != null) {
			aQuery.where(aGalleryMetadata.active.eq(aActive));
		}
		if (aVisible != null) {
			aQuery.where(aGalleryMetadata.visible.eq(aVisible));
		}
		if (aGalleryIds != null) {
			aQuery.where(aGalleryMetadata.galleryId.in(aGalleryIds, true));
		}
	}

	/**
	 * Append gallery media conditions
	 *
	 * @param aQuery the query
	 * @param aGalleryMediaMetadata the metadata of the gallery media entity
	 * @param aGalleryId the gallery id
	 * @param aVisible visible flag
	 */
	public static void appendGalleryMediaConditions(
			HibernateQuery<?> aQuery,
			BCcgGalleryMediaEOMetadata aGalleryMediaMetadata,
			BCcDataId aGalleryId,
			Boolean aVisible) {

		if (aGalleryId != null) {
			aQuery.where(aGalleryMediaMetadata.gallery.galleryId.eq(aGalleryId));
		}
		if (aVisible != null) {
			aQuery.where(aGalleryMediaMetadata.visible.eq(aVisible));
		}
	}

	/**
	 * Resolves prize category code
	 *
	 * @param aLotteryPrizeCategoryEO lottery prize category
	 * @param aSortOrder sort order
	 * @return prize category code
	 */
	public static String resolveLotteryPrizeCategoryCode(BCcLotteryPrizeCategoryEO aLotteryPrizeCategoryEO, int aSortOrder) {

		BCcLotteryPeriodEO lotteryPeriodEO = aLotteryPrizeCategoryEO.getLotteryPeriod();

		String lotteryCode = lotteryPeriodEO.getLottery().getLotteryCode();
		String lotteryPeriodIdString = BCcEntityDependentDataId.resolveDataIdValue(lotteryPeriodEO.getLotteryPeriodId()).toString();

		return lotteryCode + "_" + lotteryPeriodIdString + "_" + aSortOrder;
	}

	/**
	 * Creates salesman group sub-query (useful for exists sub-conditions)
	 *
	 * @param aSalesmanGroupDefinitionId Identifier of the salesman group definition
	 * @param aSalesmanIdMetadata Salesman ID metadata
	 * @return salesman group sub-query
	 */
	public static HibernateQuery<BCcDataId> createSalesmanGroupSubQuery(
			BCcDataId aSalesmanGroupDefinitionId,
			BCcgDataIdMetadata aSalesmanIdMetadata) {

		BCcgSalesmanGroupEOMetadata salesmanGroupMetadata = BCcgSalesmanGroupEOMetadata.salesmanGroup;
		HibernateQuery<BCcSalesmanGroupEO> subQuery = BCsQueryDslFactory.createDetachedQueryFrom(salesmanGroupMetadata);

		subQuery.where(salesmanGroupMetadata.salesman.salesmanId.eq(aSalesmanIdMetadata));
		subQuery.where(salesmanGroupMetadata.salesmanGroupDefinition.salesmanGroupDefinitionId.eq(aSalesmanGroupDefinitionId));

		return subQuery.select(salesmanGroupMetadata.salesmanGroupId);
	}

}
