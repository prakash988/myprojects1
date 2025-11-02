package com.bcpraha.prj.hdsm.bl.core.extsys.common;

import java.util.List;
import java.util.Set;

import javax.annotation.PostConstruct;
import javax.validation.ConstraintViolation;
import javax.validation.Validation;
import javax.validation.Validator;
import javax.validation.ValidatorFactory;

import org.slf4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.CollectionUtils;

import com.bcpraha.common.spring.common.AutowiredLogger;
import com.bcpraha.prj.hdsm.dal.dao.BCiDaoManager;
import com.bcpraha.prj.hdsm.dal.dao.common.BCiCommonDAO;
import com.bcpraha.prj.hdsm.dal.eo.common.BCcCommonPersistentEO;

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

	@AutowiredLogger
	private final Logger log = null;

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
	 * @param aViolationCollector The violation collector
	 * @return <code>true</code> if a given object is valid, otherwise <code>false</code>
	 */
	protected final boolean validateInsert(
			BCcCommonPersistentEO aCommonPersistentEO,
			final List<String> aDealerIdentification,
			StringBuilder aViolationCollector) {
		return validateUpdate(aCommonPersistentEO, null, aDealerIdentification, aViolationCollector);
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
			final List<String> aDealerIdentification,
			StringBuilder aViolationCollector) {

		Set<ConstraintViolation<BCcCommonPersistentEO>> constraintViolations = this.validator.validate(aCommonPersistentEO);

		boolean isValid = CollectionUtils.isEmpty(constraintViolations);
		if (!isValid) {

			if (aCommonDAO != null) {
				aCommonDAO.evict(aCommonPersistentEO);
			}

			handleViolations(aCommonPersistentEO, constraintViolations, aDealerIdentification, aViolationCollector);
		}
		return isValid;
	}

	protected abstract void handleViolations(
			BCcCommonPersistentEO aCommonPersistentEO,
			Set<ConstraintViolation<BCcCommonPersistentEO>> aConstraintViolations,
			List<String> aDataIdentification,
			StringBuilder aViolationCollector);
}
