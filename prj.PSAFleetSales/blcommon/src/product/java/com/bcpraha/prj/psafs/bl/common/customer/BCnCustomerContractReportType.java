package com.bcpraha.prj.psafs.bl.common.customer;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;

/**
 * <p>
 * Title: {@link BCnCustomerContractReportType}
 * </p>
 * <p>
 * Description: Customer contract report type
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
public enum BCnCustomerContractReportType implements BCiPersistentItem<String> {

	GENERAL("G", "General"),
	BONUS("C", "Bonus"),
	APPENDIX_1("1", "Appendix 1"),
	APPENDIX_A("A", "Appendix A"),
	APPENDIX_B("B", "Appendix B"),
	FLEET_CERTIFICATE("F", "Fleet certificate");

	private final String itemCode;
	private final String text;

	BCnCustomerContractReportType(String aItemCode, String aText) {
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
	public static BCnCustomerContractReportType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnCustomerContractReportType.values(), aItemCode);
	}

}
