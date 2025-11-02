package com.bcpraha.prj.hdsm.dal.eo.benutzer;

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

import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.hdsm.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgDbMetadata;

/**
 * <p>Title: {@link BCcBenutzerSessionEO}</p>
 * <p>Description: User session EO</p>
 * <p>Copyright: Copyright (c) 2014 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 22 $
 * @date 29.5.2014 11:39:58
 */

@Entity
@Table(name = BCcgDbMetadata.BENUTZER_SESSION_ENTITY.ENTITY_NAME)
public class BCcBenutzerSessionEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = BCcgDbMetadata.BENUTZER_SESSION_ENTITY.ID_BENUTZER_SESSION__NAME, nullable = BCcgDbMetadata.BENUTZER_SESSION_ENTITY.ID_BENUTZER_SESSION__NULLABLE, unique = true)
	private Long idBenutzerSession;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgDbMetadata.BENUTZER_SESSION_ENTITY.ID_BENUTZER__NULLABLE)
	@JoinColumn(name = BCcgDbMetadata.BENUTZER_SESSION_ENTITY.ID_BENUTZER__NAME)
	@Nullable(value = BCcgDbMetadata.BENUTZER_SESSION_ENTITY.ID_BENUTZER__NULLABLE)
	private BCcBenutzerEO benutzer;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgDbMetadata.BENUTZER_SESSION_ENTITY.ID_ROLLE__NULLABLE)
	@JoinColumn(name = BCcgDbMetadata.BENUTZER_SESSION_ENTITY.ID_ROLLE__NAME)
	@Nullable(value = BCcgDbMetadata.BENUTZER_SESSION_ENTITY.ID_ROLLE__NULLABLE)
	private BCcRolleEO benutzerRole;

	@Nullable(value = BCcgDbMetadata.BENUTZER_SESSION_ENTITY.LOGIN_DATUM__NULLABLE)
	@Column(name = BCcgDbMetadata.BENUTZER_SESSION_ENTITY.LOGIN_DATUM__NAME)
	private Date loginDatum;

	@Nullable(value = BCcgDbMetadata.BENUTZER_SESSION_ENTITY.LETZTE_AKTIVITAET_DATUM__NULLABLE)
	@Column(name = BCcgDbMetadata.BENUTZER_SESSION_ENTITY.LETZTE_AKTIVITAET_DATUM__NAME)
	private Date letzteAktivitaetDatum;

	@Nullable(value = BCcgDbMetadata.BENUTZER_SESSION_ENTITY.LOGOUT_DATUM__NULLABLE)
	@Column(name = BCcgDbMetadata.BENUTZER_SESSION_ENTITY.LOGOUT_DATUM__NAME)
	private Date logoutDatum;

	/**
	 * Constructs {@link BCcBenutzerSessionEO}
	 */
	public BCcBenutzerSessionEO() {
		super();
	}

	/**
	 * {@inheritDoc}
	 *
	 * @see com.bcpraha.common.hibernate.eo.BCcAbstractCommonEO#getBusinessKey()
	 */
	@Override
	protected Object getBusinessKey() {
		return getIdBenutzerSession();
	}

	/**
	 * @return the idBenutzerSession
	 */
	public Long getIdBenutzerSession() {
		return idBenutzerSession;
	}

	/**
	 * @return the benutzer
	 */
	public BCcBenutzerEO getBenutzer() {
		return benutzer;
	}

	/**
	 * @param aBenutzer the benutzer to set
	 */
	public void setBenutzer(BCcBenutzerEO aBenutzer) {
		benutzer = aBenutzer;
	}

	/**
	 * @return the benutzerRole
	 */
	public BCcRolleEO getBenutzerRole() {
		return benutzerRole;
	}

	/**
	 * @param aBenutzerRole the benutzerRole to set
	 */
	public void setBenutzerRole(BCcRolleEO aBenutzerRole) {
		benutzerRole = aBenutzerRole;
	}

	/**
	 * @return the loginDatum
	 */
	public Date getLoginDatum() {
		return loginDatum;
	}

	/**
	 * @param aLoginDatum the loginDatum to set
	 */
	public void setLoginDatum(Date aLoginDatum) {
		loginDatum = aLoginDatum;
	}

	/**
	 * @return the letzteAktivitaetDatum
	 */
	public Date getLetzteAktivitaetDatum() {
		return letzteAktivitaetDatum;
	}

	/**
	 * @param aLetzteAktivitaetDatum the letzteAktivitaetDatum to set
	 */
	public void setLetzteAktivitaetDatum(Date aLetzteAktivitaetDatum) {
		letzteAktivitaetDatum = aLetzteAktivitaetDatum;
	}

	/**
	 * @return the logoutDatum
	 */
	public Date getLogoutDatum() {
		return logoutDatum;
	}

	/**
	 * @param aLogoutDatum the logoutDatum to set
	 */
	public void setLogoutDatum(Date aLogoutDatum) {
		logoutDatum = aLogoutDatum;
	}

}
