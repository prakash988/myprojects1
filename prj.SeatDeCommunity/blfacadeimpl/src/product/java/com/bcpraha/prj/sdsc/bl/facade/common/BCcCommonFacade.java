package com.bcpraha.prj.sdsc.bl.facade.common;

import java.math.BigDecimal;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Consumer;
import java.util.function.Supplier;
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
import com.bcpraha.common.util.report.BCiDataReportExecutor;
import com.bcpraha.common.util.validation.BCsValidationUtils;
import com.bcpraha.prj.sdsc.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdsc.bl.common.BCxInvalidDataException;
import com.bcpraha.prj.sdsc.bl.common.view.BCnViewType;
import com.bcpraha.prj.sdsc.bl.common.view.BCnWidgetType;
import com.bcpraha.prj.sdsc.bl.core.session.BCiSession;
import com.bcpraha.prj.sdsc.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.sdsc.bl.facade.to.common.view.BCiColumnConfigurationOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.common.view.BCiLayoutConfigurationOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.common.view.BCiViewConfigurationOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.common.view.BCiWidgetConfigurationOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.common.view.BCiWidgetContextDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.common.view.BCigdWidgetConfigurationOTO;
import com.bcpraha.prj.sdsc.dal.dao.BCiDaoManager;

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
	private BCiDataReportExecutor<BCcDataId> dataReportExecutor;

	@Autowired
	private BCiTransactionalConcurrencyMediator transactionalConcurrencyMediator;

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
	 * Gets transactional asynchronous process executor
	 *
	 * @return transactional asynchronous process executor
	 */
	protected final BCiTransactionalAsyncProcessTaskExecutor getTransactionalAsyncProcessExecutor() {
		return transactionalAsyncProcessExecutor;
	}

	/**
	 * Gets asynchronous process executor
	 *
	 * @return asynchronous process executor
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
	 * @return data report executor
	 */
	protected final BCiDataReportExecutor<BCcDataId> getDataReportExecutor() {
		return dataReportExecutor;
	}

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

	protected void validateViewConfiguration(BCiViewConfigurationOTO aViewConfigurationOTO, BCnViewType aExpectedViewType) {
		if (aViewConfigurationOTO == null) {
			throw new IllegalArgumentException("The view configuration cat be null!");
		}

		if (!BCsObjectUtils.objectsEqual(aViewConfigurationOTO.getViewType(), aExpectedViewType)) {
			throw new IllegalArgumentException(
					"Unexpected view type [" + aViewConfigurationOTO.getViewType() + "]. The expected view type is [" + aExpectedViewType + "]");
		}
	}

	protected void modifyViewConfiguration(
			BCiViewConfigurationOTO aViewConfigurationOTO,
			Map<BCnWidgetType, BCnPermissionLevel> aWidgetPermissionLevelMap,
			Map<BCnWidgetType, BCiWidgetContextDataOTO> aWidgetContextMap) {

		if ((aWidgetPermissionLevelMap == null) && (aWidgetContextMap == null)) {
			return;
		}

		List<BCiLayoutConfigurationOTO> layoutConfigurationList = aViewConfigurationOTO.getLayoutConfigurationList();
		for (BCiLayoutConfigurationOTO layoutConfigurationOTO : layoutConfigurationList) {

			List<BCiColumnConfigurationOTO> columnConfigurationList = layoutConfigurationOTO.getColumnConfigurationList();
			for (BCiColumnConfigurationOTO columnConfigurationOTO : columnConfigurationList) {

				List<BCiWidgetConfigurationOTO> widgetConfigurationList = columnConfigurationOTO.getWidgetConfigurationList();
				Iterator<BCiWidgetConfigurationOTO> iterator = widgetConfigurationList.iterator();
				while (iterator.hasNext()) {
					BCiWidgetConfigurationOTO widgetConfigurationOTO = iterator.next();
					BCnWidgetType widgetType = widgetConfigurationOTO.getWidgetType();

					if (aWidgetPermissionLevelMap != null) {
						BCnPermissionLevel permissionLevel = aWidgetPermissionLevelMap.get(widgetType);
						if (permissionLevel == null) {
							throw new IllegalArgumentException("The permission level for the widget [" + widgetType + "] wasn't found!");
						}
						if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
							iterator.remove();
						}
					}

					if (aWidgetContextMap != null) {
						BCiWidgetContextDataOTO contextOTO = aWidgetContextMap.get(widgetType);
						if (contextOTO == null) {
							if (!aWidgetContextMap.containsKey(widgetType)) {
								throw new IllegalArgumentException("The context for the widget [" + widgetType + "] wasn't found!");
							}
						}

						((BCigdWidgetConfigurationOTO) widgetConfigurationOTO).setWidgetContextData(contextOTO);
					}
				}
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

	protected final <T> boolean updateValue(T aNewValue, T aOldValue, Consumer<T> aSetter, boolean aIsChanged) {
		return BCsCommonUtils.updateValue(aNewValue, aOldValue, aSetter, aIsChanged);
	}

	/**
	 * Validates and updates a field value
	 *
	 * @param <T> the type of the value
	 * @param aNewValue New value
	 * @param aOldValue Old value
	 * @param aRequired Indicates whether the field is mandatory
	 * @param aFieldModificationPermissionLevelSupplier Permission level supplier
	 * @param aFieldName Name of the field
	 * @param aNewValueConsumer the new value consumer (a field setter method)
	 * @param aIsChanged IsChanged flag
	 */
	protected <T> boolean validateAndUpdateValue(
			T aNewValue,
			T aOldValue,
			boolean aRequired,
			Supplier<BCnPermissionLevel> aFieldModificationPermissionLevelSupplier,
			String aFieldName,
			Consumer<T> aNewValueConsumer,
			boolean aIsChanged) {

		return BCsFacadeValidationUtils.validateAndUpdateValue(
				aNewValue,
				aOldValue,
				aRequired,
				aFieldModificationPermissionLevelSupplier,
				aFieldName,
				aNewValueConsumer,
				aIsChanged);
	}

	/**
	 * Validates a field value
	 *
	 * @param <T> Data type
	 * @param aNewValue New value
	 * @param aOldValue Old value
	 * @param aRequired Indicates whether the field is mandatory
	 * @param aFieldModificationPermissionLevel Permission level
	 * @param aFieldName Name of the field
	 */
	protected <T> void validateValue(
			T aNewValue,
			T aOldValue,
			boolean aRequired,
			BCnPermissionLevel aFieldModificationPermissionLevel,
			String aFieldName) {

		BCsFacadeValidationUtils.validateValue(aNewValue, aOldValue, aRequired, aFieldModificationPermissionLevel, aFieldName);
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
