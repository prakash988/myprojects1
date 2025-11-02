package com.bcpraha.prj.sdbp.bl.common.planning.monetary;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.sdbp.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdbp.bl.common.i18n.BCrgSDBPBundle;

/**
 * <p>
 * Title: {@link BCnPromoteActionApprovalState}
 * </p>
 * <p>
 * Description: The promote action type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 675 $
 * @date 25.7.2019 13:54:06
 */
@PlEnum(generateConstants = true)
public enum BCnPromoteActionApprovalState implements BCiPersistentItem<String>, BCiLocalizedEnumItem {

	PENDING(
			"P",
			"Pending",
			BCrgSDBPBundle.PLANNING_MONETARY_ENUM_PROMOTEACTIONAPPROVALSTATE_PENDING),
	APPROVED(
			"A",
			"Approved",
			BCrgSDBPBundle.PLANNING_MONETARY_ENUM_PROMOTEACTIONAPPROVALSTATE_APPROVED),
	NOT_APPROVED(
			"N",
			"Not approved",
			BCrgSDBPBundle.PLANNING_MONETARY_ENUM_PROMOTEACTIONAPPROVALSTATE_NOT_APPRO);

	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;

	BCnPromoteActionApprovalState(
			String aItemCode,
			String aText,
			BCiResourceKey aLocalizationKey) {
		itemCode = aItemCode;
		text = aText;
		localizationKey = aLocalizationKey;
	}

	@Override
	public String getName() {
		return name();
	}

	@Override
	public String getText() {
		return text;
	}

	@Override
	public String getItemCode() {
		return itemCode;
	}

	@Override
	public BCiResourceKey getLocalizationKey() {
		return localizationKey;
	}

	/**
	 * Finds item according to the code
	 *
	 * @param aItemCode Internal code
	 * @return type by item code
	 */
	public static BCnPromoteActionApprovalState findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnPromoteActionApprovalState.values(), aItemCode);
	}

}
