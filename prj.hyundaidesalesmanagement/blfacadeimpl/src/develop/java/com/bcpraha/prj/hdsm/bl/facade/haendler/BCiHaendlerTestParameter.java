package com.bcpraha.prj.hdsm.bl.facade.haendler;

/**
 * <p>
 * Title: {@link BCiHaendlerTestParameter}
 * </p>
 * <p>
 * Description: haendler test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 3/13/2019 3:56 PM
 */
public interface BCiHaendlerTestParameter {

	/**
	 * @return first 3 letter from haendler nummber
	 */
	String getFirstHaendlerNummer();

	/**
	 * @return first haendlerNamePart
	 */
	String getPartOfHaendlerName();

	/**
	 * @return haendler ort
	 */
	String getHaendlerOrt();

	/**
	 * @return no match parameter
	 */
	String getNoMatchParameter();
}
