package com.bcpraha.prj.psafs.bl.facade.protocol.accounting;

import java.util.Arrays;
import java.util.List;

/**
 * <p>
 * Title: {@link BCsProtocolAccountingDefinitionImportConsts}
 * </p>
 * <p>
 * Description: customer subsidiary consts
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 2/9/2022 2:40 PM
 */
public final class BCsProtocolAccountingDefinitionImportConsts {

	public static final int REPORT_TITLE_ROW_INDEX = 0;

	public static final int REPORT_INFO_LABEL_COLUMN_INDEX = 0;

	public static final int REPORT_INFO_VALUE_COLUMN_INDEX = 1;

	public static final int MARKET_NAME_ROW_INDEX = 2;
	public static final int IMPORT_DATE_ROW_INDEX = 3;

	public static final int USER_IDENT_ROW_INDEX = 3;
	public static final int USER_NAME_ROW_INDEX = 4;

	public static final int HEAD_ROW_INDEX = 7;
	public static final int MANDANT_COLUMN_INDEX = 0;
	public static final int PROMO_CODE_COLUMN_INDEX = 1;
	public static final int SUB_SUB_CHANNEL_NAME_COLUMN_INDEX = 2;
	public static final int OPE_CODE_COLUMN_INDEX = 3;
	public static final int EOTP_CODE_COLUMN_INDEX = 4;
	public static final int VALID_SINCE_COLUMN_INDEX = 5;
	public static final int VALID_UNTIL_COLUMN_INDEX = 6;

	public static final int TEMPLATE_LAST_COLUMN_INDEX = VALID_UNTIL_COLUMN_INDEX;

	public static final int REPORT_INFO_HIDDEN_VALUE_COLUMN_INDEX = 20;

	public static final int PROMO_CODE_ID_COLUMN_INDEX = 20;
	public static final int SUB_SUB_CHANNEL_ID_COLUMN_INDEX = 21;

	public static final int PROTOCOL_ACCOUNTING_DEFINITION_ID_COLUMN_INDEX = 22;

	public static final int FIRST_HIDDEN_COLUMN_INDEX = REPORT_INFO_HIDDEN_VALUE_COLUMN_INDEX;

	public static final int LAST_HIDDEN_COLUMN_INDEX = PROTOCOL_ACCOUNTING_DEFINITION_ID_COLUMN_INDEX;

	public static final List<Integer> COLUMN_WIDTH_LIST = Arrays.asList(
			5600, //MANDANT_COLUMN_INDEX
			3700, //PROMO_CODE_COLUMN_INDEX
			3700, //SUB_SUB_CHANNEL_NAME_COLUMN_INDEX
			3700, //OPE_CODE_COLUMN_INDEX
			12000, //EOTP_CODE_COLUMN_INDEX
			4000, //VALID_SINCE_COLUMN
			4000); //VALID_UNTIL_COLUMN

	public static final List<String> HEAD_NAME_LIST = Arrays.asList(
			"Brand",
			"Promo Code",
			"SSC",
			"Code OPE",
			"EOTP",
			"Start Date",
			"End Date");
}
