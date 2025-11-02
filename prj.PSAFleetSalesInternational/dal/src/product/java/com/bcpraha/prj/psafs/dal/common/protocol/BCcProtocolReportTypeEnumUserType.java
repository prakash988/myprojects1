package com.bcpraha.prj.psafs.dal.common.protocol;

import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolReportType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonEnumUserType;

/**
 * <p>Title: {@link BCcProtocolReportTypeEnumUserType}</p>
 * <p>Description: User type for the protocol report type enum</p>
 * <p>Copyright: Copyright (c) 2018 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @date 30.5.2018 17:30:39
 * @version $Rev$
 *
 */
public class BCcProtocolReportTypeEnumUserType extends BCcCommonEnumUserType<BCnProtocolReportType> {

	public static final String PATH = "com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolReportTypeEnumUserType";

	/**
	 * Constructs {@link BCcProtocolReportTypeEnumUserType}
	 */
	public BCcProtocolReportTypeEnumUserType() {
		super(BCnProtocolReportType.class);
	}

	@Override
	protected boolean isNullSupported() {
		return true;
	}

}
