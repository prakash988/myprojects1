package com.bcpraha.prj.hdsm.common.to.planer;

import java.util.Date;

/**
 * <p>
 * Title: {@link BCiPlanerItemAusnahmegenehmigungOTO}
 * </p>
 * <p>
 * Description: TODO: Add description
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author ladislav.nagy
 * @date 09.04.2020 17:12
 */
public interface BCiPlanerItemAusnahmegenehmigungOTO extends BCiPlanerItemOTO {

	/* NPTASK ladislav.nagy 22.04.2020 0:20  Do we need artifical ModellName? If yes then mode ModellName from ItemBestellung to parent Item.  */

	/**
	 * @return Unique identification of Ausnahmegenehmigung
	 */
	Long getIdPlanerAusnahmegenehmigung();

	/**
	 * @return Benutzer name which is responsible for Ausnahmegenehmigung
	 */
	String getBenutzerNameCreatedBy();

	/**
	 * @return date when Ausnahmegenehmigung was executed
	 */
	/* LPTASK ladislav.nagy 09.04.2020 17:16  Overit, ze jde o vytvoreni a ne zmeneni*/
	Date getDateCreatedOn();
}
