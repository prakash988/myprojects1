package com.bcpraha.prj.psafs.bl.core.extsys.ao;

import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.function.Predicate;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.i18n.LocaleContextHolder;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.spring.orm.concurrency.BCiTransactionalConcurrencyMediator;
import com.bcpraha.common.spring.orm.concurrency.BCiTransactionalConcurrencyMediator.BCnCommandType;
import com.bcpraha.common.util.datamng.parser.csv.BCcCsvParser;
import com.bcpraha.common.util.datamng.parser.csv.BCiCsvParser;
import com.bcpraha.common.util.datamng.parser.csv.io.BCcCsvFixedLengthReader;
import com.bcpraha.common.util.datamng.parser.csv.mapping.BCcCsvAnnotationTranslateMappingStrategy;
import com.bcpraha.common.util.datatype.BCsCalendarUtils;
import com.bcpraha.common.util.exception.BCxParsingException;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeState;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.core.extsys.ao.data.BCiCarLineDependentAOData;
import com.bcpraha.prj.psafs.bl.core.extsys.ao.data.BCiCommonAOData;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCcExternalCommonImportProvider;
import com.bcpraha.prj.psafs.dal.dao.car.BCiCarDAO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarLineEO;

/**
 * <p>
 * Title: {@link BCcExternalAOCommonImportProvider}
 * </p>
 * <p>
 * Description: External AO Common import provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 13.07.2018 14:50
 */
public abstract class BCcExternalAOCommonImportProvider<T extends BCiCommonAOData> extends BCcExternalCommonImportProvider
		implements BCiExternalAOCommonImportProvider {

	private static final Integer DELTA_BUFFER_THRESHOLD = 100;

	private static final Integer DATA_DURABILITY_IN_DAYS = 30;

	@Autowired
	private BCiTransactionalConcurrencyMediator transactionalConcurrencyMediator;

	@Override
	public void importData(
			BCnMandant aMandant,
			InputStream aInputStream,
			Date aImportDate,
			BCiAOImportResult aImportResult) {

		Class<? extends T> exportDataClass = getExportDataClass(aMandant);
		BCiCsvParser<T, ?> parser = new BCcCsvParser<>(new BCcCsvAnnotationTranslateMappingStrategy<>(exportDataClass));

		parser.setCharset(Charset.forName(BCcExternalAOConfiguration.getEncoding()));
		parser.setReaderClass(BCcCsvFixedLengthReader.class);
		parser.setBarberCommand(aString -> {

			String s = aString;
			s = StringUtils.defaultIfEmpty(s == null ? null : s.trim(), null);

			return s;
		});

		parser.registerConverter(BCnCarModelAttributeState.class, (aValue, aMetadata) -> {
			BCnCarModelAttributeState attributeState = BCnCarModelAttributeState.findItem(aValue);
			if (attributeState == null) {
				throw new BCxParsingException("The value [" + aValue + "] could not have been parsed as a "
						+ BCnCarModelAttributeState.class.getSimpleName() + "!", null);
			}
			return attributeState;
		});

		Predicate<T> predicate = resolveInputFilterPredicate(aMandant);

		parser.parse(
				aInputStream,
				DELTA_BUFFER_THRESHOLD,
				predicate,
				aBuffer -> transactionalConcurrencyMediator.execute(() -> importData(
						aMandant,
						aBuffer,
						aImportResult.getViolationCollector(),
						aImportDate),
						BCnCommandType.NO_TRANSACTIONAL_COMMAND, "Import - " + getFilePrefix())
		);

		aImportResult.appendResult(getFilePrefix(), parser.getParsedEntryCount(), parser.getFailedLineNumbers());

		resolveOutdatedData(aMandant, aImportDate);
	}

	protected Predicate<T> resolveInputFilterPredicate(BCnMandant aMandant) {
		return null;
	}

	private void resolveOutdatedData(BCnMandant aMandant, Date aImportDate) {

		Calendar calendar = BCsCalendarUtils.getCalendarInstance(LocaleContextHolder.getTimeZone(), LocaleContextHolder.getLocale());
		calendar.setTime(aImportDate);

		calendar.add(Calendar.DATE, -DATA_DURABILITY_IN_DAYS);
		Date minimalImportDate = calendar.getTime();

		getTransactionalConcurrencyMediator().execute(
				() -> processOutdatedData(aMandant, minimalImportDate, BCnCarModelAttributeState.CLOSED),
				BCnCommandType.NO_TRANSACTIONAL_COMMAND,
				"Processing outdated data - " + getFilePrefix());
	}

	protected boolean validateImportDate(
			Date aLastImportDate,
			Date aImportDate,
			final List<String> aIdentification,
			StringBuilder aViolationCollector) {

		if (aLastImportDate != null && aImportDate != null && aLastImportDate.after(aImportDate)) {
			String msg =
					"The imported data are older then the already existing data!\n" + "CSV line identification: " + aIdentification.toString() + "\n"
							+ "The last import date [ " + aLastImportDate + "] is newer than [" + aImportDate + "]!";

			logError(aViolationCollector, msg);
			return false;
		}

		return true;
	}

	protected List<String> resolveIdentifierCode(T aCommonAOData) {

		String identifier = aCommonAOData.getIdentifier();

		if (StringUtils.isEmpty(identifier)) {
			getLogger().warn("[SKIPPED] The data identifier is missing!");
			return null;
		}

		List<String> dataIdent = Collections.singletonList(identifier);
		return dataIdent;

	}

	protected BCcExternalCarLineEO resolveExternalCarLine(
			BCcDataId aMandantId,
			BCiCarLineDependentAOData aCarLineDependentAOData,
			Map<String, BCcExternalCarLineEO> aCarLineCache) {

		BCiCarDAO carDAO = getDaoManager().getCarDAO();

		String carLineIdentifier = aCarLineDependentAOData.getCarLineCode();
		BCcExternalCarLineEO externalCarLineEO = aCarLineCache.computeIfAbsent(carLineIdentifier, (aKey) ->
				carDAO.findExternalCarLine(aMandantId, aKey));

		return externalCarLineEO;
	}

	protected void logInfo(StringBuilder aViolationCollector, String aMsg) {
		getLogger().info(aMsg);
		if (aViolationCollector != null) {
			aViolationCollector.append("\n[INFO] ").append(aMsg);
		}
	}

	protected void logWarning(StringBuilder aViolationCollector, String aMsg) {
		getLogger().warn(aMsg);
		if (aViolationCollector != null) {
			aViolationCollector.append("\n[WARNING] ").append(aMsg);
		}
	}

	protected void logError(StringBuilder aViolationCollector, String aMsg) {
		getLogger().error(aMsg);
		if (aViolationCollector != null) {
			aViolationCollector.append("\n[ERROR] ").append(aMsg);
		}
	}

	protected abstract boolean importData(
			BCnMandant aMandant,
			List<T> aDataList,
			StringBuilder aViolationCollector,
			Date aImportDate);

	protected abstract void processOutdatedData(
			BCnMandant aMandant,
			Date aMinimalImportDate,
			BCnCarModelAttributeState aOutdatedAttributeState);

	protected abstract Class<? extends T> getExportDataClass(BCnMandant aMandant);

	/**
	 * @return the transactionalConcurrencyMediator
	 */
	protected final BCiTransactionalConcurrencyMediator getTransactionalConcurrencyMediator() {
		return transactionalConcurrencyMediator;
	}
}
