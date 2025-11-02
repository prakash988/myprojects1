package com.bcpraha.prj.sdsc.bl.facade.system;

import java.lang.annotation.Annotation;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import org.reflections.Reflections;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.BCiLocalizedEnumOTO;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.common.spring.common.facade.BCcAbstractCommonFacade;
import com.bcpraha.prj.sdsc.bl.common.admin.BCnCustomWidgetLinkType;
import com.bcpraha.prj.sdsc.bl.common.admin.BCnCustomWidgetPosition;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnLotteryPrizeParameterType;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnLotteryRestrictionMode;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnLotteryRestrictionType;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnPrizeRefusalDeadlineType;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnSlotMachineMode;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnSlotMachinePeriodState;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnSlotMachineTheme;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnSpinningWheelPeriodState;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnSpinningWheelTheme;
import com.bcpraha.prj.sdsc.bl.common.sale.BCnSaleRegistrationFilterType;
import com.bcpraha.prj.sdsc.bl.common.system.BCnUserRole;
import com.bcpraha.prj.sdsc.bl.common.util.BCsLocalizedEnumUtils;
import com.bcpraha.prj.sdsc.bl.facade.to.competition.ranking.BCnRankingType;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCnSaleRatingCarBrandFilter;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCnSalesRatingFilterType;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCnSalesRatingType;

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
	private static Map<String, Class<?>> ENUM_CLASS_MAP;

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
				List.of(
						BCnCustomWidgetPosition.class,
						BCnCustomWidgetLinkType.class,
						BCnLotteryRestrictionType.class,
						BCnLotteryRestrictionMode.class,
						BCnLotteryPrizeParameterType.class,
						BCnSlotMachinePeriodState.class,
						BCnSlotMachineMode.class,
						BCnSlotMachineTheme.class,
						BCnSpinningWheelPeriodState.class,
						BCnSpinningWheelTheme.class,
						BCnRankingType.class,
						BCnSalesRatingType.class,
						BCnSalesRatingFilterType.class,
						BCnSaleRatingCarBrandFilter.class,
						BCnSaleRegistrationFilterType.class,
						BCnPrizeRefusalDeadlineType.class));

		ENUM_CLASS_MAP = Collections.unmodifiableMap(enumMap);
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

		Class<?> processedClazz = this.getEnumClasses().get(aEnumName);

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

		return resultList;

	}

	@Override
	public Map<String, Class<?>> getEnumClasses() {
		return ENUM_CLASS_MAP;
	}

}
