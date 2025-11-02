package com.bcpraha.prj.hdsm.bl.common.planer;

/**
 * <p>
 * Title: {@link BCnPlanerEventTyp}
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
 * @date 09.04.2020 16:55
 */
public enum BCnPlanerEventTyp {

	/* @formatter:off */
	GUELTIG(), // valid = enough valid cars withou necessity count Ausnahmegenehmigungen (=exceptions) and cars in Karenzzeit
	AUSNAHMEGENEHMIGUNG(), // exception = not enough valid cars, but enough if we count Ausnahmegenehmigungen
	KARENZZEIT(), // not enough valid cars and Ausnahmegenehmigungen, but enough if we count Ausnahmegenehmigungen as well as cars in Karenzzeit
	UNGUELTIG(), // not enough valid cars + Ausnahmegenehmigungen + cars in Karenzzeit
	TEST_STOP(); // not tested period (e.g. because does not exist contract in a period or testing of a Modell Set is deactivated in a period)
	/* @formatter:on */

	BCnPlanerEventTyp() {
	}

}
