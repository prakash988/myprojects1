package com.bcpraha.prj.psafs.bl.facade.customer.report;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.prj.psafs.bl.common.BCsCommonConsts;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.context.BCsLocaleContextHolder;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerReportPart;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerReportType;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.facade.bonus.BCiBonusTOResolver;
import com.bcpraha.prj.psafs.bl.facade.bonus.report.BCiBonusReportService;
import com.bcpraha.prj.psafs.bl.facade.common.report.BCcCommonReportGenerator;
import com.bcpraha.prj.psafs.bl.facade.common.report.BCiCommonLocalizedReportService;
import com.bcpraha.prj.psafs.bl.facade.customer.BCiCustomerTOResolver;
import com.bcpraha.prj.psafs.bl.facade.protocol.BCiProtocolTOResolver;
import com.bcpraha.prj.psafs.bl.facade.protocol.report.BCiProtocolReportService;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoUtils;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcBonusEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcLanguageEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;

/**
 * <p>
 * Title: {@link BCcCustomerReportGenerator}
 * </p>
 * <p>
 * Description: Customer report generator
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 26.5.2021 14:34:00
 */
@Component
public class BCcCustomerReportGenerator extends BCcCommonReportGenerator<Locale> implements BCiCustomerReportGenerator {

	@Autowired
	private BCiProtocolTOResolver protocolTOResolver;

	@Autowired
	private BCiCustomerTOResolver customerTOResolver;

	@Autowired
	private BCiBonusTOResolver bonusTOResolver;

	@Autowired
	private BCiBonusReportService bonusReportService;

	@Autowired
	private BCiCustomerReportService customerReportService;

	@Autowired
	@Qualifier("protocolCustomerReportService")
	private BCiProtocolReportService protocolCustomerReportService;

	@Autowired
	@Qualifier("protocolLeaserReportService")
	private BCiProtocolReportService protocolLeaserReportService;

	@Autowired
	@Qualifier("customerSubsidiaryCustomerReportService")
	private BCiCustomerSubsidiaryReportService customerSubsidiaryCustomerReportService;

	@Autowired
	@Qualifier("customerSubsidiaryLeaserReportService")
	private BCiCustomerSubsidiaryReportService customerSubsidiaryLeaserReportService;

	@Override
	public BCcDataId generateCustomerReport(
			BCiSessionUser aSessionUser,
			BCcProcessTask<BCcDataId> aProcessTask,
			BCcCustomerEO aCustomerEO,
			BCnCustomerReportType aCustomerReportType,
			BCcCustomerEO aLeaserCustomerEO,
			Date aProtocolValidSince,
			Date aProtocolValidUntil,
			boolean aIsProtocolValidityPeriodFilterUsedForCarModels,
			List<BCcProtocolEO> aProtocolList,
			Date aBonusValidSince,
			Date aBonusValidUntil,
			BCcLanguageEO aLanguageEO,
			List<BCcBonusEO> aBonusList,
			List<BCnCustomerReportPart> aCustomerReportPartList) {

		if (aCustomerReportPartList.isEmpty()) {
			throw new IllegalArgumentException("No part specified!");
		}

		BCcMarketEO marketEO = aCustomerEO.getMarket();
		BCcLanguageEO languageEO = resolveReportLanguage(
				aSessionUser,
				aLanguageEO,
				marketEO,
				aCustomerEO,
				aCustomerReportType,
				aCustomerReportPartList);
		Locale reportLocale = BCsCommonDaoUtils.resolveLocale(languageEO);
		Locale reportFormattingLocale = resolveReportFormattingLocale(marketEO, languageEO);

		List<BCcDataId> documentIdList = aCustomerReportPartList.stream()
				.flatMap(e -> generateReportDocumentStream(
						aSessionUser,
						aCustomerEO,
						aCustomerReportType,
						e,
						marketEO,
						languageEO,
						reportLocale,
						reportFormattingLocale,
						aLeaserCustomerEO,
						aProtocolValidSince,
						aProtocolValidUntil,
						aIsProtocolValidityPeriodFilterUsedForCarModels,
						aProtocolList,
						aBonusValidSince,
						aBonusValidUntil,
						aBonusList,
						aCustomerReportPartList,
						aProcessTask))
				.collect(Collectors.toList());

		String reportName = resolveReportName(aCustomerEO, reportLocale);
		BCcDataId documentId = generatePdfReport(reportName, documentIdList, reportLocale);

		if (aProcessTask != null) {
			aProcessTask.setData(documentId);
		}

		return documentId;
	}

	private BCcLanguageEO resolveReportLanguage(
			BCiSessionUser aSessionUser,
			BCcLanguageEO aLanguageEO,
			BCcMarketEO aMarketEO,
			BCcCustomerEO aCustomerEO,
			BCnCustomerReportType aCustomerReportType,
			List<BCnCustomerReportPart> aCustomerReportPartList) {

		List<BCiCommonLocalizedReportService<?>> localizedReportServiceList = resolveLocalizedReportServiceList(
				aCustomerReportType,
				aCustomerReportPartList);

		BCcLanguageEO effectiveCustomerLanguage = aCustomerEO != null ? aCustomerEO.getEffectiveLanguage() : null;
		BCcLanguageEO sessionLanguageEO = resolveSessionLanguage(aSessionUser);
		BCcLanguageEO marketLanguageEO = aMarketEO.getPreferredLanguage();
		BCcLanguageEO defaultLanguageEO = resolveDefaultLanguage();

		Set<String> availableLanguageSet = new HashSet<>();
		if (aLanguageEO != null) {
			availableLanguageSet.add(aLanguageEO.getIso2Code());
		}
		if (effectiveCustomerLanguage != null) {
			availableLanguageSet.add(effectiveCustomerLanguage.getIso2Code());
		}
		if (sessionLanguageEO != null) {
			availableLanguageSet.add(sessionLanguageEO.getIso2Code());
		}
		if (marketLanguageEO != null) {
			availableLanguageSet.add(marketLanguageEO.getIso2Code());
		}
		if (defaultLanguageEO != null) {
			availableLanguageSet.add(defaultLanguageEO.getIso2Code());
		}

		Set<String> supportedReportLanguageCodeSet = resolveSupportedReportLanguageCodeSet(
				aMarketEO.getMarketCode(),
				availableLanguageSet,
				localizedReportServiceList);

		if (aLanguageEO != null) {
			if (supportedReportLanguageCodeSet.contains(aLanguageEO.getIso2Code())) {
				return aLanguageEO;
			}
		}
		if (effectiveCustomerLanguage != null) {
			if (supportedReportLanguageCodeSet.contains(effectiveCustomerLanguage.getIso2Code())) {
				return effectiveCustomerLanguage;
			}
		}
		if (sessionLanguageEO != null) {
			if (supportedReportLanguageCodeSet.contains(sessionLanguageEO.getIso2Code())) {
				return sessionLanguageEO;
			}
		}
		if (marketLanguageEO != null) {
			if (supportedReportLanguageCodeSet.contains(marketLanguageEO.getIso2Code())) {
				return marketLanguageEO;
			}
		}
		if (defaultLanguageEO != null) {
			if (supportedReportLanguageCodeSet.contains(defaultLanguageEO.getIso2Code())) {
				return defaultLanguageEO;
			}
		}

		throw new IllegalStateException("No language is available for the report!");
	}

	private String resolveReportName(BCcCustomerEO aCustomerEO, Locale aLocale) {

		BCcMarketEO marketEO = aCustomerEO.getMarket();
		if (BCsCommonConsts.GERMANY_MARKET_CODE.equals(marketEO.getMarketCode())) {
			return BCsLocalizator.getText(
					BCrgPSAFSBundle.CUSTOMER_FACADE_REPORTNAME_DEMARKET,
					BCsCommonUtils.coalesce(aCustomerEO.getCustomerNationalIdent(), aCustomerEO.getCustomerCode()),
					BCsCommonUtils.formatDateTime(
							BCsDateTimeUtils.createCurrentDate(),
							"yyyyMMdd",
							BCsLocaleContextHolder.getTimeZone(),
							aLocale));
		}
		else {
			return BCsLocalizator.getText(
					BCrgPSAFSBundle.CUSTOMER_FACADE_REPORTNAME,
					aLocale,
					aCustomerEO.getCustomerCode(),
					BCsCommonUtils.formatDateTime(
							BCsDateTimeUtils.createCurrentDate(),
							"yyyyMMdd-HHmmss",
							BCsLocaleContextHolder.getTimeZone(),
							aLocale));
		}

	}

	private Stream<BCcDataId> generateReportDocumentStream(
			BCiSessionUser aSessionUser,
			BCcCustomerEO aCustomerEO,
			BCnCustomerReportType aCustomerReportType,
			BCnCustomerReportPart aReportPart,
			BCcMarketEO aMarketEO,
			BCcLanguageEO aLanguageEO,
			Locale aReportLocale,
			Locale aReportFormattingLocale,
			BCcCustomerEO aLeaserCustomerEO,
			Date aProtocolValidSince,
			Date aProtocolValidUntil,
			boolean aIsProtocolValidPeriodFilterUsedForCarModels,
			List<BCcProtocolEO> aProtocolList,
			Date aBonusValidSince,
			Date aBonusValidUntil,
			List<BCcBonusEO> aBonusList,
			List<BCnCustomerReportPart> aCustomerReportPartList,
			BCcProcessTask<BCcDataId> aProcessTask) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		if (BCnCustomerReportPart.CUSTOMER_BASE.equals(aReportPart)) {

			String templateMarketCode = customerReportService.getTemplateMarketCode(aMarketEO.getMarketCode(), aLanguageEO.getIso2Code());
			BCcMarketEO templateMarketEO = templateMarketCode == null ? null : systemDAO.getMarket(templateMarketCode);

			return Stream.of(getDataReportExecutor().generateReport(
					customerReportService,
					aProcessTask,
					() -> customerTOResolver.resolveCustomerReportData(
							templateMarketEO,
							aLanguageEO,
							aReportLocale,
							aReportFormattingLocale,
							aCustomerEO,
							aProtocolValidSince,
							aProtocolValidUntil,
							aIsProtocolValidPeriodFilterUsedForCarModels,
							aCustomerReportPartList)));
		}
		else if (BCnCustomerReportPart.PROTOCOL.equals(aReportPart)) {

			if (aProtocolList.isEmpty()) {
				throw new IllegalArgumentException("No protocol specified!");
			}

			BCiProtocolReportService protocolReportService = resolveProtocolReportService(aCustomerReportType);

			String templateMarketCode = protocolReportService.getTemplateMarketCode(aMarketEO.getMarketCode(), aLanguageEO.getIso2Code());
			BCcMarketEO templateMarketEO = templateMarketCode == null ? null : systemDAO.getMarket(templateMarketCode);

			return aProtocolList.stream()
					.sorted(Comparator.comparing((Function<BCcProtocolEO, BCnMandant>) aProtocolEO -> aProtocolEO.getMandant().getMandant())
							.thenComparing(Comparator.comparing(BCcProtocolEO::getValidSince).reversed()))
					.map(e -> getDataReportExecutor().generateReport(protocolReportService, aProcessTask,
							() -> protocolTOResolver.resolveProtocolReportData(
									aSessionUser,
									templateMarketEO,
									aLanguageEO,
									aReportLocale,
									aReportFormattingLocale,
									e,
									aLeaserCustomerEO,
									aProtocolValidSince,
									aProtocolValidUntil,
									aIsProtocolValidPeriodFilterUsedForCarModels)));
		}
		else if (BCnCustomerReportPart.BONUS.equals(aReportPart)) {

			if (aBonusList.isEmpty()) {
				throw new IllegalArgumentException("No bonus specified!");
			}

			String templateMarketCode = bonusReportService.getTemplateMarketCode(aMarketEO.getMarketCode(), aLanguageEO.getIso2Code());
			BCcMarketEO templateMarketEO = templateMarketCode == null ? null : systemDAO.getMarket(templateMarketCode);

			AtomicBoolean isFirst = new AtomicBoolean(true);

			return aBonusList.stream()
					.sorted(Comparator.comparing((Function<BCcBonusEO, BCnMandant>) aBonusEO -> aBonusEO.getMandant().getMandant())
							.thenComparing(Comparator.comparing(BCcBonusEO::getValidSince).reversed()))
					.map(e -> {
						BCcDataId documentId = getDataReportExecutor().generateReport(bonusReportService, aProcessTask,
								() -> bonusTOResolver.resolveBonusReportData(
										templateMarketEO,
										aLanguageEO,
										aReportLocale,
										aReportFormattingLocale,
										e,
										aBonusValidSince,
										aBonusValidUntil,
										isFirst.get(),
										aCustomerEO.getCustomerCode()));

						isFirst.set(false);
						return documentId;
					});
		}
		else if (BCnCustomerReportPart.CUSTOMER_SUBSIDIARY.equals(aReportPart)) {

			BCiCustomerSubsidiaryReportService customerSubsidiaryReportService = resolveCustomerSubsidiaryReportService(aCustomerReportType);

			String templateMarketCode = customerSubsidiaryReportService.getTemplateMarketCode(
					aMarketEO.getMarketCode(),
					aLanguageEO.getIso2Code());
			BCcMarketEO templateMarketEO = templateMarketCode == null ? null : systemDAO.getMarket(templateMarketCode);

			if (BCnCustomerReportType.CUSTOMER.equals(aCustomerReportType)) {

				return Stream.of(getDataReportExecutor().generateReport(
						customerSubsidiaryReportService,
						aProcessTask,
						() -> customerTOResolver.resolveCustomerSubsidiaryReportData(
								templateMarketEO,
								aLanguageEO,
								aReportFormattingLocale,
								aCustomerEO)));
			}
			if (BCnCustomerReportType.CUSTOMER_LEASER.equals(aCustomerReportType)) {
				if (aProtocolList.isEmpty()) {
					throw new IllegalArgumentException("No protocol specified!");
				}

				return aProtocolList.stream()
						.sorted(Comparator.comparing((Function<BCcProtocolEO, BCnMandant>) aProtocolEO -> aProtocolEO.getMandant().getMandant())
								.thenComparing(Comparator.comparing(BCcProtocolEO::getValidSince).reversed()))
						.map(e -> getDataReportExecutor().generateReport(customerSubsidiaryReportService, aProcessTask,
								() -> customerTOResolver.resolveCustomerSubsidiaryReportData(
										templateMarketEO,
										aLanguageEO,
										aReportFormattingLocale,
										e)));
			}
			throw new IllegalArgumentException("Unsupported report type [" + aCustomerReportType + ")");
		}
		else {
			throw new IllegalArgumentException("Unsupported report part [" + aReportPart + "]!");
		}
	}

	private BCiProtocolReportService resolveProtocolReportService(BCnCustomerReportType aCustomerReportType) {
		if (BCnCustomerReportType.CUSTOMER.equals(aCustomerReportType)) {
			return protocolCustomerReportService;
		}
		if (BCnCustomerReportType.CUSTOMER_LEASER.equals(aCustomerReportType)) {
			return protocolLeaserReportService;
		}
		throw new IllegalArgumentException("Unsupported report type [" + aCustomerReportType + ")");
	}

	private BCiCustomerSubsidiaryReportService resolveCustomerSubsidiaryReportService(BCnCustomerReportType aCustomerReportType) {
		if (BCnCustomerReportType.CUSTOMER.equals(aCustomerReportType)) {
			return customerSubsidiaryCustomerReportService;
		}
		if (BCnCustomerReportType.CUSTOMER_LEASER.equals(aCustomerReportType)) {
			return customerSubsidiaryLeaserReportService;
		}
		throw new IllegalArgumentException("Unsupported report type [" + aCustomerReportType + ")");
	}

	@Override
	public List<BCcLanguageEO> getSupportedLanguages(
			BCcMarketEO aMarketEO,
			BCnCustomerReportType aCustomerReportType,
			List<BCnCustomerReportPart> aCustomerReportPartList) {

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		Set<String> languageCodeSet = BCsCommonConsts.SUPPORTED_LANGUAGE_ISO2_CODE_SET;

		List<BCiCommonLocalizedReportService<?>> commonLocalizedReportServices = resolveLocalizedReportServiceList(
				aCustomerReportType,
				aCustomerReportPartList);

		Set<String> supportedLanguageSet = new HashSet<>();
		for (BCiCommonLocalizedReportService<?> reportService : commonLocalizedReportServices) {
			Set<String> supportedLanguages = reportService.getSupportedTemplateLanguageCodeSet(aMarketEO.getMarketCode(), false, languageCodeSet);
			if (supportedLanguages.isEmpty()) {
				supportedLanguages = reportService.getSupportedTemplateLanguageCodeSet(aMarketEO.getMarketCode(), true, languageCodeSet);
			}
			if (supportedLanguageSet.isEmpty()) {
				supportedLanguageSet.addAll(supportedLanguages);
			}
			else {
				supportedLanguageSet.retainAll(supportedLanguages);
			}

			if (supportedLanguageSet.isEmpty()) {
				return Collections.emptyList();
			}
		}

		List<BCcLanguageEO> languageList = supportedLanguageSet.stream().map(systemDAO::findLanguageByIso2Code).collect(Collectors.toList());
		return languageList;

	}

	private List<BCiCommonLocalizedReportService<?>> resolveLocalizedReportServiceList(
			BCnCustomerReportType aCustomerReportType,
			List<BCnCustomerReportPart> aCustomerReportPartList) {

		List<BCiCommonLocalizedReportService<?>> localizedReportServiceList = new ArrayList<>();
		for (BCnCustomerReportPart customerReportPart : aCustomerReportPartList) {
			if (BCnCustomerReportPart.PROTOCOL.equals(customerReportPart)) {
				BCiProtocolReportService protocolReportService = resolveProtocolReportService(aCustomerReportType);
				localizedReportServiceList.add(protocolReportService);
			}
			else if (BCnCustomerReportPart.CUSTOMER_BASE.equals(customerReportPart)) {
				localizedReportServiceList.add(customerReportService);
			}
			else if (BCnCustomerReportPart.BONUS.equals(customerReportPart)) {
				localizedReportServiceList.add(bonusReportService);
			}
			else if (BCnCustomerReportPart.CUSTOMER_SUBSIDIARY.equals(customerReportPart)) {
				BCiCustomerSubsidiaryReportService customerSubsidiaryReportService = resolveCustomerSubsidiaryReportService(aCustomerReportType);
				localizedReportServiceList.add(customerSubsidiaryReportService);
			}
			else {
				throw new IllegalArgumentException("Unsupported report part [" + customerReportPart + "]!");
			}
		}
		return localizedReportServiceList;
	}

	@Override
	protected boolean isDocumentPostProcessingRequired() {
		return true;
	}

	@Override
	protected void postProcessPdfDocument(PDDocument aDocument, Locale aLocale) throws IOException {

		int pageCounter = 1;
		int totalCount = aDocument.getPages().getCount();

		String currentDate = BCsCommonUtils.formatShortDateAndTime(
				BCsDateTimeUtils.createCurrentDate(),
				BCsLocaleContextHolder.getTimeZone(),
				BCsLocaleContextHolder.getFormattingLocale());

		for (PDPage page : aDocument.getPages()) {
			PDRectangle pageSize = page.getCropBox();
			float x = pageSize.getLowerLeftX();
			float y = pageSize.getLowerLeftY() + 22;

			appendFooterText(
					aDocument,
					page,
					x + 50,
					y,
					currentDate);
			appendFooterText(
					aDocument,
					page,
					x + pageSize.getWidth() - 110,
					y,
					BCsLocalizator.getText(
							BCrgPSAFSBundle.CUSTOMER_FACADE_REPORTNUMBERINGFORMAT,
							aLocale,
							pageCounter,
							totalCount));
			pageCounter++;
		}

	}

	private void appendFooterText(PDDocument aDocument, PDPage aPage, float aX, float aY, String aMessage)
			throws IOException {

		PDPageContentStream contentStream = new PDPageContentStream(aDocument, aPage, PDPageContentStream.AppendMode.APPEND, true, true);
		contentStream.beginText();
		contentStream.setNonStrokingColor(153 / 255f, 153 / 255f, 153 / 255f);
		contentStream.setFont(PDType1Font.HELVETICA, 11);
		contentStream.newLineAtOffset(aX, aY);

		contentStream.showText(aMessage);
		contentStream.endText();
		contentStream.close();
	}
}