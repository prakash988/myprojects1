package com.bcpraha.prj.psafs.bl.common.protocol;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;

/**
 * <p>
 * Title: {@link BCnProtocolReportType}
 * </p>
 * <p>
 * Description: Protocol report type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev$
 * @date 30.5.2018 11:30:06
 */
@PlEnum(generateConstants = true)
public enum BCnProtocolReportType implements BCiPersistentItem<String> {

	GENERAL("G", "General"),
	APPENDIX_1("1", "Appendix 1"),
	APPENDIX_A("A", "Appendix A"),
	APPENDIX_B("B", "Appendix B"),
	FLEET_CERTIFICATE("F", "Fleet certificate");

	private final String itemCode;
	private final String text;

	BCnProtocolReportType(String aItemCode, String aText) {
		itemCode = aItemCode;
		text = aText;
	}

	@Override
	public String getName() {
		return name();
	}

	@Override
	public String getText() {
		return text;
	}

	@Override
	public String getItemCode() {
		return itemCode;
	}

	/**
	 * Finds item according to the code
	 *
	 * @param aItemCode Internal code
	 * @return type by item code
	 */
	public static BCnProtocolReportType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnProtocolReportType.values(), aItemCode);
	}

}
