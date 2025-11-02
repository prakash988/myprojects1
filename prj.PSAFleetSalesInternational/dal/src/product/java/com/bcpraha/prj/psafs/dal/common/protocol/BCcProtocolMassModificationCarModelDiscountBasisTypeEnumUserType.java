package com.bcpraha.prj.psafs.dal.common.protocol;

import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolMassModificationCarModelDiscountBasisType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcProtocolMassModificationCarModelDiscountBasisTypeEnumUserType}
 * </p>
 * <p>
 * Description: User type for protocol mass modification discount basis type enum
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 320 $
 * @date 8.2.2023 22:41:39
 */
public class BCcProtocolMassModificationCarModelDiscountBasisTypeEnumUserType
		extends BCcCommonEnumUserType<BCnProtocolMassModificationCarModelDiscountBasisType> {

	public static final String PATH = "com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolMassModificationCarModelDiscountBasisTypeEnumUserType";

	/**
	 * Constructs {@link BCcProtocolMassModificationCarModelDiscountBasisTypeEnumUserType}
	 */
	public BCcProtocolMassModificationCarModelDiscountBasisTypeEnumUserType() {
		super(BCnProtocolMassModificationCarModelDiscountBasisType.class);
	}

	@Override
	protected boolean isNullSupported() {
		return true;
	}
}
