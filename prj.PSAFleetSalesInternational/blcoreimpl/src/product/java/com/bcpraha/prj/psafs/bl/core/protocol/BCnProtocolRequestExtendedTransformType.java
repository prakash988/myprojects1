package com.bcpraha.prj.psafs.bl.core.protocol;

import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestTransformType;

/**
 * <p>
 * Title: {@link BCnProtocolRequestExtendedTransformType}
 * </p>
 * <p>
 * Description: Protocol request transform type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 15.12.2020 19:20
 */
public enum BCnProtocolRequestExtendedTransformType {

	NEW_CAR_MODEL(BCnProtocolRequestTransformType.NEW_CAR_MODEL),
	REPLACE_CAR_MODEL(BCnProtocolRequestTransformType.REPLACE_CAR_MODEL),
	CHANGED_DISCOUNT(BCnProtocolRequestTransformType.CHANGED_DISCOUNT),
	CHANGED_VALIDITY(BCnProtocolRequestTransformType.CHANGED_VALIDITY),
	CHANGED_CAR_MODEL_OPTIONS_OR_VERSIONS(BCnProtocolRequestTransformType.CHANGED_CAR_MODEL_OPTIONS_OR_VERSIONS),
	UNSUPPORTED_CAR_MODEL(null),
	NO_CHANGE(null);
	private final BCnProtocolRequestTransformType protocolRequestTransformType;

	BCnProtocolRequestExtendedTransformType(BCnProtocolRequestTransformType aProtocolRequestTransformType) {
		protocolRequestTransformType = aProtocolRequestTransformType;
	}

	/**
	 * @return the protocolRequestTransformType
	 */
	public BCnProtocolRequestTransformType getProtocolRequestTransformType() {
		return protocolRequestTransformType;
	}
}
