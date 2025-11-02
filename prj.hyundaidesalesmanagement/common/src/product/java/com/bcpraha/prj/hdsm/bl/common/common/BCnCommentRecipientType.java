package com.bcpraha.prj.hdsm.bl.common.common;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.common.resmng.i18n.BCsResourceManagementUtils;

/**
 * <p>
 * Title: {@link BCnCommentRecipientType}
 * </p>
 * <p>
 * Description: Type of recipient list ("Bemerkung für Empfaenger"/"Bemerkung nur fuer mich")
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author nishanth.valappil
 * @date 06-06-2023 12:20
 */
@PlEnum(generateConstants = true)
public enum BCnCommentRecipientType implements BCiLocalizedEnumItem {
	BEMERKUNG_FUER_EMPFAENGER(
			"Bemerkung fuer Empfaenger",
			BCsResourceManagementUtils.createDummyResourceKey("$$Bemerkung fuer Empfaenger##")),
	BEMERKUNG_NUR_FUER_MICH(
			"Bemerkung nur fuer mich",
			BCsResourceManagementUtils.createDummyResourceKey("$$Bemerkung nur fuer mich##"));

	private final String text;
	private final BCiResourceKey localizationKey;

	BCnCommentRecipientType(final String aText, final BCiResourceKey aLocalizationKey) {
		this.text = aText;
		this.localizationKey = aLocalizationKey;
	}

	@Override
	public String getText() {
		return text;
	}

	@Override
	public BCiResourceKey getLocalizationKey() {
		return localizationKey;
	}

	@Override
	public String getName() {
		return name();
	}
}
