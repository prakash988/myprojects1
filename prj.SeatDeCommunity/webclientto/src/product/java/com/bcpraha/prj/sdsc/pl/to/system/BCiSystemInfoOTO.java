package com.bcpraha.prj.sdsc.pl.to.system;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiSystemInfoOTO}
 * </p>
 * <p>
 * Description: Provides information about system.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author jiri.pergl
 * @date 29.3.2013 8:29:11
 * @version $Rev$
 */
@PlTO
public interface BCiSystemInfoOTO extends BCiOutputDataObject {

	/**
	 * Gets version of the application (A.B.X.Y)
	 * 
	 * @return version of the application
	 */
	String getApplicationVersion();

	/**
	 * Gets build version (e.g. 2.0.8-SNAPSHOT 19)
	 * 
	 * @return build version
	 */
	String getBuildVersion();

	/**
	 * Gets version control info (e.g. 811)
	 *
	 * @return SVN revision
	 */
	String getVcsInfo();

	/**
	 * Gets date of the build
	 * 
	 * @return date of the build
	 */
	Date getBuildDate();

	/**
	 * Gets the current environment of the application
	 * 
	 * @return the application environment
	 */
	String getEnvironment();
}
