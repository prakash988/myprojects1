package com.bcpraha.prj.psafs.bl.core.extsys.cronos.data;

import java.math.BigDecimal;
import java.util.Date;

import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVColumnMapping;
import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVContainer;
import com.bcpraha.prj.psafs.bl.core.extsys.common.csv.BCcPercentageCsvTypeConverter;
import com.bcpraha.prj.psafs.bl.core.extsys.common.csv.BCiDataFiller;

/**
 * <p>
 * Title: {@link BCiCronosCf1x}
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
 * @date 28.01.2021 14:06
 */
@CSVContainer(autoCaptureHeader = true, fixedWordLength = true)
public interface BCiCronosCf1x extends BCiCommonCronosC39Data {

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
	@CSVColumnMapping(names = "TYPE", ord = 9, wordLengths = 2)
	String getType();

	/**
	 * Gets car
	 *
	 * @return the car
	 */
	@CSVColumnMapping(names = "CAR", ord = 10, wordLengths = 6)
	String getCar();

	/**
	 * Gets user creation.
	 *
	 * @return the user creation
	 */
	@CSVColumnMapping(names = "USER_CREATION", ord = 11, wordLengths = 8)
	String getUserCreation();

	/**
	 * Gets date creation.
	 *
	 * @return the date creation
	 */
	@CSVColumnMapping(names = "DATE_CREATION", metadata = "yyyyMMdd", ord = 12, wordLengths = 8)
	Date getDateCreation();

	/**
	 * Gets user modif.
	 *
	 * @return the user modif
	 */
	@CSVColumnMapping(names = "USER_MODIF", ord = 13, wordLengths = 8)
	String getUserModif();

	/**
	 * Gets date modif.
	 *
	 * @return the date modif
	 */
	@CSVColumnMapping(names = "DATE_MODIF", metadata = "yyyyMMdd", ord = 14, wordLengths = 8)
	Date getDateModif();

	/**
	 * Gets user modif servi.
	 *
	 * @return the user modif servi
	 */
	@CSVColumnMapping(names = "USER_MODIF_SERVI", ord = 15, wordLengths = 8)
	String getUserModifServi();

	/**
	 * Gets date modif servi.
	 *
	 * @return the date modif servi
	 */
	@CSVColumnMapping(names = "DATE_MODIF_SERVI", metadata = "yyyyMMdd", ord = 16, wordLengths = 8)
	Date getDateModifServi();

	/**
	 * Gets date annul.
	 *
	 * @return the date annul
	 */
	@CSVColumnMapping(names = "DATE_ANNUL", metadata = "yyyyMMdd", ord = 17, wordLengths = 8)
	Date getDateAnnul();

	/**
	 * Gets motif annul.
	 *
	 * @return the motif annul
	 */
	@CSVColumnMapping(names = "MOTIF_ANNUL", ord = 18, wordLengths = 10)
	String getMotifAnnul();

	/**
	 * Gets bdc.
	 *
	 * @return the bdc
	 */
	@CSVColumnMapping(names = "BDC", ord = 19, wordLengths = 8)
	String getBdc();

	/**
	 * Gets num dossier.
	 *
	 * @return the num dossier
	 */
	@CSVColumnMapping(names = "NUM_DOSSIER", ord = 20, wordLengths = 20)
	String getNumDossier();

	/**
	 * Gets psv.
	 *
	 * @return the psv
	 */
	@CSVColumnMapping(names = "PSV", ord = 21, wordLengths = 7)
	String getPsv();

	/**
	 * Gets apporteur affaires.
	 *
	 * @return the apporteur affaires
	 */
	@CSVColumnMapping(names = "APPORTEUR_AFFAIRES", ord = 22, wordLengths = 7)
	String getApporteurAffaires();

	/**
	 * Gets code vendeur.
	 *
	 * @return the code vendeur
	 */
	@CSVColumnMapping(names = "CODE_VENDEUR", ord = 23, wordLengths = 12)
	String getCodeVendeur();

	/**
	 * Gets canal.
	 *
	 * @return the canal
	 */
	@CSVColumnMapping(names = "CANAL", ord = 24, wordLengths = 30)
	String getCanal();

	/**
	 * Gets ss canal.
	 *
	 * @return the ss canal
	 */
	@CSVColumnMapping(names = "SS_CANAL", ord = 25, wordLengths = 30)
	String getSsCanal();

	/**
	 * Gets ss ss canal.
	 *
	 * @return the ss ss canal
	 */
	@CSVColumnMapping(names = "SS_SS_CANAL", ord = 26, wordLengths = 30)
	String getSsSsCanal();

	/**
	 * Gets date liv annoncee.
	 *
	 * @return the date liv annoncee
	 */
	@CSVColumnMapping(names = "DATE_LIV_ANNONCEE", metadata = "yyyyMMdd", ord = 27, wordLengths = 8)
	Date getDateLivAnnoncee();

	/**
	 * Gets ind flag tot.
	 *
	 * @return the ind flag tot
	 */
	@CSVColumnMapping(names = "IND_FLAG_TOT", ord = 28, wordLengths = 1)
	String getIndFlagTot();

	/**
	 * Gets origine.
	 *
	 * @return the origine
	 */
	@CSVColumnMapping(names = "ORIGINE", ord = 29, wordLengths = 30)
	String getOrigine();

	/**
	 * Gets observation.
	 *
	 * @return the observation
	 */
	@CSVColumnMapping(names = "OBSERVATIONS", ord = 30, wordLengths = 10)
	String getObservations();

	/**
	 * Gets type client.
	 *
	 * @return the type client
	 */
	@CSVColumnMapping(names = "TYPE_CLIENT", ord = 31, wordLengths = 1)
	String getTypeClient();

	/**
	 * Gets filler.
	 *
	 * @return the filler
	 */
	@CSVColumnMapping(names = "FILLER", ord = 32, wordLengths = 1)
	BCiDataFiller getFiller();

	/**
	 * Gets num aff.
	 *
	 * @return the num aff
	 */
	@CSVColumnMapping(names = "NUM_AFF", ord = 33, wordLengths = 10)
	String getNumAff();

	/**
	 * Gets num ligne aff.
	 *
	 * @return the num ligne aff
	 */
	@CSVColumnMapping(names = "NUM_LIGNE_AFF", ord = 34, wordLengths = 5)
	String getNumLigneAff();

	/**
	 * Gets instruction.
	 *
	 * @return the instruction
	 */
	@CSVColumnMapping(names = "INSTRUCTION", ord = 35, wordLengths = 1)
	String getInstruction();

	/**
	 * Gets num contrat fin.
	 *
	 * @return the num contrat fin
	 */
	@CSVColumnMapping(names = "NUM_CONTRAT_FIN", ord = 36, wordLengths = 20)
	String getNumContratFin();

	/**
	 * Gets date contrat fin.
	 *
	 * @return the date contrat fin
	 */
	@CSVColumnMapping(names = "DATE_CONTRAT_FIN", metadata = "yyyyMMdd", ord = 37, wordLengths = 8)
	Date getDateContratFin();

	/**
	 * Gets mode paiement.
	 *
	 * @return the mode paiement
	 */
	@CSVColumnMapping(names = "MODE_PAIEMENT", ord = 38, wordLengths = 30)
	String getModePaiement();

	/**
	 * Gets date creation bdc.
	 *
	 * @return the date creation bdc
	 */
	@CSVColumnMapping(names = "DATE_CREATION_BDC", metadata = "yyyyMMdd", ord = 39, wordLengths = 8)
	Date getDateCreationBdc();

	/**
	 * Gets date ann sys rds.
	 *
	 * @return the date ann sys rds
	 */
	@CSVColumnMapping(names = "DATE_ANN_SYS_RDS", metadata = "yyyyMMdd", ord = 40, wordLengths = 8)
	Date getDateAnnSysRds();

	/**
	 * Gets date ann saisie bdc.
	 *
	 * @return the date ann saisie bdc
	 */
	@CSVColumnMapping(names = "DATE_ANN_SAISIE_BDC", metadata = "yyyyMMdd", ord = 41, wordLengths = 8)
	Date getDateAnnSaisieBdc();

	/**
	 * Gets date ann sys ccf.
	 *
	 * @return the date ann sys ccf
	 */
	@CSVColumnMapping(names = "DATE_ANN_SYS_CCF", metadata = "yyyyMMdd", ord = 42, wordLengths = 8)
	Date getDateAnnSysCcf();

	/**
	 * Gets date ann saisie ccf 1.
	 *
	 * @return the date ann saisie ccf 1
	 */
	@CSVColumnMapping(names = "DATE_ANN_SAISIE_CCF1", metadata = "yyyyMMdd", ord = 43, wordLengths = 8)
	Date getDateAnnSaisieCcf1();

	/**
	 * Gets date ann saisie ccf.
	 *
	 * @return the date ann saisie ccf
	 */
	@CSVColumnMapping(names = "DATE_ANN_SAISIE_CCF", metadata = "yyyyMMdd", ord = 44, wordLengths = 8)
	Date getDateAnnSaisieCcf();

	/**
	 * Gets titre.
	 *
	 * @return the titre
	 */
	@CSVColumnMapping(names = "TITRE", ord = 45, wordLengths = 15)
	String getTitre();

	/**
	 * Gets date ann servi 3.
	 *
	 * @return the date ann servi 3
	 */
	@CSVColumnMapping(names = "DATE_ANN_SERVI3", metadata = "yyyyMMdd", ord = 46, wordLengths = 8)
	Date getDateAnnServi3();

	/**
	 * Gets promo 1.
	 *
	 * @return the promo 1
	 */
	@CSVColumnMapping(names = "PROMO1", ord = 47, wordLengths = 2)
	String getPromo1();

	/**
	 * Gets promo 2.
	 *
	 * @return the promo 2
	 */
	@CSVColumnMapping(names = "PROMO2", ord = 48, wordLengths = 2)
	String getPromo2();

	/**
	 * Gets flotte.
	 *
	 * @return the flotte
	 */
	@CSVColumnMapping(names = "FLOTTE", ord = 49, wordLengths = 6)
	String getFlotte();

	/**
	 * Gets remisse.
	 *
	 * @return the remisse
	 */
	@CSVColumnMapping(names = "REMISE", ord = 50, wordLengths = 13)
	String getRemise();

	/**
	 * Gets ancien vhl.
	 *
	 * @return the ancien vhl
	 */
	@CSVColumnMapping(names = "ANCIEN_VHL", ord = 51, wordLengths = 1)
	String getAncienVhl();

	/**
	 * Gets reprise ancien vhl.
	 *
	 * @return the reprise ancien vhl
	 */
	@CSVColumnMapping(names = "REPRISE_ANCIEN_VHL", ord = 52, wordLengths = 1)
	String getRepriseAncienVhl();

	/**
	 * Gets vin repris.
	 *
	 * @return the vin repris
	 */
	@CSVColumnMapping(names = "VIN_REPRIS", ord = 53, wordLengths = 17)
	String getVinRepris();

	/**
	 * Gets marque repris.
	 *
	 * @return the marque repris
	 */
	@CSVColumnMapping(names = "MARQUE_REPRIS", ord = 54, wordLengths = 30)
	String getMarqueRepris();

	/**
	 * Gets modele.
	 *
	 * @return the modele
	 */
	@CSVColumnMapping(names = "MODELE", ord = 55, wordLengths = 200)
	String getModele();

	/**
	 * Gets am.
	 *
	 * @return the am
	 */
	@CSVColumnMapping(names = "AM", ord = 56, wordLengths = 6)
	String getAm();

	/**
	 * Gets typutil ccf.
	 *
	 * @return the typutil ccf
	 */
	@CSVColumnMapping(names = "TYPUTIL_CCF", ord = 57, wordLengths = 1)
	String getTyputilCcf();

	/**
	 * Gets num lot.
	 *
	 * @return the num lot
	 */
	@CSVColumnMapping(names = "NUM_LOT", ord = 58, wordLengths = 5)
	String getNumLot();

	/**
	 * Gets ccf vs.
	 *
	 * @return the ccf vs
	 */
	@CSVColumnMapping(names = "CCF_VS", ord = 59, wordLengths = 1)
	Boolean getCcfVs();

	/**
	 * Gets co vs ocvs.
	 *
	 * @return the co vs ocvs
	 */
	@CSVColumnMapping(names = "CO_VS_OCVS", ord = 60, wordLengths = 10)
	String getCoVsOcvs();

	/**
	 * Gets co vs park.
	 *
	 * @return the co vs park
	 */
	@CSVColumnMapping(names = "CO_VS_PARK", ord = 61, wordLengths = 4)
	String getCoVsPark();

	/**
	 * Gets co vs manager code.
	 *
	 * @return the co vs manager code
	 */
	@CSVColumnMapping(names = "CO_VS_MANAGER_CODE", ord = 62, wordLengths = 2)
	String getCoVsManagerCode();

	/**
	 * Gets co vs centre anim.
	 *
	 * @return the co vs centre anim
	 */
	@CSVColumnMapping(names = "CO_VS_CENTRE_ANIM", ord = 63, wordLengths = 5)
	String getCoVsCentreAnim();

	/**
	 * Gets co vs use mode.
	 *
	 * @return the co vs use mode
	 */
	@CSVColumnMapping(names = "CO_VS_USE_MODE", ord = 64, wordLengths = 2)
	String getCoVsUseMode();

	/**
	 * Gets indicateur vcg.
	 *
	 * @return the indicateur vcg
	 */
	@CSVColumnMapping(names = "INDICATEUR_VCG", ord = 65, wordLengths = 1)
	Boolean getIndicateurVcg();

	/**
	 * Gets co funded battery.
	 *
	 * @return the co funded battery
	 */
	@CSVColumnMapping(names = "CO_FUNDED_BATTERY", ord = 66, wordLengths = 1)
	Boolean getCoFundedBattery();

	/**
	 * Gets co renter cust type.
	 *
	 * @return the co renter cust type
	 */
	@CSVColumnMapping(names = "CO_RENTER_CUST_TYPE", ord = 67, wordLengths = 1)
	String getCoRenterCustType();

	/**
	 * Gets trn condigo out.
	 *
	 * @return the trn condigo out
	 */
	@CSVColumnMapping(names = "CO_TRN_CODIGO_OUT", ord = 68, wordLengths = 8)
	String getCoTrnCodigoOut();

	/**
	 * Gets co cli c 1 st id.
	 *
	 * @return the co cli c 1 st id
	 */
	@CSVColumnMapping(names = "CO_CLI_C1ST_ID ", ord = 69, wordLengths = 18)
	String getCoCliC1StId();

	/**
	 * Gets co oxc avantage.
	 *
	 * @return the co oxc avantage
	 */
	@CSVColumnMapping(names = "CO_OXC_AVANTAGE", metadata = BCcPercentageCsvTypeConverter.PERCENTAGE_FORMAT_CODE, ord = 70, wordLengths = 11)
	BigDecimal getCoOxcAvantage();

	/**
	 * Gets co pai prixcataloht.
	 *
	 * @return the co pai prixcataloht
	 */
	@CSVColumnMapping(names = "CO_PAI_PRIXCATALOHT", metadata = BCcPercentageCsvTypeConverter.PERCENTAGE_FORMAT_CODE, ord = 71, wordLengths = 11)
	BigDecimal getCoPaiPrixcataloht();

	/**
	 * Gets co pai prixcatalottc.
	 *
	 * @return the co pai prixcatalottc
	 */
	@CSVColumnMapping(names = "CO_PAI_PRIXCATALOTTC", metadata = BCcPercentageCsvTypeConverter.PERCENTAGE_FORMAT_CODE, ord = 72, wordLengths = 11)
	BigDecimal getCoPaiPrixcatalottc();

	/**
	 * Gets co pai prixnetht.
	 *
	 * @return the co pai prixnetht
	 */
	@CSVColumnMapping(names = "CO_PAI_PRIXNETHT", metadata = BCcPercentageCsvTypeConverter.PERCENTAGE_FORMAT_CODE, ord = 73, wordLengths = 11)
	BigDecimal getCoPaiPrixnetht();

	/**
	 * Gets co pai prixnetttc.
	 *
	 * @return the co pai prixnetttc
	 */
	@CSVColumnMapping(names = "CO_PAI_PRIXNETTTC", metadata = BCcPercentageCsvTypeConverter.PERCENTAGE_FORMAT_CODE, ord = 74, wordLengths = 11)
	BigDecimal getCoPaiPrixnetttc();

	/**
	 * Gets c oc rem p 0 r glob.
	 *
	 * @return the c oc rem p 0 r glob
	 */
	@CSVColumnMapping(names = "CO_CDC_REM_POR_GLOB", metadata = BCcPercentageCsvTypeConverter.PERCENTAGE_FORMAT_CODE, ord = 75, wordLengths = 11)
	BigDecimal getCOcRemP0rGlob();

	/**
	 * Gets co cdc rem p 0 r b 2 b.
	 *
	 * @return the co cdc rem p 0 r b 2 b
	 */
	@CSVColumnMapping(names = "CO_CDC_REM_POR_B2B", metadata = BCcPercentageCsvTypeConverter.PERCENTAGE_FORMAT_CODE, ord = 76, wordLengths = 11)
	BigDecimal getCoCdcRemPorB2B();

	/**
	 * Gets co cdc mont ht b 2 b.
	 *
	 * @return the co cdc mont ht b 2 b
	 */
	@CSVColumnMapping(names = "CO_CDC_MONT_HT_B2B", metadata = BCcPercentageCsvTypeConverter.PERCENTAGE_FORMAT_CODE, ord = 77, wordLengths = 11)
	BigDecimal getCoCdcMontHtB2B();

	/**
	 * Gets co cdc mont ttc b 2 b.
	 *
	 * @return the co cdc mont ttc b 2 b
	 */
	@CSVColumnMapping(names = "CO_CDC_MONT_TTC_B2B", metadata = BCcPercentageCsvTypeConverter.PERCENTAGE_FORMAT_CODE, ord = 78, wordLengths = 11)
	BigDecimal getCoCdcMontTtcB2B();

	/**
	 * Gets co cdc mont ht glob.
	 *
	 * @return the co cdc mont ht glob
	 */
	@CSVColumnMapping(names = "CO_CDC_MONT_HT_GLOB", metadata = BCcPercentageCsvTypeConverter.PERCENTAGE_FORMAT_CODE, ord = 79, wordLengths = 11)
	BigDecimal getCoCdcMontHtGlob();

	/**
	 * Gets co cdc mont ttc glob.
	 *
	 * @return the co cdc mont ttc glob
	 */
	@CSVColumnMapping(names = "CO_CDC_MONT_TTC_GLOB", metadata = BCcPercentageCsvTypeConverter.PERCENTAGE_FORMAT_CODE, ord = 80, wordLengths = 11)
	BigDecimal getCoCdcMontTtcGlob();

	/**
	 * Gets co cdc proto id prt.
	 *
	 * @return the co cdc proto id prt
	 */
	@CSVColumnMapping(names = "CO_CDC_PROTO_ID_PRT", ord = 81, wordLengths = 30)
	String getCoCdcProtoIdPrt();

	/**
	 * Gets co oxc typeacquis.
	 *
	 * @return the co oxc typeacquis
	 */
	@CSVColumnMapping(names = "CO_OXC_TYPEACQUIS", ord = 82, wordLengths = 1)
	Integer getCoOxcTypeacquis();

	/**
	 * Gets co sfi codsofinan.
	 *
	 * @return the co sfi codsofinan
	 */
	@CSVColumnMapping(names = "CO_SFI_CODSOCFINAN", ord = 83, wordLengths = 3)
	String getCoSfiCodsocfinan();

	/**
	 * Gets co cli numero ra.
	 *
	 * @return the co cli numero ra
	 */
	@CSVColumnMapping(names = "CO_CLI_NUMERO_RA", ord = 84, wordLengths = 6)
	String getCoCliNumeroRa();

	/**
	 * Gets co cdc commde leaser.
	 *
	 * @return the co cdc commde leaser
	 */
	@CSVColumnMapping(names = "CO_CDC_COMMDE_LEASER", ord = 85, wordLengths = 30)
	String getCoCdcCommdeLeaser();

	/**
	 * Gets co cdc contremarque.
	 *
	 * @return the co cdc contremarque
	 */
	@CSVColumnMapping(names = "CO_CDC_CONTREMARQUE", ord = 86, wordLengths = 64)
	String getCoCdcContremarque();

}
