package com.bcpraha.prj.psafs.bl.facade.system;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.springframework.stereotype.Service;

import com.bcpraha.common.common.BCiLocalizedEnumOTO;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.common.spring.common.facade.BCcAbstractCommonFacade;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarBonusApplicationAdvertisingSubsidyState;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarBonusApplicationState;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeState;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelType;
import com.bcpraha.prj.psafs.bl.common.common.BCnEmailSupportType;
import com.bcpraha.prj.psafs.bl.common.common.BCnNoEmailReason;
import com.bcpraha.prj.psafs.bl.common.contact.BCnContactState;
import com.bcpraha.prj.psafs.bl.common.contact.BCnContactTargetType;
import com.bcpraha.prj.psafs.bl.common.contact.BCnContactTrafficLight;
import com.bcpraha.prj.psafs.bl.common.contact.BCnContactType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerBuyPhaseState;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerCareType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerContractExtensionType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerContractPeriodSplitStrategyType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerContractState;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerInterestType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerRelationType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerType;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemDataExportType;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemOperationType;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;
import com.bcpraha.prj.psafs.bl.common.task.BCnTaskState;
import com.bcpraha.prj.psafs.bl.common.task.BCnTaskTrafficLight;
import com.bcpraha.prj.psafs.bl.common.util.BCcLocalizedEnumListComparator;
import com.bcpraha.prj.psafs.bl.common.util.BCsLocalizedEnumUtils;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCnCarModelAttributeAssignmentType;
import com.bcpraha.prj.psafs.bl.facade.to.customer.performance.BCnCustomerPerformaceRelevantDataType;
import com.bcpraha.prj.psafs.bl.facade.to.customer.performance.BCnCustomerPerformanceCustomerType;
import com.bcpraha.prj.psafs.bl.facade.to.customer.performance.BCnCustomerPerformanceOverviewType;
import com.bcpraha.prj.psafs.bl.facade.to.customer.selection.BCnCustomerSelectionType;
import com.bcpraha.prj.psafs.bl.facade.to.customer.selection.BCnDealerSelectionType;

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
	private static final Map<String, Class<?>> ENUM_CLASS_MAP = Stream.of(

			/* Common */
			BCnNoEmailReason.class,
			BCnEmailSupportType.class,

			/* Customer enums */
			BCnCustomerType.class,
			BCnCustomerBuyPhaseState.class,
			BCnCustomerCareType.class,
			BCnCustomerRelationType.class,
			BCnCustomerInterestType.class,
			BCnCustomerContractState.class,
			BCnCustomerContractExtensionType.class,
			BCnCustomerSelectionType.class,
			BCnDealerSelectionType.class,
			BCnCustomerPerformanceOverviewType.class,
			BCnCustomerPerformaceRelevantDataType.class,
			BCnCustomerPerformanceCustomerType.class,
			BCnCustomerContractPeriodSplitStrategyType.class,

			/* Contact enums */
			BCnContactState.class,
			BCnContactTargetType.class,
			BCnContactType.class,
			BCnContactTrafficLight.class,

			/* Task enums */
			BCnTaskState.class,
			BCnTaskTrafficLight.class,

			/* System enums */
			BCnUserRole.class,

			/* Car */
			BCnCarBonusApplicationState.class,
			BCnCarBonusApplicationAdvertisingSubsidyState.class,
			BCnCarModelType.class,
			BCnCarModelAttributeAssignmentType.class,
			BCnCarModelAttributeState.class,

			/* External system log */
			BCnExternalSystemDataExportType.class,
			BCnExternalSystemOperationType.class

	).collect(Collectors.toMap(Class::getSimpleName, e -> e));

	private static final Map<Class<?>, Boolean> ENUM_CLASS_DEFAULT_SORT_ORDER_MAP = Stream.of(

			BCnContactTrafficLight.class,
			BCnCustomerPerformanceOverviewType.class,
			BCnCustomerPerformaceRelevantDataType.class,
			BCnCustomerPerformanceCustomerType.class

	).collect(Collectors.toMap(e -> e, e -> Boolean.TRUE));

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

		Boolean defaultSortOrder = ENUM_CLASS_DEFAULT_SORT_ORDER_MAP.get(processedClazz);
		if (!Boolean.TRUE.equals(defaultSortOrder)) {
			resultList.sort(BCcLocalizedEnumListComparator.LOCALIZED_ENUM_COMPARATOR);
		}

		return resultList;
	}

	@Override
	public Map<String, Class<?>> getEnumClasses() {
		return ENUM_CLASS_MAP;
	}

}
