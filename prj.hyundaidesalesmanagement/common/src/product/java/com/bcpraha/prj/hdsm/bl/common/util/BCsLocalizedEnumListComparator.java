package com.bcpraha.prj.hdsm.bl.common.util;

import java.util.Comparator;

import com.bcpraha.common.common.BCiLocalizedEnumOTO;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.hdsm.bl.common.BCiSortedEnumItem;

/**
 * <p>
 * Title: {@link BCsLocalizedEnumListComparator}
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
public class BCsLocalizedEnumListComparator {

	/*
	 * (non-Javadoc)
	 * @see java.util.Comparator#compare(java.lang.Object, java.lang.Object)
	 */
	public static final Comparator<BCiLocalizedEnumItem> SORTED_ENUM_ITEM_COMPARATOR = (aO1, aO2) -> {
		int i1 = ((BCiSortedEnumItem) aO1).getSortIndex();
		int i2 = ((BCiSortedEnumItem) aO2).getSortIndex();
		return i1 - i2;
	};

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
