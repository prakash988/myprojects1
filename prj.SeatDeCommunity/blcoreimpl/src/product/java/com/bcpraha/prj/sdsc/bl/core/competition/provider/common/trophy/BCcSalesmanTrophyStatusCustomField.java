package com.bcpraha.prj.sdsc.bl.core.competition.provider.common.trophy;

/**
 * <p>Title: {@link BCcSalesmanTrophyStatusCustomField}</p>
 * <p>Description: Salesman trophy status custom field</p>
 * <p>Copyright: Copyright (c) 2012 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 2672 $
 * @date 1.10.2012 17:00:55
 */
public class BCcSalesmanTrophyStatusCustomField implements BCiSalesmanTrophyStatusCustomField {

	private final String fieldName;
	private final String fieldValue;

	/**
	 * Constructs {@link BCcSalesmanTrophyStatusCustomField}
	 *
	 * @param aFieldName Field name
	 * @param aFieldValue Field value
	 */
	public BCcSalesmanTrophyStatusCustomField(String aFieldName, String aFieldValue) {
		super();
		fieldName = aFieldName;
		fieldValue = aFieldValue;
	}

	@Override
	public String getFieldName() {
		return fieldName;
	}

	@Override
	public String getFieldValue() {
		return fieldValue;
	}

}
