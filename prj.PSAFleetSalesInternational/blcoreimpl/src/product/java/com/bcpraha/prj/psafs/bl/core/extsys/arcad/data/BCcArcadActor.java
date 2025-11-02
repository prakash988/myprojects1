package com.bcpraha.prj.psafs.bl.core.extsys.arcad.data;

import java.util.Date;

import com.bcpraha.prj.psafs.bl.core.extsys.common.csv.BCiDataFiller;

/**
 * <p>
 * Title: {@link BCcArcadActor}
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
 * @date 09.10.2020 15:14
 */
public class BCcArcadActor implements BCiArcadActor {

	private String codeActeur;
	private String codeFiscal;
	private String codePays;
	private String codePaysI;
	private String codePaysPrinc;
	private String codePostalPrinc;
	private Date dateCreAmont;
	private Date dateDebApv;
	private Date dateDebPr;
	private Date dateDebVn;
	private Date dateDebVo;
	private Date dateFinApv;
	private Date dateFinPr;
	private Date dateFinVn;
	private Date dateFinVo;
	private Date datePerteApv;
	private Date datePertePr;
	private Date datePerteVn;
	private Date datePerteVo;
	private Date dateRes;
	private String emailPrinc;
	private String faxPrinc;
	private BCiDataFiller filler1;
	private BCiDataFiller filler10;
	private BCiDataFiller filler11;
	private BCiDataFiller filler12;
	private BCiDataFiller filler13;
	private BCiDataFiller filler2;
	private BCiDataFiller filler3;
	private BCiDataFiller filler4;
	private BCiDataFiller filler5;
	private BCiDataFiller filler6;
	private BCiDataFiller filler7;
	private BCiDataFiller filler8;
	private BCiDataFiller filler9;
	private String frrBrsNumber;
	private Boolean indApv;
	private Boolean indPr;
	private Boolean indVn;
	private Boolean indVo;
	private String languePrinc;
	private String libPaysPrinc;
	private String lieuPrinc;
	private String marque;
	private String motDirecteur;
	private String nomCommercial;
	private String numSiren;
	private String provPrinc;
	private String raisonSociale;
	private String refTypeActeur;
	private String respPrinc;
	private String ruePrinc;
	private String telPrinc;
	private String villePrinc;
	private String refTypeActeurCible;
	private BCiDataFiller filler14;
	private Boolean indVl;
	private Boolean indApvl;
	private Date dateDebVl;
	private Date dateFinVl;
	private Date dateDebApvl;
	private Date dateFinApvl;
	private Date datePerteVl;
	private Date datePerteApvl;

	@Override
	public BCiDataFiller getFiller13() {
		return filler13;
	}

	/**
	 * Sets filler 13.
	 *
	 * @param aFiller13 filler 13
	 */
	public void setFiller13(BCiDataFiller aFiller13) {
		filler13 = aFiller13;
	}

	@Override
	public String getRefTypeActeurCible() {
		return refTypeActeurCible;
	}

	/**
	 * Sets ref type acteur cible.
	 *
	 * @param aRefTypeActeurCible ref type acteur cible
	 */
	public void setRefTypeActeurCible(String aRefTypeActeurCible) {
		refTypeActeurCible = aRefTypeActeurCible;
	}

	/**
	 * @return the codeActeur
	 */
	@Override
	public String getCodeActeur() {
		return codeActeur;
	}

	/**
	 * Sets code acteur.
	 *
	 * @param aCodeActeur the codeActeur
	 */
	public void setCodeActeur(String aCodeActeur) {
		codeActeur = aCodeActeur;
	}

	/**
	 * @return the codeFiscal
	 */
	@Override
	public String getCodeFiscal() {
		return codeFiscal;
	}

	/**
	 * Sets code fiscal.
	 *
	 * @param aCodeFiscal the codeFiscal
	 */
	public void setCodeFiscal(String aCodeFiscal) {
		codeFiscal = aCodeFiscal;
	}

	/**
	 * @return the codePays
	 */
	@Override
	public String getCodePays() {
		return codePays;
	}

	/**
	 * Sets code pays.
	 *
	 * @param aCodePays the codePays
	 */
	public void setCodePays(String aCodePays) {
		codePays = aCodePays;
	}

	/**
	 * @return the codePaysI
	 */
	@Override
	public String getCodePaysI() {
		return codePaysI;
	}

	/**
	 * Sets code pays i.
	 *
	 * @param aCodePaysI the codePaysI
	 */
	public void setCodePaysI(String aCodePaysI) {
		codePaysI = aCodePaysI;
	}

	/**
	 * @return the codePaysPrinc
	 */
	@Override
	public String getCodePaysPrinc() {
		return codePaysPrinc;
	}

	/**
	 * Sets code pays princ.
	 *
	 * @param aCodePaysPrinc the codePaysPrinc
	 */
	public void setCodePaysPrinc(String aCodePaysPrinc) {
		codePaysPrinc = aCodePaysPrinc;
	}

	/**
	 * @return the codePostalPrinc
	 */
	@Override
	public String getCodePostalPrinc() {
		return codePostalPrinc;
	}

	/**
	 * Sets code postal princ.
	 *
	 * @param aCodePostalPrinc the codePostalPrinc
	 */
	public void setCodePostalPrinc(String aCodePostalPrinc) {
		codePostalPrinc = aCodePostalPrinc;
	}

	/**
	 * @return the dateCreAmont
	 */
	@Override
	public Date getDateCreAmont() {
		return dateCreAmont;
	}

	/**
	 * Sets date cre amont.
	 *
	 * @param aDateCreAmont the dateCreAmont
	 */
	public void setDateCreAmont(Date aDateCreAmont) {
		dateCreAmont = aDateCreAmont;
	}

	/**
	 * @return the dateDebApv
	 */
	@Override
	public Date getDateDebApv() {
		return dateDebApv;
	}

	/**
	 * Sets date deb apv.
	 *
	 * @param aDateDebApv the dateDebApv
	 */
	public void setDateDebApv(Date aDateDebApv) {
		dateDebApv = aDateDebApv;
	}

	/**
	 * @return the dateDebPr
	 */
	@Override
	public Date getDateDebPr() {
		return dateDebPr;
	}

	/**
	 * Sets date deb pr.
	 *
	 * @param aDateDebPr the dateDebPr
	 */
	public void setDateDebPr(Date aDateDebPr) {
		dateDebPr = aDateDebPr;
	}

	/**
	 * @return the dateDebVn
	 */
	@Override
	public Date getDateDebVn() {
		return dateDebVn;
	}

	/**
	 * Sets date deb vn.
	 *
	 * @param aDateDebVn the dateDebVn
	 */
	public void setDateDebVn(Date aDateDebVn) {
		dateDebVn = aDateDebVn;
	}

	/**
	 * @return the dateDebVo
	 */
	@Override
	public Date getDateDebVo() {
		return dateDebVo;
	}

	/**
	 * Sets date deb vo.
	 *
	 * @param aDateDebVo the dateDebVo
	 */
	public void setDateDebVo(Date aDateDebVo) {
		dateDebVo = aDateDebVo;
	}

	/**
	 * @return the dateFinApv
	 */
	@Override
	public Date getDateFinApv() {
		return dateFinApv;
	}

	/**
	 * Sets date fin apv.
	 *
	 * @param aDateFinApv the dateFinApv
	 */
	public void setDateFinApv(Date aDateFinApv) {
		dateFinApv = aDateFinApv;
	}

	/**
	 * @return the dateFinPr
	 */
	@Override
	public Date getDateFinPr() {
		return dateFinPr;
	}

	/**
	 * Sets date fin pr.
	 *
	 * @param aDateFinPr the dateFinPr
	 */
	public void setDateFinPr(Date aDateFinPr) {
		dateFinPr = aDateFinPr;
	}

	/**
	 * @return the dateFinVn
	 */
	@Override
	public Date getDateFinVn() {
		return dateFinVn;
	}

	/**
	 * Sets date fin vn.
	 *
	 * @param aDateFinVn the dateFinVn
	 */
	public void setDateFinVn(Date aDateFinVn) {
		dateFinVn = aDateFinVn;
	}

	/**
	 * @return the dateFinVo
	 */
	@Override
	public Date getDateFinVo() {
		return dateFinVo;
	}

	/**
	 * Sets date fin vo.
	 *
	 * @param aDateFinVo the dateFinVo
	 */
	public void setDateFinVo(Date aDateFinVo) {
		dateFinVo = aDateFinVo;
	}

	/**
	 * @return the datePerteApv
	 */
	@Override
	public Date getDatePerteApv() {
		return datePerteApv;
	}

	/**
	 * Sets date perte apv.
	 *
	 * @param aDatePerteApv the datePerteApv
	 */
	public void setDatePerteApv(Date aDatePerteApv) {
		datePerteApv = aDatePerteApv;
	}

	/**
	 * @return the datePertePr
	 */
	@Override
	public Date getDatePertePr() {
		return datePertePr;
	}

	/**
	 * Sets date perte pr.
	 *
	 * @param aDatePertePr the datePertePr
	 */
	public void setDatePertePr(Date aDatePertePr) {
		datePertePr = aDatePertePr;
	}

	/**
	 * @return the datePerteVn
	 */
	@Override
	public Date getDatePerteVn() {
		return datePerteVn;
	}

	/**
	 * Sets date perte vn.
	 *
	 * @param aDatePerteVn the datePerteVn
	 */
	public void setDatePerteVn(Date aDatePerteVn) {
		datePerteVn = aDatePerteVn;
	}

	/**
	 * @return the datePerteVo
	 */
	@Override
	public Date getDatePerteVo() {
		return datePerteVo;
	}

	/**
	 * Sets date perte vo.
	 *
	 * @param aDatePerteVo the datePerteVo
	 */
	public void setDatePerteVo(Date aDatePerteVo) {
		datePerteVo = aDatePerteVo;
	}

	/**
	 * @return the dateRes
	 */
	@Override
	public Date getDateRes() {
		return dateRes;
	}

	/**
	 * Sets date res.
	 *
	 * @param aDateRes the dateRes
	 */
	public void setDateRes(Date aDateRes) {
		dateRes = aDateRes;
	}

	/**
	 * @return the emailPrinc
	 */
	@Override
	public String getEmailPrinc() {
		return emailPrinc;
	}

	/**
	 * Sets email princ.
	 *
	 * @param aEmailPrinc the emailPrinc
	 */
	public void setEmailPrinc(String aEmailPrinc) {
		emailPrinc = aEmailPrinc;
	}

	/**
	 * @return the faxPrinc
	 */
	@Override
	public String getFaxPrinc() {
		return faxPrinc;
	}

	/**
	 * Sets fax princ.
	 *
	 * @param aFaxPrinc the faxPrinc
	 */
	public void setFaxPrinc(String aFaxPrinc) {
		faxPrinc = aFaxPrinc;
	}

	/**
	 * @return the filler1
	 */
	@Override
	public BCiDataFiller getFiller1() {
		return filler1;
	}

	/**
	 * Sets filler 1.
	 *
	 * @param aFiller1 the filler1
	 */
	public void setFiller1(BCiDataFiller aFiller1) {
		filler1 = aFiller1;
	}

	/**
	 * @return the filler10
	 */
	@Override
	public BCiDataFiller getFiller10() {
		return filler10;
	}

	/**
	 * Sets filler 10.
	 *
	 * @param aFiller10 the filler10
	 */
	public void setFiller10(BCiDataFiller aFiller10) {
		filler10 = aFiller10;
	}

	/**
	 * @return the filler11
	 */
	@Override
	public BCiDataFiller getFiller11() {
		return filler11;
	}

	/**
	 * Sets filler 11.
	 *
	 * @param aFiller11 the filler11
	 */
	public void setFiller11(BCiDataFiller aFiller11) {
		filler11 = aFiller11;
	}

	/**
	 * @return the filler12
	 */
	@Override
	public BCiDataFiller getFiller12() {
		return filler12;
	}

	/**
	 * Sets filler 12.
	 *
	 * @param aFiller12 the filler12
	 */
	public void setFiller12(BCiDataFiller aFiller12) {
		filler12 = aFiller12;
	}

	/**
	 * @return the filler2
	 */
	@Override
	public BCiDataFiller getFiller2() {
		return filler2;
	}

	/**
	 * Sets filler 2.
	 *
	 * @param aFiller2 the filler2
	 */
	public void setFiller2(BCiDataFiller aFiller2) {
		filler2 = aFiller2;
	}

	/**
	 * @return the filler3
	 */
	@Override
	public BCiDataFiller getFiller3() {
		return filler3;
	}

	/**
	 * Sets filler 3.
	 *
	 * @param aFiller3 the filler3
	 */
	public void setFiller3(BCiDataFiller aFiller3) {
		filler3 = aFiller3;
	}

	/**
	 * @return the filler4
	 */
	@Override
	public BCiDataFiller getFiller4() {
		return filler4;
	}

	/**
	 * Sets filler 4.
	 *
	 * @param aFiller4 the filler4
	 */
	public void setFiller4(BCiDataFiller aFiller4) {
		filler4 = aFiller4;
	}

	/**
	 * @return the filler5
	 */
	@Override
	public BCiDataFiller getFiller5() {
		return filler5;
	}

	/**
	 * Sets filler 5.
	 *
	 * @param aFiller5 the filler5
	 */
	public void setFiller5(BCiDataFiller aFiller5) {
		filler5 = aFiller5;
	}

	/**
	 * @return the filler6
	 */
	@Override
	public BCiDataFiller getFiller6() {
		return filler6;
	}

	/**
	 * Sets filler 6.
	 *
	 * @param aFiller6 the filler6
	 */
	public void setFiller6(BCiDataFiller aFiller6) {
		filler6 = aFiller6;
	}

	/**
	 * @return the filler7
	 */
	@Override
	public BCiDataFiller getFiller7() {
		return filler7;
	}

	/**
	 * Sets filler 7.
	 *
	 * @param aFiller7 the filler7
	 */
	public void setFiller7(BCiDataFiller aFiller7) {
		filler7 = aFiller7;
	}

	/**
	 * @return the filler8
	 */
	@Override
	public BCiDataFiller getFiller8() {
		return filler8;
	}

	/**
	 * Sets filler 8.
	 *
	 * @param aFiller8 the filler8
	 */
	public void setFiller8(BCiDataFiller aFiller8) {
		filler8 = aFiller8;
	}

	/**
	 * @return the filler9
	 */
	@Override
	public BCiDataFiller getFiller9() {
		return filler9;
	}

	/**
	 * Sets filler 9.
	 *
	 * @param aFiller9 the filler9
	 */
	public void setFiller9(BCiDataFiller aFiller9) {
		filler9 = aFiller9;
	}

	/**
	 * @return the frrBrsNumber
	 */
	@Override
	public String getFrrBrsNumber() {
		return frrBrsNumber;
	}

	/**
	 * Sets frr brs number.
	 *
	 * @param aFrrBrsNumber the frrBrsNumber
	 */
	public void setFrrBrsNumber(String aFrrBrsNumber) {
		frrBrsNumber = aFrrBrsNumber;
	}

	/**
	 * @return the indApv
	 */
	@Override
	public Boolean getIndApv() {
		return indApv;
	}

	/**
	 * Sets ind apv.
	 *
	 * @param aIndApv the indApv
	 */
	public void setIndApv(Boolean aIndApv) {
		indApv = aIndApv;
	}

	/**
	 * @return the indPr
	 */
	@Override
	public Boolean getIndPr() {
		return indPr;
	}

	/**
	 * Sets ind pr.
	 *
	 * @param aIndPr the indPr
	 */
	public void setIndPr(Boolean aIndPr) {
		indPr = aIndPr;
	}

	/**
	 * @return the indVn
	 */
	@Override
	public Boolean getIndVn() {
		return indVn;
	}

	/**
	 * Sets ind vn.
	 *
	 * @param aIndVn the indVn
	 */
	public void setIndVn(Boolean aIndVn) {
		indVn = aIndVn;
	}

	/**
	 * @return the indVo
	 */
	@Override
	public Boolean getIndVo() {
		return indVo;
	}

	/**
	 * Sets ind vo.
	 *
	 * @param aIndVo the indVo
	 */
	public void setIndVo(Boolean aIndVo) {
		indVo = aIndVo;
	}

	/**
	 * @return the languePrinc
	 */
	@Override
	public String getLanguePrinc() {
		return languePrinc;
	}

	/**
	 * Sets langue princ.
	 *
	 * @param aLanguePrinc the languePrinc
	 */
	public void setLanguePrinc(String aLanguePrinc) {
		languePrinc = aLanguePrinc;
	}

	/**
	 * @return the libPaysPrinc
	 */
	@Override
	public String getLibPaysPrinc() {
		return libPaysPrinc;
	}

	/**
	 * Sets lib pays princ.
	 *
	 * @param aLibPaysPrinc the libPaysPrinc
	 */
	public void setLibPaysPrinc(String aLibPaysPrinc) {
		libPaysPrinc = aLibPaysPrinc;
	}

	/**
	 * @return the lieuPrinc
	 */
	@Override
	public String getLieuPrinc() {
		return lieuPrinc;
	}

	/**
	 * Sets lieu princ.
	 *
	 * @param aLieuPrinc the lieuPrinc
	 */
	public void setLieuPrinc(String aLieuPrinc) {
		lieuPrinc = aLieuPrinc;
	}

	/**
	 * @return the marque
	 */
	@Override
	public String getMarque() {
		return marque;
	}

	/**
	 * Sets marque.
	 *
	 * @param aMarque the marque
	 */
	public void setMarque(String aMarque) {
		marque = aMarque;
	}

	/**
	 * @return the motDirecteur
	 */
	@Override
	public String getMotDirecteur() {
		return motDirecteur;
	}

	/**
	 * Sets mot directeur.
	 *
	 * @param aMotDirecteur the motDirecteur
	 */
	public void setMotDirecteur(String aMotDirecteur) {
		motDirecteur = aMotDirecteur;
	}

	/**
	 * @return the nomCommercial
	 */
	@Override
	public String getNomCommercial() {
		return nomCommercial;
	}

	/**
	 * Sets nom commercial.
	 *
	 * @param aNomCommercial the nomCommercial
	 */
	public void setNomCommercial(String aNomCommercial) {
		nomCommercial = aNomCommercial;
	}

	/**
	 * @return the numSiren
	 */
	@Override
	public String getNumSiren() {
		return numSiren;
	}

	/**
	 * Sets num siren.
	 *
	 * @param aNumSiren the numSiren
	 */
	public void setNumSiren(String aNumSiren) {
		numSiren = aNumSiren;
	}

	/**
	 * @return the provPrinc
	 */
	@Override
	public String getProvPrinc() {
		return provPrinc;
	}

	/**
	 * Sets prov princ.
	 *
	 * @param aProvPrinc the provPrinc
	 */
	public void setProvPrinc(String aProvPrinc) {
		provPrinc = aProvPrinc;
	}

	/**
	 * @return the raisonSociale
	 */
	@Override
	public String getRaisonSociale() {
		return raisonSociale;
	}

	/**
	 * Sets raison sociale.
	 *
	 * @param aRaisonSociale the raisonSociale
	 */
	public void setRaisonSociale(String aRaisonSociale) {
		raisonSociale = aRaisonSociale;
	}

	/**
	 * @return the refTypeActeur
	 */
	@Override
	public String getRefTypeActeur() {
		return refTypeActeur;
	}

	/**
	 * Sets ref type acteur.
	 *
	 * @param aRefTypeActeur the refTypeActeur
	 */
	public void setRefTypeActeur(String aRefTypeActeur) {
		refTypeActeur = aRefTypeActeur;
	}

	/**
	 * @return the respPrinc
	 */
	@Override
	public String getRespPrinc() {
		return respPrinc;
	}

	/**
	 * Sets resp princ.
	 *
	 * @param aRespPrinc the respPrinc
	 */
	public void setRespPrinc(String aRespPrinc) {
		respPrinc = aRespPrinc;
	}

	/**
	 * @return the ruePrinc
	 */
	@Override
	public String getRuePrinc() {
		return ruePrinc;
	}

	/**
	 * Sets rue princ.
	 *
	 * @param aRuePrinc the ruePrinc
	 */
	public void setRuePrinc(String aRuePrinc) {
		ruePrinc = aRuePrinc;
	}

	/**
	 * @return the telPrinc
	 */
	@Override
	public String getTelPrinc() {
		return telPrinc;
	}

	/**
	 * Sets tel princ.
	 *
	 * @param aTelPrinc the telPrinc
	 */
	public void setTelPrinc(String aTelPrinc) {
		telPrinc = aTelPrinc;
	}

	/**
	 * @return the villePrinc
	 */
	@Override
	public String getVillePrinc() {
		return villePrinc;
	}

	/**
	 * Sets ville princ.
	 *
	 * @param aVillePrinc the villePrinc
	 */
	public void setVillePrinc(String aVillePrinc) {
		villePrinc = aVillePrinc;
	}

	@Override
	public BCiDataFiller getFiller14() {
		return filler14;
	}

	/**
	 * Sets filler 14.
	 *
	 * @param aFiller14 the filler 14
	 */
	public void setFiller14(BCiDataFiller aFiller14) {
		filler14 = aFiller14;
	}

	@Override
	public Boolean getIndVl() {
		return indVl;
	}

	/**
	 * Sets ind vl.
	 *
	 * @param aIndVl the ind vl
	 */
	public void setIndVl(Boolean aIndVl) {
		indVl = aIndVl;
	}

	@Override
	public Boolean getIndApvl() {
		return indApvl;
	}

	/**
	 * Sets ind apvl.
	 *
	 * @param aIndApvl the ind apvl
	 */
	public void setIndApvl(Boolean aIndApvl) {
		indApvl = aIndApvl;
	}

	@Override
	public Date getDateDebVl() {
		return dateDebVl;
	}

	/**
	 * Sets date deb vl.
	 *
	 * @param aDateDebVl the date deb vl
	 */
	public void setDateDebVl(Date aDateDebVl) {
		dateDebVl = aDateDebVl;
	}

	@Override
	public Date getDateFinVl() {
		return dateFinVl;
	}

	/**
	 * Sets date fin vl.
	 *
	 * @param aDateFinVl the date fin vl
	 */
	public void setDateFinVl(Date aDateFinVl) {
		dateFinVl = aDateFinVl;
	}

	@Override
	public Date getDateDebApvl() {
		return dateDebApvl;
	}

	/**
	 * Sets date deb apvl.
	 *
	 * @param aDateDebApvl the date deb apvl
	 */
	public void setDateDebApvl(Date aDateDebApvl) {
		dateDebApvl = aDateDebApvl;
	}

	@Override
	public Date getDateFinApvl() {
		return dateFinApvl;
	}

	/**
	 * Sets date fin apvl.
	 *
	 * @param aDateFinApvl the date fin apvl
	 */
	public void setDateFinApvl(Date aDateFinApvl) {
		dateFinApvl = aDateFinApvl;
	}

	@Override
	public Date getDatePerteVl() {
		return datePerteVl;
	}

	/**
	 * Sets date perte vl.
	 *
	 * @param aDatePerteVl the date perte vl
	 */
	public void setDatePerteVl(Date aDatePerteVl) {
		datePerteVl = aDatePerteVl;
	}

	@Override
	public Date getDatePerteApvl() {
		return datePerteApvl;
	}

	/**
	 * Sets date perte apvl.
	 *
	 * @param aDatePerteApvl the date perte apvl
	 */
	public void setDatePerteApvl(Date aDatePerteApvl) {
		datePerteApvl = aDatePerteApvl;
	}
}
