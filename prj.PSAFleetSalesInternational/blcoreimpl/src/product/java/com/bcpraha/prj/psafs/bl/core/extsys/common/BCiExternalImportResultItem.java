package com.bcpraha.prj.psafs.bl.core.extsys.common;

/**
 * <p>
 * Title: {@link BCiExternalImportResultItem}
 * </p>
 * <p>
 * Description: External common result item
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 13.10.2020 12:09
 */
public interface BCiExternalImportResultItem<T extends BCiExternalImportResultContext> {

	/**
	 * @return result context
	 */
	T getResultContext();

	/**
	 * @return total count
	 */
	Integer getTotalRecordCount();

	/**
	 * @return created record count
	 */
	Integer getInsertedRecordCount();

	/**
	 * @return updated record count
	 */
	Integer getUpdatedRecordCount();

	/**
	 * @return failed record count
	 */
	Integer getFailedRecordCount();

	/**
	 * @return violation collector
	 */
	StringBuilder getViolationCollector();

}
