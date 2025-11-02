package com.bcpraha.prj.psafs.bl.facade.system;

import java.lang.annotation.Annotation;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.reflections.Reflections;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.BCiLocalizedEnumOTO;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.common.spring.common.facade.BCcAbstractCommonFacade;
import com.bcpraha.common.util.filter.BCnComparisonOperator;
import com.bcpraha.prj.psafs.bl.common.contact.BCnContactTrafficLight;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;
import com.bcpraha.prj.psafs.bl.common.util.BCcLocalizedEnumListComparator;
import com.bcpraha.prj.psafs.bl.common.util.BCsLocalizedEnumUtils;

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

	/**
	 * Map of all enum classes - mapped with enum name as the key
	 */
	private final Map<String, Class<?>> enumClassMap;

	private static final Map<Class<?>, Boolean> ENUM_CLASS_DEFAULT_SORT_ORDER_MAP = Stream.of(

			BCnContactTrafficLight.class

	).collect(Collectors.toMap(e -> e, e -> Boolean.TRUE));

	/**
	 * Constructs {@link BCcEnumFacade}, loads enum map
	 */
	public BCcEnumFacade() {
		Map<String, Class<?>> enumMap = loadEnums(
				List.of(
						"com.bcpraha.prj.psafs"
				),
				List.of(
						PlEnum.class
				),
				List.of(
						BCiLocalizedEnumItem.class
				),
				List.of(BCnComparisonOperator.class));

		enumClassMap = Collections.unmodifiableMap(enumMap);
	}

	private Map<String, Class<?>> loadEnums(
			Collection<String> aPackageCollection,
			Collection<Class<? extends Annotation>> aAnnotationCollection,
			Collection<Class<?>> aSuperClassCollection,
			Collection<Class<?>> aManuallyAddedEnumCollection) {

		Reflections reflections = new Reflections(aPackageCollection);
		Set<Class<?>> classes = new HashSet<>();

		if (aAnnotationCollection != null) {
			for (Class<? extends Annotation> annotation : aAnnotationCollection) {
				classes.addAll(reflections.getTypesAnnotatedWith(annotation));
			}
		}
		if (aSuperClassCollection != null) {
			for (Class<?> clazz : aSuperClassCollection) {
				classes.addAll(reflections.getSubTypesOf(clazz));
			}
		}

		if (aManuallyAddedEnumCollection != null) {
			classes.addAll(aManuallyAddedEnumCollection);
		}

		Map<String, Class<?>> map = classes.stream().collect(Collectors.toMap(Class::getSimpleName, e -> e));
		return map;
	}

	@Override
	public List<BCiLocalizedEnumOTO> getEnumPropertiesList(String aEnumName) {

		Class<?> processedClazz = enumClassMap.get(aEnumName);
		if (processedClazz == null) {
			throw new IllegalArgumentException(
					"Unknown enum class [" + aEnumName
							+ "]! This class is not currently registered as available localized enum! Please check BCcEnumFacade configuration!");
		}

		if (!BCiLocalizedEnumItem.class.isAssignableFrom(processedClazz)) {
			throw new IllegalArgumentException("The enum class [" + aEnumName + "] must implement the BCiLocalizedEnumItem interface! ");
		}

		List<BCiLocalizedEnumOTO> resultList = Arrays.stream((BCiLocalizedEnumItem[]) processedClazz.getEnumConstants())
				.filter(e -> !e.getClass().isAssignableFrom(BCnUserRole.class) || ((BCnUserRole) e).isAvailableUserRole())
				.map(BCsLocalizedEnumUtils::initializeLocalizedEnumOTO)
				.collect(Collectors.toList());

		Boolean defaultSortOrder = ENUM_CLASS_DEFAULT_SORT_ORDER_MAP.get(processedClazz);
		if (!Boolean.TRUE.equals(defaultSortOrder)) {
			resultList.sort(BCcLocalizedEnumListComparator.LOCALIZED_ENUM_COMPARATOR);
		}

		return resultList;
	}

	@Override
	public Map<String, Class<?>> getEnumClasses() {
		return enumClassMap;
	}

}
