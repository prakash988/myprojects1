package com.bcpraha.prj.sdsc.dal.common.competition;

import com.bcpraha.prj.sdsc.bl.common.competition.BCnPrizeType;
import com.bcpraha.prj.sdsc.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcPrizeTypeEnumUserType}
 * </p>
 * <p>
 * Description: User type for the prize type enum
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 1494 $
 * @date 13.5.2019 9:22:39
 */
public class BCcPrizeTypeEnumUserType extends BCcCommonEnumUserType<BCnPrizeType> {

	public static final String PATH = "com.bcpraha.prj.sdsc.dal.common.competition.BCcPrizeTypeEnumUserType";

	/**
	 * Constructs {@link BCcPrizeTypeEnumUserType}
	 */
	public BCcPrizeTypeEnumUserType() {
		super(BCnPrizeType.class);
	}

}
