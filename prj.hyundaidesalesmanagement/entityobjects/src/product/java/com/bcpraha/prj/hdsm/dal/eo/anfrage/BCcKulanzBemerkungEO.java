package com.bcpraha.prj.hdsm.dal.eo.anfrage;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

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

import org.hibernate.annotations.Cascade;
import org.hibernate.annotations.CascadeType;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.hdsm.bl.common.common.BCnAdminInternAllClassification;
import com.bcpraha.prj.hdsm.dal.common.common.BCcHyundaiInternAllClassificationEnumUserType;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcRolleEO;
import com.bcpraha.prj.hdsm.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.hdsm.dal.eo.document.BCcDokumentEO;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgDbMetadata;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgEOMetadata;

/**
 * <p>
 * Title: {@link BCcKulanzBemerkungEO}
 * </p>
 * <p>
 * Description:KulanzBemerkungEO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Prakash Gangappa
 * @date 17-05-2023 12:33
 */
@Entity
@Table(name = BCcgDbMetadata.KULANZ_BEMERKUNG_ENTITY.ENTITY_NAME)
public class BCcKulanzBemerkungEO extends BCcCommonPersistentEO implements Serializable {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = BCcgDbMetadata.KULANZ_BEMERKUNG_ENTITY.ID_KULANZ_BEMERKUNG__NAME, unique = true)
	private Long idKulanzBemerkung;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = BCcgDbMetadata.KULANZ_BEMERKUNG_ENTITY.ID_DOKUMENT__NAME)
	@Nullable(value = BCcgDbMetadata.KULANZ_BEMERKUNG_ENTITY.ID_DOKUMENT__NULLABLE)
	private BCcDokumentEO dokument;

	@Column(name = BCcgDbMetadata.KULANZ_BEMERKUNG_ENTITY.DATUM__NAME)
	@Nullable(value = BCcgDbMetadata.KULANZ_BEMERKUNG_ENTITY.DATUM__NULLABLE)
	private Date datum;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = BCcgDbMetadata.KULANZ_BEMERKUNG_ENTITY.ID_KULANZ__NAME)
	@Nullable(value = BCcgDbMetadata.KULANZ_BEMERKUNG_ENTITY.ID_KULANZ__NULLABLE)
	private BCcKulanzEO kulanz;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = BCcgDbMetadata.KULANZ_BEMERKUNG_ENTITY.ID_BENUTZER_GRP__NAME)
	@Nullable(value = BCcgDbMetadata.KULANZ_BEMERKUNG_ENTITY.ID_BENUTZER_GRP__NULLABLE)
	private BCcRolleEO benutzerGrp;

	@Column(name = BCcgDbMetadata.KULANZ_BEMERKUNG_ENTITY.BEMERKUNG__NAME)
	@Nullable(value = BCcgDbMetadata.KULANZ_BEMERKUNG_ENTITY.BEMERKUNG__NULLABLE)
	private String bemerkung;


	@Column(name = BCcgDbMetadata.KULANZ_BEMERKUNG_ENTITY.WER_KANN_SEHEN__NAME)
	@Nullable(value = BCcgDbMetadata.KULANZ_BEMERKUNG_ENTITY.WER_KANN_SEHEN__NULLABLE)
	@Type(type = BCcHyundaiInternAllClassificationEnumUserType.PATH)
	private BCnAdminInternAllClassification werKannSehen;

	@Column(name = BCcgDbMetadata.KULANZ_BEMERKUNG_ENTITY.IST_GESPERRT__NAME)
	@Nullable(value = BCcgDbMetadata.KULANZ_BEMERKUNG_ENTITY.IST_GESPERRT__NULLABLE)
	//@Type(type = "true_false")
	private Boolean istGesperrt;

	@OneToMany(mappedBy = BCcgEOMetadata.KULANZ_BEMERKUNG_FUER_EO.KULANZ_BEMERKUNG, fetch = FetchType.LAZY, orphanRemoval = true)
	@Cascade({
			CascadeType.SAVE_UPDATE, CascadeType.REMOVE
	})
	private List<BCcKulanzBemerkungFuerEO> kulanzBemerkungFuer;

	@Override
	protected Object getBusinessKey() {
		return getIdKulanzBemerkung();
	}

	/**
	 * @return the idKulanzBemerkung
	 */
	public Long getIdKulanzBemerkung() {
		return idKulanzBemerkung;
	}

	/**
	 * @return the dokument
	 */
	public BCcDokumentEO getDokument() {
		return dokument;
	}

	/**
	 * @param aDokument the dokument
	 */
	public void setDokument(BCcDokumentEO aDokument) {
		dokument = aDokument;
	}

	/**
	 * @return the datum
	 */
	public Date getDatum() {
		return datum;
	}

	/**
	 * @param aDatum the datum
	 */
	public void setDatum(Date aDatum) {
		datum = aDatum;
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
	 * @return the bemerkung
	 */
	public String getBemerkung() {
		return bemerkung;
	}

	/**
	 * @param aBemerkung the bemerkung
	 */
	public void setBemerkung(String aBemerkung) {
		bemerkung = aBemerkung;
	}

	/**
	 * @return the werKannSehen
	 */
	public BCnAdminInternAllClassification getWerKannSehen() {
		return werKannSehen;
	}

	/**
	 * @param aWerKannSehen the werKannSehen
	 */
	public void setWerKannSehen(BCnAdminInternAllClassification aWerKannSehen) {
		werKannSehen = aWerKannSehen;
	}

	/**
	 * @return the istGesperrt
	 */
	public Boolean getIstGesperrt() {
		return istGesperrt;
	}

	/**
	 * @param aIstGesperrt the istGesperrt
	 */
	public void setIstGesperrt(Boolean aIstGesperrt) {
		istGesperrt = aIstGesperrt;
	}

	/**
	 * @return the kulanzBemerkungFuer
	 */
	public List<BCcKulanzBemerkungFuerEO> getKulanzBemerkungFuer() {
		return kulanzBemerkungFuer;
	}

	/**
	 * @param aKulanzBemerkungFuer the kulanzBemerkungFuer
	 */
	public void setKulanzBemerkungFuer(List<BCcKulanzBemerkungFuerEO> aKulanzBemerkungFuer) {
		kulanzBemerkungFuer = aKulanzBemerkungFuer;
	}
}
