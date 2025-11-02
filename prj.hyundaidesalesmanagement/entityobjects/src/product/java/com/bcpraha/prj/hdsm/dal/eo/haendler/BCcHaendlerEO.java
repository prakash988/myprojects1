package com.bcpraha.prj.hdsm.dal.eo.haendler;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;
import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcDistriktEO;
import com.bcpraha.prj.hdsm.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.hdsm.dal.eo.jvz.BCcHaendlerJvzEO;
import com.bcpraha.prj.hdsm.dal.eo.jvz.BCcHaendlerJvzEinstufungEO;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgDbMetadata;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgEOMetadata;
import org.hibernate.annotations.Formula;

/**
 * <p>
 * Title: {@link BCcHaendlerEO}
 * </p>
 * <p>
 * Description: Dealer EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 4593 $
 * @date 1.2.2013 19:29:58
 */

@Entity
@Table(name = BCcgDbMetadata.HAENDLER_ENTITY.ENTITY_NAME)
public class BCcHaendlerEO extends BCcCommonPersistentEO implements Serializable,Cloneable {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = BCcgDbMetadata.HAENDLER_ENTITY.ID_HAENDLER__NAME, unique = true)
	private Long idHaendler;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgDbMetadata.HAENDLER_ENTITY.ID_HAENDLER_ART__NULLABLE)
	@JoinColumn(name = BCcgDbMetadata.HAENDLER_ENTITY.ID_HAENDLER_ART__NAME)
	@Nullable(value = BCcgDbMetadata.HAENDLER_ENTITY.ID_HAENDLER_ART__NULLABLE)
	private BCcHaendlerArtEO haendlerArt;

	@Nullable(BCcgDbMetadata.HAENDLER_ENTITY.NUMMER__NULLABLE)
	@Size(max = BCcgDbMetadata.HAENDLER_ENTITY.NUMMER__LENGTH)
	@Column(name = BCcgDbMetadata.HAENDLER_ENTITY.NUMMER__NAME)
	private String nummer;

	@Nullable(BCcgDbMetadata.HAENDLER_ENTITY.NAME_1__NULLABLE)
	@Size(max = BCcgDbMetadata.HAENDLER_ENTITY.NAME_1__LENGTH)
	@Column(name = BCcgDbMetadata.HAENDLER_ENTITY.NAME_1__NAME)
	private String name1;

	@Nullable(BCcgDbMetadata.HAENDLER_ENTITY.NAME_2__NULLABLE)
	@Size(max = BCcgDbMetadata.HAENDLER_ENTITY.NAME_2__LENGTH)
	@Column(name = BCcgDbMetadata.HAENDLER_ENTITY.NAME_2__NAME)
	private String name2;

	@Nullable(BCcgDbMetadata.HAENDLER_ENTITY.NAME_3__NULLABLE)
	@Size(max = BCcgDbMetadata.HAENDLER_ENTITY.NAME_3__LENGTH)
	@Column(name = BCcgDbMetadata.HAENDLER_ENTITY.NAME_3__NAME)
	private String name3;

	@Nullable(BCcgDbMetadata.HAENDLER_ENTITY.street__NULLABLE)
	@Size(max = BCcgDbMetadata.HAENDLER_ENTITY.street__LENGTH)
	@Column(name = BCcgDbMetadata.HAENDLER_ENTITY.street__NAME)
	private String street;

	@Nullable(BCcgDbMetadata.HAENDLER_ENTITY.street_number__NULLABLE)
	@Size(max = BCcgDbMetadata.HAENDLER_ENTITY.street_number__LENGTH)
	@Column(name = BCcgDbMetadata.HAENDLER_ENTITY.street_number__NAME)
	private String streetNumber;

	@Nullable(BCcgDbMetadata.HAENDLER_ENTITY.ORT__NULLABLE)
	@Size(max = BCcgDbMetadata.HAENDLER_ENTITY.ORT__LENGTH)
	@Column(name = BCcgDbMetadata.HAENDLER_ENTITY.ORT__NAME)
	private String ort;

	@Nullable(BCcgDbMetadata.HAENDLER_ENTITY.zip__NULLABLE)
	@Size(max = BCcgDbMetadata.HAENDLER_ENTITY.zip__LENGTH)
	@Column(name = BCcgDbMetadata.HAENDLER_ENTITY.zip__NAME)
	private String zip;

	@Nullable(BCcgDbMetadata.HAENDLER_ENTITY.phone__NULLABLE)
	@Size(max = BCcgDbMetadata.HAENDLER_ENTITY.phone__LENGTH)
	@Column(name = BCcgDbMetadata.HAENDLER_ENTITY.phone__NAME)
	private String phone;

	@Nullable(BCcgDbMetadata.HAENDLER_ENTITY.fax__NULLABLE)
	@Size(max = BCcgDbMetadata.HAENDLER_ENTITY.fax__LENGTH)
	@Column(name = BCcgDbMetadata.HAENDLER_ENTITY.fax__NAME)
	private String fax;

	@Nullable(BCcgDbMetadata.HAENDLER_ENTITY.mobile__NULLABLE)
	@Size(max = BCcgDbMetadata.HAENDLER_ENTITY.mobile__LENGTH)
	@Column(name = BCcgDbMetadata.HAENDLER_ENTITY.mobile__NAME)
	private String mobile;

	@Nullable(BCcgDbMetadata.HAENDLER_ENTITY.email__NULLABLE)
	@Size(max = BCcgDbMetadata.HAENDLER_ENTITY.email__LENGTH)
	@Column(name = BCcgDbMetadata.HAENDLER_ENTITY.email__NAME)
	private String email;

	@Nullable(BCcgDbMetadata.HAENDLER_ENTITY.www__NULLABLE)
	@Size(max = BCcgDbMetadata.HAENDLER_ENTITY.www__LENGTH)
	@Column(name = BCcgDbMetadata.HAENDLER_ENTITY.www__NAME)
	private String www;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgDbMetadata.HAENDLER_ENTITY.ID_DISTRIKT__NULLABLE)
	@JoinColumn(name = BCcgDbMetadata.HAENDLER_ENTITY.ID_DISTRIKT__NAME)
	@Nullable(value = BCcgDbMetadata.HAENDLER_ENTITY.ID_DISTRIKT__NULLABLE)
	private BCcDistriktEO distrikt;

	@OneToMany(mappedBy = BCcgEOMetadata.HAENDLER_IN_HAENDLER_GRUPPE_EO.ID_HAENDLER, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private List<BCcHaendlerInHaendlerGruppeEO> haendlerGruppes;

	@Nullable(BCcgDbMetadata.HAENDLER_ENTITY.SAP_NUMMER__NULLABLE)
	@Size(max = BCcgDbMetadata.HAENDLER_ENTITY.SAP_NUMMER__LENGTH)
	@Column(name = BCcgDbMetadata.HAENDLER_ENTITY.SAP_NUMMER__NAME)
	private String sapNummer;

	@Nullable(BCcgDbMetadata.HAENDLER_ENTITY.IST_AKTIV__NULLABLE)
	@Column(name = BCcgDbMetadata.HAENDLER_ENTITY.IST_AKTIV__NAME)
	private boolean aktiv;

	@Temporal(TemporalType.DATE)
	@Nullable(value = BCcgDbMetadata.HAENDLER_ENTITY.SALES_EROEFFNUNG_DATUM__NULLABLE)
	@Column(name = BCcgDbMetadata.HAENDLER_ENTITY.SALES_EROEFFNUNG_DATUM__NAME)
	private Date salesEroeffnungDatum;

	@Temporal(TemporalType.DATE)
	@Nullable(value = BCcgDbMetadata.HAENDLER_ENTITY.SALES_KUENDIGUNG_DATUM__NULLABLE)
	@Column(name = BCcgDbMetadata.HAENDLER_ENTITY.SALES_KUENDIGUNG_DATUM__NAME)
	private Date salesKuendigungDatum;

	@Temporal(TemporalType.TIMESTAMP)
	@Nullable(BCcgDbMetadata.HAENDLER_ENTITY.DWH_DATE_CHG__NULLABLE)
	@Column(name = BCcgDbMetadata.HAENDLER_ENTITY.DWH_DATE_CHG__NAME)
	private Date dwhDateChg;

	@Transient
	@OneToMany(mappedBy = BCcgEOMetadata.HAENDLER_JVZ_EO.ID_HAENDLER, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private List<BCcHaendlerJvzEO> jvzList = new ArrayList<>();

	@Transient
	@OneToMany(mappedBy = BCcgEOMetadata.HAENDLER_JVZ_EINSTUFUNG_EO.ID_HAENDLER, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private List<BCcHaendlerJvzEinstufungEO> jvzEinstufungList = new ArrayList<>();


	@OneToMany(mappedBy = BCcgEOMetadata.HAENDLER_VERTRAG_EO.ID_HAENDLER, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private List<BCcHaendlerVertragEO> haendlerVertrag = new ArrayList<>();



	/**
	 * Constructs {@link BCcHaendlerEO}
	 */
	public BCcHaendlerEO() {
		super();
	}

	/**
	 * {@inheritDoc}
	 *
	 * @see com.bcpraha.common.hibernate.eo.BCcAbstractCommonEO#getBusinessKey()
	 */
	@Override
	protected Object getBusinessKey() {
		return getIdHaendler();
	}

	/**
	 * @return the idHaendler
	 */
	public Long getIdHaendler() {
		return idHaendler;
	}

	/**
	 * @return the haendlerArt
	 */
	public BCcHaendlerArtEO getHaendlerArt() {
		return haendlerArt;
	}

	/**
	 * @param aHaendlerArt the haendlerArt
	 */
	public void setHaendlerArt(BCcHaendlerArtEO aHaendlerArt) {
		haendlerArt = aHaendlerArt;
	}

	/**
	 * @return the nummer
	 */
	public String getNummer() {
		return nummer;
	}

	/**
	 * @param aNummer the nummer to set
	 */
	public void setNummer(String aNummer) {
		nummer = aNummer;
	}

	/**
	 * @return the name1
	 */
	public String getName1() {
		return name1;
	}

	/**
	 * @param aName1 the name1 to set
	 */
	public void setName1(String aName1) {
		name1 = aName1;
	}

	/**
	 * @return the name2
	 */
	public String getName2() {
		return name2;
	}

	/**
	 * @param aName2 the name2
	 */
	public void setName2(String aName2) {
		name2 = aName2;
	}

	/**
	 * @return the name3
	 */
	public String getName3() {
		return name3;
	}

	/**
	 * @param aName3 the name3
	 */
	public void setName3(String aName3) {
		name3 = aName3;
	}

	/**
	 * @param aAktiv the aktiv
	 */
	public void setAktiv(boolean aAktiv) {
		aktiv = aAktiv;
	}

	/**
	 * @return the street
	 */
	public String getStreet() {
		return street;
	}

	/**
	 * @param aStreet the street to set
	 */
	public void setStreet(String aStreet) {
		street = aStreet;
	}

	/**
	 * @return the streetNumber
	 */
	public String getStreetNumber() {
		return streetNumber;
	}

	/**
	 * @param aStreetNumber the streetNumber to set
	 */
	public void setStreetNumber(String aStreetNumber) {
		streetNumber = aStreetNumber;
	}

	/**
	 * @return the ort
	 */
	public String getOrt() {
		return ort;
	}

	/**
	 * @param aOrt the ort to set
	 */
	public void setOrt(String aOrt) {
		ort = aOrt;
	}

	/**
	 * @return the zip
	 */
	public String getZip() {
		return zip;
	}

	/**
	 * @param aZip the zip to set
	 */
	public void setZip(String aZip) {
		zip = aZip;
	}

	/**
	 * @return the phone
	 */
	public String getPhone() {
		return phone;
	}

	/**
	 * @param aPhone the phone to set
	 */
	public void setPhone(String aPhone) {
		phone = aPhone;
	}

	/**
	 * @return the fax
	 */
	public String getFax() {
		return fax;
	}

	/**
	 * @param aFax the fax to set
	 */
	public void setFax(String aFax) {
		fax = aFax;
	}

	/**
	 * @return the mobile
	 */
	public String getMobile() {
		return mobile;
	}

	/**
	 * @param aMobile the mobile to set
	 */
	public void setMobile(String aMobile) {
		mobile = aMobile;
	}

	/**
	 * @return the email
	 */
	public String getEmail() {
		return email;
	}

	/**
	 * @param aEmail the email to set
	 */
	public void setEmail(String aEmail) {
		email = aEmail;
	}

	/**
	 * @return the www
	 */
	public String getWww() {
		return www;
	}

	/**
	 * @param aWww the www to set
	 */
	public void setWww(String aWww) {
		www = aWww;
	}

	/**
	 * @return the distrikt
	 */
	public BCcDistriktEO getDistrikt() {
		return distrikt;
	}

	/**
	 * @return the identifier of the distrikt
	 */
	public Long getDistrictId() {
		if (distrikt == null) {
			return null;
		}
		else {
			return distrikt.getIdDistrikt();
		}
	}

	/**
	 * @param aDistrikt the distrikt to set
	 */
	public void setDistrikt(BCcDistriktEO aDistrikt) {
		distrikt = aDistrikt;
	}

	/**
	 * @return the sapNummer
	 */
	public String getSapNummer() {
		return sapNummer;
	}

	/**
	 * @param aSapNummer the sapNummer
	 */
	public void setSapNummer(String aSapNummer) {
		sapNummer = aSapNummer;
	}

	/**
	 * @return the aktiv
	 */
	public boolean isAktiv() {
		return aktiv;
	}

	/**
	 * @return the haendlerGruppe
	 */
	public List<BCcHaendlerInHaendlerGruppeEO> getHaendlerGruppes() {
		return haendlerGruppes;
	}

	public BCcHaendlerInHaendlerGruppeEO getHaendlerGruppeForYear(int aJahr) {
		for (BCcHaendlerInHaendlerGruppeEO haendlerGruppe : haendlerGruppes) {
			if (haendlerGruppe.getJahr() == aJahr) {
				return haendlerGruppe;
			}
		}
		return null;
	}

	/**
	 * @return the salesEroeffnungDatum
	 */
	public Date getSalesEroeffnungDatum() {
		return salesEroeffnungDatum;
	}

	/**
	 * @return the salesKuendigungDatum
	 */
	public Date getSalesKuendigungDatum() {
		return salesKuendigungDatum;
	}

	/**
	 * @return the dwhDateChg
	 */
	public Date getDwhDateChg() {
		return dwhDateChg;
	}

	/**
	 * @param aDwhDateChg the dwhDateChg
	 */
	public void setDwhDateChg(Date aDwhDateChg) {
		dwhDateChg = aDwhDateChg;
	}

	/**
	 * @param aSalesEroeffnungDatum the salesEroeffnungDatum
	 */
	public void setSalesEroeffnungDatum(Date aSalesEroeffnungDatum) {
		salesEroeffnungDatum = aSalesEroeffnungDatum;
	}

	/**
	 * @param aSalesKuendigungDatum the salesKuendigungDatum
	 */
	public void setSalesKuendigungDatum(Date aSalesKuendigungDatum) {
		salesKuendigungDatum = aSalesKuendigungDatum;
	}

	/**
	 * @return the haendlerVertrag
	 */
	public List<BCcHaendlerVertragEO> getHaendlerVertragList() {
		return haendlerVertrag;
	}

	/**
	 * @return the jvzList
	 */
	public List<BCcHaendlerJvzEO> getJvzList() {
		return jvzList;
	}

	/**
	 * @return the jvzEinstufungList
	 */
	public List<BCcHaendlerJvzEinstufungEO> getJvzEinstufungList() {
		return jvzEinstufungList;
	}

	public BCcHaendlerEO clone() {
		try {
			BCcHaendlerEO clone = (BCcHaendlerEO) super.clone();
			return clone;
		}
		catch (CloneNotSupportedException ex) {
			throw new InternalError("Clone has failed!");
		}
	}
}
