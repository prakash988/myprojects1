package com.bcpraha.prj.psafs.bl.facade.protocol.authorization;

import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;

/**
 * <p>
 * Title: {@link BCsProtocolAuthorizationConsts}
 * </p>
 * <p>
 * Description: protocol authorization consts
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 10/20/2021 4:33 PM
 */
public final class BCsProtocolAuthorizationConsts {

	public static final int HIDDEN_COLUMN_INDEX = 0;
	public static final int MARKET_CODE_ROW_INDEX = 0;
	public static final int MANDANT_ROW_INDEX = MARKET_CODE_ROW_INDEX + 1;
	public static final int PROTOCOL_AUTHORIZATION_LEVEL_ROW_INDEX = MANDANT_ROW_INDEX + 1;
	public static final int PROTOCOL_BEHAVIOR_ROW_INDEX = PROTOCOL_AUTHORIZATION_LEVEL_ROW_INDEX + 1;
	public static final int RESTRICTION_TYPE_1_ROW_INDEX = PROTOCOL_BEHAVIOR_ROW_INDEX + 1;
	public static final int RESTRICTION_TYPE_2_ROW_INDEX = RESTRICTION_TYPE_1_ROW_INDEX + 1;
	public static final int PROMO_CODE_ROW_INDEX = RESTRICTION_TYPE_2_ROW_INDEX + 1;
	public static final int CAR_MODEL_ROW_INDEX = PROMO_CODE_ROW_INDEX + 1;
	//------------------------------------------------------------------------
	public static final int LAST_HIDDEN_ROW_INDEX = CAR_MODEL_ROW_INDEX;

	public static final int PROMO_CODE_COLUMN_INDEX = HIDDEN_COLUMN_INDEX + 1;
	public static final int CAR_MODEL_COLUMN_INDEX = PROMO_CODE_COLUMN_INDEX + 1;
	public static final int CAR_MODEL_IDENTIFICATION_COLUMN_INDEX = CAR_MODEL_COLUMN_INDEX + 1;

	public static final int ROW_OFFSET = 9;
	public static final int FIRST_HEADER_ROW = ROW_OFFSET - 2;
	public static final int SECOND_HEADER_ROW = ROW_OFFSET - 1;
	public static final int COLUMN_OFFSET = 26;

	public static final int INFORMATION_TABLE_ROW_OFFSET = 1;
	public static final int INFORMATION_TABLE_COLUMN_SPAN = 3;
	public static final int INFORMATION_TABLE_COLUMN_OFFSET = COLUMN_OFFSET - (2 * INFORMATION_TABLE_COLUMN_SPAN) - 1;
	public static final int DEFAULT_COLUMN_SPAN = 2;
	public static final int MAXIMAL_COLUMN_SPAN = 14;

	public static final int COLUMN_WIDTH = 6;

	public static final BCiResourceKey TOTAL = BCrgPSAFSBundle.FACADE_AUTHORIZATION_TEMPLATE_LABEL_TOTAL;

	public static final BCiResourceKey PROMO_CODES = BCrgPSAFSBundle.FACADE_AUTHORIZATION_TEMPLATE_LABEL_PROMOCODES;
	public static final BCiResourceKey CAR_MODEL_CODE = BCrgPSAFSBundle.FACADE_AUTHORIZATION_TEMPLATE_LABEL_CARMODELCODE;
	public static final BCiResourceKey CAR_MODEL_NAME = BCrgPSAFSBundle.FACADE_AUTHORIZATION_TEMPLATE_LABEL_CARMODELNAME;
	public static final BCiResourceKey CAR_LINE_NAME = BCrgPSAFSBundle.FACADE_AUTHORIZATION_TEMPLATE_LABEL_CARLINENAME;
	public static final BCiResourceKey CAR_LINE_CODE = BCrgPSAFSBundle.FACADE_AUTHORIZATION_TEMPLATE_LABEL_CARLINECODE;
	public static final BCiResourceKey CAR_UTILIZATION = BCrgPSAFSBundle.FACADE_AUTHORIZATION_TEMPLATE_LABEL_CARUTILIZATION;

	public static final BCiResourceKey MARKET = BCrgPSAFSBundle.FACADE_AUTHORIZATION_TEMPLATE_LABEL_MARKET;
	public static final BCiResourceKey MANDANT = BCrgPSAFSBundle.FACADE_AUTHORIZATION_TEMPLATE_LABEL_MANDANT;
	public static final BCiResourceKey AUTHORIZATION_LEVEL = BCrgPSAFSBundle.FACADE_AUTHORIZATION_TEMPLATE_LABEL_AUTHORIZATIONLEVEL;
	public static final BCiResourceKey PROTOCOL_BEHAVIOR = BCrgPSAFSBundle.FACADE_AUTHORIZATION_TEMPLATE_LABEL_PROTOCOLBEHAVIOR;
	public static final BCiResourceKey PROTOCOL_AUTHORIZATION_TYPE = BCrgPSAFSBundle.FACADE_AUTHORIZATION_TEMPLATE_LABEL_PROTOCOLAUTHORIZATIONTY;

	private BCsProtocolAuthorizationConsts() {
	}
}