package com.bcpraha.prj.psafs.bl.core.task.dummy;

import org.springframework.stereotype.Component;

import com.bcpraha.prj.psafs.bl.common.task.BCnTaskType;
import com.bcpraha.prj.psafs.bl.core.task.BCiTaskDetail;

/**
 * <p>
 * Title: {@link BCcDummyTaskDetail}
 * </p>
 * <p>
 * Description: Dummy task detail
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.jurcik
 * @date 27.02.2024 13:23
 */
@Component
public class BCcDummyTaskDetail implements BCiTaskDetail<String> {

	@Override
	public BCnTaskType getScheduledTaskType() {
		return BCnTaskType.DUMMY;
	}

	@Override
	public void executeTask(String aTaskParameter) {
		System.out.println("=DUMMY= Task parameter value: " + aTaskParameter);
	}

	@Override
	public Class<String> getTaskParameterClass() {
		return String.class;
	}
}
