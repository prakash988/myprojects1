package com.bcpraha.prj.sdbp.bl.facade.system;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.springframework.stereotype.Service;

import com.bcpraha.common.common.BCiLocalizedEnumOTO;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.common.spring.common.facade.BCcAbstractCommonFacade;
import com.bcpraha.prj.sdbp.bl.common.budget.BCnBudgetAnalysisMonetaryBasisType;
import com.bcpraha.prj.sdbp.bl.common.budget.BCnBudgetAnalysisPromoteActionVersionSelectionType;
import com.bcpraha.prj.sdbp.bl.common.budget.BCnBudgetAnalysisType;
import com.bcpraha.prj.sdbp.bl.common.budget.BCnBudgetAnalysisVisibilityType;
import com.bcpraha.prj.sdbp.bl.common.car.BCnCarBrand;
import com.bcpraha.prj.sdbp.bl.common.common.BCnConditionAssignmentType;
import com.bcpraha.prj.sdbp.bl.common.common.BCnTrafficLight;
import com.bcpraha.prj.sdbp.bl.common.customer.BCnCustomerCategoryIncentiveType;
import com.bcpraha.prj.sdbp.bl.common.customer.BCnCustomerCategoryStructureState;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnDataSourceType;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnForecastPeriodType;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnPlanningInstrumentType;
import com.bcpraha.prj.sdbp.bl.common.planning.monetary.BCnPromoteActionApprovalState;
import com.bcpraha.prj.sdbp.bl.common.planning.monetary.BCnPromoteActionCarBrand;
import com.bcpraha.prj.sdbp.bl.common.planning.monetary.BCnPromoteActionSalesType;
import com.bcpraha.prj.sdbp.bl.common.planning.monetary.BCnPromoteActionSectionState;
import com.bcpraha.prj.sdbp.bl.common.planning.monetary.BCnPromoteActionVersionState;
import com.bcpraha.prj.sdbp.bl.common.planning.monetary.extsys.BCnExternalIncentiveActionState;
import com.bcpraha.prj.sdbp.bl.common.planning.parameter.BCnPlanningParameterDiscriminator;
import com.bcpraha.prj.sdbp.bl.common.planning.parameter.BCnPlanningParameterType;
import com.bcpraha.prj.sdbp.bl.common.system.BCnUserRole;
import com.bcpraha.prj.sdbp.bl.common.util.BCsLocalizedEnumUtils;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.statistics.BCnPromoteActionStatisticsGroupingType;
import com.bcpraha.prj.sdbp.bl.common.system.BCnLanguage;
import com.bcpraha.prj.sdbp.bl.facade.to.session.BCnPortletType;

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
	private static final Map<String, Class<?>> ENUM_CLASS_MAP = Collections.unmodifiableMap(
			Stream.of(
							BCnDataSourceType.class,
							BCnPromoteActionSalesType.class,
							BCnPromoteActionCarBrand.class,
							BCnPromoteActionVersionState.class,
							BCnPromoteActionApprovalState.class,
							BCnPromoteActionSectionState.class,
							BCnPromoteActionStatisticsGroupingType.class,
							BCnExternalIncentiveActionState.class,
							BCnUserRole.class,
							BCnForecastPeriodType.class,
							BCnPortletType.class,
							BCnCarBrand.class,
							BCnCustomerCategoryStructureState.class,
							BCnBudgetAnalysisType.class,
							BCnBudgetAnalysisVisibilityType.class,
							BCnBudgetAnalysisMonetaryBasisType.class,
							BCnBudgetAnalysisPromoteActionVersionSelectionType.class,
							BCnPlanningParameterDiscriminator.class,
							BCnPlanningParameterType.class,
							BCnPlanningInstrumentType.class,
							BCnConditionAssignmentType.class,
							BCnLanguage.class,
							BCnTrafficLight.class,
							BCnCustomerCategoryIncentiveType.class

					)
					.collect(Collectors.toMap((Function<Class<?>, String>) Class::getSimpleName, cls -> cls)));

	@Override
	public List<BCiLocalizedEnumOTO> getEnumPropertiesList(String aEnumName) {

		Class<?> processedClazz = ENUM_CLASS_MAP.get(aEnumName);

		if (processedClazz == null) {
			throw new IllegalArgumentException(
					"Unknown enum class [" + aEnumName
							+ "]! This class is not currently registered as available localized enum! Please check BCcEnumFacade configuration!");
		}

		List<BCiLocalizedEnumOTO> resultList = Arrays.stream((BCiLocalizedEnumItem[]) processedClazz.getEnumConstants())
				.map(BCsLocalizedEnumUtils::initializeLocalizedEnumOTO)
				.collect(Collectors.toList());

		return resultList;
	}

	@Override
	public Map<String, Class<?>> getEnumClasses() {
		return ENUM_CLASS_MAP;
	}

}
