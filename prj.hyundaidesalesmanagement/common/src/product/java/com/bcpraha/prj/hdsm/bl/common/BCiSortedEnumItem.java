package com.bcpraha.prj.hdsm.bl.common;

/**
 * <p>
 * Title: {@link BCiSortedEnumItem}
 * </p>
 * <p>
 * Description: An interface implemented by enums whose values have to be sorted in an order different than the alphabetical one.
 * Such an enum (BCnXyz) has to implement this interface and set an index at each enum value.
 * BCcEnumFacade providing enums for PL checks at the requested enum whether it implements this interface.
 * If it is so then it sorts the enum values according to the index (from lower to higher values). Otherwise it sorts the values alphabetically.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author ladislav.nagy
 * @date 05.01.2020 16:02
 */
public interface BCiSortedEnumItem {

	/**
	 * @return a unique Index of the current EnumItem.
	 */
	int getSortIndex();
}
