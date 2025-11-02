package com.bcpraha.prj.sdsc.pl.grid;

import java.util.AbstractMap.SimpleEntry;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Supplier;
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
import com.bcpraha.prj.sdsc.bl.common.grid.BCnAcceptedPrizeGridViewType;
import com.bcpraha.prj.sdsc.bl.common.grid.BCnCompetitionSaleRegistrationGridViewType;
import com.bcpraha.prj.sdsc.bl.common.grid.BCnDistrictRankingGridViewType;
import com.bcpraha.prj.sdsc.bl.common.grid.BCnHighlightGridViewType;
import com.bcpraha.prj.sdsc.bl.common.grid.BCnMailingListGridViewType;
import com.bcpraha.prj.sdsc.bl.common.grid.BCnNewPrizeGridViewType;
import com.bcpraha.prj.sdsc.bl.common.grid.BCnPrizeGridViewType;
import com.bcpraha.prj.sdsc.bl.common.grid.BCnRefusedPrizeGridViewType;
import com.bcpraha.prj.sdsc.bl.common.grid.BCnRegionRankingGridViewType;
import com.bcpraha.prj.sdsc.bl.common.grid.BCnSaleRegistrationGridViewType;
import com.bcpraha.prj.sdsc.bl.common.grid.BCnSalesmanRankingGridViewType;
import com.bcpraha.prj.sdsc.bl.common.grid.BCnUserAccountGroupGridViewType;
import com.bcpraha.prj.sdsc.bl.common.grid.BCnUserGridViewType;
import com.bcpraha.prj.sdsc.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.sdsc.bl.facade.to.common.metadata.BCcgFacadeTOMetadata;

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
					entry(BCnSalesmanRankingGridViewType.class, BCsSimpleConfigurationStorage::createDefaultSalesmanRankingGridConfiguration),
					entry(BCnSaleRegistrationGridViewType.class, BCsSimpleConfigurationStorage::createDefaultSaleRegistrationGridConfiguration),
					entry(BCnDistrictRankingGridViewType.class, BCsSimpleConfigurationStorage::createDefaultDistrictRankingGridConfiguration),
					entry(BCnRegionRankingGridViewType.class, BCsSimpleConfigurationStorage::createDefaultRegionRankingGridConfiguration),
					entry(BCnHighlightGridViewType.class, BCsSimpleConfigurationStorage::createDefaultHighlightGridConfiguration),
					entry(BCnUserGridViewType.class, BCsSimpleConfigurationStorage::createDefaultUserGridConfiguration),
					entry(BCnUserAccountGroupGridViewType.class, BCsSimpleConfigurationStorage::createDefaultUserAccountGroupGridConfiguration),
					entry(BCnPrizeGridViewType.class, BCsSimpleConfigurationStorage::createDefaultPrizeGridConfiguration),
					entry(
							BCnNewPrizeGridViewType.class,
							BCsSimpleConfigurationStorage::createDefaultNewPrizeGridConfiguration),
					entry(BCnRefusedPrizeGridViewType.class, BCsSimpleConfigurationStorage::createDefaultRefusedPrizeGridConfiguration),
					entry(
							BCnCompetitionSaleRegistrationGridViewType.class,
							BCsSimpleConfigurationStorage::createDefaultCompetitionSaleRegistrationGridConfiguration),
					entry(BCnAcceptedPrizeGridViewType.class, BCsSimpleConfigurationStorage::createDefaultAcceptedPrizeGridConfiguration),
					entry(BCnMailingListGridViewType.class, BCsSimpleConfigurationStorage::createDefaultMailingListGridConfiguration)

			).collect(
					HashMap::new,
					(aResult, aEntry) -> Stream.of(aEntry.getKey().getEnumConstants()).forEach(e -> aResult.put(e, aEntry.getValue())),
					BCsSimpleConfigurationStorage::putAll),

//			Stream.of(
//					// Specific configurations for particular view type constants go here
//					entry(BCnSalesmanRankingGridViewType.DEFAULT, BCsSimpleConfigurationStorage::createDefaultSalesmanRankingGridConfiguration)
//
//			).collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue))

			Collections.emptyMap()

	));



	/**
	 * @return the new storage
	 */
	public static Map<BCiGridViewType, Supplier<BCiGridConfigurationOTO>> getStorage() {
		return STORAGE;
	}

	private static <K extends BCiGridViewType> Map.Entry<Class<K>, Supplier<BCiGridConfigurationOTO>> entry(
			Class<K> aKey,
			Supplier<BCiGridConfigurationOTO> aValue) {
		return new SimpleEntry<>(aKey, aValue);
	}

	private static Map.Entry<BCiGridViewType, Supplier<BCiGridConfigurationOTO>> entry(
			BCiGridViewType aKey,
			Supplier<BCiGridConfigurationOTO> aValue) {
		return new SimpleEntry<>(aKey, aValue);
	}

	private static <K, V, T extends Map<K, V>> T putAll(T aM1, T aM2) {
		aM1.putAll(aM2);
		return aM1;
	}

	private static BCigdGridConfigFieldOTO getField(String aName, Boolean aSelected, Integer aWidth) {
		BCigdGridConfigFieldOTO field = new BCcgdGridConfigFieldOTO();
		field.setName(aName);
		field.setIsSelected(aSelected);
		field.setWidth(aWidth);
		return field;
	}

	private static void convertToFields(List<BCiGridConfigFieldOTO> aFields, Object[][] aFieldArray) {
		for (Object[] origField : aFieldArray) {
			BCigdGridConfigFieldOTO field = new BCcgdGridConfigFieldOTO();
			field.setName((String) origField[0]);
			field.setIsSelected((Boolean) origField[1]);
			field.setWidth((Integer) origField[2]);
			aFields.add(field);
		}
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
	 * @return default configuration for SalesmanRankingGrid
	 */
	private static BCiGridConfigurationOTO createDefaultSalesmanRankingGridConfiguration() {

		BCigdGridConfigurationOTO gridConfig = createEmptyConfiguration();
		gridConfig.setName("SalesmanRankingGrid default configuration");

		// add active descending by default
		List<BCiGridConfigSortOTO> sorts = new ArrayList<>();
		BCigdGridConfigSortOTO sort = new BCcgdGridConfigSortOTO();
		sort.setName(BCcgFacadeTOMetadata.COMPETITION_RANKING_SALESMAN_RANKING_ITEM_OTO.POSITION);
		sort.setType(BCnSortType.ASC);
		sorts.add(sort);
		gridConfig.setSort(sorts);

		List<BCiGridConfigFieldOTO> fields = new ArrayList<>();
		gridConfig.setFields(fields);

		Object[][] fieldArray = new Object[][] {
				{ BCcgFacadeTOMetadata.COMPETITION_RANKING_SALESMAN_RANKING_ITEM_OTO.POSITION, true, null },
				{ BCcgFacadeTOMetadata.COMPETITION_RANKING_SALESMAN_RANKING_ITEM_OTO.SALESMAN_STATUS, true, null },
				{ BCcgFacadeTOMetadata.COMPETITION_RANKING_SALESMAN_RANKING_ITEM_OTO.AGREEMENT_ACCEPTED, true, null },
				{ BCcgFacadeTOMetadata.COMPETITION_RANKING_SALESMAN_RANKING_ITEM_OTO.FIRST_NAME, true, null },
				{ BCcgFacadeTOMetadata.COMPETITION_RANKING_SALESMAN_RANKING_ITEM_OTO.LAST_NAME, true, null },
				{ BCcgFacadeTOMetadata.COMPETITION_RANKING_SALESMAN_RANKING_ITEM_OTO.DEALER_NUMBER, true, null },
				{ BCcgFacadeTOMetadata.COMPETITION_RANKING_SALESMAN_RANKING_ITEM_OTO.DEALER_NAME, true, null },
				{ BCcgFacadeTOMetadata.COMPETITION_RANKING_SALESMAN_RANKING_ITEM_OTO.REGION_NAME, true, null },
				{ BCcgFacadeTOMetadata.COMPETITION_RANKING_SALESMAN_RANKING_ITEM_OTO.DISTRICT_NAME, true, null },
				{ BCcgFacadeTOMetadata.COMPETITION_RANKING_SALESMAN_RANKING_ITEM_OTO.SALES_COUNT, true, null },
				{ BCcgFacadeTOMetadata.COMPETITION_RANKING_SALESMAN_RANKING_ITEM_OTO.SALES_POINTS, true, null },
				{ BCcgFacadeTOMetadata.COMPETITION_RANKING_SALESMAN_RANKING_ITEM_OTO.TOTAL_COINS, true, null },
				{ BCcgFacadeTOMetadata.COMPETITION_RANKING_SALESMAN_RANKING_ITEM_OTO.TROPHY_POINTS, true, null },
				{ BCcgFacadeTOMetadata.COMPETITION_RANKING_SALESMAN_RANKING_ITEM_OTO.TOTAL_POINTS, true, null }
		};

		convertToFields(fields, fieldArray);
		return gridConfig;
	}

	/**
	 * @return default configuration for SaleRegistrationGrid
	 */
	private static BCiGridConfigurationOTO createDefaultSaleRegistrationGridConfiguration() {

		BCigdGridConfigurationOTO gridConfig = createEmptyConfiguration();
		gridConfig.setName("Sale Registration grid default configuration");

		// add active descending by default
		List<BCiGridConfigSortOTO> sorts = new ArrayList<>();
		BCigdGridConfigSortOTO sort = new BCcgdGridConfigSortOTO();
		sort.setName(BCcgTOMetadata.SALES_SALE_REGISTRATION_ITEM_OTO.REGISTRATION_DATE);
		sort.setType(BCnSortType.DESC);
		sorts.add(sort);
		gridConfig.setSort(sorts);

		List<BCiGridConfigFieldOTO> fields = new ArrayList<>();
		gridConfig.setFields(fields);

		Object[][] fieldArray = new Object[][] {
				{ BCcgTOMetadata.SALES_SALE_REGISTRATION_ITEM_OTO.CAR_TYPE, false, null },
				{ BCcgTOMetadata.SALES_SALE_REGISTRATION_ITEM_OTO.COMMISSION_NUMBER, true, null },
				{ BCcgTOMetadata.SALES_SALE_REGISTRATION_ITEM_OTO.COMMISSION_YEAR, true, null },
				{ BCcgTOMetadata.SALES_SALE_REGISTRATION_ITEM_OTO.REGISTRATION_DATE, true, null },
				{ BCcgTOMetadata.SALES_SALE_REGISTRATION_ITEM_OTO.CUSTOMER_NAME, true, null },
				{ BCcgTOMetadata.SALES_SALE_REGISTRATION_ITEM_OTO.CUSTOMER_CATEGORY, true, null },
				{ BCcgTOMetadata.SALES_SALE_REGISTRATION_ITEM_OTO.VIN, true, null },
				{ BCcgTOMetadata.SALES_SALE_REGISTRATION_ITEM_OTO.CAR_MODEL_CODE, true, null },
				{ BCcgTOMetadata.SALES_SALE_REGISTRATION_ITEM_OTO.CAR_BRAND, true, null },
				//{ BCcgTOMetadata.SALES_SALE_REGISTRATION_ITEM_OTO.CAR_MODEL_NAME, true, null },   //PDA: not used in Club application
				//{ BCcgTOMetadata.SALES_SALE_REGISTRATION_ITEM_OTO.CAR_LINE_NAME, true, null }, ,  //PDA: not used in Club application
				{ BCcgTOMetadata.SALES_SALE_REGISTRATION_ITEM_OTO.SELLING_DATE, true, null },
				{ BCcgTOMetadata.SALES_SALE_REGISTRATION_ITEM_OTO.SALE_REPORTING_DATE, true, null },
				{ BCcgTOMetadata.SALES_SALE_REGISTRATION_ITEM_OTO.UPE, true, null }
		};

		convertToFields(fields, fieldArray);
		return gridConfig;
	}

	/**
	 * @return default configuration for SaleRegistrationGrid
	 */
	private static BCiGridConfigurationOTO createDefaultCompetitionSaleRegistrationGridConfiguration() {

		BCigdGridConfigurationOTO gridConfig = createEmptyConfiguration();
		gridConfig.setName("CompetitionSale Registration grid default configuration");

		// add active descending by default
		List<BCiGridConfigSortOTO> sorts = new ArrayList<>();
		BCigdGridConfigSortOTO sort = new BCcgdGridConfigSortOTO();
		sort.setName(BCcgTOMetadata.COMPETITION_SALES_COMPETITION_SALE_REGISTRATION_ITEM_OTO.REGISTRATION_DATE);
		sort.setType(BCnSortType.DESC);
		sorts.add(sort);
		gridConfig.setSort(sorts);

		List<BCiGridConfigFieldOTO> fields = new ArrayList<>();
		gridConfig.setFields(fields);

		Object[][] fieldArray = new Object[][] {
				{ BCcgTOMetadata.COMPETITION_SALES_COMPETITION_SALE_REGISTRATION_ITEM_OTO.CAR_TYPE, false, null },
				{ BCcgTOMetadata.COMPETITION_SALES_COMPETITION_SALE_REGISTRATION_ITEM_OTO.COMMISSION_NUMBER, true, null },
				{ BCcgTOMetadata.COMPETITION_SALES_COMPETITION_SALE_REGISTRATION_ITEM_OTO.COMMISSION_YEAR, true, null },
				{ BCcgTOMetadata.COMPETITION_SALES_COMPETITION_SALE_REGISTRATION_ITEM_OTO.REGISTRATION_DATE, true, null },
				{ BCcgTOMetadata.COMPETITION_SALES_COMPETITION_SALE_REGISTRATION_ITEM_OTO.CUSTOMER_NAME, true, null },
				{ BCcgTOMetadata.COMPETITION_SALES_COMPETITION_SALE_REGISTRATION_ITEM_OTO.CUSTOMER_CATEGORY, true, null },
				{ BCcgTOMetadata.COMPETITION_SALES_COMPETITION_SALE_REGISTRATION_ITEM_OTO.VIN, true, null },
				{ BCcgTOMetadata.COMPETITION_SALES_COMPETITION_SALE_REGISTRATION_ITEM_OTO.CAR_MODEL_CODE, true, null },
				//{ BCcgTOMetadata.COMPETITION_SALES_COMPETITION_SALE_REGISTRATION_ITEM_OTO.CAR_MODEL_NAME, true, null },   //PDA: not used in Club application
				//{ BCcgTOMetadata.COMPETITION_SALES_COMPETITION_SALE_REGISTRATION_ITEM_OTO.CAR_LINE_NAME, true, null }, ,  //PDA: not used in Club application
				{ BCcgTOMetadata.COMPETITION_SALES_COMPETITION_SALE_REGISTRATION_ITEM_OTO.SELLING_DATE, true, null },
				{ BCcgTOMetadata.COMPETITION_SALES_COMPETITION_SALE_REGISTRATION_ITEM_OTO.SALE_REPORTING_DATE, true, null },
				{ BCcgTOMetadata.COMPETITION_SALES_COMPETITION_SALE_REGISTRATION_ITEM_OTO.UPE, true, null },
				{ BCcgTOMetadata.COMPETITION_SALES_COMPETITION_SALE_REGISTRATION_ITEM_OTO.POINTS, true, null },
				{ BCcgTOMetadata.COMPETITION_SALES_COMPETITION_SALE_REGISTRATION_ITEM_OTO.COINS, true, null }
		};

		convertToFields(fields, fieldArray);
		return gridConfig;
	}

	/**
	 * @return default filter configuration for news grid
	 */
	private static BCiGridConfigurationOTO createDefaultDistrictRankingGridConfiguration() {

		BCigdGridConfigurationOTO gridConfig = createEmptyConfiguration();
		gridConfig.setName("DistrictRankingGrid default configuration");

		// add active descending by default
		List<BCiGridConfigSortOTO> sorts = new ArrayList<>();
		BCigdGridConfigSortOTO sort = new BCcgdGridConfigSortOTO();
		sort.setName(BCcgTOMetadata.COMPETITION_RANKING_DISTRICT_RANKING_ITEM_OTO.POSITION);
		sort.setType(BCnSortType.ASC);
		sorts.add(sort);
		gridConfig.setSort(sorts);

		List<BCiGridConfigFieldOTO> fields = new ArrayList<>();
		gridConfig.setFields(fields);

		Object[][] fieldArray = new Object[][] {
				{ BCcgTOMetadata.COMPETITION_RANKING_DISTRICT_RANKING_ITEM_OTO.POSITION, true, null },
				{ BCcgTOMetadata.COMPETITION_RANKING_DISTRICT_RANKING_ITEM_OTO.DISTRICT_NAME, true, null },
				{ BCcgTOMetadata.COMPETITION_RANKING_DISTRICT_RANKING_ITEM_OTO.SALESMEN_COUNT, true, null },
				{ BCcgTOMetadata.COMPETITION_RANKING_DISTRICT_RANKING_ITEM_OTO.SALES_COUNT, true, null },
				{ BCcgTOMetadata.COMPETITION_RANKING_DISTRICT_RANKING_ITEM_OTO.SALES_POINTS, true, null },
				{ BCcgTOMetadata.COMPETITION_RANKING_DISTRICT_RANKING_ITEM_OTO.TOTAL_COINS, true, null },
				{ BCcgTOMetadata.COMPETITION_RANKING_DISTRICT_RANKING_ITEM_OTO.TROPHY_POINTS, true, null },
				{ BCcgTOMetadata.COMPETITION_RANKING_DISTRICT_RANKING_ITEM_OTO.TOTAL_POINTS, true, null },
		};

		convertToFields(fields, fieldArray);
		return gridConfig;
	}

	/**
	 * @return default filter configuration for news grid
	 */
	private static BCiGridConfigurationOTO createDefaultRegionRankingGridConfiguration() {

		BCigdGridConfigurationOTO gridConfig = createEmptyConfiguration();
		gridConfig.setName("regionRankingGrid default configuration");

		// add active descending by default
		List<BCiGridConfigSortOTO> sorts = new ArrayList<>();
		BCigdGridConfigSortOTO sort = new BCcgdGridConfigSortOTO();
		sort.setName(BCcgTOMetadata.COMPETITION_RANKING_REGION_RANKING_ITEM_OTO.POSITION);
		sort.setType(BCnSortType.ASC);
		sorts.add(sort);
		gridConfig.setSort(sorts);

		List<BCiGridConfigFieldOTO> fields = new ArrayList<>();
		gridConfig.setFields(fields);

		Object[][] fieldArray = new Object[][] {
				{ BCcgTOMetadata.COMPETITION_RANKING_REGION_RANKING_ITEM_OTO.POSITION, true, null },
				{ BCcgTOMetadata.COMPETITION_RANKING_REGION_RANKING_ITEM_OTO.REGION_NAME, true, null },
				{ BCcgTOMetadata.COMPETITION_RANKING_REGION_RANKING_ITEM_OTO.SALESMEN_COUNT, true, null },
				{ BCcgTOMetadata.COMPETITION_RANKING_REGION_RANKING_ITEM_OTO.SALES_COUNT, true, null },
				{ BCcgTOMetadata.COMPETITION_RANKING_REGION_RANKING_ITEM_OTO.SALES_POINTS, true, null },
				{ BCcgTOMetadata.COMPETITION_RANKING_REGION_RANKING_ITEM_OTO.TOTAL_COINS, true, null },
				{ BCcgTOMetadata.COMPETITION_RANKING_REGION_RANKING_ITEM_OTO.TROPHY_POINTS, true, null },
				{ BCcgTOMetadata.COMPETITION_RANKING_REGION_RANKING_ITEM_OTO.TOTAL_POINTS, true, null },
		};

		convertToFields(fields, fieldArray);
		return gridConfig;
	}

	/**
	 * @return default filter configuration for highlight grid
	 */
	private static BCiGridConfigurationOTO createDefaultHighlightGridConfiguration() {

		BCigdGridConfigurationOTO gridConfig = createEmptyConfiguration();
		gridConfig.setName("Highlights list - default grid configuration");

		// add active descending by default
		List<BCiGridConfigSortOTO> sorts = new ArrayList<>();
		BCigdGridConfigSortOTO sort = new BCcgdGridConfigSortOTO();
		sort.setName(BCcgTOMetadata.COMMUNITY_HIGHLIGHT_HIGHLIGHT_ITEM_OTO.SORT_ORDER);
		sort.setType(BCnSortType.ASC);
		sorts.add(sort);
		gridConfig.setSort(sorts);

		List<BCiGridConfigFieldOTO> fields = new ArrayList<>();
		gridConfig.setFields(fields);

		Object[][] fieldArray = new Object[][] {
				{ BCcgTOMetadata.COMMUNITY_HIGHLIGHT_HIGHLIGHT_ITEM_OTO.TITLE, true, null },
				{ BCcgTOMetadata.COMMUNITY_HIGHLIGHT_HIGHLIGHT_ITEM_OTO.TEXT, true, null },
				{ BCcgTOMetadata.COMMUNITY_HIGHLIGHT_HIGHLIGHT_ITEM_OTO.IMAGE_ID, true, null },
				{ BCcgTOMetadata.COMMUNITY_HIGHLIGHT_HIGHLIGHT_ITEM_OTO.LINK_URL, true, null },
				{ BCcgTOMetadata.COMMUNITY_HIGHLIGHT_HIGHLIGHT_ITEM_OTO.SORT_ORDER, true, null },
				{ BCcgTOMetadata.COMMUNITY_HIGHLIGHT_HIGHLIGHT_ITEM_OTO.ACTIVE, true, null },
				{ BCcgTOMetadata.COMMUNITY_HIGHLIGHT_HIGHLIGHT_ITEM_OTO.CHANGED_AT, true, null },
				{ BCcgTOMetadata.COMMUNITY_HIGHLIGHT_HIGHLIGHT_ITEM_OTO.CHANGED_BY_USER_NAME, true, null }
		};

		convertToFields(fields, fieldArray);
		return gridConfig;
	}

	/**
	 * @return default filter configuration for user grid
	 */
	private static BCiGridConfigurationOTO createDefaultUserGridConfiguration() {

		BCigdGridConfigurationOTO gridConfig = createEmptyConfiguration();
		gridConfig.setName("UserList - default grid configuration");

		// add active descending by default
		List<BCiGridConfigSortOTO> sorts = new ArrayList<>();
		BCigdGridConfigSortOTO sort = new BCcgdGridConfigSortOTO();
		sort.setName(BCcgTOMetadata.PARTICIPATION_USER_ITEM_OTO.DISPLAY_NAME);
		sort.setType(BCnSortType.ASC);
		sorts.add(sort);
		gridConfig.setSort(sorts);

		List<BCiGridConfigFieldOTO> fields = new ArrayList<>();
		gridConfig.setFields(fields);

		Object[][] fieldArray = new Object[][] {
				{ BCcgTOMetadata.PARTICIPATION_USER_ITEM_OTO.USER_STATE, true, null },
				{ BCcgTOMetadata.PARTICIPATION_USER_ITEM_OTO.DISPLAY_NAME, true, null },
				{ BCcgTOMetadata.PARTICIPATION_USER_ITEM_OTO.SEAT_SALESMAN_NUMBER, true, null },
				{ BCcgTOMetadata.PARTICIPATION_USER_ITEM_OTO.DEALER_NUMBER, true, null },
				{ BCcgTOMetadata.PARTICIPATION_USER_ITEM_OTO.REGION, true, null },
				{ BCcgTOMetadata.PARTICIPATION_USER_ITEM_OTO.DISTRICT, true, null },
				{ BCcgTOMetadata.PARTICIPATION_USER_ITEM_OTO.REGISTRATION_DATE, true, null },
				{ BCcgTOMetadata.PARTICIPATION_USER_ITEM_OTO.LAST_LOGIN_DATE, true, null }
		};

		convertToFields(fields, fieldArray);
		return gridConfig;
	}

	/**
	 * @return default filter configuration for user grid
	 */
	private static BCiGridConfigurationOTO createDefaultUserAccountGroupGridConfiguration() {

		BCigdGridConfigurationOTO gridConfig = createEmptyConfiguration();
		gridConfig.setName("UserList - default grid configuration");

		// add active descending by default
		List<BCiGridConfigSortOTO> sorts = new ArrayList<>();
		BCigdGridConfigSortOTO sort = new BCcgdGridConfigSortOTO();
		sort.setName(BCcgFacadeTOMetadata.ADMIN_USER_ACCOUNT_GROUP_ITEM_OTO.USER_ACCOUNT_GROUP_NUMBER);
		sort.setType(BCnSortType.DESC);
		sorts.add(sort);
		gridConfig.setSort(sorts);

		List<BCiGridConfigFieldOTO> fields = new ArrayList<>();
		gridConfig.setFields(fields);

		Object[][] fieldArray = new Object[][] {
				{ BCcgFacadeTOMetadata.ADMIN_USER_ACCOUNT_GROUP_ITEM_OTO.USER_ACCOUNT_GROUP_NUMBER, true, null },
				{ BCcgFacadeTOMetadata.ADMIN_USER_ACCOUNT_GROUP_ITEM_OTO.SLAVE_USER_NAME, true, null },
				{ BCcgFacadeTOMetadata.ADMIN_USER_ACCOUNT_GROUP_ITEM_OTO.MASTER_USER_NAME, true, null },
				{ BCcgFacadeTOMetadata.ADMIN_USER_ACCOUNT_GROUP_ITEM_OTO.CREATED_BY_USER_NAME, true, null },
				{ BCcgFacadeTOMetadata.ADMIN_USER_ACCOUNT_GROUP_ITEM_OTO.CREATED_AT, true, null }
		};

		convertToFields(fields, fieldArray);
		return gridConfig;
	}

	/**
	 * @return default filter configuration for new grid
	 */
	private static BCiGridConfigurationOTO createDefaultNewPrizeGridConfiguration() {

		BCigdGridConfigurationOTO gridConfig = createEmptyConfiguration();
		gridConfig.setName("PrizeList - default grid configuration");

		// add active descending by default
		List<BCiGridConfigSortOTO> sorts = new ArrayList<>();
		BCigdGridConfigSortOTO sort = new BCcgdGridConfigSortOTO();
		sort.setName(BCcgTOMetadata.PRIZE_NEW_PRIZE_ITEM_OTO.WON_AT);
		sort.setType(BCnSortType.ASC);
		sorts.add(sort);
		gridConfig.setSort(sorts);

		List<BCiGridConfigFieldOTO> fields = new ArrayList<>();
		gridConfig.setFields(fields);

		Object[][] fieldArray = new Object[][] {
				{ BCcgTOMetadata.PRIZE_NEW_PRIZE_ITEM_OTO.PRIZE_AVAILABLE_YEAR, true, null },
				{ BCcgTOMetadata.PRIZE_NEW_PRIZE_ITEM_OTO.WON_AT, true, null },
				{ BCcgTOMetadata.PRIZE_NEW_PRIZE_ITEM_OTO.PRIZE_AVAILABLE_AT, true, null },
				{ BCcgTOMetadata.PRIZE_NEW_PRIZE_ITEM_OTO.PRIZE_NAME, true, null },
				{ BCcgTOMetadata.PRIZE_NEW_PRIZE_ITEM_OTO.COUNT, true, null },
				{ BCcgTOMetadata.PRIZE_NEW_PRIZE_ITEM_OTO.PRICE, true, null },
				{ BCcgTOMetadata.PRIZE_NEW_PRIZE_ITEM_OTO.TOTAL_PRICE, true, null },
				{ BCcgTOMetadata.PRIZE_NEW_PRIZE_ITEM_OTO.REFUSAL_DEADLINE, true, null }
		};

		convertToFields(fields, fieldArray);
		return gridConfig;
	}

	/**
	 * @return default filter configuration for refused grid
	 */
	private static BCiGridConfigurationOTO createDefaultRefusedPrizeGridConfiguration() {

		BCigdGridConfigurationOTO gridConfig = createEmptyConfiguration();
		gridConfig.setName("RefusedPrizeList - default grid configuration");

		// add active descending by default
		List<BCiGridConfigSortOTO> sorts = new ArrayList<>();
		BCigdGridConfigSortOTO sort = new BCcgdGridConfigSortOTO();
		sort.setName(BCcgTOMetadata.PRIZE_REFUSED_PRIZE_ITEM_OTO.WON_AT);
		sort.setType(BCnSortType.ASC);
		sorts.add(sort);
		gridConfig.setSort(sorts);

		List<BCiGridConfigFieldOTO> fields = new ArrayList<>();
		gridConfig.setFields(fields);

		Object[][] fieldArray = new Object[][] {
				{ BCcgTOMetadata.PRIZE_REFUSED_PRIZE_ITEM_OTO.PRIZE_AVAILABLE_YEAR, true, null },
				{ BCcgTOMetadata.PRIZE_REFUSED_PRIZE_ITEM_OTO.WON_AT, true, null },
				{ BCcgTOMetadata.PRIZE_REFUSED_PRIZE_ITEM_OTO.PRIZE_NAME, true, null },
				{ BCcgTOMetadata.PRIZE_REFUSED_PRIZE_ITEM_OTO.COUNT, true, null },
				{ BCcgTOMetadata.PRIZE_REFUSED_PRIZE_ITEM_OTO.PRICE, true, null },
				{ BCcgTOMetadata.PRIZE_REFUSED_PRIZE_ITEM_OTO.TOTAL_PRICE, true, null },
				{ BCcgTOMetadata.PRIZE_REFUSED_PRIZE_ITEM_OTO.REFUSED_AT, true, null },
				{ BCcgTOMetadata.PRIZE_REFUSED_PRIZE_ITEM_OTO.REFUSED_BY_USER_NAME, true, null }
		};

		convertToFields(fields, fieldArray);
		return gridConfig;
	}

	/**
	 * @return default filter configuration for accepted grid
	 */
	private static BCiGridConfigurationOTO createDefaultAcceptedPrizeGridConfiguration() {

		BCigdGridConfigurationOTO gridConfig = createEmptyConfiguration();
		gridConfig.setName("AcceptedPrizeList - default grid configuration");

		// add active descending by default
		List<BCiGridConfigSortOTO> sorts = new ArrayList<>();
		BCigdGridConfigSortOTO sort = new BCcgdGridConfigSortOTO();
		sort.setName(BCcgTOMetadata.PRIZE_ACCEPTED_PRIZE_ITEM_OTO.PRIZE_AVAILABLE_AT);
		sort.setType(BCnSortType.ASC);
		sorts.add(sort);
		gridConfig.setSort(sorts);

		List<BCiGridConfigFieldOTO> fields = new ArrayList<>();
		gridConfig.setFields(fields);

		Object[][] fieldArray = new Object[][] {
				{ BCcgTOMetadata.PRIZE_ACCEPTED_PRIZE_ITEM_OTO.PRIZE_AVAILABLE_YEAR, true, null },
				{ BCcgTOMetadata.PRIZE_ACCEPTED_PRIZE_ITEM_OTO.PRIZE_AVAILABLE_AT, true, null },
				{ BCcgTOMetadata.PRIZE_ACCEPTED_PRIZE_ITEM_OTO.WON_AT, true, null },
				{ BCcgTOMetadata.PRIZE_ACCEPTED_PRIZE_ITEM_OTO.PRIZE_NAME, true, null },
				{ BCcgTOMetadata.PRIZE_ACCEPTED_PRIZE_ITEM_OTO.COUNT, true, null },
				{ BCcgTOMetadata.PRIZE_ACCEPTED_PRIZE_ITEM_OTO.PRICE, true, null },
				{ BCcgTOMetadata.PRIZE_ACCEPTED_PRIZE_ITEM_OTO.TOTAL_PRICE, true, null },
				{ BCcgTOMetadata.PRIZE_ACCEPTED_PRIZE_ITEM_OTO.ACCEPTED_AT, true, null },
				{ BCcgTOMetadata.PRIZE_ACCEPTED_PRIZE_ITEM_OTO.ACCEPTED_BY_USER_NAME, true, null },
				{ BCcgTOMetadata.PRIZE_ACCEPTED_PRIZE_ITEM_OTO.TAX_PAID_BY_SEAT, true, null }
		};

		convertToFields(fields, fieldArray);
		return gridConfig;
	}

	/**
	 * @return default filter configuration for accepted grid
	 */
	private static BCiGridConfigurationOTO createDefaultPrizeGridConfiguration() {

		BCigdGridConfigurationOTO gridConfig = createEmptyConfiguration();
		gridConfig.setName("PrizeList - default grid configuration");

		// add active descending by default
		List<BCiGridConfigSortOTO> sorts = new ArrayList<>();
		BCigdGridConfigSortOTO sortYear = new BCcgdGridConfigSortOTO();
		sortYear.setName(BCcgTOMetadata.PRIZE_PRIZE_ITEM_OTO.PRIZE_AVAILABLE_YEAR);
		sortYear.setType(BCnSortType.DESC);
		sorts.add(sortYear);
		BCigdGridConfigSortOTO sortWonAt = new BCcgdGridConfigSortOTO();
		sortWonAt.setName(BCcgTOMetadata.PRIZE_PRIZE_ITEM_OTO.WON_AT);
		sortWonAt.setType(BCnSortType.DESC);
		sorts.add(sortWonAt);
		gridConfig.setSort(sorts);

		List<BCiGridConfigFieldOTO> fields = new ArrayList<>();
		gridConfig.setFields(fields);

		Object[][] fieldArray = new Object[][] {
				{ BCcgTOMetadata.PRIZE_PRIZE_ITEM_OTO.PRIZE_AVAILABLE_YEAR, true, null },
				{ BCcgTOMetadata.PRIZE_PRIZE_ITEM_OTO.WON_AT, true, null },
				{ BCcgTOMetadata.PRIZE_PRIZE_ITEM_OTO.WON_BY_USER_NAME, true, null },
				{ BCcgTOMetadata.PRIZE_PRIZE_ITEM_OTO.REFUSED_AT, true, null },
				{ BCcgTOMetadata.PRIZE_PRIZE_ITEM_OTO.REFUSED_BY_USER_NAME, true, null },
				{ BCcgTOMetadata.PRIZE_PRIZE_ITEM_OTO.ACTIVE, true, null },
				{ BCcgTOMetadata.PRIZE_PRIZE_ITEM_OTO.PRIZE_AVAILABLE_AT, true, null },
				{ BCcgTOMetadata.PRIZE_PRIZE_ITEM_OTO.PRIZE_NAME, true, null },
				{ BCcgTOMetadata.PRIZE_PRIZE_ITEM_OTO.COUNT, true, null },
				{ BCcgTOMetadata.PRIZE_PRIZE_ITEM_OTO.PRICE, true, null },
				{ BCcgTOMetadata.PRIZE_PRIZE_ITEM_OTO.TOTAL_PRICE, true, null },
				{ BCcgTOMetadata.PRIZE_PRIZE_ITEM_OTO.REFUSAL_DEADLINE, true, null },
				{ BCcgTOMetadata.PRIZE_PRIZE_ITEM_OTO.DESCRIPTION, true, null },
				{ BCcgTOMetadata.PRIZE_PRIZE_ITEM_OTO.DOCUMENT_ATTACHED, true, null }
		};

		convertToFields(fields, fieldArray);
		return gridConfig;
	}

	/**
	 *
	 * @return default filter configuration for MailingList grid
	 */
	private static BCiGridConfigurationOTO createDefaultMailingListGridConfiguration() {
				BCigdGridConfigurationOTO gridConfig = createEmptyConfiguration();
				gridConfig.setName("MailingList - default grid configuration");

				// add active descending by default
		List<BCiGridConfigSortOTO> sorts = new ArrayList<>();
		BCigdGridConfigSortOTO sort = new BCcgdGridConfigSortOTO();
		sort.setName(BCcgTOMetadata.ADMIN_MAILING_LIST_FLAT_ITEM_OTO.EMAIL);
		sort.setType(BCnSortType.ASC);
		sorts.add(sort);
		gridConfig.setSort(sorts);

		List<BCiGridConfigFieldOTO> fields = new ArrayList<>();
		gridConfig.setFields(fields);

				Object[][] fieldArray = new Object[][] {
						{ BCcgTOMetadata.ADMIN_MAILING_LIST_FLAT_ITEM_OTO.EMAIL, true, null },
						{ BCcgTOMetadata.ADMIN_MAILING_LIST_FLAT_ITEM_OTO.MAILING_LIST_ITEM_ID, true, null },
						{ BCcgTOMetadata.ADMIN_MAILING_LIST_FLAT_ITEM_OTO.CHANGE_DATE, true, null },
				};

				convertToFields(fields, fieldArray);
				return gridConfig;
	}

}
