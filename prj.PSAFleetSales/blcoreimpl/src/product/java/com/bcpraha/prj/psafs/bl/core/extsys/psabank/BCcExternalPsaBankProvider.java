package com.bcpraha.prj.psafs.bl.core.extsys.psabank;

import java.io.InputStream;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Supplier;

import org.apache.poi.ss.usermodel.Cell;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.BCiDocumentOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.spring.orm.concurrency.BCiTransactionalConcurrencyMediator.BCnCommandType;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.common.util.async.BCiProgressHolder;
import com.bcpraha.common.util.datamng.exception.BCxExcelSheetNotFoundException;
import com.bcpraha.common.util.datamng.parser.BCcDataParserDecorator;
import com.bcpraha.common.util.datamng.parser.BCiDataParser;
import com.bcpraha.common.util.datamng.parser.excel.BCcExcelParser;
import com.bcpraha.common.util.datamng.parser.excel.mapping.BCcExcelAnnotationTranslateMappingStrategy;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemDataExportType;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemOperationType;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCcExternalCommonProvider;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCsExternalProviderUtils;
import com.bcpraha.prj.psafs.bl.core.extsys.psabank.product.BCcDeletedPsaBankProduct;
import com.bcpraha.prj.psafs.bl.core.extsys.psabank.product.BCcPsaBankProduct;
import com.bcpraha.prj.psafs.bl.core.extsys.psabank.product.BCiPsaBankProduct;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;

/**
 * <p>
 * Title: {@link BCcExternalPsaBankProvider}
 * </p>
 * <p>
 * Description: External psa bank provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 14.03.2019 21:20
 */
@Service
public class BCcExternalPsaBankProvider extends BCcExternalCommonProvider implements BCiExternalPsaBankProvider {

	private static final int BUFFER_THRESHOLD = 100;

	@Autowired
	private BCiExternalPsaBankImportProvider psaBankImportProvider;

	@Override
	protected String getExternalSystemCode(BCnMandant aMandant) {

		switch (aMandant) {
		case PEUGEOT:
			return "PBAP";
		case CITROEN:
			return "PBAC";
		case DS:
			return "PBAD";
		default:
			throw new IllegalArgumentException("Unknown mandant [" + aMandant + "]!");
		}
	}

	@Override
	public BCnExternalSystemDataExportType[] getSupportedDataExportTypes() {
		return new BCnExternalSystemDataExportType[0];
	}

	@Override
	public void importExternalData(BCiSessionUser aSessionUser, BCcProcessTask<BCcDataId> aProcessTask) {

		BCcDataParserDecorator<BCiPsaBankProduct, Cell> dataParserDecorator = new BCcDataParserDecorator<>() {
			@Override
			protected <T> T handleException(
					Throwable aException,
					Supplier<T> aIgnoreExceptionSupplier,
					BCcParserInformation aParserInformation)
					throws Throwable {
				if (aParserInformation.getIndex() == 1 && aException instanceof BCxExcelSheetNotFoundException) {
					return aIgnoreExceptionSupplier.get();
				}
				throw aException;
			}
		};

		dataParserDecorator.addDataParser(
				new BCcExcelParser<>(
						new BCcExcelAnnotationTranslateMappingStrategy<>(BCcPsaBankProduct.class), 0),
				"IMPORT");
		dataParserDecorator.addDataParser(
				new BCcExcelParser<>(
						new BCcExcelAnnotationTranslateMappingStrategy<>(BCcDeletedPsaBankProduct.class), 1),
				"STORNO");


		Map<BCnMandant, Integer> mandantEntryCountMap = new HashMap<>();

		importData(
				aSessionUser,
				BCcExternalPsaBankConfiguration.getSourcePath(),
				BCcExternalPsaBankConfiguration.getFilePattern(),
				BCcExternalPsaBankConfiguration.getArchivePath(),
				dataParserDecorator,
				BUFFER_THRESHOLD,
				BCsExternalProviderUtils::loadDataStream,
				Long::valueOf,
				(aInputStream, aParser, aProgressHolder, aViolationCollector) -> importData(
						aInputStream,
						aParser,
						aProgressHolder,
						aViolationCollector,
						mandantEntryCountMap),
				aEntryCount -> {
					logExternalSystemOperation(aSessionUser, BCnMandant.PEUGEOT, mandantEntryCountMap);
					logExternalSystemOperation(aSessionUser, BCnMandant.CITROEN, mandantEntryCountMap);
					logExternalSystemOperation(aSessionUser, BCnMandant.DS, mandantEntryCountMap);
				},
				(aThrowable, aEntryCount, aFailedLines, aAdditionalInfo, aOperationDuration) -> {
					Integer peugeotCount = mandantEntryCountMap.getOrDefault(BCnMandant.PEUGEOT, 0);
					Integer citroenCount = mandantEntryCountMap.getOrDefault(BCnMandant.CITROEN, 0);
					Integer dsCount = mandantEntryCountMap.getOrDefault(BCnMandant.DS, 0);
					sendNotificationEmail(
							"PSA BANK IMPORT",
							aSessionUser.getUserDisplayName(),
							BCcExternalPsaBankConfiguration.getCcEmailAddresses(),
							aThrowable,
							peugeotCount,
							citroenCount,
							dsCount,
							aFailedLines,
							aFailedLines,
							aFailedLines,
							aAdditionalInfo,
							aOperationDuration,
							aThrowable != null);
				},
				aProcessTask
		);
	}

	private void importData(
			InputStream aIs,
			BCiDataParser<BCiPsaBankProduct, ?> aParser,
			final BCiProgressHolder aProgressHolder,
			final StringBuilder aViolationCollector,
			Map<BCnMandant, Integer> aMandantEntryCountMap) {

		final Set<BCcDataId> importedPsaBankProductIdSet = new HashSet<>();

		aParser.parse(aIs, BUFFER_THRESHOLD, aBuffer -> {

			aProgressHolder.update();

			List<BCcDataId> externalBankProductIdList = getTransactionalConcurrencyMediator().execute(() -> psaBankImportProvider.importData(
					aBuffer,
					aViolationCollector,
					aMandantEntryCountMap),
					BCnCommandType.NO_TRANSACTIONAL_COMMAND, "PSA BANK IMPORT");

			if (externalBankProductIdList != null) {
				importedPsaBankProductIdSet.addAll(externalBankProductIdList);
			}

		});

		getTransactionalConcurrencyMediator().execute(
				() -> psaBankImportProvider.afterImport(importedPsaBankProductIdSet),
				BCnCommandType.NO_TRANSACTIONAL_COMMAND,
				"PSA BANK IMPORT - after import");

	}

	private void logExternalSystemOperation(
			BCiSessionUser aSessionUser,
			BCnMandant aMandant,
			Map<BCnMandant, Integer> aMandantEntryCountMap) {

		Integer entryCount = aMandantEntryCountMap.get(aMandant);
		if (entryCount != null) {
			logExternalSystemOperation(
					getExternalSystemId(aMandant),
					aSessionUser.getUserId(),
					BCnExternalSystemOperationType.DATA_IMPORT,
					null,
					entryCount,
					null);
		}
	}

	@Override
	public BCiDocumentOTO exportInternalData(
			BCiSessionUser aSessionUser,
			BCnExternalSystemDataExportType aDataExportType,
			BCcProcessTask<BCcDataId> aProcessTask) {
		throw new UnsupportedOperationException("Method getSupportedDataExportTypes not yet implemented.");
	}
}
