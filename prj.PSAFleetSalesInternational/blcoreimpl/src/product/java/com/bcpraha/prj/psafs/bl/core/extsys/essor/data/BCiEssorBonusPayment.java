package com.bcpraha.prj.psafs.bl.core.extsys.essor.data;

import java.math.BigDecimal;

import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVColumnMapping;
import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVContainer;

/**
 * <p>
 * Title: {@link BCiEssorBonusPayment}
 * </p>
 * <p>
 * Description: Ifdb bonus
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 8/5/2021 12:30 PM
 */
@CSVContainer(autoCaptureHeader = true, fixedWordLength = true)
public interface BCiEssorBonusPayment {

	/**
	 * Gets ccf.
	 *
	 * @return the ccf
	 */
	@CSVColumnMapping(names = "CCF", ord = 1, wordLengths = 3)
	String getMarketCode();

	/**
	 * Gets type.
	 *
	 * @return the type
	 */
	@CSVColumnMapping(names = "TYPE", ord = 2, wordLengths = 2)
	String getMandantCode();

	/**
	 * Gets car.
	 *
	 * @return the car
	 */
	@CSVColumnMapping(names = "CAR", ord = 3, wordLengths = 4)
	String getDataTypeCode();

	/**
	 * Gets user creation.
	 *
	 * @return the user creation
	 */
	@CSVColumnMapping(names = "USER_CREATION", ord = 4, wordLengths = 17)
	String getVin();

	/**
	 * Gets date creation.
	 *
	 * @return the date creation
	 */
	@CSVColumnMapping(names = "DATE_CREATION", ord = 5, wordLengths = 6)
	String getCustomerRecipientRrdi();

	/**
	 * Gets user modif.
	 *
	 * @return the user modif
	 */
	@CSVColumnMapping(names = "USER_MODIF", ord = 6, wordLengths = 6)
	String getAgent();

	/**
	 * Gets date modif.
	 *
	 * @return the date modif
	 */
	@CSVColumnMapping(names = "DATE_MODIF", ord = 7, wordLengths = 1)
	String getType();

	/**
	 * Gets user modif servi.
	 *
	 * @return the user modif servi
	 */
	@CSVColumnMapping(names = "USER_MODIF_SERVI", ord = 8, wordLengths = 10)
	String getOperation();

	/**
	 * Gets date modif servi.
	 *
	 * @return the date modif servi
	 */
	@CSVColumnMapping(names = "DATE_MODIF_SERVI", metadata = "5", ord = 9, wordLengths = 5)
	BigDecimal getCataloguePriceBonusInPercentage();

	/**
	 * Gets date annul.
	 *
	 * @return the date annul
	 */
	@CSVColumnMapping(names = "DATE_ANNUL", metadata = "5", ord = 10, wordLengths = 5)
	BigDecimal getSubisidiaryPrice();

	/**
	 * Gets motif annul.
	 *
	 * @return the motif annul
	 */
	@CSVColumnMapping(names = "MOTIF_ANNUL", metadata = "11", ord = 11, wordLengths = 11)
	BigDecimal getBonusAmount();

	/**
	 * Gets bdc.
	 *
	 * @return the bdc
	 */
	@CSVColumnMapping(names = "BDC", metadata = "5", ord = 12, wordLengths = 5)
	BigDecimal getRemiseClient();

	/**
	 * Gets num dossier.
	 *
	 * @return the num dossier
	 */
	@CSVColumnMapping(names = "NUM_DOSSIER", ord = 13, wordLengths = 2)
	String getMotif();

	/**
	 * Gets psv.
	 *
	 * @return the psv
	 */
	@CSVColumnMapping(names = "PSV", ord = 14, wordLengths = 70)
	String getComment();

	/**
	 * Gets apporteur affaires.
	 *
	 * @return the apporteur affaires
	 */
	@CSVColumnMapping(names = "APPORTEUR_AFFAIRES", ord = 15, wordLengths = 8)
	String getUserIdent();

	/**
	 * Gets code vendeur.
	 *
	 * @return the code vendeur
	 */
	@CSVColumnMapping(names = "CODE_VENDEUR", metadata = "5", ord = 23, wordLengths = 5)
	BigDecimal getPrixCatHorsOptions();

	/**
	 * Gets canal.
	 *
	 * @return the canal
	 */
	@CSVColumnMapping(names = "CANAL", metadata = "5", ord = 24, wordLengths = 5)
	BigDecimal getPrixDesOptions();

	/**
	 * Gets ss canal.
	 *
	 * @return the ss canal
	 */
	@CSVColumnMapping(names = "SS_CANAL", ord = 25, wordLengths = 77)
	String getFiller();

	/**
	 * Gets ss ss canal.
	 *
	 * @return the ss ss canal
	 */
	@CSVColumnMapping(names = "SS_SS_CANAL", ord = 26, wordLengths = 8)
	String getDate1erEnvoi();
}
