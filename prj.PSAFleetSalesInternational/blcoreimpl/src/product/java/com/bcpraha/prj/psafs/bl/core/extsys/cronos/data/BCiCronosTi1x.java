package com.bcpraha.prj.psafs.bl.core.extsys.cronos.data;

import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVColumnMapping;
import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVContainer;

/**
 * <p>
 * Title: {@link BCiCronosTi1x}
 * </p>
 * <p>
 * Description: TODO: Add description
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 28.01.2021 16:16
 */
@CSVContainer(autoCaptureHeader = true, fixedWordLength = true)
public interface BCiCronosTi1x extends BCiCommonCronosC39Data {

	/**
	 * Gets id.
	 *
	 * @return the id
	 */
	@CSVColumnMapping(names = "ID", ord = 8, wordLengths = 15)
	String getId();

	/**
	 * Gets version.
	 *
	 * @return the version
	 */
	@CSVColumnMapping(names = "VERSION", ord = 9, wordLengths = 16)
	String getVersion();

	/**
	 * Gets hab ext.
	 *
	 * @return the hab ext
	 */
	@CSVColumnMapping(names = "HAB_EXT", ord = 10, wordLengths = 4)
	String getHabExt();

	/**
	 * Gets hab int.
	 *
	 * @return the hab int
	 */
	@CSVColumnMapping(names = "HAB_INT", ord = 11, wordLengths = 4)
	String getHabInt();

	/**
	 * Gets option.
	 *
	 * @return the option
	 */
	@CSVColumnMapping(names = "OPTION", ord = 12, wordLengths = 7)
	String getOption();

	/**
	 * Gets groupante.
	 *
	 * @return the groupante
	 */
	@CSVColumnMapping(names = "GROUPANTE", ord = 13, wordLengths = 7)
	String getGroupante();

	/**
	 * Gets ind confid.
	 *
	 * @return the ind confid
	 */
	@CSVColumnMapping(names = "IND_CONFID", ord = 14, wordLengths = 1)
	String getIndConfid();

	/**
	 * Gets ind visi reseau.
	 *
	 * @return the ind visi reseau
	 */
	@CSVColumnMapping(names = "IND_VISI_RESEAU", ord = 15, wordLengths = 1)
	String getIndVisiReseau();

	/**
	 * Gets ind gv.
	 *
	 * @return the ind gv
	 */
	@CSVColumnMapping(names = "IND_GV", ord = 16, wordLengths = 1)
	String getIndGv();

	/**
	 * Gets ind ssl.
	 *
	 * @return the ind ssl
	 */
	@CSVColumnMapping(names = "IND_SSL", ord = 17, wordLengths = 1)
	String getIndSsl();

	/**
	 * Gets ind vpvu.
	 *
	 * @return the ind vpvu
	 */
	@CSVColumnMapping(names = "IND_VPVU", ord = 18, wordLengths = 1)
	String getIndVpvu();

	/**
	 * Gets ind etranger.
	 *
	 * @return the ind etranger
	 */
	@CSVColumnMapping(names = "IND_ETRANGER", ord = 19, wordLengths = 1)
	String getIndEtranger();

	/**
	 * Gets ind modif reseau.
	 *
	 * @return the ind modif reseau
	 */
	@CSVColumnMapping(names = "IND_MODIF_RESEAU", ord = 20, wordLengths = 1)
	String getIndModifReseau();

	/**
	 * Gets ind visi flotte.
	 *
	 * @return the ind visi flotte
	 */
	@CSVColumnMapping(names = "IND_VISI_FLOTTE", ord = 21, wordLengths = 1)
	String getIndVisiFlotte();

	/**
	 * Gets statut tit groupante.
	 *
	 * @return the statut tit groupante
	 */
	@CSVColumnMapping(names = "STATUT_TIT_GROUPANTE", ord = 22, wordLengths = 1)
	String getStatutTitGroupante();

}
