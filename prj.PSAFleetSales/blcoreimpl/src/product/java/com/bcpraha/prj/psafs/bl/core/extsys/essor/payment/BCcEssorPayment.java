package com.bcpraha.prj.psafs.bl.core.extsys.essor.payment;

import java.math.BigDecimal;
import java.util.Date;

/**
 * <p>
 * Title: {@link BCcEssorPayment}
 * </p>
 * <p>
 * Description: ESSOR car bonus application data container implementation
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author jan.milota
 * @date 2. 4. 2014 16:41:08
 * @version $Rev$
 */
public class BCcEssorPayment implements BCiEssorPayment {

	private String numRef;
	private String client;
	private String nature;
	private String typeOper;
	private String typeLiv;
	private String codeOper;
	private String libOper;
	private String vin;
	private String codeGSCE;
	private String codeComp;
	private String codeLot;
	private String version;
	private Date dateValP;
	private Date dateDGarV;
	private Date dateLiv;
	private Date dateImmat;
	private String indDeCr;
	private BigDecimal montant;
	private Date dateOper;
	private String typeRegl;
	private String numImmat;
	private String numFacture;
	private Date dateFact;
	private String numAction;
	private String filler15;
	private Date tagesDat;
	private Date dateDGar;
	private String rechNr;
	private BigDecimal kndNetto;
	private String typutil;
	private String belegNr;
	private String filler46;
	private Date erstellt;

	@Override
	public String getNumRef() {
		return numRef;
	}

	@Override
	public String getClient() {
		return client;
	}

	@Override
	public String getNature() {
		return nature;
	}

	@Override
	public String getTypeOper() {
		return typeOper;
	}

	@Override
	public String getTypeLiv() {
		return typeLiv;
	}

	@Override
	public String getCodeOper() {
		return codeOper;
	}

	@Override
	public String getLibOper() {
		return libOper;
	}

	@Override
	public String getVin() {
		return vin;
	}

	@Override
	public String getCodeGSCE() {
		return codeGSCE;
	}

	@Override
	public String getCodeComp() {
		return codeComp;
	}

	@Override
	public String getCodeLot() {
		return codeLot;
	}

	@Override
	public String getVersion() {
		return version;
	}

	@Override
	public Date getDateValP() {
		return dateValP;
	}

	@Override
	public Date getDateDGarV() {
		return dateDGarV;
	}

	@Override
	public Date getDateLiv() {
		return dateLiv;
	}

	@Override
	public Date getDateImmat() {
		return dateImmat;
	}

	@Override
	public String getIndDeCr() {
		return indDeCr;
	}

	@Override
	public BigDecimal getMontant() {
		return montant;
	}

	@Override
	public Date getDateOper() {
		return dateOper;
	}

	@Override
	public String getTypeRegl() {
		return typeRegl;
	}

	@Override
	public String getNumImmat() {
		return numImmat;
	}

	@Override
	public String getNumFacture() {
		return numFacture;
	}

	@Override
	public Date getDateFact() {
		return dateFact;
	}

	@Override
	public String getNumAction() {
		return numAction;
	}

	@Override
	public String getFiller15() {
		return filler15;
	}

	@Override
	public Date getTagesDat() {
		return tagesDat;
	}

	@Override
	public Date getDateDGar() {
		return dateDGar;
	}

	@Override
	public String getRechNr() {
		return rechNr;
	}

	@Override
	public BigDecimal getKndNetto() {
		return kndNetto;
	}

	@Override
	public String getTyputil() {
		return typutil;
	}

	@Override
	public String getBelegNr() {
		return belegNr;
	}

	@Override
	public String getFiller46() {
		return filler46;
	}

	@Override
	public Date getErstellt() {
		return erstellt;
	}

	/**
	 * @param aNumRef the numRef to set
	 */
	public void setNumRef(String aNumRef) {
		numRef = aNumRef;
	}

	/**
	 * @param aClient the client to set
	 */
	public void setClient(String aClient) {
		client = aClient;
	}

	/**
	 * @param aNature the nature to set
	 */
	public void setNature(String aNature) {
		nature = aNature;
	}

	/**
	 * @param aTypeOper the typeOper to set
	 */
	public void setTypeOper(String aTypeOper) {
		typeOper = aTypeOper;
	}

	/**
	 * @param aTypeLiv the typeLiv to set
	 */
	public void setTypeLiv(String aTypeLiv) {
		typeLiv = aTypeLiv;
	}

	/**
	 * @param aCodeOper the codeOper to set
	 */
	public void setCodeOper(String aCodeOper) {
		codeOper = aCodeOper;
	}

	/**
	 * @param aLibOper the libOper to set
	 */
	public void setLibOper(String aLibOper) {
		libOper = aLibOper;
	}

	/**
	 * @param aVin the vin to set
	 */
	public void setVin(String aVin) {
		vin = aVin;
	}

	/**
	 * @param aCodeGSCE the codeGSCE to set
	 */
	public void setCodeGSCE(String aCodeGSCE) {
		codeGSCE = aCodeGSCE;
	}

	/**
	 * @param aCodeComp the codeComp to set
	 */
	public void setCodeComp(String aCodeComp) {
		codeComp = aCodeComp;
	}

	/**
	 * @param aCodeLot the codeLot to set
	 */
	public void setCodeLot(String aCodeLot) {
		codeLot = aCodeLot;
	}

	/**
	 * @param aVersion the version to set
	 */
	public void setVersion(String aVersion) {
		version = aVersion;
	}

	/**
	 * @param aDateValP the dateValP to set
	 */
	public void setDateValP(Date aDateValP) {
		dateValP = aDateValP;
	}

	/**
	 * @param aDateDGarV the dateDGarV to set
	 */
	public void setDateDGarV(Date aDateDGarV) {
		dateDGarV = aDateDGarV;
	}

	/**
	 * @param aDateLiv the dateLiv to set
	 */
	public void setDateLiv(Date aDateLiv) {
		dateLiv = aDateLiv;
	}

	/**
	 * @param aDateImmat the dateImmat to set
	 */
	public void setDateImmat(Date aDateImmat) {
		dateImmat = aDateImmat;
	}

	/**
	 * @param aIndDeCr the indDeCr to set
	 */
	public void setIndDeCr(String aIndDeCr) {
		indDeCr = aIndDeCr;
	}

	/**
	 * @param aMontant the montant to set
	 */
	public void setMontant(BigDecimal aMontant) {
		montant = aMontant;
	}

	/**
	 * @param aDateOper the dateOper to set
	 */
	public void setDateOper(Date aDateOper) {
		dateOper = aDateOper;
	}

	/**
	 * @param aTypeRegl the typeRegl to set
	 */
	public void setTypeRegl(String aTypeRegl) {
		typeRegl = aTypeRegl;
	}

	/**
	 * @param aNumImmat the numImmat to set
	 */
	public void setNumImmat(String aNumImmat) {
		numImmat = aNumImmat;
	}

	/**
	 * @param aNumFacture the numFacture to set
	 */
	public void setNumFacture(String aNumFacture) {
		numFacture = aNumFacture;
	}

	/**
	 * @param aDateFact the dateFact to set
	 */
	public void setDateFact(Date aDateFact) {
		dateFact = aDateFact;
	}

	/**
	 * @param aNumAction the numAction to set
	 */
	public void setNumAction(String aNumAction) {
		numAction = aNumAction;
	}

	/**
	 * @param aFiller15 the filler15 to set
	 */
	public void setFiller15(String aFiller15) {
		filler15 = aFiller15;
	}

	/**
	 * @param aTagesDat the tagesDat to set
	 */
	public void setTagesDat(Date aTagesDat) {
		tagesDat = aTagesDat;
	}

	/**
	 * @param aDateDGar the dateDGar to set
	 */
	public void setDateDGar(Date aDateDGar) {
		dateDGar = aDateDGar;
	}

	/**
	 * @param aRechNr the rechNr to set
	 */
	public void setRechNr(String aRechNr) {
		rechNr = aRechNr;
	}

	/**
	 * @param aKndNetto the kndNetto to set
	 */
	public void setKndNetto(BigDecimal aKndNetto) {
		kndNetto = aKndNetto;
	}

	/**
	 * @param aTyputil the typutil to set
	 */
	public void setTyputil(String aTyputil) {
		typutil = aTyputil;
	}

	/**
	 * @param aBelegNr the belegNr to set
	 */
	public void setBelegNr(String aBelegNr) {
		belegNr = aBelegNr;
	}

	/**
	 * @param aFiller46 the filler46 to set
	 */
	public void setFiller46(String aFiller46) {
		filler46 = aFiller46;
	}

	/**
	 * @param aErstellt the erstellt to set
	 */
	public void setErstellt(Date aErstellt) {
		erstellt = aErstellt;
	}

}
