package com.bcpraha.prj.psafs.bl.core.extsys.ao;

import java.util.List;

/**
 * <p>
 * Title: {@link BCiAOImportResult}
 * </p>
 * <p>
 * Description: AO import result
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 17.07.2018 13:19
 */
public interface BCiAOImportResult {

	/**
	 * @return is import done
	 */
	boolean isImportDone();

	/**
	 * @param aImportDone import done
	 */
	void setImportDone(boolean aImportDone);

	/**
	 * @return count
	 */
	Integer getCount();

	/**
	 * @param aFileName file name
	 * @param aCount count
	 * @param aFailedLines failed lines
	 */
	void appendResult(String aFileName, int aCount, String[] aFailedLines);

	/**
	 * @return the failedLineInfoList
	 */
	List<String> getFailedLineInfoList();

	/**
	 * @return violations
	 */
	StringBuilder getViolationCollector();

}
