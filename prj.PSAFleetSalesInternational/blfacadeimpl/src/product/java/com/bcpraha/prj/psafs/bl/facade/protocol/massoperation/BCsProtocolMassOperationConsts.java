package com.bcpraha.prj.psafs.bl.facade.protocol.massoperation;

import java.util.Locale;

/**
 * <p>
 * Title: {@link BCsProtocolMassOperationConsts}
 * </p>
 * <p>
 * Description: Protocol mass operation consts
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 14.06.2023 15:36
 */
public final class BCsProtocolMassOperationConsts {

	public static final String PASSWORD = "Mon amour, mon amour, Tu sais qu'il n'y a que toi, Et que je t'aimerai pour toujours, Oui mon amour, mon amour, Tu sais qu'il n'y a que toi, Et que je t'aimerai pour toujours";

	public static final String HIDDEN_SHEET_NAME = "Settings";
	public static final int HIDDEN_COLUMN_INDEX = 0;
	public static final int HIDDEN_PROTOCOL_BASE_CONDITION_ID_ROW_INDEX = 0;

	public static final int INFORMATION_COLUMN_INDEX = 1;
	public static final int PROTOCOL_BASE_CONDITION_CODE_ROW_INDEX = 3;
	public static final int PROTOCOL_BASE_CONDITION_NAME_ROW_INDEX = PROTOCOL_BASE_CONDITION_CODE_ROW_INDEX + 1;
	public static final int PROTOCOL_TYPE_ROW_INDEX = PROTOCOL_BASE_CONDITION_NAME_ROW_INDEX + 1;
	public static final int MARKET_ROW_INDEX = PROTOCOL_TYPE_ROW_INDEX + 1;
	public static final int MANDANT_ROW_INDEX = MARKET_ROW_INDEX + 1;
	public static final int VALID_SINCE_ROW_INDEX = MANDANT_ROW_INDEX + 1;
	public static final int VALID_UNTIL_ROW_INDEX = VALID_SINCE_ROW_INDEX + 1;
	public static final int PROMO_CODES_ROW_INDEX = VALID_UNTIL_ROW_INDEX + 1;
	public static final int PROTOCOL_LEVEL_SALES_TYPE_ROW_INDEX = PROMO_CODES_ROW_INDEX + 1;
	public static final int DATE_ROW_INDEX = PROTOCOL_LEVEL_SALES_TYPE_ROW_INDEX + 1;

	public static final int OPTIONS_COLUMN_INDEX = 8;
	public static final int PROTOCOL_STATE_ROW_INDEX = 6;
	public static final int DEALER_VISIBILITY_ROW_INDEX = PROTOCOL_STATE_ROW_INDEX + 1;

	public static final int LAST_ROW = DATE_ROW_INDEX;

	public static final int DATA_ROW = 16;

	public static final int CUSTOMER_NATIONAL_IDENT_COLUMN_INDEX = 0;
	public static final int CUSTOMER_NAME_COLUMN_INDEX = CUSTOMER_NATIONAL_IDENT_COLUMN_INDEX + 1;
	public static final int PROMO_CODES_COLUMN_INDEX = CUSTOMER_NAME_COLUMN_INDEX + 1;
	public static final int TCO_CODE_COLUMN_INDEX = PROMO_CODES_COLUMN_INDEX + 1;
	public static final int CASH_CCB_CODE_COLUMN_INDEX = TCO_CODE_COLUMN_INDEX + 1;
	public static final int LEASER_CCB_CODE_COLUMN_INDEX = CASH_CCB_CODE_COLUMN_INDEX + 1;
	public static final int ASSIGNMENT_AREA_NAME_COLUMN_INDEX = LEASER_CCB_CODE_COLUMN_INDEX + 1;
	public static final int PROTOCOL_VALID_SINCE_COLUMN_INDEX = ASSIGNMENT_AREA_NAME_COLUMN_INDEX + 1;
	public static final int PROTOCOL_VALID_UNTIL_COLUMN_INDEX = PROTOCOL_VALID_SINCE_COLUMN_INDEX + 1;
	public static final int PROTOCOL_STATE_COLUMN_INDEX = PROTOCOL_VALID_UNTIL_COLUMN_INDEX + 1;
	public static final int DEALER_ACCESS_TYPE_COLUMN_INDEX = PROTOCOL_STATE_COLUMN_INDEX + 1;
	public static final int DEALER_RRDI_CODES_COLUMN_INDEX = DEALER_ACCESS_TYPE_COLUMN_INDEX + 1;
	public static final int CUSTOMER_LEASER_NATIONAL_IDS_COLUMN_INDEX = DEALER_RRDI_CODES_COLUMN_INDEX + 1;

	public static final int MAX_ROW_INDEX = 1048575;

	public static final String PROTOCOL_STATE_IN_PROCESS = "In Process";
	public static final String PROTOCOL_STATE_APPROVED = "Approved";

	public static final Locale LOCALE = Locale.ENGLISH;

	private BCsProtocolMassOperationConsts() {
	}
}
