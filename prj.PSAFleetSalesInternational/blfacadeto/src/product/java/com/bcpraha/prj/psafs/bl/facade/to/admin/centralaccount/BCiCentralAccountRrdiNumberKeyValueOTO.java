package com.bcpraha.prj.psafs.bl.facade.to.admin.centralaccount;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiCentralAccountRrdiNumberKeyValueOTO}
 * </p>
 * <p>
 * Description: Central account rrdi number key value OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.jurcik
 * @date 15.07.2024 13:15
 */
@PlTO(idProperty = "id")
public interface BCiCentralAccountRrdiNumberKeyValueOTO extends BCiKeyValueOTO<String, String> {

	/**
	 * @return whether rrdi number is used
	 */
	Boolean isRrdiNumberUsed();

	/**
	 * @return webdac number
	 */
	String getWebdacNumber();

	/**
	 * @return account name
	 */
	String getAccountName();
}
