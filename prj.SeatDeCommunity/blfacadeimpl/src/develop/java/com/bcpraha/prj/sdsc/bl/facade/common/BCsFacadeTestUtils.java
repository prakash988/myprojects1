package com.bcpraha.prj.sdsc.bl.facade.common;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.type.BCcEntityDependentDataId;
import com.bcpraha.prj.sdsc.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCsFacadeTestUtils}
 * </p>
 * <p>
 * Description: Facade test utilities
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev:$
 * @date 3.10.2016 17:24:26
 */
public final class BCsFacadeTestUtils {

	/**
	 * Constructs {@link BCsFacadeTestUtils}
	 */
	private BCsFacadeTestUtils() {
		super();
	}

	/**
	 * Creates department identifier
	 *
	 * @param aIdValue Value of the identifier
	 * @return user identifier
	 */
	public static BCcDataId createDepartmentId(Long aIdValue) {
		BCcDataId dataId = new BCcEntityDependentDataId(aIdValue, BCcgMetadata.LSY_DEPARTMENT_ENTITY.DEPARTMENT_ID_ROOT_PRIMARY_KEY);
		return dataId;
	}

	/**
	 * Creates user identifier
	 *
	 * @param aUserIdValue Value of the identifier
	 * @return user identifier
	 */
	public static BCcDataId createUserId(Long aUserIdValue) {
		BCcDataId userId = new BCcEntityDependentDataId(aUserIdValue, BCcgMetadata.DSY_USER_ENTITY.USER_ID_ROOT_PRIMARY_KEY);
		return userId;
	}

	/**
	 * Creates salesman identifier
	 *
	 * @param aSalesmanValue Value of the identifier
	 * @return salesman identifier
	 */
	public static BCcDataId createSalesmanId(Long aSalesmanValue) {
		BCcDataId salesmanId = new BCcEntityDependentDataId(aSalesmanValue, BCcgMetadata.DSY_SALESMAN_ENTITY.SALESMAN_ID_ROOT_PRIMARY_KEY);
		return salesmanId;
	}

	/**
	 * Creates salesman group identifier.
	 *
	 * @param aSalesmanGroupIdValue Value of the identifier.
	 * @return Salesman Group identifier.
	 */
	public static BCcDataId createSalesmanGroupDefinitionId(Long aSalesmanGroupIdValue) {
		BCcDataId salesmanGroupId = new BCcEntityDependentDataId(
				aSalesmanGroupIdValue,
				BCcgMetadata.DSC_SALESMAN_GROUP_DEF_ENTITY.SALESMAN_GROUP_DEF_ID_ROOT_PRIMARY_KEY);
		return salesmanGroupId;
	}

	/**
	 * Creates sale registration identifier.
	 *
	 * @param aSaleRegistrationIdValue Value of the identifier.
	 * @return Sale Registration identifier.
	 */
	public static BCcDataId createSaleRegistrationId(Long aSaleRegistrationIdValue) {
		BCcDataId saleRegistrationId = new BCcEntityDependentDataId(
				aSaleRegistrationIdValue,
				BCcgMetadata.DSC_SALE_REGISTRATION_ENTITY.SALE_REGISTRATION_ID_ROOT_PRIMARY_KEY);
		return saleRegistrationId;
	}

	/**
	 * Creates dealer identifier
	 *
	 * @param aDealerIdValue Value of the identifier
	 * @return Identifier
	 */
	public static BCcDataId createDealerId(Long aDealerIdValue) {
		BCcDataId dealerId = new BCcEntityDependentDataId(
				aDealerIdValue,
				BCcgMetadata.DSY_DEALER_ENTITY.DEALER_ID_ROOT_PRIMARY_KEY);
		return dealerId;
	}

	/**
	 * Creates member identifier
	 *
	 * @param aMemberIdValue Value of the identifier
	 * @return Identifier
	 */
	public static BCcDataId createMemberId(Long aMemberIdValue) {
		BCcDataId memberId = new BCcEntityDependentDataId(
				aMemberIdValue,
				BCcgMetadata.DCM_MEMBER_ENTITY.MEMBER_ID_ROOT_PRIMARY_KEY);
		return memberId;
	}

	/**
	 * Creates article identifier
	 *
	 * @param aArticleIdValue Value of the identifier
	 * @return Identifier
	 */
	public static BCcDataId createArticleId(Long aArticleIdValue) {
		BCcDataId articleId = new BCcEntityDependentDataId(
				aArticleIdValue,
				BCcgMetadata.DCM_ARTICLE_ENTITY.ARTICLE_ID_ROOT_PRIMARY_KEY);
		return articleId;
	}

	/**
	 * Creates forum identifier
	 *
	 * @param aForumIdValue Value of the identifier
	 * @return Identifier
	 */
	public static BCcDataId createForumId(Long aForumIdValue) {
		BCcDataId forumId = new BCcEntityDependentDataId(
				aForumIdValue,
				BCcgMetadata.DCM_FORUM_ENTITY.FORUM_ID_ROOT_PRIMARY_KEY);
		return forumId;
	}

	/**
	 * Creates forum category identifier
	 *
	 * @param aForumCategoryIdValue Value of the identifier
	 * @return Identifier
	 */
	public static BCcDataId createForumCategoryId(Long aForumCategoryIdValue) {
		BCcDataId forumCategoryId = new BCcEntityDependentDataId(
				aForumCategoryIdValue,
				BCcgMetadata.DCM_FORUM_CATEGORY_ENTITY.FORUM_CATEGORY_ID_ROOT_PRIMARY_KEY);
		return forumCategoryId;
	}

	/**
	 * Creates forum topic identifier
	 *
	 * @param aForumTopicIdValue Value of the identifier
	 * @return Identifier
	 */
	public static BCcDataId createForumTopicId(Long aForumTopicIdValue) {
		BCcDataId forumTopicId = new BCcEntityDependentDataId(
				aForumTopicIdValue,
				BCcgMetadata.DCM_FORUM_TOPIC_ENTITY.FORUM_TOPIC_ID_ROOT_PRIMARY_KEY);
		return forumTopicId;
	}

	/**
	 * Creates image identifier
	 *
	 * @param aImageIdValue Value of the identifier
	 * @return Identifier
	 */
	public static BCcDataId createImageId(Long aImageIdValue) {
		BCcDataId imageId = new BCcEntityDependentDataId(
				aImageIdValue,
				BCcgMetadata.DRE_IMAGE_ENTITY.IMAGE_ID_ROOT_PRIMARY_KEY);
		return imageId;
	}

	/**
	 * Creates competition identifier
	 *
	 * @param aCompetitionIdValue Value of the identifier
	 * @return Identifier
	 */
	public static BCcDataId createCompetitionId(Long aCompetitionIdValue) {
		BCcDataId forumTopicId = new BCcEntityDependentDataId(
				aCompetitionIdValue,
				BCcgMetadata.DSC_COMPETITION_ENTITY.COMPETITION_ID_ROOT_PRIMARY_KEY);
		return forumTopicId;
	}

	/**
	 * Creates competition overview identifier
	 *
	 * @param aCompetitionOverviewIdValue value of the identifier
	 * @return identifier
	 */
	public static BCcDataId createCompetitionOverviewId(Long aCompetitionOverviewIdValue) {
		BCcDataId forumTopicId = new BCcEntityDependentDataId(
				aCompetitionOverviewIdValue,
				BCcgMetadata.DSC_COMPETITION_SHORTCUT_ENTITY.COMPETITION_SHORTCUT_ID_ROOT_PRIMARY_KEY);
		return forumTopicId;
	}

	/**
	 * Creates region identifier.
	 *
	 * @param aRegionIdValue Value of the identifier.
	 * @return Identifier.
	 */
	public static BCcDataId createRegionId(Long aRegionIdValue) {

		BCcDataId regionId = new BCcEntityDependentDataId(
				aRegionIdValue,
				BCcgMetadata.DSY_REGION_ENTITY.REGION_ID_ROOT_PRIMARY_KEY);
		return regionId;
	}

	/**
	 * @param aDistrictIdValue Value of the identifier.
	 * @return Identifier.
	 */
	public static BCcDataId createDistrictId(Long aDistrictIdValue) {

		BCcDataId dataId = new BCcEntityDependentDataId(
				aDistrictIdValue,
				BCcgMetadata.DSY_DISTRICT_ENTITY.DISTRICT_ID_ROOT_PRIMARY_KEY);
		return dataId;
	}

	/**
	 * Creates lottery identifier
	 *
	 * @param aIdValue Value of the identifier
	 * @return Identifier
	 */
	public static BCcDataId createLotteryId(Long aIdValue) {
		BCcDataId lotteryId = new BCcEntityDependentDataId(
				aIdValue,
				BCcgMetadata.DSC_LOTTERY_ENTITY.LOTTERY_ID_ROOT_PRIMARY_KEY);
		return lotteryId;
	}

	/**
	 * Creates lottery period identifier
	 *
	 * @param aIdValue Value of the identifier
	 * @return Identifier
	 */
	public static BCcDataId createLotteryPeriodId(Long aIdValue) {
		BCcDataId lotteryPeriodId = new BCcEntityDependentDataId(
				aIdValue,
				BCcgMetadata.DSC_LOTTERY_PERIOD_ENTITY.LOTTERY_PERIOD_ID_ROOT_PRIMARY_KEY);
		return lotteryPeriodId;
	}

	/**
	 * Creates lottery prize category identifier
	 *
	 * @param aIdValue Value of the identifier
	 * @return Identifier
	 */
	public static BCcDataId createLotteryPrizeCategoryId(Long aIdValue) {
		BCcDataId lotteryPrizeCategoryId = new BCcEntityDependentDataId(
				aIdValue,
				BCcgMetadata.DSC_LOTTERY_PRIZE_CATEGORY_ENTITY.LOTTERY_PRIZE_CATEGORY_ID_ROOT_PRIMARY_KEY);
		return lotteryPrizeCategoryId;
	}

	/**
	 * Creates slot machine image identifier
	 *
	 * @param aIdValue Value of the identifier
	 * @return Identifier
	 */
	public static BCcDataId createSlotMachineImageId(Long aIdValue) {
		BCcDataId slotMachineImageId = new BCcEntityDependentDataId(
				aIdValue,
				BCcgMetadata.DSC_SLOT_MACHINE_IMAGE_ENTITY.SLOT_MACHINE_IMAGE_ID_ROOT_PRIMARY_KEY);
		return slotMachineImageId;
	}

	/**
	 * Creates system message identifier
	 *
	 * @param aIdValue Value of the identifier
	 * @return Identifier
	 */
	public static BCcDataId createSystemMessageId(Long aIdValue) {
		BCcDataId systemMessageId = new BCcEntityDependentDataId(
				aIdValue,
				BCcgMetadata.LSY_SYSTEM_MESSAGE_ENTITY.SYSTEM_MESSAGE_ID_ROOT_PRIMARY_KEY);
		return systemMessageId;
	}

	/**
	 * Creates highlight id
	 *
	 * @param aIdValue Value of the identifier
	 * @return Identifier
	 */
	public static BCcDataId createHighlightId(Long aIdValue) {
		BCcDataId highlightId = new BCcEntityDependentDataId(
				aIdValue,
				BCcgMetadata.DCM_COMMUNITY_HIGHLIGHT_ENTITY.COMMUNITY_HIGHLIGHT_ID_ROOT_PRIMARY_KEY);
		return highlightId;
	}

	/**
	 * Creates gallery id
	 *
	 * @param aIdValue Value of the identifier
	 * @return Identifier
	 */
	public static BCcDataId createGalleryId(Long aIdValue) {
		BCcDataId galleryId = new BCcEntityDependentDataId(
				aIdValue,
				BCcgMetadata.DCM_GALLERY_ENTITY.GALLERY_ID_ROOT_PRIMARY_KEY);
		return galleryId;
	}

	/**
	 * Creates gallery media id
	 *
	 * @param aIdValue Value of the identifier
	 * @return Identifier
	 */
	public static BCcDataId createGalleryMediaId(Long aIdValue) {
		BCcDataId galleryId = new BCcEntityDependentDataId(
				aIdValue,
				BCcgMetadata.DCM_GALLERY_MEDIA_ENTITY.GALLERY_MEDIA_ID_ROOT_PRIMARY_KEY);
		return galleryId;
	}

	/**
	 * Creates prize id
	 *
	 * @param aIdValue Value of the identifier
	 * @return Identifier
	 */
	public static BCcDataId createPrizeId(Long aIdValue) {
		BCcDataId prizeId = new BCcEntityDependentDataId(
				aIdValue,
				BCcgMetadata.DSC_PRIZE_ENTITY.PRIZE_ID_ROOT_PRIMARY_KEY);
		return prizeId;
	}

	/**
	 * Creates user account group identifier
	 *
	 * @param aUserAccountIdValue Value of the identifier
	 * @return user account group identifier
	 */
	public static BCcDataId createUserAccountGroupId(Long aUserAccountIdValue) {
		BCcDataId userId = new BCcEntityDependentDataId(
				aUserAccountIdValue,
				BCcgMetadata.DSY_USER_ACCOUNT_GROUP_ENTITY.USER_ACCOUNT_GROUP_ID_ROOT_PRIMARY_KEY);
		return userId;
	}

	/**
	 * @param aMailingListIdValue mailing list id
	 * @return mailing list identifier
	 */
	public static BCcDataId createMailingListId(Long aMailingListIdValue) {
		BCcDataId userId = new BCcEntityDependentDataId(
				aMailingListIdValue,
				BCcgMetadata.DSY_MAILING_LIST_ENTITY.MAILING_LIST_ID_ROOT_PRIMARY_KEY);
		return userId;
	}

	/**
	 * @param aMailingListItemIdValue mailing list item id
	 * @return mailing list item identifier
	 */
	public static BCcDataId createMailingListItemId(Long aMailingListItemIdValue) {
		BCcDataId userId = new BCcEntityDependentDataId(
				aMailingListItemIdValue,
				BCcgMetadata.DSY_MAILING_LIST_ITEM_ENTITY.MAILING_LIST_ITEM_ID_ROOT_PRIMARY_KEY);
		return userId;
	}

	/**
	 * Creates agreement identifier
	 *
	 * @param aAgreementIdValue Value of the identifier
	 * @return Identifier
	 */
	public static BCcDataId createAgreementId(Long aAgreementIdValue) {
		BCcDataId articleId = new BCcEntityDependentDataId(
				aAgreementIdValue,
				BCcgMetadata.LSC_AGREEMENT_ENTITY.AGREEMENT_ID_ROOT_PRIMARY_KEY);
		return articleId;
	}

}
