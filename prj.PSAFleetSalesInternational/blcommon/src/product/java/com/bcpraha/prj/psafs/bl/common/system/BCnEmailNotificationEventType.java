package com.bcpraha.prj.psafs.bl.common.system;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;

/**
 * <p>
 * Title: {@link BCnEmailNotificationEventType}
 * </p>
 * <p>
 * Description: Email notification event type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 07.06.2023 15:41
 */
@PlEnum(generateConstants = true)
public enum BCnEmailNotificationEventType implements BCiPersistentItem<String>, BCiLocalizedEnumItem {

	CUSTOMER_PAYMENT_TERM_APPROVAL_CREATION(
			"CPTACR",
			"CustomerPaymentTermApprovalCreation",
			BCrgPSAFSBundle.SYSTEM_ENUM_EMAILNOTIFICATIONEVENTTYPE_CUSTOMERPAYMENTTERMA,
			BCnEmailNotificationEventGroupType.CUSTOMER_PAYMENT_TERM),
	CUSTOMER_PAYMENT_TERM_APPROVAL_CANCELLATION(
			"CPTACA",
			"CustomerPaymentTermApprovalCancellation",
			BCrgPSAFSBundle.SYSTEM_ENUM_EMAILNOTIFICATIONEVENTTYPE_CUSTOMERPAYMENTTERMA1,
			BCnEmailNotificationEventGroupType.CUSTOMER_PAYMENT_TERM),
	CUSTOMER_PAYMENT_TERM_EXPIRATION(
			"CPTC",
			"CustomerPaymentTermCancellation",
			BCrgPSAFSBundle.SYSTEM_ENUM_EMAILNOTIFICATIONEVENTTYPE_CUSTOMERPAYMENTTERMC,
			BCnEmailNotificationEventGroupType.CUSTOMER_PAYMENT_TERM),
	CUSTOMER_PAYMENT_TERM_INVALID_VAT(
			"CPTIV",
			"CustomerPaymentTermInvalidVat",
			BCrgPSAFSBundle.SYSTEM_ENUM_EMAILNOTIFICATIONEVENTTYPE_CUSTOMERPAYMENTTERMI,
			BCnEmailNotificationEventGroupType.CUSTOMER_PAYMENT_TERM);

	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;
	private final BCnEmailNotificationEventGroupType eventGroupType;

	BCnEmailNotificationEventType(
			String aItemCode,
			String aText,
			BCiResourceKey aLocalizationKey,
			BCnEmailNotificationEventGroupType aEventGroupType) {
		itemCode = aItemCode;
		text = aText;
		localizationKey = aLocalizationKey;
		eventGroupType = aEventGroupType;
	}

	@Override
	public String getItemCode() {
		return itemCode;
	}

	@Override
	public BCiResourceKey getLocalizationKey() {
		return localizationKey;
	}

	@Override
	public String getText() {
		return text;
	}

	@Override
	public String getName() {
		return name();
	}

	/**
	 * @return event group type
	 */
	public BCnEmailNotificationEventGroupType getEventGroupType() {
		return eventGroupType;
	}

	/**
	 * Finds item according to the code
	 *
	 * @param aItemCode Internal code
	 * @return type by item code
	 */
	public static BCnEmailNotificationEventType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnEmailNotificationEventType.values(), aItemCode);
	}
}