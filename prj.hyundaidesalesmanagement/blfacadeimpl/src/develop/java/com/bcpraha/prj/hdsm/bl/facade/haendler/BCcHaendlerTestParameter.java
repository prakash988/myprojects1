package com.bcpraha.prj.hdsm.bl.facade.haendler;

import com.bcpraha.prj.hdsm.bl.common.param.BCcCommonTestParameter;
import com.bcpraha.prj.hdsm.bl.common.system.BCiBenutzerTestParameter;

/**
 * <p>
 * Title: {@link BCcHaendlerTestParameter}
 * </p>
 * <p>
 * Description: Haendler test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 3/13/2019 3:59 PM
 */
public class BCcHaendlerTestParameter extends BCcCommonTestParameter implements BCiHaendlerTestParameter {

	private String firstLettersFromNummer;

	private String partOfHaendlerName;

	private String partOfHaendlerOrt;

	private String noMatchParameter;

	/**
	 * Constructs {@link BCcCommonTestParameter}
	 *
	 * @param aUserTestParameter user test parameter
	 */
	public BCcHaendlerTestParameter(
			BCiBenutzerTestParameter aUserTestParameter,
			String aFirstLettersFromNummer,
			String aPartOfHaendlerName,
			String aPartOfHaendlerOrt,
			String aNoMatchParameter) {
		super(aUserTestParameter);
		firstLettersFromNummer = aFirstLettersFromNummer;
		partOfHaendlerName = aPartOfHaendlerName;
		partOfHaendlerOrt = aPartOfHaendlerOrt;
		noMatchParameter = aNoMatchParameter;
	}

	@Override
	public String getFirstHaendlerNummer() {
		return firstLettersFromNummer;
	}

	@Override
	public String getPartOfHaendlerName() {
		return partOfHaendlerName;
	}

	@Override
	public String getHaendlerOrt() {
		return partOfHaendlerOrt;
	}

	@Override
	public String getNoMatchParameter() {
		return noMatchParameter;
	}
}
