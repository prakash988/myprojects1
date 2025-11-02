package com.bcpraha.prj.hdsm.dal.eo.planer.lwplaner;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import org.hibernate.annotations.Immutable;

import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.hdsm.dal.eo.common.BCcCommonEO;
import com.bcpraha.prj.hdsm.dal.eo.haendler.BCcHaendlerEO;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgDbMetadata;

/**
 * <p>
 * Title: {@link BCcVBdLwPlanerEO}
 * </p>
 * <p>
 * Description: Haendler for Lw planer grid
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 4731 $
 * @date 3.2.2013 20:08:58
 */

@Entity
@Immutable
@Table(name = BCcgDbMetadata.V_BD_LW_PLANER_ENTITY.ENTITY_NAME)
public class BCcVBdLwPlanerEO extends BCcCommonEO {

	@Id
	@Column(name = BCcgDbMetadata.V_BD_LW_PLANER_ENTITY.ID_HAENDLER__NAME, unique = true)
	private Long idHaendler;

	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = BCcgDbMetadata.V_BD_LW_PLANER_ENTITY.ID_HAENDLER__NAME, insertable = false, updatable = false)
	@Nullable(value = false)
	private BCcHaendlerEO haendler;

	@Column(name = BCcgDbMetadata.V_BD_LW_PLANER_ENTITY.AKTIV__NAME)
	private Boolean isActive;

	@Column(name = BCcgDbMetadata.V_BD_LW_PLANER_ENTITY.IST_NEUWAGEN_HAENDLER__NAME)
	private Boolean isNeuwagenHaendler;

	@Column(name = BCcgDbMetadata.V_BD_LW_PLANER_ENTITY.SALES_EROEFFNUNG_DATUM__NAME)
	private Date salesEroffnung;

	@Column(name = BCcgDbMetadata.V_BD_LW_PLANER_ENTITY.SALES_KUENDIGUNG_DATUM__NAME)
	private Date salesKuendigung;

	@Column(name = BCcgDbMetadata.V_BD_LW_PLANER_ENTITY.REGION_NAME__NAME)
	private String region;

	@Column(name = BCcgDbMetadata.V_BD_LW_PLANER_ENTITY.DISTRIKT_CODE__NAME)
	private String distrikt;

	@Column(name = BCcgDbMetadata.V_BD_LW_PLANER_ENTITY.DISTRIKT_LEITER_NAME__NAME)
	private String distriktLeiter;

	@Column(name = BCcgDbMetadata.V_BD_LW_PLANER_ENTITY.IST_LW_MESSUNG__NAME)
	private Boolean isLwMessung;

	@Column(name = BCcgDbMetadata.V_BD_LW_PLANER_ENTITY.HAENDLER_ART_BEZEICHNUNG__NAME)
	private String haendlerArt;

	@Column(name = BCcgDbMetadata.V_BD_LW_PLANER_ENTITY.HAENDLER_NUMMER__NAME)
	private String haendlerNummer;

	@Column(name = BCcgDbMetadata.V_BD_LW_PLANER_ENTITY.HAENDLER_NAME__NAME)
	private String haendlerName;

	@Column(name = BCcgDbMetadata.V_BD_LW_PLANER_ENTITY.HAENDLER_ORT__NAME)
	private String haendlerOrt;

	@Column(name = BCcgDbMetadata.V_BD_LW_PLANER_ENTITY.HAUPT_HAENDLER_NUMMER__NAME)
	private String hauptHaendlerNummer;

	@Column(name = BCcgDbMetadata.V_BD_LW_PLANER_ENTITY.HAUPT_HAENDLER_NAME__NAME)
	private String hauptHaendlerName;

	@Column(name = BCcgDbMetadata.V_BD_LW_PLANER_ENTITY.HAUPT_POOLING_HAENDLER_NUMMER__NAME)
	private String hauptPoolingHaendlerNummer;

	@Column(name = BCcgDbMetadata.V_BD_LW_PLANER_ENTITY.HAUPT_POOLING_HAENDLER_NAME__NAME)
	private String hauptPoolingHaendlerName;

	@Column(name = BCcgDbMetadata.V_BD_LW_PLANER_ENTITY.JVZ__NAME)
	private Integer jvz;

	@Column(name = BCcgDbMetadata.V_BD_LW_PLANER_ENTITY.JVZ_VORJAHR__NAME)
	private Integer jvzVorjahr;

	@Column(name = BCcgDbMetadata.V_BD_LW_PLANER_ENTITY.JVZ_EINSTUFUNG_LW__NAME)
	private Integer jvzEinstufungLw;

	@Column(name = BCcgDbMetadata.V_BD_LW_PLANER_ENTITY.JVZ_POOLING__NAME)
	private Integer jvzPooling;

	@Column(name = BCcgDbMetadata.V_BD_LW_PLANER_ENTITY.LW_MINDESTENS__NAME)
	private Integer lwMindestens;

	@Column(name = BCcgDbMetadata.V_BD_LW_PLANER_ENTITY.LW_MINDESTENS_VORJAHR__NAME)
	private Integer lwMindestensVorjahr;

	@Column(name = BCcgDbMetadata.V_BD_LW_PLANER_ENTITY.GEWERTET__NAME)
	private Integer gewertet;

	@Column(name = BCcgDbMetadata.V_BD_LW_PLANER_ENTITY.GEWERTET_OHNE_KARENZ__NAME)
	private Integer gewertetOhneKarenz;

	@Column(name = BCcgDbMetadata.V_BD_LW_PLANER_ENTITY.ANZAHL_ROT__NAME)
	private Integer anzahlRot;

	@Column(name = BCcgDbMetadata.V_BD_LW_PLANER_ENTITY.ANZAHL_GRAU__NAME)
	private Integer anzahlGrau;

	@Column(name = BCcgDbMetadata.V_BD_LW_PLANER_ENTITY.IST_LW_OK__NAME)
	private Boolean isLwOk;

	/**
	 * Constructs {@link BCcVBdLwPlanerEO}
	 */
	public BCcVBdLwPlanerEO() {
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
	 * @return the haendlerId
	 */
	public Long getIdHaendler() {
		return idHaendler;
	}

	/**
	 * @return the haendler
	 */
	public BCcHaendlerEO getHaendler() {
		return haendler;
	}

	/**
	 * @return the active
	 */
	public Boolean getActive() {
		return isActive;
	}

	/**
	 * @return the neuwagenHaendler
	 */
	public Boolean getNeuwagenHaendler() {
		return isNeuwagenHaendler;
	}

	/**
	 * @return the salesEroffnung
	 */
	public Date getSalesEroffnung() {
		return salesEroffnung;
	}

	/**
	 * @return the salesKuendigung
	 */
	public Date getSalesKuendigung() {
		return salesKuendigung;
	}

	/**
	 * @return the region
	 */
	public String getRegion() {
		return region;
	}

	/**
	 * @return the distrikt
	 */
	public String getDistrikt() {
		return distrikt;
	}

	/**
	 * @return the distriktLeiter
	 */
	public String getDistriktLeiter() {
		return distriktLeiter;
	}

	/**
	 * @return the lwMessung
	 */
	public Boolean getLwMessung() {
		return isLwMessung;
	}

	/**
	 * @return the haendlerArt
	 */
	public String getHaendlerArt() {
		return haendlerArt;
	}

	/**
	 * @return the haendlerNummer
	 */
	public String getHaendlerNummer() {
		return haendlerNummer;
	}

	/**
	 * @return the haendlerName
	 */
	public String getHaendlerName() {
		return haendlerName;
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
	public Integer getJvzEinstufungLw() {
		return jvzEinstufungLw;
	}

	/**
	 * @return the jvzPooling
	 */
	public Integer getJvzPooling() {
		return jvzPooling;
	}

	/**
	 * @return the lwMindestens
	 */
	public Integer getLwMindestens() {
		return lwMindestens;
	}

	/**
	 * @return the lwMindestensVorjahr
	 */
	public Integer getLwMindestensVorjahr() {
		return lwMindestensVorjahr;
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
	 * @return the lwOk
	 */
	public Boolean getLwOk() {
		return isLwOk;
	}
}
