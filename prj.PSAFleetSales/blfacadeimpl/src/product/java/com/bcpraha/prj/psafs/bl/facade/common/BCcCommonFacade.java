package com.bcpraha.prj.psafs.bl.facade.common;

import java.math.BigDecimal;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.grid.BCiGridConfigFieldOTO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.common.common.grid.BCigdGridConfigFieldOTO;
import com.bcpraha.common.common.grid.BCigdGridConfigurationOTO;
import com.bcpraha.common.spring.common.async.BCiAsyncProcessTaskExecutor;
import com.bcpraha.common.spring.common.facade.BCcAbstractCommonFacade;
import com.bcpraha.common.spring.orm.async.BCiTransactionalAsyncProcessTaskExecutor;
import com.bcpraha.common.spring.orm.concurrency.BCiTransactionalConcurrencyMediator;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.common.util.export.BCiDataExportExecutor;
import com.bcpraha.common.util.validation.BCsValidationUtils;
import com.bcpraha.prj.psafs.bl.common.BCxInvalidDataException;
import com.bcpraha.prj.psafs.bl.core.extsys.BCiExternalProviderManager;
import com.bcpraha.prj.psafs.bl.core.session.BCiSession;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.facade.common.report.BCiPsafsDataReportExecutor;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMandantEO;

/**
 * <p>
 * Title: {@link BCcCommonFacade}
 * </p>
 * <p>
 * Description: Common facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev:$
 * @date 4.2.2013 11:00:32
 */

public abstract class BCcCommonFacade extends BCcAbstractCommonFacade {

	@Autowired
	private BCiDaoManager daoManager;

	@Autowired
	private BCiSession session;

	@Autowired
	private BCiTransactionalAsyncProcessTaskExecutor transactionalAsyncProcessExecutor;

	@Autowired
	private BCiAsyncProcessTaskExecutor asyncProcessExecutor;

	@Autowired
	private BCiDataExportExecutor<BCcDataId> dataExportExecutor;

	@Autowired
	private BCiPsafsDataReportExecutor dataReportExecutor;

	@Autowired
	private BCiTransactionalConcurrencyMediator transactionalConcurrencyMediator;

	@Autowired
	private BCiExternalProviderManager externalProviderManager;

	/**
	 * Constructs {@link BCcCommonFacade}
	 */
	public BCcCommonFacade() {
		super();
	}

	/* Supportive services */

	/**
	 * Gets core session
	 *
	 * @return core session
	 */
	protected final BCiSessionUser getSessionUser() {
		return session.getSessionUser();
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
	 * Gets external provider manager
	 *
	 * @return provider manager
	 */
	protected final BCiExternalProviderManager getExternalProviderManager() {
		return externalProviderManager;
	}

	/**
	 * Gets transactional asychronous process executor
	 *
	 * @return transactional asychronous process executor
	 */
	protected final BCiTransactionalAsyncProcessTaskExecutor getTransactionalAsyncProcessExecutor() {
		return transactionalAsyncProcessExecutor;
	}

	/**
	 * Gets asychronous process executor
	 *
	 * @return asychronous process executor
	 */
	protected final BCiAsyncProcessTaskExecutor getAsyncProcessExecutor() {
		return asyncProcessExecutor;
	}

	/**
	 * Gets data export executor
	 *
	 * @return data export executor
	 */
	protected final BCiDataExportExecutor<BCcDataId> getDataExportExecutor() {
		return dataExportExecutor;
	}

	/**
	 * @return the data report executor
	 */
	protected final BCiPsafsDataReportExecutor getDataReportExecutor() {
		return dataReportExecutor;
	}

	/**
	 * @return the transactionalConcurrencyMediator
	 */
	protected final BCiTransactionalConcurrencyMediator getTransactionalConcurrencyMediator() {
		return transactionalConcurrencyMediator;
	}

	protected void modifyGridConfiguration(
			BCiGridConfigurationOTO aGridConfiguration,
			Set<String> aFieldNameSet,
			Set<String> aExcludedFieldNameSet,
			Set<String> aHiddenFieldNameSet) {

		List<BCiGridConfigFieldOTO> fieldList = aGridConfiguration.getFields();

		if (aFieldNameSet != null || aExcludedFieldNameSet != null) {
			fieldList = fieldList.stream()
					.filter(item -> aFieldNameSet == null || aFieldNameSet.contains(item.getName()))
					.filter(item -> aExcludedFieldNameSet == null || !aExcludedFieldNameSet.contains(item.getName()))
					.collect(Collectors.toList());
		}

		if (aHiddenFieldNameSet != null) {
			fieldList.stream().filter(item -> aHiddenFieldNameSet.contains(item.getName())).forEach(
					item -> ((BCigdGridConfigFieldOTO) item).setIsSelected(false));
		}

		((BCigdGridConfigurationOTO) aGridConfiguration).setFields(fieldList);

	}

	/**
	 * Validates dealer whether the dealer is connected to the required mandant
	 *
	 * @param aNewDealerEO New dealer data
	 * @param aOldDealerEO Old dealer data
	 * @param aMandantEO Mandant data
	 * @param aDealerPermissionLevel Permission level for dealer modification
	 */
	protected void validateDealer(
			BCcDealerEO aNewDealerEO,
			BCcDealerEO aOldDealerEO,
			BCcMandantEO aMandantEO,
			BCnPermissionLevel aDealerPermissionLevel) {
		if (BCnPermissionLevel.ENABLED.equals(aDealerPermissionLevel)) {
			if (aNewDealerEO == null) {
				return;
			}

			if (!BCsObjectUtils.objectsEqual(aNewDealerEO.getMandant(), aMandantEO)) {
				throw new BCxInvalidDataException("Dealer " + aNewDealerEO.getDealerName() + " is not connected to the mandant "
						+ aMandantEO.getMandantName() + "!");
			}
		}
		else {
			if (!BCsObjectUtils.objectsEqual(aNewDealerEO, aOldDealerEO)) {
				throw new BCxInvalidDataException("Dealer can't be modified!");
			}

		}
	}

	/**
	 * Validates the mandatory fields
	 *
	 * @param aDataITO Data object
	 * @param aMandatoryFieldNameList The list of mandatory field names
	 */
	protected <T extends BCiInputDataObject> void validateMandatoryFields(T aDataITO, List<String> aMandatoryFieldNameList) {

		List<String> invalidFieldNameList = BCsValidationUtils.validateMandatoryFields(aDataITO, aMandatoryFieldNameList);
		if (!invalidFieldNameList.isEmpty()) {
			StringBuilder buffer = new StringBuilder();
			for (String fieldName : invalidFieldNameList) {
				if (buffer.length() > 0) {
					buffer.append(", ");
				}
				buffer.append(fieldName);
			}

			throw new BCxInvalidDataException("The following mandatory fields have to filled: " + buffer + "!");
		}
	}

	/**
	 * Validates a field value
	 *
	 * @param aNewValue New value
	 * @param aOldValue Old value
	 * @param aRequired Indicates whether the field is mandatory
	 * @param aFieldModificationPermissionLevel Permission level
	 * @param aFieldName Name of the field
	 */
	protected <T> void validateFieldValue(
			T aNewValue,
			T aOldValue,
			boolean aRequired,
			BCnPermissionLevel aFieldModificationPermissionLevel,
			String aFieldName) {

		if ((aNewValue == null) && (aRequired)) {
			throw new BCxInvalidDataException("The \"" + aFieldName + "\" is mandatory field!");
		}

		if (!BCnPermissionLevel.ENABLED.equals(aFieldModificationPermissionLevel)) {
			if (!BCsObjectUtils.objectsEqual(aNewValue, aOldValue)) {
				/* Special cases for comparison BigDecimals and Strings */
				if ((aNewValue instanceof BigDecimal) && (aOldValue instanceof BigDecimal)) {
					BigDecimal newBigDecimalValue = (BigDecimal) aNewValue;
					BigDecimal oldBigDecimalValue = (BigDecimal) aOldValue;

					if (newBigDecimalValue.compareTo(oldBigDecimalValue) == 0) {
						return;
					}
				}
				else if (((aNewValue instanceof String) || (aNewValue == null)) && ((aOldValue instanceof String) || (aOldValue == null))) {
					String newStringValue = (String) aNewValue;
					String oldStringValue = (String) aOldValue;

					if (StringUtils.isEmpty(newStringValue) && StringUtils.isEmpty(oldStringValue)) {
						return;
					}
				}

				throw new BCxInvalidDataException("The \"" + aFieldName + "\" can't be modified!");
			}
		}
	}

}
