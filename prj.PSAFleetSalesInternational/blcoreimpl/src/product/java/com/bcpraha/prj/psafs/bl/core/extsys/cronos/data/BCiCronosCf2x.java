package com.bcpraha.prj.psafs.bl.core.extsys.cronos.data;

import java.util.Date;

import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVColumnMapping;
import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVContainer;

/**
 * <p>
 * Title: {@link BCiCronosCf2x}
 * </p>
 * <p>
 * Description: Cronos CF2X
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 28.01.2021 15:59
 */
@CSVContainer(autoCaptureHeader = true, fixedWordLength = true)
public interface BCiCronosCf2x extends BCiCommonCronosC39Data {

	/**
	 * Gets ccf.
	 *
	 * @return the ccf
	 */
	@CSVColumnMapping(names = "CCF", ord = 8, wordLengths = 8)
	String getCcf();

	/**
	 * Gets type.
	 *
	 * @return the type
	 */
	@CSVColumnMapping(names = "TYPE", ord = 9, wordLengths = 10)
	String getType();

	/**
	 * Gets civil.
	 *
	 * @return the civil
	 */
	@CSVColumnMapping(names = "CIVIL", ord = 10, wordLengths = 30)
	String getCivil();

	/**
	 * Gets nom.
	 *
	 * @return the nom
	 */
	@CSVColumnMapping(names = "NOM", ord = 11, wordLengths = 120)
	String getNom();

	/**
	 * Gets prenom.
	 *
	 * @return the prenom
	 */
	@CSVColumnMapping(names = "PRENOM", ord = 12, wordLengths = 60)
	String getPrenom();

	/**
	 * Gets entreprise.
	 *
	 * @return the entreprise
	 */
	@CSVColumnMapping(names = "ENTREPRISE", ord = 13, wordLengths = 60)
	String getEntreprise();

	/**
	 * Gets societe mere.
	 *
	 * @return the societe mere
	 */
	@CSVColumnMapping(names = "SOCIETE_MERE", ord = 14, wordLengths = 200)
	String getSocieteMere();

	/**
	 * Gets secteur.
	 *
	 * @return the secteur
	 */
	@CSVColumnMapping(names = "SECTEUR", ord = 15, wordLengths = 30)
	String getSecteur();

	/**
	 * Gets tva.
	 *
	 * @return the tva
	 */
	@CSVColumnMapping(names = "TVA", ord = 16, wordLengths = 15)
	String getTva();

	/**
	 * Gets ad.
	 *
	 * @return the ad
	 */
	@CSVColumnMapping(names = "AD", ord = 17, wordLengths = 38)
	String getAd();

	/**
	 * Gets complement ad.
	 *
	 * @return the complement ad
	 */
	@CSVColumnMapping(names = "COMPLEMENT_AD", ord = 18, wordLengths = 280)
	String getComplementAd();

	/**
	 * Gets province ad.
	 *
	 * @return the province ad
	 */
	@CSVColumnMapping(names = "PROVINCE_AD", ord = 19, wordLengths = 128)
	String getProvinceAd();

	/**
	 * Gets cp ad.
	 *
	 * @return the cp ad
	 */
	@CSVColumnMapping(names = "CP_AD", ord = 20, wordLengths = 24)
	String getCpAd();

	/**
	 * Gets ville ad.
	 *
	 * @return the ville ad
	 */
	@CSVColumnMapping(names = "VILLE_AD", ord = 21, wordLengths = 128)
	String getVilleAd();

	/**
	 * Gets pays ad.
	 *
	 * @return the pays ad
	 */
	@CSVColumnMapping(names = "PAYS_AD", ord = 22, wordLengths = 32)
	String getPaysAd();

	/**
	 * Gets profession.
	 *
	 * @return the profession
	 */
	@CSVColumnMapping(names = "PROFESSION", ord = 23, wordLengths = 30)
	String getProfession();

	/**
	 * Gets langue.
	 *
	 * @return the langue
	 */
	@CSVColumnMapping(names = "LANGUE", ord = 24, wordLengths = 30)
	String getLangue();

	/**
	 * Gets date naissance.
	 *
	 * @return the date naissance
	 */
	@CSVColumnMapping(names = "DATE_NAISSANCE", metadata = "yyyyMMdd", ord = 25, wordLengths = 8)
	Date getDateNaissance();

	/**
	 * Gets num secu.
	 *
	 * @return the num secu
	 */
	@CSVColumnMapping(names = "NUM_SECU", ord = 26, wordLengths = 64)
	String getNumSecu();

	/**
	 * Gets prog fidel.
	 *
	 * @return the prog fidel
	 */
	@CSVColumnMapping(names = "PROG_FIDEL", ord = 27, wordLengths = 30)
	String getProgFidel();

	/**
	 * Gets tel port perso.
	 *
	 * @return the tel port perso
	 */
	@CSVColumnMapping(names = "TEL_PORT_PERSO", ord = 28, wordLengths = 80)
	String getTelPortPerso();

	/**
	 * Gets tel fixe pro.
	 *
	 * @return the tel fixe pro
	 */
	@CSVColumnMapping(names = "TEL_FIXE_PRO", ord = 29, wordLengths = 80)
	String getTelFixePro();

	/**
	 * Gets tel fixe perso.
	 *
	 * @return the tel fixe perso
	 */
	@CSVColumnMapping(names = "TEL_FIXE_PERSO", ord = 30, wordLengths = 80)
	String getTelFixePerso();

	/**
	 * Gets mail perso.
	 *
	 * @return the mail perso
	 */
	@CSVColumnMapping(names = "MAIL_PERSO", ord = 31, wordLengths = 160)
	String getMailPerso();

	/**
	 * Gets mail pro.
	 *
	 * @return the mail pro
	 */
	@CSVColumnMapping(names = "MAIL_PRO", ord = 32, wordLengths = 160)
	String getMailPro();

	/**
	 * Gets type ccf.
	 *
	 * @return the type ccf
	 */
	@CSVColumnMapping(names = "TYPE_CCF", ord = 33, wordLengths = 2)
	String getTypeCcf();

}
