package com.bcpraha.prj.sdsc.dal.dao.resource;

import java.util.Date;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;

import org.hibernate.LockMode;
import org.springframework.stereotype.Repository;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCcgDataIdMetadata;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryPredicateUtils;
import com.bcpraha.prj.sdsc.bl.common.resource.BCnSystemImageType;
import com.bcpraha.prj.sdsc.dal.dao.common.BCcCommonDAO;
import com.bcpraha.prj.sdsc.dal.eo.community.activity.BCcgMemberActivityEOMetadata;
import com.bcpraha.prj.sdsc.dal.eo.community.article.BCcgArticleImageEOMetadata;
import com.bcpraha.prj.sdsc.dal.eo.community.gallery.BCcgGalleryEOMetadata;
import com.bcpraha.prj.sdsc.dal.eo.community.gallery.BCcgGalleryMediaEOMetadata;
import com.bcpraha.prj.sdsc.dal.eo.community.highlight.BCcgHighlightEOMetadata;
import com.bcpraha.prj.sdsc.dal.eo.community.member.BCcgMemberEOMetadata;
import com.bcpraha.prj.sdsc.dal.eo.community.member.BCcgMemberImageEOMetadata;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcgLotteryPrizeCategoryEOMetadata;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcgLotteryPrizeEOMetadata;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.slotmachine.BCcgSlotMachineBoxEOMetadata;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.slotmachine.BCcgSlotMachineButtonEOMetadata;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.slotmachine.BCcgSlotMachineImageEOMetadata;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.slotmachine.BCcgSlotMachineInfoEOMetadata;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.slotmachine.BCcgSlotMachineOverviewEOMetadata;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.slotmachine.BCcgSlotMachinePanelEOMetadata;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.slotmachine.BCcgSlotMachinePrizeOverviewEOMetadata;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.slotmachine.BCcgSlotMachinePuzzleEOMetadata;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.trophy.BCcgTrophyStepEOMetadata;
import com.bcpraha.prj.sdsc.dal.eo.prize.BCcgPrizeDocumentEOMetadata;
import com.bcpraha.prj.sdsc.dal.eo.resource.BCcDocumentEO;
import com.bcpraha.prj.sdsc.dal.eo.resource.BCcImageEO;
import com.bcpraha.prj.sdsc.dal.eo.resource.BCcResourceDataEO;
import com.bcpraha.prj.sdsc.dal.eo.resource.BCcResponsiveImageEO;
import com.bcpraha.prj.sdsc.dal.eo.resource.BCcSystemImageEO;
import com.bcpraha.prj.sdsc.dal.eo.resource.BCcgDocumentEOMetadata;
import com.bcpraha.prj.sdsc.dal.eo.resource.BCcgImageEOMetadata;
import com.bcpraha.prj.sdsc.dal.eo.resource.BCcgSystemImageEOMetadata;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.EntityPath;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcResourceDAO}
 * </p>
 * <p>
 * Description: Resource DAO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 25/11/2020 14:48
 */
@Repository
public class BCcResourceDAO extends BCcCommonDAO implements BCiResourceDAO {

	private static final List<BCcDocumentReferenceHolder<?>> DOCUMENT_REFERENCE_HOLDER_LIST = List.of(
			new BCcDocumentReferenceHolder<>(
					BCcgPrizeDocumentEOMetadata.prizeDocument,
					e -> e.prizeDocumentId,
					e -> e.document));

	private static final List<BCcImageReferenceHolder<?>> IMAGE_REFERENCE_HOLDER_LIST = List.of(
			new BCcImageReferenceHolder<>(
					BCcgMemberEOMetadata.member,
					e -> e.memberId,
					e -> e.image),
			new BCcImageReferenceHolder<>(
					BCcgMemberImageEOMetadata.memberImage,
					e -> e.memberImageId,
					e -> e.image),
			new BCcImageReferenceHolder<>(
					BCcgMemberActivityEOMetadata.memberActivity,
					e -> e.activityId,
					e -> e.image),
			new BCcImageReferenceHolder<>(
					BCcgSystemImageEOMetadata.systemImage,
					e -> e.systemImageId,
					e -> e.image),
			new BCcImageReferenceHolder<>(
					BCcgHighlightEOMetadata.highlight,
					e -> e.highlightId,
					e -> e.image),
			new BCcImageReferenceHolder<>(
					BCcgTrophyStepEOMetadata.trophyStep,
					e -> e.trophyStepId,
					e -> e.trophyImage),
			new BCcImageReferenceHolder<>(
					BCcgLotteryPrizeCategoryEOMetadata.lotteryPrizeCategory,
					e -> e.lotteryPrizeCategoryId,
					e -> e.prizeCategoryImage),
			new BCcImageReferenceHolder<>(
					BCcgLotteryPrizeCategoryEOMetadata.lotteryPrizeCategory,
					e -> e.lotteryPrizeCategoryId,
					e -> e.wonPrizeCategoryImage),
			new BCcImageReferenceHolder<>(
					BCcgLotteryPrizeEOMetadata.lotteryPrize,
					e -> e.lotteryPrizeId,
					e -> e.prizeImage),
			new BCcImageReferenceHolder<>(
					BCcgLotteryPrizeEOMetadata.lotteryPrize,
					e -> e.lotteryPrizeId,
					e -> e.wonPrizeImage),
			new BCcImageReferenceHolder<>(
					BCcgSlotMachineBoxEOMetadata.slotMachineBox,
					e -> e.slotMachineBoxId,
					e -> e.backgroundImage),
			new BCcImageReferenceHolder<>(
					BCcgSlotMachineBoxEOMetadata.slotMachineBox,
					e -> e.slotMachineBoxId,
					e -> e.leverImage),
			new BCcImageReferenceHolder<>(
					BCcgSlotMachineBoxEOMetadata.slotMachineBox,
					e -> e.slotMachineBoxId,
					e -> e.leverAnimation),
			new BCcImageReferenceHolder<>(
					BCcgSlotMachineButtonEOMetadata.slotMachineButton,
					e -> e.slotMachineButtonId,
					e -> e.enabledButtonImage),
			new BCcImageReferenceHolder<>(
					BCcgSlotMachineButtonEOMetadata.slotMachineButton,
					e -> e.slotMachineButtonId,
					e -> e.disabledButtonImage),
			new BCcImageReferenceHolder<>(
					BCcgSlotMachineButtonEOMetadata.slotMachineButton,
					e -> e.slotMachineButtonId,
					e -> e.pressedButtonImage),
			new BCcImageReferenceHolder<>(
					BCcgSlotMachineImageEOMetadata.slotMachineImage,
					e -> e.slotMachineImageId,
					e -> e.image),
			new BCcImageReferenceHolder<>(
					BCcgSlotMachineInfoEOMetadata.slotMachineInfo,
					e -> e.slotMachineInfoId,
					e -> e.winningSlotMachineImage),
			new BCcImageReferenceHolder<>(
					BCcgSlotMachineOverviewEOMetadata.slotMachineOverview,
					e -> e.slotMachineOverviewId,
					e -> e.backgroundImage),
			new BCcImageReferenceHolder<>(
					BCcgSlotMachinePanelEOMetadata.slotMachinePanel,
					e -> e.slotMachinePanelId,
					e -> e.backgroundImage),
			new BCcImageReferenceHolder<>(
					BCcgSlotMachinePrizeOverviewEOMetadata.slotMachinePrizeOverview,
					e -> e.slotMachinePrizeOverviewId,
					e -> e.backgroundImage),
			new BCcImageReferenceHolder<>(
					BCcgSlotMachinePuzzleEOMetadata.slotMachinePuzzle,
					e -> e.slotMachinePuzzleId,
					e -> e.activeImage),
			new BCcImageReferenceHolder<>(
					BCcgSlotMachinePuzzleEOMetadata.slotMachinePuzzle,
					e -> e.slotMachinePuzzleId,
					e -> e.defaultImage),
			new BCcImageReferenceHolder<>(
					BCcgGalleryEOMetadata.gallery,
					e -> e.galleryId,
					e -> e.thumbnailImage),
			new BCcImageReferenceHolder<>(
					BCcgGalleryMediaEOMetadata.galleryMedia,
					e -> e.galleryMediaId,
					e -> e.image),
			new BCcImageReferenceHolder<>(
					BCcgGalleryMediaEOMetadata.galleryMedia,
					e -> e.galleryMediaId,
					e -> e.thumbnailImage),
			new BCcImageReferenceHolder<>(
					BCcgArticleImageEOMetadata.articleImage,
					e -> e.articleImageId,
					e -> e.image)
	);

	@Override
	public BCcDocumentEO getDocument(BCcDataId aDocumentId) {
		BCcDocumentEO documentEO = resolveData(BCcDocumentEO.class, aDocumentId, LockMode.NONE);
		return documentEO;
	}

	@Override
	public BCcDocumentEO insertDocument(BCcDocumentEO aDocumentEO) {
		BCcDocumentEO documentEO = insertData(aDocumentEO, true);
		return documentEO;
	}

	@Override
	public void deleteDocument(BCcDocumentEO aDocumentEO) {
		BCcResourceDataEO resourceDataEO = aDocumentEO.getResourceData();

		deleteData(aDocumentEO);
		deleteData(resourceDataEO);
	}

	@Override
	public List<BCcDocumentEO> getDocumentList(
			Date aCreateStartDate,
			Date aCreateEndDate,
			Boolean aIsTemporal,
			Boolean aUnusedDocuments) {

		BCcgDocumentEOMetadata documentMetadata = BCcgDocumentEOMetadata.document;
		HibernateQuery<BCcDocumentEO> query = createDetachedQueryFrom(documentMetadata);

		if (aCreateStartDate != null) {
			query.where(documentMetadata.createDate.goe(aCreateStartDate));
		}
		if (aCreateEndDate != null) {
			query.where(documentMetadata.createDate.loe(aCreateEndDate));
		}
		if (aIsTemporal != null) {
			query.where(documentMetadata.temporal.eq(aIsTemporal));
		}
		if (aUnusedDocuments != null) {

			List<HibernateQuery<BCcDataId>> expressionList = DOCUMENT_REFERENCE_HOLDER_LIST.stream()
					.map(e -> createDocumentSubQuery(documentMetadata, e))
					.collect(Collectors.toList());

			if (aUnusedDocuments) {
				expressionList.forEach(e -> query.where(e.notExists()));
			}
			else {
				BooleanBuilder booleanBuilder = new BooleanBuilder();
				expressionList.forEach(e -> booleanBuilder.or(e.exists()));

				query.where(booleanBuilder.getValue());
			}
		}

		List<BCcDocumentEO> documentList = findAll(query);
		return documentList;
	}

	private HibernateQuery<BCcDataId> createDocumentSubQuery(
			BCcgDocumentEOMetadata aDocumentMetadata,
			BCcDocumentReferenceHolder<?> aDocumentReferenceHolder) {

		HibernateQuery<BCcDataId> query = createDetachedQuery()
				.from(aDocumentReferenceHolder.getDocumentRelatedEntity())
				.select(aDocumentReferenceHolder.getEntityIdMetadata());
		query.where(aDocumentReferenceHolder.getDocumentMetadata().documentId.eq(aDocumentMetadata.documentId));

		return query;
	}

	@Override
	public BCcImageEO getImage(BCcDataId aImageId) {
		BCcImageEO imageEO = resolveData(BCcImageEO.class, aImageId, LockMode.NONE);
		return imageEO;
	}

	@Override
	public BCcImageEO findImage(BCcDataId aImageId) {
		BCcgImageEOMetadata metadata = BCcgImageEOMetadata.image;
		HibernateQuery<BCcImageEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.imageId.eq(aImageId));

		BCcImageEO imageEO = findUniqueByQuery(query, false);
		return imageEO;
	}

	@Override
	public BCcImageEO insertImage(BCcImageEO aImageEO) {
		BCcImageEO imageEO = insertData(aImageEO, true);
		return imageEO;
	}

	@Override
	public void deleteImage(BCcImageEO aImageEO) {
		deleteData(aImageEO);
	}

	@Override
	public BCcResponsiveImageEO insertResponsiveImage(BCcResponsiveImageEO aResponsiveImageEO) {

		BCcResponsiveImageEO responsiveImageEO = insertData(aResponsiveImageEO, true);

		BCcImageEO imageEO = responsiveImageEO.getImage();
		imageEO.getResponsiveImageCollection().add(responsiveImageEO);

		return responsiveImageEO;
	}

	@Override
	public List<BCcImageEO> getImageList(Date aCreateStartDate, Date aCreateEndDate, Boolean aIsTemporal, Boolean aUnusedImages) {
		BCcgImageEOMetadata imageMetadata = BCcgImageEOMetadata.image;
		HibernateQuery<BCcImageEO> query = createDetachedQueryFrom(imageMetadata);

		if (aCreateStartDate != null) {
			query.where(imageMetadata.createDate.goe(aCreateStartDate));
		}
		if (aCreateEndDate != null) {
			query.where(imageMetadata.createDate.loe(aCreateEndDate));
		}
		if (aIsTemporal != null) {
			query.where(imageMetadata.temporal.eq(aIsTemporal));
		}
		if (aUnusedImages != null) {

			List<HibernateQuery<BCcDataId>> expressionList = IMAGE_REFERENCE_HOLDER_LIST.stream()
					.map(e -> createImageSubQuery(imageMetadata, e))
					.collect(Collectors.toList());

			if (aUnusedImages) {
				expressionList.forEach(e -> query.where(e.notExists()));
			}
			else {
				BooleanBuilder booleanBuilder = new BooleanBuilder();
				expressionList.forEach(e -> booleanBuilder.or(e.exists()));

				query.where(booleanBuilder.getValue());
			}
		}

		List<BCcImageEO> imageList = findAll(query);
		return imageList;
	}

	private HibernateQuery<BCcDataId> createImageSubQuery(
			BCcgImageEOMetadata aImageMetadata,
			BCcImageReferenceHolder<?> aImageReferenceHolder) {

		HibernateQuery<BCcDataId> query = createDetachedQuery()
				.from(aImageReferenceHolder.getImageRelatedEntity())
				.select(aImageReferenceHolder.getEntityIdMetadata());
		query.where(aImageReferenceHolder.getImageMetadata().imageId.eq(aImageMetadata.imageId));

		return query;
	}

	@Override
	public List<BCcSystemImageEO> getSystemImageList(BCnSystemImageType... aSystemImageTypes) {
		BCcgSystemImageEOMetadata metadata = BCcgSystemImageEOMetadata.systemImage;
		HibernateQuery<BCcSystemImageEO> query = createDetachedQueryFrom(metadata);

		if (aSystemImageTypes != null) {
			query.where(BCsQueryPredicateUtils.createInPredicate(metadata.systemImageType, aSystemImageTypes, true));
		}

		List<BCcSystemImageEO> recordList = findAll(query);
		return recordList;
	}

	@Override
	public BCcSystemImageEO findSystemImage(BCnSystemImageType aSystemImageType) {
		BCcgSystemImageEOMetadata metadata = BCcgSystemImageEOMetadata.systemImage;
		HibernateQuery<BCcSystemImageEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.systemImageType.eq(aSystemImageType));

		BCcSystemImageEO systemImageEO = findUniqueByQuery(query, false);
		return systemImageEO;
	}

	private static final class BCcDocumentReferenceHolder<T extends EntityPath<?>> {

		private final T documentRelatedEntity;
		private final Function<T, BCcgDataIdMetadata> entityIdResolver;
		private final Function<T, BCcgDocumentEOMetadata> documentReferenceResolver;

		private BCcDocumentReferenceHolder(
				T aDocumentRelatedEntity,
				Function<T, BCcgDataIdMetadata> aEntityIdResolver,
				Function<T, BCcgDocumentEOMetadata> aDocumentReferenceResolver) {
			documentRelatedEntity = aDocumentRelatedEntity;
			entityIdResolver = aEntityIdResolver;
			documentReferenceResolver = aDocumentReferenceResolver;
		}

		public T getDocumentRelatedEntity() {
			return documentRelatedEntity;
		}

		public BCcgDataIdMetadata getEntityIdMetadata() {
			return entityIdResolver.apply(documentRelatedEntity);
		}

		public BCcgDocumentEOMetadata getDocumentMetadata() {
			return documentReferenceResolver.apply(documentRelatedEntity);
		}
	}

	private static final class BCcImageReferenceHolder<T extends EntityPath<?>> {

		private final T imageRelatedEntity;
		private final Function<T, BCcgDataIdMetadata> entityIdResolver;
		private final Function<T, BCcgImageEOMetadata> imageReferenceResolver;

		private BCcImageReferenceHolder(
				T aImageRelatedEntity,
				Function<T, BCcgDataIdMetadata> aEntityIdResolver,
				Function<T, BCcgImageEOMetadata> aImageReferenceResolver) {
			imageRelatedEntity = aImageRelatedEntity;
			entityIdResolver = aEntityIdResolver;
			imageReferenceResolver = aImageReferenceResolver;
		}

		public T getImageRelatedEntity() {
			return imageRelatedEntity;
		}

		public BCcgDataIdMetadata getEntityIdMetadata() {
			return entityIdResolver.apply(imageRelatedEntity);
		}

		public BCcgImageEOMetadata getImageMetadata() {
			return imageReferenceResolver.apply(imageRelatedEntity);
		}
	}
}
