package com.bcpraha.prj.psafs.bl.core.extsys.sso.user;

import com.bcpraha.common.util.datamng.parser.excel.mapping.ExcelColumnMapping;
import com.bcpraha.common.util.datamng.parser.excel.mapping.ExcelContainer;

/**
 * <p>
 * Title: {@link BCiPsaSsoUser}
 * </p>
 * <p>
 * Description: PSA SSO user
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author jan.milota
 * @version $Rev$
 * @date 12. 12. 2013 10:33:25
 */
@ExcelContainer
public interface BCiPsaSsoUser {

	/**
	 * @return id
	 */
	@ExcelColumnMapping(names = "ID")
	String getId();

	/**
	 * @return name
	 */
	@ExcelColumnMapping(names = "Name")
	String getName();

	/**
	 * @return first name
	 */
	@ExcelColumnMapping(names = "Vorname")
	String getVorname();

	/**
	 * @return rrdi
	 */
	@ExcelColumnMapping(names = "RRDI")
	String getRrdi();
}
