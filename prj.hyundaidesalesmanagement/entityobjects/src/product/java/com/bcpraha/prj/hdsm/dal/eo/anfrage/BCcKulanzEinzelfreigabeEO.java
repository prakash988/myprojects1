package com.bcpraha.prj.hdsm.dal.eo.anfrage;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import com.bcpraha.prj.hdsm.bl.common.common.BCnTrueFalseUndefined;
import com.bcpraha.prj.hdsm.dal.common.common.BCcTrueFalseUndefinedEnumUserType;
import org.hibernate.annotations.Type;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcBenutzerEO;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcRolleEO;
import com.bcpraha.prj.hdsm.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgDbMetadata;

/**
 * <p>
 * Title: {@link BCcKulanzEinzelfreigabeEO}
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
 * @author nishanth.valappil
 * @date 27-06-2023 14:23
 */
@Entity
@Table(name = BCcgDbMetadata.KULANZ_EINZELFREIGABE_ENTITY.ENTITY_NAME)
public class BCcKulanzEinzelfreigabeEO extends BCcCommonPersistentEO implements Serializable {

	@Id
	@Column(name = BCcgDbMetadata.KULANZ_EINZELFREIGABE_ENTITY.ID_KULANZ_EINZELFREIGABE__NAME)
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long idKulanzEinzelfreigabe;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = BCcgDbMetadata.KULANZ_EINZELFREIGABE_ENTITY.ID_KULANZ__NAME)
	@Nullable(value = BCcgDbMetadata.KULANZ_EINZELFREIGABE_ENTITY.ID_KULANZ__NULLABLE)
	private BCcKulanzEO kulanz;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = BCcgDbMetadata.KULANZ_EINZELFREIGABE_ENTITY.ID_BENUTZER_GRP__NAME)
	@Nullable(value = BCcgDbMetadata.KULANZ_EINZELFREIGABE_ENTITY.ID_BENUTZER_GRP__NULLABLE)
	private BCcRolleEO benutzerGrp;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = BCcgDbMetadata.KULANZ_EINZELFREIGABE_ENTITY.ID_BENUTZER_ALS_ERFASST_VON__NAME)
	@Nullable(value = BCcgDbMetadata.KULANZ_EINZELFREIGABE_ENTITY.ID_BENUTZER_ALS_ERFASST_VON__NULLABLE)
	private BCcBenutzerEO benutzerAlsErfasstVon;

	@Column(name = BCcgDbMetadata.KULANZ_EINZELFREIGABE_ENTITY.EINZELFREIGABE__NAME)
	@Nullable(value = BCcgDbMetadata.KULANZ_EINZELFREIGABE_ENTITY.EINZELFREIGABE__NULLABLE)
	@Type(type = BCcTrueFalseUndefinedEnumUserType.PATH)
	private BCnTrueFalseUndefined einzelfreigabe;

	@Temporal(TemporalType.TIMESTAMP)
	@Column(name = BCcgDbMetadata.KULANZ_EINZELFREIGABE_ENTITY.DATUM_ERFASST_AM__NAME)
	@Nullable(value = BCcgDbMetadata.KULANZ_EINZELFREIGABE_ENTITY.DATUM_ERFASST_AM__NULLABLE)
	private Date datumErfasstAm;

	/**
	 * Default constructor
	 */
	public BCcKulanzEinzelfreigabeEO() {}

	/**
	 * @return the unique identifier of the record
	 */
	public Long getIdKulanzEinzelfreigabe() {
		return idKulanzEinzelfreigabe;
	}

	/**
	 * @return A Kulanz that the Bezug is defined for.
	 */
	public BCcKulanzEO getKulanz() {
		return kulanz;
	}

	public void setKulanz(BCcKulanzEO kulanz) {
		this.kulanz = kulanz;
	}

	/**
	 * @return user group that has to make a decision whether the Kulanz is OK from their point of
	 *         view.
	 */
	public BCcRolleEO getBenutzerGrp() {
		return benutzerGrp;
	}

	public void setBenutzerGrp(BCcRolleEO benutzerGrp) {
		this.benutzerGrp = benutzerGrp;
	}

	/**
	 * @return user who filled the Einzelfreigabe. If a VKF-user defines a new Kulanz, defines user
	 *         groups that have to confirm the Kulanz an let the state of their decision
	 *         EINZELFREIGABE="U" (undefined) then the field ID_BENUTZER_ALS_ERFASST_VON is empty. But
	 *         since somebody changes for the first time the value of the field EINZELFREIGABE the
	 *         field ID_BENUTZER_ALS_ERFASST_VON will be filled and will be actualized at each change
	 *         of the field EINZELFREIGABE (incl. the case when somebody sets the state back to
	 *         EINZELFREIGABE="U" (undefined)).
	 */
	public BCcBenutzerEO getBenutzerAlsErfasstVon() {
		return benutzerAlsErfasstVon;
	}

	public void setBenutzerAlsErfasstVon(BCcBenutzerEO benutzerAlsErfasstVon) {
		this.benutzerAlsErfasstVon = benutzerAlsErfasstVon;
	}

	/**
	 * @return A decision that made the user group given by ID_BENUTZER_GRP. It might be filled
	 *         directly by a person from the given user group or a person from VKF-department can fill
	 *         it for them.
	 */
	public BCnTrueFalseUndefined getEinzelfreigabe() {
		return einzelfreigabe;
	}

	public void setEinzelfreigabe(BCnTrueFalseUndefined einzelfreigabe) {
		this.einzelfreigabe = einzelfreigabe;
	}

	/**
	 * @return A date when a user filled the Entscheidung. If a VKF-user defines a new Kulanz, defines
	 *         user groups that have to confirm the Kulanz an let the state of their decision
	 *         EINZELFREIGABE="U" (undefined) then the field DATUM_ERFASST_AM is empty. But since
	 *         somebody changes for the first time the value of the field EINZELFREIGABE the field
	 *         DATUM_ERFASST_AM will be filled and will be actualized at each change of the field
	 *         EINZELFREIGABE (incl. the case when somebody sets the state back to EINZELFREIGABE="U"
	 *         (undefined)).
	 */
	public Date getDatumErfasstAm() {
		return datumErfasstAm;
	}

	public void setDatumErfasstAm(Date datumErfasstAm) {
		this.datumErfasstAm = datumErfasstAm;
	}

	@Override
	protected Object getBusinessKey() {
		return this.getIdKulanzEinzelfreigabe();
	}
}
