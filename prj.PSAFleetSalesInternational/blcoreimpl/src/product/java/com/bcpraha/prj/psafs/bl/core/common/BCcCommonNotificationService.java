package com.bcpraha.prj.psafs.bl.core.common;

import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.tuple.Pair;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.support.TransactionSynchronizationAdapter;
import org.springframework.transaction.support.TransactionSynchronizationManager;

import com.bcpraha.common.spring.common.async.BCiAsyncProcessTaskExecutor;
import com.bcpraha.common.spring.orm.concurrency.BCiTransactionalConcurrencyMediator;
import com.bcpraha.common.util.mail.BCiMailDataCommand;
import com.bcpraha.prj.psafs.bl.common.system.BCnEmailTemplateType;
import com.bcpraha.prj.psafs.bl.common.to.mail.BCiCommonDynamicLocalizedMailDataOTO;
import com.bcpraha.prj.psafs.bl.core.common.mail.BCiCommonLocalizedMailService;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcLanguageEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;

/**
 * <p>
 * Title: {@link BCcCommonNotificationService}
 * </p>
 * <p>
 * Description: Common notification service
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 08.06.2023 15:30
 */
public abstract class BCcCommonNotificationService<SOURCE_DATA, MAIL_DATA extends BCiCommonDynamicLocalizedMailDataOTO, MAIL_SERVICE extends BCiCommonLocalizedMailService<MAIL_DATA, BCnEmailTemplateType>>
		extends BCcCommonCoreService {

	@Autowired
	private BCiAsyncProcessTaskExecutor asyncProcessTaskExecutor;

	protected abstract MAIL_SERVICE getMailService();

	protected abstract MAIL_DATA resolveNotificationMailDataOTO(
			BCiCommonLocalizedMailService.BCiTemplateLanguageContext aContext,
			SOURCE_DATA aObject,
			BCnEmailTemplateType aEmailTemplateType,
			Set<String> aEmailAddressSet);

	protected void sendEmail(
			BCcMarketEO aMarketEO,
			SOURCE_DATA aObject,
			BCnEmailTemplateType aEmailTemplateType,
			Collection<BCcUserEO> aUserCollection,
			boolean aSendEmailsInNewTransaction) {

		List<Pair<String, BCcUserEO>> pairList = aUserCollection.stream()
				.map(this::resolvePairUserList)
				.collect(Collectors.toList());

		sendEmail(aMarketEO, aObject, aEmailTemplateType, aSendEmailsInNewTransaction, pairList);
	}

	protected final Pair<String, BCcUserEO> resolvePairUserList(BCcUserEO aUserEO) {
		return Pair.of(aUserEO.getEffectiveEmail(), aUserEO);
	}

	protected void sendEmail(
			BCcMarketEO aMarketEO,
			SOURCE_DATA aSourceData,
			BCnEmailTemplateType aEmailTemplateType,
			boolean aSendEmailsInNewTransaction,
			Collection<Pair<String, BCcUserEO>> aUserCollection) {

		Map<BCcLanguageEO, BCiCommonLocalizedMailService.BCiTemplateLanguageContext> templateLanguageContextCache = new HashMap<>();
		BCcLanguageEO defaultLanguageEO = resolveDefaultLanguage();
		Map<BCiCommonLocalizedMailService.BCiTemplateLanguageContext, Set<String>> map = aUserCollection.stream()
				.filter(e -> StringUtils.isNotEmpty(e.getKey()))
				.collect(Collectors.groupingBy(
						aPair -> {

							BCiCommonLocalizedMailService.BCiTemplateLanguageContext templateLanguageContext = resolveTemplateLanguageContext(
									aMarketEO,
									aPair.getValue(),
									templateLanguageContextCache,
									defaultLanguageEO,
									aEmailTemplateType);
							return templateLanguageContext;

						}, Collectors.mapping(Pair::getKey, Collectors.toSet())));

		map.forEach((key, value) -> {

			MAIL_DATA notificationMailDataOTO = resolveNotificationMailDataOTO(
					key,
					aSourceData,
					aEmailTemplateType,
					value);

			sendEmail(() -> notificationMailDataOTO, aSendEmailsInNewTransaction);
		});
	}

	protected void sendEmail(
			BCiMailDataCommand<MAIL_DATA> aMailDataCommand,
			boolean aSendEmailsInNewTransaction) {

		MAIL_SERVICE mailService = getMailService();

		if (aSendEmailsInNewTransaction) {
			TransactionSynchronizationManager.registerSynchronization(new TransactionSynchronizationAdapter() {
				@Override
				public void afterCommit() {
					asyncProcessTaskExecutor.createAsyncProcessTask(aProcessTask -> {
						try {
							getTransactionalConcurrencyMediator().execute(
									() -> mailService.sendEmail(aMailDataCommand),
									BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND,
									"Email sending!");

						}
						catch (Throwable ex) {
							getLog().error("Sending of the email has failed ", ex);
						}
					});
				}
			});
		}
		else {
			mailService.sendEmail(aMailDataCommand);
		}
	}

	protected final BCiCommonLocalizedMailService.BCiTemplateLanguageContext resolveTemplateLanguageContext(
			BCcMarketEO aMarketEO,
			BCcUserEO aUser,
			Map<BCcLanguageEO, BCiCommonLocalizedMailService.BCiTemplateLanguageContext> aTemplateLanguageContextCache,
			BCcLanguageEO aDefaultLanguage,
			BCnEmailTemplateType aFinancialApprovalEmailType) {

		BCiCommonLocalizedMailService.BCiTemplateLanguageContext templateLanguageContext = Stream.of(
						aUser == null ? null : aUser.getLastUsedLanguage(),
						aUser == null ? null : aUser.getPreferredLanguage(),
						aUser == null ? aMarketEO.getPreferredLanguage() : null,
						aDefaultLanguage).map(aLanguageEO -> {

					if (aLanguageEO == null) {
						return null;
					}

					if (aTemplateLanguageContextCache.containsKey(aLanguageEO)) {
						return aTemplateLanguageContextCache.get(aLanguageEO);
					}

					MAIL_SERVICE mailService = getMailService();
					BCiCommonLocalizedMailService.BCiTemplateLanguageContext locTemplateLanguageContext = mailService.getTemplateLanguageContext(
							aMarketEO.getMarketCode(),
							aLanguageEO.getIso2Code(),
							aFinancialApprovalEmailType);

					aTemplateLanguageContextCache.put(aLanguageEO, locTemplateLanguageContext);
					return locTemplateLanguageContext;

				}).filter(Objects::nonNull)
				.findFirst()
				.orElseThrow(() -> new IllegalStateException("No supported template!"));

		return templateLanguageContext;
	}

	protected BCcLanguageEO resolveDefaultLanguage() {
		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCcLanguageEO languageEO = systemDAO.findLanguageByIso2Code("en");
		return languageEO;
	}
}
