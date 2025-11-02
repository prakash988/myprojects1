package com.bcpraha.prj.psafs.bl.core.extsys.common;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.slf4j.Logger;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCcAbstractExternalImportResult}
 * </p>
 * <p>
 * Description: External common import result
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 1/22/2020 3:04 PM
 */
public abstract class BCcAbstractExternalImportResult<T extends BCiExternalImportResultContext> implements BCiExternalImportResult<T> {

	private final BCcDataId externalLogId;
	private int processedRecordCount = 0;
	private final BCcExternalImportResultItem totalResult;
	private final Map<T, BCcExternalImportResultItem> resultMap = new HashMap<>();
	private final Logger logger;

	/**
	 * @param aExternalLogId log id
	 * @param aLogger logger
	 */
	public BCcAbstractExternalImportResult(BCcDataId aExternalLogId, Logger aLogger) {
		externalLogId = aExternalLogId;
		logger = aLogger;
		totalResult = new BCcExternalImportResultItem(createTotalContext());
	}

	/**
	 * @return the externalLogId
	 */
	@Override
	public BCcDataId getExternalSystemLogId() {
		return externalLogId;
	}

	@Override
	public BCiExternalImportResultItem<T> getTotalResult() {
		return totalResult;
	}

	@Override
	public Collection<BCiExternalImportResultItem<T>> getResultList(boolean aIncludeTotal) {
		List<BCiExternalImportResultItem<T>> list = new ArrayList<>(resultMap.values());
		if (aIncludeTotal) {
			list.add(0, getTotalResult());
		}
		return list;
	}

	@Override
	public void incrementProcessedRecordCount(int aIncrement) {
		processedRecordCount += aIncrement;
	}

	/**
	 * @return the processedRecordCount
	 */
	@Override
	public int getProcessedRecordCount() {
		return processedRecordCount;
	}

	@Override
	public void incrementInsertedRecordCount(T aResultContext) {
		List<BCcExternalImportResultItem> importResultItemList = resolveImportResultItemList(aResultContext, true);
		importResultItemList.forEach(BCcExternalImportResultItem::incrementInsertedRecordCount);
	}

	@Override
	public void incrementUpdatedRecordCount(T aResultContext) {
		List<BCcExternalImportResultItem> importResultItemList = resolveImportResultItemList(aResultContext, true);
		importResultItemList.forEach(BCcExternalImportResultItem::incrementUpdatedRecordCount);
	}

	@Override
	public void incrementFailedRecordCount(T aResultContext) {
		List<BCcExternalImportResultItem> importResultItemList = resolveImportResultItemList(aResultContext, true);
		importResultItemList.forEach(BCcExternalImportResultItem::incrementFailedRecordCount);
	}

	@Override
	public void appendWarning(T aResultContext, String aMessage) {
		logger.warn(aMessage);

		List<BCcExternalImportResultItem> importResultItemList = resolveImportResultItemList(aResultContext, false);
		importResultItemList.forEach(e -> e.getViolationCollector().append(aMessage).append("\n\n"));
	}

	@Override
	public void appendError(T aResultContext, String aViolationLocation, Throwable aException) {
		logger.error(aViolationLocation, aException);

		List<BCcExternalImportResultItem> importResultItemList = resolveImportResultItemList(aResultContext, false);
		importResultItemList.forEach(e -> e.getViolationCollector().append(aViolationLocation).append("\n").append(aException).append("\n\n"));
	}

	@Override
	public StringBuilder getViolationCollector() {
		return totalResult.getViolationCollector();
	}

	@Override
	public void appendViolation(T aResultContext, String aViolationLocation, String aMessage) {
		List<BCcExternalImportResultItem> importResultItemList = resolveImportResultItemList(aResultContext, false);
		importResultItemList.forEach(e -> e.getViolationCollector().append(aViolationLocation).append("\n").append(aMessage).append("\n\n"));

	}

	private List<BCcExternalImportResultItem> resolveImportResultItemList(T aResultContext, boolean aIncludeTotal) {
		if (aResultContext == null) {
			return List.of(totalResult);
		}

		BCcExternalImportResultItem externalImportResultItem = resultMap.computeIfAbsent(aResultContext, BCcExternalImportResultItem::new);
		if (aIncludeTotal) {
			return List.of(externalImportResultItem, totalResult);
		}

		return List.of(externalImportResultItem);
	}

	protected abstract T createTotalContext();

	private final class BCcExternalImportResultItem implements BCiExternalImportResultItem<T> {

		private final T resultContext;
		private int insertedRecordCount = 0;
		private int updatedRecordCount = 0;
		private int failedRecordCount = 0;
		private final StringBuilder violationCollector = new StringBuilder();

		private BCcExternalImportResultItem(T aResultContext) {
			resultContext = aResultContext;
		}

		@Override
		public T getResultContext() {
			return resultContext;
		}

		@Override
		public Integer getTotalRecordCount() {
			return insertedRecordCount + updatedRecordCount + failedRecordCount;
		}

		@Override
		public Integer getInsertedRecordCount() {
			return insertedRecordCount;
		}

		private void incrementInsertedRecordCount() {
			insertedRecordCount++;
		}

		@Override
		public Integer getUpdatedRecordCount() {
			return updatedRecordCount;
		}

		private void incrementUpdatedRecordCount() {
			updatedRecordCount++;
		}

		@Override
		public Integer getFailedRecordCount() {
			return failedRecordCount;
		}

		private void incrementFailedRecordCount() {
			failedRecordCount++;
		}

		@Override
		public StringBuilder getViolationCollector() {
			return violationCollector;
		}
	}

}
