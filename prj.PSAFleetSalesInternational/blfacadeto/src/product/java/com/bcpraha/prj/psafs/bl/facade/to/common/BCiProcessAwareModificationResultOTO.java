package com.bcpraha.prj.psafs.bl.facade.to.common;

import java.util.List;

import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiProcessAwareModificationResultOTO}
 * </p>
 * <p>
 * Description: Post process aware modification result
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 01.02.2024 11:22
 */
@PlTO
public interface BCiProcessAwareModificationResultOTO extends BCiModificationResultOTO {

	/**
	 * @return post process id
	 */
	String getProcessId();

	/**
	 * @return process name
	 */
	String getProcessName();

	/**
	 * @return is postprocess
	 */
	boolean isPostProcess();

	/**
	 * @return skippable message list
	 */
	List<BCiSkippableMessageOTO> getSkippableMessageList();

}
