package com.bcpraha.prj.hdsm.bl.facade.system;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.bcpraha.common.common.BCiLocalizedEnumOTO;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.common.spring.common.facade.BCcAbstractCommonFacade;
import com.bcpraha.prj.hdsm.bl.common.BCiSortedEnumItem;
import com.bcpraha.prj.hdsm.bl.common.util.BCsLocalizedEnumListComparator;
import com.bcpraha.prj.hdsm.bl.common.util.BCsLocalizedEnumUtils;

/**
 * <p>
 * Title: {@link BCcEnumFacade}
 * </p>
 * <p>
 * Description: Facade implementation for enums support
 * </p>
 * <p>
 * Copyright: Copyright (c) 2010 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.krcmar
 * @version $Rev:$
 * @date 3.9.2010 8:00:44
 */
@Service
public class BCcEnumFacade extends BCcAbstractCommonFacade implements BCiEnumFacade {

	@Override
	public List<BCiLocalizedEnumOTO> getEnumPropertiesList(String aEnumName) {

		List<BCiLocalizedEnumOTO> resultList = new ArrayList<>();
		boolean areEnumItemsSorted;

		try {
			Class<?> processedClazz = BCsEnumClasses.ENUM_CLASS_MAP.get(aEnumName);
			if (processedClazz == null) {
				throw new IllegalArgumentException(
						"Unknown enum class [" + aEnumName
								+ "]! This class is not currently registered as available localized enum! Please check BCcEnumFacade configuration stored in BCsEnumClasses.!");
			}

			// get constants of the enum (e.g. MALE, FEMALE, WHO_KNOWS)
			List<BCiLocalizedEnumItem> enumConstants = Arrays.asList((BCiLocalizedEnumItem[]) processedClazz.getEnumConstants());

			areEnumItemsSorted = BCiSortedEnumItem.class.isAssignableFrom(processedClazz);

			// If the enum implements BCiSortedEnumItem, then the special sort order is defined at the enum items and the system has to use it
			// independent on the localisation.
			if (areEnumItemsSorted) {
				enumConstants.sort(BCsLocalizedEnumListComparator.SORTED_ENUM_ITEM_COMPARATOR);
			}

			for (BCiLocalizedEnumItem constant : enumConstants) {
				resultList.add(BCsLocalizedEnumUtils.initializeLocalizedEnumOTO(constant));
			}

			// If the enum does not implement BCiSortedEnumItem, then no special sort order is defined at the enum items
			// and the system has to sort the enum items alphabetically according to their localised texts (title).
			if (!areEnumItemsSorted) {
				Collections.sort(resultList, BCsLocalizedEnumListComparator.LOCALIZED_ENUM_COMPARATOR);
			}
		}
		catch (Exception e) {
			throw new RuntimeException(e);
		}

		return resultList;
	}

	@Override
	public Map<String, Class<?>> getEnumClasses() {
		return BCsEnumClasses.ENUM_CLASS_MAP;
	}

}
