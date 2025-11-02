package com.bcpraha.prj.psafs.bl.facade.to.customer;

/**
 * <p>
 * Title: {@link BCiCustomerSubsidiaryGlobalImportItemITO}
 * </p>
 * <p>
 * Description: Customer subsidiary import item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 02.09.2021 12:33
 */
public interface BCiCustomerSubsidiaryGlobalImportItemITO extends BCiCustomerSubsidiaryItemITO {

	/**
	 * @return customer code
	 */
	String getCustomerCode();

}
