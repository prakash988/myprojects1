package com.bcpraha.prj.psafs.bl.core.extsys.arcad.data;

import java.util.Date;

import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVColumnMapping;
import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVContainer;
import com.bcpraha.prj.psafs.bl.core.extsys.common.csv.BCiDataFiller;

/**
 * <p>
 * Title: {@link BCiArcadActor}
 * </p>
 * <p>
 * Description: Arcad acteur
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 09.10.2020 12:39
 */
@CSVContainer(autoCaptureHeader = true, fixedWordLength = true)
public interface BCiArcadActor {

	/**
	 * Gets code acteur.
	 *
	 * @return the code acteur
	 */
	@CSVColumnMapping(names = "CODE_ACTEUR", ord = 1, wordLengths = 7)
	String getCodeActeur();

	/**
	 * Gets frr brs number
	 *
	 * @return frr brs number
	 */
	@CSVColumnMapping(names = "CODE_BRS_FRR", ord = 2, wordLengths = 7)
	String getFrrBrsNumber();

	/**
	 * Gets filler 1.
	 *
	 * @return the filler 1
	 */
	@CSVColumnMapping(names = "FILLER_1", ord = 3, wordLengths = 7)
	BCiDataFiller getFiller1();

	/**
	 * Gets ref type acteur.
	 *
	 * @return the ref type acteur
	 */
	@CSVColumnMapping(names = "REF_TYPE_ACTEUR", ord = 4, wordLengths = 3)
	String getRefTypeActeur();

	/**
	 * Gets filler 2.
	 *
	 * @return the filler 2
	 */
	@CSVColumnMapping(names = "FILLER_2", ord = 5, wordLengths = 30)
	BCiDataFiller getFiller2();

	/**
	 * Gets mot directeur.
	 *
	 * @return the mot directeur
	 */
	@CSVColumnMapping(names = "MOT_DIRECTEUR", ord = 6, wordLengths = 20)
	String getMotDirecteur();

	/**
	 * Gets nom commercial.
	 *
	 * @return the nom commercial
	 */
	@CSVColumnMapping(names = "NOM_COMMERCIAL", ord = 7, wordLengths = 32)
	String getNomCommercial();

	/**
	 * Gets raison sociale.
	 *
	 * @return the raison sociale
	 */
	@CSVColumnMapping(names = "RAISON_SOCIALE", ord = 8, wordLengths = 32)
	String getRaisonSociale();

	/**
	 * Gets filler 3.
	 *
	 * @return the filler 3
	 */
	@CSVColumnMapping(names = "FILLER_3", ord = 9, wordLengths = 241)
	BCiDataFiller getFiller3();

	/**
	 * Gets ref type acteur cible.
	 *
	 * @return the ref type acteur cible
	 */
	@CSVColumnMapping(names = "REF_TYPE_ACTEUR_CIBLE", ord = 10, wordLengths = 3)
	String getRefTypeActeurCible();

	/**
	 * Gets filler 13.
	 *
	 * @return the filler 13
	 */
	@CSVColumnMapping(names = "FILLER_13", ord = 11, wordLengths = 64)
	BCiDataFiller getFiller13();

	/**
	 * Gets date cre amont.
	 *
	 * @return the date cre amont
	 */
	@CSVColumnMapping(names = "DATE_CRE_AMONT", metadata = "yyyyMMdd", ord = 12, wordLengths = 8)
	Date getDateCreAmont();

	/**
	 * Gets filler 4.
	 *
	 * @return the filler 4
	 */
	@CSVColumnMapping(names = "FILLER_4", ord = 13, wordLengths = 8)
	BCiDataFiller getFiller4();

	/**
	 * Gets date res.
	 *
	 * @return the date res
	 */
	@CSVColumnMapping(names = "DATE_RES", metadata = "yyyyMMdd", ord = 14, wordLengths = 8)
	Date getDateRes();

	/**
	 * Gets filler 5.
	 *
	 * @return the filler 5
	 */
	@CSVColumnMapping(names = "FILLER_5", ord = 15, wordLengths = 46)
	BCiDataFiller getFiller5();

	/**
	 * Gets marque.
	 *
	 * @return the marque
	 */
	@CSVColumnMapping(names = "CODE_MARQUE", ord = 16, wordLengths = 2)
	String getMarque();

	/**
	 * Gets code pays.
	 *
	 * @return the code pays
	 */
	@CSVColumnMapping(names = "CODE_PAYS", ord = 17, wordLengths = 2)
	String getCodePays();

	/**
	 * Gets code pays i.
	 *
	 * @return the code pays i
	 */
	@CSVColumnMapping(names = "CODE_PAYS_I", ord = 18, wordLengths = 2)
	String getCodePaysI();

	/**
	 * Gets filler 6.
	 *
	 * @return the filler 6
	 */
	@CSVColumnMapping(names = "FILLER_6", ord = 19, wordLengths = 38)
	BCiDataFiller getFiller6();

	/**
	 * Gets ind vn.
	 *
	 * @return the ind vn
	 */
	@CSVColumnMapping(names = "IND_VN", ord = 20, wordLengths = 1)
	Boolean getIndVn();

	/**
	 * Gets ind pr.
	 *
	 * @return the ind pr
	 */
	@CSVColumnMapping(names = "IND_PR", ord = 21, wordLengths = 1)
	Boolean getIndPr();

	/**
	 * Gets ind apv.
	 *
	 * @return the ind apv
	 */
	@CSVColumnMapping(names = "IND_APV", ord = 22, wordLengths = 1)
	Boolean getIndApv();

	/**
	 * Gets ind vo.
	 *
	 * @return the ind vo
	 */
	@CSVColumnMapping(names = "IND_VO", ord = 23, wordLengths = 1)
	Boolean getIndVo();

	/**
	 * Gets filler 7.
	 *
	 * @return the filler 7
	 */
	@CSVColumnMapping(names = "FILLER_7", ord = 24, wordLengths = 6)
	BCiDataFiller getFiller7();

	/**
	 * Gets date deb vn.
	 *
	 * @return the date deb vn
	 */
	@CSVColumnMapping(names = "DATE_DEB_VN", metadata = "yyyyMMdd", ord = 25, wordLengths = 8)
	Date getDateDebVn();

	/**
	 * Gets date fin vn.
	 *
	 * @return the date fin vn
	 */
	@CSVColumnMapping(names = "DATE_FIN_VN", metadata = "yyyyMMdd", ord = 26, wordLengths = 8)
	Date getDateFinVn();

	/**
	 * Gets date deb pr.
	 *
	 * @return the date deb pr
	 */
	@CSVColumnMapping(names = "DATE_DEB_PR", metadata = "yyyyMMdd", ord = 27, wordLengths = 8)
	Date getDateDebPr();

	/**
	 * Gets date fin pr.
	 *
	 * @return the date fin pr
	 */
	@CSVColumnMapping(names = "DATE_FIN_PR", metadata = "yyyyMMdd", ord = 28, wordLengths = 8)
	Date getDateFinPr();

	/**
	 * Gets date deb apv.
	 *
	 * @return the date deb apv
	 */
	@CSVColumnMapping(names = "DATE_DEB_APV", metadata = "yyyyMMdd", ord = 29, wordLengths = 8)
	Date getDateDebApv();

	/**
	 * Gets date fin apv.
	 *
	 * @return the date fin apv
	 */
	@CSVColumnMapping(names = "DATE_FIN_APV", metadata = "yyyyMMdd", ord = 30, wordLengths = 8)
	Date getDateFinApv();

	/**
	 * Gets date deb vo.
	 *
	 * @return the date deb vo
	 */
	@CSVColumnMapping(names = "DATE_DEB_VO", metadata = "yyyyMMdd", ord = 31, wordLengths = 8)
	Date getDateDebVo();

	/**
	 * Gets date fin vo.
	 *
	 * @return the date fin vo
	 */
	@CSVColumnMapping(names = "DATE_FIN_VO", metadata = "yyyyMMdd", ord = 32, wordLengths = 8)
	Date getDateFinVo();

	/**
	 * Gets filler 8.
	 *
	 * @return the filler 8
	 */
	@CSVColumnMapping(names = "FILLER_8", ord = 33, wordLengths = 6)
	BCiDataFiller getFiller8();

	/**
	 * Gets date perte vn.
	 *
	 * @return the date perte vn
	 */
	@CSVColumnMapping(names = "DATE_PERTE_VN", metadata = "yyyyMMdd", ord = 34, wordLengths = 8)
	Date getDatePerteVn();

	/**
	 * Gets date perte pr.
	 *
	 * @return the date perte pr
	 */
	@CSVColumnMapping(names = "DATE_PERTE_PR", metadata = "yyyyMMdd", ord = 35, wordLengths = 8)
	Date getDatePertePr();

	/**
	 * Gets date perte apv.
	 *
	 * @return the date perte apv
	 */
	@CSVColumnMapping(names = "DATE_PERTE_APV", metadata = "yyyyMMdd", ord = 36, wordLengths = 8)
	Date getDatePerteApv();

	/**
	 * Gets date perte vo.
	 *
	 * @return the date perte vo
	 */
	@CSVColumnMapping(names = "DATE_PERTE_VO", metadata = "yyyyMMdd", ord = 37, wordLengths = 8)
	Date getDatePerteVo();

	/**
	 * Gets filler 9.
	 *
	 * @return the filler 9
	 */
	@CSVColumnMapping(names = "FILLER_9", ord = 38, wordLengths = 157)
	BCiDataFiller getFiller9();

	/**
	 * Gets rue princ.
	 *
	 * @return the rue princ
	 */
	@CSVColumnMapping(names = "RUE_PRINC", ord = 39, wordLengths = 32)
	String getRuePrinc();

	/**
	 * Gets lieu princ.
	 *
	 * @return the lieu princ
	 */
	@CSVColumnMapping(names = "LIEU_PRINC", ord = 40, wordLengths = 32)
	String getLieuPrinc();

	/**
	 * Gets code postal princ.
	 *
	 * @return the code postal princ
	 */
	@CSVColumnMapping(names = "CODE_POSTAL_PRINC", ord = 41, wordLengths = 8)
	String getCodePostalPrinc();

	/**
	 * Gets ville princ.
	 *
	 * @return the ville princ
	 */
	@CSVColumnMapping(names = "VILLE_PRINC", ord = 42, wordLengths = 32)
	String getVillePrinc();

	/**
	 * Gets code pays princ.
	 *
	 * @return the code pays princ
	 */
	@CSVColumnMapping(names = "CODE_PAYS_PRINC", ord = 43, wordLengths = 2)
	String getCodePaysPrinc();

	/**
	 * Gets lib pays princ.
	 *
	 * @return the lib pays princ
	 */
	@CSVColumnMapping(names = "LIB_PAYS_PRINC", ord = 44, wordLengths = 32)
	String getLibPaysPrinc();

	/**
	 * Gets prov princ.
	 *
	 * @return the prov princ
	 */
	@CSVColumnMapping(names = "PROV_PRINC", ord = 45, wordLengths = 2)
	String getProvPrinc();

	/**
	 * Gets langue princ.
	 *
	 * @return the langue princ
	 */
	@CSVColumnMapping(names = "LANGUE_PRINC", ord = 46, wordLengths = 2)
	String getLanguePrinc();

	/**
	 * Gets resp princ.
	 *
	 * @return the resp princ
	 */
	@CSVColumnMapping(names = "RESP_PRINC", ord = 47, wordLengths = 32)
	String getRespPrinc();

	/**
	 * Gets email princ.
	 *
	 * @return the email princ
	 */
	@CSVColumnMapping(names = "EMAIL_PRINC", ord = 48, wordLengths = 70)
	String getEmailPrinc();

	/**
	 * Gets tel princ.
	 *
	 * @return the tel princ
	 */
	@CSVColumnMapping(names = "TEL_PRINC", ord = 49, wordLengths = 20)
	String getTelPrinc();

	/**
	 * Gets filler 10.
	 *
	 * @return the filler 10
	 */
	@CSVColumnMapping(names = "FILLER_10", ord = 50, wordLengths = 11)
	BCiDataFiller getFiller10();

	/**
	 * Gets fax princ.
	 *
	 * @return the fax princ
	 */
	@CSVColumnMapping(names = "FAX_PRINC", ord = 51, wordLengths = 20)
	String getFaxPrinc();

	/**
	 * Gets filler 11.
	 *
	 * @return the filler 11
	 */
	@CSVColumnMapping(names = "FILLER_11", ord = 52, wordLengths = 100)
	BCiDataFiller getFiller11();

	/**
	 * Gets num siren.
	 *
	 * @return the num siren
	 */
	@CSVColumnMapping(names = "NUM_SIREN", ord = 53, wordLengths = 16)
	String getNumSiren();

	/**
	 * Gets filler 12.
	 *
	 * @return the filler 12
	 */
	@CSVColumnMapping(names = "FILLER_12", ord = 54, wordLengths = 55)
	BCiDataFiller getFiller12();

	/**
	 * Gets code fiscal.
	 *
	 * @return the code fiscal
	 */
	@CSVColumnMapping(names = "CODE_FISCAL", ord = 55, wordLengths = 16)
	String getCodeFiscal();

	/**
	 * Gets filler 12.
	 *
	 * @return the filler 12
	 */
	@CSVColumnMapping(names = "FILLER_14", ord = 56, wordLengths = 689)
	BCiDataFiller getFiller14();

	/**
	 * Gets ind vl.
	 *
	 * @return the ind vl
	 */
	@CSVColumnMapping(names = "IND_VL", ord = 57, wordLengths = 1)
	Boolean getIndVl();

	/**
	 * Gets ind vl.
	 *
	 * @return the ind vl
	 */
	@CSVColumnMapping(names = "IND_APVL", ord = 58, wordLengths = 1)
	Boolean getIndApvl();

	/**
	 * Gets date deb vl.
	 *
	 * @return the date deb vl
	 */
	@CSVColumnMapping(names = "DATE_DEB_VL", metadata = "yyyyMMdd", ord = 59, wordLengths = 8)
	Date getDateDebVl();

	/**
	 * Gets date fin vl.
	 *
	 * @return the date fin vl
	 */
	@CSVColumnMapping(names = "DATE_FIN_VL", metadata = "yyyyMMdd", ord = 60, wordLengths = 8)
	Date getDateFinVl();

	/**
	 * Gets date deb apvl.
	 *
	 * @return the date deb apvl
	 */
	@CSVColumnMapping(names = "DATE_DEB_APVL", metadata = "yyyyMMdd", ord = 61, wordLengths = 8)
	Date getDateDebApvl();

	/**
	 * Gets date fin apvl.
	 *
	 * @return the date fin apvl
	 */
	@CSVColumnMapping(names = "DATE_FIN_APVL", metadata = "yyyyMMdd", ord = 62, wordLengths = 8)
	Date getDateFinApvl();

	/**
	 * Gets date perte vl.
	 *
	 * @return the date perte vl
	 */
	@CSVColumnMapping(names = "DATE_PERTE_VL", metadata = "yyyyMMdd", ord = 63, wordLengths = 8)
	Date getDatePerteVl();

	/**
	 * Gets date perte apvl.
	 *
	 * @return the date perte apvl
	 */
	@CSVColumnMapping(names = "DATE_PERTE_APVL", metadata = "yyyyMMdd", ord = 64, wordLengths = 8)
	Date getDatePerteApvl();

}
