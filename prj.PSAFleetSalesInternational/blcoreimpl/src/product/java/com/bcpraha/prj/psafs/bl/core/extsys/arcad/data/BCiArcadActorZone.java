package com.bcpraha.prj.psafs.bl.core.extsys.arcad.data;

import java.util.Date;

import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVColumnMapping;
import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVContainer;

/**
 * <p>
 * Title: {@link BCiArcadActorZone}
 * </p>
 * <p>
 * Description: Arcad dealer assigment
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 13.10.2020 9:57
 */
@CSVContainer(autoCaptureHeader = true, fixedWordLength = true)
public interface BCiArcadActorZone extends BCiCommonArcadAssigmentData {

	/**
	 * Gets data type.
	 *
	 * @return the data type
	 */
	@CSVColumnMapping(names = "DATA_TYPE", ord = 1, wordLengths = 4)
	BCnExternalArcadAssignmentDataType getDataType();

	/**
	 * Gets code pays ges.
	 *
	 * @return the code pays ges
	 */
	@CSVColumnMapping(names = "CODE_PAYS_GES", ord = 2, wordLengths = 2)
	String getCodePaysGes();

	/**
	 * Gets code marque.
	 *
	 * @return the code marque
	 */
	@CSVColumnMapping(names = "CODE_MARQUE", ord = 3, wordLengths = 2)
	String getCodeMarque();

	/**
	 * Gets code dr.
	 *
	 * @return the code dr
	 */
	@CSVColumnMapping(names = "CODE_DR", ord = 4, wordLengths = 4)
	String getCodeDr();

	/**
	 * Gets metier dr.
	 *
	 * @return the metier dr
	 */
	@CSVColumnMapping(names = "METIER_DR", ord = 5, wordLengths = 2)
	String getMetierDr();

	/**
	 * Gets code secteur.
	 *
	 * @return the code secteur
	 */
	@CSVColumnMapping(names = "CODE_SECTEUR", ord = 6, wordLengths = 4)
	String getCodeSecteur();

	/**
	 * Gets code acteur.
	 *
	 * @return the code acteur
	 */
	@CSVColumnMapping(names = "CODE_ACTEUR", ord = 7, wordLengths = 7)
	String getCodeActeur();

	/**
	 * Gets code nature.
	 *
	 * @return the code nature
	 */
	@CSVColumnMapping(names = "CODE_NATURE", ord = 8, wordLengths = 2)
	String getCodeNature();

	/**
	 * Gets date creat.
	 *
	 * @return the date creat
	 */
	@CSVColumnMapping(names = "DATE_CREAT", metadata = "yyyyMMdd", ord = 9, wordLengths = 8)
	Date getDateCreat();

	/**
	 * Gets date modif.
	 *
	 * @return the date modif
	 */
	@CSVColumnMapping(names = "DATE_MODIF", metadata = "yyyyMMdd", ord = 10, wordLengths = 8)
	Date getDateModif();

	/**
	 * Gets date suppr.
	 *
	 * @return the date suppr
	 */
	@CSVColumnMapping(names = "DATE_SUPPR", metadata = "yyyyMMdd", ord = 11, wordLengths = 8)
	Date getDateSuppr();

}
