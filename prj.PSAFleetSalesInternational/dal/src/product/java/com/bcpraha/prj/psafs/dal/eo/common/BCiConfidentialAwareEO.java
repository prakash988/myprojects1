package com.bcpraha.prj.psafs.dal.eo.common;

/**
 * <p>
 * Title: {@link BCiConfidentialAwareEO}
 * </p>
 * <p>
 * Description: Confidential data EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 03.01.2024 16:18
 */
public interface BCiConfidentialAwareEO {

	/**
	 * @return is confidential
	 */
	boolean isConfidential();
}
