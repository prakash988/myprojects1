package com.bcpraha.prj.hdsm.dal.eo.anfrage;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.FetchType;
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
 * Title: {@link BCcKulanzNeueBemerkungEO}
 * </p>
 * <p>
 * Description: kulanz Neue Bemerkung Entity
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author d.priyanka
 * @date 18-05-2023 12:26
 */
@javax.persistence.Entity
@Table(name = BCcgDbMetadata.KULANZ_NEUE_BEMERKUNG_ENTITY.ENTITY_NAME)
public class BCcKulanzNeueBemerkungEO extends BCcCommonPersistentEO implements Serializable {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = BCcgDbMetadata.KULANZ_NEUE_BEMERKUNG_ENTITY.ID_KULANZ_NEUE_BEMERKUNG__NAME, unique = true)
	private Long idKulanzNeueBemerkung;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = BCcgDbMetadata.KULANZ_NEUE_BEMERKUNG_ENTITY.ID_KULANZ__NAME)
	@Nullable(value = BCcgDbMetadata.KULANZ_NEUE_BEMERKUNG_ENTITY.ID_KULANZ__NULLABLE)
	private BCcKulanzEO kulanz;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = BCcgDbMetadata.KULANZ_NEUE_BEMERKUNG_ENTITY.ID_BENUTZER_GRP__NAME)
	@Nullable(value = BCcgDbMetadata.KULANZ_NEUE_BEMERKUNG_ENTITY.ID_BENUTZER_GRP__NULLABLE)
	private BCcRolleEO benutzerGrp;

	/**
	 * Default constructor
	 */
	public BCcKulanzNeueBemerkungEO() {

	}

	@Override
	protected Object getBusinessKey() {
		return this.getIdKulanzNeueBemerkung();
	}

	/**
	 * @return the idKulanzNeueBemerkung
	 */

	public Long getIdKulanzNeueBemerkung() {
		return idKulanzNeueBemerkung;
	}

	/**
	 * @return the idKulnaz
	 */
	public BCcKulanzEO getKulanz() {
		return kulanz;
	}

	/**
	 * @param aKulanz the kulanz
	 */
	public void setKulanz(BCcKulanzEO aKulanz) {
		this.kulanz = aKulanz;
	}

	/**
	 * @return the benutzerGroupId
	 */
	public BCcRolleEO getBenutzerGrp() {
		return benutzerGrp;
	}

	/**
	 * @param aBenutzerGrp the benutzerGrp
	 */
	public void setBenutzerGrp(BCcRolleEO aBenutzerGrp) {
		this.benutzerGrp = aBenutzerGrp;
	}

}
