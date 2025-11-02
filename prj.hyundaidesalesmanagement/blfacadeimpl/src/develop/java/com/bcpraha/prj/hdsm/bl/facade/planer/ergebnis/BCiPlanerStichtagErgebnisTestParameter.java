package com.bcpraha.prj.hdsm.bl.facade.planer.ergebnis;

import java.util.Date;

import com.bcpraha.prj.hdsm.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.hdsm.bl.common.planer.BCnModellSetGruppe;

/**
 * <p>
 * Title: {@link BCiPlanerStichtagErgebnisTestParameter}
 * </p>
 * <p>
 * Description: Planer Stichtag Ergebnis Test Parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 6/3/2019 7:46 AM
 */
public interface BCiPlanerStichtagErgebnisTestParameter extends BCiCommonTestParameter {

	/**
	 * Get Stichtag datum
	 *
	 * @return stichtag datum
	 */
	Date getStichtagDatum();

	/**
	 * Get jahr
	 *
	 * @return jahr
	 */
	int getJahr();

	/**
	 * Get {@link BCnModellSetGruppe}
	 *
	 * @return BCnModellSetGruppe
	 */
	BCnModellSetGruppe getModellSetGruppe();

	/**
	 * Get stichtag periode ID
	 *
	 * @return stichtag periode ID
	 */
	Long getStichtagPeriodeMessungId();

	/**
	 * Get positive haendler for stichtag datum
	 *
	 * @return positive ID haendler
	 */
	Long getIdHaendler();

	/**
	 * Return Sind Basis Bedingungen Erfuellt
	 *
	 * {@code true} 	- If positive value is expected
	 * {@code false} 	- If negative value is expected
	 *
	 * @return boolean value related with expected values for
	 */
	boolean getSindBasisBedingungenErfuellt();
}
