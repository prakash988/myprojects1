package com.bcpraha.prj.hdsm.bl.core.extsys.common;

import java.util.HashMap;
import java.util.Map;

import javax.annotation.PostConstruct;

import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.exception.ExceptionUtils;
import org.slf4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;

import com.bcpraha.common.spring.common.AutowiredLogger;
import com.bcpraha.common.spring.common.aop.BCiCommonAdvisedCommand;
import com.bcpraha.prj.hdsm.bl.common.extsys.BCnExternalSystemDataExportType;
import com.bcpraha.prj.hdsm.bl.common.extsys.BCnExternalSystemOperationType;
import com.bcpraha.prj.hdsm.bl.common.system.BCnMandant;
import com.bcpraha.prj.hdsm.bl.core.common.BCiCommonConcurrencyAdvisor;
import com.bcpraha.prj.hdsm.bl.core.extsys.BCiExternalSystemCoreService;
import com.bcpraha.prj.hdsm.bl.core.extsys.BCiExternalSystemNotificationMailService;
import com.bcpraha.prj.hdsm.common.to.extsys.BCcgdExternalSystemNotificationEmailDataOTO;
import com.bcpraha.prj.hdsm.common.to.extsys.BCigdExternalSystemNotificationEmailDataOTO;
import com.bcpraha.prj.hdsm.dal.dao.BCiDaoManager;
import com.bcpraha.prj.hdsm.dal.dao.extsys.BCiExternalSystemDAO;
import com.bcpraha.prj.hdsm.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.hdsm.dal.eo.extsys.BCcExternalSystemEO;

/**
 * <p>
 * Title: {@link BCcExternalCommonProvider}
 * </p>
 * <p>
 * Description: External common provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 243 $
 * @date 8.3.2013 11:44:10
 */
public abstract class BCcExternalCommonProvider implements BCiExternalCommonProvider {

	@AutowiredLogger
	private final Logger log = null;

	@Autowired
	private BCiDaoManager daoManager;

	@Autowired
	private BCiExternalSystemCoreService externalSystemCoreService;

	@Autowired
	private BCiCommonConcurrencyAdvisor concurrencyAdvisor;

	@Autowired
	private BCiExternalSystemNotificationMailService extsysNotificationMailService;

	private Map<BCnMandant, Long> externalSystemMap;

	@Override
	public final Long getExternalSystemId(BCnMandant aMandant) {
		Long externalSystemId = externalSystemMap.get(aMandant);
		if (externalSystemId == null) {
			throw new IllegalStateException("The external system identifier was not defined for the mandant [" + aMandant + "]!");
		}

		return externalSystemId;
	}

	/**
	 * Gets the external system code for the given mandant
	 *
	 * @param aMandant Mandant
	 * @return the external system code
	 */
	protected abstract String getExternalSystemCode(BCnMandant aMandant);

	/**
	 * Initializes the external system provider
	 */
	@PostConstruct
	protected void initialize() {
		initializeProvider();
	}

	/**
	 * Initializes the external system provider
	 */
	protected void initializeProvider() {
		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
		BCiExternalSystemDAO externalSystemDAO = getDaoManager().getExternalSystemDAO();

		externalSystemMap = new HashMap<>();

		for (BCnMandant mandant : BCnMandant.values()) {
			String externalSystemCode = getExternalSystemCode(mandant);
			if (externalSystemCode == null) {
				continue;
			}
			
			BCcExternalSystemEO externalSystemEO = externalSystemDAO.getExternalSystem(null, externalSystemCode);
			externalSystemMap.put(mandant, externalSystemEO.getExternalSystemId());
		}
	}

	/* Supportive services */

	/**
	 * Logs operation of the external system
	 *
	 * @param aExternalSystemId Identifier of the external system
	 * @param aUserId Identifier of the user
	 * @param aOperationType Type of the operation
	 * @param aDataExportType Data export type
	 * @param aRecordCount Number of processed records
	 * @param aDocumentId Identifier of the associated document
	 * @return The identifier of the external system log
	 */
	protected Long logExternalSystemOperation(
			final Long aExternalSystemId,
			final Long aUserId,
			final BCnExternalSystemOperationType aOperationType,
			final BCnExternalSystemDataExportType aDataExportType,
			final int aRecordCount,
			final Long aDocumentId) {

		Long result = getConcurrencyAdvisor().executeAdvisedWrapped(new BCiCommonAdvisedCommand<Long>() {

			@Override
			public Long execute() {
				Long externalSystemLogId = externalSystemCoreService.logExternalSystemOperation(
						aExternalSystemId,
						aUserId,
						aOperationType,
						aDataExportType,
						aRecordCount,
						aDocumentId);
				return externalSystemLogId;
			}

			@Override
			public String getDescription() {
				return "External provider - log external operation";
			}
		});

		return result;
	}

	protected void sendNotificationEmail(
			final String aOperationName,
			String aUserName,
			Throwable aThrowable,
			int aEntryCount,
			String[] aFailedLines,
			String aAdditionalInfo) {

		final BCigdExternalSystemNotificationEmailDataOTO extsysNotificationEmailDataOTO = new BCcgdExternalSystemNotificationEmailDataOTO();
		extsysNotificationEmailDataOTO.setOperationName(aOperationName);
		extsysNotificationEmailDataOTO.setUserName(aUserName);
		extsysNotificationEmailDataOTO.setStackTrace(aThrowable == null ? StringUtils.EMPTY : ExceptionUtils.getStackTrace(aThrowable));
		extsysNotificationEmailDataOTO.setSuccessfulEntryCount(String.valueOf(aEntryCount));
		extsysNotificationEmailDataOTO.setFailedLineNumbers(aFailedLines);
		extsysNotificationEmailDataOTO.setAdditionalInformation(aAdditionalInfo);

		try {

			concurrencyAdvisor.executeAdvised(new BCiCommonAdvisedCommand<Void>() {

				@Override
				public Void execute() {
					getLogger().info("Sending notification email...");
					extsysNotificationMailService.sendEmail(() -> extsysNotificationEmailDataOTO);
					// getLogger().info("Notification email sent.");
					return null;
				}

				@Override
				public String getDescription() {
					return aOperationName + " - email notification";
				}
			});

		}
		catch (Throwable t) {
			log.error("Sending of the extsys notification email has failed! OperationName: [" + aOperationName + "]", t);
		}
	}

	/**
	 * Gets the logger
	 *
	 * @return the logger
	 */
	protected final Logger getLogger() {
		return log;
	}

	/**
	 * Gets DAO manager
	 *
	 * @return DAO manager
	 */
	protected final BCiDaoManager getDaoManager() {
		return daoManager;
	}

	/**
	 * Gets external systemn core service
	 *
	 * @return external systemn core service
	 */
	protected final BCiExternalSystemCoreService getExternalSystemCoreService() {
		return externalSystemCoreService;
	}

	/**
	 * Gets concurrency advisor
	 *
	 * @return the concurrency advisor
	 */
	protected final BCiCommonConcurrencyAdvisor getConcurrencyAdvisor() {
		return concurrencyAdvisor;
	}
}
