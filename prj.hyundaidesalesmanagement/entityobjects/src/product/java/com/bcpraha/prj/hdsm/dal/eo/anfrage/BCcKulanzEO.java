package com.bcpraha.prj.hdsm.dal.eo.anfrage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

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
import javax.validation.constraints.Size;

import org.hibernate.annotations.Cascade;
import org.hibernate.annotations.CascadeType;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.hdsm.bl.common.anfrage.BCnAnfrageStatus;
import com.bcpraha.prj.hdsm.dal.common.common.BCcAnfrageStatusEnumUserType;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcBenutzerEO;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcRolleEO;
import com.bcpraha.prj.hdsm.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.hdsm.dal.eo.haendler.BCcHaendlerEO;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgDbMetadata;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgEOMetadata;

/**
 * <p>
 * Title: {@link BCcKulanzEO}
 * </p>
 * <p>
 * Description: KulanzEO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Prakash Gangappa
 * @date 17-05-2023 12:32
 */
@Entity
@Table(name = BCcgDbMetadata.KULANZ_ENTITY.ENTITY_NAME)
public class BCcKulanzEO extends BCcCommonPersistentEO implements Serializable {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = BCcgDbMetadata.KULANZ_ENTITY.ID_KULANZ__NAME, unique = true)
	private Long idKulanz;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = BCcgDbMetadata.KULANZ_ENTITY.ID_HAENDLER__NAME)
	@Nullable(value = BCcgDbMetadata.KULANZ_ENTITY.ID_HAENDLER__NULLABLE)
	private BCcHaendlerEO haendler;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = BCcgDbMetadata.KULANZ_ENTITY.ID_KULANZ_ANLASS__NAME)
	@Nullable(value = BCcgDbMetadata.KULANZ_ENTITY.ID_KULANZ_ANLASS__NULLABLE)
	private BCcKulanzAnlassEO kulanzAnlass;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = BCcgDbMetadata.KULANZ_ENTITY.ID_BENUTZER_ALS_VKF_BEARBEITER__NAME)
	@Nullable(value = BCcgDbMetadata.KULANZ_ENTITY.ID_BENUTZER_ALS_VKF_BEARBEITER__NULLABLE)
	private BCcBenutzerEO benutzerAlsVkfBearbeiter;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = BCcgDbMetadata.KULANZ_ENTITY.ID_BENUTZER_GRP_ALS_ZUSTAENDIG__NAME)
	@Nullable(value = BCcgDbMetadata.KULANZ_ENTITY.ID_BENUTZER_GRP_ALS_ZUSTAENDIG__NULLABLE)
	private BCcRolleEO benutzerGrpAlsZustandig;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = BCcgDbMetadata.KULANZ_ENTITY.ID_BENUTZER_ALS_FREIGEGEBEN__NAME)
	@Nullable(value = BCcgDbMetadata.KULANZ_ENTITY.ID_BENUTZER_ALS_FREIGEGEBEN__NULLABLE)
	private BCcBenutzerEO benutzerAlsFreigegeben;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = BCcgDbMetadata.KULANZ_ENTITY.ID_BENUTZER_GRP__NAME)
	@Nullable(value = BCcgDbMetadata.KULANZ_ENTITY.ID_BENUTZER_GRP__NULLABLE)
	private BCcRolleEO benutzerGrp;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = BCcgDbMetadata.KULANZ_ENTITY.ID_KULANZ_ANLASS_LOESUNG__NAME)
	@Nullable(value = BCcgDbMetadata.KULANZ_ENTITY.ID_KULANZ_ANLASS_LOESUNG__NULLABLE)
	private BCcKulanzAnlassLoesungEO kulanzAnlassLoesung;

	@Column(name = BCcgDbMetadata.KULANZ_ENTITY.NUMMER__NAME, length = BCcgDbMetadata.KULANZ_ENTITY.NUMMER__LENGTH)
	@Nullable(value = BCcgDbMetadata.KULANZ_ENTITY.NUMMER__NULLABLE)
	private String nummer;

	@Column(name = BCcgDbMetadata.KULANZ_ENTITY.STATUS__NAME)
	@Nullable(value = BCcgDbMetadata.KULANZ_ENTITY.STATUS__NULLABLE)
	@Type(type = BCcAnfrageStatusEnumUserType.PATH)
	private BCnAnfrageStatus status;

	@Column(name = BCcgDbMetadata.KULANZ_ENTITY.LOESUNG__NAME)
	@Nullable(value = BCcgDbMetadata.KULANZ_ENTITY.LOESUNG__NULLABLE)
	@Size(max = BCcgDbMetadata.KULANZ_ENTITY.LOESUNG__LENGTH)
	private String loesung;

	@Column(name = BCcgDbMetadata.KULANZ_ENTITY.IST_NEU_FUER_ADMIN__NAME)
	@Nullable(value = BCcgDbMetadata.KULANZ_ENTITY.IST_NEU_FUER_ADMIN__NULLABLE)
	private Boolean istNeuFuerAdmin;

	@Column(name = BCcgDbMetadata.KULANZ_ENTITY.IST_ANFRAGE__NAME)
	@Nullable(value = BCcgDbMetadata.KULANZ_ENTITY.IST_ANFRAGE__NULLABLE)
	private Boolean istAnfrage;

	@Column(name = BCcgDbMetadata.KULANZ_ENTITY.IST_NITCH_IN_HISTORY__NAME)
	@Nullable(value = BCcgDbMetadata.KULANZ_ENTITY.IST_NITCH_IN_HISTORY__NULLABLE)
	private Boolean istNichtInHistory;

	@Column(name = BCcgDbMetadata.KULANZ_ENTITY.OFFENE_FREIGABE__NAME, length = BCcgDbMetadata.KULANZ_ENTITY.OFFENE_FREIGABE__LENGTH)
	@Nullable(value = BCcgDbMetadata.KULANZ_ENTITY.OFFENE_FREIGABE__NULLABLE)
	private String offeneFreigabe;


	@OneToMany(mappedBy = BCcgEOMetadata.KULANZ_EINZELFREIGABE_EO.KULANZ, orphanRemoval = true, fetch = FetchType.LAZY)
	@Cascade({
			CascadeType.SAVE_UPDATE
	})
	private List<BCcKulanzEinzelfreigabeEO> kulanzEinzelfreigabeList = new ArrayList<>();

	/**
	 * @return the kulanzBezugVfwSet
	 */
	public Set<BCcKulanzBezugVfwEO> getKulanzBezugVfwSet() {
		return kulanzBezugVfwSet;
	}

	/**
	 * @param aKulanzBezugVfwSet the kulanzBezugVfwSet
	 */
	public void setKulanzBezugVfwSet(Set<BCcKulanzBezugVfwEO> aKulanzBezugVfwSet) {
		kulanzBezugVfwSet = aKulanzBezugVfwSet;
	}

	/**
	 * @return the kulanzBezugLwSet
	 */
	public Set<BCcKulanzBezugLwEO> getKulanzBezugLwSet() {
		return kulanzBezugLwSet;
	}

	/**
	 * @param aKulanzBezugLwSet the kulanzBezugLwSet
	 */
	public void setKulanzBezugLwSet(Set<BCcKulanzBezugLwEO> aKulanzBezugLwSet) {
		kulanzBezugLwSet = aKulanzBezugLwSet;
	}

	/**
	 * @return the kulanzBezugPramienAntragSet
	 */
	public Set<BCcKulanzBezugPramienantragEO> getKulanzBezugPramienAntragSet() {
		return kulanzBezugPramienAntragSet;
	}

	/**
	 * @param aKulanzBezugPramienAntragSet the kulanzBezugPramienAntragSet
	 */
	public void setKulanzBezugPramienAntragSet(Set<BCcKulanzBezugPramienantragEO> aKulanzBezugPramienAntragSet) {
		kulanzBezugPramienAntragSet = aKulanzBezugPramienAntragSet;
	}

	@OneToMany(mappedBy = BCcgEOMetadata.KULANZ_BEZUG_VFW_EO.KULANZ, orphanRemoval = true, fetch = FetchType.LAZY)
	@Cascade({
			CascadeType.SAVE_UPDATE
	})
	private Set<BCcKulanzBezugVfwEO> kulanzBezugVfwSet = new HashSet<>();

	@OneToMany(mappedBy = BCcgEOMetadata.KULANZ_BEZUG_LW_EO.KULANZ, orphanRemoval = true, fetch = FetchType.LAZY)
	@Cascade({
			CascadeType.SAVE_UPDATE
	})
	private Set<BCcKulanzBezugLwEO> kulanzBezugLwSet = new HashSet<>();

	@OneToMany(mappedBy = BCcgEOMetadata.KULANZ_BEZUG_PRAMIENANTRAG_EO.KULANZ, orphanRemoval = true, fetch = FetchType.LAZY)
	@Cascade({
			CascadeType.SAVE_UPDATE
	})
	private Set<BCcKulanzBezugPramienantragEO> kulanzBezugPramienAntragSet = new HashSet<>();

	@Override
	protected Object getBusinessKey() {
		return getIdKulanz();
	}

	/**
	 * @return the idKulanz
	 */
	public Long getIdKulanz() {
		return idKulanz;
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
	 * @return the kulanzAnlass
	 */
	public BCcKulanzAnlassEO getKulanzAnlass() {
		return kulanzAnlass;
	}

	/**
	 * @param aKulanzAnlass the kulanzAnlass
	 */
	public void setKulanzAnlass(BCcKulanzAnlassEO aKulanzAnlass) {
		kulanzAnlass = aKulanzAnlass;
	}

	/**
	 * @return the benutzerAlsVkfBearbeiter
	 */
	public BCcBenutzerEO getBenutzerAlsVkfBearbeiter() {
		return benutzerAlsVkfBearbeiter;
	}

	/**
	 * @param aBenutzerAlsVkfBearbeiter the benutzerAlsVkfBearbeiter
	 */
	public void setBenutzerAlsVkfBearbeiter(BCcBenutzerEO aBenutzerAlsVkfBearbeiter) {
		benutzerAlsVkfBearbeiter = aBenutzerAlsVkfBearbeiter;
	}

	/**
	 * @return the benutzerGrpAlsZustandig
	 */
	public BCcRolleEO getBenutzerGrpAlsZustandig() {
		return benutzerGrpAlsZustandig;
	}

	/**
	 * @param aBenutzerGrpAlsZustandig the benutzerGrpAlsZustandig
	 */
	public void setBenutzerGrpAlsZustandig(BCcRolleEO aBenutzerGrpAlsZustandig) {
		benutzerGrpAlsZustandig = aBenutzerGrpAlsZustandig;
	}

	/**
	 * @return the benutzerAlsFreigegeben
	 */
	public BCcBenutzerEO getBenutzerAlsFreigegeben() {
		return benutzerAlsFreigegeben;
	}

	/**
	 * @param aBenutzerAlsFreigegeben the benutzerAlsFreigegeben
	 */
	public void setBenutzerAlsFreigegeben(BCcBenutzerEO aBenutzerAlsFreigegeben) {
		benutzerAlsFreigegeben = aBenutzerAlsFreigegeben;
	}

	/**
	 * @return the benutzerGrp
	 */
	public BCcRolleEO getBenutzerGrp() {
		return benutzerGrp;
	}

	/**
	 * @param aBenutzerGrp the benutzerGrp
	 */
	public void setBenutzerGrp(BCcRolleEO aBenutzerGrp) {
		benutzerGrp = aBenutzerGrp;
	}

	/**
	 * @return the kulanzAnlassLoesung
	 */
	public BCcKulanzAnlassLoesungEO getKulanzAnlassLoesung() {
		return kulanzAnlassLoesung;
	}

	/**
	 * @param aKulanzAnlassLoesung the kulanzAnlassLoesung
	 */
	public void setKulanzAnlassLoesung(BCcKulanzAnlassLoesungEO aKulanzAnlassLoesung) {
		kulanzAnlassLoesung = aKulanzAnlassLoesung;
	}

	/**
	 * @return the nummer
	 */
	public String getNummer() {
		return nummer;
	}

	/**
	 * @param aNummer the nummer
	 */
	public void setNummer(String aNummer) {
		nummer = aNummer;
	}

	/**
	 * @return the status
	 */
	public BCnAnfrageStatus getStatus() {
		return status;
	}

	/**
	 * @param aStatus the status
	 */
	public void setStatus(BCnAnfrageStatus aStatus) {
		status = aStatus;
	}

	/**
	 * @return the loesung
	 */
	public String getLoesung() {
		return loesung;
	}

	/**
	 * @param aLoesung the loesung
	 */
	public void setLoesung(String aLoesung) {
		loesung = aLoesung;
	}

	/**
	 * @return the istNeuFuerAdmin
	 */
	public Boolean getIstNeuFuerAdmin() {
		return istNeuFuerAdmin;
	}

	/**
	 * @param aIstNeuFuerAdmin the istNeuFuerAdmin
	 */
	public void setIstNeuFuerAdmin(Boolean aIstNeuFuerAdmin) {
		istNeuFuerAdmin = aIstNeuFuerAdmin;
	}

	/**
	 * @return the istAnfrage
	 */
	public Boolean getIstAnfrage() {
		return istAnfrage;
	}

	/**
	 * @param aIstAnfrage the istAnfrage
	 */
	public void setIstAnfrage(Boolean aIstAnfrage) {
		istAnfrage = aIstAnfrage;
	}

	/**
	 * @return the istNichtInHistory
	 */
	public Boolean getIstNichtInHistory() {
		return istNichtInHistory;
	}

	/**
	 * @param aIstNichtInHistory the istNichtInHistory
	 */
	public void setIstNichtInHistory(Boolean aIstNichtInHistory) {
		istNichtInHistory = aIstNichtInHistory;
	}

	/**
	 * @return the offeneFreigabe
	 */
	public String getOffeneFreigabe() {
		return offeneFreigabe;
	}

	/**
	 * @param aOffeneFreigabe the offeneFreigabe
	 */
	public void setOffeneFreigabe(String aOffeneFreigabe) {
		offeneFreigabe = aOffeneFreigabe;
	}

	/**
	 * @return the kulanzEinzelfreigabeList
	 */
	public List<BCcKulanzEinzelfreigabeEO> getKulanzEinzelfreigabeList() {
		return kulanzEinzelfreigabeList;
	}

	/**
	 * @param aKulanzEinzelfreigabeList the kulanzEinzelfreigabeList
	 */
	public void setKulanzEinzelfreigabeList(List<BCcKulanzEinzelfreigabeEO> aKulanzEinzelfreigabeList) {
		kulanzEinzelfreigabeList = aKulanzEinzelfreigabeList;
	}
}
