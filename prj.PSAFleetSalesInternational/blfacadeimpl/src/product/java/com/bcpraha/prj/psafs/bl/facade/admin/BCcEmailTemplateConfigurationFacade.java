package com.bcpraha.prj.psafs.bl.facade.admin;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.LockMode;
import org.jsoup.Jsoup;
import org.jsoup.safety.Safelist;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.bcpraha.common.common.BCcgdKeyValueOTO;
import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.spring.common.async.BCiCommonAsyncProcessTaskExecutor;
import com.bcpraha.common.spring.security.access.Authorize;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.common.util.exception.BCxLocalizableException;
import com.bcpraha.prj.psafs.bl.common.BCsCommonConsts;
import com.bcpraha.prj.psafs.bl.common.grid.BCnEmailTemplateConfigurationGridViewType;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;
import com.bcpraha.prj.psafs.bl.common.system.BCnEmailTemplateContext;
import com.bcpraha.prj.psafs.bl.common.system.BCnEmailTemplateDynamicField;
import com.bcpraha.prj.psafs.bl.common.system.BCnEmailTemplateType;
import com.bcpraha.prj.psafs.bl.common.to.admin.email.BCiEmailTemplateConfigurationItemOTO;
import com.bcpraha.prj.psafs.bl.common.util.BCiSimpleExportDataCommand;
import com.bcpraha.prj.psafs.bl.core.admin.BCiAdminSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.admin.BCiEmailTemplateConfigurationSecurityCondition;
import com.bcpraha.prj.psafs.bl.core.common.BCiGeneralMarketSecurityCondition;
import com.bcpraha.prj.psafs.bl.core.metadata.BCcgdActionSecurityMetadata;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.facade.admin.email.BCcEmailTemplateConfigurationTOHelper;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonFacade;
import com.bcpraha.prj.psafs.bl.facade.common.BCsFacadeValidationUtils;
import com.bcpraha.prj.psafs.bl.facade.common.EntityLock;
import com.bcpraha.prj.psafs.bl.facade.system.BCiSystemTOResolver;
import com.bcpraha.prj.psafs.bl.facade.to.admin.email.BCcgdEmailTemplateConfigurationBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.email.BCcgdEmailTemplateConfigurationDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.email.BCiChangedEmailTemplateConfigurationITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.email.BCiEmailTemplateConfigurationBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.email.BCiEmailTemplateConfigurationDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.email.BCiEmailTemplateConfigurationITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.email.BCiNewEmailTemplateConfigurationITO;
import com.bcpraha.prj.psafs.bl.facade.to.common.metadata.BCcgFacadeTOMetadata;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoConsts;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcEmailTemplateConfigurationEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcLanguageEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;

/**
 * <p>
 * Title: {@link BCcEmailTemplateConfigurationFacade}
 * </p>
 * <p>
 * Description: email template configuration facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 20.09.2022 8:44
 */
@Service
public class BCcEmailTemplateConfigurationFacade extends BCcCommonFacade implements BCiEmailTemplateConfigurationFacade {

	private static final String EMAIL_TEMPLATE_CONFIGURATION_ID_PARAM_NAME = "aEmailTemplateConfigurationId";

	@Autowired
	private BCiAdminSecurityResolver adminSecurityResolver;

	@Autowired
	private BCiSystemTOResolver systemTOResolver;

	@Autowired
	private BCcEmailTemplateConfigurationTOHelper emailConfigurationTOHelper;

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.VIEW_EMAIL_TEMPLATE_CONFIGURATION_LIST)
	public BCiEmailTemplateConfigurationBrowseViewOTO getEmailTemplateConfigurationBrowseView(BCiDataFilterITO<?> aDataFilter) {
		BCiSessionUser sessionUser = getSessionUser();

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		BCiEmailTemplateConfigurationSecurityCondition emailTemplateConfigurationSecurityCondition = adminSecurityResolver.resolveEmailTemplateConfigurationSecurityCondition(
				sessionUser, false);

		List<BCiEmailTemplateConfigurationItemOTO> emailTemplateConfigurationItemList = systemDAO.getEmailTemplateConfigurationItemList(
				emailTemplateConfigurationSecurityCondition.getMarketCondition(),
				emailTemplateConfigurationSecurityCondition.getEmailTemplateTypeCollection(),
				aDataFilter);
		Long emailTemplateConfigurationItemCount = systemDAO.getEmailTemplateConfigurationItemCount(
				emailTemplateConfigurationSecurityCondition.getMarketCondition(),
				emailTemplateConfigurationSecurityCondition.getEmailTemplateTypeCollection(),
				aDataFilter);

		BCnPermissionLevel emailTemplateConfigurationListExportPermissionLevel = adminSecurityResolver.resolveEmailTemplateConfigurationListExportPermissionLevel(
				sessionUser);
		BCnPermissionLevel emailTemplateConfigurationCreationPermissionLevel = adminSecurityResolver.resolveEmailTemplateConfigurationCreationPermissionLevel(
				sessionUser);

		BCiEmailTemplateConfigurationBrowseViewOTO emailTemplateConfigurationBrowseViewOTO = emailConfigurationTOHelper.fillEmailTemplateConfigurationBrowseViewOTO(
				new BCcgdEmailTemplateConfigurationBrowseViewOTO(),
				emailTemplateConfigurationItemList,
				emailTemplateConfigurationItemCount,
				emailTemplateConfigurationListExportPermissionLevel,
				emailTemplateConfigurationCreationPermissionLevel);

		return emailTemplateConfigurationBrowseViewOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.VIEW_EMAIL_TEMPLATE_CONFIGURATION_LIST)
	public BCiGridConfigurationOTO modifyEmailTemplateConfigurationGridConfiguration(
			BCnEmailTemplateConfigurationGridViewType aViewType,
			BCiGridConfigurationOTO aGridConfiguration) {

		return aGridConfiguration;
	}

	@Override
	@Transactional(propagation = Propagation.SUPPORTS)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.EXPORT_EMAIL_TEMPLATE_CONFIGURATION_LIST)
	public String getEmailTemplateConfigurationBrowseExportAsyncProcess(BCiExportDataFilterITO<?> aFilter) {
		String pId = getTransactionalAsyncProcessExecutor().createAsyncProcessTask(
				(BCiCommonAsyncProcessTaskExecutor.BCiAsyncProcessTaskExecutorCommand<BCcDataId>) aProcessTask -> createEmailTemplateConfigurationBrowseExport(
						aFilter,
						aProcessTask));
		return pId;
	}


	private BCcDataId createEmailTemplateConfigurationBrowseExport(
			BCiExportDataFilterITO<?> aFilter,
			BCcProcessTask<BCcDataId> aProcessTask) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		BCiEmailTemplateConfigurationSecurityCondition emailTemplateConfigurationSecurityCondition = adminSecurityResolver.resolveEmailTemplateConfigurationSecurityCondition(
				sessionUser, false);

		BCcDataId exportDocId = getDataExportExecutor().exportData(
				aFilter,
				aProcessTask,
				(BCiSimpleExportDataCommand) (filter -> systemDAO.getEmailTemplateConfigurationItemList(
						emailTemplateConfigurationSecurityCondition.getMarketCondition(),
						emailTemplateConfigurationSecurityCondition.getEmailTemplateTypeCollection(),
						filter)));

		return exportDocId;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.VIEW_EMAIL_TEMPLATE_CONFIGURATION, paramName = EMAIL_TEMPLATE_CONFIGURATION_ID_PARAM_NAME)
	public BCiEmailTemplateConfigurationDetailOTO getEmailTemplateConfigurationDetail(BCcDataId aEmailTemplateConfigurationId) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcEmailTemplateConfigurationEO emailTemplateConfigurationEO = systemDAO.getEmailTemplateConfiguration(
				aEmailTemplateConfigurationId,
				LockMode.NONE);

		BCnPermissionLevel emailTemplateConfigurationModificationPermissionLevel = adminSecurityResolver.resolveEmailTemplateConfigurationModificationPermissionLevel(
				sessionUser,
				aEmailTemplateConfigurationId);
		BCnPermissionLevel emailTemplateConfigurationDeletionPermissionLevel = adminSecurityResolver.resolveEmailTemplateConfigurationDeletionPermissionLevel(
				sessionUser,
				aEmailTemplateConfigurationId);

		BCiEmailTemplateConfigurationDetailOTO emailTemplateConfigurationDetailOTO = emailConfigurationTOHelper.fillEmailTemplateConfigurationDetailOTO(
				new BCcgdEmailTemplateConfigurationDetailOTO(),
				emailTemplateConfigurationEO,
				emailTemplateConfigurationModificationPermissionLevel,
				emailTemplateConfigurationDeletionPermissionLevel);
		return emailTemplateConfigurationDetailOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.CREATE_EMAIL_TEMPLATE_CONFIGURATION)
	public BCiEmailTemplateConfigurationDetailOTO getEmailTemplateConfigurationDetailForNew() {
		BCnPermissionLevel emailTemplateConfigurationModificationPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel emailTemplateConfigurationDeletionPermissionLevel = BCnPermissionLevel.HIDDEN;

		BCiEmailTemplateConfigurationDetailOTO emailTemplateConfigurationDetailOTO = emailConfigurationTOHelper.fillEmailTemplateConfigurationDetailOTOForNew(
				new BCcgdEmailTemplateConfigurationDetailOTO(),
				emailTemplateConfigurationModificationPermissionLevel,
				emailTemplateConfigurationDeletionPermissionLevel);
		return emailTemplateConfigurationDetailOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.CREATE_EMAIL_TEMPLATE_CONFIGURATION)
	public BCcDataId createEmailTemplateConfiguration(BCiNewEmailTemplateConfigurationITO aNewEmailTemplateConfigurationITO) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		BCcEmailTemplateConfigurationEO newEmailTemplateConfigurationEO = new BCcEmailTemplateConfigurationEO();
		updateEmailTemplateConfigurationData(
				sessionUser,
				newEmailTemplateConfigurationEO,
				aNewEmailTemplateConfigurationITO);

		newEmailTemplateConfigurationEO = systemDAO.insertEmailTemplateConfiguration(newEmailTemplateConfigurationEO);

		return newEmailTemplateConfigurationEO.getEmailTemplateConfigurationId();
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.MODIFY_EMAIL_TEMPLATE_CONFIGURATION, paramName = "aChangedEmailTemplateConfigurationITO.emailTemplateConfigurationId")
	@EntityLock(entityClass = BCcEmailTemplateConfigurationEO.class, idParamName = "aChangedEmailTemplateConfigurationITO.emailTemplateConfigurationId")
	public void modifyEmailTemplateConfiguration(BCiChangedEmailTemplateConfigurationITO aChangedEmailTemplateConfigurationITO) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		BCcEmailTemplateConfigurationEO emailTemplateConfigurationEO = systemDAO.getEmailTemplateConfiguration(
				aChangedEmailTemplateConfigurationITO.getEmailTemplateConfigurationId(),
				LockMode.PESSIMISTIC_WRITE);

		emailTemplateConfigurationEO.setChangeTimestamp(aChangedEmailTemplateConfigurationITO.getChangeTimestamp());
		updateEmailTemplateConfigurationData(
				sessionUser,
				emailTemplateConfigurationEO,
				aChangedEmailTemplateConfigurationITO);
	}

	private void updateEmailTemplateConfigurationData(
			BCiSessionUser aSessionUser,
			BCcEmailTemplateConfigurationEO aEmailTemplateConfigurationEO,
			BCiEmailTemplateConfigurationITO aEmailTemplateConfigurationITO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCiEmailTemplateConfigurationSecurityCondition emailTemplateConfigurationSecurityCondition = adminSecurityResolver.resolveEmailTemplateConfigurationSecurityCondition(
				aSessionUser, false);

		BCcDataId marketId = aEmailTemplateConfigurationITO.getMarketId();
		if (aEmailTemplateConfigurationITO.getMarketId() != null) {

			BCcMarketEO marketEO = systemDAO.getMarket(aEmailTemplateConfigurationITO.getMarketId());
			validateMarket(emailTemplateConfigurationSecurityCondition.getMarketCondition(), marketEO);
		}

		BCcMarketEO marketEO = marketId != null ? systemDAO.getMarket(marketId) : null;

		BCcLanguageEO languageEO = systemDAO.getLanguage(aEmailTemplateConfigurationITO.getLanguageId());
		if (!BCsCommonConsts.SUPPORTED_LANGUAGE_ISO2_CODE_SET.contains(languageEO.getIso2Code())) {
			throw new IllegalArgumentException("Unsupported language [" + languageEO.getIso2Code() + "]");
		}

		BCsFacadeValidationUtils.validateDuplicity(
				aEmailTemplateConfigurationEO,
				"",
				(aCode) -> systemDAO.getEmailTemplateConfigurationList(
						marketId == null ? false : null,
						marketId,
						languageEO.getLanguageId(),
						aEmailTemplateConfigurationITO.getEmailTemplateType()),
				BCrgPSAFSBundle.FINANCIALAPPROVALEMAILCONFIGURATION_FACADE_DUPLICATEDCONFIG,
				BCcgFacadeTOMetadata.ADMIN_EMAIL_EMAIL_TEMPLATE_CONFIGURATION_DETAIL_OTO.EMAIL_TEMPLATE_TYPE);

		BCcUserEO userEO = systemDAO.getUser(aSessionUser.getUserId(), LockMode.NONE);
		Date currentDate = BCsDateTimeUtils.createCurrentDate();

		String body = Jsoup.clean(aEmailTemplateConfigurationITO.getBody(), Safelist.basic());
		String bodyPlainText = Jsoup.clean(aEmailTemplateConfigurationITO.getBody(), Safelist.none());
		String subject = Jsoup.clean(aEmailTemplateConfigurationITO.getSubject(), Safelist.none());

		validateEmailConfigurationText(body);
		validateEmailConfigurationText(subject);
		validateEmailTemplateType(
				emailTemplateConfigurationSecurityCondition,
				marketEO,
				aEmailTemplateConfigurationITO.getEmailTemplateContext(),
				aEmailTemplateConfigurationITO.getEmailTemplateType());

		boolean changed = updateValue(
				aEmailTemplateConfigurationITO.getEmailTemplateType(),
				aEmailTemplateConfigurationEO.getEmailTemplateType(),
				aEmailTemplateConfigurationEO::setEmailTemplateType,
				false);
		changed = updateValue(
				marketEO,
				aEmailTemplateConfigurationEO.getMarket(),
				aEmailTemplateConfigurationEO::setMarket,
				changed);
		changed = updateValue(
				languageEO,
				aEmailTemplateConfigurationEO.getLanguage(),
				aEmailTemplateConfigurationEO::setLanguage,
				changed);
		changed = updateValue(
				aEmailTemplateConfigurationITO.getEmailTemplateType(),
				aEmailTemplateConfigurationEO.getEmailTemplateType(),
				aEmailTemplateConfigurationEO::setEmailTemplateType,
				changed);
		changed = updateValue(
				subject,
				aEmailTemplateConfigurationEO.getSubject(),
				aEmailTemplateConfigurationEO::setSubject,
				changed);
		changed = updateValue(
				body,
				aEmailTemplateConfigurationEO.getBody(),
				aEmailTemplateConfigurationEO::setBody,
				changed);
		changed = updateValue(
				bodyPlainText,
				aEmailTemplateConfigurationEO.getBodyPlainText(),
				aEmailTemplateConfigurationEO::setBodyPlainText,
				changed);

		if (aEmailTemplateConfigurationEO.getEmailTemplateConfigurationId() == null) {
			aEmailTemplateConfigurationEO.setCreatedBy(userEO);
			aEmailTemplateConfigurationEO.setCreatedAt(currentDate);
		}

		if (changed) {
			aEmailTemplateConfigurationEO.setChangedBy(userEO);
			aEmailTemplateConfigurationEO.setChangedAt(currentDate);
		}
	}

	private void validateEmailConfigurationText(String aText) {
		if (StringUtils.isEmpty(aText)) {
			return;
		}

		Pattern regex = Pattern.compile("\\{(.*?)\\}");
		Matcher regexMatcher = regex.matcher(aText);

		Set<String> supportedFields = Stream.of(BCnEmailTemplateDynamicField.values()).map(BCnEmailTemplateDynamicField::getFieldCode).collect(
				Collectors.toSet());
		List<String> invalidFieldCodeList = new ArrayList<>();
		while (regexMatcher.find()) {
			String fieldCode = regexMatcher.group();
			if (!supportedFields.contains(fieldCode)) {
				invalidFieldCodeList.add(fieldCode);
			}
		}

		if (!invalidFieldCodeList.isEmpty()) {
			String invalidCodes = String.join(";", invalidFieldCodeList);
			throw new BCxLocalizableException(BCsLocalizator.getText(
					BCrgPSAFSBundle.FINANCIALAPPROVALEMAILCONFIGURATION_FACADE_INVALIDDYNAMICFI,
					invalidCodes));
		}

	}

	private void validateEmailTemplateType(
			BCiEmailTemplateConfigurationSecurityCondition aEmailTemplateConfigurationSecurityCondition,
			BCcMarketEO aMarketEO,
			BCnEmailTemplateContext aEmailTemplateContext, BCnEmailTemplateType aEmailTemplateType) {
		List<BCnEmailTemplateType> emailTemplateTypeList = resolveSupportedEmailTemplateTypeList(
				aEmailTemplateConfigurationSecurityCondition,
				aMarketEO,
				aEmailTemplateContext);
		if (!emailTemplateTypeList.contains(aEmailTemplateType)) {
			throw new IllegalArgumentException("Invalid email template type [" + aEmailTemplateType + "]!");
		}
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.DELETE_EMAIL_TEMPLATE_CONFIGURATION, paramName = EMAIL_TEMPLATE_CONFIGURATION_ID_PARAM_NAME)
	@EntityLock(entityClass = BCcEmailTemplateConfigurationEO.class, idParamName = EMAIL_TEMPLATE_CONFIGURATION_ID_PARAM_NAME)
	public void deleteEmailTemplateConfiguration(BCcDataId aEmailTemplateConfigurationId, Long aChangeTimestamp) {
		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		BCcEmailTemplateConfigurationEO emailTemplateConfigurationEO = systemDAO.getEmailTemplateConfiguration(
				aEmailTemplateConfigurationId,
				LockMode.PESSIMISTIC_WRITE);
		systemDAO.deleteEmailTemplateConfiguration(emailTemplateConfigurationEO);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<BCcDataId, String>> getAvailableMarketList() {
		BCiGeneralMarketSecurityCondition marketSecurityCondition = adminSecurityResolver.resolveEmailTemplateConfigurationSecurityCondition(
				getSessionUser(),
				true);

		List<BCiKeyValueOTO<BCcDataId, String>> marketList = systemTOResolver.getAvailableMarketKeyValueList(
				marketSecurityCondition.getMarketCondition(),
				true);

		marketList.add(0, emailConfigurationTOHelper.createAllItemKeyValueOTO());

		return marketList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCnEmailTemplateContext> getAvailableEmailTemplateContextList(BCcDataId aMarketId) {
		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
		BCcMarketEO marketEO = aMarketId == null ? null : systemDAO.getMarket(aMarketId);

		BCiEmailTemplateConfigurationSecurityCondition emailTemplateConfigurationSecurityCondition = adminSecurityResolver.resolveEmailTemplateConfigurationSecurityCondition(
				getSessionUser(),
				true);

		List<BCnEmailTemplateType> emailTemplateTypeList = resolveSupportedEmailTemplateTypeList(
				emailTemplateConfigurationSecurityCondition,
				marketEO,
				null);
		List<BCnEmailTemplateContext> emailTemplateContextList = emailTemplateTypeList.stream().map(BCnEmailTemplateType::getContext).distinct().collect(
				Collectors.toList());
		return emailTemplateContextList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCnEmailTemplateType> getAvailableEmailTemplateTypeList(BCcDataId aMarketId, BCnEmailTemplateContext aEmailTemplateContext) {

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
		BCcMarketEO marketEO = aMarketId == null ? null : systemDAO.getMarket(aMarketId);

		BCiEmailTemplateConfigurationSecurityCondition emailTemplateConfigurationSecurityCondition = adminSecurityResolver.resolveEmailTemplateConfigurationSecurityCondition(
				getSessionUser(),
				true);

		List<BCnEmailTemplateType> emailTemplateTypeList = resolveSupportedEmailTemplateTypeList(
				emailTemplateConfigurationSecurityCondition, marketEO,
				aEmailTemplateContext);
		return emailTemplateTypeList;
	}

	private List<BCnEmailTemplateType> resolveSupportedEmailTemplateTypeList(
			BCiEmailTemplateConfigurationSecurityCondition aEmailTemplateConfigurationSecurityCondition, BCcMarketEO aMarketEO,
			BCnEmailTemplateContext aEmailTemplateContext) {

		Collection<BCnEmailTemplateType> emailTemplateTypeCollection = aEmailTemplateConfigurationSecurityCondition.getEmailTemplateTypeCollection();

		List<BCnEmailTemplateType> emailTemplateTypeList = emailTemplateTypeCollection.stream().filter(e -> {
			if (aEmailTemplateContext != null && !aEmailTemplateContext.equals(e.getContext())) {
				return false;
			}

			if (aMarketEO == null) {
				return true;
			}

			BCnEmailTemplateContext context = e.getContext();
			if (BCnEmailTemplateContext.FINANCIAL_APPROVAL.equals(context)
					|| BCnEmailTemplateContext.FINANCIAL_APPROVAL_CONFIDENTIAL.equals(context)) {
				return aMarketEO.isFinancialApprovalSupported();
			}
			if (BCnEmailTemplateContext.CUSTOMER_PAYMENT_TERM.equals(context)) {
				return aMarketEO.isProtocolManagementSupported();
			}
			return true;
		}).collect(Collectors.toList());
		return emailTemplateTypeList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<BCcDataId, String>> getAvailableLanguageList() {
		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
		List<BCcLanguageEO> languageList = systemDAO.getLanguageList(BCsCommonConsts.SUPPORTED_LANGUAGE_ISO2_CODE_SET);

		List<BCiKeyValueOTO<BCcDataId, String>> keyValueList = languageList.stream()
				.map(e -> emailConfigurationTOHelper.fillKeyValueOTO(
						new BCcgdKeyValueOTO<>(),
						e.getLanguageId(),
						e.getLanguageName()))
				.collect(Collectors.toList());
		return keyValueList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<String, String>> getAvailableFilterMarketNameList() {

		BCiGeneralMarketSecurityCondition marketMandantSecurityCondition = adminSecurityResolver.resolveEmailTemplateConfigurationSecurityCondition(
				getSessionUser(),
				false);

		List<BCiKeyValueOTO<String, String>> availableMarketNameList = systemTOResolver.getAvailableMarketNameList(
				marketMandantSecurityCondition.getMarketCondition(),
				true);

		availableMarketNameList.add(0, emailConfigurationTOHelper.createAllItemKeyValueOTO(BCsCommonDaoConsts.ALL_ITEM_VALUE));

		return availableMarketNameList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<String, String>> getAvailableFilterLanguageNameList() {

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
		List<BCcLanguageEO> languageList = systemDAO.getLanguageList(BCsCommonConsts.SUPPORTED_LANGUAGE_ISO2_CODE_SET);

		List<BCiKeyValueOTO<String, String>> keyValueList = languageList.stream()
				.map(e -> emailConfigurationTOHelper.fillKeyValueOTO(
						new BCcgdKeyValueOTO<>(),
						e.getLanguageName(),
						e.getLanguageName()))
				.collect(Collectors.toList());
		return keyValueList;
	}
}