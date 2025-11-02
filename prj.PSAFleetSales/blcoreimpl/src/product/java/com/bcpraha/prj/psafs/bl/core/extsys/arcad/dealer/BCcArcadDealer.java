package com.bcpraha.prj.psafs.bl.core.extsys.arcad.dealer;

import java.util.Date;

/**
 * <p>
 * Title: {@link BCcArcadDealer}
 * </p>
 * <p>
 * Description: The dealer implementation for mapping imported csv data to
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author jan.milota
 * @date 3. 12. 2013 9:08:38
 * @version $Rev$
 */
public class BCcArcadDealer implements BCiArcadDealer {

	private String hdlNr;
	private String idHaupthaendler;
	private String idVermittlungsgeber;
	private String name;
	private BCiArcadDealerStreet strasse;
	private String plz;
	private String ort;
	private String land;
	private String tel1;
	private String fax;
	private String email;
	private String www;
	private String vertrag;
	private String status;
	private String rdNr;
	private String distNr;
	private Date startDatum;
	private Date kuendDatum;
	private Boolean teilGw;
	private Boolean nwStandort;
	private Boolean sStandort;
	private Boolean etStandort;
	private Boolean gwStandort;
	private Float umtrechts;
	private Float umthocht;
	private String hldrNrRrdi;
	private String ustId;
	private String hrNr;
	private String idSiteGeo;
	private String tgebiet;
	private String sgebiet;
	private Boolean istVermittler;
	private String rent;
	private String prof;
	private String eprof;
	private String nature;
	private Character istP;
	private Character istS;
	private Character istV;
	private Boolean eigeneFiliale;
	private String suchbegriff;

	@Override
	public String getDistNr() {
		return distNr;
	}

	@Override
	public Boolean getEigeneFiliale() {
		return eigeneFiliale;
	}

	@Override
	public String getEmail() {
		return email;
	}

	@Override
	public String getEprof() {
		return eprof;
	}

	@Override
	public Boolean getEtStandort() {
		return etStandort;
	}

	@Override
	public String getFax() {
		return fax;
	}

	@Override
	public Boolean getGwStandort() {
		return gwStandort;
	}

	@Override
	public String getHdlNr() {
		return hdlNr;
	}

	@Override
	public String getHldrNrRrdi() {
		return hldrNrRrdi;
	}

	@Override
	public String getHrNr() {
		return hrNr;
	}

	@Override
	public String getIdHaupthaendler() {
		return idHaupthaendler;
	}

	@Override
	public String getIdSiteGeo() {
		return idSiteGeo;
	}

	@Override
	public String getIdVermittlungsgeber() {
		return idVermittlungsgeber;
	}

	@Override
	public Character getIstP() {
		return istP;
	}

	@Override
	public Character getIstS() {
		return istS;
	}

	@Override
	public Character getIstV() {
		return istV;
	}

	@Override
	public Boolean getIstVermittler() {
		return istVermittler;
	}

	@Override
	public Date getKuendDatum() {
		return kuendDatum;
	}

	@Override
	public String getLand() {
		return land;
	}

	@Override
	public String getName() {
		return name;
	}

	@Override
	public String getNature() {
		return nature;
	}

	@Override
	public Boolean getNwStandort() {
		return nwStandort;
	}

	@Override
	public String getOrt() {
		return ort;
	}

	@Override
	public String getPlz() {
		return plz;
	}

	@Override
	public String getProf() {
		return prof;
	}

	@Override
	public String getRdNr() {
		return rdNr;
	}

	@Override
	public String getRent() {
		return rent;
	}

	@Override
	public String getSgebiet() {
		return sgebiet;
	}

	@Override
	public Boolean getsStandort() {
		return sStandort;
	}

	@Override
	public Date getStartDatum() {
		return startDatum;
	}

	@Override
	public String getStatus() {
		return status;
	}

	@Override
	public BCiArcadDealerStreet getStrasse() {
		return strasse;
	}

	@Override
	public String getSuchbegriff() {
		return suchbegriff;
	}

	@Override
	public Boolean getTeilGw() {
		return teilGw;
	}

	@Override
	public String getTel1() {
		return tel1;
	}

	@Override
	public String getTgebiet() {
		return tgebiet;
	}

	@Override
	public Float getUmthocht() {
		return umthocht;
	}

	@Override
	public Float getUmtrechts() {
		return umtrechts;
	}

	@Override
	public String getUstId() {
		return ustId;
	}

	@Override
	public String getVertrag() {
		return vertrag;
	}

	@Override
	public String getWww() {
		return www;
	}

	/**
	 * @param aDistNr value to set
	 */
	public void setDistNr(String aDistNr) {
		distNr = aDistNr;
	}

	/**
	 * @param aEigeneFiliale value to set
	 */
	public void setEigeneFiliale(Boolean aEigeneFiliale) {
		eigeneFiliale = aEigeneFiliale;
	}

	/**
	 * @param aEmail value to set
	 */
	public void setEmail(String aEmail) {
		email = aEmail;
	}

	/**
	 * @param aEprof value to set
	 */
	public void setEprof(String aEprof) {
		eprof = aEprof;
	}

	/**
	 * @param aEtStandort the etStandort to set
	 */
	public void setEtStandort(Boolean aEtStandort) {
		etStandort = aEtStandort;
	}

	/**
	 * @param aFax value to set
	 */
	public void setFax(String aFax) {
		fax = aFax;
	}

	/**
	 * @param aGwStandort value to set
	 */
	public void setGwStandort(Boolean aGwStandort) {
		gwStandort = aGwStandort;
	}

	/**
	 * @param aHdlNr value to set value to set
	 */
	public void setHdlNr(String aHdlNr) {
		hdlNr = aHdlNr;
	}

	/**
	 * @param aHldrNrRrdi value to set
	 */
	public void setHldrNrRrdi(String aHldrNrRrdi) {
		hldrNrRrdi = aHldrNrRrdi;
	}

	/**
	 * @param aHrNr value to set
	 */
	public void setHrNr(String aHrNr) {
		hrNr = aHrNr;
	}

	/**
	 * @param aIdHaupthaendler value to set value to set
	 */
	public void setIdHaupthaendler(String aIdHaupthaendler) {
		idHaupthaendler = aIdHaupthaendler;
	}

	/**
	 * @param aIdSiteGeo value to set
	 */
	public void setIdSiteGeo(String aIdSiteGeo) {
		idSiteGeo = aIdSiteGeo;
	}

	/**
	 * @param aIdVermittlungsgeber value to set
	 */
	public void setIdVermittlungsgeber(String aIdVermittlungsgeber) {
		idVermittlungsgeber = aIdVermittlungsgeber;
	}

	/**
	 * @param aVal value to set
	 */
	public void setIstP(Character aVal) {
		istP = aVal;
	}

	/**
	 * @param aVal value to set
	 */
	public void setIstS(Character aVal) {
		istS = aVal;
	}

	/**
	 * @param aVal value to set
	 */
	public void setIstV(Character aVal) {
		istV = aVal;
	}

	/**
	 * @param aKuendDatum value to set
	 */
	public void setKuendDatum(Date aKuendDatum) {
		kuendDatum = aKuendDatum;
	}

	/**
	 * @param aLand value to set
	 */
	public void setLand(String aLand) {
		land = aLand;
	}

	/**
	 * @param aName value to set
	 */
	public void setName(String aName) {
		name = aName;
	}

	/**
	 * @param aNature value to set
	 */
	public void setNature(String aNature) {
		nature = aNature;
	}

	/**
	 * @param aNwStandort value to set
	 */
	public void setNwStandort(Boolean aNwStandort) {
		nwStandort = aNwStandort;
	}

	/**
	 * @param aOrt value to set
	 */
	public void setOrt(String aOrt) {
		ort = aOrt;
	}

	/**
	 * @param aIstVermittler value to set
	 */
	public void setIstVermittler(Boolean aIstVermittler) {
		istVermittler = aIstVermittler;
	}

	/**
	 * @param aPlz value to set
	 */
	public void setPlz(String aPlz) {
		plz = aPlz;
	}

	/**
	 * @param aProf value to set
	 */
	public void setProf(String aProf) {
		prof = aProf;
	}

	/**
	 * @param aRdNr value to set
	 */
	public void setRdNr(String aRdNr) {
		rdNr = aRdNr;
	}

	/**
	 * @param aRent value to set
	 */
	public void setRent(String aRent) {
		rent = aRent;
	}

	/**
	 * @param aSgebiet value to set
	 */
	public void setSgebiet(String aSgebiet) {
		sgebiet = aSgebiet;
	}

	/**
	 * @param aSStandort value to set
	 */
	public void setsStandort(Boolean aSStandort) {
		sStandort = aSStandort;
	}

	/**
	 * @param aStratDatum value to set
	 */
	public void setStartDatum(Date aStratDatum) {
		startDatum = aStratDatum;
	}

	/**
	 * @param aStatus value to set
	 */
	public void setStatus(String aStatus) {
		status = aStatus;
	}

	/**
	 * @param aStrasse value to set
	 */
	public void setStrasse(BCiArcadDealerStreet aStrasse) {
		strasse = aStrasse;
	}

	/**
	 * @param aSuchbegriff value
	 */
	public void setSuchbegriff(String aSuchbegriff){
		suchbegriff = aSuchbegriff;
	}

	/**
	 * @param aTeilGw value to set
	 */
	public void setTeilGw(Boolean aTeilGw) {
		teilGw = aTeilGw;
	}

	/**
	 * @param aTel1 value to set
	 */
	public void setTel1(String aTel1) {
		tel1 = aTel1;
	}
	
	/**
	 * @param aTgebiet value to set
	 */
	public void setTgebiet(String aTgebiet) {
		tgebiet = aTgebiet;
	}

	/**
	 * @param aUmthocht value to set
	 */
	public void setUmthocht(Float aUmthocht) {
		umthocht = aUmthocht;
	}

	/**
	 * @param aUmtrechts value to set
	 */
	public void setUmtrechts(Float aUmtrechts) {
		umtrechts = aUmtrechts;
	}
	
	/**
	 * @param aUstId value to set
	 */
	public void setUstId(String aUstId) {
		ustId = aUstId;
	}

	/**
	 * @param aVertrag value to set
	 */
	public void setVertrag(String aVertrag) {
		vertrag = aVertrag;
	}
	
	/**
	 * @param aWww value to set
	 */
	public void setWww(String aWww) {
		www = aWww;
	}
}
