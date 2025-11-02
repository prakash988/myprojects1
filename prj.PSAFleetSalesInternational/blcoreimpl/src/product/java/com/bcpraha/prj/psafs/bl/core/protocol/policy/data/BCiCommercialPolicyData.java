package com.bcpraha.prj.psafs.bl.core.protocol.policy.data;

/**
 * <p>
 * Title: {@link BCiCommercialPolicyData}
 * </p>
 * <p>
 * Description: Common commercial policy backup data
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 19.07.2021 12:41
 */
public interface BCiCommercialPolicyData {

	/**
	 * @return data type
	 */
	BCnProtocolCommercialPolicyBackupDataType getDataType();

}
