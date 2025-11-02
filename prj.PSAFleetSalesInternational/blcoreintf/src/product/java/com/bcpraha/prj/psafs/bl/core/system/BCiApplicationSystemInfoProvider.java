package com.bcpraha.prj.psafs.bl.core.system;

/**
 * <p>
 * Title: {@link BCiApplicationSystemInfoProvider}
 * </p>
 * <p>
 * Description: Application system configuration provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 27.03.2023 18:30
 */
public interface BCiApplicationSystemInfoProvider {

	/**
	 * @return version number
	 */
	String getApplicationVersion();

	/**
	 * @return revision number
	 */
	String getRevisionNumber();

}
