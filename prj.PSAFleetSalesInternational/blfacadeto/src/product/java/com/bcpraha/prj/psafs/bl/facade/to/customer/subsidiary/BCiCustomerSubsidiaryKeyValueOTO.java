package com.bcpraha.prj.psafs.bl.facade.to.customer.subsidiary;

import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerKeyValueOTO;

/**
 * <p>
 * Title: {@link BCiCustomerSubsidiaryKeyValueOTO}
 * </p>
 * <p>
 * Description: Customer subsidiary key value OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 10.03.2021 16:39
 */
@PlTO
public interface BCiCustomerSubsidiaryKeyValueOTO extends BCiCustomerKeyValueOTO {

	/**
	 * @return the customer code
	 */
	String getMasterCustomerCode();

	/**
	 * @return master customer legal name
	 */
	String getMasterCustomerLegalName();

	/**
	 * @return the customer code
	 */
	String getSlaveCustomerCode();

	/**
	 * @return slave customer legal name
	 */
	String getSlaveCustomerLegalName();

	/**
	 * @return is selectable
	 */
	boolean isSelectable();

}
