package com.bcpraha.prj.sdbp.pl.grid;

import java.util.AbstractMap.SimpleEntry;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.function.Supplier;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import com.bcpraha.common.common.enums.BCnSortType;
import com.bcpraha.common.common.grid.BCcgdGridConfigFieldOTO;
import com.bcpraha.common.common.grid.BCcgdGridConfigSortOTO;
import com.bcpraha.common.common.grid.BCcgdGridConfigurationOTO;
import com.bcpraha.common.common.grid.BCiGridConfigFieldOTO;
import com.bcpraha.common.common.grid.BCiGridConfigSortOTO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.common.common.grid.BCigdGridConfigFieldOTO;
import com.bcpraha.common.common.grid.BCigdGridConfigSortOTO;
import com.bcpraha.common.common.grid.BCigdGridConfigurationOTO;
import com.bcpraha.common.util.filter.BCsFilterUtils;
import com.bcpraha.common.util.grid.BCiGridViewType;
import com.bcpraha.prj.sdbp.bl.common.grid.BCnBaselineBudgetGridViewType;
import com.bcpraha.prj.sdbp.bl.common.grid.BCnBudgetAnalysisGridViewType;
import com.bcpraha.prj.sdbp.bl.common.grid.BCnBudgetAnalysisPromoteActionGridViewType;
import com.bcpraha.prj.sdbp.bl.common.grid.BCnCarGridViewType;
import com.bcpraha.prj.sdbp.bl.common.grid.BCnCarModelGridViewType;
import com.bcpraha.prj.sdbp.bl.common.grid.BCnCarModelSetGridViewType;
import com.bcpraha.prj.sdbp.bl.common.grid.BCnCorrectionPlanningParameterGridViewType;
import com.bcpraha.prj.sdbp.bl.common.grid.BCnCustomerCategoryStructureGridViewType;
import com.bcpraha.prj.sdbp.bl.common.grid.BCnExternalBankActionGridViewType;
import com.bcpraha.prj.sdbp.bl.common.grid.BCnExternalIncentiveActionGridViewType;
import com.bcpraha.prj.sdbp.bl.common.grid.BCnPromoteActionAvailableTocTextBlockGridViewType;
import com.bcpraha.prj.sdbp.bl.common.grid.BCnPromoteActionDocumentGridViewType;
import com.bcpraha.prj.sdbp.bl.common.grid.BCnPromoteActionGridViewType;
import com.bcpraha.prj.sdbp.bl.common.grid.BCnPromoteActionVersionGridViewType;
import com.bcpraha.prj.sdbp.bl.common.grid.BCnStockPlanningParameterGridViewType;
import com.bcpraha.prj.sdbp.bl.common.grid.BCnTocTextBlockGridViewType;
import com.bcpraha.prj.sdbp.bl.common.grid.BCnTocTextBlockPromoteActionGridViewType;
import com.bcpraha.prj.sdbp.bl.common.grid.BCnTransportPlanningParameterGridViewType;
import com.bcpraha.prj.sdbp.bl.common.to.common.metadata.BCcgTOMetadata;

/**
 * <p>
 * Title: {@link BCsSimpleConfigurationStorage}
 * </p>
 * <p>
 * Description: Simple static configuration storage
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.zakutny
 * @version $Rev: $
 * @date 7.2.2013 9:47:01
 */
public class BCsSimpleConfigurationStorage {

	private static final Map<BCiGridViewType, Supplier<BCiGridConfigurationOTO>> STORAGE = Collections.unmodifiableMap(putAll(

			Stream.of(

					// Default configurations for view types go here:
					entry(
							BCnPromoteActionGridViewType.class,
							BCsSimpleConfigurationStorage::createDefaultPromoteActionConfiguration),
					entry(
							BCnExternalBankActionGridViewType.class,
							BCsSimpleConfigurationStorage::createDefaultExternalBankActionConfiguration),
					entry(
							BCnExternalIncentiveActionGridViewType.class,
							BCsSimpleConfigurationStorage::createDefaultExternalIncentiveActionConfiguration),
					entry(
							BCnPromoteActionDocumentGridViewType.class,
							BCsSimpleConfigurationStorage::createDefaultPromoteActionDocumentListConfiguration),
					entry(
							BCnPromoteActionVersionGridViewType.class,
							BCsSimpleConfigurationStorage::createDefaultPromoteActionPlanningVersionConfiguration),
					entry(
							BCnBaselineBudgetGridViewType.class,
							BCsSimpleConfigurationStorage::createDefaultBaselineBudgetConfiguration),
					entry(
							BCnBudgetAnalysisGridViewType.class,
							BCsSimpleConfigurationStorage::createDefaultBudgetAnalysisConfiguration),
					entry(
							BCnBudgetAnalysisPromoteActionGridViewType.class,
							BCsSimpleConfigurationStorage::createDefaultBudgetAnalysisAvailablePromoteActionDefaultConfiguration),
					entry(
							BCnTransportPlanningParameterGridViewType.class,
							BCsSimpleConfigurationStorage::createDefaultTransportPlanningParameterDefaultConfiguration),
					entry(
							BCnCorrectionPlanningParameterGridViewType.class,
							BCsSimpleConfigurationStorage::createDefaultCorrectionPlanningParameterConfiguration),
					entry(
							BCnStockPlanningParameterGridViewType.class,
							BCsSimpleConfigurationStorage::createDefaultStockPlanningParameterDefaultConfiguration),
					entry(
							BCnCarGridViewType.class,
							BCsSimpleConfigurationStorage::createDefaultCarListConfiguration),
					entry(
							BCnCarModelGridViewType.class,
							BCsSimpleConfigurationStorage::createDefaultCarModelConfiguration),
					entry(
							BCnCarModelSetGridViewType.class,
							BCsSimpleConfigurationStorage::createDefaultCarModelSetConfiguration),
					entry(
							BCnTocTextBlockGridViewType.class,
							BCsSimpleConfigurationStorage::createDefaultTocTextBlockConfiguration),
					entry(
							BCnPromoteActionAvailableTocTextBlockGridViewType.class,
							BCsSimpleConfigurationStorage::createDefaultPromoteActionAvailableTocTextConfiguration),
					entry(
							BCnCustomerCategoryStructureGridViewType.class,
							BCsSimpleConfigurationStorage::createDefaultCustomerCategoryStructureConfiguration),
					entry(
							BCnTocTextBlockPromoteActionGridViewType.class,
							BCsSimpleConfigurationStorage::createDefaultTocTextBlockPromoteActionConfiguration)
			).collect(
					HashMap::new,
					(aResult, aEntry) -> Stream.of(aEntry.getKey().getEnumConstants()).forEach(e -> aResult.put(e, aEntry.getValue())),
					BCsSimpleConfigurationStorage::putAll),
			Collections.emptyMap()
//			Stream.of(
//
//					// Specific configurations for particular view type constants go here:
//					 entry(BCnPromoteActionGridViewType.SOMETHING, BCsSimpleConfigurationStorage::createXxxConfiguration)
//
//			).collect(Collectors.toMap(Entry::getKey, Entry::getValue))
	));

	private static <K extends BCiGridViewType> Entry<Class<K>, Supplier<BCiGridConfigurationOTO>> entry(
			Class<K> aKey,
			Supplier<BCiGridConfigurationOTO> aValue) {
		return new SimpleEntry<>(aKey, aValue);

	}

	@SuppressWarnings("unused")
	private static Entry<BCiGridViewType, Supplier<BCiGridConfigurationOTO>> entry(
			BCiGridViewType aKey,
			Supplier<BCiGridConfigurationOTO> aValue) {
		return new SimpleEntry<>(aKey, aValue);
	}

	private static <K, V, T extends Map<K, V>> T putAll(T aM1, T aM2) {
		aM1.putAll(aM2);
		return aM1;
	}

	/**
	 * @return filter storage
	 */
	public static Map<BCiGridViewType, Supplier<BCiGridConfigurationOTO>> getStorage() {
		return STORAGE;
	}

	private static BCigdGridConfigFieldOTO getField(String aName, Boolean aSelected, Integer aWidth) {
		BCigdGridConfigFieldOTO field = new BCcgdGridConfigFieldOTO();
		field.setName(aName);
		field.setIsSelected(aSelected);
		field.setWidth(aWidth);
		return field;
	}

	private static BCigdGridConfigurationOTO createEmptyConfiguration() {
		BCigdGridConfigurationOTO gridConfig = new BCcgdGridConfigurationOTO();
		gridConfig.setIdGridConfig(null);
		gridConfig.setName(null);
		gridConfig.setRecordCount(null);
		gridConfig.setAdvancedCriteria(null);
		gridConfig.setSimpleCriteria(null);
		gridConfig.setFields(null);
		gridConfig.setSort(null);
		gridConfig.setSimpleCriteria(BCsFilterUtils.createAnd());
		return gridConfig;
	}

	/**
	 * @return default filter configuration for disposition match grid
	 */
	private static BCigdGridConfigurationOTO createDefaultPromoteActionConfiguration() {

		/* HPTASK simon.kohout 02.08.2019 16:00 see specification for column order, sorters etc.  */

		BCigdGridConfigurationOTO gridConfig = createEmptyConfiguration();
		gridConfig.setName("Promote action available car configuration");

		// add active ascending by default
		List<BCiGridConfigSortOTO> sorts = new ArrayList<>();
		BCigdGridConfigSortOTO sort = new BCcgdGridConfigSortOTO();
		sort.setName(BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_ITEM_OTO.VALID_SINCE);
		sort.setType(BCnSortType.DESC);
		sorts.add(sort);
		gridConfig.setSort(sorts);

		List<BCiGridConfigFieldOTO> fields = Stream.of(

				getField(BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_ITEM_OTO.PROMOTE_ACTION_NAME, true, 130),
				getField(BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_ITEM_OTO.PROMOTE_ACTION_CODE, true, 130),
				getField(BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_ITEM_OTO.YEAR, true, 110),
				getField(BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_ITEM_OTO.PROMOTE_ACTION_TYPE_GROUP_NAME, true, 130),
				getField(BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_ITEM_OTO.PROMOTE_ACTION_TYPE_NAME, true, 150),
				getField(BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_ITEM_OTO.DATA_SOURCE_TYPE, true, 150),
				getField(BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_ITEM_OTO.SALES_TYPE, true, 180),
				getField(BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_ITEM_OTO.VERSION_NUMBER, true, 100),
				getField(BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_ITEM_OTO.VALID_SINCE, true, 100),
				getField(BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_ITEM_OTO.VALID_UNTIL, true, 100),
				getField(BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_ITEM_OTO.CAR_MODEL_CODES, true, 160),
				getField(BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_ITEM_OTO.CUSTOMER_CATEGORY_CODES, true, 200),
				getField(BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_ITEM_OTO.EXTERNAL_ACTION_NAMES, true, 160),
				getField(BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_ITEM_OTO.PROMOTE_ACTION_VERSION_STATE, true, 130),
				getField(BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_ITEM_OTO.PUBLISHED_VERSION_NUMBER, true, 160),
				getField(BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_ITEM_OTO.PUBLISHED_AT, true, 140),

				getField(BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_ITEM_OTO.FORECAST_WITH_PROGNOSIS_PLANNED_BUDGET, true, 140),
				getField(BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_ITEM_OTO.FORECAST_WITH_PROGNOSIS_ACTUAL_AMOUNT, true, 140),
				getField(BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_ITEM_OTO.FORECAST_WITH_PROGNOSIS_AMOUNT_EXPLOITATION, true, 140),
				getField(BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_ITEM_OTO.FORECAST_WITH_PROGNOSIS_DELTA_ACTUAL_AMOUNT, true, 140),
				getField(BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_ITEM_OTO.FORECAST_WITH_PROGNOSIS_AMOUNT_TRAFFIC_LIGHT, true, 140),

				getField(BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_ITEM_OTO.FORECAST_WITH_PROGNOSIS_PLANNED_CAR_COUNT, true, 140),
				getField(BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_ITEM_OTO.FORECAST_WITH_PROGNOSIS_ACTUAL_CAR_COUNT, true, 140),
				getField(BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_ITEM_OTO.FORECAST_WITH_PROGNOSIS_CAR_EXPLOITATION, true, 140),
				getField(BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_ITEM_OTO.FORECAST_WITH_PROGNOSIS_DELTA_ACTUAL_CAR_COUNT, true, 140),
				getField(BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_ITEM_OTO.FORECAST_WITH_PROGNOSIS_CAR_TRAFFIC_LIGHT, true, 140),

				getField(BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_ITEM_OTO.CREATED_BY_USER_NAME, true, 120),
				getField(BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_ITEM_OTO.CREATED_AT, true, 100),
				getField(BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_ITEM_OTO.CHANGED_BY_USER_NAME, true, 120),
				getField(BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_ITEM_OTO.CHANGED_AT, true, 100)

		).collect(Collectors.toList());

		gridConfig.setFields(fields);

		return gridConfig;
	}

	/**
	 * @return default filter configuration for external bank action
	 */
	private static BCigdGridConfigurationOTO createDefaultExternalBankActionConfiguration() {

		BCigdGridConfigurationOTO gridConfig = createEmptyConfiguration();
		gridConfig.setName("External Bank Action configuration");

		// add active ascending by default
		List<BCiGridConfigSortOTO> sorts = new ArrayList<>();
		BCigdGridConfigSortOTO sort = new BCcgdGridConfigSortOTO();
		sort.setName(BCcgTOMetadata.PLANNING_MONETARY_ACTION_EXTSYS_EXTERNAL_BANK_ACTION_ITEM_OTO.VALID_SINCE);
		sort.setType(BCnSortType.ASC);
		sorts.add(sort);
		gridConfig.setSort(sorts);

		List<BCiGridConfigFieldOTO> fields = Stream.of(

				getField(BCcgTOMetadata.PLANNING_MONETARY_ACTION_EXTSYS_EXTERNAL_BANK_ACTION_ITEM_OTO.ACTION_NAME, true, 140),
				getField(BCcgTOMetadata.PLANNING_MONETARY_ACTION_EXTSYS_EXTERNAL_BANK_ACTION_ITEM_OTO.VALID_SINCE, true, 105),
				getField(BCcgTOMetadata.PLANNING_MONETARY_ACTION_EXTSYS_EXTERNAL_BANK_ACTION_ITEM_OTO.VALID_UNTIL, true, 115),
				getField(BCcgTOMetadata.PLANNING_MONETARY_ACTION_EXTSYS_EXTERNAL_BANK_ACTION_ITEM_OTO.RESPONSIBLE_USER_ROLE_NAME, true, 200),
				getField(BCcgTOMetadata.PLANNING_MONETARY_ACTION_EXTSYS_EXTERNAL_BANK_ACTION_ITEM_OTO.INVOICE_RECIPIENT_USER_ROLE_NAME, true, 155),
				getField(BCcgTOMetadata.PLANNING_MONETARY_ACTION_EXTSYS_EXTERNAL_BANK_ACTION_ITEM_OTO.INVOICE_ISSUER_NAME, true, 140),
				getField(BCcgTOMetadata.PLANNING_MONETARY_ACTION_EXTSYS_EXTERNAL_BANK_ACTION_ITEM_OTO.CREATED_AT, true, 115),
				getField(BCcgTOMetadata.PLANNING_MONETARY_ACTION_EXTSYS_EXTERNAL_BANK_ACTION_ITEM_OTO.CREATED_BY_USER_NAME, true, 140),
				getField(BCcgTOMetadata.PLANNING_MONETARY_ACTION_EXTSYS_EXTERNAL_BANK_ACTION_ITEM_OTO.CAR_COUNT, true, 100),
				getField(BCcgTOMetadata.PLANNING_MONETARY_ACTION_EXTSYS_EXTERNAL_BANK_ACTION_ITEM_OTO.AMOUNT, true, 100)

		).collect(Collectors.toList());

		gridConfig.setFields(fields);

		return gridConfig;
	}

	//createDefaultExternalIncentiveActionConfiguration

	/**
	 * @return default filter configuration for external incentive action
	 */
	private static BCigdGridConfigurationOTO createDefaultExternalIncentiveActionConfiguration() {

		BCigdGridConfigurationOTO gridConfig = createEmptyConfiguration();
		gridConfig.setName("External Incentive Action configuration");

		// add active ascending by default
		List<BCiGridConfigSortOTO> sorts = new ArrayList<>();
		BCigdGridConfigSortOTO sort = new BCcgdGridConfigSortOTO();
		sort.setName(BCcgTOMetadata.PLANNING_MONETARY_ACTION_EXTSYS_EXTERNAL_INCENTIVE_ACTION_ITEM_OTO.VALID_SINCE);
		sort.setType(BCnSortType.ASC);
		sorts.add(sort);
		gridConfig.setSort(sorts);

		List<BCiGridConfigFieldOTO> fields = Stream.of(

				getField(BCcgTOMetadata.PLANNING_MONETARY_ACTION_EXTSYS_EXTERNAL_INCENTIVE_ACTION_ITEM_OTO.YEAR, true, 90),
				getField(BCcgTOMetadata.PLANNING_MONETARY_ACTION_EXTSYS_EXTERNAL_INCENTIVE_ACTION_ITEM_OTO.ACTION_CODE, true, 105),
				getField(BCcgTOMetadata.PLANNING_MONETARY_ACTION_EXTSYS_EXTERNAL_INCENTIVE_ACTION_ITEM_OTO.ACTION_NAME, true, 120),
				getField(BCcgTOMetadata.PLANNING_MONETARY_ACTION_EXTSYS_EXTERNAL_INCENTIVE_ACTION_ITEM_OTO.VALID_SINCE, true, 95),
				getField(BCcgTOMetadata.PLANNING_MONETARY_ACTION_EXTSYS_EXTERNAL_INCENTIVE_ACTION_ITEM_OTO.VALID_UNTIL, true, 95),
				getField(BCcgTOMetadata.PLANNING_MONETARY_ACTION_EXTSYS_EXTERNAL_INCENTIVE_ACTION_ITEM_OTO.ACTION_STATE, true, 155),
				getField(BCcgTOMetadata.PLANNING_MONETARY_ACTION_EXTSYS_EXTERNAL_INCENTIVE_ACTION_ITEM_OTO.ACCOUNT_NAME, true, 115),
				getField(BCcgTOMetadata.PLANNING_MONETARY_ACTION_EXTSYS_EXTERNAL_INCENTIVE_ACTION_ITEM_OTO.BUDGET_NAME, true, 115),
				getField(BCcgTOMetadata.PLANNING_MONETARY_ACTION_EXTSYS_EXTERNAL_INCENTIVE_ACTION_ITEM_OTO.NEW_APPLICATION_COUNT, true, 100),
				getField(BCcgTOMetadata.PLANNING_MONETARY_ACTION_EXTSYS_EXTERNAL_INCENTIVE_ACTION_ITEM_OTO.NEW_APPLICATION_AMOUNT, true, 100),
				getField(BCcgTOMetadata.PLANNING_MONETARY_ACTION_EXTSYS_EXTERNAL_INCENTIVE_ACTION_ITEM_OTO.EXPORTED_APPLICATION_COUNT, true, 100),
				getField(BCcgTOMetadata.PLANNING_MONETARY_ACTION_EXTSYS_EXTERNAL_INCENTIVE_ACTION_ITEM_OTO.EXPORTED_APPLICATION_AMOUNT, true, 100),
				getField(BCcgTOMetadata.PLANNING_MONETARY_ACTION_EXTSYS_EXTERNAL_INCENTIVE_ACTION_ITEM_OTO.BOOKED_APPLICATION_COUNT, true, 100),
				getField(BCcgTOMetadata.PLANNING_MONETARY_ACTION_EXTSYS_EXTERNAL_INCENTIVE_ACTION_ITEM_OTO.BOOKED_APPLICATION_AMOUNT, true, 100),
				getField(BCcgTOMetadata.PLANNING_MONETARY_ACTION_EXTSYS_EXTERNAL_INCENTIVE_ACTION_ITEM_OTO.DECLINED_APPLICATION_COUNT, true, 100),
				getField(BCcgTOMetadata.PLANNING_MONETARY_ACTION_EXTSYS_EXTERNAL_INCENTIVE_ACTION_ITEM_OTO.DECLINED_APPLICATION_AMOUNT, true, 100)

		).collect(Collectors.toList());

		gridConfig.setFields(fields);

		return gridConfig;
	}

	/**
	 * @return default filter configuration for promoteAction Document List
	 */
	private static BCigdGridConfigurationOTO createDefaultPromoteActionDocumentListConfiguration() {

		BCigdGridConfigurationOTO gridConfig = createEmptyConfiguration();
		gridConfig.setName("PromoteAction Document List configuration");

		// add active ascending by default
		List<BCiGridConfigSortOTO> sorts = new ArrayList<>();
		BCigdGridConfigSortOTO sort = new BCcgdGridConfigSortOTO();
		sort.setName(BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_DOCUMENT_ITEM_OTO.DOCUMENT_NAME);
		sort.setType(BCnSortType.ASC);
		sorts.add(sort);
		gridConfig.setSort(sorts);

		List<BCiGridConfigFieldOTO> fields = Stream.of(

				getField(BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_DOCUMENT_ITEM_OTO.CREATED_AT, true, 140),
				getField(BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_DOCUMENT_ITEM_OTO.CREATED_BY_USER_NAME, true, 140),
				getField(BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_DOCUMENT_ITEM_OTO.DESCRIPTION, true, 200),
				getField(BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_DOCUMENT_ITEM_OTO.VERSION_NUMBER, true, 100),
				getField(BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_DOCUMENT_ITEM_OTO.DOCUMENT_NAME, true, 200),
				getField(BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_DOCUMENT_ITEM_OTO.DATA_DOCUMENT_ID, true, 140),
				getField(BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_DOCUMENT_ITEM_OTO.DOCUMENT_ID, true, 140)

		).collect(Collectors.toList());

		gridConfig.setFields(fields);

		return gridConfig;
	}

	/**
	 * @return default filter configuration for disposition match grid
	 */
	private static BCigdGridConfigurationOTO createDefaultPromoteActionPlanningVersionConfiguration() {
		/* HPTASK priyanka.khatawate 23.09.2019 18.00 SEABP-1386 few columns are yet to be defined.  */
		BCigdGridConfigurationOTO gridConfig = createEmptyConfiguration();
		gridConfig.setName("Promote action planning version configuration");

		// add active ascending by default
		List<BCiGridConfigSortOTO> sorts = new ArrayList<>();
		BCigdGridConfigSortOTO sort = new BCcgdGridConfigSortOTO();
		sort.setName(BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_VERSION_ITEM_OTO.VALID_SINCE);
		sort.setType(BCnSortType.DESC);
		sorts.add(sort);
		gridConfig.setSort(sorts);

		List<BCiGridConfigFieldOTO> fields = Stream.of(

				getField(BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_VERSION_ITEM_OTO.PROMOTE_ACTION_NAME, true, 130),
				getField(BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_VERSION_ITEM_OTO.PROMOTE_ACTION_CODE, true, 130),
				getField(BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_VERSION_ITEM_OTO.VERSION_NUMBER, true, 90),
				getField(BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_VERSION_ITEM_OTO.PROMOTE_ACTION_VERSION_STATE, true, 130),
				getField(BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_VERSION_ITEM_OTO.YEAR, true, 130),
				getField(BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_VERSION_ITEM_OTO.PROMOTE_ACTION_TYPE_GROUP_NAME, true, 130),
				getField(BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_VERSION_ITEM_OTO.PROMOTE_ACTION_TYPE_NAME, true, 150),
				getField(BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_VERSION_ITEM_OTO.DATA_SOURCE_TYPE, true, 80),
				getField(BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_VERSION_ITEM_OTO.SALES_TYPE, true, 130),
				getField(BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_VERSION_ITEM_OTO.CAR_MODEL_CODES, true, 150),
				getField(BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_VERSION_ITEM_OTO.CUSTOMER_CATEGORY_CODES, true, 200),
				getField(BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_VERSION_ITEM_OTO.EXTERNAL_ACTION_NAMES, true, 100),
				getField(BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_VERSION_ITEM_OTO.VALID_SINCE, true, 100),
				getField(BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_VERSION_ITEM_OTO.VALID_UNTIL, true, 100),
				getField(BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_VERSION_ITEM_OTO.PLANNED_AMOUNT, true, 130),
				getField(BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_VERSION_ITEM_OTO.PLANNED_BUDGET, true, 130),
				getField(BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_VERSION_ITEM_OTO.BUDGET_SECTION_STATE, true, 150),
				getField(BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_VERSION_ITEM_OTO.BUDGET_APPROVED_BY_USER_ROLES, true, 200),
				getField(BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_VERSION_ITEM_OTO.BUDGET_APPROVAL_PENDING_BY_USER_ROLES, true, 185),
				getField(BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_VERSION_ITEM_OTO.TOC_SECTION_STATE, true, 170),
				getField(BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_VERSION_ITEM_OTO.TOC_APPROVED_BY_USER_ROLES, true, 220),
				getField(BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_VERSION_ITEM_OTO.TOC_APPROVAL_PENDING_BY_USER_ROLES, true, 220),
				getField(BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_VERSION_ITEM_OTO.CREATED_BY_USER_NAME, true, 100),
				getField(BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_VERSION_ITEM_OTO.CREATED_AT, true, 100),
				getField(BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_VERSION_ITEM_OTO.CHANGED_BY_USER_NAME, true, 115),
				getField(BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_VERSION_ITEM_OTO.CHANGED_AT, true, 100)

		).collect(Collectors.toList());

		gridConfig.setFields(fields);

		return gridConfig;
	}

	/**
	 * @return default filter configuration for Budget Analysis List
	 */
	private static BCigdGridConfigurationOTO createDefaultBudgetAnalysisConfiguration() {

		BCigdGridConfigurationOTO gridConfig = createEmptyConfiguration();
		gridConfig.setName("Budget Analysis configuration");

		// add active ascending by default
		List<BCiGridConfigSortOTO> sorts = new ArrayList<>();
		BCigdGridConfigSortOTO sort = new BCcgdGridConfigSortOTO();
		sort.setName(BCcgTOMetadata.BUDGET_ANALYSIS_BUDGET_ANALYSIS_ITEM_OTO.BUDGET_ANALYSIS_ID);
		sort.setType(BCnSortType.ASC);
		sorts.add(sort);
		gridConfig.setSort(sorts);

		List<BCiGridConfigFieldOTO> fields = Stream.of(

				getField(BCcgTOMetadata.BUDGET_ANALYSIS_BUDGET_ANALYSIS_ITEM_OTO.CAR_BRAND, true, 100),
				getField(BCcgTOMetadata.BUDGET_ANALYSIS_BUDGET_ANALYSIS_ITEM_OTO.YEAR, true, 110),
				getField(BCcgTOMetadata.BUDGET_ANALYSIS_BUDGET_ANALYSIS_ITEM_OTO.BUDGET_ANALYSIS_TYPE, true, 120),
				getField(BCcgTOMetadata.BUDGET_ANALYSIS_BUDGET_ANALYSIS_ITEM_OTO.BUDGET_ANALYSIS_NAME, true, 300),
				getField(BCcgTOMetadata.BUDGET_ANALYSIS_BUDGET_ANALYSIS_ITEM_OTO.CREATED_BY_USER_NAME, true, 200),
				getField(BCcgTOMetadata.BUDGET_ANALYSIS_BUDGET_ANALYSIS_ITEM_OTO.VISIBILITY_TYPE, true, 100),
				getField(BCcgTOMetadata.BUDGET_ANALYSIS_BUDGET_ANALYSIS_ITEM_OTO.VALID_SINCE, true, 130),
				getField(BCcgTOMetadata.BUDGET_ANALYSIS_BUDGET_ANALYSIS_ITEM_OTO.VALID_UNTIL, true, 130)

		).collect(Collectors.toList());

		gridConfig.setFields(fields);

		return gridConfig;
	}

	/**
	 * @return default filter configuration for disposition match grid
	 */
	private static BCigdGridConfigurationOTO createDefaultBaselineBudgetConfiguration() {
		BCigdGridConfigurationOTO gridConfig = createEmptyConfiguration();
		gridConfig.setName("Baseline budget configuration");

		// add active ascending by default
		List<BCiGridConfigSortOTO> sorts = new ArrayList<>();
		BCigdGridConfigSortOTO sort = new BCcgdGridConfigSortOTO();
		sort.setName(BCcgTOMetadata.BUDGET_BASELINE_BASELINE_BUDGET_ITEM_OTO.BASELINE_BUDGET_NAME);
		sort.setType(BCnSortType.ASC);
		sorts.add(sort);
		gridConfig.setSort(sorts);

		List<BCiGridConfigFieldOTO> fields = Stream.of(
				getField(BCcgTOMetadata.BUDGET_BASELINE_BASELINE_BUDGET_ITEM_OTO.BASELINE_BUDGET_NAME, true, 130),
				getField(BCcgTOMetadata.BUDGET_BASELINE_BASELINE_BUDGET_ITEM_OTO.CAR_BRAND, true, 130),
				getField(BCcgTOMetadata.BUDGET_BASELINE_BASELINE_BUDGET_ITEM_OTO.YEAR, true, 90),
				getField(BCcgTOMetadata.BUDGET_BASELINE_BASELINE_BUDGET_ITEM_OTO.VERSION_NUMBER, true, 130),
				getField(BCcgTOMetadata.BUDGET_BASELINE_BASELINE_BUDGET_ITEM_OTO.DESCRIPTION, true, 300)
		).collect(Collectors.toList());

		gridConfig.setFields(fields);

		return gridConfig;
	}

	/**
	 * @return default filter configuration for  grid
	 */
	private static BCigdGridConfigurationOTO createDefaultBudgetAnalysisAvailablePromoteActionDefaultConfiguration() {
		BCigdGridConfigurationOTO gridConfig = createEmptyConfiguration();
		gridConfig.setName("Budget Analysis Available Promote Action configuration");

		// add active ascending by default
		List<BCiGridConfigSortOTO> sorts = new ArrayList<>();
		BCigdGridConfigSortOTO sort = new BCcgdGridConfigSortOTO();
		sort.setName(BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_ITEM_OTO.PROMOTE_ACTION_NAME);
		sort.setType(BCnSortType.ASC);
		sorts.add(sort);
		gridConfig.setSort(sorts);

		List<BCiGridConfigFieldOTO> fields = Stream.of(
				getField(BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_ITEM_OTO.IS_SELECTED, true, 70),
				getField(BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_ITEM_OTO.PROMOTE_ACTION_NAME, true, 130),
				getField(BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_ITEM_OTO.PROMOTE_ACTION_CODE, true, 110),
				getField(BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_ITEM_OTO.YEAR, true, 70),
				getField(BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_ITEM_OTO.PROMOTE_ACTION_TYPE_GROUP_NAME, true, 140),
				getField(BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_ITEM_OTO.PROMOTE_ACTION_TYPE_NAME, true, 120),
				getField(BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_ITEM_OTO.DATA_SOURCE_TYPE, true, 140),
				getField(BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_ITEM_OTO.CUSTOMER_CATEGORY_STRUCTURE_NAME, true, 150),
				getField(BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_ITEM_OTO.SALES_TYPE, true, 130)
		).collect(Collectors.toList());

		gridConfig.setFields(fields);

		return gridConfig;
	}

	/**
	 * @return default filter configuration for  grid
	 */
	private static BCigdGridConfigurationOTO createDefaultTransportPlanningParameterDefaultConfiguration() {
		BCigdGridConfigurationOTO gridConfig = createEmptyConfiguration();
		gridConfig.setName("Transport Planning Parameter configuration");

		// add active ascending by default
		List<BCiGridConfigSortOTO> sorts = new ArrayList<>();
		BCigdGridConfigSortOTO sort = new BCcgdGridConfigSortOTO();
		sort.setName(BCcgTOMetadata.ADMIN_PLANNING_TRANSPORT_PLANNING_PARAMETER_ITEM_OTO.TRANSPORT_PLANNING_PARAMETER_CODE);
		sort.setType(BCnSortType.ASC);
		sorts.add(sort);
		gridConfig.setSort(sorts);

		List<BCiGridConfigFieldOTO> fields = Stream.of(
				getField(BCcgTOMetadata.ADMIN_PLANNING_TRANSPORT_PLANNING_PARAMETER_ITEM_OTO.TRANSPORT_PLANNING_PARAMETER_CODE, true, 80),
				getField(BCcgTOMetadata.ADMIN_PLANNING_TRANSPORT_PLANNING_PARAMETER_ITEM_OTO.CAR_MODEL_CODES, true, 240),
				getField(BCcgTOMetadata.ADMIN_PLANNING_TRANSPORT_PLANNING_PARAMETER_ITEM_OTO.TRANSSHIP_POINT_NAME, true, 100),
				getField(BCcgTOMetadata.ADMIN_PLANNING_TRANSPORT_PLANNING_PARAMETER_ITEM_OTO.TRANSIT_IN_DAYS, true, null),
				getField(BCcgTOMetadata.ADMIN_PLANNING_TRANSPORT_PLANNING_PARAMETER_ITEM_OTO.TRANSSHIP_IN_DAYS, true, null),
				getField(BCcgTOMetadata.ADMIN_PLANNING_TRANSPORT_PLANNING_PARAMETER_ITEM_OTO.TRANSIT_TO_DEALER_IN_DAYS, true, null),
				getField(BCcgTOMetadata.ADMIN_PLANNING_TRANSPORT_PLANNING_PARAMETER_ITEM_OTO.VALID_SINCE, true, 125),
				getField(BCcgTOMetadata.ADMIN_PLANNING_TRANSPORT_PLANNING_PARAMETER_ITEM_OTO.VALID_UNTIL, true, 125),
				getField(BCcgTOMetadata.ADMIN_PLANNING_TRANSPORT_PLANNING_PARAMETER_ITEM_OTO.CREATED_AT, true, 100),
				getField(BCcgTOMetadata.ADMIN_PLANNING_TRANSPORT_PLANNING_PARAMETER_ITEM_OTO.CREATED_BY_USER_NAME, true, 120),
				getField(BCcgTOMetadata.ADMIN_PLANNING_TRANSPORT_PLANNING_PARAMETER_ITEM_OTO.CHANGED_AT, true, 100),
				getField(BCcgTOMetadata.ADMIN_PLANNING_TRANSPORT_PLANNING_PARAMETER_ITEM_OTO.CHANGED_BY_USER_NAME, true, 120),
				getField(BCcgTOMetadata.ADMIN_PLANNING_TRANSPORT_PLANNING_PARAMETER_ITEM_OTO.ACTIVE, true, 70),
				getField(BCcgTOMetadata.ADMIN_PLANNING_TRANSPORT_PLANNING_PARAMETER_ITEM_OTO.IN_EFFECT, true, 70)
		).collect(Collectors.toList());

		gridConfig.setFields(fields);

		return gridConfig;
	}

	/**
	 * @return default filter configuration for  grid
	 */
	private static BCigdGridConfigurationOTO createDefaultCorrectionPlanningParameterConfiguration() {
		BCigdGridConfigurationOTO gridConfig = createEmptyConfiguration();
		gridConfig.setName("Correction Planning Parameter configuration");

		// add active ascending by default
		List<BCiGridConfigSortOTO> sorts = new ArrayList<>();
		BCigdGridConfigSortOTO sort = new BCcgdGridConfigSortOTO();
		sort.setName(BCcgTOMetadata.ADMIN_PLANNING_CORRECTION_PLANNING_PARAMETER_ITEM_OTO.CORRECTION_PLANNING_PARAMETER_CODE);
		sort.setType(BCnSortType.ASC);
		sorts.add(sort);
		gridConfig.setSort(sorts);

		List<BCiGridConfigFieldOTO> fields = Stream.of(
				getField(BCcgTOMetadata.ADMIN_PLANNING_CORRECTION_PLANNING_PARAMETER_ITEM_OTO.CORRECTION_PLANNING_PARAMETER_CODE, true, 100),
				getField(BCcgTOMetadata.ADMIN_PLANNING_CORRECTION_PLANNING_PARAMETER_ITEM_OTO.PARAMETER_DISCRIMINATOR, true, 170),
				getField(BCcgTOMetadata.ADMIN_PLANNING_CORRECTION_PLANNING_PARAMETER_ITEM_OTO.DISCRIMINATOR_CODES, true, 100),
				getField(BCcgTOMetadata.ADMIN_PLANNING_CORRECTION_PLANNING_PARAMETER_ITEM_OTO.PARAMETER_TYPE, true, 140),
				getField(BCcgTOMetadata.ADMIN_PLANNING_CORRECTION_PLANNING_PARAMETER_ITEM_OTO.CORRECTION_IN_DAYS, true, 130),
				getField(BCcgTOMetadata.ADMIN_PLANNING_CORRECTION_PLANNING_PARAMETER_ITEM_OTO.VALID_SINCE, true, 100),
				getField(BCcgTOMetadata.ADMIN_PLANNING_CORRECTION_PLANNING_PARAMETER_ITEM_OTO.VALID_UNTIL, true, 100),
				getField(BCcgTOMetadata.ADMIN_PLANNING_CORRECTION_PLANNING_PARAMETER_ITEM_OTO.CREATED_AT, true, 100),

				getField(BCcgTOMetadata.ADMIN_PLANNING_CORRECTION_PLANNING_PARAMETER_ITEM_OTO.CREATED_BY_USER_NAME, true, 120),
				getField(BCcgTOMetadata.ADMIN_PLANNING_CORRECTION_PLANNING_PARAMETER_ITEM_OTO.CHANGED_AT, true, 100),
				getField(BCcgTOMetadata.ADMIN_PLANNING_CORRECTION_PLANNING_PARAMETER_ITEM_OTO.CHANGED_BY_USER_NAME, true, 120),
				getField(BCcgTOMetadata.ADMIN_PLANNING_CORRECTION_PLANNING_PARAMETER_ITEM_OTO.ACTIVE, true, 60),
				getField(BCcgTOMetadata.ADMIN_PLANNING_CORRECTION_PLANNING_PARAMETER_ITEM_OTO.IN_EFFECT, true, 70)
		).collect(Collectors.toList());

		gridConfig.setFields(fields);

		return gridConfig;
	}

	/**
	 * @return default filter configuration for  grid
	 */
	private static BCigdGridConfigurationOTO createDefaultStockPlanningParameterDefaultConfiguration() {
		BCigdGridConfigurationOTO gridConfig = createEmptyConfiguration();
		gridConfig.setName("Stock Planning parameter configuration");

		// add active ascending by default
		List<BCiGridConfigSortOTO> sorts = new ArrayList<>();
		BCigdGridConfigSortOTO sort = new BCcgdGridConfigSortOTO();
		sort.setName(BCcgTOMetadata.ADMIN_PLANNING_STOCK_PLANNING_PARAMETER_ITEM_OTO.STOCK_PLANNING_PARAMETER_ID);
		sort.setType(BCnSortType.ASC);
		sorts.add(sort);
		gridConfig.setSort(sorts);

		List<BCiGridConfigFieldOTO> fields = Stream.of(
				getField(BCcgTOMetadata.ADMIN_PLANNING_STOCK_PLANNING_PARAMETER_ITEM_OTO.STOCK_PLANNING_PARAMETER_CODE, true, 100),
				getField(BCcgTOMetadata.ADMIN_PLANNING_STOCK_PLANNING_PARAMETER_ITEM_OTO.CUSTOMER_CATEGORY_CODES, true, 250),
				getField(BCcgTOMetadata.ADMIN_PLANNING_STOCK_PLANNING_PARAMETER_ITEM_OTO.CAR_MODEL_CODES, true, 150),
				getField(BCcgTOMetadata.ADMIN_PLANNING_STOCK_PLANNING_PARAMETER_ITEM_OTO.STOCK_IN_DAYS, true, 100),
				getField(BCcgTOMetadata.ADMIN_PLANNING_STOCK_PLANNING_PARAMETER_ITEM_OTO.VALID_SINCE, true, 150),
				getField(BCcgTOMetadata.ADMIN_PLANNING_STOCK_PLANNING_PARAMETER_ITEM_OTO.VALID_UNTIL, true, 150),
				getField(BCcgTOMetadata.ADMIN_PLANNING_STOCK_PLANNING_PARAMETER_ITEM_OTO.CREATED_AT, true, 100),
				getField(BCcgTOMetadata.ADMIN_PLANNING_STOCK_PLANNING_PARAMETER_ITEM_OTO.CREATED_BY_USER_NAME, true, 150),
				getField(BCcgTOMetadata.ADMIN_PLANNING_STOCK_PLANNING_PARAMETER_ITEM_OTO.CHANGED_AT, true, 100),
				getField(BCcgTOMetadata.ADMIN_PLANNING_STOCK_PLANNING_PARAMETER_ITEM_OTO.CHANGED_BY_USER_NAME, true, 150),
				getField(BCcgTOMetadata.ADMIN_PLANNING_STOCK_PLANNING_PARAMETER_ITEM_OTO.ACTIVE, true, 70),
				getField(BCcgTOMetadata.ADMIN_PLANNING_STOCK_PLANNING_PARAMETER_ITEM_OTO.IN_EFFECT, true, 70)
		).collect(Collectors.toList());

		gridConfig.setFields(fields);

		return gridConfig;
	}

	/**
	 * @return default filter configuration for promoteAction Document List
	 */
	private static BCigdGridConfigurationOTO createDefaultCarListConfiguration() {

		BCigdGridConfigurationOTO gridConfig = createEmptyConfiguration();
		gridConfig.setName("PromoteAction Document List configuration");

		// add active ascending by default
		List<BCiGridConfigSortOTO> sorts = new ArrayList<>();
		BCigdGridConfigSortOTO sort = new BCcgdGridConfigSortOTO();
		sort.setName(BCcgTOMetadata.CAR_CAR_ITEM_OTO.COMMISSION_NUMBER);
		sort.setType(BCnSortType.ASC);
		sorts.add(sort);
		gridConfig.setSort(sorts);

		List<BCiGridConfigFieldOTO> fields = Stream.of(
				getField(BCcgTOMetadata.CAR_CAR_ITEM_OTO.IS_SELECTED, true, 40),
				getField(BCcgTOMetadata.CAR_CAR_ITEM_OTO.VIN, true, 150),
				getField(BCcgTOMetadata.CAR_CAR_ITEM_OTO.COMMISSION_NUMBER, true, 100),
				getField(BCcgTOMetadata.CAR_CAR_ITEM_OTO.COMMISSION_YEAR, true, 80),
				getField(BCcgTOMetadata.CAR_CAR_ITEM_OTO.CAR_BRAND, true, 100),
				getField(BCcgTOMetadata.CAR_CAR_ITEM_OTO.CAR_LINE_CODE, true, 100),
				getField(BCcgTOMetadata.CAR_CAR_ITEM_OTO.CAR_LINE_NAME, true, 100),
				getField(BCcgTOMetadata.CAR_CAR_ITEM_OTO.CAR_MODEL_CODE, true, 100),
				getField(BCcgTOMetadata.CAR_CAR_ITEM_OTO.CAR_MODEL_NAME, true, 320),
				getField(BCcgTOMetadata.CAR_CAR_ITEM_OTO.ASSIGNED_TO_CUSTOMER, true, 80),
				getField(BCcgTOMetadata.CAR_CAR_ITEM_OTO.CUSTOMER_CATEGORY_CODE, true, 120),
				getField(BCcgTOMetadata.CAR_CAR_ITEM_OTO.SELLING_DEALER_NUMBER, true, 100),
				getField(BCcgTOMetadata.CAR_CAR_ITEM_OTO.DELIVERY_DEALER_NUMBER, true, 100),
				getField(BCcgTOMetadata.CAR_CAR_ITEM_OTO.SUPPLIER_DEALER_NUMBER, true, 100),
				getField(BCcgTOMetadata.CAR_CAR_ITEM_OTO.RESERVED_BY_SEAT, true, 80),
				getField(BCcgTOMetadata.CAR_CAR_ITEM_OTO.TRANSSHIP_POINT_NAME, true, 120),
				getField(BCcgTOMetadata.CAR_CAR_ITEM_OTO.PRODUCTION_DATE, true, 100),
				getField(BCcgTOMetadata.CAR_CAR_ITEM_OTO.PRODUCTION_WEEK, true, 100),
				getField(BCcgTOMetadata.CAR_CAR_ITEM_OTO.PRODUCED, true, 80),
				getField(BCcgTOMetadata.CAR_CAR_ITEM_OTO.PROCESSING_TYPE_CODE, true, 140),
				getField(BCcgTOMetadata.CAR_CAR_ITEM_OTO.CAR_STATUS_NAME, true, 130),
				getField(BCcgTOMetadata.CAR_CAR_ITEM_OTO.CAR_NADIN_ACTION_CODES, true, 140),
				getField(BCcgTOMetadata.CAR_CAR_ITEM_OTO.CALCULATED_TRANSSHIP_POINT_ARRIVAL_DATE, true, 100),
				getField(BCcgTOMetadata.CAR_CAR_ITEM_OTO.PLANNED_TRANSSHIP_POINT_ARRIVAL_DATE, true, 100),
				getField(BCcgTOMetadata.CAR_CAR_ITEM_OTO.ACTUAL_TRANSSHIP_POINT_ARRIVAL_DATE, true, 100),
				getField(BCcgTOMetadata.CAR_CAR_ITEM_OTO.CORRECTED_ACTUAL_TRANSSHIP_POINT_ARRIVAL_DATE, true, 100),
				getField(BCcgTOMetadata.CAR_CAR_ITEM_OTO.CURRENT_TRANSSHIP_POINT_ARRIVAL_DATE, true, 100),
				getField(BCcgTOMetadata.CAR_CAR_ITEM_OTO.CALCULATED_TRANSSHIP_POINT_DEPARTURE_DATE, true, 100),
				getField(BCcgTOMetadata.CAR_CAR_ITEM_OTO.PLANNED_TRANSSHIP_POINT_DEPARTURE_DATE, true, 100),
				getField(BCcgTOMetadata.CAR_CAR_ITEM_OTO.ACTUAL_TRANSSHIP_POINT_DEPARTURE_DATE, true, 100),
				getField(BCcgTOMetadata.CAR_CAR_ITEM_OTO.CORRECTED_ACTUAL_TRANSSHIP_POINT_DEPARTURE_DATE, true, 100),
				getField(BCcgTOMetadata.CAR_CAR_ITEM_OTO.CURRENT_TRANSSHIP_POINT_DEPARTURE_DATE, true, 100),
				getField(BCcgTOMetadata.CAR_CAR_ITEM_OTO.ORDER_DATE, true, 100),
				getField(BCcgTOMetadata.CAR_CAR_ITEM_OTO.INVOICE_DATE, true, 100),
				getField(BCcgTOMetadata.CAR_CAR_ITEM_OTO.CALCULATED_STOCK_ARRIVAL_DATE, true, 100),
				getField(BCcgTOMetadata.CAR_CAR_ITEM_OTO.PLANNED_STOCK_ARRIVAL_DATE, true, 100),
				getField(BCcgTOMetadata.CAR_CAR_ITEM_OTO.ACTUAL_STOCK_ARRIVAL_DATE, true, 100),
				getField(BCcgTOMetadata.CAR_CAR_ITEM_OTO.CORRECTED_ACTUAL_STOCK_ARRIVAL_DATE, true, 100),
				getField(BCcgTOMetadata.CAR_CAR_ITEM_OTO.CURRENT_STOCK_ARRIVAL_DATE, true, 100),
				getField(BCcgTOMetadata.CAR_CAR_ITEM_OTO.CALCULATED_CUSTOMER_DELIVERY_DATE, true, 100),
				getField(BCcgTOMetadata.CAR_CAR_ITEM_OTO.EXPECTED_CUSTOMER_DELIVERY_DATE, true, 100),
				getField(BCcgTOMetadata.CAR_CAR_ITEM_OTO.PLANNED_CUSTOMER_DELIVERY_DATE, true, 100),
				getField(BCcgTOMetadata.CAR_CAR_ITEM_OTO.REPORTED_CUSTOMER_DELIVERY_DATE, true, 100),
				getField(BCcgTOMetadata.CAR_CAR_ITEM_OTO.ACTUAL_CUSTOMER_DELIVERY_DATE, true, 100),
				getField(BCcgTOMetadata.CAR_CAR_ITEM_OTO.CURRENT_CUSTOMER_DELIVERY_DATE, true, 100)
		).collect(Collectors.toList());

		gridConfig.setFields(fields);

		return gridConfig;
	}

	/**
	 * @return default Car Model List filter configuration
	 */
	private static BCigdGridConfigurationOTO createDefaultCarModelConfiguration() {

		BCigdGridConfigurationOTO gridConfig = createEmptyConfiguration();
		gridConfig.setName("Car Model List configuration");

		// add active ascending by default
		List<BCiGridConfigSortOTO> sorts = new ArrayList<>();
		BCigdGridConfigSortOTO sort = new BCcgdGridConfigSortOTO();
		sort.setName(BCcgTOMetadata.ADMIN_CAR_CAR_MODEL_ITEM_OTO.CAR_BRAND);
		sort.setType(BCnSortType.ASC);
		sorts.add(sort);
		gridConfig.setSort(sorts);

		List<BCiGridConfigFieldOTO> fields = Stream.of(
				getField(BCcgTOMetadata.ADMIN_CAR_CAR_MODEL_ITEM_OTO.ACTIVE, true, 100),
				getField(BCcgTOMetadata.ADMIN_CAR_CAR_MODEL_ITEM_OTO.CAR_BRAND, true, 120),
				getField(BCcgTOMetadata.ADMIN_CAR_CAR_MODEL_ITEM_OTO.CAR_MODEL_CODE, true, 150),
				getField(BCcgTOMetadata.ADMIN_CAR_CAR_MODEL_ITEM_OTO.CAR_MODEL_NAME, true, 320),
				getField(BCcgTOMetadata.ADMIN_CAR_CAR_MODEL_ITEM_OTO.USED, true, 220),
				getField(BCcgTOMetadata.ADMIN_CAR_CAR_MODEL_ITEM_OTO.CREATED_AT, true, 150),
				getField(BCcgTOMetadata.ADMIN_CAR_CAR_MODEL_ITEM_OTO.CREATED_BY_USER_NAME, true, 200),
				getField(BCcgTOMetadata.ADMIN_CAR_CAR_MODEL_ITEM_OTO.CHANGED_AT, true, 150),
				getField(BCcgTOMetadata.ADMIN_CAR_CAR_MODEL_ITEM_OTO.CHANGED_BY_USER_NAME, true, 200)
		).collect(Collectors.toList());

		gridConfig.setFields(fields);

		return gridConfig;
	}

	/**
	 * @return default Car Model Set List filter configuration
	 */
	private static BCigdGridConfigurationOTO createDefaultCarModelSetConfiguration() {

		BCigdGridConfigurationOTO gridConfig = createEmptyConfiguration();
		gridConfig.setName("Car Model Set List configuration");

		// add active ascending by default
		List<BCiGridConfigSortOTO> sorts = new ArrayList<>();
		BCigdGridConfigSortOTO sort = new BCcgdGridConfigSortOTO();
		sort.setName(BCcgTOMetadata.ADMIN_CAR_CAR_MODEL_SET_ITEM_OTO.PLANNING_INSTRUMENT_TYPE);
		sort.setType(BCnSortType.ASC);
		sorts.add(sort);
		gridConfig.setSort(sorts);

		List<BCiGridConfigFieldOTO> fields = Stream.of(
				getField(BCcgTOMetadata.ADMIN_CAR_CAR_MODEL_SET_ITEM_OTO.ACTIVE, true, 100),
				getField(BCcgTOMetadata.ADMIN_CAR_CAR_MODEL_SET_ITEM_OTO.YEAR, true, 100),
				getField(BCcgTOMetadata.ADMIN_CAR_CAR_MODEL_SET_ITEM_OTO.PLANNING_INSTRUMENT_TYPE, true, 300),
				getField(BCcgTOMetadata.ADMIN_CAR_CAR_MODEL_SET_ITEM_OTO.USED, true, 100),
				getField(BCcgTOMetadata.ADMIN_CAR_CAR_MODEL_SET_ITEM_OTO.CREATED_AT, true, 150),
				getField(BCcgTOMetadata.ADMIN_CAR_CAR_MODEL_SET_ITEM_OTO.CREATED_BY_USER_NAME, true, 200),
				getField(BCcgTOMetadata.ADMIN_CAR_CAR_MODEL_SET_ITEM_OTO.CHANGED_AT, true, 150),
				getField(BCcgTOMetadata.ADMIN_CAR_CAR_MODEL_SET_ITEM_OTO.CHANGED_BY_USER_NAME, true, 200)
		).collect(Collectors.toList());

		gridConfig.setFields(fields);

		return gridConfig;
	}

	/**
	 * @return default filter configuration
	 */
	private static BCigdGridConfigurationOTO createDefaultTocTextBlockConfiguration() {

		BCigdGridConfigurationOTO gridConfig = createEmptyConfiguration();
		gridConfig.setName("Toc Text Block list configuration");

		// add active ascending by default
		List<BCiGridConfigSortOTO> sorts = new ArrayList<>();
		BCigdGridConfigSortOTO sort = new BCcgdGridConfigSortOTO();
		sort.setName(BCcgTOMetadata.PLANNING_MONETARY_ACTION_TOC_TEXT_BLOCK_ITEM_OTO.TOC_CATEGORY_NAME);
		sort.setType(BCnSortType.ASC);
		sorts.add(sort);
		gridConfig.setSort(sorts);

		List<BCiGridConfigFieldOTO> fields = Stream.of(
				getField(BCcgTOMetadata.PLANNING_MONETARY_ACTION_TOC_TEXT_BLOCK_ITEM_OTO.ACTIVE, true, 80),
				getField(BCcgTOMetadata.PLANNING_MONETARY_ACTION_TOC_TEXT_BLOCK_ITEM_OTO.TOC_CATEGORY_NAME, true, 220),
				getField(BCcgTOMetadata.PLANNING_MONETARY_ACTION_TOC_TEXT_BLOCK_ITEM_OTO.TOC_TEXT_BLOCK_CODE, true, 180),
				getField(BCcgTOMetadata.PLANNING_MONETARY_ACTION_TOC_TEXT_BLOCK_ITEM_OTO.PLAIN_TEXT, true, 240),
				getField(BCcgTOMetadata.PLANNING_MONETARY_ACTION_TOC_TEXT_BLOCK_ITEM_OTO.IS_IMPORTANT, true, 100),
				getField(BCcgTOMetadata.PLANNING_MONETARY_ACTION_TOC_TEXT_BLOCK_ITEM_OTO.FOR_INTERNAL, true, 100),
				getField(BCcgTOMetadata.PLANNING_MONETARY_ACTION_TOC_TEXT_BLOCK_ITEM_OTO.FOR_DEALER, true, 100),
				getField(BCcgTOMetadata.PLANNING_MONETARY_ACTION_TOC_TEXT_BLOCK_ITEM_OTO.FOR_CUSTOMER, true, 120),
				getField(BCcgTOMetadata.PLANNING_MONETARY_ACTION_TOC_TEXT_BLOCK_ITEM_OTO.KEYWORD, true, 140),
				getField(BCcgTOMetadata.PLANNING_MONETARY_ACTION_TOC_TEXT_BLOCK_ITEM_OTO.USED, true, 120),
				getField(BCcgTOMetadata.PLANNING_MONETARY_ACTION_TOC_TEXT_BLOCK_ITEM_OTO.CREATED_AT, true, 140),
				getField(BCcgTOMetadata.PLANNING_MONETARY_ACTION_TOC_TEXT_BLOCK_ITEM_OTO.CREATED_BY_USER_NAME, true, 140),
				getField(BCcgTOMetadata.PLANNING_MONETARY_ACTION_TOC_TEXT_BLOCK_ITEM_OTO.CHANGED_AT, true, 140),
				getField(BCcgTOMetadata.PLANNING_MONETARY_ACTION_TOC_TEXT_BLOCK_ITEM_OTO.CHANGED_BY_USER_NAME, true, 140)
		).collect(Collectors.toList());

		gridConfig.setFields(fields);

		return gridConfig;
	}

	/**
	 * @return default filter configuration
	 */
	private static BCigdGridConfigurationOTO createDefaultPromoteActionAvailableTocTextConfiguration() {

		BCigdGridConfigurationOTO gridConfig = createEmptyConfiguration();
		gridConfig.setName("Promote Action Available Toc Text Block list configuration");

		// add active ascending by default
		List<BCiGridConfigSortOTO> sorts = new ArrayList<>();
		BCigdGridConfigSortOTO sort = new BCcgdGridConfigSortOTO();
		sort.setName(BCcgTOMetadata.PLANNING_MONETARY_ACTION_TOC_TEXT_BLOCK_ITEM_OTO.TOC_CATEGORY_NAME);
		sort.setType(BCnSortType.ASC);
		sorts.add(sort);
		gridConfig.setSort(sorts);

		List<BCiGridConfigFieldOTO> fields = Stream.of(
				getField(BCcgTOMetadata.PLANNING_MONETARY_ACTION_TOC_TEXT_BLOCK_ITEM_OTO.IS_SELECTED, true, 100),
				getField(BCcgTOMetadata.PLANNING_MONETARY_ACTION_TOC_TEXT_BLOCK_ITEM_OTO.ACTIVE, true, 100),
				getField(BCcgTOMetadata.PLANNING_MONETARY_ACTION_TOC_TEXT_BLOCK_ITEM_OTO.TOC_CATEGORY_NAME, true, 200),
				getField(BCcgTOMetadata.PLANNING_MONETARY_ACTION_TOC_TEXT_BLOCK_ITEM_OTO.TOC_TEXT_BLOCK_CODE, true, 180),
				getField(BCcgTOMetadata.PLANNING_MONETARY_ACTION_TOC_TEXT_BLOCK_ITEM_OTO.PLAIN_TEXT, true, 240),
				getField(BCcgTOMetadata.PLANNING_MONETARY_ACTION_TOC_TEXT_BLOCK_ITEM_OTO.FOR_INTERNAL, true, 100),
				getField(BCcgTOMetadata.PLANNING_MONETARY_ACTION_TOC_TEXT_BLOCK_ITEM_OTO.FOR_DEALER, true, 100),
				getField(BCcgTOMetadata.PLANNING_MONETARY_ACTION_TOC_TEXT_BLOCK_ITEM_OTO.FOR_CUSTOMER, true, 100),
				getField(BCcgTOMetadata.PLANNING_MONETARY_ACTION_TOC_TEXT_BLOCK_ITEM_OTO.KEYWORD, true, 140),
				getField(BCcgTOMetadata.PLANNING_MONETARY_ACTION_TOC_TEXT_BLOCK_ITEM_OTO.USED, true, 100),
				getField(BCcgTOMetadata.PLANNING_MONETARY_ACTION_TOC_TEXT_BLOCK_ITEM_OTO.CREATED_AT, true, 140),
				getField(BCcgTOMetadata.PLANNING_MONETARY_ACTION_TOC_TEXT_BLOCK_ITEM_OTO.CREATED_BY_USER_NAME, true, 140),
				getField(BCcgTOMetadata.PLANNING_MONETARY_ACTION_TOC_TEXT_BLOCK_ITEM_OTO.CHANGED_AT, true, 140),
				getField(BCcgTOMetadata.PLANNING_MONETARY_ACTION_TOC_TEXT_BLOCK_ITEM_OTO.CHANGED_BY_USER_NAME, true, 140)
		).collect(Collectors.toList());

		gridConfig.setFields(fields);

		return gridConfig;
	}

	/**
	 * @return default Customer Category Structure  configuration
	 */
	private static BCigdGridConfigurationOTO createDefaultCustomerCategoryStructureConfiguration() {

		BCigdGridConfigurationOTO gridConfig = createEmptyConfiguration();
		gridConfig.setName("Customer Category Structure List configuration");

		// add active ascending by default

		List<BCiGridConfigSortOTO> sorts = new ArrayList<>();
		BCigdGridConfigSortOTO sort = new BCcgdGridConfigSortOTO();
		sort.setName(BCcgTOMetadata.ADMIN_CUSTOMER_CUSTOMER_CATEGORY_STRUCTURE_ITEM_OTO.CUSTOMER_CATEGORY_STRUCTURE_CODE);
		sort.setType(BCnSortType.ASC);
		sorts.add(sort);
		gridConfig.setSort(sorts);

		List<BCiGridConfigFieldOTO> fields = Stream.of(
				getField(BCcgTOMetadata.ADMIN_CUSTOMER_CUSTOMER_CATEGORY_STRUCTURE_ITEM_OTO.ACTIVE, true, 100),
				getField(BCcgTOMetadata.ADMIN_CUSTOMER_CUSTOMER_CATEGORY_STRUCTURE_ITEM_OTO.CUSTOMER_STRUCTURE_VERSION, true, 220),
				getField(BCcgTOMetadata.ADMIN_CUSTOMER_CUSTOMER_CATEGORY_STRUCTURE_ITEM_OTO.CUSTOMER_CATEGORY_STRUCTURE_STATE, true, 220),
				getField(BCcgTOMetadata.ADMIN_CUSTOMER_CUSTOMER_CATEGORY_STRUCTURE_ITEM_OTO.VALID_SINCE, true, 150),
				getField(BCcgTOMetadata.ADMIN_CUSTOMER_CUSTOMER_CATEGORY_STRUCTURE_ITEM_OTO.VALID_UNTIL, true, 150),
				getField(BCcgTOMetadata.ADMIN_CUSTOMER_CUSTOMER_CATEGORY_STRUCTURE_ITEM_OTO.CREATED_BY_USER_NAME, true, 200),
				getField(BCcgTOMetadata.ADMIN_CUSTOMER_CUSTOMER_CATEGORY_STRUCTURE_ITEM_OTO.CREATED_AT, true, 150),
				getField(BCcgTOMetadata.ADMIN_CUSTOMER_CUSTOMER_CATEGORY_STRUCTURE_ITEM_OTO.CHANGED_BY_USER_NAME, true, 200),
				getField(BCcgTOMetadata.ADMIN_CUSTOMER_CUSTOMER_CATEGORY_STRUCTURE_ITEM_OTO.CHANGED_AT, true, 150)
		).collect(Collectors.toList());

		gridConfig.setFields(fields);

		return gridConfig;
	}

	/**
	 * @return default Toc Text Block Promote Action configuration
	 */
	private static BCiGridConfigurationOTO createDefaultTocTextBlockPromoteActionConfiguration() {
		BCigdGridConfigurationOTO gridConfig = createEmptyConfiguration();
		gridConfig.setName("Toc Text Block Promote Action configuration");

		// add active ascending by default
		List<BCiGridConfigSortOTO> sorts = new ArrayList<>();
		BCigdGridConfigSortOTO sort = new BCcgdGridConfigSortOTO();
		sort.setName(BCcgTOMetadata.PLANNING_MONETARY_ACTION_TOC_TEXT_BLOCK_PROMOTE_ACTION_ITEM_OTO.PROMOTE_ACTION_NAME);
		sort.setType(BCnSortType.ASC);
		sorts.add(sort);
		gridConfig.setSort(sorts);

		List<BCiGridConfigFieldOTO> fields = Stream.of(
				getField(BCcgTOMetadata.PLANNING_MONETARY_ACTION_TOC_TEXT_BLOCK_PROMOTE_ACTION_ITEM_OTO.PROMOTE_ACTION_NAME, true, 220),
				getField(BCcgTOMetadata.PLANNING_MONETARY_ACTION_TOC_TEXT_BLOCK_PROMOTE_ACTION_ITEM_OTO.PROMOTE_ACTION_CODE, true, 220),
				getField(BCcgTOMetadata.PLANNING_MONETARY_ACTION_TOC_TEXT_BLOCK_PROMOTE_ACTION_ITEM_OTO.PROMOTE_ACTION_VERSION_STATE, true, 220),
				getField(BCcgTOMetadata.PLANNING_MONETARY_ACTION_TOC_TEXT_BLOCK_PROMOTE_ACTION_ITEM_OTO.VERSION_NUMBER, true, 100),
				getField(BCcgTOMetadata.PLANNING_MONETARY_ACTION_TOC_TEXT_BLOCK_PROMOTE_ACTION_ITEM_OTO.YEAR, true, 150)
		).collect(Collectors.toList());

		gridConfig.setFields(fields);

		return gridConfig;
	}
}
