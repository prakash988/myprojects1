package com.bcpraha.prj.psafs.bl.core.extsys.common;

import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.time.LocalDate;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.BiFunction;
import java.util.function.Consumer;
import java.util.function.Function;

import javax.annotation.PostConstruct;
import javax.validation.ConstraintViolation;
import javax.validation.Validation;
import javax.validation.Validator;
import javax.validation.ValidatorFactory;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.LockMode;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.CollectionUtils;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.spring.orm.concurrency.BCiTransactionalConcurrencyMediator;
import com.bcpraha.common.spring.orm.concurrency.BCiTransactionalConcurrencyMediator.BCnCommandType;
import com.bcpraha.common.spring.orm.util.BCsConcurrencyUtils;
import com.bcpraha.common.util.datamng.parser.csv.BCiCsvParser;
import com.bcpraha.common.util.datamng.parser.csv.converter.BCcDateCsvTypeConverter;
import com.bcpraha.common.util.datamng.parser.csv.io.BCiCsvReader;
import com.bcpraha.common.util.datamng.parser.csv.mapping.BCiCsvMappingStrategy;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.core.common.BCiDataModificationContext;
import com.bcpraha.prj.psafs.bl.core.common.BCiTransactionalOptimisticConcurrencyMediator;
import com.bcpraha.prj.psafs.bl.core.extsys.common.csv.BCcCsvSimpleReader;
import com.bcpraha.prj.psafs.bl.core.extsys.common.csv.BCcLocalDateCsvTypeConverter;
import com.bcpraha.prj.psafs.bl.core.extsys.common.csv.BCcPsafsCsvParser;
import com.bcpraha.prj.psafs.bl.core.extsys.common.csv.BCiDataFiller;
import com.bcpraha.prj.psafs.bl.core.system.BCiBusinessCodeGeneratorProvider;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.common.BCiCommonDAO;
import com.bcpraha.prj.psafs.dal.dao.extsys.BCiExternalSystemDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemLogEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;

/**
 * <p>
 * Title: {@link BCcExternalCommonImportProvider}
 * </p>
 * <p>
 * Description: Abstract import provider parent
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
 * @date 6. 12. 2013 11:36:15
 */
public abstract class BCcExternalCommonImportProvider implements BCiExternalCommonImportProvider {

	@Autowired
	private BCiDaoManager daoManager;

	@Autowired
	private BCiTransactionalOptimisticConcurrencyMediator transactionalConcurrencyMediator;

	@Autowired
	private BCiBusinessCodeGeneratorProvider businessCodeGeneratorProvider;

	private final Logger log = LoggerFactory.getLogger(this.getClass());

	private Validator validator;

	@PostConstruct
	protected void initValidator() {
		ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
		validator = factory.getValidator();
	}

	protected final BCiDaoManager getDaoManager() {
		return daoManager;
	}

	protected final BCiTransactionalConcurrencyMediator getTransactionalConcurrencyMediator() {
		return transactionalConcurrencyMediator;
	}

	protected final BCiBusinessCodeGeneratorProvider getBusinessCodeGeneratorProvider() {
		return businessCodeGeneratorProvider;
	}

	protected final Logger getLogger() {
		return log;
	}

	protected <S, T extends S> BCiCsvParser<S, T> createDefaultCsvParser(
			BCiCsvMappingStrategy<T> aMapper,
			String aEncoding,
			Class<? extends BCiCsvReader> aReaderClass,
			Locale aLocale) {

		BCcPsafsCsvParser<S, T> csvParser = new BCcPsafsCsvParser<>(aMapper);

		Charset charset = Charset.forName(aEncoding);
		csvParser.setCharset(charset);
		csvParser.setReaderClass(aReaderClass);

		csvParser.setBarberCommand(aString -> {
			String s = aString;
			s = StringUtils.defaultIfEmpty(s == null ? null : s.trim(), null);
			return s;
		});

		if (aLocale != null) {
			csvParser.registerConverter(Date.class, new BCcDateCsvTypeConverter(aLocale));
			csvParser.registerConverter(LocalDate.class, new BCcLocalDateCsvTypeConverter(aLocale));
		}
		else {
			csvParser.registerConverter(LocalDate.class, new BCcLocalDateCsvTypeConverter());
		}
		csvParser.registerConverter(BCiDataFiller.class, (aValue, aMetadata) -> null);

		csvParser.registerCsvReaderCreator(
				BCcCsvSimpleReader.class,
				(aInputStream, aCharset, aDelimiter) -> new BCcCsvSimpleReader(new InputStreamReader(aInputStream, aCharset), aDelimiter));

		return csvParser;
	}

	protected final <T> boolean updateValue(T aNewValue, T aOldValue, Consumer<T> aSetter, boolean aIsChanged) {
		return BCsCommonUtils.updateValue(aNewValue, aOldValue, aSetter, aIsChanged);
	}

	protected final <T extends BCcCommonPersistentEO, S extends BCiExternalImportResultContext> boolean validateAndInsert(
			T aCommonPersistentEO,
			List<String> aIdentification,
			Consumer<T> aInsertFunction,
			S aImportResultContext,
			BCiExternalImportResult<S> aImportResult) {

		boolean isValid = validateUpdate(aCommonPersistentEO, null, aIdentification, true, aImportResultContext, aImportResult);
		if (isValid) {
			aInsertFunction.accept(aCommonPersistentEO);
			aImportResult.incrementInsertedRecordCount(aImportResultContext);
		}
		else {
			aImportResult.incrementFailedRecordCount(aImportResultContext);
		}

		return isValid;

	}

	protected final <S extends BCiExternalImportResultContext> boolean validateUpdate(
			BCcCommonPersistentEO aCommonPersistentEO,
			List<String> aIdentification,
			S aImportResultContext,
			BCiExternalImportResult<S> aImportResult) {

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
		return validateUpdate(aCommonPersistentEO, systemDAO, aIdentification, false, aImportResultContext, aImportResult);
	}

	private <S extends BCiExternalImportResultContext> boolean validateUpdate(
			BCcCommonPersistentEO aCommonPersistentEO,
			BCiCommonDAO aCommonDAO,
			List<String> aIdentification,
			boolean aIsInsertAttempt,
			S aImportResultContext,
			BCiExternalImportResult<S> aImportResult) {

		StringBuilder violationCollector = aImportResult.getViolationCollector();

		boolean isValid = validateUpdate(aCommonPersistentEO, aCommonDAO, aIdentification, violationCollector);
		if (!aIsInsertAttempt) {
			if (isValid) {
				aImportResult.incrementUpdatedRecordCount(aImportResultContext);
			}
			else {
				aImportResult.incrementFailedRecordCount(aImportResultContext);
			}
		}
		return isValid;
	}

	/**
	 * @param aCommonPersistentEO object with constraint violations
	 * @param aIdentification identification
	 * @param aViolationCollector The violation collector
	 * @return <code>true</code> if a given object is valid, otherwise <code>false</code>
	 */
	protected final boolean validateInsert(
			BCcCommonPersistentEO aCommonPersistentEO,
			final List<String> aIdentification,
			StringBuilder aViolationCollector) {
		return validateUpdate(aCommonPersistentEO, null, aIdentification, aViolationCollector);
	}

	/**
	 * @param aCommonPersistentEO object with constraint violations
	 * @param aCommonDAO corresponding DAO
	 * @param aViolationCollector The violation collector
	 * @return <code>true</code> if a given object is valid, otherwise <code>false</code>
	 */
	/* HPTASK simon.kohout 13.10.2020 21:52 remove common dao - use system dao instead */
	protected final boolean validateUpdate(
			BCcCommonPersistentEO aCommonPersistentEO,
			BCiCommonDAO aCommonDAO,
			final List<String> aIdentification,
			StringBuilder aViolationCollector) {

		Set<ConstraintViolation<BCcCommonPersistentEO>> constraintViolations = this.validator.validate(aCommonPersistentEO);

		boolean isValid = CollectionUtils.isEmpty(constraintViolations);
		if (!isValid) {

			if (aCommonDAO != null) {
				aCommonDAO.evict(aCommonPersistentEO);
			}

			handleViolations(constraintViolations, aIdentification, aViolationCollector);
		}
		return isValid;
	}

	protected final <T extends BCcCommonPersistentEO> T validateAndInsertOrUpdate(
			T aCommonPersistentEO,
			BCcDataId aSourceDataId,
			Function<T, T> aInsertFunction,
			StringBuilder aViolationCollector) {

		List<String> dataIdent = List.of(aSourceDataId.toString());
		return validateAndInsertOrUpdate(aCommonPersistentEO, dataIdent, aInsertFunction, aViolationCollector);
	}

	protected final <T extends BCcCommonPersistentEO> T validateAndInsertOrUpdate(
			T aCommonPersistentEO,
			List<String> aDataIdent,
			Function<T, T> aInsertFunction,
			StringBuilder aViolationCollector) {

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		if (aCommonPersistentEO.getDataId() == null) {
			if (validateInsert(aCommonPersistentEO, aDataIdent, aViolationCollector)) {
				return aInsertFunction.apply(aCommonPersistentEO);
			}
		}
		else if (validateUpdate(aCommonPersistentEO, systemDAO, aDataIdent, aViolationCollector)) {
			return aCommonPersistentEO;
		}
		return null;
	}

	/**
	 * Common handling of the violations. It can be overwritten in the descendants
	 *
	 * @param aConstraintViolations the constraint violations
	 * @param aIdentification the the identification of the data
	 * @param aViolationCollector the violation collector
	 */
	protected void handleViolations(
			Set<ConstraintViolation<BCcCommonPersistentEO>> aConstraintViolations,
			List<String> aIdentification,
			StringBuilder aViolationCollector) {

		StringBuilder violations = new StringBuilder();
		for (ConstraintViolation<BCcCommonPersistentEO> violation : aConstraintViolations) {
			violations.append(violation.toString()).append("\n");
		}

		handleViolations(violations.toString(), aIdentification, aViolationCollector);
	}

	/**
	 * Common handling of the violations. It can be overwritten in the descendants
	 *
	 * @param aViolations the constraint violations
	 * @param aIdentification the the identification of the data
	 * @param aViolationCollector the violation collector
	 */
	protected void handleViolations(
			String aViolations,
			List<String> aIdentification,
			StringBuilder aViolationCollector) {

		String msg = "[SKIPPED] Constraint violation report:\n" + "CSV line identification: " + aIdentification.toString() + "\n"
				+ "Violations:\n" + aViolations;

		getLogger().error(msg);
		aViolationCollector.append("\n").append(msg);
	}

	protected void executeBatchImport(
			BiFunction<BCcDataId, Integer, List<BCcDataId>> aPageLoader,
			BCiImportUpdateCommand aImportUpdateCommand,
			BCcDataId aExternalSystemLogId,
			Integer aPageSize,
			Integer aBufferSize) {

		BCiExternalSystemDAO externalSystemDAO = getDaoManager().getExternalSystemDAO();

		AtomicReference<BCcDataId> lastIdReference = new AtomicReference<>(null);
		boolean availableData = true;
		while (availableData) {

			List<BCcDataId> dataPage = getTransactionalConcurrencyMediator().execute(
					() -> aPageLoader.apply(lastIdReference.get(), aPageSize),
					BCnCommandType.NO_TRANSACTIONAL_COMMAND,
					"Import update");

			if (!dataPage.isEmpty()) {

				BCsConcurrencyUtils.executeInBatch(
						dataPage,
						aBuffer -> {

							BCcExternalSystemLogEO externalSystemLogEO = externalSystemDAO.getExternalSystemLog(aExternalSystemLogId, LockMode.NONE);

							StringBuilder sb = new StringBuilder();
							BCcDataId lastId = null;
							for (BCcDataId dataId : aBuffer) {
								aImportUpdateCommand.updateImportedData(dataId, externalSystemLogEO, sb);
								lastId = dataId;
							}

							lastIdReference.set(lastId);
							if (sb.length() > 0) {
								getLogger().warn("Import update :" + sb);
							}
						},
						aBufferSize,
						getTransactionalConcurrencyMediator(),
						BCnCommandType.NO_TRANSACTIONAL_COMMAND);
			}
			if (aPageSize > dataPage.size()) {
				availableData = false;
			}
		}
	}

	protected <T> void executeBatchImport(
			BCiBatchImportUpdateCommand<T> aBatchImportUpdateCommand,
			T aContext,
			Integer aPageSize) {

		AtomicReference<BCcDataId> lastDataIdReference = new AtomicReference<>(null);
		boolean availableData = true;
		while (availableData) {

			StringBuilder sb = new StringBuilder();

			BCcDataId lastDataId = getTransactionalConcurrencyMediator().execute(
					() -> aBatchImportUpdateCommand.updateImportedData(aContext, lastDataIdReference.get(), aPageSize, sb),
					BCnCommandType.NO_TRANSACTIONAL_COMMAND,
					"Import batch update");

			if (sb.length() > 0) {
				getLogger().warn("Import update :" + sb);
			}

			availableData = lastDataId != null;
			lastDataIdReference.set(lastDataId);
		}
	}

	protected interface BCiImportUpdateCommand {

		void updateImportedData(BCcDataId aDataId, BCcExternalSystemLogEO aExternalSystemLogEO, StringBuilder aViolationCollector);

	}

	protected interface BCiBatchImportUpdateCommand<T> {

		BCcDataId updateImportedData(T aContext, BCcDataId aLastDataId, Integer aRecordCount, StringBuilder aViolationCollector);

	}

	protected BCcDataModificationContext createModificationContext(BCiSessionUser aSessionUser) {

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
		BCcUserEO userEO = systemDAO.getUser(aSessionUser.getUserId(), LockMode.NONE);

		return createModificationContext(userEO);
	}

	protected BCcDataModificationContext createModificationContext(BCcUserEO aModificationUserEO) {
		BCcDataModificationContext modificationContext = new BCcDataModificationContext(
				aModificationUserEO,
				BCsDateTimeUtils.createCurrentDate());
		return modificationContext;
	}

	protected static final class BCcDataModificationContext implements BCiDataModificationContext {

		private final BCcUserEO modificationUser;
		private final Date modificationDate;

		private BCcDataModificationContext(BCcUserEO aModificationUser, Date aModificationDate) {
			modificationUser = aModificationUser;
			modificationDate = aModificationDate;
		}

		@Override
		public BCcDataId getModificationUserId() {
			return modificationUser.getUserId();
		}

		@Override
		public Date getModificationDate() {
			return modificationDate;
		}

		public BCcUserEO getModificationUser() {
			return modificationUser;
		}
	}


}
