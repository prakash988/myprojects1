package com.bcpraha.prj.psafs.bl.core.protocol.policy.data;

import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalDataType;

/**
 * <p>
 * Title: {@link BCnProtocolCommercialPolicyBackupDataType}
 * </p>
 * <p>
 * Description: Protocol Commercial Policy Backup Type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 16.07.2021 9:14
 */
public enum BCnProtocolCommercialPolicyBackupDataType implements BCiExternalDataType {
	PROMO_CODE(true),
	PROMO_CODE_GROUP(true),
	CAR_MODEL_SET(true),
	CAR_MODEL_SET_ITEM(true),
	CAR_MODEL(true),
	CAR_MODEL_ATTRIBUTE(true),
	PROTOCOL_TYPE(true),
	PROTOCOL_BASE_CONDITION(true),
	PROTOCOL_BASE_CONDITION_CAR_MODEL(true),
	PROTOCOL_BASE_CONDITION_PROMO_CODE(true),
	PROTOCOL_NUMBER_SEQUENCE(true),
	CAR_MODEL_NUMBER_SEQUENCE(true),
	HEADER(false),
	UNKNOWN(false);

	private final Boolean supported;

	BCnProtocolCommercialPolicyBackupDataType(Boolean aSupported) {
		supported = aSupported;
	}

	@Override
	public boolean isSupported() {
		return supported;
	}
}
