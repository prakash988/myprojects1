package com.bcpraha.prj.psafs.bl.core.extsys.arcad.data;

import java.util.Date;

import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVColumnMapping;
import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVContainer;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalMarketMandantDependantData;
import com.bcpraha.prj.psafs.bl.core.extsys.common.csv.BCiDataFiller;

/**
 * <p>
 * Title: {@link BCiWebDacReference}
 * </p>
 * <p>
 * Description: BCiWebDacReference
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 02.02.2023 15:30
 */
@CSVContainer(autoCaptureHeader = true, fixedWordLength = false)
public interface BCiWebDacReference extends BCiExternalMarketMandantDependantData {

	/**
	 * @return filler
	 */
	@CSVColumnMapping(names = "MARKET", ord = 1)
	BCiDataFiller getDataFiller1();

	/**
	 * @return the OIC
	 */
	@CSVColumnMapping(names = "OIC", ord = 2)
	String getOic();

	/**
	 * Gets dealer.
	 *
	 * @return the dealer
	 */
	@CSVColumnMapping(names = "DEALER", ord = 3)
	String getDealer();

	/**
	 * Gets code marque.
	 *
	 * @return the code marque
	 */
	@CSVColumnMapping(names = "CODE_MARQUE", ord = 4)
	String getCodeMarque();

	/**
	 * @return filler
	 */
	@CSVColumnMapping(names = "ACTIVITY", ord = 5)
	BCiDataFiller getDataFiller3();

	/**
	 * @return filler
	 */
	@CSVColumnMapping(names = "ID_SITE", ord = 6)
	BCiDataFiller getDataFiller4();

	/**
	 * @return filler
	 */
	@CSVColumnMapping(names = "ID_SITE_GEO", ord = 7)
	BCiDataFiller getDataFiller5();

	/**
	 * Gets actor.
	 *
	 * @return the actor
	 */
	@CSVColumnMapping(names = "ACTOR", ord = 8)
	String getActor();

	/**
	 * Gets date creat.
	 *
	 * @return the date creat
	 */
	@CSVColumnMapping(names = "DATE_CREAT", metadata = "yyyyMMdd", ord = 9)
	Date getDateCreat();

	/**
	 * Gets date modif.
	 *
	 * @return the date modif
	 */
	@CSVColumnMapping(names = "DATE_MODIF", metadata = "yyyyMMdd", ord = 10)
	Date getDateModif();

	/**
	 * @return filler
	 */
	@CSVColumnMapping(names = "DATE_SUPPR", ord = 11)
	BCiDataFiller getDataFiller6();

	/**
	 * @return filler
	 */
	@CSVColumnMapping(names = "AUTEUR", ord = 12)
	BCiDataFiller getDataFiller7();

	/**
	 * Gets code pays.
	 *
	 * @return the code pays
	 */
	@CSVColumnMapping(names = "CODE_PAYS", ord = 13)
	String getCodePays();

	/**
	 * @return filler
	 */
	@CSVColumnMapping(names = "PAIRED_OIC", ord = 14)
	BCiDataFiller getDataFiller8();

	/**
	 * @return filler
	 */
	@CSVColumnMapping(names = "MAIN_DEALER", ord = 15)
	BCiDataFiller getDataFiller9();

	/**
	 * @return filler
	 */
	@CSVColumnMapping(names = "SUBNETWORK", ord = 16)
	BCiDataFiller getDataFiller10();

	/**
	 * @return filler
	 */
	@CSVColumnMapping(names = "OUTLET", ord = 17)
	BCiDataFiller getDataFiller11();

	/**
	 * @return filler
	 */
	@CSVColumnMapping(names = "CODE_ADRESSE", ord = 18)
	BCiDataFiller getDataFiller12();

	@Override
	default String getMandantCode() {
		return getCodeMarque();
	}

	@Override
	default String getMarketCode() {
		return getCodePays();
	}
}
