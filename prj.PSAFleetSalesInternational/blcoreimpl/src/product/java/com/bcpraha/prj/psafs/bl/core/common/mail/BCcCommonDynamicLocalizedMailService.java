package com.bcpraha.prj.psafs.bl.core.common.mail;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.stream.Collectors;

import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.prj.psafs.bl.common.context.BCsLocaleContextHolder;
import com.bcpraha.prj.psafs.bl.common.system.BCnEmailTemplateDynamicField;
import com.bcpraha.prj.psafs.bl.common.system.BCnEmailTemplateType;
import com.bcpraha.prj.psafs.bl.common.to.mail.BCiCommonDynamicLocalizedMailDataOTO;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoUtils;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcEmailTemplateConfigurationEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcLanguageEO;

/**
 * <p>
 * Title: {@link BCcCommonDynamicLocalizedMailService}
 * </p>
 * <p>
 * Description: Common dynamic localized mail service
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 02.06.2023 15:34
 */
public abstract class BCcCommonDynamicLocalizedMailService<T extends BCiCommonDynamicLocalizedMailDataOTO>
		extends BCcCommonLocalizedMailService<T, BCnEmailTemplateType> {

	@Override
	protected Map<String, Object> initializeParameters(T aData) {

		Map<BCnEmailTemplateDynamicField, Object> dynamicFieldValueMap = resolveDynamicFieldValueMap(aData);
		Map<String, Object> dynamicParameters = dynamicFieldValueMap.entrySet().stream().collect(Collectors.toMap(
				e -> e.getKey().getEffectiveFieldCode(),
				Map.Entry::getValue));

		BCcEmailTemplateConfigurationEO emailTemplateConfigurationEO = resolveEmailTemplateConfiguration(
				aData.getMarketCode(),
				aData.getLanguageCode(),
				aData.getEmailTemplateType());

		Map<String, Object> parameters = super.initializeParameters(aData);

		String body;
		String subject;
		if (emailTemplateConfigurationEO != null) {
			body = emailTemplateConfigurationEO.getBody();
			body = super.applyParameters(body, dynamicParameters);
			subject = emailTemplateConfigurationEO.getSubject();
		}
		else {
			body = resolveHtmlTemplateBody(
					aData.getMarketCode(),
					aData.getLanguageCode(),
					aData.getEmailTemplateType(),
					dynamicParameters);
			subject = getTemplateSubject(aData.getEmailTemplateType());
		}

		subject = super.applyParameters(subject, dynamicParameters);

		Map<String, Object> htmlTemplateBodyParameters = new HashMap<>();
		htmlTemplateBodyParameters.put("SUBJECT", subject);
		htmlTemplateBodyParameters.put("BODY", body);
		String htmlTemplateBody = super.resolveHtmlTemplateBody(
				"com/bcpraha/prj/psafs/bl/core/mail/dynamicMail_template.html",
				htmlTemplateBodyParameters);

		parameters.put("SUBJECT", subject);
		parameters.put("BODY", htmlTemplateBody);

		return parameters;
	}

	protected abstract Map<BCnEmailTemplateDynamicField, Object> resolveDynamicFieldValueMap(T aData);

	private String getTemplateSubject(BCnEmailTemplateType aEmailTemplateType) {

		BCnEmailTemplateType emailTemplateType = resolveDefaultMailTemplateType(aEmailTemplateType);

		if (BCnEmailTemplateType.FINANCIAL_APPROVAL_NATIONAL_VALIDATION.equals(emailTemplateType)) {
			return "Fleet proposal for the prospect {CUSTOMER_NAME}";
		}
		else if (BCnEmailTemplateType.FINANCIAL_APPROVAL_INTERNATIONAL_VALIDATION.equals(emailTemplateType)) {
			return "Fleet proposal for the prospect {CUSTOMER_NAME}";
		}
		else if (BCnEmailTemplateType.FINANCIAL_APPROVAL_VALIDATION_ADDITIONAL.equals(emailTemplateType)) {
			return "Notification of a Fleet {MARKET_NAME} proposal for the prospect {CUSTOMER_NAME}";
		}
		else if (BCnEmailTemplateType.FINANCIAL_APPROVAL_CANCELLATION.equals(emailTemplateType)) {
			return "Cancellation of the request {MARKET_NAME} - {CUSTOMER_NAME}";
		}
		else if (BCnEmailTemplateType.FINANCIAL_APPROVAL_APPROVED.equals(emailTemplateType)) {
			return "Prospect {CUSTOMER_NAME} positive response to your Fleet proposal";
		}
		else if (BCnEmailTemplateType.FINANCIAL_APPROVAL_REJECTED.equals(emailTemplateType)) {
			return "Negative response to your Fleet proposal for the prospect {CUSTOMER_NAME}";
		}
		else if (BCnEmailTemplateType.FINANCIAL_APPROVAL_REQUEST_CREATION.equals(emailTemplateType)) {
			return "Request for additional information for the prospect {CUSTOMER_NAME}";
		}
		else if (BCnEmailTemplateType.FINANCIAL_APPROVAL_PENDING_AUTHORIZATION.equals(emailTemplateType)) {
			return "Reminder for Financial Approval Workflow {CUSTOMER_NAME}";
		}
		else if (BCnEmailTemplateType.CUSTOMER_PAYMENT_TERM_EXPIRATION.equals(emailTemplateType)) {
			return "Info Mail - Termination";
		}
		else if (BCnEmailTemplateType.CUSTOMER_PAYMENT_TERM_INVALID_VAT.equals(emailTemplateType)) {
			return "Info Mail – VAT-ID";
		}
		else if (BCnEmailTemplateType.CUSTOMER_PAYMENT_TERM_APPROVAL_CREATION.equals(emailTemplateType)) {
			return "Info Mail – Payment Term Request";
		}
		else if (BCnEmailTemplateType.CUSTOMER_PAYMENT_TERM_APPROVAL_CANCELLATION.equals(emailTemplateType)) {
			return "Notification mail – Cancellation";
		}
		else if (BCnEmailTemplateType.CUSTOMER_PAYMENT_TERM_APPROVAL_APPROVED.equals(emailTemplateType)) {
			return "Notification mail – Approval required";
		}
		else if (BCnEmailTemplateType.CUSTOMER_PAYMENT_TERM_APPROVAL_REJECTED.equals(emailTemplateType)) {
			return "Notification mail – Rejected";
		}
		else if (BCnEmailTemplateType.CUSTOMER_PAYMENT_TERM_APPROVAL_VALIDATION.equals(emailTemplateType)) {
			return "Notification mail – Approval required";
		}
		else if (BCnEmailTemplateType.CUSTOMER_PAYMENT_TERM_APPROVAL_INVALID_VAT.equals(emailTemplateType)) {
			return "Notification mail – VAT-ID";
		}
		else {
			throw new IllegalStateException(
					"Unsupported email template type [" + emailTemplateType + "]!");
		}
	}

	private BCnEmailTemplateType resolveDefaultMailTemplateType(BCnEmailTemplateType aEmailTemplateType) {
		if (aEmailTemplateType.getMainEmailType() != null) {
			return aEmailTemplateType.getMainEmailType();
		}
		return aEmailTemplateType;
	}

	@Override
	protected String getTemplateRootDirectory(BCnEmailTemplateType aEmailTemplateType) {
		BCnEmailTemplateType emailTemplateType = resolveDefaultMailTemplateType(aEmailTemplateType);

		if (BCnEmailTemplateType.FINANCIAL_APPROVAL_NATIONAL_VALIDATION.equals(emailTemplateType)) {
			return "com/bcpraha/prj/psafs/bl/core/finance/mail/validation/national/";
		}
		else if (BCnEmailTemplateType.FINANCIAL_APPROVAL_INTERNATIONAL_VALIDATION.equals(emailTemplateType)) {
			return "com/bcpraha/prj/psafs/bl/core/finance/mail/validation/international/";
		}
		else if (BCnEmailTemplateType.FINANCIAL_APPROVAL_VALIDATION_ADDITIONAL.equals(emailTemplateType)) {
			return "com/bcpraha/prj/psafs/bl/core/finance/mail/validation/additional/";
		}
		else if (BCnEmailTemplateType.FINANCIAL_APPROVAL_CANCELLATION.equals(emailTemplateType)) {
			return "com/bcpraha/prj/psafs/bl/core/finance/mail/cancellation/";
		}
		else if (BCnEmailTemplateType.FINANCIAL_APPROVAL_APPROVED.equals(emailTemplateType)) {
			return "com/bcpraha/prj/psafs/bl/core/finance/mail/approved/";
		}
		else if (BCnEmailTemplateType.FINANCIAL_APPROVAL_REJECTED.equals(emailTemplateType)) {
			return "com/bcpraha/prj/psafs/bl/core/finance/mail/rejected/";
		}
		else if (BCnEmailTemplateType.FINANCIAL_APPROVAL_REQUEST_CREATION.equals(emailTemplateType)) {
			return "com/bcpraha/prj/psafs/bl/core/finance/mail/request/creation/";
		}
		else if (BCnEmailTemplateType.FINANCIAL_APPROVAL_PENDING_AUTHORIZATION.equals(emailTemplateType)) {
			return "com/bcpraha/prj/psafs/bl/core/finance/mail/pendingauthorization/";
		}
		else if (BCnEmailTemplateType.CUSTOMER_PAYMENT_TERM_EXPIRATION.equals(emailTemplateType)) {
			return "com/bcpraha/prj/psafs/bl/core/customer/payment/mail/expiration/";
		}
		else if (BCnEmailTemplateType.CUSTOMER_PAYMENT_TERM_INVALID_VAT.equals(emailTemplateType)) {
			return "com/bcpraha/prj/psafs/bl/core/customer/payment/mail/invalid/";
		}
		else if (BCnEmailTemplateType.CUSTOMER_PAYMENT_TERM_APPROVAL_CREATION.equals(emailTemplateType)) {
			return "com/bcpraha/prj/psafs/bl/core/customer/payment/mail/approval/creation/";
		}
		else if (BCnEmailTemplateType.CUSTOMER_PAYMENT_TERM_APPROVAL_CANCELLATION.equals(emailTemplateType)) {
			return "com/bcpraha/prj/psafs/bl/core/customer/payment/mail/approval/cancellation/";
		}
		else if (BCnEmailTemplateType.CUSTOMER_PAYMENT_TERM_APPROVAL_APPROVED.equals(emailTemplateType)) {
			return "com/bcpraha/prj/psafs/bl/core/customer/payment/mail/approval/approved/";
		}
		else if (BCnEmailTemplateType.CUSTOMER_PAYMENT_TERM_APPROVAL_REJECTED.equals(emailTemplateType)) {
			return "com/bcpraha/prj/psafs/bl/core/customer/payment/mail/approval/rejected/";
		}
		else if (BCnEmailTemplateType.CUSTOMER_PAYMENT_TERM_APPROVAL_VALIDATION.equals(emailTemplateType)) {
			return "com/bcpraha/prj/psafs/bl/core/customer/payment/mail/approval/validation/";
		}
		else if (BCnEmailTemplateType.CUSTOMER_PAYMENT_TERM_APPROVAL_INVALID_VAT.equals(emailTemplateType)) {
			return "com/bcpraha/prj/psafs/bl/core/customer/payment/mail/approval/invalid/";
		}
		else {
			throw new IllegalStateException(
					"Unsupported email template type [" + emailTemplateType + "]!");
		}
	}

	@Override
	protected String getTemplateFileName(BCnEmailTemplateType aEmailTemplateType) {
		BCnEmailTemplateType emailTemplateType = resolveDefaultMailTemplateType(aEmailTemplateType);

		if (BCnEmailTemplateType.FINANCIAL_APPROVAL_NATIONAL_VALIDATION.equals(emailTemplateType)) {
			return "financialApprovalNationalValidationNotification_template.html";
		}
		else if (BCnEmailTemplateType.FINANCIAL_APPROVAL_INTERNATIONAL_VALIDATION.equals(emailTemplateType)) {
			return "financialApprovalInternationalValidationNotification_template.html";
		}
		else if (BCnEmailTemplateType.FINANCIAL_APPROVAL_VALIDATION_ADDITIONAL.equals(emailTemplateType)) {
			return "financialApprovalValidationAdditionalNotification_template.html";
		}
		else if (BCnEmailTemplateType.FINANCIAL_APPROVAL_CANCELLATION.equals(emailTemplateType)) {
			return "financialApprovalCancellationNotification_template.html";
		}
		else if (BCnEmailTemplateType.FINANCIAL_APPROVAL_APPROVED.equals(emailTemplateType)) {
			return "financialApprovalApprovedNotification_template.html";
		}
		else if (BCnEmailTemplateType.FINANCIAL_APPROVAL_REJECTED.equals(emailTemplateType)) {
			return "financialApprovalRejectedNotification_template.html";
		}
		else if (BCnEmailTemplateType.FINANCIAL_APPROVAL_REQUEST_CREATION.equals(emailTemplateType)) {
			return "financialApprovalRequestCreationNotification_template.html";
		}
		else if (BCnEmailTemplateType.FINANCIAL_APPROVAL_PENDING_AUTHORIZATION.equals(emailTemplateType)) {
			return "financialApprovalPendingAuthorizationNotification_template.html";
		}
		else if (BCnEmailTemplateType.CUSTOMER_PAYMENT_TERM_EXPIRATION.equals(emailTemplateType)) {
			return "customerPaymentTermExpirationNotification_template.html";
		}
		else if (BCnEmailTemplateType.CUSTOMER_PAYMENT_TERM_INVALID_VAT.equals(emailTemplateType)) {
			return "customerPaymentTermInvalidationNotification_template.html";
		}
		else if (BCnEmailTemplateType.CUSTOMER_PAYMENT_TERM_APPROVAL_CREATION.equals(emailTemplateType)) {
			return "customerPaymentTermApprovalCreationNotification_template.html";
		}
		else if (BCnEmailTemplateType.CUSTOMER_PAYMENT_TERM_APPROVAL_CANCELLATION.equals(emailTemplateType)) {
			return "customerPaymentTermApprovalCancellationNotification_template.html";
		}
		else if (BCnEmailTemplateType.CUSTOMER_PAYMENT_TERM_APPROVAL_APPROVED.equals(emailTemplateType)) {
			return "customerPaymentTermApprovalApprovedNotification_template.html";
		}
		else if (BCnEmailTemplateType.CUSTOMER_PAYMENT_TERM_APPROVAL_REJECTED.equals(emailTemplateType)) {
			return "customerPaymentTermApprovalRejectedNotification_template.html";
		}
		else if (BCnEmailTemplateType.CUSTOMER_PAYMENT_TERM_APPROVAL_VALIDATION.equals(emailTemplateType)) {
			return "customerPaymentTermApprovalValidationNotification_template.html";
		}
		else if (BCnEmailTemplateType.CUSTOMER_PAYMENT_TERM_APPROVAL_INVALID_VAT.equals(emailTemplateType)) {
			return "customerPaymentTermApprovalInvalidationNotification_template.html";
		}
		else {
			throw new IllegalStateException(
					"Unsupported email template type [" + emailTemplateType + "]!");
		}
	}

	@Override
	public BCiTemplateLanguageContext getTemplateLanguageContext(
			String aTemplateMarketCode,
			String aTemplateLanguageCode,
			BCnEmailTemplateType aEmailTemplateType) {

		BCcEmailTemplateConfigurationEO emailTemplateConfigurationEO = resolveEmailTemplateConfiguration(
				aTemplateMarketCode,
				aTemplateLanguageCode,
				aEmailTemplateType);

		if (emailTemplateConfigurationEO != null) {
			return createTemplateLanguageContext(aTemplateMarketCode, aTemplateLanguageCode);
		}
		return super.getTemplateLanguageContext(aTemplateMarketCode, aTemplateLanguageCode, aEmailTemplateType);
	}

	private BCcEmailTemplateConfigurationEO resolveEmailTemplateConfiguration(
			String aMarketCode,
			String aLanguageCode,
			BCnEmailTemplateType aFinancialApprovalEmailType) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcEmailTemplateConfigurationEO emailTemplateConfigurationEO = systemDAO.findEmailTemplateConfiguration(
				aMarketCode,
				aLanguageCode,
				aFinancialApprovalEmailType);
		if (emailTemplateConfigurationEO != null) {
			return emailTemplateConfigurationEO;
		}

		emailTemplateConfigurationEO = systemDAO.findEmailTemplateConfiguration(
				null,
				aLanguageCode,
				aFinancialApprovalEmailType);
		return emailTemplateConfigurationEO;
	}

	protected Locale resolveLocale(String aLanguageCode) {

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
		BCcLanguageEO languageEO = systemDAO.findLanguageByIso2Code(aLanguageCode);
		Locale locale = languageEO != null ? BCsCommonDaoUtils.resolveLocale(languageEO) : null;
		if (locale == null) {
			locale = BCsLocaleContextHolder.getLocale();
		}
		return locale;
	}

	protected String resolveLinkText(Locale aLocale, String aUrl, BCiResourceKey aUrlTextResourceKey) {
		if (aUrl.isEmpty()) {
			return aUrl;
		}

		String urlText = BCsLocalizator.getText(aUrlTextResourceKey, aLocale);

		return "<a href=\"" + aUrl + "\">" + urlText + "</a>";
	}

}
