package com.bcpraha.prj.psafs.bl.core.extsys.cronos.data;

import java.util.Date;

import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVColumnMapping;
import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVContainer;

/**
 * <p>
 * Title: {@link BCiCronosAf1x}
 * </p>
 * <p>
 * Description: CRONOS AF1X
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 28.01.2021 16:26
 */
@CSVContainer(autoCaptureHeader = true, fixedWordLength = true)
public interface BCiCronosAf1x extends BCiCommonCronosC39Data {

	/**
	 * Gets num aff.
	 *
	 * @return the num aff
	 */
	@CSVColumnMapping(names = "NUM_AFF", ord = 8, wordLengths = 10)
	String getNumAff();

	/**
	 * Gets date bdc.
	 *
	 * @return the date bdc
	 */
	@CSVColumnMapping(names = "DATE_BDC", metadata = "yyyyMMdd", ord = 9, wordLengths = 8)
	Date getDateBdc();

	/**
	 * Gets ref cli.
	 *
	 * @return the ref cli
	 */
	@CSVColumnMapping(names = "REF_CLI", ord = 10, wordLengths = 20)
	String getRefCli();

	/**
	 * Gets ref int.
	 *
	 * @return the ref int
	 */
	@CSVColumnMapping(names = "REF_INT", ord = 11, wordLengths = 20)
	String getRefInt();

	/**
	 * Gets vip taxi amb.
	 *
	 * @return the vip taxi amb
	 */
	@CSVColumnMapping(names = "VIP_TAXI_AMB", ord = 12, wordLengths = 1)
	String getVipTaxiAmb();

	/**
	 * Gets client.
	 *
	 * @return the client
	 */
	@CSVColumnMapping(names = "CLIENT", ord = 13, wordLengths = 7)
	String getClient();

	/**
	 * Gets code proto.
	 *
	 * @return the code proto
	 */
	@CSVColumnMapping(names = "CODE_PROTO", ord = 14, wordLengths = 30)
	String getCodeProto();

	/**
	 * Gets url proto.
	 *
	 * @return the url proto
	 */
	@CSVColumnMapping(names = "URL_PROTO", ord = 15, wordLengths = 200)
	String getUrlProto();

	/**
	 * Gets canal.
	 *
	 * @return the canal
	 */
	@CSVColumnMapping(names = "CANAL", ord = 16, wordLengths = 30)
	String getCanal();

	/**
	 * Gets ss canal.
	 *
	 * @return the ss canal
	 */
	@CSVColumnMapping(names = "SS_CANAL", ord = 17, wordLengths = 30)
	String getSsCanal();

	/**
	 * Gets ss ss canal.
	 *
	 * @return the ss ss canal
	 */
	@CSVColumnMapping(names = "SS_SS_CANAL", ord = 18, wordLengths = 30)
	String getSsSsCanal();

	/**
	 * Gets user creation.
	 *
	 * @return the user creation
	 */
	@CSVColumnMapping(names = "USER_CREATION", ord = 19, wordLengths = 8)
	String getUserCreation();

	/**
	 * Gets date creation.
	 *
	 * @return the date creation
	 */
	@CSVColumnMapping(names = "DATE_CREATION", metadata = "yyyyMMdd", ord = 20, wordLengths = 8)
	Date getDateCreation();

	/**
	 * Gets date modif.
	 *
	 * @return the date modif
	 */
	@CSVColumnMapping(names = "DATE_MODIF", metadata = "yyyyMMdd", ord = 21, wordLengths = 8)
	Date getDateModif();

	/**
	 * Gets user modif.
	 *
	 * @return the user modif
	 */
	@CSVColumnMapping(names = "USER_MODIF", ord = 22, wordLengths = 8)
	String getUserModif();

	/**
	 * Gets date annulation.
	 *
	 * @return the date annulation
	 */
	@CSVColumnMapping(names = "DATE_ANNULATION", metadata = "yyyyMMdd", ord = 23, wordLengths = 8)
	Date getDateAnnulation();

	/**
	 * Gets user annulation.
	 *
	 * @return the user annulation
	 */
	@CSVColumnMapping(names = "USER_ANNULATION", ord = 24, wordLengths = 8)
	String getUserAnnulation();

	/**
	 * Gets date liv souh.
	 *
	 * @return the date liv souh
	 */
	@CSVColumnMapping(names = "DATE_LIV_SOUH", metadata = "yyyyMMdd", ord = 25, wordLengths = 8)
	Date getDateLivSouh();

	/**
	 * Gets contact.
	 *
	 * @return the contact
	 */
	@CSVColumnMapping(names = "CONTACT", ord = 26, wordLengths = 20)
	String getContact();

	/**
	 * Gets mode acq.
	 *
	 * @return the mode acq
	 */
	@CSVColumnMapping(names = "MODE_ACQ", ord = 27, wordLengths = 30)
	String getModeAcq();

	/**
	 * Gets type servi.
	 *
	 * @return the type servi
	 */
	@CSVColumnMapping(names = "TYPE_SERVI", ord = 28, wordLengths = 1)
	String getTypeServi();

	/**
	 * Gets date liv ann.
	 *
	 * @return the date liv ann
	 */
	@CSVColumnMapping(names = "DATE_LIV_ANN", metadata = "yyyyMMdd", ord = 29, wordLengths = 8)
	Date getDateLivAnn();

	/**
	 * Gets aff fac.
	 *
	 * @return the aff fac
	 */
	@CSVColumnMapping(names = "AFF_FAC", ord = 30, wordLengths = 1)
	String getAffFac();

	/**
	 * Gets eotp remise princ.
	 *
	 * @return the eotp remise princ
	 */
	@CSVColumnMapping(names = "EOTP_REMISE_PRINC", ord = 31, wordLengths = 30)
	String getEotpRemisePrinc();

	/**
	 * Gets eotp remise excep.
	 *
	 * @return the eotp remise excep
	 */
	@CSVColumnMapping(names = "EOTP_REMISE_EXCEP", ord = 32, wordLengths = 30)
	String getEotpRemiseExcep();

	/**
	 * Gets ope promo 1.
	 *
	 * @return the ope promo 1
	 */
	@CSVColumnMapping(names = "OPE_PROMO1", ord = 33, wordLengths = 2)
	String getOpePromo1();

	/**
	 * Gets ope promo 2.
	 *
	 * @return the ope promo 2
	 */
	@CSVColumnMapping(names = "OPE_PROMO2", ord = 34, wordLengths = 2)
	String getOpePromo2();

	/**
	 * Gets commentaire pf.
	 *
	 * @return the commentaire pf
	 */
	@CSVColumnMapping(names = "COMMENTAIRE_PF", ord = 35, wordLengths = 140)
	String getCommentairePf();

	/**
	 * Gets commentaire client.
	 *
	 * @return the commentaire client
	 */
	@CSVColumnMapping(names = "COMMENTAIRE_CLIENT", ord = 36, wordLengths = 140)
	String getCommentaireClient();

	/**
	 * Gets commentaire distri.
	 *
	 * @return the commentaire distri
	 */
	@CSVColumnMapping(names = "COMMENTAIRE_DISTRI", ord = 37, wordLengths = 140)
	String getCommentaireDistri();

	/**
	 * Gets nb vhl.
	 *
	 * @return the nb vhl
	 */
	@CSVColumnMapping(names = "NB_VHL", ord = 38, wordLengths = 5)
	String getNbVhl();

	/**
	 * Gets code flotte.
	 *
	 * @return the code flotte
	 */
	@CSVColumnMapping(names = "CODE_FLOTTE", ord = 39, wordLengths = 6)
	String getCodeFlotte();

	/**
	 * Gets statut.
	 *
	 * @return the statut
	 */
	@CSVColumnMapping(names = "STATUT", ord = 40, wordLengths = 1)
	String getStatut();

	/**
	 * Gets psv soucrip proto.
	 *
	 * @return the psv soucrip proto
	 */
	@CSVColumnMapping(names = "PSV_SOUSCRIP_PROTO", ord = 41, wordLengths = 7)
	String getPsvSoucripProto();

	/**
	 * Gets rd label.
	 *
	 * @return the rd label
	 */
	@CSVColumnMapping(names = "RD_LABEL", ord = 42, wordLengths = 12)
	String getRdLabel();

	/**
	 * Gets od adm project code.
	 *
	 * @return the od adm project code
	 */
	@CSVColumnMapping(names = "OD_ADM_PROJECT_CODE", ord = 43, wordLengths = 15)
	String getOdAdmProjectCode();

	/**
	 * Gets od adm offer ident.
	 *
	 * @return the od adm offer ident
	 */
	@CSVColumnMapping(names = "OD_ADM_OFFER_IDENT", ord = 44, wordLengths = 15)
	String getOdAdmOfferIdent();

	/**
	 * Gets od leaser en code.
	 *
	 * @return the od leaser en code
	 */
	@CSVColumnMapping(names = "OD_LEASER_EN_CODE", ord = 45, wordLengths = 7)
	String getOdLeaserEnCode();

	/**
	 * Gets pt buyback type.
	 *
	 * @return the pt buyback type
	 */
	@CSVColumnMapping(names = "PT_BUYBACK_TYPE", ord = 46, wordLengths = 1)
	String getPtBuybackType();
}
