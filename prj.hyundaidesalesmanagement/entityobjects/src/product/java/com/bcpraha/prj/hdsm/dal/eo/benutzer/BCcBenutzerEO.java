package com.bcpraha.prj.hdsm.dal.eo.benutzer;

import java.util.ArrayList;
import java.util.Collection;

import javax.persistence.CascadeType;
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

import org.hibernate.annotations.Formula;

import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.hdsm.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.hdsm.dal.eo.haendler.BCcHaendlerEO;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgDbMetadata;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgEOMetadata;

/**
 * <p>
 * Title: {@link BCcBenutzerEO}
 * </p>
 * <p>
 * Description: User = Benutzer EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 3176 $
 * @date 1.2.2013 19:29:58
 */

@Entity
@Table(name = BCcgDbMetadata.BENUTZER_ENTITY.ENTITY_NAME)
public class BCcBenutzerEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = BCcgDbMetadata.BENUTZER_ENTITY.ID_BENUTZER__NAME, unique = true)
	private Long idBenutzer;

	@Nullable(value = BCcgDbMetadata.BENUTZER_ENTITY.login_name__NULLABLE)
	@Size(max = BCcgDbMetadata.BENUTZER_ENTITY.login_name__LENGTH)
	@Column(name = BCcgDbMetadata.BENUTZER_ENTITY.login_name__NAME)
	private String loginName;

	@Nullable(value = BCcgDbMetadata.BENUTZER_ENTITY.password__NULLABLE)
	@Size(max = BCcgDbMetadata.BENUTZER_ENTITY.password__LENGTH)
	@Column(name = BCcgDbMetadata.BENUTZER_ENTITY.password__NAME)
	private String password;

	@Nullable(value = BCcgDbMetadata.BENUTZER_ENTITY.VORNAME__NULLABLE)
	@Size(max = BCcgDbMetadata.BENUTZER_ENTITY.VORNAME__LENGTH)
	@Column(name = BCcgDbMetadata.BENUTZER_ENTITY.VORNAME__NAME)
	private String vorName;

	@Nullable(value = BCcgDbMetadata.BENUTZER_ENTITY.NACHNAME__NULLABLE)
	@Size(max = BCcgDbMetadata.BENUTZER_ENTITY.NACHNAME__LENGTH)
	@Column(name = BCcgDbMetadata.BENUTZER_ENTITY.NACHNAME__NAME)
	private String nachName;

	@Nullable(value = BCcgDbMetadata.BENUTZER_ENTITY.ID_HAENDLER__NULLABLE)
	@Column(name = BCcgDbMetadata.BENUTZER_ENTITY.ID_HAENDLER__NAME, unique = false)
	private Long idHandler;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = BCcgDbMetadata.BENUTZER_ENTITY.ID_HAENDLER__NAME, insertable = false, updatable = false)
	@Nullable(value = BCcgDbMetadata.BENUTZER_ENTITY.ID_HAENDLER__NULLABLE)
	private BCcHaendlerEO handler;

	@OneToMany(mappedBy = BCcgEOMetadata.BENUTZER_ROLLE_EO.BENUTZER, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcBenutzerRolleEO> benutzerRolleCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEOMetadata.BENUTZER_VERANTWORTLICH_FUER_REGION_EO.BENUTZER, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcBenutzerVerantwortlichFuerRegionEO> benutzerVerantwortlichFuerRegionCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEOMetadata.BENUTZER_VERANTWORTLICH_FUER_DISTRIKT_EO.BENUTZER, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcBenutzerVerantwortlichFuerDistriktEO> benutzerVerantwortlichFuerDistriktCollection = new ArrayList<>();

//	@Formula(value = "CASE WHEN " + BCcgDbMetadata.BENUTZER_ENTITY.NACHNAME__NAME + " IS NOT NULL THEN "
//			+ BCcgDbMetadata.BENUTZER_ENTITY.NACHNAME__NAME + " || ', ' || " + BCcgDbMetadata.BENUTZER_ENTITY.VORNAME__NAME
//			+ " ELSE NULL END")
//	private String zunameVorname;


	/**
	 * Constructs {@link BCcBenutzerEO}
	 */
	public BCcBenutzerEO() {
		super();
	}

	/**
	 * {@inheritDoc}
	 *
	 * @see com.bcpraha.common.hibernate.eo.BCcAbstractCommonEO#getBusinessKey()
	 */
	@Override
	protected Object getBusinessKey() {
		return getIdBenutzer();
	}

	/**
	 * @return the idBenutzer
	 */
	public Long getIdBenutzer() {
		return idBenutzer;
	}

	/**
	 * @return the loginName
	 */
	public String getLoginName() {
		return loginName;
	}

	/**
	 * @param aLoginName the loginName to set
	 */
	public void setLoginName(String aLoginName) {
		loginName = aLoginName;
	}

	/**
	 * @return the password
	 */
	public String getPassword() {
		return password;
	}

	/**
	 * @param aPassword the password to set
	 */
	public void setPassword(String aPassword) {
		password = aPassword;
	}

	/**
	 * @return the vorName
	 */
	public String getVorName() {
		return vorName;
	}

	/**
	 * @param aVorName the vorName to set
	 */
	public void setVorName(String aVorName) {
		vorName = aVorName;
	}

	/**
	 * @return the nachName
	 */
	public String getNachName() {
		return nachName;
	}

	/**
	 * @param aNachName the nachName to set
	 */
	public void setNachName(String aNachName) {
		nachName = aNachName;
	}

	/**
	 * @return the idHandler
	 */
	public Long getIdHandler() {
		return idHandler;
	}

	/**
	 * @param aIdHandler the idHandler
	 */
	public void setIdHandler(Long aIdHandler) {
		idHandler = aIdHandler;
	}

	/**
	 * @return the benutzerRolleCollection
	 */
	public Collection<BCcBenutzerRolleEO> getBenutzerRolleCollection() {
		return benutzerRolleCollection;
	}

	/**
	 * @return the benutzerVerantwortlichFuerRegionCollection
	 */
	public Collection<BCcBenutzerVerantwortlichFuerRegionEO> getBenutzerVerantwortlichFuerRegionCollection() {
		return benutzerVerantwortlichFuerRegionCollection;
	}

	/**
	 * @param aIdBenutzer the idBenutzer
	 */
	public void setIdBenutzer(Long aIdBenutzer) {
		idBenutzer = aIdBenutzer;
	}

	/**
	 * @return the handler
	 */
	public BCcHaendlerEO getHandler() {
		return handler;
	}

	/**
	 * @param aHandler the handler
	 */
	public void setHandler(BCcHaendlerEO aHandler) {
		handler = aHandler;
		if (aHandler != null) {
			setIdHandler(aHandler.getIdHaendler());
		}
		else {
			setIdHandler(null);
		}
	}


}
