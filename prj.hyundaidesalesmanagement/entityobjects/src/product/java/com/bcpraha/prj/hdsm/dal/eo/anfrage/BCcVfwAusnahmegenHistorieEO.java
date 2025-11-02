package com.bcpraha.prj.hdsm.dal.eo.anfrage;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.hibernate.eo.BCcAbstractCommonEO;
import com.bcpraha.prj.hdsm.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.hdsm.dal.eo.haendler.BCcHaendlerEO;
import com.bcpraha.prj.hdsm.dal.eo.planer.modellset.BCcModellSetEO;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgDbMetadata;

/**
 * <p>
 * Title: {@link BCcVfwAusnahmegenHistorieEO}
 * </p>
 * <p>
 * Description: TODO: Add description
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author User
 * @date 10-10-2023 13:34
 */
@javax.persistence.Entity
@Table(name = BCcgDbMetadata.VFW_AUSNAHMEGEN_HISTORIE_ENTITY.ENTITY_NAME)
public class BCcVfwAusnahmegenHistorieEO extends BCcCommonPersistentEO implements Serializable {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = BCcgDbMetadata.VFW_AUSNAHMEGEN_HISTORIE_ENTITY.ID_VFW_AUSNAHMEGEN_HISTORIE__NAME, unique = true)
	private Long idVfwAusnahmegenHistorie;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = BCcgDbMetadata.VFW_AUSNAHMEGEN_HISTORIE_ENTITY.ID_KULANZ__NAME)
	@Nullable(value = BCcgDbMetadata.VFW_AUSNAHMEGEN_HISTORIE_ENTITY.ID_KULANZ__NULLABLE)
	private BCcKulanzEO kulanz;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = BCcgDbMetadata.VFW_AUSNAHMEGEN_HISTORIE_ENTITY.ID_MODELL_SET__NAME)
	@Nullable(value = BCcgDbMetadata.VFW_AUSNAHMEGEN_HISTORIE_ENTITY.ID_MODELL_SET__NULLABLE)
	private BCcModellSetEO modellSet;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = BCcgDbMetadata.VFW_AUSNAHMEGEN_HISTORIE_ENTITY.ID_HAENDLER__NAME)
	@Nullable(value = BCcgDbMetadata.VFW_AUSNAHMEGEN_HISTORIE_ENTITY.ID_HAENDLER__NULLABLE)
	private BCcHaendlerEO haendler;

	@Column(name = BCcgDbMetadata.VFW_AUSNAHMEGEN_HISTORIE_ENTITY.FGN__NAME)
	@Nullable(value = BCcgDbMetadata.VFW_AUSNAHMEGEN_HISTORIE_ENTITY.FGN__NULLABLE)
	private String Fgn;

	@Column(name = BCcgDbMetadata.VFW_AUSNAHMEGEN_HISTORIE_ENTITY.IST_SPORTLICH__NAME)
	@Nullable(value = BCcgDbMetadata.VFW_AUSNAHMEGEN_HISTORIE_ENTITY.IST_SPORTLICH__NULLABLE)
	@Type(type = "true_false")
	private Boolean istSportlich;

	@Column(name = BCcgDbMetadata.VFW_AUSNAHMEGEN_HISTORIE_ENTITY.AKTIV__NAME)
	@Nullable(value = BCcgDbMetadata.VFW_AUSNAHMEGEN_HISTORIE_ENTITY.AKTIV__NULLABLE)
	@Type(type = "true_false")
	private Boolean aktiv;

	@Temporal(TemporalType.DATE)
	@Column(name = BCcgDbMetadata.VFW_AUSNAHMEGEN_HISTORIE_ENTITY.DATUM_VON__NAME)
	@Nullable(value = BCcgDbMetadata.VFW_AUSNAHMEGEN_HISTORIE_ENTITY.DATUM_VON__NULLABLE)
	private Date datumVon;

	@Temporal(TemporalType.DATE)
	@Column(name = BCcgDbMetadata.VFW_AUSNAHMEGEN_HISTORIE_ENTITY.DATUM_BIS__NAME)
	@Nullable(value = BCcgDbMetadata.VFW_AUSNAHMEGEN_HISTORIE_ENTITY.DATUM_BIS__NULLABLE)
	private Date datumBis;

	/**
	 * Default constructor
	 */
	public BCcVfwAusnahmegenHistorieEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return this.getIdVfwAusnahmegenHistorie();
	}

	/**
	 * @return the idVfwAusnahmegenHistorie
	 */
	public Long getIdVfwAusnahmegenHistorie() {
		return idVfwAusnahmegenHistorie;
	}

	/**
	 * @return the kulanz
	 */
	public BCcKulanzEO getKulanz() {
		return kulanz;
	}

	/**
	 * @param aKulanz the kulanz
	 */
	public void setKulanz(BCcKulanzEO aKulanz) {
		kulanz = aKulanz;
	}

	/**
	 * @return the modellSet
	 */
	public BCcModellSetEO getModellSet() {
		return modellSet;
	}

	/**
	 * @param aModellSet the modellSet
	 */
	public void setModellSet(BCcModellSetEO aModellSet) {
		modellSet = aModellSet;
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
	}

	/**
	 * @return the fgn
	 */
	public String getFgn() {
		return Fgn;
	}

	/**
	 * @param aFgn the fgn
	 */
	public void setFgn(String aFgn) {
		Fgn = aFgn;
	}

	/**
	 * @return the istSportlich
	 */
	public Boolean getIstSportlich() {
		return istSportlich;
	}

	/**
	 * @param aIstSportlich the istSportlich
	 */
	public void setIstSportlich(Boolean aIstSportlich) {
		istSportlich = aIstSportlich;
	}

	/**
	 * @return the aktiv
	 */
	public Boolean getAktiv() {
		return aktiv;
	}

	/**
	 * @param aAktiv the aktiv
	 */
	public void setAktiv(Boolean aAktiv) {
		aktiv = aAktiv;
	}

	/**
	 * @return the datumVon
	 */
	public Date getDatumVon() {
		return datumVon;
	}

	/**
	 * @param aDatumVon the datumVon
	 */
	public void setDatumVon(Date aDatumVon) {
		datumVon = aDatumVon;
	}

	/**
	 * @return the datumBis
	 */
	public Date getDatumBis() {
		return datumBis;
	}

	/**
	 * @param aDatumBis the datumBis
	 */
	public void setDatumBis(Date aDatumBis) {
		datumBis = aDatumBis;
	}




}
