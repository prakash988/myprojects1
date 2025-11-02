package com.bcpraha.prj.psafs.bl.core.extsys.cronos.data;

import java.util.Date;

import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVColumnMapping;
import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVContainer;

/**
 * <p>
 * Title: {@link BCiCronosVe1x}
 * </p>
 * <p>
 * Description: CRONOS VE1X
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 28.01.2021 16:37
 */
@CSVContainer(autoCaptureHeader = true, fixedWordLength = true)
public interface BCiCronosVe1x extends BCiCommonCronosC39Data {

	/**
	 * Gets caf.
	 *
	 * @return the caf
	 */
	@CSVColumnMapping(names = "CAF", ord = 8, wordLengths = 8)
	String getCaf();

	/**
	 * Gets date annulation.
	 *
	 * @return the date annulation
	 */
	@CSVColumnMapping(names = "DATE_ANNULATION", metadata = "yyyyMMdd", ord = 9, wordLengths = 8)
	Date getDateAnnulation();

	/**
	 * Gets car.
	 *
	 * @return the car
	 */
	@CSVColumnMapping(names = "CAR", ord = 10, wordLengths = 6)
	String getCar();

	/**
	 * Gets vin.
	 *
	 * @return the vin
	 */
	@CSVColumnMapping(names = "VIN", ord = 11, wordLengths = 17)
	String getVin();

	/**
	 * Gets pos log.
	 *
	 * @return the pos log
	 */
	@CSVColumnMapping(names = "POS_LOG", ord = 12, wordLengths = 3)
	String getPosLog();

	/**
	 * Gets pos log simpl.
	 *
	 * @return the pos log simpl
	 */
	@CSVColumnMapping(names = "POS_LOG_SIMPL", ord = 13, wordLengths = 2)
	String getPosLogSimpl();

	/**
	 * Gets titre.
	 *
	 * @return the titre
	 */
	@CSVColumnMapping(names = "TITRE", ord = 14, wordLengths = 15)
	String getTitre();

	/**
	 * Gets titre ec modif.
	 *
	 * @return the titre ec modif
	 */
	@CSVColumnMapping(names = "TITRE_EC_MODIF", ord = 15, wordLengths = 1)
	String getTitreEcModif();

	/**
	 * Gets ref loc.
	 *
	 * @return the ref loc
	 */
	@CSVColumnMapping(names = "REF_LOC", ord = 16, wordLengths = 10)
	String getRefLoc();

	/**
	 * Gets nre.
	 *
	 * @return the nre
	 */
	@CSVColumnMapping(names = "NRE", ord = 17, wordLengths = 20)
	String getNre();

	/**
	 * Gets attributs gestion.
	 *
	 * @return the attributs gestion
	 */
	@CSVColumnMapping(names = "ATTRIBUTS_GESTION", ord = 18, wordLengths = 350)
	String getAttributsGestion();

	/**
	 * Gets num moteur.
	 *
	 * @return the num moteur
	 */
	@CSVColumnMapping(names = "NUM_MOTEUR", ord = 19, wordLengths = 11)
	String getNumMoteur();

	/**
	 * Gets homologue.
	 *
	 * @return the homologue
	 */
	@CSVColumnMapping(names = "HOMOLOGUE", ord = 20, wordLengths = 1)
	String getHomologue();

	/**
	 * Gets contremarque.
	 *
	 * @return the contremarque
	 */
	@CSVColumnMapping(names = "CONTREMARQUE", ord = 21, wordLengths = 5)
	String getContremarque();

	/**
	 * Gets service resp.
	 *
	 * @return the service resp
	 */
	@CSVColumnMapping(names = "SERVICE_RESP", ord = 22, wordLengths = 7)
	String getServiceResp();

	/**
	 * Gets periode imputation.
	 *
	 * @return the periode imputation
	 */
	@CSVColumnMapping(names = "PERIODE_IMPUTATION", ord = 23, wordLengths = 8)
	String getPeriodeImputation();

	/**
	 * Gets up.
	 *
	 * @return the up
	 */
	@CSVColumnMapping(names = "UP", ord = 24, wordLengths = 2)
	String getUp();

	/**
	 * Gets crise.
	 *
	 * @return the crise
	 */
	@CSVColumnMapping(names = "CRISE", ord = 25, wordLengths = 1)
	String getCrise();

	/**
	 * Gets date prev extr.
	 *
	 * @return the date prev extr
	 */
	@CSVColumnMapping(names = "DATE_PREV_EXTR", metadata = "yyyyMMdd", ord = 26, wordLengths = 8)
	Date getDatePrevExtr();

	/**
	 * Gets date extr.
	 *
	 * @return the date extr
	 */
	@CSVColumnMapping(names = "DATE_EXTR", metadata = "yyyyMMdd", ord = 27, wordLengths = 8)
	Date getDateExtr();

	/**
	 * Gets date prev rep.
	 *
	 * @return the date prev rep
	 */
	@CSVColumnMapping(names = "DATE_PREV_REP", metadata = "yyyyMMdd", ord = 28, wordLengths = 8)
	Date getDatePrevRep();

	/**
	 * Gets date rep.
	 *
	 * @return the date rep
	 */
	@CSVColumnMapping(names = "DATE_REP", metadata = "yyyyMMdd", ord = 29, wordLengths = 8)
	Date getDateRep();

	/**
	 * Gets date efer.
	 *
	 * @return the date efer
	 */
	@CSVColumnMapping(names = "DATE_EFER", metadata = "yyyyMMdd", ord = 30, wordLengths = 8)
	Date getDateEfer();

	/**
	 * Gets date smon.
	 *
	 * @return the date smon
	 */
	@CSVColumnMapping(names = "DATE_SMON", metadata = "yyyyMMdd", ord = 31, wordLengths = 8)
	Date getDateSmon();

	/**
	 * Gets date prod.
	 *
	 * @return the date prod
	 */
	@CSVColumnMapping(names = "DATE_PROD", metadata = "yyyyMMdd", ord = 32, wordLengths = 8)
	Date getDateProd();

	/**
	 * Gets ano carter.
	 *
	 * @return the ano carter
	 */
	@CSVColumnMapping(names = "ANO_CARTER", ord = 33, wordLengths = 5)
	String getAnoCarter();

	/**
	 * Gets date ecom prev.
	 *
	 * @return the date ecom prev
	 */
	@CSVColumnMapping(names = "DATE_ECOM_PREV", metadata = "yyyyMMdd", ord = 34, wordLengths = 8)
	Date getDateEcomPrev();

	/**
	 * Gets date ecom.
	 *
	 * @return the date ecom
	 */
	@CSVColumnMapping(names = "DATE_ECOM", metadata = "yyyyMMdd", ord = 35, wordLengths = 8)
	Date getDateEcom();

	/**
	 * Gets date prev mad pays.
	 *
	 * @return the date prev mad pays
	 */
	@CSVColumnMapping(names = "DATE_PREV_MAD_PAYS", metadata = "yyyyMMdd", ord = 36, wordLengths = 8)
	Date getDatePrevMadPays();

	/**
	 * Gets date mad pays.
	 *
	 * @return the date mad pays
	 */
	@CSVColumnMapping(names = "DATE_MAD_PAYS", metadata = "yyyyMMdd", ord = 37, wordLengths = 8)
	Date getDateMadPays();

	/**
	 * Gets exp directe.
	 *
	 * @return the exp directe
	 */
	@CSVColumnMapping(names = "EXP_DIRECTE", metadata = "yyyyMMdd", ord = 38, wordLengths = 1)
	String getExpDirecte();

	/**
	 * Gets date arrivee parc.
	 *
	 * @return the date arrivee parc
	 */
	@CSVColumnMapping(names = "DATE_ARRIVEE_PARC", metadata = "yyyyMMdd", ord = 39, wordLengths = 8)
	Date getDateArriveeParc();

	/**
	 * Gets parc.
	 *
	 * @return the parc
	 */
	@CSVColumnMapping(names = "PARC", ord = 40, wordLengths = 9)
	String getParc();

	/**
	 * Gets avarie.
	 *
	 * @return the avarie
	 */
	@CSVColumnMapping(names = "AVARIE", ord = 41, wordLengths = 1)
	String getAvarie();

	/**
	 * Gets date sortie parc.
	 *
	 * @return the date sortie parc
	 */
	@CSVColumnMapping(names = "DATE_SORTIE_PARC", metadata = "yyyyMMdd", ord = 42, wordLengths = 8)
	Date getDateSortieParc();

	/**
	 * Gets transport hors zone.
	 *
	 * @return the transport hors zone
	 */
	@CSVColumnMapping(names = "TRANSPORT_HORS_ZONE", ord = 43, wordLengths = 1)
	String getTransportHorsZone();

	/**
	 * Gets date aad prev.
	 *
	 * @return the date aad prev
	 */
	@CSVColumnMapping(names = "DATE_AAD_PREV", metadata = "yyyyMMdd", ord = 44, wordLengths = 8)
	Date getDateAadPrev();

	/**
	 * Gets date aad t.
	 *
	 * @return the date aad t
	 */
	@CSVColumnMapping(names = "DATE_AAD_T", metadata = "yyyyMMdd", ord = 45, wordLengths = 8)
	Date getDateAadT();

	/**
	 * Gets lieu aad t psv.
	 *
	 * @return the lieu aad t psv
	 */
	@CSVColumnMapping(names = "LIEU_AAD_T_PSV", ord = 46, wordLengths = 7)
	String getLieuAadTPsv();

	/**
	 * Gets lieu aad t occu.
	 *
	 * @return the lieu aad t occu
	 */
	@CSVColumnMapping(names = "LIEU_AAD_T_OCCU", ord = 47, wordLengths = 2)
	String getLieuAadTOccu();

	/**
	 * Gets avarie aad t.
	 *
	 * @return the avarie aad t
	 */
	@CSVColumnMapping(names = "AVARIE_AAD_T", ord = 48, wordLengths = 1)
	String getAvarieAadT();

	/**
	 * Gets reserve aad t.
	 *
	 * @return the reserve aad t
	 */
	@CSVColumnMapping(names = "RESERVE_AAD_T", ord = 49, wordLengths = 1)
	String getReserveAadT();

	/**
	 * Gets date aad c.
	 *
	 * @return the date aad c
	 */
	@CSVColumnMapping(names = "DATE_AAD_C", metadata = "yyyyMMdd", ord = 50, wordLengths = 8)
	Date getDateAadC();

	/**
	 * Gets lieu aad c psv.
	 *
	 * @return the lieu aad c psv
	 */
	@CSVColumnMapping(names = "LIEU_AAD_C_PSV", ord = 51, wordLengths = 7)
	String getLieuAadCPsv();

	/**
	 * Gets lieu aad c occu.
	 *
	 * @return the lieu aad c occu
	 */
	@CSVColumnMapping(names = "LIEU_AAD_C_OCCU", ord = 52, wordLengths = 2)
	String getLieuAadCOccu();

	/**
	 * Gets avarie aad c.
	 *
	 * @return the avarie aad c
	 */
	@CSVColumnMapping(names = "AVARIE_AAD_C", ord = 53, wordLengths = 1)
	String getAvarieAadC();

	/**
	 * Gets reserve aad c.
	 *
	 * @return the reserve aad c
	 */
	@CSVColumnMapping(names = "RESERVE_AAD_C", ord = 54, wordLengths = 1)
	String getReserveAadC();

	/**
	 * Gets code agios.
	 *
	 * @return the code agios
	 */
	@CSVColumnMapping(names = "CODE_AGIOS", ord = 55, wordLengths = 20)
	String getCodeAgios();

	/**
	 * Gets filler.
	 *
	 * @return the filler
	 */
	@CSVColumnMapping(names = "FILLER", ord = 56, wordLengths = 50)
	String getFiller();

	/**
	 * Gets filler 1.
	 *
	 * @return the filler 1
	 */
	@CSVColumnMapping(names = "FILLER1", ord = 57, wordLengths = 3)
	String getFiller1();

	/**
	 * Gets sd.
	 *
	 * @return the sd
	 */
	@CSVColumnMapping(names = "SD", ord = 58, wordLengths = 10)
	String getSd();

	/**
	 * Gets date entree sd.
	 *
	 * @return the date entree sd
	 */
	@CSVColumnMapping(names = "DATE_ENTREE_SD", metadata = "yyyyMMdd", ord = 59, wordLengths = 8)
	Date getDateEntreeSd();

	/**
	 * Gets code reserve.
	 *
	 * @return the code reserve
	 */
	@CSVColumnMapping(names = "CODE_RESERVE", ord = 60, wordLengths = 3)
	String getCodeReserve();

	/**
	 * Gets date modif reserve.
	 *
	 * @return the date modif reserve
	 */
	@CSVColumnMapping(names = "DATE_MODIF_RESERVE", metadata = "yyyyMMdd", ord = 61, wordLengths = 8)
	Date getDateModifReserve();

	/**
	 * Gets desc mise en sd.
	 *
	 * @return the desc mise en sd
	 */
	@CSVColumnMapping(names = "DESC_MISE_EN_SD", ord = 62, wordLengths = 50)
	String getDescMiseEnSd();

	/**
	 * Gets filler 2.
	 *
	 * @return the filler 2
	 */
	@CSVColumnMapping(names = "FILLER2", ord = 63, wordLengths = 1)
	String getFiller2();

	/**
	 * Gets blc qual.
	 *
	 * @return the blc qual
	 */
	@CSVColumnMapping(names = "BLC_QUAL", ord = 64, wordLengths = 1)
	String getBlcQual();

	/**
	 * Gets num dossier qual.
	 *
	 * @return the num dossier qual
	 */
	@CSVColumnMapping(names = "NUM_DOSSIER_QUAL", ord = 65, wordLengths = 5)
	String getNumDossierQual();

	/**
	 * Gets date prev deblc qual.
	 *
	 * @return the date prev deblc qual
	 */
	@CSVColumnMapping(names = "DATE_PREV_DEBLC_QUAL", metadata = "yyyyMMdd", ord = 66, wordLengths = 8)
	Date getDatePrevDeblcQual();

	/**
	 * Gets date deblc qual.
	 *
	 * @return the date deblc qual
	 */
	@CSVColumnMapping(names = "DATE_DEBLC_QUAL", metadata = "yyyyMMdd", ord = 67, wordLengths = 8)
	Date getDateDeblcQual();

	/**
	 * Gets date oe 2.
	 *
	 * @return the date oe 2
	 */
	@CSVColumnMapping(names = "DATE_OE2", metadata = "yyyyMMdd", ord = 68, wordLengths = 8)
	Date getDateOe2();

	/**
	 * Gets oe 1 fige.
	 *
	 * @return the oe 1 fige
	 */
	@CSVColumnMapping(names = "OE1_FIGE", ord = 69, wordLengths = 1)
	String getOe1Fige();

	/**
	 * Gets oe 2 fige.
	 *
	 * @return the oe 2 fige
	 */
	@CSVColumnMapping(names = "OE2_FIGE", ord = 70, wordLengths = 1)
	String getOe2Fige();

	/**
	 * Gets date mad pdv.
	 *
	 * @return the date mad pdv
	 */
	@CSVColumnMapping(names = "DATE_MAD_PDV", metadata = "yyyyMMdd", ord = 71, wordLengths = 8)
	Date getDateMadPdv();

	/**
	 * Gets ind ad oe 2 non vn.
	 *
	 * @return the ind ad oe 2 non vn
	 */
	@CSVColumnMapping(names = "IND_AD_OE2_NON_VN", ord = 72, wordLengths = 1)
	String getIndAdOe2NonVn();

	/**
	 * Gets date prev pk stock.
	 *
	 * @return the date prev pk stock
	 */
	@CSVColumnMapping(names = "DATE_PREV_PK_STOCK", metadata = "yyyyMMdd", ord = 73, wordLengths = 8)
	Date getDatePrevPkStock();

	/**
	 * Gets parc stock.
	 *
	 * @return the parc stock
	 */
	@CSVColumnMapping(names = "PARC_STOCK", ord = 74, wordLengths = 9)
	String getParcStock();

	/**
	 * Gets date arr pk stock.
	 *
	 * @return the date arr pk stock
	 */
	@CSVColumnMapping(names = "DATE_ARR_PK_STOCK", metadata = "yyyyMMdd", ord = 75, wordLengths = 8)
	Date getDateArrPkStock();

	/**
	 * Gets date call off.
	 *
	 * @return the date call off
	 */
	@CSVColumnMapping(names = "DATE_CALL_OFF", metadata = "yyyyMMdd", ord = 76, wordLengths = 8)
	Date getDateCallOff();

	/**
	 * Gets user call off.
	 *
	 * @return the user call off
	 */
	@CSVColumnMapping(names = "USER_CALL_OFF", ord = 77, wordLengths = 8)
	String getUserCallOff();

	/**
	 * Gets oe 3 fige.
	 *
	 * @return the oe 3 fige
	 */
	@CSVColumnMapping(names = "OE3_FIGE", ord = 78, wordLengths = 1)
	String getOe3Fige();

	/**
	 * Gets date modif call off.
	 *
	 * @return the date modif call off
	 */
	@CSVColumnMapping(names = "DATE_MODIF_CALL_OFF", metadata = "yyyyMMdd", ord = 79, wordLengths = 8)
	Date getDateModifCallOff();

	/**
	 * Gets user modif call off.
	 *
	 * @return the user modif call off
	 */
	@CSVColumnMapping(names = "USER_MODIF_CALL_OFF", ord = 80, wordLengths = 8)
	String getUserModifCallOff();

	/**
	 * Gets date arrivee souh.
	 *
	 * @return the date arrivee souh
	 */
	@CSVColumnMapping(names = "DATE_ARRIVEE_SOUH", metadata = "yyyyMMdd", ord = 81, wordLengths = 8)
	Date getDateArriveeSouh();

	/**
	 * Gets date sortie pk stock.
	 *
	 * @return the date sortie pk stock
	 */
	@CSVColumnMapping(names = "DATE_SORTIE_PK_STOCK", metadata = "yyyyMMdd", ord = 82, wordLengths = 8)
	Date getDateSortiePkStock();

	/**
	 * Gets ad liv souh psv.
	 *
	 * @return the ad liv souh psv
	 */
	@CSVColumnMapping(names = "AD_LIV_SOUH_PSV", ord = 83, wordLengths = 7)
	String getAdLivSouhPsv();

	/**
	 * Gets ad liv souh occu.
	 *
	 * @return the ad liv souh occu
	 */
	@CSVColumnMapping(names = "AD_LIV_SOUH_OCCU", ord = 84, wordLengths = 2)
	String getAdLivSouhOccu();

	/**
	 * Gets ind ad oe 3 non vn.
	 *
	 * @return the ind ad oe 3 non vn
	 */
	@CSVColumnMapping(names = "IND_AD_OE3_NON_VN", ord = 85, wordLengths = 1)
	String getIndAdOe3NonVn();

	/**
	 * Gets date vente.
	 *
	 * @return the date vente
	 */
	@CSVColumnMapping(names = "DATE_VENTE", metadata = "yyyyMMdd", ord = 86, wordLengths = 8)
	Date getDateVente();

	/**
	 * Gets date annul vente.
	 *
	 * @return the date annul vente
	 */
	@CSVColumnMapping(names = "DATE_ANNUL_VENTE", metadata = "yyyyMMdd", ord = 87, wordLengths = 8)
	Date getDateAnnulVente();

	/**
	 * Gets ddg.
	 *
	 * @return the ddg
	 */
	@CSVColumnMapping(names = "DDG", metadata = "yyyyMMdd", ord = 88, wordLengths = 8)
	Date getDdg();

	/**
	 * Gets date immat.
	 *
	 * @return the date immat
	 */
	@CSVColumnMapping(names = "DATE_IMMAT", metadata = "yyyyMMdd", ord = 89, wordLengths = 8)
	Date getDateImmat();

	/**
	 * Gets num immat.
	 *
	 * @return the num immat
	 */
	@CSVColumnMapping(names = "NUM_IMMAT", ord = 90, wordLengths = 10)
	String getNumImmat();

	/**
	 * Gets date decla revente.
	 *
	 * @return the date decla revente
	 */
	@CSVColumnMapping(names = "DATE_DECLA_REVENTE", metadata = "yyyyMMdd", ord = 91, wordLengths = 8)
	Date getDateDeclaRevente();

	/**
	 * Gets date revente.
	 *
	 * @return the date revente
	 */
	@CSVColumnMapping(names = "DATE_REVENTE", metadata = "yyyyMMdd", ord = 92, wordLengths = 8)
	Date getDateRevente();

	/**
	 * Gets num immat vo.
	 *
	 * @return the num immat vo
	 */
	@CSVColumnMapping(names = "NUM_IMMAT_VO", ord = 93, wordLengths = 10)
	String getNumImmatVo();

	/**
	 * Gets date immat vo.
	 *
	 * @return the date immat vo
	 */
	@CSVColumnMapping(names = "DATE_IMMAT_VO", metadata = "yyyyMMdd", ord = 94, wordLengths = 8)
	Date getDateImmatVo();

	/**
	 * Gets date annul revente.
	 *
	 * @return the date annul revente
	 */
	@CSVColumnMapping(names = "DATE_ANNUL_REVENTE", metadata = "yyyyMMdd", ord = 95, wordLengths = 8)
	Date getDateAnnulRevente();

	/**
	 * Gets statut caf.
	 *
	 * @return the statut caf
	 */
	@CSVColumnMapping(names = "STATUT_CAF", ord = 96, wordLengths = 1)
	String getStatutCaf();

	/**
	 * Gets statut vin.
	 *
	 * @return the statut vin
	 */
	@CSVColumnMapping(names = "STATUT_VIN", ord = 97, wordLengths = 1)
	String getStatutVin();

	/**
	 * Gets inddemo.
	 *
	 * @return the inddemo
	 */
	@CSVColumnMapping(names = "INDDEMO", ord = 98, wordLengths = 1)
	String getInddemo();

	/**
	 * Gets topvead.
	 *
	 * @return the topvead
	 */
	@CSVColumnMapping(names = "TOPVEAD", ord = 99, wordLengths = 2)
	String getTopvead();

	/**
	 * Gets ve sale reg date.
	 *
	 * @return the ve sale reg date
	 */
	@CSVColumnMapping(names = "VE_SALE_REG_DATE", metadata = "yyyyMMdd", ord = 100, wordLengths = 8)
	Date getVeSaleRegDate();

	/**
	 * Gets ve sale reg number.
	 *
	 * @return the ve sale reg number
	 */
	@CSVColumnMapping(names = "VE_SALE_REG_NUMBER", ord = 101, wordLengths = 10)
	String getVeSaleRegNumber();

	/**
	 * Gets wty start dt auto.
	 *
	 * @return the wty start dt auto
	 */
	@CSVColumnMapping(names = "WTY_START_DT_AUTO", ord = 102, wordLengths = 1)
	String getWtyStartDtAuto();

}
