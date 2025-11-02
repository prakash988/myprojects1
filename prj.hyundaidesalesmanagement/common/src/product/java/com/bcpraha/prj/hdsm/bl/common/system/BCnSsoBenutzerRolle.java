package com.bcpraha.prj.hdsm.bl.common.system;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.prj.hdsm.bl.common.BCsCommonUtils;

/**
 * <p>
 * Title: {@link BCnSsoBenutzerRolle}
 * </p>
 * <p>
 * Description: SSO Benutzer Rolle type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Stefan Felber
 * @version $Rev: 3479 $
 * @date 28.01.2019 15:30:00
 */
@PlEnum(generateConstants = true)
public enum BCnSsoBenutzerRolle implements BCiPersistentItem<String> {

	GESCHAEFTSFUEHRUNG(
			2,
			"Geschäftsführung",
			"Geschaeftsfuehrung"
	),
	VERKAUFSMANAGER(
			3,
			"Verkaufsmanager",
			"Verkaufsmanager"
	),
	VERKAUFSLEITER(
			4,
			"Verkaufsleiter",
			"Verkaufsleiter"
	);

	private final Integer itemCode;
	private final String text;
	private final String programCode;


	BCnSsoBenutzerRolle(Integer aItemCode, String aText, String aProgramCode) {
		itemCode = aItemCode;
		text = aText;
		programCode = aProgramCode;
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
		return String.valueOf(itemCode);
	}

	public Long getItemCodeAsLong() {
		return Long.valueOf(itemCode);
	}

	public String getProgramCode() {
		return programCode;
	}

	public String getBezeichnung() {
		return text;
	}

	/**
	 * Finds item according to the code
	 *
	 * @param aItemCode Internal code
	 * @return type by item code
	 */
	public static BCnSsoBenutzerRolle findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnSsoBenutzerRolle.values(), aItemCode);
	}

}
