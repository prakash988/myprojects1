package com.bcpraha.prj.psafs.dal.common.protocol;

import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolMassModificationCarModelReferenceType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolMassModificationCarModelUpdateRule;
import com.bcpraha.prj.psafs.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcProtocolMassModificationCarModelReferenceTypeEnumUserType}
 * </p>
 * <p>
 * Description: User type for protocol mass modification car model reference type enum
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
 * @date 25.9.2024 20:51:39
 */
public class BCcProtocolMassModificationCarModelReferenceTypeEnumUserType
		extends BCcCommonEnumUserType<BCnProtocolMassModificationCarModelReferenceType> {

	public static final String PATH = "com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolMassModificationCarModelReferenceTypeEnumUserType";

	/**
	 * Constructs {@link BCcProtocolMassModificationCarModelReferenceTypeEnumUserType}
	 */
	public BCcProtocolMassModificationCarModelReferenceTypeEnumUserType() {
		super(BCnProtocolMassModificationCarModelReferenceType.class);
	}

}
