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
import com.bcpraha.prj.psafs.bl.common.grid.BCnAvailableFinancialApprovalGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnAvailableProtocolMassModificationProtocolGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnBenefitGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnBonusGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnBonusPaymentExportSelectionGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnBonusPaymentGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnCapReferenceGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnCarModelGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnCarModelHistoryGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnCarModelSetGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnCarModelVersionGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnCentralAccountGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnContactGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnCustomerBranchGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnCustomerDocumentGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnCustomerGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnCustomerInterestGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnCustomerOriginGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnCustomerPaymentTermApprovalGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnCustomerPaymentTermGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnCustomerPersonGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnCustomerRrdiNumberRelationGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnCustomerSubsidiaryGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnDealerDocumentGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnDealerGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnDealerPersonGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnEmailNotificationConfigurationGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnEmailTemplateConfigurationGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnExternalSystemConfigurationGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnExternalSystemLogGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnFinancialApprovalAuthorizationGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnFinancialApprovalAuthorizationRuleGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnFinancialApprovalDocumentTypeGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnFinancialApprovalEmailNotificationGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnFinancialApprovalGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnFinancialApprovalRequestGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnFinancialApprovalRequestTypeGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnFinancialApprovalTooltipGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnFinancialApprovalTypeAuthorizationGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnFinancialApprovalTypeAuthorizationUserGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnFinancialApprovalTypeGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnFinancialApprovalUserGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnKamDistrictGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnMarketMandantSystemConfigurationGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnMarketSystemConfigurationGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnPaymentTermLeadTimeGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnPaymentTermLeadTimeTypeGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnPromoCodeGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnPromoCodeGroupGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnProtocolAccountingDefinitionGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnProtocolAuthorizationCarModelGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnProtocolAuthorizationInconsistencyGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnProtocolAuthorizationRestrictionHistoryGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnProtocolBaseConditionCarModelGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnProtocolBaseConditionCarModelVersionGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnProtocolBaseConditionGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnProtocolBaseConditionOptionGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnProtocolCarModelGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnProtocolCarModelOptionAssignmentGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnProtocolCarModelVersionAssignmentGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnProtocolCreationDescriptorGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnProtocolGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnProtocolHistoryGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnProtocolMassModificationCarModelGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnProtocolMassOperationGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnProtocolModificationDescriptorCarModelGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnProtocolModificationDescriptorGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnProtocolOperationDescriptorGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnProtocolRequestCarModelGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnProtocolRequestCarModelOptionAssignmentGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnProtocolRequestCarModelVersionAssignmentGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnProtocolRequestGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnProtocolSolicitationAnalysisCarModelGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnProtocolSolicitationCarModelGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnProtocolTypeGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnSalesAnalysisGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnSalesAreaGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnScoringGroupCarModelGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnScoringGroupGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnScoringKpiValueGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnSecurityActionGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnSubSubChannelGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnUserGridViewType;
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
					entry(BCnDealerGridViewType.class, BCsSimpleConfigurationStorage::createDefaultDealerConfiguration),
					entry(BCnDealerPersonGridViewType.class, BCsSimpleConfigurationStorage::createDefaultDealerPersonConfiguration),
					entry(BCnDealerDocumentGridViewType.class, BCsSimpleConfigurationStorage::createDefaultDealerDocumentConfiguration),
					entry(BCnCustomerGridViewType.class, BCsSimpleConfigurationStorage::createDefaultCustomerConfiguration),
					entry(BCnCustomerDocumentGridViewType.class, BCsSimpleConfigurationStorage::createDefaultCustomerDocumentConfiguration),
					entry(BCnCustomerPersonGridViewType.class, BCsSimpleConfigurationStorage::createDefaultCustomerPersonConfiguration),
					entry(BCnCustomerInterestGridViewType.class, BCsSimpleConfigurationStorage::createDefaultCustomerInterestConfiguration),
					entry(BCnCustomerSubsidiaryGridViewType.class, BCsSimpleConfigurationStorage::createDefaultCustomerSubsidiaryConfiguration),
					entry(BCnContactGridViewType.class, BCsSimpleConfigurationStorage::createDefaultContactConfiguration),
					entry(BCnUserGridViewType.class, BCsSimpleConfigurationStorage::createDefaultUserConfiguration),
					entry(BCnExternalSystemLogGridViewType.class, BCsSimpleConfigurationStorage::createDefaultExternalSystemLogConfiguration),
					entry(BCnCarModelSetGridViewType.class, BCsSimpleConfigurationStorage::createDefaultCarModelSetConfiguration),
					entry(BCnCarModelGridViewType.class, BCsSimpleConfigurationStorage::createDefaultCarModelConfiguration),
					entry(BCnProtocolTypeGridViewType.class, BCsSimpleConfigurationStorage::createDefaultProtocolTypeGridConfiguration),
					entry(
							BCnProtocolBaseConditionGridViewType.class,
							BCsSimpleConfigurationStorage::createDefaultProtocolBaseConditionGridConfiguration),
					entry(
							BCnProtocolBaseConditionCarModelGridViewType.class,
							BCsSimpleConfigurationStorage::createDefaultProtocolBaseConditionCarModelGridConfiguration),
					entry(BCnPromoCodeGroupGridViewType.class, BCsSimpleConfigurationStorage::createDefaultPromoCodeGroupBrowseGridConfiguration),
					entry(BCnPromoCodeGridViewType.class, BCsSimpleConfigurationStorage::createDefaultPromoCodeBrowseGridConfiguration),
					entry(BCnProtocolGridViewType.class, BCsSimpleConfigurationStorage::createDefaultProtocolBrowseGridConfiguration),
					entry(
							BCnMarketMandantSystemConfigurationGridViewType.class,
							BCsSimpleConfigurationStorage::createDefaultMarketMandantSystemConfigurationBrowseGridConfiguration),
					entry(
							BCnMarketSystemConfigurationGridViewType.class,
							BCsSimpleConfigurationStorage::createDefaultMarketSystemConfigurationBrowseGridConfiguration),
					entry(
							BCnCentralAccountGridViewType.class,
							BCsSimpleConfigurationStorage::createDefaultCentralAccountBrowseGridConfiguration),
					entry(
							BCnExternalSystemConfigurationGridViewType.class,
							BCsSimpleConfigurationStorage::createDefaultExternalSystemConfigurationBrowseGridConfiguration),
					entry(
							BCnCustomerRrdiNumberRelationGridViewType.class,
							BCsSimpleConfigurationStorage::createDefaultCustomerRrdiNumberRelationBrowseGridConfiguration),
					entry(BCnProtocolCarModelGridViewType.class, BCsSimpleConfigurationStorage::createDefaultProtocolCarModelGridConfiguration),
					entry(
							BCnProtocolRequestCarModelGridViewType.class,
							BCsSimpleConfigurationStorage::createDefaultProtocolRequestCarModelBrowseGridConfiguration),
					entry(BCnProtocolRequestGridViewType.class, BCsSimpleConfigurationStorage::createDefaultProtocolRequestConfiguration),
					entry(BCnKamDistrictGridViewType.class, BCsSimpleConfigurationStorage::createDefaultKamDistrictConfiguration),
					entry(BCnCustomerBranchGridViewType.class, BCsSimpleConfigurationStorage::createDefaultCustomerBranchConfiguration),
					entry(BCnSalesAnalysisGridViewType.class, BCsSimpleConfigurationStorage::createDefaultSalesAnalysisConfiguration),
					entry(BCnProtocolHistoryGridViewType.class, BCsSimpleConfigurationStorage::createDefaultProtocolHistoryConfiguration),
					entry(BCnCarModelHistoryGridViewType.class, BCsSimpleConfigurationStorage::createDefaultCarModelHistoryConfiguration),
					entry(BCnCustomerOriginGridViewType.class, BCsSimpleConfigurationStorage::createDefaultCustomerOriginConfiguration),
					entry(BCnBenefitGridViewType.class, BCsSimpleConfigurationStorage::createDefaultBenefitGridConfiguration),
					entry(BCnBonusGridViewType.class, BCsSimpleConfigurationStorage::createDefaultBonusConfiguration),
					entry(BCnBonusPaymentGridViewType.class, BCsSimpleConfigurationStorage::createDefaultBonusPaymentConfiguration),
					entry(
							BCnBonusPaymentExportSelectionGridViewType.class,
							BCsSimpleConfigurationStorage::createDefaultBonusPaymentExportSelectionConfiguration),
					entry(BCnSalesAreaGridViewType.class, BCsSimpleConfigurationStorage::createDefaultSalesAreaConfiguration),
					entry(
							BCnProtocolCarModelOptionAssignmentGridViewType.class,
							BCsSimpleConfigurationStorage::createDefaultProtocolCarModelOptionAssignment),
					entry(
							BCnProtocolRequestCarModelOptionAssignmentGridViewType.class,
							BCsSimpleConfigurationStorage::createDefaultProtocolCarModelOptionAssignment),
					entry(
							BCnProtocolCarModelVersionAssignmentGridViewType.class,
							BCsSimpleConfigurationStorage::createDefaultProtocolCarModelVersionAssignment),
					entry(
							BCnProtocolRequestCarModelVersionAssignmentGridViewType.class,
							BCsSimpleConfigurationStorage::createDefaultProtocolCarModelVersionAssignment),
					entry(
							BCnProtocolAuthorizationCarModelGridViewType.class,
							BCsSimpleConfigurationStorage::createDefaultProtocolAuthorizationConfiguration),
					entry(
							BCnProtocolAuthorizationRestrictionHistoryGridViewType.class,
							BCsSimpleConfigurationStorage::createDefaultProtocolAuthorizationRestrictionHistoryConfiguration),
					entry(
							BCnProtocolAuthorizationInconsistencyGridViewType.class,
							BCsSimpleConfigurationStorage::createDefaultProtocolAuthorizationInconsistencyConfiguration),
					entry(
							BCnCapReferenceGridViewType.class,
							BCsSimpleConfigurationStorage::createDefaultCapReferencesConfiguration),
					entry(
							BCnCarModelVersionGridViewType.class,
							BCsSimpleConfigurationStorage::createDefaultCarModelVersionGridConfiguration),
					entry(
							BCnProtocolBaseConditionCarModelVersionGridViewType.class,
							BCsSimpleConfigurationStorage::createDefaultCarModelVersionGridConfiguration),
					entry(
							BCnFinancialApprovalGridViewType.class,
							BCsSimpleConfigurationStorage::createDefaultFinancialApprovalGridConfiguration),
					entry(
							BCnFinancialApprovalRequestGridViewType.class,
							BCsSimpleConfigurationStorage::createDefaultFinancialApprovalRequestGridConfiguration),
					entry(
							BCnFinancialApprovalAuthorizationGridViewType.class,
							BCsSimpleConfigurationStorage::createDefaultFinancialApprovalAuthorizationGridConfiguration),
					entry(
							BCnFinancialApprovalTypeGridViewType.class,
							BCsSimpleConfigurationStorage::createDefaultFinancialApprovalTypeConfiguration),
					entry(
							BCnFinancialApprovalTypeAuthorizationGridViewType.class,
							BCsSimpleConfigurationStorage::createDefaultFinancialApprovalTypeAuthorizationConfiguration),
					entry(
							BCnFinancialApprovalAuthorizationRuleGridViewType.class,
							BCsSimpleConfigurationStorage::createDefaultFinancialApprovalAuthorizationRuleConfiguration),
					entry(
							BCnFinancialApprovalDocumentTypeGridViewType.class,
							BCsSimpleConfigurationStorage::createDefaultFinancialApprovalDocumentTypeConfiguration),
					entry(
							BCnFinancialApprovalRequestTypeGridViewType.class,
							BCsSimpleConfigurationStorage::createDefaultFinancialApprovalRequestTypeConfiguration),
					entry(
							BCnFinancialApprovalTooltipGridViewType.class,
							BCsSimpleConfigurationStorage::createDefaultFinancialApprovalTooltipConfiguration),
					entry(
							BCnFinancialApprovalEmailNotificationGridViewType.class,
							BCsSimpleConfigurationStorage::createDefaultFinancialApprovalEmailNotificationConfiguration),
					entry(
							BCnEmailTemplateConfigurationGridViewType.class,
							BCsSimpleConfigurationStorage::createDefaultFinancialApprovalEmailConfigurationConfiguration),
					entry(
							BCnEmailNotificationConfigurationGridViewType.class,
							BCsSimpleConfigurationStorage::createDefaultEmailNotificationConfigurationConfiguration),
					entry(
							BCnSecurityActionGridViewType.class,
							BCsSimpleConfigurationStorage::createDefaultSecurityActionConfiguration),
					entry(
							BCnFinancialApprovalUserGridViewType.class,
							BCsSimpleConfigurationStorage::createDefaultFinancialApprovalUserConfiguration),
					entry(
							BCnProtocolBaseConditionOptionGridViewType.class,
							BCsSimpleConfigurationStorage::createDefaultProtocolBaseConditionOptionConfiguration),
					entry(
							BCnProtocolSolicitationCarModelGridViewType.class,
							BCsSimpleConfigurationStorage::createDefaultProtocolSolicitationCarModelConfiguration),
					entry(
							BCnCustomerPaymentTermGridViewType.class,
							BCsSimpleConfigurationStorage::createDefaultCustomerPaymentTermOptionConfiguration),
					entry(
							BCnPaymentTermLeadTimeTypeGridViewType.class,
							BCsSimpleConfigurationStorage::createDefaultPaymentTermLeadTimeTypeConfiguration),
					entry(
							BCnPaymentTermLeadTimeGridViewType.class,
							BCsSimpleConfigurationStorage::createDefaultPaymentTermLeadTimeConfiguration),
					entry(
							BCnCustomerPaymentTermApprovalGridViewType.class,
							BCsSimpleConfigurationStorage::createDefaultCustomerPaymentTermApprovalConfiguration),
					entry(
							BCnSubSubChannelGridViewType.class,
							BCsSimpleConfigurationStorage::createDefaultSubSubChannelConfiguration),
					entry(
							BCnProtocolAccountingDefinitionGridViewType.class,
							BCsSimpleConfigurationStorage::createDefaultProtocolAccountingDefinitionsConfiguration),
					entry(
							BCnProtocolCreationDescriptorGridViewType.class,
							BCsSimpleConfigurationStorage::createDefaultProtocolMassOperationCreationDefinitionsConfiguration),
					entry(
							BCnProtocolMassOperationGridViewType.class,
							BCsSimpleConfigurationStorage::createDefaultProtocolMassOperationDefinitionsConfiguration),
					entry(
							BCnProtocolOperationDescriptorGridViewType.class,
							BCsSimpleConfigurationStorage::createDefaultProtocolMassOperationDescriptorDefinitionsConfiguration),
					////
					entry(
							BCnProtocolModificationDescriptorGridViewType.class,
							BCsSimpleConfigurationStorage::createDefaultProtocolModificationDescriptorDefinitionsConfiguration),
					entry(
							BCnAvailableProtocolMassModificationProtocolGridViewType.class,
							BCsSimpleConfigurationStorage::createDefaultAvailableProtocolMassModificationProtocolGridConfiguration),
					entry(
							BCnProtocolMassModificationCarModelGridViewType.class,
							BCsSimpleConfigurationStorage::createDefaultProtocolMassModificationCarModelGridConfiguration),
					///
					entry(
							BCnScoringGroupGridViewType.class,
							BCsSimpleConfigurationStorage::createDefaultScoringGroupDefinitionsConfiguration),
					entry(
							BCnScoringGroupCarModelGridViewType.class,
							BCsSimpleConfigurationStorage::createDefaultScoringGroupCarModelGridConfiguration),
					entry(
							BCnScoringKpiValueGridViewType.class,
							BCsSimpleConfigurationStorage::createDefaultScoringKpiValueGridConfiguration),
					entry(
							BCnProtocolSolicitationAnalysisCarModelGridViewType.class,
							BCsSimpleConfigurationStorage::createDefaultProtocolSolicitationAnalysisCarModelGridConfiguration),
					entry(
							BCnFinancialApprovalTypeAuthorizationUserGridViewType.class,
							BCsSimpleConfigurationStorage::createDefaultFinanceApprovalTypeAuthorizationUserItemDefinitionsConfiguration),
					entry(
							BCnProtocolModificationDescriptorCarModelGridViewType.class,
							BCsSimpleConfigurationStorage::createDefaultProtocolModificationDescriptorCarModelConfiguration),
					entry(
							BCnAvailableFinancialApprovalGridViewType.class,
							BCsSimpleConfigurationStorage::createDefaultAvailableFinancialApprovalConfiguration)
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

	private static BCiGridConfigurationOTO createDefaultDealerConfiguration() {

		BCigdGridConfigurationOTO gridConfig = createConfiguration(
				"Dealer default configuration",
				BCcgTOMetadata.DEALER_DEALER_ITEM_OTO.IS_ACTIVE,
				BCnSortType.DESC);

		List<BCiGridConfigFieldOTO> fields = new ArrayList<>();
		gridConfig.setFields(fields);

		Object[][] fieldArray = new Object[][] {
				{
						BCcgTOMetadata.DEALER_DEALER_ITEM_OTO.IS_ACTIVE, true, 100
				}, {

				BCcgTOMetadata.DEALER_DEALER_ITEM_OTO.MARKET_NAME, true, 120
		}, {
				BCcgTOMetadata.DEALER_DEALER_ITEM_OTO.MANDANT, true, 150
		}, {
				BCcgTOMetadata.DEALER_DEALER_ITEM_OTO.DEALER_NUMBER, true, 100
		}, {
				BCcgTOMetadata.DEALER_DEALER_ITEM_OTO.WEB_DAC_NUMBER, true, 100
		}, {
				BCcgTOMetadata.DEALER_DEALER_ITEM_OTO.WEB_DAC_OIC, true, 100
		}, {
				BCcgTOMetadata.DEALER_DEALER_ITEM_OTO.DEALER_NAME, true, 350
		}, {
				BCcgTOMetadata.DEALER_DEALER_ITEM_OTO.ZIP, true, 80
		}, {
				BCcgTOMetadata.DEALER_DEALER_ITEM_OTO.CITY, true, 250
		}, {
				BCcgTOMetadata.DEALER_DEALER_ITEM_OTO.SALES_AREA_NAME, true, 200
		}, {
				BCcgTOMetadata.DEALER_DEALER_ITEM_OTO.RESPONSIBLE_ZONE_MANAGER_USER_NAME, true, 250
		}, {
				BCcgTOMetadata.DEALER_DEALER_ITEM_OTO.IS_SCORING_TOOL_SUPPORTED, true, 200
		},
		};

		convertToFields(fields, fieldArray);
		return gridConfig;
	}

	private static BCiGridConfigurationOTO createDefaultSalesAnalysisConfiguration() {
		BCigdGridConfigurationOTO gridConfig = createEmptyConfiguration();
		gridConfig.setName("Sales analysis default configuration");

		// add deadline ascending by default
		List<BCiGridConfigSortOTO> sorts = new ArrayList<>();
		BCigdGridConfigSortOTO sort = new BCcgdGridConfigSortOTO();
		sort.setName(BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.ORDER_NUMBER);
		sort.setType(BCnSortType.DESC);
		sorts.add(sort);
		gridConfig.setSort(sorts);

		List<BCiGridConfigFieldOTO> fields = new ArrayList<>();
		gridConfig.setFields(fields);

		Object[][] fieldArray = new Object[][] {

				{
						BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.B2B_SALE, true, 105
				}, {
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.SALES_TYPE, true, 105
		}, {
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.MARKET_NAME, false, 105
		}, {
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.MANDANT, true, 140
		}, {
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.C1ST_CHANNEL, true, 105
		}, {
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.CHANNEL, false, 90
		}, {
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.SUB_CHANNEL, false, 70
		}, {
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.SUB_SUB_CHANNEL, false, 100
		}, {
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.PROMO_CODE1, true, 60
		}, {
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.PROMO_CODE1_MATCHING, true, 105
		}, {
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.PROMO_CODE2, false, 105
		}, {
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.BUYBACK_TYPE, true, 105
		}, {
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.BUYBACK_TYPE_NAME, true, 105
		}, {
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.B2B_DISCOUNT, true, 105
		}, {
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.FLEET_CODE, false, 105
		}, {
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.PAYMENT_METHOD_CODE, false, 105
		}, {
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.PROMOTIONAL_OPERATION1, false, 105
		}, {
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.PROMOTIONAL_OPERATION2, false, 105
		}, {
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.PROMOTIONAL_OPERATION3, false, 105
		}, {
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.PROMOTIONAL_OPERATION4, false, 105
		}, {
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.PROMOTIONAL_OPERATION5, false, 105
		}, {
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.FINANCING_COMPANY_CODE, false, 105
		}, {
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.NET_PRICE_WITHOUT_TAXES, true, 105
		}, {
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.NET_PRICE_INCLUDING_TAXES, false, 105
		}, {
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.PRICE_WITHOUT_TAXES, false, 105
		}, {
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.PRICE_INCLUDING_TAXES, false, 105
		}, {
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.GLOBAL_DISCOUNT, false, 105
		}, {
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.B2B_DISCOUNT_WITHOUT_TAXES, false, 105
		}, {
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.B2B_DISCOUNT_INCLUDING_TAXES, false, 105
		}, {
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.GLOBAL_DISCOUNT_WITHOUT_TAXES, false, 105
		}, {
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.GLOBAL_DISCOUNT_INCLUDING_TAXES, false, 105
		}, {
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.BENEFITS, false, 105
		}, {
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.VIN, true, 105
		}, {
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.ORDER_NUMBER, true, 150
		}, {
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.CAR_DISCOUNT, true, 105
		}, {
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.CATALOGUE_PRICE, true, 105
		}, {
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.CATALOGUE_PRICE_INCLUDING_VAT, true, 105
		}, {
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.INVOICE_AMOUNT, true, 105
		}, {
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.INVOICE_AMOUNT_INCLUDING_VAT, true, 105
		}, {
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.OPTION_CATALOGUE_PRICE, true, 105
		}, {
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.OPTION_INVOICE_AMOUNT, true, 105
		}, {
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.OPTION_COUNT, true, 105
		}, {
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.CAR, true, 105
		}, {
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.CAF, true, 105
		}, {
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.DEAL_LINE_IDENT, false, 105
		}, {
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.DEAL_NUMBER, false, 105
		}, {
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.DEAL_LINE_NUMBER, false, 105
		}, {
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.DEALER_NUMBER, true, 100
		}, {
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.REGISTRATION_NUMBER, true, 105
		}, {
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.CAR_MODEL_VERSION_NAME, true, 105
		}, {
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.CAR_MODEL_VERSION_CODE, true, 80
		}, {
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.ARCAD_ACTOR_CODE, false, 105
		}, {
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.C1ST_CUSTOMER_IDENT, false, 105
		}, {
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.SALESMAN_IDENT, false, 105
		}, {
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.BUSINESS_CUSTOMER_NUMBER, false, 105
		}, {
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.LEASER_ORDER_NUMBER, true, 105
		}, {
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.COUNTERMARK, false, 105
		}, {
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.VEHICLE_STATUS, false, 105
		}, {
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.ORDER_DATE, true, 95
		}, {
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.SALES_DATE, true, 105
		}, {
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.SALES_CANCELLATION_DATE, true, 105
		}, {
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.REGISTRATION_DATE, true, 105
		}, {
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.ANNOUNCED_DELIVERY_DATE, false, 105
		}, {
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.EXPECTED_DELIVERY_DATE, true, 105
		}, {
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.DEAL_CREATE_DATE, true, 105
		}, {
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.WARRANTY_VALID_SINCE, false, 105
		}, {
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.TENANT_TYPE, true, 105
		}, {
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.PROTOCOL_CODE, true, 105
		}, {
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.CONTACT_TVA, true, 105
		}, {
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.CONTACT_COMPANY_NAME, true, 105
		}, {
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.CONTACT_CUSTOMER_EXISTS, true, 105
		}, {
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.CONTACT_CUSTOMER_CODE, true, 105
		}, {
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.CONTACT_CUSTOMER_LEGAL_NAME, true, 105
		}, {
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.CONTACT_PROTOCOL_EXISTS, true, 105
		}, {
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.CONTACT_PROTOCOL_CODE, true, 105
		}, {
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.CONTACT_PROTOCOL_TYPE_NAME, true, 105
		}, {
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.CONTACT_PROTOCOL_MATCHES, true, 105
		}, {
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.CONTACT_PROTOCOL_CAR_MODEL_EXISTS, true, 105
		}, {
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.RELATION_CONTACT_TVA, true, 105
		}, {
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.RELATION_CONTACT_COMPANY_NAME, true, 105
		}, {
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.RELATION_CONTACT_CUSTOMER_EXISTS, true, 105
		}, {
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.RELATION_CONTACT_CUSTOMER_CODE, true, 105
		}, {
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.RELATION_CONTACT_CUSTOMER_LEGAL_NAME, true, 105
		}, {
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.RELATION_CONTACT_PROTOCOL_EXISTS, true, 105
		}, {
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.RELATION_CONTACT_PROTOCOL_CODE, true, 105
		}, {
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.RELATION_CONTACT_PROTOCOL_TYPE_NAME, true, 105
		}, {
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.RELATION_CONTACT_PROTOCOL_MATCHES, true, 105
		}, {
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.RELATION_CONTACT_PROTOCOL_CAR_MODEL_EXISTS, true, 105
		}, {
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.DIRECT_CUSTOMER_RRDI, true, 105
		}, {
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.DIRECT_CUSTOMER_EXISTS, true, 105
		}, {
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.DIRECT_CUSTOMER_CODE, true, 105
		}, {
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.DIRECT_CUSTOMER_LEGAL_NAME, true, 105
		}, {
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.DIRECT_PROTOCOL_EXISTS, true, 105
		}, {
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.DIRECT_PROTOCOL_CODE, true, 105
		}, {
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.DIRECT_PROTOCOL_TYPE_NAME, true, 105
		}, {
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.DIRECT_PROTOCOL_MATCHES, true, 105
		}, {
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.DIRECT_PROTOCOL_CAR_MODEL_EXISTS, true, 105
		}, {
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.DIRECT_LEASER_CUSTOMER_RRDI, true, 105
		}, {
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.DIRECT_LEASER_CUSTOMER_EXISTS, true, 105
		}, {
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.DIRECT_LEASER_CUSTOMER_CODE, true, 105
		}, {
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.DIRECT_LEASER_CUSTOMER_LEGAL_NAME, true, 105
		}, {
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.DIRECT_LEASER_PROTOCOL_EXISTS, true, 105
		}, {
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.DIRECT_LEASER_PROTOCOL_CODE, true, 105
		}, {
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.DIRECT_LEASER_PROTOCOL_TYPE_NAME, true, 105
		}, {
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.DIRECT_LEASER_PROTOCOL_MATCHES, true, 105
		}, {
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.DIRECT_LEASER_PROTOCOL_CAR_MODEL_EXISTS, true, 105
		}, {
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.SUBSCRIBER_DIRECT_CUSTOMER_RRDI, true, 105
		}, {
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.SUBSCRIBER_DIRECT_CUSTOMER_EXISTS, true, 105
		}, {
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.SUBSCRIBER_DIRECT_CUSTOMER_CODE, true, 105
		}, {
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.SUBSCRIBER_DIRECT_CUSTOMER_LEGAL_NAME, true, 105
		}, {
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.SUBSCRIBER_DIRECT_PROTOCOL_EXISTS, true, 105
		}, {
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.SUBSCRIBER_DIRECT_PROTOCOL_CODE, true, 105
		}, {
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.SUBSCRIBER_DIRECT_PROTOCOL_TYPE_NAME, true, 105
		}, {
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.SUBSCRIBER_DIRECT_PROTOCOL_MATCHES, true, 105
		}, {
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.SUBSCRIBER_DIRECT_PROTOCOL_CAR_MODEL_EXISTS, true, 105
		}, {
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.SUBSCRIBER_DIRECT_IS_CUSTOMER, true, 105
		}, {
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.SUBSCRIBER_DIRECT_IS_LEASER, true, 105
		}, {
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.CAR_LINE_CODE, false, 105
		}, {
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.CAR_LINE_NAME, true, 105
		}, {
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.CAR_BODY_CODE, false, 105
		}, {
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.CAR_DESIGN_CODE, false, 105
		}, {
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.CAR_ENGINE_CODE, false, 105
		}, {
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.CAR_GEAR_BOX_CODE, false, 105
		}, {
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.CAR_COUNTRY_CODE, false, 105
		}, {
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.CAR_CUSTOMER_SEGMENT_CODE, false, 105
		}, {
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.CAR_MODEL_YEAR_CODE, false, 105
		}, {
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.CAR_FUEL_CODE, true, 105
		}, {
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.CAR_UTILIZATION_CODE, false, 105
		},
		};

		convertToFields(fields, fieldArray);
		return gridConfig;
	}

	private static BCiGridConfigurationOTO createDefaultDealerPersonConfiguration() {

		BCigdGridConfigurationOTO gridConfig = createConfiguration(
				"Dealer person default configuration",
				BCcgTOMetadata.DEALER_DEALER_PERSON_ITEM_OTO.IS_ACTIVE,
				BCnSortType.DESC);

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

		BCigdGridConfigurationOTO gridConfig = createConfiguration(
				"Dealer document default configuration",
				BCcgTOMetadata.CUSTOMER_CUSTOMER_DOCUMENT_ITEM_OTO.KEYWORD,
				BCnSortType.ASC);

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

		BCigdGridConfigurationOTO gridConfig = createConfiguration(
				"Customer default configuration",
				BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.CUSTOMER_LEGAL_NAME,
				BCnSortType.ASC);

		List<BCiGridConfigFieldOTO> fields = new ArrayList<>();
		gridConfig.setFields(fields);

		Object[][] fieldArray = new Object[][] {
				{ BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.MARKET_NAME, true, 100 },
				{ BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.CUSTOMER_CODE, true, 100 },
				{ BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.CUSTOMER_NATIONAL_IDENT, true, 100 },
				{ BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.CUSTOMER_VAT_IDENT, true, 100 },
				{ BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.CUSTOMER_LEGAL_NAME, true, 160 },
				{ BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.CUSTOMER_RRDI_NUMBERS, true, 160 },
				{ BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.STREET, false, 100 },
				{ BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.STREET_NUMBER, false, 80 },
				{ BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.CITY, true, 100 },
				{ BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.ZIP, true, 50 },
				{ BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.CUSTOMER_CARE_TYPE, true, 120 },
				{ BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.RESPONSIBLE_KAM_USER_NAME, true, 100 },
				{ BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.RESPONSIBLE_ZONE_MANAGER_USER_NAME, true, 120 },
				{ BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.KAM_DISTRICT_NAME, true, 120 },
				{ BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.SALES_AREA_NAME, true, 120 },
				{ BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.PAYMENT_TERM_LEAD_TYPE_NAME, true, 120 },
				{ BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.PAYMENT_TERM_LEAD_TIME_IN_DAYS, true, 100 },
				{ BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.IS_DIRECT_CUSTOMER_CARE, true, 90 },
				{ BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.CUSTOMER_CLASSIFICATION_NAME, true, 80 },
				{ BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.CUSTOMER_TYPE, true, 100 },
				{ BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.IS_LEASER, true, 100 },
				{ BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.CUSTOMER_RELATION_TYPE, true, 120 },
				{ BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.MASTER_CUSTOMER_LEGAL_NAME, true, 160 },
				{ BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.MASTER_CUSTOMER_RRDI_NUMBERS, true, 160 },
				{ BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.CUSTOMER_BUSINESS_TYPE_NAME, false, 150 },
				{ BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.PEUGEOT_PROTOCOL_REMAINING_DAYS, true, 90 },
				{ BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.CITROEN_PROTOCOL_REMAINING_DAYS, true, 90 },
				{ BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.DS_PROTOCOL_REMAINING_DAYS, true, 90 },
				{ BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.OPEL_PROTOCOL_REMAINING_DAYS, true, 90 },
				{ BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.DUNS_NUMBER, false, 100 },
				{ BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.TOTAL_ANNUAL_DEMAND, true, 150 },
				{ BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.PEUGEOT_ANNUAL_DEMAND, true, 140 },
				{ BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.CITROEN_ANNUAL_DEMAND, true, 130 },
				{ BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.DS_ANNUAL_DEMAND, true, 120 },
				{ BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.OPEL_ANNUAL_DEMAND, true, 150 },
				{ BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.CAR_COUNT, true, 110 },
				{ BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.CHANGED_AT, true, 110 },
				{ BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.CHANGED_BY_USER_NAME, true, 140 },
				{ BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.CREATED_AT, true, 110 },
				{ BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.CREATED_BY_USER_NAME, true, 120 }
		};

		convertToFields(fields, fieldArray);
		return gridConfig;
	}

	private static BCiGridConfigurationOTO createDefaultCustomerDocumentConfiguration() {

		BCigdGridConfigurationOTO gridConfig = createConfiguration(
				"Customer document default configuration",
				BCcgTOMetadata.CUSTOMER_CUSTOMER_DOCUMENT_ITEM_OTO.KEYWORD,
				BCnSortType.ASC);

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

		BCigdGridConfigurationOTO gridConfig = createConfiguration(
				"Customer person default configuration",
				BCcgTOMetadata.CUSTOMER_CUSTOMER_PERSON_ITEM_OTO.IS_ACTIVE,
				BCnSortType.DESC);

		List<BCiGridConfigFieldOTO> fields = new ArrayList<>();
		gridConfig.setFields(fields);

		Object[][] fieldArray = new Object[][] {
				{
						BCcgTOMetadata.CUSTOMER_CUSTOMER_PERSON_ITEM_OTO.IS_ACTIVE, true, 60
				}, {
				BCcgTOMetadata.CUSTOMER_CUSTOMER_PERSON_ITEM_OTO.JOB_NAME, true, 100
		}, {
				BCcgTOMetadata.CUSTOMER_CUSTOMER_PERSON_ITEM_OTO.SECRETARY_NAME, true, 140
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

	private static BCiGridConfigurationOTO createDefaultCustomerInterestConfiguration() {

		BCigdGridConfigurationOTO gridConfig = createConfiguration(
				"Customer interest default configuration",
				BCcgTOMetadata.ADMIN_CUSTOMER_INTEREST_ITEM_OTO.CREATED_AT,
				BCnSortType.DESC);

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

	private static BCiGridConfigurationOTO createDefaultCustomerSubsidiaryConfiguration() {

		BCigdGridConfigurationOTO gridConfig = createEmptyConfiguration();
		gridConfig.setName("Customer subsidiary default configuration");

		List<BCiGridConfigFieldOTO> fields = new ArrayList<>();
		gridConfig.setFields(fields);

		Object[][] fieldArray = new Object[][] {
				{ BCcgTOMetadata.CUSTOMER_CUSTOMER_SUBSIDIARY_ITEM_OTO.CUSTOMER_CODE, true, 120 },
				{ BCcgTOMetadata.CUSTOMER_CUSTOMER_SUBSIDIARY_ITEM_OTO.CUSTOMER_NATIONAL_IDENT, true, 140 },
				{ BCcgTOMetadata.CUSTOMER_CUSTOMER_SUBSIDIARY_ITEM_OTO.CUSTOMER_LEGAL_NAME, true, 200 },
				{ BCcgTOMetadata.CUSTOMER_CUSTOMER_SUBSIDIARY_ITEM_OTO.CUSTOMER_RRDI_NUMBERS, true, 200 },
				{ BCcgTOMetadata.CUSTOMER_CUSTOMER_SUBSIDIARY_ITEM_OTO.CITY, true, 140 },
				{ BCcgTOMetadata.CUSTOMER_CUSTOMER_SUBSIDIARY_ITEM_OTO.ZIP, true, 100 },
				{ BCcgTOMetadata.CUSTOMER_CUSTOMER_SUBSIDIARY_ITEM_OTO.LEASER, true, 160 },
				{ BCcgTOMetadata.CUSTOMER_CUSTOMER_SUBSIDIARY_ITEM_OTO.STATE, true, 160 },
				{ BCcgTOMetadata.CUSTOMER_CUSTOMER_SUBSIDIARY_ITEM_OTO.VALID_SINCE, true, 120 },
				{ BCcgTOMetadata.CUSTOMER_CUSTOMER_SUBSIDIARY_ITEM_OTO.VALID_UNTIL, true, 120 }
		};

		convertToFields(fields, fieldArray);
		return gridConfig;
	}

	private static BCiGridConfigurationOTO createDefaultContactConfiguration() {

		BCigdGridConfigurationOTO gridConfig = createConfiguration(
				"Contact default configuration",
				BCcgTOMetadata.CONTACT_CONTACT_ITEM_OTO.CONTACT_START_DATE,
				BCnSortType.DESC);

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
				BCcgTOMetadata.CONTACT_CONTACT_ITEM_OTO.MARKET_NAME, true, 100
		}, {
				BCcgTOMetadata.CONTACT_CONTACT_ITEM_OTO.MANDANT, true, 140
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

		BCigdGridConfigurationOTO gridConfig = createConfiguration(
				"Contact default configuration",
				BCcgTOMetadata.CONTACT_CONTACT_ITEM_OTO.CONTACT_START_DATE,
				BCnSortType.DESC);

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

		BCigdGridConfigurationOTO gridConfig = createConfiguration(
				"User default configuration",
				BCcgTOMetadata.ADMIN_USER_ITEM_OTO.LAST_NAME,
				BCnSortType.ASC);

		List<BCiGridConfigFieldOTO> fields = new ArrayList<>();
		gridConfig.setFields(fields);

		Object[][] fieldArray = new Object[][] {
				{ BCcgTOMetadata.ADMIN_USER_ITEM_OTO.ACTIVE, true, 70 },
				{ BCcgTOMetadata.ADMIN_USER_ITEM_OTO.LAST_NAME, true, 160 },
				{ BCcgTOMetadata.ADMIN_USER_ITEM_OTO.FIRST_NAME, true, 160 },
				{ BCcgTOMetadata.ADMIN_USER_ITEM_OTO.USER_ROLES, true, 360 },
				{ BCcgTOMetadata.ADMIN_USER_ITEM_OTO.LOGIN_NAME, true, 160 },
				{ BCcgTOMetadata.ADMIN_USER_ITEM_OTO.EXTERNAL_USER_IDENT, true, 160 },
				{ BCcgTOMetadata.ADMIN_USER_ITEM_OTO.EMAIL, true, 360 },
				{ BCcgTOMetadata.ADMIN_USER_ITEM_OTO.CONFIDENTIAL_DATA_ACCESSIBLE, true, 160 }
		};

		convertToFields(fields, fieldArray);
		return gridConfig;
	}

	private static BCiGridConfigurationOTO createDefaultExternalSystemLogConfiguration() {

		BCigdGridConfigurationOTO gridConfig = createConfiguration(
				"External system log default configuration",
				BCcgTOMetadata.EXTSYS_EXTERNAL_SYSTEM_LOG_ITEM_OTO.PERFORMED_AT,
				BCnSortType.DESC);

		List<BCiGridConfigFieldOTO> fields = new ArrayList<>();
		gridConfig.setFields(fields);

		Object[][] fieldArray = new Object[][] {
				{
						BCcgTOMetadata.EXTSYS_EXTERNAL_SYSTEM_LOG_ITEM_OTO.MARKET_NAMES, true, 150
				},
				{
						BCcgTOMetadata.EXTSYS_EXTERNAL_SYSTEM_LOG_ITEM_OTO.MANDANTS, true, 150
				},
				{
						BCcgTOMetadata.EXTSYS_EXTERNAL_SYSTEM_LOG_ITEM_OTO.EXTERNAL_SYSTEM_CODE, true, 130
				},
				{
						BCcgTOMetadata.EXTSYS_EXTERNAL_SYSTEM_LOG_ITEM_OTO.DOCUMENT_ID, true, 120
				},
				{
						BCcgTOMetadata.EXTSYS_EXTERNAL_SYSTEM_LOG_ITEM_OTO.STARTED_AT, true, 140
				},
				{
						BCcgTOMetadata.EXTSYS_EXTERNAL_SYSTEM_LOG_ITEM_OTO.PERFORMED_AT, true, 140
				},
				{
						BCcgTOMetadata.EXTSYS_EXTERNAL_SYSTEM_LOG_ITEM_OTO.PERFORMED_BY_USER_NAME, true, 160
				},
				{
						BCcgTOMetadata.EXTSYS_EXTERNAL_SYSTEM_LOG_ITEM_OTO.PROCESSED_RECORD_COUNT, true, 150
				}
		};

		convertToFields(fields, fieldArray);
		return gridConfig;
	}

	private static BCiGridConfigurationOTO createDefaultCarModelConfiguration() {

		BCigdGridConfigurationOTO gridConfig = createConfiguration(
				"Car model default configuration",
				BCcgFacadeTOMetadata.ADMIN_CAR_MODEL_ITEM_OTO.IS_ACTIVE,
				BCnSortType.ASC);

		List<BCiGridConfigFieldOTO> fields = new ArrayList<>();
		gridConfig.setFields(fields);

		Object[][] fieldArray = new Object[][] {
				{ BCcgFacadeTOMetadata.ADMIN_CAR_MODEL_ITEM_OTO.MARKET_NAME, true, 120 },
				{ BCcgFacadeTOMetadata.ADMIN_CAR_MODEL_ITEM_OTO.MANDANT, true, 140 },
				{ BCcgFacadeTOMetadata.ADMIN_CAR_MODEL_ITEM_OTO.ORIGIN_TYPE, true, 70 },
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
				{ BCcgFacadeTOMetadata.ADMIN_CAR_MODEL_ITEM_OTO.COMMERCIAL_CAR_MODEL_CONDITION, true, 100 },
				{ BCcgFacadeTOMetadata.ADMIN_CAR_MODEL_ITEM_OTO.COMMERCIAL_CAR_MODEL_VERSION_CONDITION, true, 100 },
				{ BCcgFacadeTOMetadata.ADMIN_CAR_MODEL_ITEM_OTO.LOGISTIC_CAR_MODEL_VERSION_CONDITION, true, 100 },
				{ BCcgFacadeTOMetadata.ADMIN_CAR_MODEL_ITEM_OTO.CAR_SERIE_CONDITION, true, 100 },
				{ BCcgFacadeTOMetadata.ADMIN_CAR_MODEL_ITEM_OTO.CAR_SPECIAL_SERIE_CONDITION, true, 100 },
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
				{ BCcgFacadeTOMetadata.ADMIN_CAR_MODEL_ITEM_OTO.CAR_MODEL_VERSION_CODE, true, 120 }
		};

		convertToFields(fields, fieldArray);
		return gridConfig;
	}

	private static BCiGridConfigurationOTO createDefaultCarModelSetConfiguration() {

		BCigdGridConfigurationOTO gridConfig = createConfiguration(
				"Car model set default configuration",
				BCcgTOMetadata.ADMIN_CAR_MODEL_SET_ITEM_OTO.ACTIVE,
				BCnSortType.ASC);

		List<BCiGridConfigFieldOTO> fields = new ArrayList<>();
		gridConfig.setFields(fields);

		Object[][] fieldArray = new Object[][] {
				{ BCcgTOMetadata.ADMIN_CAR_MODEL_SET_ITEM_OTO.MARKET_NAME, true, 120 },
				{ BCcgTOMetadata.ADMIN_CAR_MODEL_SET_ITEM_OTO.MANDANT, true, 140 },
				{ BCcgTOMetadata.ADMIN_CAR_MODEL_SET_ITEM_OTO.ORIGIN_TYPE, true, 70 },
				{ BCcgTOMetadata.ADMIN_CAR_MODEL_SET_ITEM_OTO.ACTIVE, true, 70 },
				{ BCcgTOMetadata.ADMIN_CAR_MODEL_SET_ITEM_OTO.USED, true, 70 },
				{ BCcgTOMetadata.ADMIN_CAR_MODEL_SET_ITEM_OTO.AVAILABLE_FOR_DEALERS, true, 70 },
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

	private static BCiGridConfigurationOTO createDefaultProtocolTypeGridConfiguration() {

		BCigdGridConfigurationOTO gridConfig = createConfiguration(
				"Protocol type default configuration",
				BCcgTOMetadata.PROTOCOL_TYPE_PROTOCOL_TYPE_ITEM_OTO.PROTOCOL_TYPE_NAME,
				BCnSortType.ASC);

		List<BCiGridConfigFieldOTO> fields = new ArrayList<>();
		gridConfig.setFields(fields);

//		ProtocolTypeItemOTOModel

		Object[][] fieldArray = new Object[][] {
				{ BCcgTOMetadata.PROTOCOL_TYPE_PROTOCOL_TYPE_ITEM_OTO.PROTOCOL_TYPE_NAME, true, 260 },
				{ BCcgTOMetadata.PROTOCOL_TYPE_PROTOCOL_TYPE_ITEM_OTO.PROTOCOL_LEVEL, true, 120 },
				{ BCcgTOMetadata.PROTOCOL_TYPE_PROTOCOL_TYPE_ITEM_OTO.SALES_TYPE, true, 120 },
				{ BCcgTOMetadata.PROTOCOL_TYPE_PROTOCOL_TYPE_ITEM_OTO.MARKET_NAME, true, 120 },
				{ BCcgTOMetadata.PROTOCOL_TYPE_PROTOCOL_TYPE_ITEM_OTO.MANDANT, true, 140 },
				{ BCcgTOMetadata.PROTOCOL_TYPE_PROTOCOL_TYPE_ITEM_OTO.ORIGIN_TYPE, true, 70 },
				{ BCcgTOMetadata.PROTOCOL_TYPE_PROTOCOL_TYPE_ITEM_OTO.PROTOCOL_TYPE_STATE, true, 100 },
				{ BCcgTOMetadata.PROTOCOL_TYPE_PROTOCOL_TYPE_ITEM_OTO.BUYBACK_TYPE, true, 140 },
				{ BCcgTOMetadata.PROTOCOL_TYPE_PROTOCOL_TYPE_ITEM_OTO.PROTOCOL_BEHAVIOR, true, 150 },
				{ BCcgTOMetadata.PROTOCOL_TYPE_PROTOCOL_TYPE_ITEM_OTO.CHANGED_AT, true, 140 },
				{ BCcgTOMetadata.PROTOCOL_TYPE_PROTOCOL_TYPE_ITEM_OTO.CHANGED_BY_USER_NAME, true, 150 },
				{ BCcgTOMetadata.PROTOCOL_TYPE_PROTOCOL_TYPE_ITEM_OTO.CREATED_AT, true, 120 },
				{ BCcgTOMetadata.PROTOCOL_TYPE_PROTOCOL_TYPE_ITEM_OTO.CREATED_BY_USER_NAME, true, 150 }

		};

		convertToFields(fields, fieldArray);
		return gridConfig;
	}

	private static BCiGridConfigurationOTO createDefaultProtocolBaseConditionGridConfiguration() {

		BCigdGridConfigurationOTO gridConfig = createConfiguration(
				"Protocol base condition default configuration",
				BCcgTOMetadata.PROTOCOL_CONDITION_PROTOCOL_BASE_CONDITION_ITEM_OTO.PROTOCOL_BASE_CONDITION_NAME,
				BCnSortType.ASC);

		List<BCiGridConfigFieldOTO> fields = new ArrayList<>();
		gridConfig.setFields(fields);

//		ProtocolBaseConditionItemOTOModel

		Object[][] fieldArray = new Object[][] {
				{ BCcgTOMetadata.PROTOCOL_CONDITION_PROTOCOL_BASE_CONDITION_ITEM_OTO.PROTOCOL_BASE_CONDITION_NAME, true, 140 },
				{ BCcgTOMetadata.PROTOCOL_CONDITION_PROTOCOL_BASE_CONDITION_ITEM_OTO.PROTOCOL_LEVEL, true, 120 },
				{ BCcgTOMetadata.PROTOCOL_CONDITION_PROTOCOL_BASE_CONDITION_ITEM_OTO.SALES_TYPE, true, 120 },
				{ BCcgTOMetadata.PROTOCOL_CONDITION_PROTOCOL_BASE_CONDITION_ITEM_OTO.MARKET_NAME, true, 130 },
				{ BCcgTOMetadata.PROTOCOL_CONDITION_PROTOCOL_BASE_CONDITION_ITEM_OTO.MANDANT, true, 140 },
				{ BCcgTOMetadata.PROTOCOL_CONDITION_PROTOCOL_BASE_CONDITION_ITEM_OTO.ORIGIN_TYPE, true, 70 },
				{ BCcgTOMetadata.PROTOCOL_CONDITION_PROTOCOL_BASE_CONDITION_ITEM_OTO.VALID_SINCE, true, 110 },
				{ BCcgTOMetadata.PROTOCOL_CONDITION_PROTOCOL_BASE_CONDITION_ITEM_OTO.VALID_UNTIL, true, 110 },
				{ BCcgTOMetadata.PROTOCOL_CONDITION_PROTOCOL_BASE_CONDITION_ITEM_OTO.PROTOCOL_TYPE_NAME, true, 190 },
				{ BCcgTOMetadata.PROTOCOL_CONDITION_PROTOCOL_BASE_CONDITION_ITEM_OTO.SCORING_LEVEL, true, 150 },
				{ BCcgTOMetadata.PROTOCOL_CONDITION_PROTOCOL_BASE_CONDITION_ITEM_OTO.SCORING_GROUP_NAME, true, 190 },
				{ BCcgTOMetadata.PROTOCOL_CONDITION_PROTOCOL_BASE_CONDITION_ITEM_OTO.PROTOCOL_BEHAVIOR, true, 150 },
				{ BCcgTOMetadata.PROTOCOL_CONDITION_PROTOCOL_BASE_CONDITION_ITEM_OTO.CAR_MODEL_SET_CODE, true, 120 },
				{ BCcgTOMetadata.PROTOCOL_CONDITION_PROTOCOL_BASE_CONDITION_ITEM_OTO.CAR_MODEL_SET_NAME, true, 120 },
				{ BCcgTOMetadata.PROTOCOL_CONDITION_PROTOCOL_BASE_CONDITION_ITEM_OTO.DEFAULT_PROMO_CODES, true, 180 },
				{ BCcgTOMetadata.PROTOCOL_CONDITION_PROTOCOL_BASE_CONDITION_ITEM_OTO.AVAILABLE_PROMO_CODES, true, 180 },
				{ BCcgTOMetadata.PROTOCOL_CONDITION_PROTOCOL_BASE_CONDITION_ITEM_OTO.STATE, true, 100 },
				{ BCcgTOMetadata.PROTOCOL_CONDITION_PROTOCOL_BASE_CONDITION_ITEM_OTO.CREATED_AT, true, 120 },
				{ BCcgTOMetadata.PROTOCOL_CONDITION_PROTOCOL_BASE_CONDITION_ITEM_OTO.CREATED_BY_USER_NAME, true, 150 },
				{ BCcgTOMetadata.PROTOCOL_CONDITION_PROTOCOL_BASE_CONDITION_ITEM_OTO.CHANGED_AT, true, 120 },
				{ BCcgTOMetadata.PROTOCOL_CONDITION_PROTOCOL_BASE_CONDITION_ITEM_OTO.CHANGED_BY_USER_NAME, true, 150 }
		};

		convertToFields(fields, fieldArray);
		return gridConfig;
	}

	private static BCiGridConfigurationOTO createDefaultProtocolBaseConditionCarModelGridConfiguration() {

		BCigdGridConfigurationOTO gridConfig = createConfiguration(
				"Protocol base condition car model default configuration",
				BCcgTOMetadata.PROTOCOL_CONDITION_PROTOCOL_BASE_CONDITION_CAR_MODEL_FLAT_ITEM_OTO.SORT_ORDER,
				BCnSortType.ASC);

		List<BCiGridConfigFieldOTO> fields = new ArrayList<>();
		gridConfig.setFields(fields);

//		ProtocolBaseConditionCarModelItemOTOModel

		Object[][] fieldArray = new Object[][] {
				{ BCcgTOMetadata.PROTOCOL_CONDITION_PROTOCOL_BASE_CONDITION_CAR_MODEL_FLAT_ITEM_OTO.SORT_ORDER, true, 100 },
				{ BCcgTOMetadata.PROTOCOL_CONDITION_PROTOCOL_BASE_CONDITION_CAR_MODEL_FLAT_ITEM_OTO.CAR_MODEL_CODE, true, 160 },
				{ BCcgTOMetadata.PROTOCOL_CONDITION_PROTOCOL_BASE_CONDITION_CAR_MODEL_FLAT_ITEM_OTO.CAR_MODEL_NAME, true, 500 },
				{ BCcgTOMetadata.PROTOCOL_CONDITION_PROTOCOL_BASE_CONDITION_CAR_MODEL_FLAT_ITEM_OTO.DEFAULT_DISCOUNT, true, 100 },
				{ BCcgTOMetadata.PROTOCOL_CONDITION_PROTOCOL_BASE_CONDITION_CAR_MODEL_FLAT_ITEM_OTO.DEFAULT_DEALER_REST_MARGIN, true, 90 },
				{ BCcgTOMetadata.PROTOCOL_CONDITION_PROTOCOL_BASE_CONDITION_CAR_MODEL_FLAT_ITEM_OTO.DEFAULT_DEALER_REST_MARGIN_AMOUNT, true, 90 },
				{ BCcgTOMetadata.PROTOCOL_CONDITION_PROTOCOL_BASE_CONDITION_CAR_MODEL_FLAT_ITEM_OTO.DEFAULT_CAR_MODEL_VERSION_CODE, true, 260 },
				{ BCcgTOMetadata.PROTOCOL_CONDITION_PROTOCOL_BASE_CONDITION_CAR_MODEL_FLAT_ITEM_OTO.DEFAULT_CAR_MODEL_VERSION_NAME, true, 360 }
		};

		convertToFields(fields, fieldArray);
		return gridConfig;
	}

	private static BCiGridConfigurationOTO createDefaultPromoCodeGroupBrowseGridConfiguration() {

		BCigdGridConfigurationOTO gridConfig = createConfiguration(
				"Promo code group default configuration",
				BCcgTOMetadata.PROTOCOL_PROMOCODE_PROMO_CODE_GROUP_ITEM_OTO.PROMO_CODE_GROUP_NAME,
				BCnSortType.ASC);

		List<BCiGridConfigFieldOTO> fields = new ArrayList<>();
		gridConfig.setFields(fields);

//		PromoCodeGroupItemOTOModel

		Object[][] fieldArray = new Object[][] {
				{ BCcgTOMetadata.PROTOCOL_PROMOCODE_PROMO_CODE_GROUP_ITEM_OTO.PROMO_CODE_GROUP_NAME, true, 160 },
				{ BCcgTOMetadata.PROTOCOL_PROMOCODE_PROMO_CODE_GROUP_ITEM_OTO.STATE, true, 100 },
				{ BCcgTOMetadata.PROTOCOL_PROMOCODE_PROMO_CODE_GROUP_ITEM_OTO.CREATED_AT, true, 110 },
				{ BCcgTOMetadata.PROTOCOL_PROMOCODE_PROMO_CODE_GROUP_ITEM_OTO.CREATED_BY_USER_NAME, true, 160 },
				{ BCcgTOMetadata.PROTOCOL_PROMOCODE_PROMO_CODE_GROUP_ITEM_OTO.CHANGED_AT, true, 110 },
				{ BCcgTOMetadata.PROTOCOL_PROMOCODE_PROMO_CODE_GROUP_ITEM_OTO.CHANGED_BY_USER_NAME, true, 160 },
		};

		convertToFields(fields, fieldArray);
		return gridConfig;
	}

	private static BCiGridConfigurationOTO createDefaultPromoCodeBrowseGridConfiguration() {

		BCigdGridConfigurationOTO gridConfig = createConfiguration(
				"Promo code group default configuration",
				BCcgTOMetadata.PROTOCOL_PROMOCODE_PROMO_CODE_ITEM_OTO.PROMO_CODE_NAME,
				BCnSortType.ASC);

		List<BCiGridConfigFieldOTO> fields = new ArrayList<>();
		gridConfig.setFields(fields);

//		PromoCodeItemOTOModel

		Object[][] fieldArray = new Object[][] {
				{ BCcgTOMetadata.PROTOCOL_PROMOCODE_PROMO_CODE_ITEM_OTO.PROMO_CODE, true, 120 },
				{ BCcgTOMetadata.PROTOCOL_PROMOCODE_PROMO_CODE_ITEM_OTO.PROMO_CODE_NAME, true, 140 },
				{ BCcgTOMetadata.PROTOCOL_PROMOCODE_PROMO_CODE_ITEM_OTO.PROMO_CODE_GROUP_NAME, true, 200 },
				{ BCcgTOMetadata.PROTOCOL_PROMOCODE_PROMO_CODE_ITEM_OTO.MARKET_NAME, true, 100 },
				{ BCcgTOMetadata.PROTOCOL_PROMOCODE_PROMO_CODE_ITEM_OTO.MANDANT, true, 140 },
				{ BCcgTOMetadata.PROTOCOL_PROMOCODE_PROMO_CODE_ITEM_OTO.SUB_SUB_CHANNEL_NAMES, true, 220 },
				{ BCcgTOMetadata.PROTOCOL_PROMOCODE_PROMO_CODE_ITEM_OTO.ORIGIN_TYPE, true, 70 },
				{ BCcgTOMetadata.PROTOCOL_PROMOCODE_PROMO_CODE_ITEM_OTO.VALID_SINCE, true, 110 },
				{ BCcgTOMetadata.PROTOCOL_PROMOCODE_PROMO_CODE_ITEM_OTO.VALID_UNTIL, true, 110 },
				{ BCcgTOMetadata.PROTOCOL_PROMOCODE_PROMO_CODE_ITEM_OTO.STATE, true, 100 },
				{ BCcgTOMetadata.PROTOCOL_PROMOCODE_PROMO_CODE_ITEM_OTO.CREATED_AT, true, 110 },
				{ BCcgTOMetadata.PROTOCOL_PROMOCODE_PROMO_CODE_ITEM_OTO.CREATED_BY_USER_NAME, true, 160 },
				{ BCcgTOMetadata.PROTOCOL_PROMOCODE_PROMO_CODE_ITEM_OTO.CHANGED_AT, true, 110 },
				{ BCcgTOMetadata.PROTOCOL_PROMOCODE_PROMO_CODE_ITEM_OTO.CHANGED_BY_USER_NAME, true, 160 },
		};

		convertToFields(fields, fieldArray);
		return gridConfig;
	}

	private static BCiGridConfigurationOTO createDefaultMarketMandantSystemConfigurationBrowseGridConfiguration() {
		BCigdGridConfigurationOTO gridConfig = createConfiguration(
				"Market Mandant System Configuration default configuration",
				BCcgTOMetadata.ADMIN_SYSTEM_MARKET_MANDANT_SYSTEM_CONFIGURATION_ITEM_OTO.MANDANT,
				BCnSortType.ASC);

		List<BCiGridConfigFieldOTO> fields = new ArrayList<>();
		gridConfig.setFields(fields);
		Object[][] fieldArray = new Object[][] {
				{ BCcgTOMetadata.ADMIN_SYSTEM_MARKET_MANDANT_SYSTEM_CONFIGURATION_ITEM_OTO.MARKET_NAME, true, 150 },
				{ BCcgTOMetadata.ADMIN_SYSTEM_MARKET_MANDANT_SYSTEM_CONFIGURATION_ITEM_OTO.MANDANT, true, 150 },
				{ BCcgTOMetadata.ADMIN_SYSTEM_MARKET_MANDANT_SYSTEM_CONFIGURATION_ITEM_OTO.PROTOCOL_MANAGEMENT_SUPPORTED, true, 150 },
				{ BCcgTOMetadata.ADMIN_SYSTEM_MARKET_MANDANT_SYSTEM_CONFIGURATION_ITEM_OTO.LOCAL_PROTOCOL_ACCESSIBLE_FOR_ALL_DEALERS, true, 150 },
				{ BCcgTOMetadata.ADMIN_SYSTEM_MARKET_MANDANT_SYSTEM_CONFIGURATION_ITEM_OTO.NATIONAL_PROTOCOL_EXPORTED_AS_LOCAL, true, 150 },
				{ BCcgTOMetadata.ADMIN_SYSTEM_MARKET_MANDANT_SYSTEM_CONFIGURATION_ITEM_OTO.REGULAR_INIT_EXPORT_SUPPORTED, true, 150 },
//				{
//						BCcgTOMetadata.ADMIN_SYSTEM_MARKET_MANDANT_SYSTEM_CONFIGURATION_ITEM_OTO.PROFITABILITY_STUDY_PROGRESS_DURATION_IN_MINUTES, true,
//						150
//				},
				{ BCcgTOMetadata.ADMIN_SYSTEM_MARKET_MANDANT_SYSTEM_CONFIGURATION_ITEM_OTO.FINANCIAL_APPROVAL_SUPPORTED, true, 150 },
				{
						BCcgTOMetadata.ADMIN_SYSTEM_MARKET_MANDANT_SYSTEM_CONFIGURATION_ITEM_OTO.PROFITABILITY_STUDY_MANDATORY_FOR_FINANCIAL_APPROVAL,
						true, 150
				},
				{
						BCcgTOMetadata.ADMIN_SYSTEM_MARKET_MANDANT_SYSTEM_CONFIGURATION_ITEM_OTO.FINANCIAL_APPROVAL_OPINION_AUTHORIZATION_EXPIRATION_IN_HOURS,
						true, 150
				},
				{ BCcgTOMetadata.ADMIN_SYSTEM_MARKET_MANDANT_SYSTEM_CONFIGURATION_ITEM_OTO.PASSENGER_CAR_SUPPORTED, true, 150 },
				{ BCcgTOMetadata.ADMIN_SYSTEM_MARKET_MANDANT_SYSTEM_CONFIGURATION_ITEM_OTO.COMMERCIAL_CAR_SUPPORTED, true, 150 },
				{ BCcgTOMetadata.ADMIN_SYSTEM_MARKET_MANDANT_SYSTEM_CONFIGURATION_ITEM_OTO.SCORING_TOOL_SUPPORTED, true, 150 },
				{ BCcgTOMetadata.ADMIN_SYSTEM_MARKET_MANDANT_SYSTEM_CONFIGURATION_ITEM_OTO.SCORING_TOOL_SUPPORTED_FOR_ALL_DEALERS, true, 150 },
				{
						BCcgTOMetadata.ADMIN_SYSTEM_MARKET_MANDANT_SYSTEM_CONFIGURATION_ITEM_OTO.MAX_AUTOMATIC_SOLICITATION_CAR_POOLS_RATIO_THRESHOLD,
						true, 150
				},
				{
						BCcgTOMetadata.ADMIN_SYSTEM_MARKET_MANDANT_SYSTEM_CONFIGURATION_ITEM_OTO.MAX_AUTOMATIC_SOLICITATION_CAR_POOL_CAR_COUNT_RATIO_THRESHOLD,
						true, 150
				},
				{
						BCcgTOMetadata.ADMIN_SYSTEM_MARKET_MANDANT_SYSTEM_CONFIGURATION_ITEM_OTO.MIN_AUTOMATIC_SOLICITATION_CAR_COUNT_THRESHOLD, true,
						150
				},
		};

		convertToFields(fields, fieldArray);
		return gridConfig;
	}

	private static BCiGridConfigurationOTO createDefaultMarketSystemConfigurationBrowseGridConfiguration() {
		BCigdGridConfigurationOTO gridConfig = createConfiguration(
				"Market System Configuration default configuration",
				BCcgTOMetadata.ADMIN_SYSTEM_MARKET_SYSTEM_CONFIGURATION_ITEM_OTO.MARKET_NAME,
				BCnSortType.ASC);

		List<BCiGridConfigFieldOTO> fields = new ArrayList<>();
		gridConfig.setFields(fields);
		Object[][] fieldArray = new Object[][] {
				{ BCcgTOMetadata.ADMIN_SYSTEM_MARKET_SYSTEM_CONFIGURATION_ITEM_OTO.MARKET_NAME, true, 130 },
				{ BCcgTOMetadata.ADMIN_SYSTEM_MARKET_SYSTEM_CONFIGURATION_ITEM_OTO.CURRENCY_NAME, true, 170 },
				{ BCcgTOMetadata.ADMIN_SYSTEM_MARKET_SYSTEM_CONFIGURATION_ITEM_OTO.PREFERRED_LANGUAGE_NAME, true, 150 },
//				{ BCcgTOMetadata.ADMIN_SYSTEM_MARKET_SYSTEM_CONFIGURATION_ITEM_OTO.TIME_ZONE, true, 150 },
				{ BCcgTOMetadata.ADMIN_SYSTEM_MARKET_SYSTEM_CONFIGURATION_ITEM_OTO.DISTANCE_UNIT_TYPE, true, 160 },
				{ BCcgTOMetadata.ADMIN_SYSTEM_MARKET_SYSTEM_CONFIGURATION_ITEM_OTO.C1ST_CUSTOMER_MANAGEMENT_SUPPORTED, true, 180 },
				{ BCcgTOMetadata.ADMIN_SYSTEM_MARKET_SYSTEM_CONFIGURATION_ITEM_OTO.PROTOCOL_MANAGEMENT_SUPPORTED, true, 150 },
				{ BCcgTOMetadata.ADMIN_SYSTEM_MARKET_SYSTEM_CONFIGURATION_ITEM_OTO.FINANCIAL_APPROVAL_SUPPORTED, true, 150 },
				{ BCcgTOMetadata.ADMIN_SYSTEM_MARKET_SYSTEM_CONFIGURATION_ITEM_OTO.LOGIN_ENABLED, true, 150 },
		};

		convertToFields(fields, fieldArray);
		return gridConfig;
	}

	private static BCiGridConfigurationOTO createDefaultCentralAccountBrowseGridConfiguration() {
		BCigdGridConfigurationOTO gridConfig = createConfiguration(
				"Central Account Browse default configuration",
				BCcgTOMetadata.ADMIN_CENTRALACCOUNT_CENTRAL_ACCOUNT_ITEM_OTO.MARKET_NAME,
				BCnSortType.ASC);

		List<BCiGridConfigFieldOTO> fields = new ArrayList<>();
		gridConfig.setFields(fields);
		Object[][] fieldArray = new Object[][] {
				{ BCcgTOMetadata.ADMIN_CENTRALACCOUNT_CENTRAL_ACCOUNT_ITEM_OTO.MARKET_NAME, true, 100 },
				{ BCcgTOMetadata.ADMIN_CENTRALACCOUNT_CENTRAL_ACCOUNT_ITEM_OTO.MANDANT, true, 140 },
				{ BCcgTOMetadata.ADMIN_CENTRALACCOUNT_CENTRAL_ACCOUNT_ITEM_OTO.RRDI_NUMBER, true, 150 },
				{ BCcgTOMetadata.ADMIN_CENTRALACCOUNT_CENTRAL_ACCOUNT_ITEM_OTO.WEBDAC_NUMBER, true, 150 },
				{ BCcgTOMetadata.ADMIN_CENTRALACCOUNT_CENTRAL_ACCOUNT_ITEM_OTO.ACCOUNT_NAME, true, 350 },
				{ BCcgTOMetadata.ADMIN_CENTRALACCOUNT_CENTRAL_ACCOUNT_ITEM_OTO.ACTOR_TYPE, true, 200 },
				{ BCcgTOMetadata.ADMIN_CENTRALACCOUNT_CENTRAL_ACCOUNT_ITEM_OTO.ZIP, true, 80 },
				{ BCcgTOMetadata.ADMIN_CENTRALACCOUNT_CENTRAL_ACCOUNT_ITEM_OTO.CITY, true, 220 },
				{ BCcgTOMetadata.ADMIN_CENTRALACCOUNT_CENTRAL_ACCOUNT_ITEM_OTO.PROTOCOL_SALES_TYPES, true, 250 },
		};

		convertToFields(fields, fieldArray);
		return gridConfig;
	}

	private static BCiGridConfigurationOTO createDefaultExternalSystemConfigurationBrowseGridConfiguration() {
		BCigdGridConfigurationOTO gridConfig = createConfiguration(
				"External default configuration",
				BCcgTOMetadata.ADMIN_SYSTEM_EXTERNAL_SYSTEM_CONFIGURATION_ITEM_OTO.MANDANT,
				BCnSortType.ASC);

		List<BCiGridConfigFieldOTO> fields = new ArrayList<>();
		gridConfig.setFields(fields);
		Object[][] fieldArray = new Object[][] {
				{ BCcgTOMetadata.ADMIN_SYSTEM_EXTERNAL_SYSTEM_CONFIGURATION_ITEM_OTO.MARKET_NAME, true, 150 },
				{ BCcgTOMetadata.ADMIN_SYSTEM_EXTERNAL_SYSTEM_CONFIGURATION_ITEM_OTO.MANDANT, true, 150 },
				{ BCcgTOMetadata.ADMIN_SYSTEM_EXTERNAL_SYSTEM_CONFIGURATION_ITEM_OTO.EXTERNAL_SYSTEM_NAME, true, 150 },
				{ BCcgTOMetadata.ADMIN_SYSTEM_EXTERNAL_SYSTEM_CONFIGURATION_ITEM_OTO.EXTERNAL_MARKET_CODE, true, 150 },
				{ BCcgTOMetadata.ADMIN_SYSTEM_EXTERNAL_SYSTEM_CONFIGURATION_ITEM_OTO.EXTERNAL_MANDANT_CODE, true, 150 },
				{ BCcgTOMetadata.ADMIN_SYSTEM_EXTERNAL_SYSTEM_CONFIGURATION_ITEM_OTO.EXTERNAL_MANDANT_SUBSIDIARY_CODE, true, 150 },
				{ BCcgTOMetadata.ADMIN_SYSTEM_EXTERNAL_SYSTEM_CONFIGURATION_ITEM_OTO.EXTERNAL_SYSTEM_SUPPORTED, true, 150 },
				{ BCcgTOMetadata.ADMIN_SYSTEM_EXTERNAL_SYSTEM_CONFIGURATION_ITEM_OTO.IMPORT_SUPPORTED, true, 150 },
				{ BCcgTOMetadata.ADMIN_SYSTEM_EXTERNAL_SYSTEM_CONFIGURATION_ITEM_OTO.EXPORT_SUPPORTED, true, 150 },
				{ BCcgTOMetadata.ADMIN_SYSTEM_EXTERNAL_SYSTEM_CONFIGURATION_ITEM_OTO.EXPORT_PROCESSING_SUPPORTED, true, 150 },
				{ BCcgTOMetadata.ADMIN_SYSTEM_EXTERNAL_SYSTEM_CONFIGURATION_ITEM_OTO.EXPORT_FILE_NAME_PATTERN, true, 150 },
		};

		convertToFields(fields, fieldArray);
		return gridConfig;
	}

	private static BCiGridConfigurationOTO createDefaultProtocolBrowseGridConfiguration() {

		BCigdGridConfigurationOTO gridConfig = createConfiguration(
				"Protocol default configuration",
				BCcgTOMetadata.PROTOCOL_PROTOCOL_ITEM_OTO.VALID_UNTIL,
				BCnSortType.DESC);

		List<BCiGridConfigFieldOTO> fields = new ArrayList<>();
		gridConfig.setFields(fields);

//		ProtocolItemOTOModel

		Object[][] fieldArray = new Object[][] {
				{ BCcgTOMetadata.PROTOCOL_PROTOCOL_ITEM_OTO.MARKET_NAME, true, 80 },
				{ BCcgTOMetadata.PROTOCOL_PROTOCOL_ITEM_OTO.MANDANT, true, 140 },
				{ BCcgTOMetadata.PROTOCOL_PROTOCOL_ITEM_OTO.ORIGIN_TYPE, true, 70 },
				{ BCcgTOMetadata.PROTOCOL_PROTOCOL_ITEM_OTO.CUSTOMER_NATIONAL_IDENT, true, 100 },
				{ BCcgTOMetadata.PROTOCOL_PROTOCOL_ITEM_OTO.CUSTOMER_RRDI_NUMBER, true, 100 },
				{ BCcgTOMetadata.PROTOCOL_PROTOCOL_ITEM_OTO.CUSTOMER_LEGAL_NAME, true, 140 },
				{ BCcgTOMetadata.PROTOCOL_PROTOCOL_ITEM_OTO.PARENT_CUSTOMER_NAME, true, 140 },
				{ BCcgTOMetadata.PROTOCOL_PROTOCOL_ITEM_OTO.PROTOCOL_CODE, true, 140 },
				{ BCcgTOMetadata.PROTOCOL_PROTOCOL_ITEM_OTO.PROMO_CODES, true, 90 },
				{ BCcgTOMetadata.PROTOCOL_PROTOCOL_ITEM_OTO.PROMO_CODE_NAMES, true, 120 },
				{ BCcgTOMetadata.PROTOCOL_PROTOCOL_ITEM_OTO.TCO_CODE, true, 100 },
				{ BCcgTOMetadata.PROTOCOL_PROTOCOL_ITEM_OTO.TCO_USAGE_TYPE, true, 100 },
				{ BCcgTOMetadata.PROTOCOL_PROTOCOL_ITEM_OTO.CASH_CCB_CODE, true, 100 },
				{ BCcgTOMetadata.PROTOCOL_PROTOCOL_ITEM_OTO.LEASER_CCB_CODE, true, 100 },
				{ BCcgTOMetadata.PROTOCOL_PROTOCOL_ITEM_OTO.VALID_SINCE, true, 100 },
				{ BCcgTOMetadata.PROTOCOL_PROTOCOL_ITEM_OTO.VALID_UNTIL, true, 100 },
				{ BCcgTOMetadata.PROTOCOL_PROTOCOL_ITEM_OTO.PROTOCOL_STATE, true, 100 },
				{ BCcgTOMetadata.PROTOCOL_PROTOCOL_ITEM_OTO.PROTOCOL_STATE_CHANGED_AT, true, 100 },
				{ BCcgTOMetadata.PROTOCOL_PROTOCOL_ITEM_OTO.PROTOCOL_STATE_CHANGED_BY_USER_NAME, true, 120 },
				{ BCcgTOMetadata.PROTOCOL_PROTOCOL_ITEM_OTO.CURRENT_PROFITABILITY_STUDY_STATE, true, 100 },
				{ BCcgTOMetadata.PROTOCOL_PROTOCOL_ITEM_OTO.OWNER_USER_NAME, true, 120 },
				{ BCcgTOMetadata.PROTOCOL_PROTOCOL_ITEM_OTO.OWNER_AREA_TYPE, true, 120 },
				{ BCcgTOMetadata.PROTOCOL_PROTOCOL_ITEM_OTO.OWNER_AREA_NAME, true, 120 },
				{ BCcgTOMetadata.PROTOCOL_PROTOCOL_ITEM_OTO.PROTOCOL_TYPE_NAME, true, 160 },
				{ BCcgTOMetadata.PROTOCOL_PROTOCOL_ITEM_OTO.PROTOCOL_BEHAVIOR, true, 150 },
				{ BCcgTOMetadata.PROTOCOL_PROTOCOL_ITEM_OTO.PAYMENT_TERM_LEAD_TYPE_NAME, true, 120 },
				{ BCcgTOMetadata.PROTOCOL_PROTOCOL_ITEM_OTO.PAYMENT_TERM_LEAD_TIME_IN_DAYS, true, 100 },
				{ BCcgTOMetadata.PROTOCOL_PROTOCOL_ITEM_OTO.PROTOCOL_SALES_TYPE, true, 140 },
				{ BCcgTOMetadata.PROTOCOL_PROTOCOL_ITEM_OTO.PROTOCOL_LEVEL, true, 140 },
				{ BCcgTOMetadata.PROTOCOL_PROTOCOL_ITEM_OTO.CUSTOMER_CODE, true, 100 },
				{ BCcgTOMetadata.PROTOCOL_PROTOCOL_ITEM_OTO.TARGET_CAR_COUNT, true, 100 },
				{ BCcgTOMetadata.PROTOCOL_PROTOCOL_ITEM_OTO.CURRENT_CAR_COUNT, true, 100 },
				{ BCcgTOMetadata.PROTOCOL_PROTOCOL_ITEM_OTO.PROTOCOL_FINANCING_TYPE, true, 160 },
				{ BCcgTOMetadata.PROTOCOL_PROTOCOL_ITEM_OTO.COMMENT, true, 140 },
				{ BCcgTOMetadata.PROTOCOL_PROTOCOL_ITEM_OTO.PROTOCOL_DEALER_ACCESS_TYPE, false, 140 },
				{ BCcgTOMetadata.PROTOCOL_PROTOCOL_ITEM_OTO.PROTOCOL_DEALERS, false, 140 },
				{ BCcgTOMetadata.PROTOCOL_PROTOCOL_ITEM_OTO.PROTOCOL_LEASERS, false, 140 },
				{ BCcgTOMetadata.PROTOCOL_PROTOCOL_ITEM_OTO.OPEN_PROTOCOL_STATE, true, 90 },
				{ BCcgTOMetadata.PROTOCOL_PROTOCOL_ITEM_OTO.CONFIDENTIAL, true, 120 },
				{ BCcgTOMetadata.PROTOCOL_PROTOCOL_ITEM_OTO.RESPONSIBLE_USER_GROUP, true, 120 },
				{ BCcgTOMetadata.PROTOCOL_PROTOCOL_ITEM_OTO.CREATED_AT, true, 100 },
				{ BCcgTOMetadata.PROTOCOL_PROTOCOL_ITEM_OTO.CREATED_BY_USER_NAME, true, 120 },
				{ BCcgTOMetadata.PROTOCOL_PROTOCOL_ITEM_OTO.CHANGED_AT, true, 100 },
				{ BCcgTOMetadata.PROTOCOL_PROTOCOL_ITEM_OTO.CHANGED_BY_USER_NAME, true, 120 }
		};

		convertToFields(fields, fieldArray);
		return gridConfig;
	}

	private static BCiGridConfigurationOTO createDefaultCustomerRrdiNumberRelationBrowseGridConfiguration() {

		BCigdGridConfigurationOTO gridConfig = createConfiguration(
				"Rrdi default configuration",
				BCcgTOMetadata.CUSTOMER_CUSTOMER_RRDI_NUMBER_RELATION_ITEM_OTO.COMMERCIAL_NAME,
				BCnSortType.ASC);

		List<BCiGridConfigFieldOTO> fields = new ArrayList<>();
		gridConfig.setFields(fields);

		Object[][] fieldArray = new Object[][] {
				{ BCcgTOMetadata.CUSTOMER_CUSTOMER_RRDI_NUMBER_RELATION_ITEM_OTO.ACTIVE, true, 120 },
				{ BCcgTOMetadata.CUSTOMER_CUSTOMER_RRDI_NUMBER_RELATION_ITEM_OTO.RRDI_NUMBER, true, 100 },
				{ BCcgTOMetadata.CUSTOMER_CUSTOMER_RRDI_NUMBER_RELATION_ITEM_OTO.MANDANT, true, 140 },
				{ BCcgTOMetadata.CUSTOMER_CUSTOMER_RRDI_NUMBER_RELATION_ITEM_OTO.COMMERCIAL_NAME, true, 140 },
				{ BCcgTOMetadata.CUSTOMER_CUSTOMER_RRDI_NUMBER_RELATION_ITEM_OTO.STREET, true, 130 },
				{ BCcgTOMetadata.CUSTOMER_CUSTOMER_RRDI_NUMBER_RELATION_ITEM_OTO.ZIP, true, 130 },
				{ BCcgTOMetadata.CUSTOMER_CUSTOMER_RRDI_NUMBER_RELATION_ITEM_OTO.CITY, true, 120 },
				{ BCcgTOMetadata.CUSTOMER_CUSTOMER_RRDI_NUMBER_RELATION_ITEM_OTO.ACTOR_TYPE_CODE, true, 140 },
				{ BCcgTOMetadata.CUSTOMER_CUSTOMER_RRDI_NUMBER_RELATION_ITEM_OTO.FISCAL_CODE, true, 160 },
				{ BCcgTOMetadata.CUSTOMER_CUSTOMER_RRDI_NUMBER_RELATION_ITEM_OTO.SHORT_NAME, true, 140 },
				{ BCcgTOMetadata.CUSTOMER_CUSTOMER_RRDI_NUMBER_RELATION_ITEM_OTO.RRDI_CREATED_AT, true, 140 },
				{ BCcgTOMetadata.CUSTOMER_CUSTOMER_RRDI_NUMBER_RELATION_ITEM_OTO.RRDI_TERMINATED_AT, true, 140 },
				{ BCcgTOMetadata.CUSTOMER_CUSTOMER_RRDI_NUMBER_RELATION_ITEM_OTO.CREATED_AT, true, 120 },
				{ BCcgTOMetadata.CUSTOMER_CUSTOMER_RRDI_NUMBER_RELATION_ITEM_OTO.CREATED_BY_USER_NAME, true, 110 },
				{ BCcgTOMetadata.CUSTOMER_CUSTOMER_RRDI_NUMBER_RELATION_ITEM_OTO.DEACTIVATED_AT, true, 110 },
				{ BCcgTOMetadata.CUSTOMER_CUSTOMER_RRDI_NUMBER_RELATION_ITEM_OTO.DEACTIVATED_BY_USER_NAME, true, 110 },
				{ BCcgTOMetadata.CUSTOMER_CUSTOMER_RRDI_NUMBER_RELATION_ITEM_OTO.NEW_CARS_ACTIVITIES, true, 140 },
				{ BCcgTOMetadata.CUSTOMER_CUSTOMER_RRDI_NUMBER_RELATION_ITEM_OTO.EMAIL, true, 140 },
				{ BCcgTOMetadata.CUSTOMER_CUSTOMER_RRDI_NUMBER_RELATION_ITEM_OTO.PHONE, true, 120 },
				{ BCcgTOMetadata.CUSTOMER_CUSTOMER_RRDI_NUMBER_RELATION_ITEM_OTO.COMPANY_NAME, false, 140 },
				{ BCcgTOMetadata.CUSTOMER_CUSTOMER_RRDI_NUMBER_RELATION_ITEM_OTO.NEW_CARS_ACTIVITIES_VALID_SINCE, false, 140 },
				{ BCcgTOMetadata.CUSTOMER_CUSTOMER_RRDI_NUMBER_RELATION_ITEM_OTO.NEW_CARS_ACTIVITIES_VALID_UNTIL, false, 160 },
				{ BCcgTOMetadata.CUSTOMER_CUSTOMER_RRDI_NUMBER_RELATION_ITEM_OTO.NEW_CARS_ACTIVITIES_TERMINATED_AT, false, 140 },
				{ BCcgTOMetadata.CUSTOMER_CUSTOMER_RRDI_NUMBER_RELATION_ITEM_OTO.LOCATION, false, 160 },
				{ BCcgTOMetadata.CUSTOMER_CUSTOMER_RRDI_NUMBER_RELATION_ITEM_OTO.COUNTRY_CODE, false, 140 },
				{ BCcgTOMetadata.CUSTOMER_CUSTOMER_RRDI_NUMBER_RELATION_ITEM_OTO.COUNTRY_NAME, false, 140 },
				{ BCcgTOMetadata.CUSTOMER_CUSTOMER_RRDI_NUMBER_RELATION_ITEM_OTO.PROVINCE, false, 140 },
				{ BCcgTOMetadata.CUSTOMER_CUSTOMER_RRDI_NUMBER_RELATION_ITEM_OTO.LANGUAGE_CODE, false, 140 },
				{ BCcgTOMetadata.CUSTOMER_CUSTOMER_RRDI_NUMBER_RELATION_ITEM_OTO.CONTACT_PERSON_NAME, false, 140 },
				{ BCcgTOMetadata.CUSTOMER_CUSTOMER_RRDI_NUMBER_RELATION_ITEM_OTO.FAX, false, 140 },
				{ BCcgTOMetadata.CUSTOMER_CUSTOMER_RRDI_NUMBER_RELATION_ITEM_OTO.SIREN_CODE, false, 140 },
				{ BCcgTOMetadata.CUSTOMER_CUSTOMER_RRDI_NUMBER_RELATION_ITEM_OTO.TAX_CODE, false, 140 },

		};

		convertToFields(fields, fieldArray);
		return gridConfig;
	}

	private static BCiGridConfigurationOTO createDefaultProtocolRequestConfiguration() {

		BCigdGridConfigurationOTO gridConfig = createConfiguration(
				"Protocol request default configuration",
				BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_ITEM_OTO.CREATED_AT,
				BCnSortType.DESC);

		List<BCiGridConfigFieldOTO> fields = new ArrayList<>();
		gridConfig.setFields(fields);

//		ProtocolRequestItemOTOModel

		Object[][] fieldArray = new Object[][] {
				{ BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_ITEM_OTO.PROTOCOL_REQUEST_CODE, true, 140 },
				{ BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_ITEM_OTO.MARKET_NAME, true, 100 },
				{ BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_ITEM_OTO.MANDANT, true, 140 },
				{ BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_ITEM_OTO.PROTOCOL_REQUEST_TYPE, true, 100 },
				{ BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_ITEM_OTO.PROTOCOL_CODE, true, 140 },
				{ BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_ITEM_OTO.PROTOCOL_LEVEL, true, 70 },
				{ BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_ITEM_OTO.PROMO_CODES, true, 70 },
				{ BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_ITEM_OTO.PROMO_CODE_NAMES, true, 120 },
				{ BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_ITEM_OTO.CUSTOMER_CODE, true, 100 },
				{ BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_ITEM_OTO.CUSTOMER_NATIONAL_IDENT, true, 90 },
				{ BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_ITEM_OTO.CUSTOMER_LEGAL_NAME, true, 120 },
				{ BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_ITEM_OTO.PAYMENT_TERM_LEAD_TYPE_NAME, true, 120 },
				{ BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_ITEM_OTO.PAYMENT_TERM_LEAD_TIME_IN_DAYS, true, 100 },
				{ BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_ITEM_OTO.DEALER_NUMBER, true, 70 },
				{ BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_ITEM_OTO.DEALER_NAME, true, 120 },
				{ BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_ITEM_OTO.OWNER_USER_NAME, true, 120 },
				{ BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_ITEM_OTO.OWNER_AREA_TYPE, true, 100 },
				{ BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_ITEM_OTO.OWNER_AREA_NAME, true, 100 },
				{ BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_ITEM_OTO.PROTOCOL_FINANCING_TYPE, true, 100 },
				{ BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_ITEM_OTO.CAR_MODEL_COUNT, true, 100 },
				{ BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_ITEM_OTO.TOTAL_ANNUAL_DEMAND, true, 100 },
				{ BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_ITEM_OTO.COMMENT, true, 120 },
				{ BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_ITEM_OTO.CURRENT_PROFITABILITY_STUDY_STATE, true, 100 },
				{ BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_ITEM_OTO.RESPONSIBLE_USER_NAME, false, 140 },
				{ BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_ITEM_OTO.RESPONSIBLE_USER_GROUP, true, 140 },
				{ BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_ITEM_OTO.PROTOCOL_REQUEST_STATE, true, 100 },
				{ BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_ITEM_OTO.CONFIDENTIAL, true, 120 },
				{ BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_ITEM_OTO.PROCESSED, true, 90 },
				{ BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_ITEM_OTO.CREATED_AT, true, 100 },
				{ BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_ITEM_OTO.CREATED_AT, true, 100 },
				{ BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_ITEM_OTO.CREATED_BY_USER_NAME, true, 120 }
		};

		convertToFields(fields, fieldArray);
		return gridConfig;
	}

	private static BCiGridConfigurationOTO createDefaultProtocolRequestCarModelBrowseGridConfiguration() {

		BCigdGridConfigurationOTO gridConfig = createConfiguration(
				"Protocol request car model default configuration",
				BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_CAR_MODEL_ITEM_OTO.PROTOCOL_REQUEST_CAR_MODEL_CODE,
				BCnSortType.ASC);

		List<BCiGridConfigFieldOTO> fields = new ArrayList<>();
		gridConfig.setFields(fields);

		Object[][] fieldArray = new Object[][] {
				{ BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_CAR_MODEL_ITEM_OTO.PROTOCOL_REQUEST_CAR_MODEL_CODE, true, 140 },
				{ BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_CAR_MODEL_ITEM_OTO.CAR_MODEL_CODE, true, 140 },
				{ BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_CAR_MODEL_ITEM_OTO.CAR_MODEL_NAME, true, 450 },
				{ BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_CAR_MODEL_ITEM_OTO.IS_FLEET_SALES_INCONSISTENCY, true, 60 },
				{ BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_CAR_MODEL_ITEM_OTO.IS_PROFLEETS_INCONSISTENCY, true, 60 },
				{ BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_CAR_MODEL_ITEM_OTO.CURRENT_CAR_COUNT, true, 110 },
				{ BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_CAR_MODEL_ITEM_OTO.CURRENT_DISCOUNT, true, 100 },
				{ BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_CAR_MODEL_ITEM_OTO.VALID_SINCE, true, 85 },
				{ BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_CAR_MODEL_ITEM_OTO.VALID_UNTIL, true, 85 },
				{ BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_CAR_MODEL_ITEM_OTO.TRANSFORM_TYPE, true, 140 },
				{ BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_CAR_MODEL_ITEM_OTO.ORIGINAL_REQUESTED_CAR_COUNT, true, 80 },
				{ BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_CAR_MODEL_ITEM_OTO.ORIGINAL_REQUESTED_DISCOUNT, true, 80 },
				{ BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_CAR_MODEL_ITEM_OTO.REQUESTED_CAR_COUNT, true, 80 },
				{ BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_CAR_MODEL_ITEM_OTO.REQUESTED_DISCOUNT, true, 80 },
				{ BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_CAR_MODEL_ITEM_OTO.REQUESTED_DISCOUNT_TYPE, true, 100 },
				{ BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_CAR_MODEL_ITEM_OTO.DEFAULT_DISCOUNT, true, 80 },
				{ BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_CAR_MODEL_ITEM_OTO.REQUESTED_DEALER_REST_MARGIN, true, 90 },
				{ BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_CAR_MODEL_ITEM_OTO.REQUESTED_DEALER_REST_MARGIN_AMOUNT, true, 90 },
				{ BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_CAR_MODEL_ITEM_OTO.CAR_MODEL_OPTION_COUNT, true, 80 },
				{ BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_CAR_MODEL_ITEM_OTO.CAR_MODEL_VERSION_COUNT, true, 80 },
				{ BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_CAR_MODEL_ITEM_OTO.PROTOCOL_REQUEST_CAR_MODEL_VERSION_COUNT, true, 80 },
				{ BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_CAR_MODEL_ITEM_OTO.PROTOCOL_REQUEST_CAR_MODEL_OPTION_COUNT, true, 80 },
				{ BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_CAR_MODEL_ITEM_OTO.ESTIMATED_RBCV_PERCENTAGE, true, 80 },
				{ BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_CAR_MODEL_ITEM_OTO.ESTIMATED_RBCV_PER_CAR, true, 80 },
				{ BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_CAR_MODEL_ITEM_OTO.PROFITABILITY_STUDY_CAR_MODEL_EXISTS, true, 160 },
				{ BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_CAR_MODEL_ITEM_OTO.COMMENT, true, 120 },
				{ BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_CAR_MODEL_ITEM_OTO.STATE, true, 140 }

		};

		convertToFields(fields, fieldArray);
		return gridConfig;
	}

	private static BCiGridConfigurationOTO createDefaultProtocolCarModelGridConfiguration() {

		BCigdGridConfigurationOTO gridConfig = createConfiguration(
				"Protocol car model default configuration",
				BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_ITEM_OTO.CAR_MODEL_NAME,
				BCnSortType.ASC);

		List<BCiGridConfigFieldOTO> fields = new ArrayList<>();
		gridConfig.setFields(fields);

		Object[][] fieldArray = new Object[][] {
				{ BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_ITEM_OTO.CAR_MODEL_CODE, true, 130 },
				{ BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_ITEM_OTO.CAR_MODEL_NAME, true, 450 },
				{ BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_ITEM_OTO.CAR_MODEL_COMMENT, true, 140 },
				{ BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_ITEM_OTO.IS_FLEET_SALES_INCONSISTENCY, true, 65 },
				{ BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_ITEM_OTO.IS_PROFLEETS_INCONSISTENCY, true, 65 },
				{ BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_ITEM_OTO.CAR_COUNT, true, 80 },
				{ BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_ITEM_OTO.VALID_SINCE, true, 80 },
				{ BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_ITEM_OTO.VALID_UNTIL, true, 80 },
				{ BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_ITEM_OTO.DISCOUNT, true, 100 },
				{ BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_ITEM_OTO.DISCOUNT_AMOUNT, true, 100 },
				{ BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_ITEM_OTO.DISCOUNT_TYPE, true, 140 },
				{ BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_ITEM_OTO.DEALER_REST_MARGIN, true, 90 },
				{ BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_ITEM_OTO.DEALER_REST_MARGIN_AMOUNT, true, 90 },
				{ BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_ITEM_OTO.CAR_MODEL_OPTION_COUNT, true, 80 },
				{ BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_ITEM_OTO.PROTOCOL_CAR_MODEL_OPTION_COUNT, true, 80 },
				{ BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_ITEM_OTO.CAR_MODEL_VERSION_COUNT, true, 80 },
				{ BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_ITEM_OTO.PROTOCOL_CAR_MODEL_VERSION_COUNT, true, 80 },
				{ BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_ITEM_OTO.ESTIMATED_RBCV_PERCENTAGE, true, 80 },
				{ BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_ITEM_OTO.ESTIMATED_RBCV_PER_CAR, true, 80 },
				{ BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_ITEM_OTO.PROFITABILITY_STUDY_CAR_MODEL_EXISTS, true, 160 },
				{ BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_ITEM_OTO.PREMIUM_COMMENT, true, 140 },
				{ BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_ITEM_OTO.STATE, true, 90 },
				{ BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_ITEM_OTO.REQUEST_COUNT, true, 80 }
		};
		convertToFields(fields, fieldArray);
		return gridConfig;
	}

	private static BCiGridConfigurationOTO createDefaultKamDistrictConfiguration() {

		BCigdGridConfigurationOTO gridConfig = createConfiguration(
				"Kam district default configuration",
				BCcgTOMetadata.ADMIN_KAMDISTRICT_KAM_DISTRICT_ITEM_OTO.KAM_DISTRICT_NAME,
				BCnSortType.ASC);

		List<BCiGridConfigFieldOTO> fields = new ArrayList<>();
		gridConfig.setFields(fields);

		Object[][] fieldArray = new Object[][] {
				{ BCcgTOMetadata.ADMIN_KAMDISTRICT_KAM_DISTRICT_ITEM_OTO.MARKET_NAME, true, 120 },
				{ BCcgTOMetadata.ADMIN_KAMDISTRICT_KAM_DISTRICT_ITEM_OTO.RESPONSIBLE_USER_NAME, true, 150 },
				{ BCcgTOMetadata.ADMIN_KAMDISTRICT_KAM_DISTRICT_ITEM_OTO.KAM_DISTRICT_NAME, true, 150 },
				{ BCcgTOMetadata.ADMIN_KAMDISTRICT_KAM_DISTRICT_ITEM_OTO.INCLUDED_ZIP_RULES, false, 300 },
				{ BCcgTOMetadata.ADMIN_KAMDISTRICT_KAM_DISTRICT_ITEM_OTO.EXCLUDED_ZIP_RULES, false, 300 }
		};
		convertToFields(fields, fieldArray);
		return gridConfig;
	}

	private static BCiGridConfigurationOTO createDefaultCustomerBranchConfiguration() {

		BCigdGridConfigurationOTO gridConfig = createConfiguration(
				"Customer branch default configuration",
				BCcgTOMetadata.ADMIN_CUSTOMERBRANCH_CUSTOMER_BRANCH_ITEM_OTO.CUSTOMER_BRANCH_NAME,
				BCnSortType.ASC);

		List<BCiGridConfigFieldOTO> fields = new ArrayList<>();
		gridConfig.setFields(fields);

		Object[][] fieldArray = new Object[][] {
				{ BCcgTOMetadata.ADMIN_CUSTOMERBRANCH_CUSTOMER_BRANCH_ITEM_OTO.MARKET_NAME, true, 120 },
				{ BCcgTOMetadata.ADMIN_CUSTOMERBRANCH_CUSTOMER_BRANCH_ITEM_OTO.ACTIVE, true, 65 },
				{ BCcgTOMetadata.ADMIN_CUSTOMERBRANCH_CUSTOMER_BRANCH_ITEM_OTO.CUSTOMER_BRANCH_CODE, true, 180 },
				{ BCcgTOMetadata.ADMIN_CUSTOMERBRANCH_CUSTOMER_BRANCH_ITEM_OTO.EXTERNAL_CUSTOMER_BRANCH_CODE, true, 180 },
				{ BCcgTOMetadata.ADMIN_CUSTOMERBRANCH_CUSTOMER_BRANCH_ITEM_OTO.CUSTOMER_BRANCH_NAME, true, 500 }
		};
		convertToFields(fields, fieldArray);
		return gridConfig;
	}

	private static BCiGridConfigurationOTO createDefaultProtocolHistoryConfiguration() {

		BCigdGridConfigurationOTO gridConfig = createConfiguration(
				"Protocol history default configuration",
				BCcgTOMetadata.PROTOCOL_PROTOCOL_HISTORY_ITEM_OTO.CHANGED_AT,
				BCnSortType.DESC);

		List<BCiGridConfigFieldOTO> fields = new ArrayList<>();
		gridConfig.setFields(fields);

		Object[][] fieldArray = new Object[][] {
				{ BCcgTOMetadata.PROTOCOL_PROTOCOL_HISTORY_ITEM_OTO.CHANGED_AT, true, 150 },
				{ BCcgTOMetadata.PROTOCOL_PROTOCOL_HISTORY_ITEM_OTO.CHANGED_BY_USER_NAME, true, 120 },
				{ BCcgTOMetadata.PROTOCOL_PROTOCOL_HISTORY_ITEM_OTO.CHANGE_TYPE, true, 120 },
				{ BCcgTOMetadata.PROTOCOL_PROTOCOL_HISTORY_ITEM_OTO.PROTOCOL_OWNER_USER_NAME, true, 150 },
				{ BCcgTOMetadata.PROTOCOL_PROTOCOL_HISTORY_ITEM_OTO.PROTOCOL_VALID_SINCE, true, 110 },
				{ BCcgTOMetadata.PROTOCOL_PROTOCOL_HISTORY_ITEM_OTO.PROTOCOL_VALID_UNTIL, true, 110 },
				{ BCcgTOMetadata.PROTOCOL_PROTOCOL_HISTORY_ITEM_OTO.PROMO_CODES, true, 120 },
				{ BCcgTOMetadata.PROTOCOL_PROTOCOL_HISTORY_ITEM_OTO.PROTOCOL_STATE, true, 140 },
				{ BCcgTOMetadata.PROTOCOL_PROTOCOL_HISTORY_ITEM_OTO.PROTOCOL_FINANCING_TYPE, true, 160 },
				{ BCcgTOMetadata.PROTOCOL_PROTOCOL_HISTORY_ITEM_OTO.SENT_TO_CUSTOMER, true, 65 },
				{ BCcgTOMetadata.PROTOCOL_PROTOCOL_HISTORY_ITEM_OTO.SIGNED, true, 65 },
				{ BCcgTOMetadata.PROTOCOL_PROTOCOL_HISTORY_ITEM_OTO.COMMENT, true, 180 },
				{ BCcgTOMetadata.PROTOCOL_PROTOCOL_HISTORY_ITEM_OTO.PROTOCOL_REQUEST_TYPE, true, 140 },
				{ BCcgTOMetadata.PROTOCOL_PROTOCOL_HISTORY_ITEM_OTO.PROTOCOL_REQUEST_CODE, true, 140 },
				{ BCcgTOMetadata.PROTOCOL_PROTOCOL_HISTORY_ITEM_OTO.PROTOCOL_REQUEST_STATE, true, 140 },
				{ BCcgTOMetadata.PROTOCOL_PROTOCOL_HISTORY_ITEM_OTO.CAR_MODEL_CODE, true, 160 },
				{ BCcgTOMetadata.PROTOCOL_PROTOCOL_HISTORY_ITEM_OTO.CAR_MODEL_NAME, true, 160 },
				{ BCcgTOMetadata.PROTOCOL_PROTOCOL_HISTORY_ITEM_OTO.TRANSFORM_TYPE, true, 140 },
				{ BCcgTOMetadata.PROTOCOL_PROTOCOL_HISTORY_ITEM_OTO.CAR_COUNT, true, 100 },
				{ BCcgTOMetadata.PROTOCOL_PROTOCOL_HISTORY_ITEM_OTO.DISCOUNT, true, 100 },
				{ BCcgTOMetadata.PROTOCOL_PROTOCOL_HISTORY_ITEM_OTO.PROTOCOL_CAR_MODEL_VALID_SINCE, true, 100 },
				{ BCcgTOMetadata.PROTOCOL_PROTOCOL_HISTORY_ITEM_OTO.PROTOCOL_CAR_MODEL_VALID_UNTIL, true, 100 },
				{ BCcgTOMetadata.PROTOCOL_PROTOCOL_HISTORY_ITEM_OTO.FINANCIAL_APPROVAL_CODE, true, 140 },
				{ BCcgTOMetadata.PROTOCOL_PROTOCOL_HISTORY_ITEM_OTO.FINANCIAL_APPROVAL_STATE, true, 140 },
				{ BCcgTOMetadata.PROTOCOL_PROTOCOL_HISTORY_ITEM_OTO.FINANCIAL_APPROVAL_CANCELLATION_REASON, true, 180 },
				{ BCcgTOMetadata.PROTOCOL_PROTOCOL_HISTORY_ITEM_OTO.DEALER_ACCESS_TYPE, true, 200 },
				{ BCcgTOMetadata.PROTOCOL_PROTOCOL_HISTORY_ITEM_OTO.DEALER_NUMBER, true, 100 },
				{ BCcgTOMetadata.PROTOCOL_PROTOCOL_HISTORY_ITEM_OTO.DEALER_NAME, true, 160 },
				{ BCcgTOMetadata.PROTOCOL_PROTOCOL_HISTORY_ITEM_OTO.PROTOCOL_DEALER_VALID_SINCE, true, 100 },
				{ BCcgTOMetadata.PROTOCOL_PROTOCOL_HISTORY_ITEM_OTO.PROTOCOL_DEALER_VALID_UNTIL, true, 100 },
				{ BCcgTOMetadata.PROTOCOL_PROTOCOL_HISTORY_ITEM_OTO.CUSTOMER_NATIONAL_IDENT, true, 140 },
				{ BCcgTOMetadata.PROTOCOL_PROTOCOL_HISTORY_ITEM_OTO.CUSTOMER_LEGAL_NAME, true, 160 },
				{ BCcgTOMetadata.PROTOCOL_PROTOCOL_HISTORY_ITEM_OTO.PROTOCOL_LEASER_VALID_SINCE, true, 100 },
				{ BCcgTOMetadata.PROTOCOL_PROTOCOL_HISTORY_ITEM_OTO.PROTOCOL_LEASER_VALID_UNTIL, true, 100 },
				{ BCcgTOMetadata.PROTOCOL_PROTOCOL_HISTORY_ITEM_OTO.BENEFIT_NAME, true, 100 },
				{ BCcgTOMetadata.PROTOCOL_PROTOCOL_HISTORY_ITEM_OTO.BENEFIT_DESCRIPTION, true, 100 },
				{ BCcgTOMetadata.PROTOCOL_PROTOCOL_HISTORY_ITEM_OTO.CONFIDENTIAL, true, 120 },
				{ BCcgTOMetadata.PROTOCOL_PROTOCOL_HISTORY_ITEM_OTO.DELETED, true, 120 }
		};
		convertToFields(fields, fieldArray);
		return gridConfig;
	}

	private static BCiGridConfigurationOTO createDefaultCarModelHistoryConfiguration() {

		BCigdGridConfigurationOTO gridConfig = createConfiguration(
				"Car Model history default configuration",
				BCcgTOMetadata.ADMIN_CAR_MODEL_HISTORY_ITEM_OTO.CHANGED_AT,
				BCnSortType.DESC);

		List<BCiGridConfigFieldOTO> fields = new ArrayList<>();
		gridConfig.setFields(fields);

		Object[][] fieldArray = new Object[][] {
				{ BCcgTOMetadata.ADMIN_CAR_MODEL_HISTORY_ITEM_OTO.CAR_MODEL_NAME, true, 150 },
				{ BCcgTOMetadata.ADMIN_CAR_MODEL_HISTORY_ITEM_OTO.CAR_MODEL_DESCRIPTION, true, 170 },
				{ BCcgTOMetadata.ADMIN_CAR_MODEL_HISTORY_ITEM_OTO.CAR_LINE_CODE, true, 120 },
				{ BCcgTOMetadata.ADMIN_CAR_MODEL_HISTORY_ITEM_OTO.CAR_LINE_NAME, true, 150 },
				{ BCcgTOMetadata.ADMIN_CAR_MODEL_HISTORY_ITEM_OTO.COMMERCIAL_CAR_MODEL_CONDITION, true, 150 },
				{ BCcgTOMetadata.ADMIN_CAR_MODEL_HISTORY_ITEM_OTO.COMMERCIAL_CAR_MODEL_VERSION_CONDITION, true, 150 },
				{ BCcgTOMetadata.ADMIN_CAR_MODEL_HISTORY_ITEM_OTO.LOGISTIC_CAR_MODEL_VERSION_CONDITION, true, 150 },
				{ BCcgTOMetadata.ADMIN_CAR_MODEL_HISTORY_ITEM_OTO.CAR_SERIE_CONDITION, true, 150 },
				{ BCcgTOMetadata.ADMIN_CAR_MODEL_HISTORY_ITEM_OTO.CAR_SPECIAL_SERIE_CONDITION, true, 150 },
				{ BCcgTOMetadata.ADMIN_CAR_MODEL_HISTORY_ITEM_OTO.CAR_BODY_CONDITION, true, 100 },
				{ BCcgTOMetadata.ADMIN_CAR_MODEL_HISTORY_ITEM_OTO.CAR_BODY_CONDITION_INCLUDED, true, 150 },
				{ BCcgTOMetadata.ADMIN_CAR_MODEL_HISTORY_ITEM_OTO.CAR_DESIGN_CONDITION, true, 100 },
				{ BCcgTOMetadata.ADMIN_CAR_MODEL_HISTORY_ITEM_OTO.CAR_DESIGN_CONDITION_INCLUDED, true, 150 },
				{ BCcgTOMetadata.ADMIN_CAR_MODEL_HISTORY_ITEM_OTO.CAR_ENGINE_CONDITION, true, 80 },
				{ BCcgTOMetadata.ADMIN_CAR_MODEL_HISTORY_ITEM_OTO.CAR_ENGINE_CONDITION_INCLUDED, true, 150 },
				{ BCcgTOMetadata.ADMIN_CAR_MODEL_HISTORY_ITEM_OTO.CAR_GEAR_BOX_CONDITION, true, 80 },
				{ BCcgTOMetadata.ADMIN_CAR_MODEL_HISTORY_ITEM_OTO.CAR_GEAR_BOX_CONDITION_INCLUDED, true, 150 },
				{ BCcgTOMetadata.ADMIN_CAR_MODEL_HISTORY_ITEM_OTO.COUNTRY_CONDITION, true, 150 },
				{ BCcgTOMetadata.ADMIN_CAR_MODEL_HISTORY_ITEM_OTO.COUNTRY_CONDITION_INCLUDED, true, 150 },
				{ BCcgTOMetadata.ADMIN_CAR_MODEL_HISTORY_ITEM_OTO.CUSTOMER_SEGMENT_CONDITION, true, 150 },
				{ BCcgTOMetadata.ADMIN_CAR_MODEL_HISTORY_ITEM_OTO.CUSTOMER_SEGMENT_CONDITION_INCLUDED, true, 150 },
				{ BCcgTOMetadata.ADMIN_CAR_MODEL_HISTORY_ITEM_OTO.CAR_MODEL_YEAR_CONDITION, true, 100 },
				{ BCcgTOMetadata.ADMIN_CAR_MODEL_HISTORY_ITEM_OTO.CAR_MODEL_YEAR_CONDITION_INCLUDED, true, 150 },
				{ BCcgTOMetadata.ADMIN_CAR_MODEL_HISTORY_ITEM_OTO.CAR_FUEL_TYPE_CONDITION, true, 150 },
				{ BCcgTOMetadata.ADMIN_CAR_MODEL_HISTORY_ITEM_OTO.CAR_FUEL_TYPE_CONDITION_INCLUDED, true, 150 },
				{ BCcgTOMetadata.ADMIN_CAR_MODEL_HISTORY_ITEM_OTO.CAR_UTILIZATION_TYPE_CONDITION, true, 150 },
				{ BCcgTOMetadata.ADMIN_CAR_MODEL_HISTORY_ITEM_OTO.CAR_UTILIZATION_TYPE_CONDITION_INCLUDED, true, 150 },
				{ BCcgTOMetadata.ADMIN_CAR_MODEL_HISTORY_ITEM_OTO.CHANGED_BY_USER_NAME, true, 140 },
				{ BCcgTOMetadata.ADMIN_CAR_MODEL_HISTORY_ITEM_OTO.CHANGED_AT, true, 140 }
		};
		convertToFields(fields, fieldArray);
		return gridConfig;
	}

	private static BCiGridConfigurationOTO createDefaultBenefitGridConfiguration() {

		BCigdGridConfigurationOTO gridConfig = createConfiguration(
				"Benefit Grid default configuration",
				BCcgTOMetadata.ADMIN_BENEFIT_BENEFIT_ITEM_OTO.BENEFIT_NAME,
				BCnSortType.ASC);

		List<BCiGridConfigFieldOTO> fields = new ArrayList<>();
		gridConfig.setFields(fields);

		Object[][] fieldArray = new Object[][] {
				{ BCcgTOMetadata.ADMIN_BENEFIT_BENEFIT_ITEM_OTO.MARKET_NAME, true, 120 },
				{ BCcgTOMetadata.ADMIN_BENEFIT_BENEFIT_ITEM_OTO.BENEFIT_CODE, true, 150 },
				{ BCcgTOMetadata.ADMIN_BENEFIT_BENEFIT_ITEM_OTO.BENEFIT_ID, true, 150 },
				{ BCcgTOMetadata.ADMIN_BENEFIT_BENEFIT_ITEM_OTO.BENEFIT_NAME, true, 150 },
				{ BCcgTOMetadata.ADMIN_BENEFIT_BENEFIT_ITEM_OTO.DEFAULT_DESCRIPTION, true, 500 },
				{ BCcgTOMetadata.ADMIN_BENEFIT_BENEFIT_ITEM_OTO.CREATED_AT, true, 120 },
				{ BCcgTOMetadata.ADMIN_BENEFIT_BENEFIT_ITEM_OTO.CREATED_BY_USER_NAME, true, 180 },
				{ BCcgTOMetadata.ADMIN_BENEFIT_BENEFIT_ITEM_OTO.CHANGED_AT, true, 120 },
				{ BCcgTOMetadata.ADMIN_BENEFIT_BENEFIT_ITEM_OTO.CHANGED_BY_USER_NAME, true, 180 }
		};
		convertToFields(fields, fieldArray);
		return gridConfig;
	}

	private static BCiGridConfigurationOTO createDefaultCustomerOriginConfiguration() {

		BCigdGridConfigurationOTO gridConfig = createConfiguration(
				"Customer origin default configuration",
				BCcgTOMetadata.ADMIN_CUSTOMERORIGIN_CUSTOMER_ORIGIN_ITEM_OTO.ACTIVE,
				BCnSortType.DESC);

		List<BCiGridConfigFieldOTO> fields = new ArrayList<>();
		gridConfig.setFields(fields);

		Object[][] fieldArray = new Object[][] {
				{ BCcgTOMetadata.ADMIN_CUSTOMERORIGIN_CUSTOMER_ORIGIN_ITEM_OTO.MARKET_NAME, true, 120 },
				{ BCcgTOMetadata.ADMIN_CUSTOMERORIGIN_CUSTOMER_ORIGIN_ITEM_OTO.ACTIVE, true, 65 },
				{ BCcgTOMetadata.ADMIN_CUSTOMERORIGIN_CUSTOMER_ORIGIN_ITEM_OTO.CUSTOMER_CARE_TYPE, true, 180 },
				{ BCcgTOMetadata.ADMIN_CUSTOMERORIGIN_CUSTOMER_ORIGIN_ITEM_OTO.CUSTOMER_ORIGIN_CODE, true, 180 },
				{ BCcgTOMetadata.ADMIN_CUSTOMERORIGIN_CUSTOMER_ORIGIN_ITEM_OTO.EXTERNAL_CUSTOMER_ORIGIN_CODE, true, 180 },
				{ BCcgTOMetadata.ADMIN_CUSTOMERORIGIN_CUSTOMER_ORIGIN_ITEM_OTO.CUSTOMER_ORIGIN_NAME, true, 380 }
		};
		convertToFields(fields, fieldArray);
		return gridConfig;
	}

	private static BCiGridConfigurationOTO createDefaultBonusConfiguration() {

		BCigdGridConfigurationOTO gridConfig = createConfiguration(
				"Bonus default configuration",
				BCcgTOMetadata.BONUS_BONUS_ITEM_OTO.BONUS_NAME,
				BCnSortType.ASC);

		List<BCiGridConfigFieldOTO> fields = new ArrayList<>();
		gridConfig.setFields(fields);

		Object[][] fieldArray = new Object[][] {
				{ BCcgTOMetadata.BONUS_BONUS_ITEM_OTO.MARKET_NAME, true, 120 },
				{ BCcgTOMetadata.BONUS_BONUS_ITEM_OTO.MANDANT, true, 140 },
				{ BCcgTOMetadata.BONUS_BONUS_ITEM_OTO.BONUS_CODE, true, 150 },
				{ BCcgTOMetadata.BONUS_BONUS_ITEM_OTO.BONUS_PERIMETER, true, 120 },
				{ BCcgTOMetadata.BONUS_BONUS_ITEM_OTO.BONUS_RECIPIENT_TYPE, true, 120 },
				{ BCcgTOMetadata.BONUS_BONUS_ITEM_OTO.RECIPIENT_CODES, true, 120 },
				{ BCcgTOMetadata.BONUS_BONUS_ITEM_OTO.RECIPIENT_NAMES, true, 120 },
				{ BCcgTOMetadata.BONUS_BONUS_ITEM_OTO.BONUS_NAME, true, 120 },
				{ BCcgTOMetadata.BONUS_BONUS_ITEM_OTO.BONUS_SHORT_NAME, true, 120 },
				{ BCcgTOMetadata.BONUS_BONUS_ITEM_OTO.BONUS_TYPE, true, 120 },
				{ BCcgTOMetadata.BONUS_BONUS_ITEM_OTO.BONUS_CALCULATION_TYPE, true, 120 },
				{ BCcgTOMetadata.BONUS_BONUS_ITEM_OTO.OWNER_USER_NAME, true, 120 },
				{ BCcgTOMetadata.BONUS_BONUS_ITEM_OTO.REFERENCE_DATE_TYPE, true, 120 },
				{ BCcgTOMetadata.BONUS_BONUS_ITEM_OTO.VALID_SINCE, true, 120 },
				{ BCcgTOMetadata.BONUS_BONUS_ITEM_OTO.VALID_UNTIL, true, 120 },
				{ BCcgTOMetadata.BONUS_BONUS_ITEM_OTO.BONUS_STATE, true, 120 },
				{ BCcgTOMetadata.BONUS_BONUS_ITEM_OTO.CAR_COUNT, true, 120 },
				{ BCcgTOMetadata.BONUS_BONUS_ITEM_OTO.TOTAL_AMOUNT, true, 120 },
				{ BCcgTOMetadata.BONUS_BONUS_ITEM_OTO.CREATED_AT, true, 120 },
				{ BCcgTOMetadata.BONUS_BONUS_ITEM_OTO.CREATED_BY_USER_NAME, true, 120 },
				{ BCcgTOMetadata.BONUS_BONUS_ITEM_OTO.CHANGED_AT, true, 120 },
				{ BCcgTOMetadata.BONUS_BONUS_ITEM_OTO.CHANGED_BY_USER_NAME, true, 120 }
		};
		convertToFields(fields, fieldArray);
		return gridConfig;
	}

	private static BCiGridConfigurationOTO createDefaultBonusPaymentConfiguration() {

		BCigdGridConfigurationOTO gridConfig = createConfiguration(
				"Bonus Payment default configuration",
				BCcgTOMetadata.BONUS_BONUS_PAYMENT_ITEM_OTO.BONUS_NAME,
				BCnSortType.ASC);

		List<BCiGridConfigFieldOTO> fields = new ArrayList<>();
		gridConfig.setFields(fields);

		Object[][] fieldArray = new Object[][] {
				{ BCcgTOMetadata.BONUS_BONUS_PAYMENT_ITEM_OTO.MARKET_NAME, true, 120 },
				{ BCcgTOMetadata.BONUS_BONUS_PAYMENT_ITEM_OTO.MANDANT, true, 140 },
				{ BCcgTOMetadata.BONUS_BONUS_PAYMENT_ITEM_OTO.BONUS_RECIPIENT_TYPE, true, 120 },
				{ BCcgTOMetadata.BONUS_BONUS_PAYMENT_ITEM_OTO.RECIPIENT_CODE, true, 120 },
				{ BCcgTOMetadata.BONUS_BONUS_PAYMENT_ITEM_OTO.RECIPIENT_NAME, true, 120 },
				{ BCcgTOMetadata.BONUS_BONUS_PAYMENT_ITEM_OTO.PROTOCOL_CODE, true, 120 },
				{ BCcgTOMetadata.BONUS_BONUS_PAYMENT_ITEM_OTO.PROTOCOL_TYPE_NAME, true, 120 },
				{ BCcgTOMetadata.BONUS_BONUS_PAYMENT_ITEM_OTO.PROTOCOL_LEVEL, true, 120 },
				{ BCcgTOMetadata.BONUS_BONUS_PAYMENT_ITEM_OTO.PROMO_CODE, true, 120 },
				{ BCcgTOMetadata.BONUS_BONUS_PAYMENT_ITEM_OTO.CAR_MODEL_CODE, true, 120 },
				{ BCcgTOMetadata.BONUS_BONUS_PAYMENT_ITEM_OTO.CAR_MODEL_NAME, true, 120 },
				{ BCcgTOMetadata.BONUS_BONUS_PAYMENT_ITEM_OTO.VIN, true, 120 },
				{ BCcgTOMetadata.BONUS_BONUS_PAYMENT_ITEM_OTO.ORDER_NUMBER, true, 120 },
				{ BCcgTOMetadata.BONUS_BONUS_PAYMENT_ITEM_OTO.DEALER_NUMBER, true, 120 },
				{ BCcgTOMetadata.BONUS_BONUS_PAYMENT_ITEM_OTO.DISCOUNT, true, 120 },
				{ BCcgTOMetadata.BONUS_BONUS_PAYMENT_ITEM_OTO.BONUS_CODE, true, 120 },
				{ BCcgTOMetadata.BONUS_BONUS_PAYMENT_ITEM_OTO.BONUS_NAME, true, 120 },
				{ BCcgTOMetadata.BONUS_BONUS_PAYMENT_ITEM_OTO.BONUS_TYPE, true, 120 },
				{ BCcgTOMetadata.BONUS_BONUS_PAYMENT_ITEM_OTO.REFERENCE_DATE_TYPE, true, 120 },
				{ BCcgTOMetadata.BONUS_BONUS_PAYMENT_ITEM_OTO.BONUS_VALID_SINCE, true, 120 },
				{ BCcgTOMetadata.BONUS_BONUS_PAYMENT_ITEM_OTO.BONUS_VALID_UNTIL, true, 120 },
				{ BCcgTOMetadata.BONUS_BONUS_PAYMENT_ITEM_OTO.BONUS_LEVEL, true, 120 },
				{ BCcgTOMetadata.BONUS_BONUS_PAYMENT_ITEM_OTO.BONUS_PAYMENT_TYPE, true, 120 },
				{ BCcgTOMetadata.BONUS_BONUS_PAYMENT_ITEM_OTO.BONUS_CALCULATION_TYPE, true, 120 },
				{ BCcgTOMetadata.BONUS_BONUS_PAYMENT_ITEM_OTO.CAR_COUNT, true, 120 },
				{ BCcgTOMetadata.BONUS_BONUS_PAYMENT_ITEM_OTO.BONUS_CALCULATION_BASE_AMOUNT, true, 120 },
				{ BCcgTOMetadata.BONUS_BONUS_PAYMENT_ITEM_OTO.BONUS_CALCULATION_BASE_PERCENTAGE, true, 120 },
				{ BCcgTOMetadata.BONUS_BONUS_PAYMENT_ITEM_OTO.BONUS_AMOUNT, true, 120 },
				{ BCcgTOMetadata.BONUS_BONUS_PAYMENT_ITEM_OTO.BONUS_PAYMENT_SCHEDULE_TYPE, true, 120 },
				{ BCcgTOMetadata.BONUS_BONUS_PAYMENT_ITEM_OTO.ORDER_DATE, true, 120 },
				{ BCcgTOMetadata.BONUS_BONUS_PAYMENT_ITEM_OTO.DELIVERY_DATE, true, 120 },
				{ BCcgTOMetadata.BONUS_BONUS_PAYMENT_ITEM_OTO.REGISTRATION_DATE, true, 120 },
				{ BCcgTOMetadata.BONUS_BONUS_PAYMENT_ITEM_OTO.SALES_TYPE, true, 120 },
				{ BCcgTOMetadata.BONUS_BONUS_PAYMENT_ITEM_OTO.IS_SALE_CANCELLED, true, 120 },
				{ BCcgTOMetadata.BONUS_BONUS_PAYMENT_ITEM_OTO.SALE_CANCELLATION_DATE, true, 120 },
				{ BCcgTOMetadata.BONUS_BONUS_PAYMENT_ITEM_OTO.IS_BONUS_PAID, true, 120 },
				{ BCcgTOMetadata.BONUS_BONUS_PAYMENT_ITEM_OTO.IS_EXPORTED, true, 120 },
				{ BCcgTOMetadata.BONUS_BONUS_PAYMENT_ITEM_OTO.EXPORTED_AT, true, 120 },
				{ BCcgTOMetadata.BONUS_BONUS_PAYMENT_ITEM_OTO.EXPORTED_BY_USER_NAME, true, 120 }

		};
		convertToFields(fields, fieldArray);
		return gridConfig;
	}

	private static BCiGridConfigurationOTO createDefaultBonusPaymentExportSelectionConfiguration() {

		BCigdGridConfigurationOTO gridConfig = createConfiguration(
				"Bonus Payment Export Selection default configuration",
				BCcgTOMetadata.BONUS_BONUS_PAYMENT_EXPORT_SELECTION_ITEM_OTO.BONUS_NAME,
				BCnSortType.ASC);

		List<BCiGridConfigFieldOTO> fields = new ArrayList<>();
		gridConfig.setFields(fields);

		Object[][] fieldArray = new Object[][] {
				{ BCcgTOMetadata.BONUS_BONUS_PAYMENT_EXPORT_SELECTION_ITEM_OTO.MANDANT, true, 140 },
				{ BCcgTOMetadata.BONUS_BONUS_PAYMENT_EXPORT_SELECTION_ITEM_OTO.BONUS_RECIPIENT_TYPE, true, 120 },
				{ BCcgTOMetadata.BONUS_BONUS_PAYMENT_EXPORT_SELECTION_ITEM_OTO.RECIPIENT_CODE, true, 120 },
				{ BCcgTOMetadata.BONUS_BONUS_PAYMENT_EXPORT_SELECTION_ITEM_OTO.RECIPIENT_NAME, true, 120 },
				{ BCcgTOMetadata.BONUS_BONUS_PAYMENT_EXPORT_SELECTION_ITEM_OTO.PROTOCOL_CODE, true, 120 },
				{ BCcgTOMetadata.BONUS_BONUS_PAYMENT_EXPORT_SELECTION_ITEM_OTO.PROTOCOL_TYPE_NAME, true, 120 },
				{ BCcgTOMetadata.BONUS_BONUS_PAYMENT_EXPORT_SELECTION_ITEM_OTO.PROTOCOL_LEVEL, true, 120 },
				{ BCcgTOMetadata.BONUS_BONUS_PAYMENT_EXPORT_SELECTION_ITEM_OTO.PROMO_CODE, true, 120 },
				{ BCcgTOMetadata.BONUS_BONUS_PAYMENT_EXPORT_SELECTION_ITEM_OTO.CAR_MODEL_CODE, true, 120 },
				{ BCcgTOMetadata.BONUS_BONUS_PAYMENT_EXPORT_SELECTION_ITEM_OTO.CAR_MODEL_NAME, true, 120 },
				{ BCcgTOMetadata.BONUS_BONUS_PAYMENT_EXPORT_SELECTION_ITEM_OTO.VIN, true, 120 },
				{ BCcgTOMetadata.BONUS_BONUS_PAYMENT_EXPORT_SELECTION_ITEM_OTO.ORDER_NUMBER, true, 120 },
				{ BCcgTOMetadata.BONUS_BONUS_PAYMENT_EXPORT_SELECTION_ITEM_OTO.BONUS_CODE, true, 120 },
				{ BCcgTOMetadata.BONUS_BONUS_PAYMENT_EXPORT_SELECTION_ITEM_OTO.BONUS_NAME, true, 120 },
				{ BCcgTOMetadata.BONUS_BONUS_PAYMENT_EXPORT_SELECTION_ITEM_OTO.BONUS_TYPE, true, 120 },
				{ BCcgTOMetadata.BONUS_BONUS_PAYMENT_EXPORT_SELECTION_ITEM_OTO.BONUS_LEVEL, true, 120 },
				{ BCcgTOMetadata.BONUS_BONUS_PAYMENT_EXPORT_SELECTION_ITEM_OTO.BONUS_PAYMENT_TYPE, true, 120 },
				{ BCcgTOMetadata.BONUS_BONUS_PAYMENT_EXPORT_SELECTION_ITEM_OTO.BONUS_CALCULATION_TYPE, true, 120 },
				{ BCcgTOMetadata.BONUS_BONUS_PAYMENT_EXPORT_SELECTION_ITEM_OTO.CAR_COUNT, true, 120 },
				{ BCcgTOMetadata.BONUS_BONUS_PAYMENT_EXPORT_SELECTION_ITEM_OTO.BONUS_CALCULATION_BASE_AMOUNT, true, 120 },
				{ BCcgTOMetadata.BONUS_BONUS_PAYMENT_EXPORT_SELECTION_ITEM_OTO.BONUS_CALCULATION_BASE_PERCENTAGE, true, 120 },
				{ BCcgTOMetadata.BONUS_BONUS_PAYMENT_EXPORT_SELECTION_ITEM_OTO.IS_BONUS_PAID, true, 120 },
				{ BCcgTOMetadata.BONUS_BONUS_PAYMENT_EXPORT_SELECTION_ITEM_OTO.BONUS_PAYMENT_SCHEDULE_TYPE, true, 120 },
				{ BCcgTOMetadata.BONUS_BONUS_PAYMENT_EXPORT_SELECTION_ITEM_OTO.SALES_TYPE, true, 120 },
		};
		convertToFields(fields, fieldArray);
		return gridConfig;
	}

	private static BCiGridConfigurationOTO createDefaultProtocolAuthorizationConfiguration() {

		BCigdGridConfigurationOTO gridConfig = createConfiguration(
				"Protocol Authorization default configuration",
				BCcgTOMetadata.PROTOCOL_AUTHORIZATION_PROTOCOL_AUTHORIZATION_CAR_MODEL_ITEM_OTO.CAR_MODEL_CODE,
				BCnSortType.ASC);

		List<BCiGridConfigFieldOTO> fields = new ArrayList<>();
		gridConfig.setFields(fields);

		Object[][] fieldArray = new Object[][] {
				{ BCcgTOMetadata.PROTOCOL_AUTHORIZATION_PROTOCOL_AUTHORIZATION_CAR_MODEL_ITEM_OTO.CAR_MODEL_CODE, true, 130 },
				{ BCcgTOMetadata.PROTOCOL_AUTHORIZATION_PROTOCOL_AUTHORIZATION_CAR_MODEL_ITEM_OTO.CAR_MODEL_NAME, true, 130 },
				{ BCcgTOMetadata.PROTOCOL_AUTHORIZATION_PROTOCOL_AUTHORIZATION_CAR_MODEL_ITEM_OTO.CAR_LINE_CODE, true, 130 },
				{ BCcgTOMetadata.PROTOCOL_AUTHORIZATION_PROTOCOL_AUTHORIZATION_CAR_MODEL_ITEM_OTO.CAR_LINE_NAME, true, 180 },
				{ BCcgTOMetadata.PROTOCOL_AUTHORIZATION_PROTOCOL_AUTHORIZATION_CAR_MODEL_ITEM_OTO.CAR_UTILIZATION, true, 100 }
		};
		convertToFields(fields, fieldArray);
		return gridConfig;
	}

	private static BCiGridConfigurationOTO createDefaultProtocolAuthorizationInconsistencyConfiguration() {

		BCigdGridConfigurationOTO gridConfig = createConfiguration(
				"Protocol Authorization default configuration",
				BCcgTOMetadata.PROTOCOL_AUTHORIZATION_PROTOCOL_AUTHORIZATION_INCONSISTENCY_ITEM_OTO.PROTOCOL_AUTHORIZATION_LEVEL,
				BCnSortType.ASC);

		List<BCiGridConfigFieldOTO> fields = new ArrayList<>();
		gridConfig.setFields(fields);

		Object[][] fieldArray = new Object[][] {
				{ BCcgTOMetadata.PROTOCOL_AUTHORIZATION_PROTOCOL_AUTHORIZATION_INCONSISTENCY_ITEM_OTO.PROTOCOL_AUTHORIZATION_LEVEL, true, 140 },
				{ BCcgTOMetadata.PROTOCOL_AUTHORIZATION_PROTOCOL_AUTHORIZATION_INCONSISTENCY_ITEM_OTO.MARKET_NAME, true, 120 },
				{ BCcgTOMetadata.PROTOCOL_AUTHORIZATION_PROTOCOL_AUTHORIZATION_INCONSISTENCY_ITEM_OTO.MANDANT, true, 140 },
				{ BCcgTOMetadata.PROTOCOL_AUTHORIZATION_PROTOCOL_AUTHORIZATION_INCONSISTENCY_ITEM_OTO.CAR_MODEL_CODE, true, 160 },
				{ BCcgTOMetadata.PROTOCOL_AUTHORIZATION_PROTOCOL_AUTHORIZATION_INCONSISTENCY_ITEM_OTO.CAR_MODEL_NAME, true, 200 },
				{ BCcgTOMetadata.PROTOCOL_AUTHORIZATION_PROTOCOL_AUTHORIZATION_INCONSISTENCY_ITEM_OTO.PROMO_CODE, true, 120 },
				{
						BCcgTOMetadata.PROTOCOL_AUTHORIZATION_PROTOCOL_AUTHORIZATION_INCONSISTENCY_ITEM_OTO.DISCOUNT_BY_PROTOCOL_BASE_CONDITION, true,
						140
				},
				{ BCcgTOMetadata.PROTOCOL_AUTHORIZATION_PROTOCOL_AUTHORIZATION_INCONSISTENCY_ITEM_OTO.PROTOCOL_BASE_CONDITION_NAME, true, 240 },
				{
						BCcgTOMetadata.PROTOCOL_AUTHORIZATION_PROTOCOL_AUTHORIZATION_INCONSISTENCY_ITEM_OTO.DISCOUNT_BY_PROTOCOL_AUTHORIZATION, true,
						140
				}
		};
		convertToFields(fields, fieldArray);
		return gridConfig;
	}

	private static BCiGridConfigurationOTO createDefaultProtocolAuthorizationRestrictionHistoryConfiguration() {

		BCigdGridConfigurationOTO gridConfig = createConfiguration(
				"Protocol Authorization Discount History default configuration",
				BCcgTOMetadata.PROTOCOL_AUTHORIZATION_PROTOCOL_AUTHORIZATION_RESTRICTION_HISTORY_ITEM_OTO.RESTRICTION_VALUE_TYPE,
				BCnSortType.ASC);

		List<BCiGridConfigFieldOTO> fields = new ArrayList<>();
		gridConfig.setFields(fields);

		Object[][] fieldArray = new Object[][] {
				{ BCcgTOMetadata.PROTOCOL_AUTHORIZATION_PROTOCOL_AUTHORIZATION_RESTRICTION_HISTORY_ITEM_OTO.RESTRICTION_VALUE_TYPE, true, 120 },
				{ BCcgTOMetadata.PROTOCOL_AUTHORIZATION_PROTOCOL_AUTHORIZATION_RESTRICTION_HISTORY_ITEM_OTO.RESTRICTION_VALUE, true, 120 },
				{ BCcgTOMetadata.PROTOCOL_AUTHORIZATION_PROTOCOL_AUTHORIZATION_RESTRICTION_HISTORY_ITEM_OTO.CHANGED_AT, true, 120 },
				{ BCcgTOMetadata.PROTOCOL_AUTHORIZATION_PROTOCOL_AUTHORIZATION_RESTRICTION_HISTORY_ITEM_OTO.CHANGED_BY_USER_NAME, true, 120 }
		};
		convertToFields(fields, fieldArray);
		return gridConfig;
	}

	private static BCiGridConfigurationOTO createDefaultProtocolCarModelVersionAssignment() {

		BCigdGridConfigurationOTO gridConfig = createConfiguration(
				"Protocol Car Model Version Assignment default configuration",
				BCcgTOMetadata.PROTOCOL_CARMODEL_CAR_MODEL_VERSION_ASSIGNMENT_FLAT_ITEM_OTO.CAR_MODEL_VERSION_CODE,
				BCnSortType.ASC);

		List<BCiGridConfigFieldOTO> fields = new ArrayList<>();
		gridConfig.setFields(fields);

		Object[][] fieldArray = new Object[][] {
				{ BCcgTOMetadata.PROTOCOL_CARMODEL_CAR_MODEL_VERSION_ASSIGNMENT_FLAT_ITEM_OTO.IS_SELECTED, true, 90 },
				{ BCcgTOMetadata.PROTOCOL_CARMODEL_CAR_MODEL_VERSION_ASSIGNMENT_FLAT_ITEM_OTO.CAR_COUNT, true, 80 },
				{ BCcgTOMetadata.PROTOCOL_CARMODEL_CAR_MODEL_VERSION_ASSIGNMENT_FLAT_ITEM_OTO.CAR_MODEL_VERSION_CODE, true, 160 },
				{ BCcgTOMetadata.PROTOCOL_CARMODEL_CAR_MODEL_VERSION_ASSIGNMENT_FLAT_ITEM_OTO.CAR_MODEL_VERSION_NAME, true, 200 },
				{ BCcgTOMetadata.PROTOCOL_CARMODEL_CAR_MODEL_VERSION_ASSIGNMENT_FLAT_ITEM_OTO.STATE, true, 160 },
				{ BCcgTOMetadata.PROTOCOL_CARMODEL_CAR_MODEL_VERSION_ASSIGNMENT_FLAT_ITEM_OTO.COMMERCIAL_CAR_MODEL_CODE, true, 100 },
				{ BCcgTOMetadata.PROTOCOL_CARMODEL_CAR_MODEL_VERSION_ASSIGNMENT_FLAT_ITEM_OTO.COMMERCIAL_CAR_MODEL_VERSION_CODE, true, 100 },
				{ BCcgTOMetadata.PROTOCOL_CARMODEL_CAR_MODEL_VERSION_ASSIGNMENT_FLAT_ITEM_OTO.LOGISTIC_CAR_MODEL_VERSION_CODE, true, 100 },
				{ BCcgTOMetadata.PROTOCOL_CARMODEL_CAR_MODEL_VERSION_ASSIGNMENT_FLAT_ITEM_OTO.CAR_MODEL_SERIE_CODE, true, 100 },
				{ BCcgTOMetadata.PROTOCOL_CARMODEL_CAR_MODEL_VERSION_ASSIGNMENT_FLAT_ITEM_OTO.CAR_MODEL_SPECIAL_SERIE_CODE, true, 100 },
				{ BCcgTOMetadata.PROTOCOL_CARMODEL_CAR_MODEL_VERSION_ASSIGNMENT_FLAT_ITEM_OTO.CAR_BODY_CODE, true, 80 },
				{ BCcgTOMetadata.PROTOCOL_CARMODEL_CAR_MODEL_VERSION_ASSIGNMENT_FLAT_ITEM_OTO.CAR_DESIGN_CODE, true, 80 },
				{ BCcgTOMetadata.PROTOCOL_CARMODEL_CAR_MODEL_VERSION_ASSIGNMENT_FLAT_ITEM_OTO.CAR_ENGINE_CODE, true, 80 },
				{ BCcgTOMetadata.PROTOCOL_CARMODEL_CAR_MODEL_VERSION_ASSIGNMENT_FLAT_ITEM_OTO.CAR_GEAR_BOX_CODE, true, 80 },
				{ BCcgTOMetadata.PROTOCOL_CARMODEL_CAR_MODEL_VERSION_ASSIGNMENT_FLAT_ITEM_OTO.COUNTRY_CODE, true, 100 },
				{ BCcgTOMetadata.PROTOCOL_CARMODEL_CAR_MODEL_VERSION_ASSIGNMENT_FLAT_ITEM_OTO.CUSTOMER_SEGMENT_CODE, true, 100 },
				{ BCcgTOMetadata.PROTOCOL_CARMODEL_CAR_MODEL_VERSION_ASSIGNMENT_FLAT_ITEM_OTO.CAR_MODEL_YEAR_CODE, true, 100 },
				{ BCcgTOMetadata.PROTOCOL_CARMODEL_CAR_MODEL_VERSION_ASSIGNMENT_FLAT_ITEM_OTO.CAR_MODEL_YEAR_VERSION_CODE, true, 100 },
				{ BCcgTOMetadata.PROTOCOL_CARMODEL_CAR_MODEL_VERSION_ASSIGNMENT_FLAT_ITEM_OTO.CAR_UTILIZATION_CODE, true, 100 },
				{ BCcgTOMetadata.PROTOCOL_CARMODEL_CAR_MODEL_VERSION_ASSIGNMENT_FLAT_ITEM_OTO.CAR_FUEL_TYPE_CODE, true, 100 },
				{ BCcgTOMetadata.PROTOCOL_CARMODEL_CAR_MODEL_VERSION_ASSIGNMENT_FLAT_ITEM_OTO.CAR_TAX_CODE, true, 100 },
				{ BCcgTOMetadata.PROTOCOL_CARMODEL_CAR_MODEL_VERSION_ASSIGNMENT_FLAT_ITEM_OTO.PROFITABILITY_STUDY_OPTION_COUNT, true, 100 },
				{ BCcgTOMetadata.PROTOCOL_CARMODEL_CAR_MODEL_VERSION_ASSIGNMENT_FLAT_ITEM_OTO.PROFITABILITY_STUDY_OPTION_CODES, true, 100 }
		};
		convertToFields(fields, fieldArray);
		return gridConfig;
	}

	private static BCiGridConfigurationOTO createDefaultCarModelVersionGridConfiguration() {

		BCigdGridConfigurationOTO gridConfig = createConfiguration(
				"Protocol Car Model Version Assignment default configuration",
				BCcgTOMetadata.ADMIN_CAR_MODEL_VERSION_ITEM_OTO.CAR_MODEL_VERSION_CODE,
				BCnSortType.ASC);

		List<BCiGridConfigFieldOTO> fields = new ArrayList<>();
		gridConfig.setFields(fields);

		Object[][] fieldArray = new Object[][] {
				{ BCcgTOMetadata.ADMIN_CAR_MODEL_VERSION_ITEM_OTO.DEFAULT_VERSION, true, 110 },
				{ BCcgTOMetadata.ADMIN_CAR_MODEL_VERSION_ITEM_OTO.CAR_MODEL_VERSION_CODE, true, 160 },
				{ BCcgTOMetadata.ADMIN_CAR_MODEL_VERSION_ITEM_OTO.CAR_MODEL_VERSION_NAME, true, 200 },
				{ BCcgTOMetadata.ADMIN_CAR_MODEL_VERSION_ITEM_OTO.STATE, true, 160 },
				{ BCcgTOMetadata.ADMIN_CAR_MODEL_VERSION_ITEM_OTO.COMMERCIAL_CAR_MODEL_CODE, true, 100 },
				{ BCcgTOMetadata.ADMIN_CAR_MODEL_VERSION_ITEM_OTO.COMMERCIAL_CAR_MODEL_VERSION_CODE, true, 100 },
				{ BCcgTOMetadata.ADMIN_CAR_MODEL_VERSION_ITEM_OTO.LOGISTIC_CAR_MODEL_VERSION_CODE, true, 100 },
				{ BCcgTOMetadata.ADMIN_CAR_MODEL_VERSION_ITEM_OTO.CAR_MODEL_SERIE_CODE, true, 100 },
				{ BCcgTOMetadata.ADMIN_CAR_MODEL_VERSION_ITEM_OTO.CAR_MODEL_SPECIAL_SERIE_CODE, true, 100 },
				{ BCcgTOMetadata.ADMIN_CAR_MODEL_VERSION_ITEM_OTO.CAR_BODY_CODE, true, 80 },
				{ BCcgTOMetadata.ADMIN_CAR_MODEL_VERSION_ITEM_OTO.CAR_DESIGN_CODE, true, 80 },
				{ BCcgTOMetadata.ADMIN_CAR_MODEL_VERSION_ITEM_OTO.CAR_ENGINE_CODE, true, 80 },
				{ BCcgTOMetadata.ADMIN_CAR_MODEL_VERSION_ITEM_OTO.CAR_GEAR_BOX_CODE, true, 80 },
				{ BCcgTOMetadata.ADMIN_CAR_MODEL_VERSION_ITEM_OTO.COUNTRY_CODE, true, 100 },
				{ BCcgTOMetadata.ADMIN_CAR_MODEL_VERSION_ITEM_OTO.CUSTOMER_SEGMENT_CODE, true, 100 },
				{ BCcgTOMetadata.ADMIN_CAR_MODEL_VERSION_ITEM_OTO.CAR_MODEL_YEAR_CODE, true, 100 },
				{ BCcgTOMetadata.ADMIN_CAR_MODEL_VERSION_ITEM_OTO.CAR_MODEL_YEAR_VERSION_CODE, true, 100 },
				{ BCcgTOMetadata.ADMIN_CAR_MODEL_VERSION_ITEM_OTO.CAR_UTILIZATION_CODE, true, 100 },
				{ BCcgTOMetadata.ADMIN_CAR_MODEL_VERSION_ITEM_OTO.CAR_FUEL_TYPE_CODE, true, 100 },
				{ BCcgTOMetadata.ADMIN_CAR_MODEL_VERSION_ITEM_OTO.CAR_TAX_CODE, true, 100 }
		};
		convertToFields(fields, fieldArray);
		return gridConfig;
	}

	private static BCiGridConfigurationOTO createDefaultFinancialApprovalGridConfiguration() {

		BCigdGridConfigurationOTO gridConfig = createConfiguration(
				"Financial Approval default configuration",
				BCcgTOMetadata.FINANCE_APPROVAL_FINANCIAL_APPROVAL_ITEM_OTO.CUSTOMER_LEGAL_NAME,
				BCnSortType.ASC);

		List<BCiGridConfigFieldOTO> fields = new ArrayList<>();
		gridConfig.setFields(fields);

		Object[][] fieldArray = new Object[][] {
				{ BCcgTOMetadata.FINANCE_APPROVAL_FINANCIAL_APPROVAL_ITEM_OTO.CUSTOMER_NATIONAL_IDENT, true, 110 },
				{ BCcgTOMetadata.FINANCE_APPROVAL_FINANCIAL_APPROVAL_ITEM_OTO.CUSTOMER_LEGAL_NAME, true, 180 },
				{ BCcgTOMetadata.FINANCE_APPROVAL_FINANCIAL_APPROVAL_ITEM_OTO.FINANCIAL_APPROVAL_TYPE_NAME, true, 130 },
				{ BCcgTOMetadata.FINANCE_APPROVAL_FINANCIAL_APPROVAL_ITEM_OTO.FINANCIAL_APPROVAL_CODE, true, 140 },
				{ BCcgTOMetadata.FINANCE_APPROVAL_FINANCIAL_APPROVAL_ITEM_OTO.PROTOCOL_CODE, true, 140 },
				{ BCcgTOMetadata.FINANCE_APPROVAL_FINANCIAL_APPROVAL_ITEM_OTO.PROTOCOL_REQUEST_CODE, true, 140 },
				{ BCcgTOMetadata.FINANCE_APPROVAL_FINANCIAL_APPROVAL_ITEM_OTO.CREATED_AT, true, 140 },
				{ BCcgTOMetadata.FINANCE_APPROVAL_FINANCIAL_APPROVAL_ITEM_OTO.PROFITABILITY_STUDY_CODE, true, 160 },
				{ BCcgTOMetadata.FINANCE_APPROVAL_FINANCIAL_APPROVAL_ITEM_OTO.PROFITABILITY_STUDY_CREATED_AT, true, 110 },
				{ BCcgTOMetadata.FINANCE_APPROVAL_FINANCIAL_APPROVAL_ITEM_OTO.FINANCIAL_APPROVAL_STATE, true, 140 },
				{ BCcgTOMetadata.FINANCE_APPROVAL_FINANCIAL_APPROVAL_ITEM_OTO.CANCELLATION_REASON, true, 180 },
				{ BCcgTOMetadata.FINANCE_APPROVAL_FINANCIAL_APPROVAL_ITEM_OTO.MARKET_NAME, true, 110 },
				{ BCcgTOMetadata.FINANCE_APPROVAL_FINANCIAL_APPROVAL_ITEM_OTO.MANDANT, true, 140 },
				{ BCcgTOMetadata.FINANCE_APPROVAL_FINANCIAL_APPROVAL_ITEM_OTO.ORIGIN_TYPE, true, 70 },
				{ BCcgTOMetadata.FINANCE_APPROVAL_FINANCIAL_APPROVAL_ITEM_OTO.RESPONSIBLE_USER_NAME, true, 160 },
				{ BCcgTOMetadata.FINANCE_APPROVAL_FINANCIAL_APPROVAL_ITEM_OTO.PENDING_FINANCIAL_APPROVAL_AUTHORIZATION_GROUP_NAMES, true, 240 },
				{ BCcgTOMetadata.FINANCE_APPROVAL_FINANCIAL_APPROVAL_ITEM_OTO.SALES_TYPE, true, 110 },
				{ BCcgTOMetadata.FINANCE_APPROVAL_FINANCIAL_APPROVAL_ITEM_OTO.DEAL_TYPE_NAME, true, 110 },
				{ BCcgTOMetadata.FINANCE_APPROVAL_FINANCIAL_APPROVAL_ITEM_OTO.BUYBACK_TYPE, true, 110 },
				{ BCcgTOMetadata.FINANCE_APPROVAL_FINANCIAL_APPROVAL_ITEM_OTO.FINANCING_TYPE, true, 130 },
				{ BCcgTOMetadata.FINANCE_APPROVAL_FINANCIAL_APPROVAL_ITEM_OTO.CUSTOMER_CATEGORY_NAME, true, 160 },
				{ BCcgTOMetadata.FINANCE_APPROVAL_FINANCIAL_APPROVAL_ITEM_OTO.CONFIDENTIAL, true, 120 },
				{ BCcgTOMetadata.FINANCE_APPROVAL_FINANCIAL_APPROVAL_ITEM_OTO.INTERNATIONAL, true, 160 },
				{ BCcgTOMetadata.FINANCE_APPROVAL_FINANCIAL_APPROVAL_ITEM_OTO.REFERENCE_PROPERTY, true, 160 },
				{ BCcgTOMetadata.FINANCE_APPROVAL_FINANCIAL_APPROVAL_ITEM_OTO.OPPORTUNITY_ID_PROPERTY, true, 160 },
				{ BCcgTOMetadata.FINANCE_APPROVAL_FINANCIAL_APPROVAL_ITEM_OTO.CUSTOMER_NAME_PROPERTY, true, 180 },
				{ BCcgTOMetadata.FINANCE_APPROVAL_FINANCIAL_APPROVAL_ITEM_OTO.CHANGED_AT, true, 100 },
				{ BCcgTOMetadata.FINANCE_APPROVAL_FINANCIAL_APPROVAL_ITEM_OTO.CHANGED_BY_USER_NAME, true, 160 },
				{ BCcgTOMetadata.FINANCE_APPROVAL_FINANCIAL_APPROVAL_ITEM_OTO.CREATED_AT, true, 100 },
				{ BCcgTOMetadata.FINANCE_APPROVAL_FINANCIAL_APPROVAL_ITEM_OTO.CREATED_BY_USER_NAME, true, 160 }
		};
		convertToFields(fields, fieldArray);
		return gridConfig;
	}

	private static BCiGridConfigurationOTO createDefaultFinancialApprovalRequestGridConfiguration() {

		BCigdGridConfigurationOTO gridConfig = createConfiguration(
				"Financial Approval Request default configuration",
				BCcgTOMetadata.FINANCE_APPROVAL_REQUEST_FINANCIAL_APPROVAL_REQUEST_ITEM_OTO.SUBJECT,
				BCnSortType.ASC);

		List<BCiGridConfigFieldOTO> fields = new ArrayList<>();
		gridConfig.setFields(fields);

		Object[][] fieldArray = new Object[][] {
				{ BCcgTOMetadata.FINANCE_APPROVAL_REQUEST_FINANCIAL_APPROVAL_REQUEST_ITEM_OTO.SUBJECT, true, 250 },
				{ BCcgTOMetadata.FINANCE_APPROVAL_REQUEST_FINANCIAL_APPROVAL_REQUEST_ITEM_OTO.REQUEST_TYPE_NAME, true, 180 },
				{ BCcgTOMetadata.FINANCE_APPROVAL_REQUEST_FINANCIAL_APPROVAL_REQUEST_ITEM_OTO.CREATED_BY_USER_NAME, true, 150 },
				{ BCcgTOMetadata.FINANCE_APPROVAL_REQUEST_FINANCIAL_APPROVAL_REQUEST_ITEM_OTO.CREATED_AT, true, 110 },
				{ BCcgTOMetadata.FINANCE_APPROVAL_REQUEST_FINANCIAL_APPROVAL_REQUEST_ITEM_OTO.CHANGED_AT, true, 110 },
				{ BCcgTOMetadata.FINANCE_APPROVAL_REQUEST_FINANCIAL_APPROVAL_REQUEST_ITEM_OTO.CHANGED_BY_USER_NAME, true, 150 },
				{ BCcgTOMetadata.FINANCE_APPROVAL_REQUEST_FINANCIAL_APPROVAL_REQUEST_ITEM_OTO.FINANCIAL_APPROVAL_AUTHORIZATION_GROUPS, true, 250 }
		};
		convertToFields(fields, fieldArray);
		return gridConfig;
	}

	private static BCiGridConfigurationOTO createDefaultFinancialApprovalAuthorizationGridConfiguration() {

		BCigdGridConfigurationOTO gridConfig = createConfiguration(
				"Financial Approval Authorization default configuration",
				BCcgTOMetadata.FINANCE_APPROVAL_AUTHORIZATION_FINANCIAL_APPROVAL_AUTHORIZATION_FLAT_ITEM_OTO.RANKING,
				BCnSortType.ASC);

		List<BCiGridConfigFieldOTO> fields = new ArrayList<>();
		gridConfig.setFields(fields);

		Object[][] fieldArray = new Object[][] {
				{ BCcgTOMetadata.FINANCE_APPROVAL_AUTHORIZATION_FINANCIAL_APPROVAL_AUTHORIZATION_FLAT_ITEM_OTO.RANKING, true, 180 },
				{
						BCcgTOMetadata.FINANCE_APPROVAL_AUTHORIZATION_FINANCIAL_APPROVAL_AUTHORIZATION_FLAT_ITEM_OTO.AUTHORIZATION_GROUP_NAME, true, 180
				},
				{ BCcgTOMetadata.FINANCE_APPROVAL_AUTHORIZATION_FINANCIAL_APPROVAL_AUTHORIZATION_FLAT_ITEM_OTO.AUTHORIZATION_LEVEL, true, 150 },
				{ BCcgTOMetadata.FINANCE_APPROVAL_AUTHORIZATION_FINANCIAL_APPROVAL_AUTHORIZATION_FLAT_ITEM_OTO.AUTHORIZATION_TYPE, true, 130 },
				{ BCcgTOMetadata.FINANCE_APPROVAL_AUTHORIZATION_FINANCIAL_APPROVAL_AUTHORIZATION_FLAT_ITEM_OTO.AUTHORIZATION_STATE, true, 140 },
				{ BCcgTOMetadata.FINANCE_APPROVAL_AUTHORIZATION_FINANCIAL_APPROVAL_AUTHORIZATION_FLAT_ITEM_OTO.CHANGED_BY_USER_NAME, true, 110 },
				{ BCcgTOMetadata.FINANCE_APPROVAL_AUTHORIZATION_FINANCIAL_APPROVAL_AUTHORIZATION_FLAT_ITEM_OTO.CHANGED_AT, true, 110 },
				{ BCcgTOMetadata.FINANCE_APPROVAL_AUTHORIZATION_FINANCIAL_APPROVAL_AUTHORIZATION_FLAT_ITEM_OTO.COMMENT, true, 200 }
		};
		convertToFields(fields, fieldArray);
		return gridConfig;
	}

	private static BCiGridConfigurationOTO createDefaultProtocolCarModelOptionAssignment() {

		BCigdGridConfigurationOTO gridConfig = createConfiguration(
				"Protocol Car Model Option Assignment default configuration",
				BCcgTOMetadata.PROTOCOL_CARMODEL_CAR_MODEL_OPTION_ASSIGNMENT_FLAT_ITEM_OTO.CAR_MODEL_OPTION_CODE,
				BCnSortType.ASC);

		List<BCiGridConfigFieldOTO> fields = new ArrayList<>();
		gridConfig.setFields(fields);

		Object[][] fieldArray = new Object[][] {
				{ BCcgTOMetadata.PROTOCOL_CARMODEL_CAR_MODEL_OPTION_ASSIGNMENT_FLAT_ITEM_OTO.CAR_MODEL_OPTION_CATEGORY_NAME, true, 150 },
				{ BCcgTOMetadata.PROTOCOL_CARMODEL_CAR_MODEL_OPTION_ASSIGNMENT_FLAT_ITEM_OTO.CAR_MODEL_OPTION_CODE, true, 120 },
				{ BCcgTOMetadata.PROTOCOL_CARMODEL_CAR_MODEL_OPTION_ASSIGNMENT_FLAT_ITEM_OTO.CAR_MODEL_OPTION_NAME, true, 240 },
				{ BCcgTOMetadata.PROTOCOL_CARMODEL_CAR_MODEL_OPTION_ASSIGNMENT_FLAT_ITEM_OTO.CAR_MODEL_OPTION_TYPE, true, 120 },
				{ BCcgTOMetadata.PROTOCOL_CARMODEL_CAR_MODEL_OPTION_ASSIGNMENT_FLAT_ITEM_OTO.MINIMAL_PRICE, true, 120 },
				{ BCcgTOMetadata.PROTOCOL_CARMODEL_CAR_MODEL_OPTION_ASSIGNMENT_FLAT_ITEM_OTO.MAXIMAL_PRICE, true, 120 },
				{ BCcgTOMetadata.PROTOCOL_CARMODEL_CAR_MODEL_OPTION_ASSIGNMENT_FLAT_ITEM_OTO.DISCOUNT, true, 120 },
				{ BCcgTOMetadata.PROTOCOL_CARMODEL_CAR_MODEL_OPTION_ASSIGNMENT_FLAT_ITEM_OTO.DISCOUNT_AMOUNT, true, 120 },
				{ BCcgTOMetadata.PROTOCOL_CARMODEL_CAR_MODEL_OPTION_ASSIGNMENT_FLAT_ITEM_OTO.IS_SELECTED, true, 100 }
		};
		convertToFields(fields, fieldArray);
		return gridConfig;
	}

	private static BCiGridConfigurationOTO createDefaultCapReferencesConfiguration() {

		BCigdGridConfigurationOTO gridConfig = createConfiguration(
				"Cap References default configuration",
				BCcgTOMetadata.ADMIN_CAP_REFERENCE_ITEM_OTO.CAR_MODEL_VERSION_CODE,
				BCnSortType.ASC);

		List<BCiGridConfigFieldOTO> fields = new ArrayList<>();
		gridConfig.setFields(fields);

		Object[][] fieldArray = new Object[][] {
				{ BCcgTOMetadata.ADMIN_CAP_REFERENCE_ITEM_OTO.STATE, true, 130 },
				{ BCcgTOMetadata.ADMIN_CAP_REFERENCE_ITEM_OTO.CAR_MODEL_VERSION_CODE, true, 130 },
				{ BCcgTOMetadata.ADMIN_CAP_REFERENCE_ITEM_OTO.CAP_REFERENCE_EFFECTIVE_DATE, true, 130 },
				{ BCcgTOMetadata.ADMIN_CAP_REFERENCE_ITEM_OTO.CAP_IDENT, true, 130 },
				{ BCcgTOMetadata.ADMIN_CAP_REFERENCE_ITEM_OTO.CAP_CODE, true, 100 },
				{ BCcgTOMetadata.ADMIN_CAP_REFERENCE_ITEM_OTO.MARKET_NAME, true, 130 },
				{ BCcgTOMetadata.ADMIN_CAP_REFERENCE_ITEM_OTO.MANDANT, true, 140 },
				{ BCcgTOMetadata.ADMIN_CAP_REFERENCE_ITEM_OTO.CAP_MODEL_DESCRIPTION, true, 130 },
				{ BCcgTOMetadata.ADMIN_CAP_REFERENCE_ITEM_OTO.DERIVATIVE_DESCRIPTION, true, 130 },
				{ BCcgTOMetadata.ADMIN_CAP_REFERENCE_ITEM_OTO.LATEST_CAR_MODEL_YEAR, true, 130 }
		};
		convertToFields(fields, fieldArray);
		return gridConfig;
	}

	private static BCiGridConfigurationOTO createDefaultFinancialApprovalTypeConfiguration() {

		BCigdGridConfigurationOTO gridConfig = createConfiguration(
				"Financial Approval Type default configuration",
				BCcgTOMetadata.FINANCE_APPROVAL_TYPE_FINANCIAL_APPROVAL_TYPE_ITEM_OTO.FINANCIAL_APPROVAL_TYPE_CODE,
				BCnSortType.ASC);

		List<BCiGridConfigFieldOTO> fields = new ArrayList<>();
		gridConfig.setFields(fields);

		Object[][] fieldArray = new Object[][] {
				{ BCcgTOMetadata.FINANCE_APPROVAL_TYPE_FINANCIAL_APPROVAL_TYPE_ITEM_OTO.FINANCIAL_APPROVAL_TYPE_CODE, true, 120 },
				{ BCcgTOMetadata.FINANCE_APPROVAL_TYPE_FINANCIAL_APPROVAL_TYPE_ITEM_OTO.FINANCIAL_APPROVAL_TYPE_NAME, true, 220 },
				{ BCcgTOMetadata.FINANCE_APPROVAL_TYPE_FINANCIAL_APPROVAL_TYPE_ITEM_OTO.MARKET_NAME, true, 130 },
				{ BCcgTOMetadata.FINANCE_APPROVAL_TYPE_FINANCIAL_APPROVAL_TYPE_ITEM_OTO.MANDANT, true, 140 },
				{ BCcgTOMetadata.FINANCE_APPROVAL_TYPE_FINANCIAL_APPROVAL_TYPE_ITEM_OTO.FINANCIAL_APPROVAL_TYPE_STATE, true, 130 },
				{ BCcgTOMetadata.FINANCE_APPROVAL_TYPE_FINANCIAL_APPROVAL_TYPE_ITEM_OTO.CUSTOMER_CATEGORY_NAMES, true, 240 },
				{ BCcgTOMetadata.FINANCE_APPROVAL_TYPE_FINANCIAL_APPROVAL_TYPE_ITEM_OTO.CAR_UTILIZATION_TYPE, true, 200 },
				{ BCcgTOMetadata.FINANCE_APPROVAL_TYPE_FINANCIAL_APPROVAL_TYPE_ITEM_OTO.CREATED_AT, true, 110 },
				{ BCcgTOMetadata.FINANCE_APPROVAL_TYPE_FINANCIAL_APPROVAL_TYPE_ITEM_OTO.CREATED_BY_USER_NAME, true, 130 },
				{ BCcgTOMetadata.FINANCE_APPROVAL_TYPE_FINANCIAL_APPROVAL_TYPE_ITEM_OTO.CHANGED_AT, true, 110 },
				{ BCcgTOMetadata.FINANCE_APPROVAL_TYPE_FINANCIAL_APPROVAL_TYPE_ITEM_OTO.CHANGED_BY_USER_NAME, true, 130 },
				{ BCcgTOMetadata.FINANCE_APPROVAL_TYPE_FINANCIAL_APPROVAL_TYPE_ITEM_OTO.HIGHEST_RANKING, true, 240 },
				{ BCcgTOMetadata.FINANCE_APPROVAL_TYPE_FINANCIAL_APPROVAL_TYPE_ITEM_OTO.IS_USED, true, 130 },
		};
		convertToFields(fields, fieldArray);
		return gridConfig;
	}

	private static BCiGridConfigurationOTO createDefaultFinancialApprovalTypeAuthorizationConfiguration() {

		BCigdGridConfigurationOTO gridConfig = createConfiguration(
				"Financial Approval Type Authorization default configuration",
				BCcgTOMetadata.FINANCE_APPROVAL_TYPE_AUTHORIZATION_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_FLAT_ITEM_OTO.RANKING,
				BCnSortType.ASC);

		List<BCiGridConfigFieldOTO> fields = new ArrayList<>();
		gridConfig.setFields(fields);

		Object[][] fieldArray = new Object[][] {
				{ BCcgTOMetadata.FINANCE_APPROVAL_TYPE_AUTHORIZATION_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_FLAT_ITEM_OTO.RANKING, true, 140 },
				{
						BCcgTOMetadata.FINANCE_APPROVAL_TYPE_AUTHORIZATION_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_FLAT_ITEM_OTO.AUTHORIZATION_GROUP_NAME,
						true, 150
				},
				{
						BCcgTOMetadata.FINANCE_APPROVAL_TYPE_AUTHORIZATION_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_FLAT_ITEM_OTO.AUTHORIZATION_LEVEL,
						true, 120
				},
				{
						BCcgTOMetadata.FINANCE_APPROVAL_TYPE_AUTHORIZATION_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_FLAT_ITEM_OTO.AUTHORIZATION_TYPE, true,
						120
				},
				{ BCcgTOMetadata.FINANCE_APPROVAL_TYPE_AUTHORIZATION_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_FLAT_ITEM_OTO.IS_BUYBACK, true, 100 },
				{ BCcgTOMetadata.FINANCE_APPROVAL_TYPE_AUTHORIZATION_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_FLAT_ITEM_OTO.IS_F2_M, true, 100 },
				{ BCcgTOMetadata.FINANCE_APPROVAL_TYPE_AUTHORIZATION_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_FLAT_ITEM_OTO.IS_MANDATORY, true, 110 },
				{
						BCcgTOMetadata.FINANCE_APPROVAL_TYPE_AUTHORIZATION_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_FLAT_ITEM_OTO.IS_VOLUME_RESTRICTION,
						true, 130
				},
				{
						BCcgTOMetadata.FINANCE_APPROVAL_TYPE_AUTHORIZATION_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_FLAT_ITEM_OTO.IS_MARGIN_RESTRICTION,
						true, 130
				},
				{
						BCcgTOMetadata.FINANCE_APPROVAL_TYPE_AUTHORIZATION_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_FLAT_ITEM_OTO.INCLUDED_MARKET_CODES,
						true, 140
				},
				{
						BCcgTOMetadata.FINANCE_APPROVAL_TYPE_AUTHORIZATION_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_FLAT_ITEM_OTO.EXCLUDED_MARKET_CODES,
						true, 140
				}
		};
		convertToFields(fields, fieldArray);
		return gridConfig;
	}

	private static BCiGridConfigurationOTO createDefaultFinancialApprovalAuthorizationRuleConfiguration() {

		BCigdGridConfigurationOTO gridConfig = createConfiguration(
				"Financial Approval Authorization Rule - default configuration",
				BCcgTOMetadata.FINANCE_APPROVAL_AUTHORIZATION_RULE_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_ITEM_OTO.AUTHORIZATION_RULE_NAME,
				BCnSortType.ASC);

		List<BCiGridConfigFieldOTO> fields = new ArrayList<>();
		gridConfig.setFields(fields);

		Object[][] fieldArray = new Object[][] {
				{
						BCcgTOMetadata.FINANCE_APPROVAL_AUTHORIZATION_RULE_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_ITEM_OTO.CUSTOMER_CATEGORY_NAME, true,
						140
				},
				{
						BCcgTOMetadata.FINANCE_APPROVAL_AUTHORIZATION_RULE_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_ITEM_OTO.AUTHORIZATION_RULE_TYPE, true,
						140
				},
				{
						BCcgTOMetadata.FINANCE_APPROVAL_AUTHORIZATION_RULE_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_ITEM_OTO.AUTHORIZATION_RULE_STATE,
						true,
						100
				},
				{
						BCcgTOMetadata.FINANCE_APPROVAL_AUTHORIZATION_RULE_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_ITEM_OTO.AUTHORIZATION_RULE_NAME, true,
						140
				},
				{ BCcgTOMetadata.FINANCE_APPROVAL_AUTHORIZATION_RULE_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_ITEM_OTO.MARKET_CODES, true, 140 },
				{ BCcgTOMetadata.FINANCE_APPROVAL_AUTHORIZATION_RULE_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_ITEM_OTO.FINANCING_TYPE, true, 140 },
				{ BCcgTOMetadata.FINANCE_APPROVAL_AUTHORIZATION_RULE_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_ITEM_OTO.DESCRIPTION, true, 240 }
		};
		convertToFields(fields, fieldArray);
		return gridConfig;
	}

	private static BCiGridConfigurationOTO createDefaultFinancialApprovalDocumentTypeConfiguration() {

		BCigdGridConfigurationOTO gridConfig = createConfiguration(
				"Financial Approval Document Type - default configuration",
				BCcgTOMetadata.ADMIN_FINANCE_DOCUMENT_FINANCIAL_APPROVAL_DOCUMENT_TYPE_ITEM_OTO.FINANCIAL_APPROVAL_DOCUMENT_TYPE_NAME,
				BCnSortType.ASC);

		List<BCiGridConfigFieldOTO> fields = new ArrayList<>();
		gridConfig.setFields(fields);

		Object[][] fieldArray = new Object[][] {
				{ BCcgTOMetadata.ADMIN_FINANCE_DOCUMENT_FINANCIAL_APPROVAL_DOCUMENT_TYPE_ITEM_OTO.FINANCIAL_APPROVAL_DOCUMENT_TYPE_NAME, true, 400 }
		};
		convertToFields(fields, fieldArray);
		return gridConfig;
	}

	private static BCiGridConfigurationOTO createDefaultFinancialApprovalRequestTypeConfiguration() {

		BCigdGridConfigurationOTO gridConfig = createConfiguration(
				"Financial Approval Request Type - default configuration",
				BCcgTOMetadata.ADMIN_FINANCE_REQUEST_FINANCIAL_APPROVAL_REQUEST_TYPE_ITEM_OTO.FINANCIAL_APPROVAL_REQUEST_TYPE_NAME,
				BCnSortType.ASC);

		List<BCiGridConfigFieldOTO> fields = new ArrayList<>();
		gridConfig.setFields(fields);

		Object[][] fieldArray = new Object[][] {
				{ BCcgTOMetadata.ADMIN_FINANCE_REQUEST_FINANCIAL_APPROVAL_REQUEST_TYPE_ITEM_OTO.FINANCIAL_APPROVAL_REQUEST_TYPE_NAME, true, 400 }
		};
		convertToFields(fields, fieldArray);
		return gridConfig;
	}

	private static BCiGridConfigurationOTO createDefaultFinancialApprovalTooltipConfiguration() {

		BCigdGridConfigurationOTO gridConfig = createConfiguration(
				"Financial Approval Tooltip - default configuration",
				BCcgTOMetadata.ADMIN_FINANCE_TOOLTIP_FINANCIAL_APPROVAL_TOOLTIP_ITEM_OTO.FINANCIAL_APPROVAL_FIELD_TYPE,
				BCnSortType.ASC);

		List<BCiGridConfigFieldOTO> fields = new ArrayList<>();
		gridConfig.setFields(fields);

		Object[][] fieldArray = new Object[][] {
				{ BCcgTOMetadata.ADMIN_FINANCE_TOOLTIP_FINANCIAL_APPROVAL_TOOLTIP_ITEM_OTO.FINANCIAL_APPROVAL_FIELD_TYPE, true, 250 },
				{ BCcgTOMetadata.ADMIN_FINANCE_TOOLTIP_FINANCIAL_APPROVAL_TOOLTIP_ITEM_OTO.TOOLTIP, true, 300 },
				{ BCcgTOMetadata.ADMIN_FINANCE_TOOLTIP_FINANCIAL_APPROVAL_TOOLTIP_ITEM_OTO.CREATED_AT, true, 120 },
				{ BCcgTOMetadata.ADMIN_FINANCE_TOOLTIP_FINANCIAL_APPROVAL_TOOLTIP_ITEM_OTO.CREATED_BY_USER_NAME, true, 140 },
				{ BCcgTOMetadata.ADMIN_FINANCE_TOOLTIP_FINANCIAL_APPROVAL_TOOLTIP_ITEM_OTO.CHANGED_AT, true, 120 },
				{ BCcgTOMetadata.ADMIN_FINANCE_TOOLTIP_FINANCIAL_APPROVAL_TOOLTIP_ITEM_OTO.CHANGED_BY_USER_NAME, true, 140 }
		};
		convertToFields(fields, fieldArray);
		return gridConfig;
	}

	private static BCiGridConfigurationOTO createDefaultFinancialApprovalEmailNotificationConfiguration() {

		BCigdGridConfigurationOTO gridConfig = createConfiguration(
				"Financial Approval Email Notification - default configuration",
				BCcgTOMetadata.ADMIN_FINANCE_NOTIFICATION_FINANCIAL_APPROVAL_EMAIL_NOTIFICATION_ITEM_OTO.EMAIL,
				BCnSortType.ASC);

		List<BCiGridConfigFieldOTO> fields = new ArrayList<>();
		gridConfig.setFields(fields);

		Object[][] fieldArray = new Object[][] {
				{ BCcgTOMetadata.ADMIN_FINANCE_NOTIFICATION_FINANCIAL_APPROVAL_EMAIL_NOTIFICATION_ITEM_OTO.EMAIL, true, 400 },
				{ BCcgTOMetadata.ADMIN_FINANCE_NOTIFICATION_FINANCIAL_APPROVAL_EMAIL_NOTIFICATION_ITEM_OTO.AUTHORIZATION_GROUP_NAME, true, 200 },
				{ BCcgTOMetadata.ADMIN_FINANCE_NOTIFICATION_FINANCIAL_APPROVAL_EMAIL_NOTIFICATION_ITEM_OTO.MARKET_NAME, true, 140 },
				{ BCcgTOMetadata.ADMIN_FINANCE_NOTIFICATION_FINANCIAL_APPROVAL_EMAIL_NOTIFICATION_ITEM_OTO.MANDANT_NAME, true, 140 },
				{ BCcgTOMetadata.ADMIN_FINANCE_NOTIFICATION_FINANCIAL_APPROVAL_EMAIL_NOTIFICATION_ITEM_OTO.CUSTOMER_CATEGORY_NAME, true, 250 },
				{ BCcgTOMetadata.ADMIN_FINANCE_NOTIFICATION_FINANCIAL_APPROVAL_EMAIL_NOTIFICATION_ITEM_OTO.CAR_SEGMENT_NAME, true, 200 },
				{ BCcgTOMetadata.ADMIN_FINANCE_NOTIFICATION_FINANCIAL_APPROVAL_EMAIL_NOTIFICATION_ITEM_OTO.BUYBACK, true, 100 },
				{ BCcgTOMetadata.ADMIN_FINANCE_NOTIFICATION_FINANCIAL_APPROVAL_EMAIL_NOTIFICATION_ITEM_OTO.F2M, true, 160 },
				{ BCcgTOMetadata.ADMIN_FINANCE_NOTIFICATION_FINANCIAL_APPROVAL_EMAIL_NOTIFICATION_ITEM_OTO.CONFIDENTIAL, true, 120 },
				{ BCcgTOMetadata.ADMIN_FINANCE_NOTIFICATION_FINANCIAL_APPROVAL_EMAIL_NOTIFICATION_ITEM_OTO.COMMENT, true, 300 },
		};
		convertToFields(fields, fieldArray);
		return gridConfig;
	}

	private static BCiGridConfigurationOTO createDefaultSecurityActionConfiguration() {

		BCigdGridConfigurationOTO gridConfig = createConfiguration(
				"SecurityActionConfiguration - default configuration",
				BCcgTOMetadata.SYSTEM_SECURITY_ACTION_ITEM_OTO.SECURITY_ACTION_NAME,
				BCnSortType.ASC);

		List<BCiGridConfigFieldOTO> fields = new ArrayList<>();
		gridConfig.setFields(fields);

		Object[][] fieldArray = new Object[][] {
				{ BCcgTOMetadata.SYSTEM_SECURITY_ACTION_ITEM_OTO.SECURITY_ACTION_NAME, true, 450 }

		};
		convertToFields(fields, fieldArray);
		return gridConfig;
	}

	private static BCiGridConfigurationOTO createDefaultEmailNotificationConfigurationConfiguration() {

		BCigdGridConfigurationOTO gridConfig = createConfiguration(
				"Email Notification Configuration - default configuration",
				BCcgTOMetadata.ADMIN_EMAIL_EMAIL_NOTIFICATION_CONFIGURATION_ITEM_OTO.EMAIL,
				BCnSortType.ASC);

		List<BCiGridConfigFieldOTO> fields = new ArrayList<>();
		gridConfig.setFields(fields);

		Object[][] fieldArray = new Object[][] {
				{ BCcgTOMetadata.ADMIN_EMAIL_EMAIL_NOTIFICATION_CONFIGURATION_ITEM_OTO.MARKET_NAME, true, 160 },
				{ BCcgTOMetadata.ADMIN_EMAIL_EMAIL_NOTIFICATION_CONFIGURATION_ITEM_OTO.USER_NAME, true, 220 },
				{ BCcgTOMetadata.ADMIN_EMAIL_EMAIL_NOTIFICATION_CONFIGURATION_ITEM_OTO.EMAIL, true, 360 },
				{ BCcgTOMetadata.ADMIN_EMAIL_EMAIL_NOTIFICATION_CONFIGURATION_ITEM_OTO.CUSTOMER_PAYMENT_TERM_APPROVAL_CREATION, true, 140 },
				{ BCcgTOMetadata.ADMIN_EMAIL_EMAIL_NOTIFICATION_CONFIGURATION_ITEM_OTO.CUSTOMER_PAYMENT_TERM_APPROVAL_CANCELLATION, true, 140 },
				{ BCcgTOMetadata.ADMIN_EMAIL_EMAIL_NOTIFICATION_CONFIGURATION_ITEM_OTO.CUSTOMER_PAYMENT_TERM_EXPIRATION, true, 140 },
				{ BCcgTOMetadata.ADMIN_EMAIL_EMAIL_NOTIFICATION_CONFIGURATION_ITEM_OTO.CUSTOMER_PAYMENT_TERM_INVALID_VAT, true, 140 }
		};
		convertToFields(fields, fieldArray);
		return gridConfig;
	}

	private static BCiGridConfigurationOTO createDefaultFinancialApprovalEmailConfigurationConfiguration() {

		BCigdGridConfigurationOTO gridConfig = createConfiguration(
				"Financial Approval Email Configuration - default configuration",
				BCcgTOMetadata.ADMIN_EMAIL_EMAIL_TEMPLATE_CONFIGURATION_ITEM_OTO.MARKET_NAME,
				BCnSortType.ASC);

		List<BCiGridConfigFieldOTO> fields = new ArrayList<>();
		gridConfig.setFields(fields);

		Object[][] fieldArray = new Object[][] {
				{ BCcgTOMetadata.ADMIN_EMAIL_EMAIL_TEMPLATE_CONFIGURATION_ITEM_OTO.MARKET_NAME, true, 120 },
				{ BCcgTOMetadata.ADMIN_EMAIL_EMAIL_TEMPLATE_CONFIGURATION_ITEM_OTO.LANGUAGE_NAME, true, 120 },
				{
						BCcgTOMetadata.ADMIN_EMAIL_EMAIL_TEMPLATE_CONFIGURATION_ITEM_OTO.EMAIL_TEMPLATE_TYPE, true,
						340
				},
				{ BCcgTOMetadata.ADMIN_EMAIL_EMAIL_TEMPLATE_CONFIGURATION_ITEM_OTO.SUBJECT, true, 260 },
				{ BCcgTOMetadata.ADMIN_EMAIL_EMAIL_TEMPLATE_CONFIGURATION_ITEM_OTO.BODY, true, 400 },
				{ BCcgTOMetadata.ADMIN_EMAIL_EMAIL_TEMPLATE_CONFIGURATION_ITEM_OTO.CREATED_AT, true, 120 },
				{ BCcgTOMetadata.ADMIN_EMAIL_EMAIL_TEMPLATE_CONFIGURATION_ITEM_OTO.CREATED_BY_USER_NAME, true, 140 },
				{ BCcgTOMetadata.ADMIN_EMAIL_EMAIL_TEMPLATE_CONFIGURATION_ITEM_OTO.CHANGED_AT, true, 120 },
				{ BCcgTOMetadata.ADMIN_EMAIL_EMAIL_TEMPLATE_CONFIGURATION_ITEM_OTO.CHANGED_BY_USER_NAME, true, 140 }
		};
		convertToFields(fields, fieldArray);
		return gridConfig;
	}

	private static BCiGridConfigurationOTO createDefaultFinancialApprovalUserConfiguration() {

		BCigdGridConfigurationOTO gridConfig = createConfiguration(
				"Financial Approval User - default configuration",
				BCcgTOMetadata.ADMIN_FINANCE_USER_FINANCIAL_APPROVAL_USER_ITEM_OTO.ACTIVE,
				BCnSortType.ASC);

		List<BCiGridConfigFieldOTO> fields = new ArrayList<>();
		gridConfig.setFields(fields);

		Object[][] fieldArray = new Object[][] {
				{ BCcgTOMetadata.ADMIN_FINANCE_USER_FINANCIAL_APPROVAL_USER_ITEM_OTO.MARKET_NAME, true, 140 },
				{ BCcgTOMetadata.ADMIN_FINANCE_USER_FINANCIAL_APPROVAL_USER_ITEM_OTO.ACTIVE, true, 100 },
				{ BCcgTOMetadata.ADMIN_FINANCE_USER_FINANCIAL_APPROVAL_USER_ITEM_OTO.USERNAME, true, 180 },
				{ BCcgTOMetadata.ADMIN_FINANCE_USER_FINANCIAL_APPROVAL_USER_ITEM_OTO.FIRST_NAME, true, 200 },
				{ BCcgTOMetadata.ADMIN_FINANCE_USER_FINANCIAL_APPROVAL_USER_ITEM_OTO.LAST_NAME, true, 200 },
				{ BCcgTOMetadata.ADMIN_FINANCE_USER_FINANCIAL_APPROVAL_USER_ITEM_OTO.USER_ROLE, true, 250 },
				{ BCcgTOMetadata.ADMIN_FINANCE_USER_FINANCIAL_APPROVAL_USER_ITEM_OTO.MANDANT_NAMES, true, 200 },
				{ BCcgTOMetadata.ADMIN_FINANCE_USER_FINANCIAL_APPROVAL_USER_ITEM_OTO.EMAIL, true, 300 },
				{ BCcgTOMetadata.ADMIN_FINANCE_USER_FINANCIAL_APPROVAL_USER_ITEM_OTO.PHONE, true, 300 },
				{ BCcgTOMetadata.ADMIN_FINANCE_USER_FINANCIAL_APPROVAL_USER_ITEM_OTO.CONFIDENTIAL_DATA_ACCESSIBLE, true, 120 }
		};
		convertToFields(fields, fieldArray);
		return gridConfig;
	}

	private static BCiGridConfigurationOTO createDefaultProtocolBaseConditionOptionConfiguration() {

		BCigdGridConfigurationOTO gridConfig = createConfiguration(
				"Protocol Base Condition Option - default configuration",
				BCcgTOMetadata.PROTOCOL_CONDITION_PROTOCOL_BASE_CONDITION_OPTION_ITEM_OTO.CAR_MODEL_OPTION_CODE,
				BCnSortType.ASC);

		List<BCiGridConfigFieldOTO> fields = new ArrayList<>();
		gridConfig.setFields(fields);

		Object[][] fieldArray = new Object[][] {
				{ BCcgTOMetadata.PROTOCOL_CONDITION_PROTOCOL_BASE_CONDITION_OPTION_ITEM_OTO.CAR_MODEL_OPTION_CATEGORY_NAME, true, 180 },
				{ BCcgTOMetadata.PROTOCOL_CONDITION_PROTOCOL_BASE_CONDITION_OPTION_ITEM_OTO.CAR_MODEL_OPTION_CODE, true, 140 },
				{ BCcgTOMetadata.PROTOCOL_CONDITION_PROTOCOL_BASE_CONDITION_OPTION_ITEM_OTO.CAR_MODEL_OPTION_NAME, true, 300 },
				{ BCcgTOMetadata.PROTOCOL_CONDITION_PROTOCOL_BASE_CONDITION_OPTION_ITEM_OTO.CAR_MODEL_OPTION_TYPE, true, 140 },
				{ BCcgTOMetadata.PROTOCOL_CONDITION_PROTOCOL_BASE_CONDITION_OPTION_ITEM_OTO.DISCOUNT, true, 140 },
				{ BCcgTOMetadata.PROTOCOL_CONDITION_PROTOCOL_BASE_CONDITION_OPTION_ITEM_OTO.SELECTED, true, 140 }
		};
		convertToFields(fields, fieldArray);
		return gridConfig;
	}

	private static BCiGridConfigurationOTO createDefaultCustomerPaymentTermOptionConfiguration() {

		BCigdGridConfigurationOTO gridConfig = createConfiguration(
				"Customer Payment Term Option - default configuration",
				BCcgTOMetadata.CUSTOMER_CUSTOMER_PAYMENT_TERM_FLAT_ITEM_OTO.STATE,
				BCnSortType.ASC);

		List<BCiGridConfigFieldOTO> fields = new ArrayList<>();
		gridConfig.setFields(fields);

		Object[][] fieldArray = new Object[][] {
				{ BCcgTOMetadata.CUSTOMER_CUSTOMER_PAYMENT_TERM_FLAT_ITEM_OTO.STATE, true, 140 },
				{ BCcgTOMetadata.CUSTOMER_CUSTOMER_PAYMENT_TERM_FLAT_ITEM_OTO.PAYMENT_TERM_LEAD_TYPE_NAME, true, 140 },
				{ BCcgTOMetadata.CUSTOMER_CUSTOMER_PAYMENT_TERM_FLAT_ITEM_OTO.LEAD_TIME_IN_DAYS, true, 140 },
				{ BCcgTOMetadata.CUSTOMER_CUSTOMER_PAYMENT_TERM_FLAT_ITEM_OTO.VALID_SINCE, true, 140 },
				{ BCcgTOMetadata.CUSTOMER_CUSTOMER_PAYMENT_TERM_FLAT_ITEM_OTO.VALID_UNTIL, true, 140 },
				{ BCcgTOMetadata.CUSTOMER_CUSTOMER_PAYMENT_TERM_FLAT_ITEM_OTO.CREATED_BY_USER_NAME, true, 140 },
				{ BCcgTOMetadata.CUSTOMER_CUSTOMER_PAYMENT_TERM_FLAT_ITEM_OTO.CREATED_AT, true, 140 }
		};
		convertToFields(fields, fieldArray);
		return gridConfig;
	}

	private static BCiGridConfigurationOTO createDefaultProtocolSolicitationCarModelConfiguration() {

		BCigdGridConfigurationOTO gridConfig = createConfiguration(
				"Protocol Solicitation Car Model - default configuration",
				BCcgTOMetadata.PROTOCOL_SOLICITATION_PROTOCOL_SOLICITATION_CAR_MODEL_FLAT_ITEM_OTO.SORT_ORDER,
				BCnSortType.ASC);

		List<BCiGridConfigFieldOTO> fields = new ArrayList<>();
		gridConfig.setFields(fields);

		Object[][] fieldArray = new Object[][] {
				{ BCcgTOMetadata.PROTOCOL_SOLICITATION_PROTOCOL_SOLICITATION_CAR_MODEL_FLAT_ITEM_OTO.SORT_ORDER, true, 100 },
				{ BCcgTOMetadata.PROTOCOL_SOLICITATION_PROTOCOL_SOLICITATION_CAR_MODEL_FLAT_ITEM_OTO.CAR_MODEL_NAME, true, 150 },
				{ BCcgTOMetadata.PROTOCOL_SOLICITATION_PROTOCOL_SOLICITATION_CAR_MODEL_FLAT_ITEM_OTO.CURRENT_CAR_COUNT, true, 100 },
				{ BCcgTOMetadata.PROTOCOL_SOLICITATION_PROTOCOL_SOLICITATION_CAR_MODEL_FLAT_ITEM_OTO.CURRENT_DISCOUNT, true, 100 },
				{ BCcgTOMetadata.PROTOCOL_SOLICITATION_PROTOCOL_SOLICITATION_CAR_MODEL_FLAT_ITEM_OTO.REQUESTED_CAR_COUNT, true, 100 },
				{ BCcgTOMetadata.PROTOCOL_SOLICITATION_PROTOCOL_SOLICITATION_CAR_MODEL_FLAT_ITEM_OTO.REQUESTED_DISCOUNT, true, 100 },
				{ BCcgTOMetadata.PROTOCOL_SOLICITATION_PROTOCOL_SOLICITATION_CAR_MODEL_FLAT_ITEM_OTO.CAR_MODEL_COMMENT, true, 150 }
		};
		convertToFields(fields, fieldArray);
		return gridConfig;
	}

	private static BCiGridConfigurationOTO createDefaultProtocolSolicitationAnalysisCarModelGridConfiguration() {

		BCigdGridConfigurationOTO gridConfig = createConfiguration(
				"Protocol Solicitation Analysis Car Model - default configuration",
				BCcgTOMetadata.PROTOCOL_SOLICITATION_ANALYSIS_PROTOCOL_SOLICITATION_ANALYSIS_CAR_MODEL_ITEM_OTO.SORT_ORDER,
				BCnSortType.ASC);

		List<BCiGridConfigFieldOTO> fields = new ArrayList<>();
		gridConfig.setFields(fields);

		Object[][] fieldArray = new Object[][] {
				{ BCcgTOMetadata.PROTOCOL_SOLICITATION_ANALYSIS_PROTOCOL_SOLICITATION_ANALYSIS_CAR_MODEL_ITEM_OTO.SORT_ORDER, true, 40 },
				{ BCcgTOMetadata.PROTOCOL_SOLICITATION_ANALYSIS_PROTOCOL_SOLICITATION_ANALYSIS_CAR_MODEL_ITEM_OTO.CAR_MODEL_CODE, true, 150 },
				{ BCcgTOMetadata.PROTOCOL_SOLICITATION_ANALYSIS_PROTOCOL_SOLICITATION_ANALYSIS_CAR_MODEL_ITEM_OTO.CAR_MODEL_NAME, true, 150 }

		};
		convertToFields(fields, fieldArray);
		return gridConfig;
	}

	private static BCiGridConfigurationOTO createDefaultPaymentTermLeadTimeTypeConfiguration() {

		BCigdGridConfigurationOTO gridConfig = createConfiguration(
				"Payment Term Lead Time Type - default configuration",
				BCcgTOMetadata.ADMIN_PAYMENTTERM_PAYMENT_TERM_LEAD_TIME_TYPE_ITEM_OTO.ACTIVE,
				BCnSortType.ASC);

		List<BCiGridConfigFieldOTO> fields = new ArrayList<>();
		gridConfig.setFields(fields);

		Object[][] fieldArray = new Object[][] {
				{ BCcgTOMetadata.ADMIN_PAYMENTTERM_PAYMENT_TERM_LEAD_TIME_TYPE_ITEM_OTO.PAYMENT_TERM_LEAD_TIME_TYPE_CODE, true, 120 },
				{ BCcgTOMetadata.ADMIN_PAYMENTTERM_PAYMENT_TERM_LEAD_TIME_TYPE_ITEM_OTO.PAYMENT_TERM_LEAD_TIME_TYPE_NAME, true, 350 },
				{ BCcgTOMetadata.ADMIN_PAYMENTTERM_PAYMENT_TERM_LEAD_TIME_TYPE_ITEM_OTO.ACTIVE, true, 100 },
				{ BCcgTOMetadata.ADMIN_PAYMENTTERM_PAYMENT_TERM_LEAD_TIME_TYPE_ITEM_OTO.MARKET_CODES, true, 500 },
				{ BCcgTOMetadata.ADMIN_PAYMENTTERM_PAYMENT_TERM_LEAD_TIME_TYPE_ITEM_OTO.LOCALIZED_PAYMENT_TERM_LEAD_TIME_TYPE_NAME, true, 350 }
		};
		convertToFields(fields, fieldArray);
		return gridConfig;
	}

	private static BCiGridConfigurationOTO createDefaultPaymentTermLeadTimeConfiguration() {

		BCigdGridConfigurationOTO gridConfig = createConfiguration(
				"Payment Term Lead Time - default configuration",
				BCcgTOMetadata.ADMIN_PAYMENTTERM_PAYMENT_TERM_LEAD_TIME_ITEM_OTO.ACTIVE,
				BCnSortType.ASC);

		List<BCiGridConfigFieldOTO> fields = new ArrayList<>();
		gridConfig.setFields(fields);

		Object[][] fieldArray = new Object[][] {
				{ BCcgTOMetadata.ADMIN_PAYMENTTERM_PAYMENT_TERM_LEAD_TIME_ITEM_OTO.PAYMENT_TERM_LEAD_TIME_CODE, true, 120 },
				{ BCcgTOMetadata.ADMIN_PAYMENTTERM_PAYMENT_TERM_LEAD_TIME_ITEM_OTO.LEAD_TIME_IN_DAYS, true, 120 },
				{ BCcgTOMetadata.ADMIN_PAYMENTTERM_PAYMENT_TERM_LEAD_TIME_ITEM_OTO.ACTIVE, true, 100 },
				{ BCcgTOMetadata.ADMIN_PAYMENTTERM_PAYMENT_TERM_LEAD_TIME_ITEM_OTO.MARKET_CODES, true, 500 }
		};
		convertToFields(fields, fieldArray);
		return gridConfig;
	}

	private static BCiGridConfigurationOTO createDefaultCustomerPaymentTermApprovalConfiguration() {

		BCigdGridConfigurationOTO gridConfig = createConfiguration(
				"Payment Term Lead Time - default configuration",
				BCcgTOMetadata.CUSTOMER_CUSTOMER_PAYMENT_TERM_APPROVAL_FLAT_ITEM_OTO.CUSTOMER_PAYMENT_TERM_APPROVAL_STATE,
				BCnSortType.ASC);

		List<BCiGridConfigFieldOTO> fields = new ArrayList<>();
		gridConfig.setFields(fields);

		Object[][] fieldArray = new Object[][] {
				{ BCcgTOMetadata.CUSTOMER_CUSTOMER_PAYMENT_TERM_APPROVAL_FLAT_ITEM_OTO.MARKET_NAME, true, 120 },
				{ BCcgTOMetadata.CUSTOMER_CUSTOMER_PAYMENT_TERM_APPROVAL_FLAT_ITEM_OTO.CUSTOMER_PAYMENT_TERM_APPROVAL_CODE, true, 120 },
				{ BCcgTOMetadata.CUSTOMER_CUSTOMER_PAYMENT_TERM_APPROVAL_FLAT_ITEM_OTO.CUSTOMER_NATIONAL_IDENT, true, 120 },
				{ BCcgTOMetadata.CUSTOMER_CUSTOMER_PAYMENT_TERM_APPROVAL_FLAT_ITEM_OTO.CUSTOMER_LEGAL_NAME, true, 120 },
				{ BCcgTOMetadata.CUSTOMER_CUSTOMER_PAYMENT_TERM_APPROVAL_FLAT_ITEM_OTO.ZIP, true, 120 },
				{ BCcgTOMetadata.CUSTOMER_CUSTOMER_PAYMENT_TERM_APPROVAL_FLAT_ITEM_OTO.CITY, true, 120 },
				{ BCcgTOMetadata.CUSTOMER_CUSTOMER_PAYMENT_TERM_APPROVAL_FLAT_ITEM_OTO.CUSTOMER_VAT_IDENT, true, 120 },
				{ BCcgTOMetadata.CUSTOMER_CUSTOMER_PAYMENT_TERM_APPROVAL_FLAT_ITEM_OTO.CUSTOMER_RELATION_TYPE, true, 120 },
				{ BCcgTOMetadata.CUSTOMER_CUSTOMER_PAYMENT_TERM_APPROVAL_FLAT_ITEM_OTO.PAYMENT_TERM_LEAD_TIME_TYPE_NAME, true, 120 },
				{ BCcgTOMetadata.CUSTOMER_CUSTOMER_PAYMENT_TERM_APPROVAL_FLAT_ITEM_OTO.LEAD_TIME_IN_DAYS, true, 120 },
				{ BCcgTOMetadata.CUSTOMER_CUSTOMER_PAYMENT_TERM_APPROVAL_FLAT_ITEM_OTO.VALID_SINCE, true, 120 },
				{ BCcgTOMetadata.CUSTOMER_CUSTOMER_PAYMENT_TERM_APPROVAL_FLAT_ITEM_OTO.VALID_UNTIL, true, 120 },
				{ BCcgTOMetadata.CUSTOMER_CUSTOMER_PAYMENT_TERM_APPROVAL_FLAT_ITEM_OTO.CUSTOMER_PAYMENT_TERM_APPROVAL_STATE, true, 120 }
		};
		convertToFields(fields, fieldArray);
		return gridConfig;
	}

	private static BCiGridConfigurationOTO createDefaultSubSubChannelConfiguration() {

		BCigdGridConfigurationOTO gridConfig = createConfiguration(
				"Sub Sub Channel - default configuration",
				BCcgTOMetadata.PROTOCOL_CHANNEL_SUB_SUB_CHANNEL_ITEM_OTO.ACTIVE,
				BCnSortType.ASC);

		List<BCiGridConfigFieldOTO> fields = new ArrayList<>();
		gridConfig.setFields(fields);

		Object[][] fieldArray = new Object[][] {
				{ BCcgTOMetadata.PROTOCOL_CHANNEL_SUB_SUB_CHANNEL_ITEM_OTO.ACTIVE, true, 100 },
				{ BCcgTOMetadata.PROTOCOL_CHANNEL_SUB_SUB_CHANNEL_ITEM_OTO.MARKET_NAME, true, 150 },
				{ BCcgTOMetadata.PROTOCOL_CHANNEL_SUB_SUB_CHANNEL_ITEM_OTO.SUB_SUB_CHANNEL_CODE, true, 150 },
				{ BCcgTOMetadata.PROTOCOL_CHANNEL_SUB_SUB_CHANNEL_ITEM_OTO.SUB_SUB_CHANNEL_NAME, true, 200 },
				{ BCcgTOMetadata.PROTOCOL_CHANNEL_SUB_SUB_CHANNEL_ITEM_OTO.VALID_SINCE, true, 120 },
				{ BCcgTOMetadata.PROTOCOL_CHANNEL_SUB_SUB_CHANNEL_ITEM_OTO.VALID_UNTIL, true, 120 },
				{ BCcgTOMetadata.PROTOCOL_CHANNEL_SUB_SUB_CHANNEL_ITEM_OTO.CHANGED_AT, true, 120 },
				{ BCcgTOMetadata.PROTOCOL_CHANNEL_SUB_SUB_CHANNEL_ITEM_OTO.CHANGED_BY_USER_NAME, true, 150 },
				{ BCcgTOMetadata.PROTOCOL_CHANNEL_SUB_SUB_CHANNEL_ITEM_OTO.CREATED_AT, true, 120 },
				{ BCcgTOMetadata.PROTOCOL_CHANNEL_SUB_SUB_CHANNEL_ITEM_OTO.CREATED_BY_USER_NAME, true, 150 }

		};
		convertToFields(fields, fieldArray);
		return gridConfig;
	}

	private static BCiGridConfigurationOTO createDefaultProtocolAccountingDefinitionsConfiguration() {

		BCigdGridConfigurationOTO gridConfig = createConfiguration(
				"Protocol accounting definitions - default configuration",
				BCcgTOMetadata.PROTOCOL_ACCOUNTING_PROTOCOL_ACCOUNTING_DEFINITION_FLAT_ITEM_OTO.VALID_SINCE,
				BCnSortType.DESC);

		List<BCiGridConfigFieldOTO> fields = new ArrayList<>();
		gridConfig.setFields(fields);

		Object[][] fieldArray = new Object[][] {
				{ BCcgTOMetadata.PROTOCOL_ACCOUNTING_PROTOCOL_ACCOUNTING_DEFINITION_FLAT_ITEM_OTO.MARKET_NAME, true, 150 },
				{ BCcgTOMetadata.PROTOCOL_ACCOUNTING_PROTOCOL_ACCOUNTING_DEFINITION_FLAT_ITEM_OTO.MANDANT, true, 150 },
				{ BCcgTOMetadata.PROTOCOL_ACCOUNTING_PROTOCOL_ACCOUNTING_DEFINITION_FLAT_ITEM_OTO.PROMO_CODE, true, 150 },
				{ BCcgTOMetadata.PROTOCOL_ACCOUNTING_PROTOCOL_ACCOUNTING_DEFINITION_FLAT_ITEM_OTO.SUB_SUB_CHANNEL_NAME, true, 150 },
				{ BCcgTOMetadata.PROTOCOL_ACCOUNTING_PROTOCOL_ACCOUNTING_DEFINITION_FLAT_ITEM_OTO.OPE_CODE, true, 150 },
				{ BCcgTOMetadata.PROTOCOL_ACCOUNTING_PROTOCOL_ACCOUNTING_DEFINITION_FLAT_ITEM_OTO.EOTP_CODE, true, 220 },
				{ BCcgTOMetadata.PROTOCOL_ACCOUNTING_PROTOCOL_ACCOUNTING_DEFINITION_FLAT_ITEM_OTO.VALID_SINCE, true, 120 },
				{ BCcgTOMetadata.PROTOCOL_ACCOUNTING_PROTOCOL_ACCOUNTING_DEFINITION_FLAT_ITEM_OTO.VALID_UNTIL, true, 120 },
				{ BCcgTOMetadata.PROTOCOL_ACCOUNTING_PROTOCOL_ACCOUNTING_DEFINITION_FLAT_ITEM_OTO.STATE, true, 150 },
				{ BCcgTOMetadata.PROTOCOL_ACCOUNTING_PROTOCOL_ACCOUNTING_DEFINITION_FLAT_ITEM_OTO.INCONSISTENT, true, 150 }

		};
		convertToFields(fields, fieldArray);
		return gridConfig;
	}

	private static BCiGridConfigurationOTO createDefaultProtocolMassOperationCreationDefinitionsConfiguration() {

		BCigdGridConfigurationOTO gridConfig = createConfiguration(
				"Protocol mass operation creation descriptor definitions - default configuration",
				BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_CREATION_DESCRIPTOR_ITEM_OTO.CUSTOMER_NATIONAL_IDENT,
				BCnSortType.DESC);

		List<BCiGridConfigFieldOTO> fields = new ArrayList<>();
		gridConfig.setFields(fields);

		Object[][] fieldArray = new Object[][] {
				{ BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_CREATION_DESCRIPTOR_ITEM_OTO.CUSTOMER_NATIONAL_IDENT, true, 150 },
				{ BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_CREATION_DESCRIPTOR_ITEM_OTO.CUSTOMER_NAME, true, 150 },
				{ BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_CREATION_DESCRIPTOR_ITEM_OTO.PROMO_CODES, true, 150 },
				{ BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_CREATION_DESCRIPTOR_ITEM_OTO.TCO_CODE, true, 150 },
				{ BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_CREATION_DESCRIPTOR_ITEM_OTO.CASH_CCB_CODE, true, 150 },
				{ BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_CREATION_DESCRIPTOR_ITEM_OTO.LEASER_CCB_CODE, true, 150 },
				{ BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_CREATION_DESCRIPTOR_ITEM_OTO.PROTOCOL_OWNER_AREA_NAME, true, 150 },
				{ BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_CREATION_DESCRIPTOR_ITEM_OTO.DATA_CONSISTENCY_STATE, true, 150 },
				{ BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_CREATION_DESCRIPTOR_ITEM_OTO.PROTOCOL_VALID_SINCE, true, 150 },
				{ BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_CREATION_DESCRIPTOR_ITEM_OTO.PROTOCOL_VALID_UNTIL, true, 150 },
				{ BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_CREATION_DESCRIPTOR_ITEM_OTO.OPERATION_TYPE, true, 150 },
				{ BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_CREATION_DESCRIPTOR_ITEM_OTO.PROTOCOL_STATE, true, 150 },
				{ BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_CREATION_DESCRIPTOR_ITEM_OTO.PROTOCOL_CODE, true, 150 },
				{ BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_CREATION_DESCRIPTOR_ITEM_OTO.PROTOCOL_DEALER_ACCESS_TYPE, true, 150 },
				{ BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_CREATION_DESCRIPTOR_ITEM_OTO.DEALER_NUMBERS, true, 150 },
				{ BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_CREATION_DESCRIPTOR_ITEM_OTO.LEASERS, true, 150 },
				{ BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_CREATION_DESCRIPTOR_ITEM_OTO.MESSAGE, true, 150 }
		};
		convertToFields(fields, fieldArray);
		return gridConfig;
	}

	private static BCiGridConfigurationOTO createDefaultProtocolMassOperationDefinitionsConfiguration() {

		BCigdGridConfigurationOTO gridConfig = createConfiguration(
				"Protocol mass operation items definitions - default configuration",
				BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MASS_OPERATION_ITEM_OTO.OPERATION_STATE_CHANGE_AT,
				BCnSortType.DESC);

		List<BCiGridConfigFieldOTO> fields = new ArrayList<>();
		gridConfig.setFields(fields);

		Object[][] fieldArray = new Object[][] {
				{ BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MASS_OPERATION_ITEM_OTO.MARKET_NAME, true, 110 },
				{ BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MASS_OPERATION_ITEM_OTO.MANDANTS, true, 110 },
				{ BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MASS_OPERATION_ITEM_OTO.OPERATION_GROUP_TYPE, true, 150 },
				{ BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MASS_OPERATION_ITEM_OTO.OPERATION_TYPE, true, 200 },
				{ BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MASS_OPERATION_ITEM_OTO.PROMO_CODES, true, 170 },
				{ BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MASS_OPERATION_ITEM_OTO.PROTOCOL_BASE_CONDITION_NAME, true, 200 },
				{ BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MASS_OPERATION_ITEM_OTO.OPERATION_NAME, true, 260 },
				{ BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MASS_OPERATION_ITEM_OTO.OPERATION_STATE, true, 140 },
				{ BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MASS_OPERATION_ITEM_OTO.PROTOCOL_COUNT, true, 130 },
				{ BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MASS_OPERATION_ITEM_OTO.PROTOCOL_WITH_ERRORS_COUNT, true, 130 },
				{ BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MASS_OPERATION_ITEM_OTO.PROTOCOL_WITH_EXECUTION_ERROR_COUNT, true, 150 },
				{ BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MASS_OPERATION_ITEM_OTO.PROTOCOL_WITH_WARNINGS_COUNT, true, 130 },
				{ BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MASS_OPERATION_ITEM_OTO.CREATED_AT, true, 100 },
				{ BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MASS_OPERATION_ITEM_OTO.CREATED_BY_USER_NAME, true, 160 },
				{ BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MASS_OPERATION_ITEM_OTO.CHANGED_AT, true, 100 },
				{ BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MASS_OPERATION_ITEM_OTO.CHANGED_BY_USER_NAME, true, 160 },
				{ BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MASS_OPERATION_ITEM_OTO.OPERATION_STATE_CHANGE_AT, true, 150 },
				{ BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MASS_OPERATION_ITEM_OTO.OPERATION_STATE_CHANGED_BY_USER_NAME, true, 150 },
				{ BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MASS_OPERATION_ITEM_OTO.EXECUTED_AT, true, 120 },
				{ BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MASS_OPERATION_ITEM_OTO.EXECUTED_BY_USER_NAME, true, 150 },
				{ BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MASS_OPERATION_ITEM_OTO.DOCUMENT_ID, true, 150 },
				{ BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MASS_OPERATION_ITEM_OTO.PROTOCOL_MASS_OPERATION_ID, true, 150 }
		};
		convertToFields(fields, fieldArray);
		return gridConfig;
	}

	private static BCiGridConfigurationOTO createDefaultProtocolMassOperationDescriptorDefinitionsConfiguration() {

		BCigdGridConfigurationOTO gridConfig = createConfiguration(
				"Protocol mass operation decriptor items definitions - default configuration",
				BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_OPERATION_DESCRIPTOR_ITEM_OTO.PROTOCOL_CODE,
				BCnSortType.DESC);

		List<BCiGridConfigFieldOTO> fields = new ArrayList<>();
		gridConfig.setFields(fields);

		Object[][] fieldArray = new Object[][] {
				{ BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_OPERATION_DESCRIPTOR_ITEM_OTO.PROTOCOL_CODE, true, 150 },
				{ BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_OPERATION_DESCRIPTOR_ITEM_OTO.CUSTOMER_NATIONAL_IDENT, true, 150 },
				{ BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_OPERATION_DESCRIPTOR_ITEM_OTO.CUSTOMER_NAME, true, 150 },
				{ BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_OPERATION_DESCRIPTOR_ITEM_OTO.OPERATION_TYPE, true, 150 }
		};
		convertToFields(fields, fieldArray);
		return gridConfig;
	}

	private static BCiGridConfigurationOTO createDefaultProtocolModificationDescriptorDefinitionsConfiguration() {
		BCigdGridConfigurationOTO gridConfig = createConfiguration(
				"Protocol modification decriptor items definitions - default configuration",
				BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MODIFICATION_DESCRIPTOR_ITEM_OTO.PROTOCOL_CODE,
				BCnSortType.DESC);

		List<BCiGridConfigFieldOTO> fields = new ArrayList<>();
		gridConfig.setFields(fields);

		Object[][] fieldArray = new Object[][] {
				{ BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MODIFICATION_DESCRIPTOR_ITEM_OTO.IS_SELECTED, true, 100 },
				{ BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MODIFICATION_DESCRIPTOR_ITEM_OTO.MARKET_NAME, true, 100 },
				{ BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MODIFICATION_DESCRIPTOR_ITEM_OTO.MANDANT, true, 100 },
				{ BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MODIFICATION_DESCRIPTOR_ITEM_OTO.CUSTOMER_NATIONAL_IDENT, true, 150 },
				{ BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MODIFICATION_DESCRIPTOR_ITEM_OTO.CUSTOMER_LEGAL_NAME, true, 220 },
				{ BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MODIFICATION_DESCRIPTOR_ITEM_OTO.PROTOCOL_CODE, true, 150 },
				{ BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MODIFICATION_DESCRIPTOR_ITEM_OTO.IS_CAR_MODEL_OVERLAPPING, true, 150 },
				{ BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MODIFICATION_DESCRIPTOR_ITEM_OTO.DATA_CONSISTENCY_STATE, true, 150 },
				{ BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MODIFICATION_DESCRIPTOR_ITEM_OTO.MESSAGE, true, 150 },
				{ BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MODIFICATION_DESCRIPTOR_ITEM_OTO.EXECUTION_STATE, true, 150 },
				{ BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MODIFICATION_DESCRIPTOR_ITEM_OTO.PROMO_CODES, true, 100 },
				{ BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MODIFICATION_DESCRIPTOR_ITEM_OTO.VALID_SINCE, true, 120 },
				{ BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MODIFICATION_DESCRIPTOR_ITEM_OTO.VALID_UNTIL, true, 120 },
				{ BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MODIFICATION_DESCRIPTOR_ITEM_OTO.PROTOCOL_STATE, true, 150 },
				{ BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MODIFICATION_DESCRIPTOR_ITEM_OTO.PROTOCOL_SALES_TYPE, true, 150 },
				{ BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MODIFICATION_DESCRIPTOR_ITEM_OTO.PROTOCOL_LEVEL, true, 150 },
				{ BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MODIFICATION_DESCRIPTOR_ITEM_OTO.PROTOCOL_TYPE_NAME, true, 220 },
				{ BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MODIFICATION_DESCRIPTOR_ITEM_OTO.ADDED_AT, true, 120 },
				{ BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MODIFICATION_DESCRIPTOR_ITEM_OTO.ADDED_BY_USER_NAME, true, 160 },
				{ BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MODIFICATION_DESCRIPTOR_ITEM_OTO.PROTOCOL_VALIDITY_CHANGE_TYPE, true, 150 },
				{ BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MODIFICATION_DESCRIPTOR_ITEM_OTO.IS_FINANCIAL_APPROVAL, true, 90 },
				{ BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MODIFICATION_DESCRIPTOR_ITEM_OTO.IS_PROFITABILITY_STUDY, true, 90 },
				{ BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MODIFICATION_DESCRIPTOR_ITEM_OTO.ESTIMATED_RBCV_PERCENTAGE, true, 90 }
		};
		convertToFields(fields, fieldArray);
		return gridConfig;
	}

//	private static BCiGridConfigurationOTO createDefaultProtocolModificationDescriptorDefinitionsConfiguration() {
//		BCigdGridConfigurationOTO gridConfig = createConfiguration(
//				"Protocol modification decriptor items definitions - default configuration",
//				BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MODIFICATION_DESCRIPTOR_ITEM_OTO.PROTOCOL_CODE,
//				BCnSortType.DESC);
//
//		List<BCiGridConfigFieldOTO> fields = new ArrayList<>();
//		gridConfig.setFields(fields);
//
//		Object[][] fieldArray = new Object[][] {
//				{ BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MODIFICATION_DESCRIPTOR_ITEM_OTO.IS_SELECTED, true, 100 },
//				{ BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MODIFICATION_DESCRIPTOR_ITEM_OTO.MARKET_NAME, true, 100 },
//				{ BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MODIFICATION_DESCRIPTOR_ITEM_OTO.MANDANT, true, 100 },
//				{ BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MODIFICATION_DESCRIPTOR_ITEM_OTO.CUSTOMER_NATIONAL_IDENT, true, 150 },
//				{ BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MODIFICATION_DESCRIPTOR_ITEM_OTO.CUSTOMER_LEGAL_NAME, true, 220 },
//				{ BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MODIFICATION_DESCRIPTOR_ITEM_OTO.PROTOCOL_CODE, true, 150 },
//				{ BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MODIFICATION_DESCRIPTOR_ITEM_OTO.PROMO_CODES, true, 100 },
//				{ BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MODIFICATION_DESCRIPTOR_ITEM_OTO.VALID_SINCE, true, 120 },
//				{ BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MODIFICATION_DESCRIPTOR_ITEM_OTO.VALID_UNTIL, true, 120 },
//				{ BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MODIFICATION_DESCRIPTOR_ITEM_OTO.PROTOCOL_STATE, true, 150 },
//				{ BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MODIFICATION_DESCRIPTOR_ITEM_OTO.PROTOCOL_SALES_TYPE, true, 150 },
//				{ BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MODIFICATION_DESCRIPTOR_ITEM_OTO.PROTOCOL_LEVEL, true, 150 },
//				{ BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MODIFICATION_DESCRIPTOR_ITEM_OTO.PROTOCOL_TYPE_NAME, true, 220 },
//				{ BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MODIFICATION_DESCRIPTOR_ITEM_OTO.ADDED_AT, true, 120 },
//				{ BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MODIFICATION_DESCRIPTOR_ITEM_OTO.ADDED_BY_USER_NAME, true, 160 },
//				{ BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MODIFICATION_DESCRIPTOR_ITEM_OTO.IS_CAR_MODEL_OVERLAPPING, true, 150 },
//				{ BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MODIFICATION_DESCRIPTOR_ITEM_OTO.PROTOCOL_VALIDITY_CHANGE_TYPE, true, 150 },
//				{ BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MODIFICATION_DESCRIPTOR_ITEM_OTO.DATA_CONSISTENCY_STATE, true, 150 },
//				{ BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MODIFICATION_DESCRIPTOR_ITEM_OTO.MESSAGE, true, 150 },
//				{ BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MODIFICATION_DESCRIPTOR_ITEM_OTO.IS_FINANCIAL_APPROVAL, true, 90 },
//				{ BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MODIFICATION_DESCRIPTOR_ITEM_OTO.IS_PROFITABILITY_STUDY, true, 90 },
//				{ BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MODIFICATION_DESCRIPTOR_ITEM_OTO.ESTIMATED_RBCV_PERCENTAGE, true, 90 }
// 		};
//		convertToFields(fields, fieldArray);
//		return gridConfig;
//	}

	private static BCiGridConfigurationOTO createDefaultAvailableProtocolMassModificationProtocolGridConfiguration() {
		BCigdGridConfigurationOTO gridConfig = createConfiguration(
				"Available protocol mass modification protocol - default configuration",
				BCcgFacadeTOMetadata.PROTOCOL_MASSOPERATION_AVAILABLE_PROTOCOL_MASS_MODIFICATION_PROTOCOL_ITEM_OTO.PROTOCOL_CODE,
				BCnSortType.DESC);

		List<BCiGridConfigFieldOTO> fields = new ArrayList<>();
		gridConfig.setFields(fields);

		Object[][] fieldArray = new Object[][] {
				{ BCcgFacadeTOMetadata.PROTOCOL_MASSOPERATION_AVAILABLE_PROTOCOL_MASS_MODIFICATION_PROTOCOL_ITEM_OTO.IS_SELECTED, true, 100 },
				{ BCcgFacadeTOMetadata.PROTOCOL_MASSOPERATION_AVAILABLE_PROTOCOL_MASS_MODIFICATION_PROTOCOL_ITEM_OTO.MANDANT, true, 100 },
				{
						BCcgFacadeTOMetadata.PROTOCOL_MASSOPERATION_AVAILABLE_PROTOCOL_MASS_MODIFICATION_PROTOCOL_ITEM_OTO.CUSTOMER_NATIONAL_IDENT,
						true, 150
				},
				{
						BCcgFacadeTOMetadata.PROTOCOL_MASSOPERATION_AVAILABLE_PROTOCOL_MASS_MODIFICATION_PROTOCOL_ITEM_OTO.CUSTOMER_LEGAL_NAME, true,
						220
				},
				{ BCcgFacadeTOMetadata.PROTOCOL_MASSOPERATION_AVAILABLE_PROTOCOL_MASS_MODIFICATION_PROTOCOL_ITEM_OTO.PROTOCOL_CODE, true, 150 },
				{ BCcgFacadeTOMetadata.PROTOCOL_MASSOPERATION_AVAILABLE_PROTOCOL_MASS_MODIFICATION_PROTOCOL_ITEM_OTO.PROMO_CODES, true, 100 },
				{ BCcgFacadeTOMetadata.PROTOCOL_MASSOPERATION_AVAILABLE_PROTOCOL_MASS_MODIFICATION_PROTOCOL_ITEM_OTO.VALID_SINCE, true, 120 },
				{ BCcgFacadeTOMetadata.PROTOCOL_MASSOPERATION_AVAILABLE_PROTOCOL_MASS_MODIFICATION_PROTOCOL_ITEM_OTO.VALID_UNTIL, true, 120 },
				{ BCcgFacadeTOMetadata.PROTOCOL_MASSOPERATION_AVAILABLE_PROTOCOL_MASS_MODIFICATION_PROTOCOL_ITEM_OTO.PROTOCOL_STATE, true, 120 },
				{ BCcgFacadeTOMetadata.PROTOCOL_MASSOPERATION_AVAILABLE_PROTOCOL_MASS_MODIFICATION_PROTOCOL_ITEM_OTO.OWNER_USER_NAME, true, 160 },
				{
						BCcgFacadeTOMetadata.PROTOCOL_MASSOPERATION_AVAILABLE_PROTOCOL_MASS_MODIFICATION_PROTOCOL_ITEM_OTO.PROTOCOL_TYPE_NAME, true, 220
				},
				{
						BCcgFacadeTOMetadata.PROTOCOL_MASSOPERATION_AVAILABLE_PROTOCOL_MASS_MODIFICATION_PROTOCOL_ITEM_OTO.PROTOCOL_SALES_TYPE, true,
						150
				},
				{ BCcgFacadeTOMetadata.PROTOCOL_MASSOPERATION_AVAILABLE_PROTOCOL_MASS_MODIFICATION_PROTOCOL_ITEM_OTO.PROTOCOL_LEVEL, true, 150 },
				{ BCcgFacadeTOMetadata.PROTOCOL_MASSOPERATION_AVAILABLE_PROTOCOL_MASS_MODIFICATION_PROTOCOL_ITEM_OTO.PROTOCOL_LEVEL, true, 150 },
				{ BCcgFacadeTOMetadata.PROTOCOL_MASSOPERATION_AVAILABLE_PROTOCOL_MASS_MODIFICATION_PROTOCOL_ITEM_OTO.CONFIDENTIAL, true, 100 },
				{ BCcgFacadeTOMetadata.PROTOCOL_MASSOPERATION_AVAILABLE_PROTOCOL_MASS_MODIFICATION_PROTOCOL_ITEM_OTO.CHANGED_AT, true, 120 },
				{
						BCcgFacadeTOMetadata.PROTOCOL_MASSOPERATION_AVAILABLE_PROTOCOL_MASS_MODIFICATION_PROTOCOL_ITEM_OTO.CHANGED_BY_USER_NAME, true,
						160
				},
				{ BCcgFacadeTOMetadata.PROTOCOL_MASSOPERATION_AVAILABLE_PROTOCOL_MASS_MODIFICATION_PROTOCOL_ITEM_OTO.INVALID_REASONS, true, 220 }
		};
		convertToFields(fields, fieldArray);
		return gridConfig;
	}

	//createDefaultProtocolMassModificationCarModelGridConfiguration
	private static BCiGridConfigurationOTO createDefaultProtocolMassModificationCarModelGridConfiguration() {
		BCigdGridConfigurationOTO gridConfig = createConfiguration(
				"Available protocol mass modification protocol - default configuration",
				BCcgFacadeTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_ITEM_OTO.CAR_MODEL_CODE,
				BCnSortType.DESC);

		List<BCiGridConfigFieldOTO> fields = new ArrayList<>();
		gridConfig.setFields(fields);

		Object[][] fieldArray = new Object[][] {
				{ BCcgFacadeTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_ITEM_OTO.CAR_MODEL_CODE, true, 200 },
				{ BCcgFacadeTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_ITEM_OTO.CAR_MODEL_NAME, true, 200 },
				{ BCcgFacadeTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_ITEM_OTO.DISCOUNT_BASIS_TYPE, true, 200 },
				{ BCcgFacadeTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_ITEM_OTO.DISCOUNT, true, 140 },
				{ BCcgFacadeTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_ITEM_OTO.CAR_MODEL_UPDATE_RULE, true, 220 },

		};
		convertToFields(fields, fieldArray);
		return gridConfig;
	}

	private static BCiGridConfigurationOTO createDefaultScoringGroupDefinitionsConfiguration() {

		BCigdGridConfigurationOTO gridConfig = createConfiguration(
				"Scoring group - default configuration",
				BCcgTOMetadata.PROTOCOL_SCORING_SCORING_GROUP_ITEM_OTO.SCORING_GROUP_CODE,
				BCnSortType.DESC);

		List<BCiGridConfigFieldOTO> fields = new ArrayList<>();
		gridConfig.setFields(fields);

		Object[][] fieldArray = new Object[][] {
				{ BCcgTOMetadata.PROTOCOL_SCORING_SCORING_GROUP_ITEM_OTO.MARKET_NAME, true, 150 },
				{ BCcgTOMetadata.PROTOCOL_SCORING_SCORING_GROUP_ITEM_OTO.SCORING_GROUP_CODE, true, 150 },
				{ BCcgTOMetadata.PROTOCOL_SCORING_SCORING_GROUP_ITEM_OTO.SCORING_GROUP_NAME, true, 150 },
				{ BCcgTOMetadata.PROTOCOL_SCORING_SCORING_GROUP_ITEM_OTO.MANDANT, true, 150 },
				{ BCcgTOMetadata.PROTOCOL_SCORING_SCORING_GROUP_ITEM_OTO.CAR_MODEL_SET_CODE, true, 120 },
				{ BCcgTOMetadata.PROTOCOL_SCORING_SCORING_GROUP_ITEM_OTO.CAR_MODEL_SET_NAME, true, 200 },
				{ BCcgTOMetadata.PROTOCOL_SCORING_SCORING_GROUP_ITEM_OTO.PROTOCOL_TYPE_COUNT, true, 120 },
				{ BCcgTOMetadata.PROTOCOL_SCORING_SCORING_GROUP_ITEM_OTO.VALID_SINCE, true, 120 },
				{ BCcgTOMetadata.PROTOCOL_SCORING_SCORING_GROUP_ITEM_OTO.VALID_UNTIL, true, 120 },
				{ BCcgTOMetadata.PROTOCOL_SCORING_SCORING_GROUP_ITEM_OTO.AUTOMATIC_SCORING_ALLOWED, true, 180 },
				{ BCcgTOMetadata.PROTOCOL_SCORING_SCORING_GROUP_ITEM_OTO.DEFAULT_PROTOCOL_VALIDITY_TYPE, true, 180 },
				{ BCcgTOMetadata.PROTOCOL_SCORING_SCORING_GROUP_ITEM_OTO.STATE, true, 100 },
				{ BCcgTOMetadata.PROTOCOL_SCORING_SCORING_GROUP_ITEM_OTO.CREATED_AT, true, 120 },
				{ BCcgTOMetadata.PROTOCOL_SCORING_SCORING_GROUP_ITEM_OTO.CREATED_BY_USER_NAME, true, 160 },
				{ BCcgTOMetadata.PROTOCOL_SCORING_SCORING_GROUP_ITEM_OTO.CHANGED_AT, true, 120 },
				{ BCcgTOMetadata.PROTOCOL_SCORING_SCORING_GROUP_ITEM_OTO.CHANGED_BY_USER_NAME, true, 160 },
		};
		convertToFields(fields, fieldArray);
		return gridConfig;
	}

	private static BCiGridConfigurationOTO createDefaultScoringGroupCarModelGridConfiguration() {

		BCigdGridConfigurationOTO gridConfig = createConfiguration(
				"Scoring group Car Model Grid - default configuration",
				BCcgTOMetadata.PROTOCOL_SCORING_SCORING_GROUP_CAR_MODEL_ITEM_OTO.CAR_MODEL_CODE,
				BCnSortType.DESC);

		List<BCiGridConfigFieldOTO> fields = new ArrayList<>();
		gridConfig.setFields(fields);

		Object[][] fieldArray = new Object[][] {
				{ BCcgTOMetadata.PROTOCOL_SCORING_SCORING_GROUP_CAR_MODEL_ITEM_OTO.CAR_MODEL_CODE, true, 250 },
				{ BCcgTOMetadata.PROTOCOL_SCORING_SCORING_GROUP_CAR_MODEL_ITEM_OTO.CAR_MODEL_NAME, true, 250 },

		};
		convertToFields(fields, fieldArray);
		return gridConfig;
	}

	private static BCiGridConfigurationOTO createDefaultScoringKpiValueGridConfiguration() {

		BCigdGridConfigurationOTO gridConfig = createConfiguration(
				"Scoring KPI Value Grid - default configuration",
				BCcgTOMetadata.PROTOCOL_SCORING_SCORING_KPI_VALUE_ITEM_OTO.MARKET_NAME,
				BCnSortType.ASC);

		List<BCiGridConfigSortOTO> sorts = new ArrayList<>();

		BCigdGridConfigSortOTO sortByPointType = new BCcgdGridConfigSortOTO();
		sortByPointType.setName(BCcgTOMetadata.PROTOCOL_SCORING_SCORING_KPI_VALUE_ITEM_OTO.SCORING_KPI_TYPE);
		sortByPointType.setType(BCnSortType.ASC);
		sorts.add(sortByPointType);

		BCigdGridConfigSortOTO sortByFrom = new BCcgdGridConfigSortOTO();
		sortByFrom.setName(BCcgTOMetadata.PROTOCOL_SCORING_SCORING_KPI_VALUE_ITEM_OTO.VOLUME_FROM);
		sortByFrom.setType(BCnSortType.ASC);
		sorts.add(sortByFrom);

		List<BCiGridConfigFieldOTO> fields = new ArrayList<>();
		gridConfig.setFields(fields);

		Object[][] fieldArray = new Object[][] {
				{ BCcgTOMetadata.PROTOCOL_SCORING_SCORING_KPI_VALUE_ITEM_OTO.MARKET_NAME, true, 140 },
				{ BCcgTOMetadata.PROTOCOL_SCORING_SCORING_KPI_VALUE_ITEM_OTO.SCORING_KPI_TYPE, true, 200 },
				{ BCcgTOMetadata.PROTOCOL_SCORING_SCORING_KPI_VALUE_ITEM_OTO.VOLUME_FROM, true, 160 },
				{ BCcgTOMetadata.PROTOCOL_SCORING_SCORING_KPI_VALUE_ITEM_OTO.VOLUME_TO, true, 160 },
				{ BCcgTOMetadata.PROTOCOL_SCORING_SCORING_KPI_VALUE_ITEM_OTO.POINTS, true, 160 }
		};
		convertToFields(fields, fieldArray);
		return gridConfig;
	}

	private static BCiGridConfigurationOTO createDefaultFinanceApprovalTypeAuthorizationUserItemDefinitionsConfiguration() {

		BCigdGridConfigurationOTO gridConfig = createConfiguration(
				"Finance approval type authorization user items definitions - default configuration",
				BCcgTOMetadata.FINANCE_APPROVAL_TYPE_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_USER_ITEM_OTO.LAST_NAME,
				BCnSortType.DESC);

		List<BCiGridConfigFieldOTO> fields = new ArrayList<>();
		gridConfig.setFields(fields);

		Object[][] fieldArray = new Object[][] {
				{ BCcgTOMetadata.FINANCE_APPROVAL_TYPE_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_USER_ITEM_OTO.LAST_NAME, true, 160 },
				{ BCcgTOMetadata.FINANCE_APPROVAL_TYPE_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_USER_ITEM_OTO.FIRST_NAME, true, 160 },
				{ BCcgTOMetadata.FINANCE_APPROVAL_TYPE_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_USER_ITEM_OTO.MARKET_NAME, true, 200 },
				{
						BCcgTOMetadata.FINANCE_APPROVAL_TYPE_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_USER_ITEM_OTO.CONFIDENTIAL_DATA_ACCESSIBLE, true, 140
				},
		};
		convertToFields(fields, fieldArray);
		return gridConfig;
	}

	private static BCiGridConfigurationOTO createDefaultProtocolModificationDescriptorCarModelConfiguration() {

		BCigdGridConfigurationOTO gridConfig = createConfiguration(
				"Protocol Modification Descriptor Car Model - default configuration",
				BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MODIFICATION_DESCRIPTOR_CAR_MODEL_ITEM_OTO.ORIGINAL_CAR_MODEL_CODE,
				BCnSortType.DESC);

		List<BCiGridConfigFieldOTO> fields = new ArrayList<>();
		gridConfig.setFields(fields);

		Object[][] fieldArray = new Object[][] {
				{ BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MODIFICATION_DESCRIPTOR_CAR_MODEL_ITEM_OTO.ORIGINAL_CAR_MODEL_CODE, true, 140 },
				{ BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MODIFICATION_DESCRIPTOR_CAR_MODEL_ITEM_OTO.ORIGINAL_CAR_MODEL_NAME, true, 140 },
				{ BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MODIFICATION_DESCRIPTOR_CAR_MODEL_ITEM_OTO.REPLACING_CAR_MODEL_CODE, true, 140 },
				{ BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MODIFICATION_DESCRIPTOR_CAR_MODEL_ITEM_OTO.REPLACING_CAR_MODEL_NAME, true, 140 },
				{ BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MODIFICATION_DESCRIPTOR_CAR_MODEL_ITEM_OTO.CAR_MODEL_UPDATE_RULE, true, 140 }
		};
		convertToFields(fields, fieldArray);
		return gridConfig;
	}

	//createDefaultAvailableFinancialApprovalConfiguration
	private static BCiGridConfigurationOTO createDefaultAvailableFinancialApprovalConfiguration() {

		BCigdGridConfigurationOTO gridConfig = createConfiguration(
				"Available Financial Approval - default configuration",
				BCcgTOMetadata.FINANCE_APPROVAL_AVAILABLE_FINANCIAL_APPROVAL_ITEM_OTO.CHANGED_AT,
				BCnSortType.DESC);

		List<BCiGridConfigFieldOTO> fields = new ArrayList<>();
		gridConfig.setFields(fields);

		Object[][] fieldArray = new Object[][] {
				{ BCcgTOMetadata.FINANCE_APPROVAL_AVAILABLE_FINANCIAL_APPROVAL_ITEM_OTO.CUSTOMER_NATIONAL_IDENT, true, 160 },
				{ BCcgTOMetadata.FINANCE_APPROVAL_AVAILABLE_FINANCIAL_APPROVAL_ITEM_OTO.CUSTOMER_LEGAL_NAME, true, 240 },
				{ BCcgTOMetadata.FINANCE_APPROVAL_AVAILABLE_FINANCIAL_APPROVAL_ITEM_OTO.FINANCIAL_APPROVAL_CODE, true, 160 },
				{ BCcgTOMetadata.FINANCE_APPROVAL_AVAILABLE_FINANCIAL_APPROVAL_ITEM_OTO.PROTOCOL_CODE, true, 160 },
				{ BCcgTOMetadata.FINANCE_APPROVAL_AVAILABLE_FINANCIAL_APPROVAL_ITEM_OTO.PROFITABILITY_STUDY_CODE, true, 220 },
				{ BCcgTOMetadata.FINANCE_APPROVAL_AVAILABLE_FINANCIAL_APPROVAL_ITEM_OTO.CHANGED_AT, true, 100 },
				{ BCcgTOMetadata.FINANCE_APPROVAL_AVAILABLE_FINANCIAL_APPROVAL_ITEM_OTO.CHANGED_BY_USER_NAME, true, 180 }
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

	private static BCigdGridConfigurationOTO createConfiguration(
			String aGridConfigurationName,
			String aDefaultSortFieldName,
			BCnSortType aDefaultSortType) {

		BCigdGridConfigurationOTO gridConfigurationOTO = createEmptyConfiguration();
		gridConfigurationOTO.setName(aGridConfigurationName);

		// add active descending by default
		List<BCiGridConfigSortOTO> sorts = new ArrayList<>();
		BCigdGridConfigSortOTO sort = new BCcgdGridConfigSortOTO();
		sort.setName(aDefaultSortFieldName);
		sort.setType(aDefaultSortType);
		sorts.add(sort);
		gridConfigurationOTO.setSort(sorts);

		return gridConfigurationOTO;
	}

	private static BCiGridConfigurationOTO createDefaultSalesAreaConfiguration() {

		BCigdGridConfigurationOTO gridConfig = createConfiguration(
				"Sales area default configuration",
				BCcgTOMetadata.ADMIN_SALESAREA_SALES_AREA_ITEM_OTO.SALES_AREA_NAME,
				BCnSortType.ASC);

		List<BCiGridConfigFieldOTO> fields = new ArrayList<>();
		gridConfig.setFields(fields);

		Object[][] fieldArray = new Object[][] {
				{ BCcgTOMetadata.ADMIN_SALESAREA_SALES_AREA_ITEM_OTO.MARKET_NAME, true, 120 },
				{ BCcgTOMetadata.ADMIN_SALESAREA_SALES_AREA_ITEM_OTO.MANDANT, true, 150 },
				{ BCcgTOMetadata.ADMIN_SALESAREA_SALES_AREA_ITEM_OTO.SALES_AREA_CODE, true, 160 },
				{ BCcgTOMetadata.ADMIN_SALESAREA_SALES_AREA_ITEM_OTO.SALES_AREA_NAME, true, 160 },
				{ BCcgTOMetadata.ADMIN_SALESAREA_SALES_AREA_ITEM_OTO.RESPONSIBLE_USER_NAME, true, 250 },
				{ BCcgTOMetadata.ADMIN_SALESAREA_SALES_AREA_ITEM_OTO.BUSINESS_TYPE, true, 120 },
				{ BCcgTOMetadata.ADMIN_SALESAREA_SALES_AREA_ITEM_OTO.REGION_CODE, true, 150 },
				{ BCcgTOMetadata.ADMIN_SALESAREA_SALES_AREA_ITEM_OTO.REGION_NAME, true, 180 },
				{ BCcgTOMetadata.ADMIN_SALESAREA_SALES_AREA_ITEM_OTO.IS_DEFAULT, true, 120 },
				{ BCcgTOMetadata.ADMIN_SALESAREA_SALES_AREA_ITEM_OTO.VALID_UNTIL, true, 160 },
				{ BCcgTOMetadata.ADMIN_SALESAREA_SALES_AREA_ITEM_OTO.DEALER_SALES_AREA_NAMES, true, 160 },
				{ BCcgTOMetadata.ADMIN_SALESAREA_SALES_AREA_ITEM_OTO.ZONE_MANAGER_SALES_AREA_NAME, true, 160 },
				{ BCcgTOMetadata.ADMIN_SALESAREA_SALES_AREA_ITEM_OTO.F2M_LEASER_SALES_AREA_NAME, true, 160 }
		};
		convertToFields(fields, fieldArray);
		return gridConfig;
	}

}
