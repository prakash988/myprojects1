package com.bcpraha.prj.psafs.pl.system;

import org.springframework.stereotype.Component;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.BCigdKeyValueOTO;

/**
 * <p>
 * Title: {@link BCcSystemTOHelper}
 * </p>
 * <p>
 * Description: Helper for TO objects from system
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author jiri.pergl
 * @date 13.9.2013 15:11:05
 * @version $Rev$
 */

@Component
public class BCcSystemTOHelper {

	/**
	 * Fills {@link BCiKeyValueOTO}
	 * 
	 * @param <K> Type for a key
	 * @param <V> Type for a value
	 * @param aKeyValueOTO TO to fill
	 * @param aKey Key
	 * @param aValue Value
	 * @return Filled TO
	 */
	public <K, V> BCigdKeyValueOTO<K, V> fillKeyValueOTO(BCigdKeyValueOTO<K, V> aKeyValueOTO, K aKey, V aValue) {

		aKeyValueOTO.setId(aKey);
		aKeyValueOTO.setText(aValue);

		return aKeyValueOTO;
	}

}
