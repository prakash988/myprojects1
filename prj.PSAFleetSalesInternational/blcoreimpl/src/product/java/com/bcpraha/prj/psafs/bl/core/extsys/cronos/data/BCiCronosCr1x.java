package com.bcpraha.prj.psafs.bl.core.extsys.cronos.data;

import java.util.Date;

import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVColumnMapping;
import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVContainer;

/**
 * <p>
 * Title: {@link BCiCronosCr1x}
 * </p>
 * <p>
 * Description: CRONOS CR1X
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 29.01.2021 16:39
 */
@CSVContainer(autoCaptureHeader = true, fixedWordLength = true)
public interface BCiCronosCr1x extends BCiCommonCronosC39Data {

	/**
	 * Gets numcar.
	 *
	 * @return the numcar
	 */
	@CSVColumnMapping(names = "NUMCAR", ord = 8, wordLengths = 6)
	String getNumcar();

	/**
	 * Gets psv demandeur.
	 *
	 * @return the psv demandeur
	 */
	@CSVColumnMapping(names = "PSV_DEMANDEUR", ord = 9, wordLengths = 7)
	String getPsvDemandeur();

	/**
	 * Gets psv livreur.
	 *
	 * @return the psv livreur
	 */
	@CSVColumnMapping(names = "PSV_LIVREUR", ord = 10, wordLengths = 7)
	String getPsvLivreur();

	/**
	 * Gets psv bene vene.
	 *
	 * @return the psv bene vene
	 */
	@CSVColumnMapping(names = "PSV_BENE_VENE", ord = 11, wordLengths = 7)
	String getPsvBeneVene();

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
	 * Gets date liv acceptee.
	 *
	 * @return the date liv acceptee
	 */
	@CSVColumnMapping(names = "DATE_LIV_ACCEPTEE", metadata = "yyyyMMdd", ord = 14, wordLengths = 8)
	Date getDateLivAcceptee();

	/**
	 * Gets date liv prevue.
	 *
	 * @return the date liv prevue
	 */
	@CSVColumnMapping(names = "DATE_LIV_PREVUE", metadata = "yyyyMMdd", ord = 15, wordLengths = 8)
	Date getDateLivPrevue();

	/**
	 * Gets date liv annoncee.
	 *
	 * @return the date liv annoncee
	 */
	@CSVColumnMapping(names = "DATE_LIV_ANNONCEE", metadata = "yyyyMMdd", ord = 16, wordLengths = 8)
	Date getDateLivAnnoncee();

	/**
	 * Gets user creation.
	 *
	 * @return the user creation
	 */
	@CSVColumnMapping(names = "USER_CREATION", ord = 17, wordLengths = 8)
	String getUserCreation();

	/**
	 * Gets date creation.
	 *
	 * @return the date creation
	 */
	@CSVColumnMapping(names = "DATE_CREATION", metadata = "yyyyMMdd", ord = 18, wordLengths = 8)
	Date getDateCreation();

	/**
	 * Gets user modif.
	 *
	 * @return the user modif
	 */
	@CSVColumnMapping(names = "USER_MODIF", ord = 19, wordLengths = 8)
	String getUserModif();

	/**
	 * Gets date modif.
	 *
	 * @return the date modif
	 */
	@CSVColumnMapping(names = "DATE_MODIF", metadata = "yyyyMMdd", ord = 20, wordLengths = 8)
	Date getDateModif();

	/**
	 * Gets user modif titre.
	 *
	 * @return the user modif titre
	 */
	@CSVColumnMapping(names = "USER_MODIF_TITRE", ord = 21, wordLengths = 8)
	String getUserModifTitre();

	/**
	 * Gets date modif titre.
	 *
	 * @return the date modif titre
	 */
	@CSVColumnMapping(names = "DATE_MODIF_TITRE", metadata = "yyyyMMdd", ord = 22, wordLengths = 8)
	Date getDateModifTitre();

	/**
	 * Gets user annulation.
	 *
	 * @return the user annulation
	 */
	@CSVColumnMapping(names = "USER_ANNULATION", ord = 23, wordLengths = 8)
	String getUserAnnulation();

	/**
	 * Gets date annulation.
	 *
	 * @return the date annulation
	 */
	@CSVColumnMapping(names = "DATE_ANNULATION", metadata = "yyyyMMdd", ord = 24, wordLengths = 8)
	Date getDateAnnulation();

	/**
	 * Gets motif annulation.
	 *
	 * @return the motif annulation
	 */
	@CSVColumnMapping(names = "MOTIF_ANNULATION", ord = 25, wordLengths = 30)
	String getMotifAnnulation();

	/**
	 * Gets observations.
	 *
	 * @return the observations
	 */
	@CSVColumnMapping(names = "OBSERVATIONS", ord = 26, wordLengths = 50)
	String getObservations();

	/**
	 * Gets ind ve.
	 *
	 * @return the ind ve
	 */
	@CSVColumnMapping(names = "IND_VE", ord = 27, wordLengths = 1)
	String getIndVe();

	/**
	 * Gets ind exclu histo.
	 *
	 * @return the ind exclu histo
	 */
	@CSVColumnMapping(names = "IND_EXCLU_HISTO", ord = 28, wordLengths = 1)
	String getIndExcluHisto();

	/**
	 * Gets numccf.
	 *
	 * @return the numccf
	 */
	@CSVColumnMapping(names = "NUMCCF", ord = 29, wordLengths = 8)
	String getNumccf();

	/**
	 * Gets date liv ann servi.
	 *
	 * @return the date liv ann servi
	 */
	@CSVColumnMapping(names = "DATE_LIV_ANN_SERVI", metadata = "yyyyMMdd", ord = 30, wordLengths = 8)
	Date getDateLivAnnServi();

	/**
	 * Gets date servi car ccf.
	 *
	 * @return the date servi car ccf
	 */
	@CSVColumnMapping(names = "DATE_SERVI_CAR_CCF", metadata = "yyyyMMdd", ord = 31, wordLengths = 8)
	Date getDateServiCarCcf();

	/**
	 * Gets ind car reservee.
	 *
	 * @return the ind car reservee
	 */
	@CSVColumnMapping(names = "IND_CAR_RESERVEE", ord = 32, wordLengths = 1)
	String getIndCarReservee();

	/**
	 * Gets titre commande.
	 *
	 * @return the titre commande
	 */
	@CSVColumnMapping(names = "TITRE_COMMANDE", ord = 33, wordLengths = 15)
	String getTitreCommande();

	/**
	 * Gets titre servi.
	 *
	 * @return the titre servi
	 */
	@CSVColumnMapping(names = "TITRE_SERVI", ord = 34, wordLengths = 15)
	String getTitreServi();

	/**
	 * Gets gv creation.
	 *
	 * @return the gv creation
	 */
	@CSVColumnMapping(names = "GV_CREATION", ord = 35, wordLengths = 1)
	String getGvCreation();

	/**
	 * Gets alerte nongv prod.
	 *
	 * @return the alerte nongv prod
	 */
	@CSVColumnMapping(names = "ALERTE_NONGV_PROD", ord = 36, wordLengths = 1)
	String getAlerteNongvProd();

	/**
	 * Gets titre ec modif.
	 *
	 * @return the titre ec modif
	 */
	@CSVColumnMapping(names = "TITRE_EC_MODIF", ord = 37, wordLengths = 1)
	String getTitreEcModif();

	/**
	 * Gets date servi car veh.
	 *
	 * @return the date servi car veh
	 */
	@CSVColumnMapping(names = "DATE_SERVI_CAR_VEH", metadata = "yyyyMMdd", ord = 38, wordLengths = 8)
	Date getDateServiCarVeh();

	/**
	 * Gets caf servie.
	 *
	 * @return the caf servie
	 */
	@CSVColumnMapping(names = "CAF_SERVIE", ord = 39, wordLengths = 8)
	String getCafServie();

	/**
	 * Gets user modif servi.
	 *
	 * @return the user modif servi
	 */
	@CSVColumnMapping(names = "USER_MODIF_SERVI", ord = 40, wordLengths = 8)
	String getUserModifServi();

	/**
	 * Gets date modif servi.
	 *
	 * @return the date modif servi
	 */
	@CSVColumnMapping(names = "DATE_MODIF_SERVI", metadata = "yyyyMMdd", ord = 41, wordLengths = 8)
	Date getDateModifServi();

	/**
	 * Gets mode servi.
	 *
	 * @return the mode servi
	 */
	@CSVColumnMapping(names = "MODE_SERVI", ord = 42, wordLengths = 1)
	String getModeServi();

	/**
	 * Gets stock solu servi.
	 *
	 * @return the stock solu servi
	 */
	@CSVColumnMapping(names = "STOCK_SOLU_SERVI", ord = 43, wordLengths = 30)
	String getStockSoluServi();

	/**
	 * Gets servi eq secrete.
	 *
	 * @return the servi eq secrete
	 */
	@CSVColumnMapping(names = "SERVI_EQ_SECRETE", ord = 44, wordLengths = 1)
	String getServiEqSecrete();

	/**
	 * Gets ind imposer titre.
	 *
	 * @return the ind imposer titre
	 */
	@CSVColumnMapping(names = "IND_IMPOSER_TITRE", ord = 45, wordLengths = 1)
	String getIndImposerTitre();

	/**
	 * Gets ind derive servi.
	 *
	 * @return the ind derive servi
	 */
	@CSVColumnMapping(names = "IND_DERIVE_SERVI", ord = 46, wordLengths = 1)
	String getIndDeriveServi();

	/**
	 * Gets ind en bourse.
	 *
	 * @return the ind en bourse
	 */
	@CSVColumnMapping(names = "IND_EN_BOURSE", ord = 47, wordLengths = 1)
	String getIndEnBourse();

	/**
	 * Gets ind bourse auto.
	 *
	 * @return the ind bourse auto
	 */
	@CSVColumnMapping(names = "IND_BOURSE_AUTO", ord = 48, wordLengths = 1)
	String getIndBourseAuto();

	/**
	 * Gets user mise bourse.
	 *
	 * @return the user mise bourse
	 */
	@CSVColumnMapping(names = "USER_MISE_BOURSE", ord = 49, wordLengths = 8)
	String getUserMiseBourse();

	/**
	 * Gets user sortie bourse.
	 *
	 * @return the user sortie bourse
	 */
	@CSVColumnMapping(names = "USER_SORTIE_BOURSE", ord = 50, wordLengths = 8)
	String getUserSortieBourse();

	/**
	 * Gets date entree bourse.
	 *
	 * @return the date entree bourse
	 */
	@CSVColumnMapping(names = "DATE_ENTREE_BOURSE", metadata = "yyyyMMdd", ord = 51, wordLengths = 8)
	Date getDateEntreeBourse();

	/**
	 * Gets date sortie bourse.
	 *
	 * @return the date sortie bourse
	 */
	@CSVColumnMapping(names = "DATE_SORTIE_BOURSE", metadata = "yyyyMMdd", ord = 52, wordLengths = 8)
	Date getDateSortieBourse();

	/**
	 * Gets cedant.
	 *
	 * @return the cedant
	 */
	@CSVColumnMapping(names = "CEDANT", ord = 53, wordLengths = 7)
	String getCedant();

	/**
	 * Gets preneur.
	 *
	 * @return the preneur
	 */
	@CSVColumnMapping(names = "PRENEUR", ord = 54, wordLengths = 7)
	String getPreneur();

	/**
	 * Gets comment cedant.
	 *
	 * @return the comment cedant
	 */
	@CSVColumnMapping(names = "COMMENT_CEDANT", ord = 55, wordLengths = 50)
	String getCommentCedant();

	/**
	 * Gets nb demandes.
	 *
	 * @return the nb demandes
	 */
	@CSVColumnMapping(names = "NB_DEMANDES", ord = 56, wordLengths = 4)
	String getNbDemandes();

	/**
	 * Gets statut blc fin.
	 *
	 * @return the statut blc fin
	 */
	@CSVColumnMapping(names = "STATUT_BLC_FIN", ord = 57, wordLengths = 1)
	String getStatutBlcFin();

	/**
	 * Gets date blc fin.
	 *
	 * @return the date blc fin
	 */
	@CSVColumnMapping(names = "DATE_BLC_FIN", metadata = "yyyyMMdd", ord = 58, wordLengths = 8)
	Date getDateBlcFin();

	/**
	 * Gets date deblc fin.
	 *
	 * @return the date deblc fin
	 */
	@CSVColumnMapping(names = "DATE_DEBLC_FIN", metadata = "yyyyMMdd", ord = 59, wordLengths = 8)
	Date getDateDeblcFin();

	/**
	 * Gets user deblc fin.
	 *
	 * @return the user deblc fin
	 */
	@CSVColumnMapping(names = "USER_DEBLC_FIN", ord = 60, wordLengths = 8)
	String getUserDeblcFin();

	/**
	 * Gets motif deblc fin.
	 *
	 * @return the motif deblc fin
	 */
	@CSVColumnMapping(names = "MOTIF_DEBLC_FIN", ord = 61, wordLengths = 30)
	String getMotifDeblcFin();

	/**
	 * Gets comment deblc fin.
	 *
	 * @return the comment deblc fin
	 */
	@CSVColumnMapping(names = "COMMENT_DEBLC_FIN", ord = 62, wordLengths = 50)
	String getCommentDeblcFin();

	/**
	 * Gets valo.
	 *
	 * @return the valo
	 */
	@CSVColumnMapping(names = "VALO", ord = 63, wordLengths = 11)
	String getValo();

	/**
	 * Gets date valo.
	 *
	 * @return the date valo
	 */
	@CSVColumnMapping(names = "DATE_VALO", metadata = "yyyyMMdd", ord = 64, wordLengths = 8)
	Date getDateValo();

	/**
	 * Gets statut valo.
	 *
	 * @return the statut valo
	 */
	@CSVColumnMapping(names = "STATUT_VALO", ord = 65, wordLengths = 1)
	String getStatutValo();

	/**
	 * Gets ligne fin.
	 *
	 * @return the ligne fin
	 */
	@CSVColumnMapping(names = "LIGNE_FIN", ord = 66, wordLengths = 8)
	String getLigneFin();

	/**
	 * Gets code agios.
	 *
	 * @return the code agios
	 */
	@CSVColumnMapping(names = "CODE_AGIOS", ord = 67, wordLengths = 20)
	String getCodeAgios();

	/**
	 * Gets nbj agios servi.
	 *
	 * @return the nbj agios servi
	 */
	@CSVColumnMapping(names = "NBJ_AGIOS_SERVI", ord = 68, wordLengths = 3)
	String getNbjAgiosServi();

	/**
	 * Gets nbj agios facture.
	 *
	 * @return the nbj agios facture
	 */
	@CSVColumnMapping(names = "NBJ_AGIOS_FACTURE", ord = 69, wordLengths = 3)
	String getNbjAgiosFacture();

	/**
	 * Gets blc comm.
	 *
	 * @return the blc comm
	 */
	@CSVColumnMapping(names = "BLC_COMM", ord = 70, wordLengths = 1)
	String getBlcComm();

	/**
	 * Gets date blc comm.
	 *
	 * @return the date blc comm
	 */
	@CSVColumnMapping(names = "DATE_BLC_COMM", metadata = "yyyyMMdd", ord = 71, wordLengths = 8)
	Date getDateBlcComm();

	/**
	 * Gets user blc comm.
	 *
	 * @return the user blc comm
	 */
	@CSVColumnMapping(names = "USER_BLC_COMM", ord = 72, wordLengths = 8)
	String getUserBlcComm();

	/**
	 * Gets motif blc comm.
	 *
	 * @return the motif blc comm
	 */
	@CSVColumnMapping(names = "MOTIF_BLC_COMM", ord = 73, wordLengths = 30)
	String getMotifBlcComm();

	/**
	 * Gets comment blc comm.
	 *
	 * @return the comment blc comm
	 */
	@CSVColumnMapping(names = "COMMENT_BLC_COMM", ord = 74, wordLengths = 50)
	String getCommentBlcComm();

	/**
	 * Gets date prev deblc comm.
	 *
	 * @return the date prev deblc comm
	 */
	@CSVColumnMapping(names = "DATE_PREV_DEBLC_COMM", metadata = "yyyyMMdd", ord = 75, wordLengths = 8)
	Date getDatePrevDeblcComm();

	/**
	 * Gets date deblc comm.
	 *
	 * @return the date deblc comm
	 */
	@CSVColumnMapping(names = "DATE_DEBLC_COMM", metadata = "yyyyMMdd", ord = 76, wordLengths = 8)
	Date getDateDeblcComm();

	/**
	 * Gets user deblc comm.
	 *
	 * @return the user deblc comm
	 */
	@CSVColumnMapping(names = "USER_DEBLC_COMM", ord = 77, wordLengths = 8)
	String getUserDeblcComm();

	/**
	 * Gets duree deblc comm.
	 *
	 * @return the duree deblc comm
	 */
	@CSVColumnMapping(names = "DUREE_DEBLC_COMM", ord = 78, wordLengths = 4)
	String getDureeDeblcComm();

	/**
	 * Gets blc la.
	 *
	 * @return the blc la
	 */
	@CSVColumnMapping(names = "BLC_LA", ord = 79, wordLengths = 1)
	String getBlcLa();

	/**
	 * Gets date blc la.
	 *
	 * @return the date blc la
	 */
	@CSVColumnMapping(names = "DATE_BLC_LA", metadata = "yyyyMMdd", ord = 80, wordLengths = 8)
	Date getDateBlcLa();

	/**
	 * Gets date deblc la.
	 *
	 * @return the date deblc la
	 */
	@CSVColumnMapping(names = "DATE_DEBLC_LA", metadata = "yyyyMMdd", ord = 81, wordLengths = 8)
	Date getDateDeblcLa();

	/**
	 * Gets user deblc la.
	 *
	 * @return the user deblc la
	 */
	@CSVColumnMapping(names = "USER_DEBLC_LA", ord = 82, wordLengths = 8)
	String getUserDeblcLa();

	/**
	 * Gets blc eq.
	 *
	 * @return the blc eq
	 */
	@CSVColumnMapping(names = "BLC_EQ", ord = 83, wordLengths = 1)
	String getBlcEq();

	/**
	 * Gets date blc eq.
	 *
	 * @return the date blc eq
	 */
	@CSVColumnMapping(names = "DATE_BLC_EQ", metadata = "yyyyMMdd", ord = 84, wordLengths = 8)
	Date getDateBlcEq();

	/**
	 * Gets typutil car.
	 *
	 * @return the typutil car
	 */
	@CSVColumnMapping(names = "TYPUTIL_CAR", ord = 85, wordLengths = 1)
	String getTyputilCar();

	/**
	 * Gets semlacc.
	 *
	 * @return the semlacc
	 */
	@CSVColumnMapping(names = "SEMLACC", ord = 86, wordLengths = 6)
	String getSemlacc();

	/**
	 * Gets semlann.
	 *
	 * @return the semlann
	 */
	@CSVColumnMapping(names = "SEMLANN", ord = 87, wordLengths = 6)
	String getSemlann();

	/**
	 * Gets semlpre.
	 *
	 * @return the semlpre
	 */
	@CSVColumnMapping(names = "SEMLPRE", ord = 88, wordLengths = 6)
	String getSemlpre();

	/**
	 * Gets mois imput.
	 *
	 * @return the mois imput
	 */
	@CSVColumnMapping(names = "MOIS_IMPUT", ord = 89, wordLengths = 6)
	String getMoisImput();

	/**
	 * Gets date facture.
	 *
	 * @return the date facture
	 */
	@CSVColumnMapping(names = "DATE_FACTURE", metadata = "yyyyMMdd", ord = 90, wordLengths = 8)
	Date getDateFacture();

	/**
	 * Gets num facture.
	 *
	 * @return the num facture
	 */
	@CSVColumnMapping(names = "NUM_FACTURE", ord = 91, wordLengths = 50)
	String getNumFacture();

	/**
	 * Gets montant facture.
	 *
	 * @return the montant facture
	 */
	@CSVColumnMapping(names = "MONTANT_FACTURE", ord = 92, wordLengths = 11)
	String getMontantFacture();

	/**
	 * Gets date reglement.
	 *
	 * @return the date reglement
	 */
	@CSVColumnMapping(names = "DATE_REGLEMENT", metadata = "yyyyMMdd", ord = 93, wordLengths = 8)
	Date getDateReglement();

	/**
	 * Gets client souscripteur.
	 *
	 * @return the client souscripteur
	 */
	@CSVColumnMapping(names = "CLIENT_SOUSCRIPTEUR", ord = 94, wordLengths = 7)
	String getClientSouscripteur();

	/**
	 * Gets date fixe agios.
	 *
	 * @return the date fixe agios
	 */
	@CSVColumnMapping(names = "DATE_FIXE_AGIOS", metadata = "yyyyMMdd", ord = 95, wordLengths = 8)
	Date getDateFixeAgios();

	/**
	 * Gets or cust int ref.
	 *
	 * @return the or cust int ref
	 */
	@CSVColumnMapping(names = "OR_CUST_INT_REF", ord = 96, wordLengths = 22)
	String getOrCustIntRef();

	/**
	 * Gets bk label.
	 *
	 * @return the bk label
	 */
	@CSVColumnMapping(names = "BK_LABEL", ord = 97, wordLengths = 50)
	String getBkLabel();

	/**
	 * Gets bk iban.
	 *
	 * @return the bk iban
	 */
	@CSVColumnMapping(names = "BK_IBAN", ord = 98, wordLengths = 34)
	String getBkIban();

	/**
	 * Gets or tbv.
	 *
	 * @return the or tbv
	 */
	@CSVColumnMapping(names = "OR_TBV", ord = 99, wordLengths = 1)
	Boolean getOrTbv();

	/**
	 * Gets or in prog.
	 *
	 * @return the or in prog
	 */
	@CSVColumnMapping(names = "OR_IN_PROG", ord = 100, wordLengths = 1)
	Boolean getOrInProg();

	/**
	 * Gets or tbv status.
	 *
	 * @return the or tbv status
	 */
	@CSVColumnMapping(names = "OR_TBV_STATUS", ord = 101, wordLengths = 1)
	String getOrTbvStatus();

	/**
	 * Gets or tbv typ quota.
	 *
	 * @return the or tbv typ quota
	 */
	@CSVColumnMapping(names = "OR_TBV_TYP_QUOTA", ord = 102, wordLengths = 1)
	Boolean getOrTbvTypQuota();

	/**
	 * Gets or tbv typ gam ant.
	 *
	 * @return the or tbv typ gam ant
	 */
	@CSVColumnMapping(names = "OR_TBV_TYP_GAM_ANT", ord = 103, wordLengths = 1)
	Boolean getOrTbvTypGamAnt();

	/**
	 * Gets or tbv typ hors pdp.
	 *
	 * @return the or tbv typ hors pdp
	 */
	@CSVColumnMapping(names = "OR_TBV_TYP_HORS_PDP", ord = 104, wordLengths = 1)
	Boolean getOrTbvTypHorsPdp();

	/**
	 * Gets or caf quota.
	 *
	 * @return the or caf quota
	 */
	@CSVColumnMapping(names = "OR_CAF_QUOTA", ord = 105, wordLengths = 1)
	Boolean getOrCafQuota();

	/**
	 * Gets or to date.
	 *
	 * @return the or to date
	 */
	@CSVColumnMapping(names = "OR_TO_DATE", metadata = "yyyyMMdd", ord = 106, wordLengths = 1)
	Boolean getOrToDate();

	/**
	 * Gets or to date min date.
	 *
	 * @return the or to date min date
	 */
	@CSVColumnMapping(names = "OR_TO_DATE_MIN_DATE", metadata = "yyyyMMdd", ord = 107, wordLengths = 8)
	Date getOrToDateMinDate();

	/**
	 * Gets or to date min sem.
	 *
	 * @return the or to date min sem
	 */
	@CSVColumnMapping(names = "OR_TO_DATE_MIN_SEM", metadata = "YYYYww", ord = 108, wordLengths = 6)
	Date getOrToDateMinSem();

	/**
	 * Gets or to date max sem.
	 *
	 * @return the or to date max sem
	 */
	@CSVColumnMapping(names = "OR_TO_DATE_MAX_SEM", metadata = "YYYYww", ord = 109, wordLengths = 6)
	Date getOrToDateMaxSem();

	/**
	 * Gets qc qd id.
	 *
	 * @return the qc qd id
	 */
	@CSVColumnMapping(names = "QC_QD_ID", ord = 110, wordLengths = 1000)
	String getQcQdId();

}
