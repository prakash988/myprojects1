package com.bcpraha.prj.hdsm.dal.eo.kundenauftragsbank;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.*;
import javax.validation.constraints.Size;

import org.hibernate.annotations.Generated;
import org.hibernate.annotations.GenerationTime;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.hdsm.bl.common.kundenauftragsbank.BCnKundenauftragsbankNodeTyp;
import com.bcpraha.prj.hdsm.bl.common.kundenauftragsbank.BCnModellSetWerk;
import com.bcpraha.prj.hdsm.dal.common.kundenauftragsbank.BCcKundenauftragsbankNodeTypeEnumUserType;
import com.bcpraha.prj.hdsm.dal.common.kundenauftragsbank.BCcModellSetWerkEnumUserType;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcDistriktEO;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcRegionEO;
import com.bcpraha.prj.hdsm.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.hdsm.dal.eo.haendler.BCcHaendlerEO;
import com.bcpraha.prj.hdsm.dal.eo.planer.modellset.BCcModellSetEO;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgDbMetadata;

/**
 * <p>
 * Title: {@link BCcKundenauftragsbankEO}
 * </p>
 * <p>
 * Description: Kunden auftrags bank entity : Hyundai to offer dealers an individual Kundenauftragsbank as part of the SMP.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author nishanth.valappil
 * @date 28.10.2022 10:57
 */
@Entity
@Table(name = BCcgDbMetadata.KUNDENAUFTRAGSBANK_ENTITY.ENTITY_NAME)
public class BCcKundenauftragsbankEO   extends BCcCommonPersistentEO implements Serializable {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = BCcgDbMetadata.KUNDENAUFTRAGSBANK_ENTITY.ID_KUNDENAUFTRAGSBANK__NAME, unique = true)
	private Long idKundenauftragsbank;

	@Nullable(value = BCcgDbMetadata.KUNDENAUFTRAGSBANK_ENTITY.ID_NODE__NULLABLE)
	@Column(name = BCcgDbMetadata.KUNDENAUFTRAGSBANK_ENTITY.ID_NODE__NAME)
	private Long idNode;

	@Nullable(value = BCcgDbMetadata.KUNDENAUFTRAGSBANK_ENTITY.ID_NODE_PARENT__NULLABLE)
	@Column(name = BCcgDbMetadata.KUNDENAUFTRAGSBANK_ENTITY.ID_NODE_PARENT__NAME)
	private Long idNodeParent;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = BCcgDbMetadata.KUNDENAUFTRAGSBANK_ENTITY.ID_HAENDLER__NAME, insertable = false, updatable = false)
	@Nullable(value = BCcgDbMetadata.KUNDENAUFTRAGSBANK_ENTITY.ID_HAENDLER__NULLABLE)
	private BCcHaendlerEO haendler;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = BCcgDbMetadata.KUNDENAUFTRAGSBANK_ENTITY.ID_DISTRIKT__NAME, insertable = false, updatable = false)
	@Nullable(value = BCcgDbMetadata.KUNDENAUFTRAGSBANK_ENTITY.ID_DISTRIKT__NULLABLE)
	private BCcDistriktEO distrikt;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = BCcgDbMetadata.KUNDENAUFTRAGSBANK_ENTITY.ID_REGION__NAME, insertable = false, updatable = false)
	@Nullable(value = BCcgDbMetadata.KUNDENAUFTRAGSBANK_ENTITY.ID_REGION__NULLABLE)
	private BCcRegionEO region;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = BCcgDbMetadata.KUNDENAUFTRAGSBANK_ENTITY.ID_MODELL_SET__NAME, insertable = false, updatable = false)
	@Nullable(value = BCcgDbMetadata.KUNDENAUFTRAGSBANK_ENTITY.ID_MODELL_SET__NULLABLE)
	private BCcModellSetEO modellSet;

	@Type(type = BCcKundenauftragsbankNodeTypeEnumUserType.PATH)
	@Nullable(BCcgDbMetadata.KUNDENAUFTRAGSBANK_ENTITY.NODE_TYPE__NULLABLE)
	@Column(name = BCcgDbMetadata.KUNDENAUFTRAGSBANK_ENTITY.NODE_TYPE__NAME)
	private BCnKundenauftragsbankNodeTyp nodeType;

	@Nullable(BCcgDbMetadata.KUNDENAUFTRAGSBANK_ENTITY.NAME__NULLABLE)
	@Size(max = BCcgDbMetadata.KUNDENAUFTRAGSBANK_ENTITY.NAME__LENGTH)
	@Column(name = BCcgDbMetadata.KUNDENAUFTRAGSBANK_ENTITY.NAME__NAME)
	private String name;

	@Type(type = BCcModellSetWerkEnumUserType.PATH)
	@Nullable(BCcgDbMetadata.KUNDENAUFTRAGSBANK_ENTITY.MODELL_SET_WERK__NULLABLE)
	@Column(name = BCcgDbMetadata.KUNDENAUFTRAGSBANK_ENTITY.MODELL_SET_WERK__NAME)
	private BCnModellSetWerk modellSetWerk;

	@Nullable(BCcgDbMetadata.KUNDENAUFTRAGSBANK_ENTITY.NW_IN_PRODUKTION__NULLABLE)
	@Column(name = BCcgDbMetadata.KUNDENAUFTRAGSBANK_ENTITY.NW_IN_PRODUKTION__NAME)
	private Integer nwInProduction;

	@Nullable(BCcgDbMetadata.KUNDENAUFTRAGSBANK_ENTITY.NW_IM_TRANSIT__NULLABLE)
	@Column(name = BCcgDbMetadata.KUNDENAUFTRAGSBANK_ENTITY.NW_IM_TRANSIT__NAME)
	private Integer nwImTransit;

	@Nullable(BCcgDbMetadata.KUNDENAUFTRAGSBANK_ENTITY.NW_IM_HMD_LAGER__NULLABLE)
	@Column(name = BCcgDbMetadata.KUNDENAUFTRAGSBANK_ENTITY.NW_IM_HMD_LAGER__NAME)
	private Integer nwImHmdLager;

	@Nullable(BCcgDbMetadata.KUNDENAUFTRAGSBANK_ENTITY.NW_IM_HAENDLERBESTAND__NULLABLE)
	@Column(name = BCcgDbMetadata.KUNDENAUFTRAGSBANK_ENTITY.NW_IM_HAENDLERBESTAND__NAME)
	private Integer nwImHaendlerbestand;

	@Nullable(BCcgDbMetadata.KUNDENAUFTRAGSBANK_ENTITY.VFW_IM_HAENDLERBESTAND__NULLABLE)
	@Column(name = BCcgDbMetadata.KUNDENAUFTRAGSBANK_ENTITY.VFW_IM_HAENDLERBESTAND__NAME)
	private Integer vfwImHaendlerbestand;

	@Nullable(BCcgDbMetadata.KUNDENAUFTRAGSBANK_ENTITY.EZ_ZIEL_MONAT1__NULLABLE)
	@Column(name = BCcgDbMetadata.KUNDENAUFTRAGSBANK_ENTITY.EZ_ZIEL_MONAT1__NAME)
	private Integer ezZielMonat1;

	@Nullable(BCcgDbMetadata.KUNDENAUFTRAGSBANK_ENTITY.EZ_ZIEL_MONAT2__NULLABLE)
	@Column(name = BCcgDbMetadata.KUNDENAUFTRAGSBANK_ENTITY.EZ_ZIEL_MONAT2__NAME)
	private Integer ezZielMonat2;

	@Nullable(BCcgDbMetadata.KUNDENAUFTRAGSBANK_ENTITY.EZ_ZIEL_MONAT3__NULLABLE)
	@Column(name = BCcgDbMetadata.KUNDENAUFTRAGSBANK_ENTITY.EZ_ZIEL_MONAT3__NAME)
	private Integer ezZielMonat3;

	@Nullable(BCcgDbMetadata.KUNDENAUFTRAGSBANK_ENTITY.KUNDENAUFTRAGSREICHWEITE__NULLABLE)
	@Column(name = BCcgDbMetadata.KUNDENAUFTRAGSBANK_ENTITY.KUNDENAUFTRAGSREICHWEITE__NAME)
	private Integer kundenauftragsreichweite;

	@Nullable(BCcgDbMetadata.KUNDENAUFTRAGSBANK_ENTITY.STATUS_DATUM__NULLABLE)
	@Column(name = BCcgDbMetadata.KUNDENAUFTRAGSBANK_ENTITY.STATUS_DATUM__NAME)
	private Date statusDatum;


	/**
	 * @return the idKundenauftragsbank
	 */
	public Long getIdKundenauftragsbank() {
		return idKundenauftragsbank;
	}

	/**
	 * @return the fkIdKundenauftragsbank
	 */
	public Long getIdNode() {
		return idNode;
	}

	/**
	 * @return the idNodeParent
	 */
	public Long getIdNodeParent() {
		return idNodeParent;
	}

	/**
	 * @return the modellSetWerk
	 */
	public BCnModellSetWerk getModellSetWerk() {
		return modellSetWerk;
	}

	/**
	 * @return the haendler
	 */
	public BCcHaendlerEO getHaendler() {
		return haendler;
	}

	/**
	 * @return the distrikt
	 */
	public BCcDistriktEO getDistrikt() {
		return distrikt;
	}

	/**
	 * @return the region
	 */
	public BCcRegionEO getRegion() {
		return region;
	}

	/**
	 * @return the modellSet
	 */
	public BCcModellSetEO getModellSet() {
		return modellSet;
	}

	/**
	 * @return the nodeType
	 */
	public BCnKundenauftragsbankNodeTyp getNodeType() {
		return nodeType;
	}

	/**
	 * @return the name
	 */
	public String getName() {
		return name;
	}

	/**
	 * @return the nwInProduction
	 */
	public Integer getNwInProduction() {
		return nwInProduction;
	}

	/**
	 * @return the nwImTransit
	 */
	public Integer getNwImTransit() {
		return nwImTransit;
	}

	/**
	 * @return the nwImHmdLager
	 */
	public Integer getNwImHmdLager() {
		return nwImHmdLager;
	}

	/**
	 * @return the nwImHaendlerbestand
	 */
	public Integer getNwImHaendlerbestand() {
		return nwImHaendlerbestand;
	}

	/**
	 * @return the vfwImHaendlerbestand
	 */
	public Integer getVfwImHaendlerbestand() {
		return vfwImHaendlerbestand;
	}

	/**
	 * @return the ezZielDate1
	 */
	public Integer getEzZielMonat1() {
		return ezZielMonat1;
	}

	/**
	 * @return the ezZielDate2
	 */
	public Integer getEzZielMonat2() {
		return ezZielMonat2;
	}

	/**
	 * @return the ezZielDate3
	 */
	public Integer getEzZielMonat3() {
		return ezZielMonat3;
	}

	/**
	 * @return the kundenauftragsreichweite
	 */
	public Integer getKundenauftragsreichweite() {
		return kundenauftragsreichweite;
	}

	/**
	 * @return the statusDatum
	 */
	public Date getStatusDatum() {
		return statusDatum;
	}


	private static final long serialVersionUID = 6678018015160664779L;

	@Override
	protected Object getBusinessKey() {
		return this.getIdKundenauftragsbank();
	}
}
