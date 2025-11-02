package com.bcpraha.prj.psafs.bl.facade.system;

/**
 * <p>
 * Title: {@link BCnRestOperationType}
 * </p>
 * <p>
 * Description: Rest Operation Type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 19.01.2023 9:48
 */
public enum BCnRestOperationType {
	PROTOCOL_CONDITIONS_FOR_VERSIONS("/services/svc4omni/v1/getProtocolConditionsForVersions"),
	CONSULTATION_4_SOLICITATION("/services/svc4c1st/v1/getConsultation4Solicitation");

	private final String url;

	BCnRestOperationType(String aUrl) {
		url = aUrl;
	}

	/**
	 * @return the url
	 */
	public String getUrl() {
		return url;
	}
}
