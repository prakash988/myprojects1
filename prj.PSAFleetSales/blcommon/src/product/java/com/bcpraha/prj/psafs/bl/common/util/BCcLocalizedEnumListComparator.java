package com.bcpraha.prj.psafs.bl.common.util;

import java.util.Comparator;

import com.bcpraha.common.common.BCiLocalizedEnumOTO;

/**
 * <p>
 * Title: {@link BCcLocalizedEnumListComparator}
 * </p>
 * <p>
 * Description: Comparator for list of {@link BCiLocalizedEnumOTO}
 * </p>
 * <p>
 * Copyright: Copyright (c) 2011 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author martin.krcmar
 * @date 20.5.2011 12:30:42
 * @version $Rev:$
 */
public class BCcLocalizedEnumListComparator {

	/*
	 * (non-Javadoc)
	 * @see java.util.Comparator#compare(java.lang.Object, java.lang.Object)
	 */
	public static final Comparator<BCiLocalizedEnumOTO> LOCALIZED_ENUM_COMPARATOR = (aO1, aO2) -> {
		String h1 = aO1.getText();
		String h2 = aO2.getText();
		return h1.compareTo(h2);
	};
}
