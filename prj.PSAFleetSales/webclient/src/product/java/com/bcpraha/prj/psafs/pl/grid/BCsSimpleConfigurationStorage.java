package com.bcpraha.prj.psafs.pl.grid;

import java.util.AbstractMap.SimpleEntry;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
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
import com.bcpraha.prj.psafs.bl.common.grid.BCnCarBonusApplicationAdvertisingSubsidyGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnCarBonusApplicationGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnCarModelGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnCarModelSetGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnContactGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnCustomerContractConditionGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnCustomerContractEmployeeCertificateGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnCustomerContractGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnCustomerDocumentGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnCustomerGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnCustomerInterestGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnCustomerPerformanceGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnCustomerPersonGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnCustomerSelectionGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnCustomerSelectionMemberGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnCustomerUserGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnDealerDocumentGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnDealerGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnDealerPersonGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnExternalCarGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnExternalSystemLogGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnNewsGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnTaskGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnUserGridViewType;
import com.bcpraha.prj.psafs.bl.common.system.BCnExternalBankProductGridViewType;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.facade.to.common.metadata.BCcgFacadeTOMetadata;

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
					// Default configurations for view types go here
					entry(BCnNewsGridViewType.class, BCsSimpleConfigurationStorage::createDefaultNewsConfiguration),
					entry(BCnDealerGridViewType.class, BCsSimpleConfigurationStorage::createDefaultDealerConfiguration),
					entry(BCnDealerPersonGridViewType.class, BCsSimpleConfigurationStorage::createDefaultDealerPersonConfiguration),
					entry(BCnDealerDocumentGridViewType.class, BCsSimpleConfigurationStorage::createDefaultDealerDocumentConfiguration),
					entry(BCnCustomerGridViewType.class, BCsSimpleConfigurationStorage::createDefaultCustomerConfiguration),
					entry(BCnCustomerDocumentGridViewType.class, BCsSimpleConfigurationStorage::createDefaultCustomerDocumentConfiguration),
					entry(BCnCustomerPersonGridViewType.class, BCsSimpleConfigurationStorage::createDefaultCustomerPersonConfiguration),
					entry(BCnCustomerContractGridViewType.class, BCsSimpleConfigurationStorage::createDefaultCustomerContractConfiguration),
					entry(
							BCnCustomerContractEmployeeCertificateGridViewType.class,
							BCsSimpleConfigurationStorage::createDefaultCustomerContractEmployeeCertificateConfiguration),
					entry(BCnCustomerInterestGridViewType.class, BCsSimpleConfigurationStorage::createDefaultCustomerInterestConfiguration),
					entry(BCnCustomerSelectionGridViewType.class, BCsSimpleConfigurationStorage::createDefaultCustomerSelectionConfiguration),
					entry(
							BCnCustomerSelectionMemberGridViewType.class,
							BCsSimpleConfigurationStorage::createDefaultCustomerSelectionMemberConfiguration),
					entry(BCnCustomerUserGridViewType.class, BCsSimpleConfigurationStorage::createDefaultCustomerUserConfiguration),
					entry(BCnCustomerPerformanceGridViewType.class, BCsSimpleConfigurationStorage::createDefaultCustomerPerformanceConfiguration),
					entry(BCnTaskGridViewType.class, BCsSimpleConfigurationStorage::createDefaultTaskConfiguration),
					entry(BCnContactGridViewType.class, BCsSimpleConfigurationStorage::createDefaultContactConfiguration),
					entry(BCnUserGridViewType.class, BCsSimpleConfigurationStorage::createDefaultUserConfiguration),
					entry(BCnCarBonusApplicationGridViewType.class, BCsSimpleConfigurationStorage::createDefaultCarBonusApplicationConfiguration),
					entry(BCnExternalSystemLogGridViewType.class, BCsSimpleConfigurationStorage::createDefaultExternalSystemLogConfiguration),
					entry(BCnCarModelSetGridViewType.class, BCsSimpleConfigurationStorage::createDefaultCarModelSetConfiguration),
					entry(BCnCarModelGridViewType.class, BCsSimpleConfigurationStorage::createDefaultCarModelConfiguration),
					entry(BCnExternalBankProductGridViewType.class, BCsSimpleConfigurationStorage::createDefaultExternalBankProductConfiguration),
					entry(
							BCnCustomerContractConditionGridViewType.class,
							BCsSimpleConfigurationStorage::createDefaultCustomerContractConditionConfiguration),
					entry(
							BCnCarBonusApplicationAdvertisingSubsidyGridViewType.class,
							BCsSimpleConfigurationStorage::createDefaultCarBonusApplicationAdvertisingSubsidyConfiguration),
					entry(
							BCnExternalCarGridViewType.class,
							BCsSimpleConfigurationStorage::createDefaultExternalCarGridConfiguration)
			).collect(
					HashMap::new,
					(aResult, aEntry) -> Stream.of(aEntry.getKey().getEnumConstants()).forEach(e -> aResult.put(e, aEntry.getValue())),
					BCsSimpleConfigurationStorage::putAll),

			Stream.of(
					// Specific configurations for particular view type constants go here
					entry(BCnContactGridViewType.DEALER_CONTACT, BCsSimpleConfigurationStorage::createDealerContactConfiguration),
					entry(BCnContactGridViewType.CUSTOMER_CONTACT, BCsSimpleConfigurationStorage::createDealerContactConfiguration)

			).collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue))));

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

	/**
	 * @return default filter configuration for news grid
	 */
	private static BCiGridConfigurationOTO createDefaultNewsConfiguration() {

		BCigdGridConfigurationOTO gridConfig = createEmptyConfiguration();
		gridConfig.setName("News default configuration");

		// add active descending by default
		List<BCiGridConfigSortOTO> sorts = new ArrayList<>();
		BCigdGridConfigSortOTO sort = new BCcgdGridConfigSortOTO();
		sort.setName(BCcgTOMetadata.NEWS_NEWS_ITEM_OTO.IS_ACTIVE);
		sort.setType(BCnSortType.DESC);
		sorts.add(sort);
		gridConfig.setSort(sorts);

		List<BCiGridConfigFieldOTO> fields = new ArrayList<>();
		gridConfig.setFields(fields);

		Object[][] fieldArray = new Object[][] {
				{
						BCcgTOMetadata.NEWS_NEWS_ITEM_OTO.IS_ACTIVE, true, 65
				}, {
				BCcgTOMetadata.NEWS_NEWS_ITEM_OTO.VALID_SINCE, true, 90
		}, {
				BCcgTOMetadata.NEWS_NEWS_ITEM_OTO.VALID_UNTIL, true, 90
		}, {
				BCcgTOMetadata.NEWS_NEWS_ITEM_OTO.TITLE, true, 150
		}, {
				BCcgTOMetadata.NEWS_NEWS_ITEM_OTO.DESCRIPTION, true, 400
		}, {
				BCcgTOMetadata.NEWS_NEWS_ITEM_OTO.IS_DOCUMENT_ATTACHED, true, 150
		}
		};

		convertToFields(fields, fieldArray);
		return gridConfig;
	}

	private static BCiGridConfigurationOTO createDefaultDealerConfiguration() {
		BCigdGridConfigurationOTO gridConfig = createEmptyConfiguration();
		gridConfig.setName("Dealer default configuration");

		// add deadline ascending by default
		List<BCiGridConfigSortOTO> sorts = new ArrayList<>();
		BCigdGridConfigSortOTO sort = new BCcgdGridConfigSortOTO();
		sort.setName(BCcgTOMetadata.DEALER_DEALER_ITEM_OTO.IS_ACTIVE);
		sort.setType(BCnSortType.DESC);
		sorts.add(sort);
		gridConfig.setSort(sorts);

		List<BCiGridConfigFieldOTO> fields = new ArrayList<>();
		gridConfig.setFields(fields);

		Object[][] fieldArray = new Object[][] {
				{
						BCcgTOMetadata.DEALER_DEALER_ITEM_OTO.IS_ACTIVE, true, 60
				}, {
				BCcgTOMetadata.DEALER_DEALER_ITEM_OTO.USED_CAR_DEALER_TYPE_NAME, true, 100
		}, {
				BCcgTOMetadata.DEALER_DEALER_ITEM_OTO.DEALER_NUMBER, true, 70
		}, {
				BCcgTOMetadata.DEALER_DEALER_ITEM_OTO.DEALER_NAME, true, 100
		}, {
				BCcgTOMetadata.DEALER_DEALER_ITEM_OTO.ZIP, true, 80
		}, {
				BCcgTOMetadata.DEALER_DEALER_ITEM_OTO.CITY, true, 150
		}, {
				BCcgTOMetadata.DEALER_DEALER_ITEM_OTO.KAM_SALES_AREA_NAME, true, 95
		}, {
				BCcgTOMetadata.DEALER_DEALER_ITEM_OTO.SALES_AREA_NAME, true, 95
		}, {
				BCcgTOMetadata.DEALER_DEALER_ITEM_OTO.RESPONSIBLE_SALES_AREA_KAM_USER_NAME, true, 100
		}, {
				BCcgTOMetadata.DEALER_DEALER_ITEM_OTO.RESPONSIBLE_SALES_AREA_B2B_USER_NAME, true, 105
		}
		};

		convertToFields(fields, fieldArray);
		return gridConfig;
	}

	private static BCiGridConfigurationOTO createDefaultDealerPersonConfiguration() {
		BCigdGridConfigurationOTO gridConfig = createEmptyConfiguration();
		gridConfig.setName("Dealer default configuration");

		// add deadline ascending by default
		List<BCiGridConfigSortOTO> sorts = new ArrayList<>();
		BCigdGridConfigSortOTO sort = new BCcgdGridConfigSortOTO();
		sort.setName(BCcgTOMetadata.DEALER_DEALER_ITEM_OTO.IS_ACTIVE);
		sort.setType(BCnSortType.DESC);
		sorts.add(sort);
		gridConfig.setSort(sorts);

		List<BCiGridConfigFieldOTO> fields = new ArrayList<>();
		gridConfig.setFields(fields);

		Object[][] fieldArray = new Object[][] {
				{
						BCcgTOMetadata.DEALER_DEALER_PERSON_ITEM_OTO.IS_ACTIVE, true, 60
				}, {
				BCcgTOMetadata.DEALER_DEALER_PERSON_ITEM_OTO.SSO_USER_IDENT, true, 110
		}, {
				BCcgTOMetadata.DEALER_DEALER_PERSON_ITEM_OTO.JOB_NAME, true, 90
		}, {
				BCcgTOMetadata.DEALER_DEALER_PERSON_ITEM_OTO.SALUTATION, true, 60
		}, {
				BCcgTOMetadata.DEALER_DEALER_PERSON_ITEM_OTO.FIRST_NAME, true, 100
		}, {
				BCcgTOMetadata.DEALER_DEALER_PERSON_ITEM_OTO.LAST_NAME, true, 100
		}, {
				BCcgTOMetadata.DEALER_DEALER_PERSON_ITEM_OTO.EMAIL, true, 120
		}, {
				BCcgTOMetadata.DEALER_DEALER_PERSON_ITEM_OTO.PHONE, true, 90
		}, {
				BCcgTOMetadata.DEALER_DEALER_PERSON_ITEM_OTO.MOBILE, true, 90
		}
		};

		convertToFields(fields, fieldArray);
		return gridConfig;
	}

	private static BCiGridConfigurationOTO createDefaultDealerDocumentConfiguration() {
		BCigdGridConfigurationOTO gridConfig = createEmptyConfiguration();
		gridConfig.setName("Dealer document default configuration");

		// add deadline ascending by default
		List<BCiGridConfigSortOTO> sorts = new ArrayList<>();
		BCigdGridConfigSortOTO sort = new BCcgdGridConfigSortOTO();
		sort.setName(BCcgTOMetadata.RESOURCE_DATA_DOCUMENT_ITEM_OTO.KEYWORD);
		sort.setType(BCnSortType.DESC);
		sorts.add(sort);
		gridConfig.setSort(sorts);

		List<BCiGridConfigFieldOTO> fields = new ArrayList<>();
		gridConfig.setFields(fields);

		Object[][] fieldArray = new Object[][] {
				{
						BCcgTOMetadata.CUSTOMER_CUSTOMER_DOCUMENT_ITEM_OTO.KEYWORD, true, 100
				}, {
				BCcgTOMetadata.CUSTOMER_CUSTOMER_DOCUMENT_ITEM_OTO.DESCRIPTION, true, 400
		}, {
				BCcgTOMetadata.CUSTOMER_CUSTOMER_DOCUMENT_ITEM_OTO.DOCUMENT_NAME, true, 150
		}
		};
		convertToFields(fields, fieldArray);
		return gridConfig;
	}

	private static BCiGridConfigurationOTO createDefaultCustomerConfiguration() {

		BCigdGridConfigurationOTO gridConfig = createEmptyConfiguration();
		gridConfig.setName("Customer default configuration");

		// add active descending by default
		List<BCiGridConfigSortOTO> sorts = new ArrayList<>();
		BCigdGridConfigSortOTO sort = new BCcgdGridConfigSortOTO();
		sort.setName(BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.IS_LOCAL_DEALER);
		sort.setType(BCnSortType.DESC);
		sorts.add(sort);
		gridConfig.setSort(sorts);

		List<BCiGridConfigFieldOTO> fields = new ArrayList<>();
		gridConfig.setFields(fields);

		Object[][] fieldArray = new Object[][] {
		{
				BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.BUSINESS_CUSTOMER_NUMBER, true, 75
		},	{
				BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.CUSTOMER_NATIONAL_IDENT, true, 100
		}, {
				BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.CUSTOMER_BROKER_IDENT, false, 100
		}, {
				BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.CUSTOMER_NAME, true, 100
		}, {
				BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.STREET, false, 100
		}, {
				BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.STREET_NUMBER, false, 80
		}, {
				BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.CITY, true, 100
		}, {
				BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.ZIP, true, 50
		}, {
				BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.DEALER_NUMBER, true, 65
		}, {
				BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.DEALER_NAME, true, 100
		}, {
				BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.IS_LOCAL_DEALER, true, 70
		}, {
				BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.RESPONSIBLE_DEALER_PERSON_NAME, true, 100
		}, {
				BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.RESPONSIBLE_SALES_AREA_KAM_USER_NAME, true, 100
		}, {
				BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.RESPONSIBLE_SALES_AREA_B2B_USER_NAME, true, 105
		}, {
				BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.KAM_SALES_AREA_NAME, true, 90
		}, {
				BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.SALES_AREA_NAME, true, 90
		}, {
				BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.IS_DIRECT_CUSTOMER_CARE, true, 70
		}, {
				BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.CUSTOMER_CLASSIFICATION_NAME, true, 65
		}, {
				BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.CUSTOMER_TYPE, true, 100
		}, {
				BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.CUSTOMER_RELATION_TYPE, true, 95
		}, {
				BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.VEHICLE_ANNUAL_DEMAND, false, 80
		}, {
				BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.VEHICLE_ANNUAL_DEMAND_FOR_MANDANT, false, 110
		}, {
				BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.VEHICLE_COUNT, true, 80
		}, {
				BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.CONTRACT_TYPE_NAME, true, 160
		}, {
				BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.CONTRACT_STATE, true, 150
		}, {
				BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.CONTRACT_VALID_UNTIL, true, 100
		}
		};

		convertToFields(fields, fieldArray);
		return gridConfig;
	}

	private static BCiGridConfigurationOTO createDefaultCustomerDocumentConfiguration() {
		BCigdGridConfigurationOTO gridConfig = createEmptyConfiguration();
		gridConfig.setName("Customer document default configuration");

		// add deadline ascending by default
		List<BCiGridConfigSortOTO> sorts = new ArrayList<>();
		BCigdGridConfigSortOTO sort = new BCcgdGridConfigSortOTO();
		sort.setName(BCcgTOMetadata.RESOURCE_DATA_DOCUMENT_ITEM_OTO.KEYWORD);
		sort.setType(BCnSortType.DESC);
		sorts.add(sort);
		gridConfig.setSort(sorts);

		List<BCiGridConfigFieldOTO> fields = new ArrayList<>();
		gridConfig.setFields(fields);

		Object[][] fieldArray = new Object[][] {
				{
						BCcgTOMetadata.CUSTOMER_CUSTOMER_DOCUMENT_ITEM_OTO.KEYWORD, true, 100
				}, {
				BCcgTOMetadata.CUSTOMER_CUSTOMER_DOCUMENT_ITEM_OTO.DESCRIPTION, true, 400
		}, {
				BCcgTOMetadata.CUSTOMER_CUSTOMER_DOCUMENT_ITEM_OTO.DOCUMENT_NAME, true, 150
		}, {
				BCcgTOMetadata.CUSTOMER_CUSTOMER_DOCUMENT_ITEM_OTO.IS_INTERNAL, true, 70
		}
		};

		convertToFields(fields, fieldArray);
		return gridConfig;
	}

	private static BCiGridConfigurationOTO createDefaultCustomerPersonConfiguration() {
		BCigdGridConfigurationOTO gridConfig = createEmptyConfiguration();
		gridConfig.setName("Customer person default configuration");

		// add deadline ascending by default
		List<BCiGridConfigSortOTO> sorts = new ArrayList<>();
		BCigdGridConfigSortOTO sort = new BCcgdGridConfigSortOTO();
		sort.setName(BCcgTOMetadata.CUSTOMER_CUSTOMER_PERSON_ITEM_OTO.IS_ACTIVE);
		sort.setType(BCnSortType.DESC);
		sorts.add(sort);
		gridConfig.setSort(sorts);

		List<BCiGridConfigFieldOTO> fields = new ArrayList<>();
		gridConfig.setFields(fields);

		Object[][] fieldArray = new Object[][] {
				{
						BCcgTOMetadata.CUSTOMER_CUSTOMER_PERSON_ITEM_OTO.IS_ACTIVE, true, 60
				}, {
				BCcgTOMetadata.CUSTOMER_CUSTOMER_PERSON_ITEM_OTO.JOB_NAME, true, 100
		}, {
				BCcgTOMetadata.CUSTOMER_CUSTOMER_PERSON_ITEM_OTO.SALUTATION, true, 60
		}, {
				BCcgTOMetadata.CUSTOMER_CUSTOMER_PERSON_ITEM_OTO.FIRST_NAME, true, 100
		}, {
				BCcgTOMetadata.CUSTOMER_CUSTOMER_PERSON_ITEM_OTO.LAST_NAME, true, 100
		}, {
				BCcgTOMetadata.CUSTOMER_CUSTOMER_PERSON_ITEM_OTO.STREET, true, 100
		}, {
				BCcgTOMetadata.CUSTOMER_CUSTOMER_PERSON_ITEM_OTO.STREET_NUMBER, true, 60
		}, {
				BCcgTOMetadata.CUSTOMER_CUSTOMER_PERSON_ITEM_OTO.CITY, true, 100
		}, {
				BCcgTOMetadata.CUSTOMER_CUSTOMER_PERSON_ITEM_OTO.ZIP, true, 80
		}, {
				BCcgTOMetadata.CUSTOMER_CUSTOMER_PERSON_ITEM_OTO.IS_MAIN, true, 60
		}, {
				BCcgTOMetadata.CUSTOMER_CUSTOMER_PERSON_ITEM_OTO.IS_DRIVER, true, 70
		}, {
				BCcgTOMetadata.CUSTOMER_CUSTOMER_PERSON_ITEM_OTO.BUSINESS_PHONE, true, 90
		}, {
				BCcgTOMetadata.CUSTOMER_CUSTOMER_PERSON_ITEM_OTO.PRIVATE_PHONE, true, 90
		}, {
				BCcgTOMetadata.CUSTOMER_CUSTOMER_PERSON_ITEM_OTO.MOBILE, true, 90
		}, {
				BCcgTOMetadata.CUSTOMER_CUSTOMER_PERSON_ITEM_OTO.EMAIL, true, 100
		}
		};

		convertToFields(fields, fieldArray);
		return gridConfig;
	}

	private static BCiGridConfigurationOTO createDefaultCustomerContractConfiguration() {

		BCigdGridConfigurationOTO gridConfig = createEmptyConfiguration();
		gridConfig.setName("Customer contract default configuration");

		List<BCiGridConfigSortOTO> sorts = new ArrayList<>();
		BCigdGridConfigSortOTO sort = new BCcgdGridConfigSortOTO();
		sort.setName(BCcgTOMetadata.CUSTOMER_CUSTOMER_CONTRACT_ITEM_OTO.VALID_UNTIL);
		sort.setType(BCnSortType.DESC);
		sorts.add(sort);
		gridConfig.setSort(sorts);

		List<BCiGridConfigFieldOTO> fields = new ArrayList<>();
		gridConfig.setFields(fields);

		Object[][] fieldArray = new Object[][] {
				{
						BCcgTOMetadata.CUSTOMER_CUSTOMER_CONTRACT_ITEM_OTO.VALID_SINCE, true, 90
				},
				{
						BCcgTOMetadata.CUSTOMER_CUSTOMER_CONTRACT_ITEM_OTO.VALID_UNTIL, true, 90
				}, {
				BCcgTOMetadata.CUSTOMER_CUSTOMER_CONTRACT_ITEM_OTO.BUSINESS_CUSTOMER_NUMBER, true, 75
		}, {
				BCcgTOMetadata.CUSTOMER_CUSTOMER_CONTRACT_ITEM_OTO.CUSTOMER_NAME, true, 100
		}, {
				BCcgTOMetadata.CUSTOMER_CUSTOMER_CONTRACT_ITEM_OTO.CONTRACT_TYPE_NAME, true, 160
		}, {
				BCcgTOMetadata.CUSTOMER_CUSTOMER_CONTRACT_ITEM_OTO.DEALER_NUMBER, true, 65
		}, {
				BCcgTOMetadata.CUSTOMER_CUSTOMER_CONTRACT_ITEM_OTO.KAM_SALES_AREA_NAME, true, 95
		}, {
				BCcgTOMetadata.CUSTOMER_CUSTOMER_CONTRACT_ITEM_OTO.SALES_AREA_NAME, true, 95
		}, {
				BCcgTOMetadata.CUSTOMER_CUSTOMER_CONTRACT_ITEM_OTO.RESPONSIBLE_SALES_AREA_KAM_USER_NAME, true, 100
		}, {
				BCcgTOMetadata.CUSTOMER_CUSTOMER_CONTRACT_ITEM_OTO.RESPONSIBLE_SALES_AREA_B2B_USER_NAME, true, 105
		}, {
				BCcgTOMetadata.CUSTOMER_CUSTOMER_CONTRACT_ITEM_OTO.CONTRACT_STATE, true, 150
		}, {
				BCcgTOMetadata.CUSTOMER_CUSTOMER_CONTRACT_ITEM_OTO.CONTRACT_STATE_CHANGED_AT, true, 90
		}, {
				BCcgTOMetadata.CUSTOMER_CUSTOMER_CONTRACT_ITEM_OTO.CONTRACT_STATE_CHANGED_BY_USER_NAME, false, 150
		}, {
				BCcgTOMetadata.CUSTOMER_CUSTOMER_CONTRACT_ITEM_OTO.RESPONSIBLE_USER_ROLE, true, 120
		}, {
				BCcgTOMetadata.CUSTOMER_CUSTOMER_CONTRACT_ITEM_OTO.CAR_COUNT, true, 65
		}, {
				BCcgTOMetadata.CUSTOMER_CUSTOMER_CONTRACT_ITEM_OTO.CONTRACT_EXTENSION_TYPE, true, 110
		}
		};

		convertToFields(fields, fieldArray);
		return gridConfig;
	}

	private static BCiGridConfigurationOTO createDefaultCustomerContractEmployeeCertificateConfiguration() {

		BCigdGridConfigurationOTO gridConfig = createEmptyConfiguration();
		gridConfig.setName("Customer contract employee certificate default configuration");

		// add deadline ascending by default
		List<BCiGridConfigSortOTO> sorts = new ArrayList<>();
		BCigdGridConfigSortOTO sort = new BCcgdGridConfigSortOTO();
		sort.setName(BCcgTOMetadata.CUSTOMER_CUSTOMER_CONTRACT_EMPLOYEE_CERTIFICATE_ITEM_OTO.GENERATED_AT);
		sort.setType(BCnSortType.ASC);
		sorts.add(sort);
		gridConfig.setSort(sorts);

		List<BCiGridConfigFieldOTO> fields = new ArrayList<>();
		gridConfig.setFields(fields);

		Object[][] fieldArray = new Object[][] {
				{
						BCcgTOMetadata.CUSTOMER_CUSTOMER_CONTRACT_EMPLOYEE_CERTIFICATE_ITEM_OTO.CUSTOMER_ID, true, 80
				}, {
				BCcgTOMetadata.CUSTOMER_CUSTOMER_CONTRACT_EMPLOYEE_CERTIFICATE_ITEM_OTO.CUSTOMER_CONTRACT_ID, true, 80
		}, {
				BCcgTOMetadata.CUSTOMER_CUSTOMER_CONTRACT_EMPLOYEE_CERTIFICATE_ITEM_OTO.GENERATED_AT, true, 100
		}, {
				BCcgTOMetadata.CUSTOMER_CUSTOMER_CONTRACT_EMPLOYEE_CERTIFICATE_ITEM_OTO.GENERATED_BY_USER_NAME, true, 110
		}, {
				BCcgTOMetadata.CUSTOMER_CUSTOMER_CONTRACT_EMPLOYEE_CERTIFICATE_ITEM_OTO.EMPLOYEE_NAME, true, 110
		}, {
				BCcgTOMetadata.CUSTOMER_CUSTOMER_CONTRACT_EMPLOYEE_CERTIFICATE_ITEM_OTO.STREET, true, 100
		}, {
				BCcgTOMetadata.CUSTOMER_CUSTOMER_CONTRACT_EMPLOYEE_CERTIFICATE_ITEM_OTO.STREET_NUMBER, true, 80
		}, {
				BCcgTOMetadata.CUSTOMER_CUSTOMER_CONTRACT_EMPLOYEE_CERTIFICATE_ITEM_OTO.ZIP, true, 80
		}, {
				BCcgTOMetadata.CUSTOMER_CUSTOMER_CONTRACT_EMPLOYEE_CERTIFICATE_ITEM_OTO.CITY, true, 100
		}, {
				BCcgTOMetadata.CUSTOMER_CUSTOMER_CONTRACT_EMPLOYEE_CERTIFICATE_ITEM_OTO.VALID_UNTIL, true, 100
		}, {
				BCcgTOMetadata.CUSTOMER_CUSTOMER_CONTRACT_EMPLOYEE_CERTIFICATE_ITEM_OTO.CERTIFICATE_NUMBER, true, 120
		}, {
				BCcgTOMetadata.CUSTOMER_CUSTOMER_CONTRACT_EMPLOYEE_CERTIFICATE_ITEM_OTO.CUSTOMER_CONTRACT_EMPLOYEE_CERTIFICATE_ID, true, 90
		}, {
				BCcgTOMetadata.CUSTOMER_CUSTOMER_CONTRACT_EMPLOYEE_CERTIFICATE_ITEM_OTO.IS_USED, true, 90
		}
		};

		convertToFields(fields, fieldArray);
		return gridConfig;
	}

	private static BCiGridConfigurationOTO createDefaultCustomerInterestConfiguration() {

		BCigdGridConfigurationOTO gridConfig = createEmptyConfiguration();
		gridConfig.setName("Customer interest default configuration");

		List<BCiGridConfigSortOTO> sorts = new ArrayList<>();
		BCigdGridConfigSortOTO sort = new BCcgdGridConfigSortOTO();
		sort.setName(BCcgTOMetadata.ADMIN_CUSTOMER_INTEREST_ITEM_OTO.CREATED_AT);
		sort.setType(BCnSortType.DESC);
		sorts.add(sort);
		gridConfig.setSort(sorts);

		List<BCiGridConfigFieldOTO> fields = new ArrayList<>();
		gridConfig.setFields(fields);

		Object[][] fieldArray = new Object[][] {
				{
						BCcgTOMetadata.ADMIN_CUSTOMER_INTEREST_ITEM_OTO.CREATED_AT, true, 90
				}, {
				BCcgTOMetadata.ADMIN_CUSTOMER_INTEREST_ITEM_OTO.CREATED_BY_USER_NAME, true, 120
		}, {
				BCcgTOMetadata.ADMIN_CUSTOMER_INTEREST_ITEM_OTO.CUSTOMER_INTEREST_TYPE, true, 140
		}, {
				BCcgTOMetadata.ADMIN_CUSTOMER_INTEREST_ITEM_OTO.CUSTOMER_INTEREST_GROUP_NAME, true, 140
		}, {
				BCcgTOMetadata.ADMIN_CUSTOMER_INTEREST_ITEM_OTO.CUSTOMER_INTEREST_NAME, true, 140
		}, {
				BCcgTOMetadata.ADMIN_CUSTOMER_INTEREST_ITEM_OTO.IS_ACTIVE, true, 70
		}
		};

		convertToFields(fields, fieldArray);
		return gridConfig;
	}

	private static BCiGridConfigurationOTO createDefaultCustomerSelectionConfiguration() {

		BCigdGridConfigurationOTO gridConfig = createEmptyConfiguration();
		gridConfig.setName("Customer selection default configuration");

		List<BCiGridConfigSortOTO> sorts = new ArrayList<>();
		BCigdGridConfigSortOTO sort = new BCcgdGridConfigSortOTO();
		sort.setName(BCcgTOMetadata.CUSTOMER_CUSTOMER_SELECTION_ITEM_OTO.CREATED_AT);
		sort.setType(BCnSortType.DESC);
		sorts.add(sort);
		gridConfig.setSort(sorts);

		List<BCiGridConfigFieldOTO> fields = new ArrayList<>();
		gridConfig.setFields(fields);

		Object[][] fieldArray = new Object[][] {
				{
						BCcgTOMetadata.CUSTOMER_CUSTOMER_SELECTION_ITEM_OTO.CUSTOMER_SELECTION_NAME, true, 140
				}, {
				BCcgTOMetadata.CUSTOMER_CUSTOMER_SELECTION_ITEM_OTO.CREATED_AT, true, 90
		}, {
				BCcgTOMetadata.CUSTOMER_CUSTOMER_SELECTION_ITEM_OTO.CREATE_BY_USER_NAME, true, 140
		}, {
				BCcgTOMetadata.CUSTOMER_CUSTOMER_SELECTION_ITEM_OTO.CHANGED_AT, true, 140
		}, {
				BCcgTOMetadata.CUSTOMER_CUSTOMER_SELECTION_ITEM_OTO.CHANGED_BY_USER_NAME, true, 150
		}, {
				BCcgTOMetadata.CUSTOMER_CUSTOMER_SELECTION_ITEM_OTO.CUSTOMER_COUNT, true, 110
		}, {
				BCcgTOMetadata.CUSTOMER_CUSTOMER_SELECTION_ITEM_OTO.CUSTOMER_PERSON_COUNT, true, 170
		}, {
				BCcgTOMetadata.CUSTOMER_CUSTOMER_SELECTION_ITEM_OTO.EXPORTED_AT, true, 100
		}
		};

		convertToFields(fields, fieldArray);
		return gridConfig;
	}

	private static BCiGridConfigurationOTO createDefaultCustomerSelectionMemberConfiguration() {

		BCigdGridConfigurationOTO gridConfig = createEmptyConfiguration();
		gridConfig.setName("Customer selection member default configuration");

		// List<BCiGridConfigSortOTO> sorts = new ArrayList<BCiGridConfigSortOTO>();
		// BCigdGridConfigSortOTO sort = new BCcgdGridConfigSortOTO();
		// sort.setName(BCcgTOMetadata.CUSTOMER_CUSTOMER_SELECTION_MEMBER_ITEM_OTO.CUSTOMER_NAME);
		// sort.setType(BCnSortType.DESC);
		// sorts.add(sort);
		// gridConfig.setSort(sorts);

		List<BCiGridConfigFieldOTO> fields = new ArrayList<>();
		gridConfig.setFields(fields);

		Object[][] fieldArray = new Object[][] {
				{
						BCcgTOMetadata.CUSTOMER_CUSTOMER_SELECTION_MEMBER_ITEM_OTO.DEALER_NUMBER, true, 90
				}, {
				BCcgTOMetadata.CUSTOMER_CUSTOMER_SELECTION_MEMBER_ITEM_OTO.CUSTOMER_NAME, true, 140
		}, {
				BCcgTOMetadata.CUSTOMER_CUSTOMER_SELECTION_MEMBER_ITEM_OTO.CUSTOMER_PERSON_NAME, true, 140
		}, {
				BCcgTOMetadata.CUSTOMER_CUSTOMER_SELECTION_MEMBER_ITEM_OTO.STREET, true, 140
		}, {
				BCcgTOMetadata.CUSTOMER_CUSTOMER_SELECTION_MEMBER_ITEM_OTO.STREET_NUMBER, true, 70
		}, {
				BCcgTOMetadata.CUSTOMER_CUSTOMER_SELECTION_MEMBER_ITEM_OTO.ZIP, true, 70
		}, {
				BCcgTOMetadata.CUSTOMER_CUSTOMER_SELECTION_MEMBER_ITEM_OTO.CITY, true, 120
		}, {
				BCcgTOMetadata.CUSTOMER_CUSTOMER_SELECTION_MEMBER_ITEM_OTO.CUSTOMER_BRANCH_NAME, true, 160
		}, {
				BCcgTOMetadata.CUSTOMER_CUSTOMER_SELECTION_MEMBER_ITEM_OTO.CUSTOMER_INTERESTS, true, 160
		}, {
				BCcgTOMetadata.CUSTOMER_CUSTOMER_SELECTION_MEMBER_ITEM_OTO.PHONE, true, 120
		}, {
				BCcgTOMetadata.CUSTOMER_CUSTOMER_SELECTION_MEMBER_ITEM_OTO.EMAIL, true, 140
		}
		};

		convertToFields(fields, fieldArray);
		return gridConfig;
	}

	private static BCiGridConfigurationOTO createDefaultCustomerUserConfiguration() {

		BCigdGridConfigurationOTO gridConfig = createEmptyConfiguration();
		gridConfig.setName("Customer user default configuration");

		// add active descending by default
		List<BCiGridConfigSortOTO> sorts = new ArrayList<>();
		BCigdGridConfigSortOTO sort = new BCcgdGridConfigSortOTO();
		sort.setName(BCcgTOMetadata.CUSTOMER_CUSTOMER_USER_ITEM_OTO.CREATED_AT);
		sort.setType(BCnSortType.ASC);
		sorts.add(sort);
		gridConfig.setSort(sorts);

		List<BCiGridConfigFieldOTO> fields = new ArrayList<>();
		gridConfig.setFields(fields);

		Object[][] fieldArray = new Object[][] {
				{
						BCcgTOMetadata.CUSTOMER_CUSTOMER_USER_ITEM_OTO.CREATED_AT, true, 100
				}, {
				BCcgTOMetadata.CUSTOMER_CUSTOMER_USER_ITEM_OTO.CREATE_BY_USER_NAME, true, 110
		}, {
				BCcgTOMetadata.CUSTOMER_CUSTOMER_USER_ITEM_OTO.BUSINESS_CUSTOMER_NUMBER, true, 90
		}, {
				BCcgTOMetadata.CUSTOMER_CUSTOMER_USER_ITEM_OTO.CUSTOMER_NAME, true, 110
		}, {
				BCcgTOMetadata.CUSTOMER_CUSTOMER_USER_ITEM_OTO.JOB_NAME, true, 100
		}, {
				BCcgTOMetadata.CUSTOMER_CUSTOMER_USER_ITEM_OTO.SALUTATION, true, 60
		}, {
				BCcgTOMetadata.CUSTOMER_CUSTOMER_USER_ITEM_OTO.FIRST_NAME, true, 100
		}, {
				BCcgTOMetadata.CUSTOMER_CUSTOMER_USER_ITEM_OTO.LAST_NAME, true, 100
		}, {
				BCcgTOMetadata.CUSTOMER_CUSTOMER_USER_ITEM_OTO.STREET, true, 100
		}, {
				BCcgTOMetadata.CUSTOMER_CUSTOMER_USER_ITEM_OTO.STREET_NUMBER, true, 80
		}, {
				BCcgTOMetadata.CUSTOMER_CUSTOMER_USER_ITEM_OTO.ZIP, true, 80
		}, {
				BCcgTOMetadata.CUSTOMER_CUSTOMER_USER_ITEM_OTO.CITY, true, 100
		}, {
				BCcgTOMetadata.CUSTOMER_CUSTOMER_USER_ITEM_OTO.BUSINESS_PHONE, true, 100
		}, {
				BCcgTOMetadata.CUSTOMER_CUSTOMER_USER_ITEM_OTO.EMAIL, true, 160
		}, {
				BCcgTOMetadata.CUSTOMER_CUSTOMER_USER_ITEM_OTO.USER_ROLE, true, 120
		}, {
				BCcgTOMetadata.CUSTOMER_CUSTOMER_USER_ITEM_OTO.ACTIVE, true, 70
		}
		};

		convertToFields(fields, fieldArray);
		return gridConfig;
	}

	private static BCiGridConfigurationOTO createDefaultCustomerPerformanceConfiguration() {

		BCigdGridConfigurationOTO gridConfig = createEmptyConfiguration();
		gridConfig.setName("Customer performance default configuration");

		// add active descending by default
		List<BCiGridConfigSortOTO> sorts = new ArrayList<>();
		BCigdGridConfigSortOTO sort = new BCcgdGridConfigSortOTO();
		sort.setName(BCcgTOMetadata.CUSTOMER_CUSTOMER_PERFORMANCE_ITEM_OTO.CURRENT_YEAR_SALES_CONTRACT_DATE_BASED_APPLICATIONS);
		sort.setType(BCnSortType.DESC);
		sorts.add(sort);
		gridConfig.setSort(sorts);

		List<BCiGridConfigFieldOTO> fields = new ArrayList<>();
		gridConfig.setFields(fields);

		Object[][] fieldArray = new Object[][] {
				{
						BCcgTOMetadata.CUSTOMER_CUSTOMER_PERFORMANCE_ITEM_OTO.RESPONSIBLE_SALES_AREA_KAM_USER_NAME, true, 100
				}, {
				BCcgTOMetadata.CUSTOMER_CUSTOMER_PERFORMANCE_ITEM_OTO.IS_NEW_CUSTOMER, true, 70
		}, {
				BCcgTOMetadata.CUSTOMER_CUSTOMER_PERFORMANCE_ITEM_OTO.BUSINESS_CUSTOMER_NUMBER, true, 75
		}, {
				BCcgTOMetadata.CUSTOMER_CUSTOMER_PERFORMANCE_ITEM_OTO.CUSTOMER_NAME, true, 100
		}, {
				BCcgTOMetadata.CUSTOMER_CUSTOMER_PERFORMANCE_ITEM_OTO.STREET, false, 100
		}, {
				BCcgTOMetadata.CUSTOMER_CUSTOMER_PERFORMANCE_ITEM_OTO.STREET_NUMBER, false, 80
		}, {
				BCcgTOMetadata.CUSTOMER_CUSTOMER_PERFORMANCE_ITEM_OTO.CITY, true, 100
		}, {
				BCcgTOMetadata.CUSTOMER_CUSTOMER_PERFORMANCE_ITEM_OTO.ZIP, true, 50
		}, {
				BCcgTOMetadata.CUSTOMER_CUSTOMER_PERFORMANCE_ITEM_OTO.DEALER_NUMBER, true, 65
		}, {
				BCcgTOMetadata.CUSTOMER_CUSTOMER_PERFORMANCE_ITEM_OTO.DEALER_NAME, true, 100
		}, {
				BCcgTOMetadata.CUSTOMER_CUSTOMER_PERFORMANCE_ITEM_OTO.IS_DIRECT_CUSTOMER_CARE, false, 70
		}, {
				BCcgTOMetadata.CUSTOMER_CUSTOMER_PERFORMANCE_ITEM_OTO.CUSTOMER_CLASSIFICATION_NAME, true, 65
		}, {
				BCcgTOMetadata.CUSTOMER_CUSTOMER_PERFORMANCE_ITEM_OTO.CUSTOMER_TYPE, true, 100
		}, {
				BCcgTOMetadata.CUSTOMER_CUSTOMER_PERFORMANCE_ITEM_OTO.CUSTOMER_RELATION_TYPE, true, 95
		}, {
				BCcgTOMetadata.CUSTOMER_CUSTOMER_PERFORMANCE_ITEM_OTO.CONTRACT_TYPE_NAME, true, 160
		}, {
				BCcgTOMetadata.CUSTOMER_CUSTOMER_PERFORMANCE_ITEM_OTO.CONTRACT_USAGE_TYPE, true, 95
		}, {
				BCcgTOMetadata.CUSTOMER_CUSTOMER_PERFORMANCE_ITEM_OTO.CONTRACT_STATE, false, 150
		}, {
				BCcgTOMetadata.CUSTOMER_CUSTOMER_PERFORMANCE_ITEM_OTO.CONTRACT_VALID_UNTIL, false, 100
		}, {
				BCcgTOMetadata.CUSTOMER_CUSTOMER_PERFORMANCE_ITEM_OTO.CURRENT_YEAR_SALES_CONTRACT_DATE_BASED_APPLICATIONS, true, 100
		}, {
				BCcgTOMetadata.CUSTOMER_CUSTOMER_PERFORMANCE_ITEM_OTO.CURRENT_YEAR_FIRST_REGISTRATION_DATE_BASED_APPLICATIONS, true, 100
		}, {
				BCcgTOMetadata.CUSTOMER_CUSTOMER_PERFORMANCE_ITEM_OTO.CURRENT_YEAR_SALES_TARGET, true, 100
		}, {
				BCcgTOMetadata.CUSTOMER_CUSTOMER_PERFORMANCE_ITEM_OTO.CURRENT_YEAR_SALES_CONTRACT_DATE_BASED_PERCENTAGE, true, 100
		}, {
				BCcgTOMetadata.CUSTOMER_CUSTOMER_PERFORMANCE_ITEM_OTO.CURRENT_YEAR_FIRST_REGISTRATION_DATE_BASED_PERCENTAGE, true, 100
		}, {
				BCcgTOMetadata.CUSTOMER_CUSTOMER_PERFORMANCE_ITEM_OTO.PREVIOUS_YEAR_SALES_CONTRACT_DATE_BASED_APPLICATIONS, true, 100
		}, {
				BCcgTOMetadata.CUSTOMER_CUSTOMER_PERFORMANCE_ITEM_OTO.PREVIOUS_YEAR_FIRST_REGISTRATION_DATE_BASED_APPLICATIONS, true, 100
		}, {
				BCcgTOMetadata.CUSTOMER_CUSTOMER_PERFORMANCE_ITEM_OTO.CURRENT_QUARTER_SALES_TARGET, true, 100
		}, {
				BCcgTOMetadata.CUSTOMER_CUSTOMER_PERFORMANCE_ITEM_OTO.CURRENT_QUARTER_FIRST_REGISTRATION_DATE_BASED_APPLICATIONS, true, 100
		}, {
				BCcgTOMetadata.CUSTOMER_CUSTOMER_PERFORMANCE_ITEM_OTO.CURRENT_QUARTER_FIRST_REGISTRATION_DATE_BASED_PERCENTAGE, true, 100
		}, {
				BCcgTOMetadata.CUSTOMER_CUSTOMER_PERFORMANCE_ITEM_OTO.CURRENT_QUARTER_SALES_CONTRACT_DATE_BASED_APPLICATIONS, true, 100
		}, {
				BCcgTOMetadata.CUSTOMER_CUSTOMER_PERFORMANCE_ITEM_OTO.CURRENT_QUARTER_SALES_CONTRACT_DATE_BASED_PERCENTAGE, true, 100
		}, {
				BCcgTOMetadata.CUSTOMER_CUSTOMER_PERFORMANCE_ITEM_OTO.NEXT_YEAR_SALES_TARGET, true, 100
		}
		};

		convertToFields(fields, fieldArray);
		return gridConfig;
	}

	private static BCiGridConfigurationOTO createDefaultTaskConfiguration() {

		BCigdGridConfigurationOTO gridConfig = createEmptyConfiguration();
		gridConfig.setName("Task default configuration");

		// add deadline ascending by default
		List<BCiGridConfigSortOTO> sorts = new ArrayList<>();
		BCigdGridConfigSortOTO sort = new BCcgdGridConfigSortOTO();
		sort.setName(BCcgTOMetadata.TASK_TASK_ITEM_OTO.DEADLINE);
		sort.setType(BCnSortType.ASC);
		sorts.add(sort);
		gridConfig.setSort(sorts);

		List<BCiGridConfigFieldOTO> fields = new ArrayList<>();
		gridConfig.setFields(fields);

		Object[][] fieldArray = new Object[][] {
				{
						BCcgTOMetadata.TASK_TASK_ITEM_OTO.TRAFFIC_LIGHT, true, 70
				}, {
				BCcgTOMetadata.TASK_TASK_ITEM_OTO.RESPONSIBLE_USER_NAME, true, 100
		}, {
				BCcgTOMetadata.TASK_TASK_ITEM_OTO.TASK_CATEGORY_NAME, true, 100
		}, {
				BCcgTOMetadata.TASK_TASK_ITEM_OTO.DESCRIPTION, true, 120
		}, {
				BCcgTOMetadata.TASK_TASK_ITEM_OTO.DEALER_NUMBER, true, 60
		}, {
				BCcgTOMetadata.TASK_TASK_ITEM_OTO.DEALER_NAME, true, 100
		}, {
				BCcgTOMetadata.TASK_TASK_ITEM_OTO.TASK_CREATED_AT, true, 90
		}, {
				BCcgTOMetadata.TASK_TASK_ITEM_OTO.TASK_CREATED_BY_USER_NAME, true, 100
		}, {
				BCcgTOMetadata.TASK_TASK_ITEM_OTO.DEADLINE, true, 90
		}, {
				BCcgTOMetadata.TASK_TASK_ITEM_OTO.STATE, true, 80
		}, {
				BCcgTOMetadata.TASK_TASK_ITEM_OTO.STATE_CHANGED_AT, true, 90
		}, {
				BCcgTOMetadata.TASK_TASK_ITEM_OTO.STATE_CHANGED_BY_USER_NAME, true, 100
		}, {
				BCcgTOMetadata.TASK_TASK_ITEM_OTO.COMMENT, true, 120
		},
		};

		convertToFields(fields, fieldArray);
		return gridConfig;
	}

	private static BCiGridConfigurationOTO createDefaultContactConfiguration() {

		BCigdGridConfigurationOTO gridConfig = createEmptyConfiguration();
		gridConfig.setName("Contact default configuration");

		// add deadline ascending by default
		List<BCiGridConfigSortOTO> sorts = new ArrayList<>();
		BCigdGridConfigSortOTO sort = new BCcgdGridConfigSortOTO();
		sort.setName(BCcgTOMetadata.CONTACT_CONTACT_ITEM_OTO.CONTACT_START_DATE);
		sort.setType(BCnSortType.DESC);
		sorts.add(sort);
		gridConfig.setSort(sorts);

		List<BCiGridConfigFieldOTO> fields = new ArrayList<>();
		gridConfig.setFields(fields);

		Object[][] fieldArray = new Object[][] {
				{
						BCcgTOMetadata.CONTACT_CONTACT_ITEM_OTO.TRAFFIC_LIGHT, true, 80
				}, {
				BCcgTOMetadata.CONTACT_CONTACT_ITEM_OTO.CONTACT_START_DATE, true, 100
		}, {
				BCcgTOMetadata.CONTACT_CONTACT_ITEM_OTO.RESPONSIBLE_USER_NAME, true, 100
		}, {
				BCcgTOMetadata.CONTACT_CONTACT_ITEM_OTO.CONTACT_TARGET_TYPE, true, 80
		}, {
				BCcgTOMetadata.CONTACT_CONTACT_ITEM_OTO.CONTACT_TARGET_NUMBER, true, 70
		}, {
				BCcgTOMetadata.CONTACT_CONTACT_ITEM_OTO.CONTACT_TARGET_NAME, true, 100
		}, {
				BCcgTOMetadata.CONTACT_CONTACT_ITEM_OTO.CONTACT_TARGET_ZIP, true, 60
		}, {
				BCcgTOMetadata.CONTACT_CONTACT_ITEM_OTO.CONTACT_TARGET_CITY, true, 100
		}, {
				BCcgTOMetadata.CONTACT_CONTACT_ITEM_OTO.CUSTOMER_CLASSIFICATION_NAME, true, 65
		}, {
				BCcgTOMetadata.CONTACT_CONTACT_ITEM_OTO.CONTACT_TYPE, true, 140
		}, {
				BCcgTOMetadata.CONTACT_CONTACT_ITEM_OTO.CONTACT_CATEGORY_NAME, true, 100
		}, {
				BCcgTOMetadata.CONTACT_CONTACT_ITEM_OTO.IS_CONFIDENTIAL, false, 80
		}, {
				BCcgTOMetadata.CONTACT_CONTACT_ITEM_OTO.CONTACT_CREATED_BY_USER_NAME, true, 100
		}, {
				BCcgTOMetadata.CONTACT_CONTACT_ITEM_OTO.CONTACT_CREATED_AT, true, 100
		}
		};

		convertToFields(fields, fieldArray);
		return gridConfig;
	}

	private static BCiGridConfigurationOTO createDealerContactConfiguration() {

		BCigdGridConfigurationOTO gridConfig = createEmptyConfiguration();
		gridConfig.setName("Contact default configuration");

		// add deadline ascending by default
		List<BCiGridConfigSortOTO> sorts = new ArrayList<>();
		BCigdGridConfigSortOTO sort = new BCcgdGridConfigSortOTO();
		sort.setName(BCcgTOMetadata.CONTACT_CONTACT_ITEM_OTO.CONTACT_START_DATE);
		sort.setType(BCnSortType.DESC);
		sorts.add(sort);
		gridConfig.setSort(sorts);

		List<BCiGridConfigFieldOTO> fields = new ArrayList<>();
		gridConfig.setFields(fields);

		Object[][] fieldArray = new Object[][] {
				{
						BCcgTOMetadata.CONTACT_CONTACT_ITEM_OTO.TRAFFIC_LIGHT, true, 80
				}, {
				BCcgTOMetadata.CONTACT_CONTACT_ITEM_OTO.CONTACT_START_DATE, true, 100
		}, {
				BCcgTOMetadata.CONTACT_CONTACT_ITEM_OTO.RESPONSIBLE_USER_NAME, true, 100
		}, {
				BCcgTOMetadata.CONTACT_CONTACT_ITEM_OTO.CONTACT_TYPE, true, 140
		}, {
				BCcgTOMetadata.CONTACT_CONTACT_ITEM_OTO.CONTACT_CATEGORY_NAME, true, 100
		}, {
				BCcgTOMetadata.CONTACT_CONTACT_ITEM_OTO.IS_CONFIDENTIAL, false, 80
		}, {
				BCcgTOMetadata.CONTACT_CONTACT_ITEM_OTO.CONTACT_CREATED_BY_USER_NAME, true, 100
		}, {
				BCcgTOMetadata.CONTACT_CONTACT_ITEM_OTO.CONTACT_CREATED_AT, true, 100
		}
		};

		convertToFields(fields, fieldArray);
		return gridConfig;
	}

	private static BCiGridConfigurationOTO createDefaultUserConfiguration() {

		BCigdGridConfigurationOTO gridConfig = createEmptyConfiguration();
		gridConfig.setName("User default configuration");

		// add active descending by default
		List<BCiGridConfigSortOTO> sorts = new ArrayList<>();
		BCigdGridConfigSortOTO sort = new BCcgdGridConfigSortOTO();
		sort.setName(BCcgTOMetadata.ADMIN_USER_ITEM_OTO.LAST_NAME);
		sort.setType(BCnSortType.ASC);
		sorts.add(sort);
		gridConfig.setSort(sorts);

		List<BCiGridConfigFieldOTO> fields = new ArrayList<>();
		gridConfig.setFields(fields);

		Object[][] fieldArray = new Object[][] {
				{
						BCcgTOMetadata.ADMIN_USER_ITEM_OTO.ACTIVE, true, 70
				}, {
				BCcgTOMetadata.ADMIN_USER_ITEM_OTO.LAST_NAME, true, 100
		}, {
				BCcgTOMetadata.ADMIN_USER_ITEM_OTO.FIRST_NAME, true, 100
		}, {
				BCcgTOMetadata.ADMIN_USER_ITEM_OTO.LOGIN_NAME, true, 120
		}, {
				BCcgTOMetadata.ADMIN_USER_ITEM_OTO.EMAIL, true, 165
		}, {
				BCcgTOMetadata.ADMIN_USER_ITEM_OTO.PEUGEOT_USER_ROLE, true, 160
		}, {
				BCcgTOMetadata.ADMIN_USER_ITEM_OTO.PEUGEOT_SALES_AREAS, true, 110
		}, {
				BCcgTOMetadata.ADMIN_USER_ITEM_OTO.PEUGEOT_EXTERNAL_USER_IDENT, true, 110
		}, {
				BCcgTOMetadata.ADMIN_USER_ITEM_OTO.PEUGEOT_RRDI_NUMBER, false, 100
		}, {
				BCcgTOMetadata.ADMIN_USER_ITEM_OTO.PEUGEOT_DEALER_NUMBER, true, 110
		}, {
				BCcgTOMetadata.ADMIN_USER_ITEM_OTO.PEUGEOT_DEALER_NAME, true, 160
		}, {
				BCcgTOMetadata.ADMIN_USER_ITEM_OTO.CITROEN_USER_ROLE, true, 160
		}, {
				BCcgTOMetadata.ADMIN_USER_ITEM_OTO.CITROEN_SALES_AREAS, true, 110
		}, {
				BCcgTOMetadata.ADMIN_USER_ITEM_OTO.CITROEN_EXTERNAL_USER_IDENT, true, 110
		}, {
				BCcgTOMetadata.ADMIN_USER_ITEM_OTO.CITROEN_RRDI_NUMBER, false, 100
		}, {
				BCcgTOMetadata.ADMIN_USER_ITEM_OTO.CITROEN_DEALER_NUMBER, true, 110
		}, {
				BCcgTOMetadata.ADMIN_USER_ITEM_OTO.CITROEN_DEALER_NAME, true, 160
		}, {
				BCcgTOMetadata.ADMIN_USER_ITEM_OTO.DS_USER_ROLE, true, 160
		}, {
				BCcgTOMetadata.ADMIN_USER_ITEM_OTO.DS_SALES_AREAS, true, 110
		}, {
				BCcgTOMetadata.ADMIN_USER_ITEM_OTO.DS_EXTERNAL_USER_IDENT, true, 110
		}, {
				BCcgTOMetadata.ADMIN_USER_ITEM_OTO.DS_RRDI_NUMBER, false, 100
		}, {
				BCcgTOMetadata.ADMIN_USER_ITEM_OTO.DS_DEALER_NUMBER, true, 110
		}, {
				BCcgTOMetadata.ADMIN_USER_ITEM_OTO.DS_DEALER_NAME, true, 160
		}
		};

		convertToFields(fields, fieldArray);
		return gridConfig;
	}

	private static BCiGridConfigurationOTO createDefaultCarBonusApplicationConfiguration() {

		BCigdGridConfigurationOTO gridConfig = createEmptyConfiguration();
		gridConfig.setName("Car bonus application default configuration");

		List<BCiGridConfigSortOTO> sorts = new ArrayList<>();
		BCigdGridConfigSortOTO sort = new BCcgdGridConfigSortOTO();
		sort.setName(BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ITEM_OTO.APPLICATION_CREATED_AT);
		sort.setType(BCnSortType.DESC);
		sorts.add(sort);
		gridConfig.setSort(sorts);

		List<BCiGridConfigFieldOTO> fields = new ArrayList<>();
		gridConfig.setFields(fields);

		Object[][] fieldArray = new Object[][] {
				{ BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ITEM_OTO.CAR_BONUS_APPLICATION_ID, true, 40 },
				{ BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ITEM_OTO.BUSINESS_CUSTOMER_NUMBER, true, 80 },
				{ BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ITEM_OTO.CUSTOMER_NAME, false, 100 },
				{ BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ITEM_OTO.RESPONSIBLE_SALES_AREA_KAM_USER_NAME, true, 120 },
				{ BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ITEM_OTO.RESPONSIBLE_SALES_AREA_B2B_USER_NAME, true, 120 },
				{ BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ITEM_OTO.DEALER_NUMBER, true, 80 },
				{ BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ITEM_OTO.DEALER_NAME, false, 100 },
				{
						BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ITEM_OTO.APPLICATION_NUMBER, true, 80
				}, {
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ITEM_OTO.APPLICATION_CREATED_AT, true, 100
		}, {
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ITEM_OTO.APPLICATION_CREATED_BY_USER_NAME, true, 100
		}, {
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ITEM_OTO.CUSTOMER_CONTRACT_TYPE_NAME, true, 140
		}, {
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ITEM_OTO.SALES_CONTRACT_DATE, true, 120
		}, {
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ITEM_OTO.CURRENT_SALES_CONTRACT_DATE, true, 120
		}, {
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ITEM_OTO.ORDER_NUMBER, true, 140
		}, {
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ITEM_OTO.CAR_MODEL_NAME, true, 130
		}, {
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ITEM_OTO.DISCOUNT, true, 90
		}, {
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ITEM_OTO.BONUS, true, 80
		}, {
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ITEM_OTO.EMPLOYEE_CERTIFICATE_NUMBER, true, 100
		}, {
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ITEM_OTO.BANK_PRODUCT_NUMBER, true, 100
		}, {
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ITEM_OTO.EXTERNAL_VIN, true, 110
		}, {
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ITEM_OTO.EXTERNAL_LICENCE_PLATE, true, 90
		}, {
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ITEM_OTO.EXTERNAL_SALES_CONTRACT_DATE, false, 115
		}, {
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ITEM_OTO.EXTERNAL_SALES_CONTRACT_NUMBER, false, 95
		}, {
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ITEM_OTO.EXTERNAL_REGISTRATION_DATE, true, 85
		}, {
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ITEM_OTO.EXTERNAL_CUSTOMER_NAME, true, 105
		}, {
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ITEM_OTO.EXTERNAL_CAR_LINE_NAME, true, 85
		}, {
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ITEM_OTO.EXTERNAL_CAR_VERSION, false, 100
		}, {
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ITEM_OTO.EXTERNAL_CAR_FUEL_CODE, false, 100
		}, {
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ITEM_OTO.FINANCING_PROVIDER_NAME, false, 150
		}, {
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ITEM_OTO.EXTERNAL_CUSTOMER_CONTRACT_USAGE_TYPE, false, 60
		}, {
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ITEM_OTO.APPLICATION_STATE, true, 130
		}, {
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ITEM_OTO.APPLICATION_STATE_CHANGED_BY_USER_NAME, true, 100
		}, {
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ITEM_OTO.APPLICATION_STATE_CHANGED_AT, true, 100
		}, {
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ITEM_OTO.APPLICATION_EXPORTED_AT, true, 100
		}, {
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ITEM_OTO.APPLICATION_FAULTS, true, 110
		}, {
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ITEM_OTO.CHARGED_BACK, true, 120
		}, {
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ITEM_OTO.AMOUNT, true, 80
		}, {
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ITEM_OTO.PAYMENT_DATE, true, 85
		}, {
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ITEM_OTO.PAYMENT_NUMBER, true, 70
		}, {
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ITEM_OTO.MORE_PAYMENTS, true, 50
		}, {
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ITEM_OTO.TOTAL_VEHICLE_COUNT, false, 50
		}, {
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ITEM_OTO.ESTIMATED_TOTAL_VEHICLE_COUNT, false, 50
		}
		};

		convertToFields(fields, fieldArray);
		return gridConfig;
	}

	private static BCiGridConfigurationOTO createDefaultExternalSystemLogConfiguration() {
		BCigdGridConfigurationOTO gridConfig = createEmptyConfiguration();
		gridConfig.setName("External system log default configuration");

		// add ascending by default
		List<BCiGridConfigSortOTO> sorts = new ArrayList<>();
		BCigdGridConfigSortOTO sort = new BCcgdGridConfigSortOTO();
		sort.setName(BCcgTOMetadata.EXTSYS_EXTERNAL_SYSTEM_LOG_ITEM_OTO.PERFORMED_AT);
		sort.setType(BCnSortType.DESC);
		sorts.add(sort);
		gridConfig.setSort(sorts);

		List<BCiGridConfigFieldOTO> fields = new ArrayList<>();
		gridConfig.setFields(fields);

		Object[][] fieldArray = new Object[][] {
				{
						BCcgTOMetadata.EXTSYS_EXTERNAL_SYSTEM_LOG_ITEM_OTO.DOCUMENT_ID, true, 80
				}, {
				BCcgTOMetadata.EXTSYS_EXTERNAL_SYSTEM_LOG_ITEM_OTO.DATA_EXPORT_TYPE, true, 180
		}, {
				BCcgTOMetadata.EXTSYS_EXTERNAL_SYSTEM_LOG_ITEM_OTO.PERFORMED_AT, true, 110
		}, {
				BCcgTOMetadata.EXTSYS_EXTERNAL_SYSTEM_LOG_ITEM_OTO.PERFORMED_BY_USER_NAME, true, 130
		}, {
				BCcgTOMetadata.EXTSYS_EXTERNAL_SYSTEM_LOG_ITEM_OTO.PROCESSED_RECORD_COUNT, true, 130
		}
		};

		convertToFields(fields, fieldArray);
		return gridConfig;
	}

	private static BCiGridConfigurationOTO createDefaultCarModelConfiguration() {

		BCigdGridConfigurationOTO gridConfig = createEmptyConfiguration();
		gridConfig.setName("Car model default configuration");

		// add active descending by default
		List<BCiGridConfigSortOTO> sorts = new ArrayList<>();
		BCigdGridConfigSortOTO sort = new BCcgdGridConfigSortOTO();
		sort.setName(BCcgTOMetadata.ADMIN_CAR_MODEL_SET_ITEM_OTO.ACTIVE);
		sort.setType(BCnSortType.ASC);
		sorts.add(sort);
		gridConfig.setSort(sorts);

		List<BCiGridConfigFieldOTO> fields = new ArrayList<>();
		gridConfig.setFields(fields);

		Object[][] fieldArray = new Object[][] {
				{ BCcgFacadeTOMetadata.ADMIN_CAR_MODEL_ITEM_OTO.IS_ACTIVE, true, 70 },
				{ BCcgFacadeTOMetadata.ADMIN_CAR_MODEL_ITEM_OTO.STATE, false, 120 },
				{ BCcgFacadeTOMetadata.ADMIN_CAR_MODEL_ITEM_OTO.SIGNIFICANT, false, 70 },
				{ BCcgFacadeTOMetadata.ADMIN_CAR_MODEL_ITEM_OTO.IS_USED, true, 70 },
				{ BCcgFacadeTOMetadata.ADMIN_CAR_MODEL_ITEM_OTO.YEAR, true, 80 },
				{ BCcgFacadeTOMetadata.ADMIN_CAR_MODEL_ITEM_OTO.CAR_MODEL_CODE, true, 120 },
				{ BCcgFacadeTOMetadata.ADMIN_CAR_MODEL_ITEM_OTO.CAR_MODEL_TYPE, true, 100 },
				{ BCcgFacadeTOMetadata.ADMIN_CAR_MODEL_ITEM_OTO.CAR_MODEL_NAME, true, 170 },
				{ BCcgFacadeTOMetadata.ADMIN_CAR_MODEL_ITEM_OTO.CAR_LINE_CODE, true, 120 },
				{ BCcgFacadeTOMetadata.ADMIN_CAR_MODEL_ITEM_OTO.CAR_LINE_NAME, true, 120 },
				{ BCcgFacadeTOMetadata.ADMIN_CAR_MODEL_ITEM_OTO.CAR_BODY_CONDITION, true, 100 },
				{ BCcgFacadeTOMetadata.ADMIN_CAR_MODEL_ITEM_OTO.CAR_DESIGN_CONDITION, true, 100 },
				{ BCcgFacadeTOMetadata.ADMIN_CAR_MODEL_ITEM_OTO.CAR_ENGINE_CONDITION, true, 100 },
				{ BCcgFacadeTOMetadata.ADMIN_CAR_MODEL_ITEM_OTO.CAR_GEAR_BOX_CONDITION, true, 100 },
				{ BCcgFacadeTOMetadata.ADMIN_CAR_MODEL_ITEM_OTO.COUNTRY_CONDITION, true, 100 },
				{ BCcgFacadeTOMetadata.ADMIN_CAR_MODEL_ITEM_OTO.CUSTOMER_SEGMENT_CONDITION, true, 100 },
				{ BCcgFacadeTOMetadata.ADMIN_CAR_MODEL_ITEM_OTO.CAR_MODEL_YEAR_CONDITION, true, 100 },
				{ BCcgFacadeTOMetadata.ADMIN_CAR_MODEL_ITEM_OTO.CAR_FUEL_TYPE_CONDITION, true, 100 },
				{ BCcgFacadeTOMetadata.ADMIN_CAR_MODEL_ITEM_OTO.CAR_UTILIZATION_CONDITION, true, 100 },
				{ BCcgFacadeTOMetadata.ADMIN_CAR_MODEL_ITEM_OTO.CREATED_BY_USER_NAME, true, 120 },
				{ BCcgFacadeTOMetadata.ADMIN_CAR_MODEL_ITEM_OTO.CREATED_AT, false, 100 },
				{ BCcgFacadeTOMetadata.ADMIN_CAR_MODEL_ITEM_OTO.CHANGED_BY_USER_NAME, true, 120 },
				{ BCcgFacadeTOMetadata.ADMIN_CAR_MODEL_ITEM_OTO.CHANGED_AT, true, 100 },
				{ BCcgFacadeTOMetadata.ADMIN_CAR_MODEL_ITEM_OTO.CAR_MODEL_ID, true, 50 },
				{ BCcgFacadeTOMetadata.ADMIN_CAR_MODEL_ITEM_OTO.LCDV_CODE, true, 120 }
		};

		convertToFields(fields, fieldArray);
		return gridConfig;
	}

	//createDefaultExternalBankProductConfiguration
	private static BCiGridConfigurationOTO createDefaultExternalBankProductConfiguration() {

		BCigdGridConfigurationOTO gridConfig = createEmptyConfiguration();
		gridConfig.setName("External Bank Product default configuration");

		// add active descending by default
		List<BCiGridConfigSortOTO> sorts = new ArrayList<>();
		BCigdGridConfigSortOTO sort = new BCcgdGridConfigSortOTO();
		sort.setName(BCcgTOMetadata.SYSTEM_EXTERNAL_BANK_PRODUCT_ITEM_OTO.INVOICE_DATE);
		sort.setType(BCnSortType.DESC);
		sorts.add(sort);
		gridConfig.setSort(sorts);

		List<BCiGridConfigFieldOTO> fields = new ArrayList<>();
		gridConfig.setFields(fields);

		Object[][] fieldArray = new Object[][] {
				{ BCcgTOMetadata.SYSTEM_EXTERNAL_BANK_PRODUCT_ITEM_OTO.BANK_PRODUCT_NUMBER, true, 90 },
				{ BCcgTOMetadata.SYSTEM_EXTERNAL_BANK_PRODUCT_ITEM_OTO.BANK_PRODUCT_CODE, true, 100 },
				{ BCcgTOMetadata.SYSTEM_EXTERNAL_BANK_PRODUCT_ITEM_OTO.BANK_PRODUCT_NAME, true, 300 },
				{ BCcgTOMetadata.SYSTEM_EXTERNAL_BANK_PRODUCT_ITEM_OTO.CAMPAIGN_NAME, true, 160 },
				{ BCcgTOMetadata.SYSTEM_EXTERNAL_BANK_PRODUCT_ITEM_OTO.DEALER_NUMBER, true, 90 },
				{ BCcgTOMetadata.SYSTEM_EXTERNAL_BANK_PRODUCT_ITEM_OTO.CUSTOMER_CONTRACT_USAGE_TYPES, true, 70 },
				{ BCcgTOMetadata.SYSTEM_EXTERNAL_BANK_PRODUCT_ITEM_OTO.VIN, true, 160 },
				{ BCcgTOMetadata.SYSTEM_EXTERNAL_BANK_PRODUCT_ITEM_OTO.REQUEST_DATE, true, 100 },
				{ BCcgTOMetadata.SYSTEM_EXTERNAL_BANK_PRODUCT_ITEM_OTO.AMOUNT, true, 120 },
				{ BCcgTOMetadata.SYSTEM_EXTERNAL_BANK_PRODUCT_ITEM_OTO.INVOICE_DATE, true, 130 },
				{ BCcgTOMetadata.SYSTEM_EXTERNAL_BANK_PRODUCT_ITEM_OTO.DELETED, true, 70 }
		};

		convertToFields(fields, fieldArray);
		return gridConfig;
	}

	//createDefaultCustomerContractConditionConfiguration
	private static BCiGridConfigurationOTO createDefaultCustomerContractConditionConfiguration() {

		BCigdGridConfigurationOTO gridConfig = createEmptyConfiguration();
		gridConfig.setName("Customer Contract Condition default configuration");

		// add active descending by default
		List<BCiGridConfigSortOTO> sorts = new ArrayList<>();
		BCigdGridConfigSortOTO sort = new BCcgdGridConfigSortOTO();
		sort.setName(BCcgTOMetadata.ADMIN_CUSTOMER_CONTRACT_CONDITION_ITEM_OTO.VALID_SINCE);
		sort.setType(BCnSortType.DESC);
		sorts.add(sort);
		gridConfig.setSort(sorts);

		List<BCiGridConfigFieldOTO> fields = new ArrayList<>();
		gridConfig.setFields(fields);

		Object[][] fieldArray = new Object[][] {
				{ BCcgTOMetadata.ADMIN_CUSTOMER_CONTRACT_CONDITION_ITEM_OTO.CAR_MODEL_SET_CODE, true, 120 },
				{ BCcgTOMetadata.ADMIN_CUSTOMER_CONTRACT_CONDITION_ITEM_OTO.CUSTOMER_CONTRACT_TYPE_NAME, true, 220 },
				{ BCcgTOMetadata.ADMIN_CUSTOMER_CONTRACT_CONDITION_ITEM_OTO.ACTIVE, true, 90 },
				{ BCcgTOMetadata.ADMIN_CUSTOMER_CONTRACT_CONDITION_ITEM_OTO.VALID_SINCE, true, 100 },
				{ BCcgTOMetadata.ADMIN_CUSTOMER_CONTRACT_CONDITION_ITEM_OTO.VALID_UNTIL, true, 100 },
				{ BCcgTOMetadata.ADMIN_CUSTOMER_CONTRACT_CONDITION_ITEM_OTO.CAR_MODEL_COUNT, true, 120 },
				{ BCcgTOMetadata.ADMIN_CUSTOMER_CONTRACT_CONDITION_ITEM_OTO.CREATED_AT, true, 120 },
				{ BCcgTOMetadata.ADMIN_CUSTOMER_CONTRACT_CONDITION_ITEM_OTO.CREATED_BY_USER_NAME, true, 160 },
				{ BCcgTOMetadata.ADMIN_CUSTOMER_CONTRACT_CONDITION_ITEM_OTO.DOCUMENT_NAME, true, 220 },
				{ BCcgTOMetadata.ADMIN_CUSTOMER_CONTRACT_CONDITION_ITEM_OTO.CUSTOMER_CONTRACT_COUNT, true, 130 },
				{ BCcgTOMetadata.ADMIN_CUSTOMER_CONTRACT_CONDITION_ITEM_OTO.CAR_BONUS_APPLICATION_COUNT, true, 130 },
				{ BCcgTOMetadata.ADMIN_CUSTOMER_CONTRACT_CONDITION_ITEM_OTO.CUSTOMER_CONTRACT_CONDITION_ID, true, 130 }
		};

		convertToFields(fields, fieldArray);
		return gridConfig;
	}

	private static BCiGridConfigurationOTO createDefaultCarModelSetConfiguration() {

		BCigdGridConfigurationOTO gridConfig = createEmptyConfiguration();
		gridConfig.setName("Car model set default configuration");

		// add active descending by default
		List<BCiGridConfigSortOTO> sorts = new ArrayList<>();
		BCigdGridConfigSortOTO sort = new BCcgdGridConfigSortOTO();
		sort.setName(BCcgTOMetadata.ADMIN_CAR_MODEL_SET_ITEM_OTO.ACTIVE);
		sort.setType(BCnSortType.ASC);
		sorts.add(sort);
		gridConfig.setSort(sorts);

		List<BCiGridConfigFieldOTO> fields = new ArrayList<>();
		gridConfig.setFields(fields);

		Object[][] fieldArray = new Object[][] {
				{ BCcgTOMetadata.ADMIN_CAR_MODEL_SET_ITEM_OTO.ACTIVE, true, 70 },
				{ BCcgTOMetadata.ADMIN_CAR_MODEL_SET_ITEM_OTO.USED, true, 70 },
				{ BCcgTOMetadata.ADMIN_CAR_MODEL_SET_ITEM_OTO.YEAR, true, 100 },
				{ BCcgTOMetadata.ADMIN_CAR_MODEL_SET_ITEM_OTO.CAR_MODEL_SET_CODE, true, 120 },
				{ BCcgTOMetadata.ADMIN_CAR_MODEL_SET_ITEM_OTO.CAR_MODEL_SET_TYPE, true, 100 },
				{ BCcgTOMetadata.ADMIN_CAR_MODEL_SET_ITEM_OTO.CAR_MODEL_SET_NAME, true, 170 },
				{ BCcgTOMetadata.ADMIN_CAR_MODEL_SET_ITEM_OTO.CAR_MODEL_COUNT, true, 100 },
				{ BCcgTOMetadata.ADMIN_CAR_MODEL_SET_ITEM_OTO.CAR_MODEL_SET_DESCRIPTION, true, 170 },
				{ BCcgTOMetadata.ADMIN_CAR_MODEL_SET_ITEM_OTO.CREATED_BY_USER_NAME, true, 120 },
				{ BCcgTOMetadata.ADMIN_CAR_MODEL_SET_ITEM_OTO.CREATED_AT, false, 100 },
				{ BCcgTOMetadata.ADMIN_CAR_MODEL_SET_ITEM_OTO.CHANGED_BY_USER_NAME, true, 120 },
				{ BCcgTOMetadata.ADMIN_CAR_MODEL_SET_ITEM_OTO.CHANGED_AT, true, 160 },
				{ BCcgTOMetadata.ADMIN_CAR_MODEL_SET_ITEM_OTO.CAR_MODEL_SET_ID, true, 100 }
		};

		convertToFields(fields, fieldArray);
		return gridConfig;
	}

	private static BCiGridConfigurationOTO createDefaultCarBonusApplicationAdvertisingSubsidyConfiguration() {

		BCigdGridConfigurationOTO gridConfig = createEmptyConfiguration();
		gridConfig.setName("Car bonus application advertising subsidy default configuration");

		// add active descending by default
		List<BCiGridConfigSortOTO> sorts = new ArrayList<>();
		BCigdGridConfigSortOTO sort = new BCcgdGridConfigSortOTO();
		sort.setName(BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_ITEM_OTO.APPLICATION_CREATED_AT);
		sort.setType(BCnSortType.DESC);
		sorts.add(sort);
		gridConfig.setSort(sorts);

		List<BCiGridConfigFieldOTO> fields = new ArrayList<>();
		gridConfig.setFields(fields);

//		CarBonusApplicationAdvertisingSubsidyItemOTOModel

		Object[][] fieldArray = new Object[][] {
				{ BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_ITEM_OTO.BUSINESS_CUSTOMER_NUMBER, true, 80 },
				{ BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_ITEM_OTO.APPLICATION_NUMBER, true, 100 },
				{ BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_ITEM_OTO.DEALER_NUMBER_FOR_CUSTOMER, true, 100 },
				{ BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_ITEM_OTO.APPLICATION_CREATED_AT, true, 100 },
				{ BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_ITEM_OTO.APPLICATION_CREATED_BY_USER_NAME, true, 100 },
				{ BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_ITEM_OTO.CUSTOMER_CONTRACT_TYPE_NAME, true, 140 },
				{ BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_ITEM_OTO.DISCOUNT, true, 90 },
				{ BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_ITEM_OTO.BONUS, true, 90 },
				{ BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_ITEM_OTO.EXTERNAL_VIN, true, 110 },
				{ BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_ITEM_OTO.EXTERNAL_LICENCE_PLATE, false, 90 },
				{ BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_ITEM_OTO.EXTERNAL_SALES_CONTRACT_DATE, true, 115 },
				{ BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_ITEM_OTO.EXTERNAL_SALES_CONTRACT_NUMBER, true, 95 },
				{ BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_ITEM_OTO.EXTERNAL_REGISTRATION_DATE, true, 85 },
				{ BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_ITEM_OTO.EXTERNAL_CUSTOMER_NAME, true, 105 },
				{ BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_ITEM_OTO.EXTERNAL_CAR_LINE_NAME, true, 85 },
				{ BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_ITEM_OTO.APPLICATION_ADVERTISING_SUBSIDY_STATE, true, 100 },
				{ BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_ITEM_OTO.AMOUNT, true, 80 },
				{ BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_ITEM_OTO.PAYMENT_DATE, true, 85 },
				{ BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_ITEM_OTO.PAYMENT_NUMBER, true, 70 },
				{ BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_ITEM_OTO.MORE_PAYMENTS, true, 50 },
		};

		convertToFields(fields, fieldArray);
		return gridConfig;
	}

	private static BCiGridConfigurationOTO createDefaultExternalCarGridConfiguration() {
		BCigdGridConfigurationOTO gridConfig = createEmptyConfiguration();
		gridConfig.setName("Car bonus application advertising subsidy default configuration");

		// add active descending by default
		List<BCiGridConfigSortOTO> sorts = new ArrayList<>();
		BCigdGridConfigSortOTO sort = new BCcgdGridConfigSortOTO();
		sort.setName(BCcgTOMetadata.CAR_EXTERNAL_CAR_ITEM_OTO.APPLICATION_NUMBER);
		sort.setType(BCnSortType.DESC);
		sorts.add(sort);
		gridConfig.setSort(sorts);

		List<BCiGridConfigFieldOTO> fields = new ArrayList<>();
		gridConfig.setFields(fields);

//		CarBonusApplicationAdvertisingSubsidyItemOTOModel

		Object[][] fieldArray = new Object[][] {
				{ BCcgTOMetadata.CAR_EXTERNAL_CAR_ITEM_OTO.APPLICATION_NUMBER, true, 100 },
				{ BCcgTOMetadata.CAR_EXTERNAL_CAR_ITEM_OTO.APPLICATION_STATE, true, 170 },
				{ BCcgTOMetadata.CAR_EXTERNAL_CAR_ITEM_OTO.CUSTOMER_CONTRACT_TYPE_NAME, true, 210 },
				{ BCcgTOMetadata.CAR_EXTERNAL_CAR_ITEM_OTO.BUSINESS_CUSTOMER_NUMBER, true, 100 },
				{ BCcgTOMetadata.CAR_EXTERNAL_CAR_ITEM_OTO.CUSTOMER_NAME, true, 170 },
				{ BCcgTOMetadata.CAR_EXTERNAL_CAR_ITEM_OTO.ORDER_NUMBER, true, 140 },
				{ BCcgTOMetadata.CAR_EXTERNAL_CAR_ITEM_OTO.ORDER_DATE, true, 100 },
				{ BCcgTOMetadata.CAR_EXTERNAL_CAR_ITEM_OTO.PRODUCTION_ORDER_NUMBER, true, 80 },
				{ BCcgTOMetadata.CAR_EXTERNAL_CAR_ITEM_OTO.SALES_CONTRACT_NUMBER, true, 100 },
				{ BCcgTOMetadata.CAR_EXTERNAL_CAR_ITEM_OTO.SALES_CONTRACT_DATE, true, 115 },
				{ BCcgTOMetadata.CAR_EXTERNAL_CAR_ITEM_OTO.REGISTRATION_DATE, true, 100 },
				{ BCcgTOMetadata.CAR_EXTERNAL_CAR_ITEM_OTO.VIN, true, 175 },
				{ BCcgTOMetadata.CAR_EXTERNAL_CAR_ITEM_OTO.CAR_LINE_CODE, false, 90 },
				{ BCcgTOMetadata.CAR_EXTERNAL_CAR_ITEM_OTO.CAR_LINE_NAME, true, 115 },
				{ BCcgTOMetadata.CAR_EXTERNAL_CAR_ITEM_OTO.CAR_BODY_CODE, true, 45 },
				{ BCcgTOMetadata.CAR_EXTERNAL_CAR_ITEM_OTO.CAR_DESIGN_CODE, true, 45 },
				{ BCcgTOMetadata.CAR_EXTERNAL_CAR_ITEM_OTO.CAR_ENGINE_TYPE, true, 45 },
				{ BCcgTOMetadata.CAR_EXTERNAL_CAR_ITEM_OTO.CAR_GEAR_TYPE, true, 45 },
				{ BCcgTOMetadata.CAR_EXTERNAL_CAR_ITEM_OTO.CAR_COUNTRY_CODE, true, 45 },
				{ BCcgTOMetadata.CAR_EXTERNAL_CAR_ITEM_OTO.CAR_CUSTOMER_SEGMENT, true, 45 },
				{ BCcgTOMetadata.CAR_EXTERNAL_CAR_ITEM_OTO.CAR_MODEL_YEAR, true, 45 },
				{ BCcgTOMetadata.CAR_EXTERNAL_CAR_ITEM_OTO.CAR_MODEL_YEAR_VERSION, true, 45 },
				{ BCcgTOMetadata.CAR_EXTERNAL_CAR_ITEM_OTO.CAR_MODEL_VERSION, true, 170 },
				{ BCcgTOMetadata.CAR_EXTERNAL_CAR_ITEM_OTO.CAR_EXTERNAL_EQUIPMENT, true, 45 },
				{ BCcgTOMetadata.CAR_EXTERNAL_CAR_ITEM_OTO.CAR_EXTERNAL_EQUIPMENT_NAME, true, 125 },
				{ BCcgTOMetadata.CAR_EXTERNAL_CAR_ITEM_OTO.CAR_EXTERNAL_COLOUR_CODE, true, 45 },
				{ BCcgTOMetadata.CAR_EXTERNAL_CAR_ITEM_OTO.CAR_EXTERNAL_COLOUR_NAME, true, 180 },
				{ BCcgTOMetadata.CAR_EXTERNAL_CAR_ITEM_OTO.CAR_INTERNAL_EQUIPMENT, true, 45 },
				{ BCcgTOMetadata.CAR_EXTERNAL_CAR_ITEM_OTO.CAR_INTERNAL_EQUIPMENT_NAME, true, 200 },
				{ BCcgTOMetadata.CAR_EXTERNAL_CAR_ITEM_OTO.CAR_INTERNAL_COLOUR_CODE, true, 45 },
				{ BCcgTOMetadata.CAR_EXTERNAL_CAR_ITEM_OTO.CAR_INTERNAL_COLOUR_NAME, true, 75 },
				{ BCcgTOMetadata.CAR_EXTERNAL_CAR_ITEM_OTO.CAR_FUEL_CODE, true, 45 },
				{ BCcgTOMetadata.CAR_EXTERNAL_CAR_ITEM_OTO.CAR_TAX_CODE, true, 45 },
				{ BCcgTOMetadata.CAR_EXTERNAL_CAR_ITEM_OTO.CAR_UTILIZATION_CODE, true, 45 },
				{ BCcgTOMetadata.CAR_EXTERNAL_CAR_ITEM_OTO.LCDV_CODE, true, 175 },
				{ BCcgTOMetadata.CAR_EXTERNAL_CAR_ITEM_OTO.CAR_LICENCE_PLATE, true, 100 },
				{ BCcgTOMetadata.CAR_EXTERNAL_CAR_ITEM_OTO.CUSTOMER_CONTRACT_USAGE_TYPE, false, 90 },
				{ BCcgTOMetadata.CAR_EXTERNAL_CAR_ITEM_OTO.CUSTOMER_CARE_TYPE, true, 115 },
				{ BCcgTOMetadata.CAR_EXTERNAL_CAR_ITEM_OTO.CUSTOMER_SALUTATION_TYPE, true, 45 },
				{ BCcgTOMetadata.CAR_EXTERNAL_CAR_ITEM_OTO.CUSTOMER_NAME1, true, 100 },
				{ BCcgTOMetadata.CAR_EXTERNAL_CAR_ITEM_OTO.CUSTOMER_NAME2, true, 100 },
				{ BCcgTOMetadata.CAR_EXTERNAL_CAR_ITEM_OTO.CUSTOMER_STREET_AND_NUMBER, true, 250 },
				{ BCcgTOMetadata.CAR_EXTERNAL_CAR_ITEM_OTO.CUSTOMER_STREET_AND_NUMBER2, true, 250 },
				{ BCcgTOMetadata.CAR_EXTERNAL_CAR_ITEM_OTO.CUSTOMER_CITY, true, 250 },
				{ BCcgTOMetadata.CAR_EXTERNAL_CAR_ITEM_OTO.CUSTOMER_ZIP, true, 70 },
				{ BCcgTOMetadata.CAR_EXTERNAL_CAR_ITEM_OTO.CUSTOMER_REGION, true, 140 },
				{ BCcgTOMetadata.CAR_EXTERNAL_CAR_ITEM_OTO.CUSTOMER_COUNTRY, true, 110 },
				{ BCcgTOMetadata.CAR_EXTERNAL_CAR_ITEM_OTO.CUSTOMER_PHONE, true, 110 },
				{ BCcgTOMetadata.CAR_EXTERNAL_CAR_ITEM_OTO.CUSTOMER_BIRTHDAY, true, 80 },
				{ BCcgTOMetadata.CAR_EXTERNAL_CAR_ITEM_OTO.DEALER_NUMBER, true, 100 },
				{ BCcgTOMetadata.CAR_EXTERNAL_CAR_ITEM_OTO.DEALER_SUBSIDIARY_NUMBER, true, 75 },
				{ BCcgTOMetadata.CAR_EXTERNAL_CAR_ITEM_OTO.SALESMAN_NUMBER, true, 50 },
				{ BCcgTOMetadata.CAR_EXTERNAL_CAR_ITEM_OTO.EXPORT_DATE, true, 100 }
		};

		convertToFields(fields, fieldArray);
		return gridConfig;
	}

	private static void convertToFields(List<BCiGridConfigFieldOTO> aFields, Object[][] aFieldArray) {
		for (Object[] aObjects : aFieldArray) {
			BCigdGridConfigFieldOTO field = new BCcgdGridConfigFieldOTO();
			field.setName((String) aObjects[0]);
			field.setIsSelected((Boolean) aObjects[1]);
			field.setWidth((Integer) aObjects[2]);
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

}
