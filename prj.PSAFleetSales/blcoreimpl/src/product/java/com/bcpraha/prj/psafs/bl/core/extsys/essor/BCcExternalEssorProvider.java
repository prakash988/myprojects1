package com.bcpraha.prj.psafs.bl.core.extsys.essor;

import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.BCiDocumentOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.spring.orm.concurrency.BCiTransactionalConcurrencyMediator;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.common.util.async.BCiProgressHolder;
import com.bcpraha.common.util.datamng.parser.BCiDataParser;
import com.bcpraha.common.util.datamng.parser.csv.BCcCsvParser;
import com.bcpraha.common.util.datamng.parser.csv.BCiCsvParser;
import com.bcpraha.common.util.datamng.parser.csv.io.BCcCsvRegexReader;
import com.bcpraha.common.util.datamng.parser.csv.mapping.BCcCsvAnnotationTranslateMappingStrategy;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.BCxInvalidDataException;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemDataExportType;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemOperationType;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCcExternalCommonProvider;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalExportResult;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCsExternalProviderUtils;
import com.bcpraha.prj.psafs.bl.core.extsys.essor.payment.BCcEssorPayment;
import com.bcpraha.prj.psafs.bl.core.extsys.essor.payment.BCiEssorPayment;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;

/**
 * <p>
 * Title: {@link BCcExternalEssorProvider}
 * </p>
 * <p>
 * Description: External ESSOR provider implementation
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author jan.milota
 * @version $Rev$
 * @date 12. 12. 2013 10:25:43
 */
@Service
public class BCcExternalEssorProvider extends BCcExternalCommonProvider implements BCiExternalEssorProvider {

	private static final int BUFFER_THRESHOLD = 100;

	@Autowired
	private BCiExternalEssorImportProvider essorImportProvider;

	@Autowired
	private BCiExternalEssorSpecialBonusExportProvider essorSpecialBonusExportProvider;

	@Autowired
	private BCiExternalEssorAdvertisingSubsidyExportProvider essorAdvertisingSubsidyExportProvider;

	@Autowired
	private BCiExternalEssorCarBonusApplicationExportProvider essorCarBonusApplicationExportProvider;

	@Override
	protected String getExternalSystemCode(BCnMandant aMandant) {

		switch (aMandant) {
		case PEUGEOT:
			return "ESSAP";
		case CITROEN:
			return "ESSAC";
		case DS:
			return "ESSAD";
		default:
			throw new IllegalArgumentException("Unknown mandant [" + aMandant + "]!");
		}
	}

	@Override
	public BCnExternalSystemDataExportType[] getSupportedDataExportTypes() {
		return new BCnExternalSystemDataExportType[] {
				BCnExternalSystemDataExportType.ESSOR_CAR_BONUS_APPLICATION,
				BCnExternalSystemDataExportType.ESSOR_SPECIAL_BONUS,
				BCnExternalSystemDataExportType.ESSOR_ADVERTISING_SUBSIDY_INITIAL_PAYMENT,
				BCnExternalSystemDataExportType.ESSOR_ADVERTISING_SUBSIDY_ADDITIONAL_PAYMENT
		};
	}

	@Override
	public void importExternalData(BCiSessionUser aSessionUser, BCcProcessTask<BCcDataId> aProcessTask) {
		importData(aSessionUser, BCnMandant.PEUGEOT, aProcessTask);
		importData(aSessionUser, BCnMandant.CITROEN, aProcessTask);
		importData(aSessionUser, BCnMandant.DS, aProcessTask);
	}

	private void importData(BCiSessionUser aSessionUser, BCnMandant aMandant, BCcProcessTask<BCcDataId> aProcessTask) {

		// csv parser init
		BCiCsvParser<BCiEssorPayment, BCcEssorPayment> csvParser = new BCcCsvParser<>(
				new BCcCsvAnnotationTranslateMappingStrategy<>(BCcEssorPayment.class));
		Charset charset = Charset.forName(BCcExternalEssorConfiguration.getEncoding());
		csvParser.setCharset(charset);
		csvParser.setReaderClass(BCcCsvRegexReader.class);
		csvParser.inferDelimiter(BCcEssorPayment.class);
		csvParser.setBarberCommand(aString -> {
			String s = aString;
			s = StringUtils.defaultIfEmpty(s == null ? null : s.trim(), null);
			return s;
		});

		importData(
				aSessionUser,
				BCcExternalEssorConfiguration.getSourcePathFor(aMandant),
				BCcExternalEssorConfiguration.getFilePatternFor(aMandant),
				BCcExternalEssorConfiguration.getArchivePath(),
				csvParser,
				BUFFER_THRESHOLD,
				BCsExternalProviderUtils::loadDataStream,
				Long::valueOf,
				(aImportStream, aParser, aProgressHolder, aViolationCollector) -> importData(
						aMandant,
						aImportStream,
						aParser,
						aProgressHolder,
						aViolationCollector),
				aEntryCount -> logExternalSystemOperation(
						getExternalSystemId(aMandant),
						aSessionUser.getUserId(),
						BCnExternalSystemOperationType.DATA_IMPORT,
						null,
						aEntryCount,
						null),
				(aThrowable, aEntryCount, aFailedLines, aAdditionalInfo, aOperationDuration) -> sendNotificationEmail(
						aMandant,
						"ESSOR IMPORT",
						aSessionUser.getUserDisplayName(),
						BCcExternalEssorConfiguration.getCcEmailAddresses(),
						aThrowable,
						aEntryCount,
						aFailedLines,
						aAdditionalInfo,
						aOperationDuration,
						aThrowable != null),
				aProcessTask
		);
	}

	@Override
	public BCiDocumentOTO exportInternalData(
			final BCiSessionUser aSessionUser,
			final BCnExternalSystemDataExportType aDataExportType,
			final BCcProcessTask<BCcDataId> aProcessTask) {

		Throwable t = null;
		BCiExternalExportResult result = null;

		long startMillis = System.currentTimeMillis();
		try {
			BCiExternalEssorExportProvider essorExportProvider = resolveEssorExportProvider(aDataExportType);
			result = essorExportProvider.exportData(
					aSessionUser,
					getExternalSystemId(aSessionUser.getCurrentMandant()),
					aDataExportType,
					this::logExternalSystemOperation,
					aProcessTask);
			return result.getData();
		}
		catch (Throwable e) {
			t = e;
			throw new BCxInvalidDataException("Data export failed! See inner exception for details...", e);
		}
		finally {
			String[] lns = {};
			long endMillis = System.currentTimeMillis();
			String operationDuration = BCsExternalProviderUtils.formatOperationDuration(startMillis, endMillis);
			sendNotificationEmail(
					aSessionUser.getCurrentMandant(),
					"ESSOR EXPORT [" + aDataExportType + "]",
					aSessionUser.getUserDisplayName(),
					BCcExternalEssorConfiguration.getCcEmailAddresses(),
					t,
					result != null ? result.getEntryCount() : 0,
					lns,
					StringUtils.EMPTY,
					operationDuration,
					t != null);
		}
	}

	private BCiExternalEssorExportProvider resolveEssorExportProvider(BCnExternalSystemDataExportType aExportType) {
		List<BCiExternalEssorExportProvider> exportProviderList = Stream.of(
				essorAdvertisingSubsidyExportProvider,
				essorCarBonusApplicationExportProvider,
				essorSpecialBonusExportProvider).filter(e -> {
			BCnExternalSystemDataExportType[] supportedExportTypes = e.getSupportedExportTypes();
			for (BCnExternalSystemDataExportType supportedExportType : supportedExportTypes) {
				if (BCsObjectUtils.objectsEqual(supportedExportType, aExportType)) {
					return true;
				}
			}
			return false;

		}).collect(Collectors.toList());

		if (exportProviderList.size() != 1) {
			throw new IllegalStateException("Unsupported export type!");
		}

		BCiExternalEssorExportProvider essorExportProvider = exportProviderList.get(0);
		return essorExportProvider;
	}

	private void importData(
			final BCnMandant aMandant,
			InputStream aIs,
			BCiDataParser<BCiEssorPayment, ?> aParser,
			final BCiProgressHolder aProgressHolder,
			final StringBuilder aViolationCollector) {

		aParser.parse(aIs, BUFFER_THRESHOLD, aBuffer -> {
			aProgressHolder.update();

			getTransactionalConcurrencyMediator().execute(() -> {
				BCsCommonUtils.logExecutionTime(
						() -> essorImportProvider.importData(aMandant, aBuffer, aViolationCollector),
						"ESSOR import",
						getLogger());

			}, BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND, "ESSOR import");
		});

	}
}
