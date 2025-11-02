package com.bcpraha.prj.hdsm.dal.eo.planer.vfwfillialenplaner;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.Immutable;

import com.bcpraha.prj.hdsm.dal.eo.common.BCcCommonEO;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgDbMetadata;

/**
 * <p>
 * Title: {@link BCcVBdVfwFillialenPlanerEO}
 * </p>
 * <p>
 * Description: TODO: Add description
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vaclav.pustejovsky
 * @date 16.03.2022 16:41
 */
@Entity
@Immutable
@Table(name = BCcgDbMetadata.V_BD_VFW_FILLIALEN_PLANER_ENTITY.ENTITY_NAME)
public class BCcVBdVfwFillialenPlanerEO extends BCcCommonEO {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = BCcgDbMetadata.V_BD_VFW_FILLIALEN_PLANER_ENTITY.ID_HAENDLER__NAME, unique = true)
	private Long idHaendler;

	@Column(name = BCcgDbMetadata.V_BD_VFW_FILLIALEN_PLANER_ENTITY.HAENDLER_NAME__NAME)
	private String haendlerName;

	@Column(name = BCcgDbMetadata.V_BD_VFW_FILLIALEN_PLANER_ENTITY.AKTIV__NAME)
	private Boolean aktiv;

	@Column(name = BCcgDbMetadata.V_BD_VFW_FILLIALEN_PLANER_ENTITY.IST_NEUWAGEN_HAENDLER__NAME)
	private boolean istNeuwagenHaendler;

	@Column(name = BCcgDbMetadata.V_BD_VFW_FILLIALEN_PLANER_ENTITY.SALES_EROEFFNUNG_DATUM__NAME)
	private Date salesEroeffnungDatum;

	@Column(name = BCcgDbMetadata.V_BD_VFW_FILLIALEN_PLANER_ENTITY.SALES_KUENDIGUNG_DATUM__NAME)
	private Date salesKuendigungDatum;

	@Column(name = BCcgDbMetadata.V_BD_VFW_FILLIALEN_PLANER_ENTITY.REGION_NAME__NAME)
	private String regionName;

	@Column(name = BCcgDbMetadata.V_BD_VFW_FILLIALEN_PLANER_ENTITY.DISTRIKT_CODE__NAME)
	private String distriktCode;

	@Column(name = BCcgDbMetadata.V_BD_VFW_FILLIALEN_PLANER_ENTITY.DISTRIKT_LEITER_NAME__NAME)
	private String distriktLeiterName;

	@Column(name = BCcgDbMetadata.V_BD_VFW_FILLIALEN_PLANER_ENTITY.IST_VFW_MESSUNG__NAME)
	private Boolean istVfwMessung;

	@Column(name = BCcgDbMetadata.V_BD_VFW_FILLIALEN_PLANER_ENTITY.HAENDLER_ART_BEZEICHNUNG__NAME)
	private String haendlerArtBezeichnung;

	@Column(name = BCcgDbMetadata.V_BD_VFW_FILLIALEN_PLANER_ENTITY.HAENDLER_NUMMER__NAME)
	private String haendlerNummer;

	@Column(name = BCcgDbMetadata.V_BD_VFW_FILLIALEN_PLANER_ENTITY.HAENDLER_ORT__NAME)
	private String haendlerOrt;

	@Column(name = BCcgDbMetadata.V_BD_VFW_FILLIALEN_PLANER_ENTITY.HAUPT_HAENDLER_NUMMER__NAME)
	private String hauptHaendlerNummer;

	@Column(name = BCcgDbMetadata.V_BD_VFW_FILLIALEN_PLANER_ENTITY.HAUPT_HAENDLER_NAME__NAME)
	private String hauptHaendlerName;

	@Column(name = BCcgDbMetadata.V_BD_VFW_FILLIALEN_PLANER_ENTITY.HAUPT_POOLING_HAENDLER_NUMMER__NAME)
	private String hauptPoolingHaendlerNummer;

	@Column(name = BCcgDbMetadata.V_BD_VFW_FILLIALEN_PLANER_ENTITY.HAUPT_POOLING_HAENDLER_NAME__NAME)
	private String hauptPoolingHaendlerName;

	@Column(name = BCcgDbMetadata.V_BD_VFW_FILLIALEN_PLANER_ENTITY.JVZ__NAME)
	private Integer jvz;

	@Column(name = BCcgDbMetadata.V_BD_VFW_FILLIALEN_PLANER_ENTITY.JVZ_VORJAHR__NAME)
	private Integer jvzVorjahr;

	@Column(name = BCcgDbMetadata.V_BD_VFW_FILLIALEN_PLANER_ENTITY.JVZ_EINSTUFUNG_VFW__NAME)
	private Integer jvzEinstufungVfw;

	@Column(name = BCcgDbMetadata.V_BD_VFW_FILLIALEN_PLANER_ENTITY.JVZ_POOLING__NAME)
	private Integer jvzPooling;

	@Column(name = BCcgDbMetadata.V_BD_VFW_FILLIALEN_PLANER_ENTITY.VFW_MINDESTENS__NAME)
	private Integer vfwMindestens;

	@Column(name = BCcgDbMetadata.V_BD_VFW_FILLIALEN_PLANER_ENTITY.VFW_MINDESTENS_VORJAHR__NAME)
	private Integer vfwMindestensVorjahr;

	@Column(name = BCcgDbMetadata.V_BD_VFW_FILLIALEN_PLANER_ENTITY.GEWERTET__NAME)
	private Integer gewertet;

	@Column(name = BCcgDbMetadata.V_BD_VFW_FILLIALEN_PLANER_ENTITY.GEWERTET_OHNE_KARENZ__NAME)
	private Integer gewertetOhneKarenz;

	@Column(name = BCcgDbMetadata.V_BD_VFW_FILLIALEN_PLANER_ENTITY.ANZAHL_ROT__NAME)
	private Integer anzahlRot;

	@Column(name = BCcgDbMetadata.V_BD_VFW_FILLIALEN_PLANER_ENTITY.ANZAHL_GRAU__NAME)
	private Integer anzahlGrau;

	@Column(name = BCcgDbMetadata.V_BD_VFW_FILLIALEN_PLANER_ENTITY.IST_VFW_OK__NAME)
	private Boolean istVfwOk;

	@Column(name = BCcgDbMetadata.V_BD_VFW_FILLIALEN_PLANER_ENTITY.ID_HAENDLER_ALS_HAUPT_STATISTIK__NAME)
	private Long idHaendlerAlsHauptStatistik;

	/**
	 * Default constructor
	 */
	public BCcVBdVfwFillialenPlanerEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return idHaendler;
	}

	/**
	 * @return the idHaendler
	 */
	public Long getIdHaendler() {
		return idHaendler;
	}

	/**
	 * @return the haendlerName
	 */
	public String getHaendlerName() {
		return haendlerName;
	}

	/**
	 * @return the aktiv
	 */
	public Boolean getAktiv() {
		return aktiv;
	}

	/**
	 * @return the istNeuwagenHaendler
	 */
	public boolean isIstNeuwagenHaendler() {
		return istNeuwagenHaendler;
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
	 * @return the regionName
	 */
	public String getRegionName() {
		return regionName;
	}

	/**
	 * @return the distriktCode
	 */
	public String getDistriktCode() {
		return distriktCode;
	}

	/**
	 * @return the distriktLeiterName
	 */
	public String getDistriktLeiterName() {
		return distriktLeiterName;
	}

	/**
	 * @return the istVfwMessung
	 */
	public Boolean getIstVfwMessung() {
		return istVfwMessung;
	}

	/**
	 * @return the haendlerArtBezeichnung
	 */
	public String getHaendlerArtBezeichnung() {
		return haendlerArtBezeichnung;
	}

	/**
	 * @return the haendlerNummer
	 */
	public String getHaendlerNummer() {
		return haendlerNummer;
	}

	/**
	 * @return the hauptPoolingHaendlerNummer
	 */
	public String getHauptPoolingHaendlerNummer() {
		return hauptPoolingHaendlerNummer;
	}

	/**
	 * @return the hauptPoolingHaendlerName
	 */
	public String getHauptPoolingHaendlerName() {
		return hauptPoolingHaendlerName;
	}

	/**
	 * @return the haendlerOrt
	 */
	public String getHaendlerOrt() {
		return haendlerOrt;
	}

	/**
	 * @return the hauptHaendlerNummer
	 */
	public String getHauptHaendlerNummer() {
		return hauptHaendlerNummer;
	}

	/**
	 * @return the hauptHaendlerName
	 */
	public String getHauptHaendlerName() {
		return hauptHaendlerName;
	}

	/**
	 * @return the jvz
	 */
	public Integer getJvz() {
		return jvz;
	}

	/**
	 * @return the jvzVorjahr
	 */
	public Integer getJvzVorjahr() {
		return jvzVorjahr;
	}

	/**
	 * @return the jvzEinstufung
	 */
	public Integer getJvzEinstufungVfw() {
		return jvzEinstufungVfw;
	}

	/**
	 * @return the jvzPooling
	 */
	public Integer getJvzPooling() {
		return jvzPooling;
	}

	/**
	 * @return the vfwMindestens
	 */
	public Integer getVfwMindestens() {
		return vfwMindestens;
	}

	/**
	 * @return the vfwMindestensVorjahr
	 */
	public Integer getVfwMindestensVorjahr() {
		return vfwMindestensVorjahr;
	}

	/**
	 * @return the gewertet
	 */
	public Integer getGewertet() {
		return gewertet;
	}

	/**
	 * @return the gewertetOhneKarenz
	 */
	public Integer getGewertetOhneKarenz() {
		return gewertetOhneKarenz;
	}

	/**
	 * @return the anzahlRot
	 */
	public Integer getAnzahlRot() {
		return anzahlRot;
	}

	/**
	 * @return the anzahlGrau
	 */
	public Integer getAnzahlGrau() {
		return anzahlGrau;
	}

	/**
	 * @return the istVfwOk
	 */
	public Boolean getIstVfwOk() {
		return istVfwOk;
	}

	/**
	 * @return the idHaendlerAlsHauptStatistik
	 */
	public Long getIdHaendlerAlsHauptStatistik() {
		return idHaendlerAlsHauptStatistik;
	}
}
