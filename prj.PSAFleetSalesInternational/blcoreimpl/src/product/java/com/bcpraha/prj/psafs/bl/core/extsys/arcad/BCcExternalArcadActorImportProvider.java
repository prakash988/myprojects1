package com.bcpraha.prj.psafs.bl.core.extsys.arcad;

import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.apache.commons.lang3.BooleanUtils;
import org.apache.commons.lang3.StringUtils;
import org.hibernate.LockMode;
import org.slf4j.Logger;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.spring.orm.concurrency.BCiTransactionalConcurrencyMediator;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.async.BCiProgressHolder;
import com.bcpraha.common.util.datamng.parser.csv.BCiCsvParser;
import com.bcpraha.common.util.datamng.parser.csv.io.BCcCsvFixedLengthReader;
import com.bcpraha.common.util.datamng.parser.csv.mapping.BCcCsvAnnotationTranslateMappingStrategy;
import com.bcpraha.common.util.exception.BCxParsingException;
import com.bcpraha.prj.psafs.bl.core.extsys.arcad.data.BCcArcadActor;
import com.bcpraha.prj.psafs.bl.core.extsys.arcad.data.BCiArcadActor;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCcAbstractExternalImportResult;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCcExternalImportInitConfiguration;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalImportInitConfiguration;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalImportLogCommand;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalImportResultContext;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalSystemConfiguration;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalSystemConfigurationResolver;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.extsys.BCiExternalSystemDAO;
import com.bcpraha.prj.psafs.dal.dao.extsys.arcad.BCiArcadDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemLogEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.arcad.BCcArcadActorEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;

/**
 * <p>
 * Title: {@link BCcExternalArcadActorImportProvider}
 * </p>
 * <p>
 * Description: Arcad dealer import provider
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
 * @date 3. 12. 2013 15:33:21
 */
@Service
public class BCcExternalArcadActorImportProvider extends BCcExternalArcadCommonImportProvider
		implements BCiExternalArcadActorImportProvider {

	private static final int BUFFER_THRESHOLD = 500;

	@Override
	public BCiExternalImportInitConfiguration<BCiExternalArcadActorImportResult> resolveImportInitConfiguration() {
		BCcExternalImportInitConfiguration<BCiExternalArcadActorImportResult> initConfiguration = new BCcExternalImportInitConfiguration<>(
				(aExternalLogId, aMetadataResolver) -> new BCcExternalArcadActorImportResult(
						aExternalLogId,
						getLogger()),
				(aInputStream, aProcessTask) -> null);

		return initConfiguration;
	}

	@Override
	public void importData(
			BCiSessionUser aSessionUser,
			BCiExternalSystemConfigurationResolver aExternalSystemConfigurationResolver,
			InputStream aInputStream,
			BCiProgressHolder aProgressHolder,
			BCiExternalImportLogCommand<BCiExternalArcadActorImportResult> aExternalSystemLogCommand,
			BCiExternalArcadActorImportResult aImportResult) {

		BCiCsvParser<BCiArcadActor, BCcArcadActor> csvParser = createCsvParser();

		csvParser.parse(aInputStream, BUFFER_THRESHOLD, aBuffer -> {

			getTransactionalConcurrencyMediator().execute(
					() -> {
						BCiExternalSystemDAO externalSystemDAO = getDaoManager().getExternalSystemDAO();
						BCcExternalSystemLogEO externalSystemLogEO = externalSystemDAO.getExternalSystemLog(
								aImportResult.getExternalSystemLogId(),
								LockMode.NONE);

						for (BCiArcadActor arcadActeur : aBuffer) {
							importActor(arcadActeur, aExternalSystemConfigurationResolver, externalSystemLogEO, aImportResult);
							if (aProgressHolder != null) {
								aProgressHolder.update();
							}
						}
					},
					BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND,
					"Import");

			aImportResult.incrementProcessedRecordCount(aBuffer.size());
			aExternalSystemLogCommand.logImport(aImportResult, false);
		});
	}

	private void importActor(
			BCiArcadActor aArcadActor,
			BCiExternalSystemConfigurationResolver aExternalSystemConfigurationResolver,
			BCcExternalSystemLogEO aExternalSystemLogEO,
			BCiExternalArcadActorImportResult aImportResult) {

		String marketCode = aArcadActor.getCodePays();
		String mandantCode = aArcadActor.getMarque();
		String rrdiNumber = aArcadActor.getCodeActeur();

		BCiExternalSystemConfiguration externalSystemConfiguration = aExternalSystemConfigurationResolver.resolveExternalSystemConfiguration(
				marketCode,
				mandantCode,
				null);

		List<String> recordIdent = Stream.of(mandantCode, marketCode, rrdiNumber)
				.filter(Objects::nonNull)
				.collect(Collectors.toList());

		if (!externalSystemConfiguration.isValidConfiguration()) {
			aImportResult.incrementFailedRecordCount(null);
			aImportResult.appendViolation(null, recordIdent.toString(), "Invalid system configuration!");
			return;
		}

		if (!externalSystemConfiguration.isImportSupported()) {
			return;
		}
		BCiExternalImportResultContext resultContext = aImportResult.resolveResultContext(externalSystemConfiguration.getMarketMandantId());

		if (recordIdent.size() < 3) {
			String msg = "";
			if (mandantCode == null) {
				msg += "mandant,";
			}
			if (marketCode == null) {
				msg += "market,";
			}
			if (rrdiNumber == null) {
				msg += "rrdi_number,";
			}

			aImportResult.incrementFailedRecordCount(resultContext);
			aImportResult.appendViolation(resultContext, recordIdent.toString(), "Invalid data! Missing mandantory fields! [" + msg + "]");
			return;
		}

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiArcadDAO arcadDAO = daoManager.getArcadDAO();

		BCcArcadActorEO arcadActorEO = arcadDAO.findArcadActor(
				externalSystemConfiguration.getMarketMandantId(),
				rrdiNumber);

		if (arcadActorEO == null) {
			BCcMarketMandantEO marketMandantEO = systemDAO.getMarketMandant(externalSystemConfiguration.getMarketMandantId());

			arcadActorEO = new BCcArcadActorEO();
			arcadActorEO.setMarketMandant(marketMandantEO);
			arcadActorEO.setRrdiNumber(rrdiNumber);

			fillArcadActor(arcadActorEO, aArcadActor, aExternalSystemLogEO);
			validateAndInsert(
					arcadActorEO,
					recordIdent,
					arcadDAO::insertArcadActor,
					resultContext,
					aImportResult);
		}
		else {
			boolean isChanged = fillArcadActor(arcadActorEO, aArcadActor, aExternalSystemLogEO);
			if (isChanged) {
				validateUpdate(arcadActorEO, recordIdent, resultContext, aImportResult);
			}
		}
	}

	private boolean fillArcadActor(
			BCcArcadActorEO aTargetEO,
			BCiArcadActor aSource,
			BCcExternalSystemLogEO aExternalSystemLogEO) {

		String refTypeActeur = StringUtils.isNotEmpty(aSource.getRefTypeActeurCible())
				? aSource.getRefTypeActeurCible()
				: aSource.getRefTypeActeur();

		boolean isChanged = updateValue(aSource.getFrrBrsNumber(), aTargetEO.getFrrBrsNumber(), aTargetEO::setFrrBrsNumber, false);
		isChanged = updateValue(refTypeActeur, aTargetEO.getRefTypeActeur(), aTargetEO::setRefTypeActeur, isChanged);
		isChanged = updateValue(aSource.getMotDirecteur(), aTargetEO.getMotDirecteur(), aTargetEO::setMotDirecteur, isChanged);
		isChanged = updateValue(aSource.getNomCommercial(), aTargetEO.getNomCommercial(), aTargetEO::setNomCommercial, isChanged);
		isChanged = updateValue(aSource.getRaisonSociale(), aTargetEO.getRaisonSociale(), aTargetEO::setRaisonSociale, isChanged);
		isChanged = updateValue(aSource.getDateCreAmont(), aTargetEO.getDateCreAmont(), aTargetEO::setDateCreAmont, isChanged);
		isChanged = updateValue(aSource.getDateRes(), aTargetEO.getDateRes(), aTargetEO::setDateRes, isChanged);
		isChanged = updateValue(aSource.getMarque(), aTargetEO.getCodeMarque(), aTargetEO::setCodeMarque, isChanged);
		isChanged = updateValue(aSource.getCodePays(), aTargetEO.getCodePays(), aTargetEO::setCodePays, isChanged);
		isChanged = updateValue(aSource.getCodePaysI(), aTargetEO.getCodePaysI(), aTargetEO::setCodePaysI, isChanged);
		isChanged = updateValue(BooleanUtils.isTrue(aSource.getIndApv()), aTargetEO.isIndApv(), aTargetEO::setIndApv, isChanged);
		isChanged = updateValue(BooleanUtils.isTrue(aSource.getIndPr()), aTargetEO.isIndPr(), aTargetEO::setIndPr, isChanged);
		isChanged = updateValue(BooleanUtils.isTrue(aSource.getIndVn()), aTargetEO.isIndVn(), aTargetEO::setIndVn, isChanged);
		isChanged = updateValue(BooleanUtils.isTrue(aSource.getIndVo()), aTargetEO.isIndVo(), aTargetEO::setIndVo, isChanged);
		isChanged = updateValue(BooleanUtils.isTrue(aSource.getIndVl()), aTargetEO.isIndVl(), aTargetEO::setIndVl, isChanged);
		isChanged = updateValue(BooleanUtils.isTrue(aSource.getIndApvl()), aTargetEO.isIndApvl(), aTargetEO::setIndApvl, isChanged);
		isChanged = updateValue(aSource.getDateDebVn(), aTargetEO.getDateDebVn(), aTargetEO::setDateDebVn, isChanged);
		isChanged = updateValue(aSource.getDateFinVn(), aTargetEO.getDateFinVn(), aTargetEO::setDateFinVn, isChanged);
		isChanged = updateValue(aSource.getDateDebPr(), aTargetEO.getDateDebPr(), aTargetEO::setDateDebPr, isChanged);
		isChanged = updateValue(aSource.getDateFinPr(), aTargetEO.getDateFinPr(), aTargetEO::setDateFinPr, isChanged);
		isChanged = updateValue(aSource.getDateDebApv(), aTargetEO.getDateDebApv(), aTargetEO::setDateDebApv, isChanged);
		isChanged = updateValue(aSource.getDateFinApv(), aTargetEO.getDateFinApv(), aTargetEO::setDateFinApv, isChanged);
		isChanged = updateValue(aSource.getDateDebVo(), aTargetEO.getDateDebVo(), aTargetEO::setDateDebVo, isChanged);
		isChanged = updateValue(aSource.getDateFinVo(), aTargetEO.getDateFinVo(), aTargetEO::setDateFinVo, isChanged);
		isChanged = updateValue(aSource.getDateDebVl(), aTargetEO.getDateDebVl(), aTargetEO::setDateDebVl, isChanged);
		isChanged = updateValue(aSource.getDateFinVl(), aTargetEO.getDateFinVl(), aTargetEO::setDateFinVl, isChanged);
		isChanged = updateValue(aSource.getDateDebApvl(), aTargetEO.getDateDebApvl(), aTargetEO::setDateDebApvl, isChanged);
		isChanged = updateValue(aSource.getDateFinApvl(), aTargetEO.getDateFinApvl(), aTargetEO::setDateFinApvl, isChanged);
		isChanged = updateValue(aSource.getDatePerteVn(), aTargetEO.getDatePerteVn(), aTargetEO::setDatePerteVn, isChanged);
		isChanged = updateValue(aSource.getDatePertePr(), aTargetEO.getDatePertePr(), aTargetEO::setDatePertePr, isChanged);
		isChanged = updateValue(aSource.getDatePerteApv(), aTargetEO.getDatePerteApv(), aTargetEO::setDatePerteApv, isChanged);
		isChanged = updateValue(aSource.getDatePerteVo(), aTargetEO.getDatePerteVo(), aTargetEO::setDatePerteVo, isChanged);
		isChanged = updateValue(aSource.getDatePerteVl(), aTargetEO.getDatePerteVl(), aTargetEO::setDatePerteVl, isChanged);
		isChanged = updateValue(aSource.getDatePerteApvl(), aTargetEO.getDatePerteApvl(), aTargetEO::setDatePerteApvl, isChanged);
		isChanged = updateValue(aSource.getRuePrinc(), aTargetEO.getRuePrinc(), aTargetEO::setRuePrinc, isChanged);
		isChanged = updateValue(aSource.getLieuPrinc(), aTargetEO.getLieuPrinc(), aTargetEO::setLieuPrinc, isChanged);
		isChanged = updateValue(aSource.getCodePostalPrinc(), aTargetEO.getCodePostalPrinc(), aTargetEO::setCodePostalPrinc, isChanged);
		isChanged = updateValue(aSource.getVillePrinc(), aTargetEO.getVillePrinc(), aTargetEO::setVillePrinc, isChanged);
		isChanged = updateValue(aSource.getCodePaysPrinc(), aTargetEO.getCodePaysPrinc(), aTargetEO::setCodePaysPrinc, isChanged);
		isChanged = updateValue(aSource.getLibPaysPrinc(), aTargetEO.getLibPaysPrinc(), aTargetEO::setLibPaysPrinc, isChanged);
		isChanged = updateValue(aSource.getProvPrinc(), aTargetEO.getProvPrinc(), aTargetEO::setProvPrinc, isChanged);
		isChanged = updateValue(aSource.getLanguePrinc(), aTargetEO.getLanguePrinc(), aTargetEO::setLanguePrinc, isChanged);
		isChanged = updateValue(aSource.getRespPrinc(), aTargetEO.getRespPrinc(), aTargetEO::setRespPrinc, isChanged);
		isChanged = updateValue(aSource.getEmailPrinc(), aTargetEO.getEmailPrinc(), aTargetEO::setEmailPrinc, isChanged);
		isChanged = updateValue(aSource.getTelPrinc(), aTargetEO.getTelPrinc(), aTargetEO::setTelPrinc, isChanged);
		isChanged = updateValue(aSource.getFaxPrinc(), aTargetEO.getFaxPrinc(), aTargetEO::setFaxPrinc, isChanged);
		isChanged = updateValue(aSource.getNumSiren(), aTargetEO.getNumSiren(), aTargetEO::setNumSiren, isChanged);
		isChanged = updateValue(aSource.getCodeFiscal(), aTargetEO.getCodeFiscal(), aTargetEO::setCodeFiscal, isChanged);

		if (isChanged) {
			aTargetEO.setLastExternalSystemLog(aExternalSystemLogEO);
		}

		return isChanged;
	}

	@Override
	public void afterImport(BCiSessionUser aSessionUser, BCiExternalArcadActorImportResult aImportResult) {
		BCcDataId externalSystemLogId = aImportResult.getExternalSystemLogId();

		executeMarketMandantDependentArcadOperation(
				externalSystemLogId,
				aImportResult,
				(aMarketMandantId) -> {
					updateDealers(aSessionUser, aMarketMandantId, externalSystemLogId);
					updateDealerWebDacNumbers(aSessionUser, aMarketMandantId, externalSystemLogId);
					updateDealerSalesAreaAssignments(aSessionUser, aMarketMandantId, externalSystemLogId);
					updateCentralAccountWebDacNumber(aSessionUser, aMarketMandantId, externalSystemLogId);
				});

		updateCustomerRrdiNumbers(externalSystemLogId);

	}

	private BCiCsvParser<BCiArcadActor, BCcArcadActor> createCsvParser() {

		BCiCsvParser<BCiArcadActor, BCcArcadActor> csvParser = createDefaultCsvParser(
				new BCcCsvAnnotationTranslateMappingStrategy<>(BCcArcadActor.class),
				BCcExternalArcadConfiguration.getEncoding(),
				BCcCsvFixedLengthReader.class,
				LocaleContextHolder.getLocale());

		csvParser.registerConverter(Boolean.class, (aValue, aMetadata) -> {
			if (StringUtils.isEmpty(aValue)) {
				return false;
			}
			if ("Y".equalsIgnoreCase(aValue)) {
				return true;
			}
			if ("N".equalsIgnoreCase(aValue)) {
				return false;
			}
			throw new BCxParsingException("The value [" + aValue + "] could not have been parsed as a Boolean!", null);

		});

		return csvParser;
	}

	@Override
	public void updateExternalArcadData(BCiSessionUser aSessionUser) {
		updateInvalidExternalActorRelatedData(aSessionUser);
	}

	private static final class BCcExternalArcadActorImportResult extends BCcAbstractExternalImportResult<BCiExternalImportResultContext>
			implements BCiExternalArcadActorImportResult {

		private Map<BCcDataId, BCiExternalImportResultContext> resultContextMap;

		private static final String DATA_CONTEXT_CODE = "ARCAD_ACTOR";

		/**
		 * @param aExternalLogId log id
		 * @param aLogger logger
		 */
		private BCcExternalArcadActorImportResult(BCcDataId aExternalLogId, Logger aLogger) {
			super(aExternalLogId, aLogger);
		}

		@Override
		public BCiExternalImportResultContext resolveResultContext(BCcDataId aMarketId, BCcDataId aMarketMandantId, String aDataContextCode) {
			if ((aMarketId != null && aMarketMandantId == null) || !BCsObjectUtils.objectsEqual(DATA_CONTEXT_CODE, aDataContextCode)) {
				throw new IllegalArgumentException("Invalid context!");
			}

			return resolveResultContext(aMarketMandantId);
		}

		@Override
		public BCiExternalImportResultContext resolveResultContext(BCcDataId aMarketMandantId) {
			if (resultContextMap == null) {
				resultContextMap = new HashMap<>();
			}

			BCiExternalImportResultContext context = resultContextMap.computeIfAbsent(
					aMarketMandantId,
					marketMandantId -> new BCcArcadActorImportResultContext(aMarketMandantId, DATA_CONTEXT_CODE));

			return context;
		}

		@Override
		protected BCiExternalImportResultContext createTotalContext() {
			return resolveResultContext(null);
		}
	}

	private static final class BCcArcadActorImportResultContext implements BCiExternalImportResultContext {

		private final BCcDataId marketMandantId;
		private final String dataContextCode;

		private BCcArcadActorImportResultContext(BCcDataId aMarketMandantId, String aDataContextCode) {
			marketMandantId = aMarketMandantId;
			dataContextCode = aDataContextCode;
		}

		@Override
		public BCcDataId getMarketId() {
			return null;
		}

		@Override
		public BCcDataId getMarketMandantId() {
			return marketMandantId;
		}

		@Override
		public String getDataContextCode() {
			return dataContextCode;
		}

		@Override
		public boolean equals(Object aOther) {
			if (this == aOther) {
				return true;
			}
			if (aOther == null || getClass() != aOther.getClass()) {
				return false;
			}
			BCcArcadActorImportResultContext that = (BCcArcadActorImportResultContext) aOther;
			return Objects.equals(marketMandantId, that.marketMandantId) && Objects.equals(dataContextCode, that.dataContextCode);
		}

		@Override
		public int hashCode() {
			return Objects.hash(marketMandantId, dataContextCode);
		}
	}
}
