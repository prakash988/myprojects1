package com.bcpraha.prj.psafs.bl.common.system;

import java.util.Arrays;
import java.util.Collection;
import java.util.Set;
import java.util.stream.Collectors;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;

/**
 * <p>
 * Title: {@link BCnEmailTemplateType}
 * </p>
 * <p>
 * Description: financial approval email type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 19.09.2022 13:43
 */
@PlEnum(generateConstants = true)
public enum BCnEmailTemplateType implements BCiPersistentItem<String>, BCiLocalizedEnumItem {

	/* @formatter:off */
	FINANCIAL_APPROVAL_NATIONAL_VALIDATION("FANV", "FinancialApprovalNationalValidation", BCrgPSAFSBundle.FINANCE_ENUM_FINANCIALAPPROVALEMAILTYPE_FINANCIALAPPROVALNA, null, BCnEmailTemplateContext.FINANCIAL_APPROVAL),
	FINANCIAL_APPROVAL_INTERNATIONAL_VALIDATION("FAIV", "FinancialApprovalInternationalValidation", BCrgPSAFSBundle.FINANCE_ENUM_FINANCIALAPPROVALEMAILTYPE_FINANCIALAPPROVALIN, null, BCnEmailTemplateContext.FINANCIAL_APPROVAL),
	FINANCIAL_APPROVAL_VALIDATION_ADDITIONAL("FAVA", "FinancialApprovalValidationAdditional", BCrgPSAFSBundle.FINANCE_ENUM_FINANCIALAPPROVALEMAILTYPE_FINANCIALAPPROVALVA, null, BCnEmailTemplateContext.FINANCIAL_APPROVAL),
	FINANCIAL_APPROVAL_CANCELLATION("FAC", "FinancialApprovalCancellation", BCrgPSAFSBundle.FINANCE_ENUM_FINANCIALAPPROVALEMAILTYPE_FINANCIALAPPROVALCA, null, BCnEmailTemplateContext.FINANCIAL_APPROVAL),
	FINANCIAL_APPROVAL_APPROVED("FAA", "FinancialApprovalApproved", BCrgPSAFSBundle.FINANCE_ENUM_FINANCIALAPPROVALEMAILTYPE_FINANCIALAPPROVALAP, null, BCnEmailTemplateContext.FINANCIAL_APPROVAL),
	FINANCIAL_APPROVAL_REJECTED("FAR", "FinancialApprovalRejected", BCrgPSAFSBundle.FINANCE_ENUM_FINANCIALAPPROVALEMAILTYPE_FINANCIALAPPROVALRE, null, BCnEmailTemplateContext.FINANCIAL_APPROVAL),
	FINANCIAL_APPROVAL_REQUEST_CREATION("FARC", "FinancialApprovalRequestCreation", BCrgPSAFSBundle.FINANCE_ENUM_FINANCIALAPPROVALEMAILTYPE_FINANCIALAPPROVALRE1, null, BCnEmailTemplateContext.FINANCIAL_APPROVAL),
	FINANCIAL_APPROVAL_PENDING_AUTHORIZATION("FAPA", "FinancialApprovalPendingAuthorization", BCrgPSAFSBundle.FINANCE_ENUM_FINANCIALAPPROVALEMAILTYPE_FINANCIALAPPROVALPE, null, BCnEmailTemplateContext.FINANCIAL_APPROVAL),

	FINANCIAL_APPROVAL_CONFIDENTIAL_NATIONAL_VALIDATION("FACNV", "FinancialApprovalNationalValidation", BCrgPSAFSBundle.FINANCE_ENUM_FINANCIALAPPROVALEMAILTYPE_FINANCIALAPPROVALCO, FINANCIAL_APPROVAL_NATIONAL_VALIDATION, BCnEmailTemplateContext.FINANCIAL_APPROVAL_CONFIDENTIAL),
	FINANCIAL_APPROVAL_CONFIDENTIAL_INTERNATIONAL_VALIDATION("FACIV", "FinancialApprovalInternationalValidation", BCrgPSAFSBundle.FINANCE_ENUM_FINANCIALAPPROVALEMAILTYPE_FINANCIALAPPROVALCO1 , FINANCIAL_APPROVAL_INTERNATIONAL_VALIDATION, BCnEmailTemplateContext.FINANCIAL_APPROVAL_CONFIDENTIAL),
	FINANCIAL_APPROVAL_CONFIDENTIAL_VALIDATION_ADDITIONAL("FACVA", "FinancialApprovalValidationAdditional",  BCrgPSAFSBundle.FINANCE_ENUM_FINANCIALAPPROVALEMAILTYPE_FINANCIALAPPROVALCO2 , FINANCIAL_APPROVAL_VALIDATION_ADDITIONAL, BCnEmailTemplateContext.FINANCIAL_APPROVAL_CONFIDENTIAL),
	FINANCIAL_APPROVAL_CONFIDENTIAL_CANCELLATION("FACC", "FinancialApprovalCancellation",  BCrgPSAFSBundle.FINANCE_ENUM_FINANCIALAPPROVALEMAILTYPE_FINANCIALAPPROVALCO3 , FINANCIAL_APPROVAL_CANCELLATION, BCnEmailTemplateContext.FINANCIAL_APPROVAL_CONFIDENTIAL),
	FINANCIAL_APPROVAL_CONFIDENTIAL_APPROVED("FACA", "FinancialApprovalApproved",  BCrgPSAFSBundle.FINANCE_ENUM_FINANCIALAPPROVALEMAILTYPE_FINANCIALAPPROVALCO4 , FINANCIAL_APPROVAL_APPROVED, BCnEmailTemplateContext.FINANCIAL_APPROVAL_CONFIDENTIAL),
	FINANCIAL_APPROVAL_CONFIDENTIAL_REJECTED("FACR", "FinancialApprovalRejected",  BCrgPSAFSBundle.FINANCE_ENUM_FINANCIALAPPROVALEMAILTYPE_FINANCIALAPPROVALCO5 , FINANCIAL_APPROVAL_REJECTED, BCnEmailTemplateContext.FINANCIAL_APPROVAL_CONFIDENTIAL),
	FINANCIAL_APPROVAL_CONFIDENTIAL_REQUEST_CREATION("FACRC", "FinancialApprovalRequestCreation",  BCrgPSAFSBundle.FINANCE_ENUM_FINANCIALAPPROVALEMAILTYPE_FINANCIALAPPROVALCO6 , FINANCIAL_APPROVAL_REQUEST_CREATION, BCnEmailTemplateContext.FINANCIAL_APPROVAL_CONFIDENTIAL),
	FINANCIAL_APPROVAL_CONFIDENTIAL_PENDING_AUTHORIZATION("FACPA", "FinancialApprovalPendingAuthorization",  BCrgPSAFSBundle.FINANCE_ENUM_FINANCIALAPPROVALEMAILTYPE_FINANCIALAPPROVALCO7 , FINANCIAL_APPROVAL_PENDING_AUTHORIZATION, BCnEmailTemplateContext.FINANCIAL_APPROVAL_CONFIDENTIAL),


	CUSTOMER_PAYMENT_TERM_EXPIRATION("CPTC","CustomerPaymentTermCancellation",BCrgPSAFSBundle.SYSTEM_ENUM_EMAILTEMPLATETYPE_CUSTOMERPAYMENTTERMCANCELLATI,null, BCnEmailTemplateContext.CUSTOMER_PAYMENT_TERM),
	CUSTOMER_PAYMENT_TERM_INVALID_VAT("CPTIV","CustomerPaymentTermInvalidVat",BCrgPSAFSBundle.SYSTEM_ENUM_EMAILTEMPLATETYPE_CUSTOMERPAYMENTTERMCANCELLATI1,null, BCnEmailTemplateContext.CUSTOMER_PAYMENT_TERM),
	CUSTOMER_PAYMENT_TERM_APPROVAL_CREATION("CPTACR","CustomerPaymentTermApprovalCreation",BCrgPSAFSBundle.SYSTEM_ENUM_EMAILTEMPLATETYPE_CUSTOMERPAYMENTTERMAPPROVALCR,null, BCnEmailTemplateContext.CUSTOMER_PAYMENT_TERM),
	CUSTOMER_PAYMENT_TERM_APPROVAL_CANCELLATION("CPTACA","CustomerPaymentTermApprovalCancellation",BCrgPSAFSBundle.SYSTEM_ENUM_EMAILTEMPLATETYPE_CUSTOMERPAYMENTTERMAPPROVALCA,null, BCnEmailTemplateContext.CUSTOMER_PAYMENT_TERM),
	CUSTOMER_PAYMENT_TERM_APPROVAL_APPROVED("CPTAA","CustomerPaymentTermApprovalApproved",BCrgPSAFSBundle.SYSTEM_ENUM_EMAILTEMPLATETYPE_CUSTOMERPAYMENTTERMAPPROVALAP,null, BCnEmailTemplateContext.CUSTOMER_PAYMENT_TERM),
	CUSTOMER_PAYMENT_TERM_APPROVAL_REJECTED("CPTAR","CustomerPaymentTermApprovalRejected",BCrgPSAFSBundle.SYSTEM_ENUM_EMAILTEMPLATETYPE_CUSTOMERPAYMENTTERMAPPROVALRE,null, BCnEmailTemplateContext.CUSTOMER_PAYMENT_TERM),
	CUSTOMER_PAYMENT_TERM_APPROVAL_VALIDATION("CPTAV","CustomerPaymentTermApprovalValidation",BCrgPSAFSBundle.SYSTEM_ENUM_EMAILTEMPLATETYPE_CUSTOMERPAYMENTTERMAPPROVALVA,null, BCnEmailTemplateContext.CUSTOMER_PAYMENT_TERM),

	CUSTOMER_PAYMENT_TERM_APPROVAL_INVALID_VAT("CPTAIV","CustomerPaymentTermApprovalInvalidVat",BCrgPSAFSBundle.SYSTEM_ENUM_EMAILTEMPLATETYPE_CUSTOMERPAYMENTTERMAPPROVALIN,null, BCnEmailTemplateContext.CUSTOMER_PAYMENT_TERM);

	/* @formatter:on */

	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;
	private final BCnEmailTemplateType mainEmailType;
	private final BCnEmailTemplateContext context;

	BCnEmailTemplateType(
			String aItemCode, String aText, BCiResourceKey aLocalizationKey,
			BCnEmailTemplateType aMainEmailType, BCnEmailTemplateContext aContext) {
		itemCode = aItemCode;
		text = aText;
		localizationKey = aLocalizationKey;
		mainEmailType = aMainEmailType;
		context = aContext;
	}

	@Override
	public String getItemCode() {
		return itemCode;
	}

	@Override
	public BCiResourceKey getLocalizationKey() {
		return localizationKey;
	}

	@Override
	public String getText() {
		return text;
	}

	@Override
	public String getName() {
		return name();
	}

	/**
	 * @return main email type
	 */
	public BCnEmailTemplateType getMainEmailType() {
		return mainEmailType;
	}

	/**
	 * @return context
	 */
	public BCnEmailTemplateContext getContext() {
		return context;
	}

	/**
	 * @param aRequiredContextCollection context
	 * @return email types with given context
	 */
	public static Set<BCnEmailTemplateType> resolveEmailTypeSet(Collection<BCnEmailTemplateContext> aRequiredContextCollection) {
		return Arrays.stream(BCnEmailTemplateType.values())
				.filter(e -> aRequiredContextCollection.contains(e.getContext()))
				.collect(Collectors.toSet());
	}

	/**
	 * Finds item according to the code
	 *
	 * @param aItemCode Internal code
	 * @return type by item code
	 */
	public static BCnEmailTemplateType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnEmailTemplateType.values(), aItemCode);
	}

}