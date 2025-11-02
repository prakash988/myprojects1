package com.bcpraha.prj.hdsm.dal.eo.anfrage;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcRolleEO;
import com.bcpraha.prj.hdsm.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgDbMetadata;

/**
 * <p>
 * Title: {@link BCcKulanzBemerkungFuerEO}
 * </p>
 * <p>
 * Description: KulanzBemerkungFuerEO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Prakash Gangappa
 * @date 17-05-2023 12:34
 */
@Entity
@Table(name = BCcgDbMetadata.KULANZ_BEMERKUNG_FUER_ENTITY.ENTITY_NAME)
public class BCcKulanzBemerkungFuerEO extends BCcCommonPersistentEO implements Serializable {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = BCcgDbMetadata.KULANZ_BEMERKUNG_FUER_ENTITY.ID_KULANZ_BEMERKUNG_FUER__NAME)
	private Long idKulanzBemerkungFuer;

	@ManyToOne
	@JoinColumn(name = BCcgDbMetadata.KULANZ_BEMERKUNG_FUER_ENTITY.ID_KULANZ_BEMERKUNG__NAME)
	@Nullable(value = BCcgDbMetadata.KULANZ_BEMERKUNG_FUER_ENTITY.ID_KULANZ_BEMERKUNG__NULLABLE)
	private BCcKulanzBemerkungEO kulanzBemerkung;

	@ManyToOne
	@JoinColumn(name = BCcgDbMetadata.KULANZ_BEMERKUNG_FUER_ENTITY.ID_BENUTZER_GRP__NAME)
	@Nullable(value = BCcgDbMetadata.KULANZ_BEMERKUNG_FUER_ENTITY.ID_BENUTZER_GRP__NULLABLE)
	private BCcRolleEO benutzerGrp;

	@Column(name = BCcgDbMetadata.KULANZ_BEMERKUNG_FUER_ENTITY.IST_GELESEN__NAME)
	@Nullable(value = BCcgDbMetadata.KULANZ_BEMERKUNG_FUER_ENTITY.IST_GELESEN__NULLABLE)
	private Boolean istGelesen;

	@Override
	protected Object getBusinessKey() {
		return getIdKulanzBemerkungFuer();
	}

	/**
	 * @return the idKulanzBemerkungFuer
	 */
	public Long getIdKulanzBemerkungFuer() {
		return idKulanzBemerkungFuer;
	}

	/**
	 * @return the kulanzBemerkung
	 */
	public BCcKulanzBemerkungEO getKulanzBemerkung() {
		return kulanzBemerkung;
	}

	/**
	 * @param aKulanzBemerkung the kulanzBemerkung
	 */
	public void setKulanzBemerkung(BCcKulanzBemerkungEO aKulanzBemerkung) {
		kulanzBemerkung = aKulanzBemerkung;
	}

	/**
	 * @return the rolle
	 */
	public BCcRolleEO getBenutzerGrp() {
		return benutzerGrp;
	}

	/**
	 * @param aRolle the rolle
	 */
	public void setBenutzerGrp(BCcRolleEO aRolle) {
		benutzerGrp = aRolle;
	}

	/**
	 * @return the istGelesen
	 */
	public Boolean getIstGelesen() {
		return istGelesen;
	}

	/**
	 * @param aIstGelesen the istGelesen
	 */
	public void setIstGelesen(Boolean aIstGelesen) {
		istGelesen = aIstGelesen;
	}

}
