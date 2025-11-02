package com.bcpraha.prj.psafs.bl.core.extsys.arcad;

import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.BCiDocumentOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.spring.orm.concurrency.BCiTransactionalConcurrencyMediator;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.common.util.async.BCiProgressHolder;
import com.bcpraha.common.util.datamng.parser.BCiDataParser;
import com.bcpraha.common.util.datamng.parser.csv.BCcCsvParser;
import com.bcpraha.common.util.datamng.parser.csv.BCiCsvParser;
import com.bcpraha.common.util.datamng.parser.csv.io.BCcCsvRegexReader;
import com.bcpraha.common.util.datamng.parser.csv.mapping.BCcCsvAnnotationTranslateMappingStrategy;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemDataExportType;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemOperationType;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.core.extsys.arcad.dealer.BCcArcadDealer;
import com.bcpraha.prj.psafs.bl.core.extsys.arcad.dealer.BCcArcadDealerStreet;
import com.bcpraha.prj.psafs.bl.core.extsys.arcad.dealer.BCiArcadDealer;
import com.bcpraha.prj.psafs.bl.core.extsys.arcad.dealer.BCiArcadDealerStreet;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCcExternalCommonProvider;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCsExternalProviderUtils;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;

/**
 * <p>
 * Title: {@link BCcExternalArcadProvider}
 * </p>
 * <p>
 * Description: External Arcad provider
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
 * @date 3. 12. 2013 11:42:18
 */
@Service
public class BCcExternalArcadProvider extends BCcExternalCommonProvider implements BCiExternalArcadProvider {

	private static final int BUFFER_THRESHOLD = 1;

	@Autowired
	private BCiExternalArcadImportProvider importProvider;

	@Override
	protected String getExternalSystemCode(BCnMandant aMandant) {

		switch (aMandant) {
		case PEUGEOT:
			return "ARCAP";
		case CITROEN:
			return "ARCAC";
		case DS:
			return "ARCAD";
		default:
			throw new IllegalArgumentException("Unknown mandant [" + aMandant + "]!");
		}
	}

	@Override
	public BCnExternalSystemDataExportType[] getSupportedDataExportTypes() {
		return new BCnExternalSystemDataExportType[0];
	}

	@Override
	public void importExternalData(BCiSessionUser aSessionUser, final BCcProcessTask<BCcDataId> aProcessTask) {
		importData(aSessionUser, BCnMandant.PEUGEOT, aProcessTask);
		importData(aSessionUser, BCnMandant.CITROEN, aProcessTask);
		importData(aSessionUser, BCnMandant.DS, aProcessTask);
	}

	private void importData(BCiSessionUser aSessionUser, BCnMandant aMandant, BCcProcessTask<BCcDataId> aProcessTask) {

		//parser initialization
		BCiCsvParser<BCiArcadDealer, BCcArcadDealer> csvParser = new BCcCsvParser<>(
				new BCcCsvAnnotationTranslateMappingStrategy<>(BCcArcadDealer.class));
		csvParser.registerConverter(BCiArcadDealerStreet.class, (aValue, aMetadata) -> {

			String[] result = BCsCommonUtils.normalizeStreetString(aValue);
			if (result.length < 2) {
				getLogger().warn("Could not parse the street name/number properly because it is ill-posed! StreetString: [" + aValue + "]");
				return new BCcArcadDealerStreet(aValue, null);
			}
			else {
				return new BCcArcadDealerStreet(result[0], result[1]);
			}
		});
		Charset charset = Charset.forName(BCcExternalArcadConfiguration.getEncoding());
		csvParser.setCharset(charset);
		csvParser.setReaderClass(BCcCsvRegexReader.class);
		csvParser.inferDelimiter(BCcArcadDealer.class);
		csvParser.setBarberCommand(aString -> {
			String s = aString;
			s = StringUtils.defaultIfEmpty(s == null ? null : s.trim(), null);
			return s;
		});

		importData(
				aSessionUser,
				BCcExternalArcadConfiguration.getSourcePathFor(aMandant),
				BCcExternalArcadConfiguration.getFilePatternFor(aMandant),
				BCcExternalArcadConfiguration.getArchivePath(),
				csvParser,
				BUFFER_THRESHOLD,
				BCsExternalProviderUtils::loadDataStream,
				Long::valueOf,
				(aInputStream, aParser, aProgressHolder, aViolationCollector) -> importData(
						aMandant,
						aInputStream,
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
						"ARCAD IMPORT",
						aSessionUser.getUserDisplayName(),
						BCcExternalArcadConfiguration.getCcEmailAddresses(),
						aThrowable,
						aEntryCount,
						aFailedLines,
						aAdditionalInfo,
						aOperationDuration,
						aThrowable != null),
				aProcessTask);
	}

	private void importData(
			final BCnMandant aMandant,
			InputStream aIs,
			BCiDataParser<BCiArcadDealer, ?> aParser,
			final BCiProgressHolder aProgressHolder,
			final StringBuilder aViolationCollector) {

		List<BCiArcadDealer> arcadDealerList = aParser.parse(aIs);
		arcadDealerList.sort((aO1, aO2) -> {
			String hh1 = aO1.getIdHaupthaendler();
			String hh2 = aO2.getIdHaupthaendler();
			String vg1 = aO1.getIdVermittlungsgeber();
			String vg2 = aO2.getIdVermittlungsgeber();
			// @formatter:off
				return hh1 == null && hh2 != null
						? -1
						: hh1 != null && hh2 == null
							? 1
							: vg1 != null && vg2 == null
								? -1
								: vg1 == null && vg2 != null
									? 1
									: 0;
				// @formatter:on
		});

		for (final BCiArcadDealer token : arcadDealerList) {

			aProgressHolder.update();

			getTransactionalConcurrencyMediator().execute(
					() -> importProvider.importData(aMandant, token, aViolationCollector),
					BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND,
					"Arcad import, hldrNrRrdi: " + token.getHldrNrRrdi());
		}
	}

	@Override
	public BCiDocumentOTO exportInternalData(
			BCiSessionUser aSessionUser,
			BCnExternalSystemDataExportType aDataExportType,
			BCcProcessTask<BCcDataId> aProcessTask) {
		throw new UnsupportedOperationException("Method exportInternalData not supported.");
	}

}
