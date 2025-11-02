package com.bcpraha.prj.psafs.bl.common.extsys;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;

/**
 * <p>
 * Title: {@link BCnExternalSystemDataExportType}
 * </p>
 * <p>
 * Description: External system data export type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 365 $
 * @date 26.3.2014 16:06:06
 */

@PlEnum(generateConstants = true)
public enum BCnExternalSystemDataExportType implements BCiPersistentItem<String>, BCiLocalizedEnumItem {

	/* @formatter:off */
	ESSOR_CAR_BONUS_APPLICATION("ECBA", "Essor - car bonus application", BCrgPSAFSBundle.EXSYS_ENUM_EXTERNALSYSTEMDATAEXPORTTYPE_ECBA),
	ESSOR_ADVERTISING_SUBSIDY_INITIAL_PAYMENT(
			"EAS",
			"Essor - advertising subsidy initial payment",
			BCrgPSAFSBundle.EXSYS_ENUM_EXTERNALSYSTEMDATAEXPORTTYPE_EAS),
	ESSOR_ADVERTISING_SUBSIDY_ADDITIONAL_PAYMENT(
			"EASAP",
			"Essor - advertising subsidy additional payment",
			BCrgPSAFSBundle.EXSYS_ENUM_EXTERNALSYSTEMDATAEXPORTTYPE_EASAP),
	ESSOR_SPECIAL_BONUS("ESB", "Essor - special bonus", BCrgPSAFSBundle.EXSYS_ENUM_EXTERNALSYSTEMDATAEXPORTTYPE_ESB),
	PROFLEETS("PF", "Profleets", BCrgPSAFSBundle.EXSYS_ENUM_EXTERNALSYSTEMDATAEXPORTTYPE_PF),
	RECLID("RE", "Reclid", BCrgPSAFSBundle.EXSYS_ENUM_EXTERNALSYSTEMDATAEXPORTTYPE_RECLID),
	IFDB("IFDB", "Ifdb", BCrgPSAFSBundle.EXSYS_ENUM_EXTERNALSYSTEMDATAEXPORTTYPE_IFDB),
	SDH("SDH", "Sdh", BCrgPSAFSBundle.EXSYS_ENUM_EXTERNALSYSTEMDATAEXPORTTYPE_SDH),
	BO_DISTRI("BD", "Bo Distri", BCrgPSAFSBundle.EXSYS_ENUM_EXTERNALSYSTEMDATAEXPORTTYPE_BO_DISTRI),
	FINANCIAL_TEAM("FT", "Financial Team", BCrgPSAFSBundle.EXSYS_ENUM_EXTERNALSYSTEMDATAEXPORTTYPE_FT),
	FINANCIAL_APPROVAL("FA", "Financial approval - datalake", BCrgPSAFSBundle.EXSYS_ENUM_EXTERNALSYSTEMDATAEXPORTTYPE_FA),
	DIALOG("DIALOG", "Dialog", BCrgPSAFSBundle.EXSYS_ENUM_EXTERNALSYSTEMDATAEXPORTTYPE_DIALOG);

	/* @formatter:on */

	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;

	BCnExternalSystemDataExportType(String aItemCode, String aText, BCiResourceKey aLocalizationKey) {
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
	public static BCnExternalSystemDataExportType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnExternalSystemDataExportType.values(), aItemCode);
	}

}