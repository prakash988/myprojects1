package com.bcpraha.prj.hdsm.common.to.retailforecast;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiCreateStichtagITO}
 * </p>
 * <p>
 * Description: BCiCreateStichtagITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author tomas.vinkler
 * @date 12.10.2020 14:13
 */
@PlTO
public interface BCiCreateStichtagITO extends BCiInputDataObject {
	/**
	 * @return stichtag planet datum
	 */
	Date getDatumGeplant();
}