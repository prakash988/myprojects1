package com.bcpraha.prj.psafs.bl.core.extsys.sso;

import java.io.InputStream;
import java.util.HashSet;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.BCiDocumentOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.spring.orm.concurrency.BCiTransactionalConcurrencyMediator.BCnCommandType;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.common.util.async.BCiProgressHolder;
import com.bcpraha.common.util.datamng.parser.BCiDataParser;
import com.bcpraha.common.util.datamng.parser.excel.BCcExcelParser;
import com.bcpraha.common.util.datamng.parser.excel.BCiExcelParser;
import com.bcpraha.common.util.datamng.parser.excel.mapping.BCcExcelAnnotationTranslateMappingStrategy;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemDataExportType;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemOperationType;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCcExternalCommonProvider;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCsExternalProviderUtils;
import com.bcpraha.prj.psafs.bl.core.extsys.sso.user.BCcPsaSsoUser;
import com.bcpraha.prj.psafs.bl.core.extsys.sso.user.BCiPsaSsoUser;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.dealer.BCiDealerDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;

/**
 * <p>
 * Title: {@link BCcExternalPsaSsoProvider}
 * </p>
 * <p>
 * Description: External PSA SSO provider implementation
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
public class BCcExternalPsaSsoProvider extends BCcExternalCommonProvider implements BCiExternalPsaSsoProvider {

	private static final int BUFFER_THRESHOLD = 1;

	@Autowired
	private BCiExternalPsaSsoImportProvider psaSsoImportProvider;

	@Override
	protected String getExternalSystemCode(BCnMandant aMandant) {

		switch (aMandant) {
		case PEUGEOT:
			return "SSOAP";
		case CITROEN:
			return "SSOAC";
		case DS:
			return "SSOAD";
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

	private void importData(BCiSessionUser aSessionUser, final BCnMandant aMandant, final BCcProcessTask<BCcDataId> aProcessTask) {

		BCiExcelParser<BCiPsaSsoUser> excelParser = new BCcExcelParser<>(
				new BCcExcelAnnotationTranslateMappingStrategy<>(BCcPsaSsoUser.class));

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiDealerDAO dealerDAO = daoManager.getDealerDAO();

		BCcDataId mandantId = systemDAO.getMandant(aMandant).getMandantId();

		importData(
				aSessionUser,
				BCcExternalPsaSsoConfiguration.getSourcePathFor(aMandant),
				BCcExternalPsaSsoConfiguration.getFilePatternFor(aMandant),
				BCcExternalPsaSsoConfiguration.getArchivePath(),
				excelParser,
				BUFFER_THRESHOLD,
				BCsExternalProviderUtils::loadDataStream,
				aEntryCount -> {
					Long ssoUserCount = systemDAO.countExternalSsoUsers(mandantId);
					Long dealerPersonCount = dealerDAO.countDealerPersons(mandantId, null);
					return aEntryCount + ssoUserCount + dealerPersonCount;
				},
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
						"SSO IMPORT",
						aSessionUser.getUserDisplayName(),
						BCcExternalPsaSsoConfiguration.getCcEmailAddresses(),
						aThrowable,
						aEntryCount,
						aFailedLines,
						aAdditionalInfo,
						aOperationDuration,
						aThrowable != null),
				aProcessTask
		);
	}

	private void importData(
			final BCnMandant aMandant,
			InputStream aIs,
			BCiDataParser<BCiPsaSsoUser, ?> aParser,
			final BCiProgressHolder aProgressHolder,
			final StringBuilder aViolationCollector) {

		final Set<BCcDataId> importedSsoUserIdSet = new HashSet<>();

		aParser.parse(aIs, BUFFER_THRESHOLD, aBuffer -> {

			aProgressHolder.update();

			BCcDataId externalSsoUserId = getTransactionalConcurrencyMediator().execute(() -> {
				if (aBuffer == null || aBuffer.isEmpty()) {
					return null;
				}
				return psaSsoImportProvider.importData(aMandant, aBuffer.get(0), aViolationCollector);
			}, BCnCommandType.NO_TRANSACTIONAL_COMMAND, "SSO import");

			if (externalSsoUserId != null) {
				importedSsoUserIdSet.add(externalSsoUserId);
			}

		});

		getTransactionalConcurrencyMediator().execute(() -> psaSsoImportProvider.afterImport(
				aMandant,
				importedSsoUserIdSet,
				BCcExternalPsaSsoConfiguration.getPermanentSsoUserIdentSet(),
				aProgressHolder),
				BCnCommandType.NO_TRANSACTIONAL_COMMAND, "SSO import - after import");

		getLogger().info("[" + importedSsoUserIdSet.size() + "] SSO users imported for mandant [" + aMandant.getName() + "]!");
	}

	@Override
	public BCiDocumentOTO exportInternalData(
			BCiSessionUser aSessionUser,
			BCnExternalSystemDataExportType aDataExportType,
			BCcProcessTask<BCcDataId> aProcessTask) {
		throw new UnsupportedOperationException("Method exportInternalData not supported.");
	}
}
