package com.bcpraha.prj.psafs.bl.core.customer;


/**
 * <p>
 * Title: {@link BCcCustomerDocumentSecurityCondition}
 * </p>
 * <p>
 * Description: Customer document security condition
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author roman.kunovsky
 * @date 30. 5. 2014 11:45:00
 * @version $Rev$
 */
public class BCcCustomerDocumentSecurityCondition implements BCiCustomerDocumentSecurityCondition {

	private final Boolean isInternal;

	/**
	 * Constructs {@link BCcCustomerDocumentSecurityCondition}
	 * 
	 * @param aIsInternal the internal document filter flag
	 */
	public BCcCustomerDocumentSecurityCondition(
			Boolean aIsInternal) {
		super();
		isInternal = aIsInternal;
	}

	@Override
	public Boolean getIsInternal() {
		 return isInternal;
	}

	

}
