package com.bcpraha.prj.hdsm.dal.eo.anfrage;

import java.math.BigDecimal;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.validation.constraints.Digits;

import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.hdsm.dal.eo.common.BCcCommonEO;
import com.bcpraha.prj.hdsm.dal.eo.haendler.BCcHaendlerEO;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgDbMetadata;

/**
 * <p>
 * Title: {@link BCcVBdKulanzquoteEO}
 * </p>
 * <p>
 * Description: Kulanzquote browse view
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author nishanth.valappil
 * @date 29-05-2023 10:56
 */
@Entity
@Table(name = BCcgDbMetadata.V_BD_KULANZQUOTE_ENTITY.ENTITY_NAME)
public class BCcVBdKulanzquoteEO extends BCcCommonEO {

	@Id
	@Column(name = BCcgDbMetadata.V_BD_KULANZQUOTE_ENTITY.ID_HAENDLER__NAME, unique = true)
	private Long idHaendler;

	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = BCcgDbMetadata.V_BD_KULANZQUOTE_ENTITY.ID_HAENDLER__NAME, insertable = false, updatable = false)
	@Nullable(value = false)
	private BCcHaendlerEO haendler;

	@Column(name = BCcgDbMetadata.V_BD_KULANZQUOTE_ENTITY.HAENDLER_AKTIV__NAME)
	private Boolean isActive;

	@Column(name = BCcgDbMetadata.V_BD_KULANZQUOTE_ENTITY.IST_NEUWAGEN_HAENDLER_ART__NAME)
	private Boolean isNeuwagenHaendler;

	@Column(name = BCcgDbMetadata.V_BD_KULANZQUOTE_ENTITY.REGION_NAME__NAME)
	private String region;

	@Column(name = BCcgDbMetadata.V_BD_KULANZQUOTE_ENTITY.DISTRIKT_CODE__NAME)
	private String distrikt;

	@Column(name = BCcgDbMetadata.V_BD_KULANZQUOTE_ENTITY.DISTRIKT_LEITER_NAME__NAME)
	private String distriktLeiter;

	@Column(name = BCcgDbMetadata.V_BD_KULANZQUOTE_ENTITY.HAENDLER_ART_BEZEICHNUNG__NAME)
	private String haendlerArt;

	@Column(name = BCcgDbMetadata.V_BD_KULANZQUOTE_ENTITY.HAENDLER_NUMMER__NAME)
	private String haendlerNummer;

	@Column(name = BCcgDbMetadata.V_BD_KULANZQUOTE_ENTITY.HAENDLER_NAME__NAME)
	private String haendlerName;

	@Column(name = BCcgDbMetadata.V_BD_KULANZQUOTE_ENTITY.HAENDLER_ORT__NAME)
	private String haendlerOrt;

	@Column(name = BCcgDbMetadata.V_BD_KULANZQUOTE_ENTITY.HAUPT_HAENDLER_NUMMER__NAME)
	private String hauptHaendlerNummer;

	@Column(name = BCcgDbMetadata.V_BD_KULANZQUOTE_ENTITY.HAUPT_HAENDLER_NAME__NAME)
	private String hauptHaendlerName;

	@Column(name = BCcgDbMetadata.V_BD_KULANZQUOTE_ENTITY.HAUPT_POOLING_HAENDLER_NUMMER__NAME)
	private String hauptPoolingHaendlerNummer;

	@Column(name = BCcgDbMetadata.V_BD_KULANZQUOTE_ENTITY.HAUPT_POOLING_HAENDLER_NAME__NAME)
	private String hauptPoolingHaendlerName;

	@Column(name = BCcgDbMetadata.V_BD_KULANZQUOTE_ENTITY.JVZ__NAME)
	private Integer jvz;

	@Column(name = BCcgDbMetadata.V_BD_KULANZQUOTE_ENTITY.JVZ_VORJAHR__NAME)
	private Integer jvzVorjahr;

	@Column(name = BCcgDbMetadata.V_BD_KULANZQUOTE_ENTITY.JVZ_JAHR__NAME)
	private Integer jvzJahr;

	@Column(name = BCcgDbMetadata.V_BD_KULANZQUOTE_ENTITY.JVZ_VORJAHR_JAHR__NAME)
	private Integer jvzVorJahrJahr;

	@Column(name = BCcgDbMetadata.V_BD_KULANZQUOTE_ENTITY.HDL_GRP_JAHR__NAME)
	private Integer hdlGrpJahr;

	@Override
	protected Object getBusinessKey() {
		return this.getIdHaendler();
	}

	/**
	 * @return the idHaendler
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
	 * @return the anzahlKulanz
	 */
	public Integer getJvzJahr() {
		return jvzJahr;
	}

	/**
	 * @return the jvzVorJahrJahr
	 */
	public Integer getJvzVorJahrJahr() {
		return jvzVorJahrJahr;
	}

	/**
	 * @return the hdlGrpJahr
	 */
	public Integer getHdlGrpJahr() {
		return hdlGrpJahr;
	}
}
