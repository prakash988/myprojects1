package com.bcpraha.prj.hdsm.dal.eo.haendler;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import org.hibernate.annotations.Immutable;

import com.bcpraha.prj.hdsm.dal.eo.common.BCcCommonEO;
import com.bcpraha.prj.hdsm.dal.eo.common.BCsNamedQueries;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgDbMetadata;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgEOMetadata;

/**
 * <p>
 * Title: {@link BCcVExtImpHaendlerEO}
 * </p>
 * <p>
 * Description: Entity object for view V_EXT_IMP_HAENDLER which we use for importing of data from external system
 * into application database.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 4/4/2019 4:24 PM
 */
@Entity
@Immutable
@Table(name = BCcgDbMetadata.V_EXT_IMP_HAENDLER_ENTITY.ENTITY_NAME)
@NamedQuery(name = BCsNamedQueries.NQ_GET_HAENDLER_NUMMER_LIST_TO_IMPORT, query =
		"SELECT hi." + BCcgEOMetadata.V_EXT_IMP_HAENDLER_EO.NUMMER + ", CASE "
				+ "WHEN hi." + BCcgEOMetadata.V_EXT_IMP_HAENDLER_EO.NUMMER + "=hi."
				+ BCcgEOMetadata.V_EXT_IMP_HAENDLER_EO.HAENDLER_NUMMER_ALS_HAUPT_STATISTIK + " then 1 "
				+ "WHEN hi." + BCcgEOMetadata.V_EXT_IMP_HAENDLER_EO.NUMMER + "=hi."
				+ BCcgEOMetadata.V_EXT_IMP_HAENDLER_EO.HAENDLER_NUMMER_ALS_HAUPT_LEGAL + " then 2 "
				+ "else 3 "
				+ " END AS ProcessOrderId"
				+ " FROM " + BCcgEOMetadata.V_EXT_IMP_HAENDLER_EO.ENTITY + " as hi"
				+ " LEFT JOIN " + BCcgEOMetadata.HAENDLER_EO.ENTITY + " as h on hi." + BCcgEOMetadata.V_EXT_IMP_HAENDLER_EO.NUMMER + " = h."
				+ BCcgEOMetadata.HAENDLER_EO.NUMMER
				+ " where h." + BCcgEOMetadata.HAENDLER_EO.DWH_DATE_CHG + " is null OR h." + BCcgEOMetadata.HAENDLER_EO.DWH_DATE_CHG + " < hi."
				+ BCcgEOMetadata.V_EXT_IMP_HAENDLER_EO.DATE_CHG
				+ " ORDER BY ProcessOrderId asc")
public class BCcVExtImpHaendlerEO extends BCcCommonEO {

	@Id
	@Column(name = BCcgDbMetadata.V_EXT_IMP_HAENDLER_ENTITY.NUMMER__NAME, unique = true)
	private Integer nummer;

	@Column(name = BCcgDbMetadata.V_EXT_IMP_HAENDLER_ENTITY.HAENDLER_NUMMER_ALS_HAUPT_LEGAL__NAME)
	private String haendlerNummerAlsHauptLegal;

	@Column(name = BCcgDbMetadata.V_EXT_IMP_HAENDLER_ENTITY.HAENDLER_NUMMER_ALS_HAUPT_STATISTIK__NAME)
	private String haendlerNummerAlsHauptStatistik;

	@Column(name = BCcgDbMetadata.V_EXT_IMP_HAENDLER_ENTITY.HAENDLER_NUMMER_ALS_HAUPT_POOLING__NAME)
	private String haendlerNummerAlsHauptPooling;

	@Column(name = BCcgDbMetadata.V_EXT_IMP_HAENDLER_ENTITY.DISTRIKT_CODE__NAME)
	private String districtCode;

	@Column(name = BCcgDbMetadata.V_EXT_IMP_HAENDLER_ENTITY.HAENDLER_ART_CODE__NAME)
	private Integer haendlerArtCode;

	@Column(name = BCcgDbMetadata.V_EXT_IMP_HAENDLER_ENTITY.HAENDLER_ART_BEZEICHNUNG__NAME)
	private String haendlerArtBezeichnung;

	@Column(name = BCcgDbMetadata.V_EXT_IMP_HAENDLER_ENTITY.SAP_NUMMER__NAME)
	private String sapNummer;

	@Column(name = BCcgDbMetadata.V_EXT_IMP_HAENDLER_ENTITY.NAME_1__NAME)
	private String name1;

	@Column(name = BCcgDbMetadata.V_EXT_IMP_HAENDLER_ENTITY.NAME_2__NAME)
	private String name2;

	@Column(name = BCcgDbMetadata.V_EXT_IMP_HAENDLER_ENTITY.NAME_3__NAME)
	private String name3;

	@Temporal(TemporalType.DATE)
	@Column(name = BCcgDbMetadata.V_EXT_IMP_HAENDLER_ENTITY.SALES_EROEFFNUNG_DATUM__NAME)
	private Date salesEroeffnungDatum;

	@Temporal(TemporalType.DATE)
	@Column(name = BCcgDbMetadata.V_EXT_IMP_HAENDLER_ENTITY.SALES_KUENDIGUNG_DATUM__NAME)
	private Date salesKuendigungDatum;

	@Column(name = BCcgDbMetadata.V_EXT_IMP_HAENDLER_ENTITY.ORT__NAME)
	private String ort;

	@Column(name = BCcgDbMetadata.V_EXT_IMP_HAENDLER_ENTITY.IST_AKTIV__NAME)
	private boolean istAktiv;

	@Temporal(TemporalType.TIMESTAMP)
	@Column(name = BCcgDbMetadata.V_EXT_IMP_HAENDLER_ENTITY.DATE_CHG__NAME)
	private Date dateChg;

	@Temporal(TemporalType.TIMESTAMP)
	@Column(name = BCcgDbMetadata.V_EXT_IMP_HAENDLER_ENTITY.DATE_INS__NAME)
	private Date dateIns;

	@Temporal(TemporalType.TIMESTAMP)
	@Column(name = BCcgDbMetadata.V_EXT_IMP_HAENDLER_ENTITY.DATE_UPD__NAME)
	private Date dateUpd;

	@Temporal(TemporalType.TIMESTAMP)
	@Column(name = BCcgDbMetadata.V_EXT_IMP_HAENDLER_ENTITY.DATE_DEL__NAME)
	private Date dateDel;

	/**
	 * Default constructor
	 */
	public BCcVExtImpHaendlerEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return nummer;
	}

	/**
	 * @return the haendlerNummerAlsHauptLegal
	 */
	public String getHaendlerNummerAlsHauptLegal() {
		return haendlerNummerAlsHauptLegal;
	}

	/**
	 * @return the haendlerNummerAlsHauptStatistik
	 */
	public String getHaendlerNummerAlsHauptStatistik() {
		return haendlerNummerAlsHauptStatistik;
	}

	/**
	 * @return the haendlerNummerAlsHauptPooling
	 */
	public String getHaendlerNummerAlsHauptPooling() {
		return haendlerNummerAlsHauptPooling;
	}

	/**
	 * @return the districtCode
	 */
	public String getDistrictCode() {
		return districtCode;
	}

	/**
	 * @param aDistrictCode the districtCode
	 */
	public void setDistrictCode(String aDistrictCode) {
		districtCode = aDistrictCode;
	}

	/**
	 * @return the haendlerArtCode
	 */
	public Integer getHaendlerArtCode() {
		return haendlerArtCode;
	}

	/**
	 * @return the haendlerArtBezeichnung
	 */
	public String getHaendlerArtBezeichnung() {
		return haendlerArtBezeichnung;
	}

	/**
	 * @param aHaendlerArtBezeichnung the haendlerArtBezeichnung
	 */
	public void setHaendlerArtBezeichnung(String aHaendlerArtBezeichnung) {
		haendlerArtBezeichnung = aHaendlerArtBezeichnung;
	}

	/**
	 * @return the nummer
	 */
	public Integer getNummer() {
		return nummer;
	}

	/**
	 * @param aNummer the nummer
	 */
	public void setNummer(Integer aNummer) {
		nummer = aNummer;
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
	 * @return the name1
	 */
	public String getName1() {
		return name1;
	}

	/**
	 * @param aName1 the name1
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
	 * @return the salesEroeffnungDatum
	 */
	public Date getSalesEroeffnungDatum() {
		return salesEroeffnungDatum;
	}

	/**
	 * @param aSalesEroeffnungDatum the salesEroeffnungDatum
	 */
	public void setSalesEroeffnungDatum(Date aSalesEroeffnungDatum) {
		salesEroeffnungDatum = aSalesEroeffnungDatum;
	}

	/**
	 * @return the salesKuendigungDatum
	 */
	public Date getSalesKuendigungDatum() {
		return salesKuendigungDatum;
	}

	/**
	 * @param aSalesKuendigungDatum the salesKuendigungDatum
	 */
	public void setSalesKuendigungDatum(Date aSalesKuendigungDatum) {
		salesKuendigungDatum = aSalesKuendigungDatum;
	}

	/**
	 * @return the ort
	 */
	public String getOrt() {
		return ort;
	}

	/**
	 * @param aOrt the ort
	 */
	public void setOrt(String aOrt) {
		ort = aOrt;
	}

	/**
	 * @return the istAktiv
	 */
	public boolean getIstAktiv() {
		return istAktiv;
	}

	/**
	 * @param aIstAktiv the istAktiv
	 */
	public void setIstAktiv(boolean aIstAktiv) {
		istAktiv = aIstAktiv;
	}
	/**
	 * @return the dateChg
	 */
	public Date getDateChg() {
		return dateChg;
	}

	/**
	 * @return the dateIns
	 */
	public Date getDateIns() {
		return dateIns;
	}

	/**
	 * @return the dateUpd
	 */
	public Date getDateUpd() {
		return dateUpd;
	}

	/**
	 * @return the dateDel
	 */
	public Date getDateDel() {
		return dateDel;
	}
}
