package com.bcpraha.prj.psafs.bl.core.extsys.arcad;

import java.io.InputStream;

import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;
import org.hibernate.LockMode;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.spring.orm.concurrency.BCiTransactionalConcurrencyMediator;
import com.bcpraha.common.util.async.BCiProgressHolder;
import com.bcpraha.common.util.datamng.parser.csv.BCiCsvParser;
import com.bcpraha.prj.psafs.bl.core.extsys.arcad.data.BCiWebDacReference;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCcAbstractExternalImportResult;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCcExternalImportInitConfiguration;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalImportInitConfiguration;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalImportLogCommand;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalImportResult;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalImportResultContext;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalSystemConfigurationResolver;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.extsys.BCiExternalSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemLogEO;

/**
 * <p>
 * Title: {@link BCcExternalArcadWebDacImportProvider}
 * </p>
 * <p>
 * Description: BCcExternalArcadWebDacImportProvider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 02.02.2023 11:13
 */
@Service
public class BCcExternalArcadWebDacImportProvider extends BCcExternalArcadCommonImportProvider
		implements BCiExternalArcadWebDacImportProvider {

	private static final Integer DELTA_BUFFER_THRESHOLD = 500;

	@Autowired
	private BCiExternalArcadWebDacReferenceImportProvider arcadWebDacReferenceImportProvider;

	@Autowired
	private BCiDaoManager daoManager;

	private final Logger log = LoggerFactory.getLogger(BCcExternalArcadWebDacImportProvider.class);

	@Override
	public BCiExternalImportInitConfiguration<BCiExternalImportResult<BCiExternalImportResultContext>> resolveImportInitConfiguration() {
		BCcExternalImportInitConfiguration<BCiExternalImportResult<BCiExternalImportResultContext>> importInitConfiguration = new BCcExternalImportInitConfiguration<>(
				(aExternalSystemLogId, aMetadataResolver) -> new BCcExternalExternalArcadWebDacImportResult(
						aExternalSystemLogId,
						log),
				(aInputStream, aProcessTask) -> null);

		return importInitConfiguration;
	}

	@Override
	public void importData(
			BCiSessionUser aSessionUser,
			BCiExternalSystemConfigurationResolver aExternalSystemConfigurationResolver,
			InputStream aInputStream,
			BCiProgressHolder aProgressHolder,
			BCiExternalImportLogCommand<BCiExternalImportResult<BCiExternalImportResultContext>> aExternalSystemLogCommand,
			BCiExternalImportResult<BCiExternalImportResultContext> aImportResult) throws Exception {

		BCiCsvParser<BCiWebDacReference, ?> parser = arcadWebDacReferenceImportProvider.createCsvParser();

		parser.parse(
				aInputStream,
				DELTA_BUFFER_THRESHOLD,
				null,
				aBuffer -> {
					getTransactionalConcurrencyMediator().execute(
							() -> {

								BCiExternalSystemDAO externalSystemDAO = daoManager.getExternalSystemDAO();
								BCcExternalSystemLogEO externalSystemLogEO = externalSystemDAO.getExternalSystemLog(
										aImportResult.getExternalSystemLogId(),
										LockMode.NONE);

								for (BCiWebDacReference record : aBuffer) {
									arcadWebDacReferenceImportProvider.importData(
											record,
											aExternalSystemConfigurationResolver,
											externalSystemLogEO,
											aImportResult);
								}

							},
							BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND,
							"Arcad webdac import");

					aImportResult.incrementProcessedRecordCount(aBuffer.size());
					aExternalSystemLogCommand.logImport(aImportResult, false);
				}
		);

		if (parser.getFailedLineNumbers() != null && parser.getFailedLineNumbers().length > 0) {
			aImportResult.appendViolation(
					null,
					"ARCAD_WEBDAC_REFERENCE",
					StringUtils.join(parser.getFailedLineNumbers(), ","));
		}

	}

	@Override
	public void afterImport(BCiSessionUser aSessionUser, BCiExternalImportResult<BCiExternalImportResultContext> aImportResult) {
		executeMarketMandantDependentArcadOperation(
				aImportResult.getExternalSystemLogId(),
				aImportResult,
				aMarketMandantId -> {
					updateDealerWebDacNumbers(aSessionUser, aMarketMandantId, aImportResult.getExternalSystemLogId());
					updateCentralAccountWebDacNumber(aSessionUser, aMarketMandantId, aImportResult.getExternalSystemLogId());
				});

	}

	private static final class BCcExternalExternalArcadWebDacImportResult
			extends BCcAbstractExternalImportResult<BCiExternalImportResultContext>
			implements BCiExternalImportResult<BCiExternalImportResultContext> {

		/**
		 * @param aExternalLogId external log id
		 * @param aLogger logger
		 */
		private BCcExternalExternalArcadWebDacImportResult(BCcDataId aExternalLogId, Logger aLogger) {
			super(aExternalLogId, aLogger);
		}

		@Override
		public BCiExternalImportResultContext resolveResultContext(
				BCcDataId aMarketId,
				BCcDataId aMarketMandantId,
				String aDataContextCode) {

			if ((aMarketId != null && aMarketMandantId == null) || aDataContextCode != null) {
				throw new IllegalArgumentException("Invalid context!");
			}

			BCcExternalWebDacImportResultContext resultContext = new BCcExternalWebDacImportResultContext(aMarketMandantId);
			return resultContext;
		}

		@Override
		protected BCiExternalImportResultContext createTotalContext() {
			return resolveResultContext(null, null, null);
		}
	}

	private static final class BCcExternalWebDacImportResultContext implements BCiExternalImportResultContext {

		private final BCcDataId marketMandantId;

		private BCcExternalWebDacImportResultContext(BCcDataId aMarketMandantId) {
			marketMandantId = aMarketMandantId;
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
			return null;
		}

		@Override
		public boolean equals(Object aO) {
			if (this == aO) {
				return true;
			}

			if (aO == null || getClass() != aO.getClass()) {
				return false;
			}

			BCcExternalWebDacImportResultContext that = (BCcExternalWebDacImportResultContext) aO;
			return new EqualsBuilder().append(marketMandantId, that.marketMandantId).isEquals();
		}

		@Override
		public int hashCode() {
			return new HashCodeBuilder(17, 37).append(marketMandantId).toHashCode();
		}
	}
}
