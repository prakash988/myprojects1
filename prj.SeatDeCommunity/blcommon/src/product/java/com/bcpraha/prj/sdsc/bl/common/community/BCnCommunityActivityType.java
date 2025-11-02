package com.bcpraha.prj.sdsc.bl.common.community;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.prj.sdsc.bl.common.BCsCommonUtils;

/**
 * <p>
 * Title: {@link BCnCommunityActivityType}
 * </p>
 * <p>
 * Description: The community activity type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 2672 $
 * @date 21.10.2016 15:36:06
 */
@PlEnum(generateConstants = true)
public enum BCnCommunityActivityType implements BCiPersistentItem<String> {

	NEW_MEMBER("M"/*NM*/, "New member", BCnCommunityActivityGroupType.MEMBER),
	MEMBER_DATA_UPDATE("D"/*MDU*/, "Update of the member data", BCnCommunityActivityGroupType.MEMBER),
	MEMBER_IMAGE_UPDATE("I"/* MIU */, "Update of the member's image", BCnCommunityActivityGroupType.MEMBER_IMAGE),
	NEW_FORUM_TOPIC_ARTICLE("A"/*NFTA*/, "New forum topic article", BCnCommunityActivityGroupType.FORUM_TOPIC_ARTICLE),
	NEW_FORUM_TOPIC_RESPONSE("R"/*NFTR*/, "New forum topic response", BCnCommunityActivityGroupType.FORUM_TOPIC_ARTICLE),
	NEW_GALLERY("N", /*NG*/ "New gallery media", BCnCommunityActivityGroupType.GALLERY),
	NEW_GALLERY_MEDIA("G"/*NGM*/, "New gallery media", BCnCommunityActivityGroupType.GALLERY_MEDIA),
	NEW_GALLERY_MEDIA_ARTICLE("C"/*NGMA*/, "New gallery media", BCnCommunityActivityGroupType.GALLERY_MEDIA_ARTICLE);

	private final String itemCode;
	private final String text;
	private final BCnCommunityActivityGroupType activityGroupType;

	BCnCommunityActivityType(String aItemCode, String aText, BCnCommunityActivityGroupType aActivityGroupType) {
		itemCode = aItemCode;
		text = aText;
		activityGroupType = aActivityGroupType;
	}

	@Override
	public String getItemCode() {
		return itemCode;
	}

	@Override
	public String getName() {
		return name();
	}

	@Override
	public String getText() {
		return text;
	}

	/**
	 * @return the activity group type
	 */
	public BCnCommunityActivityGroupType getActivityGroupType() {
		return activityGroupType;
	}

	/**
	 * Finds item according to the code
	 *
	 * @param aItemCode Internal code
	 * @return the item or <code>null</code>
	 */
	public static BCnCommunityActivityType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnCommunityActivityType.values(), aItemCode);
	}

}
