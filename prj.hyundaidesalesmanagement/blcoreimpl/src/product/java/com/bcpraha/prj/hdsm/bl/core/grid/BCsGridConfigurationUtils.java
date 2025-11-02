package com.bcpraha.prj.hdsm.bl.core.grid;

import java.math.BigDecimal;
import java.util.Date;

/**
 * <p>
 * Title: {@link BCsGridConfigurationUtils}
 * </p>
 * <p>
 * Description: Grid configuration utils.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.zakutny
 * @version $Rev:$
 * @date 5.6.2013 16:39:33
 */
public class BCsGridConfigurationUtils {

	/**
	 * @param aClass class
	 * @return default minimum width suitable for a given class
	 */
	public static int resolveMinColumnWidthByClass(Class<?> aClass) {
		return resolveMinColumnWidthByClassSimpleName(aClass.getSimpleName());
	}

	/**
	 * @param aClassSimpleName class simple name {@link Class#getSimpleName()}
	 * @return default minimum width suitable for a given class simple name
	 */
	public static int resolveMinColumnWidthByClassSimpleName(String aClassSimpleName) {
		if (Boolean.class.getSimpleName().equals(aClassSimpleName)) {
			return 70;
		}
		else if (Date.class.getSimpleName().equals(aClassSimpleName)) {
			return 90;
		}
		else if (BigDecimal.class.getSimpleName().equals(aClassSimpleName) || Integer.class.getSimpleName().equals(aClassSimpleName)
				|| Double.class.getSimpleName().equals(aClassSimpleName) || Long.class.getSimpleName().equals(aClassSimpleName)) {
			return 50;
		}
		else {
			return 80;
		}
	}



}
