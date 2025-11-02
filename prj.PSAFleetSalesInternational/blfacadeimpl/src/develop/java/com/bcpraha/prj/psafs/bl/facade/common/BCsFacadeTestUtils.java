package com.bcpraha.prj.psafs.bl.facade.common;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.type.BCcEntityDependentDataId;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCsFacadeTestUtils}
 * </p>
 * <p>
 * Description: Facade test utilities
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev:$
 * @date 8.2.2013 11:16:26
 */
public final class BCsFacadeTestUtils {

	/**
	 * Constructs {@link BCsFacadeTestUtils}
	 */
	private BCsFacadeTestUtils() {
		super();
	}

	/**
	 * Creates language identifier
	 *
	 * @param aLanguageIdValue Value of the identifier
	 * @return language identifier
	 */
	public static BCcDataId createLanguageId(Long aLanguageIdValue) {
		BCcDataId languageId = new BCcEntityDependentDataId(aLanguageIdValue, BCcgMetadata.LSY_LANGUAGE_ENTITY.LANGUAGE_ID_ROOT_PRIMARY_KEY);
		return languageId;
	}

	/**
	 * Creates market identifier
	 *
	 * @param aMarketIdValue Value of the identifier
	 * @return market identifier
	 */
	public static BCcDataId createMarketId(Long aMarketIdValue) {
		BCcDataId mandantId = new BCcEntityDependentDataId(aMarketIdValue, BCcgMetadata.LSY_MARKET_ENTITY.MARKET_ID_ROOT_PRIMARY_KEY);
		return mandantId;
	}

	/**
	 * Creates mandant identifier
	 *
	 * @param aMandantIdValue Value of the identifier
	 * @return mandant identifier
	 */
	public static BCcDataId createMandantId(Long aMandantIdValue) {
		BCcDataId mandantId = new BCcEntityDependentDataId(aMandantIdValue, BCcgMetadata.LSY_MANDANT_ENTITY.MANDANT_ID_ROOT_PRIMARY_KEY);
		return mandantId;
	}

	/**
	 * Creates market mandant identifier
	 *
	 * @param aMarketMandantIdValue Value of the identifier
	 * @return market mandant identifier
	 */
	public static BCcDataId createMarketMandantId(Long aMarketMandantIdValue) {
		BCcDataId marketMandantId = new BCcEntityDependentDataId(
				aMarketMandantIdValue,
				BCcgMetadata.LSY_MARKET_MANDANT_ENTITY.MARKET_MANDANT_ID_ROOT_PRIMARY_KEY);
		return marketMandantId;
	}

	/**
	 * Creates system configuration identifier
	 *
	 * @param aSystemConfigurationIdValue Value of the identifier
	 * @return system configuration identifier
	 */
	public static BCcDataId createSystemConfigurationId(Long aSystemConfigurationIdValue) {
		BCcDataId systemConfigurationId = new BCcEntityDependentDataId(
				aSystemConfigurationIdValue,
				BCcgMetadata.DSY_SYSTEM_CONFIGURATION_ENTITY.SYSTEM_CONFIGURATION_ID_ROOT_PRIMARY_KEY);
		return systemConfigurationId;
	}

	/**
	 * Creates external system configuration identifier
	 *
	 * @param aExternalSystemConfigurationIdValue Value of the identifier
	 * @return external system configuration identifier
	 */
	public static BCcDataId createExternalSystemConfigurationId(Long aExternalSystemConfigurationIdValue) {
		BCcDataId externalSystemConfigurationId = new BCcEntityDependentDataId(
				aExternalSystemConfigurationIdValue,
				BCcgMetadata.LSY_EXTERNAL_SYSTEM_CONFIGURATION_ENTITY.EXTERNAL_SYSTEM_CONFIGURATION_ID_ROOT_PRIMARY_KEY);
		return externalSystemConfigurationId;
	}

	/**
	 * Creates user identifier
	 *
	 * @param aUserIdValue Value of the identifier
	 * @return user identifier
	 */
	public static BCcDataId createUserId(Long aUserIdValue) {
		BCcDataId userId = new BCcEntityDependentDataId(aUserIdValue, BCcgMetadata.DSY_USER_ENTITY.USER_ID_ROOT_PRIMARY_KEY);
		return userId;
	}

	/**
	 * Creates user role identifier
	 *
	 * @param aUserRoleIdValue Value of the identifier
	 * @return user role identifier
	 */
	public static BCcDataId createUserRoleId(Long aUserRoleIdValue) {
		BCcDataId userRoleId = new BCcEntityDependentDataId(aUserRoleIdValue, BCcgMetadata.DSY_USER_ROLE_ENTITY.USER_ROLE_ID_ROOT_PRIMARY_KEY);
		return userRoleId;
	}

	/**
	 * Creates document identifier
	 *
	 * @param aDocumentIdValue Value of the identifier
	 * @return document identifier
	 */
	public static BCcDataId createDocumentId(Long aDocumentIdValue) {
		BCcDataId documentId = new BCcEntityDependentDataId(
				aDocumentIdValue,
				BCcgMetadata.DRE_DOCUMENT_ENTITY.DOCUMENT_ID_ROOT_PRIMARY_KEY);
		return documentId;
	}

	/**
	 * Creates resource Key identifier
	 *
	 * @param aResourceKeyIdValue Value of the identifier
	 * @return resourceKey identifier
	 */
	public static BCcDataId createResourceKeyId(Long aResourceKeyIdValue) {
		BCcDataId resourceKeyId = new BCcEntityDependentDataId(
				aResourceKeyIdValue,
				BCcgMetadata.DRE_RESOURCE_KEY_ENTITY.RESOURCE_KEY_ID_ROOT_PRIMARY_KEY);
		return resourceKeyId;
	}

	/**
	 * Creates locale identifier
	 *
	 * @param aLocaleIdValue Value of the identifier
	 * @return locale identifier
	 */
	public static BCcDataId createLocaleId(Long aLocaleIdValue) {
		BCcDataId localeId = new BCcEntityDependentDataId(
				aLocaleIdValue,
				BCcgMetadata.LSY_LOCALE_ENTITY.LOCALE_ID_ROOT_PRIMARY_KEY);
		return localeId;
	}

	/**
	 * Creates benefit identifier
	 *
	 * @param aBenefitIdValue Value of the identifier
	 * @return benefit identifier
	 */
	public static BCcDataId createBenefitId(Long aBenefitIdValue) {
		BCcDataId benefitId = new BCcEntityDependentDataId(
				aBenefitIdValue,
				BCcgMetadata.DSY_BENEFIT_ENTITY.BENEFIT_ID_ROOT_PRIMARY_KEY);
		return benefitId;
	}

	/**
	 * Creates kam district identifier
	 *
	 * @param aKamDistrictIdValue Value of the identifier
	 * @return kam district identifier
	 */
	public static BCcDataId createKamDistrictId(Long aKamDistrictIdValue) {
		BCcDataId kamDistrictId = new BCcEntityDependentDataId(
				aKamDistrictIdValue,
				BCcgMetadata.LSY_KAM_DISTRICT_ENTITY.KAM_DISTRICT_ID_ROOT_PRIMARY_KEY);
		return kamDistrictId;
	}

	/**
	 * Creates sales area identifier
	 *
	 * @param aSalesAreaIdValue Value of the identifier
	 * @return sales area identifier
	 */
	public static BCcDataId createSalesAreaId(Long aSalesAreaIdValue) {
		BCcDataId salesAreaId = new BCcEntityDependentDataId(
				aSalesAreaIdValue,
				BCcgMetadata.LSY_SALES_AREA_ENTITY.SALES_AREA_ID_ROOT_PRIMARY_KEY);
		return salesAreaId;
	}

	/**
	 * Creates central account id
	 *
	 * @param aCentralAccountIdValue id value
	 * @return central account id
	 */
	public static BCcDataId createCentralAccountId(Long aCentralAccountIdValue) {
		BCcDataId centralAccountId = new BCcEntityDependentDataId(
				aCentralAccountIdValue,
				BCcgMetadata.DSY_CENTRAL_ACCOUNT_ENTITY.CENTRAL_ACCOUNT_ID_ROOT_PRIMARY_KEY);
		return centralAccountId;
	}

	/**
	 * Creates salutation identifier
	 *
	 * @param aSalutationIdValue Value of the identifier
	 * @return salutation identifier
	 */
	public static BCcDataId createSalutationId(Long aSalutationIdValue) {
		BCcDataId salutationId = new BCcEntityDependentDataId(
				aSalutationIdValue,
				BCcgMetadata.LSY_SALUTATION_ENTITY.SALUTATION_ID_ROOT_PRIMARY_KEY);
		return salutationId;
	}

	/**
	 * Creates system message identifier
	 *
	 * @param aSystemMessageIdValue Value of the identifier
	 * @return system message identifier
	 */
	public static BCcDataId createSystemMessageId(Long aSystemMessageIdValue) {
		BCcDataId systemMessageId = new BCcEntityDependentDataId(
				aSystemMessageIdValue,
				BCcgMetadata.LSY_SYSTEM_MESSAGE_ENTITY.SYSTEM_MESSAGE_ID_ROOT_PRIMARY_KEY);
		return systemMessageId;
	}

	/**
	 * Creates country identifier
	 *
	 * @param aCountryIdValue Value of the identifier
	 * @return country identifier
	 */
	public static BCcDataId createCountryId(Long aCountryIdValue) {
		BCcDataId countryId = new BCcEntityDependentDataId(aCountryIdValue, BCcgMetadata.LSY_COUNTRY_ENTITY.COUNTRY_ID_ROOT_PRIMARY_KEY);
		return countryId;
	}

	/**
	 * Creates dealer identifier
	 *
	 * @param aDealerIdValue Value of the identifier
	 * @return dealer identifier
	 */
	public static BCcDataId createDealerId(Long aDealerIdValue) {
		BCcDataId dealerId = new BCcEntityDependentDataId(aDealerIdValue, BCcgMetadata.DSY_DEALER_ENTITY.DEALER_ID_ROOT_PRIMARY_KEY);
		return dealerId;
	}

	/**
	 * Creates dealer person identifier
	 *
	 * @param aDealerPersonIdValue Value of the identifier
	 * @return dealer person identifier
	 */
	public static BCcDataId createDealerPersonId(Long aDealerPersonIdValue) {
		BCcDataId dealerPersonId = new BCcEntityDependentDataId(
				aDealerPersonIdValue,
				BCcgMetadata.DSY_DEALER_PERSON_ENTITY.DEALER_PERSON_ID_ROOT_PRIMARY_KEY);
		return dealerPersonId;
	}

	/**
	 * Creates customer identifier
	 *
	 * @param aCustomerIdValue Value of the identifier
	 * @return customer identifier
	 */
	public static BCcDataId createCustomerId(Long aCustomerIdValue) {
		BCcDataId customerId = new BCcEntityDependentDataId(aCustomerIdValue, BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_ID_ROOT_PRIMARY_KEY);
		return customerId;
	}

	/**
	 * Creates ApplicationVersion identifier
	 *
	 * @param aApplicationVersionId Value of the identifier
	 * @return ApplicationVersion identifier
	 */
	public static BCcDataId createApplicationVersionId(Long aApplicationVersionId) {
		BCcDataId applicationVersionId = new BCcEntityDependentDataId(
				aApplicationVersionId,
				BCcgMetadata.DSY_SECURITY_ACTION_ENTITY.APPLICATION_VERSION_ID_ROOT_PRIMARY_KEY);
		return applicationVersionId;
	}

	/**
	 * Creates customer branch identifier
	 *
	 * @param aCustomerBranchIdValue Value of the identifier
	 * @return customer branch identifier
	 */
	public static BCcDataId createCustomerBranchId(Long aCustomerBranchIdValue) {
		BCcDataId customerBranchId = new BCcEntityDependentDataId(
				aCustomerBranchIdValue, BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_BRANCH_ID_ROOT_PRIMARY_KEY);
		return customerBranchId;
	}

	/**
	 * Creates customer origin identifier
	 *
	 * @param aCustomerOriginIdValue Value of the identifier
	 * @return customer origin identifier
	 */
	public static BCcDataId createCustomerOriginId(Long aCustomerOriginIdValue) {
		BCcDataId customerOriginId = new BCcEntityDependentDataId(
				aCustomerOriginIdValue, BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_ORIGIN_ID_ROOT_PRIMARY_KEY);
		return customerOriginId;
	}

	/**
	 * Creates customer interest group identifier
	 *
	 * @param aCustomerInterestGroupIdValue Value of the identifier
	 * @return system message identifier
	 */
	public static BCcDataId createCustomerInterestGroupId(Long aCustomerInterestGroupIdValue) {
		BCcDataId customerInterestGroupId = new BCcEntityDependentDataId(
				aCustomerInterestGroupIdValue,
				BCcgMetadata.LCU_CUSTOMER_INTEREST_GROUP_ENTITY.CUSTOMER_INTEREST_GROUP_ID_ROOT_PRIMARY_KEY);
		return customerInterestGroupId;
	}

	/**
	 * Creates customer interest identifier
	 *
	 * @param aCustomerInterestIdValue Value of the identifier
	 * @return system message identifier
	 */
	public static BCcDataId createCustomerInterestId(Long aCustomerInterestIdValue) {
		BCcDataId customerInterestId = new BCcEntityDependentDataId(
				aCustomerInterestIdValue,
				BCcgMetadata.LCU_CUSTOMER_INTEREST_ENTITY.CUSTOMER_INTEREST_ID_ROOT_PRIMARY_KEY);
		return customerInterestId;
	}

	/**
	 * Creates customer rrdi number id
	 *
	 * @param aCustomerRrdiNumberIdValue id value
	 * @return id
	 */
	public static BCcDataId createCustomerRrdiNumberId(Long aCustomerRrdiNumberIdValue) {
		BCcDataId customerRrdiNumberId = new BCcEntityDependentDataId(
				aCustomerRrdiNumberIdValue,
				BCcgMetadata.DCU_CUSTOMER_RRDI_NUMBER_ENTITY.CUSTOMER_RRDI_NUMBER_ID_ROOT_PRIMARY_KEY);
		return customerRrdiNumberId;
	}

	/**
	 * Creates customer DVLA identifier
	 *
	 * @param aCustomerDvlaIdValue Value of the identifier
	 * @return system message identifier
	 */
	public static BCcDataId createCustomerDvlaId(Long aCustomerDvlaIdValue) {
		BCcDataId customerDvlaId = new BCcEntityDependentDataId(
				aCustomerDvlaIdValue,
				BCcgMetadata.DCU_CUSTOMER_DVLA_ENTITY.CUSTOMER_DVLA_ID_ROOT_PRIMARY_KEY);
		return customerDvlaId;
	}

	/**
	 * Creates customer person identifier
	 *
	 * @param aCustomerPersonIdValue Value of the identifier
	 * @return customer person identifier
	 */
	public static BCcDataId createCustomerPersonId(Long aCustomerPersonIdValue) {
		BCcDataId customerPersonId = new BCcEntityDependentDataId(
				aCustomerPersonIdValue,
				BCcgMetadata.DCU_CUSTOMER_PERSON_ENTITY.CUSTOMER_PERSON_ID_ROOT_PRIMARY_KEY);
		return customerPersonId;
	}

	/**
	 * Creates customer payment term identifier
	 *
	 * @param aCustomerPaymentTermIdValue Value of the identifier
	 * @return customer payment term identifier
	 */
	public static BCcDataId createCustomerPaymentTermId(Long aCustomerPaymentTermIdValue) {
		BCcDataId customerPaymentTermId = new BCcEntityDependentDataId(
				aCustomerPaymentTermIdValue,
				BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_ENTITY.CUSTOMER_PAYMENT_TERM_ID_ROOT_PRIMARY_KEY);
		return customerPaymentTermId;
	}

	/**
	 * Creates customer payment term approval identifier
	 *
	 * @param aCustomerPaymentTermApprovalIdValue Value of the identifier
	 * @return customer payment term identifier
	 */
	public static BCcDataId createCustomerPaymentTermApprovalId(Long aCustomerPaymentTermApprovalIdValue) {
		BCcDataId customerPaymentTermId = new BCcEntityDependentDataId(
				aCustomerPaymentTermApprovalIdValue,
				BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_APPROVAL_ENTITY.CUSTOMER_PAYMENT_TERM_APPROVAL_ID_ROOT_PRIMARY_KEY);
		return customerPaymentTermId;
	}

	/**
	 * Creates promo code group identifier
	 *
	 * @param aPromoCodeGroupIdValue Value of the identifier
	 * @return promo code group identifier
	 */
	public static BCcDataId createPromoCodeGroupId(Long aPromoCodeGroupIdValue) {
		BCcDataId promoCodeGroupId = new BCcEntityDependentDataId(
				aPromoCodeGroupIdValue,
				BCcgMetadata.DPR_PROMO_CODE_GROUP_ENTITY.PROMO_CODE_GROUP_ID_ROOT_PRIMARY_KEY);
		return promoCodeGroupId;
	}

	/**
	 * Creates promo code identifier
	 *
	 * @param aPromoCodeIdValue Value of the identifier
	 * @return promo code identifier
	 */
	public static BCcDataId createPromoCodeId(Long aPromoCodeIdValue) {
		BCcDataId promoCodeId = new BCcEntityDependentDataId(
				aPromoCodeIdValue,
				BCcgMetadata.DPR_PROMO_CODE_ENTITY.PROMO_CODE_ID_ROOT_PRIMARY_KEY);
		return promoCodeId;
	}

	/**
	 * Creates sub sub channel identifier
	 *
	 * @param aSubSubChannelIdValue Value of the identifier
	 * @return sub sub channel identifier
	 */
	public static BCcDataId createSubSubChannelId(Long aSubSubChannelIdValue) {
		BCcDataId subSubChannelId = new BCcEntityDependentDataId(
				aSubSubChannelIdValue,
				BCcgMetadata.DPR_SUB_SUB_CHANNEL_ENTITY.SUB_SUB_CHANNEL_ID_ROOT_PRIMARY_KEY);
		return subSubChannelId;
	}

	/**
	 * Creates protocol type identifier
	 *
	 * @param aProtocolTypeIdValue Value of the identifier
	 * @return protocol type identifier
	 */
	public static BCcDataId createProtocolTypeId(Long aProtocolTypeIdValue) {
		BCcDataId protocolTypeId = new BCcEntityDependentDataId(
				aProtocolTypeIdValue,
				BCcgMetadata.DPR_PROTOCOL_TYPE_ENTITY.PROTOCOL_TYPE_ID_ROOT_PRIMARY_KEY);
		return protocolTypeId;
	}

	/**
	 * Creates protocol base condition identifier
	 *
	 * @param aProtocolBaseConditionIdValue Value of the identifier
	 * @return protocol base condition identifier
	 */
	public static BCcDataId createProtocolBaseConditionId(Long aProtocolBaseConditionIdValue) {
		BCcDataId protocolBaseConditionId = new BCcEntityDependentDataId(
				aProtocolBaseConditionIdValue,
				BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_ENTITY.PROTOCOL_BASE_CONDITION_ID_ROOT_PRIMARY_KEY);
		return protocolBaseConditionId;
	}

	/**
	 * Creates protocol base condition car model identifier
	 *
	 * @param aProtocolBaseConditionCarModelIdValue Value of the identifier
	 * @return protocol base condition car model identifier
	 */
	public static BCcDataId createProtocolBaseConditionCarModelId(Long aProtocolBaseConditionCarModelIdValue) {
		BCcDataId protocolBaseConditionCarModelId = new BCcEntityDependentDataId(
				aProtocolBaseConditionCarModelIdValue,
				BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_CAR_MODEL_ENTITY.PROTOCOL_BASE_CONDITION_CAR_MODEL_ID_ROOT_PRIMARY_KEY);
		return protocolBaseConditionCarModelId;
	}

	/**
	 * Creates protocol mass operation identifier
	 *
	 * @param aProtocolMassOperationIdValue Value of identifier
	 * @return protocol mass operation identifier
	 */
	public static BCcDataId createProtocolMassOperationId(Long aProtocolMassOperationIdValue) {
		BCcDataId protocolMassOperationId = new BCcEntityDependentDataId(
				aProtocolMassOperationIdValue,
				BCcgMetadata.DPR_PROTOCOL_MASS_OPERATION_ENTITY.PROTOCOL_MASS_OPERATION_ID_ROOT_PRIMARY_KEY);
		return protocolMassOperationId;
	}

	/**
	 * Creates protocol creation descriptor id
	 *
	 * @param aProtocolCreationDescriptorIdValue id value
	 * @return protocol operation descriptor id
	 */
	public static BCcDataId createProtocolCreationDescriptorId(Long aProtocolCreationDescriptorIdValue) {
		BCcDataId protocolCreationDescriptorId = new BCcEntityDependentDataId(
				aProtocolCreationDescriptorIdValue,
				BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_ENTITY.PROTOCOL_CREATION_DESCRIPTOR_ID_ROOT_PRIMARY_KEY);
		return protocolCreationDescriptorId;
	}

	/**
	 * Creates protocol modification descriptor id
	 *
	 * @param aProtocolModificationDescriptorId protocol modification descriptor id
	 * @return protocol modification descriptor id
	 */
	public static BCcDataId createProtocolModificationDescriptorId(Long aProtocolModificationDescriptorId) {
		BCcDataId protocolModificationDescriptorId = new BCcEntityDependentDataId(
				aProtocolModificationDescriptorId,
				BCcgMetadata.DPR_PROTOCOL_MODIFICATION_DESCRIPTOR_ENTITY.PROTOCOL_MODIFICATION_DESCRIPTOR_ID_ROOT_PRIMARY_KEY);
		return protocolModificationDescriptorId;
	}

	/**
	 * Creates protocol mass modification car model id
	 *
	 * @param aProtocolModificationDescriptorId long id value
	 * @return id value
	 */
	public static BCcDataId createProtocolMassModificationCarModelId(Long aProtocolModificationDescriptorId) {
		BCcDataId protocolModificationDescriptorId = new BCcEntityDependentDataId(
				aProtocolModificationDescriptorId,
				BCcgMetadata.DPR_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_ENTITY.PROTOCOL_MASS_MODIFICATION_CAR_MODEL_ID_ROOT_PRIMARY_KEY);
		return protocolModificationDescriptorId;
	}

	/**
	 * Creates protocol authorization car model identifier
	 *
	 * @param aProtocolAuthorizationCarModelIdValue Value of the identifier
	 * @return protocol authorization car model identifier
	 */
	public static BCcDataId createProtocolAuthorizationCarModelId(Long aProtocolAuthorizationCarModelIdValue) {
		BCcDataId protocolAuthorizationCarModelId = new BCcEntityDependentDataId(
				aProtocolAuthorizationCarModelIdValue,
				BCcgMetadata.DPR_PROTOCOL_AUTHORIZATION_CAR_MODEL_ENTITY.PROTOCOL_AUTHORIZATION_CAR_MODEL_ID_ROOT_PRIMARY_KEY);
		return protocolAuthorizationCarModelId;
	}

	/**
	 * Creates protocol authorization restriction identifier
	 *
	 * @param aProtocolAuthorizationRestrictionIdValue Value of the identifier
	 * @return protocol authorization restriction identifier
	 */
	public static BCcDataId createProtocolAuthorizationRestrictionId(Long aProtocolAuthorizationRestrictionIdValue) {
		BCcDataId protocolAuthorizationRestrictionId = new BCcEntityDependentDataId(
				aProtocolAuthorizationRestrictionIdValue,
				BCcgMetadata.DPR_PROTOCOL_AUTHORIZATION_RESTRICTION_ENTITY.PROTOCOL_AUTHORIZATION_RESTRICTION_ID_ROOT_PRIMARY_KEY);
		return protocolAuthorizationRestrictionId;
	}

	/**
	 * Creates protocol identifier
	 *
	 * @param aProtocolIdValue Value of the identifier
	 * @return protocol identifier
	 */
	public static BCcDataId createProtocolId(Long aProtocolIdValue) {
		BCcDataId protocolId = new BCcEntityDependentDataId(
				aProtocolIdValue,
				BCcgMetadata.DPR_PROTOCOL_ENTITY.PROTOCOL_ID_ROOT_PRIMARY_KEY);
		return protocolId;
	}

	/**
	 * Creates protocol car model identifier
	 *
	 * @param aProtocolCarModelIdValue Value of the identifier
	 * @return protocol car model identifier
	 */
	public static BCcDataId createProtocolCarModelId(Long aProtocolCarModelIdValue) {
		BCcDataId protocolCarModelId = new BCcEntityDependentDataId(
				aProtocolCarModelIdValue,
				BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_ENTITY.PROTOCOL_CAR_MODEL_ID_ROOT_PRIMARY_KEY);
		return protocolCarModelId;
	}

	/**
	 * Creates protocol request identifier
	 *
	 * @param aProtocolRequestIdValue Value of the identifier
	 * @return protocol request identifier
	 */
	public static BCcDataId createProtocolRequestId(Long aProtocolRequestIdValue) {
		BCcDataId protocolRequestId = new BCcEntityDependentDataId(
				aProtocolRequestIdValue,
				BCcgMetadata.DPR_PROTOCOL_REQUEST_ENTITY.PROTOCOL_REQUEST_ID_ROOT_PRIMARY_KEY);
		return protocolRequestId;
	}

	/**
	 * Creates protocol request car model identifier
	 *
	 * @param aProtocolRequestCarModelIdValue Value of the identifier
	 * @return protocol request car model identifier
	 */
	public static BCcDataId createProtocolRequestCarModelId(Long aProtocolRequestCarModelIdValue) {
		BCcDataId protocolRequestCarModelId = new BCcEntityDependentDataId(
				aProtocolRequestCarModelIdValue,
				BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_ENTITY.PROTOCOL_REQUEST_CAR_MODEL_ID_ROOT_PRIMARY_KEY);
		return protocolRequestCarModelId;
	}

	/**
	 * Creates profitability study identifier
	 *
	 * @param aProfitabilityStudyIdValue Value of the identifier
	 * @return profitability study identifier
	 */
	public static BCcDataId createProfitabilityStudyId(Long aProfitabilityStudyIdValue) {
		BCcDataId profitabilityStudyId = new BCcEntityDependentDataId(
				aProfitabilityStudyIdValue,
				BCcgMetadata.DPR_PROFITABILITY_STUDY_ENTITY.PROFITABILITY_STUDY_ID_ROOT_PRIMARY_KEY);
		return profitabilityStudyId;
	}

	/**
	 * Creates financial approval id
	 *
	 * @param aFinancialApprovalId Value of the identifier
	 * @return identifier
	 */
	public static BCcDataId createFinancialApprovalId(Long aFinancialApprovalId) {
		BCcDataId financialApprovalId = new BCcEntityDependentDataId(
				aFinancialApprovalId,
				BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.FINANCIAL_APPROVAL_ID_ROOT_PRIMARY_KEY);
		return financialApprovalId;
	}

	/**
	 * Creates financial approval authorization rule id
	 *
	 * @param aFinancialApprovalAuthorizationRuleId Value of the identifier
	 * @return identifier
	 */
	public static BCcDataId createFinancialApprovalAuthorizationRuleId(Long aFinancialApprovalAuthorizationRuleId) {
		BCcDataId financialApprovalAuthorizationRuleId = new BCcEntityDependentDataId(
				aFinancialApprovalAuthorizationRuleId,
				BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_ENTITY.FINANCIAL_APPROVAL_AUTHORIZATION_RULE_ID_ROOT_PRIMARY_KEY);
		return financialApprovalAuthorizationRuleId;
	}

	/**
	 * Creates financial approval authorization group id
	 *
	 * @param aFinancialApprovalAuthorizationGroupId Value of the identifier
	 * @return identifier
	 */
	public static BCcDataId createFinancialApprovalAuthorizationGroupId(Long aFinancialApprovalAuthorizationGroupId) {
		BCcDataId financialApprovalAuthorizationGroupId = new BCcEntityDependentDataId(
				aFinancialApprovalAuthorizationGroupId,
				BCcgMetadata.LFA_FINANCIAL_APPROVAL_AUTHORIZATION_GROUP_ENTITY.FINANCIAL_APPROVAL_AUTHORIZATION_GROUP_ID_ROOT_PRIMARY_KEY);
		return financialApprovalAuthorizationGroupId;
	}

	/**
	 * Creates financial approval customer category id
	 *
	 * @param aFinancialApprovalCustomerCategoryId Value of the identifier
	 * @return identifier
	 */
	public static BCcDataId createFinancialApprovalCustomerCategoryId(Long aFinancialApprovalCustomerCategoryId) {
		BCcDataId financialApprovalCustomerCategoryId = new BCcEntityDependentDataId(
				aFinancialApprovalCustomerCategoryId,
				BCcgMetadata.LFA_FINANCIAL_APPROVAL_CUSTOMER_CATEGORY_ENTITY.FINANCIAL_APPROVAL_CUSTOMER_CATEGORY_ID_ROOT_PRIMARY_KEY);
		return financialApprovalCustomerCategoryId;
	}

	/**
	 * Creates financial approval car segment id
	 *
	 * @param aFinancialApprovalCarSegmentId Value of the identifier
	 * @return identifier
	 */
	public static BCcDataId createFinancialApprovalCarSegmentId(Long aFinancialApprovalCarSegmentId) {
		BCcDataId financialApprovalCarSegmentId = new BCcEntityDependentDataId(
				aFinancialApprovalCarSegmentId,
				BCcgMetadata.LFA_FINANCIAL_APPROVAL_CAR_SEGMENT_ENTITY.FINANCIAL_APPROVAL_CAR_SEGMENT_ID_ROOT_PRIMARY_KEY);
		return financialApprovalCarSegmentId;
	}

	/**
	 * Creates financial approval type id
	 *
	 * @param aFinancialApprovalTypeId Value of the identifier
	 * @return identifier
	 */
	public static BCcDataId createFinancialApprovalTypeId(Long aFinancialApprovalTypeId) {
		BCcDataId financialApprovalTypeId = new BCcEntityDependentDataId(
				aFinancialApprovalTypeId,
				BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_ENTITY.FINANCIAL_APPROVAL_TYPE_ID_ROOT_PRIMARY_KEY);
		return financialApprovalTypeId;
	}

	/**
	 * Creates financial approval type authorization id
	 *
	 * @param aFinancialApprovalTypeAuthorizationId Value of the identifier
	 * @return identifier
	 */
	public static BCcDataId createFinancialApprovalTypeAuthorizationId(Long aFinancialApprovalTypeAuthorizationId) {
		BCcDataId financialApprovalTypeId = new BCcEntityDependentDataId(
				aFinancialApprovalTypeAuthorizationId,
				BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_ENTITY.FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_ID_ROOT_PRIMARY_KEY);
		return financialApprovalTypeId;
	}

	/**
	 * Creates financial approval document type id
	 *
	 * @param aFinancialApprovalDocumentTypeIdValue Value of the identifier
	 * @return identifier
	 */
	public static BCcDataId createFinancialApprovalDocumentTypeId(Long aFinancialApprovalDocumentTypeIdValue) {
		BCcDataId financialApprovalDocumentTypeId = new BCcEntityDependentDataId(
				aFinancialApprovalDocumentTypeIdValue,
				BCcgMetadata.DFA_FINANCIAL_APPROVAL_DOCUMENT_TYPE_ENTITY.FINANCIAL_APPROVAL_DOCUMENT_TYPE_ID_ROOT_PRIMARY_KEY);
		return financialApprovalDocumentTypeId;
	}

	/**
	 * Creates financial approval request type id
	 *
	 * @param aFinancialApprovalRequestTypeId Value of the identifier
	 * @return identifier
	 */
	public static BCcDataId createFinancialApprovalRequestTypeId(Long aFinancialApprovalRequestTypeId) {
		BCcDataId financialApprovalRequestTypeId = new BCcEntityDependentDataId(
				aFinancialApprovalRequestTypeId,
				BCcgMetadata.DFA_FINANCIAL_APPROVAL_REQUEST_TYPE_ENTITY.FINANCIAL_APPROVAL_REQUEST_TYPE_ID_ROOT_PRIMARY_KEY);
		return financialApprovalRequestTypeId;
	}

	/**
	 * Creates financial approval email notification id
	 *
	 * @param aFinancialApprovalEmailNotificationId Value of the identifier
	 * @return identifier
	 */
	public static BCcDataId createFinancialApprovalEmailNotificationId(Long aFinancialApprovalEmailNotificationId) {
		BCcDataId financialApprovalEmailNotificationId = new BCcEntityDependentDataId(
				aFinancialApprovalEmailNotificationId,
				BCcgMetadata.DFA_FINANCIAL_APPROVAL_EMAIL_NOTIFICATION_ENTITY.FINANCIAL_APPROVAL_EMAIL_NOTIFICATION_ID_ROOT_PRIMARY_KEY);
		return financialApprovalEmailNotificationId;
	}

	/**
	 * Creates financial approval field tooltip id
	 *
	 * @param aFinancialApprovalFieldTooltipId Value of the identifier
	 * @return identifier
	 */
	public static BCcDataId createFinancialApprovalFieldTooltipId(Long aFinancialApprovalFieldTooltipId) {
		BCcDataId financialApprovalFieldTooltipId = new BCcEntityDependentDataId(
				aFinancialApprovalFieldTooltipId,
				BCcgMetadata.DFA_FINANCIAL_APPROVAL_TOOLTIP_ENTITY.FINANCIAL_APPROVAL_TOOLTIP_ID_ROOT_PRIMARY_KEY);
		return financialApprovalFieldTooltipId;
	}

	/**
	 * Creates bonus identifier
	 *
	 * @param aBonusIdValue Value of the identifier
	 * @return bonus identifier
	 */
	public static BCcDataId createBonusId(Long aBonusIdValue) {
		BCcDataId bonusId = new BCcEntityDependentDataId(aBonusIdValue, BCcgMetadata.DBO_BONUS_ENTITY.BONUS_ID_ROOT_PRIMARY_KEY);
		return bonusId;
	}

	/**
	 * Creates contact identifier
	 *
	 * @param aContactIdValue Value of the identifier
	 * @return contact identifier
	 */
	public static BCcDataId createContactId(Long aContactIdValue) {
		BCcDataId contactId = new BCcEntityDependentDataId(aContactIdValue, BCcgMetadata.DCO_CONTACT_ENTITY.CONTACT_ID_ROOT_PRIMARY_KEY);
		return contactId;
	}

	/**
	 * Creates car brand configuration identifier
	 *
	 * @param aCarBrandConfigurationIdValue Value of the identifier
	 * @return car brand configuration identifier
	 */
	public static BCcDataId createCarBrandConfigurationId(Long aCarBrandConfigurationIdValue) {
		BCcDataId carBrandConfigurationId = new BCcEntityDependentDataId(
				aCarBrandConfigurationIdValue,
				BCcgMetadata.DCA_CAR_BRAND_CONFIGURATION_ENTITY.CAR_BRAND_CONFIGURATION_ID_ROOT_PRIMARY_KEY);
		return carBrandConfigurationId;
	}

	/**
	 * Creates car brand identifier
	 *
	 * @param aCarBrandIdValue Value of the identifier
	 * @return car brand identifier
	 */
	public static BCcDataId createCarBrandId(Long aCarBrandIdValue) {
		BCcDataId carBrandId = new BCcEntityDependentDataId(
				aCarBrandIdValue,
				BCcgMetadata.LCA_CAR_BRAND_ENTITY.CAR_BRAND_ID_ROOT_PRIMARY_KEY);
		return carBrandId;
	}

	/**
	 * Creates car segment configuration identifier
	 *
	 * @param aCarSegmentConfigurationIdValue Value of the identifier
	 * @return car segment configuration identifier
	 */
	public static BCcDataId createCarSegmentConfigurationId(Long aCarSegmentConfigurationIdValue) {
		BCcDataId carSegmentConfigurationId = new BCcEntityDependentDataId(
				aCarSegmentConfigurationIdValue,
				BCcgMetadata.DCA_CAR_SEGMENT_CONFIGURATION_ENTITY.CAR_SEGMENT_CONFIGURATION_ID_ROOT_PRIMARY_KEY);
		return carSegmentConfigurationId;
	}

	/**
	 * Creates car segment identifier
	 *
	 * @param aCarSegmentIdValue Value of the identifier
	 * @return car segment identifier
	 */
	public static BCcDataId createCarSegmentId(Long aCarSegmentIdValue) {
		BCcDataId carSegmentId = new BCcEntityDependentDataId(
				aCarSegmentIdValue,
				BCcgMetadata.LCA_CAR_SEGMENT_ENTITY.CAR_SEGMENT_ID_ROOT_PRIMARY_KEY);
		return carSegmentId;
	}

	/**
	 * Creates car model set identifier
	 *
	 * @param aCarModelSetIdValue Value of the identifier
	 * @return car model set identifier
	 */
	public static BCcDataId createCarModelSetId(Long aCarModelSetIdValue) {
		BCcDataId carModelSetId = new BCcEntityDependentDataId(
				aCarModelSetIdValue,
				BCcgMetadata.LCA_CAR_MODEL_SET_ENTITY.CAR_MODEL_SET_ID_ROOT_PRIMARY_KEY);
		return carModelSetId;
	}

	/**
	 * Creates car model identifier
	 *
	 * @param aCarModelIdValue Value of the identifier
	 * @return car model identifier
	 */
	public static BCcDataId createCarModelId(Long aCarModelIdValue) {
		BCcDataId carModelId = new BCcEntityDependentDataId(
				aCarModelIdValue,
				BCcgMetadata.LCA_CAR_MODEL_ENTITY.CAR_MODEL_ID_ROOT_PRIMARY_KEY);
		return carModelId;
	}

	/**
	 * Creates car model version identifier
	 *
	 * @param aCarModelVersionIdValue Value of the identifier
	 * @return car model version identifier
	 */
	public static BCcDataId createCarModelVersionId(Long aCarModelVersionIdValue) {
		BCcDataId carModelVersionId = new BCcEntityDependentDataId(
				aCarModelVersionIdValue,
				BCcgMetadata.LCA_CAR_MODEL_VERSION_ENTITY.CAR_MODEL_VERSION_ID_ROOT_PRIMARY_KEY);
		return carModelVersionId;
	}

	/**
	 * Creates car model option identifier
	 *
	 * @param aCarModelOptionIdValue Value of the identifier
	 * @return car model option identifier
	 */
	public static BCcDataId createCarModelOptionId(Long aCarModelOptionIdValue) {
		BCcDataId carModelOptionId = new BCcEntityDependentDataId(
				aCarModelOptionIdValue,
				BCcgMetadata.LCA_CAR_MODEL_OPTION_ENTITY.CAR_MODEL_OPTION_ID_ROOT_PRIMARY_KEY);
		return carModelOptionId;
	}

	/**
	 * Creates external car line id
	 *
	 * @param aExternalCarLineIdValue Value of the identifier
	 * @return car line identifier
	 */
	public static BCcDataId createExternalCarLineId(Long aExternalCarLineIdValue) {
		BCcDataId externalCarLineId = new BCcEntityDependentDataId(
				aExternalCarLineIdValue,
				BCcgMetadata.ECA_EXTERNAL_CAR_LINE_ENTITY.EXTERNAL_CAR_LINE_ID_ROOT_PRIMARY_KEY);
		return externalCarLineId;
	}

	/**
	 * Creates external car model version id
	 *
	 * @param aExternalCarModelVersionIdValue Value of the identifier
	 * @return car model version identifier
	 */
	public static BCcDataId createExternalCarModelVersionId(Long aExternalCarModelVersionIdValue) {
		BCcDataId externalCarModelVersionId = new BCcEntityDependentDataId(
				aExternalCarModelVersionIdValue,
				BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_ENTITY.EXTERNAL_CAR_MODEL_VERSION_ID_ROOT_PRIMARY_KEY);
		return externalCarModelVersionId;
	}

	/**
	 * Creates the sale id
	 *
	 * @param aSaleIdValue Value of the identifier
	 * @return the sale identifier
	 */
	public static BCcDataId createSaleId(Long aSaleIdValue) {
		BCcDataId saleId = new BCcEntityDependentDataId(
				aSaleIdValue,
				BCcgMetadata.DSA_SALE_ENTITY.SALE_ID_ROOT_PRIMARY_KEY);
		return saleId;
	}

	/**
	 * Creates the financial approval email configuration id
	 *
	 * @param aEmailTemplateConfigurationIdValue Value of the identifier
	 * @return the financial approval email configuration identifier
	 */
	public static BCcDataId createEmailTemplateConfigurationId(Long aEmailTemplateConfigurationIdValue) {
		BCcDataId emailTemplateConfigurationId = new BCcEntityDependentDataId(
				aEmailTemplateConfigurationIdValue,
				BCcgMetadata.DSY_EMAIL_TEMPLATE_CONFIGURATION_ENTITY.EMAIL_TEMPLATE_CONFIGURATION_ID_ROOT_PRIMARY_KEY);
		return emailTemplateConfigurationId;
	}

	/**
	 * Creates the email notification configuration ID
	 *
	 * @param aEmailNotificationConfigurationIdValue Value for identifier
	 * @return the email notification configuration ID
	 */
	public static BCcDataId createEmailNotificationConfigurationId(Long aEmailNotificationConfigurationIdValue) {
		BCcDataId emailNotificationConfigurationId = new BCcEntityDependentDataId(
				aEmailNotificationConfigurationIdValue,
				BCcgMetadata.DSY_EMAIL_NOTIFICATION_CONFIGURATION_ENTITY.EMAIL_NOTIFICATION_CONFIGURATION_ID_ROOT_PRIMARY_KEY
		);
		return emailNotificationConfigurationId;
	}

	/**
	 * Creates payment term lead time identifier
	 *
	 * @param aPaymentTermLeadTimeIdValue Value of the identifier
	 * @return payment term lead time identifier
	 */
	public static BCcDataId createPaymentTermLeadTimeId(Long aPaymentTermLeadTimeIdValue) {
		BCcDataId paymentTermLeadTimeId = new BCcEntityDependentDataId(
				aPaymentTermLeadTimeIdValue,
				BCcgMetadata.LSY_PAYMENT_TERM_LEAD_TIME_ENTITY.PAYMENT_TERM_LEAD_TIME_ID_ROOT_PRIMARY_KEY);
		return paymentTermLeadTimeId;
	}

	/**
	 * Creates payment term lead time type identifier
	 *
	 * @param aPaymentTermLeadTimeTypeIdValue Value of the identifier
	 * @return payment term lead time type identifier
	 */
	public static BCcDataId createPaymentTermLeadTimeTypeId(Long aPaymentTermLeadTimeTypeIdValue) {
		BCcDataId paymentTermLeadTimeTypeId = new BCcEntityDependentDataId(
				aPaymentTermLeadTimeTypeIdValue,
				BCcgMetadata.LSY_PAYMENT_TERM_LEAD_TIME_TYPE_ENTITY.PAYMENT_TERM_LEAD_TIME_TYPE_ID_ROOT_PRIMARY_KEY);
		return paymentTermLeadTimeTypeId;
	}

	/**
	 * Creates payment term approval authorization group identifier
	 *
	 * @param aPaymentTermApprovalAuthorizationGroupIdValue Value of the identifier
	 * @return payment term approval authorization group identifier
	 */
	public static BCcDataId createPaymentTermApprovalAuthorizationGroupId(Long aPaymentTermApprovalAuthorizationGroupIdValue) {
		BCcDataId paymentTermApprovalAuthorizationGroupId = new BCcEntityDependentDataId(
				aPaymentTermApprovalAuthorizationGroupIdValue,
				BCcgMetadata.LSY_PAYMENT_TERM_APPROVAL_AUTHORIZATION_GROUP_ENTITY.PAYMENT_TERM_APPROVAL_AUTHORIZATION_GROUP_ID_ROOT_PRIMARY_KEY);
		return paymentTermApprovalAuthorizationGroupId;
	}

	/**
	 * Creates scoringKpiId identifier
	 *
	 * @param aScoringKpiId Value of the identifier
	 * @return market identifier
	 */
	public static BCcDataId createScoringKpiId(Long aScoringKpiId) {
		BCcDataId scoringKpiId = new BCcEntityDependentDataId(
				aScoringKpiId,
				BCcgMetadata.DPR_SCORING_KPI_ENTITY.SCORING_KPI_ID_ROOT_PRIMARY_KEY);
		return scoringKpiId;
	}

	/**
	 * Creates ScoringKpiValueId identifier
	 *
	 * @param aScoringKpiValueId Value of the identifier
	 * @return market identifier
	 */
	public static BCcDataId createScoringKpiValueId(Long aScoringKpiValueId) {
		BCcDataId scoringKpiValueId = new BCcEntityDependentDataId(
				aScoringKpiValueId,
				BCcgMetadata.DPR_SCORING_KPI_VALUE_ENTITY.SCORING_KPI_VALUE_ID_ROOT_PRIMARY_KEY);
		return scoringKpiValueId;
	}

	/**
	 * Creates scoring group identifier
	 *
	 * @param aScoringGroupIdValue Value of the identifier
	 * @return scoring group identifier
	 */
	public static BCcDataId createScoringGroupId(Long aScoringGroupIdValue) {
		BCcDataId scoringGroupId = new BCcEntityDependentDataId(
				aScoringGroupIdValue,
				BCcgMetadata.DPR_SCORING_GROUP_ENTITY.SCORING_GROUP_ID_ROOT_PRIMARY_KEY);
		return scoringGroupId;
	}

	/**
	 * Creates scoring group protocol type identifier
	 *
	 * @param aScoringGroupProtocolTypeIdValue Value of the identifier
	 * @return scoring group change request identifier
	 */
	public static BCcDataId createScoringGroupProtocolTypeId(Long aScoringGroupProtocolTypeIdValue) {
		BCcDataId scoringGroupProtocolTypeId = new BCcEntityDependentDataId(
				aScoringGroupProtocolTypeIdValue,
				BCcgMetadata.DPR_SCORING_GROUP_PROTOCOL_TYPE_ENTITY.SCORING_GROUP_PROTOCOL_TYPE_ID_ROOT_PRIMARY_KEY);
		return scoringGroupProtocolTypeId;
	}

	/**
	 * Creates scoring group change request identifier
	 *
	 * @param aScoringGroupChangeRequestIdValue Value of the identifier
	 * @return scoring group change request identifier
	 */
	public static BCcDataId createScoringGroupChangeRequestId(Long aScoringGroupChangeRequestIdValue) {
		BCcDataId scoringGroupChangeRequestId = new BCcEntityDependentDataId(
				aScoringGroupChangeRequestIdValue,
				BCcgMetadata.DPR_SCORING_GROUP_CHANGE_REQUEST_ENTITY.SCORING_GROUP_CHANGE_REQUEST_ID_ROOT_PRIMARY_KEY);
		return scoringGroupChangeRequestId;
	}

	/**
	 * Creates task executor identifier
	 *
	 * @param aValue value of the identifier
	 * @return task executor identifier
	 */
	public static BCcDataId createTaskExecutorId(Long aValue) {
		BCcDataId taskExecutorId = new BCcEntityDependentDataId(
				aValue,
				BCcgMetadata.DSY_TASK_EXECUTOR_ENTITY.TASK_EXECUTOR_ID_ROOT_PRIMARY_KEY);
		return taskExecutorId;
	}

}
