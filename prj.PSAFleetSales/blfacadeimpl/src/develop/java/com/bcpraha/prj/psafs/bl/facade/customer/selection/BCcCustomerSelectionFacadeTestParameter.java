package com.bcpraha.prj.psafs.bl.facade.customer.selection;

import com.bcpraha.prj.psafs.bl.common.param.BCcCommonTestParameter;
import com.bcpraha.prj.psafs.bl.common.system.BCiUserTestParameter;

/**
 * <p>
 * Title: {@link BCcCustomerSelectionFacadeTestParameter}
 * </p>
 * <p>
 * Description: Customer selection test parameter implementation (wraps customer selection test parameter, customer
 * selection member test parameter ...)
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author roman.kunovsky
 * @date 15.8.2014 13:14:37
 * @version $Rev$
 */
public class BCcCustomerSelectionFacadeTestParameter extends BCcCommonTestParameter implements BCiCustomerSelectionFacadeTestParameter {

	private final BCiCustomerSelectionTestParameter customerSelectionTestParameter;
	private final BCiCustomerSelectionMemberTestParameter customerSelectionMemberTestParameter;

	/**
	 * Constructs {@link BCcCustomerSelectionFacadeTestParameter}
	 * 
	 * @param aUser user test parameter
	 * @param aCustomerSelectionTestParameter customer selection test parameter
	 * @param aCustomerSelectionMemberTestParameter customer selection member test parameter
	 */
	public BCcCustomerSelectionFacadeTestParameter(
			BCiUserTestParameter aUser,
			BCiCustomerSelectionTestParameter aCustomerSelectionTestParameter,
			BCiCustomerSelectionMemberTestParameter aCustomerSelectionMemberTestParameter) {

		super(aUser);
		this.customerSelectionTestParameter = aCustomerSelectionTestParameter;
		this.customerSelectionMemberTestParameter = aCustomerSelectionMemberTestParameter;
	}

	@Override
	public BCiCustomerSelectionTestParameter getCustomerSelectionTestParameter() {
		return this.customerSelectionTestParameter;
	}

	@Override
	public BCiCustomerSelectionMemberTestParameter getCustomerSelectionMemberTestParameter() {
		return this.customerSelectionMemberTestParameter;
	}

}
