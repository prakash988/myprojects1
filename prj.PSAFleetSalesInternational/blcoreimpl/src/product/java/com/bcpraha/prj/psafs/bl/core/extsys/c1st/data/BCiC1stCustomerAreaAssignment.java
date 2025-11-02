package com.bcpraha.prj.psafs.bl.core.extsys.c1st.data;

import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVColumnMapping;
import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVContainer;

/**
 * <p>
 * Title: {@link BCiC1stCustomerAreaAssignment}
 * </p>
 * <p>
 * Description: c1st customer area assignment
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 06.10.2022 15:57
 */
@CSVContainer(autoCaptureHeader = true)
public interface BCiC1stCustomerAreaAssignment {

	/**
	 * Gets customer code.
	 *
	 * @return the customer code
	 */
	@CSVColumnMapping(names = "Account_ID", ord = 1)
	String getCustomerCode();

	/**
	 * Gets customer care user role.
	 *
	 * @return the customer care user role
	 */
	@CSVColumnMapping(names = "Portfolio-Type", ord = 2)
	String getCustomerCareUserRole();

	/**
	 * Gets customer area assignment code.
	 *
	 * @return the customer area assignment code
	 */
	@CSVColumnMapping(names = "Portfolio", ord = 3)
	String getCustomerAreaAssignmentCode();

	/**
	 * Gets responsible user ident.
	 *
	 * @return the responsible user ident
	 */
	@CSVColumnMapping(names = "Portfolio-Owner-ID", ord = 4)
	String getResponsibleUserIdent();

	/**
	 * Gets responsible user name.
	 *
	 * @return the responsible user name
	 */
	@CSVColumnMapping(names = "Portfolio-Owner-Name", ord = 5)
	String getResponsibleUserName();

	/**
	 * Gets customer area mandant code.
	 *
	 * @return the customer area mandant code
	 */
	@CSVColumnMapping(names = "Portfolio-Brand", ord = 6)
	String getCustomerAreaMandantCode();
}
