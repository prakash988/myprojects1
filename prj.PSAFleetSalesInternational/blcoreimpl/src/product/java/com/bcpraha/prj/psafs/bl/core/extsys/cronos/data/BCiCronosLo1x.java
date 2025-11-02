package com.bcpraha.prj.psafs.bl.core.extsys.cronos.data;

import java.util.Date;

import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVColumnMapping;
import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVContainer;

/**
 * <p>
 * Title: {@link BCiCronosLo1x}
 * </p>
 * <p>
 * Description: CRONOS LO1X
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 29.01.2021 16:32
 */
@CSVContainer(autoCaptureHeader = true, fixedWordLength = true)
public interface BCiCronosLo1x extends BCiCommonCronosC39Data {

	/**
	 * Gets num aff.
	 *
	 * @return the num aff
	 */
	@CSVColumnMapping(names = "NUM_AFF", ord = 8, wordLengths = 10)
	String getNumAff();

	/**
	 * Gets num lot aff.
	 *
	 * @return the num lot aff
	 */
	@CSVColumnMapping(names = "NUM_LOT_AFF", ord = 9, wordLengths = 5)
	String getNumLotAff();

	/**
	 * Gets date liv lot.
	 *
	 * @return the date liv lot
	 */
	@CSVColumnMapping(names = "DATE_LIV_LOT", metadata = "yyyyMMdd", ord = 10, wordLengths = 8)
	Date getDateLivLot();

	/**
	 * Gets modif tva.
	 *
	 * @return the modif tva
	 */
	@CSVColumnMapping(names = "MODIF_TVA", ord = 11, wordLengths = 1)
	String getModifTva();

	/**
	 * Gets adliv psv.
	 *
	 * @return the adliv psv
	 */
	@CSVColumnMapping(names = "ADLIV_PSV", ord = 12, wordLengths = 7)
	String getAdlivPsv();

	/**
	 * Gets adliv occu.
	 *
	 * @return the adliv occu
	 */
	@CSVColumnMapping(names = "ADLIV_OCCU", ord = 13, wordLengths = 2)
	String getAdlivOccu();

	/**
	 * Gets adliv type.
	 *
	 * @return the adliv type
	 */
	@CSVColumnMapping(names = "ADLIV_TYPE", ord = 14, wordLengths = 1)
	String getAdlivType();

	/**
	 * Gets lot bloque.
	 *
	 * @return the lot bloque
	 */
	@CSVColumnMapping(names = "LOT_BLOQUE", ord = 15, wordLengths = 1)
	String getLotBloque();

	/**
	 * Gets date prev deblc.
	 *
	 * @return the date prev deblc
	 */
	@CSVColumnMapping(names = "DATE_PREV_DEBLC", metadata = "yyyyMMdd", ord = 16, wordLengths = 8)
	Date getDatePrevDeblc();

	/**
	 * Gets ad pays.
	 *
	 * @return the ad pays
	 */
	@CSVColumnMapping(names = "AD_PAYS", ord = 17, wordLengths = 2)
	String getAdPays();

	/**
	 * Gets ad rue.
	 *
	 * @return the ad rue
	 */
	@CSVColumnMapping(names = "AD_RUE", ord = 18, wordLengths = 128)
	String getAdRue();

	/**
	 * Gets ad lieu.
	 *
	 * @return the ad lieu
	 */
	@CSVColumnMapping(names = "AD_LIEU", ord = 19, wordLengths = 128)
	String getAdLieu();

	/**
	 * Gets ad cp.
	 *
	 * @return the ad cp
	 */
	@CSVColumnMapping(names = "AD_CP", ord = 20, wordLengths = 32)
	String getAdCp();

	/**
	 * Gets ad ville.
	 *
	 * @return the ad ville
	 */
	@CSVColumnMapping(names = "AD_VILLE", ord = 21, wordLengths = 128)
	String getAdVille();

	/**
	 * Gets user creation.
	 *
	 * @return the user creation
	 */
	@CSVColumnMapping(names = "USER_CREATION", ord = 22, wordLengths = 8)
	String getUserCreation();

	/**
	 * Gets date creation.
	 *
	 * @return the date creation
	 */
	@CSVColumnMapping(names = "DATE_CREATION", metadata = "yyyyMMdd", ord = 23, wordLengths = 8)
	Date getDateCreation();

	/**
	 * Gets date modif.
	 *
	 * @return the date modif
	 */
	@CSVColumnMapping(names = "DATE_MODIF", metadata = "yyyyMMdd", ord = 24, wordLengths = 8)
	Date getDateModif();

	/**
	 * Gets user modif.
	 *
	 * @return the user modif
	 */
	@CSVColumnMapping(names = "USER_MODIF", ord = 25, wordLengths = 8)
	String getUserModif();

	/**
	 * Gets ad.
	 *
	 * @return the ad
	 */
	@CSVColumnMapping(names = "AD", ord = 26, wordLengths = 9)
	String getAd();

	/**
	 * Gets ad libelle.
	 *
	 * @return the ad libelle
	 */
	@CSVColumnMapping(names = "AD_LIBELLE", ord = 27, wordLengths = 128)
	String getAdLibelle();

	/**
	 * Gets quantite.
	 *
	 * @return the quantite
	 */
	@CSVColumnMapping(names = "QUANTITE", ord = 28, wordLengths = 5)
	String getQuantite();

}
