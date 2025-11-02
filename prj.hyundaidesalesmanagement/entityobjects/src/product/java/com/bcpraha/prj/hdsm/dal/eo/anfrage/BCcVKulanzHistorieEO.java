package com.bcpraha.prj.hdsm.dal.eo.anfrage;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import org.hibernate.annotations.Type;

import com.bcpraha.common.hibernate.eo.BCcAbstractCommonEO;
import com.bcpraha.prj.hdsm.bl.common.anfrage.BCnAnfrageStatus;
import com.bcpraha.prj.hdsm.dal.common.common.BCcAnfrageStatusEnumUserType;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgDbMetadata;

/**
 * <p>
 * Title: {@link BCcVKulanzHistorieEO}
 * </p>
 * <p>
 * Description: VKulanzHistorieEO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Prakash Gangappa
 * @date 15-06-2023 18:39
 */
@Entity
@Table(name = BCcgDbMetadata.V_KULANZ_HISTORIE_ENTITY.ENTITY_NAME)
public class BCcVKulanzHistorieEO extends BCcAbstractCommonEO implements Cloneable, Serializable {

	@Id
	@Column(name = BCcgDbMetadata.V_KULANZ_HISTORIE_ENTITY.ID_KULANZ__NAME)
	private Long idKulanz;

	@Column(name = BCcgDbMetadata.V_KULANZ_HISTORIE_ENTITY.KULANZ_TYP_BEZEICHNUNG__NAME)
	private String typBezeichnung;
	@Column(name = BCcgDbMetadata.V_KULANZ_HISTORIE_ENTITY.KULANZ_ANLASS_BEZEICHNUNG__NAME)
	private String anlassBezeichnung;

	@Column(name = BCcgDbMetadata.V_KULANZ_HISTORIE_ENTITY.STATUS__NAME)
	@Type(type = BCcAnfrageStatusEnumUserType.PATH)
	private BCnAnfrageStatus status;


	@Column(name = BCcgDbMetadata.V_KULANZ_HISTORIE_ENTITY.ZUSTAENDIG_BENUTZER_GRP_NAME__NAME)
	private String zustandigBenutzerGrpName;

	@Column(name = BCcgDbMetadata.V_KULANZ_HISTORIE_ENTITY.VKF_BEARBEITER__NAME)
	private String vkfBearbeiter;

	@Column(name = BCcgDbMetadata.V_KULANZ_HISTORIE_ENTITY.OFFENE_FREIGABE__NAME)
	private String offeneFreigabe;

	@Column(name = BCcgDbMetadata.V_KULANZ_HISTORIE_ENTITY.CREATE_USER_NAME__NAME)
	private String userName;

	@Column(name = BCcgDbMetadata.V_KULANZ_HISTORIE_ENTITY.CREATE_DATE__NAME)
	@Temporal(TemporalType.TIMESTAMP)
	private Date createDate;

	@Column(name = BCcgDbMetadata.V_KULANZ_HISTORIE_ENTITY.LOESUNG__NAME)
	private String loesung;

	/**
	 * @return the idKulanz
	 */
	public Long getIdKulanz() {
		return idKulanz;
	}

	/**
	 * @return the typBezeichnung
	 */
	public String getTypBezeichnung() {
		return typBezeichnung;
	}

	/**
	 * @return the anlassBezeichnung
	 */
	public String getAnlassBezeichnung() {
		return anlassBezeichnung;
	}

	/**
	 * @return the status
	 */
	public BCnAnfrageStatus getStatus() {
		return status;
	}

	/**
	 * @return the zustandigBenutzerGrpName
	 */
	public String getZustandigBenutzerGrpName() {
		return zustandigBenutzerGrpName;
	}

	/**
	 * @return the vkfBearbeiter
	 */
	public String getVkfBearbeiter() {
		return vkfBearbeiter;
	}

	/**
	 * @return the offeneFreigabe
	 */
	public String getOffeneFreigabe() {
		return offeneFreigabe;
	}

	/**
	 * @return the userName
	 */
	public String getUserName() {
		return userName;
	}

	/**
	 * @return the createDate
	 */
	public Date getCreateDate() {
		return createDate;
	}

	/**
	 * @return the loesung
	 */
	public String getLoesung() {
		return loesung;
	}

	@Override
	protected Object getBusinessKey() {
		return getIdKulanz();
	}


}
