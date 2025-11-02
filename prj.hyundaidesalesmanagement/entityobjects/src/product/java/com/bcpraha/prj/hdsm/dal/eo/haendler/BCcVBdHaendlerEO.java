package com.bcpraha.prj.hdsm.dal.eo.haendler;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcBenutzerEO;
import com.bcpraha.prj.hdsm.dal.eo.common.BCcCommonEO;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgDbMetadata;

/**
 * <p>
 * Title: {@link BCcVBdHaendlerEO}
 * </p>
 * <p>
 * Description: BCcVBdHaendlerEO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author tomas.vinkler
 * @date 7/16/2020 12:31 PM
 */
@Entity
@Table(name = BCcgDbMetadata.V_BD_HAENDLER_ENTITY.ENTITY_NAME)
public class BCcVBdHaendlerEO  extends BCcCommonEO {

	@Id
	@Column(name = BCcgDbMetadata.V_BD_HAENDLER_ENTITY.ID_HAENDLER__NAME, unique = true)
	private Long idHaendler;

	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = BCcgDbMetadata.V_BD_HAENDLER_ENTITY.ID_HAENDLER__NAME, insertable = false, updatable = false)
	@Nullable(value = false)
	private BCcHaendlerEO haendler;

	@Column(name = BCcgDbMetadata.V_BD_HAENDLER_ENTITY.HAENDLER_AKTIV__NAME)
	private Boolean isActive;

	@Column(name = BCcgDbMetadata.V_BD_HAENDLER_ENTITY.IST_NEUWAGEN_HAENDLER_ART__NAME)
	private Boolean isNeuwagenHaendler;

	@Column(name = BCcgDbMetadata.V_BD_HAENDLER_ENTITY.SALES_EROEFFNUNG_DATUM__NAME)
	private Date salesEroffnung;

	@Column(name = BCcgDbMetadata.V_BD_HAENDLER_ENTITY.SALES_KUENDIGUNG_DATUM__NAME)
	private Date salesKuendigung;

	@Column(name = BCcgDbMetadata.V_BD_HAENDLER_ENTITY.REGION_NAME__NAME)
	private String region;

	@Column(name = BCcgDbMetadata.V_BD_HAENDLER_ENTITY.DISTRIKT_CODE__NAME)
	private String distrikt;

	@Column(name = BCcgDbMetadata.V_BD_HAENDLER_ENTITY.DISTRIKT_LEITER_NAME__NAME)
	private String distriktLeiter;

	@Column(name = BCcgDbMetadata.V_BD_HAENDLER_ENTITY.HAENDLER_ART_BEZEICHNUNG__NAME)
	private String haendlerArt;

	@Column(name = BCcgDbMetadata.V_BD_HAENDLER_ENTITY.HAENDLER_NUMMER__NAME)
	private String haendlerNummer;

	@Column(name = BCcgDbMetadata.V_BD_HAENDLER_ENTITY.HAENDLER_NAME__NAME)
	private String haendlerName;

	@Column(name = BCcgDbMetadata.V_BD_HAENDLER_ENTITY.HAENDLER_ORT__NAME)
	private String haendlerOrt;

	@Column(name = BCcgDbMetadata.V_BD_HAENDLER_ENTITY.HAUPT_HAENDLER_NUMMER__NAME)
	private String hauptHaendlerNummer;

	@Column(name = BCcgDbMetadata.V_BD_HAENDLER_ENTITY.HAUPT_HAENDLER_NAME__NAME)
	private String hauptHaendlerName;

	@Column(name = BCcgDbMetadata.V_BD_HAENDLER_ENTITY.HAUPT_POOLING_HAENDLER_NUMMER__NAME)
	private String hauptPoolingHaendlerNummer;

	@Column(name = BCcgDbMetadata.V_BD_HAENDLER_ENTITY.HAUPT_POOLING_HAENDLER_NAME__NAME)
	private String hauptPoolingHaendlerName;

	@Column(name = BCcgDbMetadata.V_BD_HAENDLER_ENTITY.JVZ__NAME)
	private Integer jvz;

	@Column(name = BCcgDbMetadata.V_BD_HAENDLER_ENTITY.JVZ_VORJAHR__NAME)
	private Integer jvzVorjahr;

	/**
	 * Constructs {@link BCcBenutzerEO}
	 */
	public BCcVBdHaendlerEO() {
		super();
	}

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
	 * @param aIdHaendler the idHaendler
	 */
	public void setIdHaendler(Long aIdHaendler) {
		idHaendler = aIdHaendler;
	}

	/**
	 * @return the haendler
	 */
	public BCcHaendlerEO getHaendler() {
		return haendler;
	}

	/**
	 * @param aHaendler the haendler
	 */
	public void setHaendler(BCcHaendlerEO aHaendler) {
		haendler = aHaendler;
		if (aHaendler != null) {
			setIdHaendler(aHaendler.getIdHaendler());
		}
		else {
			setIdHaendler(null);
		}
	}

	/**
	 * @return the active
	 */
	public Boolean getActive() {
		return isActive;
	}

	/**
	 * @param aActive the active
	 */
	public void setActive(Boolean aActive) {
		isActive = aActive;
	}

	/**
	 * @return the neuwagenHaendler
	 */
	public Boolean getNeuwagenHaendler() {
		return isNeuwagenHaendler;
	}

	/**
	 * @param aNeuwagenHaendler the neuwagenHaendler
	 */
	public void setNeuwagenHaendler(Boolean aNeuwagenHaendler) {
		isNeuwagenHaendler = aNeuwagenHaendler;
	}

	/**
	 * @return the salesEroffnung
	 */
	public Date getSalesEroffnung() {
		return salesEroffnung;
	}

	/**
	 * @param aSalesEroffnung the salesEroffnung
	 */
	public void setSalesEroffnung(Date aSalesEroffnung) {
		salesEroffnung = aSalesEroffnung;
	}

	/**
	 * @return the salesKuendigung
	 */
	public Date getSalesKuendigung() {
		return salesKuendigung;
	}

	/**
	 * @param aSalesKuendigung the salesKuendigung
	 */
	public void setSalesKuendigung(Date aSalesKuendigung) {
		salesKuendigung = aSalesKuendigung;
	}

	/**
	 * @return the region
	 */
	public String getRegion() {
		return region;
	}

	/**
	 * @param aRegion the region
	 */
	public void setRegion(String aRegion) {
		region = aRegion;
	}

	/**
	 * @return the distrikt
	 */
	public String getDistrikt() {
		return distrikt;
	}

	/**
	 * @param aDistrikt the distrikt
	 */
	public void setDistrikt(String aDistrikt) {
		distrikt = aDistrikt;
	}

	/**
	 * @return the distriktLeiter
	 */
	public String getDistriktLeiter() {
		return distriktLeiter;
	}

	/**
	 * @param aDistriktLeiter the distriktLeiter
	 */
	public void setDistriktLeiter(String aDistriktLeiter) {
		distriktLeiter = aDistriktLeiter;
	}

	/**
	 * @return the haendlerArt
	 */
	public String getHaendlerArt() {
		return haendlerArt;
	}

	/**
	 * @param aHaendlerArt the haendlerArt
	 */
	public void setHaendlerArt(String aHaendlerArt) {
		haendlerArt = aHaendlerArt;
	}

	/**
	 * @return the haendlerNummer
	 */
	public String getHaendlerNummer() {
		return haendlerNummer;
	}

	/**
	 * @param aHaendlerNummer the haendlerNummer
	 */
	public void setHaendlerNummer(String aHaendlerNummer) {
		haendlerNummer = aHaendlerNummer;
	}

	/**
	 * @return the haendlerName
	 */
	public String getHaendlerName() {
		return haendlerName;
	}

	/**
	 * @param aHaendlerName the haendlerName
	 */
	public void setHaendlerName(String aHaendlerName) {
		haendlerName = aHaendlerName;
	}

	/**
	 * @return the haendlerOrt
	 */
	public String getHaendlerOrt() {
		return haendlerOrt;
	}

	/**
	 * @param aHaendlerOrt the haendlerOrt
	 */
	public void setHaendlerOrt(String aHaendlerOrt) {
		haendlerOrt = aHaendlerOrt;
	}

	/**
	 * @return the hauptHaendlerNummer
	 */
	public String getHauptHaendlerNummer() {
		return hauptHaendlerNummer;
	}

	/**
	 * @param aHauptHaendlerNummer the hauptHaendlerNummer
	 */
	public void setHauptHaendlerNummer(String aHauptHaendlerNummer) {
		hauptHaendlerNummer = aHauptHaendlerNummer;
	}

	/**
	 * @return the hauptHaendlerName
	 */
	public String getHauptHaendlerName() {
		return hauptHaendlerName;
	}

	/**
	 * @param aHauptHaendlerName the hauptHaendlerName
	 */
	public void setHauptHaendlerName(String aHauptHaendlerName) {
		hauptHaendlerName = aHauptHaendlerName;
	}

	/**
	 * @return the hauptPoolingHaendlerNummer
	 */
	public String getHauptPoolingHaendlerNummer() {
		return hauptPoolingHaendlerNummer;
	}

	/**
	 * @param aHauptPoolingHaendlerNummer the hauptPoolingHaendlerNummer
	 */
	public void setHauptPoolingHaendlerNummer(String aHauptPoolingHaendlerNummer) {
		hauptPoolingHaendlerNummer = aHauptPoolingHaendlerNummer;
	}

	/**
	 * @return the hauptPoolingHaendlerName
	 */
	public String getHauptPoolingHaendlerName() {
		return hauptPoolingHaendlerName;
	}

	/**
	 * @param aHauptPoolingHaendlerName the hauptPoolingHaendlerName
	 */
	public void setHauptPoolingHaendlerName(String aHauptPoolingHaendlerName) {
		hauptPoolingHaendlerName = aHauptPoolingHaendlerName;
	}

	/**
	 * @return the jvz
	 */
	public Integer getJvz() {
		return jvz;
	}

	/**
	 * @param aJvz the jvz
	 */
	public void setJvz(Integer aJvz) {
		jvz = aJvz;
	}

	/**
	 * @return the jvzVorjahr
	 */
	public Integer getJvzVorjahr() {
		return jvzVorjahr;
	}

	/**
	 * @param aJvzVorjahr the jvzVorjahr
	 */
	public void setJvzVorjahr(Integer aJvzVorjahr) {
		jvzVorjahr = aJvzVorjahr;
	}
}
