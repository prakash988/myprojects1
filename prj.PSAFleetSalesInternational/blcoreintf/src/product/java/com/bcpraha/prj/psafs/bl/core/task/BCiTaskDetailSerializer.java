package com.bcpraha.prj.psafs.bl.core.task;

import java.io.Serializable;

/**
 * <p>
 * Title: {@link BCiTaskDetailSerializer}
 * </p>
 * <p>
 * Description: task detail serializer
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.jurcik
 * @date 05.03.2024 12:38
 */
public interface BCiTaskDetailSerializer {

	/**
	 * @param <T> type of task parameter
	 * @param aTaskDetail task detail
	 * @param aTaskParameter task parameter
	 * @return encoded parameters
	 */
	<T extends Serializable> byte[] encodeTaskParameter(BCiTaskDetail<T> aTaskDetail, T aTaskParameter);

	/**
	 * @param <T> type of task parameter
	 * @param aTaskDetail task detail
	 * @param aEncodedParameter encoded parameter
	 * @return decoded task parameter
	 */
	<T extends Serializable> T decodeTaskParameter(BCiTaskDetail<T> aTaskDetail, byte[] aEncodedParameter);

}
