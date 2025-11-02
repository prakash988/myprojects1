package com.bcpraha.prj.sdbp.dal.common.planning.volume.potential;

import com.bcpraha.common.hibernate.type.BCcAbstractEnumStringUserType;
import com.bcpraha.prj.sdbp.bl.common.planning.volume.BCnPotentialVolumePlanningSectionDealerType;

/**
 * <p>
 * Title: {@link BCcPotentialVolumePlanningSectionDealerTypeEnumUserType}
 * </p>
 * <p>
 * Description: Potential volume planning section dealer type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 13.10.2023 11:43
 */
public class BCcPotentialVolumePlanningSectionDealerTypeEnumUserType
		extends BCcAbstractEnumStringUserType<BCnPotentialVolumePlanningSectionDealerType> {

	public static final String PATH = "com.bcpraha.prj.sdbp.dal.common.planning.volume.potential.BCcPotentialVolumePlanningSectionDealerTypeEnumUserType";

	/**
	 * Constructs {@link BCcPotentialVolumePlanningSectionDealerTypeEnumUserType}
	 */
	public BCcPotentialVolumePlanningSectionDealerTypeEnumUserType() {
		super(BCnPotentialVolumePlanningSectionDealerType.class);
	}

	@Override
	protected boolean isNullSupported() {
		return false;
	}
}
