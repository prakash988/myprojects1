package com.bcpraha.prj.psafs.bl.core.extsys.common;

import java.util.List;
import java.util.Set;

import javax.annotation.PostConstruct;
import javax.validation.ConstraintViolation;
import javax.validation.Validation;
import javax.validation.Validator;
import javax.validation.ValidatorFactory;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.CollectionUtils;

import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.common.BCiCommonDAO;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;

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

	protected final Logger getLogger() {
		return log;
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

}
