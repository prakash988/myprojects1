package com.bcpraha.prj.sdbp.bl.core.extsys.common;

import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

import javax.annotation.PostConstruct;
import javax.validation.ConstraintViolation;
import javax.validation.Validation;
import javax.validation.Validator;
import javax.validation.ValidatorFactory;

import org.apache.commons.lang3.StringUtils;
import org.springframework.util.CollectionUtils;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.prj.sdbp.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdbp.bl.common.context.BCsLocaleContextHolder;
import com.bcpraha.prj.sdbp.dal.dao.car.BCiCarDAO;
import com.bcpraha.prj.sdbp.dal.dao.common.BCiCommonDAO;
import com.bcpraha.prj.sdbp.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcCarEO;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcExternalCarEO;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcExternalCarLogEO;
import com.bcpraha.prj.sdbp.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdbp.dal.eo.extsys.BCcExternalSystemLogEO;
import com.bcpraha.prj.sdbp.dal.eo.system.BCcDealerEO;

/**
 * <p>
 * Title: {@link BCcExternalCommonCarImportProvider}
 * </p>
 * <p>
 * Description: External common import provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 19.02.2019 14:33
 */
public abstract class BCcExternalCommonCarImportProvider extends BCcExternalCommonImportProvider
		implements BCiExternalCommonImportProvider {

	private static final String TIME_FORMAT = "HH:mm:ss";

	private Validator validator;

	@PostConstruct
	protected void initValidator() {
		ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
		validator = factory.getValidator();
	}

	/**
	 * Finds or creates the dealer record
	 *
	 * @param aDealerNumber the dealer number
	 * @return the dealer EO
	 */
	protected BCcDealerEO resolveDealer(String aDealerNumber) {

		if (StringUtils.isEmpty(aDealerNumber)) {
			return null;
		}

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
		BCcDealerEO dealerEO = systemDAO.findDealer(aDealerNumber);
		if (dealerEO == null) {
			dealerEO = new BCcDealerEO();
			dealerEO.setDealerName(aDealerNumber);
			dealerEO.setDealerNumber(aDealerNumber);
			dealerEO = systemDAO.insertDealer(dealerEO);
			systemDAO.flush();
		}

		return dealerEO;
	}

	/**
	 * @param aCommonPersistentEO object with constraint violations
	 * @param aViolationCollector The violation collector
	 * @return <code>true</code> if a given object is valid, otherwise <code>false</code>
	 */
	protected final boolean validateInsert(
			BCcCommonPersistentEO aCommonPersistentEO,
			final List<String> aDataIdentification,
			StringBuilder aViolationCollector) {
		return validateUpdate(aCommonPersistentEO, null, aDataIdentification, aViolationCollector);
	}

	/**
	 * @param aCommonPersistentEO object with constraint violations
	 * @param aCommonDAO corresponding DAO
	 * @param aViolationCollector The violation collector
	 * @return <code>true</code> if a given object is valid, otherwise <code>false</code>
	 */
	protected final boolean validateUpdate(
			BCcCommonPersistentEO aCommonPersistentEO,
			BCiCommonDAO aCommonDAO,
			final List<String> aDataIdentification,
			StringBuilder aViolationCollector) {

		Set<ConstraintViolation<BCcCommonPersistentEO>> constraintViolations = this.validator.validate(aCommonPersistentEO);

		boolean isValid = CollectionUtils.isEmpty(constraintViolations);
		if (!isValid) {

			if (aCommonDAO != null) {
				aCommonDAO.evict(aCommonPersistentEO);
			}

			handleViolations(constraintViolations, aDataIdentification, aViolationCollector);
		}
		return isValid;
	}

	protected void handleExternalCarAndLog(BCcCarEO aCarEO, BCcExternalSystemLogEO aExternalSystemLogEO, Date aExternalCarChangedAt) {

		BCiCarDAO carDAO = getDaoManager().getCarDAO();

		// find external car, create it, if not present
		BCcDataId externalSystemId = aExternalSystemLogEO.getExternalSystem().getExternalSystemId();
		BCcExternalCarEO externalCarEO = null;
		Collection<BCcExternalCarEO> externalCarCollection = aCarEO.getExternalCarCollection();
		for (BCcExternalCarEO ecEO : externalCarCollection) {
			if (externalSystemId.equals(ecEO.getExternalSystem().getExternalSystemId())) {
				externalCarEO = ecEO;
				break;
			}
		}

		if (externalCarEO == null) {
			externalCarEO = new BCcExternalCarEO();
			externalCarEO.setCar(aCarEO);
			externalCarEO.setExternalSystem(aExternalSystemLogEO.getExternalSystem());
			externalCarEO = carDAO.insertExternalCar(externalCarEO);
		}

		BCcExternalCarLogEO lastExternalCarLogEO = externalCarEO.getLastExternalCarImport();
		BCcExternalSystemLogEO lastExternalSystemLogEO;
		if (lastExternalCarLogEO != null) {
			lastExternalSystemLogEO = lastExternalCarLogEO.getExternalSystemLog();
		}
		else {
			lastExternalSystemLogEO = null;
		}

		if (!BCsObjectUtils.objectsEqual(lastExternalSystemLogEO, aExternalSystemLogEO)) {
			// resolve extsys logs
			BCcExternalCarLogEO externalCarLogEO = new BCcExternalCarLogEO();
			externalCarLogEO.setExternalCar(externalCarEO);
			externalCarLogEO.setExternalSystemLog(aExternalSystemLogEO);
			externalCarLogEO = carDAO.insertExternalCarLog(externalCarLogEO);

			externalCarEO.setLastExternalCarImport(externalCarLogEO);
		}
		else {
			getLogger().warn(
					"The external car log for the car [" + aCarEO.getCommissionNumber() + " / " + aCarEO.getCommissionYear()
							+ "] and the external system log [" + aExternalSystemLogEO.getExternalSystemLogId() + "] already exists!");
		}

		externalCarEO.setExternalCarChangedAt(aExternalCarChangedAt);

		carDAO.flush();
	}

	protected void appendMessage(
			StringBuilder aViolationCollector,
			BCnLogType aLogType,
			List<String> aDataIdentification,
			String... aMessages) {

		aViolationCollector
				.append("\n\n")
				.append(BCsCommonUtils.formatDateTime(
						new Date(),
						TIME_FORMAT,
						BCsLocaleContextHolder.getTimeZone(),
						BCsLocaleContextHolder.getLocale()))
				.append(" [")
				.append(aLogType.name())
				.append("] ");

		appendDataIdentification(aViolationCollector, aDataIdentification);

		for (String msg : aMessages) {
			aViolationCollector.append("\n").append(msg);
		}
	}

	/**
	 * Resolves the constraint violation messages
	 *
	 * @param aConstraintViolations the set of constrain violations
	 * @return the constraint violation messages
	 */
	protected String[] resolveConstraintViolationMessages(Set<ConstraintViolation<BCcCommonPersistentEO>> aConstraintViolations) {

		int i = 0;
		String[] messages = new String[aConstraintViolations.size()];
		for (Iterator<ConstraintViolation<BCcCommonPersistentEO>> iterator = aConstraintViolations.iterator(); iterator.hasNext(); i++) {
			messages[i] = iterator.next().toString();
		}

		return messages;
	}

	protected abstract void appendDataIdentification(StringBuilder aViolationCollector, List<String> aDataIdentification);

	protected abstract void handleViolations(
			Set<ConstraintViolation<BCcCommonPersistentEO>> aConstraintViolations,
			List<String> aDataIdentification,
			StringBuilder aViolationCollector);

	protected enum BCnLogType {
		INFO, SKIPPED, WARN, ERROR, FATAL, VIOLATION
	}

}
