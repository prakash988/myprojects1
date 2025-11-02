package com.bcpraha.prj.psafs.bl.facade.protocol;

import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestTransformType;

/**
 * <p>
 * Title: {@link BCnProtocolSolicitationRequestTransformType}
 * </p>
 * <p>
 * Description: Protocol solicitation request transform type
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
public enum BCnProtocolSolicitationRequestTransformType {

	NEW_CAR_MODEL(BCnProtocolRequestTransformType.NEW_CAR_MODEL),
	CHANGED_DISCOUNT(BCnProtocolRequestTransformType.CHANGED_DISCOUNT),
	UNSUPPORTED_CAR_MODEL(null),
	NO_CHANGE(null);
	private final BCnProtocolRequestTransformType protocolRequestTransformType;

	BCnProtocolSolicitationRequestTransformType(BCnProtocolRequestTransformType aProtocolRequestTransformType) {
		protocolRequestTransformType = aProtocolRequestTransformType;
	}

	/**
	 * @return the protocolRequestTransformType
	 */
	public BCnProtocolRequestTransformType getProtocolRequestTransformType() {
		return protocolRequestTransformType;
	}
}
