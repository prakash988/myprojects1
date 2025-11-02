package com.bcpraha.prj.psafs.dal.eo.common;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.StringTokenizer;

import com.bcpraha.common.hibernate.eo.BCcAbstractCommonEO;

/**
 * <p>
 * Title: {@link BCcCommonEO}
 * </p>
 * <p>
 * Description: Common Entity Object
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author jiri.pergl
 * @date 22.8.2013 8:39:30
 * @version $Rev$
 */
public abstract class BCcCommonEO extends BCcAbstractCommonEO {

	/**
	 * Parses list of string items delimited by delimiter
	 * 
	 * @param aValue Items delimited by delimiter
	 * @param aDelimiter Value delimiter
	 * @return Set of items
	 */
	protected Set<String> parseList(String aValue, String aDelimiter) {
		if (aValue == null) {
			return Collections.emptySet();
		}
		else {
			Set<String> locCodeSet = new HashSet<>();
			StringTokenizer locTokenizer = new StringTokenizer(aValue, aDelimiter, false);
			while (locTokenizer.hasMoreTokens()) {
				locCodeSet.add(locTokenizer.nextToken());
			}
			return Collections.unmodifiableSet(locCodeSet);
		}
	}

}
