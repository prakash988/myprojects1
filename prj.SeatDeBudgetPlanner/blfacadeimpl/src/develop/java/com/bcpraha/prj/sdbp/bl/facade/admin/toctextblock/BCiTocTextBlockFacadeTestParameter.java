package com.bcpraha.prj.sdbp.bl.facade.admin.toctextblock;

import com.bcpraha.prj.sdbp.bl.common.param.BCiCommonTestParameter;

/**
 * <p>
 * Title: {@link BCiTocTextBlockFacadeTestParameter}
 * </p>
 * <p>
 * Description: Toc Text Block Facade Test Parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.jurcik
 * @date 12.10.2023 10:48
 */
public interface BCiTocTextBlockFacadeTestParameter extends BCiCommonTestParameter {

	/**
	 * @return toc text block test parameter
	 */
	BCiTocTextBlockTestParameter getTocTextBlockTestParameter();

	/**
	 * @return toc text block promote action test parameter
	 */
	BCiTocTextBlockPromoteActionTestParameter getTocTextBlockPromoteActionTestParameter();

}
